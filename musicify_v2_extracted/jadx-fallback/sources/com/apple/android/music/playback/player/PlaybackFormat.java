package com.apple.android.music.playback.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0086\b\u0018\u0000 &2\u00020\u0001:\u0002%&BE\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u0015\u001a\u00020\u0003J\b\u0010\u0016\u001a\u0004\u0018\u00010\u0007J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003JS\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020\u0003HÖ\u0001J\t\u0010$\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011¨\u0006'"}, d2 = {"Lcom/apple/android/music/playback/player/PlaybackFormat;", "Ljava/io/Serializable;", "bitDepth", "", "bitRate", "sampleRate", "codecMimeType", "", "codecs", "channelCount", "audioGroupId", "<init>", "(IIILjava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getBitDepth", "()I", "getSampleRate", "getCodecMimeType", "()Ljava/lang/String;", "getCodecs", "getChannelCount", "getAudioGroupId", "getBitRate", "getChannelConfig", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "toString", "Builder", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlaybackFormat implements java.io.Serializable {
    public static final com.apple.android.music.playback.player.PlaybackFormat.Companion Companion = null;
    private static final java.lang.String TAG = null;
    private static final java.util.regex.Pattern audioGroupIdBitratePattern = null;
    private static final long serialVersionUID = 1;
    private final java.lang.String audioGroupId;
    private final int bitDepth;
    private final int bitRate;
    private final int channelCount;
    private final java.lang.String codecMimeType;
    private final java.lang.String codecs;
    private final int sampleRate;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0005J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\tJ\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0005J\u0010\u0010\f\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\tJ\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;", "", "<init>", "()V", "bitDepth", "", "bitRate", "sampleRate", "codecMimeType", "", "codecs", "channelCount", "audioGroupId", "build", "Lcom/apple/android/music/playback/player/PlaybackFormat;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Builder {
        private java.lang.String audioGroupId;
        private int bitDepth;
        private int bitRate;
        private int channelCount;
        private java.lang.String codecMimeType;
        private java.lang.String codecs;
        private int sampleRate;

        public Builder() {
                r1 = this;
                r1.<init>()
                java.lang.String r0 = ""
                r1.codecMimeType = r0
                return
        }

        public final com.apple.android.music.playback.player.PlaybackFormat.Builder audioGroupId(java.lang.String r1) {
                r0 = this;
                r0.audioGroupId = r1
                return r0
        }

        public final com.apple.android.music.playback.player.PlaybackFormat.Builder bitDepth(int r1) {
                r0 = this;
                r0.bitDepth = r1
                return r0
        }

        public final com.apple.android.music.playback.player.PlaybackFormat.Builder bitRate(int r1) {
                r0 = this;
                r0.bitRate = r1
                return r0
        }

        public final com.apple.android.music.playback.player.PlaybackFormat build() {
                r9 = this;
                com.apple.android.music.playback.player.PlaybackFormat r0 = new com.apple.android.music.playback.player.PlaybackFormat
                int r1 = r9.bitDepth
                int r2 = r9.bitRate
                int r3 = r9.sampleRate
                java.lang.String r4 = r9.codecMimeType
                java.lang.String r5 = r9.codecs
                int r6 = r9.channelCount
                java.lang.String r7 = r9.audioGroupId
                r8 = 0
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
                return r0
        }

        public final com.apple.android.music.playback.player.PlaybackFormat.Builder channelCount(int r1) {
                r0 = this;
                r0.channelCount = r1
                return r0
        }

        public final com.apple.android.music.playback.player.PlaybackFormat.Builder codecMimeType(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "codecMimeType"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.codecMimeType = r2
                return r1
        }

        public final com.apple.android.music.playback.player.PlaybackFormat.Builder codecs(java.lang.String r1) {
                r0 = this;
                r0.codecs = r1
                return r0
        }

        public final com.apple.android.music.playback.player.PlaybackFormat.Builder sampleRate(int r1) {
                r0 = this;
                r0.sampleRate = r1
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/apple/android/music/playback/player/PlaybackFormat$Companion;", "", "<init>", "()V", "serialVersionUID", "", "TAG", "", "audioGroupIdBitratePattern", "Ljava/util/regex/Pattern;", "fromFormat", "Lcom/apple/android/music/playback/player/PlaybackFormat;", "format", "Lcom/google/android/exoplayer2/Format;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final com.apple.android.music.playback.player.PlaybackFormat fromFormat(com.google.android.exoplayer2.Format r4) {
                r3 = this;
                r3 = 0
                if (r4 == 0) goto L6
                java.lang.String r0 = r4.sampleMimeType
                goto L7
            L6:
                r0 = r3
            L7:
                if (r4 == 0) goto L52
                if (r0 != 0) goto Lc
                goto L52
            Lc:
                com.apple.android.music.playback.player.PlaybackFormat$Builder r3 = new com.apple.android.music.playback.player.PlaybackFormat$Builder
                r3.<init>()
                int r1 = r4.bitDepth
                com.apple.android.music.playback.player.PlaybackFormat$Builder r3 = r3.bitDepth(r1)
                int r1 = r4.sampleRate
                com.apple.android.music.playback.player.PlaybackFormat$Builder r3 = r3.sampleRate(r1)
                java.util.Locale r1 = java.util.Locale.ROOT
                java.lang.String r0 = r0.toLowerCase(r1)
                java.lang.String r1 = "toLowerCase(...)"
                kotlin.jvm.internal.l.f(r0, r1)
                java.lang.String r1 = "audio/"
                java.lang.String r2 = ""
                java.lang.String r0 = Gj.w.B(r0, r1, r2)
                com.apple.android.music.playback.player.PlaybackFormat$Builder r3 = r3.codecMimeType(r0)
                java.lang.String r0 = r4.codecs
                com.apple.android.music.playback.player.PlaybackFormat$Builder r3 = r3.codecs(r0)
                int r0 = r4.bitrate
                com.apple.android.music.playback.player.PlaybackFormat$Builder r3 = r3.bitRate(r0)
                int r0 = r4.channelCount
                com.apple.android.music.playback.player.PlaybackFormat$Builder r3 = r3.channelCount(r0)
                java.lang.String r4 = com.apple.android.music.playback.util.MediaPlayerUtil.getAudioGroupIdFromFormat(r4)
                com.apple.android.music.playback.player.PlaybackFormat$Builder r3 = r3.audioGroupId(r4)
                com.apple.android.music.playback.player.PlaybackFormat r3 = r3.build()
            L52:
                return r3
        }
    }

    static {
            com.apple.android.music.playback.player.PlaybackFormat$Companion r0 = new com.apple.android.music.playback.player.PlaybackFormat$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.player.PlaybackFormat.Companion = r0
            java.lang.String r0 = "PlaybackFormat"
            com.apple.android.music.playback.player.PlaybackFormat.TAG = r0
            java.lang.String r0 = "([0-9]+)$"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            java.lang.String r1 = "compile(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            com.apple.android.music.playback.player.PlaybackFormat.audioGroupIdBitratePattern = r0
            return
    }

    private PlaybackFormat(int r1, int r2, int r3, java.lang.String r4, java.lang.String r5, int r6, java.lang.String r7) {
            r0 = this;
            r0.<init>()
            r0.bitDepth = r1
            r0.bitRate = r2
            r0.sampleRate = r3
            r0.codecMimeType = r4
            r0.codecs = r5
            r0.channelCount = r6
            r0.audioGroupId = r7
            return
    }

    public /* synthetic */ PlaybackFormat(int r1, int r2, int r3, java.lang.String r4, java.lang.String r5, int r6, java.lang.String r7, kotlin.jvm.internal.C5263g r8) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    private final int component2() {
            r0 = this;
            int r0 = r0.bitRate
            return r0
    }

    public static /* synthetic */ com.apple.android.music.playback.player.PlaybackFormat copy$default(com.apple.android.music.playback.player.PlaybackFormat r0, int r1, int r2, int r3, java.lang.String r4, java.lang.String r5, int r6, java.lang.String r7, int r8, java.lang.Object r9) {
            r9 = r8 & 1
            if (r9 == 0) goto L6
            int r1 = r0.bitDepth
        L6:
            r9 = r8 & 2
            if (r9 == 0) goto Lc
            int r2 = r0.bitRate
        Lc:
            r9 = r8 & 4
            if (r9 == 0) goto L12
            int r3 = r0.sampleRate
        L12:
            r9 = r8 & 8
            if (r9 == 0) goto L18
            java.lang.String r4 = r0.codecMimeType
        L18:
            r9 = r8 & 16
            if (r9 == 0) goto L1e
            java.lang.String r5 = r0.codecs
        L1e:
            r9 = r8 & 32
            if (r9 == 0) goto L24
            int r6 = r0.channelCount
        L24:
            r8 = r8 & 64
            if (r8 == 0) goto L2a
            java.lang.String r7 = r0.audioGroupId
        L2a:
            r8 = r6
            r9 = r7
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r2 = r0
            r3 = r1
            com.apple.android.music.playback.player.PlaybackFormat r0 = r2.copy(r3, r4, r5, r6, r7, r8, r9)
            return r0
    }

    public static final com.apple.android.music.playback.player.PlaybackFormat fromFormat(com.google.android.exoplayer2.Format r1) {
            com.apple.android.music.playback.player.PlaybackFormat$Companion r0 = com.apple.android.music.playback.player.PlaybackFormat.Companion
            com.apple.android.music.playback.player.PlaybackFormat r1 = r0.fromFormat(r1)
            return r1
    }

    public final int component1() {
            r0 = this;
            int r0 = r0.bitDepth
            return r0
    }

    public final int component3() {
            r0 = this;
            int r0 = r0.sampleRate
            return r0
    }

    public final java.lang.String component4() {
            r0 = this;
            java.lang.String r0 = r0.codecMimeType
            return r0
    }

    public final java.lang.String component5() {
            r0 = this;
            java.lang.String r0 = r0.codecs
            return r0
    }

    public final int component6() {
            r0 = this;
            int r0 = r0.channelCount
            return r0
    }

    public final java.lang.String component7() {
            r0 = this;
            java.lang.String r0 = r0.audioGroupId
            return r0
    }

    public final com.apple.android.music.playback.player.PlaybackFormat copy(int r9, int r10, int r11, java.lang.String r12, java.lang.String r13, int r14, java.lang.String r15) {
            r8 = this;
            java.lang.String r8 = "codecMimeType"
            kotlin.jvm.internal.l.g(r12, r8)
            com.apple.android.music.playback.player.PlaybackFormat r0 = new com.apple.android.music.playback.player.PlaybackFormat
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.playback.player.PlaybackFormat
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.playback.player.PlaybackFormat r5 = (com.apple.android.music.playback.player.PlaybackFormat) r5
            int r1 = r4.bitDepth
            int r3 = r5.bitDepth
            if (r1 == r3) goto L13
            return r2
        L13:
            int r1 = r4.bitRate
            int r3 = r5.bitRate
            if (r1 == r3) goto L1a
            return r2
        L1a:
            int r1 = r4.sampleRate
            int r3 = r5.sampleRate
            if (r1 == r3) goto L21
            return r2
        L21:
            java.lang.String r1 = r4.codecMimeType
            java.lang.String r3 = r5.codecMimeType
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2c
            return r2
        L2c:
            java.lang.String r1 = r4.codecs
            java.lang.String r3 = r5.codecs
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L37
            return r2
        L37:
            int r1 = r4.channelCount
            int r3 = r5.channelCount
            if (r1 == r3) goto L3e
            return r2
        L3e:
            java.lang.String r4 = r4.audioGroupId
            java.lang.String r5 = r5.audioGroupId
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L49
            return r2
        L49:
            return r0
    }

    public final java.lang.String getAudioGroupId() {
            r0 = this;
            java.lang.String r0 = r0.audioGroupId
            return r0
    }

    public final int getBitDepth() {
            r0 = this;
            int r0 = r0.bitDepth
            return r0
    }

    public final int getBitRate() {
            r4 = this;
            java.lang.String r0 = r4.codecMimeType
            java.lang.String r1 = "alac"
            r2 = 0
            boolean r0 = Gj.A.F(r0, r1, r2)
            if (r0 != 0) goto L4c
            java.lang.String r0 = r4.audioGroupId
            if (r0 != 0) goto L10
            goto L4c
        L10:
            java.util.regex.Pattern r1 = com.apple.android.music.playback.player.PlaybackFormat.audioGroupIdBitratePattern
            java.util.regex.Matcher r0 = r1.matcher(r0)
            boolean r1 = r0.find()
            if (r1 != 0) goto L1f
            int r4 = r4.bitRate
            return r4
        L1f:
            java.lang.String r0 = r0.group(r2)
            if (r0 != 0) goto L28
            int r4 = r4.bitRate
            return r4
        L28:
            java.lang.String r1 = r4.codecMimeType
            java.lang.String r3 = "eac3"
            boolean r1 = Gj.A.F(r1, r3, r2)
            if (r1 == 0) goto L42
            int r1 = r0.length()
            if (r1 <= 0) goto L42
            r1 = 1
            java.lang.String r0 = r0.substring(r1)
            java.lang.String r1 = "substring(...)"
            kotlin.jvm.internal.l.f(r0, r1)
        L42:
            int r4 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.NumberFormatException -> L49
            int r4 = r4 * 1000
            return r4
        L49:
            int r4 = r4.bitRate
            return r4
        L4c:
            int r4 = r4.bitRate
            return r4
    }

    public final java.lang.String getChannelConfig() {
            r2 = this;
            java.lang.String r2 = r2.codecMimeType
            int r0 = r2.hashCode()
            r1 = -1293439939(0xffffffffb2e7ac3d, float:-2.6970264E-8)
            if (r0 == r1) goto L2e
            r1 = 96337(0x17851, float:1.34997E-40)
            if (r0 == r1) goto L22
            r1 = 3105228(0x2f61cc, float:4.351351E-39)
            if (r0 == r1) goto L16
            goto L36
        L16:
            java.lang.String r0 = "eac3"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L1f
            goto L36
        L1f:
            java.lang.String r2 = "7.1"
            return r2
        L22:
            java.lang.String r0 = "ac3"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L2b
            goto L36
        L2b:
            java.lang.String r2 = "5.1"
            return r2
        L2e:
            java.lang.String r0 = "eac3-joc"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L39
        L36:
            java.lang.String r2 = "stereo"
            return r2
        L39:
            java.lang.String r2 = "ATMOS"
            return r2
    }

    public final int getChannelCount() {
            r0 = this;
            int r0 = r0.channelCount
            return r0
    }

    public final java.lang.String getCodecMimeType() {
            r0 = this;
            java.lang.String r0 = r0.codecMimeType
            return r0
    }

    public final java.lang.String getCodecs() {
            r0 = this;
            java.lang.String r0 = r0.codecs
            return r0
    }

    public final int getSampleRate() {
            r0 = this;
            int r0 = r0.sampleRate
            return r0
    }

    public int hashCode() {
            r4 = this;
            int r0 = r4.bitDepth
            int r0 = java.lang.Integer.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            int r2 = r4.bitRate
            int r0 = I.W.a(r2, r0, r1)
            int r2 = r4.sampleRate
            int r0 = I.W.a(r2, r0, r1)
            java.lang.String r2 = r4.codecMimeType
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r4.codecs
            r3 = 0
            if (r2 != 0) goto L22
            r2 = r3
            goto L26
        L22:
            int r2 = r2.hashCode()
        L26:
            int r0 = r0 + r2
            int r0 = r0 * r1
            int r2 = r4.channelCount
            int r0 = I.W.a(r2, r0, r1)
            java.lang.String r4 = r4.audioGroupId
            if (r4 != 0) goto L33
            goto L37
        L33:
            int r3 = r4.hashCode()
        L37:
            int r0 = r0 + r3
            return r0
    }

    public java.lang.String toString() {
            r9 = this;
            int r0 = r9.bitDepth
            int r1 = r9.bitRate
            int r2 = r9.sampleRate
            java.lang.String r3 = r9.codecMimeType
            java.lang.String r4 = r9.codecs
            int r5 = r9.channelCount
            java.lang.String r9 = r9.audioGroupId
            java.lang.String r6 = "PlaybackFormat(bitDepth="
            java.lang.String r7 = ", bitRate="
            java.lang.String r8 = ", sampleRate="
            java.lang.StringBuilder r0 = A.e.d(r6, r0, r7, r1, r8)
            r0.append(r2)
            java.lang.String r1 = ", codecMimeType="
            r0.append(r1)
            r0.append(r3)
            java.lang.String r1 = ", codecs="
            r0.append(r1)
            java.lang.String r1 = ", channelCount="
            java.lang.String r2 = ", audioGroupId="
            J3.B.e(r0, r4, r1, r5, r2)
            java.lang.String r1 = ")"
            java.lang.String r9 = J3.B.a(r0, r9, r1)
            return r9
    }
}
