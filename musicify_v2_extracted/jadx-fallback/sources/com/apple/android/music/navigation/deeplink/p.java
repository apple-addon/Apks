package com.apple.android.music.navigation.deeplink;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p implements p308oi.r {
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
            lb.b r0 = D1.v.e()     // Catch: java.lang.Throwable -> L22
            com.apple.android.music.storeapi.stores.ConfigurationStore r0 = r0.d()     // Catch: java.lang.Throwable -> L22
            java.lang.String r0 = r0.countryCodeOrDefault()     // Catch: java.lang.Throwable -> L22
            goto L27
        L22:
            r0 = move-exception
            ai.q$a r0 = p020ai.r.a(r0)
        L27:
            boolean r1 = r0 instanceof ai.q.a
            if (r1 == 0) goto L2c
            r0 = 0
        L2c:
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L3d
            java.lang.String r1 = "/v1/editorial/"
            java.lang.String r2 = "/rooms/"
            java.lang.String r0 = J4.C1480w1.d(r1, r0, r2, r3)
            java.lang.String r1 = "intent_key_path"
            r4.putString(r1, r0)
        L3d:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
