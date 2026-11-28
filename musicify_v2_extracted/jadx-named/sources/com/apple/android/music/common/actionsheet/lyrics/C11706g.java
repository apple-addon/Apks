package com.apple.android.music.common.actionsheet.lyrics;

import android.view.View;
import com.apple.android.music.common.actionsheet.DialogC11724v;
import com.apple.android.music.player.viewmodel.PlayerLyricsViewModel;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.lyrics.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11706g extends BottomSheetBehavior.AbstractC17558c {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ DialogC11724v f42270a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ShareLyricsActionSheetFragment f42271b;

    public C11706g(DialogC11724v dialogC11724v, ShareLyricsActionSheetFragment shareLyricsActionSheetFragment) {
        this.f42270a = dialogC11724v;
        this.f42271b = shareLyricsActionSheetFragment;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC17558c
    /* JADX INFO: renamed from: c */
    public final void mo15935c(View view, int i10) {
        if (i10 == 1 || i10 == 3) {
            this.f42270a.f42319U.m22235I(this);
            String str = ShareLyricsActionSheetFragment.f42162b0;
            PlayerLyricsViewModel playerLyricsViewModel = this.f42271b.f42170Q;
            if (playerLyricsViewModel != null) {
                playerLyricsViewModel.notifyShareLyricsLifetime(PlayerLyricsViewModel.EnumC13895d.VISIBLE);
            } else {
                C19981l.m26531m("mLyricsViewModel");
                throw null;
            }
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC17558c
    /* JADX INFO: renamed from: b */
    public final void mo15934b(View view, float f10) {
    }
}
