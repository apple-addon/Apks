package com.apple.android.music.songcredits2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b extends kotlin.jvm.internal.C5267k implements p308oi.p<ib.b.c, java.lang.Integer, kotlin.Unit> {
    @Override // p308oi.p
    public final kotlin.Unit invoke(ib.b.c r5, java.lang.Integer r6) {
            r4 = this;
            ib.b$c r5 = (ib.b.c) r5
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            java.lang.String r0 = "p0"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.Object r4 = r4.receiver
            com.apple.android.music.songcredits2.SongCreditsFragment r4 = (com.apple.android.music.songcredits2.SongCreditsFragment) r4
            int r0 = com.apple.android.music.songcredits2.SongCreditsFragment.f50525d
            r4.getClass()
            com.apple.android.music.mediaapi.models.MediaEntity r5 = r5.f59755b
            if (r5 != 0) goto L1b
            goto L55
        L1b:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1 = 2131363720(0x7f0a0788, float:1.8347257E38)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            r0.put(r1, r2)
            r1 = 2131363718(0x7f0a0786, float:1.8347253E38)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r6)
            r0.put(r1, r2)
            r1 = 2131363875(0x7f0a0823, float:1.8347571E38)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.ref.WeakReference r2 = new java.lang.ref.WeakReference
            O4.w r3 = E1.M.g(r4)
            r2.<init>(r3)
            r0.put(r1, r2)
            com.apple.android.music.common.t0 r4 = r4.getViewController()
            r1 = 0
            r4.D0(r5, r0, r6, r1)
        L55:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
