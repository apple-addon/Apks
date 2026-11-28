package p516zb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d {
    public static final java.io.Serializable a(java.lang.String r4, p150gi.c r5) {
            boolean r0 = r5 instanceof p516zb.c
            if (r0 == 0) goto L13
            r0 = r5
            zb.c r0 = (p516zb.c) r0
            int r1 = r0.f87319b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f87319b = r1
            goto L18
        L13:
            zb.c r0 = new zb.c
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f87318a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f87319b
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r5)
            goto L59
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            tb.c$a r5 = G4.C1138f.b(r5)
            com.apple.android.music.storeapi.modelprivate.Request$Method r2 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
            r5.e(r2)
            r5.f(r4)
            P8.a r4 = p242la.C5335f0.z()
            com.apple.android.music.foothill.impl.d r4 = r4.a()
            java.lang.String r4 = r4.a()
            java.lang.String r2 = "X-Guid"
            r5.c(r2, r4)
            tb.b r4 = r5.a()
            r0.f87319b = r3
            java.lang.Object r5 = p400tb.c.a(r4, r0)
            if (r5 != r1) goto L59
            return r1
        L59:
            tb.f r5 = (p400tb.f) r5
            H1.n.i(r5)
            B extends com.apple.android.music.storeapi.modelprivate.Response r4 = r5.f76211b
            byte[] r4 = r4.getBody()
            int r5 = r4.length
            return r4
    }
}
