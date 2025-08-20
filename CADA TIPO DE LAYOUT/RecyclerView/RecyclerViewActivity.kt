class RecyclerViewActivity : AppCompatActivity() {

    private val itens = List(20) { "Item ${it + 1}" } // Lista de exemplo

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_recycler)

        val recycler = findViewById<RecyclerView>(R.id.recyclerView)
        recycler.layoutManager = LinearLayoutManager(this) // Lista vertical
        recycler.adapter = object : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

            // Cria o ViewHolder
            override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
                object : RecyclerView.ViewHolder(
                    layoutInflater.inflate(R.layout.item_recycler, parent, false)
                ) {}

            // Preenche cada item da lista
            override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
                holder.itemView.findViewById<TextView>(R.id.textItem).text = itens[position]
            }

            override fun getItemCount() = itens.size
        }
    }
}
