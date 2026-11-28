package G7;

import android.webkit.ConsoleMessage;
import android.webkit.WebChromeClient;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends WebChromeClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f5077a;

    public c(e eVar) {
        this.f5077a = eVar;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        e eVar = this.f5077a;
        String str = eVar.f5079a;
        consoleMessage.message();
        consoleMessage.lineNumber();
        consoleMessage.sourceId();
        WebChromeClient webChromeClient = eVar.f5080b;
        if (webChromeClient == null) {
            return true;
        }
        webChromeClient.onConsoleMessage(consoleMessage);
        return true;
    }
}
