package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class V1 implements android.view.View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment f39044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p252m1.A f39045b;

    public V1(com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r1, p252m1.A r2) {
            r0 = this;
            r0.<init>()
            r0.f39044a = r1
            r0.f39045b = r2
            return
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
            r0 = this;
            r1.removeOnLayoutChangeListener(r0)
            r1 = r0
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r0 = r1.f39044a
            q8.tb r2 = r0.f38934d
            r3 = 0
            if (r2 == 0) goto L24
            q8.T0 r2 = r2.f73564Z
            com.google.android.material.card.MaterialCardView r2 = r2.f71144X
            r4 = r1
            r1 = r2
            android.view.View r2 = r0.f38932c
            if (r2 == 0) goto L1e
            r5 = 4
            r6 = 0
            r3 = 0
            m1.A r4 = r4.f39045b
            com.apple.android.music.common.BaseActivityFragment.configureTooltipPointer$default(r0, r1, r2, r3, r4, r5, r6)
            return
        L1e:
            java.lang.String r0 = "collaborationToolbarTooltipViewLayout"
            kotlin.jvm.internal.l.m(r0)
            throw r3
        L24:
            java.lang.String r0 = "mBinding"
            kotlin.jvm.internal.l.m(r0)
            throw r3
    }
}
