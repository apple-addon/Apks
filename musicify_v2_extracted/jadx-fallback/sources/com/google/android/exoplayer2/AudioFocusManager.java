package com.google.android.exoplayer2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class AudioFocusManager {
    private static final int AUDIO_FOCUS_STATE_HAVE_FOCUS = 1;
    private static final int AUDIO_FOCUS_STATE_LOSS_TRANSIENT = 2;
    private static final int AUDIO_FOCUS_STATE_LOSS_TRANSIENT_DUCK = 3;
    private static final int AUDIO_FOCUS_STATE_LOST_FOCUS = -1;
    private static final int AUDIO_FOCUS_STATE_NO_FOCUS = 0;
    public static final int PLAYER_COMMAND_DO_NOT_PLAY = -1;
    public static final int PLAYER_COMMAND_PLAY_WHEN_READY = 1;
    public static final int PLAYER_COMMAND_WAIT_FOR_CALLBACK = 0;
    private static final java.lang.String TAG = "AudioFocusManager";
    private static final float VOLUME_MULTIPLIER_DEFAULT = 1.0f;
    private static final float VOLUME_MULTIPLIER_DUCK = 0.2f;
    private com.google.android.exoplayer2.audio.AudioAttributes audioAttributes;
    private android.media.AudioFocusRequest audioFocusRequest;
    private int audioFocusState;
    private final android.media.AudioManager audioManager;
    private int focusGain;
    private final com.google.android.exoplayer2.AudioFocusManager.AudioFocusListener focusListener;
    private final com.google.android.exoplayer2.AudioFocusManager.PlayerControl playerControl;
    private boolean rebuildAudioFocusRequest;
    private float volumeMultiplier;

    /* JADX INFO: compiled from: MusicApp */
    public class AudioFocusListener implements android.media.AudioManager.OnAudioFocusChangeListener {
        private final android.os.Handler eventHandler;
        final /* synthetic */ com.google.android.exoplayer2.AudioFocusManager this$0;

        public AudioFocusListener(com.google.android.exoplayer2.AudioFocusManager r1, android.os.Handler r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                r0.eventHandler = r2
                return
        }

        public static /* synthetic */ void a(com.google.android.exoplayer2.AudioFocusManager.AudioFocusListener r0, int r1) {
                r0.lambda$onAudioFocusChange$0(r1)
                return
        }

        private /* synthetic */ void lambda$onAudioFocusChange$0(int r1) {
                r0 = this;
                com.google.android.exoplayer2.AudioFocusManager r0 = r0.this$0
                com.google.android.exoplayer2.AudioFocusManager.access$000(r0, r1)
                return
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int r3) {
                r2 = this;
                android.os.Handler r0 = r2.eventHandler
                com.google.android.exoplayer2.a r1 = new com.google.android.exoplayer2.a
                r1.<init>(r2, r3)
                r0.post(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface PlayerCommand {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface PlayerControl {
        void executePlayerCommand(int r1);

        void setVolumeMultiplier(float r1);
    }

    public AudioFocusManager(android.content.Context r2, android.os.Handler r3, com.google.android.exoplayer2.AudioFocusManager.PlayerControl r4) {
            r1 = this;
            r1.<init>()
            r0 = 1065353216(0x3f800000, float:1.0)
            r1.volumeMultiplier = r0
            android.content.Context r2 = r2.getApplicationContext()
            java.lang.String r0 = "audio"
            java.lang.Object r2 = r2.getSystemService(r0)
            android.media.AudioManager r2 = (android.media.AudioManager) r2
            r1.audioManager = r2
            r1.playerControl = r4
            com.google.android.exoplayer2.AudioFocusManager$AudioFocusListener r2 = new com.google.android.exoplayer2.AudioFocusManager$AudioFocusListener
            r2.<init>(r1, r3)
            r1.focusListener = r2
            r2 = 0
            r1.audioFocusState = r2
            return
    }

    private void abandonAudioFocus() {
            r1 = this;
            r0 = 0
            r1.abandonAudioFocus(r0)
            return
    }

    private void abandonAudioFocus(boolean r3) {
            r2 = this;
            int r0 = r2.focusGain
            if (r0 != 0) goto L9
            int r1 = r2.audioFocusState
            if (r1 != 0) goto L9
            goto L14
        L9:
            r1 = 1
            if (r0 != r1) goto L15
            int r0 = r2.audioFocusState
            r1 = -1
            if (r0 == r1) goto L15
            if (r3 == 0) goto L14
            goto L15
        L14:
            return
        L15:
            int r3 = com.google.android.exoplayer2.util.Util.SDK_INT
            r0 = 26
            if (r3 < r0) goto L1f
            r2.abandonAudioFocusV26()
            goto L22
        L1f:
            r2.abandonAudioFocusDefault()
        L22:
            r3 = 0
            r2.audioFocusState = r3
            return
    }

    private void abandonAudioFocusDefault() {
            r1 = this;
            android.media.AudioManager r0 = r1.audioManager
            com.google.android.exoplayer2.AudioFocusManager$AudioFocusListener r1 = r1.focusListener
            r0.abandonAudioFocus(r1)
            return
    }

    private void abandonAudioFocusV26() {
            r1 = this;
            android.media.AudioFocusRequest r0 = r1.audioFocusRequest
            if (r0 == 0) goto L9
            android.media.AudioManager r1 = r1.audioManager
            r1.abandonAudioFocusRequest(r0)
        L9:
            return
    }

    public static /* synthetic */ void access$000(com.google.android.exoplayer2.AudioFocusManager r0, int r1) {
            r0.handleAudioFocusChange(r1)
            return
    }

    private static int convertAudioAttributesToFocusGain(com.google.android.exoplayer2.audio.AudioAttributes r6) {
            r0 = 0
            if (r6 != 0) goto L4
            return r0
        L4:
            int r1 = r6.usage
            r2 = 3
            java.lang.String r3 = "AudioFocusManager"
            r4 = 1
            r5 = 2
            switch(r1) {
                case 0: goto L34;
                case 1: goto L33;
                case 2: goto L32;
                case 3: goto L31;
                case 4: goto L32;
                case 5: goto L30;
                case 6: goto L30;
                case 7: goto L30;
                case 8: goto L30;
                case 9: goto L30;
                case 10: goto L30;
                case 11: goto L2b;
                case 12: goto L30;
                case 13: goto L30;
                case 14: goto L33;
                case 15: goto Le;
                case 16: goto L22;
                default: goto Le;
            }
        Le:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unidentified audio usage: "
            r1.<init>(r2)
            int r6 = r6.usage
            r1.append(r6)
            java.lang.String r6 = r1.toString()
            com.google.android.exoplayer2.util.Log.w(r3, r6)
            return r0
        L22:
            int r6 = com.google.android.exoplayer2.util.Util.SDK_INT
            r0 = 19
            if (r6 < r0) goto L2a
            r6 = 4
            return r6
        L2a:
            return r5
        L2b:
            int r6 = r6.contentType
            if (r6 != r4) goto L30
            return r5
        L30:
            return r2
        L31:
            return r0
        L32:
            return r5
        L33:
            return r4
        L34:
            java.lang.String r6 = "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default."
            com.google.android.exoplayer2.util.Log.w(r3, r6)
            return r4
    }

    private void handleAudioFocusChange(int r6) {
            r5 = this;
            r0 = -3
            r1 = 3
            r2 = 2
            r3 = -1
            r4 = 1
            if (r6 == r0) goto L1f
            r0 = -2
            if (r6 == r0) goto L1c
            if (r6 == r3) goto L19
            if (r6 == r4) goto L16
            java.lang.String r5 = "Unknown focus change type: "
            java.lang.String r0 = "AudioFocusManager"
            J3.C1344j.g(r6, r5, r0)
            return
        L16:
            r5.audioFocusState = r4
            goto L2a
        L19:
            r5.audioFocusState = r3
            goto L2a
        L1c:
            r5.audioFocusState = r2
            goto L2a
        L1f:
            boolean r6 = r5.willPauseWhenDucked()
            if (r6 == 0) goto L28
            r5.audioFocusState = r2
            goto L2a
        L28:
            r5.audioFocusState = r1
        L2a:
            int r6 = r5.audioFocusState
            if (r6 == r3) goto L5a
            if (r6 == 0) goto L62
            if (r6 == r4) goto L54
            if (r6 == r2) goto L4d
            if (r6 != r1) goto L37
            goto L62
        L37:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unknown audio focus state: "
            r0.<init>(r1)
            int r5 = r5.audioFocusState
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r6.<init>(r5)
            throw r6
        L4d:
            com.google.android.exoplayer2.AudioFocusManager$PlayerControl r6 = r5.playerControl
            r0 = 0
            r6.executePlayerCommand(r0)
            goto L62
        L54:
            com.google.android.exoplayer2.AudioFocusManager$PlayerControl r6 = r5.playerControl
            r6.executePlayerCommand(r4)
            goto L62
        L5a:
            com.google.android.exoplayer2.AudioFocusManager$PlayerControl r6 = r5.playerControl
            r6.executePlayerCommand(r3)
            r5.abandonAudioFocus(r4)
        L62:
            int r6 = r5.audioFocusState
            if (r6 != r1) goto L6a
            r6 = 1045220557(0x3e4ccccd, float:0.2)
            goto L6c
        L6a:
            r6 = 1065353216(0x3f800000, float:1.0)
        L6c:
            float r0 = r5.volumeMultiplier
            int r0 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r0 == 0) goto L79
            r5.volumeMultiplier = r6
            com.google.android.exoplayer2.AudioFocusManager$PlayerControl r5 = r5.playerControl
            r5.setVolumeMultiplier(r6)
        L79:
            return
    }

    private int handleIdle(boolean r1) {
            r0 = this;
            if (r1 == 0) goto L4
            r0 = 1
            return r0
        L4:
            r0 = -1
            return r0
    }

    private int requestAudioFocus() {
            r4 = this;
            int r0 = r4.focusGain
            r1 = 1
            if (r0 != 0) goto Ld
            int r0 = r4.audioFocusState
            if (r0 == 0) goto Lc
            r4.abandonAudioFocus(r1)
        Lc:
            return r1
        Ld:
            int r0 = r4.audioFocusState
            r2 = 0
            if (r0 != 0) goto L28
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r3 = 26
            if (r0 < r3) goto L1d
            int r0 = r4.requestAudioFocusV26()
            goto L21
        L1d:
            int r0 = r4.requestAudioFocusDefault()
        L21:
            if (r0 != r1) goto L25
            r0 = r1
            goto L26
        L25:
            r0 = r2
        L26:
            r4.audioFocusState = r0
        L28:
            int r4 = r4.audioFocusState
            if (r4 != 0) goto L2e
            r4 = -1
            return r4
        L2e:
            r0 = 2
            if (r4 != r0) goto L32
            return r2
        L32:
            return r1
    }

    private int requestAudioFocusDefault() {
            r3 = this;
            android.media.AudioManager r0 = r3.audioManager
            com.google.android.exoplayer2.AudioFocusManager$AudioFocusListener r1 = r3.focusListener
            com.google.android.exoplayer2.audio.AudioAttributes r2 = r3.audioAttributes
            java.lang.Object r2 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)
            com.google.android.exoplayer2.audio.AudioAttributes r2 = (com.google.android.exoplayer2.audio.AudioAttributes) r2
            int r2 = r2.usage
            int r2 = com.google.android.exoplayer2.util.Util.getStreamTypeForAudioUsage(r2)
            int r3 = r3.focusGain
            int r3 = r0.requestAudioFocus(r1, r2, r3)
            return r3
    }

    private int requestAudioFocusV26() {
            r3 = this;
            android.media.AudioFocusRequest r0 = r3.audioFocusRequest
            if (r0 == 0) goto L8
            boolean r1 = r3.rebuildAudioFocusRequest
            if (r1 == 0) goto L40
        L8:
            if (r0 != 0) goto L12
            android.media.AudioFocusRequest$Builder r0 = new android.media.AudioFocusRequest$Builder
            int r1 = r3.focusGain
            r0.<init>(r1)
            goto L19
        L12:
            android.media.AudioFocusRequest$Builder r0 = new android.media.AudioFocusRequest$Builder
            android.media.AudioFocusRequest r1 = r3.audioFocusRequest
            r0.<init>(r1)
        L19:
            boolean r1 = r3.willPauseWhenDucked()
            com.google.android.exoplayer2.audio.AudioAttributes r2 = r3.audioAttributes
            java.lang.Object r2 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)
            com.google.android.exoplayer2.audio.AudioAttributes r2 = (com.google.android.exoplayer2.audio.AudioAttributes) r2
            android.media.AudioAttributes r2 = r2.getAudioAttributesV21()
            android.media.AudioFocusRequest$Builder r0 = r0.setAudioAttributes(r2)
            android.media.AudioFocusRequest$Builder r0 = r0.setWillPauseWhenDucked(r1)
            com.google.android.exoplayer2.AudioFocusManager$AudioFocusListener r1 = r3.focusListener
            android.media.AudioFocusRequest$Builder r0 = r0.setOnAudioFocusChangeListener(r1)
            android.media.AudioFocusRequest r0 = r0.build()
            r3.audioFocusRequest = r0
            r0 = 0
            r3.rebuildAudioFocusRequest = r0
        L40:
            android.media.AudioManager r0 = r3.audioManager
            android.media.AudioFocusRequest r3 = r3.audioFocusRequest
            int r3 = r0.requestAudioFocus(r3)
            return r3
    }

    private boolean willPauseWhenDucked() {
            r1 = this;
            com.google.android.exoplayer2.audio.AudioAttributes r1 = r1.audioAttributes
            if (r1 == 0) goto La
            int r1 = r1.contentType
            r0 = 1
            if (r1 != r0) goto La
            return r0
        La:
            r1 = 0
            return r1
    }

    public android.media.AudioManager.OnAudioFocusChangeListener getFocusListener() {
            r0 = this;
            com.google.android.exoplayer2.AudioFocusManager$AudioFocusListener r0 = r0.focusListener
            return r0
    }

    public float getVolumeMultiplier() {
            r0 = this;
            float r0 = r0.volumeMultiplier
            return r0
    }

    public int handlePrepare(boolean r1) {
            r0 = this;
            if (r1 == 0) goto L7
            int r0 = r0.requestAudioFocus()
            return r0
        L7:
            r0 = -1
            return r0
    }

    public int handleSetPlayWhenReady(boolean r2, int r3) {
            r1 = this;
            if (r2 != 0) goto L7
            r1.abandonAudioFocus()
            r1 = -1
            return r1
        L7:
            r0 = 1
            if (r3 != r0) goto Lf
            int r1 = r1.handleIdle(r2)
            return r1
        Lf:
            int r1 = r1.requestAudioFocus()
            return r1
    }

    public void handleStop() {
            r1 = this;
            r0 = 1
            r1.abandonAudioFocus(r0)
            return
    }

    public int setAudioAttributes(com.google.android.exoplayer2.audio.AudioAttributes r3, boolean r4, int r5) {
            r2 = this;
            com.google.android.exoplayer2.audio.AudioAttributes r0 = r2.audioAttributes
            boolean r0 = com.google.android.exoplayer2.util.Util.areEqual(r0, r3)
            r1 = 1
            if (r0 != 0) goto L2b
            r2.audioAttributes = r3
            int r3 = convertAudioAttributesToFocusGain(r3)
            r2.focusGain = r3
            if (r3 == r1) goto L18
            if (r3 != 0) goto L16
            goto L18
        L16:
            r3 = 0
            goto L19
        L18:
            r3 = r1
        L19:
            java.lang.String r0 = "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME."
            com.google.android.exoplayer2.util.Assertions.checkArgument(r3, r0)
            if (r4 == 0) goto L2b
            r3 = 2
            if (r5 == r3) goto L26
            r3 = 3
            if (r5 != r3) goto L2b
        L26:
            int r2 = r2.requestAudioFocus()
            return r2
        L2b:
            if (r5 != r1) goto L32
            int r2 = r2.handleIdle(r4)
            return r2
        L32:
            int r2 = r2.handlePrepare(r4)
            return r2
    }
}
