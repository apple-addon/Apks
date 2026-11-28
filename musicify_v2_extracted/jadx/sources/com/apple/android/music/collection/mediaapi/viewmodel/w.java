package com.apple.android.music.collection.mediaapi.viewmodel;

import com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent;
import com.apple.android.music.player.mediarouter.cast.MusicTokenProvider;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w implements OnDuplicatesDialogEvent.a, Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f39649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39650b;

    public /* synthetic */ w(Object obj, Object obj2) {
        this.f39649a = obj;
        this.f39650b = obj2;
    }

    @Override // com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent.a
    public void a(boolean z10) {
        SelectPlaylistViewModel.addSelectedItemToPlaylist$lambda$9$lambda$8((OnDuplicatesDialogEvent) this.f39649a, (SelectPlaylistViewModel) this.f39650b, z10);
    }

    @Override // Dh.e
    public void accept(Object obj) throws Throwable {
        ((MusicTokenProvider) this.f39649a).lambda$fetchCastBag$1((p522zh.n) this.f39650b, (String) obj);
    }
}
