package com.example.kel4_pariwisatadigital.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.CheckBox
import android.widget.LinearLayout
import android.widget.SimpleAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.kel4_pariwisatadigital.model.ItineraryItem
import com.example.kel4_pariwisatadigital.databinding.FragmentMyPackBinding
import com.example.kel4_pariwisatadigital.model.TravelPlan
import com.example.kel4_pariwisatadigital.network.SupabaseClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MyPackFragment : Fragment() {

    private var _binding: FragmentMyPackBinding? = null
    private val binding get() = _binding!!

    private val travelInfoList = ArrayList<HashMap<String, String>>()
    private lateinit var simpleAdapter: SimpleAdapter

    private var selectedPlanId: String? = null
    private var selectedPlanLabel: String = ""

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMyPackBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        simpleAdapter = SimpleAdapter(
            requireContext(),
            travelInfoList,
            android.R.layout.simple_list_item_2,
            arrayOf("title", "desc"),
            intArrayOf(android.R.id.text1, android.R.id.text2)
        )

        binding.lvTravelInfo.adapter = simpleAdapter

        binding.btnSaveTravelPlan.setOnClickListener {
            addTravelPlan()
        }

        binding.btnAddChecklistItem.setOnClickListener {
            addChecklistItem()
        }

        binding.lvTravelInfo.setOnItemClickListener { _, _, position, _ ->
            val selected = travelInfoList[position]

            selectedPlanId = selected["planId"]
            selectedPlanLabel = selected["title"].orEmpty()

            binding.tvSelectedPlan.text =
                "Checklist untuk: $selectedPlanLabel"

            loadChecklist()
        }

        loadTravelPlans()
        renderChecklist(emptyList())
    }

    // ===============================
    // MENAMBAHKAN TRAVEL PLAN
    // ===============================

    private fun addTravelPlan() {

        val title = binding.etTravelTitle.text.toString().trim()
        val destination = binding.etDestination.text.toString().trim()
        val startDate = binding.etStartDate.text.toString().trim()
        val endDate = binding.etEndDate.text.toString().trim()
        val notes = binding.etTravelNotes.text.toString().trim()

        if (
            title.isEmpty() ||
            destination.isEmpty() ||
            startDate.isEmpty() ||
            endDate.isEmpty()
        ) {
            toast("Judul, destinasi, dan tanggal wajib diisi")
            return
        }

        val plan = TravelPlan(
            title = title,
            destination = destination,
            startDate = startDate,
            endDate = endDate,
            notes = notes,
            status = "planned"
        )

        binding.btnSaveTravelPlan.isEnabled = false

        SupabaseClient.travelPlanApi
            .createTravelPlan(plan)
            .enqueue(object : Callback<List<TravelPlan>> {

                override fun onResponse(
                    call: Call<List<TravelPlan>>,
                    response: Response<List<TravelPlan>>
                ) {

                    if (_binding == null) return

                    binding.btnSaveTravelPlan.isEnabled = true

                    val savedPlan = response.body()?.firstOrNull()

                    if (response.isSuccessful && savedPlan?.id != null) {

                        selectedPlanId = savedPlan.id

                        selectedPlanLabel =
                            "${savedPlan.title} - ${savedPlan.destination}"

                        binding.tvSelectedPlan.text =
                            "Checklist untuk: $selectedPlanLabel"

                        binding.etTravelTitle.text?.clear()
                        binding.etDestination.text?.clear()
                        binding.etStartDate.text?.clear()
                        binding.etEndDate.text?.clear()
                        binding.etTravelNotes.text?.clear()

                        toast(
                            "Travel Plan tersimpan. " +
                                    "Silakan tambah perlengkapan."
                        )

                        loadTravelPlans()
                        loadChecklist()

                    } else {

                        toast(
                            "HTTP ${response.code()}: " +
                                    response.errorBody()?.string().orEmpty()
                        )
                    }
                }

                override fun onFailure(
                    call: Call<List<TravelPlan>>,
                    t: Throwable
                ) {

                    if (_binding == null) return

                    binding.btnSaveTravelPlan.isEnabled = true

                    toast("Koneksi gagal: ${t.message}")
                }
            })
    }

    // ===============================
    // MENAMBAHKAN CHECKLIST
    // ===============================

    private fun addChecklistItem() {

        val planId = selectedPlanId

        val itemName =
            binding.etNewChecklistItem.text.toString().trim()

        if (planId.isNullOrBlank()) {
            toast("Simpan atau pilih Travel Plan terlebih dahulu")
            return
        }

        if (itemName.isBlank()) {
            toast("Nama perlengkapan wajib diisi")
            return
        }

        binding.btnAddChecklistItem.isEnabled = false

        val item = ItineraryItem(
            planId = planId,
            itemName = itemName,
            isChecked = false,
            quantity = 1,
            notes = null
        )

        SupabaseClient.itineraryApi
            .createItineraryItem(item)
            .enqueue(object : Callback<List<ItineraryItem>> {

                override fun onResponse(
                    call: Call<List<ItineraryItem>>,
                    response: Response<List<ItineraryItem>>
                ) {

                    if (_binding == null) return

                    binding.btnAddChecklistItem.isEnabled = true

                    if (response.isSuccessful) {

                        binding.etNewChecklistItem.text?.clear()

                        loadChecklist()

                    } else {

                        toast(
                            "Gagal menambah item " +
                                    "(HTTP ${response.code()}): " +
                                    response.errorBody()?.string().orEmpty()
                        )
                    }
                }

                override fun onFailure(
                    call: Call<List<ItineraryItem>>,
                    t: Throwable
                ) {

                    if (_binding == null) return

                    binding.btnAddChecklistItem.isEnabled = true

                    toast("Koneksi gagal: ${t.message}")
                }
            })
    }

    // ===============================
    // MEMUAT CHECKLIST
    // ===============================

    private fun loadChecklist() {

        val planId = selectedPlanId ?: return

        SupabaseClient.itineraryApi
            .getItineraryItems(planId = "eq.$planId")
            .enqueue(object : Callback<List<ItineraryItem>> {

                override fun onResponse(
                    call: Call<List<ItineraryItem>>,
                    response: Response<List<ItineraryItem>>
                ) {

                    if (_binding == null) return

                    if (response.isSuccessful) {

                        renderChecklist(response.body().orEmpty())

                    } else {

                        toast(
                            "Gagal memuat checklist " +
                                    "(HTTP ${response.code()})"
                        )
                    }
                }

                override fun onFailure(
                    call: Call<List<ItineraryItem>>,
                    t: Throwable
                ) {

                    if (_binding != null) {
                        toast("Gagal memuat checklist: ${t.message}")
                    }
                }
            })
    }

    // ===============================
    // MENAMPILKAN CHECKLIST
    // ===============================

    private fun renderChecklist(items: List<ItineraryItem>) {

        val container = binding.checklistContainer

        container.removeAllViews()

        items.forEach { item ->

            val row = LinearLayout(requireContext()).apply {

                orientation = LinearLayout.HORIZONTAL

                gravity = android.view.Gravity.CENTER_VERTICAL

                setPadding(0, 8, 0, 8)
            }

            val checkbox = CheckBox(requireContext()).apply {

                text = item.itemName

                isChecked = item.isChecked

                layoutParams = LinearLayout.LayoutParams(
                    0,
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                    1f
                )
            }

            val deleteButton = Button(requireContext()).apply {

                text = "Hapus"

                isAllCaps = false
            }

            row.addView(checkbox)
            row.addView(deleteButton)

            container.addView(row)

            // UPDATE STATUS CHECKLIST

            checkbox.setOnCheckedChangeListener { _, checked ->

                val itemId = item.id
                    ?: return@setOnCheckedChangeListener

                val updatedItem = item.copy(
                    isChecked = checked
                )

                SupabaseClient.itineraryApi
                    .updateItineraryItem(
                        id = "eq.$itemId",
                        item = updatedItem
                    )
                    .enqueue(object : Callback<List<ItineraryItem>> {

                        override fun onResponse(
                            call: Call<List<ItineraryItem>>,
                            response: Response<List<ItineraryItem>>
                        ) {

                            if (
                                !response.isSuccessful &&
                                _binding != null
                            ) {

                                toast(
                                    "Gagal memperbarui checklist " +
                                            "(HTTP ${response.code()})"
                                )

                                loadChecklist()
                            }
                        }

                        override fun onFailure(
                            call: Call<List<ItineraryItem>>,
                            t: Throwable
                        ) {

                            if (_binding != null) {

                                toast(
                                    "Koneksi gagal memperbarui checklist"
                                )

                                loadChecklist()
                            }
                        }
                    })
            }

            // DELETE CHECKLIST

            deleteButton.setOnClickListener {

                deleteChecklistItem(item)
            }
        }
    }

    // ===============================
    // MENGHAPUS CHECKLIST
    // ===============================

    private fun deleteChecklistItem(item: ItineraryItem) {

        val itemId = item.id ?: return

        SupabaseClient.itineraryApi
            .deleteItineraryItem(id = "eq.$itemId")
            .enqueue(object : Callback<Void> {

                override fun onResponse(
                    call: Call<Void>,
                    response: Response<Void>
                ) {

                    if (_binding == null) return

                    if (response.isSuccessful) {

                        loadChecklist()

                    } else {

                        toast(
                            "Gagal menghapus item " +
                                    "(HTTP ${response.code()})"
                        )
                    }
                }

                override fun onFailure(
                    call: Call<Void>,
                    t: Throwable
                ) {

                    if (_binding != null) {

                        toast("Koneksi gagal menghapus item")
                    }
                }
            })
    }

    // ===============================
    // MEMUAT TRAVEL PLAN
    // ===============================

    private fun loadTravelPlans() {

        SupabaseClient.travelPlanApi
            .getTravelPlans()
            .enqueue(object : Callback<List<TravelPlan>> {

                override fun onResponse(
                    call: Call<List<TravelPlan>>,
                    response: Response<List<TravelPlan>>
                ) {

                    if (_binding == null) return

                    if (response.isSuccessful) {

                        travelInfoList.clear()

                        response.body().orEmpty().forEach { plan ->

                            val row = HashMap<String, String>()

                            row["planId"] = plan.id.orEmpty()

                            row["title"] =
                                "${plan.title} - ${plan.destination}"

                            row["desc"] =
                                "${plan.startDate} sampai ${plan.endDate}\n" +
                                        plan.notes.orEmpty()

                            travelInfoList.add(row)
                        }

                        simpleAdapter.notifyDataSetChanged()

                    } else {

                        toast(
                            "Gagal mengambil Travel Plan " +
                                    "(HTTP ${response.code()})"
                        )
                    }
                }

                override fun onFailure(
                    call: Call<List<TravelPlan>>,
                    t: Throwable
                ) {

                    if (_binding != null) {

                        toast(
                            "Gagal memuat data Travel Plan: ${t.message}"
                        )
                    }
                }
            })
    }

    // ===============================
    // TOAST
    // ===============================

    private fun toast(message: String) {

        Toast.makeText(
            requireContext(),
            message,
            Toast.LENGTH_LONG
        ).show()
    }

    override fun onDestroyView() {

        super.onDestroyView()

        _binding = null
    }
}