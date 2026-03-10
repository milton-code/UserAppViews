package com.example.userappviews.ui.homeScreen

import androidx.fragment.app.viewModels
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.userappviews.R
import com.example.userappviews.databinding.FragmentHomeScreenBinding
import com.example.userappviews.ui.AppViewModelProvider

class HomeScreenFragment : Fragment(R.layout.fragment_home_screen) {

    private var _binding: FragmentHomeScreenBinding? = null
    private val binding get() = _binding!!

    // El ViewModel se encarga de la lógica de red
    private val viewModel by viewModels<HomeScreenViewModel>{AppViewModelProvider.Factory}


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentHomeScreenBinding.bind(view)

        val userAdapter = UserListAdapter()

        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = userAdapter
        }

        // Observamos los cambios en el LiveData del ViewModel
        viewModel.users.observe(viewLifecycleOwner) { userList ->
            userAdapter.updateList(userList)
        }

        // Disparamos la carga de datos
        viewModel.fetchUsers()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}