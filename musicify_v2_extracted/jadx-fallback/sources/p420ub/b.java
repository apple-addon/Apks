package p420ub;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements p420ub.f {
    @Override // p420ub.f
    public final java.lang.Object a(com.apple.android.music.storeapi.modelprivate.Request r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            r3 = this;
            com.apple.android.music.storeapi.model.BagConfig r3 = H.C1151a.b()
            if (r3 == 0) goto L7f
            java.util.Map r3 = r3.getExternalAppIntegrity()
            if (r3 != 0) goto Ld
            goto L7f
        Ld:
            r3.toString()
            android.net.Uri r5 = r4.getUri()
            java.lang.String r5 = java.lang.String.valueOf(r5)
            java.lang.String r0 = "paths"
            java.lang.Object r3 = r3.get(r0)
            boolean r0 = r3 instanceof java.util.List
            if (r0 == 0) goto L25
            java.util.List r3 = (java.util.List) r3
            goto L26
        L25:
            r3 = 0
        L26:
            if (r3 == 0) goto L7c
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        L2e:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L7c
            java.lang.Object r0 = r3.next()
            java.lang.String r0 = (java.lang.String) r0
            r1 = 0
            boolean r0 = Gj.A.F(r5, r0, r1)
            if (r0 == 0) goto L2e
            lb.b r0 = D1.v.e()
            ai.t r0 = r0.f64308p
            java.lang.Object r0 = r0.getValue()
            jb.s r0 = (p203jb.s) r0
            r0.getClass()
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.EncryptedKeyStoreInterface r0 = r0.g()
            java.lang.String r1 = "appIntegrityToken"
            java.lang.String r0 = r0.getKey(r1)
            if (r0 == 0) goto L2e
            com.apple.android.music.storeapi.modelprivate.Headers r1 = r4.getHeaders()
            java.lang.String r2 = "x-apple-client-app-verification"
            r1.set(r2, r0)
            com.apple.android.music.storeapi.modelprivate.Headers r0 = r4.getHeaders()
            lb.a r1 = Oc.c.h()
            r1.a()
            java.lang.String r1 = "com.apple.android.music"
            java.lang.String r2 = "app-context"
            r0.set(r2, r1)
            goto L2e
        L7c:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L7f:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    @Override // p420ub.f
    public final void b(com.apple.android.music.storeapi.modelprivate.Request r1) {
            r0 = this;
            return
    }
}
