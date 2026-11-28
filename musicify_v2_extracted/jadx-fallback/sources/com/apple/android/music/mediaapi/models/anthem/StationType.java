package com.apple.android.music.mediaapi.models.anthem;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\u0081\u0002\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0010B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0011"}, d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/StationType;", "", "typeId", "", "<init>", "(Ljava/lang/String;II)V", "getTypeId", "()I", "SongSeeded", "ArtistSeeded", "Format", "Editorial", "Streaming", "GracenoteGenre", "Siri", "User", "Companion", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final enum StationType extends java.lang.Enum<com.apple.android.music.mediaapi.models.anthem.StationType> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.mediaapi.models.anthem.StationType[] $VALUES = null;
    private static final p020ai.k<p044bk.c<java.lang.Object>> $cachedSerializer$delegate = null;
    public static final com.apple.android.music.mediaapi.models.anthem.StationType ArtistSeeded = null;
    public static final com.apple.android.music.mediaapi.models.anthem.StationType.Companion Companion = null;
    public static final com.apple.android.music.mediaapi.models.anthem.StationType Editorial = null;
    public static final com.apple.android.music.mediaapi.models.anthem.StationType Format = null;
    public static final com.apple.android.music.mediaapi.models.anthem.StationType GracenoteGenre = null;
    public static final com.apple.android.music.mediaapi.models.anthem.StationType Siri = null;
    public static final com.apple.android.music.mediaapi.models.anthem.StationType SongSeeded = null;
    public static final com.apple.android.music.mediaapi.models.anthem.StationType Streaming = null;
    public static final com.apple.android.music.mediaapi.models.anthem.StationType User = null;
    private final int typeId;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/StationType$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/anthem/StationType;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
                ai.k r0 = com.apple.android.music.mediaapi.models.anthem.StationType.access$get$cachedSerializer$delegate$cp()
                java.lang.Object r0 = r0.getValue()
                bk.c r0 = (p044bk.c) r0
                return r0
        }

        public final p044bk.c<com.apple.android.music.mediaapi.models.anthem.StationType> serializer() {
                r0 = this;
                bk.c r0 = r0.get$cachedSerializer()
                return r0
        }
    }

    private static final /* synthetic */ com.apple.android.music.mediaapi.models.anthem.StationType[] $values() {
            com.apple.android.music.mediaapi.models.anthem.StationType r0 = com.apple.android.music.mediaapi.models.anthem.StationType.SongSeeded
            com.apple.android.music.mediaapi.models.anthem.StationType r1 = com.apple.android.music.mediaapi.models.anthem.StationType.ArtistSeeded
            com.apple.android.music.mediaapi.models.anthem.StationType r2 = com.apple.android.music.mediaapi.models.anthem.StationType.Format
            com.apple.android.music.mediaapi.models.anthem.StationType r3 = com.apple.android.music.mediaapi.models.anthem.StationType.Editorial
            com.apple.android.music.mediaapi.models.anthem.StationType r4 = com.apple.android.music.mediaapi.models.anthem.StationType.Streaming
            com.apple.android.music.mediaapi.models.anthem.StationType r5 = com.apple.android.music.mediaapi.models.anthem.StationType.GracenoteGenre
            com.apple.android.music.mediaapi.models.anthem.StationType r6 = com.apple.android.music.mediaapi.models.anthem.StationType.Siri
            com.apple.android.music.mediaapi.models.anthem.StationType r7 = com.apple.android.music.mediaapi.models.anthem.StationType.User
            com.apple.android.music.mediaapi.models.anthem.StationType[] r0 = new com.apple.android.music.mediaapi.models.anthem.StationType[]{r0, r1, r2, r3, r4, r5, r6, r7}
            return r0
    }

    static {
            com.apple.android.music.mediaapi.models.anthem.StationType r0 = new com.apple.android.music.mediaapi.models.anthem.StationType
            java.lang.String r1 = "SongSeeded"
            r2 = 0
            r3 = 1
            r0.<init>(r1, r2, r3)
            com.apple.android.music.mediaapi.models.anthem.StationType.SongSeeded = r0
            com.apple.android.music.mediaapi.models.anthem.StationType r0 = new com.apple.android.music.mediaapi.models.anthem.StationType
            java.lang.String r1 = "ArtistSeeded"
            r2 = 2
            r0.<init>(r1, r3, r2)
            com.apple.android.music.mediaapi.models.anthem.StationType.ArtistSeeded = r0
            com.apple.android.music.mediaapi.models.anthem.StationType r0 = new com.apple.android.music.mediaapi.models.anthem.StationType
            java.lang.String r1 = "Format"
            r3 = 3
            r0.<init>(r1, r2, r3)
            com.apple.android.music.mediaapi.models.anthem.StationType.Format = r0
            com.apple.android.music.mediaapi.models.anthem.StationType r0 = new com.apple.android.music.mediaapi.models.anthem.StationType
            java.lang.String r1 = "Editorial"
            r2 = 4
            r0.<init>(r1, r3, r2)
            com.apple.android.music.mediaapi.models.anthem.StationType.Editorial = r0
            com.apple.android.music.mediaapi.models.anthem.StationType r0 = new com.apple.android.music.mediaapi.models.anthem.StationType
            java.lang.String r1 = "Streaming"
            r3 = 5
            r0.<init>(r1, r2, r3)
            com.apple.android.music.mediaapi.models.anthem.StationType.Streaming = r0
            com.apple.android.music.mediaapi.models.anthem.StationType r0 = new com.apple.android.music.mediaapi.models.anthem.StationType
            java.lang.String r1 = "GracenoteGenre"
            r2 = 6
            r0.<init>(r1, r3, r2)
            com.apple.android.music.mediaapi.models.anthem.StationType.GracenoteGenre = r0
            com.apple.android.music.mediaapi.models.anthem.StationType r0 = new com.apple.android.music.mediaapi.models.anthem.StationType
            java.lang.String r1 = "Siri"
            r3 = 7
            r0.<init>(r1, r2, r3)
            com.apple.android.music.mediaapi.models.anthem.StationType.Siri = r0
            com.apple.android.music.mediaapi.models.anthem.StationType r0 = new com.apple.android.music.mediaapi.models.anthem.StationType
            java.lang.String r1 = "User"
            r2 = 8
            r0.<init>(r1, r3, r2)
            com.apple.android.music.mediaapi.models.anthem.StationType.User = r0
            com.apple.android.music.mediaapi.models.anthem.StationType[] r0 = $values()
            com.apple.android.music.mediaapi.models.anthem.StationType.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.mediaapi.models.anthem.StationType.$ENTRIES = r0
            com.apple.android.music.mediaapi.models.anthem.StationType$Companion r0 = new com.apple.android.music.mediaapi.models.anthem.StationType$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.anthem.StationType.Companion = r0
            ai.m r0 = p020ai.m.PUBLICATION
            Rb.f r1 = new Rb.f
            r2 = 5
            r1.<init>(r2)
            ai.k r0 = p020ai.l.a(r0, r1)
            com.apple.android.music.mediaapi.models.anthem.StationType.$cachedSerializer$delegate = r0
            return
    }

    private StationType(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.typeId = r3
            return
    }

    private static final /* synthetic */ p044bk.c _init_$_anonymous_() {
            java.lang.String r0 = "com.apple.android.music.mediaapi.models.anthem.StationType"
            com.apple.android.music.mediaapi.models.anthem.StationType[] r1 = values()
            fk.y r0 = L0.a.k(r0, r1)
            return r0
    }

    public static /* synthetic */ p044bk.c a() {
            bk.c r0 = _init_$_anonymous_()
            return r0
    }

    public static final /* synthetic */ p020ai.k access$get$cachedSerializer$delegate$cp() {
            ai.k<bk.c<java.lang.Object>> r0 = com.apple.android.music.mediaapi.models.anthem.StationType.$cachedSerializer$delegate
            return r0
    }

    public static p169hi.a<com.apple.android.music.mediaapi.models.anthem.StationType> getEntries() {
            hi.a r0 = com.apple.android.music.mediaapi.models.anthem.StationType.$ENTRIES
            return r0
    }

    public static com.apple.android.music.mediaapi.models.anthem.StationType valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.mediaapi.models.anthem.StationType> r0 = com.apple.android.music.mediaapi.models.anthem.StationType.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.mediaapi.models.anthem.StationType r1 = (com.apple.android.music.mediaapi.models.anthem.StationType) r1
            return r1
    }

    public static com.apple.android.music.mediaapi.models.anthem.StationType[] values() {
            com.apple.android.music.mediaapi.models.anthem.StationType[] r0 = com.apple.android.music.mediaapi.models.anthem.StationType.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.mediaapi.models.anthem.StationType[] r0 = (com.apple.android.music.mediaapi.models.anthem.StationType[]) r0
            return r0
    }

    public final int getTypeId() {
            r0 = this;
            int r0 = r0.typeId
            return r0
    }
}
