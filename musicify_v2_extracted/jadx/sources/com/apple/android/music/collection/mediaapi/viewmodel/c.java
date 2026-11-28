package com.apple.android.music.collection.mediaapi.viewmodel;

import Qj.u0;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.replayinapp.ReplayRoomFragment;
import p202ja.C5107c;
import p202ja.E0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39615a;

    public /* synthetic */ c(int i10) {
        this.f39615a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f39615a) {
            case 0:
                return AddMusicSuggestionsViewModel.mLikedTracksResult_delegate$lambda$2();
            case 1:
                C5107c.f60731a.getClass();
                E0 e0F = C5107c.f();
                Boolean bool = Boolean.FALSE;
                return Q0.E(e0F.c(C5107c.w, bool), C5107c.f60733b, u0.a.f16218a, bool);
            default:
                return ReplayRoomFragment.rememberActionItems$lambda$8$lambda$4();
        }
    }
}
