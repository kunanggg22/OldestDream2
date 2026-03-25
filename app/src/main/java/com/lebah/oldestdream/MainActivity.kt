package com.lebah.oldestdream
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recycler = findViewById<RecyclerView>(R.id.recyclerManga)
        recycler.layoutManager = LinearLayoutManager(this)

        // DATA DUMMY (biar gampang test dulu)
        // Hallooooo ini testing pushhhhh
        val mangas = listOf(
            Comic("Solo Leveling", "dummy", "https://via.placeholder.com/150"),
            Comic("Naruto", "dummy", "https://via.placeholder.com/150")
        )

        recycler.adapter = MangaAdapter(mangas) {

            lifecycleScope.launch {
                val repo = MangaRepository()

                val images = repo.getChapterImages(
                    "f49576c7-c091-4435-9bac-570cda93df50"
                )

                val intent = Intent(this@MainActivity, ReaderActivity::class.java)
                intent.putStringArrayListExtra("images", ArrayList(images))
                startActivity(intent)
            }
        }
    }

    private fun onCreate(savedInstanceState: Any) {}
}