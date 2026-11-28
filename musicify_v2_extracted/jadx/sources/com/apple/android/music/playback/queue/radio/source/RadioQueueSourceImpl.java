package com.apple.android.music.playback.queue.radio.source;

import D1.v;
import Gj.A;
import H.C1151a;
import Nj.C1699g;
import android.database.Cursor;
import android.util.Log;
import com.apple.android.music.playback.model.ErrorConditionException;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.playback.model.HTTPErrorException;
import com.apple.android.music.playback.model.PlayerMediaItem;
import com.apple.android.music.playback.model.PlayerQueueItem;
import com.apple.android.music.playback.model.StoreMediaItem;
import com.apple.android.music.playback.player.MediaPlayerContext;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.PlaybackQueueManager;
import com.apple.android.music.playback.queue.radio.parser.ResponseParser;
import com.apple.android.music.playback.util.PlaybackUtil;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.model.responses.radio.RadioGetTracksResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.F;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.x;
import p108ei.f;
import p129fi.a;
import p150gi.c;
import p150gi.e;
import p243lb.b;
import p445vi.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 >2\u00020\u0001:\u0002>?B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\fH\u0016J\u0010\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\fH\u0016J\b\u0010\u0019\u001a\u00020\u0016H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u0016H\u0016J\u0012\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0002J&\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010&\u001a\u00020 2\b\b\u0002\u0010'\u001a\u00020 H\u0086@¢\u0006\u0002\u0010(J`\u0010)\u001aJ\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020,0+j\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020,`-0*j$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020,0+j\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020,`-`.2\u0006\u0010&\u001a\u00020 2\u0006\u0010/\u001a\u00020 H\u0002J4\u00100\u001a\u001e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020,0+j\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020,`-2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u001bH\u0002J>\u00104\u001a\u00020\u00162\"\u00105\u001a\u001e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020,0+j\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020,`-2\u0006\u00106\u001a\u00020\u00112\b\u00107\u001a\u0004\u0018\u00010,H\u0002J\u0016\u00108\u001a\u00020\u00162\f\u00109\u001a\b\u0012\u0004\u0012\u00020%0$H\u0002J\u0014\u0010:\u001a\u00020\u00162\n\u0010;\u001a\u00060<j\u0002`=H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u00060\u000eR\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00120\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006@"}, d2 = {"Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;", "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;", "configInformation", "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;", "responseParser", "Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;", "backgroundExecutorService", "Ljava/util/concurrent/ExecutorService;", "<init>", "(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;Ljava/util/concurrent/ExecutorService;)V", "listeners", "", "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;", "fetchTracksTask", "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$FetchTracksTask;", "trackInfoById", "", "", "", "playbackQueueManager", "Lcom/apple/android/music/playback/queue/PlaybackQueueManager;", "addListener", "", "listener", "removeListener", "fetchItemsIfNeeded", "getDuplicatesAllowed", "", "getSourceType", "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;", "release", "getRemainingTracksCount", "", "currentMediaItem", "Lcom/apple/android/music/playback/model/PlayerMediaItem;", "fetchTracks", "", "Lcom/apple/android/music/playback/model/StoreMediaItem;", "reasonType", "numItemsToFetch", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buildMapFromPlayerQueue", "Ljava/util/ArrayList;", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "Lkotlin/collections/ArrayList;", "maxQueueSize", "mapFromPlayerQueueItem", "playerQueueItem", "Lcom/apple/android/music/playback/model/PlayerQueueItem;", "shouldSendContainerId", "setMapKeyForPlayerQueueItemValue", "entry", "key", "value", "notifySourceUpdate", "items", "notifySourceError", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Companion", "FetchTracksTask", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RadioQueueSourceImpl implements RadioQueueSource {
    private static final String DEVICE_FORWARDED_HEADER = "X-Apple-Device-Forwarded";
    private static final int MIN_ITEMS_TO_MAINTAIN = 3;
    private static final String PRIVATE_LISTENING_HEADER = "X-Apple-Private-Listening";
    private final ExecutorService backgroundExecutorService;
    private final RadioQueueSource.ConfigInformationProvider configInformation;
    private final FetchTracksTask fetchTracksTask;
    private final Set<RadioQueueSource.Listener> listeners;
    private final PlaybackQueueManager playbackQueueManager;
    private final ResponseParser responseParser;
    private final Map<String, Map<?, ?>> trackInfoById;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "RadioQueueSourceImpl";

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "getTAG", "()Ljava/lang/String;", "Ljava/lang/String;", "MIN_ITEMS_TO_MAINTAIN", "", "PRIVATE_LISTENING_HEADER", "DEVICE_FORWARDED_HEADER", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        public final String getTAG() {
            return RadioQueueSourceImpl.TAG;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl$FetchTracksTask;", "Ljava/lang/Runnable;", "<init>", "(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSourceImpl;)V", "run", "", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class FetchTracksTask implements Runnable {
        public FetchTracksTask() {
        }

        /* JADX WARN: Code duplicated, block: B:14:0x003c A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:4:0x001a, B:10:0x002b, B:15:0x0044, B:16:0x0049, B:18:0x0053, B:20:0x0059, B:22:0x0063, B:24:0x0083, B:27:0x008a, B:28:0x00a0, B:30:0x00a6, B:35:0x00be, B:37:0x00c8, B:40:0x00cf, B:41:0x00e5, B:43:0x00eb, B:44:0x00fd, B:46:0x010b, B:47:0x0115, B:49:0x011b, B:50:0x012d, B:52:0x0137, B:53:0x0151, B:55:0x0157, B:56:0x0169, B:58:0x0172, B:62:0x0193, B:60:0x0177, B:61:0x018b, B:63:0x0196, B:13:0x0033, B:14:0x003c), top: B:73:0x001a, inners: #1, #2 }] */
        @Override // java.lang.Runnable
        public void run() {
            int minTracksToMaintain;
            Exception e10;
            Companion companion = RadioQueueSourceImpl.INSTANCE;
            companion.getTAG();
            D d10 = new D();
            D d11 = new D();
            d dVarB = G.f62970a.b(FetchTracksTask.class);
            RadioQueueSourceImpl radioQueueSourceImpl = RadioQueueSourceImpl.this;
            synchronized (dVarB) {
                try {
                    int reasonType = radioQueueSourceImpl.configInformation.getReasonType();
                    if (reasonType == 1) {
                        minTracksToMaintain = radioQueueSourceImpl.configInformation.getMinTracksToMaintain();
                    } else if (reasonType == 3) {
                        minTracksToMaintain = radioQueueSourceImpl.configInformation.getNumTracksToFetch();
                    } else if (reasonType != 6) {
                        companion.getTAG();
                        minTracksToMaintain = -1;
                    } else {
                        minTracksToMaintain = radioQueueSourceImpl.configInformation.getMinTracksToMaintain();
                    }
                    d10.f62967a = minTracksToMaintain;
                    int maxRetryCount = 0;
                    e10 = null;
                    while (!radioQueueSourceImpl.configInformation.hasStreamItem() && d11.f62967a < d10.f62967a && maxRetryCount < radioQueueSourceImpl.configInformation.getMaxRetryCount()) {
                        try {
                            try {
                                List list = (List) C1699g.d(f.f57341a, new RadioQueueSourceImpl$FetchTracksTask$run$1$items$1(radioQueueSourceImpl, d10, d11, null));
                                d11.f62967a += list.size();
                                String stationHash = radioQueueSourceImpl.responseParser.getStationHash();
                                if (stationHash != null && stationHash.length() != 0) {
                                    RadioQueueSourceImpl.INSTANCE.getTAG();
                                    radioQueueSourceImpl.responseParser.getStationHash();
                                    Iterator it = radioQueueSourceImpl.listeners.iterator();
                                    while (it.hasNext()) {
                                        ((RadioQueueSource.Listener) it.next()).onStationHashChanged(radioQueueSourceImpl.responseParser.getStationHash());
                                    }
                                }
                                String stationId = radioQueueSourceImpl.responseParser.getStationId();
                                if (stationId != null && stationId.length() != 0) {
                                    RadioQueueSourceImpl.INSTANCE.getTAG();
                                    radioQueueSourceImpl.responseParser.getStationId();
                                    Iterator it2 = radioQueueSourceImpl.listeners.iterator();
                                    while (it2.hasNext()) {
                                        ((RadioQueueSource.Listener) it2.next()).onStationIdChanged(radioQueueSourceImpl.responseParser.getStationId());
                                    }
                                }
                                if (!radioQueueSourceImpl.responseParser.getTrackInfoById().isEmpty()) {
                                    Iterator it3 = radioQueueSourceImpl.listeners.iterator();
                                    while (it3.hasNext()) {
                                        ((RadioQueueSource.Listener) it3.next()).onStationTrackInfoChanged(radioQueueSourceImpl.responseParser.getTrackInfoById());
                                    }
                                }
                                if (radioQueueSourceImpl.responseParser.getStreamItem() != null) {
                                    RadioQueueSourceImpl.INSTANCE.getTAG();
                                    Objects.toString(radioQueueSourceImpl.responseParser.getStreamItem());
                                    Iterator it4 = radioQueueSourceImpl.listeners.iterator();
                                    while (it4.hasNext()) {
                                        ((RadioQueueSource.Listener) it4.next()).onRadioStreamItemChanged(radioQueueSourceImpl.responseParser.getStreamItem());
                                    }
                                }
                                if (!list.isEmpty()) {
                                    radioQueueSourceImpl.notifySourceUpdate(list);
                                }
                                e10 = null;
                            } catch (HTTPErrorException e11) {
                                RadioQueueSourceImpl.INSTANCE.getTAG();
                                Log.getStackTraceString(e11);
                                e10 = e11;
                                maxRetryCount = radioQueueSourceImpl.configInformation.getMaxRetryCount();
                            }
                        } catch (ErrorConditionException e12) {
                            e10 = e12;
                            RadioQueueSourceImpl.INSTANCE.getTAG();
                            Log.getStackTraceString(e10);
                        }
                        maxRetryCount++;
                    }
                    Unit unit = Unit.f62964a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (e10 != null) {
                RadioQueueSourceImpl.this.notifySourceError(e10);
            }
            if (d11.f62967a >= d10.f62967a) {
                RadioQueueSourceImpl.INSTANCE.getTAG();
                RadioQueueSourceImpl.this.notifySourceUpdate(x.f36258a);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl$fetchTracks$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl", f = "RadioQueueSourceImpl.kt", l = {126}, m = "fetchTracks")
    public static final class AnonymousClass1 extends c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RadioQueueSourceImpl.this.fetchTracks(0, 0, this);
        }
    }

    public RadioQueueSourceImpl(RadioQueueSource.ConfigInformationProvider configInformation, ResponseParser responseParser, ExecutorService backgroundExecutorService) {
        l.g(configInformation, "configInformation");
        l.g(responseParser, "responseParser");
        l.g(backgroundExecutorService, "backgroundExecutorService");
        this.configInformation = configInformation;
        this.responseParser = responseParser;
        this.backgroundExecutorService = backgroundExecutorService;
        this.listeners = new LinkedHashSet();
        this.fetchTracksTask = new FetchTracksTask();
        this.trackInfoById = new LinkedHashMap();
        this.playbackQueueManager = configInformation.playbackQueueManager();
    }

    private final ArrayList<HashMap<String, Object>> buildMapFromPlayerQueue(int reasonType, int maxQueueSize) {
        if (this.configInformation.getInitialReasonType() != 6) {
            return new ArrayList<>();
        }
        ArrayList<HashMap<String, Object>> arrayList = new ArrayList<>();
        int currentIndex = this.playbackQueueManager.getCurrentIndex();
        int iMax = Math.max(0, currentIndex - (maxQueueSize - 1));
        if (iMax <= currentIndex) {
            while (true) {
                PlayerQueueItem itemAtIndex = this.playbackQueueManager.getItemAtIndex(iMax);
                String featureNameAtIndex = this.configInformation.playbackQueueManager().getFeatureNameAtIndex(iMax);
                Boolean boolValueOf = featureNameAtIndex != null ? Boolean.valueOf(A.F(featureNameAtIndex, "library / songs", true)) : null;
                HashMap<String, Object> map = new HashMap<>();
                if (reasonType == 3) {
                    l.d(itemAtIndex);
                    String playbackStoreId = itemAtIndex.getItem().getPlaybackStoreId();
                    l.f(playbackStoreId, "getPlaybackStoreId(...)");
                    map.put("id", Long.valueOf(Long.parseLong(playbackStoreId)));
                    if (iMax == currentIndex) {
                        map.put("is-current-track", Boolean.TRUE);
                    }
                    if (this.trackInfoById.containsKey(itemAtIndex.getItem().getSubscriptionStoreId())) {
                        Map<?, ?> map2 = this.trackInfoById.get(itemAtIndex.getItem().getSubscriptionStoreId());
                        l.d(map2);
                        map.put(GetTracksResponseConstants.RESPONSE_KEY_TRACK_INFO, map2);
                    }
                } else if (itemAtIndex != null) {
                    map = mapFromPlayerQueueItem(itemAtIndex, l.c(boolValueOf, Boolean.FALSE));
                }
                arrayList.add(map);
                if (iMax == currentIndex) {
                    break;
                }
                iMax++;
            }
        }
        return arrayList;
    }

    public static /* synthetic */ Object fetchTracks$default(RadioQueueSourceImpl radioQueueSourceImpl, int i10, int i11, Continuation continuation, int i12, Object obj) throws IOException {
        if ((i12 & 2) != 0) {
            i11 = -1;
        }
        return radioQueueSourceImpl.fetchTracks(i10, i11, continuation);
    }

    private final int getRemainingTracksCount(PlayerMediaItem currentMediaItem) {
        int startItemIndex = this.configInformation.getStartItemIndex();
        int currentIndex = this.configInformation.getCurrentIndex();
        Cursor cursor = this.configInformation.getCursor();
        int removedTracksCount = this.configInformation.getRemovedTracksCount();
        if (startItemIndex != -1) {
            currentIndex = Math.max(0, currentIndex - startItemIndex);
        }
        if (currentMediaItem != null && currentMediaItem.isFromContinuousPlayback()) {
            currentIndex++;
        }
        int count = ((cursor != null ? cursor.getCount() : 0) - currentIndex) - removedTracksCount;
        (cursor != null ? Integer.valueOf(cursor.getCount()) : "NULL").toString();
        return count;
    }

    private final HashMap<String, Object> mapFromPlayerQueueItem(PlayerQueueItem playerQueueItem, boolean shouldSendContainerId) {
        HashMap<String, Object> map = new HashMap<>();
        setMapKeyForPlayerQueueItemValue(map, "album-artist", playerQueueItem.getItem().getAlbumArtistName());
        setMapKeyForPlayerQueueItemValue(map, "artist-name", playerQueueItem.getItem().getArtistName());
        setMapKeyForPlayerQueueItemValue(map, "composer-name", playerQueueItem.getItem().getComposerName());
        setMapKeyForPlayerQueueItemValue(map, "duration", Long.valueOf(playerQueueItem.getItem().getDuration()));
        setMapKeyForPlayerQueueItemValue(map, "genre-name", playerQueueItem.getItem().getGenreName());
        if (playerQueueItem.getItem().getSubscriptionStoreId() == null) {
            String playbackStoreId = playerQueueItem.getItem().getPlaybackStoreId();
            l.f(playbackStoreId, "getPlaybackStoreId(...)");
            setMapKeyForPlayerQueueItemValue(map, "item-id", Long.valueOf(Long.parseLong(playbackStoreId)));
        } else {
            String subscriptionStoreId = playerQueueItem.getItem().getSubscriptionStoreId();
            l.d(subscriptionStoreId);
            setMapKeyForPlayerQueueItemValue(map, "item-id", Long.valueOf(Long.parseLong(subscriptionStoreId)));
        }
        setMapKeyForPlayerQueueItemValue(map, "name", playerQueueItem.getItem().getTitle());
        setMapKeyForPlayerQueueItemValue(map, "kind", PlaybackUtil.mediaItemTypeString(playerQueueItem.getItem().getType()));
        setMapKeyForPlayerQueueItemValue(map, "playlist-name", playerQueueItem.getItem().getStationProviderName());
        setMapKeyForPlayerQueueItemValue(map, "track-number", Integer.valueOf(playerQueueItem.getItem().getAlbumTrackNumber()));
        String containerId = this.configInformation.getContainerId();
        if (containerId != null && containerId.length() != 0 && shouldSendContainerId) {
            setMapKeyForPlayerQueueItemValue(map, "container-id", containerId);
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifySourceError(Exception e10) {
        Iterator<T> it = this.listeners.iterator();
        while (it.hasNext()) {
            ((RadioQueueSource.Listener) it.next()).onSourceError(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifySourceUpdate(List<StoreMediaItem> items) {
        Iterator<T> it = this.listeners.iterator();
        while (it.hasNext()) {
            ((RadioQueueSource.Listener) it.next()).onItemsFetched(items);
        }
    }

    private final void setMapKeyForPlayerQueueItemValue(HashMap<String, Object> entry, String key, Object value) {
        if (value != null) {
            entry.put(key, value);
        }
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource
    public void addListener(RadioQueueSource.Listener listener) {
        l.g(listener, "listener");
        this.listeners.add(listener);
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource
    public void fetchItemsIfNeeded() {
        this.backgroundExecutorService.submit(this.fetchTracksTask);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Type inference failed for: r12v24, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, bi.x] */
    public final Object fetchTracks(int i10, int i11, Continuation<? super List<StoreMediaItem>> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        F f10;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i12 = anonymousClass1.label;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i12 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objA = anonymousClass2.result;
        a aVar = a.COROUTINE_SUSPENDED;
        int i13 = anonymousClass2.label;
        if (i13 == 0) {
            r.b(objA);
            MediaPlayerContext mediaPlayerContext = this.configInformation.getMediaPlayerContext();
            String stationHash = this.configInformation.getStationHash();
            this.configInformation.getMinTracksToMaintain();
            String deviceForwarded = this.configInformation.getDeviceForwarded();
            f10 = new F();
            f10.f62969a = x.f36258a;
            if (!mediaPlayerContext.canMakeNetworkRequestWithCurrentConditions()) {
                return f10.f62969a;
            }
            BagConfig bagConfigB = C1151a.b();
            boolean z10 = false;
            if (bagConfigB == null) {
                throw new ErrorConditionException("Error fetching tracks - invalid request context or store configuration", 0, true);
            }
            String stationId = this.configInformation.getStationId();
            if (stationId != null) {
                stationHash = stationId;
            } else if (stationHash == null) {
                stationHash = "";
            }
            boolean zIsExplicitContentAllowed = MediaPlaybackPreferences.getInstance().isExplicitContentAllowed();
            bagConfigB.getRadioBaseUrl();
            if (this.configInformation.isMatch() && i10 == 1) {
                z10 = true;
            }
            boolean z11 = this.configInformation.isContinuePlayback() && i10 == 1;
            if (deviceForwarded == null || deviceForwarded.length() == 0) {
                this.configInformation.getInitialReasonType();
            }
            buildMapFromPlayerQueue(i10, this.configInformation.getRequestMaxQueueSize());
            String str = stationHash;
            b bVarE = v.e();
            boolean zIsPrivateListeningEnabled = MediaPlaybackPreferences.getInstance().isPrivateListeningEnabled();
            anonymousClass2.L$0 = this;
            anonymousClass2.L$1 = f10;
            anonymousClass2.label = 1;
            objA = Ib.d.a(bVarE, str, z10, i10, z11, zIsExplicitContentAllowed, zIsPrivateListeningEnabled, deviceForwarded, anonymousClass2);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            F f11 = (F) anonymousClass2.L$1;
            RadioQueueSourceImpl radioQueueSourceImpl = (RadioQueueSourceImpl) anonymousClass2.L$0;
            r.b(objA);
            f10 = f11;
            this = radioQueueSourceImpl;
        }
        RadioGetTracksResponse radioGetTracksResponse = (RadioGetTracksResponse) objA;
        Objects.toString(radioGetTracksResponse);
        synchronized (BaseRadioPlaybackQueueItemProvider.class) {
            ?? tracksResponse = this.responseParser.parseTracksResponse(radioGetTracksResponse);
            tracksResponse.size();
            if (this.configInformation.getCancellationContext().isCanceled()) {
                tracksResponse.size();
                return f10.f62969a;
            }
            f10.f62969a = tracksResponse;
            C1699g.d(f.f57341a, new RadioQueueSourceImpl$fetchTracks$2$1(tracksResponse, null));
            Unit unit = Unit.f62964a;
            return f10.f62969a;
        }
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource
    public boolean getDuplicatesAllowed() {
        return true;
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource
    public RadioQueueSource.SourceType getSourceType() {
        return RadioQueueSource.SourceType.LOCAL;
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource
    public void removeListener(RadioQueueSource.Listener listener) {
        l.g(listener, "listener");
        this.listeners.remove(listener);
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource
    public void release() {
    }
}
