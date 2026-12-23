package com.example.fragmentlearn.presentation.settings

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.Button
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SettingsScreen( navigateDestination:()-> Unit){

    var checked by remember { mutableStateOf(false) }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding()
    ) {

        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Уведомление",
                fontSize = 18.sp,
            )

            Spacer(
                modifier = Modifier.weight(1f)
            )

            Switch(
                checked = checked,
                onCheckedChange = { checked = it }
            )

        }

        Text(
            text = "Значение осхраняется где то дададада",
            modifier = Modifier.padding(12.dp),
            fontSize = 12.sp
        )


        Button(
            onClick = navigateDestination

        ) {
            Text("Нажми")

        }

    }
}
