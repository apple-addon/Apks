package com.apple.android.music.concerts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q extends kotlin.jvm.internal.C5267k implements p308oi.p<java.lang.String, java.lang.String, kotlin.Unit> {
    @Override // p308oi.p
    public final kotlin.Unit invoke(java.lang.String r14, java.lang.String r15) {
            r13 = this;
            r1 = r14
            java.lang.String r1 = (java.lang.String) r1
            r6 = r15
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r14 = "p0"
            kotlin.jvm.internal.l.g(r1, r14)
            java.lang.String r14 = "p1"
            kotlin.jvm.internal.l.g(r6, r14)
            java.lang.Object r13 = r13.receiver
            com.apple.android.music.concerts.ConcertHubFragment r13 = (com.apple.android.music.concerts.ConcertHubFragment) r13
            int r14 = com.apple.android.music.concerts.ConcertHubFragment.f42745d
            r13.getClass()
            android.os.Bundle r9 = new android.os.Bundle
            r9.<init>()
            java.lang.String r14 = "intent_key_path"
            r9.putString(r14, r6)
            java.util.HashMap r14 = new java.util.HashMap
            r14.<init>()
            com.apple.android.music.concerts.ConcertHubViewModel r15 = r13.t1()
            java.lang.String r15 = r15.getDateRangeParam()
            if (r15 == 0) goto L37
            java.lang.String r0 = "filter[date]"
            r14.put(r0, r15)
        L37:
            com.apple.android.music.concerts.ConcertHubViewModel r15 = r13.t1()
            java.lang.String r15 = r15.getGenresParam()
            if (r15 == 0) goto L46
            java.lang.String r0 = "filter[genre]"
            r14.put(r0, r15)
        L46:
            java.lang.String r15 = "intent_key_query_parameters"
            r9.putSerializable(r15, r14)
            O4.w r7 = E1.M.g(r13)
            r8 = 2131362460(0x7f0a029c, float:1.8344701E38)
            r12 = 12
            r10 = 0
            r11 = 0
            M9.p.p(r7, r8, r9, r10, r11, r12)
            android.content.Context r14 = r13.requireContext()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r15 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r7 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            com.apple.android.music.common.t0 r0 = r13.getViewController()
            r2 = 0
            java.lang.String r4 = "seeAll"
            java.lang.String r3 = "button"
            r5 = 0
            java.util.List r13 = r0.y0(r1, r2, r3, r4, r5)
            r8 = 0
            java.lang.String r5 = "seeAll"
            r2 = r14
            r3 = r15
            r4 = r7
            r7 = r13
            com.apple.android.music.metrics.b.t(r2, r3, r4, r5, r6, r7, r8)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
    }
}
