package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C0 extends com.apple.android.music.common.r {
    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final void z(int r3, android.view.View r4, com.apple.android.music.model.CollectionItemView r5) {
            r2 = this;
            boolean r0 = r5 instanceof com.apple.android.music.model.ItemWrapper
            if (r0 == 0) goto La
            com.apple.android.music.model.ItemWrapper r5 = (com.apple.android.music.model.ItemWrapper) r5
            com.apple.android.music.model.CollectionItemView r5 = r5.getSourceItem()
        La:
            com.apple.android.music.common.activity.BaseActivity r0 = r2.K()
            boolean r0 = com.apple.android.music.common.r.R(r0, r5)
            if (r0 == 0) goto L27
            com.apple.android.music.common.activity.BaseActivity r2 = r2.K()
            com.apple.android.music.common.activity.PlayerActivity r2 = (com.apple.android.music.common.activity.PlayerActivity) r2
            android.widget.FrameLayout r2 = r2.e1()
            com.google.android.material.bottomsheet.BottomSheetBehavior r2 = com.google.android.material.bottomsheet.BottomSheetBehavior.D(r2)
            r3 = 4
            r2.M(r3)
            return
        L27:
            if (r5 == 0) goto L5c
            int r0 = r5.getContentType()
            r1 = 1
            if (r0 == r1) goto L48
            r1 = 2
            if (r0 == r1) goto L48
            r1 = 14
            if (r0 == r1) goto L48
            r1 = 31
            if (r0 == r1) goto L48
            r1 = 36
            if (r0 == r1) goto L48
            r1 = 42
            if (r0 == r1) goto L48
            r0 = 0
            r2.a0(r5, r4, r3, r0)
            return
        L48:
            J9.a r3 = r2.f41695b
            if (r3 != 0) goto L5c
            r2.K()
            com.apple.android.music.common.r.h0(r5)
            com.apple.android.music.common.activity.BaseActivity r2 = r2.K()
            r3 = 0
            android.util.Pair[] r3 = new android.util.Pair[r3]
            com.apple.android.music.player.L0.u(r5, r2, r3)
        L5c:
            return
    }
}
