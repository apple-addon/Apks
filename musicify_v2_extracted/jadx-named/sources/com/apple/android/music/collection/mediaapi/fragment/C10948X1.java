package com.apple.android.music.collection.mediaapi.fragment;

import android.animation.ObjectAnimator;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.google.android.material.appbar.AppBarLayout;
import kotlin.jvm.internal.C19981l;
import p829q8.AbstractC22656tb;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.X1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10948X1 extends RecyclerView.AbstractC9418s {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlaylistFragment f40229a;

    public C10948X1(PlaylistFragment playlistFragment) {
        this.f40229a = playlistFragment;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9418s
    /* JADX INFO: renamed from: a */
    public final void mo13322a(RecyclerView recyclerView, int i10) {
        PlaylistFragment playlistFragment = this.f40229a;
        boolean z10 = false;
        if (i10 == 0) {
            AbstractC22656tb abstractC22656tb = playlistFragment.f40106d;
            if (abstractC22656tb == null) {
                C19981l.m26531m("mBinding");
                throw null;
            }
            AppBarLayout collapsingSearchAppBar = abstractC22656tb.f75274b0;
            C19981l.m26524f(collapsingSearchAppBar, "collapsingSearchAppBar");
            PlaylistFragment.m15526N1(collapsingSearchAppBar, !playlistFragment.m15535F1());
        } else if (i10 == 1) {
            recyclerView.requestFocus();
            z10 = true;
        }
        playlistFragment.f40089H = z10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9418s
    /* JADX INFO: renamed from: c */
    public final void mo13323c(RecyclerView recyclerView, int i10, int i11) {
        C19981l.m26525g(recyclerView, "recyclerView");
        PlaylistFragment playlistFragment = this.f40229a;
        AbstractC22656tb abstractC22656tb = playlistFragment.f40106d;
        if (abstractC22656tb == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        View view = abstractC22656tb.f75281i0.f31017d;
        C19981l.m26524f(view, "getRoot(...)");
        AbstractC22656tb abstractC22656tb2 = playlistFragment.f40106d;
        if (abstractC22656tb2 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        ConstraintLayout collectionSearchViewContent = abstractC22656tb2.f75281i0.f72685X;
        C19981l.m26524f(collectionSearchViewContent, "collectionSearchViewContent");
        if (view.getVisibility() != 0 || i11 <= 0 || collectionSearchViewContent.getTranslationY() != 0.0f || playlistFragment.m15535F1()) {
            return;
        }
        ObjectAnimator objectAnimator = playlistFragment.f40090L;
        if ((objectAnimator == null || !objectAnimator.isStarted()) && playlistFragment.f40092Q == null) {
            Object tag = collectionSearchViewContent.getTag(R.id.original_height);
            Integer num = tag instanceof Integer ? (Integer) tag : null;
            if (num != null) {
                playlistFragment.m15544u1(num.intValue(), false);
            }
        }
    }
}
