package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@androidx.annotation.Keep
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/apple/android/music/playback/model/DolbyAtmosState;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "OFF", "ALWAYS_ON", "AUTOMATIC", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum DolbyAtmosState extends java.lang.Enum<com.apple.android.music.playback.model.DolbyAtmosState> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.playback.model.DolbyAtmosState[] $VALUES = null;
    public static final com.apple.android.music.playback.model.DolbyAtmosState ALWAYS_ON = null;
    public static final com.apple.android.music.playback.model.DolbyAtmosState AUTOMATIC = null;
    public static final com.apple.android.music.playback.model.DolbyAtmosState.Companion Companion = null;
    public static final com.apple.android.music.playback.model.DolbyAtmosState OFF = null;
    private final int value;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/playback/model/DolbyAtmosState$Companion;", "", "<init>", "()V", "fromValue", "Lcom/apple/android/music/playback/model/DolbyAtmosState;", "value", "", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.playback.model.DolbyAtmosState fromValue(int r5) {
                r4 = this;
                com.apple.android.music.playback.model.DolbyAtmosState[] r4 = com.apple.android.music.playback.model.DolbyAtmosState.values()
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

    private static final /* synthetic */ com.apple.android.music.playback.model.DolbyAtmosState[] $values() {
            com.apple.android.music.playback.model.DolbyAtmosState r0 = com.apple.android.music.playback.model.DolbyAtmosState.OFF
            com.apple.android.music.playback.model.DolbyAtmosState r1 = com.apple.android.music.playback.model.DolbyAtmosState.ALWAYS_ON
            com.apple.android.music.playback.model.DolbyAtmosState r2 = com.apple.android.music.playback.model.DolbyAtmosState.AUTOMATIC
            com.apple.android.music.playback.model.DolbyAtmosState[] r0 = new com.apple.android.music.playback.model.DolbyAtmosState[]{r0, r1, r2}
            return r0
    }

    static {
            com.apple.android.music.playback.model.DolbyAtmosState r0 = new com.apple.android.music.playback.model.DolbyAtmosState
            java.lang.String r1 = "OFF"
            r2 = 0
            r3 = 1
            r0.<init>(r1, r2, r3)
            com.apple.android.music.playback.model.DolbyAtmosState.OFF = r0
            com.apple.android.music.playback.model.DolbyAtmosState r0 = new com.apple.android.music.playback.model.DolbyAtmosState
            java.lang.String r1 = "ALWAYS_ON"
            r2 = 2
            r0.<init>(r1, r3, r2)
            com.apple.android.music.playback.model.DolbyAtmosState.ALWAYS_ON = r0
            com.apple.android.music.playback.model.DolbyAtmosState r0 = new com.apple.android.music.playback.model.DolbyAtmosState
            java.lang.String r1 = "AUTOMATIC"
            r3 = 3
            r0.<init>(r1, r2, r3)
            com.apple.android.music.playback.model.DolbyAtmosState.AUTOMATIC = r0
            com.apple.android.music.playback.model.DolbyAtmosState[] r0 = $values()
            com.apple.android.music.playback.model.DolbyAtmosState.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.playback.model.DolbyAtmosState.$ENTRIES = r0
            com.apple.android.music.playback.model.DolbyAtmosState$Companion r0 = new com.apple.android.music.playback.model.DolbyAtmosState$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.model.DolbyAtmosState.Companion = r0
            return
    }

    private DolbyAtmosState(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.value = r3
            return
    }

    public static final com.apple.android.music.playback.model.DolbyAtmosState fromValue(int r1) {
            com.apple.android.music.playback.model.DolbyAtmosState$Companion r0 = com.apple.android.music.playback.model.DolbyAtmosState.Companion
            com.apple.android.music.playback.model.DolbyAtmosState r1 = r0.fromValue(r1)
            return r1
    }

    public static p169hi.a<com.apple.android.music.playback.model.DolbyAtmosState> getEntries() {
            hi.a r0 = com.apple.android.music.playback.model.DolbyAtmosState.$ENTRIES
            return r0
    }

    public static com.apple.android.music.playback.model.DolbyAtmosState valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.playback.model.DolbyAtmosState> r0 = com.apple.android.music.playback.model.DolbyAtmosState.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.playback.model.DolbyAtmosState r1 = (com.apple.android.music.playback.model.DolbyAtmosState) r1
            return r1
    }

    public static com.apple.android.music.playback.model.DolbyAtmosState[] values() {
            com.apple.android.music.playback.model.DolbyAtmosState[] r0 = com.apple.android.music.playback.model.DolbyAtmosState.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.playback.model.DolbyAtmosState[] r0 = (com.apple.android.music.playback.model.DolbyAtmosState[]) r0
            return r0
    }

    public final int getValue() {
            r0 = this;
            int r0 = r0.value
            return r0
    }
}
