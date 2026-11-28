package Nb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class f {
    public static final java.lang.Object a(java.lang.String r6, p150gi.c r7) throws java.lang.Exception {
            boolean r0 = r7 instanceof Nb.e
            if (r0 == 0) goto L13
            r0 = r7
            Nb.e r0 = (Nb.e) r0
            int r1 = r0.f13365c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f13365c = r1
            goto L18
        L13:
            Nb.e r0 = new Nb.e
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f13364b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f13365c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetailResponse$Companion r6 = r0.f13363a
            p020ai.r.b(r7)
            goto L5d
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            p020ai.r.b(r7)
            com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetailResponse$Companion r7 = com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetailResponse.Companion
            tb.c$a r2 = new tb.c$a
            r2.<init>()
            java.lang.String r4 = "getSubscriptionDetail"
            r2.f76189a = r4
            com.apple.android.music.storeapi.modelprivate.Request$Method r4 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
            r2.e(r4)
            java.lang.String r4 = "subscriptionId"
            r2.g(r4, r6)
            r2.f76194f = r3
            tb.b r6 = r2.a()
            r0.f13363a = r7
            r0.f13365c = r3
            java.lang.Object r6 = p400tb.c.a(r6, r0)
            if (r6 != r1) goto L5a
            return r1
        L5a:
            r5 = r7
            r7 = r6
            r6 = r5
        L5d:
            tb.f r7 = (p400tb.f) r7
            H1.n.i(r7)
            com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetailResponse r6 = r6.toSubscriptionDetailResponse(r7)
            return r6
    }
}
