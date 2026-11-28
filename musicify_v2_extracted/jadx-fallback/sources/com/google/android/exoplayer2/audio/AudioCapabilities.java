package com.google.android.exoplayer2.audio;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@android.annotation.TargetApi(21)
public final class AudioCapabilities {
    public static final com.google.android.exoplayer2.audio.AudioCapabilities DEFAULT_AUDIO_CAPABILITIES = null;
    private static final int DEFAULT_MAX_CHANNEL_COUNT = 8;
    static final int DEFAULT_SAMPLE_RATE_HZ = 48000;
    private static final com.google.android.exoplayer2.audio.AudioCapabilities EXTERNAL_SURROUND_SOUND_CAPABILITIES = null;
    private static final java.lang.String EXTERNAL_SURROUND_SOUND_KEY = "external_surround_sound_enabled";
    private static final java.lang.String TAG = "AudioCapabilities";
    private final int maxChannelCount;
    private final int[] supportedEncodings;

    /* JADX INFO: compiled from: MusicApp */
    public static final class Api29 {
        private static final android.media.AudioAttributes DEFAULT_AUDIO_ATTRIBUTES = null;

        static {
                com.google.android.exoplayer2.audio.AudioAttributes$Builder r0 = new com.google.android.exoplayer2.audio.AudioAttributes$Builder
                r0.<init>()
                r1 = 1
                com.google.android.exoplayer2.audio.AudioAttributes$Builder r0 = r0.setUsage(r1)
                r1 = 2
                com.google.android.exoplayer2.audio.AudioAttributes$Builder r0 = r0.setContentType(r1)
                com.google.android.exoplayer2.audio.AudioAttributes r0 = r0.build()
                android.media.AudioAttributes r0 = r0.getAudioAttributesV21()
                com.google.android.exoplayer2.audio.AudioCapabilities.Api29.DEFAULT_AUDIO_ATTRIBUTES = r0
                return
        }

        private Api29() {
                r0 = this;
                r0.<init>()
                return
        }

        public static java.util.List<java.lang.Integer> getDirectPlaybackSupportedEncodings() {
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1 = 6
                r2 = 5
                r3 = 18
                int[] r1 = new int[]{r3, r1, r2}
                r2 = 0
            Le:
                r3 = 3
                if (r2 >= r3) goto L3f
                r3 = r1[r2]
                android.media.AudioFormat$Builder r4 = new android.media.AudioFormat$Builder
                r4.<init>()
                r5 = 12
                android.media.AudioFormat$Builder r4 = r4.setChannelMask(r5)
                android.media.AudioFormat$Builder r4 = r4.setEncoding(r3)
                r5 = 48000(0xbb80, float:6.7262E-41)
                android.media.AudioFormat$Builder r4 = r4.setSampleRate(r5)
                android.media.AudioFormat r4 = r4.build()
                android.media.AudioAttributes r5 = com.google.android.exoplayer2.audio.AudioCapabilities.Api29.DEFAULT_AUDIO_ATTRIBUTES
                boolean r4 = android.media.AudioTrack.isDirectPlaybackSupported(r4, r5)
                if (r4 == 0) goto L3c
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                r0.add(r3)
            L3c:
                int r2 = r2 + 1
                goto Le
            L3f:
                return r0
        }

        public static int getMaxSupportedChannelCountForPassthrough(int r3, int r4) {
                r0 = 8
            L2:
                if (r0 <= 0) goto L29
                android.media.AudioFormat$Builder r1 = new android.media.AudioFormat$Builder
                r1.<init>()
                android.media.AudioFormat$Builder r1 = r1.setEncoding(r3)
                android.media.AudioFormat$Builder r1 = r1.setSampleRate(r4)
                int r2 = com.google.android.exoplayer2.util.Util.getAudioTrackChannelConfig(r0)
                android.media.AudioFormat$Builder r1 = r1.setChannelMask(r2)
                android.media.AudioFormat r1 = r1.build()
                android.media.AudioAttributes r2 = com.google.android.exoplayer2.audio.AudioCapabilities.Api29.DEFAULT_AUDIO_ATTRIBUTES
                boolean r1 = android.media.AudioTrack.isDirectPlaybackSupported(r1, r2)
                if (r1 == 0) goto L26
                return r0
            L26:
                int r0 = r0 + (-1)
                goto L2
            L29:
                r3 = 0
                return r3
        }
    }

    static {
            com.google.android.exoplayer2.audio.AudioCapabilities r0 = new com.google.android.exoplayer2.audio.AudioCapabilities
            r1 = 2
            int[] r2 = new int[]{r1}
            r3 = 8
            r0.<init>(r2, r3)
            com.google.android.exoplayer2.audio.AudioCapabilities.DEFAULT_AUDIO_CAPABILITIES = r0
            com.google.android.exoplayer2.audio.AudioCapabilities r0 = new com.google.android.exoplayer2.audio.AudioCapabilities
            r2 = 5
            r4 = 6
            int[] r1 = new int[]{r1, r2, r4}
            r0.<init>(r1, r3)
            com.google.android.exoplayer2.audio.AudioCapabilities.EXTERNAL_SURROUND_SOUND_CAPABILITIES = r0
            return
    }

    public AudioCapabilities(int[] r2, int r3) {
            r1 = this;
            r1.<init>()
            if (r2 == 0) goto L10
            int r0 = r2.length
            int[] r2 = java.util.Arrays.copyOf(r2, r0)
            r1.supportedEncodings = r2
            java.util.Arrays.sort(r2)
            goto L15
        L10:
            r2 = 0
            int[] r2 = new int[r2]
            r1.supportedEncodings = r2
        L15:
            r1.maxChannelCount = r3
            return
    }

    private static boolean deviceMaySetExternalSurroundSoundGlobalSetting() {
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 17
            if (r0 < r1) goto L12
            java.lang.String r0 = "Amazon"
            java.lang.String r1 = com.google.android.exoplayer2.util.Util.MANUFACTURER
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L12
            r0 = 1
            return r0
        L12:
            r0 = 0
            return r0
    }

    public static com.google.android.exoplayer2.audio.AudioCapabilities getCapabilities(android.content.Context r2) {
            android.content.IntentFilter r0 = new android.content.IntentFilter
            java.lang.String r1 = "android.media.action.HDMI_AUDIO_PLUG"
            r0.<init>(r1)
            r1 = 0
            android.content.Intent r0 = r2.registerReceiver(r1, r0)
            com.google.android.exoplayer2.audio.AudioCapabilities r2 = getCapabilities(r2, r0)
            return r2
    }

    @android.annotation.SuppressLint({"InlinedApi"})
    public static com.google.android.exoplayer2.audio.AudioCapabilities getCapabilities(android.content.Context r4, android.content.Intent r5) {
            boolean r0 = deviceMaySetExternalSurroundSoundGlobalSetting()
            r1 = 0
            if (r0 == 0) goto L17
            android.content.ContentResolver r0 = r4.getContentResolver()
            java.lang.String r2 = "external_surround_sound_enabled"
            int r0 = android.provider.Settings.Global.getInt(r0, r2, r1)
            r2 = 1
            if (r0 != r2) goto L17
            com.google.android.exoplayer2.audio.AudioCapabilities r4 = com.google.android.exoplayer2.audio.AudioCapabilities.EXTERNAL_SURROUND_SOUND_CAPABILITIES
            return r4
        L17:
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r2 = 29
            r3 = 8
            if (r0 < r2) goto L50
            boolean r0 = com.google.android.exoplayer2.util.Util.isTv(r4)
            if (r0 != 0) goto L2b
            boolean r4 = com.google.android.exoplayer2.util.Util.isAutomotive(r4)
            if (r4 == 0) goto L50
        L2b:
            java.util.List r4 = com.google.android.exoplayer2.audio.AudioCapabilities.Api29.getDirectPlaybackSupportedEncodings()
            int r5 = r4.size()
            int[] r5 = new int[r5]
        L35:
            int r0 = r4.size()
            if (r1 >= r0) goto L4a
            java.lang.Object r0 = r4.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r5[r1] = r0
            int r1 = r1 + 1
            goto L35
        L4a:
            com.google.android.exoplayer2.audio.AudioCapabilities r4 = new com.google.android.exoplayer2.audio.AudioCapabilities
            r4.<init>(r5, r3)
            return r4
        L50:
            if (r5 == 0) goto L6d
            java.lang.String r4 = "android.media.extra.AUDIO_PLUG_STATE"
            int r4 = r5.getIntExtra(r4, r1)
            if (r4 != 0) goto L5b
            goto L6d
        L5b:
            com.google.android.exoplayer2.audio.AudioCapabilities r4 = new com.google.android.exoplayer2.audio.AudioCapabilities
            java.lang.String r0 = "android.media.extra.ENCODINGS"
            int[] r0 = r5.getIntArrayExtra(r0)
            java.lang.String r1 = "android.media.extra.MAX_CHANNEL_COUNT"
            int r5 = r5.getIntExtra(r1, r3)
            r4.<init>(r0, r5)
            return r4
        L6d:
            com.google.android.exoplayer2.audio.AudioCapabilities r4 = com.google.android.exoplayer2.audio.AudioCapabilities.DEFAULT_AUDIO_CAPABILITIES
            return r4
    }

    public static android.net.Uri getExternalSurroundSoundGlobalSettingUri() {
            boolean r0 = deviceMaySetExternalSurroundSoundGlobalSetting()
            if (r0 == 0) goto Ld
            java.lang.String r0 = "external_surround_sound_enabled"
            android.net.Uri r0 = android.provider.Settings.Global.getUriFor(r0)
            return r0
        Ld:
            r0 = 0
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.google.android.exoplayer2.audio.AudioCapabilities
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.google.android.exoplayer2.audio.AudioCapabilities r5 = (com.google.android.exoplayer2.audio.AudioCapabilities) r5
            int[] r1 = r4.supportedEncodings
            int[] r3 = r5.supportedEncodings
            boolean r1 = java.util.Arrays.equals(r1, r3)
            if (r1 == 0) goto L1d
            int r4 = r4.maxChannelCount
            int r5 = r5.maxChannelCount
            if (r4 != r5) goto L1d
            return r0
        L1d:
            return r2
    }

    public int getMaxChannelCount() {
            r0 = this;
            int r0 = r0.maxChannelCount
            return r0
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.maxChannelCount
            int[] r1 = r1.supportedEncodings
            int r1 = java.util.Arrays.hashCode(r1)
            int r1 = r1 * 31
            int r1 = r1 + r0
            return r1
    }

    public boolean supportsEncoding(int r1) {
            r0 = this;
            int[] r0 = r0.supportedEncodings
            int r0 = java.util.Arrays.binarySearch(r0, r1)
            if (r0 < 0) goto La
            r0 = 1
            return r0
        La:
            r0 = 0
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AudioCapabilities[maxChannelCount="
            r0.<init>(r1)
            int r1 = r2.maxChannelCount
            r0.append(r1)
            java.lang.String r1 = ", supportedEncodings="
            r0.append(r1)
            int[] r2 = r2.supportedEncodings
            java.lang.String r2 = java.util.Arrays.toString(r2)
            r0.append(r2)
            java.lang.String r2 = "]"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
