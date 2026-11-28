package com.apple.android.music.navigation.deeplink;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l implements p308oi.r {
    @Override // p308oi.r
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3, java.lang.Object r4, java.lang.Object r5) {
            r1 = this;
            android.net.Uri r2 = (android.net.Uri) r2
            java.util.Map r3 = (java.util.Map) r3
            java.lang.String r4 = (java.lang.String) r4
            android.os.Bundle r5 = (android.os.Bundle) r5
            java.lang.String r1 = "uri"
            kotlin.jvm.internal.l.g(r2, r1)
            java.lang.String r1 = "captures"
            kotlin.jvm.internal.l.g(r3, r1)
            java.lang.String r1 = "bundle"
            kotlin.jvm.internal.l.g(r5, r1)
            java.lang.String r1 = "username"
            java.lang.String r0 = r2.getLastPathSegment()
            r5.putString(r1, r0)
            com.apple.android.music.navigation.deeplink.t r1 = com.apple.android.music.navigation.deeplink.x.f45639b
            r1.invoke(r2, r3, r4, r5)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
