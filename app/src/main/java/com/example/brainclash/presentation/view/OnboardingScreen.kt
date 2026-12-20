package com.example.brainclash.presentation.view


import android.R.attr.fontWeight
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.uikit.R
import com.example.brainclash.data.SessionManager
import com.example.uikit.DryButton
import com.example.uikit.DryPagination
import com.example.uikit.PinkText
import com.example.uikit.Poppins


private data class pagerClass(
    val image: Int,
    val text: String,
    val text2: String
)
@Composable
fun OnboardingScreen(controller: NavController, sessionManager: SessionManager){

    val pager = listOf(
        pagerClass(
            image = R.drawable.on1,
            text = "Get Paid! Playing\nVideo Game",
            text2 = "Earn points and real cash when\nyou win a battle with no delay in\ncashing out"
        ),

        pagerClass(
            image = R.drawable.on2,
            text = "Schedule Games\nWith Friends ",
            text2 = "Easily create an upcoming\nevent and get ready for battle.\nYeah! real combat fella."
        ),
        pagerClass(
            image = R.drawable.on3,
            text = "Text, Audio and\nVideo Chat",
            text2 = "Intuitive real life experience on\nmobile. Chat with fellow gamers\nbefore and after combat for\nfree!"
        )
    )

    val finish: () -> Unit = {
        sessionManager.setOnboardingShow()
        controller.navigate("RegisterScreen"){
            popUpTo("OnBoarding") {inclusive = true  }
        }

    }

    val pagerState = rememberPagerState(pageCount = {pager.size})
    Column(Modifier
        .fillMaxSize()
        .background(Color.White)
        .padding(top = 100.dp, bottom = 28.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween)
    {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxWidth()

        ) { list->
            val page = pager[list]
            Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally)
            {
                Image(
                    painter = painterResource(page.image),
                    contentDescription = null,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.padding(start = 30.dp).fillMaxWidth().align(Alignment.End).aspectRatio(1.3f)

                )

                Spacer(Modifier.height(10.dp))


                Text(text = page.text,
                    color = PinkText,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.ExtraBold,
                    lineHeight = 45.sp,
                    textAlign = TextAlign.Center,
                    fontFamily = Poppins
                )

                Spacer(Modifier.height(40.dp))

                Text(text = page.text2,
                    color = Color.Black,
                    fontSize = 18.sp,
                    lineHeight = 22.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 25.dp),
                    fontFamily = Poppins
                )
            }


        }

        Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally)
        {

            Box(Modifier.fillMaxWidth().padding(horizontal = 48.dp),contentAlignment = Alignment.Center) {

                if (pagerState.currentPage == pager.lastIndex) {
                    DryButton(
                        onClick = { finish() },
                        text = "Let’s Combat!"
                    )

                } else {
                    Text(
                        "Skip", fontSize = 16.sp,
                        color = PinkText, fontWeight = FontWeight.ExtraBold,
                        textDecoration = TextDecoration.Underline,
                        modifier = Modifier.clickable(onClick = { finish() })
                    )
                }
            }


            Spacer(Modifier.height(75.dp))

            DryPagination(
                totalPages = pager.size,
                currentPages = pagerState.currentPage
            )
        }

    }

}
