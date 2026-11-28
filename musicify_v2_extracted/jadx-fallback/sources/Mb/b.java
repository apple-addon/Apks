package Mb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static final java.lang.Object a(java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, p150gi.c r11) throws java.lang.Exception {
            boolean r0 = r11 instanceof Mb.a
            if (r0 == 0) goto L13
            r0 = r11
            Mb.a r0 = (Mb.a) r0
            int r1 = r0.f12375c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f12375c = r1
            goto L18
        L13:
            Mb.a r0 = new Mb.a
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.f12374b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f12375c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            com.apple.android.music.storeapi.model.responses.social.ReportConcernResponse$Companion r5 = r0.f12373a
            p020ai.r.b(r11)
            goto L76
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            p020ai.r.b(r11)
            com.apple.android.music.storeapi.model.responses.social.ReportConcernResponse$Companion r11 = com.apple.android.music.storeapi.model.responses.social.ReportConcernResponse.Companion
            tb.c$a r2 = new tb.c$a
            r2.<init>()
            r2.f(r5)
            com.apple.android.music.storeapi.modelprivate.Request$Method r5 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r2.e(r5)
            r5 = 0
            byte[] r5 = new byte[r5]
            r2.b(r5)
            java.lang.String r5 = "activity"
            r2.g(r5, r6)
            java.lang.String r5 = "concernItemType"
            r2.g(r5, r7)
            java.lang.String r5 = "concernItemId"
            r2.g(r5, r10)
            java.lang.String r5 = "concernTypeId"
            p400tb.e.a(r2, r5, r8)
            java.lang.String r5 = "commentText"
            p400tb.e.a(r2, r5, r9)
            r2.f76194f = r3
            tb.b r5 = r2.a()
            r0.f12373a = r11
            r0.f12375c = r3
            java.lang.Object r5 = p400tb.c.a(r5, r0)
            if (r5 != r1) goto L73
            return r1
        L73:
            r4 = r11
            r11 = r5
            r5 = r4
        L76:
            tb.f r11 = (p400tb.f) r11
            H1.n.i(r11)
            com.apple.android.music.storeapi.model.responses.social.ReportConcernResponse r5 = r5.toReportConcernResponse(r11)
            return r5
    }
}
