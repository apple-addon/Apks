package com.apple.android.music.playback.queue.radio.source;

import android.util.Log;
import bi.C10085x;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.model.ErrorConditionException;
import com.apple.android.music.playback.model.HTTPErrorException;
import com.apple.android.music.playback.model.StoreMediaItem;
import com.apple.android.music.playback.player.MediaPlayerContext;
import com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.radio.parser.ResponseParser;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4101g;
import p625ei.C18311f;
import vi.InterfaceC23815d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001(B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0010H\u0016J\u0010\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0010H\u0016J\b\u0010\u0017\u001a\u00020\u0014H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u0014H\u0016J\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010 \u001a\u00020!J\u0016\u0010\"\u001a\u00020\u00142\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002J\u0014\u0010$\u001a\u00020\u00142\n\u0010%\u001a\u00060&j\u0002`'H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u00060\u0012R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, m26487d2 = {"Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;", "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;", "configInformation", "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;", "responseParser", "Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;", "backgroundExecutorService", "Ljava/util/concurrent/ExecutorService;", "<init>", "(Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$ConfigInformationProvider;Lcom/apple/android/music/playback/queue/radio/parser/ResponseParser;Ljava/util/concurrent/ExecutorService;)V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "listeners", "", "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;", "fetchTracksTask", "Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl$FetchTracksTask;", "addListener", "", "listener", "removeListener", "fetchItemsIfNeeded", "getDuplicatesAllowed", "", "getSourceType", "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;", "release", "fetchTracks", "", "Lcom/apple/android/music/playback/model/StoreMediaItem;", "reasonType", "", "notifySourceUpdate", "items", "notifySourceError", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "FetchTracksTask", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class NextTracksSourceImpl implements RadioQueueSource {
    private final String TAG;
    private final ExecutorService backgroundExecutorService;
    private final RadioQueueSource.ConfigInformationProvider configInformation;
    private final FetchTracksTask fetchTracksTask;
    private final Set<RadioQueueSource.Listener> listeners;
    private final ResponseParser responseParser;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl$FetchTracksTask;", "Ljava/lang/Runnable;", "<init>", "(Lcom/apple/android/music/playback/queue/radio/source/NextTracksSourceImpl;)V", "run", "", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public final class FetchTracksTask implements Runnable {
        public FetchTracksTask() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Exception e10;
            String unused = NextTracksSourceImpl.this.TAG;
            InterfaceC23815d interfaceC23815dMo26494b = C19965G.f64588a.mo26494b(FetchTracksTask.class);
            NextTracksSourceImpl nextTracksSourceImpl = NextTracksSourceImpl.this;
            synchronized (interfaceC23815dMo26494b) {
                int maxRetryCount = 0;
                e10 = null;
                while (nextTracksSourceImpl.configInformation.shouldFetchMoreTracks() && maxRetryCount < nextTracksSourceImpl.configInformation.getMaxRetryCount()) {
                    try {
                        try {
                            try {
                                List<StoreMediaItem> listFetchTracks = nextTracksSourceImpl.fetchTracks(nextTracksSourceImpl.configInformation.getReasonType());
                                String unused2 = nextTracksSourceImpl.TAG;
                                listFetchTracks.size();
                                String stationHash = nextTracksSourceImpl.responseParser.getStationHash();
                                if (stationHash != null && stationHash.length() != 0) {
                                    String unused3 = nextTracksSourceImpl.TAG;
                                    nextTracksSourceImpl.responseParser.getStationHash();
                                    Iterator it = nextTracksSourceImpl.listeners.iterator();
                                    while (it.hasNext()) {
                                        ((RadioQueueSource.Listener) it.next()).onStationHashChanged(nextTracksSourceImpl.responseParser.getStationHash());
                                    }
                                }
                                String stationId = nextTracksSourceImpl.responseParser.getStationId();
                                if (stationId != null && stationId.length() != 0) {
                                    String unused4 = nextTracksSourceImpl.TAG;
                                    nextTracksSourceImpl.responseParser.getStationId();
                                    Iterator it2 = nextTracksSourceImpl.listeners.iterator();
                                    while (it2.hasNext()) {
                                        ((RadioQueueSource.Listener) it2.next()).onStationIdChanged(nextTracksSourceImpl.responseParser.getStationId());
                                    }
                                }
                                if (!nextTracksSourceImpl.responseParser.getTrackInfoById().isEmpty()) {
                                    Iterator it3 = nextTracksSourceImpl.listeners.iterator();
                                    while (it3.hasNext()) {
                                        ((RadioQueueSource.Listener) it3.next()).onStationTrackInfoChanged(nextTracksSourceImpl.responseParser.getTrackInfoById());
                                    }
                                }
                                if (nextTracksSourceImpl.responseParser.getStreamItem() != null) {
                                    String unused5 = nextTracksSourceImpl.TAG;
                                    Objects.toString(nextTracksSourceImpl.responseParser.getStreamItem());
                                    Iterator it4 = nextTracksSourceImpl.listeners.iterator();
                                    while (it4.hasNext()) {
                                        ((RadioQueueSource.Listener) it4.next()).onRadioStreamItemChanged(nextTracksSourceImpl.responseParser.getStreamItem());
                                    }
                                }
                                if (!listFetchTracks.isEmpty()) {
                                    nextTracksSourceImpl.notifySourceUpdate(listFetchTracks);
                                }
                                e10 = null;
                            } catch (HTTPErrorException e11) {
                                String unused6 = nextTracksSourceImpl.TAG;
                                Log.getStackTraceString(e11);
                                e10 = e11;
                                maxRetryCount = nextTracksSourceImpl.configInformation.getMaxRetryCount();
                            }
                        } catch (ErrorConditionException e12) {
                            e10 = e12;
                            String unused7 = nextTracksSourceImpl.TAG;
                            Log.getStackTraceString(e10);
                        }
                        maxRetryCount++;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                Unit unit = Unit.f64582a;
            }
            if (e10 != null) {
                NextTracksSourceImpl.this.notifySourceError(e10);
            }
            if (NextTracksSourceImpl.this.configInformation.shouldFetchMoreTracks()) {
                return;
            }
            String unused8 = NextTracksSourceImpl.this.TAG;
            NextTracksSourceImpl.this.notifySourceUpdate(C10085x.f36819a);
        }
    }

    public NextTracksSourceImpl(RadioQueueSource.ConfigInformationProvider configInformation, ResponseParser responseParser, ExecutorService backgroundExecutorService) {
        C19981l.m26525g(configInformation, "configInformation");
        C19981l.m26525g(responseParser, "responseParser");
        C19981l.m26525g(backgroundExecutorService, "backgroundExecutorService");
        this.configInformation = configInformation;
        this.responseParser = responseParser;
        this.backgroundExecutorService = backgroundExecutorService;
        this.TAG = "NextTracksSourceImpl";
        this.listeners = new LinkedHashSet();
        this.fetchTracksTask = new FetchTracksTask();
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
        items.size();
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

    /* JADX WARN: Code duplicated, block: B:14:0x0046  */
    /* JADX WARN: Type inference failed for: r11v6, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r6v0, types: [T, java.lang.String] */
    public final List<StoreMediaItem> fetchTracks(int reasonType) throws IOException {
        boolean z10;
        RadioQueueSourceImpl.Companion companion = RadioQueueSourceImpl.INSTANCE;
        companion.getTAG();
        MediaPlayerContext mediaPlayerContext = this.configInformation.getMediaPlayerContext();
        this.configInformation.getStationHash();
        String deviceForwarded = this.configInformation.getDeviceForwarded();
        List<StoreMediaItem> list = C10085x.f36819a;
        if (!mediaPlayerContext.canMakeNetworkRequestWithCurrentConditions()) {
            companion.getTAG();
            return list;
        }
        C19981l.m26524f(mediaPlayerContext.getApplicationContext(), "getApplicationContext(...)");
        String stationId = this.configInformation.getStationId();
        if (stationId == null) {
            stationId = "";
        }
        ?? r10 = stationId;
        companion.getTAG();
        if (this.configInformation.isContinuePlayback()) {
            z10 = reasonType == 1;
        }
        boolean z11 = z10;
        C19964F c19964f = new C19964F();
        if ((deviceForwarded != null && deviceForwarded.length() != 0) || reasonType == 3) {
            c19964f.f64587a = 10;
            companion.getTAG();
            Objects.toString(c19964f.f64587a);
        }
        C19964F c19964f2 = new C19964F();
        c19964f2.f64587a = r10;
        MediaApiResponse mediaApiResponse = (MediaApiResponse) C4101g.m6222d(C18311f.f58862a, new NextTracksSourceImpl$fetchTracks$mediaApiResponse$1(z11, r10, c19964f2, c19964f, null));
        synchronized (BaseRadioPlaybackQueueItemProvider.class) {
            if (mediaApiResponse != null) {
                List<StoreMediaItem> tracksResponse = this.responseParser.parseTracksResponse(mediaApiResponse);
                if (this.configInformation.getCancellationContext().isCanceled()) {
                    companion.getTAG();
                    tracksResponse.size();
                    return list;
                }
                Unit unit = Unit.f64582a;
                list = tracksResponse;
            }
            return list;
        }
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource
    /* JADX INFO: renamed from: getDuplicatesAllowed */
    public boolean getAllowDuplicateItems() {
        return false;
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
