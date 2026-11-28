package Lb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static final java.lang.Object a(java.lang.String r5, p150gi.c r6) throws java.lang.Exception {
            boolean r0 = r6 instanceof Lb.a
            if (r0 == 0) goto L13
            r0 = r6
            Lb.a r0 = (Lb.a) r0
            int r1 = r0.f11653b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f11653b = r1
            goto L18
        L13:
            Lb.a r0 = new Lb.a
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f11652a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f11653b
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)
            goto L62
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            tb.c$a r6 = G4.C1138f.b(r6)
            java.lang.String r2 = "revokeMusicSDKAuthorizationSrv"
            r6.f76189a = r2
            com.apple.android.music.storeapi.modelprivate.Request$Method r2 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r6.e(r2)
            java.lang.String r2 = "Content-Type"
            java.lang.String r4 = "application/x-www-form-urlencoded"
            r6.c(r2, r4)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "musicId="
            r2.<init>(r4)
            r2.append(r5)
            java.lang.String r5 = r2.toString()
            java.nio.charset.Charset r2 = Gj.C1150b.f5517b
            java.lang.String r4 = "getBytes(...)"
            tb.b r5 = G4.C1135c.d(r5, r2, r4, r6)
            r0.f11653b = r3
            java.lang.Object r6 = p400tb.c.a(r5, r0)
            if (r6 != r1) goto L62
            return r1
        L62:
            tb.f r6 = (p400tb.f) r6
            H1.n.i(r6)
            B extends com.apple.android.music.storeapi.modelprivate.Response r5 = r6.f76211b
            java.lang.String r5 = r5.bodyAsString()
            if (r5 != 0) goto L71
            java.lang.String r5 = ""
        L71:
            return r5
    }
}
