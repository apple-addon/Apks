package com.apple.android.music.player.mediarouter.cast;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import android.os.RemoteException;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Range;
import be.C10002m;
import be.C10004n;
import be.C10005o;
import be.C10006p;
import be.C9969Q;
import be.C9986e;
import be.C9996j;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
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
import com.apple.android.music.utils.C15483B0;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.cast.C16717c0;
import com.google.android.gms.internal.cast.C16735e0;
import com.google.android.gms.internal.cast.C16744f0;
import com.google.android.gms.internal.cast.C16753g0;
import com.google.android.gms.internal.cast.C16863s2;
import de.C18119X;
import de.C18123d;
import de.C18127h;
import de.C18131l;
import de.C18132m;
import de.C18133n;
import de.C18134o;
import de.C18138s;
import de.C18139t;
import de.C18140u;
import ge.C18730K;
import ge.C18740j;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import ke.C19922c;
import ke.InterfaceC19930k;
import ke.InterfaceC19931l;
import ne.C20856m;
import org.json.JSONException;
import org.json.JSONObject;
import p003A3.RunnableC0054i;
import p067D1.C0767v;
import p118F9.C1357c;
import p126Fh.C1434a;
import p174I3.C2181B;
import p196J4.RunnableC2616P1;
import p196J4.RunnableC2664Z0;
import p452Ve.C7190F;
import p452Ve.C7202l;
import p582ce.C10309b;
import p582ce.C10312e;
import p603dc.C18088c;
import p660gk.AbstractC18803B;
import p660gk.AbstractC18817l;
import p660gk.C18818m;
import p660gk.C18830y;
import p712ja.C19465u0;
import p750le.AbstractC20376p;
import p750le.C20375o;
import p750le.InterfaceC20374n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class CastRemoteClient implements C9986e.d, Handler.Callback, CastRemoteQueueLoader.Listener {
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
    private C10312e castSession;
    private Context context;
    private final MusicTokenProvider musicTokenProvider;
    private CastRemoteQueueLoader queueLoader;
    private boolean seekInProgress;
    private float castVolume = 0.0f;
    private boolean castIsMuted = false;
    private C18127h.a remoteMediaClientCallback = new C18127h.a() { // from class: com.apple.android.music.player.mediarouter.cast.CastRemoteClient.1
        @Override // de.C18127h.a
        public void onAdBreakStatusUpdated() {
            super.onAdBreakStatusUpdated();
            String str = CastRemoteClient.MUSIC_USER_TOKEN_KEY;
        }

        @Override // de.C18127h.a
        public void onMetadataUpdated() {
            int iIndexOfId;
            long j10;
            super.onMetadataUpdated();
            if (CastRemoteClient.this.isCastValid()) {
                C18127h c18127hM14793k = CastRemoteClient.this.castSession.m14793k();
                c18127hM14793k.m24132g();
                C10004n c10004nM24128c = c18127hM14793k.m24128c();
                if (c10004nM24128c != null) {
                    JSONObject jSONObject = c10004nM24128c.f36608j;
                    int i10 = c10004nM24128c.f36601b;
                    if (jSONObject != null) {
                        j10 = Long.parseLong(jSONObject.optString(CastRemoteClient.LOCAL_QUEUE_ITEM_ID, "-1"));
                        jSONObject.optString(CastRemoteClient.LOCAL_QUEUE_UUID, "");
                        iIndexOfId = CastRemoteClient.this.castLocalClient.getPlaybackQueueManager().indexOfId(j10);
                    } else {
                        C18123d c18123dM24131f = c18127hM14793k.m24131f();
                        c18123dM24131f.getClass();
                        C20856m.m27423d("Must be called from the main thread.");
                        iIndexOfId = c18123dM24131f.f58289e.get(i10, -1);
                        j10 = -1;
                    }
                    int unused = CastRemoteClient.this.currentQueueIndex;
                    Long.toHexString(j10);
                    boolean unused2 = CastRemoteClient.this.forceMetadataUpdate;
                    if ((iIndexOfId == -1 || CastRemoteClient.this.currentQueueIndex == iIndexOfId) && !CastRemoteClient.this.forceMetadataUpdate) {
                        int unused3 = CastRemoteClient.this.currentQueueIndex;
                        return;
                    }
                    if (c10004nM24128c.f36600a != null) {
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

        @Override // de.C18127h.a
        public void onPreloadStatusUpdated() {
            MediaInfo mediaInfo;
            super.onPreloadStatusUpdated();
            if (CastRemoteClient.this.isCastValid()) {
                C18127h c18127hM14793k = CastRemoteClient.this.castSession.m14793k();
                c18127hM14793k.getClass();
                C20856m.m27423d("Must be called from the main thread.");
                C10006p c10006pM24132g = c18127hM14793k.m24132g();
                C10004n c10004nM14251a0 = c10006pM24132g == null ? null : c10006pM24132g.m14251a0(c10006pM24132g.f36636y);
                if (c10004nM14251a0 == null || (mediaInfo = c10004nM14251a0.f36600a) == null) {
                    return;
                }
                long j10 = mediaInfo.f54209e;
            }
        }

        @Override // de.C18127h.a
        public void onQueueStatusUpdated() {
            super.onQueueStatusUpdated();
            if (CastRemoteClient.this.isCastValid()) {
                C18127h c18127hM14793k = CastRemoteClient.this.castSession.m14793k();
                C18123d c18123dM24131f = c18127hM14793k.m24131f();
                if (c18123dM24131f != null) {
                    c18123dM24131f.m24091b();
                }
                c18127hM14793k.m24132g();
            }
        }

        @Override // de.C18127h.a
        public void onSendingRemoteMediaRequest() {
            super.onSendingRemoteMediaRequest();
            String str = CastRemoteClient.MUSIC_USER_TOKEN_KEY;
        }

        @Override // de.C18127h.a
        public void onStatusUpdated() {
            C18127h c18127hM14793k;
            C10006p c10006pM24132g;
            super.onStatusUpdated();
            if (!CastRemoteClient.this.isCastValid() || (c10006pM24132g = (c18127hM14793k = CastRemoteClient.this.castSession.m14793k()).m24132g()) == null) {
                return;
            }
            int i10 = c18127hM14793k.m24132g().f36628e;
            int i11 = c10006pM24132g.f36628e;
            int i12 = c10006pM24132g.f36626c;
            int unused = CastRemoteClient.this.currentQueueIndex;
            int unused2 = CastRemoteClient.this.queueEndIndex;
            if (i11 == 1 && c10006pM24132g.f36629f == 3) {
                CastRemoteClient.this.handleCastPlaybackState(5);
            } else {
                CastRemoteClient.this.handleCastPlaybackState(i11);
            }
            PlaybackQueueManager playbackQueueManager = CastRemoteClient.this.castLocalClient.getPlaybackQueueManager();
            boolean z10 = (CastRemoteClient.this.currentQueueIndex == playbackQueueManager.getItemCount() - 1 && CastRemoteClient.this.queueEndIndex == -1) || CastRemoteClient.this.currentQueueIndex == CastRemoteClient.this.queueEndIndex;
            if (i10 == 1 && i12 == 0 && c10006pM24132g.f36630g == 0 && z10 && !CastRemoteClient.this.mediaQueueLoadInProgress) {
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
    private C18127h.d progressListener = new C18127h.d() { // from class: com.apple.android.music.player.mediarouter.cast.d
        @Override // de.C18127h.d
        /* JADX INFO: renamed from: a */
        public final void mo17519a(long j10, long j11) {
            this.f48297a.lambda$new$0(j10, j11);
        }
    };
    private final C9986e.c castVolumeListener = new C9986e.c() { // from class: com.apple.android.music.player.mediarouter.cast.CastRemoteClient.2
        @Override // be.C9986e.c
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
        this.mainHandler.post(new RunnableC0054i(this, 1, mediaQueueItems));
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
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
                C10312e c10312eM14804c = C10309b.m14779e(contextM15193a).m14783c().m14804c();
                this.castSession = c10312eM14804c;
                if (c10312eM14804c == null) {
                    C10309b.m14779e(contextM15193a).m14783c().m14803b(true);
                    this.castLocalClient.notifyError(1, contextM15193a.getResources().getString(R.string.network_error_title));
                    return false;
                }
                C20856m.m27423d("Must be called from the main thread.");
                C9969Q c9969q = c10312eM14804c.f37845i;
                if (c9969q != null && c9969q.m14223j()) {
                    c9969q.m14226m(MESSAGE_NAMESPACE, this);
                }
                C10312e c10312e = this.castSession;
                C9986e.c cVar = this.castVolumeListener;
                c10312e.getClass();
                C20856m.m27423d("Must be called from the main thread.");
                if (cVar != null) {
                    c10312e.f37840d.add(cVar);
                }
                updateCastVolumeFromSession();
                C18127h c18127hM14793k = this.castSession.m14793k();
                c18127hM14793k.m24145t(this.remoteMediaClientCallback);
                c18127hM14793k.m24126a(this.progressListener);
                if (c18127hM14793k.m24131f() == null) {
                    throw new AssertionError("Invalid MediaQueue");
                }
                CastRemoteQueueLoader castRemoteQueueLoader = new CastRemoteQueueLoader(c18127hM14793k.m24131f());
                this.queueLoader = castRemoteQueueLoader;
                castRemoteQueueLoader.addListener(this);
                return true;
            }
        } catch (IOException unused) {
        }
        return true;
    }

    private C9996j createMediaLoadRequest(C10004n[] c10004nArr, int i10, int i11, long j10, boolean z10, JSONObject jSONObject) {
        C10002m c10002m = new C10002m();
        c10002m.m14246b0();
        List listAsList = Arrays.asList(c10004nArr);
        c10002m.f36594g = listAsList == null ? null : new ArrayList(listAsList);
        c10002m.f36595h = i10;
        c10002m.f36596j = j10;
        c10002m.f36593f = i11;
        C10002m c10002m2 = new C10002m();
        c10002m2.f36588a = c10002m.f36588a;
        c10002m2.f36589b = c10002m.f36589b;
        c10002m2.f36590c = c10002m.f36590c;
        c10002m2.f36591d = c10002m.f36591d;
        c10002m2.f36592e = c10002m.f36592e;
        c10002m2.f36593f = c10002m.f36593f;
        c10002m2.f36594g = c10002m.f36594g;
        c10002m2.f36595h = c10002m.f36595h;
        c10002m2.f36596j = c10002m.f36596j;
        c10002m2.f36597k = c10002m.f36597k;
        return new C9996j(null, c10002m2, Boolean.valueOf(z10), j10, 1.0d, null, jSONObject, null, null, null, null, 0L);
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

    private String getRemoteAndroidID(C18127h c18127h) {
        JSONObject jSONObject;
        C10004n c10004nM24128c = c18127h.m24128c();
        if (c10004nM24128c == null || (jSONObject = c10004nM24128c.f36608j) == null || !jSONObject.has(ANDROID_ID)) {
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

    private UUID getRemoteQueueUUID(C18127h c18127h) {
        JSONObject jSONObject;
        C10004n c10004nM24128c = c18127h.m24128c();
        if (c10004nM24128c == null || (jSONObject = c10004nM24128c.f36608j) == null || !jSONObject.has(LOCAL_QUEUE_UUID)) {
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
        C10312e c10312e;
        C10312e c10312e2 = this.castSession;
        boolean z10 = c10312e2 != null && c10312e2.m14800c();
        if (!z10 && (c10312e = this.castSession) != null) {
            c10312e.m14800c();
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
    public /* synthetic */ void lambda$loadMediaQueueItems$3(C18127h.c cVar) {
        this.seekInProgress = false;
        cVar.mo5443d().m20342a0();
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
    public /* synthetic */ void lambda$seekToPositionInternal$6(long j10, C18127h.c cVar) {
        cVar.mo5443d().m20342a0();
        this.seekInProgress = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updatePlaybackState$7() {
        handleCastPlaybackState(this.castSession.m14793k().m24133h());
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
            this.castSession.m14793k().m24142q(new C9996j(itemMediaInfo, null, Boolean.TRUE, -1L, 1.0d, null, null, null, null, null, null, 0L));
        } else {
            CastLocalClient castLocalClient = this.castLocalClient;
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            castLocalClient.notifyError(2, AppleMusicApplication.C10541a.m15193a().getResources().getString(R.string.chromecast_cant_play_item_liveradio));
        }
    }

    private PlaybackQueueItemProvider makeBaseItemProviderFromRemoteQueue(CollectionItemView collectionItemView, CollectionItemView[] collectionItemViewArr) {
        return collectionItemView instanceof RadioStation ? new RadioPlaybackQueueItemProvider.Builder().sourceItem(collectionItemView).setInsertionNotificationMode(0).radioQueueSource(new CastRadioQueueSource(this.queueLoader)).build() : new ItemListPlaybackQueueItemProvider.Builder().dataSource(new CastItemsDataSource(collectionItemViewArr), null).setInsertionNotificationMode(0).build();
    }

    private void moveItemInRemoteQueueInternal(int i10, int i11) {
        C18123d c18123dM24131f;
        int iM24093d;
        C18127h c18127hM14793k = this.castSession.m14793k();
        if (c18127hM14793k == null || (c18123dM24131f = c18127hM14793k.m24131f()) == null || (iM24093d = c18123dM24131f.m24093d(i10)) == -1) {
            return;
        }
        C20856m.m27423d("Must be called from the main thread.");
        if (c18127hM14793k.m24124B()) {
            C18127h.m24123D(new C18134o(c18127hM14793k, iM24093d, i11));
        } else {
            C18127h.m24122A();
        }
    }

    private void onMessageReceivedInternal(String str) {
        C18830y c18830yM25069k;
        AbstractC18817l abstractC18817lM25078d;
        if (str != null) {
            try {
                c18830yM25069k = C18818m.m25069k(C15483B0.f52437a.m25054e(str));
            } catch (Exception unused) {
                c18830yM25069k = null;
            }
            if (c18830yM25069k != null) {
                try {
                    AbstractC18817l abstractC18817lM25078d2 = c18830yM25069k.m25078d("localQueueItemIndex");
                    AbstractC18817l abstractC18817lM25078d3 = c18830yM25069k.m25078d(LOCAL_QUEUE_ITEM_ID);
                    AbstractC18817l abstractC18817lM25078d4 = c18830yM25069k.m25078d("queueSize");
                    AbstractC18817l abstractC18817lM25078d5 = c18830yM25069k.m25078d("currentIndex");
                    c18830yM25069k.m25078d(EmojiClass.COLUMN_EMOJI_STATUS);
                    if (!this.wasInitialRemoteStatusUpdated) {
                        AbstractC18817l abstractC18817lM25078d6 = c18830yM25069k.m25078d(ANDROID_ID);
                        String androidID = getAndroidID();
                        if (abstractC18817lM25078d6 != null) {
                            AbstractC18803B abstractC18803B = abstractC18817lM25078d6 instanceof AbstractC18803B ? (AbstractC18803B) abstractC18817lM25078d6 : null;
                            String strM25065g = abstractC18803B != null ? C18818m.m25065g(abstractC18803B) : null;
                            if (strM25065g.equalsIgnoreCase(ASSISTANT_DEVICE_ID)) {
                                this.queueOverwriteInProgress = true;
                                this.deviceSessionId = strM25065g;
                                this.queueStartIndex = 0;
                                if (abstractC18817lM25078d4 != null) {
                                    this.queueEndIndex = C15483B0.m19279j(abstractC18817lM25078d4).intValue() - 1;
                                }
                                if (abstractC18817lM25078d5 != null) {
                                    this.currentQueueIndex = C15483B0.m19279j(abstractC18817lM25078d5).intValue();
                                }
                                this.queueLoader.reset();
                                this.queueLoader.startLoading();
                            } else if (strM25065g.equalsIgnoreCase(androidID)) {
                                this.deviceSessionId = androidID;
                                this.castLocalClient.notifyInitComplete();
                            } else {
                                this.queueOverwriteInProgress = true;
                                this.deviceSessionId = strM25065g;
                                this.castLocalClient.notifyRequiresQueueOverwrite();
                            }
                        } else {
                            this.deviceSessionId = androidID;
                            this.castLocalClient.notifyInitComplete();
                        }
                        this.wasInitialRemoteStatusUpdated = true;
                    }
                    if (!this.wasInitialRemoteQueueLoaded && (abstractC18817lM25078d = c18830yM25069k.m25078d(LOCAL_QUEUE_UUID)) != null) {
                        AbstractC18803B abstractC18803B2 = abstractC18817lM25078d instanceof AbstractC18803B ? (AbstractC18803B) abstractC18817lM25078d : null;
                        UUID uuidFromString = UUID.fromString(abstractC18803B2 != null ? C18818m.m25065g(abstractC18803B2) : null);
                        this.remoteQueueUUID = uuidFromString;
                        Objects.toString(uuidFromString);
                        AbstractC18817l abstractC18817lM25078d7 = c18830yM25069k.m25078d("currentPosition");
                        if (abstractC18817lM25078d7 != null) {
                            AbstractC18803B abstractC18803B3 = abstractC18817lM25078d7 instanceof AbstractC18803B ? (AbstractC18803B) abstractC18817lM25078d7 : null;
                            this.currentPlaybackPosition = (abstractC18803B3 != null ? C18818m.m25072n(abstractC18803B3) : null).longValue();
                        }
                        if (abstractC18817lM25078d2 != null && abstractC18817lM25078d3 != null && abstractC18817lM25078d4 != null && abstractC18817lM25078d5 != null) {
                            PlaybackQueueManager playbackQueueManager = this.castLocalClient.getPlaybackQueueManager();
                            AbstractC18803B abstractC18803B4 = abstractC18817lM25078d3 instanceof AbstractC18803B ? (AbstractC18803B) abstractC18817lM25078d3 : null;
                            int iIndexOfId = playbackQueueManager.indexOfId((abstractC18803B4 != null ? C18818m.m25072n(abstractC18803B4) : null).longValue());
                            this.currentQueueIndex = iIndexOfId;
                            this.queueEndIndex = ((C15483B0.m19279j(abstractC18817lM25078d4).intValue() - C15483B0.m19279j(abstractC18817lM25078d5).intValue()) + iIndexOfId) - 1;
                            AbstractC18803B abstractC18803B5 = abstractC18817lM25078d3 instanceof AbstractC18803B ? (AbstractC18803B) abstractC18817lM25078d3 : null;
                            if (abstractC18803B5 != null) {
                                C18818m.m25072n(abstractC18803B5);
                            }
                        }
                        this.wasInitialRemoteQueueLoaded = true;
                    }
                    if (this.queueEndIndex == -1) {
                        this.queueEndIndex = getQueueEndIndexFromRemote(this.castSession.m14793k(), this.castLocalClient.getPlaybackQueueManager());
                    }
                    AbstractC18817l abstractC18817lM25078d8 = c18830yM25069k.m25078d("error");
                    if (abstractC18817lM25078d8 != null) {
                        C18830y c18830y = abstractC18817lM25078d8 instanceof C18830y ? (C18830y) abstractC18817lM25078d8 : null;
                        if (c18830y != null) {
                            AbstractC18817l abstractC18817lM25078d9 = c18830y.m25078d("errorCode");
                            Objects.toString(abstractC18817lM25078d9);
                            AbstractC18803B abstractC18803B6 = abstractC18817lM25078d9 instanceof AbstractC18803B ? (AbstractC18803B) abstractC18817lM25078d9 : null;
                            String strM25065g2 = abstractC18803B6 != null ? C18818m.m25065g(abstractC18803B6) : null;
                            if (MK_LICENSE_ISSUE.equalsIgnoreCase(strM25065g2)) {
                                stop();
                            } else if (MK_EXPIRED_TOKEN.equalsIgnoreCase(strM25065g2) || MK_INSTANCE_ERROR.equalsIgnoreCase(strM25065g2)) {
                                stop();
                                this.bagInfo = null;
                                renewCastToken();
                            }
                            AbstractC18817l abstractC18817lM25078d10 = c18830y.m25078d("customData");
                            C18830y c18830y2 = abstractC18817lM25078d10 instanceof C18830y ? (C18830y) abstractC18817lM25078d10 : null;
                            if (c18830y2 != null && c18830y2.m25078d("dialog") != null) {
                                this.castErrorHandler.handleError(c18830y2.toString());
                            }
                        }
                        C18088c.m24076c(new CastRemoteErrorException("Chromecast error received: ".concat(str), -1));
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
        C18127h c18127hM14793k;
        if (isCastReady() && (c18127hM14793k = this.castSession.m14793k()) != null && c18127hM14793k.m24133h() == 2) {
            C20856m.m27423d("Must be called from the main thread.");
            if (c18127hM14793k.m24124B()) {
                C18127h.m24123D(new C18138s(c18127hM14793k));
            } else {
                C18127h.m24122A();
            }
        }
    }

    private void playInternal() {
        isCastValid();
        if (!isCastReady()) {
            this.playWhenReady = true;
            return;
        }
        C18127h c18127hM14793k = this.castSession.m14793k();
        if (c18127hM14793k != null) {
            int iM24133h = c18127hM14793k.m24133h();
            if (iM24133h != 0) {
                if (iM24133h == 1) {
                    C18123d c18123dM24131f = c18127hM14793k.m24131f();
                    this.playWhenReady = true;
                    if (c18123dM24131f == null || c18123dM24131f.m24091b() == 0) {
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
                if (iM24133h == 2) {
                    this.playWhenReady = false;
                    return;
                }
                if (iM24133h == 3) {
                    C18123d c18123dM24131f2 = c18127hM14793k.m24131f();
                    if (c18123dM24131f2 == null || c18123dM24131f2.m24091b() <= 0) {
                        return;
                    }
                    c18123dM24131f2.m24091b();
                    C20856m.m27423d("Must be called from the main thread.");
                    if (c18127hM14793k.m24124B()) {
                        C18127h.m24123D(new C18140u(c18127hM14793k));
                        return;
                    } else {
                        C18127h.m24122A();
                        return;
                    }
                }
                if (iM24133h != 4 && iM24133h != 5) {
                    throw new AssertionError(C1357c.m2282a(iM24133h, "playInternal() unknown state: "));
                }
            }
            this.playWhenReady = true;
        }
    }

    private void removeItemFromRemoteQueueInternal(PlaybackQueueManager playbackQueueManager, int i10) {
        C18123d c18123dM24131f;
        int iM24093d;
        playbackQueueManager.getItemCount();
        C18127h c18127hM14793k = this.castSession.m14793k();
        if (c18127hM14793k == null || (c18123dM24131f = c18127hM14793k.m24131f()) == null || (iM24093d = c18123dM24131f.m24093d(i10)) == -1) {
            return;
        }
        C20856m.m27423d("Must be called from the main thread.");
        if (c18127hM14793k.m24124B()) {
            C18127h.m24123D(new C18132m(c18127hM14793k, iM24093d));
        } else {
            C18127h.m24122A();
        }
    }

    private void renewCastToken() {
        try {
            this.musicTokenProvider.fetchCastBag(true).m32295j(new C2181B(this), C1434a.f4452e);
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
        C18127h c18127hM14793k = this.castSession.m14793k();
        if (c18127hM14793k != null) {
            int iM24133h = c18127hM14793k.m24133h();
            c18127hM14793k.m24140o();
            c18127hM14793k.m24139n();
            if (iM24133h != 0 && iM24133h != 1) {
                if (iM24133h == 2 || iM24133h == 3) {
                    this.currentPlaybackPosition = j10;
                    c18127hM14793k.m24146u(new C10005o(j10)).m20350h(new InterfaceC19931l() { // from class: com.apple.android.music.player.mediarouter.cast.e
                        @Override // ke.InterfaceC19931l
                        /* JADX INFO: renamed from: a */
                        public final void mo17520a(InterfaceC19930k interfaceC19930k) {
                            this.f48298a.lambda$seekToPositionInternal$6(j10, (C18127h.c) interfaceC19930k);
                        }
                    });
                    this.seekInProgress = true;
                    this.castLocalClient.notifyBuffering();
                    return;
                }
                if (iM24133h != 4 && iM24133h != 5) {
                    throw new AssertionError(C1357c.m2282a(iM24133h, "seekToPositionInternal() unknown state: "));
                }
            }
            this.seekInProgress = true;
            this.startPlaybackPosition = j10;
        }
    }

    private void sendBagInternal() {
        try {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
            if (this.castSession == null || this.bagInfo == null) {
                C18088c.m24076c(new CastRemoteErrorException("sendBagInternal ERROR invalid bagInfo", -1));
                return;
            }
            JSONObject jSONObject = new JSONObject(this.bagInfo.toString());
            jSONObject.put(MESSAGE_BAG_DEVICE_LANG_KEY, contextM15193a.getResources().getConfiguration().locale.toString());
            jSONObject.put(MESSAGE_NAMESPACE_KEY, MESSAGE_NAMESPACE);
            jSONObject.put(PLAYBACK_USE_LISTENING_HISTORY, C19465u0.m25822d());
            Account accountActiveAccount = C0767v.m1394e().m26791a().activeAccount();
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
        C10312e c10312e = this.castSession;
        String string = jSONObject.toString();
        c10312e.getClass();
        C20856m.m27423d("Must be called from the main thread.");
        C9969Q c9969q = c10312e.f37845i;
        if (c9969q == null) {
            new C20375o(Looper.getMainLooper()).m20344a(new Status(17, null, null, null));
            return;
        }
        C7190F c7190fM14225l = c9969q.m14225l(MESSAGE_NAMESPACE, string);
        C16735e0 c16735e0 = new C16735e0(null);
        c7190fM14225l.mo9666f(new C16753g0(c16735e0));
        C16744f0 c16744f0 = new C16744f0();
        c16744f0.f54561a = c16735e0;
        c7190fM14225l.mo9664d(c16744f0);
    }

    private void setBuffering(boolean z10) {
        this.isBuffering = z10;
    }

    private void setRepeatModeInternal(int i10) {
        C18127h c18127hM14793k;
        if (isCastReady() && (c18127hM14793k = this.castSession.m14793k()) != null) {
            int iConvertToCastRepeatMode = convertToCastRepeatMode(i10);
            C20856m.m27423d("Must be called from the main thread.");
            if (c18127hM14793k.m24124B()) {
                C18127h.m24123D(new C18131l(c18127hM14793k, iConvertToCastRepeatMode));
            } else {
                C18127h.m24122A();
            }
        }
    }

    private void skipToItemAtIndexInternal(int i10) {
        C18123d c18123dM24131f;
        int i11 = i10 - this.queueStartIndex;
        if (isCastValid()) {
            C18127h c18127hM14793k = this.castSession.m14793k();
            if (c18127hM14793k != null && (c18123dM24131f = c18127hM14793k.m24131f()) != null) {
                int iM24093d = c18123dM24131f.m24093d(i11);
                if (iM24093d != -1) {
                    C20856m.m27423d("Must be called from the main thread.");
                    if (c18127hM14793k.m24124B()) {
                        C18127h.m24123D(new C18133n(c18127hM14793k, iM24093d));
                    } else {
                        C18127h.m24122A();
                    }
                    this.startPlaybackPosition = 0L;
                } else {
                    c18123dM24131f.m24091b();
                }
            }
            this.castLocalClient.notifyBuffering();
        }
    }

    private void skipToNextItemInternal() {
        if (isCastValid()) {
            C18127h c18127hM14793k = this.castSession.m14793k();
            if (c18127hM14793k != null) {
                c18127hM14793k.m24143r();
            }
            this.castLocalClient.notifyBuffering();
        }
    }

    private void skipToPreviousItemInternal() {
        if (isCastValid()) {
            C18127h c18127hM14793k = this.castSession.m14793k();
            if (c18127hM14793k != null) {
                c18127hM14793k.m24144s();
            }
            this.castLocalClient.notifyBuffering();
        }
    }

    private void stopInternal() {
        C18127h c18127hM14793k;
        if (isCastValid() && (c18127hM14793k = this.castSession.m14793k()) != null) {
            C20856m.m27423d("Must be called from the main thread.");
            if (c18127hM14793k.m24124B()) {
                C18127h.m24123D(new C18139t(c18127hM14793k));
            } else {
                C18127h.m24122A();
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
                this.castVolume = (float) this.castSession.m14794l();
                C10312e c10312e = this.castSession;
                c10312e.getClass();
                C20856m.m27423d("Must be called from the main thread.");
                C9969Q c9969q = c10312e.f37845i;
                if (c9969q == null || !c9969q.m14223j()) {
                    z10 = false;
                } else {
                    c9969q.m14222i();
                    if (c9969q.f36506x) {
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
                C18088c.m24076c(new CastRemoteErrorException("updateContinuousPlaybackInternal() ERROR invalid continuousPlayback", -1));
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
                C18088c.m24076c(new CastRemoteErrorException("updateLyricsDisplayInternal ERROR invalid lyricsBag", -1));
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
        new Handler(Looper.getMainLooper()).post(new RunnableC2664Z0(this, 4));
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
            this.castSession.m14793k().m24131f().m24091b();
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

    public int getQueueEndIndexFromRemote(C18127h c18127h, PlaybackQueueManager playbackQueueManager) {
        JSONObject jSONObject;
        if (c18127h == null) {
            return -1;
        }
        C18123d c18123dM24131f = c18127h.m24131f();
        c18123dM24131f.m24091b();
        c18123dM24131f.m24092c();
        if (c18123dM24131f.m24091b() <= 0) {
            return -1;
        }
        int iM24091b = c18123dM24131f.m24091b() - 1;
        C20856m.m27423d("Must be called from the main thread.");
        C10004n c10004nM24090a = c18123dM24131f.m24090a(iM24091b);
        if (c10004nM24090a == null || (jSONObject = c10004nM24090a.f36608j) == null) {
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
        this.mainHandler.post(new RunnableC2616P1(this, 4, mediaQueueItems));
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

    @Override // be.C9986e.d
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
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        castLocalClient.notifyError(1, AppleMusicApplication.C10541a.m15193a().getResources().getString(R.string.network_error_title));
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
        C10312e c10312e = this.castSession;
        if (c10312e != null) {
            c10312e.m14795m(this.castVolumeListener);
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
                C10312e c10312e = this.castSession;
                c10312e.getClass();
                C20856m.m27423d("Must be called from the main thread.");
                final C9969Q c9969q = c10312e.f37845i;
                if (c9969q != null && c9969q.m14223j()) {
                    AbstractC20376p.a aVarM26842a = AbstractC20376p.m26842a();
                    aVarM26842a.f66090a = new InterfaceC20374n() { // from class: be.I
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p750le.InterfaceC20374n
                        public final void accept(Object obj, Object obj2) throws RemoteException {
                            C9969Q c9969q2 = c9969q;
                            c9969q2.getClass();
                            C18740j c18740j = (C18740j) ((C18730K) obj).m27411z();
                            double d10 = c9969q2.f36505w;
                            boolean z11 = c9969q2.f36506x;
                            C19922c c19922cM20649a = C16863s2.m20649a();
                            Parcel parcelM20487s = c18740j.m20487s();
                            int i10 = C16717c0.f54529a;
                            parcelM20487s.writeInt(z10 ? 1 : 0);
                            parcelM20487s.writeDouble(d10);
                            parcelM20487s.writeInt(z11 ? 1 : 0);
                            C16717c0.m20495b(parcelM20487s, c19922cM20649a);
                            c18740j.m20485M3(parcelM20487s, 8);
                            ((C7202l) obj2).m9686b(null);
                        }
                    };
                    aVarM26842a.f66093d = 8412;
                    c9969q.m26404d(1, aVarM26842a.m26843a());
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
                this.castSession.m14796n(fFloatValue);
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

    private void addMediaQueueItems(PlaybackQueueManager playbackQueueManager, C10004n[] c10004nArr, int i10) {
        C18127h c18127hM14793k;
        C18123d c18123dM24131f;
        if (c10004nArr == null || c10004nArr.length <= 0 || (c18127hM14793k = this.castSession.m14793k()) == null || (c18123dM24131f = c18127hM14793k.m24131f()) == null) {
            return;
        }
        JSONObject jSONObjectComposeMediaQueueData = composeMediaQueueData(playbackQueueManager, i10);
        Objects.toString(jSONObjectComposeMediaQueueData);
        int iM24093d = c18123dM24131f.m24093d(i10);
        c18123dM24131f.m24091b();
        if (iM24093d != -1) {
            C20856m.m27423d("Must be called from the main thread.");
            if (c18127hM14793k.m24124B()) {
                C18127h.m24123D(new C18119X(c18127hM14793k, c10004nArr, iM24093d, jSONObjectComposeMediaQueueData));
                return;
            } else {
                C18127h.m24122A();
                return;
            }
        }
        for (C10004n c10004n : c10004nArr) {
            C10004n[] c10004nArr2 = {c10004n};
            C20856m.m27423d("Must be called from the main thread.");
            if (c18127hM14793k.m24124B()) {
                C18127h.m24123D(new C18119X(c18127hM14793k, c10004nArr2, 0, jSONObjectComposeMediaQueueData));
            } else {
                C18127h.m24122A();
            }
        }
    }

    private void loadMediaQueueItems(PlaybackQueueManager playbackQueueManager, C10004n[] c10004nArr, int i10, int i11, long j10, boolean z10) {
        UUID queueUUID = playbackQueueManager.getQueueUUID();
        this.queueSize = c10004nArr.length;
        this.queueStartIndex = i10;
        this.currentQueueIndex = playbackQueueManager.getCurrentIndex();
        if (!this.seekInProgress) {
            this.startPlaybackPosition = j10;
        }
        if (this.queueEndIndex == -1) {
            this.queueEndIndex = getQueueEndIndexFromRemote(this.castSession.m14793k(), this.castLocalClient.getPlaybackQueueManager());
        }
        boolean z11 = i10 <= i11 && i11 <= this.queueEndIndex;
        (queueUUID != null ? queueUUID : "").toString();
        C18127h c18127hM14793k = this.castSession.m14793k();
        if (c18127hM14793k != null) {
            int iM24133h = c18127hM14793k.m24133h();
            UUID remoteQueueUUID = getRemoteQueueUUID(c18127hM14793k);
            Objects.toString(remoteQueueUUID);
            if (z11 && queueUUID.equals(remoteQueueUUID)) {
                this.currentQueueIndex = this.castLocalClient.getPlaybackQueueManager().indexOfId(Long.parseLong(c18127hM14793k.m24128c().f36608j.optString(LOCAL_QUEUE_ITEM_ID, "-1")));
                this.queueEndIndex = getQueueEndIndexFromRemote(c18127hM14793k, this.castLocalClient.getPlaybackQueueManager());
                this.castLocalClient.notifyCurrentItemChanged(-1, this.currentQueueIndex);
                handleCastPlaybackState(iM24133h);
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
            c18127hM14793k.m24142q(createMediaLoadRequest(c10004nArr, i11 - i10, convertToCastRepeatMode(this.repeatMode), j10, z10, jSONObjectComposeMediaQueueData)).m20350h(new InterfaceC19931l() { // from class: com.apple.android.music.player.mediarouter.cast.f
                @Override // ke.InterfaceC19931l
                /* JADX INFO: renamed from: a */
                public final void mo17520a(InterfaceC19930k interfaceC19930k) {
                    this.f48300a.lambda$loadMediaQueueItems$3((C18127h.c) interfaceC19930k);
                }
            });
        }
    }

    public void replaceRemoteQueue(final PlaybackQueueManager playbackQueueManager, final long j10, final boolean z10) {
        this.mainHandler.post(new Runnable() { // from class: com.apple.android.music.player.mediarouter.cast.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f48301a.lambda$replaceRemoteQueue$5(j10, z10, playbackQueueManager);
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
