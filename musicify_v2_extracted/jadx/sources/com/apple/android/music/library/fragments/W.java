package com.apple.android.music.library.fragments;

import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.common.layoutmanager.SpaceItemDecorationGridLayoutManager;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class W extends RecyclerView.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SpaceItemDecorationGridLayoutManager f43963a;

    public W(LibraryRecentlyAddedFragment libraryRecentlyAddedFragment, SpaceItemDecorationGridLayoutManager spaceItemDecorationGridLayoutManager) {
        this.f43963a = spaceItemDecorationGridLayoutManager;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final void d(int i10, int i11) {
        if (i10 == 0) {
            SpaceItemDecorationGridLayoutManager spaceItemDecorationGridLayoutManager = this.f43963a;
            int i12 = LibraryRecentlyAddedFragment.f43917b0;
            if (spaceItemDecorationGridLayoutManager.e1() == 0) {
                spaceItemDecorationGridLayoutManager.u1(0, spaceItemDecorationGridLayoutManager.I(0).getTop());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final void e(int i10, int i11) {
        if (i11 == 0) {
            SpaceItemDecorationGridLayoutManager spaceItemDecorationGridLayoutManager = this.f43963a;
            int i12 = LibraryRecentlyAddedFragment.f43917b0;
            if (spaceItemDecorationGridLayoutManager.e1() == 0) {
                spaceItemDecorationGridLayoutManager.u1(0, spaceItemDecorationGridLayoutManager.I(0).getTop());
            }
        }
    }
}
