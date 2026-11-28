package com.apple.android.music.common.actionsheet.lyrics;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class h implements android.view.View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.actionsheet.DialogC3430v f41080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment f41081b;

    public h(com.apple.android.music.common.actionsheet.DialogC3430v r1, com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r2) {
            r0 = this;
            r0.<init>()
            r0.f41080a = r1
            r0.f41081b = r2
            return
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
            r0 = this;
            r1.removeOnLayoutChangeListener(r0)
            com.apple.android.music.common.actionsheet.v r1 = r0.f41080a
            android.view.Window r2 = r1.getWindow()
            if (r2 == 0) goto L1b
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r0 = r0.f41081b
            android.content.Context r0 = r0.requireContext()
            r3 = 2131099698(0x7f060032, float:1.7811757E38)
            int r0 = r0.getColor(r3)
            r2.setNavigationBarColor(r0)
        L1b:
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r0 = r1.f41127U
            r1 = 3
            r0.M(r1)
            return
    }
}
