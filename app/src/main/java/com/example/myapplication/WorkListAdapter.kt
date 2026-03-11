package com.example.myapplication

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.databinding.ItemTarefaBinding

/**
 * Conecta a lista [dataSource] às linhas do RecyclerView.
 * A lista é mutável de propósito: itens são adicionados e o estado de conclusão
 * é alterado no mesmo objeto para não recriar dados desnecessariamente.
 */
class WorkListAdapter(
    private val dataSource: MutableList<WorkItem>
) : RecyclerView.Adapter<WorkListAdapter.RowHolder>() {

    fun addItem(item: WorkItem) {
        dataSource.add(item)
        notifyItemInserted(dataSource.size - 1)
    }

    override fun getItemCount(): Int = dataSource.size

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RowHolder {
        val rowBinding = ItemTarefaBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return RowHolder(rowBinding)
    }

    override fun onBindViewHolder(holder: RowHolder, position: Int) {
        val item = dataSource[position]
        bindRow(holder, item, position)
    }

    /**
     * Atribui os dados do item à view e registra o clique para conclusão.
     * Cores e estado do botão refletem [item.isDone] para feedback visual imediato.
     */
    private fun bindRow(holder: RowHolder, item: WorkItem, position: Int) {
        with(holder.binding) {
            labelTitle.text = item.heading
            labelDescription.text = item.details
            refreshStatusUi(this, item)
            actionComplete.setOnClickListener { completeItemAt(position) }
        }
    }

    private fun refreshStatusUi(binding: ItemTarefaBinding, item: WorkItem) {
        if (item.isDone) {
            binding.labelStatus.text = "✅ Concluída"
            binding.labelStatus.setTextColor(Color.parseColor("#4CAF50"))
            binding.actionComplete.isEnabled = false
            binding.actionComplete.alpha = 0.4f
        } else {
            binding.labelStatus.text = "⏳ Pendente"
            binding.labelStatus.setTextColor(Color.parseColor("#FF9800"))
            binding.actionComplete.isEnabled = true
            binding.actionComplete.alpha = 1f
        }
    }

    private fun completeItemAt(index: Int) {
        dataSource[index].isDone = true
        notifyItemChanged(index)
    }

    inner class RowHolder(val binding: ItemTarefaBinding) :
        RecyclerView.ViewHolder(binding.root)
}
