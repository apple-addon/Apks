package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@androidx.annotation.Keep
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0087\u0081\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u0010"}, d2 = {"Lcom/apple/android/music/playback/model/AudioQuality;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "HIGH_EFFICIENCY", "HIGH_QUALITY", "LOSSLESS", "HIGH_RES_LOSSLESS", "DOLBY_ATMOS", "DOLBY_AUDIO", "NONE", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum AudioQuality extends java.lang.Enum<com.apple.android.music.playback.model.AudioQuality> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.playback.model.AudioQuality[] $VALUES = null;
    public static final com.apple.android.music.playback.model.AudioQuality.Companion Companion = null;
    public static final com.apple.android.music.playback.model.AudioQuality DOLBY_ATMOS = null;
    public static final com.apple.android.music.playback.model.AudioQuality DOLBY_AUDIO = null;
    public static final com.apple.android.music.playback.model.AudioQuality HIGH_EFFICIENCY = null;
    public static final com.apple.android.music.playback.model.AudioQuality HIGH_QUALITY = null;
    public static final com.apple.android.music.playback.model.AudioQuality HIGH_RES_LOSSLESS = null;
    public static final com.apple.android.music.playback.model.AudioQuality LOSSLESS = null;
    public static final com.apple.android.music.playback.model.AudioQuality NONE = null;
    private final int value;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/playback/model/AudioQuality$Companion;", "", "<init>", "()V", "fromValue", "Lcom/apple/android/music/playback/model/AudioQuality;", "value", "", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.playback.model.AudioQuality fromValue(int r5) {
                r4 = this;
                com.apple.android.music.playback.model.AudioQuality[] r4 = com.apple.android.music.playback.model.AudioQuality.values()
                int r0 = r4.length
                r1 = 0
            L6:
                if (r1 >= r0) goto L14
                r2 = r4[r1]
                int r3 = r2.getValue()
                if (r3 != r5) goto L11
                return r2
            L11:
                int r1 = r1 + 1
                goto L6
            L14:
                r4 = 0
                return r4
        }
    }

    private static final /* synthetic */ com.apple.android.music.playback.model.AudioQuality[] $values() {
            com.apple.android.music.playback.model.AudioQuality r0 = com.apple.android.music.playback.model.AudioQuality.HIGH_EFFICIENCY
            com.apple.android.music.playback.model.AudioQuality r1 = com.apple.android.music.playback.model.AudioQuality.HIGH_QUALITY
            com.apple.android.music.playback.model.AudioQuality r2 = com.apple.android.music.playback.model.AudioQuality.LOSSLESS
            com.apple.android.music.playback.model.AudioQuality r3 = com.apple.android.music.playback.model.AudioQuality.HIGH_RES_LOSSLESS
            com.apple.android.music.playback.model.AudioQuality r4 = com.apple.android.music.playback.model.AudioQuality.DOLBY_ATMOS
            com.apple.android.music.playback.model.AudioQuality r5 = com.apple.android.music.playback.model.AudioQuality.DOLBY_AUDIO
            com.apple.android.music.playback.model.AudioQuality r6 = com.apple.android.music.playback.model.AudioQuality.NONE
            com.apple.android.music.playback.model.AudioQuality[] r0 = new com.apple.android.music.playback.model.AudioQuality[]{r0, r1, r2, r3, r4, r5, r6}
            return r0
    }

    static {
            com.apple.android.music.playback.model.AudioQuality r0 = new com.apple.android.music.playback.model.AudioQuality
            java.lang.String r1 = "HIGH_EFFICIENCY"
            r2 = 0
            r0.<init>(r1, r2, r2)
            com.apple.android.music.playback.model.AudioQuality.HIGH_EFFICIENCY = r0
            com.apple.android.music.playback.model.AudioQuality r0 = new com.apple.android.music.playback.model.AudioQuality
            java.lang.String r1 = "HIGH_QUALITY"
            r2 = 1
            r0.<init>(r1, r2, r2)
            com.apple.android.music.playback.model.AudioQuality.HIGH_QUALITY = r0
            com.apple.android.music.playback.model.AudioQuality r0 = new com.apple.android.music.playback.model.AudioQuality
            java.lang.String r1 = "LOSSLESS"
            r2 = 2
            r0.<init>(r1, r2, r2)
            com.apple.android.music.playback.model.AudioQuality.LOSSLESS = r0
            com.apple.android.music.playback.model.AudioQuality r0 = new com.apple.android.music.playback.model.AudioQuality
            java.lang.String r1 = "HIGH_RES_LOSSLESS"
            r2 = 3
            r0.<init>(r1, r2, r2)
            com.apple.android.music.playback.model.AudioQuality.HIGH_RES_LOSSLESS = r0
            com.apple.android.music.playback.model.AudioQuality r0 = new com.apple.android.music.playback.model.AudioQuality
            java.lang.String r1 = "DOLBY_ATMOS"
            r2 = 4
            r0.<init>(r1, r2, r2)
            com.apple.android.music.playback.model.AudioQuality.DOLBY_ATMOS = r0
            com.apple.android.music.playback.model.AudioQuality r0 = new com.apple.android.music.playback.model.AudioQuality
            java.lang.String r1 = "DOLBY_AUDIO"
            r2 = 5
            r0.<init>(r1, r2, r2)
            com.apple.android.music.playback.model.AudioQuality.DOLBY_AUDIO = r0
            com.apple.android.music.playback.model.AudioQuality r0 = new com.apple.android.music.playback.model.AudioQuality
            r1 = -1
            java.lang.String r2 = "NONE"
            r3 = 6
            r0.<init>(r2, r3, r1)
            com.apple.android.music.playback.model.AudioQuality.NONE = r0
            com.apple.android.music.playback.model.AudioQuality[] r0 = $values()
            com.apple.android.music.playback.model.AudioQuality.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.playback.model.AudioQuality.$ENTRIES = r0
            com.apple.android.music.playback.model.AudioQuality$Companion r0 = new com.apple.android.music.playback.model.AudioQuality$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.model.AudioQuality.Companion = r0
            return
    }

    private AudioQuality(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.value = r3
            return
    }

    public static final com.apple.android.music.playback.model.AudioQuality fromValue(int r1) {
            com.apple.android.music.playback.model.AudioQuality$Companion r0 = com.apple.android.music.playback.model.AudioQuality.Companion
            com.apple.android.music.playback.model.AudioQuality r1 = r0.fromValue(r1)
            return r1
    }

    public static p169hi.a<com.apple.android.music.playback.model.AudioQuality> getEntries() {
            hi.a r0 = com.apple.android.music.playback.model.AudioQuality.$ENTRIES
            return r0
    }

    public static com.apple.android.music.playback.model.AudioQuality valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.playback.model.AudioQuality> r0 = com.apple.android.music.playback.model.AudioQuality.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.playback.model.AudioQuality r1 = (com.apple.android.music.playback.model.AudioQuality) r1
            return r1
    }

    public static com.apple.android.music.playback.model.AudioQuality[] values() {
            com.apple.android.music.playback.model.AudioQuality[] r0 = com.apple.android.music.playback.model.AudioQuality.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.playback.model.AudioQuality[] r0 = (com.apple.android.music.playback.model.AudioQuality[]) r0
            return r0
    }

    public final int getValue() {
            r0 = this;
            int r0 = r0.value
            return r0
    }
}
