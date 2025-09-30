package me.anisjamadar.imageloadingissues

import android.annotation.SuppressLint
import android.graphics.BitmapFactory
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@SuppressLint("LocalContextResourcesRead")
@Composable
fun NextScreen() {
    Scaffold(
        modifier = Modifier.fillMaxSize())
    { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding),
            verticalArrangement = Arrangement.spacedBy(
                space = 15.dp
            ),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            val context = LocalContext.current
            val options = BitmapFactory.Options()
            options.inMutable = true
            options.inBitmap = (context.applicationContext as? MainApplication)?.getBitmapFromPool(400, 711)
            val next = BitmapFactory.decodeResource(context.resources, R.drawable.next, options)

            Image(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(400.dp),
                bitmap = next.asImageBitmap(),
                contentDescription = null
            )
        }
    }
}