package p507Y9;

import ai.C8541r;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import android.view.Surface;
import ba.C9906a;
import bi.C10055G;
import bi.C10056H;
import bi.C10060L;
import bi.C10077p;
import bi.C10080s;
import bi.C10083v;
import bi.C10086y;
import bi.C10087z;
import com.apple.android.mediaservices.javanative.common.CFTypes;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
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
import com.apple.android.music.player.C13635X;
import com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController;
import com.apple.android.music.profiles.BaseProfileEpoxyController;
import com.apple.android.music.remoteclient.generated.CommandInfoProtobuf;
import com.apple.android.music.remoteclient.generated.CommandProtobuf;
import com.apple.android.music.remoteclient.generated.Container;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.remoteclient.generated.ContentItemProtobuf;
import com.apple.android.music.remoteclient.generated.Item;
import com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf;
import com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf;
import com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf;
import com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf;
import com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf;
import com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf;
import com.apple.android.music.remoteclient.generated.RepeatModeProtobuf;
import com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf;
import com.apple.android.music.remoteclient.generated.SupportedCommandsProtobuf;
import com.apple.android.music.remoteclient.generated.UserIdentityProtobuf;
import com.google.android.gms.internal.measurement.C17167h0;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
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
import kotlin.jvm.internal.C19981l;
import p032Ba.C0293P;
import p032Ba.C0308c0;
import p032Ba.C0310d0;
import p067D1.C0767v;
import p087E.C0911a;
import p111F2.C1236a;
import p149Gj.C1715f;
import p195J3.C2501h;
import p212K.C2955H;
import p212K.C2957I;
import p212K.C3061x;
import p253M0.C3583p;
import p292Nj.C4054H;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p293O.C4245r;
import p313Oj.C4537d;
import p313Oj.C4539f;
import p343Q7.C4751j;
import p422U3.RunnableC6589f;
import p436Uj.C6877d;
import p457W.C7340n;
import p487Xa.C7759h;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p527Z9.InterfaceC8251a;
import p549aa.C8465a;
import p549aa.C8466b;
import p679hi.InterfaceC18961a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p851ra.C22941a;
import p929w9.C24445Q;
import p929w9.InterfaceC24474a;
import p932wc.C24676a;
import pa.C21549d;
import pa.C21550e;
import sa.C23138f;

/* JADX INFO: renamed from: Y9.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C7955f implements MediaPlayerController {

    /* JADX INFO: renamed from: a */
    public final String f27185a;

    /* JADX INFO: renamed from: b */
    public final Handler f27186b;

    /* JADX INFO: renamed from: c */
    public AbstractSet f27187c;

    /* JADX INFO: renamed from: d */
    public final MediaPlayerContext f27188d;

    /* JADX INFO: renamed from: e */
    public final LocalPlaybackQueueManager f27189e;

    /* JADX INFO: renamed from: f */
    public C21550e f27190f;

    /* JADX INFO: renamed from: g */
    public final b f27191g;

    /* JADX INFO: renamed from: h */
    public InterfaceC8251a f27192h;

    /* JADX INFO: renamed from: j */
    public boolean f27193j;

    /* JADX INFO: renamed from: k */
    public boolean f27194k;

    /* JADX INFO: renamed from: l */
    public boolean f27195l;

    /* JADX INFO: renamed from: x */
    public final C0308c0 f27196x;

    /* JADX INFO: renamed from: y */
    public boolean f27197y;

    /* JADX INFO: renamed from: Y9.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final PlaybackQueueProtobuf f27198a;

        /* JADX INFO: renamed from: b */
        public final Map<String, Artwork> f27199b;

        /* JADX INFO: renamed from: c */
        public final LinkedHashMap f27200c;

        /* JADX INFO: renamed from: d */
        public final Object f27201d;

        /* JADX INFO: renamed from: e */
        public final boolean f27202e;

        public a(PlaybackQueueProtobuf playbackQueueProtobuf, Map map, LinkedHashMap linkedHashMap, Map map2, boolean z10) {
            this.f27198a = playbackQueueProtobuf;
            this.f27199b = map;
            this.f27200c = linkedHashMap;
            this.f27201d = map2;
            this.f27202e = z10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f27198a.equals(aVar.f27198a) && this.f27199b.equals(aVar.f27199b) && this.f27200c.equals(aVar.f27200c) && this.f27201d.equals(aVar.f27201d) && this.f27202e == aVar.f27202e;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f27202e) + ((this.f27201d.hashCode() + ((this.f27200c.hashCode() + ((this.f27199b.hashCode() + (this.f27198a.hashCode() * 31)) * 31)) * 31)) * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("FetchRemoteQueueResult(queue=");
            sb2.append(this.f27198a);
            sb2.append(", socialIdToArtworkMap=");
            sb2.append(this.f27199b);
            sb2.append(", resolvedMetadata=");
            sb2.append(this.f27200c);
            sb2.append(", personIdToSocialIdMap=");
            sb2.append(this.f27201d);
            sb2.append(", isAlwaysLive=");
            return C2501h.m3991b(sb2, this.f27202e, ")");
        }
    }

    /* JADX INFO: renamed from: Y9.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b implements PlaybackQueueManager.Listener {

        /* JADX INFO: renamed from: Y9.f$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f27204a;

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
                f27204a = iArr;
            }
        }

        /* JADX INFO: renamed from: Y9.f$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$LocalQueueListener$onPlaybackQueueChanged$2", m24904f = "WranglerPlayerController.kt", m24905l = {C13449BR.isDownloading}, m24906m = "invokeSuspend")
        public static final class C26072b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f27205a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ PlaybackQueueManager f27206b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ C7955f f27207c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ ArrayList f27208d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C26072b(PlaybackQueueManager playbackQueueManager, C7955f c7955f, ArrayList arrayList, Continuation continuation) {
                super(2, continuation);
                this.f27206b = playbackQueueManager;
                this.f27207c = c7955f;
                this.f27208d = arrayList;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C26072b(this.f27206b, this.f27207c, this.f27208d, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((C26072b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                Container.ContainerType containerType;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f27205a;
                C7955f c7955f = this.f27207c;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    PlaybackQueueManager playbackQueueManager = this.f27206b;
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
                    String str = c7955f.f27185a;
                    ArrayList arrayList = this.f27208d;
                    arrayList.size();
                    Objects.toString(containerType2);
                    if (arrayList.isEmpty() && containerStoreIdAtIndex == null) {
                        PlaybackQueueProtobuf playbackQueueProtobufBuild = PlaybackQueueProtobuf.newBuilder().build();
                        C19981l.m26524f(playbackQueueProtobufBuild, "build(...)");
                        c7955f.m10415e(playbackQueueProtobufBuild);
                        return Unit.f64582a;
                    }
                    C21550e c21550e = c7955f.f27190f;
                    if (c21550e != null) {
                        String featureNameAtIndex = playbackQueueManager.getFeatureNameAtIndex(playbackQueueManager.getCurrentIndex());
                        if (featureNameAtIndex == null) {
                            featureNameAtIndex = "";
                        }
                        this.f27205a = 1;
                        if (c21550e.m28258p(containerStoreIdAtIndex, containerType2, arrayList, featureNameAtIndex, this) == enumC18475a) {
                            return enumC18475a;
                        }
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                c7955f.f27197y = true;
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: Y9.f$b$c */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$LocalQueueListener$onPlaybackRepeatModeChanged$1", m24904f = "WranglerPlayerController.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
            public c() {
                throw null;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(2, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: Y9.f$b$d */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$LocalQueueListener$onPlaybackShuffleModeChanged$1", m24904f = "WranglerPlayerController.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
            public d() {
                throw null;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new d(2, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                return Unit.f64582a;
            }
        }

        public b() {
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public final void onPlaybackModeChange(PlaybackQueueManager playbackQueueManager, PlaybackModeContainer playbackModeContainer) {
            C19981l.m26525g(playbackQueueManager, "playbackQueueManager");
            C7955f c7955f = C7955f.this;
            String str = c7955f.f27185a;
            playbackQueueManager.toString();
            Objects.toString(playbackModeContainer);
            C19981l.m26522d(playbackModeContainer);
            if (playbackModeContainer.didShuffleModeChange()) {
                onPlaybackShuffleModeChanged(playbackQueueManager, playbackModeContainer.getShuffleMode());
            }
            if (playbackModeContainer.didRepeatModeChanged()) {
                onPlaybackRepeatModeChanged(playbackQueueManager, playbackModeContainer.getRepeatMode());
            }
            c7955f.m10411a(new C7956g(c7955f, 0, playbackModeContainer));
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public final void onPlaybackQueueChanged(PlaybackQueueManager playbackQueueManager, int i10) {
            String subscriptionStoreId;
            int i11 = 2;
            C19981l.m26525g(playbackQueueManager, "playbackQueueManager");
            C7955f c7955f = C7955f.this;
            String str = c7955f.f27185a;
            playbackQueueManager.getCurrentIndex();
            playbackQueueManager.getItemCount();
            List<PlayerQueueItem> upcomingItems = playbackQueueManager.getUpcomingItems();
            C19981l.m26524f(upcomingItems, "getUpcomingItems(...)");
            for (PlayerQueueItem playerQueueItem : upcomingItems) {
                PlayerMediaItem item = playerQueueItem.getItem();
                C19981l.m26524f(item, "getItem(...)");
                if (item.getPlaybackEndpointType() == 2 && ((subscriptionStoreId = item.getSubscriptionStoreId()) == null || subscriptionStoreId.length() == 0)) {
                    playbackQueueManager.removeItemWithId(playerQueueItem.getPlaybackQueueId());
                }
            }
            ArrayList arrayListM14189b = C9906a.m14189b(playbackQueueManager, playbackQueueManager.getCurrentIndex(), playbackQueueManager.getItemCount(), c7955f.f27196x);
            C7858c c7858c = C4087Y.f13770a;
            C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, new C26072b(playbackQueueManager, c7955f, arrayListM14189b, null), 3);
            List<PlayerQueueItem> upcomingItems2 = playbackQueueManager.getUpcomingItems();
            C19981l.m26524f(upcomingItems2, "getUpcomingItems(...)");
            c7955f.m10411a(new C2955H(c7955f, i11, upcomingItems2));
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public final void onPlaybackQueueError(PlaybackQueueManager playbackQueueManager, Exception error) {
            C19981l.m26525g(playbackQueueManager, "playbackQueueManager");
            C19981l.m26525g(error, "error");
            C7955f c7955f = C7955f.this;
            String str = c7955f.f27185a;
            playbackQueueManager.toString();
            error.toString();
            c7955f.m10411a(new C4751j(error, 1, c7955f));
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public final void onPlaybackQueueItemMetadataChanged(PlaybackQueueManager playbackQueueManager, PlayerQueueItem queueItem) {
            C19981l.m26525g(playbackQueueManager, "playbackQueueManager");
            C19981l.m26525g(queueItem, "queueItem");
            String str = C7955f.this.f27185a;
            playbackQueueManager.toString();
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public final void onPlaybackQueueItemProviderError(PlaybackQueueManager playbackQueueManager, PlaybackQueueItemProvider queueItemProvider, Exception error) {
            C19981l.m26525g(playbackQueueManager, "playbackQueueManager");
            C19981l.m26525g(queueItemProvider, "queueItemProvider");
            C19981l.m26525g(error, "error");
            String str = C7955f.this.f27185a;
            playbackQueueManager.toString();
            error.toString();
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public final void onPlaybackQueueItemsAdded(PlaybackQueueManager playbackQueueManager, PlaybackQueueItemsAdded playbackQueueItemsAdded) {
            QueueEndActionProtobuf currentQueueEndAction;
            RepeatModeProtobuf repeatModeProtobuf;
            ShuffleModeProtobuf shuffleModeProtobuf;
            C19981l.m26525g(playbackQueueManager, "playbackQueueManager");
            C19981l.m26525g(playbackQueueItemsAdded, "playbackQueueItemsAdded");
            C7955f c7955f = C7955f.this;
            String str = c7955f.f27185a;
            playbackQueueItemsAdded.getInsertionType();
            playbackQueueItemsAdded.getContainerType();
            playbackQueueItemsAdded.getItemType();
            playbackQueueItemsAdded.getInsertionNotificationMode();
            boolean z10 = false;
            c7955f.m10411a(new C2957I(c7955f, 2, playbackQueueManager.getItemAtIndex(0)));
            c7955f.m10411a(new C7958i(c7955f, 0));
            c7955f.m10411a(new C4245r(c7955f, 1, playbackQueueItemsAdded));
            if (c7955f.f27194k) {
                c7955f.f27194k = false;
                C21550e c21550e = c7955f.f27190f;
                playbackQueueManager.setShuffleMode((c21550e == null || (shuffleModeProtobuf = c21550e.f69917e.f77241e.f76619d) == null) ? -1 : C9906a.m14192e(shuffleModeProtobuf), false);
                C21550e c21550e2 = c7955f.f27190f;
                playbackQueueManager.setRepeatMode((c21550e2 == null || (repeatModeProtobuf = c21550e2.f69917e.f77241e.f76618c) == null) ? 0 : C9906a.m14191d(repeatModeProtobuf));
                C21550e c21550e3 = c7955f.f27190f;
                if (c21550e3 != null) {
                    SupportedCommandsProtobuf supportedCommands = c21550e3.f69917e.f77242f;
                    C19981l.m26524f(supportedCommands, "supportedCommands");
                    CommandInfoProtobuf commandInfoProtobufM2919e = C1715f.m2919e(supportedCommands, CommandProtobuf.CommandProtobuf_ChangeQueueEndAction);
                    if (commandInfoProtobufM2919e == null || (currentQueueEndAction = commandInfoProtobufM2919e.getCurrentQueueEndAction()) == null) {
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
            C19981l.m26525g(playbackQueueManager, "playbackQueueManager");
            String str = C7955f.this.f27185a;
            playbackQueueManager.toString();
        }

        /* JADX WARN: Code duplicated, block: B:36:0x0096  */
        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public final void onPlaybackQueueUpdated(PlaybackQueueManager playbackQueueManager, PlaybackQueueUpdate playbackQueueUpdate) {
            String identifier;
            ContentItemProtobuf contentItemProtobufM28250h;
            int i10 = 0;
            C19981l.m26525g(playbackQueueManager, "playbackQueueManager");
            C19981l.m26525g(playbackQueueUpdate, "playbackQueueUpdate");
            C7955f c7955f = C7955f.this;
            String str = c7955f.f27185a;
            playbackQueueManager.toString();
            playbackQueueUpdate.toString();
            PlaybackQueueUpdate.UpdateType updateType = playbackQueueUpdate.updateType();
            int i11 = updateType == null ? -1 : a.f27204a[updateType.ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    PlaybackQueueItemsAdded playbackQueueItemsAdded = (PlaybackQueueItemsAdded) playbackQueueUpdate;
                    if (c7955f.f27197y && playbackQueueItemsAdded.getContainerType() == 3) {
                        c7955f.f27197y = false;
                    } else {
                        int index = playbackQueueItemsAdded.getIndex();
                        ArrayList arrayListM14189b = C9906a.m14189b(c7955f.f27189e, index, playbackQueueItemsAdded.getNumOfItems() + index, c7955f.f27196x);
                        C21550e c21550e = c7955f.f27190f;
                        ContentItemProtobuf contentItemProtobufM28250h2 = c21550e != null ? c21550e.m28250h(index - 1) : null;
                        if (!arrayListM14189b.isEmpty() && contentItemProtobufM28250h2 != null) {
                            C7858c c7858c = C4087Y.f13770a;
                            C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, new C7963n(contentItemProtobufM28250h2, c7955f, arrayListM14189b, index, null), 3);
                        }
                    }
                } else if (i11 == 3) {
                    PlaybackQueueItemMoved playbackQueueItemMoved = (PlaybackQueueItemMoved) playbackQueueUpdate;
                    playbackQueueItemMoved.getFromIndex();
                    playbackQueueItemMoved.getToIndex();
                    playbackQueueItemMoved.toString();
                    int fromIndex = playbackQueueItemMoved.getFromIndex();
                    int toIndex = playbackQueueItemMoved.getToIndex();
                    C21550e c21550e2 = c7955f.f27190f;
                    String identifier2 = (c21550e2 == null || (contentItemProtobufM28250h = c21550e2.m28250h(fromIndex)) == null) ? null : contentItemProtobufM28250h.getIdentifier();
                    C21550e c21550e3 = c7955f.f27190f;
                    if (c21550e3 == null) {
                        identifier = null;
                    } else {
                        if (fromIndex >= toIndex) {
                            toIndex--;
                        }
                        ContentItemProtobuf contentItemProtobufM28250h3 = c21550e3.m28250h(toIndex);
                        if (contentItemProtobufM28250h3 != null) {
                            identifier = contentItemProtobufM28250h3.getIdentifier();
                        } else {
                            identifier = null;
                        }
                    }
                    if (identifier2 != null && identifier != null) {
                        C7858c c7858c2 = C4087Y.f13770a;
                        C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, new C7964o(c7955f, identifier2, identifier, null), 3);
                    }
                } else if (i11 == 4) {
                    int itemIndex = ((PlaybackQueueItemRemoved) playbackQueueUpdate).getItemIndex();
                    C21550e c21550e4 = c7955f.f27190f;
                    ContentItemProtobuf contentItemProtobufM28250h4 = c21550e4 != null ? c21550e4.m28250h(itemIndex) : null;
                    String identifier3 = contentItemProtobufM28250h4 != null ? contentItemProtobufM28250h4.getIdentifier() : null;
                    if (identifier3 != null) {
                        C7858c c7858c3 = C4087Y.f13770a;
                        C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, new C7965p(c7955f, identifier3, null), 3);
                    }
                }
            }
            List<PlayerQueueItem> upcomingItems = playbackQueueManager.getUpcomingItems();
            C19981l.m26524f(upcomingItems, "getUpcomingItems(...)");
            c7955f.m10411a(new C7957h(c7955f, i10, upcomingItems));
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public final void onPlaybackRepeatModeChanged(PlaybackQueueManager playbackQueueManager, int i10) {
            C19981l.m26525g(playbackQueueManager, "playbackQueueManager");
            C7955f c7955f = C7955f.this;
            String str = c7955f.f27185a;
            playbackQueueManager.toString();
            C7858c c7858c = C4087Y.f13770a;
            C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, new c(2, null), 3);
            c7955f.m10411a(new C3583p(c7955f, i10));
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public final void onPlaybackShuffleModeChanged(PlaybackQueueManager playbackQueueManager, int i10) {
            C19981l.m26525g(playbackQueueManager, "playbackQueueManager");
            C7955f c7955f = C7955f.this;
            String str = c7955f.f27185a;
            C7858c c7858c = C4087Y.f13770a;
            C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, new d(2, null), 3);
            c7955f.m10411a(new C7340n(c7955f, 2));
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public final void onReadyToAddContinuousProvider(PlaybackQueueManager playbackQueueManager, PlaybackQueueItemProvider.CancellationContext cancellationContext) {
            C19981l.m26525g(playbackQueueManager, "playbackQueueManager");
        }
    }

    /* JADX INFO: renamed from: Y9.f$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$connectionDidClosed$3", m24904f = "WranglerPlayerController.kt", m24905l = {1122}, m24906m = "invokeSuspend")
    public final class d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Object>, Object> {

        /* JADX INFO: renamed from: a */
        public int f27210a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f27211b;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f27213d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f27213d = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = C7955f.this.new d(this.f27213d, continuation);
            dVar.f27211b = obj;
            return dVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Object> continuation) {
            return ((d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            MediaEntity[] data;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f27210a;
            String str = this.f27213d;
            final C7955f c7955f = C7955f.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f27211b;
                String str2 = c7955f.f27185a;
                InterfaceC24474a interfaceC24474aM1576h = C0911a.m1576h();
                this.f27211b = interfaceC4052G;
                this.f27210a = 1;
                obj = ((C24445Q) interfaceC24474aM1576h).mo30601b0(this, "stations", str, C10086y.f36820a);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
            MediaEntity mediaEntity = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : data[0];
            CollectionItemView collectionItemView$default = mediaEntity != null ? MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null) : null;
            if (collectionItemView$default == null) {
                return new Integer(Log.i(c7955f.f27185a, "Failed to resolve ".concat(str)));
            }
            String str3 = c7955f.f27185a;
            final BaseRadioPlaybackQueueItemProvider baseRadioPlaybackQueueItemProviderBuild = new RadioPlaybackQueueItemProvider.Builder().sourceItem(collectionItemView$default).build();
            C13635X c13635xM17273a = C13635X.m17273a();
            C13635X.a aVar = new C13635X.a() { // from class: Y9.j
                @Override // com.apple.android.music.player.C13635X.a
                /* JADX INFO: renamed from: a */
                public final void mo10416a(C13635X.a aVar2, MediaPlayerController mediaPlayerController) {
                    String str4 = c7955f.f27185a;
                    Objects.toString(mediaPlayerController);
                    mediaPlayerController.prepare(baseRadioPlaybackQueueItemProviderBuild);
                    C13635X c13635xM17273a2 = C13635X.m17273a();
                    c13635xM17273a2.getClass();
                    Objects.toString(aVar2);
                    ArrayList<C13635X.a> arrayList = c13635xM17273a2.f47559a;
                    if (arrayList.contains(aVar2)) {
                        arrayList.remove(aVar2);
                    }
                }
            };
            c13635xM17273a.getClass();
            Objects.toString(aVar);
            MediaPlayerController mediaPlayerController = c13635xM17273a.f47560b;
            if ((mediaPlayerController instanceof C7955f) || (mediaPlayerController instanceof CastMediaPlayerController)) {
                c13635xM17273a.f47559a.add(aVar);
            } else {
                aVar.mo10416a(aVar, mediaPlayerController);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Y9.f$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$participantsDidChange$1", m24904f = "WranglerPlayerController.kt", m24905l = {1065}, m24906m = "invokeSuspend")
    public final class e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f27214a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C24676a[] f27215b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C7955f f27216c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C24676a[] c24676aArr, C7955f c7955f, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f27215b = c24676aArr;
            this.f27216c = c7955f;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f27215b, this.f27216c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            C7955f c7955f;
            List<InterfaceC8251a.a> listM14426M0;
            String url;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f27214a;
            C24676a[] c24676aArr = this.f27215b;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                HashSet hashSet = new HashSet();
                ArrayList arrayList = new ArrayList();
                for (C24676a c24676a : c24676aArr) {
                    if (hashSet.add(c24676a.f84142a)) {
                        arrayList.add(c24676a);
                    }
                }
                ArrayList arrayList2 = new ArrayList(C10077p.m14397A(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((C24676a) it.next()).f84142a);
                }
                C7759h.a aVar = C7759h.f26473a;
                this.f27214a = 1;
                obj = aVar.m10242b(arrayList2, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            Map map = (Map) obj;
            int length = c24676aArr.length;
            int i11 = 0;
            while (true) {
                c7955f = this.f27216c;
                if (i11 >= length) {
                    break;
                }
                C24676a c24676a2 = c24676aArr[i11];
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    if (C19981l.m26521c(entry.getKey(), c24676a2.f84142a)) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                Artwork artwork = (Artwork) C10083v.m14447c0(linkedHashMap.values());
                if (artwork == null || (url = artwork.getUrl()) == null) {
                    url = "";
                }
                c24676a2.getClass();
                c24676a2.f84149h = url;
                String str = c7955f.f27185a;
                i11++;
            }
            InterfaceC8251a interfaceC8251a = c7955f.f27192h;
            C8465a c8465a = interfaceC8251a instanceof C8465a ? (C8465a) interfaceC8251a : null;
            if (c8465a != null) {
                synchronized (c8465a.f29339c) {
                    listM14426M0 = C10083v.m14426M0(c8465a.f29339c);
                }
                for (InterfaceC8251a.a aVar2 : listM14426M0) {
                    ArrayList arrayList3 = new ArrayList();
                    for (C24676a c24676a3 : c24676aArr) {
                        if (c24676a3.f84148g) {
                            arrayList3.add(c24676a3);
                        }
                    }
                    C24676a[] c24676aArr2 = (C24676a[]) arrayList3.toArray(new C24676a[0]);
                    ArrayList arrayList4 = new ArrayList();
                    for (C24676a c24676a4 : c24676aArr) {
                        if (!c24676a4.f84148g) {
                            arrayList4.add(c24676a4);
                        }
                    }
                    aVar2.mo9879b(c24676aArr2, (C24676a[]) arrayList4.toArray(new C24676a[0]));
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Y9.f$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$pause$1", m24904f = "WranglerPlayerController.kt", m24905l = {520}, m24906m = "invokeSuspend")
    public static final class f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f27217a;

        public f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C7955f.this.new f(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f27217a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C21550e c21550e = C7955f.this.f27190f;
                if (c21550e != null) {
                    this.f27217a = 1;
                    if (c21550e.m28254l(this) == enumC18475a) {
                        return enumC18475a;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Y9.f$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$play$1", m24904f = "WranglerPlayerController.kt", m24905l = {CFTypes.kCFStringEncodingISOLatin1}, m24906m = "invokeSuspend")
    public static final class g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f27219a;

        public g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C7955f.this.new g(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f27219a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C21550e c21550e = C7955f.this.f27190f;
                if (c21550e != null) {
                    this.f27219a = 1;
                    if (c21550e.m28255m(this) == enumC18475a) {
                        return enumC18475a;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Y9.f$h */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$playbackQueueDidInvalidate$1", m24904f = "WranglerPlayerController.kt", m24905l = {984}, m24906m = "invokeSuspend")
    public static final class h extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f27221a;

        public h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C7955f.this.new h(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((h) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            ContentItemMetadataProtobuf metadata;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f27221a;
            C7955f c7955f = C7955f.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C21550e c21550e = c7955f.f27190f;
                if (c21550e != null && c21550e.f69917e.f77240d != C23138f.a.Connected) {
                    return Unit.f64582a;
                }
                this.f27221a = 1;
                obj = c7955f.m10414d(100, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            a aVar = (a) obj;
            c7955f.f27195l = aVar.f27202e;
            PlaybackQueueProtobuf playbackQueueProtobuf = aVar.f27198a;
            playbackQueueProtobuf.getContentItemCount();
            Objects.toString(playbackQueueProtobuf);
            List<ContentItemProtobuf> contentItemList = playbackQueueProtobuf.getContentItemList();
            C19981l.m26524f(contentItemList, "getContentItemList(...)");
            ContentItemProtobuf contentItemProtobuf = (ContentItemProtobuf) C10083v.m14448d0(contentItemList);
            c7955f.f27189e.addItems(new ItemListPlaybackQueueItemProvider.Builder().dataSource(new C7950a(aVar), null).setContainerType((contentItemProtobuf == null || (metadata = contentItemProtobuf.getMetadata()) == null) ? 0 : C9906a.m14190c(C9906a.m14188a(metadata))).setInsertionNotificationMode(0).setStaticId(2147483646).build(), 5);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Y9.f$i */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$seekToPosition$1", m24904f = "WranglerPlayerController.kt", m24905l = {538}, m24906m = "invokeSuspend")
    public static final class i extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f27223a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ long f27225c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(long j10, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f27225c = j10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C7955f.this.new i(this.f27225c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((i) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f27223a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C21550e c21550e = C7955f.this.f27190f;
                if (c21550e != null) {
                    double d10 = this.f27225c;
                    this.f27223a = 1;
                    if (c21550e.m28259q(d10, this) == enumC18475a) {
                        return enumC18475a;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Y9.f$j */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$setContinuousPlaybackState$1", m24904f = "WranglerPlayerController.kt", m24905l = {641}, m24906m = "invokeSuspend")
    public static final class j extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f27226a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f27228c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(boolean z10, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f27228c = z10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C7955f.this.new j(this.f27228c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((j) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f27226a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C21550e c21550e = C7955f.this.f27190f;
                if (c21550e != null) {
                    this.f27226a = 1;
                    if (c21550e.m28244b(this.f27228c, this) == enumC18475a) {
                        return enumC18475a;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Y9.f$k */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$setRepeatMode$1", m24904f = "WranglerPlayerController.kt", m24905l = {599}, m24906m = "invokeSuspend")
    public static final class k extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f27229a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f27231c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(int i10, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f27231c = i10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C7955f.this.new k(this.f27231c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((k) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            RepeatModeProtobuf repeatModeProtobuf;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f27229a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C21550e c21550e = C7955f.this.f27190f;
                if (c21550e != null) {
                    int i11 = this.f27231c;
                    if (i11 == 0) {
                        repeatModeProtobuf = RepeatModeProtobuf.RepeatModeProtobuf_None;
                    } else if (i11 != 1) {
                        repeatModeProtobuf = i11 != 2 ? RepeatModeProtobuf.RepeatModeProtobuf_Unknown : RepeatModeProtobuf.RepeatModeProtobuf_All;
                    } else {
                        repeatModeProtobuf = RepeatModeProtobuf.RepeatModeProtobuf_One;
                    }
                    this.f27229a = 1;
                    if (c21550e.m28245c(repeatModeProtobuf, this) == enumC18475a) {
                        return enumC18475a;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Y9.f$l */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$setShuffleMode$1", m24904f = "WranglerPlayerController.kt", m24905l = {606}, m24906m = "invokeSuspend")
    public static final class l extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f27232a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f27234c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(int i10, Continuation<? super l> continuation) {
            super(2, continuation);
            this.f27234c = i10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C7955f.this.new l(this.f27234c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((l) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            ShuffleModeProtobuf shuffleModeProtobuf;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f27232a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C21550e c21550e = C7955f.this.f27190f;
                if (c21550e != null) {
                    int i11 = this.f27234c;
                    if (i11 != 0) {
                        shuffleModeProtobuf = i11 != 1 ? ShuffleModeProtobuf.ShuffleModeProtobuf_Unknown : ShuffleModeProtobuf.ShuffleModeProtobuf_Songs;
                    } else {
                        shuffleModeProtobuf = ShuffleModeProtobuf.ShuffleModeProtobuf_Off;
                    }
                    this.f27232a = 1;
                    if (c21550e.m28246d(shuffleModeProtobuf, this) == enumC18475a) {
                        return enumC18475a;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Y9.f$m */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$skipToNextItem$1", m24904f = "WranglerPlayerController.kt", m24905l = {552}, m24906m = "invokeSuspend")
    public static final class m extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f27235a;

        public m(Continuation<? super m> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C7955f.this.new m(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((m) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f27235a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C21550e c21550e = C7955f.this.f27190f;
                if (c21550e != null) {
                    this.f27235a = 1;
                    if (c21550e.m28252j(this) == enumC18475a) {
                        return enumC18475a;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Y9.f$n */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$skipToPreviousItem$1", m24904f = "WranglerPlayerController.kt", m24905l = {545}, m24906m = "invokeSuspend")
    public static final class n extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f27237a;

        public n(Continuation<? super n> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C7955f.this.new n(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((n) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f27237a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C21550e c21550e = C7955f.this.f27190f;
                if (c21550e != null) {
                    this.f27237a = 1;
                    if (c21550e.m28256n(this) == enumC18475a) {
                        return enumC18475a;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Y9.f$o */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$skipToQueueItemWithId$1", m24904f = "WranglerPlayerController.kt", m24905l = {565}, m24906m = "invokeSuspend")
    public static final class o extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f27239a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f27240b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ PlayerQueueItem f27241c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C7955f f27242d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ long f27243e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(PlayerQueueItem playerQueueItem, C7955f c7955f, long j10, Continuation<? super o> continuation) {
            super(2, continuation);
            this.f27241c = playerQueueItem;
            this.f27242d = c7955f;
            this.f27243e = j10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            o oVar = new o(this.f27241c, this.f27242d, this.f27243e, continuation);
            oVar.f27240b = obj;
            return oVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((o) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            String identifier;
            C21550e c21550e;
            PlayerMediaItem item;
            String subscriptionStoreId;
            C21550e c21550e2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f27239a;
            C7955f c7955f = this.f27242d;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f27240b;
                PlayerQueueItem playerQueueItem = this.f27241c;
                if (playerQueueItem != null && (item = playerQueueItem.getItem()) != null && (subscriptionStoreId = item.getSubscriptionStoreId()) != null && (c21550e2 = c7955f.f27190f) != null) {
                    long j10 = Long.parseLong(subscriptionStoreId);
                    C21549d c21549d = c21550e2.f69918f;
                    int contentItemCount = c21549d.f69911c.getContentItemCount();
                    int i11 = 0;
                    while (true) {
                        if (i11 >= contentItemCount) {
                            identifier = null;
                            break;
                        }
                        ContentItemProtobuf contentItemProtobuf = c21549d.f69911c.getContentItemList().get(i11);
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
                if (identifier != null && (c21550e = c7955f.f27190f) != null) {
                    this.f27240b = interfaceC4052G;
                    this.f27239a = 1;
                    if (c21550e.m28261s(identifier, this) == enumC18475a) {
                        return enumC18475a;
                    }
                }
                return Unit.f64582a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            Unit unit = Unit.f64582a;
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Y9.f$p */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.player.mediaremote.WranglerPlayerController$stop$1", m24904f = "WranglerPlayerController.kt", m24905l = {531}, m24906m = "invokeSuspend")
    public static final class p extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f27244a;

        public p(Continuation<? super p> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C7955f.this.new p(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((p) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f27244a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C21550e c21550e = C7955f.this.f27190f;
                if (c21550e != null) {
                    this.f27244a = 1;
                    if (c21550e.m28262t(this) == enumC18475a) {
                        return enumC18475a;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    public C7955f(Handler eventHandler) {
        C19981l.m26525g(eventHandler, "eventHandler");
        this.f27185a = C7955f.class.getSimpleName();
        this.f27187c = new CopyOnWriteArraySet();
        b bVar = new b();
        this.f27191g = bVar;
        this.f27192h = new C8466b();
        HandlerThread handlerThread = new HandlerThread("WranglerPlayerController:Handler");
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f27186b = handler;
        MediaPlayerContext mediaPlayerContextCreatePlayerContext = MediaPlayerContextFactory.createPlayerContext();
        this.f27188d = mediaPlayerContextCreatePlayerContext;
        LocalPlaybackQueueManager localPlaybackQueueManager = new LocalPlaybackQueueManager(mediaPlayerContextCreatePlayerContext, handler, eventHandler, 0);
        this.f27189e = localPlaybackQueueManager;
        localPlaybackQueueManager.addListener(bVar);
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        this.f27190f = new C21550e(AppleMusicApplication.C10541a.m15193a(), this, new C7954e(0));
        this.f27196x = new C0308c0(this, 2);
    }

    /* JADX INFO: renamed from: a */
    public final void m10411a(InterfaceC21233l<? super MediaPlayerController.Listener, Unit> interfaceC21233l) {
        C3061x c3061x = new C3061x(this, 1, interfaceC21233l);
        Handler handler = this.f27186b;
        int i10 = C4539f.f15384a;
        C4537d c4537d = new C4537d(handler, "WranglerPlayerController", false);
        C6877d c6877dM6142a = C4054H.m6142a(c4537d);
        c4537d.mo6124c0(c6877dM6142a.f23215a, new RunnableC6589f(c3061x, 1));
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void addListener(MediaPlayerController.Listener listener) {
        C19981l.m26525g(listener, "listener");
        this.f27187c = C10060L.m14339v(this.f27187c, listener);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void addQueueItems(PlaybackQueueItemProvider queueProvider, int i10) {
        C19981l.m26525g(queueProvider, "queueProvider");
        this.f27189e.addItems(queueProvider, i10);
    }

    /* JADX INFO: renamed from: b */
    public final void m10412b(Exception exc) {
        exc.toString();
        m10411a(new C0310d0(exc, 1, this));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Serializable m10413c(String str, ArrayList arrayList, AbstractC18775c abstractC18775c) {
        C7961l c7961l;
        MediaEntity[] data;
        if (abstractC18775c instanceof C7961l) {
            c7961l = (C7961l) abstractC18775c;
            int i10 = c7961l.f27260c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c7961l.f27260c = i10 - Integer.MIN_VALUE;
            } else {
                c7961l = new C7961l(this, abstractC18775c);
            }
        } else {
            c7961l = new C7961l(this, abstractC18775c);
        }
        Object objMo30573H = c7961l.f27258a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c7961l.f27260c;
        C10086y c10086y = C10086y.f36820a;
        int i12 = 0;
        if (i11 == 0) {
            C8541r.m11034b(objMo30573H);
            arrayList.size();
            C24445Q c24445q = new C24445Q(false);
            C0767v.m1394e().m26792d().storeFrontLanguageOrDefault();
            c7961l.f27260c = 1;
            objMo30573H = c24445q.mo30573H(str, arrayList, c10086y, c7961l);
            if (objMo30573H == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objMo30573H);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objMo30573H;
        if (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) {
            return c10086y;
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
        int iM14317n = C10055G.m14317n(C10077p.m14397A(arrayList2, 10));
        if (iM14317n < 16) {
            iM14317n = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM14317n);
        for (MediaEntity mediaEntity2 : arrayList2) {
            String id2 = mediaEntity2.getId();
            C19981l.m26522d(id2);
            Attributes attributes2 = mediaEntity2.getAttributes();
            Artwork artwork = attributes2 != null ? attributes2.getArtwork() : null;
            C19981l.m26522d(artwork);
            Pair pair = new Pair(id2, artwork);
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final boolean canAddToQueueSection() {
        return this.f27189e.canAddItems(10);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final boolean canAppendToPlaybackQueue() {
        return this.f27189e.canAddItems(2);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final boolean canEditPlaybackQueue() {
        return this.f27189e.canEdit();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final boolean canPrependToPlaybackQueue() {
        return this.f27189e.canAddItems(4);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final boolean canSeek() {
        C21550e c21550e = this.f27190f;
        if (c21550e != null) {
            SupportedCommandsProtobuf supportedCommands = c21550e.f69917e.f77242f;
            C19981l.m26524f(supportedCommands, "supportedCommands");
            CommandProtobuf command = CommandProtobuf.CommandProtobuf_SeekToPlaybackPosition;
            C19981l.m26525g(command, "command");
            CommandInfoProtobuf commandInfoProtobufM2919e = C1715f.m2919e(supportedCommands, command);
            if (commandInfoProtobufM2919e != null) {
                return commandInfoProtobufM2919e.getEnabled();
            }
        }
        return false;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final boolean canSetContinuousPlaybackMode() {
        return this.f27189e.canSetContinuousPlaybackMode();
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
        return this.f27189e.canSetRepeatMode();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final boolean canSetShuffleMode() {
        return true;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final boolean canSkipToNextItem() {
        LocalPlaybackQueueManager localPlaybackQueueManager = this.f27189e;
        return localPlaybackQueueManager.nextItemIndexForIndex(localPlaybackQueueManager.getCurrentIndex()) != -1;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final boolean canSkipToPreviousItem() {
        C21550e c21550e = this.f27190f;
        if (c21550e != null) {
            SupportedCommandsProtobuf supportedCommands = c21550e.f69917e.f77242f;
            C19981l.m26524f(supportedCommands, "supportedCommands");
            CommandProtobuf command = CommandProtobuf.CommandProtobuf_PreviousTrack;
            C19981l.m26525g(command, "command");
            CommandInfoProtobuf commandInfoProtobufM2919e = C1715f.m2919e(supportedCommands, command);
            if (commandInfoProtobufM2919e != null) {
                return commandInfoProtobufM2919e.getEnabled();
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
        this.f27189e.clearQueueSection();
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
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m10414d(int i10, AbstractC18775c abstractC18775c) {
        C7962m c7962m;
        PlaybackQueueProtobuf playbackQueueProtobufBuild;
        C7955f c7955f;
        PlaybackQueueProtobuf playbackQueueProtobuf;
        C21550e c21550e;
        PlayerClientParticipantsUpdateMessageProtobuf queueAttributions;
        ?? arrayList;
        ?? linkedHashMap;
        Object objM10242b;
        PlayerClientParticipantsUpdateMessageProtobuf playerClientParticipantsUpdateMessageProtobuf;
        ?? r10;
        List<ContentItemProtobuf> contentItemList;
        List<RemoteArtworkProtobuf> remoteArtworksList;
        RemoteArtworkProtobuf remoteArtworkProtobuf;
        List<ContentItemProtobuf> contentItemList2;
        PlaybackQueueParticipantProtobuf playbackQueueParticipantProtobuf;
        UserIdentityProtobuf identity;
        List<PlaybackQueueParticipantProtobuf> participantsList;
        Object next;
        PlaybackQueueParticipantProtobuf playbackQueueParticipantProtobuf2;
        ?? r11;
        ?? r12;
        Map map;
        LinkedHashMap linkedHashMap2;
        ArrayList arrayList2;
        Iterator it;
        Object objM10413c;
        ?? r13;
        Map map2;
        ?? r14;
        ?? r15;
        Map map3;
        Map map4;
        PlayerClientParticipantsUpdateMessageProtobuf playerClientParticipantsUpdateMessageProtobuf2;
        LinkedHashMap linkedHashMap3;
        ArrayList arrayList3;
        Iterator it2;
        Object objM10413c2;
        Map map5;
        ?? r16;
        PlaybackQueueProtobuf playbackQueueProtobuf2;
        C7955f c7955f2;
        Map map6;
        Map map7;
        ?? r17;
        Map map8;
        ContentItemProtobuf contentItemProtobuf;
        boolean isAlwaysLive;
        ContentItemProtobuf contentItemProtobuf2;
        ContentItemMetadataProtobuf metadata;
        ContentItemMetadataProtobuf metadata2;
        List<PlaybackQueueParticipantProtobuf> participantsList2;
        int iM14317n;
        PlaybackQueueParticipantProtobuf playbackQueueParticipantProtobuf3;
        ?? r18;
        C7955f c7955f3 = this;
        if (abstractC18775c instanceof C7962m) {
            c7962m = (C7962m) abstractC18775c;
            int i11 = c7962m.f27269j;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7962m.f27269j = i11 - Integer.MIN_VALUE;
            } else {
                c7962m = new C7962m(c7955f3, abstractC18775c);
            }
        } else {
            c7962m = new C7962m(c7955f3, abstractC18775c);
        }
        Object objM28247e = c7962m.f27267g;
        Object obj = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c7962m.f27269j;
        Map linkedHashMap4 = C10086y.f36820a;
        if (i12 != 0) {
            if (i12 == 1) {
                c7955f3 = c7962m.f27261a;
                C8541r.m11034b(objM28247e);
            } else {
                if (i12 == 2) {
                    Map map9 = c7962m.f27265e;
                    List list = c7962m.f27264d;
                    playerClientParticipantsUpdateMessageProtobuf = c7962m.f27263c;
                    playbackQueueProtobuf = c7962m.f27262b;
                    c7955f = c7962m.f27261a;
                    C8541r.m11034b(objM28247e);
                    r10 = map9;
                    arrayList = list;
                    map2 = (Map) objM28247e;
                    if (map2 == null) {
                        linkedHashMap = r10;
                        queueAttributions = playerClientParticipantsUpdateMessageProtobuf;
                        ?? r19 = arrayList;
                        r11 = linkedHashMap;
                        r12 = r19;
                        playerClientParticipantsUpdateMessageProtobuf = queueAttributions;
                        map = linkedHashMap4;
                    } else {
                        ?? r110 = arrayList;
                        r11 = r10;
                        map = map2;
                        r12 = r110;
                    }
                    if (r11 == 0) {
                        r14 = r12;
                        map3 = map;
                        map4 = linkedHashMap4;
                        r15 = r11;
                        playerClientParticipantsUpdateMessageProtobuf2 = playerClientParticipantsUpdateMessageProtobuf;
                        r18 = r14;
                        if (r15 != 0) {
                            linkedHashMap3 = new LinkedHashMap();
                            for (Map.Entry entry : r15.entrySet()) {
                                if (((Number) entry.getKey()).intValue() != Item.MediaType.SONG.ordinal()) {
                                    linkedHashMap3.put(entry.getKey(), entry.getValue());
                                }
                            }
                            arrayList3 = new ArrayList();
                            it2 = linkedHashMap3.entrySet().iterator();
                            while (it2.hasNext()) {
                                C10080s.m14400D((Iterable) ((Map.Entry) it2.next()).getValue(), arrayList3);
                            }
                            c7962m.f27261a = c7955f;
                            c7962m.f27262b = playbackQueueProtobuf;
                            c7962m.f27263c = playerClientParticipantsUpdateMessageProtobuf2;
                            c7962m.f27264d = (List) r14;
                            c7962m.f27265e = map3;
                            c7962m.f27266f = map4;
                            c7962m.f27269j = 4;
                            objM10413c2 = c7955f.m10413c(BaseProfileEpoxyController.MUSIC_VIDEOS, arrayList3, c7962m);
                            if (objM10413c2 != obj) {
                                map5 = map3;
                                objM28247e = objM10413c2;
                                r16 = r14;
                                playbackQueueProtobuf2 = playbackQueueProtobuf;
                                c7955f2 = c7955f;
                            }
                        } else {
                            map7 = map3;
                            map8 = linkedHashMap4;
                            r17 = r18;
                            playbackQueueProtobuf2 = playbackQueueProtobuf;
                            c7955f2 = c7955f;
                        }
                        LinkedHashMap linkedHashMapM14327v = C10056H.m14327v(map4, map8);
                        if (playerClientParticipantsUpdateMessageProtobuf2 != null) {
                            ArrayList<PlaybackQueueParticipantProtobuf> arrayList4 = new ArrayList();
                            while (r0.hasNext()) {
                                playbackQueueParticipantProtobuf3 = (PlaybackQueueParticipantProtobuf) obj;
                                if (playbackQueueParticipantProtobuf3.getIdentifier() == null) {
                                }
                            }
                            iM14317n = C10055G.m14317n(C10077p.m14397A(arrayList4, 10));
                            if (iM14317n < 16) {
                                iM14317n = 16;
                            }
                            linkedHashMap4 = new LinkedHashMap(iM14317n);
                            for (PlaybackQueueParticipantProtobuf playbackQueueParticipantProtobuf4 : arrayList4) {
                                Pair pair = new Pair(playbackQueueParticipantProtobuf4.getIdentifier(), playbackQueueParticipantProtobuf4.getIdentity().getIdentifier());
                                linkedHashMap4.put(pair.getFirst(), pair.getSecond());
                            }
                        }
                        Map map10 = linkedHashMap4;
                        List<ContentItemProtobuf> contentItemList3 = playbackQueueProtobuf2.getContentItemList();
                        C19981l.m26524f(contentItemList3, "getContentItemList(...)");
                        contentItemProtobuf = (ContentItemProtobuf) C10083v.m14448d0(contentItemList3);
                        if (contentItemProtobuf != null) {
                            isAlwaysLive = false;
                        } else {
                            isAlwaysLive = false;
                        }
                        boolean z10 = isAlwaysLive;
                        List<ContentItemProtobuf> contentItemList4 = playbackQueueProtobuf2.getContentItemList();
                        C19981l.m26524f(contentItemList4, "getContentItemList(...)");
                        contentItemProtobuf2 = (ContentItemProtobuf) C10083v.m14448d0(contentItemList4);
                        if (contentItemProtobuf2 != null) {
                            metadata.getTitle();
                        }
                        String str = c7955f2.f27185a;
                        map7.size();
                        if (r17 != 0) {
                            new Integer(r17.size());
                        }
                        playbackQueueProtobuf2.getContentItemCount();
                        map7.toString();
                        linkedHashMapM14327v.toString();
                        map10.toString();
                        return new a(playbackQueueProtobuf2, map7, linkedHashMapM14327v, map10, z10);
                    }
                    linkedHashMap2 = new LinkedHashMap();
                    for (Map.Entry entry2 : r11.entrySet()) {
                        if (((Number) entry2.getKey()).intValue() == Item.MediaType.SONG.ordinal()) {
                            linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                        }
                    }
                    arrayList2 = new ArrayList();
                    it = linkedHashMap2.entrySet().iterator();
                    while (it.hasNext()) {
                        C10080s.m14400D((Iterable) ((Map.Entry) it.next()).getValue(), arrayList2);
                    }
                    c7962m.f27261a = c7955f;
                    c7962m.f27262b = playbackQueueProtobuf;
                    c7962m.f27263c = playerClientParticipantsUpdateMessageProtobuf;
                    c7962m.f27264d = (List) r12;
                    c7962m.f27265e = (Map) r11;
                    c7962m.f27266f = map;
                    c7962m.f27269j = 3;
                    objM10413c = c7955f.m10413c("songs", arrayList2, c7962m);
                    if (objM10413c != obj) {
                        r13 = r12;
                        objM28247e = objM10413c;
                        r11 = r11;
                        map6 = (Map) objM28247e;
                        if (map6 == null) {
                            r12 = r13;
                            r14 = r12;
                            map3 = map;
                            map4 = linkedHashMap4;
                            r15 = r11;
                        } else {
                            map3 = map;
                            map4 = map6;
                            r15 = r11;
                            r14 = r13;
                        }
                        playerClientParticipantsUpdateMessageProtobuf2 = playerClientParticipantsUpdateMessageProtobuf;
                        r18 = r14;
                        if (r15 != 0) {
                            linkedHashMap3 = new LinkedHashMap();
                            while (r4.hasNext()) {
                                if (((Number) entry.getKey()).intValue() != Item.MediaType.SONG.ordinal()) {
                                    linkedHashMap3.put(entry.getKey(), entry.getValue());
                                }
                            }
                            arrayList3 = new ArrayList();
                            it2 = linkedHashMap3.entrySet().iterator();
                            while (it2.hasNext()) {
                                C10080s.m14400D((Iterable) ((Map.Entry) it2.next()).getValue(), arrayList3);
                            }
                            c7962m.f27261a = c7955f;
                            c7962m.f27262b = playbackQueueProtobuf;
                            c7962m.f27263c = playerClientParticipantsUpdateMessageProtobuf2;
                            c7962m.f27264d = (List) r14;
                            c7962m.f27265e = map3;
                            c7962m.f27266f = map4;
                            c7962m.f27269j = 4;
                            objM10413c2 = c7955f.m10413c(BaseProfileEpoxyController.MUSIC_VIDEOS, arrayList3, c7962m);
                            if (objM10413c2 != obj) {
                                map5 = map3;
                                objM28247e = objM10413c2;
                                r16 = r14;
                                playbackQueueProtobuf2 = playbackQueueProtobuf;
                                c7955f2 = c7955f;
                            }
                        } else {
                            map7 = map3;
                            map8 = linkedHashMap4;
                            r17 = r18;
                            playbackQueueProtobuf2 = playbackQueueProtobuf;
                            c7955f2 = c7955f;
                        }
                        LinkedHashMap linkedHashMapM14327v2 = C10056H.m14327v(map4, map8);
                        if (playerClientParticipantsUpdateMessageProtobuf2 != null) {
                            ArrayList<PlaybackQueueParticipantProtobuf> arrayList5 = new ArrayList();
                            while (r0.hasNext()) {
                                playbackQueueParticipantProtobuf3 = (PlaybackQueueParticipantProtobuf) obj;
                                if (playbackQueueParticipantProtobuf3.getIdentifier() == null) {
                                }
                            }
                            iM14317n = C10055G.m14317n(C10077p.m14397A(arrayList5, 10));
                            if (iM14317n < 16) {
                                iM14317n = 16;
                            }
                            linkedHashMap4 = new LinkedHashMap(iM14317n);
                            while (r0.hasNext()) {
                                Pair pair2 = new Pair(playbackQueueParticipantProtobuf4.getIdentifier(), playbackQueueParticipantProtobuf4.getIdentity().getIdentifier());
                                linkedHashMap4.put(pair2.getFirst(), pair2.getSecond());
                            }
                        }
                        Map map11 = linkedHashMap4;
                        List<ContentItemProtobuf> contentItemList5 = playbackQueueProtobuf2.getContentItemList();
                        C19981l.m26524f(contentItemList5, "getContentItemList(...)");
                        contentItemProtobuf = (ContentItemProtobuf) C10083v.m14448d0(contentItemList5);
                        if (contentItemProtobuf != null) {
                            isAlwaysLive = false;
                        } else {
                            isAlwaysLive = false;
                        }
                        boolean z11 = isAlwaysLive;
                        List<ContentItemProtobuf> contentItemList6 = playbackQueueProtobuf2.getContentItemList();
                        C19981l.m26524f(contentItemList6, "getContentItemList(...)");
                        contentItemProtobuf2 = (ContentItemProtobuf) C10083v.m14448d0(contentItemList6);
                        if (contentItemProtobuf2 != null) {
                            metadata.getTitle();
                        }
                        String str2 = c7955f2.f27185a;
                        map7.size();
                        if (r17 != 0) {
                            new Integer(r17.size());
                        }
                        playbackQueueProtobuf2.getContentItemCount();
                        map7.toString();
                        linkedHashMapM14327v2.toString();
                        map11.toString();
                        return new a(playbackQueueProtobuf2, map7, linkedHashMapM14327v2, map11, z11);
                    }
                    return obj;
                }
                if (i12 == 3) {
                    map = c7962m.f27266f;
                    Map map12 = c7962m.f27265e;
                    List list2 = c7962m.f27264d;
                    playerClientParticipantsUpdateMessageProtobuf = c7962m.f27263c;
                    playbackQueueProtobuf = c7962m.f27262b;
                    c7955f = c7962m.f27261a;
                    C8541r.m11034b(objM28247e);
                    r11 = map12;
                    r13 = list2;
                    map6 = (Map) objM28247e;
                    if (map6 == null) {
                        r12 = r13;
                        r14 = r12;
                        map3 = map;
                        map4 = linkedHashMap4;
                        r15 = r11;
                    } else {
                        map3 = map;
                        map4 = map6;
                        r15 = r11;
                        r14 = r13;
                    }
                    playerClientParticipantsUpdateMessageProtobuf2 = playerClientParticipantsUpdateMessageProtobuf;
                    r18 = r14;
                    if (r15 != 0) {
                        linkedHashMap3 = new LinkedHashMap();
                        while (r4.hasNext()) {
                            if (((Number) entry.getKey()).intValue() != Item.MediaType.SONG.ordinal()) {
                                linkedHashMap3.put(entry.getKey(), entry.getValue());
                            }
                        }
                        arrayList3 = new ArrayList();
                        it2 = linkedHashMap3.entrySet().iterator();
                        while (it2.hasNext()) {
                            C10080s.m14400D((Iterable) ((Map.Entry) it2.next()).getValue(), arrayList3);
                        }
                        c7962m.f27261a = c7955f;
                        c7962m.f27262b = playbackQueueProtobuf;
                        c7962m.f27263c = playerClientParticipantsUpdateMessageProtobuf2;
                        c7962m.f27264d = (List) r14;
                        c7962m.f27265e = map3;
                        c7962m.f27266f = map4;
                        c7962m.f27269j = 4;
                        objM10413c2 = c7955f.m10413c(BaseProfileEpoxyController.MUSIC_VIDEOS, arrayList3, c7962m);
                        if (objM10413c2 != obj) {
                            map5 = map3;
                            objM28247e = objM10413c2;
                            r16 = r14;
                            playbackQueueProtobuf2 = playbackQueueProtobuf;
                            c7955f2 = c7955f;
                        }
                        return obj;
                    }
                    map7 = map3;
                    map8 = linkedHashMap4;
                    r17 = r18;
                    playbackQueueProtobuf2 = playbackQueueProtobuf;
                    c7955f2 = c7955f;
                    LinkedHashMap linkedHashMapM14327v3 = C10056H.m14327v(map4, map8);
                    if (playerClientParticipantsUpdateMessageProtobuf2 != null && (participantsList2 = playerClientParticipantsUpdateMessageProtobuf2.getParticipantsList()) != null) {
                        ArrayList<PlaybackQueueParticipantProtobuf> arrayList6 = new ArrayList();
                        for (Object obj2 : participantsList2) {
                            playbackQueueParticipantProtobuf3 = (PlaybackQueueParticipantProtobuf) obj2;
                            if (playbackQueueParticipantProtobuf3.getIdentifier() == null && playbackQueueParticipantProtobuf3.getIdentity().getIdentifier() != null) {
                                arrayList6.add(obj2);
                            }
                        }
                        iM14317n = C10055G.m14317n(C10077p.m14397A(arrayList6, 10));
                        if (iM14317n < 16) {
                            iM14317n = 16;
                        }
                        linkedHashMap4 = new LinkedHashMap(iM14317n);
                        while (r0.hasNext()) {
                            Pair pair3 = new Pair(playbackQueueParticipantProtobuf4.getIdentifier(), playbackQueueParticipantProtobuf4.getIdentity().getIdentifier());
                            linkedHashMap4.put(pair3.getFirst(), pair3.getSecond());
                        }
                    }
                    Map map13 = linkedHashMap4;
                    List<ContentItemProtobuf> contentItemList7 = playbackQueueProtobuf2.getContentItemList();
                    C19981l.m26524f(contentItemList7, "getContentItemList(...)");
                    contentItemProtobuf = (ContentItemProtobuf) C10083v.m14448d0(contentItemList7);
                    if (contentItemProtobuf != null || (metadata2 = contentItemProtobuf.getMetadata()) == null) {
                        isAlwaysLive = false;
                    } else {
                        isAlwaysLive = metadata2.getIsAlwaysLive();
                    }
                    boolean z12 = isAlwaysLive;
                    List<ContentItemProtobuf> contentItemList8 = playbackQueueProtobuf2.getContentItemList();
                    C19981l.m26524f(contentItemList8, "getContentItemList(...)");
                    contentItemProtobuf2 = (ContentItemProtobuf) C10083v.m14448d0(contentItemList8);
                    if (contentItemProtobuf2 != null && (metadata = contentItemProtobuf2.getMetadata()) != null) {
                        metadata.getTitle();
                    }
                    String str3 = c7955f2.f27185a;
                    map7.size();
                    if (r17 != 0) {
                        new Integer(r17.size());
                    }
                    playbackQueueProtobuf2.getContentItemCount();
                    map7.toString();
                    linkedHashMapM14327v3.toString();
                    map13.toString();
                    return new a(playbackQueueProtobuf2, map7, linkedHashMapM14327v3, map13, z12);
                }
                if (i12 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                map4 = c7962m.f27266f;
                map5 = c7962m.f27265e;
                List list3 = c7962m.f27264d;
                playerClientParticipantsUpdateMessageProtobuf2 = c7962m.f27263c;
                playbackQueueProtobuf2 = c7962m.f27262b;
                c7955f2 = c7962m.f27261a;
                C8541r.m11034b(objM28247e);
                r16 = list3;
            }
            map8 = (Map) objM28247e;
            if (map8 == null) {
                c7955f = c7955f2;
                map3 = map5;
                playbackQueueProtobuf = playbackQueueProtobuf2;
                r18 = r16;
                map7 = map3;
                map8 = linkedHashMap4;
                r17 = r18;
                playbackQueueProtobuf2 = playbackQueueProtobuf;
                c7955f2 = c7955f;
            } else {
                map7 = map5;
                r17 = r16;
            }
            LinkedHashMap linkedHashMapM14327v4 = C10056H.m14327v(map4, map8);
            if (playerClientParticipantsUpdateMessageProtobuf2 != null) {
                ArrayList<PlaybackQueueParticipantProtobuf> arrayList7 = new ArrayList();
                while (r0.hasNext()) {
                    playbackQueueParticipantProtobuf3 = (PlaybackQueueParticipantProtobuf) obj2;
                    if (playbackQueueParticipantProtobuf3.getIdentifier() == null) {
                    }
                }
                iM14317n = C10055G.m14317n(C10077p.m14397A(arrayList7, 10));
                if (iM14317n < 16) {
                    iM14317n = 16;
                }
                linkedHashMap4 = new LinkedHashMap(iM14317n);
                while (r0.hasNext()) {
                    Pair pair4 = new Pair(playbackQueueParticipantProtobuf4.getIdentifier(), playbackQueueParticipantProtobuf4.getIdentity().getIdentifier());
                    linkedHashMap4.put(pair4.getFirst(), pair4.getSecond());
                }
            }
            Map map14 = linkedHashMap4;
            List<ContentItemProtobuf> contentItemList9 = playbackQueueProtobuf2.getContentItemList();
            C19981l.m26524f(contentItemList9, "getContentItemList(...)");
            contentItemProtobuf = (ContentItemProtobuf) C10083v.m14448d0(contentItemList9);
            if (contentItemProtobuf != null) {
                isAlwaysLive = false;
            } else {
                isAlwaysLive = false;
            }
            boolean z13 = isAlwaysLive;
            List<ContentItemProtobuf> contentItemList10 = playbackQueueProtobuf2.getContentItemList();
            C19981l.m26524f(contentItemList10, "getContentItemList(...)");
            contentItemProtobuf2 = (ContentItemProtobuf) C10083v.m14448d0(contentItemList10);
            if (contentItemProtobuf2 != null) {
                metadata.getTitle();
            }
            String str4 = c7955f2.f27185a;
            map7.size();
            if (r17 != 0) {
                new Integer(r17.size());
            }
            playbackQueueProtobuf2.getContentItemCount();
            map7.toString();
            linkedHashMapM14327v4.toString();
            map14.toString();
            return new a(playbackQueueProtobuf2, map7, linkedHashMapM14327v4, map14, z13);
        }
        C8541r.m11034b(objM28247e);
        C21550e c21550e2 = c7955f3.f27190f;
        if (c21550e2 != null) {
            c7962m.f27261a = c7955f3;
            c7962m.f27269j = 1;
            objM28247e = c21550e2.m28247e(i10, c7962m);
        } else {
            playbackQueueProtobufBuild = PlaybackQueueProtobuf.newBuilder().build();
            c7955f = c7955f3;
            playbackQueueProtobuf = playbackQueueProtobufBuild;
            c21550e = c7955f.f27190f;
            if (c21550e != null) {
                queueAttributions = c21550e.f69917e.f77248l;
                C19981l.m26524f(queueAttributions, "queueAttributions");
            } else {
                queueAttributions = null;
            }
            if (playbackQueueProtobuf != null || (contentItemList2 = playbackQueueProtobuf.getContentItemList()) == null) {
                arrayList = 0;
            } else {
                ArrayList arrayList8 = new ArrayList();
                for (Object obj3 : contentItemList2) {
                    if (((ContentItemProtobuf) obj3).hasAssociatedParticipantIdentifier()) {
                        arrayList8.add(obj3);
                    }
                }
                HashSet hashSet = new HashSet();
                ArrayList<ContentItemProtobuf> arrayList9 = new ArrayList();
                for (Object obj4 : arrayList8) {
                    if (hashSet.add(((ContentItemProtobuf) obj4).getAssociatedParticipantIdentifier())) {
                        arrayList9.add(obj4);
                    }
                }
                arrayList = new ArrayList();
                for (ContentItemProtobuf contentItemProtobuf3 : arrayList9) {
                    if (queueAttributions == null || (participantsList = queueAttributions.getParticipantsList()) == null) {
                        playbackQueueParticipantProtobuf = null;
                    } else {
                        Iterator it3 = participantsList.iterator();
                        do {
                            if (!it3.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it3.next();
                            playbackQueueParticipantProtobuf2 = (PlaybackQueueParticipantProtobuf) next;
                            if (C19981l.m26521c(playbackQueueParticipantProtobuf2.getIdentity().getIdentifier(), contentItemProtobuf3.getAssociatedParticipantIdentifier())) {
                                break;
                            }
                        } while (!C19981l.m26521c(playbackQueueParticipantProtobuf2.getIdentifier(), contentItemProtobuf3.getAssociatedParticipantIdentifier()));
                        playbackQueueParticipantProtobuf = (PlaybackQueueParticipantProtobuf) next;
                    }
                    String identifier = (playbackQueueParticipantProtobuf == null || (identity = playbackQueueParticipantProtobuf.getIdentity()) == null) ? null : identity.getIdentifier();
                    if (identifier == null) {
                        identifier = contentItemProtobuf3.getAssociatedParticipantIdentifier();
                    }
                    if (identifier != null) {
                        arrayList.add(identifier);
                    }
                }
            }
            if (playbackQueueProtobuf != null || (contentItemList = playbackQueueProtobuf.getContentItemList()) == null) {
                linkedHashMap = 0;
            } else {
                ArrayList arrayList10 = new ArrayList();
                for (Object obj5 : contentItemList) {
                    ContentItemProtobuf contentItemProtobuf4 = (ContentItemProtobuf) obj5;
                    if (((contentItemProtobuf4 == null || (remoteArtworksList = contentItemProtobuf4.getRemoteArtworksList()) == null || (remoteArtworkProtobuf = (RemoteArtworkProtobuf) C10083v.m14448d0(remoteArtworksList)) == null) ? null : remoteArtworkProtobuf.getArtworkURLTemplateData()) == null) {
                        arrayList10.add(obj5);
                    }
                }
                HashSet hashSet2 = new HashSet();
                ArrayList<ContentItemProtobuf> arrayList11 = new ArrayList();
                for (Object obj6 : arrayList10) {
                    if (hashSet2.add(new Long(((ContentItemProtobuf) obj6).getMetadata().getITunesStoreIdentifier()))) {
                        arrayList11.add(obj6);
                    }
                }
                linkedHashMap = new LinkedHashMap();
                for (ContentItemProtobuf contentItemProtobuf5 : arrayList11) {
                    Integer num = new Integer(contentItemProtobuf5.getMetadata().getMediaType());
                    Object arrayList12 = linkedHashMap.get(num);
                    if (arrayList12 == null) {
                        arrayList12 = new ArrayList();
                        linkedHashMap.put(num, arrayList12);
                    }
                    ((List) arrayList12).add(String.valueOf(contentItemProtobuf5.getMetadata().getITunesStoreIdentifier()));
                }
            }
            if (arrayList != 0) {
                ?? r20 = C7759h.f26473a;
                c7962m.f27261a = c7955f;
                c7962m.f27262b = playbackQueueProtobuf;
                c7962m.f27263c = queueAttributions;
                c7962m.f27264d = arrayList;
                c7962m.f27265e = linkedHashMap;
                c7962m.f27269j = 2;
                objM10242b = r20.m10242b(arrayList, c7962m);
                if (objM10242b != obj) {
                    playerClientParticipantsUpdateMessageProtobuf = queueAttributions;
                    r10 = linkedHashMap;
                    objM28247e = objM10242b;
                    arrayList = arrayList;
                    map2 = (Map) objM28247e;
                    if (map2 == null) {
                        linkedHashMap = r10;
                        queueAttributions = playerClientParticipantsUpdateMessageProtobuf;
                        ?? r111 = arrayList;
                        r11 = linkedHashMap;
                        r12 = r111;
                        playerClientParticipantsUpdateMessageProtobuf = queueAttributions;
                        map = linkedHashMap4;
                    } else {
                        ?? r112 = arrayList;
                        r11 = r10;
                        map = map2;
                        r12 = r112;
                    }
                    if (r11 == 0) {
                        r14 = r12;
                        map3 = map;
                        map4 = linkedHashMap4;
                        r15 = r11;
                        playerClientParticipantsUpdateMessageProtobuf2 = playerClientParticipantsUpdateMessageProtobuf;
                        r18 = r14;
                        if (r15 != 0) {
                            linkedHashMap3 = new LinkedHashMap();
                            while (r4.hasNext()) {
                                if (((Number) entry.getKey()).intValue() != Item.MediaType.SONG.ordinal()) {
                                    linkedHashMap3.put(entry.getKey(), entry.getValue());
                                }
                            }
                            arrayList3 = new ArrayList();
                            it2 = linkedHashMap3.entrySet().iterator();
                            while (it2.hasNext()) {
                                C10080s.m14400D((Iterable) ((Map.Entry) it2.next()).getValue(), arrayList3);
                            }
                            c7962m.f27261a = c7955f;
                            c7962m.f27262b = playbackQueueProtobuf;
                            c7962m.f27263c = playerClientParticipantsUpdateMessageProtobuf2;
                            c7962m.f27264d = (List) r14;
                            c7962m.f27265e = map3;
                            c7962m.f27266f = map4;
                            c7962m.f27269j = 4;
                            objM10413c2 = c7955f.m10413c(BaseProfileEpoxyController.MUSIC_VIDEOS, arrayList3, c7962m);
                            if (objM10413c2 != obj) {
                                map5 = map3;
                                objM28247e = objM10413c2;
                                r16 = r14;
                                playbackQueueProtobuf2 = playbackQueueProtobuf;
                                c7955f2 = c7955f;
                                map8 = (Map) objM28247e;
                                if (map8 == null) {
                                    c7955f = c7955f2;
                                    map3 = map5;
                                    playbackQueueProtobuf = playbackQueueProtobuf2;
                                    r18 = r16;
                                    map7 = map3;
                                    map8 = linkedHashMap4;
                                    r17 = r18;
                                    playbackQueueProtobuf2 = playbackQueueProtobuf;
                                    c7955f2 = c7955f;
                                } else {
                                    map7 = map5;
                                    r17 = r16;
                                }
                            }
                        } else {
                            map7 = map3;
                            map8 = linkedHashMap4;
                            r17 = r18;
                            playbackQueueProtobuf2 = playbackQueueProtobuf;
                            c7955f2 = c7955f;
                        }
                        LinkedHashMap linkedHashMapM14327v5 = C10056H.m14327v(map4, map8);
                        if (playerClientParticipantsUpdateMessageProtobuf2 != null) {
                            ArrayList<PlaybackQueueParticipantProtobuf> arrayList13 = new ArrayList();
                            while (r0.hasNext()) {
                                playbackQueueParticipantProtobuf3 = (PlaybackQueueParticipantProtobuf) obj2;
                                if (playbackQueueParticipantProtobuf3.getIdentifier() == null) {
                                }
                            }
                            iM14317n = C10055G.m14317n(C10077p.m14397A(arrayList13, 10));
                            if (iM14317n < 16) {
                                iM14317n = 16;
                            }
                            linkedHashMap4 = new LinkedHashMap(iM14317n);
                            while (r0.hasNext()) {
                                Pair pair5 = new Pair(playbackQueueParticipantProtobuf4.getIdentifier(), playbackQueueParticipantProtobuf4.getIdentity().getIdentifier());
                                linkedHashMap4.put(pair5.getFirst(), pair5.getSecond());
                            }
                        }
                        Map map15 = linkedHashMap4;
                        List<ContentItemProtobuf> contentItemList11 = playbackQueueProtobuf2.getContentItemList();
                        C19981l.m26524f(contentItemList11, "getContentItemList(...)");
                        contentItemProtobuf = (ContentItemProtobuf) C10083v.m14448d0(contentItemList11);
                        if (contentItemProtobuf != null) {
                            isAlwaysLive = false;
                        } else {
                            isAlwaysLive = false;
                        }
                        boolean z14 = isAlwaysLive;
                        List<ContentItemProtobuf> contentItemList12 = playbackQueueProtobuf2.getContentItemList();
                        C19981l.m26524f(contentItemList12, "getContentItemList(...)");
                        contentItemProtobuf2 = (ContentItemProtobuf) C10083v.m14448d0(contentItemList12);
                        if (contentItemProtobuf2 != null) {
                            metadata.getTitle();
                        }
                        String str5 = c7955f2.f27185a;
                        map7.size();
                        if (r17 != 0) {
                            new Integer(r17.size());
                        }
                        playbackQueueProtobuf2.getContentItemCount();
                        map7.toString();
                        linkedHashMapM14327v5.toString();
                        map15.toString();
                        return new a(playbackQueueProtobuf2, map7, linkedHashMapM14327v5, map15, z14);
                    }
                    linkedHashMap2 = new LinkedHashMap();
                    while (r11.hasNext()) {
                        if (((Number) entry2.getKey()).intValue() == Item.MediaType.SONG.ordinal()) {
                            linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                        }
                    }
                    arrayList2 = new ArrayList();
                    it = linkedHashMap2.entrySet().iterator();
                    while (it.hasNext()) {
                        C10080s.m14400D((Iterable) ((Map.Entry) it.next()).getValue(), arrayList2);
                    }
                    c7962m.f27261a = c7955f;
                    c7962m.f27262b = playbackQueueProtobuf;
                    c7962m.f27263c = playerClientParticipantsUpdateMessageProtobuf;
                    c7962m.f27264d = (List) r12;
                    c7962m.f27265e = (Map) r11;
                    c7962m.f27266f = map;
                    c7962m.f27269j = 3;
                    objM10413c = c7955f.m10413c("songs", arrayList2, c7962m);
                    if (objM10413c != obj) {
                        r13 = r12;
                        objM28247e = objM10413c;
                        r11 = r11;
                        map6 = (Map) objM28247e;
                        if (map6 == null) {
                            r12 = r13;
                            r14 = r12;
                            map3 = map;
                            map4 = linkedHashMap4;
                            r15 = r11;
                        } else {
                            map3 = map;
                            map4 = map6;
                            r15 = r11;
                            r14 = r13;
                        }
                        playerClientParticipantsUpdateMessageProtobuf2 = playerClientParticipantsUpdateMessageProtobuf;
                        r18 = r14;
                        if (r15 != 0) {
                            linkedHashMap3 = new LinkedHashMap();
                            while (r4.hasNext()) {
                                if (((Number) entry.getKey()).intValue() != Item.MediaType.SONG.ordinal()) {
                                    linkedHashMap3.put(entry.getKey(), entry.getValue());
                                }
                            }
                            arrayList3 = new ArrayList();
                            it2 = linkedHashMap3.entrySet().iterator();
                            while (it2.hasNext()) {
                                C10080s.m14400D((Iterable) ((Map.Entry) it2.next()).getValue(), arrayList3);
                            }
                            c7962m.f27261a = c7955f;
                            c7962m.f27262b = playbackQueueProtobuf;
                            c7962m.f27263c = playerClientParticipantsUpdateMessageProtobuf2;
                            c7962m.f27264d = (List) r14;
                            c7962m.f27265e = map3;
                            c7962m.f27266f = map4;
                            c7962m.f27269j = 4;
                            objM10413c2 = c7955f.m10413c(BaseProfileEpoxyController.MUSIC_VIDEOS, arrayList3, c7962m);
                            if (objM10413c2 != obj) {
                                map5 = map3;
                                objM28247e = objM10413c2;
                                r16 = r14;
                                playbackQueueProtobuf2 = playbackQueueProtobuf;
                                c7955f2 = c7955f;
                                map8 = (Map) objM28247e;
                                if (map8 == null) {
                                    c7955f = c7955f2;
                                    map3 = map5;
                                    playbackQueueProtobuf = playbackQueueProtobuf2;
                                    r18 = r16;
                                    map7 = map3;
                                    map8 = linkedHashMap4;
                                    r17 = r18;
                                    playbackQueueProtobuf2 = playbackQueueProtobuf;
                                    c7955f2 = c7955f;
                                } else {
                                    map7 = map5;
                                    r17 = r16;
                                }
                            }
                        } else {
                            map7 = map3;
                            map8 = linkedHashMap4;
                            r17 = r18;
                            playbackQueueProtobuf2 = playbackQueueProtobuf;
                            c7955f2 = c7955f;
                        }
                        LinkedHashMap linkedHashMapM14327v6 = C10056H.m14327v(map4, map8);
                        if (playerClientParticipantsUpdateMessageProtobuf2 != null) {
                            ArrayList<PlaybackQueueParticipantProtobuf> arrayList14 = new ArrayList();
                            while (r0.hasNext()) {
                                playbackQueueParticipantProtobuf3 = (PlaybackQueueParticipantProtobuf) obj2;
                                if (playbackQueueParticipantProtobuf3.getIdentifier() == null) {
                                }
                            }
                            iM14317n = C10055G.m14317n(C10077p.m14397A(arrayList14, 10));
                            if (iM14317n < 16) {
                                iM14317n = 16;
                            }
                            linkedHashMap4 = new LinkedHashMap(iM14317n);
                            while (r0.hasNext()) {
                                Pair pair6 = new Pair(playbackQueueParticipantProtobuf4.getIdentifier(), playbackQueueParticipantProtobuf4.getIdentity().getIdentifier());
                                linkedHashMap4.put(pair6.getFirst(), pair6.getSecond());
                            }
                        }
                        Map map16 = linkedHashMap4;
                        List<ContentItemProtobuf> contentItemList13 = playbackQueueProtobuf2.getContentItemList();
                        C19981l.m26524f(contentItemList13, "getContentItemList(...)");
                        contentItemProtobuf = (ContentItemProtobuf) C10083v.m14448d0(contentItemList13);
                        if (contentItemProtobuf != null) {
                            isAlwaysLive = false;
                        } else {
                            isAlwaysLive = false;
                        }
                        boolean z15 = isAlwaysLive;
                        List<ContentItemProtobuf> contentItemList14 = playbackQueueProtobuf2.getContentItemList();
                        C19981l.m26524f(contentItemList14, "getContentItemList(...)");
                        contentItemProtobuf2 = (ContentItemProtobuf) C10083v.m14448d0(contentItemList14);
                        if (contentItemProtobuf2 != null) {
                            metadata.getTitle();
                        }
                        String str6 = c7955f2.f27185a;
                        map7.size();
                        if (r17 != 0) {
                            new Integer(r17.size());
                        }
                        playbackQueueProtobuf2.getContentItemCount();
                        map7.toString();
                        linkedHashMapM14327v6.toString();
                        map16.toString();
                        return new a(playbackQueueProtobuf2, map7, linkedHashMapM14327v6, map16, z15);
                    }
                }
            } else {
                ?? r113 = arrayList;
                r11 = linkedHashMap;
                r12 = r113;
                playerClientParticipantsUpdateMessageProtobuf = queueAttributions;
                map = linkedHashMap4;
                if (r11 == 0) {
                    r14 = r12;
                    map3 = map;
                    map4 = linkedHashMap4;
                    r15 = r11;
                    playerClientParticipantsUpdateMessageProtobuf2 = playerClientParticipantsUpdateMessageProtobuf;
                    r18 = r14;
                    if (r15 != 0) {
                        linkedHashMap3 = new LinkedHashMap();
                        while (r4.hasNext()) {
                            if (((Number) entry.getKey()).intValue() != Item.MediaType.SONG.ordinal()) {
                                linkedHashMap3.put(entry.getKey(), entry.getValue());
                            }
                        }
                        arrayList3 = new ArrayList();
                        it2 = linkedHashMap3.entrySet().iterator();
                        while (it2.hasNext()) {
                            C10080s.m14400D((Iterable) ((Map.Entry) it2.next()).getValue(), arrayList3);
                        }
                        c7962m.f27261a = c7955f;
                        c7962m.f27262b = playbackQueueProtobuf;
                        c7962m.f27263c = playerClientParticipantsUpdateMessageProtobuf2;
                        c7962m.f27264d = (List) r14;
                        c7962m.f27265e = map3;
                        c7962m.f27266f = map4;
                        c7962m.f27269j = 4;
                        objM10413c2 = c7955f.m10413c(BaseProfileEpoxyController.MUSIC_VIDEOS, arrayList3, c7962m);
                        if (objM10413c2 != obj) {
                            map5 = map3;
                            objM28247e = objM10413c2;
                            r16 = r14;
                            playbackQueueProtobuf2 = playbackQueueProtobuf;
                            c7955f2 = c7955f;
                            map8 = (Map) objM28247e;
                            if (map8 == null) {
                                c7955f = c7955f2;
                                map3 = map5;
                                playbackQueueProtobuf = playbackQueueProtobuf2;
                                r18 = r16;
                                map7 = map3;
                                map8 = linkedHashMap4;
                                r17 = r18;
                                playbackQueueProtobuf2 = playbackQueueProtobuf;
                                c7955f2 = c7955f;
                            } else {
                                map7 = map5;
                                r17 = r16;
                            }
                        }
                    } else {
                        map7 = map3;
                        map8 = linkedHashMap4;
                        r17 = r18;
                        playbackQueueProtobuf2 = playbackQueueProtobuf;
                        c7955f2 = c7955f;
                    }
                    LinkedHashMap linkedHashMapM14327v7 = C10056H.m14327v(map4, map8);
                    if (playerClientParticipantsUpdateMessageProtobuf2 != null) {
                        ArrayList<PlaybackQueueParticipantProtobuf> arrayList15 = new ArrayList();
                        while (r0.hasNext()) {
                            playbackQueueParticipantProtobuf3 = (PlaybackQueueParticipantProtobuf) obj2;
                            if (playbackQueueParticipantProtobuf3.getIdentifier() == null) {
                            }
                        }
                        iM14317n = C10055G.m14317n(C10077p.m14397A(arrayList15, 10));
                        if (iM14317n < 16) {
                            iM14317n = 16;
                        }
                        linkedHashMap4 = new LinkedHashMap(iM14317n);
                        while (r0.hasNext()) {
                            Pair pair7 = new Pair(playbackQueueParticipantProtobuf4.getIdentifier(), playbackQueueParticipantProtobuf4.getIdentity().getIdentifier());
                            linkedHashMap4.put(pair7.getFirst(), pair7.getSecond());
                        }
                    }
                    Map map17 = linkedHashMap4;
                    List<ContentItemProtobuf> contentItemList15 = playbackQueueProtobuf2.getContentItemList();
                    C19981l.m26524f(contentItemList15, "getContentItemList(...)");
                    contentItemProtobuf = (ContentItemProtobuf) C10083v.m14448d0(contentItemList15);
                    if (contentItemProtobuf != null) {
                        isAlwaysLive = false;
                    } else {
                        isAlwaysLive = false;
                    }
                    boolean z16 = isAlwaysLive;
                    List<ContentItemProtobuf> contentItemList16 = playbackQueueProtobuf2.getContentItemList();
                    C19981l.m26524f(contentItemList16, "getContentItemList(...)");
                    contentItemProtobuf2 = (ContentItemProtobuf) C10083v.m14448d0(contentItemList16);
                    if (contentItemProtobuf2 != null) {
                        metadata.getTitle();
                    }
                    String str7 = c7955f2.f27185a;
                    map7.size();
                    if (r17 != 0) {
                        new Integer(r17.size());
                    }
                    playbackQueueProtobuf2.getContentItemCount();
                    map7.toString();
                    linkedHashMapM14327v7.toString();
                    map17.toString();
                    return new a(playbackQueueProtobuf2, map7, linkedHashMapM14327v7, map17, z16);
                }
                linkedHashMap2 = new LinkedHashMap();
                while (r11.hasNext()) {
                    if (((Number) entry2.getKey()).intValue() == Item.MediaType.SONG.ordinal()) {
                        linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                    }
                }
                arrayList2 = new ArrayList();
                it = linkedHashMap2.entrySet().iterator();
                while (it.hasNext()) {
                    C10080s.m14400D((Iterable) ((Map.Entry) it.next()).getValue(), arrayList2);
                }
                c7962m.f27261a = c7955f;
                c7962m.f27262b = playbackQueueProtobuf;
                c7962m.f27263c = playerClientParticipantsUpdateMessageProtobuf;
                c7962m.f27264d = (List) r12;
                c7962m.f27265e = (Map) r11;
                c7962m.f27266f = map;
                c7962m.f27269j = 3;
                objM10413c = c7955f.m10413c("songs", arrayList2, c7962m);
                if (objM10413c != obj) {
                    r13 = r12;
                    objM28247e = objM10413c;
                    r11 = r11;
                    map6 = (Map) objM28247e;
                    if (map6 == null) {
                        r12 = r13;
                        r14 = r12;
                        map3 = map;
                        map4 = linkedHashMap4;
                        r15 = r11;
                    } else {
                        map3 = map;
                        map4 = map6;
                        r15 = r11;
                        r14 = r13;
                    }
                    playerClientParticipantsUpdateMessageProtobuf2 = playerClientParticipantsUpdateMessageProtobuf;
                    r18 = r14;
                    if (r15 != 0) {
                        linkedHashMap3 = new LinkedHashMap();
                        while (r4.hasNext()) {
                            if (((Number) entry.getKey()).intValue() != Item.MediaType.SONG.ordinal()) {
                                linkedHashMap3.put(entry.getKey(), entry.getValue());
                            }
                        }
                        arrayList3 = new ArrayList();
                        it2 = linkedHashMap3.entrySet().iterator();
                        while (it2.hasNext()) {
                            C10080s.m14400D((Iterable) ((Map.Entry) it2.next()).getValue(), arrayList3);
                        }
                        c7962m.f27261a = c7955f;
                        c7962m.f27262b = playbackQueueProtobuf;
                        c7962m.f27263c = playerClientParticipantsUpdateMessageProtobuf2;
                        c7962m.f27264d = (List) r14;
                        c7962m.f27265e = map3;
                        c7962m.f27266f = map4;
                        c7962m.f27269j = 4;
                        objM10413c2 = c7955f.m10413c(BaseProfileEpoxyController.MUSIC_VIDEOS, arrayList3, c7962m);
                        if (objM10413c2 != obj) {
                            map5 = map3;
                            objM28247e = objM10413c2;
                            r16 = r14;
                            playbackQueueProtobuf2 = playbackQueueProtobuf;
                            c7955f2 = c7955f;
                            map8 = (Map) objM28247e;
                            if (map8 == null) {
                                c7955f = c7955f2;
                                map3 = map5;
                                playbackQueueProtobuf = playbackQueueProtobuf2;
                                r18 = r16;
                                map7 = map3;
                                map8 = linkedHashMap4;
                                r17 = r18;
                                playbackQueueProtobuf2 = playbackQueueProtobuf;
                                c7955f2 = c7955f;
                            } else {
                                map7 = map5;
                                r17 = r16;
                            }
                        }
                    } else {
                        map7 = map3;
                        map8 = linkedHashMap4;
                        r17 = r18;
                        playbackQueueProtobuf2 = playbackQueueProtobuf;
                        c7955f2 = c7955f;
                    }
                    LinkedHashMap linkedHashMapM14327v8 = C10056H.m14327v(map4, map8);
                    if (playerClientParticipantsUpdateMessageProtobuf2 != null) {
                        ArrayList<PlaybackQueueParticipantProtobuf> arrayList16 = new ArrayList();
                        while (r0.hasNext()) {
                            playbackQueueParticipantProtobuf3 = (PlaybackQueueParticipantProtobuf) obj2;
                            if (playbackQueueParticipantProtobuf3.getIdentifier() == null) {
                            }
                        }
                        iM14317n = C10055G.m14317n(C10077p.m14397A(arrayList16, 10));
                        if (iM14317n < 16) {
                            iM14317n = 16;
                        }
                        linkedHashMap4 = new LinkedHashMap(iM14317n);
                        while (r0.hasNext()) {
                            Pair pair8 = new Pair(playbackQueueParticipantProtobuf4.getIdentifier(), playbackQueueParticipantProtobuf4.getIdentity().getIdentifier());
                            linkedHashMap4.put(pair8.getFirst(), pair8.getSecond());
                        }
                    }
                    Map map18 = linkedHashMap4;
                    List<ContentItemProtobuf> contentItemList17 = playbackQueueProtobuf2.getContentItemList();
                    C19981l.m26524f(contentItemList17, "getContentItemList(...)");
                    contentItemProtobuf = (ContentItemProtobuf) C10083v.m14448d0(contentItemList17);
                    if (contentItemProtobuf != null) {
                        isAlwaysLive = false;
                    } else {
                        isAlwaysLive = false;
                    }
                    boolean z17 = isAlwaysLive;
                    List<ContentItemProtobuf> contentItemList18 = playbackQueueProtobuf2.getContentItemList();
                    C19981l.m26524f(contentItemList18, "getContentItemList(...)");
                    contentItemProtobuf2 = (ContentItemProtobuf) C10083v.m14448d0(contentItemList18);
                    if (contentItemProtobuf2 != null) {
                        metadata.getTitle();
                    }
                    String str8 = c7955f2.f27185a;
                    map7.size();
                    if (r17 != 0) {
                        new Integer(r17.size());
                    }
                    playbackQueueProtobuf2.getContentItemCount();
                    map7.toString();
                    linkedHashMapM14327v8.toString();
                    map18.toString();
                    return new a(playbackQueueProtobuf2, map7, linkedHashMapM14327v8, map18, z17);
                }
            }
        }
        return obj;
        playbackQueueProtobufBuild = (PlaybackQueueProtobuf) objM28247e;
        if (playbackQueueProtobufBuild == null) {
            playbackQueueProtobufBuild = PlaybackQueueProtobuf.newBuilder().build();
        }
        c7955f = c7955f3;
        playbackQueueProtobuf = playbackQueueProtobufBuild;
        c21550e = c7955f.f27190f;
        if (c21550e != null) {
            queueAttributions = c21550e.f69917e.f77248l;
            C19981l.m26524f(queueAttributions, "queueAttributions");
        } else {
            queueAttributions = null;
        }
        if (playbackQueueProtobuf != null) {
            arrayList = 0;
        } else {
            arrayList = 0;
        }
        if (playbackQueueProtobuf != null) {
            linkedHashMap = 0;
        } else {
            linkedHashMap = 0;
        }
        if (arrayList != 0) {
            ?? r21 = C7759h.f26473a;
            c7962m.f27261a = c7955f;
            c7962m.f27262b = playbackQueueProtobuf;
            c7962m.f27263c = queueAttributions;
            c7962m.f27264d = arrayList;
            c7962m.f27265e = linkedHashMap;
            c7962m.f27269j = 2;
            objM10242b = r21.m10242b(arrayList, c7962m);
            if (objM10242b != obj) {
                playerClientParticipantsUpdateMessageProtobuf = queueAttributions;
                r10 = linkedHashMap;
                objM28247e = objM10242b;
                arrayList = arrayList;
                map2 = (Map) objM28247e;
                if (map2 == null) {
                    linkedHashMap = r10;
                    queueAttributions = playerClientParticipantsUpdateMessageProtobuf;
                    ?? r114 = arrayList;
                    r11 = linkedHashMap;
                    r12 = r114;
                    playerClientParticipantsUpdateMessageProtobuf = queueAttributions;
                    map = linkedHashMap4;
                } else {
                    ?? r115 = arrayList;
                    r11 = r10;
                    map = map2;
                    r12 = r115;
                }
                if (r11 == 0) {
                    r14 = r12;
                    map3 = map;
                    map4 = linkedHashMap4;
                    r15 = r11;
                    playerClientParticipantsUpdateMessageProtobuf2 = playerClientParticipantsUpdateMessageProtobuf;
                    r18 = r14;
                    if (r15 != 0) {
                        linkedHashMap3 = new LinkedHashMap();
                        while (r4.hasNext()) {
                            if (((Number) entry.getKey()).intValue() != Item.MediaType.SONG.ordinal()) {
                                linkedHashMap3.put(entry.getKey(), entry.getValue());
                            }
                        }
                        arrayList3 = new ArrayList();
                        it2 = linkedHashMap3.entrySet().iterator();
                        while (it2.hasNext()) {
                            C10080s.m14400D((Iterable) ((Map.Entry) it2.next()).getValue(), arrayList3);
                        }
                        c7962m.f27261a = c7955f;
                        c7962m.f27262b = playbackQueueProtobuf;
                        c7962m.f27263c = playerClientParticipantsUpdateMessageProtobuf2;
                        c7962m.f27264d = (List) r14;
                        c7962m.f27265e = map3;
                        c7962m.f27266f = map4;
                        c7962m.f27269j = 4;
                        objM10413c2 = c7955f.m10413c(BaseProfileEpoxyController.MUSIC_VIDEOS, arrayList3, c7962m);
                        if (objM10413c2 != obj) {
                            map5 = map3;
                            objM28247e = objM10413c2;
                            r16 = r14;
                            playbackQueueProtobuf2 = playbackQueueProtobuf;
                            c7955f2 = c7955f;
                            map8 = (Map) objM28247e;
                            if (map8 == null) {
                                c7955f = c7955f2;
                                map3 = map5;
                                playbackQueueProtobuf = playbackQueueProtobuf2;
                                r18 = r16;
                                map7 = map3;
                                map8 = linkedHashMap4;
                                r17 = r18;
                                playbackQueueProtobuf2 = playbackQueueProtobuf;
                                c7955f2 = c7955f;
                            } else {
                                map7 = map5;
                                r17 = r16;
                            }
                        }
                    } else {
                        map7 = map3;
                        map8 = linkedHashMap4;
                        r17 = r18;
                        playbackQueueProtobuf2 = playbackQueueProtobuf;
                        c7955f2 = c7955f;
                    }
                    LinkedHashMap linkedHashMapM14327v9 = C10056H.m14327v(map4, map8);
                    if (playerClientParticipantsUpdateMessageProtobuf2 != null) {
                        ArrayList<PlaybackQueueParticipantProtobuf> arrayList17 = new ArrayList();
                        while (r0.hasNext()) {
                            playbackQueueParticipantProtobuf3 = (PlaybackQueueParticipantProtobuf) obj2;
                            if (playbackQueueParticipantProtobuf3.getIdentifier() == null) {
                            }
                        }
                        iM14317n = C10055G.m14317n(C10077p.m14397A(arrayList17, 10));
                        if (iM14317n < 16) {
                            iM14317n = 16;
                        }
                        linkedHashMap4 = new LinkedHashMap(iM14317n);
                        while (r0.hasNext()) {
                            Pair pair9 = new Pair(playbackQueueParticipantProtobuf4.getIdentifier(), playbackQueueParticipantProtobuf4.getIdentity().getIdentifier());
                            linkedHashMap4.put(pair9.getFirst(), pair9.getSecond());
                        }
                    }
                    Map map19 = linkedHashMap4;
                    List<ContentItemProtobuf> contentItemList19 = playbackQueueProtobuf2.getContentItemList();
                    C19981l.m26524f(contentItemList19, "getContentItemList(...)");
                    contentItemProtobuf = (ContentItemProtobuf) C10083v.m14448d0(contentItemList19);
                    if (contentItemProtobuf != null) {
                        isAlwaysLive = false;
                    } else {
                        isAlwaysLive = false;
                    }
                    boolean z18 = isAlwaysLive;
                    List<ContentItemProtobuf> contentItemList110 = playbackQueueProtobuf2.getContentItemList();
                    C19981l.m26524f(contentItemList110, "getContentItemList(...)");
                    contentItemProtobuf2 = (ContentItemProtobuf) C10083v.m14448d0(contentItemList110);
                    if (contentItemProtobuf2 != null) {
                        metadata.getTitle();
                    }
                    String str9 = c7955f2.f27185a;
                    map7.size();
                    if (r17 != 0) {
                        new Integer(r17.size());
                    }
                    playbackQueueProtobuf2.getContentItemCount();
                    map7.toString();
                    linkedHashMapM14327v9.toString();
                    map19.toString();
                    return new a(playbackQueueProtobuf2, map7, linkedHashMapM14327v9, map19, z18);
                }
                linkedHashMap2 = new LinkedHashMap();
                while (r11.hasNext()) {
                    if (((Number) entry2.getKey()).intValue() == Item.MediaType.SONG.ordinal()) {
                        linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                    }
                }
                arrayList2 = new ArrayList();
                it = linkedHashMap2.entrySet().iterator();
                while (it.hasNext()) {
                    C10080s.m14400D((Iterable) ((Map.Entry) it.next()).getValue(), arrayList2);
                }
                c7962m.f27261a = c7955f;
                c7962m.f27262b = playbackQueueProtobuf;
                c7962m.f27263c = playerClientParticipantsUpdateMessageProtobuf;
                c7962m.f27264d = (List) r12;
                c7962m.f27265e = (Map) r11;
                c7962m.f27266f = map;
                c7962m.f27269j = 3;
                objM10413c = c7955f.m10413c("songs", arrayList2, c7962m);
                if (objM10413c != obj) {
                    r13 = r12;
                    objM28247e = objM10413c;
                    r11 = r11;
                    map6 = (Map) objM28247e;
                    if (map6 == null) {
                        r12 = r13;
                        r14 = r12;
                        map3 = map;
                        map4 = linkedHashMap4;
                        r15 = r11;
                    } else {
                        map3 = map;
                        map4 = map6;
                        r15 = r11;
                        r14 = r13;
                    }
                    playerClientParticipantsUpdateMessageProtobuf2 = playerClientParticipantsUpdateMessageProtobuf;
                    r18 = r14;
                    if (r15 != 0) {
                        linkedHashMap3 = new LinkedHashMap();
                        while (r4.hasNext()) {
                            if (((Number) entry.getKey()).intValue() != Item.MediaType.SONG.ordinal()) {
                                linkedHashMap3.put(entry.getKey(), entry.getValue());
                            }
                        }
                        arrayList3 = new ArrayList();
                        it2 = linkedHashMap3.entrySet().iterator();
                        while (it2.hasNext()) {
                            C10080s.m14400D((Iterable) ((Map.Entry) it2.next()).getValue(), arrayList3);
                        }
                        c7962m.f27261a = c7955f;
                        c7962m.f27262b = playbackQueueProtobuf;
                        c7962m.f27263c = playerClientParticipantsUpdateMessageProtobuf2;
                        c7962m.f27264d = (List) r14;
                        c7962m.f27265e = map3;
                        c7962m.f27266f = map4;
                        c7962m.f27269j = 4;
                        objM10413c2 = c7955f.m10413c(BaseProfileEpoxyController.MUSIC_VIDEOS, arrayList3, c7962m);
                        if (objM10413c2 != obj) {
                            map5 = map3;
                            objM28247e = objM10413c2;
                            r16 = r14;
                            playbackQueueProtobuf2 = playbackQueueProtobuf;
                            c7955f2 = c7955f;
                            map8 = (Map) objM28247e;
                            if (map8 == null) {
                                c7955f = c7955f2;
                                map3 = map5;
                                playbackQueueProtobuf = playbackQueueProtobuf2;
                                r18 = r16;
                                map7 = map3;
                                map8 = linkedHashMap4;
                                r17 = r18;
                                playbackQueueProtobuf2 = playbackQueueProtobuf;
                                c7955f2 = c7955f;
                            } else {
                                map7 = map5;
                                r17 = r16;
                            }
                        }
                    } else {
                        map7 = map3;
                        map8 = linkedHashMap4;
                        r17 = r18;
                        playbackQueueProtobuf2 = playbackQueueProtobuf;
                        c7955f2 = c7955f;
                    }
                    LinkedHashMap linkedHashMapM14327v10 = C10056H.m14327v(map4, map8);
                    if (playerClientParticipantsUpdateMessageProtobuf2 != null) {
                        ArrayList<PlaybackQueueParticipantProtobuf> arrayList18 = new ArrayList();
                        while (r0.hasNext()) {
                            playbackQueueParticipantProtobuf3 = (PlaybackQueueParticipantProtobuf) obj2;
                            if (playbackQueueParticipantProtobuf3.getIdentifier() == null) {
                            }
                        }
                        iM14317n = C10055G.m14317n(C10077p.m14397A(arrayList18, 10));
                        if (iM14317n < 16) {
                            iM14317n = 16;
                        }
                        linkedHashMap4 = new LinkedHashMap(iM14317n);
                        while (r0.hasNext()) {
                            Pair pair10 = new Pair(playbackQueueParticipantProtobuf4.getIdentifier(), playbackQueueParticipantProtobuf4.getIdentity().getIdentifier());
                            linkedHashMap4.put(pair10.getFirst(), pair10.getSecond());
                        }
                    }
                    Map map110 = linkedHashMap4;
                    List<ContentItemProtobuf> contentItemList111 = playbackQueueProtobuf2.getContentItemList();
                    C19981l.m26524f(contentItemList111, "getContentItemList(...)");
                    contentItemProtobuf = (ContentItemProtobuf) C10083v.m14448d0(contentItemList111);
                    if (contentItemProtobuf != null) {
                        isAlwaysLive = false;
                    } else {
                        isAlwaysLive = false;
                    }
                    boolean z19 = isAlwaysLive;
                    List<ContentItemProtobuf> contentItemList112 = playbackQueueProtobuf2.getContentItemList();
                    C19981l.m26524f(contentItemList112, "getContentItemList(...)");
                    contentItemProtobuf2 = (ContentItemProtobuf) C10083v.m14448d0(contentItemList112);
                    if (contentItemProtobuf2 != null) {
                        metadata.getTitle();
                    }
                    String str10 = c7955f2.f27185a;
                    map7.size();
                    if (r17 != 0) {
                        new Integer(r17.size());
                    }
                    playbackQueueProtobuf2.getContentItemCount();
                    map7.toString();
                    linkedHashMapM14327v10.toString();
                    map110.toString();
                    return new a(playbackQueueProtobuf2, map7, linkedHashMapM14327v10, map110, z19);
                }
            }
        } else {
            ?? r116 = arrayList;
            r11 = linkedHashMap;
            r12 = r116;
            playerClientParticipantsUpdateMessageProtobuf = queueAttributions;
            map = linkedHashMap4;
            if (r11 == 0) {
                r14 = r12;
                map3 = map;
                map4 = linkedHashMap4;
                r15 = r11;
                playerClientParticipantsUpdateMessageProtobuf2 = playerClientParticipantsUpdateMessageProtobuf;
                r18 = r14;
                if (r15 != 0) {
                    linkedHashMap3 = new LinkedHashMap();
                    while (r4.hasNext()) {
                        if (((Number) entry.getKey()).intValue() != Item.MediaType.SONG.ordinal()) {
                            linkedHashMap3.put(entry.getKey(), entry.getValue());
                        }
                    }
                    arrayList3 = new ArrayList();
                    it2 = linkedHashMap3.entrySet().iterator();
                    while (it2.hasNext()) {
                        C10080s.m14400D((Iterable) ((Map.Entry) it2.next()).getValue(), arrayList3);
                    }
                    c7962m.f27261a = c7955f;
                    c7962m.f27262b = playbackQueueProtobuf;
                    c7962m.f27263c = playerClientParticipantsUpdateMessageProtobuf2;
                    c7962m.f27264d = (List) r14;
                    c7962m.f27265e = map3;
                    c7962m.f27266f = map4;
                    c7962m.f27269j = 4;
                    objM10413c2 = c7955f.m10413c(BaseProfileEpoxyController.MUSIC_VIDEOS, arrayList3, c7962m);
                    if (objM10413c2 != obj) {
                        map5 = map3;
                        objM28247e = objM10413c2;
                        r16 = r14;
                        playbackQueueProtobuf2 = playbackQueueProtobuf;
                        c7955f2 = c7955f;
                        map8 = (Map) objM28247e;
                        if (map8 == null) {
                            c7955f = c7955f2;
                            map3 = map5;
                            playbackQueueProtobuf = playbackQueueProtobuf2;
                            r18 = r16;
                            map7 = map3;
                            map8 = linkedHashMap4;
                            r17 = r18;
                            playbackQueueProtobuf2 = playbackQueueProtobuf;
                            c7955f2 = c7955f;
                        } else {
                            map7 = map5;
                            r17 = r16;
                        }
                    }
                } else {
                    map7 = map3;
                    map8 = linkedHashMap4;
                    r17 = r18;
                    playbackQueueProtobuf2 = playbackQueueProtobuf;
                    c7955f2 = c7955f;
                }
                LinkedHashMap linkedHashMapM14327v11 = C10056H.m14327v(map4, map8);
                if (playerClientParticipantsUpdateMessageProtobuf2 != null) {
                    ArrayList<PlaybackQueueParticipantProtobuf> arrayList19 = new ArrayList();
                    while (r0.hasNext()) {
                        playbackQueueParticipantProtobuf3 = (PlaybackQueueParticipantProtobuf) obj2;
                        if (playbackQueueParticipantProtobuf3.getIdentifier() == null) {
                        }
                    }
                    iM14317n = C10055G.m14317n(C10077p.m14397A(arrayList19, 10));
                    if (iM14317n < 16) {
                        iM14317n = 16;
                    }
                    linkedHashMap4 = new LinkedHashMap(iM14317n);
                    while (r0.hasNext()) {
                        Pair pair11 = new Pair(playbackQueueParticipantProtobuf4.getIdentifier(), playbackQueueParticipantProtobuf4.getIdentity().getIdentifier());
                        linkedHashMap4.put(pair11.getFirst(), pair11.getSecond());
                    }
                }
                Map map111 = linkedHashMap4;
                List<ContentItemProtobuf> contentItemList113 = playbackQueueProtobuf2.getContentItemList();
                C19981l.m26524f(contentItemList113, "getContentItemList(...)");
                contentItemProtobuf = (ContentItemProtobuf) C10083v.m14448d0(contentItemList113);
                if (contentItemProtobuf != null) {
                    isAlwaysLive = false;
                } else {
                    isAlwaysLive = false;
                }
                boolean z110 = isAlwaysLive;
                List<ContentItemProtobuf> contentItemList114 = playbackQueueProtobuf2.getContentItemList();
                C19981l.m26524f(contentItemList114, "getContentItemList(...)");
                contentItemProtobuf2 = (ContentItemProtobuf) C10083v.m14448d0(contentItemList114);
                if (contentItemProtobuf2 != null) {
                    metadata.getTitle();
                }
                String str11 = c7955f2.f27185a;
                map7.size();
                if (r17 != 0) {
                    new Integer(r17.size());
                }
                playbackQueueProtobuf2.getContentItemCount();
                map7.toString();
                linkedHashMapM14327v11.toString();
                map111.toString();
                return new a(playbackQueueProtobuf2, map7, linkedHashMapM14327v11, map111, z110);
            }
            linkedHashMap2 = new LinkedHashMap();
            while (r11.hasNext()) {
                if (((Number) entry2.getKey()).intValue() == Item.MediaType.SONG.ordinal()) {
                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                }
            }
            arrayList2 = new ArrayList();
            it = linkedHashMap2.entrySet().iterator();
            while (it.hasNext()) {
                C10080s.m14400D((Iterable) ((Map.Entry) it.next()).getValue(), arrayList2);
            }
            c7962m.f27261a = c7955f;
            c7962m.f27262b = playbackQueueProtobuf;
            c7962m.f27263c = playerClientParticipantsUpdateMessageProtobuf;
            c7962m.f27264d = (List) r12;
            c7962m.f27265e = (Map) r11;
            c7962m.f27266f = map;
            c7962m.f27269j = 3;
            objM10413c = c7955f.m10413c("songs", arrayList2, c7962m);
            if (objM10413c != obj) {
                r13 = r12;
                objM28247e = objM10413c;
                r11 = r11;
                map6 = (Map) objM28247e;
                if (map6 == null) {
                    r12 = r13;
                    r14 = r12;
                    map3 = map;
                    map4 = linkedHashMap4;
                    r15 = r11;
                } else {
                    map3 = map;
                    map4 = map6;
                    r15 = r11;
                    r14 = r13;
                }
                playerClientParticipantsUpdateMessageProtobuf2 = playerClientParticipantsUpdateMessageProtobuf;
                r18 = r14;
                if (r15 != 0) {
                    linkedHashMap3 = new LinkedHashMap();
                    while (r4.hasNext()) {
                        if (((Number) entry.getKey()).intValue() != Item.MediaType.SONG.ordinal()) {
                            linkedHashMap3.put(entry.getKey(), entry.getValue());
                        }
                    }
                    arrayList3 = new ArrayList();
                    it2 = linkedHashMap3.entrySet().iterator();
                    while (it2.hasNext()) {
                        C10080s.m14400D((Iterable) ((Map.Entry) it2.next()).getValue(), arrayList3);
                    }
                    c7962m.f27261a = c7955f;
                    c7962m.f27262b = playbackQueueProtobuf;
                    c7962m.f27263c = playerClientParticipantsUpdateMessageProtobuf2;
                    c7962m.f27264d = (List) r14;
                    c7962m.f27265e = map3;
                    c7962m.f27266f = map4;
                    c7962m.f27269j = 4;
                    objM10413c2 = c7955f.m10413c(BaseProfileEpoxyController.MUSIC_VIDEOS, arrayList3, c7962m);
                    if (objM10413c2 != obj) {
                        map5 = map3;
                        objM28247e = objM10413c2;
                        r16 = r14;
                        playbackQueueProtobuf2 = playbackQueueProtobuf;
                        c7955f2 = c7955f;
                        map8 = (Map) objM28247e;
                        if (map8 == null) {
                            c7955f = c7955f2;
                            map3 = map5;
                            playbackQueueProtobuf = playbackQueueProtobuf2;
                            r18 = r16;
                            map7 = map3;
                            map8 = linkedHashMap4;
                            r17 = r18;
                            playbackQueueProtobuf2 = playbackQueueProtobuf;
                            c7955f2 = c7955f;
                        } else {
                            map7 = map5;
                            r17 = r16;
                        }
                    }
                } else {
                    map7 = map3;
                    map8 = linkedHashMap4;
                    r17 = r18;
                    playbackQueueProtobuf2 = playbackQueueProtobuf;
                    c7955f2 = c7955f;
                }
                LinkedHashMap linkedHashMapM14327v12 = C10056H.m14327v(map4, map8);
                if (playerClientParticipantsUpdateMessageProtobuf2 != null) {
                    ArrayList<PlaybackQueueParticipantProtobuf> arrayList110 = new ArrayList();
                    while (r0.hasNext()) {
                        playbackQueueParticipantProtobuf3 = (PlaybackQueueParticipantProtobuf) obj2;
                        if (playbackQueueParticipantProtobuf3.getIdentifier() == null) {
                        }
                    }
                    iM14317n = C10055G.m14317n(C10077p.m14397A(arrayList110, 10));
                    if (iM14317n < 16) {
                        iM14317n = 16;
                    }
                    linkedHashMap4 = new LinkedHashMap(iM14317n);
                    while (r0.hasNext()) {
                        Pair pair12 = new Pair(playbackQueueParticipantProtobuf4.getIdentifier(), playbackQueueParticipantProtobuf4.getIdentity().getIdentifier());
                        linkedHashMap4.put(pair12.getFirst(), pair12.getSecond());
                    }
                }
                Map map112 = linkedHashMap4;
                List<ContentItemProtobuf> contentItemList115 = playbackQueueProtobuf2.getContentItemList();
                C19981l.m26524f(contentItemList115, "getContentItemList(...)");
                contentItemProtobuf = (ContentItemProtobuf) C10083v.m14448d0(contentItemList115);
                if (contentItemProtobuf != null) {
                    isAlwaysLive = false;
                } else {
                    isAlwaysLive = false;
                }
                boolean z111 = isAlwaysLive;
                List<ContentItemProtobuf> contentItemList116 = playbackQueueProtobuf2.getContentItemList();
                C19981l.m26524f(contentItemList116, "getContentItemList(...)");
                contentItemProtobuf2 = (ContentItemProtobuf) C10083v.m14448d0(contentItemList116);
                if (contentItemProtobuf2 != null) {
                    metadata.getTitle();
                }
                String str12 = c7955f2.f27185a;
                map7.size();
                if (r17 != 0) {
                    new Integer(r17.size());
                }
                playbackQueueProtobuf2.getContentItemCount();
                map7.toString();
                linkedHashMapM14327v12.toString();
                map112.toString();
                return new a(playbackQueueProtobuf2, map7, linkedHashMapM14327v12, map112, z111);
            }
        }
        return obj;
    }

    /* JADX INFO: renamed from: e */
    public final void m10415e(PlaybackQueueProtobuf playbackQueueProtobuf) {
        playbackQueueProtobuf.getQueueIdentifier();
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, new h(null), 3);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final List<PlayerQueueItem> getAllQueueItems() {
        List<PlayerQueueItem> allItems = this.f27189e.getAllItems();
        C19981l.m26524f(allItems, "getAllItems(...)");
        return allItems;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final int getAudioVariant() {
        return -1;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final Set<MediaPlayerTrackInfo> getAvailableTracks() {
        return C10083v.m14431Q0(C10087z.f36821a);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final long getBufferedPosition() {
        return 0L;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final String getContainerArtworkToken() {
        return this.f27189e.getContainerArtworkToken();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final int getContinuousPlaybackState() {
        return this.f27189e.getContinuousPlaybackMode();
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
        return this.f27189e.getContainerHashIdAtIndex(0);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final int getCurrentContainerIndex() {
        return this.f27189e.getContainerIndexAtIndex(0);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final long getCurrentContainerPersistentId() {
        return this.f27189e.getContainerPersistentIdAtIndex(0);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final String getCurrentContainerStoreId() {
        return this.f27189e.getContainerStoreIdAtIndex(0);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final int getCurrentContainerType() {
        return this.f27189e.getContainerTypeAtIndex(0);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final PlayerQueueItem getCurrentItem() {
        return this.f27189e.getItemAtIndex(0);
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
        C21550e c21550e = this.f27190f;
        if (c21550e == null) {
            return 0L;
        }
        C21549d c21549d = c21550e.f69918f;
        List<ContentItemProtobuf> contentItemList = c21549d.f69911c.getContentItemList();
        C19981l.m26524f(contentItemList, "getContentItemList(...)");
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
            List<ContentItemProtobuf> contentItemList2 = c21549d.f69911c.getContentItemList();
            C19981l.m26524f(contentItemList2, "getContentItemList(...)");
            contentItemProtobuf = (ContentItemProtobuf) C10083v.m14448d0(contentItemList2);
        }
        double elapsedTimeTimestamp = (contentItemProtobuf == null || (metadata4 = contentItemProtobuf.getMetadata()) == null) ? 0.0d : metadata4.getElapsedTimeTimestamp();
        float playbackRate = (contentItemProtobuf == null || (metadata3 = contentItemProtobuf.getMetadata()) == null) ? 0.0f : metadata3.getPlaybackRate();
        long elapsedTime = ((contentItemProtobuf == null || (metadata2 = contentItemProtobuf.getMetadata()) == null) ? 0L : (long) metadata2.getElapsedTime()) * ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
        long duration = ((contentItemProtobuf == null || (metadata = contentItemProtobuf.getMetadata()) == null) ? 0L : (long) metadata.getDuration()) * ((long) 10000);
        long jM2162n = (long) ((C1236a.m2162n(elapsedTimeTimestamp) * playbackRate) + elapsedTime);
        C1236a.m2162n(elapsedTimeTimestamp);
        return Long.min(duration, Long.max(0L, jM2162n));
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final long getDuration() {
        if (getCurrentItem() == null) {
            return 0L;
        }
        PlayerQueueItem currentItem = getCurrentItem();
        C19981l.m26522d(currentItem);
        return currentItem.getItem().getDuration();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final int getPlaybackQueueIndex() {
        return 0;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final int getPlaybackQueueItemCount() {
        return this.f27189e.getItemCount();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final int getPlaybackQueueRepeatableItemCount() {
        return this.f27189e.getRepeatableItemCount();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final float getPlaybackRate() {
        C22941a c22941a;
        C21550e c21550e = this.f27190f;
        if (c21550e == null || (c22941a = c21550e.f69917e.f77241e) == null) {
            return 0.0f;
        }
        return (float) c22941a.f76617b;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final int getPlaybackState() {
        C22941a c22941a;
        PlaybackStateProtobuf playbackStateProtobuf;
        C22941a c22941a2;
        C21550e c21550e = this.f27190f;
        Objects.toString((c21550e == null || (c22941a2 = c21550e.f69917e.f77241e) == null) ? null : c22941a2.f76616a);
        C21550e c21550e2 = this.f27190f;
        if (c21550e2 == null || (c22941a = c21550e2.f69917e.f77241e) == null || (playbackStateProtobuf = c22941a.f76616a) == null) {
            return 3;
        }
        return C9906a.m14193f(playbackStateProtobuf);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final PlaybackStoreConfigurationProxy getPlaybackStoreConfiguration() {
        return PlaybackStoreConfigurationProxy.INSTANCE.with(this.f27188d);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final boolean getQueueHasMultipleContainers() {
        return this.f27189e.getQueueHasMultipleContainers();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final List<PlayerQueueItem> getQueueItems() {
        List<PlayerQueueItem> upcomingItems = this.f27189e.getUpcomingItems();
        C19981l.m26524f(upcomingItems, "getUpcomingItems(...)");
        return upcomingItems;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final int getRepeatMode() {
        RepeatModeProtobuf repeatModeProtobuf;
        C21550e c21550e = this.f27190f;
        if (c21550e == null || (repeatModeProtobuf = c21550e.f69917e.f77241e.f76618c) == null) {
            return 0;
        }
        return C9906a.m14191d(repeatModeProtobuf);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final long getSavedPlaybackPosition() {
        return -1L;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final int getShuffleMode() {
        ShuffleModeProtobuf shuffleModeProtobuf;
        C21550e c21550e = this.f27190f;
        if (c21550e == null || (shuffleModeProtobuf = c21550e.f69917e.f77241e.f76619d) == null) {
            return -1;
        }
        return C9906a.m14192e(shuffleModeProtobuf);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final String getSourceContainerTitle() {
        return this.f27189e.getSourceContainerTitle();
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
        C21550e c21550e = this.f27190f;
        C22941a c22941a = c21550e != null ? c21550e.f69917e.f77241e : null;
        boolean z10 = (c22941a != null ? c22941a.f76616a : null) != PlaybackStateProtobuf.PlaybackStateProtobuf_Playing;
        Objects.toString(c22941a != null ? c22941a.f76616a : null);
        return z10;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final boolean isLiveStream() {
        if (this.f27195l) {
            return true;
        }
        PlayerQueueItem itemAtIndex = this.f27189e.getItemAtIndex(0);
        if (itemAtIndex != null) {
            PlayerMediaItem item = itemAtIndex.getItem();
            C19981l.m26524f(item, "getItem(...)");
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
        this.f27189e.moveItemWithId(j10, j11, i10);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void pause() {
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, new f(null), 3);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void play() {
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, new g(null), 3);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void prepare(PlaybackQueueItemProvider queueProvider) {
        C19981l.m26525g(queueProvider, "queueProvider");
        prepare(queueProvider, false);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void release() {
        LocalPlaybackQueueManager localPlaybackQueueManager = this.f27189e;
        localPlaybackQueueManager.removeListener(this.f27191g);
        localPlaybackQueueManager.release();
        this.f27190f = null;
        this.f27187c = new CopyOnWriteArraySet();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void removeListener(MediaPlayerController.Listener listener) {
        C19981l.m26525g(listener, "listener");
        this.f27187c = C10060L.m14335r(this.f27187c, listener);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void removeProvider(PlaybackQueueItemProvider playbackQueueItemProvider) {
        C19981l.m26522d(playbackQueueItemProvider);
        playbackQueueItemProvider.getId();
        this.f27189e.removeProvider(playbackQueueItemProvider);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void removeQueueItemWithId(long j10) {
        this.f27189e.removeItemWithId(j10);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void restoreState(boolean z10, boolean z11) {
        C0293P c0293p = new C0293P(this, 1);
        Handler handler = this.f27186b;
        int i10 = C4539f.f15384a;
        C4537d c4537d = new C4537d(handler, "WranglerPlayerController", false);
        C6877d c6877dM6142a = C4054H.m6142a(c4537d);
        c4537d.mo6124c0(c6877dM6142a.f23215a, new RunnableC6589f(c0293p, 1));
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void seekToPosition(long j10) {
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, new i(j10, null), 3);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void setContinuousPlaybackState(boolean z10) {
        this.f27189e.setContinuousPlaybackState(z10);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, new j(z10, null), 3);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void setQueueUpcomingItemsMaxCount(int i10) {
        this.f27189e.setUpcomingItemsMaxCount(i10);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void setRepeatMode(int i10) {
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, new k(i10, null), 3);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void setShuffleMode(int i10) {
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, new l(i10, null), 3);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void setVolume(Float f10) {
        float fFloatValue = f10.floatValue();
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, new C7966q(this, fFloatValue, null), 3);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void skipToNextItem() {
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, new m(null), 3);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void skipToPreviousItem() {
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, new n(null), 3);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void skipToQueueItemWithId(long j10) {
        LocalPlaybackQueueManager localPlaybackQueueManager = this.f27189e;
        PlayerQueueItem itemAtIndex = localPlaybackQueueManager.getItemAtIndex(localPlaybackQueueManager.indexOfId(j10));
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, new o(itemAtIndex, this, j10, null), 3);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void stop() {
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, new p(null), 3);
    }

    /* JADX INFO: renamed from: Y9.f$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends RuntimeException {

        /* JADX INFO: renamed from: a */
        public final a f27209a;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: renamed from: Y9.f$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a {
            private static final /* synthetic */ InterfaceC18961a $ENTRIES;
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
                $ENTRIES = C17167h0.m21477e(aVarArr);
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
            C19981l.m26525g(subType, "subType");
            this.f27209a = subType;
        }
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void prepare(PlaybackQueueItemProvider queueProvider, boolean z10) {
        C19981l.m26525g(queueProvider, "queueProvider");
        prepare(queueProvider, 1, z10);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void prepare(PlaybackQueueItemProvider queueProvider, int i10, boolean z10) {
        C19981l.m26525g(queueProvider, "queueProvider");
        prepare(queueProvider, 1, z10, -1);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public final void prepare(PlaybackQueueItemProvider queueProvider, int i10, boolean z10, int i11) {
        C19981l.m26525g(queueProvider, "queueProvider");
        if (queueProvider.getShuffleMode() == 1) {
            queueProvider.setShuffleMode(0);
            C21550e c21550e = this.f27190f;
            if (c21550e != null) {
                c21550e.f69921i = true;
            }
        } else {
            C21550e c21550e2 = this.f27190f;
            if (c21550e2 != null) {
                c21550e2.f69921i = false;
            }
        }
        C21550e c21550e3 = this.f27190f;
        if (c21550e3 != null) {
            c21550e3.f69920h = z10;
        }
        this.f27189e.addItems(queueProvider, i10);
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
