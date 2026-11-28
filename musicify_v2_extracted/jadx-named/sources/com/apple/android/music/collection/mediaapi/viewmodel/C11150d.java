package com.apple.android.music.collection.mediaapi.viewmodel;

import p803oi.InterfaceC21222a;
import p920w0.C23868A3;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11150d implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40794a;

    public /* synthetic */ C11150d(int i10) {
        this.f40794a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f40794a) {
            case 0:
                return AddMusicSuggestionsViewModel.mRecentlyPlayedTracksResult_delegate$lambda$3();
            default:
                return new C23868A3();
        }
    }
}
