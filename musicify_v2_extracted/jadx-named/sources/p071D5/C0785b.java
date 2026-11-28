package p071D5;

import android.os.Looper;
import android.webkit.TracingConfig;
import android.webkit.TracingController;
import android.webkit.WebView;
import java.io.OutputStream;
import java.util.concurrent.Executor;
import p049C5.C0561a;

/* JADX INFO: renamed from: D5.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0785b {
    /* JADX INFO: renamed from: a */
    public static TracingController m1443a() {
        return TracingController.getInstance();
    }

    /* JADX INFO: renamed from: b */
    public static ClassLoader m1444b() {
        return WebView.getWebViewClassLoader();
    }

    /* JADX INFO: renamed from: c */
    public static Looper m1445c(WebView webView) {
        return webView.getWebViewLooper();
    }

    /* JADX INFO: renamed from: d */
    public static boolean m1446d(TracingController tracingController) {
        return tracingController.isTracing();
    }

    /* JADX INFO: renamed from: e */
    public static void m1447e(String str) {
        WebView.setDataDirectorySuffix(str);
    }

    /* JADX INFO: renamed from: f */
    public static void m1448f(TracingController tracingController, C0561a c0561a) {
        new TracingConfig.Builder();
        throw null;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m1449g(TracingController tracingController, OutputStream outputStream, Executor executor) {
        return tracingController.stop(outputStream, executor);
    }
}
