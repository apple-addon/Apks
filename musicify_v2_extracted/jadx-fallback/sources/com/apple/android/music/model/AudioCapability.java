package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/apple/android/music/model/AudioCapability;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "Undefined", "DolbyAtmos", "Surround", "Lossless", "StereoLossy", "HiResLossless", "Spatial", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum AudioCapability extends java.lang.Enum<com.apple.android.music.model.AudioCapability> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.model.AudioCapability[] $VALUES = null;
    public static final com.apple.android.music.model.AudioCapability DolbyAtmos = null;
    public static final com.apple.android.music.model.AudioCapability HiResLossless = null;
    public static final com.apple.android.music.model.AudioCapability Lossless = null;
    public static final com.apple.android.music.model.AudioCapability Spatial = null;
    public static final com.apple.android.music.model.AudioCapability StereoLossy = null;
    public static final com.apple.android.music.model.AudioCapability Surround = null;
    public static final com.apple.android.music.model.AudioCapability Undefined = null;
    private final int value;

    private static final /* synthetic */ com.apple.android.music.model.AudioCapability[] $values() {
            com.apple.android.music.model.AudioCapability r0 = com.apple.android.music.model.AudioCapability.Undefined
            com.apple.android.music.model.AudioCapability r1 = com.apple.android.music.model.AudioCapability.DolbyAtmos
            com.apple.android.music.model.AudioCapability r2 = com.apple.android.music.model.AudioCapability.Surround
            com.apple.android.music.model.AudioCapability r3 = com.apple.android.music.model.AudioCapability.Lossless
            com.apple.android.music.model.AudioCapability r4 = com.apple.android.music.model.AudioCapability.StereoLossy
            com.apple.android.music.model.AudioCapability r5 = com.apple.android.music.model.AudioCapability.HiResLossless
            com.apple.android.music.model.AudioCapability r6 = com.apple.android.music.model.AudioCapability.Spatial
            com.apple.android.music.model.AudioCapability[] r0 = new com.apple.android.music.model.AudioCapability[]{r0, r1, r2, r3, r4, r5, r6}
            return r0
    }

    static {
            com.apple.android.music.model.AudioCapability r0 = new com.apple.android.music.model.AudioCapability
            java.lang.String r1 = "Undefined"
            r2 = 0
            r0.<init>(r1, r2, r2)
            com.apple.android.music.model.AudioCapability.Undefined = r0
            com.apple.android.music.model.AudioCapability r0 = new com.apple.android.music.model.AudioCapability
            java.lang.String r1 = "DolbyAtmos"
            r2 = 1
            r0.<init>(r1, r2, r2)
            com.apple.android.music.model.AudioCapability.DolbyAtmos = r0
            com.apple.android.music.model.AudioCapability r0 = new com.apple.android.music.model.AudioCapability
            java.lang.String r1 = "Surround"
            r2 = 2
            r0.<init>(r1, r2, r2)
            com.apple.android.music.model.AudioCapability.Surround = r0
            com.apple.android.music.model.AudioCapability r0 = new com.apple.android.music.model.AudioCapability
            java.lang.String r1 = "Lossless"
            r2 = 3
            r3 = 4
            r0.<init>(r1, r2, r3)
            com.apple.android.music.model.AudioCapability.Lossless = r0
            com.apple.android.music.model.AudioCapability r0 = new com.apple.android.music.model.AudioCapability
            java.lang.String r1 = "StereoLossy"
            r2 = 8
            r0.<init>(r1, r3, r2)
            com.apple.android.music.model.AudioCapability.StereoLossy = r0
            com.apple.android.music.model.AudioCapability r0 = new com.apple.android.music.model.AudioCapability
            r1 = 16
            java.lang.String r2 = "HiResLossless"
            r3 = 5
            r0.<init>(r2, r3, r1)
            com.apple.android.music.model.AudioCapability.HiResLossless = r0
            com.apple.android.music.model.AudioCapability r0 = new com.apple.android.music.model.AudioCapability
            r1 = 32
            java.lang.String r2 = "Spatial"
            r3 = 6
            r0.<init>(r2, r3, r1)
            com.apple.android.music.model.AudioCapability.Spatial = r0
            com.apple.android.music.model.AudioCapability[] r0 = $values()
            com.apple.android.music.model.AudioCapability.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.model.AudioCapability.$ENTRIES = r0
            return
    }

    private AudioCapability(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.value = r3
            return
    }

    public static p169hi.a<com.apple.android.music.model.AudioCapability> getEntries() {
            hi.a r0 = com.apple.android.music.model.AudioCapability.$ENTRIES
            return r0
    }

    public static com.apple.android.music.model.AudioCapability valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.model.AudioCapability> r0 = com.apple.android.music.model.AudioCapability.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.model.AudioCapability r1 = (com.apple.android.music.model.AudioCapability) r1
            return r1
    }

    public static com.apple.android.music.model.AudioCapability[] values() {
            com.apple.android.music.model.AudioCapability[] r0 = com.apple.android.music.model.AudioCapability.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.model.AudioCapability[] r0 = (com.apple.android.music.model.AudioCapability[]) r0
            return r0
    }

    public final int getValue() {
            r0 = this;
            int r0 = r0.value
            return r0
    }
}
