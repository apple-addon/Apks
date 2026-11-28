package com.apple.android.music.replayinapp;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f extends kotlin.jvm.internal.C5267k implements p308oi.l<com.apple.android.music.replayinapp.data.ReplayRoomData, kotlin.Unit> {
    @Override // p308oi.l
    public final kotlin.Unit invoke(com.apple.android.music.replayinapp.data.ReplayRoomData r15) {
            r14 = this;
            com.apple.android.music.replayinapp.data.ReplayRoomData r15 = (com.apple.android.music.replayinapp.data.ReplayRoomData) r15
            java.lang.String r0 = "p0"
            kotlin.jvm.internal.l.g(r15, r0)
            java.lang.Object r14 = r14.receiver
            com.apple.android.music.replayinapp.ReplayInAppFragment r14 = (com.apple.android.music.replayinapp.ReplayInAppFragment) r14
            int r0 = com.apple.android.music.replayinapp.ReplayInAppFragment.f48404e
            r14.getClass()
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            java.lang.String r0 = "intent_key_room_data"
            r3.putParcelable(r0, r15)
            java.lang.String r0 = r15.getPath()
            java.lang.String r1 = "intent_key_path"
            r3.putString(r1, r0)
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.Object r1 = p456wa.t0.f82181c
            r0.putAll(r1)
            java.lang.String r1 = "with"
            java.lang.String r2 = "attributes,meta"
            r0.put(r1, r2)
            java.lang.String r1 = "intent_key_query_parameters"
            r3.putSerializable(r1, r0)
            O4.w r1 = E1.M.g(r14)
            r2 = 2131364162(0x7f0a0942, float:1.8348153E38)
            r6 = 12
            r4 = 0
            r5 = 0
            M9.p.p(r1, r2, r3, r4, r5, r6)
            android.content.Context r7 = r14.requireContext()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r8 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r9 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            java.lang.String r11 = r15.getPath()
            com.apple.android.music.common.t0 r0 = r14.getViewController()
            java.lang.String r1 = r15.getViewId()
            r2 = 0
            java.lang.String r4 = "seeAll"
            java.lang.String r3 = "button"
            java.util.List r12 = r0.y0(r1, r2, r3, r4, r5)
            r13 = 0
            java.lang.String r10 = "seeAll"
            com.apple.android.music.metrics.b.t(r7, r8, r9, r10, r11, r12, r13)
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
    }
}
