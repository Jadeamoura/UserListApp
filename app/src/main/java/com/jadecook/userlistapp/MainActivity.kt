package com.example.userlistapp

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.android.volley.Request
import com.android.volley.toolbox.JsonArrayRequest
import com.android.volley.toolbox.Volley
import com.example.userlistapp.databinding.ActivityMainBinding
import org.json.JSONException

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: UserAdapter

    private val endpoint = "https://jsonplaceholder.typicode.com/users"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = UserAdapter(mutableListOf())
        binding.rvUsers.layoutManager = LinearLayoutManager(this)
        binding.rvUsers.adapter = adapter

        binding.btnFetch.setOnClickListener {
            fetchUsers()
        }
    }

    private fun fetchUsers() {
        binding.progress.visibility = View.VISIBLE

        val queue = Volley.newRequestQueue(this)
        val request = JsonArrayRequest(
            Request.Method.GET, endpoint, null,
            { response ->
                try {
                    val users = mutableListOf<User>()
                    for (i in 0 until response.length()) {
                        val obj = response.getJSONObject(i)
                        val name = obj.optString("name")
                        val email = obj.optString("email")
                        val phone = obj.optString("phone")
                        users.add(User(name, email, phone))
                    }
                    adapter.setData(users)
                } catch (e: JSONException) {
                    Toast.makeText(this, "Failed to parse data.", Toast.LENGTH_SHORT).show()
                } finally {
                    binding.progress.visibility = View.GONE
                }
            },
            { error ->
                binding.progress.visibility = View.GONE
                Toast.makeText(this, "Failed to fetch data.", Toast.LENGTH_SHORT).show()
            }
        )

        queue.add(request)
    }
}
