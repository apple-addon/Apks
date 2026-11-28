package Nb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class h {
    public static final java.lang.Object a(p150gi.c r5) throws java.lang.Exception {
            boolean r0 = r5 instanceof Nb.g
            if (r0 == 0) goto L13
            r0 = r5
            Nb.g r0 = (Nb.g) r0
            int r1 = r0.f13367b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f13367b = r1
            goto L18
        L13:
            Nb.g r0 = new Nb.g
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f13366a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f13367b
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r5)
            goto L5a
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L2f:
            tb.c$a r5 = G4.C1138f.b(r5)
            java.lang.String r2 = "getSubscriptionOffersSrv"
            r5.f76189a = r2
            com.apple.android.music.storeapi.modelprivate.Request$Method r2 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
            r5.e(r2)
            P8.a r2 = p242la.C5335f0.z()
            com.apple.android.music.foothill.impl.d r2 = r2.a()
            java.lang.String r2 = r2.a()
            java.lang.String r4 = "guid"
            r5.g(r4, r2)
            tb.b r5 = r5.a()
            r0.f13367b = r3
            java.lang.Object r5 = p400tb.c.a(r5, r0)
            if (r5 != r1) goto L5a
            return r1
        L5a:
            tb.f r5 = (p400tb.f) r5
            H1.n.i(r5)
            B extends com.apple.android.music.storeapi.modelprivate.Response r5 = r5.f76211b
            return r5
    }
}
