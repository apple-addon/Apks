package com.apple.android.music.playback.controller;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
final class LocalMediaPlayerController implements com.apple.android.music.playback.controller.MediaPlayerController, com.apple.android.music.playback.player.MediaPlayer.Listener, android.media.AudioManager.OnAudioFocusChangeListener, android.os.Handler.Callback {
    private static final int AUDIO_FOCUS_STATE_DUCKED = 2;
    private static final int AUDIO_FOCUS_STATE_GAINED = 1;
    private static final int AUDIO_FOCUS_STATE_LOST = 0;
    private static final int AUDIO_FOCUS_STATE_LOST_TRANSIENT = 3;
    private static final java.lang.String LOCK_NAME = "AppleMusic:Playback";
    private static final int MESSAGE_ADD_QUEUE_ITEMS = 13;
    private static final int MESSAGE_CLEAR_QUEUE_SECTION = 54;
    private static final int MESSAGE_DELAYED_STOP = 11;
    private static final int MESSAGE_DOWNLOAD_COMPLETE_EVENT_DATA_SENT = 38;
    private static final int MESSAGE_FOCUS_CHANGE = 10;
    private static final int MESSAGE_MOVE_QUEUE_ITEM = 15;
    private static final int MESSAGE_NOTIFY_AUDIO_VARIANT_CHANGED = 45;
    private static final int MESSAGE_NOTIFY_AVAILABLE_TRACKS_CHANGED = 30;
    private static final int MESSAGE_NOTIFY_BUFFERING_STATE_CHANGED = 21;
    private static final int MESSAGE_NOTIFY_CROSSFADE_MODE_CHANGED = 42;
    private static final int MESSAGE_NOTIFY_DEVICE_WITH_LOWER_SAMPLE_RATE = 47;
    private static final int MESSAGE_NOTIFY_ERROR = 31;
    private static final int MESSAGE_NOTIFY_ITEM_ENDED = 28;
    private static final int MESSAGE_NOTIFY_MEDIA_ASSET_CACHE_SCAN_COMPLETED = 51;
    private static final int MESSAGE_NOTIFY_MEDIA_ASSET_CACHE_UPDATED = 50;
    private static final int MESSAGE_NOTIFY_METADATA_CHANGED = 27;
    private static final int MESSAGE_NOTIFY_MODE_CHANGED = 44;
    private static final int MESSAGE_NOTIFY_PLAYBACK_ITEM_CHANGED = 22;
    private static final int MESSAGE_NOTIFY_PLAYBACK_QUEUE_CHANGED = 23;
    private static final int MESSAGE_NOTIFY_PLAYBACK_STATE_CHANGED = 19;
    private static final int MESSAGE_NOTIFY_PLAYBACK_STATE_UPDATED = 20;
    private static final int MESSAGE_NOTIFY_QUEUE_ITEMS_ADDED = 24;
    private static final int MESSAGE_NOTIFY_READY_TO_ADD_CONTINUOUS_PROVIDER = 33;
    private static final int MESSAGE_NOTIFY_REPEAT_MODE_CHANGED = 25;
    private static final int MESSAGE_NOTIFY_SHUFFLE_MODE_CHANGED = 26;
    private static final int MESSAGE_NOTIFY_STATE_RESTORED = 32;
    private static final int MESSAGE_NOTIFY_VIDEO_SIZE_CHANGED = 29;
    private static final int MESSAGE_PAUSE = 3;
    private static final int MESSAGE_PLAY = 2;
    private static final int MESSAGE_PLAYBACK_ERROR_EVENT_DATA_SENT = 49;
    private static final int MESSAGE_PLAYBACK_SESSION_EVENT_DATA_SENT = 48;
    private static final int MESSAGE_PLAYBACK_START_EVENT_DATA_SENT = 37;
    private static final int MESSAGE_PREPARE = 1;
    private static final int MESSAGE_RELEASE = 9;
    private static final int MESSAGE_REMOVE_PROVIDER = 39;
    private static final int MESSAGE_REMOVE_QUEUE_ITEM = 14;
    private static final int MESSAGE_RESTORE_STATE = 18;
    private static final int MESSAGE_SEEK = 12;
    private static final int MESSAGE_SET_CONTINUOUS_PLAYBACK_STATE = 40;
    private static final int MESSAGE_SET_CROSSFADE_DURATION = 43;
    private static final int MESSAGE_SET_CROSSFADE_STATE = 41;
    private static final int MESSAGE_SET_ITEM_POSITION_PROVIDER = 36;
    private static final int MESSAGE_SET_RADIO_LIKE_STATE = 17;
    private static final int MESSAGE_SET_REPEAT_MODE = 6;
    private static final int MESSAGE_SET_SHUFFLE_MODE = 7;
    private static final int MESSAGE_SET_TIMED_TEXT_OUTPUT = 34;
    private static final int MESSAGE_SET_TIMED_TEXT_TRACK_SELECTION = 35;
    private static final int MESSAGE_SET_VIDEO_SURFACE = 16;
    private static final int MESSAGE_SET_VOCAL_ATTENUATION_LEVEL = 53;
    private static final int MESSAGE_SET_VOCAL_ATTENUATION_MODE = 52;
    private static final int MESSAGE_SKIP = 4;
    private static final int MESSAGE_SKIP_TO_QUEUE_ITEM = 5;
    private static final int MESSAGE_STOP = 8;
    private static final long STOP_DELAY = 30000;
    private static final java.lang.String TAG = "MediaPlayerController";
    private static final float VOLUME_DUCKED = 0.2f;
    private static final float VOLUME_FULL = 1.0f;
    private int audioFocusState;
    private final android.media.AudioManager audioManager;
    private int audioVariant;
    private final android.os.Handler controllerHandler;
    private final android.os.HandlerThread controllerHandlerThread;
    private final android.os.Handler eventHandler;
    private final java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController.Listener> listeners;
    private final android.os.ConditionVariable loadCondition;
    private final com.apple.android.music.playback.controller.NoisyAudioReceiver noisyAudioReceiver;
    private final com.apple.android.music.playback.player.MediaPlayer player;
    protected final com.apple.android.music.playback.player.MediaPlayerContext playerContext;
    private boolean resumePlaybackOnFocusGain;
    private final android.os.PowerManager.WakeLock wakeLock;
    private final android.net.wifi.WifiManager.WifiLock wifiLock;

    /* JADX INFO: compiled from: MusicApp */
    public class MsgPrepareArgs {
        boolean playWhenReady;
        int playbackQueueInsertionType;
        com.apple.android.music.playback.queue.PlaybackQueueItemProvider queueProvider;
        int startPlaybackPosition;
        final /* synthetic */ com.apple.android.music.playback.controller.LocalMediaPlayerController this$0;

        private MsgPrepareArgs(com.apple.android.music.playback.controller.LocalMediaPlayerController r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        public /* synthetic */ MsgPrepareArgs(com.apple.android.music.playback.controller.LocalMediaPlayerController r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }
    }

    static {
            java.lang.String r0 = "org.bytedeco.javacpp.maxphysicalbytes"
            java.lang.String r1 = "0"
            java.lang.System.setProperty(r0, r1)
            java.lang.String r0 = "org.bytedeco.javacpp.maxbytes"
            java.lang.System.setProperty(r0, r1)
            return
    }

    public LocalMediaPlayerController(android.os.Handler r7) {
            r6 = this;
            r6.<init>()
            android.os.HandlerThread r0 = new android.os.HandlerThread
            java.lang.String r1 = "MediaPlayerController:Handler"
            r2 = 2
            r0.<init>(r1, r2)
            r6.controllerHandlerThread = r0
            r0.start()
            android.os.Handler r1 = new android.os.Handler
            android.os.Looper r0 = r0.getLooper()
            r1.<init>(r0, r6)
            r6.controllerHandler = r1
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r7 = r7.getLooper()
            r0.<init>(r7, r6)
            r6.eventHandler = r0
            java.util.concurrent.CopyOnWriteArraySet r7 = new java.util.concurrent.CopyOnWriteArraySet
            r7.<init>()
            r6.listeners = r7
            android.os.ConditionVariable r7 = new android.os.ConditionVariable
            r7.<init>()
            r6.loadCondition = r7
            lb.a r7 = Oc.c.h()
            Ck.b0 r7 = r7.a()
            java.lang.Object r7 = r7.f2301a
            android.content.Context r7 = (android.content.Context) r7
            java.lang.String r0 = "audio"
            java.lang.Object r0 = r7.getSystemService(r0)
            android.media.AudioManager r0 = (android.media.AudioManager) r0
            r6.audioManager = r0
            r0 = 0
            r6.audioFocusState = r0
            r6.resumePlaybackOnFocusGain = r0
            com.apple.android.music.playback.controller.NoisyAudioReceiver r2 = new com.apple.android.music.playback.controller.NoisyAudioReceiver
            r2.<init>(r7, r1, r6)
            r6.noisyAudioReceiver = r2
            java.lang.String r2 = "power"
            java.lang.Object r2 = r7.getSystemService(r2)
            android.os.PowerManager r2 = (android.os.PowerManager) r2
            java.lang.String r3 = "AppleMusic:Playback"
            r4 = 0
            if (r2 != 0) goto L66
            r6.wakeLock = r4
            goto L72
        L66:
            r5 = 536870913(0x20000001, float:1.0842023E-19)
            android.os.PowerManager$WakeLock r2 = r2.newWakeLock(r5, r3)
            r6.wakeLock = r2
            r2.setReferenceCounted(r0)
        L72:
            java.lang.String r2 = "wifi"
            java.lang.Object r7 = r7.getSystemService(r2)
            android.net.wifi.WifiManager r7 = (android.net.wifi.WifiManager) r7
            if (r7 != 0) goto L7f
            r6.wifiLock = r4
            goto L89
        L7f:
            r2 = 3
            android.net.wifi.WifiManager$WifiLock r7 = r7.createWifiLock(r2, r3)
            r6.wifiLock = r7
            r7.setReferenceCounted(r0)
        L89:
            com.apple.android.music.playback.player.MediaPlayerContext r7 = com.apple.android.music.playback.player.MediaPlayerContextFactory.createPlayerContext()
            r6.playerContext = r7
            com.apple.android.music.playback.player.MediaPlayer r0 = com.apple.android.music.playback.player.MediaPlayerFactory.create(r7, r1)
            r6.player = r0
            r0.addListener(r6)
            com.apple.android.music.playback.reporting.PlayActivityEventHandler r1 = new com.apple.android.music.playback.reporting.PlayActivityEventHandler
            com.apple.android.music.playback.queue.PlaybackQueueManager r2 = r0.getPlaybackQueueManager()
            r1.<init>(r2)
            r0.addListener(r1)
            r0.addSkipInProgressListener(r1)
            com.apple.android.music.playback.reporting.performance.PlaybackSessionEventHandler r1 = new com.apple.android.music.playback.reporting.performance.PlaybackSessionEventHandler
            r1.<init>(r7, r0, r6)
            r0.addListener(r1)
            r0.addSkipInProgressListener(r1)
            r7.getCrossFadeState()
            int r1 = r7.getCrossFadeState()
            r0.setCrossFadeState(r1)
            int r7 = r7.getCrossFadeDuration()
            r0.setCrossFadeDuration(r7)
            r7 = -1
            r6.audioVariant = r7
            return
    }

    private void abandonAudioFocus() {
            r2 = this;
            int r0 = r2.audioFocusState
            if (r0 == 0) goto L10
            android.media.AudioManager r0 = r2.audioManager
            int r0 = r0.abandonAudioFocus(r2)
            r1 = 1
            if (r0 != r1) goto L10
            r0 = 0
            r2.audioFocusState = r0
        L10:
            return
    }

    @android.annotation.SuppressLint({"WakelockTimeout"})
    private void acquireLocks() {
            r1 = this;
            android.net.wifi.WifiManager$WifiLock r0 = r1.wifiLock
            if (r0 == 0) goto Lf
            boolean r0 = r0.isHeld()
            if (r0 != 0) goto Lf
            android.net.wifi.WifiManager$WifiLock r0 = r1.wifiLock
            r0.acquire()
        Lf:
            android.os.PowerManager$WakeLock r0 = r1.wakeLock
            if (r0 == 0) goto L1e
            boolean r0 = r0.isHeld()
            if (r0 != 0) goto L1e
            android.os.PowerManager$WakeLock r1 = r1.wakeLock
            r1.acquire()
        L1e:
            return
    }

    private void addQueueItemsInternal(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1, int r2) {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            r0.addQueueItems(r1, r2)
            return
    }

    private static java.lang.String formatPlaybackState(int r1) {
            if (r1 == 0) goto L11
            r0 = 1
            if (r1 == r0) goto Le
            r0 = 2
            if (r1 == r0) goto Lb
            java.lang.String r1 = ""
            return r1
        Lb:
            java.lang.String r1 = "PAUSED"
            return r1
        Le:
            java.lang.String r1 = "PLAYING"
            return r1
        L11:
            java.lang.String r1 = "STOPPED"
            return r1
    }

    private void handleAudioFocusChange(int r4) {
            r3 = this;
            r0 = -3
            if (r4 == r0) goto L39
            r0 = -2
            r1 = 0
            r2 = 1
            if (r4 == r0) goto L27
            r0 = -1
            if (r4 == r0) goto L21
            if (r4 == r2) goto Le
            goto L20
        Le:
            r3.audioFocusState = r2
            com.apple.android.music.playback.player.MediaPlayer r4 = r3.player
            r0 = 1065353216(0x3f800000, float:1.0)
            r4.setVolume(r0)
            boolean r4 = r3.resumePlaybackOnFocusGain
            if (r4 == 0) goto L20
            r3.resumePlaybackOnFocusGain = r1
            r3.playInternal()
        L20:
            return
        L21:
            r3.audioFocusState = r1
            r3.pauseInternal()
            return
        L27:
            r4 = 3
            r3.audioFocusState = r4
            com.apple.android.music.playback.player.MediaPlayer r4 = r3.player
            int r4 = r4.getPlaybackState()
            if (r4 != r2) goto L33
            r1 = r2
        L33:
            r3.resumePlaybackOnFocusGain = r1
            r3.pauseInternal()
            return
        L39:
            r4 = 2
            r3.audioFocusState = r4
            com.apple.android.music.playback.player.MediaPlayer r3 = r3.player
            r4 = 1045220557(0x3e4ccccd, float:0.2)
            r3.setVolume(r4)
            return
    }

    private void moveQueueItemInternal(long r1, long r3, int r5) {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            r0.moveQueueItemWithId(r1, r3, r5)
            return
    }

    private void onPlaybackStopped() {
            r1 = this;
            r1.abandonAudioFocus()
            com.apple.android.music.playback.controller.NoisyAudioReceiver r0 = r1.noisyAudioReceiver
            r0.unregister()
            r1.releaseLocks()
            return
    }

    private void pauseInternal() {
            r1 = this;
            com.apple.android.music.playback.controller.NoisyAudioReceiver r0 = r1.noisyAudioReceiver
            r0.unregister()
            r1.releaseLocks()
            com.apple.android.music.playback.player.MediaPlayer r1 = r1.player
            r1.pause()
            return
    }

    private void playInternal() {
            r1 = this;
            boolean r0 = r1.requestAudioFocus()
            if (r0 == 0) goto L13
            com.apple.android.music.playback.controller.NoisyAudioReceiver r0 = r1.noisyAudioReceiver
            r0.register()
            r1.acquireLocks()
            com.apple.android.music.playback.player.MediaPlayer r1 = r1.player
            r1.play()
        L13:
            return
    }

    private void prepareInternal(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1, int r2, boolean r3, int r4) {
            r0 = this;
            if (r3 == 0) goto L17
            boolean r3 = r0.requestAudioFocus()
            if (r3 == 0) goto L17
            com.apple.android.music.playback.controller.NoisyAudioReceiver r3 = r0.noisyAudioReceiver
            r3.register()
            r0.acquireLocks()
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            r3 = 1
            r0.prepare(r1, r2, r3, r4)
            return
        L17:
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            r3 = 0
            r0.prepare(r1, r2, r3, r4)
            return
    }

    private void releaseInternal() {
            r1 = this;
            r1.onPlaybackStopped()
            com.apple.android.music.playback.player.MediaPlayer r0 = r1.player
            r0.release()
            android.os.HandlerThread r0 = r1.controllerHandlerThread
            r0.quit()
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r1 = r1.listeners
            r1.clear()
            return
    }

    private void releaseLocks() {
            r1 = this;
            android.net.wifi.WifiManager$WifiLock r0 = r1.wifiLock
            if (r0 == 0) goto Lf
            boolean r0 = r0.isHeld()
            if (r0 == 0) goto Lf
            android.net.wifi.WifiManager$WifiLock r0 = r1.wifiLock
            r0.release()
        Lf:
            android.os.PowerManager$WakeLock r0 = r1.wakeLock
            if (r0 == 0) goto L1e
            boolean r0 = r0.isHeld()
            if (r0 == 0) goto L1e
            android.os.PowerManager$WakeLock r1 = r1.wakeLock
            r1.release()
        L1e:
            return
    }

    private void removeProviderInternal(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1) {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            r0.removeProvider(r1)
            return
    }

    private void removeQueueItemInternal(long r1) {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            r0.removeQueueItemWithId(r1)
            return
    }

    private boolean requestAudioFocus() {
            r4 = this;
            int r0 = r4.audioFocusState
            r1 = 0
            r2 = 1
            if (r0 == r2) goto L3d
            android.media.AudioAttributes$Builder r0 = new android.media.AudioAttributes$Builder
            r0.<init>()
            android.media.AudioAttributes$Builder r0 = r0.setUsage(r2)
            r3 = 2
            android.media.AudioAttributes$Builder r0 = r0.setContentType(r3)
            r3 = 3
            android.media.AudioAttributes$Builder r0 = r0.setLegacyStreamType(r3)
            android.media.AudioAttributes r0 = r0.build()
            android.media.AudioFocusRequest$Builder r3 = new android.media.AudioFocusRequest$Builder
            r3.<init>(r2)
            android.media.AudioFocusRequest$Builder r0 = r3.setAudioAttributes(r0)
            android.os.Handler r3 = r4.controllerHandler
            android.media.AudioFocusRequest$Builder r0 = r0.setOnAudioFocusChangeListener(r4, r3)
            android.media.AudioFocusRequest r0 = r0.build()
            android.media.AudioManager r3 = r4.audioManager
            int r0 = r3.requestAudioFocus(r0)
            if (r0 != r2) goto L3a
            r0 = r2
            goto L3b
        L3a:
            r0 = r1
        L3b:
            r4.audioFocusState = r0
        L3d:
            int r4 = r4.audioFocusState
            if (r4 != r2) goto L42
            return r2
        L42:
            return r1
    }

    private void restoreStateInternal(boolean r2) {
            r1 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r1.player
            r0.restoreState(r2)
            android.os.Handler r2 = r1.eventHandler
            r0 = 32
            android.os.Message r2 = r2.obtainMessage(r0)
            r2.sendToTarget()
            android.os.ConditionVariable r1 = r1.loadCondition
            r1.open()
            return
    }

    private boolean retryInternal() {
            r1 = this;
            boolean r0 = r1.requestAudioFocus()
            if (r0 == 0) goto L15
            com.apple.android.music.playback.controller.NoisyAudioReceiver r0 = r1.noisyAudioReceiver
            r0.register()
            r1.acquireLocks()
            com.apple.android.music.playback.player.MediaPlayer r1 = r1.player
            boolean r1 = r1.retry()
            return r1
        L15:
            r1 = 0
            return r1
    }

    private void seekInternal(long r1) {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            r0.seekToPosition(r1)
            return
    }

    private void setContinuousPlaybackStateInternal(boolean r1) {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            r0.setContinuousPlaybackState(r1)
            return
    }

    private void setCrossFadeDurationInternal(int r1) {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            r0.setCrossFadeDuration(r1)
            return
    }

    private void setCrossFadeModeInternal(int r1) {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            r0.setCrossFadeState(r1)
            return
    }

    private void setRadioLikeStateInternal(int r1) {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            r0.setRadioLikeState(r1)
            return
    }

    private void setRepeatModeInternal(int r1) {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            r0.setRepeatMode(r1)
            return
    }

    private void setShuffleModeInternal(int r1) {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            r0.setShuffleMode(r1)
            return
    }

    private void setTimedTextOutputHandlerInternal(com.apple.android.music.playback.player.TimedTextOutput r1, android.os.Handler r2) {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            r0.setTimedTextOutputHandler(r1, r2)
            return
    }

    private void setTimedTextTrackSelectionInternal(com.apple.android.music.playback.model.MediaPlayerTrackInfo r1) {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            r0.setTimedTextTrackSelection(r1)
            return
    }

    private void setVideoOutputSurfaceInternal(android.view.Surface r1) {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            r0.setVideoOutputSurface(r1)
            return
    }

    private void skipInternal(int r1) {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            r0.changePlaybackIndexBy(r1)
            return
    }

    private void skipToQueueItemInternal(long r2) {
            r1 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r1.player
            boolean r2 = r0.setPlaybackIndexFromQueueId(r2)
            if (r2 == 0) goto Lb
            r1.play()
        Lb:
            return
    }

    private void stopInternal() {
            r0 = this;
            r0.onPlaybackStopped()
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            r0.stop()
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void addListener(com.apple.android.music.playback.controller.MediaPlayerController.Listener r1) {
            r0 = this;
            if (r1 != 0) goto L3
            return
        L3:
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r0 = r0.listeners
            r0.add(r1)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void addQueueItems(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r3, int r4) {
            r2 = this;
            if (r3 != 0) goto L3
            return
        L3:
            android.os.Handler r2 = r2.controllerHandler
            r0 = 13
            r1 = 0
            android.os.Message r2 = r2.obtainMessage(r0, r4, r1, r3)
            r2.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canAddToQueueSection() {
            r1 = this;
            com.apple.android.music.playback.player.MediaPlayer r1 = r1.player
            r0 = 10
            boolean r1 = r1.canAddItemsToPlaybackQueue(r0)
            return r1
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canAppendToPlaybackQueue() {
            r1 = this;
            com.apple.android.music.playback.player.MediaPlayer r1 = r1.player
            r0 = 2
            boolean r1 = r1.canAddItemsToPlaybackQueue(r0)
            return r1
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canEditPlaybackQueue() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            boolean r0 = r0.canEditPlaybackQueue()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canPrependToPlaybackQueue() {
            r1 = this;
            com.apple.android.music.playback.player.MediaPlayer r1 = r1.player
            r0 = 3
            boolean r1 = r1.canAddItemsToPlaybackQueue(r0)
            return r1
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canSeek() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            boolean r0 = r0.canSeek()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canSetContinuousPlaybackMode() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            boolean r0 = r0.canSetContinuousPlaybackMode()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canSetCrossFadeMode() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            boolean r0 = r0.canSetCrossFadeMode()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canSetRadioLikeState() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            boolean r0 = r0.canSetRadioLikeState()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canSetRepeatMode() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            boolean r0 = r0.canSetRepeatMode()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canSetShuffleMode() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            boolean r0 = r0.canSetShuffleMode()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canSkipToNextItem() {
            r1 = this;
            com.apple.android.music.playback.player.MediaPlayer r1 = r1.player
            int r1 = r1.getNextItemIndex()
            r0 = -1
            if (r1 == r0) goto Lb
            r1 = 1
            return r1
        Lb:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canSkipToPreviousItem() {
            r1 = this;
            com.apple.android.music.playback.player.MediaPlayer r1 = r1.player
            int r1 = r1.getPreviousItemIndex()
            r0 = -1
            if (r1 == r0) goto Lb
            r1 = 1
            return r1
        Lb:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canSkipToQueueItem() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            boolean r0 = r0.canSetPlaybackIndexForQueueId()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void clearQueueSection() {
            r1 = this;
            android.os.Handler r1 = r1.controllerHandler
            r0 = 54
            android.os.Message r1 = r1.obtainMessage(r0)
            r1.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public java.util.List<com.apple.android.music.playback.model.PlayerQueueItem> getAllQueueItems() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            java.util.List r0 = r0.getAllQueueItems()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getAudioVariant() {
            r0 = this;
            int r0 = r0.audioVariant
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public java.util.Set<com.apple.android.music.playback.model.MediaPlayerTrackInfo> getAvailableTracks() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            java.util.Set r0 = r0.getAvailableTracks()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public long getBufferedPosition() {
            r4 = this;
            com.apple.android.music.playback.player.MediaPlayer r4 = r4.player
            long r0 = r4.getBufferedPosition()
            r2 = -1
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto Ld
            return r2
        Ld:
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public java.lang.String getContainerArtworkToken() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            java.lang.String r0 = r0.getContainerArtworkToken()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getContinuousPlaybackState() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            int r0 = r0.getContinuousPlaybackState()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getCrossFadeDuration() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            int r0 = r0.getCrossFadeDuration()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getCrossFadeMode() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            int r0 = r0.getCrossFadeMode()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getCrossFadeState() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            int r0 = r0.getCrossFadeState()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public java.lang.String getCurrentContainerHashId() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            java.lang.String r0 = r0.getCurrentContainerHashId()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getCurrentContainerIndex() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            int r0 = r0.getCurrentContainerIndex()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public long getCurrentContainerPersistentId() {
            r2 = this;
            com.apple.android.music.playback.player.MediaPlayer r2 = r2.player
            long r0 = r2.getCurrentContainerPersistentId()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public java.lang.String getCurrentContainerStoreId() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            java.lang.String r0 = r0.getCurrentContainerStoreId()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getCurrentContainerType() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            int r0 = r0.getCurrentContainerType()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public com.apple.android.music.playback.model.PlayerQueueItem getCurrentItem() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            com.apple.android.music.playback.model.PlayerQueueItem r0 = r0.getCurrentItem()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public com.apple.android.music.playback.player.PlaybackFormat getCurrentPlaybackFormat() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            com.apple.android.music.playback.player.PlaybackFormat r0 = r0.getCurrentPlaybackFormat()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public long getCurrentPosition() {
            r4 = this;
            com.apple.android.music.playback.player.MediaPlayer r4 = r4.player
            long r0 = r4.getCurrentPosition()
            r2 = -1
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto Ld
            return r2
        Ld:
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public long getDuration() {
            r4 = this;
            com.apple.android.music.playback.player.MediaPlayer r4 = r4.player
            long r0 = r4.getDuration()
            r2 = -1
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto Ld
            return r2
        Ld:
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getPlaybackQueueIndex() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            int r0 = r0.getPlaybackQueueIndex()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getPlaybackQueueItemCount() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            int r0 = r0.getPlaybackItemCount()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getPlaybackQueueRepeatableItemCount() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            int r0 = r0.getRepeatablePlaybackItemCount()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public float getPlaybackRate() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            float r0 = r0.getPlaybackRate()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getPlaybackState() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            int r0 = r0.getPlaybackState()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy getPlaybackStoreConfiguration() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r0.playerContext
            com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy r0 = r0.getPlaybackStoreConfigurationProxy()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean getQueueHasMultipleContainers() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            boolean r0 = r0.getQueueHasMultipleContainers()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public java.util.List<com.apple.android.music.playback.model.PlayerQueueItem> getQueueItems() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            java.util.List r0 = r0.getQueueItems()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getRepeatMode() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            int r0 = r0.getRepeatMode()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public long getSavedPlaybackPosition() {
            r2 = this;
            com.apple.android.music.playback.player.MediaPlayer r2 = r2.player
            long r0 = r2.getSavedPlaybackPosition()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getShuffleMode() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            int r0 = r0.getShuffleMode()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public java.lang.String getSourceContainerTitle() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            java.lang.String r0 = r0.getSourceContainerTitle()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public com.apple.android.music.playback.player.PlaybackFormat getTargetedPlaybackFormat(long r1) {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            com.apple.android.music.playback.player.PlaybackFormat r0 = r0.getTargetedPlaybackFormat(r1)
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getVideoHeight() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            int r0 = r0.getVideoHeight()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public float getVideoPixelAspectRatio() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            float r0 = r0.getVideoPixelAspectRatio()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getVideoWidth() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            int r0 = r0.getVideoWidth()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public float getVocalAttenuationLevel() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            float r0 = r0.getVocalAttenuationLevel()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getVocalAttenuationMode() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            int r0 = r0.getVocalAttenuationMode()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getVocalAttenuationState() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            int r0 = r0.getVocalAttenuationState()
            return r0
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(android.os.Message r11) {
            r10 = this;
            int r0 = r11.what
            r1 = 0
            r2 = 1
            switch(r0) {
                case 1: goto L3d7;
                case 2: goto L3d2;
                case 3: goto L3c7;
                case 4: goto L3c0;
                case 5: goto L3b7;
                case 6: goto L3b0;
                case 7: goto L3a9;
                case 8: goto L3a4;
                case 9: goto L39f;
                case 10: goto L398;
                case 11: goto L38b;
                case 12: goto L368;
                case 13: goto L35d;
                case 14: goto L127;
                case 15: goto L338;
                case 16: goto L330;
                case 17: goto L32a;
                case 18: goto L320;
                case 19: goto L305;
                case 20: goto L2ee;
                case 21: goto L2d0;
                case 22: goto L2ad;
                case 23: goto L292;
                case 24: goto L277;
                case 25: goto L25e;
                case 26: goto L245;
                case 27: goto L22a;
                case 28: goto L20b;
                case 29: goto L1e8;
                case 30: goto L1cd;
                case 31: goto L1b2;
                case 32: goto L19b;
                case 33: goto L180;
                case 34: goto L16e;
                case 35: goto L166;
                case 36: goto L15c;
                case 37: goto L143;
                case 38: goto L12a;
                case 39: goto L120;
                case 40: goto L116;
                case 41: goto L110;
                case 42: goto Lf7;
                case 43: goto Lf1;
                case 44: goto Ld6;
                case 45: goto La8;
                case 46: goto L7;
                case 47: goto L8d;
                case 48: goto L74;
                case 49: goto L5b;
                case 50: goto L40;
                case 51: goto L25;
                case 52: goto L1d;
                case 53: goto Le;
                case 54: goto L8;
                default: goto L7;
            }
        L7:
            return r1
        L8:
            com.apple.android.music.playback.player.MediaPlayer r10 = r10.player
            r10.clearQueueSection()
            return r2
        Le:
            com.apple.android.music.playback.player.MediaPlayer r10 = r10.player
            int r11 = r11.arg1
            float r11 = (float) r11
            r0 = 1065353216(0x3f800000, float:1.0)
            float r11 = r11 * r0
            r0 = 1120403456(0x42c80000, float:100.0)
            float r11 = r11 / r0
            r10.setVocalAttenuationLevel(r11)
            return r2
        L1d:
            com.apple.android.music.playback.player.MediaPlayer r10 = r10.player
            int r11 = r11.arg1
            r10.setVocalAttenuationMode(r11)
            return r2
        L25:
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r10 = r10.listeners
            java.util.Iterator r10 = r10.iterator()
        L2b:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L3f
            java.lang.Object r0 = r10.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r0 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r0
            java.lang.Object r1 = r11.obj
            com.apple.android.music.playback.model.MediaAssetCacheInfoList r1 = (com.apple.android.music.playback.model.MediaAssetCacheInfoList) r1
            r0.onMediaAssetCacheScanCompleted(r1)
            goto L2b
        L3f:
            return r2
        L40:
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r10 = r10.listeners
            java.util.Iterator r10 = r10.iterator()
        L46:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L5a
            java.lang.Object r0 = r10.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r0 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r0
            java.lang.Object r1 = r11.obj
            com.apple.android.music.playback.model.MediaAssetCacheInfoList r1 = (com.apple.android.music.playback.model.MediaAssetCacheInfoList) r1
            r0.onMediaAssetCacheUpdated(r1)
            goto L46
        L5a:
            return r2
        L5b:
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r10 = r10.listeners
            java.util.Iterator r10 = r10.iterator()
        L61:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L73
            java.lang.Object r0 = r10.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r0 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r0
            java.lang.Object r1 = r11.obj
            r0.onPerformancePlaybackErrorEvent(r1)
            goto L61
        L73:
            return r2
        L74:
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r10 = r10.listeners
            java.util.Iterator r10 = r10.iterator()
        L7a:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L8c
            java.lang.Object r0 = r10.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r0 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r0
            java.lang.Object r1 = r11.obj
            r0.onPerformancePlaybackSessionEvent(r1)
            goto L7a
        L8c:
            return r2
        L8d:
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r10 = r10.listeners
            java.util.Iterator r10 = r10.iterator()
        L93:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto La7
            java.lang.Object r0 = r10.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r0 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r0
            int r1 = r11.arg1
            int r3 = r11.arg2
            r0.onDeviceWithLowerSampleRate(r1, r3)
            goto L93
        La7:
            return r2
        La8:
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r0 = r10.listeners
            java.util.Iterator r0 = r0.iterator()
        Lae:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Ld5
            java.lang.Object r1 = r0.next()
            r3 = r1
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r3 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r3
            java.lang.Object r1 = r11.obj
            com.apple.android.music.playback.player.MediaPlayer$VariantChangedMsgPayload r1 = (com.apple.android.music.playback.player.MediaPlayer.VariantChangedMsgPayload) r1
            com.apple.android.music.playback.player.MediaPlayer r4 = r10.player
            int r5 = r1.trackVariant
            long r6 = r1.periodId
            com.google.android.exoplayer2.Format r8 = r1.oldFormat
            com.apple.android.music.playback.player.PlaybackFormat r8 = com.apple.android.music.playback.player.PlaybackFormat.fromFormat(r8)
            com.google.android.exoplayer2.Format r1 = r1.newFormat
            com.apple.android.music.playback.player.PlaybackFormat r9 = com.apple.android.music.playback.player.PlaybackFormat.fromFormat(r1)
            r3.onPlaybackAudioVariantChanged(r4, r5, r6, r8, r9)
            goto Lae
        Ld5:
            return r2
        Ld6:
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r0 = r10.listeners
            java.util.Iterator r0 = r0.iterator()
        Ldc:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lf0
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r1 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r1
            java.lang.Object r3 = r11.obj
            com.apple.android.music.playback.queue.PlaybackModeContainer r3 = (com.apple.android.music.playback.queue.PlaybackModeContainer) r3
            r1.onPlaybackModeChanged(r10, r3)
            goto Ldc
        Lf0:
            return r2
        Lf1:
            int r11 = r11.arg1
            r10.setCrossFadeDurationInternal(r11)
            return r2
        Lf7:
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r0 = r10.listeners
            java.util.Iterator r0 = r0.iterator()
        Lfd:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L10f
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r1 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r1
            int r3 = r11.arg1
            r1.onPlaybackCrossFadeModeChanged(r10, r3)
            goto Lfd
        L10f:
            return r2
        L110:
            int r11 = r11.arg1
            r10.setCrossFadeModeInternal(r11)
            return r2
        L116:
            int r11 = r11.arg1
            if (r11 != 0) goto L11b
            goto L11c
        L11b:
            r1 = r2
        L11c:
            r10.setContinuousPlaybackStateInternal(r1)
            return r2
        L120:
            java.lang.Object r0 = r11.obj
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r0 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r0
            r10.removeProviderInternal(r0)
        L127:
            r3 = r10
            goto L355
        L12a:
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r10 = r10.listeners
            java.util.Iterator r10 = r10.iterator()
        L130:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L142
            java.lang.Object r0 = r10.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r0 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r0
            java.lang.Object r1 = r11.obj
            r0.onPerformanceDownloadCompleteEvent(r1)
            goto L130
        L142:
            return r2
        L143:
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r10 = r10.listeners
            java.util.Iterator r10 = r10.iterator()
        L149:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L15b
            java.lang.Object r0 = r10.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r0 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r0
            java.lang.Object r1 = r11.obj
            r0.onPerformancePlayBackStartEvent(r1)
            goto L149
        L15b:
            return r2
        L15c:
            com.apple.android.music.playback.player.MediaPlayer r10 = r10.player
            java.lang.Object r11 = r11.obj
            com.apple.android.music.playback.player.PlayerMediaItemPositionProvider r11 = (com.apple.android.music.playback.player.PlayerMediaItemPositionProvider) r11
            r10.setItemPositionProvider(r11)
            return r2
        L166:
            java.lang.Object r11 = r11.obj
            com.apple.android.music.playback.model.MediaPlayerTrackInfo r11 = (com.apple.android.music.playback.model.MediaPlayerTrackInfo) r11
            r10.setTimedTextTrackSelectionInternal(r11)
            return r2
        L16e:
            java.lang.Object r11 = r11.obj
            android.util.Pair r11 = (android.util.Pair) r11
            if (r11 == 0) goto L17f
            java.lang.Object r0 = r11.first
            com.apple.android.music.playback.player.TimedTextOutput r0 = (com.apple.android.music.playback.player.TimedTextOutput) r0
            java.lang.Object r11 = r11.second
            android.os.Handler r11 = (android.os.Handler) r11
            r10.setTimedTextOutputHandlerInternal(r0, r11)
        L17f:
            return r2
        L180:
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r0 = r10.listeners
            java.util.Iterator r0 = r0.iterator()
        L186:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L19a
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r1 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r1
            java.lang.Object r3 = r11.obj
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider$CancellationContext r3 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider.CancellationContext) r3
            r1.onReadyToAddContinuousProvider(r10, r3)
            goto L186
        L19a:
            return r2
        L19b:
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r11 = r10.listeners
            java.util.Iterator r11 = r11.iterator()
        L1a1:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto L1b1
            java.lang.Object r0 = r11.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r0 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r0
            r0.onPlayerStateRestored(r10)
            goto L1a1
        L1b1:
            return r2
        L1b2:
            java.lang.Object r11 = r11.obj
            com.apple.android.music.playback.model.MediaPlayerException r11 = (com.apple.android.music.playback.model.MediaPlayerException) r11
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r0 = r10.listeners
            java.util.Iterator r0 = r0.iterator()
        L1bc:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1cc
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r1 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r1
            r1.onPlaybackError(r10, r11)
            goto L1bc
        L1cc:
            return r2
        L1cd:
            java.lang.Object r11 = r11.obj
            java.util.Set r11 = (java.util.Set) r11
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r0 = r10.listeners
            java.util.Iterator r0 = r0.iterator()
        L1d7:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1e7
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r1 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r1
            r1.onAvailableTracksChanged(r10, r11)
            goto L1d7
        L1e7:
            return r2
        L1e8:
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r0 = r10.listeners
            java.util.Iterator r0 = r0.iterator()
        L1ee:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L20a
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r1 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r1
            int r3 = r11.arg1
            int r4 = r11.arg2
            java.lang.Object r5 = r11.obj
            java.lang.Float r5 = (java.lang.Float) r5
            float r5 = r5.floatValue()
            r1.onVideoSizeChanged(r10, r3, r4, r5)
            goto L1ee
        L20a:
            return r2
        L20b:
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r0 = r10.listeners
            java.util.Iterator r0 = r0.iterator()
        L211:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L229
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r1 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r1
            java.lang.Object r3 = r11.obj
            com.apple.android.music.playback.model.PlayerQueueItem r3 = (com.apple.android.music.playback.model.PlayerQueueItem) r3
            long r4 = com.apple.android.music.playback.util.HandlerUtil.unpackLongFromMessageArgs(r11)
            r1.onItemEnded(r10, r3, r4)
            goto L211
        L229:
            return r2
        L22a:
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r0 = r10.listeners
            java.util.Iterator r0 = r0.iterator()
        L230:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L244
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r1 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r1
            java.lang.Object r3 = r11.obj
            com.apple.android.music.playback.model.PlayerQueueItem r3 = (com.apple.android.music.playback.model.PlayerQueueItem) r3
            r1.onMetadataUpdated(r10, r3)
            goto L230
        L244:
            return r2
        L245:
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r0 = r10.listeners
            java.util.Iterator r0 = r0.iterator()
        L24b:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L25d
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r1 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r1
            int r3 = r11.arg1
            r1.onPlaybackShuffleModeChanged(r10, r3)
            goto L24b
        L25d:
            return r2
        L25e:
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r0 = r10.listeners
            java.util.Iterator r0 = r0.iterator()
        L264:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L276
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r1 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r1
            int r3 = r11.arg1
            r1.onPlaybackRepeatModeChanged(r10, r3)
            goto L264
        L276:
            return r2
        L277:
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r0 = r10.listeners
            java.util.Iterator r0 = r0.iterator()
        L27d:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L291
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r1 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r1
            java.lang.Object r3 = r11.obj
            com.apple.android.music.playback.queue.PlaybackQueueItemsAdded r3 = (com.apple.android.music.playback.queue.PlaybackQueueItemsAdded) r3
            r1.onPlaybackQueueItemsAdded(r10, r3)
            goto L27d
        L291:
            return r2
        L292:
            java.lang.Object r11 = r11.obj
            java.util.List r11 = (java.util.List) r11
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r0 = r10.listeners
            java.util.Iterator r0 = r0.iterator()
        L29c:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2ac
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r1 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r1
            r1.onPlaybackQueueChanged(r10, r11)
            goto L29c
        L2ac:
            return r2
        L2ad:
            java.lang.Object r11 = r11.obj
            android.util.Pair r11 = (android.util.Pair) r11
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r0 = r10.listeners
            java.util.Iterator r0 = r0.iterator()
        L2b7:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2cf
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r1 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r1
            java.lang.Object r3 = r11.first
            com.apple.android.music.playback.model.PlayerQueueItem r3 = (com.apple.android.music.playback.model.PlayerQueueItem) r3
            java.lang.Object r4 = r11.second
            com.apple.android.music.playback.model.PlayerQueueItem r4 = (com.apple.android.music.playback.model.PlayerQueueItem) r4
            r1.onCurrentItemChanged(r10, r3, r4)
            goto L2b7
        L2cf:
            return r2
        L2d0:
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r0 = r10.listeners
            java.util.Iterator r0 = r0.iterator()
        L2d6:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L2ed
            java.lang.Object r3 = r0.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r3 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r3
            int r4 = r11.arg1
            if (r4 != r2) goto L2e8
            r4 = r2
            goto L2e9
        L2e8:
            r4 = r1
        L2e9:
            r3.onBufferingStateChanged(r10, r4)
            goto L2d6
        L2ed:
            return r2
        L2ee:
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r11 = r10.listeners
            java.util.Iterator r11 = r11.iterator()
        L2f4:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto L304
            java.lang.Object r0 = r11.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r0 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r0
            r0.onPlaybackStateUpdated(r10)
            goto L2f4
        L304:
            return r2
        L305:
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r0 = r10.listeners
            java.util.Iterator r0 = r0.iterator()
        L30b:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L31f
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r1 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r1
            int r3 = r11.arg1
            int r4 = r11.arg2
            r1.onPlaybackStateChanged(r10, r3, r4)
            goto L30b
        L31f:
            return r2
        L320:
            int r11 = r11.arg1
            if (r11 != 0) goto L325
            goto L326
        L325:
            r1 = r2
        L326:
            r10.restoreStateInternal(r1)
            return r2
        L32a:
            int r11 = r11.arg1
            r10.setRadioLikeStateInternal(r11)
            return r2
        L330:
            java.lang.Object r11 = r11.obj
            android.view.Surface r11 = (android.view.Surface) r11
            r10.setVideoOutputSurfaceInternal(r11)
            return r2
        L338:
            java.lang.Object r0 = r11.obj
            android.util.Pair r0 = (android.util.Pair) r0
            long r4 = com.apple.android.music.playback.util.HandlerUtil.unpackLongFromMessageArgs(r11)
            java.lang.Object r11 = r0.first
            java.lang.Long r11 = (java.lang.Long) r11
            long r6 = r11.longValue()
            java.lang.Object r11 = r0.second
            java.lang.Integer r11 = (java.lang.Integer) r11
            int r8 = r11.intValue()
            r3 = r10
            r3.moveQueueItemInternal(r4, r6, r8)
            return r2
        L355:
            long r10 = com.apple.android.music.playback.util.HandlerUtil.unpackLongFromMessageArgs(r11)
            r3.removeQueueItemInternal(r10)
            return r2
        L35d:
            r3 = r10
            java.lang.Object r10 = r11.obj
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r10 = (com.apple.android.music.playback.queue.PlaybackQueueItemProvider) r10
            int r11 = r11.arg1
            r3.addQueueItemsInternal(r10, r11)
            return r2
        L368:
            r3 = r10
            long r10 = com.apple.android.music.playback.util.HandlerUtil.unpackLongFromMessageArgs(r11)
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r0 = r3.listeners
            java.util.Iterator r0 = r0.iterator()
        L373:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L387
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r1 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r1
            java.lang.Long r4 = java.lang.Long.valueOf(r10)
            r1.onSeekToPosition(r3, r4)
            goto L373
        L387:
            r3.seekInternal(r10)
            return r2
        L38b:
            r3 = r10
            com.apple.android.music.playback.player.MediaPlayer r10 = r3.player
            int r10 = r10.getPlaybackState()
            if (r10 == r2) goto L397
            r3.stopInternal()
        L397:
            return r2
        L398:
            r3 = r10
            int r10 = r11.arg1
            r3.handleAudioFocusChange(r10)
            return r2
        L39f:
            r3 = r10
            r3.releaseInternal()
            return r2
        L3a4:
            r3 = r10
            r3.stopInternal()
            return r2
        L3a9:
            r3 = r10
            int r10 = r11.arg1
            r3.setShuffleModeInternal(r10)
            return r2
        L3b0:
            r3 = r10
            int r10 = r11.arg1
            r3.setRepeatModeInternal(r10)
            return r2
        L3b7:
            r3 = r10
            long r10 = com.apple.android.music.playback.util.HandlerUtil.unpackLongFromMessageArgs(r11)
            r3.skipToQueueItemInternal(r10)
            return r2
        L3c0:
            r3 = r10
            int r10 = r11.arg1
            r3.skipInternal(r10)
            return r2
        L3c7:
            r3 = r10
            boolean r10 = r3.resumePlaybackOnFocusGain
            if (r10 == 0) goto L3ce
            r3.resumePlaybackOnFocusGain = r1
        L3ce:
            r3.pauseInternal()
            return r2
        L3d2:
            r3 = r10
            r3.playInternal()
            return r2
        L3d7:
            r3 = r10
            java.lang.Object r10 = r11.obj
            com.apple.android.music.playback.controller.LocalMediaPlayerController$MsgPrepareArgs r10 = (com.apple.android.music.playback.controller.LocalMediaPlayerController.MsgPrepareArgs) r10
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r11 = r10.queueProvider
            int r0 = r10.playbackQueueInsertionType
            boolean r1 = r10.playWhenReady
            int r10 = r10.startPlaybackPosition
            r3.prepareInternal(r11, r0, r1, r10)
            return r2
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean isBuffering() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            boolean r0 = r0.isBuffering()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean isLiveStream() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            boolean r0 = r0.isLiveStream()
            return r0
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void moveQueueItemWithId(long r2, long r4, int r6) {
            r1 = this;
            android.os.Handler r1 = r1.controllerHandler
            r0 = 15
            android.os.Message r1 = r1.obtainMessage(r0)
            com.apple.android.music.playback.util.HandlerUtil.packLongIntoMessageArgs(r1, r2)
            java.lang.Long r2 = java.lang.Long.valueOf(r4)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r6)
            android.util.Pair r2 = android.util.Pair.create(r2, r3)
            r1.obj = r2
            r1.sendToTarget()
            return
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public void onAudioFocusChange(int r3) {
            r2 = this;
            android.os.Handler r2 = r2.controllerHandler
            r0 = 10
            r1 = 0
            android.os.Message r2 = r2.obtainMessage(r0, r3, r1)
            r2.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onAvailableTracksChanged(com.apple.android.music.playback.player.MediaPlayer r1, java.util.Set<com.apple.android.music.playback.model.MediaPlayerTrackInfo> r2) {
            r0 = this;
            android.os.Handler r0 = r0.eventHandler
            r1 = 30
            android.os.Message r0 = r0.obtainMessage(r1, r2)
            r0.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onBufferingStateChanged(com.apple.android.music.playback.player.MediaPlayer r4, boolean r5) {
            r3 = this;
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "onBufferingStateChanged: "
            r4.<init>(r0)
            r4.append(r5)
            r4 = 0
            if (r5 == 0) goto L10
            r0 = 150(0x96, float:2.1E-43)
            goto L11
        L10:
            r0 = r4
        L11:
            android.os.Handler r1 = r3.eventHandler
            r2 = 21
            r1.removeMessages(r2)
            android.os.Handler r1 = r3.eventHandler
            android.os.Message r4 = r1.obtainMessage(r2, r5, r4)
            android.os.Handler r3 = r3.eventHandler
            long r0 = (long) r0
            r3.sendMessageDelayed(r4, r0)
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onDeviceWithLowerSampleRate(int r2, int r3) {
            r1 = this;
            android.os.Handler r1 = r1.controllerHandler
            r0 = 47
            android.os.Message r1 = r1.obtainMessage(r0, r2, r3)
            r1.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onDownloadEventData(java.lang.Object r2) {
            r1 = this;
            android.os.Handler r1 = r1.eventHandler
            r0 = 38
            android.os.Message r1 = r1.obtainMessage(r0, r2)
            r1.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onItemEnded(com.apple.android.music.playback.player.MediaPlayer r1, com.apple.android.music.playback.model.PlayerQueueItem r2, long r3) {
            r0 = this;
            android.os.Handler r0 = r0.eventHandler
            r1 = 28
            android.os.Message r0 = r0.obtainMessage(r1, r2)
            com.apple.android.music.playback.util.HandlerUtil.packLongIntoMessageArgs(r0, r3)
            r0.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onMediaAssetCacheScanCompleted(com.apple.android.music.playback.model.MediaAssetCacheInfoList r2) {
            r1 = this;
            android.os.Handler r1 = r1.controllerHandler
            r0 = 51
            android.os.Message r1 = r1.obtainMessage(r0, r2)
            r1.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onMediaAssetCacheUpdated(com.apple.android.music.playback.model.MediaAssetCacheInfoList r2) {
            r1 = this;
            android.os.Handler r1 = r1.controllerHandler
            r0 = 50
            android.os.Message r1 = r1.obtainMessage(r0, r2)
            r1.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onMetadataUpdated(com.apple.android.music.playback.player.MediaPlayer r1, com.apple.android.music.playback.model.PlayerQueueItem r2) {
            r0 = this;
            android.os.Handler r0 = r0.eventHandler
            r1 = 27
            android.os.Message r0 = r0.obtainMessage(r1, r2)
            r0.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackAudioVariantChanged(com.apple.android.music.playback.player.MediaPlayer r1, int r2, long r3, com.google.android.exoplayer2.Format r5, com.google.android.exoplayer2.Format r6) {
            r0 = this;
            r0.audioVariant = r2
            com.apple.android.music.playback.player.MediaPlayer$VariantChangedMsgPayload r1 = new com.apple.android.music.playback.player.MediaPlayer$VariantChangedMsgPayload
            r1.<init>()
            r1.trackVariant = r2
            r1.periodId = r3
            r1.oldFormat = r5
            r1.newFormat = r6
            android.os.Handler r0 = r0.controllerHandler
            r2 = 45
            android.os.Message r0 = r0.obtainMessage(r2, r1)
            r0.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackErrorEventData(java.lang.Object r2) {
            r1 = this;
            android.os.Handler r1 = r1.eventHandler
            r0 = 49
            android.os.Message r1 = r1.obtainMessage(r0, r2)
            r1.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackEventData(java.lang.Object r2) {
            r1 = this;
            android.os.Handler r1 = r1.eventHandler
            r0 = 37
            android.os.Message r1 = r1.obtainMessage(r0, r2)
            r1.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackIndexChanged(com.apple.android.music.playback.player.MediaPlayer r3, int r4, int r5) {
            r2 = this;
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r1}
            java.lang.String r1 = "onPlaybackIndexChanged: %d → %d"
            java.lang.String.format(r1, r0)
            com.apple.android.music.playback.model.PlayerQueueItem r4 = r3.getQueueItemAtIndex(r4)
            com.apple.android.music.playback.model.PlayerQueueItem r3 = r3.getQueueItemAtIndex(r5)
            android.util.Pair r3 = android.util.Pair.create(r4, r3)
            android.os.Handler r2 = r2.eventHandler
            r4 = 22
            android.os.Message r2 = r2.obtainMessage(r4, r3)
            r2.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackMetadataChanged(com.apple.android.music.playback.player.MediaPlayer r1, java.util.List<com.apple.android.music.playback.player.metadata.MetadataItem> r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackModeChanged(com.apple.android.music.playback.player.MediaPlayer r1, com.apple.android.music.playback.queue.PlaybackModeContainer r2) {
            r0 = this;
            android.os.Handler r0 = r0.eventHandler
            r1 = 44
            android.os.Message r0 = r0.obtainMessage(r1, r2)
            r0.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackQueueChanged(com.apple.android.music.playback.player.MediaPlayer r1, java.util.List<com.apple.android.music.playback.model.PlayerQueueItem> r2) {
            r0 = this;
            android.os.Handler r0 = r0.eventHandler
            r1 = 23
            android.os.Message r0 = r0.obtainMessage(r1, r2)
            r0.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackQueueItemsAdded(com.apple.android.music.playback.player.MediaPlayer r1, com.apple.android.music.playback.queue.PlaybackQueueItemsAdded r2) {
            r0 = this;
            android.os.Handler r0 = r0.eventHandler
            r1 = 24
            android.os.Message r0 = r0.obtainMessage(r1, r2)
            r0.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackRepeatModeChanged(com.apple.android.music.playback.player.MediaPlayer r2, int r3) {
            r1 = this;
            android.os.Handler r1 = r1.eventHandler
            r2 = 25
            r0 = 0
            android.os.Message r1 = r1.obtainMessage(r2, r3, r0)
            r1.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackSessionEventData(java.lang.Object r2) {
            r1 = this;
            android.os.Handler r1 = r1.eventHandler
            r0 = 48
            android.os.Message r1 = r1.obtainMessage(r0, r2)
            r1.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackShuffleModeChanged(com.apple.android.music.playback.player.MediaPlayer r2, int r3) {
            r1 = this;
            android.os.Handler r1 = r1.eventHandler
            r2 = 26
            r0 = 0
            android.os.Message r1 = r1.obtainMessage(r2, r3, r0)
            r1.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackStateChanged(com.apple.android.music.playback.player.MediaPlayer r4, int r5, int r6) {
            r3 = this;
            java.lang.String r4 = formatPlaybackState(r5)
            java.lang.String r0 = formatPlaybackState(r6)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "onPlaybackStateChanged: "
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r4 = " → "
            r1.append(r4)
            r1.append(r0)
            if (r6 != 0) goto L1f
            r3.onPlaybackStopped()
        L1f:
            android.os.Handler r3 = r3.eventHandler
            r4 = 19
            android.os.Message r3 = r3.obtainMessage(r4, r5, r6)
            r3.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackStateUpdated(com.apple.android.music.playback.player.MediaPlayer r1) {
            r0 = this;
            android.os.Handler r0 = r0.eventHandler
            r1 = 20
            android.os.Message r0 = r0.obtainMessage(r1)
            r0.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlayerError(com.apple.android.music.playback.player.MediaPlayer r2, com.apple.android.music.playback.model.MediaPlayerException r3) {
            r1 = this;
            int r2 = r3.getType()
            r0 = 2
            if (r2 != r0) goto Le
            boolean r2 = r1.retryInternal()
            if (r2 == 0) goto Le
            return
        Le:
            android.os.Handler r1 = r1.eventHandler
            r2 = 31
            android.os.Message r1 = r1.obtainMessage(r2, r3)
            r1.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onReadyToAddContinuousProvider(com.apple.android.music.playback.player.MediaPlayer r1, com.apple.android.music.playback.queue.PlaybackQueueItemProvider.CancellationContext r2) {
            r0 = this;
            android.os.Handler r0 = r0.eventHandler
            r1 = 33
            android.os.Message r0 = r0.obtainMessage(r1, r2)
            r0.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onSeekBegin(com.apple.android.music.playback.player.MediaPlayer r1, long r2, long r4) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onSeekEnd(com.apple.android.music.playback.player.MediaPlayer r1, long r2, long r4) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onVideoSizeChanged(com.apple.android.music.playback.player.MediaPlayer r1, int r2, int r3, float r4) {
            r0 = this;
            android.os.Handler r0 = r0.eventHandler
            java.lang.Float r1 = java.lang.Float.valueOf(r4)
            r4 = 29
            android.os.Message r0 = r0.obtainMessage(r4, r2, r3, r1)
            r0.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void pause() {
            r1 = this;
            android.os.Handler r1 = r1.controllerHandler
            r0 = 3
            r1.sendEmptyMessage(r0)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void play() {
            r1 = this;
            android.os.Handler r1 = r1.controllerHandler
            r0 = 2
            r1.sendEmptyMessage(r0)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void prepare(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r2) {
            r1 = this;
            r0 = 0
            r1.prepare(r2, r0)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void prepare(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r2, int r3, boolean r4) {
            r1 = this;
            r0 = -1
            r1.prepare(r2, r3, r4, r0)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void prepare(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r3, int r4, boolean r5, int r6) {
            r2 = this;
            if (r3 != 0) goto L3
            return
        L3:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
            java.lang.Object[] r0 = new java.lang.Object[]{r3, r0}
            java.lang.String r1 = "prepare: provider = %s, playWhenReady = %b"
            java.lang.String.format(r1, r0)
            com.apple.android.music.playback.controller.LocalMediaPlayerController$MsgPrepareArgs r0 = new com.apple.android.music.playback.controller.LocalMediaPlayerController$MsgPrepareArgs
            r1 = 0
            r0.<init>(r2, r1)
            r0.playWhenReady = r5
            r0.playbackQueueInsertionType = r4
            r0.queueProvider = r3
            r0.startPlaybackPosition = r6
            android.os.Handler r2 = r2.controllerHandler
            r3 = 1
            android.os.Message r2 = r2.obtainMessage(r3, r0)
            r2.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void prepare(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r2, boolean r3) {
            r1 = this;
            r0 = 1
            r1.prepare(r2, r0, r3)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void release() {
            r1 = this;
            android.os.Handler r1 = r1.controllerHandler
            r0 = 9
            r1.sendEmptyMessage(r0)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void removeListener(com.apple.android.music.playback.controller.MediaPlayerController.Listener r1) {
            r0 = this;
            if (r1 != 0) goto L3
            return
        L3:
            java.util.Set<com.apple.android.music.playback.controller.MediaPlayerController$Listener> r0 = r0.listeners
            r0.remove(r1)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void removeProvider(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r2) {
            r1 = this;
            android.os.Handler r1 = r1.controllerHandler
            r0 = 39
            android.os.Message r1 = r1.obtainMessage(r0, r2)
            r1.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void removeQueueItemWithId(long r2) {
            r1 = this;
            android.os.Handler r1 = r1.controllerHandler
            r0 = 14
            android.os.Message r1 = r1.obtainMessage(r0)
            android.os.Message r1 = com.apple.android.music.playback.util.HandlerUtil.packLongIntoMessageArgs(r1, r2)
            r1.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void restoreState(boolean r4, boolean r5) {
            r3 = this;
            android.os.Handler r0 = r3.controllerHandler
            r1 = 0
            r2 = 18
            android.os.Message r4 = r0.obtainMessage(r2, r4, r1)
            r4.sendToTarget()
            if (r5 == 0) goto L18
            android.os.ConditionVariable r4 = r3.loadCondition
            r4.close()
            android.os.ConditionVariable r3 = r3.loadCondition
            r3.block()
        L18:
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void seekToPosition(long r3) {
            r2 = this;
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "seekToPosition: %d"
            java.lang.String.format(r1, r0)
            android.os.Handler r2 = r2.controllerHandler
            r0 = 12
            android.os.Message r2 = r2.obtainMessage(r0)
            android.os.Message r2 = com.apple.android.music.playback.util.HandlerUtil.packLongIntoMessageArgs(r2, r3)
            r2.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setContinuousPlaybackState(boolean r3) {
            r2 = this;
            android.os.Handler r2 = r2.controllerHandler
            r0 = 0
            r1 = 40
            android.os.Message r2 = r2.obtainMessage(r1, r3, r0)
            r2.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setCrossFadeDuration(int r3) {
            r2 = this;
            android.os.Handler r2 = r2.controllerHandler
            r0 = 43
            r1 = 0
            android.os.Message r2 = r2.obtainMessage(r0, r3, r1)
            r2.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setCrossFadeState(int r3) {
            r2 = this;
            android.os.Handler r2 = r2.controllerHandler
            r0 = 41
            r1 = 0
            android.os.Message r2 = r2.obtainMessage(r0, r3, r1)
            r2.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setItemPositionProvider(com.apple.android.music.playback.player.PlayerMediaItemPositionProvider r2) {
            r1 = this;
            android.os.Handler r1 = r1.controllerHandler
            r0 = 36
            android.os.Message r1 = r1.obtainMessage(r0, r2)
            r1.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setMediaAssetCacheUpdateWhenReady() {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            r0.setMediaAssetCacheUpdateWhenReady()
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setPauseReason(int r1) {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            r0.setPauseReason(r1)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setQueueUpcomingItemsMaxCount(int r1) {
            r0 = this;
            com.apple.android.music.playback.player.MediaPlayer r0 = r0.player
            r0.setQueueUpcomingItemsMaxCount(r1)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setRadioLikeState(int r3) {
            r2 = this;
            android.os.Handler r2 = r2.controllerHandler
            r0 = 17
            r1 = 0
            android.os.Message r2 = r2.obtainMessage(r0, r3, r1)
            r2.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setRepeatMode(int r3) {
            r2 = this;
            android.os.Handler r2 = r2.controllerHandler
            r0 = 6
            r1 = 0
            android.os.Message r2 = r2.obtainMessage(r0, r3, r1)
            r2.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setShuffleMode(int r3) {
            r2 = this;
            android.os.Handler r2 = r2.controllerHandler
            r0 = 7
            r1 = 0
            android.os.Message r2 = r2.obtainMessage(r0, r3, r1)
            r2.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setTimedTextOutputHandler(com.apple.android.music.playback.player.TimedTextOutput r1, android.os.Handler r2) {
            r0 = this;
            android.util.Pair r1 = android.util.Pair.create(r1, r2)
            android.os.Handler r0 = r0.controllerHandler
            r2 = 34
            android.os.Message r0 = r0.obtainMessage(r2, r1)
            r0.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setTimedTextTrackSelection(com.apple.android.music.playback.model.MediaPlayerTrackInfo r2) {
            r1 = this;
            android.os.Handler r1 = r1.controllerHandler
            r0 = 35
            android.os.Message r1 = r1.obtainMessage(r0, r2)
            r1.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setVideoOutputSurface(android.view.Surface r2) {
            r1 = this;
            android.os.Handler r1 = r1.controllerHandler
            r0 = 16
            android.os.Message r1 = r1.obtainMessage(r0, r2)
            r1.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setVocalAttenuationLevel(float r3) {
            r2 = this;
            android.os.Handler r2 = r2.controllerHandler
            r0 = 1120403456(0x42c80000, float:100.0)
            float r3 = r3 * r0
            int r3 = (int) r3
            r0 = 0
            r1 = 53
            android.os.Message r2 = r2.obtainMessage(r1, r3, r0)
            r2.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setVocalAttenuationMode(int r3) {
            r2 = this;
            android.os.Handler r2 = r2.controllerHandler
            r0 = 52
            r1 = 0
            android.os.Message r2 = r2.obtainMessage(r0, r3, r1)
            r2.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setVolume(java.lang.Float r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void skipToNextItem() {
            r3 = this;
            android.os.Handler r3 = r3.controllerHandler
            r0 = 1
            r1 = 0
            r2 = 4
            android.os.Message r3 = r3.obtainMessage(r2, r0, r1)
            r3.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void skipToPreviousItem() {
            r3 = this;
            android.os.Handler r3 = r3.controllerHandler
            r0 = -1
            r1 = 0
            r2 = 4
            android.os.Message r3 = r3.obtainMessage(r2, r0, r1)
            r3.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void skipToQueueItemWithId(long r2) {
            r1 = this;
            android.os.Handler r1 = r1.controllerHandler
            r0 = 5
            android.os.Message r1 = r1.obtainMessage(r0)
            android.os.Message r1 = com.apple.android.music.playback.util.HandlerUtil.packLongIntoMessageArgs(r1, r2)
            r1.sendToTarget()
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void stop() {
            r1 = this;
            android.os.Handler r1 = r1.controllerHandler
            r0 = 8
            r1.sendEmptyMessage(r0)
            return
    }
}
