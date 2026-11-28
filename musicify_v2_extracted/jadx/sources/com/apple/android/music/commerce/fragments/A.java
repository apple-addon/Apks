package com.apple.android.music.commerce.fragments;

import androidx.fragment.app.ComponentCallbacksC2867o;
import com.airbnb.epoxy.paging.PagedListEpoxyController;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.room.PaginatedPathRoomFragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class A implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ComponentCallbacksC2867o f40046b;

    public /* synthetic */ A(ComponentCallbacksC2867o componentCallbacksC2867o, int i10) {
        this.f40045a = i10;
        this.f40046b = componentCallbacksC2867o;
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(Object obj) {
        ComponentCallbacksC2867o componentCallbacksC2867o = this.f40046b;
        switch (this.f40045a) {
            case 0:
                ((PriceChangeFragment) componentCallbacksC2867o).j1(false, false);
                break;
            default:
                androidx.paging.T<MediaEntity> t9 = (androidx.paging.T) obj;
                int i10 = PaginatedPathRoomFragment.f48601j;
                PaginatedPathRoomFragment paginatedPathRoomFragment = (PaginatedPathRoomFragment) componentCallbacksC2867o;
                PagedListEpoxyController pagedListEpoxyController = (PagedListEpoxyController) paginatedPathRoomFragment.f48555c;
                if (pagedListEpoxyController != null) {
                    pagedListEpoxyController.submitList(t9);
                }
                paginatedPathRoomFragment.f48602g = t9;
                break;
        }
    }
}
