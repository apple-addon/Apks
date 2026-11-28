package Db;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static final java.lang.Object a(java.lang.String r7, p150gi.c r8) throws java.lang.Exception {
            boolean r0 = r8 instanceof Db.a
            if (r0 == 0) goto L13
            r0 = r8
            Db.a r0 = (Db.a) r0
            int r1 = r0.f2849c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2849c = r1
            goto L18
        L13:
            Db.a r0 = new Db.a
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f2848b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f2849c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            com.apple.android.music.storeapi.model.responses.commerce.RedeemCodeResponse$Companion r7 = r0.f2847a
            p020ai.r.b(r8)
            goto L91
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L31:
            p020ai.r.b(r8)
            com.apple.android.music.storeapi.model.responses.commerce.RedeemCodeResponse$Companion r8 = com.apple.android.music.storeapi.model.responses.commerce.RedeemCodeResponse.Companion
            tb.c$a r2 = new tb.c$a
            r2.<init>()
            java.lang.String r4 = "redeemCodeSrv"
            r2.f76189a = r4
            int r4 = r7.length()
            if (r4 != 0) goto L48
            com.apple.android.music.storeapi.modelprivate.Request$Method r4 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
            goto L4a
        L48:
            com.apple.android.music.storeapi.modelprivate.Request$Method r4 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
        L4a:
            r2.e(r4)
            P8.a r4 = p242la.C5335f0.z()
            com.apple.android.music.foothill.impl.d r4 = r4.a()
            java.lang.String r4 = r4.a()
            java.lang.String r5 = "guid"
            r2.g(r5, r4)
            int r4 = r7.length()
            if (r4 != 0) goto L68
            r7 = 0
            byte[] r7 = new byte[r7]
            goto L73
        L68:
            java.nio.charset.Charset r4 = Gj.C1150b.f5517b
            byte[] r7 = r7.getBytes(r4)
            java.lang.String r4 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r7, r4)
        L73:
            r2.b(r7)
            java.lang.String r7 = "Content-Type"
            java.lang.String r4 = "application/json; charset=UTF-8"
            r2.c(r7, r4)
            r2.f76194f = r3
            tb.b r7 = r2.a()
            r0.f2847a = r8
            r0.f2849c = r3
            java.lang.Object r7 = p400tb.c.a(r7, r0)
            if (r7 != r1) goto L8e
            return r1
        L8e:
            r6 = r8
            r8 = r7
            r7 = r6
        L91:
            tb.f r8 = (p400tb.f) r8
            H1.n.i(r8)
            com.apple.android.music.storeapi.model.responses.commerce.RedeemCodeResponse r7 = r7.toRedeemCodeResponse(r8)
            return r7
    }
}
