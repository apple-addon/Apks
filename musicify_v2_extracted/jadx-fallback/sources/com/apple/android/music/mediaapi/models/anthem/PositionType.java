package com.apple.android.music.mediaapi.models.anthem;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0087\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/PositionType;", "", "position", "", "<init>", "(Ljava/lang/String;II)V", "getPosition", "()I", "INVALID", "BEGINNING", "END", "AFTER_POSITION", "Companion", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final enum PositionType extends java.lang.Enum<com.apple.android.music.mediaapi.models.anthem.PositionType> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.mediaapi.models.anthem.PositionType[] $VALUES = null;
    private static final p020ai.k<p044bk.c<java.lang.Object>> $cachedSerializer$delegate = null;
    public static final com.apple.android.music.mediaapi.models.anthem.PositionType AFTER_POSITION = null;
    public static final com.apple.android.music.mediaapi.models.anthem.PositionType BEGINNING = null;
    public static final com.apple.android.music.mediaapi.models.anthem.PositionType.Companion Companion = null;
    public static final com.apple.android.music.mediaapi.models.anthem.PositionType END = null;
    public static final com.apple.android.music.mediaapi.models.anthem.PositionType INVALID = null;
    private final int position;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/PositionType$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/anthem/PositionType;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        private final /* synthetic */ p044bk.c get$cachedSerializer() {
                r0 = this;
                ai.k r0 = com.apple.android.music.mediaapi.models.anthem.PositionType.access$get$cachedSerializer$delegate$cp()
                java.lang.Object r0 = r0.getValue()
                bk.c r0 = (p044bk.c) r0
                return r0
        }

        public final p044bk.c<com.apple.android.music.mediaapi.models.anthem.PositionType> serializer() {
                r0 = this;
                bk.c r0 = r0.get$cachedSerializer()
                return r0
        }
    }

    private static final /* synthetic */ com.apple.android.music.mediaapi.models.anthem.PositionType[] $values() {
            com.apple.android.music.mediaapi.models.anthem.PositionType r0 = com.apple.android.music.mediaapi.models.anthem.PositionType.INVALID
            com.apple.android.music.mediaapi.models.anthem.PositionType r1 = com.apple.android.music.mediaapi.models.anthem.PositionType.BEGINNING
            com.apple.android.music.mediaapi.models.anthem.PositionType r2 = com.apple.android.music.mediaapi.models.anthem.PositionType.END
            com.apple.android.music.mediaapi.models.anthem.PositionType r3 = com.apple.android.music.mediaapi.models.anthem.PositionType.AFTER_POSITION
            com.apple.android.music.mediaapi.models.anthem.PositionType[] r0 = new com.apple.android.music.mediaapi.models.anthem.PositionType[]{r0, r1, r2, r3}
            return r0
    }

    static {
            com.apple.android.music.mediaapi.models.anthem.PositionType r0 = new com.apple.android.music.mediaapi.models.anthem.PositionType
            java.lang.String r1 = "INVALID"
            r2 = 0
            r0.<init>(r1, r2, r2)
            com.apple.android.music.mediaapi.models.anthem.PositionType.INVALID = r0
            com.apple.android.music.mediaapi.models.anthem.PositionType r0 = new com.apple.android.music.mediaapi.models.anthem.PositionType
            java.lang.String r1 = "BEGINNING"
            r2 = 1
            r0.<init>(r1, r2, r2)
            com.apple.android.music.mediaapi.models.anthem.PositionType.BEGINNING = r0
            com.apple.android.music.mediaapi.models.anthem.PositionType r0 = new com.apple.android.music.mediaapi.models.anthem.PositionType
            java.lang.String r1 = "END"
            r2 = 2
            r0.<init>(r1, r2, r2)
            com.apple.android.music.mediaapi.models.anthem.PositionType.END = r0
            com.apple.android.music.mediaapi.models.anthem.PositionType r0 = new com.apple.android.music.mediaapi.models.anthem.PositionType
            java.lang.String r1 = "AFTER_POSITION"
            r2 = 3
            r0.<init>(r1, r2, r2)
            com.apple.android.music.mediaapi.models.anthem.PositionType.AFTER_POSITION = r0
            com.apple.android.music.mediaapi.models.anthem.PositionType[] r0 = $values()
            com.apple.android.music.mediaapi.models.anthem.PositionType.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.mediaapi.models.anthem.PositionType.$ENTRIES = r0
            com.apple.android.music.mediaapi.models.anthem.PositionType$Companion r0 = new com.apple.android.music.mediaapi.models.anthem.PositionType$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.anthem.PositionType.Companion = r0
            ai.m r0 = p020ai.m.PUBLICATION
            Rb.e r1 = new Rb.e
            r2 = 5
            r1.<init>(r2)
            ai.k r0 = p020ai.l.a(r0, r1)
            com.apple.android.music.mediaapi.models.anthem.PositionType.$cachedSerializer$delegate = r0
            return
    }

    private PositionType(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.position = r3
            return
    }

    private static final /* synthetic */ p044bk.c _init_$_anonymous_() {
            java.lang.String r0 = "com.apple.android.music.mediaapi.models.anthem.PositionType"
            com.apple.android.music.mediaapi.models.anthem.PositionType[] r1 = values()
            fk.y r0 = L0.a.k(r0, r1)
            return r0
    }

    public static /* synthetic */ p044bk.c a() {
            bk.c r0 = _init_$_anonymous_()
            return r0
    }

    public static final /* synthetic */ p020ai.k access$get$cachedSerializer$delegate$cp() {
            ai.k<bk.c<java.lang.Object>> r0 = com.apple.android.music.mediaapi.models.anthem.PositionType.$cachedSerializer$delegate
            return r0
    }

    public static p169hi.a<com.apple.android.music.mediaapi.models.anthem.PositionType> getEntries() {
            hi.a r0 = com.apple.android.music.mediaapi.models.anthem.PositionType.$ENTRIES
            return r0
    }

    public static com.apple.android.music.mediaapi.models.anthem.PositionType valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.mediaapi.models.anthem.PositionType> r0 = com.apple.android.music.mediaapi.models.anthem.PositionType.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.mediaapi.models.anthem.PositionType r1 = (com.apple.android.music.mediaapi.models.anthem.PositionType) r1
            return r1
    }

    public static com.apple.android.music.mediaapi.models.anthem.PositionType[] values() {
            com.apple.android.music.mediaapi.models.anthem.PositionType[] r0 = com.apple.android.music.mediaapi.models.anthem.PositionType.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.mediaapi.models.anthem.PositionType[] r0 = (com.apple.android.music.mediaapi.models.anthem.PositionType[]) r0
            return r0
    }

    public final int getPosition() {
            r0 = this;
            int r0 = r0.position
            return r0
    }
}
