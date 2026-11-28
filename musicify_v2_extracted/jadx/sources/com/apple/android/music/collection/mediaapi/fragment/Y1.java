package com.apple.android.music.collection.mediaapi.fragment;

import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import p338q8.AbstractC6131tb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Y1 extends RecyclerView.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlaylistFragment f39071a;

    public Y1(PlaylistFragment playlistFragment) {
        this.f39071a = playlistFragment;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public final boolean a(int i10, int i11) {
        boolean z10 = i11 < 0;
        PlaylistFragment playlistFragment = this.f39071a;
        AbstractC6131tb abstractC6131tb = playlistFragment.f38934d;
        if (abstractC6131tb == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        AppBarLayout collapsingSearchAppBar = abstractC6131tb.f73566b0;
        kotlin.jvm.internal.l.f(collapsingSearchAppBar, "collapsingSearchAppBar");
        PlaylistFragment.N1(collapsingSearchAppBar, (z10 || playlistFragment.F1()) ? false : true);
        return false;
    }
}
