package com.ajay.interviewprepapp

import android.os.Bundle
import androidx.annotation.StyleRes
import androidx.fragment.app.Fragment
import androidx.test.core.app.ActivityScenario

inline fun <reified T : Fragment> launchFragmentInHiltContainer(
    fragmentArgs: Bundle? = null,
    @StyleRes themeResId: Int = R.style.Theme_InterviewPrepApp,
    crossinline action: T.() -> Unit = {}
) {
    ActivityScenario.launch(HiltTestActivity::class.java)
        .onActivity { activity ->
            activity.setTheme(themeResId)

            val fragment = activity.supportFragmentManager.fragmentFactory
                .instantiate(
                    checkNotNull(T::class.java.classLoader),
                    T::class.java.name
                )
                .apply { arguments = fragmentArgs }

            activity.supportFragmentManager.beginTransaction()
                .add(android.R.id.content, fragment, null)
                .commitNow()

            (fragment as T).action()
        }
}
