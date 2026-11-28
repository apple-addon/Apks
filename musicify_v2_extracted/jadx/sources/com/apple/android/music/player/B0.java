package com.apple.android.music.player;

import I6.C1306b;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.playback.model.PlayerQueueItem;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class B0 extends F0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f45929b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f45930a;

    @Override // com.apple.android.music.player.F0
    public final void a(MediaPlayerController mediaPlayerController) {
        mediaPlayerController.removeListener(this);
        mediaPlayerController.addListener(this);
    }

    public final void b(PlayerQueueItem playerQueueItem) {
        p522zh.q qVarF;
        M6.d dVar;
        int i10 = 0;
        boolean z10 = this.f45930a != 0;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f45930a;
        if (!z10 || jCurrentTimeMillis <= 5000) {
            playerQueueItem.getItem().getPersistentId();
            return;
        }
        playerQueueItem.getItem().getPersistentId();
        if (playerQueueItem.getItem().isLiveRadio()) {
            return;
        }
        playerQueueItem.getPlaybackQueueId();
        playerQueueItem.getItem().getPersistentId();
        M6.d dVar2 = null;
        if (playerQueueItem.getItem() != null) {
            if (playerQueueItem.getItem().getPersistentId() > 0) {
                dVar = new M6.d(MediaLibrary.e.EntityTypeTrack, M6.d.b.ID_TYPE_PID, playerQueueItem.getItem().getPersistentId());
            } else if (playerQueueItem.getItem().getSubscriptionStoreId() != null && playerQueueItem.getItem().getSubscriptionStoreId().length() > 0) {
                try {
                    dVar = new M6.d(MediaLibrary.e.EntityTypeTrack, M6.d.b.ID_TYPE_SUBSCRIPTION_STORE_ID, Long.parseLong(playerQueueItem.getItem().getSubscriptionStoreId()));
                } catch (NumberFormatException unused) {
                }
            }
            dVar2 = dVar;
        }
        if (dVar2 == null) {
            playerQueueItem.getItem().getPersistentId();
            return;
        }
        if (com.apple.android.medialibrary.library.a.d0() == null) {
            playerQueueItem.getItem().getPersistentId();
            return;
        }
        com.apple.android.medialibrary.library.a aVar = (com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0();
        if (aVar.isReady()) {
            SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = aVar.f37778g;
            C1306b c1306b = new C1306b(((AtomicInteger) aVar.f37776e.f3194a).getAndIncrement(), "b", aVar);
            c1306b.f7277f = sVMediaLibraryPtr;
            c1306b.f7278g = dVar2;
            ExecutorService executorService = I6.V.f7270e;
            Oh.o oVar = Wh.a.f25060a;
            Mh.o oVarL = c1306b.l(new Oh.d(executorService));
            E6.a aVar2 = aVar.f37775d;
            qVarF = new Mh.g(new Mh.d(new Mh.f(oVarL, new G6.i(c1306b, aVar2)), new G6.h(c1306b, aVar2)), new G6.j(c1306b, aVar2)).f(new A6.g(aVar, i10));
        } else {
            qVarF = p522zh.m.e(new A6.b("addItemToHistoryPlaylist error, state = " + aVar.f37779h));
        }
        qVarF.b(new A0(0));
    }

    @Override // com.apple.android.music.player.Y, com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onCurrentItemChanged(MediaPlayerController mediaPlayerController, PlayerQueueItem playerQueueItem, PlayerQueueItem playerQueueItem2) {
        if (playerQueueItem != null) {
            b(playerQueueItem);
            this.f45930a = System.currentTimeMillis();
        }
    }

    @Override // com.apple.android.music.player.Y, com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onItemEnded(MediaPlayerController mediaPlayerController, PlayerQueueItem playerQueueItem, long j10) {
        b(playerQueueItem);
        this.f45930a = System.currentTimeMillis();
    }

    @Override // com.apple.android.music.player.Y, com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPlaybackStateChanged(MediaPlayerController mediaPlayerController, int i10, int i11) {
        if (i11 == 1) {
            this.f45930a = System.currentTimeMillis();
            return;
        }
        PlayerQueueItem currentItem = mediaPlayerController.getCurrentItem();
        if (currentItem != null) {
            b(currentItem);
        }
        this.f45930a = 0L;
    }
}
