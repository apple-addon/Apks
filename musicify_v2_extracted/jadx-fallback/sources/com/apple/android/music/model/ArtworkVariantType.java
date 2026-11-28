package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/apple/android/music/model/ArtworkVariantType;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "DEFAULT", "PORTRAIT", "MOTION", "PORTRAIT_MOTION", "Companion", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum ArtworkVariantType extends java.lang.Enum<com.apple.android.music.model.ArtworkVariantType> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.model.ArtworkVariantType[] $VALUES = null;
    public static final com.apple.android.music.model.ArtworkVariantType.Companion Companion = null;
    public static final com.apple.android.music.model.ArtworkVariantType DEFAULT = null;
    public static final com.apple.android.music.model.ArtworkVariantType MOTION = null;
    public static final com.apple.android.music.model.ArtworkVariantType PORTRAIT = null;
    public static final com.apple.android.music.model.ArtworkVariantType PORTRAIT_MOTION = null;
    private final int value;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/model/ArtworkVariantType$Companion;", "", "<init>", "()V", "fromValue", "Lcom/apple/android/music/model/ArtworkVariantType;", "value", "", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.model.ArtworkVariantType fromValue(int r3) {
                r2 = this;
                hi.a r2 = com.apple.android.music.model.ArtworkVariantType.getEntries()
                java.util.Iterator r2 = r2.iterator()
            L8:
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto L1c
                java.lang.Object r0 = r2.next()
                r1 = r0
                com.apple.android.music.model.ArtworkVariantType r1 = (com.apple.android.music.model.ArtworkVariantType) r1
                int r1 = r1.getValue()
                if (r1 != r3) goto L8
                goto L1d
            L1c:
                r0 = 0
            L1d:
                com.apple.android.music.model.ArtworkVariantType r0 = (com.apple.android.music.model.ArtworkVariantType) r0
                if (r0 != 0) goto L24
                com.apple.android.music.model.ArtworkVariantType r2 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
                return r2
            L24:
                return r0
        }
    }

    private static final /* synthetic */ com.apple.android.music.model.ArtworkVariantType[] $values() {
            com.apple.android.music.model.ArtworkVariantType r0 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            com.apple.android.music.model.ArtworkVariantType r1 = com.apple.android.music.model.ArtworkVariantType.PORTRAIT
            com.apple.android.music.model.ArtworkVariantType r2 = com.apple.android.music.model.ArtworkVariantType.MOTION
            com.apple.android.music.model.ArtworkVariantType r3 = com.apple.android.music.model.ArtworkVariantType.PORTRAIT_MOTION
            com.apple.android.music.model.ArtworkVariantType[] r0 = new com.apple.android.music.model.ArtworkVariantType[]{r0, r1, r2, r3}
            return r0
    }

    static {
            com.apple.android.music.model.ArtworkVariantType r0 = new com.apple.android.music.model.ArtworkVariantType
            java.lang.String r1 = "DEFAULT"
            r2 = 0
            r0.<init>(r1, r2, r2)
            com.apple.android.music.model.ArtworkVariantType.DEFAULT = r0
            com.apple.android.music.model.ArtworkVariantType r0 = new com.apple.android.music.model.ArtworkVariantType
            java.lang.String r1 = "PORTRAIT"
            r2 = 1
            r0.<init>(r1, r2, r2)
            com.apple.android.music.model.ArtworkVariantType.PORTRAIT = r0
            com.apple.android.music.model.ArtworkVariantType r0 = new com.apple.android.music.model.ArtworkVariantType
            java.lang.String r1 = "MOTION"
            r2 = 2
            r0.<init>(r1, r2, r2)
            com.apple.android.music.model.ArtworkVariantType.MOTION = r0
            com.apple.android.music.model.ArtworkVariantType r0 = new com.apple.android.music.model.ArtworkVariantType
            java.lang.String r1 = "PORTRAIT_MOTION"
            r2 = 3
            r0.<init>(r1, r2, r2)
            com.apple.android.music.model.ArtworkVariantType.PORTRAIT_MOTION = r0
            com.apple.android.music.model.ArtworkVariantType[] r0 = $values()
            com.apple.android.music.model.ArtworkVariantType.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.model.ArtworkVariantType.$ENTRIES = r0
            com.apple.android.music.model.ArtworkVariantType$Companion r0 = new com.apple.android.music.model.ArtworkVariantType$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.model.ArtworkVariantType.Companion = r0
            return
    }

    private ArtworkVariantType(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.value = r3
            return
    }

    public static final com.apple.android.music.model.ArtworkVariantType fromValue(int r1) {
            com.apple.android.music.model.ArtworkVariantType$Companion r0 = com.apple.android.music.model.ArtworkVariantType.Companion
            com.apple.android.music.model.ArtworkVariantType r1 = r0.fromValue(r1)
            return r1
    }

    public static p169hi.a<com.apple.android.music.model.ArtworkVariantType> getEntries() {
            hi.a r0 = com.apple.android.music.model.ArtworkVariantType.$ENTRIES
            return r0
    }

    public static com.apple.android.music.model.ArtworkVariantType valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.model.ArtworkVariantType> r0 = com.apple.android.music.model.ArtworkVariantType.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.model.ArtworkVariantType r1 = (com.apple.android.music.model.ArtworkVariantType) r1
            return r1
    }

    public static com.apple.android.music.model.ArtworkVariantType[] values() {
            com.apple.android.music.model.ArtworkVariantType[] r0 = com.apple.android.music.model.ArtworkVariantType.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.model.ArtworkVariantType[] r0 = (com.apple.android.music.model.ArtworkVariantType[]) r0
            return r0
    }

    public final int getValue() {
            r0 = this;
            int r0 = r0.value
            return r0
    }
}
