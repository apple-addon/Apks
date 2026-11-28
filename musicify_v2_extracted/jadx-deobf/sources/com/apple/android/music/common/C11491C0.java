package com.apple.android.music.common;

import android.util.Pair;
import android.view.View;
import com.apple.android.music.common.activity.PlayerActivity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.ItemWrapper;
import com.apple.android.music.player.C13606L0;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: renamed from: com.apple.android.music.common.C0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11491C0 extends C11931r {
    @Override // com.apple.android.music.common.C11931r, com.apple.android.music.common.InterfaceC11571R0
    /* JADX INFO: renamed from: z */
    public final void mo2737z(int i10, View view, CollectionItemView collectionItemView) {
        if (collectionItemView instanceof ItemWrapper) {
            collectionItemView = ((ItemWrapper) collectionItemView).getSourceItem();
        }
        if (C11931r.m16055R(m16067K(), collectionItemView)) {
            BottomSheetBehavior.m22228D(((PlayerActivity) m16067K()).m15992e1()).m22239M(4);
            return;
        }
        if (collectionItemView != null) {
            int contentType = collectionItemView.getContentType();
            if (contentType != 1 && contentType != 2 && contentType != 14 && contentType != 31 && contentType != 36 && contentType != 42) {
                m16077a0(collectionItemView, view, i10, null);
            } else if (this.f42888b == null) {
                m16067K();
                C11931r.m16058h0(collectionItemView);
                C13606L0.m17246u(collectionItemView, m16067K(), new Pair[0]);
            }
        }
    }
}
