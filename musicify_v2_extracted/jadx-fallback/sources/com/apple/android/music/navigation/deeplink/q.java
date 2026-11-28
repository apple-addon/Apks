package com.apple.android.music.navigation.deeplink;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q implements p308oi.r {
    @Override // p308oi.r
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, java.lang.Object r4) {
            r0 = this;
            android.net.Uri r1 = (android.net.Uri) r1
            java.util.Map r2 = (java.util.Map) r2
            java.lang.String r3 = (java.lang.String) r3
            android.os.Bundle r4 = (android.os.Bundle) r4
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.l.g(r1, r0)
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "bundle"
            kotlin.jvm.internal.l.g(r4, r0)
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.h()
            if (r0 == 0) goto L25
            com.apple.android.music.utils.w0 r0 = com.apple.android.music.utils.EnumC4181w0.NEW_PLAYLIST
            com.apple.android.music.utils.ExtensionsKt.k(r4, r0)
        L25:
            java.lang.String r0 = "content_uri"
            java.lang.String r0 = r4.getString(r0)
            java.lang.String r1 = "url"
            r4.putString(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
