package Ab;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static final java.lang.Object a(java.lang.String r5, java.lang.String r6, p150gi.c r7) throws java.lang.Exception {
            boolean r0 = r7 instanceof Ab.a
            if (r0 == 0) goto L13
            r0 = r7
            Ab.a r0 = (Ab.a) r0
            int r1 = r0.f418c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f418c = r1
            goto L18
        L13:
            Ab.a r0 = new Ab.a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f417b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f418c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            com.apple.android.music.storeapi.model.responses.affiliate.ProcessRedirectUrlResponse$Companion r5 = r0.f416a
            p020ai.r.b(r7)
            goto L7f
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            p020ai.r.b(r7)
            com.apple.android.music.storeapi.model.responses.affiliate.ProcessRedirectUrlResponse$Companion r7 = com.apple.android.music.storeapi.model.responses.affiliate.ProcessRedirectUrlResponse.Companion
            tb.c$a r2 = new tb.c$a
            r2.<init>()
            r2.f(r5)
            com.apple.android.music.storeapi.modelprivate.Request$Method r5 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r2.e(r5)
            java.lang.String r5 = "UTF-8"
            java.lang.String r5 = java.net.URLEncoder.encode(r6, r5)
            java.lang.String r6 = "url="
            java.lang.String r5 = A.b.e(r6, r5)
            java.nio.charset.Charset r6 = Gj.C1150b.f5517b
            byte[] r5 = r5.getBytes(r6)
            java.lang.String r6 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            r2.b(r5)
            java.lang.String r5 = "Content-Type"
            java.lang.String r6 = "application/x-www-form-urlencoded; charset=UTF-8"
            r2.c(r5, r6)
            java.lang.String r5 = "ignoreMarketing"
            java.lang.String r6 = "true"
            r2.g(r5, r6)
            r2.f76194f = r3
            tb.b r5 = r2.a()
            r0.f416a = r7
            r0.f418c = r3
            java.lang.Object r5 = p400tb.c.a(r5, r0)
            if (r5 != r1) goto L7c
            return r1
        L7c:
            r4 = r7
            r7 = r5
            r5 = r4
        L7f:
            tb.f r7 = (p400tb.f) r7
            H1.n.i(r7)
            com.apple.android.music.storeapi.model.responses.affiliate.ProcessRedirectUrlResponse r5 = r5.toProcessRedirectUrlResponse(r7)
            return r5
    }
}
