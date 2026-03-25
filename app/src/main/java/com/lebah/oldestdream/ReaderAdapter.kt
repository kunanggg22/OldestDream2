package com.lebah.oldestdream

import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.model.GlideUrl
import com.bumptech.glide.load.model.LazyHeaders

class ReaderAdapter(private val images: List<String>) :
    RecyclerView.Adapter<ReaderAdapter.ViewHolder>() {

    class ViewHolder(val image: ImageView) : RecyclerView.ViewHolder(image)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val img = ImageView(parent.context)
        img.layoutParams = ViewGroup.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        )
        img.adjustViewBounds = true
        return ViewHolder(img)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val url = images[position]

        val headers = LazyHeaders.Builder()
            .addHeader("Referer", "https://c.shinigami.asia/")
            .build()

        val glideUrl = GlideUrl(url, headers)

        Glide.with(holder.itemView.context)
            .load(glideUrl)
            .into(holder.image)
    }

    override fun getItemCount() = images.size
}