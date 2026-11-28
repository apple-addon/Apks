package com.apple.android.music.common.actionsheet.lyrics;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends com.google.android.material.bottomsheet.BottomSheetBehavior.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.actionsheet.DialogC3430v f41078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment f41079b;

    public g(com.apple.android.music.common.actionsheet.DialogC3430v r1, com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r2) {
            r0 = this;
            r0.f41078a = r1
            r0.f41079b = r2
            r0.<init>()
            return
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.c
    public final void b(android.view.View r1, float r2) {
            r0 = this;
            return
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.c
    public final void c(android.view.View r1, int r2) {
            r0 = this;
            r1 = 1
            if (r2 == r1) goto L7
            r1 = 3
            if (r2 == r1) goto L7
            return
        L7:
            com.apple.android.music.common.actionsheet.v r1 = r0.f41078a
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r1 = r1.f41127U
            r1.I(r0)
            java.lang.String r1 = com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.f40971b0
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r0 = r0.f41079b
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r0 = r0.f40979Q
            if (r0 == 0) goto L1c
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$d r1 = com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.d.VISIBLE
            r0.notifyShareLyricsLifetime(r1)
            return
        L1c:
            java.lang.String r0 = "mLyricsViewModel"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }
}
