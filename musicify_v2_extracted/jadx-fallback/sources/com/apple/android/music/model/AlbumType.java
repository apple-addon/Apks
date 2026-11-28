package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lcom/apple/android/music/model/AlbumType;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "UNKNOWN", "STANDARD", "DELUXE", "COMPILATION", "EP", "SINGLE", "Companion", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum AlbumType extends java.lang.Enum<com.apple.android.music.model.AlbumType> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.model.AlbumType[] $VALUES = null;
    public static final com.apple.android.music.model.AlbumType COMPILATION = null;
    public static final com.apple.android.music.model.AlbumType.Companion Companion = null;
    public static final com.apple.android.music.model.AlbumType DELUXE = null;
    public static final com.apple.android.music.model.AlbumType EP = null;
    public static final com.apple.android.music.model.AlbumType SINGLE = null;
    public static final com.apple.android.music.model.AlbumType STANDARD = null;
    public static final com.apple.android.music.model.AlbumType UNKNOWN = null;
    private final int value;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/model/AlbumType$Companion;", "", "<init>", "()V", "fromInt", "Lcom/apple/android/music/model/AlbumType;", "value", "", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.model.AlbumType fromInt(int r3) {
                r2 = this;
                hi.a r2 = com.apple.android.music.model.AlbumType.getEntries()
                java.util.Iterator r2 = r2.iterator()
            L8:
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto L1c
                java.lang.Object r0 = r2.next()
                r1 = r0
                com.apple.android.music.model.AlbumType r1 = (com.apple.android.music.model.AlbumType) r1
                int r1 = r1.getValue()
                if (r1 != r3) goto L8
                goto L1d
            L1c:
                r0 = 0
            L1d:
                com.apple.android.music.model.AlbumType r0 = (com.apple.android.music.model.AlbumType) r0
                if (r0 != 0) goto L24
                com.apple.android.music.model.AlbumType r2 = com.apple.android.music.model.AlbumType.UNKNOWN
                return r2
            L24:
                return r0
        }
    }

    private static final /* synthetic */ com.apple.android.music.model.AlbumType[] $values() {
            com.apple.android.music.model.AlbumType r0 = com.apple.android.music.model.AlbumType.UNKNOWN
            com.apple.android.music.model.AlbumType r1 = com.apple.android.music.model.AlbumType.STANDARD
            com.apple.android.music.model.AlbumType r2 = com.apple.android.music.model.AlbumType.DELUXE
            com.apple.android.music.model.AlbumType r3 = com.apple.android.music.model.AlbumType.COMPILATION
            com.apple.android.music.model.AlbumType r4 = com.apple.android.music.model.AlbumType.EP
            com.apple.android.music.model.AlbumType r5 = com.apple.android.music.model.AlbumType.SINGLE
            com.apple.android.music.model.AlbumType[] r0 = new com.apple.android.music.model.AlbumType[]{r0, r1, r2, r3, r4, r5}
            return r0
    }

    static {
            com.apple.android.music.model.AlbumType r0 = new com.apple.android.music.model.AlbumType
            java.lang.String r1 = "UNKNOWN"
            r2 = 0
            r0.<init>(r1, r2, r2)
            com.apple.android.music.model.AlbumType.UNKNOWN = r0
            com.apple.android.music.model.AlbumType r0 = new com.apple.android.music.model.AlbumType
            java.lang.String r1 = "STANDARD"
            r2 = 1
            r0.<init>(r1, r2, r2)
            com.apple.android.music.model.AlbumType.STANDARD = r0
            com.apple.android.music.model.AlbumType r0 = new com.apple.android.music.model.AlbumType
            java.lang.String r1 = "DELUXE"
            r2 = 2
            r0.<init>(r1, r2, r2)
            com.apple.android.music.model.AlbumType.DELUXE = r0
            com.apple.android.music.model.AlbumType r0 = new com.apple.android.music.model.AlbumType
            java.lang.String r1 = "COMPILATION"
            r2 = 3
            r0.<init>(r1, r2, r2)
            com.apple.android.music.model.AlbumType.COMPILATION = r0
            com.apple.android.music.model.AlbumType r0 = new com.apple.android.music.model.AlbumType
            java.lang.String r1 = "EP"
            r2 = 4
            r0.<init>(r1, r2, r2)
            com.apple.android.music.model.AlbumType.EP = r0
            com.apple.android.music.model.AlbumType r0 = new com.apple.android.music.model.AlbumType
            java.lang.String r1 = "SINGLE"
            r2 = 5
            r0.<init>(r1, r2, r2)
            com.apple.android.music.model.AlbumType.SINGLE = r0
            com.apple.android.music.model.AlbumType[] r0 = $values()
            com.apple.android.music.model.AlbumType.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.model.AlbumType.$ENTRIES = r0
            com.apple.android.music.model.AlbumType$Companion r0 = new com.apple.android.music.model.AlbumType$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.model.AlbumType.Companion = r0
            return
    }

    private AlbumType(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.value = r3
            return
    }

    public static final com.apple.android.music.model.AlbumType fromInt(int r1) {
            com.apple.android.music.model.AlbumType$Companion r0 = com.apple.android.music.model.AlbumType.Companion
            com.apple.android.music.model.AlbumType r1 = r0.fromInt(r1)
            return r1
    }

    public static p169hi.a<com.apple.android.music.model.AlbumType> getEntries() {
            hi.a r0 = com.apple.android.music.model.AlbumType.$ENTRIES
            return r0
    }

    public static com.apple.android.music.model.AlbumType valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.model.AlbumType> r0 = com.apple.android.music.model.AlbumType.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.model.AlbumType r1 = (com.apple.android.music.model.AlbumType) r1
            return r1
    }

    public static com.apple.android.music.model.AlbumType[] values() {
            com.apple.android.music.model.AlbumType[] r0 = com.apple.android.music.model.AlbumType.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.model.AlbumType[] r0 = (com.apple.android.music.model.AlbumType[]) r0
            return r0
    }

    public final int getValue() {
            r0 = this;
            int r0 = r0.value
            return r0
    }
}
