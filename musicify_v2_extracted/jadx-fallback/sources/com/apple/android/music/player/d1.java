package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d1 extends N8.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p338q8.X2 f46357d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.e1 f46358e;

    public d1(com.apple.android.music.player.e1 r1, p338q8.X2 r2) {
            r0 = this;
            r0.f46358e = r1
            r0.f46357d = r2
            r0.<init>()
            return
    }

    @Override // N8.d
    public final java.util.ArrayList c() {
            r0 = this;
            java.util.ArrayList r0 = r0.f()
            return r0
    }

    @Override // N8.d
    public final java.util.ArrayList f() {
            r6 = this;
            java.util.ArrayList r0 = super.f()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 1
            r2.<init>(r3)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            java.lang.String r3 = r3.getTargetName()
            com.apple.android.music.player.e1 r4 = r6.f46358e
            com.apple.android.music.common.activity.BaseActivity r4 = r4.K()
            q8.X2 r6 = r6.f46357d
            int r6 = r6.f71491c0
            java.lang.String r6 = r4.getString(r6)
            N8.c r4 = new N8.c
            r4.<init>()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.lang.String r5 = "AudioQualityDisclosure"
            r4.f13212a = r5
            r5 = 0
            r4.f13213b = r5
            r4.f13214c = r3
            r3 = 0
            r4.f13215d = r3
            r4.f13216e = r5
            r4.f13217f = r1
            r4.f13218g = r3
            r4.f13220i = r3
            r4.f13221j = r3
            r4.f13224n = r6
            r4.f13225o = r3
            r4.f13222k = r2
            r4.f13226p = r3
            r4.f13227q = r3
            r4.f13228r = r5
            r4.f13229s = r5
            r4.l = r3
            r4.f13223m = r3
            r4.f13219h = r3
            r4.f13230t = r3
            r0.add(r5, r4)
            return r0
    }
}
