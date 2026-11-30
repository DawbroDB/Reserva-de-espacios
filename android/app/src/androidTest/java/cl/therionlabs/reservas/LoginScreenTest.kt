package cl.therionlabs.reservas

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import cl.therionlabs.reservas.ui.screens.LoginScreen
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class LoginScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun testLoginScreenUIElements() {
        composeTestRule.setContent {
            LoginScreen(onIngreso = {})
        }

        // Verificar que los textos principales de la pantalla de login son visibles
        composeTestRule.onNodeWithText("THERIONLABS").assertIsDisplayed()
        composeTestRule.onNodeWithText("Reserva de Salas").assertIsDisplayed()
        composeTestRule.onNodeWithText("Correo corporativo").assertIsDisplayed()
        composeTestRule.onNodeWithText("Contraseña").assertIsDisplayed()
        composeTestRule.onNodeWithText("Ingresar").assertIsDisplayed()
    }

    @Test
    fun testLoginInputFields() {
        composeTestRule.setContent {
            LoginScreen(onIngreso = {})
        }

        // Escribir correo y contraseña en los campos
        composeTestRule.onNodeWithText("Correo corporativo").performTextInput("relator1@therionlabs.cl")
        composeTestRule.onNodeWithText("Contraseña").performTextInput("demo1234")

        // Verificar que el texto ingresado se muestra correctamente en los campos
        composeTestRule.onNodeWithText("relator1@therionlabs.cl").assertIsDisplayed()
    }
}
