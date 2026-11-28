package com.apple.android.music.common;

import android.util.Pair;
import android.view.View;
import com.apple.android.music.common.activity.PlayerActivity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.ItemWrapper;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C0 extends r {
    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final void z(int i10, View view, CollectionItemView collectionItemView) {
        if (collectionItemView instanceof ItemWrapper) {
            collectionItemView = ((ItemWrapper) collectionItemView).getSourceItem();
        }
        if (r.R(K(), collectionItemView)) {
            BottomSheetBehavior.D(((PlayerActivity) K()).e1()).M(4);
            return;
        }
        if (collectionItemView != null) {
            int contentType = collectionItemView.getContentType();
            if (contentType != 1 && contentType != 2 && contentType != 14 && contentType != 31 && contentType != 36 && contentType != 42) {
                a0(collectionItemView, view, i10, null);
            } else if (this.f41695b == null) {
                K();
                r.h0(collectionItemView);
                com.apple.android.music.player.L0.u(collectionItemView, K(), new Pair[0]);
            }
        }
    }
}
