package br.com.eteczl.atvdandroid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.com.eteczl.atvdandroid.ui.theme.AtvdAndroidTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            AtvdAndroidTheme {
                ListaDeCompras()
            }
        }
    }
}

@Composable
fun ListaDeCompras() {
    // Lista fixa de compras (bem simples)
    val lista = listOf(
        "Arroz",
        "Feijão",
        "Macarrão",
        "Tomate",
        "Leite",
        "Café",
        "Pão",
        "Manteiga",
        "Ovos",
        "Frutas"
    )

    Column(modifier = Modifier.padding(16.dp)) {
        Text(
            text = "🛒 Lista de Compras",
            fontSize = 22.sp,
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Usando LazyColumn em vez de Column (mais certo para listas)
        LazyColumn {
            items(lista) { item ->
                Text(
                    text = "• $item",
                    fontSize = 18.sp,
                    modifier = Modifier.padding(4.dp)
                )
            }
        }
    }
}
