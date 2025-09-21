package com.example.cuenta

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cuenta.ui.theme.CuentaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Boleta()
        }
    }
}
@Composable
fun Boleta(){
    var montoTotal by rememberSaveable { mutableStateOf("") }
    var personas by rememberSaveable { mutableStateOf("1") }
    var Porcentajepropina by rememberSaveable { mutableStateOf(10) }


    val cuentaDouble = montoTotal.toDoubleOrNull() ?: 0.0
    val propina = cuentaDouble * Porcentajepropina / 100
    val total = cuentaDouble + propina
    val personasInt = personas.toIntOrNull() ?: 1
    val individual = if (personasInt > 0) total / personasInt else 0.0

    Column (
        modifier = Modifier
            .fillMaxSize()


    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
                .background(Color.Yellow),
            contentAlignment = Alignment.Center

        ) {
            Text(
                text = "Boleta Electronica",
                color = (Color.Black),
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold
            )
        }
        Spacer(modifier = Modifier.height(20.dp))


        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally

        ) {
            //MONTO DE LA CUENTA
            Text(
                text = "Cuenta",
                fontSize = 15.sp,
                modifier = Modifier.padding(end = 225.dp, top = 10.dp),
                fontWeight = FontWeight.Bold

            )
            OutlinedTextField(
                value = montoTotal,
                onValueChange = { montoTotal = it },
                placeholder = { Text("Monto a pagar") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            Spacer(modifier = Modifier.height(20.dp))

            //SELECCION DE LA PROPINA
            Text(
                text = "SELECCIONE EL PORCENTAJE DE PROPINA",
            )
            Row (
                horizontalArrangement = Arrangement.SpaceEvenly,
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
            ){
                listOf(5, 10, 15, 20).forEach { porcentaje ->
                    Button(
                        onClick = {Porcentajepropina = porcentaje},
                        colors = ButtonDefaults.buttonColors(
                            if (Porcentajepropina == porcentaje) MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.secondary
                        )
                    ) {
                        Text(
                            text = "$porcentaje%"
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(20.dp))
            //nro de Personas que dividen la cuenta
            Text(
                text = "Cuenta dividida",
                fontSize = 15.sp,
                modifier = Modifier.padding(end = 180.dp, top = 10.dp),
                fontWeight = FontWeight.Bold

            )
            OutlinedTextField(
                value = personas,
                onValueChange = { personas = it },
                placeholder = { Text("Nro de Personas") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)

            )
            Spacer(modifier = Modifier.height(20.dp))
            //Resultados
            Card (
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                shape = RoundedCornerShape(1.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.Yellow
                )
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(
                        text = "RESULTADO",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = Color.Black,
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Propina: s/. $propina"
                    )
                    Text(
                        text = "Total a pagar: s/. $total"
                    )
                    Text(
                        text = "Por persona: s/. $individual"
                    )

                }
            }



        }

    }


}



@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Boleta()

}