package com.example.myapplication

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myapplication.databinding.ActivityMainBinding

/**
 * Tela principal: formulário de nova tarefa e lista rolável de itens.
 * O binding é inflado uma única vez; a coleção em memória persiste durante o ciclo de vida.
 */
class MainActivity : AppCompatActivity() {

    private lateinit var screenBinding: ActivityMainBinding
    private lateinit var workListAdapter: WorkListAdapter
    private val workItems = mutableListOf<WorkItem>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        screenBinding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(screenBinding.root)

        setupList()
        screenBinding.actionAddTask.setOnClickListener { submitTask() }
    }

    /**
     * Inicializa o RecyclerView com layout linear e o adaptador que consome [workItems].
     */
    private fun setupList() {
        workListAdapter = WorkListAdapter(workItems)
        screenBinding.recyclerTasks.layoutManager = LinearLayoutManager(this)
        screenBinding.recyclerTasks.adapter = workListAdapter
    }

    /**
     * Obtém os valores dos campos, exige título não vazio e, se válido,
     * insere o item na lista e limpa os campos. Garante que todo item tenha identificação.
     */
    private fun submitTask() {
        val heading = screenBinding.fieldTaskName.text.toString().trim()
        val details = screenBinding.fieldTaskDescription.text.toString().trim()

        if (heading.isEmpty()) {
            Toast.makeText(this, getString(R.string.message_require_title), Toast.LENGTH_SHORT).show()
            return
        }

        workListAdapter.addItem(WorkItem(heading = heading, details = details))
        screenBinding.fieldTaskName.text.clear()
        screenBinding.fieldTaskDescription.text.clear()
    }
}
