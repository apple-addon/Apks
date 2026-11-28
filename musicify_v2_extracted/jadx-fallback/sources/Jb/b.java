package Jb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static final java.lang.Object a(java.lang.String r4, java.lang.String r5, p150gi.c r6) throws java.lang.Exception {
            boolean r0 = r6 instanceof Jb.a
            if (r0 == 0) goto L13
            r0 = r6
            Jb.a r0 = (Jb.a) r0
            int r1 = r0.f9303b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9303b = r1
            goto L18
        L13:
            Jb.a r0 = new Jb.a
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f9302a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f9303b
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)
            goto L51
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r6)
            tb.c$a r6 = new tb.c$a
            r6.<init>()
            r6.f(r4)
            com.apple.android.music.storeapi.modelprivate.Request$Method r4 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
            r6.e(r4)
            java.lang.String r4 = "authorization"
            r6.c(r4, r5)
            tb.b r4 = r6.a()
            r0.f9303b = r3
            java.lang.Object r6 = p400tb.c.a(r4, r0)
            if (r6 != r1) goto L51
            return r1
        L51:
            tb.f r6 = (p400tb.f) r6
            H1.n.i(r6)
            B extends com.apple.android.music.storeapi.modelprivate.Response r4 = r6.f76211b
            java.lang.String r4 = r4.bodyAsString()
            return r4
    }
}
