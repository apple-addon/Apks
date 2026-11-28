package com.apple.mediaservices.amsuikit.pageview.webcontainer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u001a\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H\u0002¨\u0006\u0006"}, d2 = {"loadResourcesAsString", "", "context", "Landroid/content/Context;", "id", "", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class WebContainerScriptsKt {
    public static final /* synthetic */ java.lang.String access$loadResourcesAsString(android.content.Context r0, int r1) {
            java.lang.String r0 = loadResourcesAsString(r0, r1)
            return r0
    }

    private static final java.lang.String loadResourcesAsString(android.content.Context r1, int r2) {
            android.content.res.Resources r1 = r1.getResources()
            java.io.InputStream r1 = r1.openRawResource(r2)
            java.lang.String r2 = "openRawResource(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            java.nio.charset.Charset r2 = Gj.C1150b.f5517b
            java.io.InputStreamReader r0 = new java.io.InputStreamReader
            r0.<init>(r1, r2)
            java.io.BufferedReader r1 = new java.io.BufferedReader
            r2 = 8192(0x2000, float:1.148E-41)
            r1.<init>(r0, r2)
            java.lang.String r2 = com.apple.android.music.library3.librarypin.p.n(r1)     // Catch: java.lang.Throwable -> L23
            r1.close()
            return r2
        L23:
            r2 = move-exception
            throw r2     // Catch: java.lang.Throwable -> L25
        L25:
            r0 = move-exception
            Bd.c.g(r1, r2)
            throw r0
    }
}
