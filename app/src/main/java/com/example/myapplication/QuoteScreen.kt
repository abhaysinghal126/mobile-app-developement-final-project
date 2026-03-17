package com.example.myapplication

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp

@Composable
fun QuoteScreen(viewModel: QuoteViewModel) {

    val state = viewModel.uiState

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = stringResource(R.string.title),
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(20.dp))

        when {

            state.loading -> {
                CircularProgressIndicator()
            }

            state.error -> {
                Text(
                    text = stringResource(R.string.error_message)
                )
            }

            state.quote != null -> {

                Text(
                    text = stringResource(
                        R.string.quote_format,
                        state.quote.quote
                    )
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = stringResource(
                        R.string.author_prefix,
                        state.quote.author
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { viewModel.loadQuote() }
        ) {
            Text(
                text = stringResource(R.string.reload_button)
            )
        }
    }
}