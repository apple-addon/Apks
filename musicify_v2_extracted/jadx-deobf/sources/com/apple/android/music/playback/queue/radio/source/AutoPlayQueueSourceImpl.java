package com.apple.android.music.playback.queue.radio.source;

import android.database.Cursor;
import android.util.Log;
import bi.C10085x;
import com.apple.android.music.mediaapi.models.AutoPlayRequestBody;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiAutoPlayResponse;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.model.ErrorConditionException;
import com.apple.android.music.playback.model.HTTPErrorException;
import com.apple.android.music.playback.model.PlayerMediaItem;
import com.apple.android.music.playback.model.PlayerQueueItem;
import com.apple.android.music.playback.model.StoreMediaItem;
import com.apple.android.music.playback.player.MediaPlayerContext;
import com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.PlaybackQueueManager;
import com.apple.android.music.playback.queue.radio.parser.ResponseParser;
import com.apple.android.music.profiles.BaseProfileEpoxyController;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19962D;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4101g;
import p625ei.C18311f;
import vi.InterfaceC23815d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 .2\u00020\u0001:\u0002./B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\fH\u0016J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\fH\u0016J\b\u0010\u0013\u001a\u00020\u0010H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0010H\u0016J\u0012\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J\u001e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010 \u001a\u00020\u001a2\b\b\u0002\u0010!\u001a\u00020\u001aJ\n\u0010\"\u001a\u0004\u0018\u00010#H\u0002J\u001c\u0010$\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020&0%2\u0006\u0010'\u001a\u00020\u001cH\u0002J\u0016\u0010(\u001a\u00020\u00102\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002J\u0014\u0010*\u001a\u00020\u00102\n\u0010+\u001a\u00060,j\u0002`-H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u00060\u000eR\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"}, m26487d2 = {"Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;", "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;", "configInformationProvider", "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;", "responseParser", "Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;", "backgroundExecutorService", "Ljava/util/concurrent/ExecutorService;", "<init>", "(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;Ljava/util/concurrent/ExecutorService;)V", "listeners", "", "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;", "fetchTracksTask", "Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl$FetchTracksTask;", "addListener", "", "listener", "removeListener", "fetchItemsIfNeeded", "getDuplicatesAllowed", "", "getSourceType", "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;", "release", "getRemainingTracksCount", "", "currentMediaItem", "Lcom/apple/android/music/playback/model/PlayerMediaItem;", "fetchTracks", "", "Lcom/apple/android/music/playback/model/StoreMediaItem;", "reasonType", "numItemsToFetch", "buildAutoplayRequestFromQueue", "Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;", "getDataFromItem", "Lkotlin/Pair;", "", "mediaItem", "notifySourceUpdate", "items", "notifySourceError", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Companion", "FetchTracksTask", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AutoPlayQueueSourceImpl implements RadioQueueSource {
    private static final int MAX_AUTO_PLAY_REQUEST_BODY_DATA = 10;
    private static final int MAX_AUTO_PLAY_RESPONSE_LIMIT = 10;
    private static final int MIN_ITEMS_TO_MAINTAIN = 3;
    private final ExecutorService backgroundExecutorService;
    private final RadioQueueSource.ConfigInformationProvider configInformationProvider;
    private final FetchTracksTask fetchTracksTask;
    private final Set<RadioQueueSource.Listener> listeners;
    private final ResponseParser responseParser;
    private static final String TAG = "AutoPlayQueueSourceImpl";

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl$FetchTracksTask;", "Ljava/lang/Runnable;", "<init>", "(Lcom/apple/android/music/playback/queue/radio/source/AutoPlayQueueSourceImpl;)V", "run", "", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public final class FetchTracksTask implements Runnable {
        public FetchTracksTask() {
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0030 A[Catch: all -> 0x0024, TryCatch #0 {all -> 0x0024, blocks: (B:4:0x000e, B:10:0x001f, B:17:0x003e, B:19:0x0048, B:21:0x006b, B:24:0x0072, B:25:0x0086, B:27:0x008c, B:32:0x00a4, B:34:0x00ae, B:37:0x00b5, B:38:0x00c9, B:40:0x00cf, B:41:0x00e1, B:43:0x00ef, B:44:0x00f9, B:46:0x00ff, B:47:0x0111, B:49:0x011b, B:50:0x0133, B:52:0x0139, B:53:0x014b, B:55:0x0154, B:59:0x0171, B:57:0x0159, B:58:0x016b, B:60:0x0174, B:13:0x0027, B:14:0x0030), top: B:69:0x000e, inners: #1, #2 }] */
        @Override // java.lang.Runnable
        public void run() {
            int minTracksToMaintain;
            int size;
            Exception e10;
            String unused = AutoPlayQueueSourceImpl.TAG;
            InterfaceC23815d interfaceC23815dMo26494b = C19965G.f64588a.mo26494b(FetchTracksTask.class);
            AutoPlayQueueSourceImpl autoPlayQueueSourceImpl = AutoPlayQueueSourceImpl.this;
            synchronized (interfaceC23815dMo26494b) {
                try {
                    int reasonType = autoPlayQueueSourceImpl.configInformationProvider.getReasonType();
                    if (reasonType == 1) {
                        minTracksToMaintain = autoPlayQueueSourceImpl.configInformationProvider.getMinTracksToMaintain();
                    } else if (reasonType == 3) {
                        minTracksToMaintain = autoPlayQueueSourceImpl.configInformationProvider.getNumTracksToFetch();
                    } else if (reasonType != 6) {
                        String unused2 = AutoPlayQueueSourceImpl.TAG;
                        minTracksToMaintain = -1;
                    } else {
                        minTracksToMaintain = autoPlayQueueSourceImpl.configInformationProvider.getMinTracksToMaintain();
                    }
                    size = 0;
                    int maxRetryCount = 0;
                    e10 = null;
                    while (size < minTracksToMaintain && maxRetryCount < autoPlayQueueSourceImpl.configInformationProvider.getMaxRetryCount()) {
                        try {
                            try {
                                List<StoreMediaItem> listFetchTracks = autoPlayQueueSourceImpl.fetchTracks(autoPlayQueueSourceImpl.configInformationProvider.getReasonType(), minTracksToMaintain - size);
                                size += listFetchTracks.size();
                                String unused3 = AutoPlayQueueSourceImpl.TAG;
                                listFetchTracks.size();
                                String stationHash = autoPlayQueueSourceImpl.responseParser.getStationHash();
                                if (stationHash != null && stationHash.length() != 0) {
                                    String unused4 = AutoPlayQueueSourceImpl.TAG;
                                    autoPlayQueueSourceImpl.responseParser.getStationHash();
                                    Iterator it = autoPlayQueueSourceImpl.listeners.iterator();
                                    while (it.hasNext()) {
                                        ((RadioQueueSource.Listener) it.next()).onStationHashChanged(autoPlayQueueSourceImpl.responseParser.getStationHash());
                                    }
                                }
                                String stationId = autoPlayQueueSourceImpl.responseParser.getStationId();
                                if (stationId != null && stationId.length() != 0) {
                                    String unused5 = AutoPlayQueueSourceImpl.TAG;
                                    autoPlayQueueSourceImpl.responseParser.getStationId();
                                    Iterator it2 = autoPlayQueueSourceImpl.listeners.iterator();
                                    while (it2.hasNext()) {
                                        ((RadioQueueSource.Listener) it2.next()).onStationIdChanged(autoPlayQueueSourceImpl.responseParser.getStationId());
                                    }
                                }
                                if (!autoPlayQueueSourceImpl.responseParser.getTrackInfoById().isEmpty()) {
                                    Iterator it3 = autoPlayQueueSourceImpl.listeners.iterator();
                                    while (it3.hasNext()) {
                                        ((RadioQueueSource.Listener) it3.next()).onStationTrackInfoChanged(autoPlayQueueSourceImpl.responseParser.getTrackInfoById());
                                    }
                                }
                                if (autoPlayQueueSourceImpl.responseParser.getStreamItem() != null) {
                                    String unused6 = AutoPlayQueueSourceImpl.TAG;
                                    Objects.toString(autoPlayQueueSourceImpl.responseParser.getStreamItem());
                                    Iterator it4 = autoPlayQueueSourceImpl.listeners.iterator();
                                    while (it4.hasNext()) {
                                        ((RadioQueueSource.Listener) it4.next()).onRadioStreamItemChanged(autoPlayQueueSourceImpl.responseParser.getStreamItem());
                                    }
                                }
                                if (!listFetchTracks.isEmpty()) {
                                    autoPlayQueueSourceImpl.notifySourceUpdate(listFetchTracks);
                                }
                                e10 = null;
                            } catch (HTTPErrorException e11) {
                                String unused7 = AutoPlayQueueSourceImpl.TAG;
                                Log.getStackTraceString(e11);
                                e10 = e11;
                                maxRetryCount = autoPlayQueueSourceImpl.configInformationProvider.getMaxRetryCount();
                            }
                        } catch (ErrorConditionException e12) {
                            e10 = e12;
                            String unused8 = AutoPlayQueueSourceImpl.TAG;
                            Log.getStackTraceString(e10);
                        }
                        maxRetryCount++;
                    }
                    Unit unit = Unit.f64582a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (e10 != null) {
                AutoPlayQueueSourceImpl.this.notifySourceError(e10);
            }
            if (size >= minTracksToMaintain) {
                String unused9 = AutoPlayQueueSourceImpl.TAG;
                AutoPlayQueueSourceImpl.this.notifySourceUpdate(C10085x.f36819a);
            }
        }
    }

    public AutoPlayQueueSourceImpl(RadioQueueSource.ConfigInformationProvider configInformationProvider, ResponseParser responseParser, ExecutorService backgroundExecutorService) {
        C19981l.m26525g(configInformationProvider, "configInformationProvider");
        C19981l.m26525g(responseParser, "responseParser");
        C19981l.m26525g(backgroundExecutorService, "backgroundExecutorService");
        this.configInformationProvider = configInformationProvider;
        this.responseParser = responseParser;
        this.backgroundExecutorService = backgroundExecutorService;
        this.listeners = new LinkedHashSet();
        this.fetchTracksTask = new FetchTracksTask();
    }

    private final AutoPlayRequestBody buildAutoplayRequestFromQueue() {
        String str;
        String strConcat;
        PlayerMediaItem item;
        PlaybackQueueManager playbackQueueManager = this.configInformationProvider.playbackQueueManager();
        int itemCount = playbackQueueManager.getItemCount();
        int i10 = itemCount - 1;
        int iMax = Math.max(0, itemCount - 10);
        if (iMax > i10) {
            return null;
        }
        AutoPlayRequestBody autoPlayRequestBody = null;
        while (true) {
            PlayerQueueItem itemAtIndex = playbackQueueManager.getItemAtIndex(i10);
            int containerTypeAtIndex = playbackQueueManager.getContainerTypeAtIndex(i10);
            long containerPersistentIdAtIndex = playbackQueueManager.getContainerPersistentIdAtIndex(i10);
            String containerStoreIdAtIndex = playbackQueueManager.getContainerStoreIdAtIndex(i10);
            String containerCloudLibraryUniversalId = playbackQueueManager.getContainerCloudLibraryUniversalId(i10);
            boolean z10 = (containerPersistentIdAtIndex == 0 || containerCloudLibraryUniversalId == null || containerCloudLibraryUniversalId.length() == 0) ? false : true;
            if (containerTypeAtIndex != 1) {
                str = containerTypeAtIndex != 2 ? null : "playlists";
            } else {
                str = Relationship.ALBUMS_RELATIONSHIP_KEY;
            }
            if (str != null) {
                strConcat = (z10 ? "library-" : "").concat(str);
            } else {
                strConcat = null;
            }
            if (z10) {
                containerStoreIdAtIndex = containerCloudLibraryUniversalId;
            }
            if (itemAtIndex != null && (item = itemAtIndex.getItem()) != null) {
                Pair<String, String> dataFromItem = getDataFromItem(item);
                String strComponent1 = dataFromItem.component1();
                String strComponent2 = dataFromItem.component2();
                if (autoPlayRequestBody != null) {
                    autoPlayRequestBody.addData(strComponent1, strComponent2, containerStoreIdAtIndex, strConcat);
                } else if (item.getType() != 2) {
                    autoPlayRequestBody = new AutoPlayRequestBody(strComponent1, strComponent2, containerStoreIdAtIndex, strConcat);
                }
            }
            if (i10 == iMax) {
                return autoPlayRequestBody;
            }
            i10--;
        }
    }

    public static /* synthetic */ List fetchTracks$default(AutoPlayQueueSourceImpl autoPlayQueueSourceImpl, int i10, int i11, int i12, Object obj) throws IOException {
        if ((i12 & 2) != 0) {
            i11 = -1;
        }
        return autoPlayQueueSourceImpl.fetchTracks(i10, i11);
    }

    private final Pair<String, String> getDataFromItem(PlayerMediaItem mediaItem) {
        if (mediaItem.getType() == 2) {
            return new Pair<>(mediaItem.getPlaybackStoreId(), BaseProfileEpoxyController.MUSIC_VIDEOS);
        }
        if (mediaItem.inLibrary()) {
            String cloudLibraryUniversalId = mediaItem.getCloudLibraryUniversalId();
            if (cloudLibraryUniversalId != null) {
                return new Pair<>(cloudLibraryUniversalId, "library-songs");
            }
            mediaItem.getTitle();
        }
        return new Pair<>(mediaItem.getPlaybackStoreId(), "songs");
    }

    private final int getRemainingTracksCount(PlayerMediaItem currentMediaItem) {
        int startItemIndex = this.configInformationProvider.getStartItemIndex();
        int currentIndex = this.configInformationProvider.getCurrentIndex();
        Cursor cursor = this.configInformationProvider.getCursor();
        int removedTracksCount = this.configInformationProvider.getRemovedTracksCount();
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

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource
    public void addListener(RadioQueueSource.Listener listener) {
        C19981l.m26525g(listener, "listener");
        this.listeners.add(listener);
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource
    public void fetchItemsIfNeeded() {
        this.backgroundExecutorService.submit(this.fetchTracksTask);
    }

    public final List<StoreMediaItem> fetchTracks(int reasonType, int numItemsToFetch) throws IOException {
        AutoPlayRequestBody autoPlayRequestBodyBuildAutoplayRequestFromQueue;
        MediaPlayerContext mediaPlayerContext = this.configInformationProvider.getMediaPlayerContext();
        this.configInformationProvider.getMinTracksToMaintain();
        String deviceForwarded = this.configInformationProvider.getDeviceForwarded();
        List<StoreMediaItem> list = C10085x.f36819a;
        if (mediaPlayerContext.canMakeNetworkRequestWithCurrentConditions()) {
            C19981l.m26524f(mediaPlayerContext.getApplicationContext(), "getApplicationContext(...)");
            PlaybackQueueManager playbackQueueManager = this.configInformationProvider.playbackQueueManager();
            PlayerQueueItem itemAtIndex = playbackQueueManager.getItemAtIndex(playbackQueueManager.getCurrentIndex());
            C19962D c19962d = new C19962D();
            c19962d.f64585a = -1;
            if (!(deviceForwarded == null || deviceForwarded.length() == 0) || this.configInformationProvider.getReasonType() == 6 || (this.configInformationProvider.getInitialReasonType() == 6 && this.configInformationProvider.getReasonType() == 3)) {
                getRemainingTracksCount(itemAtIndex != null ? itemAtIndex.getItem() : null);
                c19962d.f64585a = Integer.min(10, numItemsToFetch);
            }
            if (reasonType == 3) {
                String stationId = this.configInformationProvider.getStationId();
                if (stationId != null && stationId.length() != 0) {
                    MediaApiResponse mediaApiResponse = (MediaApiResponse) C4101g.m6222d(C18311f.f58862a, new AutoPlayQueueSourceImpl$fetchTracks$mediaApiResponse$1(stationId, c19962d, null));
                    if (mediaApiResponse != null) {
                        List<StoreMediaItem> tracksResponse = this.responseParser.parseTracksResponse(mediaApiResponse);
                        if (!this.configInformationProvider.getCancellationContext().isCanceled()) {
                            return tracksResponse;
                        }
                        tracksResponse.size();
                        return list;
                    }
                }
            } else if (reasonType == 6 && (autoPlayRequestBodyBuildAutoplayRequestFromQueue = buildAutoplayRequestFromQueue()) != null) {
                autoPlayRequestBodyBuildAutoplayRequestFromQueue.getData().size();
                MediaApiAutoPlayResponse mediaApiAutoPlayResponse = (MediaApiAutoPlayResponse) C4101g.m6222d(C18311f.f58862a, new AutoPlayQueueSourceImpl$fetchTracks$autoPlayResponse$1(autoPlayRequestBodyBuildAutoplayRequestFromQueue, c19962d, null));
                synchronized (BaseRadioPlaybackQueueItemProvider.class) {
                    if (mediaApiAutoPlayResponse != null) {
                        List<StoreMediaItem> tracksResponse2 = this.responseParser.parseTracksResponse(mediaApiAutoPlayResponse);
                        if (this.configInformationProvider.getCancellationContext().isCanceled()) {
                            tracksResponse2.size();
                            return list;
                        }
                        Unit unit = Unit.f64582a;
                        list = tracksResponse2;
                    }
                    return list;
                }
            }
        }
        return list;
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource
    /* JADX INFO: renamed from: getDuplicatesAllowed */
    public boolean getAllowDuplicateItems() {
        return true;
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource
    public RadioQueueSource.SourceType getSourceType() {
        return RadioQueueSource.SourceType.LOCAL;
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource
    public void removeListener(RadioQueueSource.Listener listener) {
        C19981l.m26525g(listener, "listener");
        this.listeners.remove(listener);
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource
    public void release() {
    }
}
