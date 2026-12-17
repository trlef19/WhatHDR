package com.app.whathdr

import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.compose.LocalActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ButtonGroup
import androidx.compose.material3.ButtonGroupDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.MaterialTheme.shapes
import androidx.compose.material3.MediumTopAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedListItem
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.material3.toShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.Wallpapers
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.util.fastForEach
import androidx.graphics.shapes.RoundedPolygon
import com.app.whathdr.ui.icons.arrowBack
import com.app.whathdr.ui.icons.infoIcon
import com.app.whathdr.ui.icons.license
import com.app.whathdr.ui.icons.person
import com.app.whathdr.ui.theme.AppFonts
import com.app.whathdr.ui.theme.AppFonts.robotoFlexTopBar
import com.app.whathdr.ui.theme.MyTypography
import com.app.whathdr.ui.theme.WhatHDRTheme

class AboutActivity : androidx.activity.ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent{
            AboutScreen()
        }
    }
}

data class SocialLink(
    val icon: Int,
    val label: String,
    val url: String
)
@Composable
fun AboutScreen() {
    val context = LocalContext.current

    val [versionName, versionCode] = remember {
        try {
            val packageInfo = context.packageManager.getPackageInfo(context.packageName, PackageManager.PackageInfoFlags.of(0))
            (packageInfo.versionName ?: "1.0.0") to (packageInfo.longVersionCode.toString())
        } catch (_: Exception) {
            "1.0.0" to "1"
        }
    }

    AboutContent(
        versionName = versionName,
        versionCode = versionCode,
    )
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun AboutContent(
    versionName: String,
    versionCode: String
) {
    val socialLinks = remember {
        listOf(
            SocialLink(R.drawable.github_icon, "Github","https://github.com/trlef19"),
            SocialLink(R.drawable.matrix_icon, "Matrix","https://matrix.to/#/@lefteristrp24:matrix.org")
        )
    }
    val uriHandler = LocalUriHandler.current
    val activity = LocalActivity.current
    WhatHDRTheme {
        Scaffold(
            topBar = {
                TopAppBar(
                    colors = topAppBarColors(
                        containerColor = colorScheme.surface,
                        titleContentColor = colorScheme.onSurface,
                    ),
                    title = {
                        Text(
                            "About",
                            style = TextStyle(fontFamily = robotoFlexTopBar, fontSize = 32.sp, fontWeight = FontWeight.Bold)
                        )
                    },
                    navigationIcon = {
                        IconButton(onClick = {activity?.finish()}) {
                            Icon(arrowBack, contentDescription = null)
                        }
                    }
                )
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(24.dp))

                // App Logo Section
                Box(modifier = Modifier.size(200.dp)
                    .background(
                        colorScheme.primaryContainer,
                        remember{ RoundedPolygon(MaterialShapes.Cookie6Sided) }.toShape(0)
                    ),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_launcher_foreground),
                        contentDescription = null,
                        colorFilter = ColorFilter.tint(colorScheme.primary, BlendMode.SrcIn),
                        modifier = Modifier.size(200.dp)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "WhatHDR",
                    fontFamily = AppFonts.QuirkyGoogleSansFlex,
                    fontSize = 65.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                VersionPill(versionName, versionCode)

                Spacer(modifier = Modifier.height(32.dp))

                ButtonGroup(overflowIndicator = { menuState ->
                    ButtonGroupDefaults.OverflowIndicator(menuState = menuState)
                }) {
                    //for (i in 0 until 1)
                    socialLinks.fastForEach {
                        clickableItem(
                            { uriHandler.openUri(it.url) },
                            label = it.label,
                            icon = { Icon(painterResource(it.icon),null, Modifier.size(ButtonDefaults.SmallIconSize)) })
                    }

                }

                Spacer(modifier = Modifier.height(32.dp))

                Column {
                    SegmentedListItem(
                        modifier= Modifier.padding(2.dp),
                        leadingContent = { Icon(person,null) },
                        overlineContent = {Text("Developer")},
                        content = {Text("trlef19") },
                        shapes = ListItemDefaults.segmentedShapes(0, count = 3),
                        colors = ListItemDefaults.colors(containerColor = colorScheme.primaryContainer),
                    )

                    SegmentedListItem(
                        modifier = Modifier.padding(2.dp),
                        leadingContent = { Icon(person,null) },
                        overlineContent = {Text("License")},
                        content = {Text("GPL-3") },
                        shapes = ListItemDefaults.segmentedShapes(1, count = 3),
                        colors = ListItemDefaults.colors(containerColor = colorScheme.primaryContainer),
                    )

                    Column {
                        SegmentedListItem(
                            modifier= Modifier.padding(2.dp),
                            leadingContent = { Icon(infoIcon,null) },
                            overlineContent = {Text("Description")},
                            content = {Text("An app that informs you whenever HDR content is being played on your device.") },
                            shapes = ListItemDefaults.segmentedShapes(2, count = 3),
                            colors = ListItemDefaults.colors(containerColor = colorScheme.primaryContainer),
                        )

                    }
                }
            }
        }
    }
}

@Composable
private fun InfoCard(icon: ImageVector, label: String, value: String) {
    Surface(
        color = colorScheme.surfaceContainerLow,
        shape = shapes.large,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                icon,
                contentDescription = null,
                tint = colorScheme.primary,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(
                    text = label,
                    style = MyTypography.labelMedium,
                    color = colorScheme.onSurfaceVariant
                )
                Text(
                    text = value,
                    style = MyTypography.bodyLarge,
                    color = colorScheme.onSurface
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun VersionPill(versionName: String, versionCode: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .clip(CircleShape)
            .background(colorScheme.secondaryContainer)
            .padding(horizontal = 10.dp, vertical = 6.dp)
    ) {
        Text(
            text = "v$versionName",
            modifier = Modifier.padding(horizontal = 12.dp),
            style = MyTypography.labelLarge,
            fontSize = 18.sp
        )
        Surface(
            color = colorScheme.secondary,
            shape = remember { RoundedPolygon(MaterialShapes.Clover8Leaf) }.toShape(0)
        ) {
            Text(
                text = versionCode,
                modifier = Modifier.padding(horizontal = 15.dp, vertical = 9.dp),
                style = MyTypography.labelSmall,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Preview(wallpaper = Wallpapers.GREEN_DOMINATED_EXAMPLE)
@Composable
private fun AboutScreenPreview() {
    AboutContent(
        versionName = "0.0.0",
        versionCode = "0"
    )
}
