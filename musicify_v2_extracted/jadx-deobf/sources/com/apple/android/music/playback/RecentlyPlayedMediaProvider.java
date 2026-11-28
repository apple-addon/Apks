package com.apple.android.music.playback;

import android.content.Context;
import bi.C10085x;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.playback.model.MediaPlayerException;
import com.apple.android.music.playback.model.PlayerMediaItem;
import com.apple.android.music.playback.model.PlayerQueueItem;
import com.apple.android.music.playback.queue.PlaybackModeContainer;
import com.apple.android.music.playback.queue.PlaybackQueueItemsAdded;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p149Gj.C1732w;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p434Uf.C6811m0;
import p987z3.C25741t;
import p987z3.C25744w;
import p987z3.C25746y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 G2\u00020\u00012\u00020\u0002:\u0001GB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u00112\u0006\u0010\r\u001a\u00020\u0007H\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010#\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b%\u0010\u001fJ\u001f\u0010'\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\u000eH\u0016¢\u0006\u0004\b'\u0010(J'\u0010,\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010)\u001a\u00020\u00162\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J'\u0010/\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00142\u000e\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0011H\u0016¢\u0006\u0004\b/\u00100J\u001f\u00103\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\u001f\u00107\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b7\u00108J!\u0010;\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010:\u001a\u0004\u0018\u000109H\u0016¢\u0006\u0004\b;\u0010<J\u001f\u0010>\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010=\u001a\u00020 H\u0016¢\u0006\u0004\b>\u0010?J\u001f\u0010A\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010@\u001a\u00020 H\u0016¢\u0006\u0004\bA\u0010?R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010B\u001a\u0004\bC\u0010DR\u0018\u0010E\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006H"}, m26487d2 = {"Lcom/apple/android/music/playback/RecentlyPlayedMediaProvider;", "Lcom/apple/android/music/playback/BrowserMediaProvider;", "Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "id", "title", "Lz3/w;", "createPlayableMediaItem", "(Ljava/lang/String;Ljava/lang/String;)Lz3/w;", "parentId", "", "canProvideMediaForParentId", "(Ljava/lang/String;)Z", "", "provideMediaForParentId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/playback/controller/MediaPlayerController;", "playerController", "Lcom/apple/android/music/playback/model/PlayerQueueItem;", "previousItem", "currentItem", "", "onCurrentItemChanged", "(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/PlayerQueueItem;Lcom/apple/android/music/playback/model/PlayerQueueItem;)V", "onMetadataUpdated", "(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/PlayerQueueItem;)V", "onPlayerStateRestored", "(Lcom/apple/android/music/playback/controller/MediaPlayerController;)V", "", "previousState", "currentState", "onPlaybackStateChanged", "(Lcom/apple/android/music/playback/controller/MediaPlayerController;II)V", "onPlaybackStateUpdated", "buffering", "onBufferingStateChanged", "(Lcom/apple/android/music/playback/controller/MediaPlayerController;Z)V", "queueItem", "", "endPosition", "onItemEnded", "(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/PlayerQueueItem;J)V", "playbackQueueItems", "onPlaybackQueueChanged", "(Lcom/apple/android/music/playback/controller/MediaPlayerController;Ljava/util/List;)V", "Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;", "playbackQueueItemsAdded", "onPlaybackQueueItemsAdded", "(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;)V", "Lcom/apple/android/music/playback/model/MediaPlayerException;", "error", "onPlaybackError", "(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/MediaPlayerException;)V", "Lcom/apple/android/music/playback/queue/PlaybackModeContainer;", "playbackModeContainer", "onPlaybackModeChanged", "(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/queue/PlaybackModeContainer;)V", "currentRepeatMode", "onPlaybackRepeatModeChanged", "(Lcom/apple/android/music/playback/controller/MediaPlayerController;I)V", "currentShuffleMode", "onPlaybackShuffleModeChanged", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "recentlyPlayedItem", "Lcom/apple/android/music/playback/model/PlayerQueueItem;", "Companion", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class RecentlyPlayedMediaProvider implements BrowserMediaProvider, MediaPlayerController.Listener {
    public static final String MEDIA_ID_RECENTS_ROOT = "__RECENTS_ROOT__";
    private final Context context;
    private PlayerQueueItem recentlyPlayedItem;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final String TAG = "RecentlyPlayedMediaProvider";

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/playback/RecentlyPlayedMediaProvider$Companion;", "", "<init>", "()V", "MEDIA_ID_RECENTS_ROOT", "", "TAG", "getTAG", "()Ljava/lang/String;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final String getTAG() {
            return RecentlyPlayedMediaProvider.TAG;
        }

        private Companion() {
        }
    }

    public RecentlyPlayedMediaProvider(Context context) {
        C19981l.m26525g(context, "context");
        this.context = context;
    }

    private final C25744w createPlayableMediaItem(String id2, String title) {
        if (id2 == null || title == null) {
            return null;
        }
        C25746y.a aVar = new C25746y.a();
        aVar.f89146a = title;
        aVar.f89164s = Boolean.TRUE;
        aVar.f89163r = Boolean.FALSE;
        aVar.f89159n = null;
        aVar.f89154i = new C25741t(false);
        C25746y c25746y = new C25746y(aVar);
        C25744w.c.a aVar2 = new C25744w.c.a();
        C6811m0 c6811m0 = C6811m0.f23115g;
        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        C6809l0 c6809l0 = C6809l0.f23112e;
        List list = Collections.EMPTY_LIST;
        C6809l0 c6809l1 = C6809l0.f23112e;
        C25744w.f.a aVar3 = new C25744w.f.a();
        return new C25744w(id2, new C25744w.d(aVar2), null, new C25744w.f(aVar3), c25746y, C25744w.h.f89030d);
    }

    @Override // com.apple.android.music.playback.BrowserMediaProvider
    public boolean canProvideMediaForParentId(String parentId) {
        C19981l.m26525g(parentId, "parentId");
        return C1732w.m2973E(parentId, MEDIA_ID_RECENTS_ROOT, false);
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public void onBufferingStateChanged(MediaPlayerController playerController, boolean buffering) {
        C19981l.m26525g(playerController, "playerController");
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public void onCurrentItemChanged(MediaPlayerController playerController, PlayerQueueItem previousItem, PlayerQueueItem currentItem) {
        C19981l.m26525g(playerController, "playerController");
        PlayerQueueItem playerQueueItem = this.recentlyPlayedItem;
        long playbackQueueId = playerQueueItem != null ? playerQueueItem.getPlaybackQueueId() : -1L;
        long playbackQueueId2 = currentItem != null ? currentItem.getPlaybackQueueId() : -1L;
        boolean z10 = playerController.getRepeatMode() != 0;
        if (playbackQueueId != playbackQueueId2 || z10) {
            this.recentlyPlayedItem = currentItem;
        }
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public void onItemEnded(MediaPlayerController playerController, PlayerQueueItem queueItem, long endPosition) {
        C19981l.m26525g(playerController, "playerController");
        C19981l.m26525g(queueItem, "queueItem");
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public void onMetadataUpdated(MediaPlayerController playerController, PlayerQueueItem currentItem) {
        C19981l.m26525g(playerController, "playerController");
        C19981l.m26525g(currentItem, "currentItem");
        PlayerQueueItem playerQueueItem = this.recentlyPlayedItem;
        long playbackQueueId = playerQueueItem != null ? playerQueueItem.getPlaybackQueueId() : -1L;
        long playbackQueueId2 = currentItem.getPlaybackQueueId();
        boolean z10 = playerController.getRepeatMode() != 0;
        if (playbackQueueId != playbackQueueId2 || z10) {
            this.recentlyPlayedItem = currentItem;
        }
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public void onPlaybackError(MediaPlayerController playerController, MediaPlayerException error) {
        C19981l.m26525g(playerController, "playerController");
        C19981l.m26525g(error, "error");
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public void onPlaybackModeChanged(MediaPlayerController playerController, PlaybackModeContainer playbackModeContainer) {
        C19981l.m26525g(playerController, "playerController");
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public void onPlaybackQueueChanged(MediaPlayerController playerController, List<? extends PlayerQueueItem> playbackQueueItems) {
        C19981l.m26525g(playerController, "playerController");
        C19981l.m26525g(playbackQueueItems, "playbackQueueItems");
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public void onPlaybackQueueItemsAdded(MediaPlayerController playerController, PlaybackQueueItemsAdded playbackQueueItemsAdded) {
        C19981l.m26525g(playerController, "playerController");
        C19981l.m26525g(playbackQueueItemsAdded, "playbackQueueItemsAdded");
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public void onPlaybackRepeatModeChanged(MediaPlayerController playerController, int currentRepeatMode) {
        C19981l.m26525g(playerController, "playerController");
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public void onPlaybackShuffleModeChanged(MediaPlayerController playerController, int currentShuffleMode) {
        C19981l.m26525g(playerController, "playerController");
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public void onPlaybackStateChanged(MediaPlayerController playerController, int previousState, int currentState) {
        C19981l.m26525g(playerController, "playerController");
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public void onPlaybackStateUpdated(MediaPlayerController playerController) {
        C19981l.m26525g(playerController, "playerController");
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public void onPlayerStateRestored(MediaPlayerController playerController) {
        C19981l.m26525g(playerController, "playerController");
    }

    @Override // com.apple.android.music.playback.BrowserMediaProvider
    public Object provideMediaForParentId(String str, Continuation<? super List<C25744w>> continuation) {
        PlayerQueueItem playerQueueItem = this.recentlyPlayedItem;
        C10085x c10085x = C10085x.f36819a;
        if (playerQueueItem != null) {
            if ((playerQueueItem != null ? playerQueueItem.getItem() : null) != null) {
                PlayerQueueItem playerQueueItem2 = this.recentlyPlayedItem;
                PlayerMediaItem item = playerQueueItem2 != null ? playerQueueItem2.getItem() : null;
                C25744w c25744wCreatePlayableMediaItem = createPlayableMediaItem(item != null ? item.getPlaybackStoreId() : null, item != null ? item.getTitle() : null);
                if (c25744wCreatePlayableMediaItem != null) {
                    return C0354c.m568l(c25744wCreatePlayableMediaItem);
                }
            }
        }
        return c10085x;
    }
}
