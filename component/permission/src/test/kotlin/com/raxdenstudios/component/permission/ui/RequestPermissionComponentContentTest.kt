package com.raxdenstudios.component.permission.ui

import android.content.Context
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.core.app.ApplicationProvider
import com.raxdenstudios.commons.android.compose.model.StringResource
import com.raxdenstudios.commons.permissions.model.Permission
import com.raxdenstudios.component.permission.R
import com.raxdenstudios.component.permission.ui.model.RequestPermissionModel
import com.raxdenstudios.platform.ui.ScreenState
import io.mockk.mockk
import io.mockk.verify
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [33])
internal class RequestPermissionComponentContentTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private val context: Context = ApplicationProvider.getApplicationContext()
    private val viewModel: RequestPermissionComponentViewModel = mockk(relaxed = true)
    private val screenState: ScreenState = mockk(relaxed = true)

    private val uiState = RequestPermissionComponentUIState(
        model = RequestPermissionModel(
            reason = StringResource.ResourceId(R.string.component_permission_generic_title),
            reasonDescription = StringResource.ResourceId(R.string.component_permission_generic_description),
            acceptLabel = StringResource.ResourceId(R.string.component_permission_generic_accept),
            deniedLabel = StringResource.ResourceId(R.string.component_permission_generic_denied),
        ),
    )

    private lateinit var component: RequestPermissionComponent

    @Before
    fun setUp() {
        component = RequestPermissionComponent(
            screenState = screenState,
            arguments = RequestPermissionComponent.Arguments(permission = Permission.Camera),
            viewModel = viewModel,
        )
    }

    @Test
    fun `Given a ui state with model When content is rendered Then title message and labels are displayed`() {
        composeTestRule.setContent { component.Content(uiState) }

        listOf(
            R.string.component_permission_generic_title,
            R.string.component_permission_generic_description,
            R.string.component_permission_generic_accept,
            R.string.component_permission_generic_denied,
        ).forEach { composeTestRule.onNodeWithText(context.getString(it)).assertIsDisplayed() }
    }

    @Test
    fun `Given rendered dialog When accept is clicked Then OnRationaleAccepted is dispatched`() {
        composeTestRule.setContent { component.Content(uiState) }

        composeTestRule
            .onNodeWithText(context.getString(R.string.component_permission_generic_accept))
            .performClick()

        verify { viewModel.onAction(RequestPermissionComponentAction.OnRationaleAccepted) }
    }

    @Test
    fun `Given rendered dialog When denied is clicked Then OnRationaleDismissed is dispatched`() {
        composeTestRule.setContent { component.Content(uiState) }

        composeTestRule
            .onNodeWithText(context.getString(R.string.component_permission_generic_denied))
            .performClick()

        verify { viewModel.onAction(RequestPermissionComponentAction.OnRationaleDismissed) }
    }
}
