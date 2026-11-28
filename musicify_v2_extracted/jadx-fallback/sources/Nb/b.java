package Nb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static final java.lang.Object a(p150gi.c r7) throws java.lang.Exception {
            boolean r0 = r7 instanceof Nb.a
            if (r0 == 0) goto L13
            r0 = r7
            Nb.a r0 = (Nb.a) r0
            int r1 = r0.f13359c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f13359c = r1
            goto L18
        L13:
            Nb.a r0 = new Nb.a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f13358b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f13359c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            com.apple.android.music.storeapi.model.responses.subscription.AccountDataResponse$Companion r0 = r0.f13357a
            p020ai.r.b(r7)
            goto L69
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L31:
            p020ai.r.b(r7)
            com.apple.android.music.storeapi.model.responses.subscription.AccountDataResponse$Companion r7 = com.apple.android.music.storeapi.model.responses.subscription.AccountDataResponse.Companion
            tb.c$a r2 = new tb.c$a
            r2.<init>()
            java.lang.String r4 = "accountDataV2GetUrl"
            r2.f76189a = r4
            com.apple.android.music.storeapi.modelprivate.Request$Method r4 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
            r2.e(r4)
            P8.a r4 = p242la.C5335f0.z()
            com.apple.android.music.foothill.impl.d r4 = r4.a()
            java.lang.String r4 = r4.a()
            java.lang.String r5 = "X-Guid"
            r2.c(r5, r4)
            r2.f76194f = r3
            tb.b r2 = r2.a()
            r0.f13357a = r7
            r0.f13359c = r3
            java.lang.Object r0 = p400tb.c.a(r2, r0)
            if (r0 != r1) goto L66
            return r1
        L66:
            r6 = r0
            r0 = r7
            r7 = r6
        L69:
            tb.f r7 = (p400tb.f) r7
            H1.n.i(r7)
            com.apple.android.music.storeapi.model.responses.subscription.AccountDataResponse r7 = r0.toAccountDataResponse(r7)
            return r7
    }
}
