package Lb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e {
    public static final java.lang.Object a(p150gi.c r4) throws java.lang.Exception {
            boolean r0 = r4 instanceof Lb.c
            if (r0 == 0) goto L13
            r0 = r4
            Lb.c r0 = (Lb.c) r0
            int r1 = r0.f11655b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f11655b = r1
            goto L18
        L13:
            Lb.c r0 = new Lb.c
            r0.<init>(r4)
        L18:
            java.lang.Object r4 = r0.f11654a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f11655b
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r4)
            goto L49
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        L2f:
            tb.c$a r4 = G4.C1138f.b(r4)
            java.lang.String r2 = "invoiceReductionSrv"
            r4.f76189a = r2
            com.apple.android.music.storeapi.modelprivate.Request$Method r2 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
            r4.e(r2)
            tb.b r4 = r4.a()
            r0.f11655b = r3
            java.lang.Object r4 = p400tb.c.a(r4, r0)
            if (r4 != r1) goto L49
            return r1
        L49:
            tb.f r4 = (p400tb.f) r4
            H1.n.i(r4)
            B extends com.apple.android.music.storeapi.modelprivate.Response r4 = r4.f76211b
            java.lang.String r4 = r4.bodyAsString()
            if (r4 != 0) goto L58
            java.lang.String r4 = ""
        L58:
            return r4
    }

    public static final java.lang.Object b(java.lang.String r5, p150gi.c r6) throws java.lang.Exception {
            boolean r0 = r6 instanceof Lb.d
            if (r0 == 0) goto L13
            r0 = r6
            Lb.d r0 = (Lb.d) r0
            int r1 = r0.f11657b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f11657b = r1
            goto L18
        L13:
            Lb.d r0 = new Lb.d
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f11656a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f11657b
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)
            goto L54
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            tb.c$a r6 = G4.C1138f.b(r6)
            java.lang.String r2 = "invoiceReductionSrv"
            r6.f76189a = r2
            com.apple.android.music.storeapi.modelprivate.Request$Method r2 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r6.e(r2)
            java.lang.String r2 = "Content-Type"
            java.lang.String r4 = "application/json"
            r6.c(r2, r4)
            java.nio.charset.Charset r2 = Gj.C1150b.f5517b
            java.lang.String r4 = "getBytes(...)"
            tb.b r5 = G4.C1135c.d(r5, r2, r4, r6)
            r0.f11657b = r3
            java.lang.Object r6 = p400tb.c.a(r5, r0)
            if (r6 != r1) goto L54
            return r1
        L54:
            tb.f r6 = (p400tb.f) r6
            H1.n.i(r6)
            B extends com.apple.android.music.storeapi.modelprivate.Response r5 = r6.f76211b
            java.lang.String r5 = r5.bodyAsString()
            if (r5 != 0) goto L63
            java.lang.String r5 = ""
        L63:
            return r5
    }
}
