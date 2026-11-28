package com.apple.android.music.collection.mediaapi.viewmodel;

import com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent;
import com.apple.android.music.player.mediarouter.cast.MusicTokenProvider;
import p083Dh.InterfaceC0873e;
import p1000zh.InterfaceC25928n;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11169w implements OnDuplicatesDialogEvent.InterfaceC10506a, InterfaceC0873e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f40827a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f40828b;

    public /* synthetic */ C11169w(Object obj, Object obj2) {
        this.f40827a = obj;
        this.f40828b = obj2;
    }

    @Override // com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent.InterfaceC10506a
    /* JADX INFO: renamed from: a */
    public void mo3650a(boolean z10) {
        SelectPlaylistViewModel.addSelectedItemToPlaylist$lambda$9$lambda$8((OnDuplicatesDialogEvent) this.f40827a, (SelectPlaylistViewModel) this.f40828b, z10);
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) throws Throwable {
        ((MusicTokenProvider) this.f40827a).lambda$fetchCastBag$1((InterfaceC25928n) this.f40828b, (String) obj);
    }
}
