package com.apple.android.music.library.fragments;

import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.common.layoutmanager.SpaceItemDecorationGridLayoutManager;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12733W extends RecyclerView.AbstractC9407h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SpaceItemDecorationGridLayoutManager f45189a;

    public C12733W(LibraryRecentlyAddedFragment libraryRecentlyAddedFragment, SpaceItemDecorationGridLayoutManager spaceItemDecorationGridLayoutManager) {
        this.f45189a = spaceItemDecorationGridLayoutManager;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
    /* JADX INFO: renamed from: d */
    public final void mo209d(int i10, int i11) {
        if (i10 == 0) {
            SpaceItemDecorationGridLayoutManager spaceItemDecorationGridLayoutManager = this.f45189a;
            int i12 = LibraryRecentlyAddedFragment.f45143b0;
            if (spaceItemDecorationGridLayoutManager.m13398e1() == 0) {
                spaceItemDecorationGridLayoutManager.mo13417u1(0, spaceItemDecorationGridLayoutManager.m13578I(0).getTop());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9407h
    /* JADX INFO: renamed from: e */
    public final void mo210e(int i10, int i11) {
        if (i11 == 0) {
            SpaceItemDecorationGridLayoutManager spaceItemDecorationGridLayoutManager = this.f45189a;
            int i12 = LibraryRecentlyAddedFragment.f45143b0;
            if (spaceItemDecorationGridLayoutManager.m13398e1() == 0) {
                spaceItemDecorationGridLayoutManager.mo13417u1(0, spaceItemDecorationGridLayoutManager.m13578I(0).getTop());
            }
        }
    }
}
