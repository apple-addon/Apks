package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ViewPagerSlidingTab extends com.apple.android.music.common.views.q0 {
    public ViewPagerSlidingTab(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public ViewPagerSlidingTab(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public ViewPagerSlidingTab(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            r1 = 2131560325(0x7f0d0785, float:1.874602E38)
            r0.f42638d = r1
            r1 = 2131364507(0x7f0a0a9b, float:1.8348853E38)
            r0.f42639e = r1
            com.apple.android.music.common.views.t0 r1 = new com.apple.android.music.common.views.t0
            r1.<init>(r0)
            r0.setCustomTabColorizer(r1)
            android.content.Context r1 = r0.getContext()
            r2 = 2131099697(0x7f060031, float:1.7811755E38)
            int r1 = r1.getColor(r2)
            r0.setBackgroundColor(r1)
            return
    }
}
