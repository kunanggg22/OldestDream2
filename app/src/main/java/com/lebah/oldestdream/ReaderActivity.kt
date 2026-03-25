package com.lebah.oldestdream
class ReaderActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_reader)

        val recycler = findViewById<RecyclerView>(R.id.recyclerReader)
        recycler.layoutManager = LinearLayoutManager(this)

        val images = intent.getStringArrayListExtra("images") ?: arrayListOf()

        recycler.adapter = ReaderAdapter(images)
    }
}