package com.apple.android.music.collection.mediaapi.fragment;

import android.animation.ObjectAnimator;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.google.android.material.appbar.AppBarLayout;
import p338q8.AbstractC6131tb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class X1 extends RecyclerView.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlaylistFragment f39053a;

    public X1(PlaylistFragment playlistFragment) {
        this.f39053a = playlistFragment;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public final void a(RecyclerView recyclerView, int i10) {
        PlaylistFragment playlistFragment = this.f39053a;
        boolean z10 = false;
        if (i10 == 0) {
            AbstractC6131tb abstractC6131tb = playlistFragment.f38934d;
            if (abstractC6131tb == null) {
                kotlin.jvm.internal.l.m("mBinding");
                throw null;
            }
            AppBarLayout collapsingSearchAppBar = abstractC6131tb.f73566b0;
            kotlin.jvm.internal.l.f(collapsingSearchAppBar, "collapsingSearchAppBar");
            PlaylistFragment.N1(collapsingSearchAppBar, !playlistFragment.F1());
        } else if (i10 == 1) {
            recyclerView.requestFocus();
            z10 = true;
        }
        playlistFragment.f38917H = z10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public final void c(RecyclerView recyclerView, int i10, int i11) {
        kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
        PlaylistFragment playlistFragment = this.f39053a;
        AbstractC6131tb abstractC6131tb = playlistFragment.f38934d;
        if (abstractC6131tb == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        View view = abstractC6131tb.f73573i0.f30564d;
        kotlin.jvm.internal.l.f(view, "getRoot(...)");
        AbstractC6131tb abstractC6131tb2 = playlistFragment.f38934d;
        if (abstractC6131tb2 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        ConstraintLayout collectionSearchViewContent = abstractC6131tb2.f73573i0.f70977X;
        kotlin.jvm.internal.l.f(collectionSearchViewContent, "collectionSearchViewContent");
        if (view.getVisibility() != 0 || i11 <= 0 || collectionSearchViewContent.getTranslationY() != 0.0f || playlistFragment.F1()) {
            return;
        }
        ObjectAnimator objectAnimator = playlistFragment.f38918L;
        if ((objectAnimator == null || !objectAnimator.isStarted()) && playlistFragment.f38920Q == null) {
            Object tag = collectionSearchViewContent.getTag(R.id.original_height);
            Integer num = tag instanceof Integer ? (Integer) tag : null;
            if (num != null) {
                playlistFragment.u1(num.intValue(), false);
            }
        }
    }
}
