package com.apple.android.music.player;

import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.playback.model.PlayerQueueItem;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import p006A6.C0076b;
import p006A6.C0081g;
import p094E6.C1002a;
import p1000zh.AbstractC25927m;
import p1000zh.InterfaceC25931q;
import p136G6.C1569h;
import p136G6.C1570i;
import p136G6.C1571j;
import p177I6.AbstractC2287V;
import p177I6.C2289b;
import p259M6.C3651d;
import p270Mh.C3750d;
import p270Mh.C3752f;
import p270Mh.C3753g;
import p270Mh.C3761o;
import p311Oh.C4507d;
import p311Oh.C4518o;
import p475Wh.C7482a;

/* JADX INFO: renamed from: com.apple.android.music.player.B0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13586B0 extends AbstractC13594F0 {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f47193b = 0;

    /* JADX INFO: renamed from: a */
    public long f47194a;

    @Override // com.apple.android.music.player.AbstractC13594F0
    /* JADX INFO: renamed from: a */
    public final void mo17200a(MediaPlayerController mediaPlayerController) {
        mediaPlayerController.removeListener(this);
        mediaPlayerController.addListener(this);
    }

    /* JADX INFO: renamed from: b */
    public final void m17201b(PlayerQueueItem playerQueueItem) {
        InterfaceC25931q interfaceC25931qM32292f;
        C3651d c3651d;
        int i10 = 0;
        boolean z10 = this.f47194a != 0;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f47194a;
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
        C3651d c3651d2 = null;
        if (playerQueueItem.getItem() != null) {
            if (playerQueueItem.getItem().getPersistentId() > 0) {
                c3651d = new C3651d(MediaLibrary.EnumC10500e.EntityTypeTrack, C3651d.b.ID_TYPE_PID, playerQueueItem.getItem().getPersistentId());
            } else if (playerQueueItem.getItem().getSubscriptionStoreId() != null && playerQueueItem.getItem().getSubscriptionStoreId().length() > 0) {
                try {
                    c3651d = new C3651d(MediaLibrary.EnumC10500e.EntityTypeTrack, C3651d.b.ID_TYPE_SUBSCRIPTION_STORE_ID, Long.parseLong(playerQueueItem.getItem().getSubscriptionStoreId()));
                } catch (NumberFormatException unused) {
                }
            }
            c3651d2 = c3651d;
        }
        if (c3651d2 == null) {
            playerQueueItem.getItem().getPersistentId();
            return;
        }
        if (C10503a.m15114d0() == null) {
            playerQueueItem.getItem().getPersistentId();
            return;
        }
        C10503a c10503a = (C10503a) C10503a.m15114d0();
        if (c10503a.isReady()) {
            SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = c10503a.f38371g;
            C2289b c2289b = new C2289b(((AtomicInteger) c10503a.f38369e.f3199a).getAndIncrement(), "b", c10503a);
            c2289b.f7352f = sVMediaLibraryPtr;
            c2289b.f7353g = c3651d2;
            ExecutorService executorService = AbstractC2287V.f7345e;
            C4518o c4518o = C7482a.f25397a;
            C3761o c3761oM32296l = c2289b.m32296l(new C4507d(executorService));
            C1002a c1002a = c10503a.f38368d;
            interfaceC25931qM32292f = new C3753g(new C3750d(new C3752f(c3761oM32296l, new C1570i(c2289b, c1002a)), new C1569h(c2289b, c1002a)), new C1571j(c2289b, c1002a)).m32292f(new C0081g(c10503a, i10));
        } else {
            interfaceC25931qM32292f = AbstractC25927m.m32286e(new C0076b("addItemToHistoryPlaylist error, state = " + c10503a.f38372h));
        }
        interfaceC25931qM32292f.mo32290b(new C13584A0(0));
    }

    @Override // com.apple.android.music.player.C13637Y, com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onCurrentItemChanged(MediaPlayerController mediaPlayerController, PlayerQueueItem playerQueueItem, PlayerQueueItem playerQueueItem2) {
        if (playerQueueItem != null) {
            m17201b(playerQueueItem);
            this.f47194a = System.currentTimeMillis();
        }
    }

    @Override // com.apple.android.music.player.C13637Y, com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onItemEnded(MediaPlayerController mediaPlayerController, PlayerQueueItem playerQueueItem, long j10) {
        m17201b(playerQueueItem);
        this.f47194a = System.currentTimeMillis();
    }

    @Override // com.apple.android.music.player.C13637Y, com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPlaybackStateChanged(MediaPlayerController mediaPlayerController, int i10, int i11) {
        if (i11 == 1) {
            this.f47194a = System.currentTimeMillis();
            return;
        }
        PlayerQueueItem currentItem = mediaPlayerController.getCurrentItem();
        if (currentItem != null) {
            m17201b(currentItem);
        }
        this.f47194a = 0L;
    }
}
