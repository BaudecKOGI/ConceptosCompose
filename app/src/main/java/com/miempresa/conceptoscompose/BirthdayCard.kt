package com.miempresa.conceptoscompose

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun BirthdayGreeting(message: String, from: String, modifier: Modifier = Modifier) {
    // Organizamos los elementos en una Columna
    Column(
        verticalArrangement = Arrangement.Center,
        modifier = modifier.padding(8.dp)
    ) {
        // Primer elemento de texto (El mensaje)
        Text(
            text = message,
            fontSize = 90.sp, // Cambiamos el tamaño de la fuente
            lineHeight = 116.sp,
            textAlign = TextAlign.Center
        )
        // Segundo elemento de texto (De parte de quién)
        Text(
            text = from,
            fontSize = 36.sp, // Cambiamos el tamaño de la fuente
            modifier = Modifier
                .padding(16.dp)
                .align(alignment = Alignment.End) // Alineación al final
        )
    }
}
