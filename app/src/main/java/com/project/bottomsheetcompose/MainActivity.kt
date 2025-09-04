package com.project.bottomsheetcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ReportFragment.Companion.reportFragment
import com.project.bottomsheetcompose.ui.theme.BottomSheetComposeTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            BottomSheetComposeTheme {
                val sheetState = rememberStandardBottomSheetState(
                    initialValue = SheetValue.Hidden,   // ✅ start hidden
                    skipHiddenState = false, // allow hiding
                )
                val scaffoldState = rememberBottomSheetScaffoldState(
                    bottomSheetState = sheetState
                )
                val scope = rememberCoroutineScope()

                BottomSheetScaffold(
                    scaffoldState = scaffoldState,
                    sheetContent = {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(300.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = "Bottom sheet", fontSize = 32.sp)
                        }
                    },
                    sheetContainerColor = Color.Green,
                    sheetPeekHeight = 64.dp
                ) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        contentAlignment = Alignment.Center
                    ) {
                        Button(onClick = {
                            scope.launch {
                                val sheet = scaffoldState.bottomSheetState
                                when (sheet.currentValue) {
                                    SheetValue.Hidden,
                                    SheetValue.PartiallyExpanded -> {
                                        sheet.expand()   // 👈 expand from hidden or peek
                                    }
                                    SheetValue.Expanded -> {
                                        sheet.partialExpand() // 👈 collapse back to peek
                                    }
                                }
                            }
                        }) {
                            Text("Toggle sheet")
                        }

                    }
                }
            }
        }
    }
}
