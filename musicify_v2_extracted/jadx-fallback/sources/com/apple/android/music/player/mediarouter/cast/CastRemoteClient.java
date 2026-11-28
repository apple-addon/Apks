package com.apple.android.music.player.mediarouter.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class CastRemoteClient implements p038be.C3116e.d, android.os.Handler.Callback, com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.Listener {
    private static final java.lang.String ANDROID_ID = "ANDROID_ID";
    private static final java.lang.String ASSISTANT_DEVICE_ID = "ASSISTANT";
    private static final java.lang.String BAG_KEY = "bag";
    private static final java.lang.String CONTINUOUS_PLAYBACK_KEY = "continuousPlayback";
    public static final java.lang.String COUNTRY_CODE_KEY = "countrycode";
    public static final java.lang.String DEVELOPER_KEY_KEY = "developerKey";
    private static final int ERROR_INVALID_CAST_SESSION = 1;
    private static final int ERROR_INVALID_RADIO_URL = 2;
    private static final java.lang.String FEATURE_NAME_KEY = "feature-name";
    private static final int INVALID_ITEM = -1;
    private static final java.lang.String LOCAL_QUEUE_ITEM_ID = "localQueueItemId";
    private static final java.lang.String LOCAL_QUEUE_UUID = "localQueueUUID";
    private static final java.lang.String LYRICS_DISPLAYED_KEY = "displayed";
    private static final java.lang.String LYRICS_KEY = "lyrics";
    private static final java.lang.String LYRICS_LANG_KEY = "lyricsLang";
    private static final java.lang.String LYRICS_POSITION_KEY = "position";
    private static final long MAX_DELTA_IN_MSEC = 2000;
    private static final java.lang.String MESSAGE_BAG_DEVICE_LANG_KEY = "deviceLang";
    private static final int MESSAGE_CLEAR_REMOTE_QUEUE = 51;
    private static final int MESSAGE_CONTINUOUS_PLAYBACK = 44;
    private static final int MESSAGE_LYRICS_DISPLAY = 43;
    private static final int MESSAGE_MOVE_ITEM_IN_REMOTE_QUEUE = 53;
    private static final java.lang.String MESSAGE_NAMESPACE = "urn:x-cast:applemusic";
    private static final java.lang.String MESSAGE_NAMESPACE_KEY = "namespace_key";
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
    private static final java.lang.String MK_EXPIRED_TOKEN = "MK_EXPIRED_TOKEN";
    private static final java.lang.String MK_INSTANCE_ERROR = "MK_INSTANCE_ERROR";
    private static final java.lang.String MK_LICENSE_ISSUE = "MK_LICENSE_ISSUE";
    public static final java.lang.String MUSIC_USER_TOKEN_KEY = "musicUserToken";
    private static final java.lang.String PLAYBACK_USE_LISTENING_HISTORY = "useListeningHistory";
    private static final java.lang.String PLAYLIST_CLOUD_UNIVERSAL_ID_KEY = "universal-library-id";
    private static final java.lang.String PLAYLIST_GLOBAL_ID_KEY = "playlist-global-id";
    private static final java.lang.String PLAYLIST_VERSION_HASH_KEY = "playlist-version-hash";
    private static final java.lang.String PLAY_MODE_KEY = "play-mode";
    public static final java.lang.String QA_ENABLED_KEY = "isQA";
    private static final java.lang.String QUEUE_UUID_KEY = "queue-uuid";
    private static final java.lang.String RADIO_STATION_HASH_KEY = "station-hash";
    private static final java.lang.String RADIO_STATION_ID_KEY = "radio-station-id";
    private static final java.lang.String RECO_DATA_KEY = "reco-data";
    private static final java.lang.String SHUFFLE_MODE_OFF = "shuffleOff";
    private static final java.lang.String SHUFFLE_MODE_ON = "shuffleOn";
    public static final java.lang.String STOREFRONT_KEY = "storefront";
    private static final java.lang.String TAG = "CastRemoteClient";
    private static final java.lang.String TRACK_INFO_KEY = "track-info";
    private static final int UPDATE_PROGRESS_IN_MILIS = 500;
    private static final android.util.Range<java.lang.Float> VOLUME_RANGE = null;
    private org.json.JSONObject bagInfo;
    private boolean canSeek;
    private final com.apple.android.music.player.mediarouter.cast.CastErrorHandler castErrorHandler;
    private boolean castIsMuted;
    private com.apple.android.music.playback.queue.MediaQueueItemsFactory castItemProducer;
    private com.apple.android.music.player.mediarouter.cast.CastLocalClient castLocalClient;
    private p060ce.C3205e castSession;
    private float castVolume;
    private final p038be.C3116e.c castVolumeListener;
    private android.content.Context context;
    private long currentPlaybackPosition;
    private int currentPlaybackState;
    private int currentQueueIndex;
    private java.lang.String deviceSessionId;
    private boolean forceMetadataUpdate;
    private boolean isBuffering;
    private boolean isMessageChannelReady;
    private final android.os.Handler mainHandler;
    private boolean mediaQueueLoadInProgress;
    private final com.apple.android.music.player.mediarouter.cast.MusicTokenProvider musicTokenProvider;
    private boolean playWhenReady;
    private p082de.C4929h.d progressListener;
    private int queueEndIndex;
    private com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader queueLoader;
    private boolean queueOverwriteInProgress;
    private int queueSize;
    private int queueStartIndex;
    private java.util.concurrent.atomic.AtomicBoolean remoteAutoplayProviderAdded;
    private p082de.C4929h.a remoteMediaClientCallback;
    private java.util.UUID remoteQueueUUID;
    private int repeatMode;
    private boolean seekInProgress;
    private int shuffleMode;
    private long startPlaybackPosition;
    private boolean wasInitialRemoteQueueLoaded;
    private boolean wasInitialRemoteStatusUpdated;



    static {
            android.util.Range r0 = new android.util.Range
            r1 = 0
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            r2 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            r0.<init>(r1, r2)
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient.VOLUME_RANGE = r0
            return
    }

    public CastRemoteClient(android.content.Context r3, org.json.JSONObject r4, com.apple.android.music.player.mediarouter.cast.CastLocalClient r5, com.apple.android.music.player.mediarouter.cast.CastErrorHandler r6, com.apple.android.music.player.mediarouter.cast.MusicTokenProvider r7) {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.castVolume = r0
            r0 = 0
            r2.castIsMuted = r0
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient$1 r1 = new com.apple.android.music.player.mediarouter.cast.CastRemoteClient$1
            r1.<init>(r2)
            r2.remoteMediaClientCallback = r1
            com.apple.android.music.player.mediarouter.cast.d r1 = new com.apple.android.music.player.mediarouter.cast.d
            r1.<init>(r2)
            r2.progressListener = r1
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient$2 r1 = new com.apple.android.music.player.mediarouter.cast.CastRemoteClient$2
            r1.<init>(r2)
            r2.castVolumeListener = r1
            r2.context = r3
            r2.bagInfo = r4
            r2.castLocalClient = r5
            android.os.Handler r3 = new android.os.Handler
            android.os.Looper r4 = android.os.Looper.getMainLooper()
            r3.<init>(r4, r2)
            r2.mainHandler = r3
            r2.currentPlaybackState = r0
            r2.repeatMode = r0
            r3 = -1
            r2.shuffleMode = r3
            r2.isBuffering = r0
            r2.queueStartIndex = r0
            r2.queueEndIndex = r3
            r2.currentQueueIndex = r0
            r2.forceMetadataUpdate = r0
            r2.queueSize = r0
            r3 = 1
            r2.canSeek = r3
            r3 = 0
            r2.currentPlaybackPosition = r3
            r2.startPlaybackPosition = r3
            r2.playWhenReady = r0
            r2.isMessageChannelReady = r0
            r2.wasInitialRemoteStatusUpdated = r0
            r2.wasInitialRemoteQueueLoaded = r0
            r2.mediaQueueLoadInProgress = r0
            r2.queueOverwriteInProgress = r0
            com.apple.android.music.playback.queue.MediaQueueItemsFactory r3 = new com.apple.android.music.playback.queue.MediaQueueItemsFactory
            java.lang.String r4 = r2.getAndroidID()
            r3.<init>(r4)
            r2.castItemProducer = r3
            java.lang.String r3 = ""
            r2.deviceSessionId = r3
            r3 = 0
            r2.remoteQueueUUID = r3
            r2.castErrorHandler = r6
            r2.musicTokenProvider = r7
            java.util.concurrent.atomic.AtomicBoolean r3 = new java.util.concurrent.atomic.AtomicBoolean
            r3.<init>(r0)
            r2.remoteAutoplayProviderAdded = r3
            boolean r3 = r2.createCastSession()
            if (r3 == 0) goto L7d
            r2.sendBag()
        L7d:
            return
    }

    public static /* synthetic */ void a(com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0) {
            r0.lambda$updatePlaybackState$7()
            return
    }

    private void addMediaQueueItems(com.apple.android.music.playback.queue.MediaQueueItemsFactory.MediaQueueItems r4) {
            r3 = this;
            android.os.Handler r0 = r3.mainHandler
            A3.i r1 = new A3.i
            r2 = 1
            r1.<init>(r3, r2, r4)
            r0.post(r1)
            return
    }

    private void addMediaQueueItems(com.apple.android.music.playback.queue.PlaybackQueueManager r6, p038be.C3125n[] r7, int r8) {
            r5 = this;
            if (r7 == 0) goto L5f
            int r0 = r7.length
            if (r0 <= 0) goto L5f
            ce.e r0 = r5.castSession
            de.h r0 = r0.k()
            if (r0 == 0) goto L5f
            de.d r1 = r0.f()
            if (r1 == 0) goto L5f
            org.json.JSONObject r5 = r5.composeMediaQueueData(r6, r8)
            java.util.Objects.toString(r5)
            int r6 = r1.d(r8)
            r1.b()
            r8 = -1
            java.lang.String r1 = "Must be called from the main thread."
            if (r6 == r8) goto L3c
            p283ne.C5538m.d(r1)
            boolean r8 = r0.B()
            if (r8 != 0) goto L33
            p082de.C4929h.A()
            return
        L33:
            de.X r8 = new de.X
            r8.<init>(r0, r7, r6, r5)
            p082de.C4929h.D(r8)
            return
        L3c:
            int r6 = r7.length
            r8 = 0
            r2 = r8
        L3f:
            if (r2 >= r6) goto L5f
            r3 = r7[r2]
            be.n[] r3 = new p038be.C3125n[]{r3}
            p283ne.C5538m.d(r1)
            boolean r4 = r0.B()
            if (r4 != 0) goto L54
            p082de.C4929h.A()
            goto L5c
        L54:
            de.X r4 = new de.X
            r4.<init>(r0, r3, r8, r5)
            p082de.C4929h.D(r4)
        L5c:
            int r2 = r2 + 1
            goto L3f
        L5f:
            return
    }

    private void appendContinuousProviderFromRemoteQueue() {
            r3 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r3.remoteAutoplayProviderAdded
            boolean r0 = r0.get()
            if (r0 == 0) goto L9
            return
        L9:
            com.apple.android.music.player.mediarouter.cast.CastLocalClient r0 = r3.castLocalClient
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.getPlaybackQueueManager()
            int r1 = r3.currentQueueIndex
            com.apple.android.music.playback.model.PlayerQueueItem r0 = r0.getItemAtIndex(r1)
            if (r0 == 0) goto L22
            com.apple.android.music.playback.model.PlayerMediaItem r0 = r0.getItem()
            boolean r0 = r0.isFromContinuousPlayback()
            if (r0 == 0) goto L22
            return
        L22:
            com.apple.android.music.playback.queue.AutoPlayPlaybackQueueItemProvider$Builder r0 = new com.apple.android.music.playback.queue.AutoPlayPlaybackQueueItemProvider$Builder
            r0.<init>()
            r1 = 0
            com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider$Builder r0 = r0.setInsertionNotificationMode(r1)
            com.apple.android.music.playback.queue.radio.source.CastRadioQueueSource r1 = new com.apple.android.music.playback.queue.radio.source.CastRadioQueueSource
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r2 = r3.queueLoader
            r1.<init>(r2)
            com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider$Builder r0 = r0.radioQueueSource(r1)
            com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider r0 = r0.build()
            com.apple.android.music.player.mediarouter.cast.CastLocalClient r1 = r3.castLocalClient
            r1.restoreFromRemoteQueue(r0)
            java.util.concurrent.atomic.AtomicBoolean r3 = r3.remoteAutoplayProviderAdded
            r0 = 1
            r3.set(r0)
            return
    }

    private void appendLocalQueueData(com.apple.android.music.playback.queue.PlaybackQueueManager r2, com.apple.android.music.playback.reporting.PlayActivityEvent r3, org.json.JSONObject r4) {
            r1 = this;
            java.util.UUID r1 = r2.getQueueUUID()     // Catch: org.json.JSONException -> L71
            java.lang.String r2 = "queue-uuid"
            if (r1 == 0) goto Ld
            java.lang.String r1 = r1.toString()     // Catch: org.json.JSONException -> L71
            goto Lf
        Ld:
            java.lang.String r1 = ""
        Lf:
            r4.put(r2, r1)     // Catch: org.json.JSONException -> L71
            java.lang.String r1 = r3.getFeatureName()     // Catch: org.json.JSONException -> L71
            if (r1 == 0) goto L1d
            java.lang.String r2 = "feature-name"
            r4.put(r2, r1)     // Catch: org.json.JSONException -> L71
        L1d:
            java.util.Map r2 = r3.getPlayMode()     // Catch: org.json.JSONException -> L71
            if (r2 == 0) goto L28
            java.lang.String r0 = "play-mode"
            r4.put(r0, r2)     // Catch: org.json.JSONException -> L71
        L28:
            java.lang.String r2 = r3.getPlaylistCloudLibraryUniversalId()     // Catch: org.json.JSONException -> L71
            if (r2 == 0) goto L33
            java.lang.String r0 = "universal-library-id"
            r4.put(r0, r2)     // Catch: org.json.JSONException -> L71
        L33:
            java.lang.String r2 = r3.getPlaylistGlobalId()     // Catch: org.json.JSONException -> L71
            if (r2 == 0) goto L3e
            java.lang.String r0 = "playlist-global-id"
            r4.put(r0, r2)     // Catch: org.json.JSONException -> L71
        L3e:
            java.lang.String r2 = r3.getPlaylistVersionHash()     // Catch: org.json.JSONException -> L71
            boolean r0 = android.text.TextUtils.isEmpty(r2)     // Catch: org.json.JSONException -> L71
            if (r0 != 0) goto L4d
            java.lang.String r0 = "playlist-version-hash"
            r4.put(r0, r2)     // Catch: org.json.JSONException -> L71
        L4d:
            java.lang.String r2 = r3.getRecommendationId()     // Catch: org.json.JSONException -> L71
            boolean r0 = android.text.TextUtils.isEmpty(r2)     // Catch: org.json.JSONException -> L71
            if (r0 != 0) goto L66
            if (r1 == 0) goto L66
            java.lang.String r0 = "home"
            boolean r1 = r1.startsWith(r0)     // Catch: org.json.JSONException -> L71
            if (r1 == 0) goto L66
            java.lang.String r1 = "reco-data"
            r4.put(r1, r2)     // Catch: org.json.JSONException -> L71
        L66:
            java.util.Map r1 = r3.getTrackInfo()     // Catch: org.json.JSONException -> L71
            if (r1 == 0) goto L71
            java.lang.String r2 = "track-info"
            r4.put(r2, r1)     // Catch: org.json.JSONException -> L71
        L71:
            return
    }

    private void appendRadioQueueData(com.apple.android.music.playback.reporting.PlayActivityEvent r2, org.json.JSONObject r3) {
            r1 = this;
            java.lang.String r1 = r2.getStationId()     // Catch: org.json.JSONException -> L16
            if (r1 == 0) goto Lb
            java.lang.String r0 = "radio-station-id"
            r3.put(r0, r1)     // Catch: org.json.JSONException -> L16
        Lb:
            java.lang.String r1 = r2.getStationHash()     // Catch: org.json.JSONException -> L16
            if (r1 == 0) goto L16
            java.lang.String r2 = "station-hash"
            r3.put(r2, r1)     // Catch: org.json.JSONException -> L16
        L16:
            return
    }

    public static /* synthetic */ void b(com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0, long r1, p082de.C4929h.c r3) {
            r0.lambda$seekToPositionInternal$6(r1, r3)
            return
    }

    public static /* synthetic */ void c(com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0, long r1, boolean r3, com.apple.android.music.playback.queue.PlaybackQueueManager r4) {
            r0.lambda$replaceRemoteQueue$5(r1, r3, r4)
            return
    }

    private org.json.JSONObject composeMediaQueueData(com.apple.android.music.playback.queue.PlaybackQueueManager r4, int r5) {
            r3 = this;
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r1 = new com.apple.android.music.playback.reporting.PlayActivityEventBuilder
            r1.<init>()
            r4.populatePlayActivityEventForIndex(r1, r5)
            com.apple.android.music.playback.model.PlayerQueueItem r2 = r4.getItemAtIndex(r5)
            if (r2 == 0) goto L21
            com.apple.android.music.playback.model.PlayerMediaItem r2 = r2.getItem()
            boolean r2 = r2.isLiveRadio()
            if (r2 == 0) goto L21
            r2 = 3
            r1.setPlayModeForContinuousPlayback(r2)
        L21:
            com.apple.android.music.playback.reporting.PlayActivityEvent r1 = r1.build()
            r3.appendLocalQueueData(r4, r1, r0)
            boolean r4 = r3.isRadioQueue(r4, r5)
            if (r4 == 0) goto L31
            r3.appendRadioQueueData(r1, r0)
        L31:
            return r0
    }

    private int convertToCastRepeatMode(int r2) {
            r1 = this;
            r1 = 2
            r0 = 1
            if (r2 == r0) goto L9
            if (r2 == r1) goto L8
            r1 = 0
            return r1
        L8:
            return r0
        L9:
            return r1
    }

    private static int convertToPlaybackState(int r2) {
            r0 = 2
            if (r2 == r0) goto L9
            r1 = 3
            if (r2 == r1) goto L8
            r2 = 0
            return r2
        L8:
            return r0
        L9:
            r2 = 1
            return r2
    }

    private boolean createCastSession() {
            r5 = this;
            java.lang.String r0 = "Must be called from the main thread."
            r1 = 1
            ce.e r2 = r5.castSession     // Catch: java.io.IOException -> L8d
            if (r2 != 0) goto L8d
            com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q     // Catch: java.io.IOException -> L8d
            android.content.Context r2 = com.apple.android.music.AppleMusicApplication.a.a()     // Catch: java.io.IOException -> L8d
            ce.b r3 = p060ce.C3202b.e(r2)     // Catch: java.io.IOException -> L8d
            ce.j r3 = r3.c()     // Catch: java.io.IOException -> L8d
            ce.e r3 = r3.c()     // Catch: java.io.IOException -> L8d
            r5.castSession = r3     // Catch: java.io.IOException -> L8d
            if (r3 != 0) goto L3a
            ce.b r0 = p060ce.C3202b.e(r2)     // Catch: java.io.IOException -> L8d
            ce.j r0 = r0.c()     // Catch: java.io.IOException -> L8d
            r0.b(r1)     // Catch: java.io.IOException -> L8d
            com.apple.android.music.player.mediarouter.cast.CastLocalClient r5 = r5.castLocalClient     // Catch: java.io.IOException -> L8d
            android.content.res.Resources r0 = r2.getResources()     // Catch: java.io.IOException -> L8d
            r2 = 2132019075(0x7f140783, float:1.9676475E38)
            java.lang.String r0 = r0.getString(r2)     // Catch: java.io.IOException -> L8d
            r5.notifyError(r1, r0)     // Catch: java.io.IOException -> L8d
            r5 = 0
            return r5
        L3a:
            java.lang.String r2 = "urn:x-cast:applemusic"
            p283ne.C5538m.d(r0)     // Catch: java.io.IOException -> L8d
            be.Q r3 = r3.f37264i     // Catch: java.io.IOException -> L8d
            if (r3 == 0) goto L4c
            boolean r4 = r3.j()     // Catch: java.io.IOException -> L8d
            if (r4 == 0) goto L4c
            r3.m(r2, r5)     // Catch: java.io.IOException -> L8d
        L4c:
            ce.e r2 = r5.castSession     // Catch: java.io.IOException -> L8d
            be.e$c r3 = r5.castVolumeListener     // Catch: java.io.IOException -> L8d
            r2.getClass()     // Catch: java.io.IOException -> L8d
            p283ne.C5538m.d(r0)     // Catch: java.io.IOException -> L8d
            if (r3 == 0) goto L5d
            java.util.HashSet r0 = r2.f37259d     // Catch: java.io.IOException -> L8d
            r0.add(r3)     // Catch: java.io.IOException -> L8d
        L5d:
            r5.updateCastVolumeFromSession()     // Catch: java.io.IOException -> L8d
            ce.e r0 = r5.castSession     // Catch: java.io.IOException -> L8d
            de.h r0 = r0.k()     // Catch: java.io.IOException -> L8d
            de.h$a r2 = r5.remoteMediaClientCallback     // Catch: java.io.IOException -> L8d
            r0.t(r2)     // Catch: java.io.IOException -> L8d
            de.h$d r2 = r5.progressListener     // Catch: java.io.IOException -> L8d
            r0.a(r2)     // Catch: java.io.IOException -> L8d
            de.d r2 = r0.f()     // Catch: java.io.IOException -> L8d
            if (r2 == 0) goto L85
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r2 = new com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader     // Catch: java.io.IOException -> L8d
            de.d r0 = r0.f()     // Catch: java.io.IOException -> L8d
            r2.<init>(r0)     // Catch: java.io.IOException -> L8d
            r5.queueLoader = r2     // Catch: java.io.IOException -> L8d
            r2.addListener(r5)     // Catch: java.io.IOException -> L8d
            return r1
        L85:
            java.lang.AssertionError r5 = new java.lang.AssertionError     // Catch: java.io.IOException -> L8d
            java.lang.String r0 = "Invalid MediaQueue"
            r5.<init>(r0)     // Catch: java.io.IOException -> L8d
            throw r5     // Catch: java.io.IOException -> L8d
        L8d:
            return r1
    }

    private p038be.C3121j createMediaLoadRequest(p038be.C3125n[] r18, int r19, int r20, long r21, boolean r23, org.json.JSONObject r24) {
            r17 = this;
            be.m r0 = new be.m
            r0.<init>()
            r0.b0()
            java.util.List r1 = java.util.Arrays.asList(r18)
            if (r1 != 0) goto L10
            r1 = 0
            goto L16
        L10:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>(r1)
            r1 = r2
        L16:
            r0.f36035g = r1
            r1 = r19
            r0.f36036h = r1
            r5 = r21
            r0.f36037j = r5
            r1 = r20
            r0.f36034f = r1
            be.m r3 = new be.m
            r3.<init>()
            java.lang.String r1 = r0.f36029a
            r3.f36029a = r1
            java.lang.String r1 = r0.f36030b
            r3.f36030b = r1
            int r1 = r0.f36031c
            r3.f36031c = r1
            java.lang.String r1 = r0.f36032d
            r3.f36032d = r1
            be.l r1 = r0.f36033e
            r3.f36033e = r1
            int r1 = r0.f36034f
            r3.f36034f = r1
            java.util.ArrayList r1 = r0.f36035g
            r3.f36035g = r1
            int r1 = r0.f36036h
            r3.f36036h = r1
            long r1 = r0.f36037j
            r3.f36037j = r1
            boolean r0 = r0.f36038k
            r3.f36038k = r0
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r23)
            be.j r1 = new be.j
            r12 = 0
            r13 = 0
            r2 = 0
            r7 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r9 = 0
            r11 = 0
            r14 = 0
            r15 = 0
            r10 = r24
            r1.<init>(r2, r3, r4, r5, r7, r9, r10, r11, r12, r13, r14, r15)
            return r1
    }

    public static /* synthetic */ void d(com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0, long r1, long r3) {
            r0.lambda$new$0(r1, r3)
            return
    }

    public static /* synthetic */ void e(com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0, com.apple.android.music.playback.queue.MediaQueueItemsFactory.MediaQueueItems r1) {
            r0.lambda$addMediaQueueItems$4(r1)
            return
    }

    public static /* synthetic */ void f(com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0, org.json.JSONObject r1) {
            r0.lambda$renewCastToken$1(r1)
            return
    }

    private com.apple.android.music.model.CollectionItemView[] filterItemsByContinuousPlayback(com.apple.android.music.model.CollectionItemView[] r6, boolean r7) {
            r5 = this;
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            int r0 = r6.length
            r1 = 0
            r2 = r1
        L8:
            if (r2 >= r0) goto L20
            r3 = r6[r2]
            boolean r4 = r3 instanceof com.apple.android.music.model.PlaybackItem
            if (r4 != 0) goto L11
            goto L1d
        L11:
            r4 = r3
            com.apple.android.music.model.PlaybackItem r4 = (com.apple.android.music.model.PlaybackItem) r4
            boolean r4 = r4.isContinuousPlayback()
            if (r4 != r7) goto L1d
            r5.add(r3)
        L1d:
            int r2 = r2 + 1
            goto L8
        L20:
            com.apple.android.music.model.CollectionItemView[] r6 = new com.apple.android.music.model.CollectionItemView[r1]
            java.lang.Object[] r5 = r5.toArray(r6)
            com.apple.android.music.model.CollectionItemView[] r5 = (com.apple.android.music.model.CollectionItemView[]) r5
            return r5
    }

    public static /* synthetic */ void g(com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0, p082de.C4929h.c r1) {
            r0.lambda$loadMediaQueueItems$3(r1)
            return
    }

    private com.apple.android.music.model.CollectionItemView[] getAutoplayItems(com.apple.android.music.model.CollectionItemView[] r2) {
            r1 = this;
            r0 = 1
            com.apple.android.music.model.CollectionItemView[] r1 = r1.filterItemsByContinuousPlayback(r2, r0)
            return r1
    }

    private com.apple.android.music.model.CollectionItemView[] getNonAutoplayItems(com.apple.android.music.model.CollectionItemView[] r2) {
            r1 = this;
            r0 = 0
            com.apple.android.music.model.CollectionItemView[] r1 = r1.filterItemsByContinuousPlayback(r2, r0)
            return r1
    }

    private java.lang.String getRemoteAndroidID(p082de.C4929h r3) {
            r2 = this;
            be.n r2 = r3.c()
            r3 = 0
            if (r2 == 0) goto L21
            org.json.JSONObject r2 = r2.f36049j
            if (r2 == 0) goto L21
            java.lang.String r0 = "ANDROID_ID"
            boolean r1 = r2.has(r0)
            if (r1 == 0) goto L21
            java.lang.String r3 = r2.getString(r0)     // Catch: java.lang.IllegalArgumentException -> L18 org.json.JSONException -> L1d
            goto L21
        L18:
            r2 = move-exception
            r2.printStackTrace()
            goto L21
        L1d:
            r2 = move-exception
            r2.printStackTrace()
        L21:
            return r3
    }

    private java.util.UUID getRemoteQueueUUID(p082de.C4929h r3) {
            r2 = this;
            be.n r2 = r3.c()
            r3 = 0
            if (r2 == 0) goto L2d
            org.json.JSONObject r2 = r2.f36049j
            if (r2 == 0) goto L2d
            java.lang.String r0 = "localQueueUUID"
            boolean r1 = r2.has(r0)
            if (r1 == 0) goto L2d
            java.lang.String r2 = r2.getString(r0)     // Catch: java.lang.IllegalArgumentException -> L22 org.json.JSONException -> L24
            boolean r0 = r2.isEmpty()     // Catch: java.lang.IllegalArgumentException -> L22 org.json.JSONException -> L24
            if (r0 != 0) goto L2d
            java.util.UUID r3 = java.util.UUID.fromString(r2)     // Catch: java.lang.IllegalArgumentException -> L22 org.json.JSONException -> L24
            goto L2d
        L22:
            r2 = move-exception
            goto L26
        L24:
            r2 = move-exception
            goto L2a
        L26:
            r2.printStackTrace()
            goto L2d
        L2a:
            r2.printStackTrace()
        L2d:
            return r3
    }

    private static java.lang.String getShuffleModeValue(int r1) {
            r0 = 1
            if (r1 == r0) goto L6
            java.lang.String r1 = "shuffleOff"
            return r1
        L6:
            java.lang.String r1 = "shuffleOn"
            return r1
    }

    public static /* synthetic */ void h(com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0, com.apple.android.music.playback.queue.MediaQueueItemsFactory.MediaQueueItems r1) {
            r0.lambda$loadMediaQueueItems$2(r1)
            return
    }

    private void handleAutoplayDisabled() {
            r1 = this;
            com.apple.android.music.player.mediarouter.cast.CastLocalClient r0 = r1.castLocalClient
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.getPlaybackQueueManager()
            r0.getCurrentIndex()
            com.apple.android.music.player.mediarouter.cast.CastLocalClient r0 = r1.castLocalClient
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.getPlaybackQueueManager()
            int r0 = r0.getCurrentIndex()
            r1.currentQueueIndex = r0
            return
    }

    private void handleCastPlaybackState(int r3) {
            r2 = this;
            r0 = 4
            if (r3 != r0) goto Ld
            r3 = 1
            r2.setBuffering(r3)
            com.apple.android.music.player.mediarouter.cast.CastLocalClient r2 = r2.castLocalClient
            r2.notifyBuffering()
            return
        Ld:
            r0 = 5
            r1 = 0
            if (r3 != r0) goto L20
            boolean r3 = r2.isBuffering()
            if (r3 == 0) goto L1f
            r2.setBuffering(r1)
            com.apple.android.music.player.mediarouter.cast.CastLocalClient r2 = r2.castLocalClient
            r2.notifyBuffering()
        L1f:
            return
        L20:
            boolean r0 = r2.isBuffering()
            if (r0 == 0) goto L2e
            r2.setBuffering(r1)
            com.apple.android.music.player.mediarouter.cast.CastLocalClient r0 = r2.castLocalClient
            r0.notifyBuffering()
        L2e:
            int r3 = convertToPlaybackState(r3)
            r2.setPlaybackState(r3)
            return
    }

    public static /* bridge */ /* synthetic */ com.apple.android.music.playback.queue.MediaQueueItemsFactory i(com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0) {
            com.apple.android.music.playback.queue.MediaQueueItemsFactory r0 = r0.castItemProducer
            return r0
    }

    private boolean isCastReady() {
            r1 = this;
            boolean r0 = r1.isCastValid()
            if (r0 == 0) goto L10
            boolean r0 = r1.isMessageChannelReady
            if (r0 == 0) goto L10
            boolean r0 = r1.wasInitialRemoteStatusUpdated
            if (r0 == 0) goto L10
            r0 = 1
            goto L11
        L10:
            r0 = 0
        L11:
            if (r0 != 0) goto L16
            r1.getAndroidID()
        L16:
            return r0
    }

    private boolean isCastValid() {
            r1 = this;
            ce.e r0 = r1.castSession
            if (r0 == 0) goto Lc
            boolean r0 = r0.c()
            if (r0 == 0) goto Lc
            r0 = 1
            goto Ld
        Lc:
            r0 = 0
        Ld:
            if (r0 != 0) goto L16
            ce.e r1 = r1.castSession
            if (r1 == 0) goto L16
            r1.c()
        L16:
            return r0
    }

    private boolean isHlsLiveRadio() {
            r0 = this;
            com.apple.android.music.player.mediarouter.cast.CastLocalClient r0 = r0.castLocalClient
            boolean r0 = r0.isLiveStreaming()
            return r0
    }

    private boolean isLocalDeviceQueue() {
            r1 = this;
            java.lang.String r0 = r1.deviceSessionId
            if (r0 == 0) goto L12
            java.lang.String r0 = r1.getAndroidID()
            java.lang.String r1 = r1.deviceSessionId
            boolean r1 = r0.equalsIgnoreCase(r1)
            if (r1 == 0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    private boolean isRadioQueue(com.apple.android.music.playback.queue.PlaybackQueueManager r1, int r2) {
            r0 = this;
            int r0 = r1.getItemCount()
            if (r0 <= 0) goto L12
            int r0 = r1.getContainerTypeAtIndex(r2)
            r1 = 3
            if (r0 == r1) goto L10
            r1 = 6
            if (r0 != r1) goto L12
        L10:
            r0 = 1
            return r0
        L12:
            r0 = 0
            return r0
    }

    public static /* bridge */ /* synthetic */ com.apple.android.music.player.mediarouter.cast.CastLocalClient j(com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0) {
            com.apple.android.music.player.mediarouter.cast.CastLocalClient r0 = r0.castLocalClient
            return r0
    }

    public static /* bridge */ /* synthetic */ p060ce.C3205e k(com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0) {
            ce.e r0 = r0.castSession
            return r0
    }

    public static /* bridge */ /* synthetic */ int l(com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0) {
            int r0 = r0.currentQueueIndex
            return r0
    }

    private /* synthetic */ void lambda$addMediaQueueItems$4(com.apple.android.music.playback.queue.MediaQueueItemsFactory.MediaQueueItems r3) {
            r2 = this;
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r3.getPlaybackQueueManager()
            be.n[] r1 = r3.getItems()
            int r3 = r3.getStartQueueIndex()
            r2.addMediaQueueItems(r0, r1, r3)
            return
    }

    private /* synthetic */ void lambda$loadMediaQueueItems$2(com.apple.android.music.playback.queue.MediaQueueItemsFactory.MediaQueueItems r10) {
            r9 = this;
            if (r10 == 0) goto L28
            be.n[] r0 = r10.getItems()
            if (r0 == 0) goto L28
            com.apple.android.music.playback.queue.PlaybackQueueManager r2 = r10.getPlaybackQueueManager()
            be.n[] r3 = r10.getItems()
            int r4 = r10.getStartQueueIndex()
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r10.getPlaybackQueueManager()
            int r5 = r0.getCurrentIndex()
            long r6 = r10.getStartPlaybackPosition()
            boolean r8 = r10.getPlayWhenReady()
            r1 = r9
            r1.loadMediaQueueItems(r2, r3, r4, r5, r6, r8)
        L28:
            return
    }

    private /* synthetic */ void lambda$loadMediaQueueItems$3(p082de.C4929h.c r2) {
            r1 = this;
            r0 = 0
            r1.seekInProgress = r0
            com.google.android.gms.common.api.Status r1 = r2.d()
            r1.a0()
            return
    }

    private /* synthetic */ void lambda$new$0(long r3, long r5) {
            r2 = this;
            boolean r5 = r2.seekInProgress
            if (r5 != 0) goto L1d
            long r5 = r2.currentPlaybackPosition
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 == 0) goto L1d
            long r5 = r3 - r5
            long r5 = java.lang.Math.abs(r5)
            r0 = 2000(0x7d0, double:9.88E-321)
            int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r5 <= 0) goto L1b
            com.apple.android.music.player.mediarouter.cast.CastLocalClient r5 = r2.castLocalClient
            r5.notifyPlaybackStatusUpdated()
        L1b:
            r2.currentPlaybackPosition = r3
        L1d:
            return
    }

    private /* synthetic */ void lambda$renewCastToken$1(org.json.JSONObject r1) throws java.lang.Throwable {
            r0 = this;
            if (r1 == 0) goto L8
            r0.bagInfo = r1
            r0.sendBag()
            return
        L8:
            r0.stop()
            return
    }

    private /* synthetic */ void lambda$replaceRemoteQueue$5(long r5, boolean r7, com.apple.android.music.playback.queue.PlaybackQueueManager r8) {
            r4 = this;
            r0 = 0
            r4.queueOverwriteInProgress = r0
            java.lang.String r1 = r4.getAndroidID()
            r4.deviceSessionId = r1
            java.util.UUID r1 = r8.getQueueUUID()
            boolean r2 = r4.wasInitialRemoteQueueLoaded
            if (r2 == 0) goto L24
            java.util.UUID r2 = r4.remoteQueueUUID
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L24
            r2 = 0
            r4.currentPlaybackPosition = r2
            r4.currentQueueIndex = r0
            r0 = -1
            r4.queueEndIndex = r0
            r4.remoteQueueUUID = r1
        L24:
            boolean r0 = r4.isCastReady()
            if (r0 == 0) goto L3d
            boolean r0 = r4.isHlsLiveRadio()
            if (r0 == 0) goto L34
            r4.loadHlsRadioStation()
            return
        L34:
            com.apple.android.music.playback.queue.MediaQueueItemsFactory r0 = r4.castItemProducer
            com.apple.android.music.playback.queue.MediaQueueItemsFactory$MediaQueueItems r5 = r0.createMediaQueueItems(r8, r5, r7)
            r4.loadMediaQueueItems(r5)
        L3d:
            return
    }

    private /* synthetic */ void lambda$seekToPositionInternal$6(long r1, p082de.C4929h.c r3) {
            r0 = this;
            com.google.android.gms.common.api.Status r1 = r3.d()
            r1.a0()
            r1 = 0
            r0.seekInProgress = r1
            return
    }

    private /* synthetic */ void lambda$updatePlaybackState$7() {
            r1 = this;
            ce.e r0 = r1.castSession
            de.h r0 = r0.k()
            int r0 = r0.h()
            r1.handleCastPlaybackState(r0)
            return
    }

    private void loadHlsRadioStation() {
            r22 = this;
            r0 = r22
            com.apple.android.music.player.mediarouter.cast.CastLocalClient r1 = r0.castLocalClient
            com.apple.android.music.playback.queue.PlaybackQueueManager r1 = r1.getPlaybackQueueManager()
            r2 = 0
            com.apple.android.music.playback.model.PlayerQueueItem r3 = r1.getItemAtIndex(r2)
            com.apple.android.music.playback.reporting.PlayActivityEventBuilder r4 = new com.apple.android.music.playback.reporting.PlayActivityEventBuilder
            r4.<init>()
            r5 = 1
            r4.eventType(r5)
            r1.populatePlayActivityEventForIndex(r4, r2)
            com.apple.android.music.playback.model.PlayerMediaItem r5 = r3.getItem()
            boolean r5 = r5.isLiveRadio()
            if (r5 == 0) goto L27
            r5 = 3
            r4.setPlayModeForContinuousPlayback(r5)
        L27:
            com.apple.android.music.playback.queue.MediaQueueItemsFactory r5 = r0.castItemProducer
            com.apple.android.music.playback.model.PlayerMediaItem r3 = r3.getItem()
            com.apple.android.music.playback.reporting.PlayActivityEvent r4 = r4.build()
            com.google.android.gms.cast.MediaInfo r7 = r5.getItemMediaInfo(r1, r3, r4, r2)
            if (r7 == 0) goto L59
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            ce.e r0 = r0.castSession
            de.h r0 = r0.k()
            be.j r6 = new be.j
            r17 = 0
            r18 = 0
            r8 = 0
            r10 = -1
            r12 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r14 = 0
            r15 = 0
            r16 = 0
            r19 = 0
            r20 = 0
            r6.<init>(r7, r8, r9, r10, r12, r14, r15, r16, r17, r18, r19, r20)
            r0.q(r6)
            return
        L59:
            com.apple.android.music.player.mediarouter.cast.CastLocalClient r0 = r0.castLocalClient
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2132017908(0x7f1402f4, float:1.9674108E38)
            java.lang.String r1 = r1.getString(r2)
            r2 = 2
            r0.notifyError(r2, r1)
            return
    }

    private void loadMediaQueueItems(com.apple.android.music.playback.queue.PlaybackQueueManager r14, p038be.C3125n[] r15, int r16, int r17, long r18, boolean r20) {
            r13 = this;
            r0 = r16
            r1 = r17
            r4 = r18
            java.util.UUID r2 = r14.getQueueUUID()
            int r6 = r15.length
            r13.queueSize = r6
            r13.queueStartIndex = r0
            int r6 = r14.getCurrentIndex()
            r13.currentQueueIndex = r6
            boolean r6 = r13.seekInProgress
            if (r6 != 0) goto L1b
            r13.startPlaybackPosition = r4
        L1b:
            int r6 = r13.queueEndIndex
            r7 = -1
            if (r6 != r7) goto L32
            ce.e r6 = r13.castSession
            de.h r6 = r6.k()
            com.apple.android.music.player.mediarouter.cast.CastLocalClient r8 = r13.castLocalClient
            com.apple.android.music.playback.queue.PlaybackQueueManager r8 = r8.getPlaybackQueueManager()
            int r6 = r13.getQueueEndIndexFromRemote(r6, r8)
            r13.queueEndIndex = r6
        L32:
            r6 = 1
            if (r0 > r1) goto L3b
            int r8 = r13.queueEndIndex
            if (r1 > r8) goto L3b
            r8 = r6
            goto L3c
        L3b:
            r8 = 0
        L3c:
            java.lang.String r9 = ""
            if (r2 == 0) goto L42
            r10 = r2
            goto L43
        L42:
            r10 = r9
        L43:
            r10.toString()
            ce.e r10 = r13.castSession
            de.h r10 = r10.k()
            if (r10 == 0) goto Ld0
            int r11 = r10.h()
            java.util.UUID r12 = r13.getRemoteQueueUUID(r10)
            java.util.Objects.toString(r12)
            if (r8 == 0) goto L97
            boolean r8 = r2.equals(r12)
            if (r8 != 0) goto L62
            goto L97
        L62:
            be.n r14 = r10.c()
            org.json.JSONObject r14 = r14.f36049j
            java.lang.String r0 = "localQueueItemId"
            java.lang.String r1 = "-1"
            java.lang.String r14 = r14.optString(r0, r1)
            long r0 = java.lang.Long.parseLong(r14)
            com.apple.android.music.player.mediarouter.cast.CastLocalClient r14 = r13.castLocalClient
            com.apple.android.music.playback.queue.PlaybackQueueManager r14 = r14.getPlaybackQueueManager()
            int r14 = r14.indexOfId(r0)
            r13.currentQueueIndex = r14
            com.apple.android.music.player.mediarouter.cast.CastLocalClient r14 = r13.castLocalClient
            com.apple.android.music.playback.queue.PlaybackQueueManager r14 = r14.getPlaybackQueueManager()
            int r14 = r13.getQueueEndIndexFromRemote(r10, r14)
            r13.queueEndIndex = r14
            int r14 = r13.currentQueueIndex
            com.apple.android.music.player.mediarouter.cast.CastLocalClient r0 = r13.castLocalClient
            r0.notifyCurrentItemChanged(r7, r14)
            r13.handleCastPlaybackState(r11)
            return
        L97:
            if (r12 == 0) goto L9a
            r9 = r12
        L9a:
            r9.toString()
            java.util.Objects.toString(r2)
            r13.forceMetadataUpdate = r6
            org.json.JSONObject r7 = r13.composeMediaQueueData(r14, r1)
            java.util.Objects.toString(r7)
            r8 = 0
            int r14 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r14 <= 0) goto Lb1
            r13.seekInProgress = r6
        Lb1:
            r13.mediaQueueLoadInProgress = r6
            int r2 = r1 - r0
            int r14 = r13.repeatMode
            int r14 = r13.convertToCastRepeatMode(r14)
            r0 = r13
            r3 = r14
            r1 = r15
            r6 = r20
            be.j r14 = r0.createMediaLoadRequest(r1, r2, r3, r4, r6, r7)
            com.google.android.gms.common.api.internal.BasePendingResult r14 = r10.q(r14)
            com.apple.android.music.player.mediarouter.cast.f r1 = new com.apple.android.music.player.mediarouter.cast.f
            r1.<init>(r13)
            r14.h(r1)
        Ld0:
            return
    }

    public static /* bridge */ /* synthetic */ boolean m(com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0) {
            boolean r0 = r0.forceMetadataUpdate
            return r0
    }

    private com.apple.android.music.playback.queue.PlaybackQueueItemProvider makeBaseItemProviderFromRemoteQueue(com.apple.android.music.model.CollectionItemView r3, com.apple.android.music.model.CollectionItemView[] r4) {
            r2 = this;
            boolean r0 = r3 instanceof com.apple.android.music.model.RadioStation
            r1 = 0
            if (r0 == 0) goto L22
            com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider$Builder r4 = new com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider$Builder
            r4.<init>()
            com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider$Builder r3 = r4.sourceItem(r3)
            com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider$Builder r3 = r3.setInsertionNotificationMode(r1)
            com.apple.android.music.playback.queue.radio.source.CastRadioQueueSource r4 = new com.apple.android.music.playback.queue.radio.source.CastRadioQueueSource
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r2 = r2.queueLoader
            r4.<init>(r2)
            com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider$Builder r2 = r3.radioQueueSource(r4)
            com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider r2 = r2.build()
            return r2
        L22:
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r2 = new com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder
            r2.<init>()
            com.apple.android.music.player.mediarouter.cast.CastItemsDataSource r3 = new com.apple.android.music.player.mediarouter.cast.CastItemsDataSource
            r3.<init>(r4)
            r4 = 0
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r2 = r2.dataSource(r3, r4)
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r2 = r2.setInsertionNotificationMode(r1)
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r2 = r2.build()
            return r2
    }

    private void moveItemInRemoteQueueInternal(int r2, int r3) {
            r1 = this;
            ce.e r1 = r1.castSession
            de.h r1 = r1.k()
            if (r1 == 0) goto L2c
            de.d r0 = r1.f()
            if (r0 == 0) goto L2c
            int r2 = r0.d(r2)
            r0 = -1
            if (r2 == r0) goto L2c
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            boolean r0 = r1.B()
            if (r0 != 0) goto L24
            p082de.C4929h.A()
            return
        L24:
            de.o r0 = new de.o
            r0.<init>(r1, r2, r3)
            p082de.C4929h.D(r0)
        L2c:
            return
    }

    public static /* bridge */ /* synthetic */ boolean n(com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0) {
            boolean r0 = r0.mediaQueueLoadInProgress
            return r0
    }

    public static /* bridge */ /* synthetic */ boolean o(com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0) {
            boolean r0 = r0.playWhenReady
            return r0
    }

    private void onMessageReceivedInternal(java.lang.String r12) {
            r11 = this;
            java.lang.String r0 = "Chromecast error received: "
            r1 = 1
            if (r12 == 0) goto L1c7
            r2 = 0
            gk.r r3 = com.apple.android.music.utils.B0.f51059a     // Catch: java.lang.Exception -> L11
            gk.l r3 = r3.e(r12)     // Catch: java.lang.Exception -> L11
            gk.y r3 = gk.m.k(r3)     // Catch: java.lang.Exception -> L11
            goto L12
        L11:
            r3 = r2
        L12:
            if (r3 == 0) goto L1c7
            java.lang.String r4 = "localQueueItemIndex"
            gk.l r4 = r3.d(r4)     // Catch: java.lang.Exception -> L1c7
            java.lang.String r5 = "localQueueItemId"
            gk.l r5 = r3.d(r5)     // Catch: java.lang.Exception -> L1c7
            java.lang.String r6 = "queueSize"
            gk.l r6 = r3.d(r6)     // Catch: java.lang.Exception -> L1c7
            java.lang.String r7 = "currentIndex"
            gk.l r7 = r3.d(r7)     // Catch: java.lang.Exception -> L1c7
            java.lang.String r8 = "status"
            r3.d(r8)     // Catch: java.lang.Exception -> L1c7
            boolean r8 = r11.wasInitialRemoteStatusUpdated     // Catch: java.lang.Exception -> L1c7
            if (r8 != 0) goto La5
            java.lang.String r8 = "ANDROID_ID"
            gk.l r8 = r3.d(r8)     // Catch: java.lang.Exception -> L1c7
            java.lang.String r9 = r11.getAndroidID()     // Catch: java.lang.Exception -> L1c7
            if (r8 == 0) goto L9c
            boolean r10 = r8 instanceof gk.B     // Catch: java.lang.Exception -> L1c7
            if (r10 == 0) goto L48
            gk.B r8 = (gk.B) r8     // Catch: java.lang.Exception -> L1c7
            goto L49
        L48:
            r8 = r2
        L49:
            if (r8 == 0) goto L50
            java.lang.String r8 = gk.m.g(r8)     // Catch: java.lang.Exception -> L1c7
            goto L51
        L50:
            r8 = r2
        L51:
            java.lang.String r10 = "ASSISTANT"
            boolean r10 = r8.equalsIgnoreCase(r10)     // Catch: java.lang.Exception -> L1c7
            if (r10 == 0) goto L84
            r11.queueOverwriteInProgress = r1     // Catch: java.lang.Exception -> L1c7
            r11.deviceSessionId = r8     // Catch: java.lang.Exception -> L1c7
            r8 = 0
            r11.queueStartIndex = r8     // Catch: java.lang.Exception -> L1c7
            if (r6 == 0) goto L6d
            java.lang.Integer r8 = com.apple.android.music.utils.B0.j(r6)     // Catch: java.lang.Exception -> L1c7
            int r8 = r8.intValue()     // Catch: java.lang.Exception -> L1c7
            int r8 = r8 - r1
            r11.queueEndIndex = r8     // Catch: java.lang.Exception -> L1c7
        L6d:
            if (r7 == 0) goto L79
            java.lang.Integer r8 = com.apple.android.music.utils.B0.j(r7)     // Catch: java.lang.Exception -> L1c7
            int r8 = r8.intValue()     // Catch: java.lang.Exception -> L1c7
            r11.currentQueueIndex = r8     // Catch: java.lang.Exception -> L1c7
        L79:
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r8 = r11.queueLoader     // Catch: java.lang.Exception -> L1c7
            r8.reset()     // Catch: java.lang.Exception -> L1c7
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r8 = r11.queueLoader     // Catch: java.lang.Exception -> L1c7
            r8.startLoading()     // Catch: java.lang.Exception -> L1c7
            goto La3
        L84:
            boolean r10 = r8.equalsIgnoreCase(r9)     // Catch: java.lang.Exception -> L1c7
            if (r10 != 0) goto L94
            r11.queueOverwriteInProgress = r1     // Catch: java.lang.Exception -> L1c7
            r11.deviceSessionId = r8     // Catch: java.lang.Exception -> L1c7
            com.apple.android.music.player.mediarouter.cast.CastLocalClient r8 = r11.castLocalClient     // Catch: java.lang.Exception -> L1c7
            r8.notifyRequiresQueueOverwrite()     // Catch: java.lang.Exception -> L1c7
            goto La3
        L94:
            r11.deviceSessionId = r9     // Catch: java.lang.Exception -> L1c7
            com.apple.android.music.player.mediarouter.cast.CastLocalClient r8 = r11.castLocalClient     // Catch: java.lang.Exception -> L1c7
            r8.notifyInitComplete()     // Catch: java.lang.Exception -> L1c7
            goto La3
        L9c:
            r11.deviceSessionId = r9     // Catch: java.lang.Exception -> L1c7
            com.apple.android.music.player.mediarouter.cast.CastLocalClient r8 = r11.castLocalClient     // Catch: java.lang.Exception -> L1c7
            r8.notifyInitComplete()     // Catch: java.lang.Exception -> L1c7
        La3:
            r11.wasInitialRemoteStatusUpdated = r1     // Catch: java.lang.Exception -> L1c7
        La5:
            boolean r8 = r11.wasInitialRemoteQueueLoaded     // Catch: java.lang.Exception -> L1c7
            if (r8 != 0) goto L135
            java.lang.String r8 = "localQueueUUID"
            gk.l r8 = r3.d(r8)     // Catch: java.lang.Exception -> L1c7
            if (r8 == 0) goto L135
            boolean r9 = r8 instanceof gk.B     // Catch: java.lang.Exception -> L1c7
            if (r9 == 0) goto Lb8
            gk.B r8 = (gk.B) r8     // Catch: java.lang.Exception -> L1c7
            goto Lb9
        Lb8:
            r8 = r2
        Lb9:
            if (r8 == 0) goto Lc0
            java.lang.String r8 = gk.m.g(r8)     // Catch: java.lang.Exception -> L1c7
            goto Lc1
        Lc0:
            r8 = r2
        Lc1:
            java.util.UUID r8 = java.util.UUID.fromString(r8)     // Catch: java.lang.Exception -> L1c7
            r11.remoteQueueUUID = r8     // Catch: java.lang.Exception -> L1c7
            java.util.Objects.toString(r8)     // Catch: java.lang.Exception -> L1c7
            java.lang.String r8 = "currentPosition"
            gk.l r8 = r3.d(r8)     // Catch: java.lang.Exception -> L1c7
            if (r8 == 0) goto Le8
            boolean r9 = r8 instanceof gk.B     // Catch: java.lang.Exception -> L1c7
            if (r9 == 0) goto Ld9
            gk.B r8 = (gk.B) r8     // Catch: java.lang.Exception -> L1c7
            goto Lda
        Ld9:
            r8 = r2
        Lda:
            if (r8 == 0) goto Le1
            java.lang.Long r8 = gk.m.n(r8)     // Catch: java.lang.Exception -> L1c7
            goto Le2
        Le1:
            r8 = r2
        Le2:
            long r8 = r8.longValue()     // Catch: java.lang.Exception -> L1c7
            r11.currentPlaybackPosition = r8     // Catch: java.lang.Exception -> L1c7
        Le8:
            if (r4 == 0) goto L133
            if (r5 == 0) goto L133
            if (r6 == 0) goto L133
            if (r7 == 0) goto L133
            com.apple.android.music.player.mediarouter.cast.CastLocalClient r4 = r11.castLocalClient     // Catch: java.lang.Exception -> L1c7
            com.apple.android.music.playback.queue.PlaybackQueueManager r4 = r4.getPlaybackQueueManager()     // Catch: java.lang.Exception -> L1c7
            boolean r8 = r5 instanceof gk.B     // Catch: java.lang.Exception -> L1c7
            if (r8 == 0) goto Lfe
            r8 = r5
            gk.B r8 = (gk.B) r8     // Catch: java.lang.Exception -> L1c7
            goto Lff
        Lfe:
            r8 = r2
        Lff:
            if (r8 == 0) goto L106
            java.lang.Long r8 = gk.m.n(r8)     // Catch: java.lang.Exception -> L1c7
            goto L107
        L106:
            r8 = r2
        L107:
            long r8 = r8.longValue()     // Catch: java.lang.Exception -> L1c7
            int r4 = r4.indexOfId(r8)     // Catch: java.lang.Exception -> L1c7
            r11.currentQueueIndex = r4     // Catch: java.lang.Exception -> L1c7
            java.lang.Integer r6 = com.apple.android.music.utils.B0.j(r6)     // Catch: java.lang.Exception -> L1c7
            int r6 = r6.intValue()     // Catch: java.lang.Exception -> L1c7
            java.lang.Integer r7 = com.apple.android.music.utils.B0.j(r7)     // Catch: java.lang.Exception -> L1c7
            int r7 = r7.intValue()     // Catch: java.lang.Exception -> L1c7
            int r6 = r6 - r7
            int r6 = r6 + r4
            int r6 = r6 - r1
            r11.queueEndIndex = r6     // Catch: java.lang.Exception -> L1c7
            boolean r4 = r5 instanceof gk.B     // Catch: java.lang.Exception -> L1c7
            if (r4 == 0) goto L12d
            gk.B r5 = (gk.B) r5     // Catch: java.lang.Exception -> L1c7
            goto L12e
        L12d:
            r5 = r2
        L12e:
            if (r5 == 0) goto L133
            gk.m.n(r5)     // Catch: java.lang.Exception -> L1c7
        L133:
            r11.wasInitialRemoteQueueLoaded = r1     // Catch: java.lang.Exception -> L1c7
        L135:
            int r4 = r11.queueEndIndex     // Catch: java.lang.Exception -> L1c7
            r5 = -1
            if (r4 != r5) goto L14c
            ce.e r4 = r11.castSession     // Catch: java.lang.Exception -> L1c7
            de.h r4 = r4.k()     // Catch: java.lang.Exception -> L1c7
            com.apple.android.music.player.mediarouter.cast.CastLocalClient r6 = r11.castLocalClient     // Catch: java.lang.Exception -> L1c7
            com.apple.android.music.playback.queue.PlaybackQueueManager r6 = r6.getPlaybackQueueManager()     // Catch: java.lang.Exception -> L1c7
            int r4 = r11.getQueueEndIndexFromRemote(r4, r6)     // Catch: java.lang.Exception -> L1c7
            r11.queueEndIndex = r4     // Catch: java.lang.Exception -> L1c7
        L14c:
            java.lang.String r4 = "error"
            gk.l r3 = r3.d(r4)     // Catch: java.lang.Exception -> L1c7
            if (r3 == 0) goto L1c7
            boolean r4 = r3 instanceof gk.y     // Catch: java.lang.Exception -> L1c7
            if (r4 == 0) goto L15b
            gk.y r3 = (gk.y) r3     // Catch: java.lang.Exception -> L1c7
            goto L15c
        L15b:
            r3 = r2
        L15c:
            if (r3 == 0) goto L1bb
            java.lang.String r4 = "errorCode"
            gk.l r4 = r3.d(r4)     // Catch: java.lang.Exception -> L1c7
            java.util.Objects.toString(r4)     // Catch: java.lang.Exception -> L1c7
            boolean r6 = r4 instanceof gk.B     // Catch: java.lang.Exception -> L1c7
            if (r6 == 0) goto L16e
            gk.B r4 = (gk.B) r4     // Catch: java.lang.Exception -> L1c7
            goto L16f
        L16e:
            r4 = r2
        L16f:
            if (r4 == 0) goto L176
            java.lang.String r4 = gk.m.g(r4)     // Catch: java.lang.Exception -> L1c7
            goto L177
        L176:
            r4 = r2
        L177:
            java.lang.String r6 = "MK_LICENSE_ISSUE"
            boolean r6 = r6.equalsIgnoreCase(r4)     // Catch: java.lang.Exception -> L1c7
            if (r6 == 0) goto L183
            r11.stop()     // Catch: java.lang.Exception -> L1c7
            goto L19b
        L183:
            java.lang.String r6 = "MK_EXPIRED_TOKEN"
            boolean r6 = r6.equalsIgnoreCase(r4)     // Catch: java.lang.Exception -> L1c7
            if (r6 != 0) goto L193
            java.lang.String r6 = "MK_INSTANCE_ERROR"
            boolean r4 = r6.equalsIgnoreCase(r4)     // Catch: java.lang.Exception -> L1c7
            if (r4 == 0) goto L19b
        L193:
            r11.stop()     // Catch: java.lang.Exception -> L1c7
            r11.bagInfo = r2     // Catch: java.lang.Exception -> L1c7
            r11.renewCastToken()     // Catch: java.lang.Exception -> L1c7
        L19b:
            java.lang.String r4 = "customData"
            gk.l r3 = r3.d(r4)     // Catch: java.lang.Exception -> L1c7
            boolean r4 = r3 instanceof gk.y     // Catch: java.lang.Exception -> L1c7
            if (r4 == 0) goto L1a8
            r2 = r3
            gk.y r2 = (gk.y) r2     // Catch: java.lang.Exception -> L1c7
        L1a8:
            if (r2 == 0) goto L1bb
            java.lang.String r3 = "dialog"
            gk.l r3 = r2.d(r3)     // Catch: java.lang.Exception -> L1c7
            if (r3 == 0) goto L1bb
            com.apple.android.music.player.mediarouter.cast.CastErrorHandler r3 = r11.castErrorHandler     // Catch: java.lang.Exception -> L1c7
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Exception -> L1c7
            r3.handleError(r2)     // Catch: java.lang.Exception -> L1c7
        L1bb:
            com.apple.android.music.player.mediarouter.cast.CastRemoteErrorException r2 = new com.apple.android.music.player.mediarouter.cast.CastRemoteErrorException     // Catch: java.lang.Exception -> L1c7
            java.lang.String r12 = r0.concat(r12)     // Catch: java.lang.Exception -> L1c7
            r2.<init>(r12, r5)     // Catch: java.lang.Exception -> L1c7
            p080dc.c.c(r2)     // Catch: java.lang.Exception -> L1c7
        L1c7:
            boolean r12 = r11.isMessageChannelReady
            if (r12 != 0) goto L1e6
            r11.isMessageChannelReady = r1
            boolean r12 = r11.isCastReady()
            if (r12 == 0) goto L1e6
            com.apple.android.music.playback.queue.MediaQueueItemsFactory r12 = r11.castItemProducer
            com.apple.android.music.player.mediarouter.cast.CastLocalClient r0 = r11.castLocalClient
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.getPlaybackQueueManager()
            long r1 = r11.startPlaybackPosition
            boolean r3 = r11.playWhenReady
            com.apple.android.music.playback.queue.MediaQueueItemsFactory$MediaQueueItems r12 = r12.createMediaQueueItems(r0, r1, r3)
            r11.loadMediaQueueItems(r12)
        L1e6:
            return
    }

    public static /* bridge */ /* synthetic */ int p(com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0) {
            int r0 = r0.queueEndIndex
            return r0
    }

    private void pauseInternal() {
            r2 = this;
            boolean r0 = r2.isCastReady()
            if (r0 != 0) goto L7
            goto L2d
        L7:
            ce.e r2 = r2.castSession
            de.h r2 = r2.k()
            if (r2 == 0) goto L2d
            int r0 = r2.h()
            r1 = 2
            if (r0 != r1) goto L2d
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            boolean r0 = r2.B()
            if (r0 != 0) goto L25
            p082de.C4929h.A()
            return
        L25:
            de.s r0 = new de.s
            r0.<init>(r2)
            p082de.C4929h.D(r0)
        L2d:
            return
    }

    private void playInternal() {
            r5 = this;
            r5.isCastValid()
            boolean r0 = r5.isCastReady()
            r1 = 1
            if (r0 != 0) goto Ld
            r5.playWhenReady = r1
            return
        Ld:
            ce.e r0 = r5.castSession
            de.h r0 = r0.k()
            if (r0 == 0) goto L91
            int r2 = r0.h()
            if (r2 == 0) goto L8f
            if (r2 == r1) goto L61
            r3 = 2
            if (r2 == r3) goto L5d
            r3 = 3
            if (r2 == r3) goto L36
            r0 = 4
            if (r2 == r0) goto L8f
            r0 = 5
            if (r2 != r0) goto L2a
            goto L8f
        L2a:
            java.lang.AssertionError r5 = new java.lang.AssertionError
            java.lang.String r0 = "playInternal() unknown state: "
            java.lang.String r0 = F9.c.a(r2, r0)
            r5.<init>(r0)
            throw r5
        L36:
            de.d r5 = r0.f()
            if (r5 == 0) goto L91
            int r1 = r5.b()
            if (r1 <= 0) goto L91
            r5.b()
            java.lang.String r5 = "Must be called from the main thread."
            p283ne.C5538m.d(r5)
            boolean r5 = r0.B()
            if (r5 != 0) goto L54
            p082de.C4929h.A()
            return
        L54:
            de.u r5 = new de.u
            r5.<init>(r0)
            p082de.C4929h.D(r5)
            return
        L5d:
            r0 = 0
            r5.playWhenReady = r0
            return
        L61:
            de.d r0 = r0.f()
            r5.playWhenReady = r1
            if (r0 == 0) goto L6f
            int r0 = r0.b()
            if (r0 != 0) goto L91
        L6f:
            boolean r0 = r5.isHlsLiveRadio()
            if (r0 == 0) goto L79
            r5.loadHlsRadioStation()
            return
        L79:
            com.apple.android.music.playback.queue.MediaQueueItemsFactory r0 = r5.castItemProducer
            com.apple.android.music.player.mediarouter.cast.CastLocalClient r1 = r5.castLocalClient
            com.apple.android.music.playback.queue.PlaybackQueueManager r1 = r1.getPlaybackQueueManager()
            long r2 = r5.getCurrentPosition()
            boolean r4 = r5.playWhenReady
            com.apple.android.music.playback.queue.MediaQueueItemsFactory$MediaQueueItems r0 = r0.createMediaQueueItems(r1, r2, r4)
            r5.loadMediaQueueItems(r0)
            return
        L8f:
            r5.playWhenReady = r1
        L91:
            return
    }

    public static /* bridge */ /* synthetic */ long q(com.apple.android.music.player.mediarouter.cast.CastRemoteClient r2) {
            long r0 = r2.startPlaybackPosition
            return r0
    }

    public static /* bridge */ /* synthetic */ void r(com.apple.android.music.player.mediarouter.cast.CastRemoteClient r2) {
            r0 = 0
            r2.currentPlaybackPosition = r0
            return
    }

    private void removeItemFromRemoteQueueInternal(com.apple.android.music.playback.queue.PlaybackQueueManager r1, int r2) {
            r0 = this;
            r1.getItemCount()
            ce.e r0 = r0.castSession
            de.h r0 = r0.k()
            if (r0 == 0) goto L2f
            de.d r1 = r0.f()
            if (r1 == 0) goto L2f
            int r1 = r1.d(r2)
            r2 = -1
            if (r1 == r2) goto L2f
            java.lang.String r2 = "Must be called from the main thread."
            p283ne.C5538m.d(r2)
            boolean r2 = r0.B()
            if (r2 != 0) goto L27
            p082de.C4929h.A()
            return
        L27:
            de.m r2 = new de.m
            r2.<init>(r0, r1)
            p082de.C4929h.D(r2)
        L2f:
            return
    }

    private void renewCastToken() {
            r3 = this;
            com.apple.android.music.player.mediarouter.cast.MusicTokenProvider r0 = r3.musicTokenProvider     // Catch: java.lang.Exception -> L12
            r1 = 1
            zh.m r0 = r0.fetchCastBag(r1)     // Catch: java.lang.Exception -> L12
            I3.B r1 = new I3.B     // Catch: java.lang.Exception -> L12
            r1.<init>(r3)     // Catch: java.lang.Exception -> L12
            Fh.a$j r2 = Fh.a.f4432e     // Catch: java.lang.Exception -> L12
            r0.j(r1, r2)     // Catch: java.lang.Exception -> L12
            return
        L12:
            r0 = move-exception
            r0.getMessage()
            r3.stop()
            return
    }

    public static /* bridge */ /* synthetic */ void s(com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0, int r1) {
            r0.currentQueueIndex = r1
            return
    }

    private void seekToPositionInternal(long r5) {
            r4 = this;
            boolean r0 = r4.isCastReady()
            if (r0 != 0) goto L9
            r4.startPlaybackPosition = r5
            return
        L9:
            ce.e r0 = r4.castSession
            de.h r0 = r0.k()
            if (r0 == 0) goto L58
            int r1 = r0.h()
            r0.o()
            r0.n()
            r2 = 1
            if (r1 == 0) goto L54
            if (r1 == r2) goto L54
            r3 = 2
            if (r1 == r3) goto L39
            r3 = 3
            if (r1 == r3) goto L39
            r0 = 4
            if (r1 == r0) goto L54
            r0 = 5
            if (r1 != r0) goto L2d
            goto L54
        L2d:
            java.lang.AssertionError r4 = new java.lang.AssertionError
            java.lang.String r5 = "seekToPositionInternal() unknown state: "
            java.lang.String r5 = F9.c.a(r1, r5)
            r4.<init>(r5)
            throw r4
        L39:
            r4.currentPlaybackPosition = r5
            be.o r1 = new be.o
            r1.<init>(r5)
            com.google.android.gms.common.api.internal.BasePendingResult r0 = r0.u(r1)
            com.apple.android.music.player.mediarouter.cast.e r1 = new com.apple.android.music.player.mediarouter.cast.e
            r1.<init>(r4, r5)
            r0.h(r1)
            r4.seekInProgress = r2
            com.apple.android.music.player.mediarouter.cast.CastLocalClient r4 = r4.castLocalClient
            r4.notifyBuffering()
            return
        L54:
            r4.seekInProgress = r2
            r4.startPlaybackPosition = r5
        L58:
            return
    }

    private void sendBagInternal() {
            r6 = this;
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q     // Catch: java.lang.Exception -> L84
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()     // Catch: java.lang.Exception -> L84
            ce.e r1 = r6.castSession     // Catch: java.lang.Exception -> L84
            if (r1 == 0) goto L79
            org.json.JSONObject r1 = r6.bagInfo     // Catch: java.lang.Exception -> L84
            if (r1 == 0) goto L79
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L84
            org.json.JSONObject r2 = r6.bagInfo     // Catch: java.lang.Exception -> L84
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Exception -> L84
            r1.<init>(r2)     // Catch: java.lang.Exception -> L84
            java.lang.String r2 = "deviceLang"
            android.content.res.Resources r0 = r0.getResources()     // Catch: java.lang.Exception -> L84
            android.content.res.Configuration r0 = r0.getConfiguration()     // Catch: java.lang.Exception -> L84
            java.util.Locale r0 = r0.locale     // Catch: java.lang.Exception -> L84
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L84
            r1.put(r2, r0)     // Catch: java.lang.Exception -> L84
            java.lang.String r0 = "namespace_key"
            java.lang.String r2 = "urn:x-cast:applemusic"
            r1.put(r0, r2)     // Catch: java.lang.Exception -> L84
            java.lang.String r0 = "useListeningHistory"
            boolean r2 = p202ja.C5143u0.d()     // Catch: java.lang.Exception -> L84
            r1.put(r0, r2)     // Catch: java.lang.Exception -> L84
            lb.b r0 = D1.v.e()     // Catch: java.lang.Exception -> L84
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.a()     // Catch: java.lang.Exception -> L84
            com.apple.android.music.storeapi.model.Account r0 = r0.activeAccount()     // Catch: java.lang.Exception -> L84
            r2 = 1
            java.lang.String r3 = "autoPlay"
            r4 = 0
            if (r0 == 0) goto L5a
            com.apple.android.music.storeapi.model.AccountFlags r5 = r0.flags()     // Catch: java.lang.Exception -> L84
            boolean r5 = r5.hasFlag(r3)     // Catch: java.lang.Exception -> L84
            if (r5 == 0) goto L5a
            r5 = r2
            goto L5b
        L5a:
            r5 = r4
        L5b:
            if (r5 == 0) goto L70
            if (r5 == 0) goto L6a
            com.apple.android.music.storeapi.model.AccountFlags r0 = r0.flags()     // Catch: java.lang.Exception -> L84
            boolean r0 = r0.getFlag(r3, r4)     // Catch: java.lang.Exception -> L84
            if (r0 == 0) goto L6a
            goto L6b
        L6a:
            r2 = r4
        L6b:
            java.lang.String r0 = "continuousPlayback"
            r1.put(r0, r2)     // Catch: java.lang.Exception -> L84
        L70:
            r1.toString()     // Catch: java.lang.Exception -> L84
            java.lang.String r0 = "bag"
            r6.sendMessageToCast(r0, r1)     // Catch: java.lang.Exception -> L84
            return
        L79:
            com.apple.android.music.player.mediarouter.cast.CastRemoteErrorException r6 = new com.apple.android.music.player.mediarouter.cast.CastRemoteErrorException     // Catch: java.lang.Exception -> L84
            java.lang.String r0 = "sendBagInternal ERROR invalid bagInfo"
            r1 = -1
            r6.<init>(r0, r1)     // Catch: java.lang.Exception -> L84
            p080dc.c.c(r6)     // Catch: java.lang.Exception -> L84
        L84:
            return
    }

    private void sendMessageToCast(java.lang.String r2, java.lang.Object r3) {
            r1 = this;
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            r0.put(r2, r3)     // Catch: org.json.JSONException -> L8
        L8:
            r0.toString()
            ce.e r1 = r1.castSession
            java.lang.String r2 = r0.toString()
            r1.getClass()
            java.lang.String r3 = "Must be called from the main thread."
            p283ne.C5538m.d(r3)
            be.Q r1 = r1.f37264i
            r3 = 0
            if (r1 != 0) goto L32
            com.google.android.gms.common.api.Status r1 = new com.google.android.gms.common.api.Status
            r2 = 17
            r1.<init>(r2, r3, r3, r3)
            le.o r2 = new le.o
            android.os.Looper r3 = android.os.Looper.getMainLooper()
            r2.<init>(r3)
            r2.g(r1)
            goto L4f
        L32:
            java.lang.String r0 = "urn:x-cast:applemusic"
            Ve.F r1 = r1.l(r0, r2)
            com.google.android.gms.internal.cast.e0 r2 = new com.google.android.gms.internal.cast.e0
            r2.<init>(r3)
            com.google.android.gms.internal.cast.g0 r3 = new com.google.android.gms.internal.cast.g0
            r3.<init>(r2)
            r1.f(r3)
            com.google.android.gms.internal.cast.f0 r3 = new com.google.android.gms.internal.cast.f0
            r3.<init>()
            r3.f53122a = r2
            r1.d(r3)
        L4f:
            return
    }

    private void setBuffering(boolean r1) {
            r0 = this;
            r0.isBuffering = r1
            return
    }

    private void setRepeatModeInternal(int r2) {
            r1 = this;
            boolean r0 = r1.isCastReady()
            if (r0 != 0) goto L7
            goto L2a
        L7:
            ce.e r0 = r1.castSession
            de.h r0 = r0.k()
            if (r0 == 0) goto L2a
            int r1 = r1.convertToCastRepeatMode(r2)
            java.lang.String r2 = "Must be called from the main thread."
            p283ne.C5538m.d(r2)
            boolean r2 = r0.B()
            if (r2 != 0) goto L22
            p082de.C4929h.A()
            return
        L22:
            de.l r2 = new de.l
            r2.<init>(r0, r1)
            p082de.C4929h.D(r2)
        L2a:
            return
    }

    private void skipToItemAtIndexInternal(int r4) {
            r3 = this;
            int r0 = r3.queueStartIndex
            int r4 = r4 - r0
            boolean r0 = r3.isCastValid()
            if (r0 != 0) goto La
            return
        La:
            ce.e r0 = r3.castSession
            de.h r0 = r0.k()
            if (r0 == 0) goto L3e
            de.d r1 = r0.f()
            if (r1 == 0) goto L3e
            int r4 = r1.d(r4)
            r2 = -1
            if (r4 == r2) goto L3b
            java.lang.String r1 = "Must be called from the main thread."
            p283ne.C5538m.d(r1)
            boolean r1 = r0.B()
            if (r1 != 0) goto L2e
            p082de.C4929h.A()
            goto L36
        L2e:
            de.n r1 = new de.n
            r1.<init>(r0, r4)
            p082de.C4929h.D(r1)
        L36:
            r0 = 0
            r3.startPlaybackPosition = r0
            goto L3e
        L3b:
            r1.b()
        L3e:
            com.apple.android.music.player.mediarouter.cast.CastLocalClient r3 = r3.castLocalClient
            r3.notifyBuffering()
            return
    }

    private void skipToNextItemInternal() {
            r1 = this;
            boolean r0 = r1.isCastValid()
            if (r0 != 0) goto L7
            return
        L7:
            ce.e r0 = r1.castSession
            de.h r0 = r0.k()
            if (r0 == 0) goto L12
            r0.r()
        L12:
            com.apple.android.music.player.mediarouter.cast.CastLocalClient r1 = r1.castLocalClient
            r1.notifyBuffering()
            return
    }

    private void skipToPreviousItemInternal() {
            r1 = this;
            boolean r0 = r1.isCastValid()
            if (r0 != 0) goto L7
            return
        L7:
            ce.e r0 = r1.castSession
            de.h r0 = r0.k()
            if (r0 == 0) goto L12
            r0.s()
        L12:
            com.apple.android.music.player.mediarouter.cast.CastLocalClient r1 = r1.castLocalClient
            r1.notifyBuffering()
            return
    }

    private void stopInternal() {
            r2 = this;
            boolean r0 = r2.isCastValid()
            if (r0 != 0) goto L7
            goto L2a
        L7:
            ce.e r0 = r2.castSession
            de.h r0 = r0.k()
            if (r0 == 0) goto L2a
            java.lang.String r1 = "Must be called from the main thread."
            p283ne.C5538m.d(r1)
            boolean r1 = r0.B()
            if (r1 != 0) goto L1e
            p082de.C4929h.A()
            goto L26
        L1e:
            de.t r1 = new de.t
            r1.<init>(r0)
            p082de.C4929h.D(r1)
        L26:
            r0 = 0
            r2.startPlaybackPosition = r0
        L2a:
            return
    }

    public static /* bridge */ /* synthetic */ void t(com.apple.android.music.player.mediarouter.cast.CastRemoteClient r1) {
            r0 = 0
            r1.forceMetadataUpdate = r0
            return
    }

    public static /* bridge */ /* synthetic */ void u(com.apple.android.music.player.mediarouter.cast.CastRemoteClient r1) {
            r0 = 0
            r1.playWhenReady = r0
            return
    }

    private void updateCastVolumeFromSession() {
            r2 = this;
            boolean r0 = r2.isCastValid()
            if (r0 == 0) goto L2f
            ce.e r0 = r2.castSession     // Catch: java.lang.Exception -> L2f
            double r0 = r0.l()     // Catch: java.lang.Exception -> L2f
            float r0 = (float) r0     // Catch: java.lang.Exception -> L2f
            r2.castVolume = r0     // Catch: java.lang.Exception -> L2f
            ce.e r0 = r2.castSession     // Catch: java.lang.Exception -> L2f
            r0.getClass()     // Catch: java.lang.Exception -> L2f
            java.lang.String r1 = "Must be called from the main thread."
            p283ne.C5538m.d(r1)     // Catch: java.lang.Exception -> L2f
            be.Q r0 = r0.f37264i     // Catch: java.lang.Exception -> L2f
            if (r0 == 0) goto L2c
            boolean r1 = r0.j()     // Catch: java.lang.Exception -> L2f
            if (r1 == 0) goto L2c
            r0.i()     // Catch: java.lang.Exception -> L2f
            boolean r0 = r0.f35949x     // Catch: java.lang.Exception -> L2f
            if (r0 == 0) goto L2c
            r0 = 1
            goto L2d
        L2c:
            r0 = 0
        L2d:
            r2.castIsMuted = r0     // Catch: java.lang.Exception -> L2f
        L2f:
            return
    }

    private void updateContinuousPlaybackInternal(boolean r4) {
            r3 = this;
            ce.e r0 = r3.castSession     // Catch: java.lang.Exception -> L19
            if (r0 == 0) goto Le
            java.lang.String r0 = "continuousPlayback"
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r4)     // Catch: java.lang.Exception -> L19
            r3.sendMessageToCast(r0, r1)     // Catch: java.lang.Exception -> L19
            goto L19
        Le:
            com.apple.android.music.player.mediarouter.cast.CastRemoteErrorException r0 = new com.apple.android.music.player.mediarouter.cast.CastRemoteErrorException     // Catch: java.lang.Exception -> L19
            java.lang.String r1 = "updateContinuousPlaybackInternal() ERROR invalid continuousPlayback"
            r2 = -1
            r0.<init>(r1, r2)     // Catch: java.lang.Exception -> L19
            p080dc.c.c(r0)     // Catch: java.lang.Exception -> L19
        L19:
            com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader r0 = r3.queueLoader
            r0.onContinuousPlaybackChanged(r4)
            if (r4 != 0) goto L23
            r3.handleAutoplayDisabled()
        L23:
            return
    }

    private void updateLyricsDisplayInternal(boolean r5) {
            r4 = this;
            ce.e r0 = r4.castSession     // Catch: java.lang.Exception -> L30
            if (r0 == 0) goto L25
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L30
            r0.<init>()     // Catch: java.lang.Exception -> L30
            java.lang.String r1 = "lyricsLang"
            java.lang.String r2 = "default"
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L30
            java.lang.String r1 = "position"
            long r2 = r4.currentPlaybackPosition     // Catch: java.lang.Exception -> L30
            r0.put(r1, r2)     // Catch: java.lang.Exception -> L30
            java.lang.String r1 = "displayed"
            r0.put(r1, r5)     // Catch: java.lang.Exception -> L30
            r0.toString()     // Catch: java.lang.Exception -> L30
            java.lang.String r5 = "lyrics"
            r4.sendMessageToCast(r5, r0)     // Catch: java.lang.Exception -> L30
            return
        L25:
            com.apple.android.music.player.mediarouter.cast.CastRemoteErrorException r4 = new com.apple.android.music.player.mediarouter.cast.CastRemoteErrorException     // Catch: java.lang.Exception -> L30
            java.lang.String r5 = "updateLyricsDisplayInternal ERROR invalid lyricsBag"
            r0 = -1
            r4.<init>(r5, r0)     // Catch: java.lang.Exception -> L30
            p080dc.c.c(r4)     // Catch: java.lang.Exception -> L30
        L30:
            return
    }

    private void updatePlaybackState() {
            r3 = this;
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            J4.Z0 r1 = new J4.Z0
            r2 = 4
            r1.<init>(r3, r2)
            r0.post(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void v(com.apple.android.music.player.mediarouter.cast.CastRemoteClient r2) {
            r0 = 0
            r2.startPlaybackPosition = r0
            return
    }

    public static /* bridge */ /* synthetic */ void w(com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0, int r1) {
            r0.handleCastPlaybackState(r1)
            return
    }

    public static /* bridge */ /* synthetic */ boolean x(com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0) {
            boolean r0 = r0.isCastValid()
            return r0
    }

    public static /* bridge */ /* synthetic */ void y(com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0) {
            r0.updateCastVolumeFromSession()
            return
    }

    public void addItemsToRemoteQueue(com.apple.android.music.playback.queue.PlaybackQueueManager r2, int r3, int r4) {
            r1 = this;
            com.apple.android.music.playback.queue.MediaQueueItemsFactory r0 = r1.castItemProducer
            com.apple.android.music.playback.queue.MediaQueueItemsFactory$MediaQueueItems r2 = r0.createMediaQueueItemsFromIndex(r2, r3, r4)
            r1.addMediaQueueItems(r2)
            return
    }

    public boolean canSeek() {
            r1 = this;
            boolean r0 = r1.isHlsLiveRadio()
            if (r0 == 0) goto L8
            r1 = 0
            return r1
        L8:
            boolean r1 = r1.canSeek
            return r1
    }

    public void clearRemoteQueue() {
            r1 = this;
            android.os.Handler r1 = r1.mainHandler
            r0 = 51
            android.os.Message r1 = r1.obtainMessage(r0)
            r1.sendToTarget()
            return
    }

    public void clearRemoteQueueInternal() {
            r2 = this;
            boolean r0 = r2.isCastValid()
            if (r0 != 0) goto L7
            return
        L7:
            ce.e r0 = r2.castSession
            de.h r0 = r0.k()
            de.d r0 = r0.f()
            r0.b()
            r0 = -1
            r2.queueStartIndex = r0
            r2.queueEndIndex = r0
            r0 = 0
            r2.currentQueueIndex = r0
            r0 = 0
            r2.startPlaybackPosition = r0
            return
    }

    public java.lang.String getAndroidID() {
            r1 = this;
            android.content.Context r1 = r1.context
            android.content.ContentResolver r1 = r1.getContentResolver()
            java.lang.String r0 = "android_id"
            java.lang.String r1 = android.provider.Settings.Secure.getString(r1, r0)
            return r1
    }

    public int getCurrentPlaybackState() {
            r0 = this;
            int r0 = r0.currentPlaybackState
            return r0
    }

    public long getCurrentPosition() {
            r2 = this;
            boolean r0 = r2.isHlsLiveRadio()
            if (r0 == 0) goto L9
            r0 = -1
            return r0
        L9:
            long r0 = r2.currentPlaybackPosition
            return r0
    }

    public int getCurrentQueueIndex() {
            r0 = this;
            int r0 = r0.currentQueueIndex
            return r0
    }

    public int getQueueEndIndexFromRemote(p082de.C4929h r3, com.apple.android.music.playback.queue.PlaybackQueueManager r4) {
            r2 = this;
            if (r3 != 0) goto L3
            goto L35
        L3:
            de.d r2 = r3.f()
            r2.b()
            r2.c()
            int r3 = r2.b()
            if (r3 <= 0) goto L35
            int r3 = r2.b()
            int r3 = r3 + (-1)
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            be.n r2 = r2.a(r3)
            if (r2 == 0) goto L35
            org.json.JSONObject r2 = r2.f36049j
            if (r2 == 0) goto L35
            java.lang.String r3 = "localQueueItemId"
            r0 = -1
            long r2 = r2.optLong(r3, r0)
            int r2 = r4.indexOfId(r2)
            return r2
        L35:
            r2 = -1
            return r2
    }

    public int getRepeatMode() {
            r0 = this;
            int r0 = r0.repeatMode
            return r0
    }

    public int getShuffleMode() {
            r0 = this;
            int r0 = r0.shuffleMode
            return r0
    }

    public float getVolume() {
            r0 = this;
            float r0 = r0.castVolume
            return r0
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(android.os.Message r4) {
            r3 = this;
            int r0 = r4.what
            r1 = 0
            r2 = 1
            switch(r0) {
                case 31: goto L60;
                case 32: goto L5c;
                case 33: goto L58;
                case 34: goto L54;
                case 35: goto L50;
                case 36: goto L7;
                case 37: goto L4a;
                case 38: goto L42;
                case 39: goto L3c;
                case 40: goto L7;
                case 41: goto L38;
                case 42: goto L30;
                case 43: goto L27;
                case 44: goto L1e;
                case 45: goto L7;
                case 46: goto L7;
                case 47: goto L7;
                case 48: goto L7;
                case 49: goto L7;
                case 50: goto L7;
                case 51: goto L1a;
                case 52: goto L10;
                case 53: goto L8;
                default: goto L7;
            }
        L7:
            goto L4f
        L8:
            int r0 = r4.arg1
            int r4 = r4.arg2
            r3.moveItemInRemoteQueueInternal(r0, r4)
            return r2
        L10:
            java.lang.Object r0 = r4.obj
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = (com.apple.android.music.playback.queue.PlaybackQueueManager) r0
            int r4 = r4.arg1
            r3.removeItemFromRemoteQueueInternal(r0, r4)
            return r2
        L1a:
            r3.clearRemoteQueueInternal()
            return r2
        L1e:
            int r4 = r4.arg1
            if (r4 <= 0) goto L23
            r1 = r2
        L23:
            r3.updateContinuousPlaybackInternal(r1)
            return r2
        L27:
            int r4 = r4.arg1
            if (r4 <= 0) goto L2c
            r1 = r2
        L2c:
            r3.updateLyricsDisplayInternal(r1)
            return r2
        L30:
            java.lang.Object r4 = r4.obj
            java.lang.String r4 = (java.lang.String) r4
            r3.onMessageReceivedInternal(r4)
            return r2
        L38:
            r3.sendBagInternal()
            return r2
        L3c:
            int r4 = r4.arg1
            r3.setRepeatModeInternal(r4)
            return r2
        L42:
            long r0 = com.apple.android.music.playback.util.HandlerUtil.unpackLongFromMessageArgs(r4)
            r3.seekToPositionInternal(r0)
            return r2
        L4a:
            int r4 = r4.arg1
            r3.skipToItemAtIndexInternal(r4)
        L4f:
            return r1
        L50:
            r3.skipToPreviousItemInternal()
            return r2
        L54:
            r3.skipToNextItemInternal()
            return r2
        L58:
            r3.stopInternal()
            return r2
        L5c:
            r3.pauseInternal()
            return r2
        L60:
            r3.playInternal()
            return r2
    }

    public boolean isAssistantQueue() {
            r1 = this;
            java.lang.String r1 = r1.deviceSessionId
            if (r1 == 0) goto Le
            java.lang.String r0 = "ASSISTANT"
            boolean r1 = r1.equalsIgnoreCase(r0)
            if (r1 == 0) goto Le
            r1 = 1
            return r1
        Le:
            r1 = 0
            return r1
    }

    public boolean isBuffering() {
            r0 = this;
            boolean r0 = r0.isBuffering
            return r0
    }

    public boolean isMute() {
            r0 = this;
            boolean r0 = r0.castIsMuted
            return r0
    }

    public void loadMediaQueueItems(com.apple.android.music.playback.queue.MediaQueueItemsFactory.MediaQueueItems r4) {
            r3 = this;
            android.os.Handler r0 = r3.mainHandler
            J4.P1 r1 = new J4.P1
            r2 = 4
            r1.<init>(r3, r2, r4)
            r0.post(r1)
            return
    }

    public void moveItemInRemoteQueue(com.apple.android.music.playback.queue.PlaybackQueueManager r2, int r3, int r4) {
            r1 = this;
            android.os.Handler r1 = r1.mainHandler
            r0 = 53
            android.os.Message r1 = r1.obtainMessage(r0, r3, r4, r2)
            r1.sendToTarget()
            return
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.Listener
    public void onAutoplayItemsInserted() {
            r0 = this;
            r0.appendContinuousProviderFromRemoteQueue()
            return
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.Listener
    public void onContinuousPlaybackChanged(boolean r1) {
            r0 = this;
            return
    }

    public void onContinuousPlaybackModeChanged(int r2) {
            r1 = this;
            r0 = 2
            if (r2 == r0) goto L9
            java.util.concurrent.atomic.AtomicBoolean r1 = r1.remoteAutoplayProviderAdded
            r2 = 0
            r1.set(r2)
        L9:
            return
    }

    @Override // p038be.C3116e.d
    public void onMessageReceived(com.google.android.gms.cast.CastDevice r1, java.lang.String r2, java.lang.String r3) {
            r0 = this;
            java.util.Objects.toString(r1)
            android.os.Handler r0 = r0.mainHandler
            r1 = 42
            android.os.Message r0 = r0.obtainMessage(r1, r3)
            r0.sendToTarget()
            return
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.Listener
    public void onRemoteQueueDeviceSessionId(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = r1.deviceSessionId
            boolean r0 = r0.equalsIgnoreCase(r2)
            if (r0 != 0) goto La
            r1.deviceSessionId = r2
        La:
            return
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.Listener
    public void onRemoteQueueItemsInserted(com.apple.android.music.model.CollectionItemView[] r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.Listener
    public void onRemoteQueueLoadComplete(com.apple.android.music.model.CollectionItemView r4, com.apple.android.music.model.CollectionItemView[] r5) {
            r3 = this;
            if (r5 == 0) goto L2f
            if (r4 == 0) goto L7
            r4.getContentType()
        L7:
            com.apple.android.music.model.CollectionItemView[] r0 = r3.getNonAutoplayItems(r5)
            int r1 = r0.length
            int r2 = r5.length
            if (r1 == r2) goto L11
            r1 = 1
            goto L12
        L11:
            r1 = 0
        L12:
            int r2 = r0.length
            if (r2 <= 0) goto L27
            if (r1 == 0) goto L18
            r4 = 0
        L18:
            if (r1 == 0) goto L1b
            r5 = r0
        L1b:
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r4 = r3.makeBaseItemProviderFromRemoteQueue(r4, r5)
            r4.getClass()
            com.apple.android.music.player.mediarouter.cast.CastLocalClient r5 = r3.castLocalClient
            r5.restoreFromRemoteQueue(r4)
        L27:
            if (r1 == 0) goto L2c
            r3.appendContinuousProviderFromRemoteQueue()
        L2c:
            r3.updatePlaybackState()
        L2f:
            return
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.Listener
    public void onRemoteQueueLoadFailed() {
            r2 = this;
            com.apple.android.music.player.mediarouter.cast.CastLocalClient r2 = r2.castLocalClient
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r0 = r0.getResources()
            r1 = 2132019075(0x7f140783, float:1.9676475E38)
            java.lang.String r0 = r0.getString(r1)
            r1 = 1
            r2.notifyError(r1, r0)
            return
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.Listener
    public void onRemoteQueueWasCleared() {
            r1 = this;
            java.util.concurrent.atomic.AtomicBoolean r1 = r1.remoteAutoplayProviderAdded
            r0 = 0
            r1.set(r0)
            return
    }

    public void onSessionSuspended() {
            r3 = this;
            com.apple.android.music.player.mediarouter.cast.CastLocalClient r0 = r3.castLocalClient
            int r1 = r3.currentPlaybackState
            r2 = 2
            r0.notifyPlaybackStateChanged(r1, r2)
            r3.currentPlaybackState = r2
            return
    }

    public void pause() {
            r1 = this;
            android.os.Handler r1 = r1.mainHandler
            r0 = 32
            r1.sendEmptyMessage(r0)
            return
    }

    public void play() {
            r2 = this;
            com.apple.android.music.player.mediarouter.cast.CastLocalClient r0 = r2.castLocalClient
            r1 = 1
            boolean r0 = r0.checkIsCurrentContentSupported(r1)
            if (r0 != 0) goto La
            return
        La:
            android.os.Handler r2 = r2.mainHandler
            r0 = 31
            r2.sendEmptyMessage(r0)
            return
    }

    public void release() {
            r1 = this;
            ce.e r0 = r1.castSession
            if (r0 == 0) goto L9
            be.e$c r1 = r1.castVolumeListener
            r0.m(r1)
        L9:
            return
    }

    public void removeItemFromRemoteQueue(com.apple.android.music.playback.queue.PlaybackQueueManager r3, int r4) {
            r2 = this;
            android.os.Handler r2 = r2.mainHandler
            r0 = 52
            r1 = 0
            android.os.Message r2 = r2.obtainMessage(r0, r4, r1, r3)
            r2.sendToTarget()
            return
    }

    public void replaceRemoteQueue(com.apple.android.music.playback.queue.PlaybackQueueManager r4) {
            r3 = this;
            long r0 = r3.startPlaybackPosition
            boolean r2 = r3.playWhenReady
            r3.replaceRemoteQueue(r4, r0, r2)
            return
    }

    public void replaceRemoteQueue(com.apple.android.music.playback.queue.PlaybackQueueManager r8, long r9, boolean r11) {
            r7 = this;
            android.os.Handler r0 = r7.mainHandler
            com.apple.android.music.player.mediarouter.cast.g r1 = new com.apple.android.music.player.mediarouter.cast.g
            r2 = r7
            r6 = r8
            r3 = r9
            r5 = r11
            r1.<init>(r2, r3, r5, r6)
            r0.post(r1)
            return
    }

    public void seekToPosition(long r2) {
            r1 = this;
            android.os.Handler r1 = r1.mainHandler
            r0 = 38
            android.os.Message r1 = r1.obtainMessage(r0)
            android.os.Message r1 = com.apple.android.music.playback.util.HandlerUtil.packLongIntoMessageArgs(r1, r2)
            r1.sendToTarget()
            return
    }

    public void sendBag() {
            r1 = this;
            android.os.Handler r1 = r1.mainHandler
            r0 = 41
            r1.sendEmptyMessage(r0)
            return
    }

    public void setContinuousPlayback(boolean r3) {
            r2 = this;
            android.os.Handler r2 = r2.mainHandler
            r0 = 0
            r1 = 44
            android.os.Message r2 = r2.obtainMessage(r1, r3, r0)
            r2.sendToTarget()
            return
    }

    public void setLyricsDisplayed(boolean r3) {
            r2 = this;
            android.os.Handler r2 = r2.mainHandler
            r0 = 0
            r1 = 43
            android.os.Message r2 = r2.obtainMessage(r1, r3, r0)
            r2.sendToTarget()
            return
    }

    public void setMute(boolean r4) {
            r3 = this;
            boolean r0 = r3.isCastValid()
            if (r0 == 0) goto L33
            ce.e r0 = r3.castSession     // Catch: java.lang.Exception -> L33
            r0.getClass()     // Catch: java.lang.Exception -> L33
            java.lang.String r1 = "Must be called from the main thread."
            p283ne.C5538m.d(r1)     // Catch: java.lang.Exception -> L33
            be.Q r0 = r0.f37264i     // Catch: java.lang.Exception -> L33
            if (r0 == 0) goto L31
            boolean r1 = r0.j()     // Catch: java.lang.Exception -> L33
            if (r1 == 0) goto L31
            le.p$a r1 = p245le.AbstractC5411p.a()     // Catch: java.lang.Exception -> L33
            be.I r2 = new be.I     // Catch: java.lang.Exception -> L33
            r2.<init>(r0, r4)     // Catch: java.lang.Exception -> L33
            r1.f64446a = r2     // Catch: java.lang.Exception -> L33
            r2 = 8412(0x20dc, float:1.1788E-41)
            r1.f64449d = r2     // Catch: java.lang.Exception -> L33
            le.P r1 = r1.a()     // Catch: java.lang.Exception -> L33
            r2 = 1
            r0.d(r2, r1)     // Catch: java.lang.Exception -> L33
        L31:
            r3.castIsMuted = r4     // Catch: java.lang.Exception -> L33
        L33:
            return
    }

    public void setPlayWhenReady(boolean r1) {
            r0 = this;
            r0.playWhenReady = r1
            return
    }

    public void setPlaybackState(int r2) {
            r1 = this;
            int r0 = r1.currentPlaybackState
            if (r0 == r2) goto Lb
            r1.currentPlaybackState = r2
            com.apple.android.music.player.mediarouter.cast.CastLocalClient r1 = r1.castLocalClient
            r1.notifyPlaybackStateChanged(r0, r2)
        Lb:
            return
    }

    public void setRepeatMode(int r3) {
            r2 = this;
            int r0 = r2.repeatMode
            if (r0 != r3) goto L5
            return
        L5:
            r2.repeatMode = r3
            android.os.Handler r2 = r2.mainHandler
            r0 = 39
            r1 = 0
            android.os.Message r2 = r2.obtainMessage(r0, r3, r1)
            r2.sendToTarget()
            return
    }

    public void setShuffleMode(int r1) {
            r0 = this;
            r0.shuffleMode = r1
            return
    }

    public void setVolume(float r4) {
            r3 = this;
            android.util.Range<java.lang.Float> r0 = com.apple.android.music.player.mediarouter.cast.CastRemoteClient.VOLUME_RANGE
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            java.lang.Comparable r4 = r0.clamp(r4)
            java.lang.Float r4 = (java.lang.Float) r4
            float r4 = r4.floatValue()
            boolean r0 = r3.isCastValid()
            if (r0 == 0) goto L1e
            ce.e r0 = r3.castSession     // Catch: java.lang.Exception -> L1e
            double r1 = (double) r4     // Catch: java.lang.Exception -> L1e
            r0.n(r1)     // Catch: java.lang.Exception -> L1e
            r3.castVolume = r4     // Catch: java.lang.Exception -> L1e
        L1e:
            return
    }

    public void skipToItemAtIndex(int r6) {
            r5 = this;
            int r0 = r5.queueStartIndex
            r1 = 0
            r2 = 1
            if (r0 > r6) goto Lc
            int r0 = r5.queueEndIndex
            if (r6 > r0) goto Lc
            r0 = r2
            goto Ld
        Lc:
            r0 = r1
        Ld:
            boolean r3 = r5.isAssistantQueue()
            if (r3 != 0) goto L2e
            boolean r3 = r5.isLocalDeviceQueue()
            if (r3 == 0) goto L1c
            if (r0 == 0) goto L1c
            goto L2e
        L1c:
            com.apple.android.music.playback.queue.MediaQueueItemsFactory r6 = r5.castItemProducer
            com.apple.android.music.player.mediarouter.cast.CastLocalClient r0 = r5.castLocalClient
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.getPlaybackQueueManager()
            r3 = 0
            com.apple.android.music.playback.queue.MediaQueueItemsFactory$MediaQueueItems r6 = r6.createMediaQueueItems(r0, r3, r2)
            r5.loadMediaQueueItems(r6)
            return
        L2e:
            android.os.Handler r5 = r5.mainHandler
            r0 = 37
            android.os.Message r5 = r5.obtainMessage(r0, r6, r1)
            r5.sendToTarget()
            return
    }

    public void skipToNextItem() {
            r6 = this;
            com.apple.android.music.player.mediarouter.cast.CastLocalClient r0 = r6.castLocalClient
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.getPlaybackQueueManager()
            int r1 = r6.currentQueueIndex
            int r1 = r0.nextItemIndexForIndex(r1)
            r2 = -1
            if (r1 == r2) goto L46
            int r2 = r6.queueStartIndex
            r3 = 1
            if (r2 > r1) goto L1a
            int r2 = r6.queueEndIndex
            if (r1 > r2) goto L1a
            r2 = r3
            goto L1b
        L1a:
            r2 = 0
        L1b:
            boolean r4 = r6.isAssistantQueue()
            if (r4 != 0) goto L3f
            boolean r4 = r6.isLocalDeviceQueue()
            if (r4 == 0) goto L2a
            if (r2 == 0) goto L2a
            goto L3f
        L2a:
            r0.setCurrentIndex(r1)
            com.apple.android.music.playback.queue.MediaQueueItemsFactory r0 = r6.castItemProducer
            com.apple.android.music.player.mediarouter.cast.CastLocalClient r1 = r6.castLocalClient
            com.apple.android.music.playback.queue.PlaybackQueueManager r1 = r1.getPlaybackQueueManager()
            r4 = 0
            com.apple.android.music.playback.queue.MediaQueueItemsFactory$MediaQueueItems r0 = r0.createMediaQueueItems(r1, r4, r3)
            r6.loadMediaQueueItems(r0)
            return
        L3f:
            android.os.Handler r6 = r6.mainHandler
            r0 = 34
            r6.sendEmptyMessage(r0)
        L46:
            return
    }

    public void skipToPreviousItem() {
            r6 = this;
            com.apple.android.music.player.mediarouter.cast.CastLocalClient r0 = r6.castLocalClient
            com.apple.android.music.playback.queue.PlaybackQueueManager r0 = r0.getPlaybackQueueManager()
            int r1 = r6.currentQueueIndex
            int r1 = r0.previousItemIndexForIndex(r1)
            r2 = -1
            if (r1 == r2) goto L46
            int r2 = r6.queueStartIndex
            r3 = 1
            if (r2 > r1) goto L1a
            int r2 = r6.queueEndIndex
            if (r1 > r2) goto L1a
            r2 = r3
            goto L1b
        L1a:
            r2 = 0
        L1b:
            boolean r4 = r6.isAssistantQueue()
            if (r4 != 0) goto L3f
            boolean r4 = r6.isLocalDeviceQueue()
            if (r4 == 0) goto L2a
            if (r2 == 0) goto L2a
            goto L3f
        L2a:
            r0.setCurrentIndex(r1)
            com.apple.android.music.playback.queue.MediaQueueItemsFactory r0 = r6.castItemProducer
            com.apple.android.music.player.mediarouter.cast.CastLocalClient r1 = r6.castLocalClient
            com.apple.android.music.playback.queue.PlaybackQueueManager r1 = r1.getPlaybackQueueManager()
            r4 = 0
            com.apple.android.music.playback.queue.MediaQueueItemsFactory$MediaQueueItems r0 = r0.createMediaQueueItems(r1, r4, r3)
            r6.loadMediaQueueItems(r0)
            return
        L3f:
            android.os.Handler r6 = r6.mainHandler
            r0 = 35
            r6.sendEmptyMessage(r0)
        L46:
            return
    }

    public void stop() {
            r1 = this;
            android.os.Handler r1 = r1.mainHandler
            r0 = 33
            r1.sendEmptyMessage(r0)
            return
    }
}
