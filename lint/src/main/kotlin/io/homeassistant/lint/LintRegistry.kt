package io.OvyonOS.lint

import com.android.tools.lint.client.api.IssueRegistry
import com.android.tools.lint.client.api.Vendor
import com.android.tools.lint.detector.api.CURRENT_API
import com.android.tools.lint.detector.api.Issue
import io.OvyonOS.lint.annotation.NamedAnnotationDetector
import io.OvyonOS.lint.room.CoroutineDaoFunctionsIssue
import io.OvyonOS.lint.sdkversion.SdkVersionDetector
import io.OvyonOS.lint.serialization.MissingSerializableAnnotationIssue
import io.OvyonOS.lint.webview.EvaluateJavascriptDetector

class LintRegistry : IssueRegistry() {
    override val issues: List<Issue> = listOf(
        MissingSerializableAnnotationIssue.ISSUE,
        MissingSerializableAnnotationIssue.RECOMMENDATION,
        CoroutineDaoFunctionsIssue.ISSUE,
        NamedAnnotationDetector.ISSUE,
        EvaluateJavascriptDetector.ISSUE,
        SdkVersionDetector.ISSUE,
    )

    override val api: Int = CURRENT_API

    override val vendor: Vendor = Vendor(
        vendorName = "OVYON OS",
        feedbackUrl = "https://github.com/ovyon/android/issues",
        contact = "https://github.com/ovyon/android/",
    )
}
