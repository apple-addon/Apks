package com.apple.android.music.collection.mediaapi.viewmodel;

import p139G9.C1608c;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11161o implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlaylistEditViewModel f40810a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1608c f40811b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f40812c;

    public /* synthetic */ C11161o(PlaylistEditViewModel playlistEditViewModel, C1608c c1608c, int i10) {
        this.f40810a = playlistEditViewModel;
        this.f40811b = c1608c;
        this.f40812c = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        return PlaylistEditViewModel.sessionObserver$lambda$2$lambda$1$lambda$0(this.f40810a, this.f40811b, this.f40812c);
    }
}
