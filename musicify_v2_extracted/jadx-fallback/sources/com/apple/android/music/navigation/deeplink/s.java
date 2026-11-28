package com.apple.android.music.navigation.deeplink;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s implements p308oi.r {
    @Override // p308oi.r
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, java.lang.Object r4) {
            r0 = this;
            android.net.Uri r1 = (android.net.Uri) r1
            java.util.Map r2 = (java.util.Map) r2
            java.lang.String r3 = (java.lang.String) r3
            android.os.Bundle r4 = (android.os.Bundle) r4
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "bundle"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "i"
            java.lang.String r0 = r1.getQueryParameter(r0)
            if (r0 == 0) goto L24
            java.lang.String r1 = "highlightItemId"
            r4.putString(r1, r0)
        L24:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
