package com.apple.android.music.collection.mediaapi.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlaylistEditViewModel f39632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ G9.c f39633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f39634c;

    public /* synthetic */ o(PlaylistEditViewModel playlistEditViewModel, G9.c cVar, int i10) {
        this.f39632a = playlistEditViewModel;
        this.f39633b = cVar;
        this.f39634c = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        return PlaylistEditViewModel.sessionObserver$lambda$2$lambda$1$lambda$0(this.f39632a, this.f39633b, this.f39634c);
    }
}
