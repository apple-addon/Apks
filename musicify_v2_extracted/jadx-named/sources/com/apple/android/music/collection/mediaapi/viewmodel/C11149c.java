package com.apple.android.music.collection.mediaapi.viewmodel;

import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.replayinapp.ReplayRoomFragment;
import p355Qj.InterfaceC4893u0;
import p712ja.C19374E0;
import p712ja.C19422c;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11149c implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40793a;

    public /* synthetic */ C11149c(int i10) {
        this.f40793a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f40793a) {
            case 0:
                return AddMusicSuggestionsViewModel.mLikedTracksResult_delegate$lambda$2();
            case 1:
                C19422c.f62311a.getClass();
                C19374E0 c19374e0M25780f = C19422c.m25780f();
                Boolean bool = Boolean.FALSE;
                return C12947Q0.m16667E(c19374e0M25780f.m25678c(C19422c.f62341w, bool), C19422c.f62313b, InterfaceC4893u0.a.f16418a, bool);
            default:
                return ReplayRoomFragment.rememberActionItems$lambda$8$lambda$4();
        }
    }
}
