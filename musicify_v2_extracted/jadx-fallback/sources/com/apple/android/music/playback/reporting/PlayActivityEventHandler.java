package com.apple.android.music.playback.reporting;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlayActivityEventHandler implements com.apple.android.music.playback.player.MediaPlayer.Listener, com.apple.android.music.playback.player.MediaPlayer.SkipInProgressListener {
    private static final java.lang.String TAG = "PlayActivityEventHandler";
    private long endPosition;
    private boolean isBuffering;
    private boolean isLiveOfEndedItem;
    private boolean isSeeking;
    private long lastPlaybackState;
    private boolean naturalTransition;
    private boolean onItemEnded;
    private long pauseTime;
    private long pauseToMetadataTs;
    private boolean pendingStartEvent;
    java.lang.ref.WeakReference<com.apple.android.music.playback.queue.PlaybackQueueManager> playbackQueueManager;
    private long playbackStartTimestamp;
    private byte[] previousTimeMetadataRawValue;
    private com.apple.android.music.playback.reporting.PlayActivityEventsReporter reporter;
    private int skipDelta;
    private boolean skipPressed;
    private boolean startEventIndexChanged;
    private long timeMetadataTs;
    private int vocalAttenuationDurationMs;
    private long vocalAttenuationStartTimestamp;

    public PlayActivityEventHandler(com.apple.android.music.playback.queue.PlaybackQueueManager r5) {
            r4 = this;
            r4.<init>()
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r5)
            r4.playbackQueueManager = r0
            com.apple.android.music.playback.reporting.PlayActivityEventsReporter r0 = com.apple.android.music.playback.reporting.PlayActivityEventsReporter.getInstance()
            r4.reporter = r0
            java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference
            r1.<init>(r5)
            r0.setPlaybackQueueManager(r1)
            r5 = 0
            r4.onItemEnded = r5
            r0 = 0
            r4.endPosition = r0
            r4.naturalTransition = r5
            r4.startEventIndexChanged = r5
            r2 = 0
            r4.previousTimeMetadataRawValue = r2
            r2 = -1
            r4.timeMetadataTs = r2
            r4.playbackStartTimestamp = r2
            r4.pauseToMetadataTs = r2
            r4.lastPlaybackState = r0
            r4.isBuffering = r5
            r4.pendingStartEvent = r5
            r4.skipPressed = r5
            r4.pauseTime = r2
            r4.vocalAttenuationStartTimestamp = r2
            r4.vocalAttenuationDurationMs = r5
            return
    }

    private void accumulateVocalAttenuation(com.apple.android.music.playback.player.MediaPlayer r7, long r8) {
            r6 = this;
            r7.getVocalAttenuationState()
            int r0 = r6.vocalAttenuationDurationMs
            long r1 = r6.vocalAttenuationStartTimestamp
            r3 = -1
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L17
            long r8 = r8 - r1
            int r8 = (int) r8
            int r0 = r0 + r8
            r6.vocalAttenuationDurationMs = r0
            com.apple.android.music.playback.reporting.PlayActivityEventsReporter r8 = r6.reporter
            r8.updateVocalAttenuationDuration(r7, r0)
        L17:
            r6.vocalAttenuationStartTimestamp = r3
            return
    }

    private void reportPause(com.apple.android.music.playback.player.MediaPlayer r15, long r16) {
            r14 = this;
            r2 = -1
            int r0 = (r16 > r2 ? 1 : (r16 == r2 ? 0 : -1))
            r4 = 0
            if (r0 != 0) goto L23
            boolean r0 = r14.onItemEnded
            long r6 = r14.endPosition
            if (r0 == 0) goto Lf
            goto L25
        Lf:
            long r6 = r14.playbackStartTimestamp
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r0 != 0) goto L1b
            long r6 = android.os.SystemClock.elapsedRealtime()
            r14.playbackStartTimestamp = r6
        L1b:
            long r6 = android.os.SystemClock.elapsedRealtime()
            long r8 = r14.playbackStartTimestamp
            long r6 = r6 - r8
            goto L25
        L23:
            r6 = r16
        L25:
            int r0 = r15.getPauseReason()
            r8 = 1
            if (r0 != r8) goto L32
            r0 = 0
            r15.setPauseReason(r0)
            r0 = 4
            goto L33
        L32:
            r0 = 3
        L33:
            boolean r8 = r15.isLiveStream()
            if (r8 != 0) goto L58
            java.lang.ref.WeakReference<com.apple.android.music.playback.queue.PlaybackQueueManager> r9 = r14.playbackQueueManager
            java.lang.Object r9 = r9.get()
            com.apple.android.music.playback.queue.PlaybackQueueManager r9 = (com.apple.android.music.playback.queue.PlaybackQueueManager) r9
            if (r9 == 0) goto L58
            int r10 = r9.getCurrentIndex()
            r11 = -1
            if (r10 == r11) goto L58
            com.apple.android.music.playback.model.PlayerQueueItem r9 = r9.getItemAtIndex(r10)
            if (r9 == 0) goto L58
            com.apple.android.music.playback.model.PlayerMediaItem r8 = r9.getItem()
            boolean r8 = r8.isLiveRadio()
        L58:
            byte[] r9 = r14.previousTimeMetadataRawValue
            if (r9 == 0) goto L78
            long r9 = android.os.SystemClock.elapsedRealtime()
            long r11 = r14.timeMetadataTs
            int r13 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r13 == 0) goto L70
            long r11 = r9 - r11
            r14.pauseToMetadataTs = r11
            int r4 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r4 > 0) goto L70
            r14.pauseToMetadataTs = r2
        L70:
            r14.timeMetadataTs = r9
            r15.getCurrentPosition()
            byte[] r2 = r14.previousTimeMetadataRawValue
            int r2 = r2.length
        L78:
            r14.accumulateVocalAttenuation(r15, r6)
            r2 = r0
            com.apple.android.music.playback.reporting.PlayActivityEventsReporter r0 = r14.reporter
            byte[] r14 = r14.previousTimeMetadataRawValue
            r3 = r6
            int r7 = r15.getPlaybackQueueIndex()
            r6 = r14
            r1 = r15
            r5 = r8
            r0.addEndPlayEventSameQueue(r1, r2, r3, r5, r6, r7)
            return
    }

    private void resetSkipPressed() {
            r1 = this;
            r0 = 0
            r1.skipPressed = r0
            return
    }

    private void setVocalAttenuationStartTime(com.apple.android.music.playback.player.MediaPlayer r3, long r4, boolean r6) {
            r2 = this;
            int r0 = r3.getVocalAttenuationState()
            if (r6 == 0) goto Le
            r6 = 0
            r2.vocalAttenuationDurationMs = r6
            com.apple.android.music.playback.reporting.PlayActivityEventsReporter r1 = r2.reporter
            r1.updateVocalAttenuationDuration(r3, r6)
        Le:
            if (r0 != 0) goto L19
            int r3 = r3.getPlaybackState()
            r6 = 1
            if (r3 != r6) goto L19
            r2.vocalAttenuationStartTimestamp = r4
        L19:
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onAvailableTracksChanged(com.apple.android.music.playback.player.MediaPlayer r1, java.util.Set<com.apple.android.music.playback.model.MediaPlayerTrackInfo> r2) {
            r0 = this;
            r1.getPlaybackState()
            r2.size()
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onBufferingStateChanged(com.apple.android.music.playback.player.MediaPlayer r11, boolean r12) {
            r10 = this;
            r11.getPlaybackState()
            boolean r0 = r10.pendingStartEvent
            if (r0 == 0) goto L3c
            if (r12 != 0) goto L3c
            int r0 = r11.getPlaybackState()
            r1 = 1
            if (r0 != r1) goto L33
            long r4 = r11.getCurrentPosition()
            long r2 = r10.pauseTime
            r6 = -1
            int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r0 == 0) goto L1d
            goto L1e
        L1d:
            r2 = r4
        L1e:
            r10.setVocalAttenuationStartTime(r11, r2, r1)
            com.apple.android.music.playback.reporting.PlayActivityEventsReporter r0 = r10.reporter
            r0.updateVocalAttenuationState(r11)
            com.apple.android.music.playback.reporting.PlayActivityEventsReporter r2 = r10.reporter
            long r6 = r10.pauseTime
            r8 = 0
            com.apple.android.music.playback.model.PlayerQueueItem r9 = r11.getCurrentItem()
            r3 = r11
            r2.addStartPlayEvent(r3, r4, r6, r8, r9)
        L33:
            r11 = 0
            r10.pendingStartEvent = r11
            r10.startEventIndexChanged = r11
            r0 = 1
            r10.lastPlaybackState = r0
        L3c:
            r10.isBuffering = r12
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onItemEnded(com.apple.android.music.playback.player.MediaPlayer r10, com.apple.android.music.playback.model.PlayerQueueItem r11, long r12) {
            r9 = this;
            com.apple.android.music.playback.model.PlayerMediaItem r10 = r11.getItem()
            long r0 = r10.getDuration()
            boolean r2 = r10.isLiveRadio()
            boolean r3 = r10 instanceof com.apple.android.music.playback.model.PlayerRadioMediaItem
            if (r3 == 0) goto L1c
            com.apple.android.music.playback.model.PlayerRadioMediaItem r10 = (com.apple.android.music.playback.model.PlayerRadioMediaItem) r10
            com.apple.android.music.playback.model.PlayerMediaItem r10 = r10.getStoreItem()
            if (r10 == 0) goto L1c
            long r0 = r10.getDuration()
        L1c:
            long r3 = r12 - r0
            com.apple.android.music.playback.model.PlayerMediaItem r10 = r11.getItem()
            r10.getTitle()
            r10 = 0
            int r5 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            r6 = 1
            if (r5 <= 0) goto L3c
            long r3 = java.lang.Math.abs(r3)
            r7 = 999(0x3e7, double:4.936E-321)
            int r3 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r3 >= 0) goto L3c
            r3 = 0
            r9.onItemEnded = r3
            r9.naturalTransition = r6
            goto L3e
        L3c:
            r9.onItemEnded = r6
        L3e:
            r3 = -1
            int r3 = (r12 > r3 ? 1 : (r12 == r3 ? 0 : -1))
            if (r3 != 0) goto L58
            long r12 = r9.playbackStartTimestamp
            int r10 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
            if (r10 != 0) goto L50
            long r10 = android.os.SystemClock.elapsedRealtime()
            r9.playbackStartTimestamp = r10
        L50:
            long r10 = android.os.SystemClock.elapsedRealtime()
            long r12 = r9.playbackStartTimestamp
            long r12 = r10 - r12
        L58:
            boolean r10 = r9.naturalTransition
            if (r10 == 0) goto L5d
            goto L5e
        L5d:
            r0 = r12
        L5e:
            r9.endPosition = r0
            r9.isLiveOfEndedItem = r2
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onMetadataUpdated(com.apple.android.music.playback.player.MediaPlayer r1, com.apple.android.music.playback.model.PlayerQueueItem r2) {
            r0 = this;
            r1.getPlaybackState()
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackAudioVariantChanged(com.apple.android.music.playback.player.MediaPlayer r1, int r2, long r3, com.google.android.exoplayer2.Format r5, com.google.android.exoplayer2.Format r6) {
            r0 = this;
            com.apple.android.music.playback.reporting.PlayActivityEventsReporter r0 = r0.reporter
            r0.onPlaybackAudioVariantChanged(r1, r2, r3, r5, r6)
            java.util.Objects.toString(r5)
            java.util.Objects.toString(r6)
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackIndexChanged(com.apple.android.music.playback.player.MediaPlayer r15, int r16, int r17) {
            r14 = this;
            r8 = r17
            r9 = 0
            r14.pendingStartEvent = r9
            java.lang.ref.WeakReference<com.apple.android.music.playback.queue.PlaybackQueueManager> r0 = r14.playbackQueueManager
            java.lang.Object r0 = r0.get()
            r10 = r0
            com.apple.android.music.playback.queue.PlaybackQueueManager r10 = (com.apple.android.music.playback.queue.PlaybackQueueManager) r10
            if (r10 != 0) goto L12
            goto L119
        L12:
            long r2 = r14.lastPlaybackState
            boolean r0 = r14.naturalTransition
            r4 = -1
            r14.pauseToMetadataTs = r4
            r14.pauseTime = r4
            r4 = 2
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r11 = 0
            r5 = -1
            r13 = 1
            if (r4 == 0) goto L2e
            int r2 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r2 != 0) goto L2b
            goto L2e
        L2b:
            r7 = r16
            goto L3c
        L2e:
            boolean r2 = r14.isSeeking
            if (r2 != 0) goto L2b
            if (r0 != 0) goto L2b
            r7 = r16
            if (r7 == r5) goto L39
            r9 = r13
        L39:
            r14.pendingStartEvent = r9
            return
        L3c:
            byte[] r0 = r14.previousTimeMetadataRawValue
            if (r0 == 0) goto L46
            long r2 = android.os.SystemClock.elapsedRealtime()
            r14.timeMetadataTs = r2
        L46:
            long r2 = r14.endPosition
            r14.accumulateVocalAttenuation(r15, r2)
            int r0 = r10.getLastInsertionType()
            r2 = 7
            if (r0 != r2) goto L54
            r0 = r13
            goto L55
        L54:
            r0 = r9
        L55:
            boolean r2 = r14.onItemEnded
            r3 = 2
            r4 = 14
            if (r2 == 0) goto Lb1
            if (r8 != r5) goto L6d
            com.apple.android.music.playback.reporting.PlayActivityEventsReporter r0 = r14.reporter
            long r3 = r14.endPosition
            boolean r5 = r14.isLiveOfEndedItem
            byte[] r6 = r14.previousTimeMetadataRawValue
            r7 = -1
            r2 = 5
            r1 = r15
            r0.addEndPlayEventManualPlayback(r1, r2, r3, r5, r6, r7)
            goto La6
        L6d:
            boolean r1 = r14.skipPressed
            if (r1 == 0) goto L85
            int r0 = r14.skipDelta
            if (r0 != r5) goto L77
            r2 = r4
            goto L78
        L77:
            r2 = r3
        L78:
            com.apple.android.music.playback.reporting.PlayActivityEventsReporter r0 = r14.reporter
            long r3 = r14.endPosition
            boolean r5 = r14.isLiveOfEndedItem
            byte[] r6 = r14.previousTimeMetadataRawValue
            r1 = r15
            r0.addEndPlayEventSameQueue(r1, r2, r3, r5, r6, r7)
            goto La6
        L85:
            if (r0 == 0) goto L97
            com.apple.android.music.playback.reporting.PlayActivityEventsReporter r0 = r14.reporter
            long r3 = r14.endPosition
            boolean r5 = r14.isLiveOfEndedItem
            byte[] r6 = r14.previousTimeMetadataRawValue
            r2 = 7
            r1 = r15
            r7 = r16
            r0.addEndPlayEventManualPlayback(r1, r2, r3, r5, r6, r7)
            goto La6
        L97:
            com.apple.android.music.playback.reporting.PlayActivityEventsReporter r0 = r14.reporter
            long r3 = r14.endPosition
            boolean r5 = r14.isLiveOfEndedItem
            byte[] r6 = r14.previousTimeMetadataRawValue
            r2 = 5
            r1 = r15
            r7 = r16
            r0.addEndPlayEventManualPlayback(r1, r2, r3, r5, r6, r7)
        La6:
            r14.onItemEnded = r9
            long r0 = android.os.SystemClock.elapsedRealtime()
            r14.playbackStartTimestamp = r0
            r14.endPosition = r11
            goto Led
        Lb1:
            boolean r0 = r14.naturalTransition
            if (r0 == 0) goto Lc5
            com.apple.android.music.playback.reporting.PlayActivityEventsReporter r0 = r14.reporter
            long r3 = r14.endPosition
            boolean r5 = r14.isLiveOfEndedItem
            byte[] r6 = r14.previousTimeMetadataRawValue
            r2 = 7
            r1 = r15
            r7 = r16
            r0.addEndPlayEventSameQueue(r1, r2, r3, r5, r6, r7)
            goto Led
        Lc5:
            boolean r0 = r14.skipPressed
            if (r0 == 0) goto Ldf
            int r0 = r14.skipDelta
            if (r0 != r5) goto Lcf
            r2 = r4
            goto Ld0
        Lcf:
            r2 = r3
        Ld0:
            com.apple.android.music.playback.reporting.PlayActivityEventsReporter r0 = r14.reporter
            long r3 = r14.endPosition
            boolean r5 = r14.isLiveOfEndedItem
            byte[] r6 = r14.previousTimeMetadataRawValue
            r1 = r15
            r7 = r16
            r0.addEndPlayEventSameQueue(r1, r2, r3, r5, r6, r7)
            goto Led
        Ldf:
            com.apple.android.music.playback.reporting.PlayActivityEventsReporter r0 = r14.reporter
            long r3 = r14.endPosition
            boolean r5 = r14.isLiveOfEndedItem
            byte[] r6 = r14.previousTimeMetadataRawValue
            r7 = -1
            r2 = 5
            r1 = r15
            r0.addEndPlayEventManualPlayback(r1, r2, r3, r5, r6, r7)
        Led:
            r14.resetSkipPressed()
            r14.startEventIndexChanged = r9
            r14.naturalTransition = r9
            r14.setVocalAttenuationStartTime(r15, r11, r13)
            int r0 = r15.getPlaybackState()
            if (r0 != r13) goto L119
            boolean r0 = r14.isBuffering
            r14.startEventIndexChanged = r13
            if (r0 != 0) goto L117
            r14.pendingStartEvent = r9
            com.apple.android.music.playback.model.PlayerQueueItem r7 = r10.getItemAtIndex(r8)
            com.apple.android.music.playback.reporting.PlayActivityEventsReporter r0 = r14.reporter
            long r2 = r15.getCurrentPosition()
            long r4 = r14.pauseTime
            r6 = 1
            r1 = r15
            r0.addStartPlayEvent(r1, r2, r4, r6, r7)
            return
        L117:
            r14.pendingStartEvent = r13
        L119:
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackMetadataChanged(com.apple.android.music.playback.player.MediaPlayer r14, java.util.List<com.apple.android.music.playback.player.metadata.MetadataItem> r15) {
            r13 = this;
            r15.size()
            java.util.Iterator r15 = r15.iterator()
        L7:
            boolean r0 = r15.hasNext()
            if (r0 == 0) goto L87
            java.lang.Object r0 = r15.next()
            com.apple.android.music.playback.player.metadata.MetadataItem r0 = (com.apple.android.music.playback.player.metadata.MetadataItem) r0
            java.lang.String r1 = r0.getId()
            java.lang.String r2 = "PRIV"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L84
            java.lang.String r1 = "com.apple.radio.ping.jingle"
            java.lang.String r2 = r0.getInfo()
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L84
            byte[] r0 = r0.rawValue()
            byte[] r1 = r13.previousTimeMetadataRawValue
            boolean r1 = java.util.Arrays.equals(r1, r0)
            if (r1 != 0) goto L84
            long r1 = android.os.SystemClock.elapsedRealtime()
            byte[] r3 = r13.previousTimeMetadataRawValue
            if (r3 == 0) goto L7e
            long r3 = r13.pauseToMetadataTs
            r5 = -1
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L51
            long r3 = r13.playbackStartTimestamp
            long r7 = r13.timeMetadataTs
            int r3 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r3 > 0) goto L51
            r13.pauseToMetadataTs = r5
        L51:
            long r3 = r13.pauseToMetadataTs
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 == 0) goto L5d
            long r3 = r3 + r1
            long r7 = r13.playbackStartTimestamp
            long r3 = r3 - r7
        L5b:
            r9 = r3
            goto L62
        L5d:
            long r3 = r13.timeMetadataTs
            long r3 = r1 - r3
            goto L5b
        L62:
            com.apple.android.music.playback.reporting.PlayActivityEventsReporter r7 = r13.reporter
            boolean r11 = r14.isLiveStream()
            byte[] r12 = r13.previousTimeMetadataRawValue
            r8 = r14
            r7.addTimedMetadataEvent(r8, r9, r11, r12)
            r8.isLiveStream()
            r8.getCurrentPosition()
            byte[] r14 = r13.previousTimeMetadataRawValue
            if (r14 == 0) goto L79
            int r14 = r14.length
        L79:
            r13.playbackStartTimestamp = r1
            r13.pauseToMetadataTs = r5
            goto L7f
        L7e:
            r8 = r14
        L7f:
            r13.timeMetadataTs = r1
            r13.previousTimeMetadataRawValue = r0
            goto L85
        L84:
            r8 = r14
        L85:
            r14 = r8
            goto L7
        L87:
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackModeChanged(com.apple.android.music.playback.player.MediaPlayer r1, com.apple.android.music.playback.queue.PlaybackModeContainer r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackQueueChanged(com.apple.android.music.playback.player.MediaPlayer r3, java.util.List<com.apple.android.music.playback.model.PlayerQueueItem> r4) {
            r2 = this;
            r3.getPlaybackState()
            r4.size()
            r3 = -1
            r2.timeMetadataTs = r3
            r3 = 0
            r2.previousTimeMetadataRawValue = r3
            long r3 = r2.lastPlaybackState
            r0 = 2
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 != 0) goto L1d
            r3 = 1
            r2.startEventIndexChanged = r3
            com.apple.android.music.playback.reporting.PlayActivityEventsReporter r2 = r2.reporter
            r2.resetStartEvent()
        L1d:
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackQueueItemsAdded(com.apple.android.music.playback.player.MediaPlayer r1, com.apple.android.music.playback.queue.PlaybackQueueItemsAdded r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackRepeatModeChanged(com.apple.android.music.playback.player.MediaPlayer r1, int r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackShuffleModeChanged(com.apple.android.music.playback.player.MediaPlayer r1, int r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackStateChanged(com.apple.android.music.playback.player.MediaPlayer r12, int r13, int r14) {
            r11 = this;
            long r2 = r12.getCurrentPosition()
            boolean r13 = r11.startEventIndexChanged
            long r0 = r11.lastPlaybackState
            r4 = 2
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            r8 = -1
            if (r4 == 0) goto L12
            r11.pauseTime = r8
        L12:
            r4 = 0
            if (r14 == 0) goto L60
            r10 = 1
            if (r14 == r10) goto L2e
            r13 = 2
            if (r14 == r13) goto L1c
            goto L5f
        L1c:
            r5 = 1
            int r13 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r13 == 0) goto L23
            return
        L23:
            long r13 = (long) r14
            r11.lastPlaybackState = r13
            r11.pauseTime = r2
            r11.reportPause(r12, r2)
            r11.startEventIndexChanged = r4
            return
        L2e:
            long r0 = (long) r14
            r11.lastPlaybackState = r0
            if (r13 != 0) goto L41
            com.apple.android.music.playback.reporting.PlayActivityEventsReporter r0 = r11.reporter
            long r4 = r11.pauseTime
            r6 = 0
            com.apple.android.music.playback.model.PlayerQueueItem r7 = r12.getCurrentItem()
            r1 = r12
            r0.addStartPlayEvent(r1, r2, r4, r6, r7)
            goto L42
        L41:
            r1 = r12
        L42:
            long r12 = android.os.SystemClock.elapsedRealtime()
            r11.playbackStartTimestamp = r12
            long r12 = r11.pauseTime
            int r14 = (r12 > r8 ? 1 : (r12 == r8 ? 0 : -1))
            if (r14 == 0) goto L4f
            r2 = r12
        L4f:
            r11.setVocalAttenuationStartTime(r1, r2, r10)
            boolean r12 = r1.isLiveStream()
            if (r12 == 0) goto L5f
            r12 = 0
            r11.previousTimeMetadataRawValue = r12
            r11.timeMetadataTs = r8
            r11.pauseToMetadataTs = r8
        L5f:
            return
        L60:
            long r12 = (long) r14
            r11.lastPlaybackState = r12
            r11.startEventIndexChanged = r4
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlaybackStateUpdated(com.apple.android.music.playback.player.MediaPlayer r3) {
            r2 = this;
            int r3 = r3.getPlaybackState()
            long r0 = (long) r3
            r2.lastPlaybackState = r0
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onPlayerError(com.apple.android.music.playback.player.MediaPlayer r11, com.apple.android.music.playback.model.MediaPlayerException r12) {
            r10 = this;
            java.util.Objects.toString(r12)
            int r0 = r12.getType()
            r1 = 3
            if (r0 != r1) goto L20
            java.lang.Throwable r12 = r12.getCause()
            boolean r0 = r12 instanceof com.apple.android.music.playback.model.PlaybackQueueReplaceException
            if (r0 == 0) goto L13
            goto L1f
        L13:
            boolean r0 = r12 instanceof com.apple.android.music.playback.model.ErrorConditionException
            if (r0 == 0) goto L2c
            com.apple.android.music.playback.model.ErrorConditionException r12 = (com.apple.android.music.playback.model.ErrorConditionException) r12
            boolean r12 = r12.ignorableForPlayback()
            if (r12 == 0) goto L2c
        L1f:
            return
        L20:
            java.lang.Throwable r12 = r12.getCause()
            boolean r12 = r12 instanceof com.apple.android.music.playback.model.MediaAssetNotFoundException
            if (r12 == 0) goto L2c
            r11 = 0
            r10.pendingStartEvent = r11
            return
        L2c:
            byte[] r12 = r10.previousTimeMetadataRawValue
            if (r12 == 0) goto L36
            long r0 = android.os.SystemClock.elapsedRealtime()
            r10.timeMetadataTs = r0
        L36:
            long r0 = r11.getCurrentPosition()
            r10.accumulateVocalAttenuation(r11, r0)
            com.apple.android.music.playback.reporting.PlayActivityEventsReporter r2 = r10.reporter
            long r5 = r11.getCurrentPosition()
            boolean r7 = r11.isLiveStream()
            byte[] r8 = r10.previousTimeMetadataRawValue
            int r9 = r11.getPlaybackQueueIndex()
            r4 = 10
            r3 = r11
            r2.addEndPlayEventSameQueue(r3, r4, r5, r7, r8, r9)
            r10.resetSkipPressed()
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onSeekBegin(com.apple.android.music.playback.player.MediaPlayer r9, long r10, long r12) {
            r8 = this;
            r8.accumulateVocalAttenuation(r9, r10)
            com.apple.android.music.playback.reporting.PlayActivityEventsReporter r0 = r8.reporter
            int r7 = r9.getPlaybackQueueIndex()
            r2 = 12
            r5 = 0
            r6 = 0
            r1 = r9
            r3 = r10
            r0.addEndPlayEventSameQueue(r1, r2, r3, r5, r6, r7)
            r9 = 1
            r8.isSeeking = r9
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onSeekEnd(com.apple.android.music.playback.player.MediaPlayer r12, long r13, long r15) {
            r11 = this;
            r0 = 1
            r6 = r15
            r11.setVocalAttenuationStartTime(r12, r6, r0)
            com.apple.android.music.playback.reporting.PlayActivityEventsReporter r1 = r11.reporter
            int r10 = r12.getPlaybackQueueIndex()
            r3 = 13
            r8 = 0
            r9 = 0
            r2 = r12
            r4 = r13
            r1.addEndPlayEventSameQueue(r2, r3, r4, r6, r8, r9, r10)
            r12 = 0
            r11.isSeeking = r12
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.SkipInProgressListener
    public void onSkipInProgress(int r2) {
            r1 = this;
            r0 = 1
            r1.skipPressed = r0
            r1.skipDelta = r2
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onVideoSizeChanged(com.apple.android.music.playback.player.MediaPlayer r1, int r2, int r3, float r4) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
    public void onVocalAttenuationModeChanged(com.apple.android.music.playback.player.MediaPlayer r4, int r5) {
            r3 = this;
            long r0 = r4.getCurrentPosition()
            r3.accumulateVocalAttenuation(r4, r0)
            r2 = 1
            if (r5 != r2) goto Le
            r5 = 0
            r3.setVocalAttenuationStartTime(r4, r0, r5)
        Le:
            com.apple.android.music.playback.reporting.PlayActivityEventsReporter r3 = r3.reporter
            r3.updateVocalAttenuationState(r4)
            return
    }
}
