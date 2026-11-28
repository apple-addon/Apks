package com.apple.android.music.common.actionsheet.lyrics;

import android.view.View;
import com.apple.android.music.common.actionsheet.DialogC3430v;
import com.apple.android.music.player.viewmodel.PlayerLyricsViewModel;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends BottomSheetBehavior.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DialogC3430v f41078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ShareLyricsActionSheetFragment f41079b;

    public g(DialogC3430v dialogC3430v, ShareLyricsActionSheetFragment shareLyricsActionSheetFragment) {
        this.f41078a = dialogC3430v;
        this.f41079b = shareLyricsActionSheetFragment;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.c
    public final void c(View view, int i10) {
        if (i10 == 1 || i10 == 3) {
            this.f41078a.f41127U.I(this);
            String str = ShareLyricsActionSheetFragment.f40971b0;
            PlayerLyricsViewModel playerLyricsViewModel = this.f41079b.f40979Q;
            if (playerLyricsViewModel != null) {
                playerLyricsViewModel.notifyShareLyricsLifetime(PlayerLyricsViewModel.d.VISIBLE);
            } else {
                kotlin.jvm.internal.l.m("mLyricsViewModel");
                throw null;
            }
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.c
    public final void b(View view, float f10) {
    }
}
