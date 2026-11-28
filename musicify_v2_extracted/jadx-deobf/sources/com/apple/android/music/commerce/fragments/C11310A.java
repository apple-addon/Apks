package com.apple.android.music.commerce.fragments;

import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.InterfaceC9141K;
import androidx.paging.AbstractC9299T;
import com.airbnb.epoxy.paging.PagedListEpoxyController;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.room.PaginatedPathRoomFragment;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11310A implements InterfaceC9141K {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f41225a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ComponentCallbacksC9028o f41226b;

    public /* synthetic */ C11310A(ComponentCallbacksC9028o componentCallbacksC9028o, int i10) {
        this.f41225a = i10;
        this.f41226b = componentCallbacksC9028o;
    }

    @Override // androidx.lifecycle.InterfaceC9141K
    public final void onChanged(Object obj) {
        ComponentCallbacksC9028o componentCallbacksC9028o = this.f41226b;
        switch (this.f41225a) {
            case 0:
                ((PriceChangeFragment) componentCallbacksC9028o).m15730j1(false, false);
                break;
            default:
                AbstractC9299T<MediaEntity> abstractC9299T = (AbstractC9299T) obj;
                int i10 = PaginatedPathRoomFragment.f49961j;
                PaginatedPathRoomFragment paginatedPathRoomFragment = (PaginatedPathRoomFragment) componentCallbacksC9028o;
                PagedListEpoxyController pagedListEpoxyController = (PagedListEpoxyController) paginatedPathRoomFragment.f49913c;
                if (pagedListEpoxyController != null) {
                    pagedListEpoxyController.submitList(abstractC9299T);
                }
                paginatedPathRoomFragment.f49962g = abstractC9299T;
                break;
        }
    }
}
