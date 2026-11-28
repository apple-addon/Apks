package com.apple.android.music.commerce.fragments;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3387v implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.ComponentCallbacksC2867o f40286b;

    public /* synthetic */ C3387v(androidx.fragment.app.ComponentCallbacksC2867o r1, int r2) {
            r0 = this;
            r0.f40285a = r2
            r0.f40286b = r1
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(java.lang.Object r4) {
            r3 = this;
            androidx.fragment.app.o r0 = r3.f40286b
            int r3 = r3.f40285a
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            switch(r3) {
                case 0: goto L59;
                default: goto L9;
            }
        L9:
            java.lang.String r3 = com.apple.android.music.player.fragment.PlayerSongViewFragment.f46687t0
            boolean r3 = r4.booleanValue()
            r4 = 0
            com.apple.android.music.player.fragment.PlayerSongViewFragment r0 = (com.apple.android.music.player.fragment.PlayerSongViewFragment) r0
            java.lang.String r1 = "songViewBinding"
            if (r3 == 0) goto L32
            q8.la r3 = r0.f46690b0
            if (r3 == 0) goto L2e
            android.widget.ImageButton r3 = r3.f72885f0
            r2 = 2
            r3.setImportantForAccessibility(r2)
            q8.la r3 = r0.f46690b0
            if (r3 == 0) goto L2a
            android.widget.ImageButton r3 = r3.f72885f0
            r3.setContentDescription(r4)
            goto L50
        L2a:
            kotlin.jvm.internal.l.m(r1)
            throw r4
        L2e:
            kotlin.jvm.internal.l.m(r1)
            throw r4
        L32:
            q8.la r3 = r0.f46690b0
            if (r3 == 0) goto L55
            android.widget.ImageButton r3 = r3.f72885f0
            r2 = 0
            r3.setImportantForAccessibility(r2)
            q8.la r3 = r0.f46690b0
            if (r3 == 0) goto L51
            android.widget.ImageButton r3 = r3.f72885f0
            android.content.Context r4 = r3.getContext()
            r0 = 2132017725(0x7f14023d, float:1.9673737E38)
            java.lang.String r4 = r4.getString(r0)
            r3.setContentDescription(r4)
        L50:
            return
        L51:
            kotlin.jvm.internal.l.m(r1)
            throw r4
        L55:
            kotlin.jvm.internal.l.m(r1)
            throw r4
        L59:
            com.apple.android.music.commerce.fragments.PlayBillingFragment r0 = (com.apple.android.music.commerce.fragments.PlayBillingFragment) r0
            java.lang.String r3 = r0.f40116c
            boolean r3 = r4.booleanValue()
            if (r3 == 0) goto L66
            r0.o1()
        L66:
            return
    }
}
