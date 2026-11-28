package com.apple.android.music.collection.mediaapi.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w implements com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent.a, Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39650b;

    public /* synthetic */ w(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            r0.f39649a = r1
            r0.f39650b = r2
            r0.<init>()
            return
    }

    @Override // com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent.a
    public void a(boolean r2) {
            r1 = this;
            java.lang.Object r0 = r1.f39649a
            com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent r0 = (com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent) r0
            java.lang.Object r1 = r1.f39650b
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r1 = (com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel) r1
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel.c(r0, r1, r2)
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r2) {
            r1 = this;
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r0 = r1.f39649a
            com.apple.android.music.player.mediarouter.cast.MusicTokenProvider r0 = (com.apple.android.music.player.mediarouter.cast.MusicTokenProvider) r0
            java.lang.Object r1 = r1.f39650b
            zh.n r1 = (p522zh.n) r1
            com.apple.android.music.player.mediarouter.cast.MusicTokenProvider.b(r0, r2, r1)
            return
    }
}
