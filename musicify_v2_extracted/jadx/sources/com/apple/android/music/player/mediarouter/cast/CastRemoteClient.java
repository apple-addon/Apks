package com.apple.android.music.player.mediarouter.cast;

import D1.v;
import J4.P1;
import J4.Z0;
import Ve.F;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import android.os.RemoteException;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Range;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.data.emoji.db.entities.EmojiClass;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.model.RadioStation;
import com.apple.android.music.playback.model.PlayerQueueItem;
import com.apple.android.music.playback.queue.AutoPlayPlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.MediaQueueItemsFactory;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.PlaybackQueueManager;
import com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.radio.source.CastRadioQueueSource;
import com.apple.android.music.playback.reporting.PlayActivityEvent;
import com.apple.android.music.playback.reporting.PlayActivityEventBuilder;
import com.apple.android.music.playback.util.HandlerUtil;
import com.apple.android.music.storeapi.model.Account;
import com.apple.android.music.storeapi.model.AccountFlags;
import com.apple.android.music.utils.B0;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.cast.C4369c0;
import com.google.android.gms.internal.cast.C4385e0;
import com.google.android.gms.internal.cast.C4393f0;
import com.google.android.gms.internal.cast.C4401g0;
import com.google.android.gms.internal.cast.C4498s2;
import gk.B;
import gk.l;
import gk.m;
import gk.y;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import p038be.C3116e;
import p038be.C3121j;
import p038be.C3124m;
import p038be.C3125n;
import p038be.C3126o;
import p038be.C3127p;
import p038be.Q;
import p060ce.C3202b;
import p060ce.C3205e;
import p082de.C4925d;
import p082de.C4929h;
import p082de.C4933l;
import p082de.C4934m;
import p082de.C4935n;
import p082de.C4936o;
import p082de.C4939s;
import p082de.C4940t;
import p082de.C4941u;
import p082de.X;
import p146ge.C5001j;
import p146ge.K;
import p202ja.C5143u0;
import p227ke.c;
import p227ke.k;
import p245le.AbstractC5411p;
import p245le.C5410o;
import p245le.InterfaceC5409n;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class CastRemoteClient implements C3116e.d, Handler.Callback, CastRemoteQueueLoader.Listener {
    private static final String ANDROID_ID = "ANDROID_ID";
    private static final String ASSISTANT_DEVICE_ID = "ASSISTANT";
    private static final String BAG_KEY = "bag";
    private static final String CONTINUOUS_PLAYBACK_KEY = "continuousPlayback";
    public static final String COUNTRY_CODE_KEY = "countrycode";
    public static final String DEVELOPER_KEY_KEY = "developerKey";
    private static final int ERROR_INVALID_CAST_SESSION = 1;
    private static final int ERROR_INVALID_RADIO_URL = 2;
    private static final String FEATURE_NAME_KEY = "feature-name";
    private static final int INVALID_ITEM = -1;
    private static final String LOCAL_QUEUE_ITEM_ID = "localQueueItemId";
    private static final String LOCAL_QUEUE_UUID = "localQueueUUID";
    private static final String LYRICS_DISPLAYED_KEY = "displayed";
    private static final String LYRICS_KEY = "lyrics";
    private static final String LYRICS_LANG_KEY = "lyricsLang";
    private static final String LYRICS_POSITION_KEY = "position";
    private static final long MAX_DELTA_IN_MSEC = 2000;
    private static final String MESSAGE_BAG_DEVICE_LANG_KEY = "deviceLang";
    private static final int MESSAGE_CLEAR_REMOTE_QUEUE = 51;
    private static final int MESSAGE_CONTINUOUS_PLAYBACK = 44;
    private static final int MESSAGE_LYRICS_DISPLAY = 43;
    private static final int MESSAGE_MOVE_ITEM_IN_REMOTE_QUEUE = 53;
    private static final String MESSAGE_NAMESPACE = "urn:x-cast:applemusic";
    private static final String MESSAGE_NAMESPACE_KEY = "namespace_key";
    private static final int MESSAGE_PAUSE = 32;
    private static final int MESSAGE_PLAY = 31;
    private static final int MESSAGE_RECEIVED_CUSTOM_MESSAGE = 42;
    private static final int MESSAGE_REMOVE_ITEM_FROM_REMOTE_QUEUE = 52;
    private static final int MESSAGE_REPEAT_MODE = 39;
    private static final int MESSAGE_SEEK = 38;
    private static final int MESSAGE_SEND_BAG = 41;
    private static final int MESSAGE_SKIP_TO_ITEM_AT_INDEX = 37;
    private static final int MESSAGE_SKIP_TO_NEXT = 34;
    private static final int MESSAGE_SKIP_TO_PREV = 35;
    private static final int MESSAGE_STOP = 33;
    private static final String MK_EXPIRED_TOKEN = "MK_EXPIRED_TOKEN";
    private static final String MK_INSTANCE_ERROR = "MK_INSTANCE_ERROR";
    private static final String MK_LICENSE_ISSUE = "MK_LICENSE_ISSUE";
    public static final String MUSIC_USER_TOKEN_KEY = "musicUserToken";
    private static final String PLAYBACK_USE_LISTENING_HISTORY = "useListeningHistory";
    private static final String PLAYLIST_CLOUD_UNIVERSAL_ID_KEY = "universal-library-id";
    private static final String PLAYLIST_GLOBAL_ID_KEY = "playlist-global-id";
    private static final String PLAYLIST_VERSION_HASH_KEY = "playlist-version-hash";
    private static final String PLAY_MODE_KEY = "play-mode";
    public static final String QA_ENABLED_KEY = "isQA";
    private static final String QUEUE_UUID_KEY = "queue-uuid";
    private static final String RADIO_STATION_HASH_KEY = "station-hash";
    private static final String RADIO_STATION_ID_KEY = "radio-station-id";
    private static final String RECO_DATA_KEY = "reco-data";
    private static final String SHUFFLE_MODE_OFF = "shuffleOff";
    private static final String SHUFFLE_MODE_ON = "shuffleOn";
    public static final String STOREFRONT_KEY = "storefront";
    private static final String TAG = "CastRemoteClient";
    private static final String TRACK_INFO_KEY = "track-info";
    private static final int UPDATE_PROGRESS_IN_MILIS = 500;
    private static final Range<Float> VOLUME_RANGE = new Range<>(Float.valueOf(0.0f), Float.valueOf(1.0f));
    private JSONObject bagInfo;
    private final CastErrorHandler castErrorHandler;
    private CastLocalClient castLocalClient;
    private C3205e castSession;
    private Context context;
    private final MusicTokenProvider musicTokenProvider;
    private CastRemoteQueueLoader queueLoader;
    private boolean seekInProgress;
    private float castVolume = 0.0f;
    private boolean castIsMuted = false;
    private C4929h.a remoteMediaClientCallback = new C4929h.a() { // from class: com.apple.android.music.player.mediarouter.cast.CastRemoteClient.1
        @Override // p082de.C4929h.a
        public void onAdBreakStatusUpdated() {
            super.onAdBreakStatusUpdated();
            String str = CastRemoteClient.MUSIC_USER_TOKEN_KEY;
        }

        @Override // p082de.C4929h.a
        public void onMetadataUpdated() {
            int iIndexOfId;
            long j10;
            super.onMetadataUpdated();
            if (CastRemoteClient.this.isCastValid()) {
                C4929h c4929hK = CastRemoteClient.this.castSession.k();
                c4929hK.g();
                C3125n c3125nC = c4929hK.c();
                if (c3125nC != null) {
                    JSONObject jSONObject = c3125nC.f36049j;
                    int i10 = c3125nC.f36042b;
                    if (jSONObject != null) {
                        j10 = Long.parseLong(jSONObject.optString(CastRemoteClient.LOCAL_QUEUE_ITEM_ID, "-1"));
                        jSONObject.optString(CastRemoteClient.LOCAL_QUEUE_UUID, "");
                        iIndexOfId = CastRemoteClient.this.castLocalClient.getPlaybackQueueManager().indexOfId(j10);
                    } else {
                        C4925d c4925dF = c4929hK.f();
                        c4925dF.getClass();
                        C5538m.d("Must be called from the main thread.");
                        iIndexOfId = c4925dF.f56783e.get(i10, -1);
                        j10 = -1;
                    }
                    int unused = CastRemoteClient.this.currentQueueIndex;
                    Long.toHexString(j10);
                    boolean unused2 = CastRemoteClient.this.forceMetadataUpdate;
                    if ((iIndexOfId == -1 || CastRemoteClient.this.currentQueueIndex == iIndexOfId) && !CastRemoteClient.this.forceMetadataUpdate) {
                        int unused3 = CastRemoteClient.this.currentQueueIndex;
                        return;
                    }
                    if (c3125nC.f36041a != null) {
                        int unused4 = CastRemoteClient.this.currentQueueIndex;
                        int i11 = CastRemoteClient.this.forceMetadataUpdate ? -1 : CastRemoteClient.this.currentQueueIndex;
                        CastRemoteClient.this.currentQueueIndex = iIndexOfId;
                        CastRemoteClient.this.currentPlaybackPosition = 0L;
                        CastRemoteClient.this.castLocalClient.notifyCurrentItemChanged(i11, CastRemoteClient.this.currentQueueIndex);
                        CastRemoteClient.this.forceMetadataUpdate = false;
                    }
                }
            }
        }

        @Override // p082de.C4929h.a
        public void onPreloadStatusUpdated() {
            MediaInfo mediaInfo;
            super.onPreloadStatusUpdated();
            if (CastRemoteClient.this.isCastValid()) {
                C4929h c4929hK = CastRemoteClient.this.castSession.k();
                c4929hK.getClass();
                C5538m.d("Must be called from the main thread.");
                C3127p c3127pG = c4929hK.g();
                C3125n c3125nA0 = c3127pG == null ? null : c3127pG.a0(c3127pG.f36076y);
                if (c3125nA0 == null || (mediaInfo = c3125nA0.f36041a) == null) {
                    return;
                }
                long j10 = mediaInfo.f52776e;
            }
        }

        @Override // p082de.C4929h.a
        public void onQueueStatusUpdated() {
            super.onQueueStatusUpdated();
            if (CastRemoteClient.this.isCastValid()) {
                C4929h c4929hK = CastRemoteClient.this.castSession.k();
                C4925d c4925dF = c4929hK.f();
                if (c4925dF != null) {
                    c4925dF.b();
                }
                c4929hK.g();
            }
        }

        @Override // p082de.C4929h.a
        public void onSendingRemoteMediaRequest() {
            super.onSendingRemoteMediaRequest();
            String str = CastRemoteClient.MUSIC_USER_TOKEN_KEY;
        }

        @Override // p082de.C4929h.a
        public void onStatusUpdated() {
            C4929h c4929hK;
            C3127p c3127pG;
            super.onStatusUpdated();
            if (!CastRemoteClient.this.isCastValid() || (c3127pG = (c4929hK = CastRemoteClient.this.castSession.k()).g()) == null) {
                return;
            }
            int i10 = c4929hK.g().f36069e;
            int i11 = c3127pG.f36069e;
            int i12 = c3127pG.f36067c;
            int unused = CastRemoteClient.this.currentQueueIndex;
            int unused2 = CastRemoteClient.this.queueEndIndex;
            if (i11 == 1 && c3127pG.f36070f == 3) {
                CastRemoteClient.this.handleCastPlaybackState(5);
            } else {
                CastRemoteClient.this.handleCastPlaybackState(i11);
            }
            PlaybackQueueManager playbackQueueManager = CastRemoteClient.this.castLocalClient.getPlaybackQueueManager();
            boolean z10 = (CastRemoteClient.this.currentQueueIndex == playbackQueueManager.getItemCount() - 1 && CastRemoteClient.this.queueEndIndex == -1) || CastRemoteClient.this.currentQueueIndex == CastRemoteClient.this.queueEndIndex;
            if (i10 == 1 && i12 == 0 && c3127pG.f36071g == 0 && z10 && !CastRemoteClient.this.mediaQueueLoadInProgress) {
                playbackQueueManager.setCurrentIndex(0);
                CastRemoteClient.this.startPlaybackPosition = 0L;
                CastRemoteClient.this.playWhenReady = false;
                CastRemoteClient castRemoteClient = CastRemoteClient.this;
                castRemoteClient.loadMediaQueueItems(castRemoteClient.castItemProducer.createMediaQueueItems(CastRemoteClient.this.castLocalClient.getPlaybackQueueManager(), CastRemoteClient.this.startPlaybackPosition, CastRemoteClient.this.playWhenReady));
            }
            if (CastRemoteClient.this.startPlaybackPosition == 0 || i10 != 2) {
                return;
            }
            CastRemoteClient.this.startPlaybackPosition = 0L;
        }
    };
    private C4929h.d progressListener = new C4929h.d() { // from class: com.apple.android.music.player.mediarouter.cast.d
        @Override // p082de.C4929h.d
        public final void a(long j10, long j11) {
            this.f47019a.lambda$new$0(j10, j11);
        }
    };
    private final C3116e.c castVolumeListener = new C3116e.c() { // from class: com.apple.android.music.player.mediarouter.cast.CastRemoteClient.2
        @Override // p038be.C3116e.c
        public void onVolumeChanged() {
            String str = CastRemoteClient.MUSIC_USER_TOKEN_KEY;
            CastRemoteClient.this.updateCastVolumeFromSession();
        }
    };
    private final Handler mainHandler = new Handler(Looper.getMainLooper(), this);
    private int currentPlaybackState = 0;
    private int repeatMode = 0;
    private int shuffleMode = -1;
    private boolean isBuffering = false;
    private int queueStartIndex = 0;
    private int queueEndIndex = -1;
    private int currentQueueIndex = 0;
    private boolean forceMetadataUpdate = false;
    private int queueSize = 0;
    private boolean canSeek = true;
    private long currentPlaybackPosition = 0;
    private long startPlaybackPosition = 0;
    private boolean playWhenReady = false;
    private boolean isMessageChannelReady = false;
    private boolean wasInitialRemoteStatusUpdated = false;
    private boolean wasInitialRemoteQueueLoaded = false;
    private boolean mediaQueueLoadInProgress = false;
    private boolean queueOverwriteInProgress = false;
    private MediaQueueItemsFactory castItemProducer = new MediaQueueItemsFactory(getAndroidID());
    private String deviceSessionId = "";
    private UUID remoteQueueUUID = null;
    private AtomicBoolean remoteAutoplayProviderAdded = new AtomicBoolean(false);

    public CastRemoteClient(Context context, JSONObject jSONObject, CastLocalClient castLocalClient, CastErrorHandler castErrorHandler, MusicTokenProvider musicTokenProvider) {
        this.context = context;
        this.bagInfo = jSONObject;
        this.castLocalClient = castLocalClient;
        this.castErrorHandler = castErrorHandler;
        this.musicTokenProvider = musicTokenProvider;
        if (createCastSession()) {
            sendBag();
        }
    }

    private void addMediaQueueItems(MediaQueueItemsFactory.MediaQueueItems mediaQueueItems) {
        this.mainHandler.post(new A3.i(this, 1, mediaQueueItems));
    }

    private void appendContinuousProviderFromRemoteQueue() {
        if (this.remoteAutoplayProviderAdded.get()) {
            return;
        }
        PlayerQueueItem itemAtIndex = this.castLocalClient.getPlaybackQueueManager().getItemAtIndex(this.currentQueueIndex);
        if (itemAtIndex == null || !itemAtIndex.getItem().isFromContinuousPlayback()) {
            this.castLocalClient.restoreFromRemoteQueue(new AutoPlayPlaybackQueueItemProvider.Builder().setInsertionNotificationMode(0).radioQueueSource(new CastRadioQueueSource(this.queueLoader)).build());
            this.remoteAutoplayProviderAdded.set(true);
        }
    }

    private void appendLocalQueueData(PlaybackQueueManager playbackQueueManager, PlayActivityEvent playActivityEvent, JSONObject jSONObject) {
        try {
            UUID queueUUID = playbackQueueManager.getQueueUUID();
            jSONObject.put(QUEUE_UUID_KEY, queueUUID != null ? queueUUID.toString() : "");
            String featureName = playActivityEvent.getFeatureName();
            if (featureName != null) {
                jSONObject.put(FEATURE_NAME_KEY, featureName);
            }
            Map<String, Integer> playMode = playActivityEvent.getPlayMode();
            if (playMode != null) {
                jSONObject.put(PLAY_MODE_KEY, playMode);
            }
            String playlistCloudLibraryUniversalId = playActivityEvent.getPlaylistCloudLibraryUniversalId();
            if (playlistCloudLibraryUniversalId != null) {
                jSONObject.put(PLAYLIST_CLOUD_UNIVERSAL_ID_KEY, playlistCloudLibraryUniversalId);
            }
            String playlistGlobalId = playActivityEvent.getPlaylistGlobalId();
            if (playlistGlobalId != null) {
                jSONObject.put(PLAYLIST_GLOBAL_ID_KEY, playlistGlobalId);
            }
            String playlistVersionHash = playActivityEvent.getPlaylistVersionHash();
            if (!TextUtils.isEmpty(playlistVersionHash)) {
                jSONObject.put(PLAYLIST_VERSION_HASH_KEY, playlistVersionHash);
            }
            String recommendationId = playActivityEvent.getRecommendationId();
            if (!TextUtils.isEmpty(recommendationId) && featureName != null && featureName.startsWith("home")) {
                jSONObject.put(RECO_DATA_KEY, recommendationId);
            }
            Map<?, ?> trackInfo = playActivityEvent.getTrackInfo();
            if (trackInfo != null) {
                jSONObject.put("track-info", trackInfo);
            }
        } catch (JSONException unused) {
        }
    }

    private void appendRadioQueueData(PlayActivityEvent playActivityEvent, JSONObject jSONObject) {
        try {
            String stationId = playActivityEvent.getStationId();
            if (stationId != null) {
                jSONObject.put("radio-station-id", stationId);
            }
            String stationHash = playActivityEvent.getStationHash();
            if (stationHash != null) {
                jSONObject.put("station-hash", stationHash);
            }
        } catch (JSONException unused) {
        }
    }

    private JSONObject composeMediaQueueData(PlaybackQueueManager playbackQueueManager, int i10) {
        JSONObject jSONObject = new JSONObject();
        PlayActivityEventBuilder playActivityEventBuilder = new PlayActivityEventBuilder();
        playbackQueueManager.populatePlayActivityEventForIndex(playActivityEventBuilder, i10);
        PlayerQueueItem itemAtIndex = playbackQueueManager.getItemAtIndex(i10);
        if (itemAtIndex != null && itemAtIndex.getItem().isLiveRadio()) {
            playActivityEventBuilder.setPlayModeForContinuousPlayback(3);
        }
        PlayActivityEvent playActivityEventBuild = playActivityEventBuilder.build();
        appendLocalQueueData(playbackQueueManager, playActivityEventBuild, jSONObject);
        if (isRadioQueue(playbackQueueManager, i10)) {
            appendRadioQueueData(playActivityEventBuild, jSONObject);
        }
        return jSONObject;
    }

    private int convertToCastRepeatMode(int i10) {
        if (i10 != 1) {
            return i10 != 2 ? 0 : 1;
        }
        return 2;
    }

    private static int convertToPlaybackState(int i10) {
        if (i10 != 2) {
            return i10 != 3 ? 0 : 2;
        }
        return 1;
    }

    private boolean createCastSession() {
        try {
            if (this.castSession == null) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                Context contextA = AppleMusicApplication.a.a();
                C3205e c3205eC = C3202b.e(contextA).c().c();
                this.castSession = c3205eC;
                if (c3205eC == null) {
                    C3202b.e(contextA).c().b(true);
                    this.castLocalClient.notifyError(1, contextA.getResources().getString(R.string.network_error_title));
                    return false;
                }
                C5538m.d("Must be called from the main thread.");
                Q q2 = c3205eC.f37264i;
                if (q2 != null && q2.j()) {
                    q2.m(MESSAGE_NAMESPACE, this);
                }
                C3205e c3205e = this.castSession;
                C3116e.c cVar = this.castVolumeListener;
                c3205e.getClass();
                C5538m.d("Must be called from the main thread.");
                if (cVar != null) {
                    c3205e.f37259d.add(cVar);
                }
                updateCastVolumeFromSession();
                C4929h c4929hK = this.castSession.k();
                c4929hK.t(this.remoteMediaClientCallback);
                c4929hK.a(this.progressListener);
                if (c4929hK.f() == null) {
                    throw new AssertionError("Invalid MediaQueue");
                }
                CastRemoteQueueLoader castRemoteQueueLoader = new CastRemoteQueueLoader(c4929hK.f());
                this.queueLoader = castRemoteQueueLoader;
                castRemoteQueueLoader.addListener(this);
                return true;
            }
        } catch (IOException unused) {
        }
        return true;
    }

    private C3121j createMediaLoadRequest(C3125n[] c3125nArr, int i10, int i11, long j10, boolean z10, JSONObject jSONObject) {
        C3124m c3124m = new C3124m();
        c3124m.b0();
        List listAsList = Arrays.asList(c3125nArr);
        c3124m.f36035g = listAsList == null ? null : new ArrayList(listAsList);
        c3124m.f36036h = i10;
        c3124m.f36037j = j10;
        c3124m.f36034f = i11;
        C3124m c3124m2 = new C3124m();
        c3124m2.f36029a = c3124m.f36029a;
        c3124m2.f36030b = c3124m.f36030b;
        c3124m2.f36031c = c3124m.f36031c;
        c3124m2.f36032d = c3124m.f36032d;
        c3124m2.f36033e = c3124m.f36033e;
        c3124m2.f36034f = c3124m.f36034f;
        c3124m2.f36035g = c3124m.f36035g;
        c3124m2.f36036h = c3124m.f36036h;
        c3124m2.f36037j = c3124m.f36037j;
        c3124m2.f36038k = c3124m.f36038k;
        return new C3121j(null, c3124m2, Boolean.valueOf(z10), j10, 1.0d, null, jSONObject, null, null, null, null, 0L);
    }

    private CollectionItemView[] filterItemsByContinuousPlayback(CollectionItemView[] collectionItemViewArr, boolean z10) {
        ArrayList arrayList = new ArrayList();
        for (CollectionItemView collectionItemView : collectionItemViewArr) {
            if ((collectionItemView instanceof PlaybackItem) && ((PlaybackItem) collectionItemView).isContinuousPlayback() == z10) {
                arrayList.add(collectionItemView);
            }
        }
        return (CollectionItemView[]) arrayList.toArray(new CollectionItemView[0]);
    }

    private CollectionItemView[] getAutoplayItems(CollectionItemView[] collectionItemViewArr) {
        return filterItemsByContinuousPlayback(collectionItemViewArr, true);
    }

    private CollectionItemView[] getNonAutoplayItems(CollectionItemView[] collectionItemViewArr) {
        return filterItemsByContinuousPlayback(collectionItemViewArr, false);
    }

    private String getRemoteAndroidID(C4929h c4929h) {
        JSONObject jSONObject;
        C3125n c3125nC = c4929h.c();
        if (c3125nC == null || (jSONObject = c3125nC.f36049j) == null || !jSONObject.has(ANDROID_ID)) {
            return null;
        }
        try {
            return jSONObject.getString(ANDROID_ID);
        } catch (IllegalArgumentException e10) {
            e10.printStackTrace();
            return null;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    private UUID getRemoteQueueUUID(C4929h c4929h) {
        JSONObject jSONObject;
        C3125n c3125nC = c4929h.c();
        if (c3125nC == null || (jSONObject = c3125nC.f36049j) == null || !jSONObject.has(LOCAL_QUEUE_UUID)) {
            return null;
        }
        try {
            String string = jSONObject.getString(LOCAL_QUEUE_UUID);
            if (string.isEmpty()) {
                return null;
            }
            return UUID.fromString(string);
        } catch (IllegalArgumentException e10) {
            e10.printStackTrace();
            return null;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    private static String getShuffleModeValue(int i10) {
        return i10 != 1 ? SHUFFLE_MODE_OFF : SHUFFLE_MODE_ON;
    }

    private void handleAutoplayDisabled() {
        this.castLocalClient.getPlaybackQueueManager().getCurrentIndex();
        this.currentQueueIndex = this.castLocalClient.getPlaybackQueueManager().getCurrentIndex();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleCastPlaybackState(int i10) {
        if (i10 == 4) {
            setBuffering(true);
            this.castLocalClient.notifyBuffering();
        } else {
            if (i10 == 5) {
                if (isBuffering()) {
                    setBuffering(false);
                    this.castLocalClient.notifyBuffering();
                    return;
                }
                return;
            }
            if (isBuffering()) {
                setBuffering(false);
                this.castLocalClient.notifyBuffering();
            }
            setPlaybackState(convertToPlaybackState(i10));
        }
    }

    private boolean isCastReady() {
        boolean z10 = isCastValid() && this.isMessageChannelReady && this.wasInitialRemoteStatusUpdated;
        if (!z10) {
            getAndroidID();
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isCastValid() {
        C3205e c3205e;
        C3205e c3205e2 = this.castSession;
        boolean z10 = c3205e2 != null && c3205e2.c();
        if (!z10 && (c3205e = this.castSession) != null) {
            c3205e.c();
        }
        return z10;
    }

    private boolean isHlsLiveRadio() {
        return this.castLocalClient.isLiveStreaming();
    }

    private boolean isLocalDeviceQueue() {
        return this.deviceSessionId != null && getAndroidID().equalsIgnoreCase(this.deviceSessionId);
    }

    private boolean isRadioQueue(PlaybackQueueManager playbackQueueManager, int i10) {
        if (playbackQueueManager.getItemCount() <= 0) {
            return false;
        }
        int containerTypeAtIndex = playbackQueueManager.getContainerTypeAtIndex(i10);
        return containerTypeAtIndex == 3 || containerTypeAtIndex == 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addMediaQueueItems$4(MediaQueueItemsFactory.MediaQueueItems mediaQueueItems) {
        addMediaQueueItems(mediaQueueItems.getPlaybackQueueManager(), mediaQueueItems.getItems(), mediaQueueItems.getStartQueueIndex());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadMediaQueueItems$2(MediaQueueItemsFactory.MediaQueueItems mediaQueueItems) {
        if (mediaQueueItems == null || mediaQueueItems.getItems() == null) {
            return;
        }
        loadMediaQueueItems(mediaQueueItems.getPlaybackQueueManager(), mediaQueueItems.getItems(), mediaQueueItems.getStartQueueIndex(), mediaQueueItems.getPlaybackQueueManager().getCurrentIndex(), mediaQueueItems.getStartPlaybackPosition(), mediaQueueItems.getPlayWhenReady());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadMediaQueueItems$3(C4929h.c cVar) {
        this.seekInProgress = false;
        cVar.d().a0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(long j10, long j11) {
        if (this.seekInProgress) {
            return;
        }
        long j12 = this.currentPlaybackPosition;
        if (j10 != j12) {
            if (Math.abs(j10 - j12) > 2000) {
                this.castLocalClient.notifyPlaybackStatusUpdated();
            }
            this.currentPlaybackPosition = j10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$renewCastToken$1(JSONObject jSONObject) throws Throwable {
        if (jSONObject == null) {
            stop();
        } else {
            this.bagInfo = jSONObject;
            sendBag();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$replaceRemoteQueue$5(long j10, boolean z10, PlaybackQueueManager playbackQueueManager) {
        this.queueOverwriteInProgress = false;
        this.deviceSessionId = getAndroidID();
        UUID queueUUID = playbackQueueManager.getQueueUUID();
        if (this.wasInitialRemoteQueueLoaded && !queueUUID.equals(this.remoteQueueUUID)) {
            this.currentPlaybackPosition = 0L;
            this.currentQueueIndex = 0;
            this.queueEndIndex = -1;
            this.remoteQueueUUID = queueUUID;
        }
        if (isCastReady()) {
            if (isHlsLiveRadio()) {
                loadHlsRadioStation();
            } else {
                loadMediaQueueItems(this.castItemProducer.createMediaQueueItems(playbackQueueManager, j10, z10));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$seekToPositionInternal$6(long j10, C4929h.c cVar) {
        cVar.d().a0();
        this.seekInProgress = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updatePlaybackState$7() {
        handleCastPlaybackState(this.castSession.k().h());
    }

    private void loadHlsRadioStation() {
        PlaybackQueueManager playbackQueueManager = this.castLocalClient.getPlaybackQueueManager();
        PlayerQueueItem itemAtIndex = playbackQueueManager.getItemAtIndex(0);
        PlayActivityEventBuilder playActivityEventBuilder = new PlayActivityEventBuilder();
        playActivityEventBuilder.eventType(1);
        playbackQueueManager.populatePlayActivityEventForIndex(playActivityEventBuilder, 0);
        if (itemAtIndex.getItem().isLiveRadio()) {
            playActivityEventBuilder.setPlayModeForContinuousPlayback(3);
        }
        MediaInfo itemMediaInfo = this.castItemProducer.getItemMediaInfo(playbackQueueManager, itemAtIndex.getItem(), playActivityEventBuilder.build(), 0);
        if (itemMediaInfo != null) {
            this.castSession.k().q(new C3121j(itemMediaInfo, null, Boolean.TRUE, -1L, 1.0d, null, null, null, null, null, null, 0L));
        } else {
            CastLocalClient castLocalClient = this.castLocalClient;
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            castLocalClient.notifyError(2, AppleMusicApplication.a.a().getResources().getString(R.string.chromecast_cant_play_item_liveradio));
        }
    }

    private PlaybackQueueItemProvider makeBaseItemProviderFromRemoteQueue(CollectionItemView collectionItemView, CollectionItemView[] collectionItemViewArr) {
        return collectionItemView instanceof RadioStation ? new RadioPlaybackQueueItemProvider.Builder().sourceItem(collectionItemView).setInsertionNotificationMode(0).radioQueueSource(new CastRadioQueueSource(this.queueLoader)).build() : new ItemListPlaybackQueueItemProvider.Builder().dataSource(new CastItemsDataSource(collectionItemViewArr), null).setInsertionNotificationMode(0).build();
    }

    private void moveItemInRemoteQueueInternal(int i10, int i11) {
        C4925d c4925dF;
        int iD;
        C4929h c4929hK = this.castSession.k();
        if (c4929hK == null || (c4925dF = c4929hK.f()) == null || (iD = c4925dF.d(i10)) == -1) {
            return;
        }
        C5538m.d("Must be called from the main thread.");
        if (c4929hK.B()) {
            C4929h.D(new C4936o(c4929hK, iD, i11));
        } else {
            C4929h.A();
        }
    }

    private void onMessageReceivedInternal(String str) {
        y yVarK;
        l lVarD;
        if (str != null) {
            try {
                yVarK = m.k(B0.f51059a.e(str));
            } catch (Exception unused) {
                yVarK = null;
            }
            if (yVarK != null) {
                try {
                    l lVarD2 = yVarK.d("localQueueItemIndex");
                    l lVarD3 = yVarK.d(LOCAL_QUEUE_ITEM_ID);
                    l lVarD4 = yVarK.d("queueSize");
                    l lVarD5 = yVarK.d("currentIndex");
                    yVarK.d(EmojiClass.COLUMN_EMOJI_STATUS);
                    if (!this.wasInitialRemoteStatusUpdated) {
                        l lVarD6 = yVarK.d(ANDROID_ID);
                        String androidID = getAndroidID();
                        if (lVarD6 != null) {
                            B b10 = lVarD6 instanceof B ? (B) lVarD6 : null;
                            String strG = b10 != null ? m.g(b10) : null;
                            if (strG.equalsIgnoreCase(ASSISTANT_DEVICE_ID)) {
                                this.queueOverwriteInProgress = true;
                                this.deviceSessionId = strG;
                                this.queueStartIndex = 0;
                                if (lVarD4 != null) {
                                    this.queueEndIndex = B0.j(lVarD4).intValue() - 1;
                                }
                                if (lVarD5 != null) {
                                    this.currentQueueIndex = B0.j(lVarD5).intValue();
                                }
                                this.queueLoader.reset();
                                this.queueLoader.startLoading();
                            } else if (strG.equalsIgnoreCase(androidID)) {
                                this.deviceSessionId = androidID;
                                this.castLocalClient.notifyInitComplete();
                            } else {
                                this.queueOverwriteInProgress = true;
                                this.deviceSessionId = strG;
                                this.castLocalClient.notifyRequiresQueueOverwrite();
                            }
                        } else {
                            this.deviceSessionId = androidID;
                            this.castLocalClient.notifyInitComplete();
                        }
                        this.wasInitialRemoteStatusUpdated = true;
                    }
                    if (!this.wasInitialRemoteQueueLoaded && (lVarD = yVarK.d(LOCAL_QUEUE_UUID)) != null) {
                        B b11 = lVarD instanceof B ? (B) lVarD : null;
                        UUID uuidFromString = UUID.fromString(b11 != null ? m.g(b11) : null);
                        this.remoteQueueUUID = uuidFromString;
                        Objects.toString(uuidFromString);
                        l lVarD7 = yVarK.d("currentPosition");
                        if (lVarD7 != null) {
                            B b12 = lVarD7 instanceof B ? (B) lVarD7 : null;
                            this.currentPlaybackPosition = (b12 != null ? m.n(b12) : null).longValue();
                        }
                        if (lVarD2 != null && lVarD3 != null && lVarD4 != null && lVarD5 != null) {
                            PlaybackQueueManager playbackQueueManager = this.castLocalClient.getPlaybackQueueManager();
                            B b13 = lVarD3 instanceof B ? (B) lVarD3 : null;
                            int iIndexOfId = playbackQueueManager.indexOfId((b13 != null ? m.n(b13) : null).longValue());
                            this.currentQueueIndex = iIndexOfId;
                            this.queueEndIndex = ((B0.j(lVarD4).intValue() - B0.j(lVarD5).intValue()) + iIndexOfId) - 1;
                            B b14 = lVarD3 instanceof B ? (B) lVarD3 : null;
                            if (b14 != null) {
                                m.n(b14);
                            }
                        }
                        this.wasInitialRemoteQueueLoaded = true;
                    }
                    if (this.queueEndIndex == -1) {
                        this.queueEndIndex = getQueueEndIndexFromRemote(this.castSession.k(), this.castLocalClient.getPlaybackQueueManager());
                    }
                    l lVarD8 = yVarK.d("error");
                    if (lVarD8 != null) {
                        y yVar = lVarD8 instanceof y ? (y) lVarD8 : null;
                        if (yVar != null) {
                            l lVarD9 = yVar.d("errorCode");
                            Objects.toString(lVarD9);
                            B b15 = lVarD9 instanceof B ? (B) lVarD9 : null;
                            String strG2 = b15 != null ? m.g(b15) : null;
                            if (MK_LICENSE_ISSUE.equalsIgnoreCase(strG2)) {
                                stop();
                            } else if (MK_EXPIRED_TOKEN.equalsIgnoreCase(strG2) || MK_INSTANCE_ERROR.equalsIgnoreCase(strG2)) {
                                stop();
                                this.bagInfo = null;
                                renewCastToken();
                            }
                            l lVarD10 = yVar.d("customData");
                            y yVar2 = lVarD10 instanceof y ? (y) lVarD10 : null;
                            if (yVar2 != null && yVar2.d("dialog") != null) {
                                this.castErrorHandler.handleError(yVar2.toString());
                            }
                        }
                        p080dc.c.c(new CastRemoteErrorException("Chromecast error received: ".concat(str), -1));
                    }
                } catch (Exception unused2) {
                }
            }
        }
        if (this.isMessageChannelReady) {
            return;
        }
        this.isMessageChannelReady = true;
        if (isCastReady()) {
            loadMediaQueueItems(this.castItemProducer.createMediaQueueItems(this.castLocalClient.getPlaybackQueueManager(), this.startPlaybackPosition, this.playWhenReady));
        }
    }

    private void pauseInternal() {
        C4929h c4929hK;
        if (isCastReady() && (c4929hK = this.castSession.k()) != null && c4929hK.h() == 2) {
            C5538m.d("Must be called from the main thread.");
            if (c4929hK.B()) {
                C4929h.D(new C4939s(c4929hK));
            } else {
                C4929h.A();
            }
        }
    }

    private void playInternal() {
        isCastValid();
        if (!isCastReady()) {
            this.playWhenReady = true;
            return;
        }
        C4929h c4929hK = this.castSession.k();
        if (c4929hK != null) {
            int iH = c4929hK.h();
            if (iH != 0) {
                if (iH == 1) {
                    C4925d c4925dF = c4929hK.f();
                    this.playWhenReady = true;
                    if (c4925dF == null || c4925dF.b() == 0) {
                        if (isHlsLiveRadio()) {
                            loadHlsRadioStation();
                            return;
                        } else {
                            loadMediaQueueItems(this.castItemProducer.createMediaQueueItems(this.castLocalClient.getPlaybackQueueManager(), getCurrentPosition(), this.playWhenReady));
                            return;
                        }
                    }
                    return;
                }
                if (iH == 2) {
                    this.playWhenReady = false;
                    return;
                }
                if (iH == 3) {
                    C4925d c4925dF2 = c4929hK.f();
                    if (c4925dF2 == null || c4925dF2.b() <= 0) {
                        return;
                    }
                    c4925dF2.b();
                    C5538m.d("Must be called from the main thread.");
                    if (c4929hK.B()) {
                        C4929h.D(new C4941u(c4929hK));
                        return;
                    } else {
                        C4929h.A();
                        return;
                    }
                }
                if (iH != 4 && iH != 5) {
                    throw new AssertionError(F9.c.a(iH, "playInternal() unknown state: "));
                }
            }
            this.playWhenReady = true;
        }
    }

    private void removeItemFromRemoteQueueInternal(PlaybackQueueManager playbackQueueManager, int i10) {
        C4925d c4925dF;
        int iD;
        playbackQueueManager.getItemCount();
        C4929h c4929hK = this.castSession.k();
        if (c4929hK == null || (c4925dF = c4929hK.f()) == null || (iD = c4925dF.d(i10)) == -1) {
            return;
        }
        C5538m.d("Must be called from the main thread.");
        if (c4929hK.B()) {
            C4929h.D(new C4934m(c4929hK, iD));
        } else {
            C4929h.A();
        }
    }

    private void renewCastToken() {
        try {
            this.musicTokenProvider.fetchCastBag(true).j(new I3.B(this), Fh.a.f4432e);
        } catch (Exception e10) {
            e10.getMessage();
            stop();
        }
    }

    private void seekToPositionInternal(final long j10) {
        if (!isCastReady()) {
            this.startPlaybackPosition = j10;
            return;
        }
        C4929h c4929hK = this.castSession.k();
        if (c4929hK != null) {
            int iH = c4929hK.h();
            c4929hK.o();
            c4929hK.n();
            if (iH != 0 && iH != 1) {
                if (iH == 2 || iH == 3) {
                    this.currentPlaybackPosition = j10;
                    c4929hK.u(new C3126o(j10)).h(new p227ke.l() { // from class: com.apple.android.music.player.mediarouter.cast.e
                        @Override // p227ke.l
                        public final void a(k kVar) {
                            this.f47020a.lambda$seekToPositionInternal$6(j10, (C4929h.c) kVar);
                        }
                    });
                    this.seekInProgress = true;
                    this.castLocalClient.notifyBuffering();
                    return;
                }
                if (iH != 4 && iH != 5) {
                    throw new AssertionError(F9.c.a(iH, "seekToPositionInternal() unknown state: "));
                }
            }
            this.seekInProgress = true;
            this.startPlaybackPosition = j10;
        }
    }

    private void sendBagInternal() {
        try {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            Context contextA = AppleMusicApplication.a.a();
            if (this.castSession == null || this.bagInfo == null) {
                p080dc.c.c(new CastRemoteErrorException("sendBagInternal ERROR invalid bagInfo", -1));
                return;
            }
            JSONObject jSONObject = new JSONObject(this.bagInfo.toString());
            jSONObject.put(MESSAGE_BAG_DEVICE_LANG_KEY, contextA.getResources().getConfiguration().locale.toString());
            jSONObject.put(MESSAGE_NAMESPACE_KEY, MESSAGE_NAMESPACE);
            jSONObject.put(PLAYBACK_USE_LISTENING_HISTORY, C5143u0.d());
            Account accountActiveAccount = v.e().a().activeAccount();
            boolean z10 = true;
            boolean z11 = accountActiveAccount != null && accountActiveAccount.flags().hasFlag(AccountFlags.FlagAutoPlay);
            if (z11) {
                if (!z11 || !accountActiveAccount.flags().getFlag(AccountFlags.FlagAutoPlay, false)) {
                    z10 = false;
                }
                jSONObject.put(CONTINUOUS_PLAYBACK_KEY, z10);
            }
            jSONObject.toString();
            sendMessageToCast(BAG_KEY, jSONObject);
        } catch (Exception unused) {
        }
    }

    private void sendMessageToCast(String str, Object obj) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(str, obj);
        } catch (JSONException unused) {
        }
        jSONObject.toString();
        C3205e c3205e = this.castSession;
        String string = jSONObject.toString();
        c3205e.getClass();
        C5538m.d("Must be called from the main thread.");
        Q q2 = c3205e.f37264i;
        if (q2 == null) {
            new C5410o(Looper.getMainLooper()).a(new Status(17, null, null, null));
            return;
        }
        F fL = q2.l(MESSAGE_NAMESPACE, string);
        C4385e0 c4385e0 = new C4385e0(null);
        fL.f(new C4401g0(c4385e0));
        C4393f0 c4393f0 = new C4393f0();
        c4393f0.f53122a = c4385e0;
        fL.d(c4393f0);
    }

    private void setBuffering(boolean z10) {
        this.isBuffering = z10;
    }

    private void setRepeatModeInternal(int i10) {
        C4929h c4929hK;
        if (isCastReady() && (c4929hK = this.castSession.k()) != null) {
            int iConvertToCastRepeatMode = convertToCastRepeatMode(i10);
            C5538m.d("Must be called from the main thread.");
            if (c4929hK.B()) {
                C4929h.D(new C4933l(c4929hK, iConvertToCastRepeatMode));
            } else {
                C4929h.A();
            }
        }
    }

    private void skipToItemAtIndexInternal(int i10) {
        C4925d c4925dF;
        int i11 = i10 - this.queueStartIndex;
        if (isCastValid()) {
            C4929h c4929hK = this.castSession.k();
            if (c4929hK != null && (c4925dF = c4929hK.f()) != null) {
                int iD = c4925dF.d(i11);
                if (iD != -1) {
                    C5538m.d("Must be called from the main thread.");
                    if (c4929hK.B()) {
                        C4929h.D(new C4935n(c4929hK, iD));
                    } else {
                        C4929h.A();
                    }
                    this.startPlaybackPosition = 0L;
                } else {
                    c4925dF.b();
                }
            }
            this.castLocalClient.notifyBuffering();
        }
    }

    private void skipToNextItemInternal() {
        if (isCastValid()) {
            C4929h c4929hK = this.castSession.k();
            if (c4929hK != null) {
                c4929hK.r();
            }
            this.castLocalClient.notifyBuffering();
        }
    }

    private void skipToPreviousItemInternal() {
        if (isCastValid()) {
            C4929h c4929hK = this.castSession.k();
            if (c4929hK != null) {
                c4929hK.s();
            }
            this.castLocalClient.notifyBuffering();
        }
    }

    private void stopInternal() {
        C4929h c4929hK;
        if (isCastValid() && (c4929hK = this.castSession.k()) != null) {
            C5538m.d("Must be called from the main thread.");
            if (c4929hK.B()) {
                C4929h.D(new C4940t(c4929hK));
            } else {
                C4929h.A();
            }
            this.startPlaybackPosition = 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:11:0x002c  */
    public void updateCastVolumeFromSession() {
        boolean z10;
        if (isCastValid()) {
            try {
                this.castVolume = (float) this.castSession.l();
                C3205e c3205e = this.castSession;
                c3205e.getClass();
                C5538m.d("Must be called from the main thread.");
                Q q2 = c3205e.f37264i;
                if (q2 == null || !q2.j()) {
                    z10 = false;
                } else {
                    q2.i();
                    if (q2.f35949x) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
                this.castIsMuted = z10;
            } catch (Exception unused) {
            }
        }
    }

    private void updateContinuousPlaybackInternal(boolean z10) {
        try {
            if (this.castSession != null) {
                sendMessageToCast(CONTINUOUS_PLAYBACK_KEY, Boolean.valueOf(z10));
            } else {
                p080dc.c.c(new CastRemoteErrorException("updateContinuousPlaybackInternal() ERROR invalid continuousPlayback", -1));
            }
        } catch (Exception unused) {
        }
        this.queueLoader.onContinuousPlaybackChanged(z10);
        if (z10) {
            return;
        }
        handleAutoplayDisabled();
    }

    private void updateLyricsDisplayInternal(boolean z10) {
        try {
            if (this.castSession == null) {
                p080dc.c.c(new CastRemoteErrorException("updateLyricsDisplayInternal ERROR invalid lyricsBag", -1));
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(LYRICS_LANG_KEY, "default");
            jSONObject.put(LYRICS_POSITION_KEY, this.currentPlaybackPosition);
            jSONObject.put(LYRICS_DISPLAYED_KEY, z10);
            jSONObject.toString();
            sendMessageToCast(LYRICS_KEY, jSONObject);
        } catch (Exception unused) {
        }
    }

    private void updatePlaybackState() {
        new Handler(Looper.getMainLooper()).post(new Z0(this, 4));
    }

    public void addItemsToRemoteQueue(PlaybackQueueManager playbackQueueManager, int i10, int i11) {
        addMediaQueueItems(this.castItemProducer.createMediaQueueItemsFromIndex(playbackQueueManager, i10, i11));
    }

    public boolean canSeek() {
        if (isHlsLiveRadio()) {
            return false;
        }
        return this.canSeek;
    }

    public void clearRemoteQueue() {
        this.mainHandler.obtainMessage(51).sendToTarget();
    }

    public void clearRemoteQueueInternal() {
        if (isCastValid()) {
            this.castSession.k().f().b();
            this.queueStartIndex = -1;
            this.queueEndIndex = -1;
            this.currentQueueIndex = 0;
            this.startPlaybackPosition = 0L;
        }
    }

    public String getAndroidID() {
        return Settings.Secure.getString(this.context.getContentResolver(), "android_id");
    }

    public int getCurrentPlaybackState() {
        return this.currentPlaybackState;
    }

    public long getCurrentPosition() {
        if (isHlsLiveRadio()) {
            return -1L;
        }
        return this.currentPlaybackPosition;
    }

    public int getCurrentQueueIndex() {
        return this.currentQueueIndex;
    }

    public int getQueueEndIndexFromRemote(C4929h c4929h, PlaybackQueueManager playbackQueueManager) {
        JSONObject jSONObject;
        if (c4929h == null) {
            return -1;
        }
        C4925d c4925dF = c4929h.f();
        c4925dF.b();
        c4925dF.c();
        if (c4925dF.b() <= 0) {
            return -1;
        }
        int iB = c4925dF.b() - 1;
        C5538m.d("Must be called from the main thread.");
        C3125n c3125nA = c4925dF.a(iB);
        if (c3125nA == null || (jSONObject = c3125nA.f36049j) == null) {
            return -1;
        }
        return playbackQueueManager.indexOfId(jSONObject.optLong(LOCAL_QUEUE_ITEM_ID, -1L));
    }

    public int getRepeatMode() {
        return this.repeatMode;
    }

    public int getShuffleMode() {
        return this.shuffleMode;
    }

    public float getVolume() {
        return this.castVolume;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        switch (message.what) {
            case 31:
                playInternal();
                return true;
            case 32:
                pauseInternal();
                return true;
            case 33:
                stopInternal();
                return true;
            case 34:
                skipToNextItemInternal();
                return true;
            case 35:
                skipToPreviousItemInternal();
                return true;
            case 37:
                skipToItemAtIndexInternal(message.arg1);
            case 36:
            case 40:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
            case 50:
            default:
                return false;
            case 38:
                seekToPositionInternal(HandlerUtil.unpackLongFromMessageArgs(message));
                return true;
            case 39:
                setRepeatModeInternal(message.arg1);
                return true;
            case 41:
                sendBagInternal();
                return true;
            case 42:
                onMessageReceivedInternal((String) message.obj);
                return true;
            case 43:
                updateLyricsDisplayInternal(message.arg1 > 0);
                return true;
            case 44:
                updateContinuousPlaybackInternal(message.arg1 > 0);
                return true;
            case 51:
                clearRemoteQueueInternal();
                return true;
            case 52:
                removeItemFromRemoteQueueInternal((PlaybackQueueManager) message.obj, message.arg1);
                return true;
            case 53:
                moveItemInRemoteQueueInternal(message.arg1, message.arg2);
                return true;
        }
    }

    public boolean isAssistantQueue() {
        String str = this.deviceSessionId;
        return str != null && str.equalsIgnoreCase(ASSISTANT_DEVICE_ID);
    }

    public boolean isBuffering() {
        return this.isBuffering;
    }

    public boolean isMute() {
        return this.castIsMuted;
    }

    public void loadMediaQueueItems(MediaQueueItemsFactory.MediaQueueItems mediaQueueItems) {
        this.mainHandler.post(new P1(this, 4, mediaQueueItems));
    }

    public void moveItemInRemoteQueue(PlaybackQueueManager playbackQueueManager, int i10, int i11) {
        this.mainHandler.obtainMessage(53, i10, i11, playbackQueueManager).sendToTarget();
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.Listener
    public void onAutoplayItemsInserted() {
        appendContinuousProviderFromRemoteQueue();
    }

    public void onContinuousPlaybackModeChanged(int i10) {
        if (i10 != 2) {
            this.remoteAutoplayProviderAdded.set(false);
        }
    }

    @Override // p038be.C3116e.d
    public void onMessageReceived(CastDevice castDevice, String str, String str2) {
        Objects.toString(castDevice);
        this.mainHandler.obtainMessage(42, str2).sendToTarget();
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.Listener
    public void onRemoteQueueDeviceSessionId(String str) {
        if (this.deviceSessionId.equalsIgnoreCase(str)) {
            return;
        }
        this.deviceSessionId = str;
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.Listener
    public void onRemoteQueueLoadComplete(CollectionItemView collectionItemView, CollectionItemView[] collectionItemViewArr) {
        if (collectionItemViewArr != null) {
            if (collectionItemView != null) {
                collectionItemView.getContentType();
            }
            CollectionItemView[] nonAutoplayItems = getNonAutoplayItems(collectionItemViewArr);
            boolean z10 = nonAutoplayItems.length != collectionItemViewArr.length;
            if (nonAutoplayItems.length > 0) {
                if (z10) {
                    collectionItemView = null;
                }
                if (z10) {
                    collectionItemViewArr = nonAutoplayItems;
                }
                PlaybackQueueItemProvider playbackQueueItemProviderMakeBaseItemProviderFromRemoteQueue = makeBaseItemProviderFromRemoteQueue(collectionItemView, collectionItemViewArr);
                playbackQueueItemProviderMakeBaseItemProviderFromRemoteQueue.getClass();
                this.castLocalClient.restoreFromRemoteQueue(playbackQueueItemProviderMakeBaseItemProviderFromRemoteQueue);
            }
            if (z10) {
                appendContinuousProviderFromRemoteQueue();
            }
            updatePlaybackState();
        }
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.Listener
    public void onRemoteQueueLoadFailed() {
        CastLocalClient castLocalClient = this.castLocalClient;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        castLocalClient.notifyError(1, AppleMusicApplication.a.a().getResources().getString(R.string.network_error_title));
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.Listener
    public void onRemoteQueueWasCleared() {
        this.remoteAutoplayProviderAdded.set(false);
    }

    public void onSessionSuspended() {
        this.castLocalClient.notifyPlaybackStateChanged(this.currentPlaybackState, 2);
        this.currentPlaybackState = 2;
    }

    public void pause() {
        this.mainHandler.sendEmptyMessage(32);
    }

    public void play() {
        if (this.castLocalClient.checkIsCurrentContentSupported(true)) {
            this.mainHandler.sendEmptyMessage(31);
        }
    }

    public void release() {
        C3205e c3205e = this.castSession;
        if (c3205e != null) {
            c3205e.m(this.castVolumeListener);
        }
    }

    public void removeItemFromRemoteQueue(PlaybackQueueManager playbackQueueManager, int i10) {
        this.mainHandler.obtainMessage(52, i10, 0, playbackQueueManager).sendToTarget();
    }

    public void replaceRemoteQueue(PlaybackQueueManager playbackQueueManager) {
        replaceRemoteQueue(playbackQueueManager, this.startPlaybackPosition, this.playWhenReady);
    }

    public void seekToPosition(long j10) {
        HandlerUtil.packLongIntoMessageArgs(this.mainHandler.obtainMessage(38), j10).sendToTarget();
    }

    public void sendBag() {
        this.mainHandler.sendEmptyMessage(41);
    }

    public void setContinuousPlayback(boolean z10) {
        this.mainHandler.obtainMessage(44, z10 ? 1 : 0, 0).sendToTarget();
    }

    public void setLyricsDisplayed(boolean z10) {
        this.mainHandler.obtainMessage(43, z10 ? 1 : 0, 0).sendToTarget();
    }

    public void setMute(final boolean z10) {
        if (isCastValid()) {
            try {
                C3205e c3205e = this.castSession;
                c3205e.getClass();
                C5538m.d("Must be called from the main thread.");
                final Q q2 = c3205e.f37264i;
                if (q2 != null && q2.j()) {
                    AbstractC5411p.a aVarA = AbstractC5411p.a();
                    aVarA.f64446a = new InterfaceC5409n() { // from class: be.I
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p245le.InterfaceC5409n
                        public final void accept(Object obj, Object obj2) throws RemoteException {
                            Q q10 = q2;
                            q10.getClass();
                            C5001j c5001j = (C5001j) ((K) obj).z();
                            double d10 = q10.w;
                            boolean z11 = q10.f35949x;
                            c cVarA = C4498s2.a();
                            Parcel parcelS = c5001j.s();
                            int i10 = C4369c0.f53090a;
                            parcelS.writeInt(z10 ? 1 : 0);
                            parcelS.writeDouble(d10);
                            parcelS.writeInt(z11 ? 1 : 0);
                            C4369c0.b(parcelS, cVarA);
                            c5001j.M3(parcelS, 8);
                            ((Ve.l) obj2).b(null);
                        }
                    };
                    aVarA.f64449d = 8412;
                    q2.d(1, aVarA.a());
                }
                this.castIsMuted = z10;
            } catch (Exception unused) {
            }
        }
    }

    public void setPlayWhenReady(boolean z10) {
        this.playWhenReady = z10;
    }

    public void setPlaybackState(int i10) {
        int i11 = this.currentPlaybackState;
        if (i11 != i10) {
            this.currentPlaybackState = i10;
            this.castLocalClient.notifyPlaybackStateChanged(i11, i10);
        }
    }

    public void setRepeatMode(int i10) {
        if (this.repeatMode == i10) {
            return;
        }
        this.repeatMode = i10;
        this.mainHandler.obtainMessage(39, i10, 0).sendToTarget();
    }

    public void setShuffleMode(int i10) {
        this.shuffleMode = i10;
    }

    public void setVolume(float f10) {
        float fFloatValue = ((Float) VOLUME_RANGE.clamp(Float.valueOf(f10))).floatValue();
        if (isCastValid()) {
            try {
                this.castSession.n(fFloatValue);
                this.castVolume = fFloatValue;
            } catch (Exception unused) {
            }
        }
    }

    public void skipToItemAtIndex(int i10) {
        boolean z10 = this.queueStartIndex <= i10 && i10 <= this.queueEndIndex;
        if (isAssistantQueue() || (isLocalDeviceQueue() && z10)) {
            this.mainHandler.obtainMessage(37, i10, 0).sendToTarget();
        } else {
            loadMediaQueueItems(this.castItemProducer.createMediaQueueItems(this.castLocalClient.getPlaybackQueueManager(), 0L, true));
        }
    }

    public void skipToNextItem() {
        PlaybackQueueManager playbackQueueManager = this.castLocalClient.getPlaybackQueueManager();
        int iNextItemIndexForIndex = playbackQueueManager.nextItemIndexForIndex(this.currentQueueIndex);
        if (iNextItemIndexForIndex != -1) {
            boolean z10 = this.queueStartIndex <= iNextItemIndexForIndex && iNextItemIndexForIndex <= this.queueEndIndex;
            if (isAssistantQueue() || (isLocalDeviceQueue() && z10)) {
                this.mainHandler.sendEmptyMessage(34);
            } else {
                playbackQueueManager.setCurrentIndex(iNextItemIndexForIndex);
                loadMediaQueueItems(this.castItemProducer.createMediaQueueItems(this.castLocalClient.getPlaybackQueueManager(), 0L, true));
            }
        }
    }

    public void skipToPreviousItem() {
        PlaybackQueueManager playbackQueueManager = this.castLocalClient.getPlaybackQueueManager();
        int iPreviousItemIndexForIndex = playbackQueueManager.previousItemIndexForIndex(this.currentQueueIndex);
        if (iPreviousItemIndexForIndex != -1) {
            boolean z10 = this.queueStartIndex <= iPreviousItemIndexForIndex && iPreviousItemIndexForIndex <= this.queueEndIndex;
            if (isAssistantQueue() || (isLocalDeviceQueue() && z10)) {
                this.mainHandler.sendEmptyMessage(35);
            } else {
                playbackQueueManager.setCurrentIndex(iPreviousItemIndexForIndex);
                loadMediaQueueItems(this.castItemProducer.createMediaQueueItems(this.castLocalClient.getPlaybackQueueManager(), 0L, true));
            }
        }
    }

    public void stop() {
        this.mainHandler.sendEmptyMessage(33);
    }

    private void addMediaQueueItems(PlaybackQueueManager playbackQueueManager, C3125n[] c3125nArr, int i10) {
        C4929h c4929hK;
        C4925d c4925dF;
        if (c3125nArr == null || c3125nArr.length <= 0 || (c4929hK = this.castSession.k()) == null || (c4925dF = c4929hK.f()) == null) {
            return;
        }
        JSONObject jSONObjectComposeMediaQueueData = composeMediaQueueData(playbackQueueManager, i10);
        Objects.toString(jSONObjectComposeMediaQueueData);
        int iD = c4925dF.d(i10);
        c4925dF.b();
        if (iD != -1) {
            C5538m.d("Must be called from the main thread.");
            if (c4929hK.B()) {
                C4929h.D(new X(c4929hK, c3125nArr, iD, jSONObjectComposeMediaQueueData));
                return;
            } else {
                C4929h.A();
                return;
            }
        }
        for (C3125n c3125n : c3125nArr) {
            C3125n[] c3125nArr2 = {c3125n};
            C5538m.d("Must be called from the main thread.");
            if (c4929hK.B()) {
                C4929h.D(new X(c4929hK, c3125nArr2, 0, jSONObjectComposeMediaQueueData));
            } else {
                C4929h.A();
            }
        }
    }

    private void loadMediaQueueItems(PlaybackQueueManager playbackQueueManager, C3125n[] c3125nArr, int i10, int i11, long j10, boolean z10) {
        UUID queueUUID = playbackQueueManager.getQueueUUID();
        this.queueSize = c3125nArr.length;
        this.queueStartIndex = i10;
        this.currentQueueIndex = playbackQueueManager.getCurrentIndex();
        if (!this.seekInProgress) {
            this.startPlaybackPosition = j10;
        }
        if (this.queueEndIndex == -1) {
            this.queueEndIndex = getQueueEndIndexFromRemote(this.castSession.k(), this.castLocalClient.getPlaybackQueueManager());
        }
        boolean z11 = i10 <= i11 && i11 <= this.queueEndIndex;
        (queueUUID != null ? queueUUID : "").toString();
        C4929h c4929hK = this.castSession.k();
        if (c4929hK != null) {
            int iH = c4929hK.h();
            UUID remoteQueueUUID = getRemoteQueueUUID(c4929hK);
            Objects.toString(remoteQueueUUID);
            if (z11 && queueUUID.equals(remoteQueueUUID)) {
                this.currentQueueIndex = this.castLocalClient.getPlaybackQueueManager().indexOfId(Long.parseLong(c4929hK.c().f36049j.optString(LOCAL_QUEUE_ITEM_ID, "-1")));
                this.queueEndIndex = getQueueEndIndexFromRemote(c4929hK, this.castLocalClient.getPlaybackQueueManager());
                this.castLocalClient.notifyCurrentItemChanged(-1, this.currentQueueIndex);
                handleCastPlaybackState(iH);
                return;
            }
            (remoteQueueUUID != null ? remoteQueueUUID : "").toString();
            Objects.toString(queueUUID);
            this.forceMetadataUpdate = true;
            JSONObject jSONObjectComposeMediaQueueData = composeMediaQueueData(playbackQueueManager, i11);
            Objects.toString(jSONObjectComposeMediaQueueData);
            if (j10 > 0) {
                this.seekInProgress = true;
            }
            this.mediaQueueLoadInProgress = true;
            c4929hK.q(createMediaLoadRequest(c3125nArr, i11 - i10, convertToCastRepeatMode(this.repeatMode), j10, z10, jSONObjectComposeMediaQueueData)).h(new p227ke.l() { // from class: com.apple.android.music.player.mediarouter.cast.f
                @Override // p227ke.l
                public final void a(k kVar) {
                    this.f47022a.lambda$loadMediaQueueItems$3((C4929h.c) kVar);
                }
            });
        }
    }

    public void replaceRemoteQueue(final PlaybackQueueManager playbackQueueManager, final long j10, final boolean z10) {
        this.mainHandler.post(new Runnable() { // from class: com.apple.android.music.player.mediarouter.cast.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f47023a.lambda$replaceRemoteQueue$5(j10, z10, playbackQueueManager);
            }
        });
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.Listener
    public void onContinuousPlaybackChanged(boolean z10) {
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.Listener
    public void onRemoteQueueItemsInserted(CollectionItemView[] collectionItemViewArr) {
    }
}
