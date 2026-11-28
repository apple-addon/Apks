package com.apple.android.music.collection.mediaapi.fragment;

import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import kotlin.jvm.internal.C19981l;
import p829q8.AbstractC22656tb;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.Y1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10951Y1 extends RecyclerView.AbstractC9416q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlaylistFragment f40247a;

    public C10951Y1(PlaylistFragment playlistFragment) {
        this.f40247a = playlistFragment;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9416q
    /* JADX INFO: renamed from: a */
    public final boolean mo13318a(int i10, int i11) {
        boolean z10 = i11 < 0;
        PlaylistFragment playlistFragment = this.f40247a;
        AbstractC22656tb abstractC22656tb = playlistFragment.f40106d;
        if (abstractC22656tb == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        AppBarLayout collapsingSearchAppBar = abstractC22656tb.f75274b0;
        C19981l.m26524f(collapsingSearchAppBar, "collapsingSearchAppBar");
        PlaylistFragment.m15526N1(collapsingSearchAppBar, (z10 || playlistFragment.m15535F1()) ? false : true);
        return false;
    }
}
