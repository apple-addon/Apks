package G7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends android.webkit.WebChromeClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ G7.e f5077a;

    public c(G7.e r1) {
            r0 = this;
            r0.f5077a = r1
            r0.<init>()
            return
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(android.webkit.ConsoleMessage r2) {
            r1 = this;
            G7.e r1 = r1.f5077a
            java.lang.String r0 = r1.f5079a
            r2.message()
            r2.lineNumber()
            r2.sourceId()
            android.webkit.WebChromeClient r1 = r1.f5080b
            if (r1 == 0) goto L14
            r1.onConsoleMessage(r2)
        L14:
            r1 = 1
            return r1
    }
}
