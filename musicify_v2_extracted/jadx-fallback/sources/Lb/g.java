package Lb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class g {
    public static final java.lang.Object a(p150gi.c r5) throws java.lang.Exception {
            boolean r0 = r5 instanceof Lb.f
            if (r0 == 0) goto L13
            r0 = r5
            Lb.f r0 = (Lb.f) r0
            int r1 = r0.f11659b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f11659b = r1
            goto L18
        L13:
            Lb.f r0 = new Lb.f
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f11658a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f11659b
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r5)
            goto L50
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L2f:
            tb.c$a r5 = G4.C1138f.b(r5)
            java.lang.String r2 = "appLoc"
            r5.f76189a = r2
            com.apple.android.music.storeapi.modelprivate.Request$Method r2 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
            r5.e(r2)
            java.lang.String r2 = "Content-Encoding"
            java.lang.String r4 = "gzip"
            r5.c(r2, r4)
            tb.b r5 = r5.a()
            r0.f11659b = r3
            java.lang.Object r5 = p400tb.c.a(r5, r0)
            if (r5 != r1) goto L50
            return r1
        L50:
            tb.f r5 = (p400tb.f) r5
            H1.n.i(r5)
            B extends com.apple.android.music.storeapi.modelprivate.Response r5 = r5.f76211b
            java.lang.String r5 = r5.bodyAsString()
            if (r5 != 0) goto L5f
            java.lang.String r5 = ""
        L5f:
            return r5
    }
}
