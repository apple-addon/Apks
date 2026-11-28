package com.apple.android.music.concerts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i extends kotlin.jvm.internal.C5267k implements p308oi.p<java.lang.String, java.lang.String, kotlin.Unit> {
    @Override // p308oi.p
    public final kotlin.Unit invoke(java.lang.String r17, java.lang.String r18) {
            r16 = this;
            r1 = r17
            java.lang.String r1 = (java.lang.String) r1
            r6 = r18
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r0 = "p0"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "p1"
            kotlin.jvm.internal.l.g(r6, r0)
            r0 = r16
            java.lang.Object r0 = r0.receiver
            com.apple.android.music.concerts.ConcertDetailsFragment r0 = (com.apple.android.music.concerts.ConcertDetailsFragment) r0
            int r2 = com.apple.android.music.concerts.ConcertDetailsFragment.f42721g
            r0.getClass()
            android.os.Bundle r9 = new android.os.Bundle
            r9.<init>()
            java.lang.String r2 = "intent_key_path"
            r9.putString(r2, r6)
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            java.lang.String r3 = "artists"
            java.lang.String r4 = "venues"
            java.lang.String[] r3 = new java.lang.String[]{r3, r4}
            java.util.List r3 = p042bi.o.t(r3)
            r10 = r3
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            r13 = 0
            r15 = 62
            java.lang.String r11 = ","
            r12 = 0
            r14 = 0
            java.lang.String r3 = p042bi.v.j0(r10, r11, r12, r13, r14, r15)
            java.lang.String r4 = "include[concerts]"
            r2.put(r4, r3)
            java.lang.String r3 = "extend[concerts]"
            java.lang.String r4 = "tickets, eventDataProviders"
            r2.put(r3, r4)
            java.lang.String r3 = "intent_key_query_parameters"
            r9.putSerializable(r3, r2)
            O4.w r7 = E1.M.g(r0)
            r8 = 2131361892(0x7f0a0064, float:1.834355E38)
            r12 = 12
            r10 = 0
            r11 = 0
            M9.p.p(r7, r8, r9, r10, r11, r12)
            android.content.Context r7 = r0.requireContext()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r8 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r9 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            com.apple.android.music.common.t0 r0 = r0.getViewController()
            r2 = 0
            java.lang.String r4 = "seeAll"
            java.lang.String r3 = "button"
            r5 = 0
            java.util.List r0 = r0.y0(r1, r2, r3, r4, r5)
            r3 = r8
            r8 = 0
            java.lang.String r5 = "seeAll"
            r2 = r7
            r4 = r9
            r7 = r0
            com.apple.android.music.metrics.b.t(r2, r3, r4, r5, r6, r7, r8)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
