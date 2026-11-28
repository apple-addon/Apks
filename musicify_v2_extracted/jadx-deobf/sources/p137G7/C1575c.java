package p137G7;

import android.webkit.ConsoleMessage;
import android.webkit.WebChromeClient;

/* JADX INFO: renamed from: G7.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1575c extends WebChromeClient {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1577e f5115a;

    public C1575c(C1577e c1577e) {
        this.f5115a = c1577e;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        C1577e c1577e = this.f5115a;
        String str = c1577e.f5117a;
        consoleMessage.message();
        consoleMessage.lineNumber();
        consoleMessage.sourceId();
        WebChromeClient webChromeClient = c1577e.f5118b;
        if (webChromeClient == null) {
            return true;
        }
        webChromeClient.onConsoleMessage(consoleMessage);
        return true;
    }
}
