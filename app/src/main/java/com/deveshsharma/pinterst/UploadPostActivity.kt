package com.deveshsharma.pinterst

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.cloudinary.android.MediaManager
import com.deveshsharma.pinterst.ui.components.GradientButton
import com.deveshsharma.pinterst.ui.theme.AppBlack
import com.deveshsharma.pinterst.ui.theme.AppWhite
import com.deveshsharma.pinterst.ui.theme.PinterstTheme
import com.cloudinary.android.callback.ErrorInfo
import com.cloudinary.android.callback.UploadCallback
import androidx.core.net.toUri
import com.deveshsharma.pinterst.data.model.Post
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore


class UploadPostActivity : ComponentActivity() {
    private val cloudName = "dksqeudf6"
    val api_key = "738194456112328"
    val api_secret = "mNyHcNgEkFFknk-5BcW-XxPGavA"
    var config: HashMap<String, String> = HashMap()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        config["cloud_name"] = cloudName
        config["api_key"] = api_key
        config["api_secret"] = api_secret
        try {
            MediaManager.init(this, config)
        } catch (e: Exception) {
            Log.d("UPLOAD", "Error: ${e.message}")
        }

        setContent {
            val imageUri = intent.getStringExtra("image_uri")

            Log.d("UPLOAD", "$imageUri")

            PinterstTheme {
                UploadScreen(
                    imageUri = imageUri,
                    onBack = { finish() },
                    onUpload = { uri ->
                        if (uri != null) {
                            uploadToCloudinary(uri)
                        }
                    }
                )
            }
        }
    }

    fun uploadToCloudinary(uriString: String) {
        val uri = uriString.toUri()
        MediaManager.get().upload(uri).unsigned("pinora").callback(object : UploadCallback {
            override fun onSuccess(requestId: String?, resultData: MutableMap<Any?, Any?>?) {
                Toast.makeText(applicationContext, "Task successful", Toast.LENGTH_SHORT).show()
                Log.d("Data", "$requestId $resultData")
                val db = Firebase.firestore.collection("posts")
                db.add(
                    Post(
                        imageUrl = resultData?.get("secure_url").toString(),
                        email = Firebase.auth.currentUser?.email,
                        userImage = Firebase.auth.currentUser?.photoUrl.toString()
                    )
                )
            }

            override fun onProgress(requestId: String?, bytes: Long, totalBytes: Long) {

            }

            override fun onReschedule(requestId: String?, error: ErrorInfo?) {

            }

            override fun onError(requestId: String?, error: ErrorInfo?) {

                Toast.makeText(applicationContext, "Task Not successful" + error, Toast.LENGTH_SHORT).show()
            }

            override fun onStart(requestId: String?) {
                Toast.makeText(applicationContext, "Start", Toast.LENGTH_SHORT).show()
            }
        }).dispatch()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UploadScreen(
    imageUri: String?,
    onBack: () -> Unit,
    onUpload: (String?) -> Unit
) {

    val scrollState = rememberScrollState()
    var loading by rememberSaveable { mutableStateOf(false) }
    Log.d("UPLOAD", "$imageUri")

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "New Post",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = AppWhite
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBackIosNew,
                            contentDescription = "Back",
                            tint = AppWhite
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = AppBlack
                )
            )
        },
        containerColor = AppBlack
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(scrollState)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            // Image Preview
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.8f)
                    .background(com.deveshsharma.pinterst.ui.theme.LightDark),
                contentAlignment = Alignment.Center
            ) {
                if (imageUri != null) {
                    AsyncImage(
                        model = imageUri,
                        contentDescription = "Selected Image",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                } else {
                    Text(text = "No image selected", color = AppWhite.copy(alpha = 0.5f))
                }
            }

            // Upload Button
            GradientButton(
                label = "Upload Image",
                onClick = { onUpload(imageUri ) }
            )
            
            Spacer(modifier = Modifier.height(20.dp))
        }
        if (loading) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "Uploading...")
            }
        }
    }
}
