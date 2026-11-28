package Y9;

import Ba.P;
import Ba.c0;
import Ba.d0;
import J3.C1340h;
import K.C1567x;
import K.I;
import Nj.C1699g;
import Nj.G;
import Nj.H;
import Nj.Y;
import Uj.C2505d;
import W.C2655n;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import android.view.Surface;
import com.apple.android.mediaservices.javanative.common.CFTypes;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import com.apple.android.music.playback.model.PlayerMediaItem;
import com.apple.android.music.playback.model.PlayerQueueItem;
import com.apple.android.music.playback.model.PlayerRadioMediaItem;
import com.apple.android.music.playback.model.RadioMediaItem;
import com.apple.android.music.playback.player.MediaPlayerContext;
import com.apple.android.music.playback.player.MediaPlayerContextFactory;
import com.apple.android.music.playback.player.PlaybackFormat;
import com.apple.android.music.playback.player.PlayerMediaItemPositionProvider;
import com.apple.android.music.playback.player.TimedTextOutput;
import com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.LocalPlaybackQueueManager;
import com.apple.android.music.playback.queue.PlaybackModeContainer;
import com.apple.android.music.playback.queue.PlaybackQueueItemMoved;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.PlaybackQueueItemRemoved;
import com.apple.android.music.playback.queue.PlaybackQueueItemsAdded;
import com.apple.android.music.playback.queue.PlaybackQueueManager;
import com.apple.android.music.playback.queue.PlaybackQueueUpdate;
import com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider;
import com.apple.android.music.player.X;
import com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController;
import com.apple.android.music.remoteclient.generated.CommandInfoProtobuf;
import com.apple.android.music.remoteclient.generated.CommandProtobuf;
import com.apple.android.music.remoteclient.generated.Container;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.remoteclient.generated.ContentItemProtobuf;
import com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf;
import com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf;
import com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf;
import com.apple.android.music.remoteclient.generated.RepeatModeProtobuf;
import com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf;
import com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf;
import com.google.android.gms.internal.measurement.C4609h0;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p042bi.L;
import p042bi.v;
import p042bi.y;
import p042bi.z;
import p455w9.InterfaceC6589a;
import p455w9.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f implements MediaPlayerController {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f26821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AbstractSet f26822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MediaPlayerContext f26823d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LocalPlaybackQueueManager f26824e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p320pa.e f26825f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f26826g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Z9.a f26827h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f26828j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f26829k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final c0 f26830x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f26831y;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final PlaybackQueueProtobuf f26832a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Map<String, Artwork> f26833b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final LinkedHashMap f26834c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Object f26835d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f26836e;

        public a(PlaybackQueueProtobuf playbackQueueProtobuf, Map map, LinkedHashMap linkedHashMap, Map map2, boolean z10) {
            this.f26832a = playbackQueueProtobuf;
            this.f26833b = map;
            this.f26834c = linkedHashMap;
            this.f26835d = map2;
            this.f26836e = z10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f26832a.equals(aVar.f26832a) && this.f26833b.equals(aVar.f26833b) && this.f26834c.equals(aVar.f26834c) && this.f26835d.equals(aVar.f26835d) && this.f26836e == aVar.f26836e;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f26836e) + ((this.f26835d.hashCode() + ((this.f26834c.hashCode() + ((this.f26833b.hashCode() + (this.f26832a.hashCode() * 31)) * 31)) * 31)) * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("FetchRemoteQueueResult(queue=");
            sb2.append(this.f26832a);
            sb2.append(", socialIdToArtworkMap=");
            sb2.append(this.f26833b);
            sb2.append(", resolvedMetadata=");
            sb2.append(this.f26834c);
            sb2.append(", personIdToSocialIdMap=");
            sb2.append(this.f26835d);
            sb2.append(", isAlwaysLive=");
            return C1340h.b(sb2, this.f26836e, ")");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b implements PlaybackQueueManager.Listener {

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f26838a;

            static {
                int[] iArr = new int[PlaybackQueueUpdate.UpdateType.values().length];
                try {
                    iArr[PlaybackQueueUpdate.UpdateType.ITEMS_UPDATED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PlaybackQueueUpdate.UpdateType.ITEMS_ADDED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[PlaybackQueueUpdate.UpdateType.ITEM_MOVED.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[PlaybackQueueUpdate.UpdateType.ITEM_REMOVED.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f26838a = iArr;
            }
        }

        /* JADX INFO: renamed from: Y9.f$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$LocalQueueListener$onPlaybackQueueChanged$2", f = "WranglerPlayerController.kt", l = {BR.isDownloading}, m = "invokeSuspend")
        public static final class C0295b extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f26839a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ PlaybackQueueManager f26840b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ f f26841c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ ArrayList f26842d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0295b(PlaybackQueueManager playbackQueueManager, f fVar, ArrayList arrayList, Continuation continuation) {
                super(2, continuation);
                this.f26840b = playbackQueueManager;
                this.f26841c = fVar;
                this.f26842d = arrayList;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0295b(this.f26840b, this.f26841c, this.f26842d, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((C0295b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                Container.ContainerType containerType;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f26839a;
                f fVar = this.f26841c;
                if (i10 == 0) {
                    r.b(obj);
                    PlaybackQueueManager playbackQueueManager = this.f26840b;
                    String containerStoreIdAtIndex = playbackQueueManager.getContainerStoreIdAtIndex(playbackQueueManager.getCurrentIndex());
                    switch (playbackQueueManager.getContainerTypeAtIndex(playbackQueueManager.getCurrentIndex())) {
                        case 0:
                            containerType = Container.ContainerType.UNKNOWN;
                            break;
                        case 1:
                            containerType = Container.ContainerType.ALBUM;
                            break;
                        case 2:
                            containerType = Container.ContainerType.PLAYLIST;
                            break;
                        case 3:
                            containerType = Container.ContainerType.RADIO_STATION;
                            break;
                        case 4:
                            containerType = Container.ContainerType.ARTIST;
                            break;
                        case 5:
                            containerType = Container.ContainerType.SEASON;
                            break;
                        case 6:
                            containerType = Container.ContainerType.UNKNOWN;
                            break;
                        default:
                            containerType = Container.ContainerType.UNKNOWN;
                            break;
                    }
                    Container.ContainerType containerType2 = containerType;
                    String str = fVar.f26820a;
                    ArrayList arrayList = this.f26842d;
                    arrayList.size();
                    Objects.toString(containerType2);
                    if (arrayList.isEmpty() && containerStoreIdAtIndex == null) {
                        PlaybackQueueProtobuf playbackQueueProtobufBuild = PlaybackQueueProtobuf.newBuilder().build();
                        kotlin.jvm.internal.l.f(playbackQueueProtobufBuild, "build(...)");
                        fVar.e(playbackQueueProtobufBuild);
                        return Unit.f62964a;
                    }
                    p320pa.e eVar = fVar.f26825f;
                    if (eVar != null) {
                        String featureNameAtIndex = playbackQueueManager.getFeatureNameAtIndex(playbackQueueManager.getCurrentIndex());
                        if (featureNameAtIndex == null) {
                            featureNameAtIndex = "";
                        }
                        this.f26839a = 1;
                        if (eVar.p(containerStoreIdAtIndex, containerType2, arrayList, featureNameAtIndex, this) == aVar) {
                            return aVar;
                        }
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                fVar.f26831y = true;
                return Unit.f62964a;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$LocalQueueListener$onPlaybackRepeatModeChanged$1", f = "WranglerPlayerController.kt", l = {}, m = "invokeSuspend")
        public static final class c extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {
            public c() {
                throw null;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(2, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                r.b(obj);
                return Unit.f62964a;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$LocalQueueListener$onPlaybackShuffleModeChanged$1", f = "WranglerPlayerController.kt", l = {}, m = "invokeSuspend")
        public static final class d extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {
            public d() {
                throw null;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new d(2, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                r.b(obj);
                return Unit.f62964a;
            }
        }

        public b() {
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public final void onPlaybackModeChange(PlaybackQueueManager playbackQueueManager, PlaybackModeContainer playbackModeContainer) {
            kotlin.jvm.internal.l.g(playbackQueueManager, "playbackQueueManager");
            f fVar = f.this;
            String str = fVar.f26820a;
            playbackQueueManager.toString();
            Objects.toString(playbackModeContainer);
            kotlin.jvm.internal.l.d(playbackModeContainer);
            if (playbackModeContainer.didShuffleModeChange()) {
                onPlaybackShuffleModeChanged(playbackQueueManager, playbackModeContainer.getShuffleMode());
            }
            if (playbackModeContainer.didRepeatModeChanged()) {
                onPlaybackRepeatModeChanged(playbackQueueManager, playbackModeContainer.getRepeatMode());
            }
            fVar.a(new Y9.g(fVar, 0, playbackModeContainer));
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public final void onPlaybackQueueChanged(PlaybackQueueManager playbackQueueManager, int i10) {
            String subscriptionStoreId;
            int i11 = 2;
            kotlin.jvm.internal.l.g(playbackQueueManager, "playbackQueueManager");
            f fVar = f.this;
            String str = fVar.f26820a;
            playbackQueueManager.getCurrentIndex();
            playbackQueueManager.getItemCount();
            List<PlayerQueueItem> upcomingItems = playbackQueueManager.getUpcomingItems();
            kotlin.jvm.internal.l.f(upcomingItems, "getUpcomingItems(...)");
            for (PlayerQueueItem playerQueueItem : upcomingItems) {
                PlayerMediaItem item = playerQueueItem.getItem();
                kotlin.jvm.internal.l.f(item, "getItem(...)");
                if (item.getPlaybackEndpointType() == 2 && ((subscriptionStoreId = item.getSubscriptionStoreId()) == null || subscriptionStoreId.length() == 0)) {
                    playbackQueueManager.removeItemWithId(playerQueueItem.getPlaybackQueueId());
                }
            }
            ArrayList arrayListB = p034ba.a.b(playbackQueueManager, playbackQueueManager.getCurrentIndex(), playbackQueueManager.getItemCount(), fVar.f26830x);
            Xj.c cVar = Y.f13596a;
            C1699g.c(H.a(Xj.b.f26480b), null, null, new C0295b(playbackQueueManager, fVar, arrayListB, null), 3);
            List<PlayerQueueItem> upcomingItems2 = playbackQueueManager.getUpcomingItems();
            kotlin.jvm.internal.l.f(upcomingItems2, "getUpcomingItems(...)");
            fVar.a(new K.H(fVar, i11, upcomingItems2));
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public final void onPlaybackQueueError(PlaybackQueueManager playbackQueueManager, Exception error) {
            kotlin.jvm.internal.l.g(playbackQueueManager, "playbackQueueManager");
            kotlin.jvm.internal.l.g(error, "error");
            f fVar = f.this;
            String str = fVar.f26820a;
            playbackQueueManager.toString();
            error.toString();
            fVar.a(new Q7.j(error, 1, fVar));
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public final void onPlaybackQueueItemMetadataChanged(PlaybackQueueManager playbackQueueManager, PlayerQueueItem queueItem) {
            kotlin.jvm.internal.l.g(playbackQueueManager, "playbackQueueManager");
            kotlin.jvm.internal.l.g(queueItem, "queueItem");
            String str = f.this.f26820a;
            playbackQueueManager.toString();
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public final void onPlaybackQueueItemProviderError(PlaybackQueueManager playbackQueueManager, PlaybackQueueItemProvider queueItemProvider, Exception error) {
            kotlin.jvm.internal.l.g(playbackQueueManager, "playbackQueueManager");
            kotlin.jvm.internal.l.g(queueItemProvider, "queueItemProvider");
            kotlin.jvm.internal.l.g(error, "error");
            String str = f.this.f26820a;
            playbackQueueManager.toString();
            error.toString();
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public final void onPlaybackQueueItemsAdded(PlaybackQueueManager playbackQueueManager, PlaybackQueueItemsAdded playbackQueueItemsAdded) {
            QueueEndActionProtobuf currentQueueEndAction;
            RepeatModeProtobuf repeatModeProtobuf;
            ShuffleModeProtobuf shuffleModeProtobuf;
            kotlin.jvm.internal.l.g(playbackQueueManager, "playbackQueueManager");
            kotlin.jvm.internal.l.g(playbackQueueItemsAdded, "playbackQueueItemsAdded");
            f fVar = f.this;
            String str = fVar.f26820a;
            playbackQueueItemsAdded.getInsertionType();
            playbackQueueItemsAdded.getContainerType();
            playbackQueueItemsAdded.getItemType();
            playbackQueueItemsAdded.getInsertionNotificationMode();
            boolean z10 = false;
            fVar.a(new I(fVar, 2, playbackQueueManager.getItemAtIndex(0)));
            fVar.a(new Y9.i(fVar, 0));
            fVar.a(new O.r(fVar, 1, playbackQueueItemsAdded));
            if (fVar.f26829k) {
                fVar.f26829k = false;
                p320pa.e eVar = fVar.f26825f;
                playbackQueueManager.setShuffleMode((eVar == null || (shuffleModeProtobuf = eVar.f68229e.f75509e.f74897d) == null) ? -1 : p034ba.a.e(shuffleModeProtobuf), false);
                p320pa.e eVar2 = fVar.f26825f;
                playbackQueueManager.setRepeatMode((eVar2 == null || (repeatModeProtobuf = eVar2.f68229e.f75509e.f74896c) == null) ? 0 : p034ba.a.d(repeatModeProtobuf));
                p320pa.e eVar3 = fVar.f26825f;
                if (eVar3 != null) {
                    SupportedCommandsProtobuf supportedCommands = eVar3.f68229e.f75510f;
                    kotlin.jvm.internal.l.f(supportedCommands, "supportedCommands");
                    CommandInfoProtobuf commandInfoProtobufE = Gj.f.e(supportedCommands, CommandProtobuf.CommandProtobuf_ChangeQueueEndAction);
                    if (commandInfoProtobufE == null || (currentQueueEndAction = commandInfoProtobufE.getCurrentQueueEndAction()) == null) {
                        currentQueueEndAction = QueueEndActionProtobuf.Reset;
                    }
                    if (currentQueueEndAction == QueueEndActionProtobuf.AutoPlay) {
                        z10 = true;
                    }
                }
                playbackQueueManager.setContinuousPlaybackState(z10);
            }
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public final void onPlaybackQueueTimelineInvalidated(PlaybackQueueManager playbackQueueManager) {
            kotlin.jvm.internal.l.g(playbackQueueManager, "playbackQueueManager");
            String str = f.this.f26820a;
            playbackQueueManager.toString();
        }

        /* JADX WARN: Code duplicated, block: B:36:0x0096  */
        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public final void onPlaybackQueueUpdated(PlaybackQueueManager playbackQueueManager, PlaybackQueueUpdate playbackQueueUpdate) {
            String identifier;
            ContentItemProtobuf contentItemProtobufH;
            int i10 = 0;
            kotlin.jvm.internal.l.g(playbackQueueManager, "playbackQueueManager");
            kotlin.jvm.internal.l.g(playbackQueueUpdate, "playbackQueueUpdate");
            f fVar = f.this;
            String str = fVar.f26820a;
            playbackQueueManager.toString();
            playbackQueueUpdate.toString();
            PlaybackQueueUpdate.UpdateType updateType = playbackQueueUpdate.updateType();
            int i11 = updateType == null ? -1 : a.f26838a[updateType.ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    PlaybackQueueItemsAdded playbackQueueItemsAdded = (PlaybackQueueItemsAdded) playbackQueueUpdate;
                    if (fVar.f26831y && playbackQueueItemsAdded.getContainerType() == 3) {
                        fVar.f26831y = false;
                    } else {
                        int index = playbackQueueItemsAdded.getIndex();
                        ArrayList arrayListB = p034ba.a.b(fVar.f26824e, index, playbackQueueItemsAdded.getNumOfItems() + index, fVar.f26830x);
                        p320pa.e eVar = fVar.f26825f;
                        ContentItemProtobuf contentItemProtobufH2 = eVar != null ? eVar.h(index - 1) : null;
                        if (!arrayListB.isEmpty() && contentItemProtobufH2 != null) {
                            Xj.c cVar = Y.f13596a;
                            C1699g.c(H.a(Xj.b.f26480b), null, null, new Y9.n(contentItemProtobufH2, fVar, arrayListB, index, null), 3);
                        }
                    }
                } else if (i11 == 3) {
                    PlaybackQueueItemMoved playbackQueueItemMoved = (PlaybackQueueItemMoved) playbackQueueUpdate;
                    playbackQueueItemMoved.getFromIndex();
                    playbackQueueItemMoved.getToIndex();
                    playbackQueueItemMoved.toString();
                    int fromIndex = playbackQueueItemMoved.getFromIndex();
                    int toIndex = playbackQueueItemMoved.getToIndex();
                    p320pa.e eVar2 = fVar.f26825f;
                    String identifier2 = (eVar2 == null || (contentItemProtobufH = eVar2.h(fromIndex)) == null) ? null : contentItemProtobufH.getIdentifier();
                    p320pa.e eVar3 = fVar.f26825f;
                    if (eVar3 == null) {
                        identifier = null;
                    } else {
                        if (fromIndex >= toIndex) {
                            toIndex--;
                        }
                        ContentItemProtobuf contentItemProtobufH3 = eVar3.h(toIndex);
                        if (contentItemProtobufH3 != null) {
                            identifier = contentItemProtobufH3.getIdentifier();
                        } else {
                            identifier = null;
                        }
                    }
                    if (identifier2 != null && identifier != null) {
                        Xj.c cVar2 = Y.f13596a;
                        C1699g.c(H.a(Xj.b.f26480b), null, null, new Y9.o(fVar, identifier2, identifier, null), 3);
                    }
                } else if (i11 == 4) {
                    int itemIndex = ((PlaybackQueueItemRemoved) playbackQueueUpdate).getItemIndex();
                    p320pa.e eVar4 = fVar.f26825f;
                    ContentItemProtobuf contentItemProtobufH4 = eVar4 != null ? eVar4.h(itemIndex) : null;
                    String identifier3 = contentItemProtobufH4 != null ? contentItemProtobufH4.getIdentifier() : null;
                    if (identifier3 != null) {
                        Xj.c cVar3 = Y.f13596a;
                        C1699g.c(H.a(Xj.b.f26480b), null, null, new Y9.p(fVar, identifier3, null), 3);
                    }
                }
            }
            List<PlayerQueueItem> upcomingItems = playbackQueueManager.getUpcomingItems();
            kotlin.jvm.internal.l.f(upcomingItems, "getUpcomingItems(...)");
            fVar.a(new Y9.h(fVar, i10, upcomingItems));
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public final void onPlaybackRepeatModeChanged(PlaybackQueueManager playbackQueueManager, int i10) {
            kotlin.jvm.internal.l.g(playbackQueueManager, "playbackQueueManager");
            f fVar = f.this;
            String str = fVar.f26820a;
            playbackQueueManager.toString();
            Xj.c cVar = Y.f13596a;
            C1699g.c(H.a(Xj.b.f26480b), null, null, new c(2, null), 3);
            fVar.a(new M0.p(fVar, i10));
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public final void onPlaybackShuffleModeChanged(PlaybackQueueManager playbackQueueManager, int i10) {
            kotlin.jvm.internal.l.g(playbackQueueManager, "playbackQueueManager");
            f fVar = f.this;
            String str = fVar.f26820a;
            Xj.c cVar = Y.f13596a;
            C1699g.c(H.a(Xj.b.f26480b), null, null, new d(2, null), 3);
            fVar.a(new C2655n(fVar, 2));
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public final void onReadyToAddContinuousProvider(PlaybackQueueManager playbackQueueManager, PlaybackQueueItemProvider.CancellationContext cancellationContext) {
            kotlin.jvm.internal.l.g(playbackQueueManager, "playbackQueueManager");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$connectionDidClosed$3", f = "WranglerPlayerController.kt", l = {1122}, m = "invokeSuspend")
    public final class d extends p150gi.i implements p308oi.p<G, Continuation<? super Object>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f26844a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f26845b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f26847d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f26847d = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = f.this.new d(this.f26847d, continuation);
            dVar.f26845b = obj;
            return dVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Object> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            MediaEntity[] data;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f26844a;
            String str = this.f26847d;
            final f fVar = f.this;
            if (i10 == 0) {
                r.b(obj);
                G g10 = (G) this.f26845b;
                String str2 = fVar.f26820a;
                InterfaceC6589a interfaceC6589aH = E.a.h();
                this.f26845b = g10;
                this.f26844a = 1;
                obj = ((Q) interfaceC6589aH).b0(this, "stations", str, y.f36259a);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
            MediaEntity mediaEntity = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : data[0];
            CollectionItemView collectionItemView$default = mediaEntity != null ? MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null) : null;
            if (collectionItemView$default == null) {
                return new Integer(Log.i(fVar.f26820a, "Failed to resolve ".concat(str)));
            }
            String str3 = fVar.f26820a;
            final BaseRadioPlaybackQueueItemProvider baseRadioPlaybackQueueItemProviderBuild = new RadioPlaybackQueueItemProvider.Builder().sourceItem(collectionItemView$default).build();
            X xA = X.a();
            X.a aVar2 = new X.a() { // from class: Y9.j
                @Override // com.apple.android.music.player.X.a
                public final void a(X.a aVar3, MediaPlayerController mediaPlayerController) {
                    String str4 = fVar.f26820a;
                    Objects.toString(mediaPlayerController);
                    mediaPlayerController.prepare(baseRadioPlaybackQueueItemProviderBuild);
                    X xA2 = X.a();
                    xA2.getClass();
                    Objects.toString(aVar3);
                    ArrayList<X.a> arrayList = xA2.f46289a;
                    if (arrayList.contains(aVar3)) {
                        arrayList.remove(aVar3);
                    }
                }
            };
            xA.getClass();
            Objects.toString(aVar2);
            MediaPlayerController mediaPlayerController = xA.f46290b;
            if ((mediaPlayerController instanceof f) || (mediaPlayerController instanceof CastMediaPlayerController)) {
                xA.f46289a.add(aVar2);
            } else {
                aVar2.a(aVar2, mediaPlayerController);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$participantsDidChange$1", f = "WranglerPlayerController.kt", l = {1065}, m = "invokeSuspend")
    public final class e extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f26848a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p458wc.a[] f26849b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ f f26850c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p458wc.a[] aVarArr, f fVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f26849b = aVarArr;
            this.f26850c = fVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f26849b, this.f26850c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            f fVar;
            List<Z9.a.InterfaceC0318a> listM0;
            String url;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f26848a;
            p458wc.a[] aVarArr = this.f26849b;
            if (i10 == 0) {
                r.b(obj);
                HashSet hashSet = new HashSet();
                ArrayList arrayList = new ArrayList();
                for (p458wc.a aVar2 : aVarArr) {
                    if (hashSet.add(aVar2.f82298a)) {
                        arrayList.add(aVar2);
                    }
                }
                ArrayList arrayList2 = new ArrayList(p042bi.p.A(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((p458wc.a) it.next()).f82298a);
                }
                Xa.h.a aVar3 = Xa.h.f26124a;
                this.f26848a = 1;
                obj = aVar3.b(arrayList2, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            Map map = (Map) obj;
            int length = aVarArr.length;
            int i11 = 0;
            while (true) {
                fVar = this.f26850c;
                if (i11 >= length) {
                    break;
                }
                p458wc.a aVar4 = aVarArr[i11];
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    if (kotlin.jvm.internal.l.c(entry.getKey(), aVar4.f82298a)) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                Artwork artwork = (Artwork) v.c0(linkedHashMap.values());
                if (artwork == null || (url = artwork.getUrl()) == null) {
                    url = "";
                }
                aVar4.getClass();
                aVar4.f82305h = url;
                String str = fVar.f26820a;
                i11++;
            }
            Z9.a aVar5 = fVar.f26827h;
            p012aa.a aVar6 = aVar5 instanceof p012aa.a ? (p012aa.a) aVar5 : null;
            if (aVar6 != null) {
                synchronized (aVar6.f28928c) {
                    listM0 = v.M0(aVar6.f28928c);
                }
                for (Z9.a.InterfaceC0318a interfaceC0318a : listM0) {
                    ArrayList arrayList3 = new ArrayList();
                    for (p458wc.a aVar7 : aVarArr) {
                        if (aVar7.f82304g) {
                            arrayList3.add(aVar7);
                        }
                    }
                    p458wc.a[] aVarArr2 = (p458wc.a[]) arrayList3.toArray(new p458wc.a[0]);
                    ArrayList arrayList4 = new ArrayList();
                    for (p458wc.a aVar8 : aVarArr) {
                        if (!aVar8.f82304g) {
                            arrayList4.add(aVar8);
                        }
                    }
                    interfaceC0318a.b(aVarArr2, (p458wc.a[]) arrayList4.toArray(new p458wc.a[0]));
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: Y9.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$pause$1", f = "WranglerPlayerController.kt", l = {520}, m = "invokeSuspend")
    public static final class C0296f extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f26851a;

        public C0296f(Continuation<? super C0296f> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return f.this.new C0296f(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C0296f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f26851a;
            if (i10 == 0) {
                r.b(obj);
                p320pa.e eVar = f.this.f26825f;
                if (eVar != null) {
                    this.f26851a = 1;
                    if (eVar.l(this) == aVar) {
                        return aVar;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$play$1", f = "WranglerPlayerController.kt", l = {CFTypes.kCFStringEncodingISOLatin1}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f26853a;

        public g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return f.this.new g(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f26853a;
            if (i10 == 0) {
                r.b(obj);
                p320pa.e eVar = f.this.f26825f;
                if (eVar != null) {
                    this.f26853a = 1;
                    if (eVar.m(this) == aVar) {
                        return aVar;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$playbackQueueDidInvalidate$1", f = "WranglerPlayerController.kt", l = {984}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f26855a;

        public h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return f.this.new h(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((h) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            ContentItemMetadataProtobuf metadata;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f26855a;
            f fVar = f.this;
            if (i10 == 0) {
                r.b(obj);
                p320pa.e eVar = fVar.f26825f;
                if (eVar != null && eVar.f68229e.f75508d != sa.f.a.Connected) {
                    return Unit.f62964a;
                }
                this.f26855a = 1;
                obj = fVar.d(100, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            a aVar2 = (a) obj;
            fVar.l = aVar2.f26836e;
            PlaybackQueueProtobuf playbackQueueProtobuf = aVar2.f26832a;
            playbackQueueProtobuf.getContentItemCount();
            Objects.toString(playbackQueueProtobuf);
            List<ContentItemProtobuf> contentItemList = playbackQueueProtobuf.getContentItemList();
            kotlin.jvm.internal.l.f(contentItemList, "getContentItemList(...)");
            ContentItemProtobuf contentItemProtobuf = (ContentItemProtobuf) v.d0(contentItemList);
            fVar.f26824e.addItems(new ItemListPlaybackQueueItemProvider.Builder().dataSource(new Y9.a(aVar2), null).setContainerType((contentItemProtobuf == null || (metadata = contentItemProtobuf.getMetadata()) == null) ? 0 : p034ba.a.c(p034ba.a.a(metadata))).setInsertionNotificationMode(0).setStaticId(2147483646).build(), 5);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$seekToPosition$1", f = "WranglerPlayerController.kt", l = {538}, m = "invokeSuspend")
    public static final class i extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f26857a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f26859c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(long j10, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f26859c = j10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return f.this.new i(this.f26859c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((i) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f26857a;
            if (i10 == 0) {
                r.b(obj);
                p320pa.e eVar = f.this.f26825f;
                if (eVar != null) {
                    double d10 = this.f26859c;
                    this.f26857a = 1;
                    if (eVar.q(d10, this) == aVar) {
                        return aVar;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$setContinuousPlaybackState$1", f = "WranglerPlayerController.kt", l = {641}, m = "invokeSuspend")
    public static final class j extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f26860a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f26862c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(boolean z10, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f26862c = z10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return f.this.new j(this.f26862c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((j) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f26860a;
            if (i10 == 0) {
                r.b(obj);
                p320pa.e eVar = f.this.f26825f;
                if (eVar != null) {
                    this.f26860a = 1;
                    if (eVar.b(this.f26862c, this) == aVar) {
                        return aVar;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$setRepeatMode$1", f = "WranglerPlayerController.kt", l = {599}, m = "invokeSuspend")
    public static final class k extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f26863a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f26865c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(int i10, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f26865c = i10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return f.this.new k(this.f26865c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((k) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            RepeatModeProtobuf repeatModeProtobuf;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f26863a;
            if (i10 == 0) {
                r.b(obj);
                p320pa.e eVar = f.this.f26825f;
                if (eVar != null) {
                    int i11 = this.f26865c;
                    if (i11 == 0) {
                        repeatModeProtobuf = RepeatModeProtobuf.RepeatModeProtobuf_None;
                    } else if (i11 != 1) {
                        repeatModeProtobuf = i11 != 2 ? RepeatModeProtobuf.RepeatModeProtobuf_Unknown : RepeatModeProtobuf.RepeatModeProtobuf_All;
                    } else {
                        repeatModeProtobuf = RepeatModeProtobuf.RepeatModeProtobuf_One;
                    }
                    this.f26863a = 1;
                    if (eVar.c(repeatModeProtobuf, this) == aVar) {
                        return aVar;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$setShuffleMode$1", f = "WranglerPlayerController.kt", l = {606}, m = "invokeSuspend")
    public static final class l extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f26866a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f26868c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(int i10, Continuation<? super l> continuation) {
            super(2, continuation);
            this.f26868c = i10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return f.this.new l(this.f26868c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((l) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            ShuffleModeProtobuf shuffleModeProtobuf;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f26866a;
            if (i10 == 0) {
                r.b(obj);
                p320pa.e eVar = f.this.f26825f;
                if (eVar != null) {
                    int i11 = this.f26868c;
                    if (i11 != 0) {
                        shuffleModeProtobuf = i11 != 1 ? ShuffleModeProtobuf.ShuffleModeProtobuf_Unknown : ShuffleModeProtobuf.ShuffleModeProtobuf_Songs;
                    } else {
                        shuffleModeProtobuf = ShuffleModeProtobuf.ShuffleModeProtobuf_Off;
                    }
                    this.f26866a = 1;
                    if (eVar.d(shuffleModeProtobuf, this) == aVar) {
                        return aVar;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$skipToNextItem$1", f = "WranglerPlayerController.kt", l = {552}, m = "invokeSuspend")
    public static final class m extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f26869a;

        public m(Continuation<? super m> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return f.this.new m(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((m) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f26869a;
            if (i10 == 0) {
                r.b(obj);
                p320pa.e eVar = f.this.f26825f;
                if (eVar != null) {
                    this.f26869a = 1;
                    if (eVar.j(this) == aVar) {
                        return aVar;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$skipToPreviousItem$1", f = "WranglerPlayerController.kt", l = {545}, m = "invokeSuspend")
    public static final class n extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f26871a;

        public n(Continuation<? super n> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return f.this.new n(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((n) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f26871a;
            if (i10 == 0) {
                r.b(obj);
                p320pa.e eVar = f.this.f26825f;
                if (eVar != null) {
                    this.f26871a = 1;
                    if (eVar.n(this) == aVar) {
                        return aVar;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$skipToQueueItemWithId$1", f = "WranglerPlayerController.kt", l = {565}, m = "invokeSuspend")
    public static final class o extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f26873a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f26874b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ PlayerQueueItem f26875c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ f f26876d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ long f26877e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(PlayerQueueItem playerQueueItem, f fVar, long j10, Continuation<? super o> continuation) {
            super(2, continuation);
            this.f26875c = playerQueueItem;
            this.f26876d = fVar;
            this.f26877e = j10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            o oVar = new o(this.f26875c, this.f26876d, this.f26877e, continuation);
            oVar.f26874b = obj;
            return oVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((o) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            String identifier;
            p320pa.e eVar;
            PlayerMediaItem item;
            String subscriptionStoreId;
            p320pa.e eVar2;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f26873a;
            f fVar = this.f26876d;
            if (i10 == 0) {
                r.b(obj);
                G g10 = (G) this.f26874b;
                PlayerQueueItem playerQueueItem = this.f26875c;
                if (playerQueueItem != null && (item = playerQueueItem.getItem()) != null && (subscriptionStoreId = item.getSubscriptionStoreId()) != null && (eVar2 = fVar.f26825f) != null) {
                    long j10 = Long.parseLong(subscriptionStoreId);
                    p320pa.d dVar = eVar2.f68230f;
                    int contentItemCount = dVar.f68223c.getContentItemCount();
                    int i11 = 0;
                    while (true) {
                        if (i11 >= contentItemCount) {
                            identifier = null;
                            break;
                        }
                        ContentItemProtobuf contentItemProtobuf = dVar.f68223c.getContentItemList().get(i11);
                        if (contentItemProtobuf.getMetadata().getITunesStoreIdentifier() == j10) {
                            identifier = contentItemProtobuf.getIdentifier();
                            break;
                        }
                        i11++;
                    }
                } else {
                    identifier = null;
                    break;
                }
                if (identifier != null && (eVar = fVar.f26825f) != null) {
                    this.f26874b = g10;
                    this.f26873a = 1;
                    if (eVar.s(identifier, this) == aVar) {
                        return aVar;
                    }
                }
                return Unit.f62964a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            Unit unit = Unit.f62964a;
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$stop$1", f = "WranglerPlayerController.kt", l = {531}, m = "invokeSuspend")
    public static final class p extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f26878a;

        public p(Continuation<? super p> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return f.this.new p(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((p) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f26878a;
            if (i10 == 0) {
                r.b(obj);
                p320pa.e eVar = f.this.f26825f;
                if (eVar != null) {
                    this.f26878a = 1;
                    if (eVar.t(this) == aVar) {
                        return aVar;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    public f(Handler eventHandler) {
        kotlin.jvm.internal.l.g(eventHandler, "eventHandler");
        this.f26820a = f.class.getSimpleName();
        this.f26822c = new CopyOnWriteArraySet();
        b bVar = new b();
        this.f26826g = bVar;
        this.f26827h = new p012aa.b();
        HandlerThread handlerThread = new HandlerThread("WranglerPlayerController:Handler");
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f26821b = handler;
        MediaPlayerContext mediaPlayerContextCreatePlayerContext = MediaPlayerContextFactory.createPlayerContext();
        this.f26823d = mediaPlayerContextCreatePlayerContext;
        LocalPlaybackQueueManager localPlaybackQueueManager = new LocalPlaybackQueueManager(mediaPlayerContextCreatePlayerContext, handler, eventHandler, 0);
        this.f26824e = localPlaybackQueueManager;
        localPlaybackQueueManager.addListener(bVar);
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        this.f26825f = new p320pa.e(AppleMusicApplication.a.a(), this, new Y9.e(0));
        this.f26830x = new c0(this, 2);
    }

    public final void a(p308oi.l<? super MediaPlayerController.Listener, Unit> lVar) {
        C1567x c1567x = new C1567x(this, 1, lVar);
        Handler handler = this.f26821b;
        int i10 = Oj.f.f15195a;
        Oj.d dVar = new Oj.d(handler, "WranglerPlayerController", false);
        C2505d c2505dA = H.a(dVar);
        dVar.c0(c2505dA.f22923a, new U3.f(c1567x, 1));
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void addListener(MediaPlayerController.Listener listener) {
        kotlin.jvm.internal.l.g(listener, "listener");
        this.f26822c = L.v(this.f26822c, listener);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void addQueueItems(PlaybackQueueItemProvider queueProvider, int i10) {
        kotlin.jvm.internal.l.g(queueProvider, "queueProvider");
        this.f26824e.addItems(queueProvider, i10);
    }

    public final void b(Exception exc) {
        exc.toString();
        a(new d0(exc, 1, this));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable c(String str, ArrayList arrayList, p150gi.c cVar) {
        Y9.l lVar;
        MediaEntity[] data;
        if (cVar instanceof Y9.l) {
            lVar = (Y9.l) cVar;
            int i10 = lVar.f26894c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lVar.f26894c = i10 - Integer.MIN_VALUE;
            } else {
                lVar = new Y9.l(this, cVar);
            }
        } else {
            lVar = new Y9.l(this, cVar);
        }
        Object objH = lVar.f26892a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = lVar.f26894c;
        y yVar = y.f36259a;
        int i12 = 0;
        if (i11 == 0) {
            r.b(objH);
            arrayList.size();
            Q q2 = new Q(false);
            D1.v.e().d().storeFrontLanguageOrDefault();
            lVar.f26894c = 1;
            objH = q2.H(str, arrayList, yVar, lVar);
            if (objH == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objH);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objH;
        if (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) {
            return yVar;
        }
        ArrayList<MediaEntity> arrayList2 = new ArrayList();
        int length = data.length;
        while (true) {
            if (i12 >= length) {
                break;
            }
            MediaEntity mediaEntity = data[i12];
            if (mediaEntity.getId() != null) {
                Attributes attributes = mediaEntity.getAttributes();
                if ((attributes != null ? attributes.getArtwork() : null) != null) {
                    arrayList2.add(mediaEntity);
                }
            }
            i12++;
        }
        int iN = p042bi.G.n(p042bi.p.A(arrayList2, 10));
        if (iN < 16) {
            iN = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iN);
        for (MediaEntity mediaEntity2 : arrayList2) {
            String id2 = mediaEntity2.getId();
            kotlin.jvm.internal.l.d(id2);
            Attributes attributes2 = mediaEntity2.getAttributes();
            Artwork artwork = attributes2 != null ? attributes2.getArtwork() : null;
            kotlin.jvm.internal.l.d(artwork);
            Pair pair = new Pair(id2, artwork);
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final boolean canAddToQueueSection() {
        return this.f26824e.canAddItems(10);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final boolean canAppendToPlaybackQueue() {
        return this.f26824e.canAddItems(2);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final boolean canEditPlaybackQueue() {
        return this.f26824e.canEdit();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final boolean canPrependToPlaybackQueue() {
        return this.f26824e.canAddItems(4);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final boolean canSeek() {
        p320pa.e eVar = this.f26825f;
        if (eVar != null) {
            SupportedCommandsProtobuf supportedCommands = eVar.f68229e.f75510f;
            kotlin.jvm.internal.l.f(supportedCommands, "supportedCommands");
            CommandProtobuf command = CommandProtobuf.CommandProtobuf_SeekToPlaybackPosition;
            kotlin.jvm.internal.l.g(command, "command");
            CommandInfoProtobuf commandInfoProtobufE = Gj.f.e(supportedCommands, command);
            if (commandInfoProtobufE != null) {
                return commandInfoProtobufE.getEnabled();
            }
        }
        return false;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final boolean canSetContinuousPlaybackMode() {
        return this.f26824e.canSetContinuousPlaybackMode();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final boolean canSetCrossFadeMode() {
        return false;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final boolean canSetRadioLikeState() {
        return false;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final boolean canSetRepeatMode() {
        return this.f26824e.canSetRepeatMode();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final boolean canSetShuffleMode() {
        return true;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final boolean canSkipToNextItem() {
        LocalPlaybackQueueManager localPlaybackQueueManager = this.f26824e;
        return localPlaybackQueueManager.nextItemIndexForIndex(localPlaybackQueueManager.getCurrentIndex()) != -1;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final boolean canSkipToPreviousItem() {
        p320pa.e eVar = this.f26825f;
        if (eVar != null) {
            SupportedCommandsProtobuf supportedCommands = eVar.f68229e.f75510f;
            kotlin.jvm.internal.l.f(supportedCommands, "supportedCommands");
            CommandProtobuf command = CommandProtobuf.CommandProtobuf_PreviousTrack;
            kotlin.jvm.internal.l.g(command, "command");
            CommandInfoProtobuf commandInfoProtobufE = Gj.f.e(supportedCommands, command);
            if (commandInfoProtobufE != null) {
                return commandInfoProtobufE.getEnabled();
            }
        }
        return false;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final boolean canSkipToQueueItem() {
        return true;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void clearQueueSection() {
        this.f26824e.clearQueueSection();
    }

    /* JADX WARN: Code duplicated, block: B:108:0x022d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0230  */
    /* JADX WARN: Code duplicated, block: B:113:0x0246  */
    /* JADX WARN: Code duplicated, block: B:116:0x024d  */
    /* JADX WARN: Code duplicated, block: B:117:0x0250  */
    /* JADX WARN: Code duplicated, block: B:118:0x0257 A[PHI: r0 r1 r4 r9 r10
      0x0257: PHI (r0v11 'queueAttributions' com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf) = 
      (r0v5 'queueAttributions' com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf)
      (r0v15 'queueAttributions' com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf)
     binds: [B:109:0x022e, B:116:0x024d] A[DONT_GENERATE, DONT_INLINE]
      0x0257: PHI (r1v29 ??) = (r1v8 ??), (r1v34 ??) binds: [B:109:0x022e, B:116:0x024d] A[DONT_GENERATE, DONT_INLINE]
      0x0257: PHI (r4v11 ??) = (r4v3 ??), (r4v13 ??) binds: [B:109:0x022e, B:116:0x024d] A[DONT_GENERATE, DONT_INLINE]
      0x0257: PHI (r9v3 com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf) = 
      (r9v1 com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf)
      (r9v4 com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf)
     binds: [B:109:0x022e, B:116:0x024d] A[DONT_GENERATE, DONT_INLINE]
      0x0257: PHI (r10v2 Y9.f) = (r10v0 Y9.f), (r10v3 Y9.f) binds: [B:109:0x022e, B:116:0x024d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:120:0x025e  */
    /* JADX WARN: Code duplicated, block: B:123:0x0271  */
    /* JADX WARN: Code duplicated, block: B:129:0x02a8 A[LOOP:5: B:127:0x02a2->B:129:0x02a8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:133:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:136:0x02df  */
    /* JADX WARN: Code duplicated, block: B:137:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:139:0x02e6 A[PHI: r0 r1 r4 r8 r9 r10
      0x02e6: PHI (r0v17 java.util.Map) = (r0v10 java.util.Map), (r0v19 java.util.Map) binds: [B:119:0x025c, B:136:0x02df] A[DONT_GENERATE, DONT_INLINE]
      0x02e6: PHI (r1v37 ??) = (r1v27 ??), (r1v42 ??) binds: [B:119:0x025c, B:136:0x02df] A[DONT_GENERATE, DONT_INLINE]
      0x02e6: PHI (r4v20 ??) = (r4v10 ??), (r4v21 ??) binds: [B:119:0x025c, B:136:0x02df] A[DONT_GENERATE, DONT_INLINE]
      0x02e6: PHI (r8v18 com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf) = 
      (r8v2 com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf)
      (r8v19 com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf)
     binds: [B:119:0x025c, B:136:0x02df] A[DONT_GENERATE, DONT_INLINE]
      0x02e6: PHI (r9v6 com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf) = 
      (r9v2 com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf)
      (r9v7 com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf)
     binds: [B:119:0x025c, B:136:0x02df] A[DONT_GENERATE, DONT_INLINE]
      0x02e6: PHI (r10v5 Y9.f) = (r10v1 Y9.f), (r10v6 Y9.f) binds: [B:119:0x025c, B:136:0x02df] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:141:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:144:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:150:0x0336 A[LOOP:3: B:148:0x0330->B:150:0x0336, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:154:0x0367  */
    /* JADX WARN: Code duplicated, block: B:157:0x0370  */
    /* JADX WARN: Code duplicated, block: B:158:0x0375  */
    /* JADX WARN: Code duplicated, block: B:159:0x0377 A[PHI: r0 r1 r6 r7 r9 r10
      0x0377: PHI (r0v45 java.util.Map) = (r0v16 java.util.Map), (r0v46 java.util.Map) binds: [B:140:0x02ea, B:157:0x0370] A[DONT_GENERATE, DONT_INLINE]
      0x0377: PHI (r1v53 java.util.Map) = (r1v35 java.util.Map), (r1v57 java.util.Map) binds: [B:140:0x02ea, B:157:0x0370] A[DONT_GENERATE, DONT_INLINE]
      0x0377: PHI (r6v27 com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf) = 
      (r6v21 com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf)
      (r6v28 com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf)
     binds: [B:140:0x02ea, B:157:0x0370] A[DONT_GENERATE, DONT_INLINE]
      0x0377: PHI (r7v7 ??) = (r7v14 ??), (r7v10 ??) binds: [B:140:0x02ea, B:157:0x0370] A[DONT_GENERATE, DONT_INLINE]
      0x0377: PHI (r9v9 com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf) = 
      (r9v5 com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf)
      (r9v10 com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf)
     binds: [B:140:0x02ea, B:157:0x0370] A[DONT_GENERATE, DONT_INLINE]
      0x0377: PHI (r10v8 Y9.f) = (r10v4 Y9.f), (r10v9 Y9.f) binds: [B:140:0x02ea, B:157:0x0370] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:162:0x0382  */
    /* JADX WARN: Code duplicated, block: B:167:0x0399  */
    /* JADX WARN: Code duplicated, block: B:174:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:178:0x03d2 A[LOOP:1: B:176:0x03cc->B:178:0x03d2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:181:0x0407  */
    /* JADX WARN: Code duplicated, block: B:185:0x0413  */
    /* JADX WARN: Code duplicated, block: B:188:0x0424  */
    /* JADX WARN: Code duplicated, block: B:193:0x0435  */
    /* JADX WARN: Code duplicated, block: B:197:0x03a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:0x0393 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x0317 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:0x02f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:0x0289 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x026b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x009e A[PHI: r0
      0x009e: PHI (r0v1 Y9.f) = (r0v0 Y9.f), (r0v9 Y9.f) binds: [B:21:0x0086, B:26:0x0098] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:32:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:78:0x017c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0092, code lost:
    
        if (r1 == r3) goto L153;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v55 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.util.LinkedHashMap, java.util.Map] */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v1, types: [Xa.h$a] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(int r19, p150gi.c r20) {
        /*
            Method dump skipped, instruction units count: 1104
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y9.f.d(int, gi.c):java.lang.Object");
    }

    public final void e(PlaybackQueueProtobuf playbackQueueProtobuf) {
        playbackQueueProtobuf.getQueueIdentifier();
        Xj.c cVar = Y.f13596a;
        C1699g.c(H.a(Xj.b.f26480b), null, null, new h(null), 3);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final List<PlayerQueueItem> getAllQueueItems() {
        List<PlayerQueueItem> allItems = this.f26824e.getAllItems();
        kotlin.jvm.internal.l.f(allItems, "getAllItems(...)");
        return allItems;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final int getAudioVariant() {
        return -1;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final Set<MediaPlayerTrackInfo> getAvailableTracks() {
        return v.Q0(z.f36260a);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final long getBufferedPosition() {
        return 0L;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final String getContainerArtworkToken() {
        return this.f26824e.getContainerArtworkToken();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final int getContinuousPlaybackState() {
        return this.f26824e.getContinuousPlaybackMode();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final int getCrossFadeDuration() {
        return -1;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final int getCrossFadeMode() {
        return -1;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final int getCrossFadeState() {
        return 2;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final String getCurrentContainerHashId() {
        return this.f26824e.getContainerHashIdAtIndex(0);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final int getCurrentContainerIndex() {
        return this.f26824e.getContainerIndexAtIndex(0);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final long getCurrentContainerPersistentId() {
        return this.f26824e.getContainerPersistentIdAtIndex(0);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final String getCurrentContainerStoreId() {
        return this.f26824e.getContainerStoreIdAtIndex(0);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final int getCurrentContainerType() {
        return this.f26824e.getContainerTypeAtIndex(0);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final PlayerQueueItem getCurrentItem() {
        return this.f26824e.getItemAtIndex(0);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final PlaybackFormat getCurrentPlaybackFormat() {
        return new PlaybackFormat.Builder().build();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final long getCurrentPosition() {
        Object next;
        ContentItemMetadataProtobuf metadata;
        ContentItemMetadataProtobuf metadata2;
        ContentItemMetadataProtobuf metadata3;
        ContentItemMetadataProtobuf metadata4;
        p320pa.e eVar = this.f26825f;
        if (eVar == null) {
            return 0L;
        }
        p320pa.d dVar = eVar.f68230f;
        List<ContentItemProtobuf> contentItemList = dVar.f68223c.getContentItemList();
        kotlin.jvm.internal.l.f(contentItemList, "getContentItemList(...)");
        Iterator<T> it = contentItemList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((ContentItemProtobuf) next).getMetadata().getPlaybackRate() <= 0.1d);
        ContentItemProtobuf contentItemProtobuf = (ContentItemProtobuf) next;
        if (contentItemProtobuf == null) {
            List<ContentItemProtobuf> contentItemList2 = dVar.f68223c.getContentItemList();
            kotlin.jvm.internal.l.f(contentItemList2, "getContentItemList(...)");
            contentItemProtobuf = (ContentItemProtobuf) v.d0(contentItemList2);
        }
        double elapsedTimeTimestamp = (contentItemProtobuf == null || (metadata4 = contentItemProtobuf.getMetadata()) == null) ? 0.0d : metadata4.getElapsedTimeTimestamp();
        float playbackRate = (contentItemProtobuf == null || (metadata3 = contentItemProtobuf.getMetadata()) == null) ? 0.0f : metadata3.getPlaybackRate();
        long elapsedTime = ((contentItemProtobuf == null || (metadata2 = contentItemProtobuf.getMetadata()) == null) ? 0L : (long) metadata2.getElapsedTime()) * ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
        long duration = ((contentItemProtobuf == null || (metadata = contentItemProtobuf.getMetadata()) == null) ? 0L : (long) metadata.getDuration()) * ((long) 10000);
        long jN = (long) ((F2.a.n(elapsedTimeTimestamp) * playbackRate) + elapsedTime);
        F2.a.n(elapsedTimeTimestamp);
        return Long.min(duration, Long.max(0L, jN));
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final long getDuration() {
        if (getCurrentItem() == null) {
            return 0L;
        }
        PlayerQueueItem currentItem = getCurrentItem();
        kotlin.jvm.internal.l.d(currentItem);
        return currentItem.getItem().getDuration();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final int getPlaybackQueueIndex() {
        return 0;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final int getPlaybackQueueItemCount() {
        return this.f26824e.getItemCount();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final int getPlaybackQueueRepeatableItemCount() {
        return this.f26824e.getRepeatableItemCount();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final float getPlaybackRate() {
        p360ra.a aVar;
        p320pa.e eVar = this.f26825f;
        if (eVar == null || (aVar = eVar.f68229e.f75509e) == null) {
            return 0.0f;
        }
        return (float) aVar.f74895b;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final int getPlaybackState() {
        p360ra.a aVar;
        PlaybackStateProtobuf playbackStateProtobuf;
        p360ra.a aVar2;
        p320pa.e eVar = this.f26825f;
        Objects.toString((eVar == null || (aVar2 = eVar.f68229e.f75509e) == null) ? null : aVar2.f74894a);
        p320pa.e eVar2 = this.f26825f;
        if (eVar2 == null || (aVar = eVar2.f68229e.f75509e) == null || (playbackStateProtobuf = aVar.f74894a) == null) {
            return 3;
        }
        return p034ba.a.f(playbackStateProtobuf);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final PlaybackStoreConfigurationProxy getPlaybackStoreConfiguration() {
        return PlaybackStoreConfigurationProxy.INSTANCE.with(this.f26823d);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final boolean getQueueHasMultipleContainers() {
        return this.f26824e.getQueueHasMultipleContainers();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final List<PlayerQueueItem> getQueueItems() {
        List<PlayerQueueItem> upcomingItems = this.f26824e.getUpcomingItems();
        kotlin.jvm.internal.l.f(upcomingItems, "getUpcomingItems(...)");
        return upcomingItems;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final int getRepeatMode() {
        RepeatModeProtobuf repeatModeProtobuf;
        p320pa.e eVar = this.f26825f;
        if (eVar == null || (repeatModeProtobuf = eVar.f68229e.f75509e.f74896c) == null) {
            return 0;
        }
        return p034ba.a.d(repeatModeProtobuf);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final long getSavedPlaybackPosition() {
        return -1L;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final int getShuffleMode() {
        ShuffleModeProtobuf shuffleModeProtobuf;
        p320pa.e eVar = this.f26825f;
        if (eVar == null || (shuffleModeProtobuf = eVar.f68229e.f75509e.f74897d) == null) {
            return -1;
        }
        return p034ba.a.e(shuffleModeProtobuf);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final String getSourceContainerTitle() {
        return this.f26824e.getSourceContainerTitle();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final PlaybackFormat getTargetedPlaybackFormat(long j10) {
        return new PlaybackFormat.Builder().build();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final int getVideoHeight() {
        return 0;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final float getVideoPixelAspectRatio() {
        return 0.0f;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final int getVideoWidth() {
        return 0;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final float getVocalAttenuationLevel() {
        return 0.0f;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final int getVocalAttenuationMode() {
        return 0;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final int getVocalAttenuationState() {
        return 2;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final boolean isBuffering() {
        p320pa.e eVar = this.f26825f;
        p360ra.a aVar = eVar != null ? eVar.f68229e.f75509e : null;
        boolean z10 = (aVar != null ? aVar.f74894a : null) != PlaybackStateProtobuf.PlaybackStateProtobuf_Playing;
        Objects.toString(aVar != null ? aVar.f74894a : null);
        return z10;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final boolean isLiveStream() {
        if (this.l) {
            return true;
        }
        PlayerQueueItem itemAtIndex = this.f26824e.getItemAtIndex(0);
        if (itemAtIndex != null) {
            PlayerMediaItem item = itemAtIndex.getItem();
            kotlin.jvm.internal.l.f(item, "getItem(...)");
            if (item instanceof RadioMediaItem) {
                RadioMediaItem radioMediaItem = (RadioMediaItem) item;
                if (radioMediaItem.isLiveRadio() && radioMediaItem.getStreamType() == PlayerRadioMediaItem.StreamType.HLS) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void moveQueueItemWithId(long j10, long j11, int i10) {
        this.f26824e.moveItemWithId(j10, j11, i10);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void pause() {
        Xj.c cVar = Y.f13596a;
        C1699g.c(H.a(Xj.b.f26480b), null, null, new C0296f(null), 3);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void play() {
        Xj.c cVar = Y.f13596a;
        C1699g.c(H.a(Xj.b.f26480b), null, null, new g(null), 3);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void prepare(PlaybackQueueItemProvider queueProvider) {
        kotlin.jvm.internal.l.g(queueProvider, "queueProvider");
        prepare(queueProvider, false);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void release() {
        LocalPlaybackQueueManager localPlaybackQueueManager = this.f26824e;
        localPlaybackQueueManager.removeListener(this.f26826g);
        localPlaybackQueueManager.release();
        this.f26825f = null;
        this.f26822c = new CopyOnWriteArraySet();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void removeListener(MediaPlayerController.Listener listener) {
        kotlin.jvm.internal.l.g(listener, "listener");
        this.f26822c = L.r(this.f26822c, listener);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void removeProvider(PlaybackQueueItemProvider playbackQueueItemProvider) {
        kotlin.jvm.internal.l.d(playbackQueueItemProvider);
        playbackQueueItemProvider.getId();
        this.f26824e.removeProvider(playbackQueueItemProvider);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void removeQueueItemWithId(long j10) {
        this.f26824e.removeItemWithId(j10);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void restoreState(boolean z10, boolean z11) {
        P p8 = new P(this, 1);
        Handler handler = this.f26821b;
        int i10 = Oj.f.f15195a;
        Oj.d dVar = new Oj.d(handler, "WranglerPlayerController", false);
        C2505d c2505dA = H.a(dVar);
        dVar.c0(c2505dA.f22923a, new U3.f(p8, 1));
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void seekToPosition(long j10) {
        Xj.c cVar = Y.f13596a;
        C1699g.c(H.a(Xj.b.f26480b), null, null, new i(j10, null), 3);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void setContinuousPlaybackState(boolean z10) {
        this.f26824e.setContinuousPlaybackState(z10);
        Xj.c cVar = Y.f13596a;
        C1699g.c(H.a(Xj.b.f26480b), null, null, new j(z10, null), 3);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void setQueueUpcomingItemsMaxCount(int i10) {
        this.f26824e.setUpcomingItemsMaxCount(i10);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void setRepeatMode(int i10) {
        Xj.c cVar = Y.f13596a;
        C1699g.c(H.a(Xj.b.f26480b), null, null, new k(i10, null), 3);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void setShuffleMode(int i10) {
        Xj.c cVar = Y.f13596a;
        C1699g.c(H.a(Xj.b.f26480b), null, null, new l(i10, null), 3);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void setVolume(Float f10) {
        float fFloatValue = f10.floatValue();
        Xj.c cVar = Y.f13596a;
        C1699g.c(H.a(Xj.b.f26480b), null, null, new q(this, fFloatValue, null), 3);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void skipToNextItem() {
        Xj.c cVar = Y.f13596a;
        C1699g.c(H.a(Xj.b.f26480b), null, null, new m(null), 3);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void skipToPreviousItem() {
        Xj.c cVar = Y.f13596a;
        C1699g.c(H.a(Xj.b.f26480b), null, null, new n(null), 3);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void skipToQueueItemWithId(long j10) {
        LocalPlaybackQueueManager localPlaybackQueueManager = this.f26824e;
        PlayerQueueItem itemAtIndex = localPlaybackQueueManager.getItemAtIndex(localPlaybackQueueManager.indexOfId(j10));
        Xj.c cVar = Y.f13596a;
        C1699g.c(H.a(Xj.b.f26480b), null, null, new o(itemAtIndex, this, j10, null), 3);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void stop() {
        Xj.c cVar = Y.f13596a;
        C1699g.c(H.a(Xj.b.f26480b), null, null, new p(null), 3);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends RuntimeException {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f26843a;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a {
            private static final /* synthetic */ p169hi.a $ENTRIES;
            private static final /* synthetic */ a[] $VALUES;
            public static final a RemoteEndDisconnected;
            public static final a Unknown;

            static {
                a aVar = new a("Unknown", 0);
                Unknown = aVar;
                a aVar2 = new a("RemoteEndDisconnected", 1);
                RemoteEndDisconnected = aVar2;
                a[] aVarArr = {aVar, aVar2};
                $VALUES = aVarArr;
                $ENTRIES = C4609h0.e(aVarArr);
            }

            public a() {
                throw null;
            }

            public static a valueOf(String str) {
                return (a) Enum.valueOf(a.class, str);
            }

            public static a[] values() {
                return (a[]) $VALUES.clone();
            }
        }

        public c() {
            this(a.Unknown);
        }

        public c(a subType) {
            kotlin.jvm.internal.l.g(subType, "subType");
            this.f26843a = subType;
        }
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void prepare(PlaybackQueueItemProvider queueProvider, boolean z10) {
        kotlin.jvm.internal.l.g(queueProvider, "queueProvider");
        prepare(queueProvider, 1, z10);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void prepare(PlaybackQueueItemProvider queueProvider, int i10, boolean z10) {
        kotlin.jvm.internal.l.g(queueProvider, "queueProvider");
        prepare(queueProvider, 1, z10, -1);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void prepare(PlaybackQueueItemProvider queueProvider, int i10, boolean z10, int i11) {
        kotlin.jvm.internal.l.g(queueProvider, "queueProvider");
        if (queueProvider.getShuffleMode() == 1) {
            queueProvider.setShuffleMode(0);
            p320pa.e eVar = this.f26825f;
            if (eVar != null) {
                eVar.f68233i = true;
            }
        } else {
            p320pa.e eVar2 = this.f26825f;
            if (eVar2 != null) {
                eVar2.f68233i = false;
            }
        }
        p320pa.e eVar3 = this.f26825f;
        if (eVar3 != null) {
            eVar3.f68232h = z10;
        }
        this.f26824e.addItems(queueProvider, i10);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void setMediaAssetCacheUpdateWhenReady() {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void setCrossFadeDuration(int i10) {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void setCrossFadeState(int i10) {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void setItemPositionProvider(PlayerMediaItemPositionProvider playerMediaItemPositionProvider) {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void setPauseReason(int i10) {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void setRadioLikeState(int i10) {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void setTimedTextTrackSelection(MediaPlayerTrackInfo mediaPlayerTrackInfo) {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void setVideoOutputSurface(Surface surface) {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void setVocalAttenuationLevel(float f10) {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void setVocalAttenuationMode(int i10) {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void setTimedTextOutputHandler(TimedTextOutput timedTextOutput, Handler handler) {
    }
}
