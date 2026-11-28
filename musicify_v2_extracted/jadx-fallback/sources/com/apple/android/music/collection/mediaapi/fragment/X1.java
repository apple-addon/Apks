package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class X1 extends androidx.recyclerview.widget.RecyclerView.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment f39053a;

    public X1(com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r1) {
            r0 = this;
            r0.f39053a = r1
            r0.<init>()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public final void a(androidx.recyclerview.widget.RecyclerView r3, int r4) {
            r2 = this;
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r2 = r2.f39053a
            r0 = 0
            r1 = 1
            if (r4 == 0) goto Le
            if (r4 == r1) goto L9
            goto L21
        L9:
            r3.requestFocus()
            r0 = r1
            goto L21
        Le:
            q8.tb r3 = r2.f38934d
            if (r3 == 0) goto L24
            com.google.android.material.appbar.AppBarLayout r3 = r3.f73566b0
            java.lang.String r4 = "collapsingSearchAppBar"
            kotlin.jvm.internal.l.f(r3, r4)
            boolean r4 = r2.F1()
            r4 = r4 ^ r1
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.N1(r3, r4)
        L21:
            r2.f38917H = r0
            return
        L24:
            java.lang.String r2 = "mBinding"
            kotlin.jvm.internal.l.m(r2)
            r2 = 0
            throw r2
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public final void c(androidx.recyclerview.widget.RecyclerView r3, int r4, int r5) {
            r2 = this;
            java.lang.String r4 = "recyclerView"
            kotlin.jvm.internal.l.g(r3, r4)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r2 = r2.f39053a
            q8.tb r3 = r2.f38934d
            r4 = 0
            java.lang.String r0 = "mBinding"
            if (r3 == 0) goto L68
            q8.R1 r3 = r3.f73573i0
            android.view.View r3 = r3.f30564d
            java.lang.String r1 = "getRoot(...)"
            kotlin.jvm.internal.l.f(r3, r1)
            q8.tb r1 = r2.f38934d
            if (r1 == 0) goto L64
            q8.R1 r0 = r1.f73573i0
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.f70977X
            java.lang.String r1 = "collectionSearchViewContent"
            kotlin.jvm.internal.l.f(r0, r1)
            int r3 = r3.getVisibility()
            if (r3 != 0) goto L63
            if (r5 <= 0) goto L63
            float r3 = r0.getTranslationY()
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto L63
            boolean r3 = r2.F1()
            if (r3 != 0) goto L63
            android.animation.ObjectAnimator r3 = r2.f38918L
            if (r3 == 0) goto L47
            boolean r3 = r3.isStarted()
            r5 = 1
            if (r3 != r5) goto L47
            goto L63
        L47:
            Nj.J0 r3 = r2.f38920Q
            if (r3 != 0) goto L63
            r3 = 2131363972(0x7f0a0884, float:1.8347768E38)
            java.lang.Object r3 = r0.getTag(r3)
            boolean r5 = r3 instanceof java.lang.Integer
            if (r5 == 0) goto L59
            r4 = r3
            java.lang.Integer r4 = (java.lang.Integer) r4
        L59:
            if (r4 == 0) goto L63
            int r3 = r4.intValue()
            r4 = 0
            r2.u1(r3, r4)
        L63:
            return
        L64:
            kotlin.jvm.internal.l.m(r0)
            throw r4
        L68:
            kotlin.jvm.internal.l.m(r0)
            throw r4
    }
}
