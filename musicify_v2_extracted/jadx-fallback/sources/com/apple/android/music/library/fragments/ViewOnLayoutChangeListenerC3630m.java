package com.apple.android.music.library.fragments;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnLayoutChangeListenerC3630m implements android.view.View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library.fragments.LibraryDetailsPageFragment f44024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p252m1.A f44025b;

    public ViewOnLayoutChangeListenerC3630m(com.apple.android.music.library.fragments.LibraryDetailsPageFragment r1, p252m1.A r2) {
            r0 = this;
            r0.<init>()
            r0.f44024a = r1
            r0.f44025b = r2
            return
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
            r0 = this;
            r1.removeOnLayoutChangeListener(r0)
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment r1 = r0.f44024a
            q8.s8 r2 = r1.f43820o0
            if (r2 == 0) goto L19
            q8.T0 r2 = r2.f73446g0
            if (r2 == 0) goto L19
            com.google.android.material.card.MaterialCardView r2 = r2.f71144X
            if (r2 == 0) goto L19
            android.view.View r3 = r1.f43815j0
            r4 = 0
            m1.A r0 = r0.f44025b
            r1.configureTooltipPointer(r2, r3, r4, r0)
        L19:
            p202ja.Y.w()
            return
    }
}
