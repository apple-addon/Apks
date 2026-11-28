package com.apple.android.music.data.storeplatform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0012\b\u0087\u0081\u0002\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0013"}, d2 = {"Lcom/apple/android/music/data/storeplatform/ProfileKind;", "", "<init>", "(Ljava/lang/String;I)V", "KIND_ALBUM", "KIND_ARTIST", "KIND_BRAND", "KIND_ITUNES_BRAND", "KIND_MUSICVIDEO", "KIND_PLAYLIST", "KIND_RADIO_STATION", "KIND_SONG", "KIND_UPLOADED_VIDEO", "KIND_UPLOADED_AUDIO", "KIND_STATION", "KIND_ML_GENRE", "KIND_ML_COMPOSER", "KIND_ML_COMPILATIONS", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final enum ProfileKind extends java.lang.Enum<com.apple.android.music.data.storeplatform.ProfileKind> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.data.storeplatform.ProfileKind[] $VALUES = null;
    private static final p020ai.k<p044bk.c<java.lang.Object>> $cachedSerializer$delegate = null;
    public static final com.apple.android.music.data.storeplatform.ProfileKind.Companion Companion = null;
    public static final com.apple.android.music.data.storeplatform.ProfileKind KIND_ALBUM = null;
    public static final com.apple.android.music.data.storeplatform.ProfileKind KIND_ARTIST = null;
    public static final com.apple.android.music.data.storeplatform.ProfileKind KIND_BRAND = null;
    public static final com.apple.android.music.data.storeplatform.ProfileKind KIND_ITUNES_BRAND = null;
    public static final com.apple.android.music.data.storeplatform.ProfileKind KIND_ML_COMPILATIONS = null;
    public static final com.apple.android.music.data.storeplatform.ProfileKind KIND_ML_COMPOSER = null;
    public static final com.apple.android.music.data.storeplatform.ProfileKind KIND_ML_GENRE = null;
    public static final com.apple.android.music.data.storeplatform.ProfileKind KIND_MUSICVIDEO = null;
    public static final com.apple.android.music.data.storeplatform.ProfileKind KIND_PLAYLIST = null;
    public static final com.apple.android.music.data.storeplatform.ProfileKind KIND_RADIO_STATION = null;
    public static final com.apple.android.music.data.storeplatform.ProfileKind KIND_SONG = null;
    public static final com.apple.android.music.data.storeplatform.ProfileKind KIND_STATION = null;
    public static final com.apple.android.music.data.storeplatform.ProfileKind KIND_UPLOADED_AUDIO = null;
    public static final com.apple.android.music.data.storeplatform.ProfileKind KIND_UPLOADED_VIDEO = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/data/storeplatform/ProfileKind$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/data/storeplatform/ProfileKind;", "serializer", "()Lbk/c;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
                ai.k r0 = com.apple.android.music.data.storeplatform.ProfileKind.access$get$cachedSerializer$delegate$cp()
                java.lang.Object r0 = r0.getValue()
                bk.c r0 = (p044bk.c) r0
                return r0
        }

        public final p044bk.c<com.apple.android.music.data.storeplatform.ProfileKind> serializer() {
                r0 = this;
                bk.c r0 = r0.get$cachedSerializer()
                return r0
        }
    }

    private static final /* synthetic */ com.apple.android.music.data.storeplatform.ProfileKind[] $values() {
            com.apple.android.music.data.storeplatform.ProfileKind r0 = com.apple.android.music.data.storeplatform.ProfileKind.KIND_ALBUM
            com.apple.android.music.data.storeplatform.ProfileKind r1 = com.apple.android.music.data.storeplatform.ProfileKind.KIND_ARTIST
            com.apple.android.music.data.storeplatform.ProfileKind r2 = com.apple.android.music.data.storeplatform.ProfileKind.KIND_BRAND
            com.apple.android.music.data.storeplatform.ProfileKind r3 = com.apple.android.music.data.storeplatform.ProfileKind.KIND_ITUNES_BRAND
            com.apple.android.music.data.storeplatform.ProfileKind r4 = com.apple.android.music.data.storeplatform.ProfileKind.KIND_MUSICVIDEO
            com.apple.android.music.data.storeplatform.ProfileKind r5 = com.apple.android.music.data.storeplatform.ProfileKind.KIND_PLAYLIST
            com.apple.android.music.data.storeplatform.ProfileKind r6 = com.apple.android.music.data.storeplatform.ProfileKind.KIND_RADIO_STATION
            com.apple.android.music.data.storeplatform.ProfileKind r7 = com.apple.android.music.data.storeplatform.ProfileKind.KIND_SONG
            com.apple.android.music.data.storeplatform.ProfileKind r8 = com.apple.android.music.data.storeplatform.ProfileKind.KIND_UPLOADED_VIDEO
            com.apple.android.music.data.storeplatform.ProfileKind r9 = com.apple.android.music.data.storeplatform.ProfileKind.KIND_UPLOADED_AUDIO
            com.apple.android.music.data.storeplatform.ProfileKind r10 = com.apple.android.music.data.storeplatform.ProfileKind.KIND_STATION
            com.apple.android.music.data.storeplatform.ProfileKind r11 = com.apple.android.music.data.storeplatform.ProfileKind.KIND_ML_GENRE
            com.apple.android.music.data.storeplatform.ProfileKind r12 = com.apple.android.music.data.storeplatform.ProfileKind.KIND_ML_COMPOSER
            com.apple.android.music.data.storeplatform.ProfileKind r13 = com.apple.android.music.data.storeplatform.ProfileKind.KIND_ML_COMPILATIONS
            com.apple.android.music.data.storeplatform.ProfileKind[] r0 = new com.apple.android.music.data.storeplatform.ProfileKind[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13}
            return r0
    }

    static {
            com.apple.android.music.data.storeplatform.ProfileKind r0 = new com.apple.android.music.data.storeplatform.ProfileKind
            java.lang.String r1 = "KIND_ALBUM"
            r2 = 0
            r0.<init>(r1, r2)
            com.apple.android.music.data.storeplatform.ProfileKind.KIND_ALBUM = r0
            com.apple.android.music.data.storeplatform.ProfileKind r0 = new com.apple.android.music.data.storeplatform.ProfileKind
            java.lang.String r1 = "KIND_ARTIST"
            r2 = 1
            r0.<init>(r1, r2)
            com.apple.android.music.data.storeplatform.ProfileKind.KIND_ARTIST = r0
            com.apple.android.music.data.storeplatform.ProfileKind r0 = new com.apple.android.music.data.storeplatform.ProfileKind
            java.lang.String r1 = "KIND_BRAND"
            r2 = 2
            r0.<init>(r1, r2)
            com.apple.android.music.data.storeplatform.ProfileKind.KIND_BRAND = r0
            com.apple.android.music.data.storeplatform.ProfileKind r0 = new com.apple.android.music.data.storeplatform.ProfileKind
            java.lang.String r1 = "KIND_ITUNES_BRAND"
            r2 = 3
            r0.<init>(r1, r2)
            com.apple.android.music.data.storeplatform.ProfileKind.KIND_ITUNES_BRAND = r0
            com.apple.android.music.data.storeplatform.ProfileKind r0 = new com.apple.android.music.data.storeplatform.ProfileKind
            java.lang.String r1 = "KIND_MUSICVIDEO"
            r2 = 4
            r0.<init>(r1, r2)
            com.apple.android.music.data.storeplatform.ProfileKind.KIND_MUSICVIDEO = r0
            com.apple.android.music.data.storeplatform.ProfileKind r0 = new com.apple.android.music.data.storeplatform.ProfileKind
            java.lang.String r1 = "KIND_PLAYLIST"
            r2 = 5
            r0.<init>(r1, r2)
            com.apple.android.music.data.storeplatform.ProfileKind.KIND_PLAYLIST = r0
            com.apple.android.music.data.storeplatform.ProfileKind r0 = new com.apple.android.music.data.storeplatform.ProfileKind
            java.lang.String r1 = "KIND_RADIO_STATION"
            r2 = 6
            r0.<init>(r1, r2)
            com.apple.android.music.data.storeplatform.ProfileKind.KIND_RADIO_STATION = r0
            com.apple.android.music.data.storeplatform.ProfileKind r0 = new com.apple.android.music.data.storeplatform.ProfileKind
            java.lang.String r1 = "KIND_SONG"
            r2 = 7
            r0.<init>(r1, r2)
            com.apple.android.music.data.storeplatform.ProfileKind.KIND_SONG = r0
            com.apple.android.music.data.storeplatform.ProfileKind r0 = new com.apple.android.music.data.storeplatform.ProfileKind
            java.lang.String r1 = "KIND_UPLOADED_VIDEO"
            r2 = 8
            r0.<init>(r1, r2)
            com.apple.android.music.data.storeplatform.ProfileKind.KIND_UPLOADED_VIDEO = r0
            com.apple.android.music.data.storeplatform.ProfileKind r0 = new com.apple.android.music.data.storeplatform.ProfileKind
            java.lang.String r1 = "KIND_UPLOADED_AUDIO"
            r2 = 9
            r0.<init>(r1, r2)
            com.apple.android.music.data.storeplatform.ProfileKind.KIND_UPLOADED_AUDIO = r0
            com.apple.android.music.data.storeplatform.ProfileKind r0 = new com.apple.android.music.data.storeplatform.ProfileKind
            java.lang.String r1 = "KIND_STATION"
            r2 = 10
            r0.<init>(r1, r2)
            com.apple.android.music.data.storeplatform.ProfileKind.KIND_STATION = r0
            com.apple.android.music.data.storeplatform.ProfileKind r0 = new com.apple.android.music.data.storeplatform.ProfileKind
            java.lang.String r1 = "KIND_ML_GENRE"
            r2 = 11
            r0.<init>(r1, r2)
            com.apple.android.music.data.storeplatform.ProfileKind.KIND_ML_GENRE = r0
            com.apple.android.music.data.storeplatform.ProfileKind r0 = new com.apple.android.music.data.storeplatform.ProfileKind
            java.lang.String r1 = "KIND_ML_COMPOSER"
            r2 = 12
            r0.<init>(r1, r2)
            com.apple.android.music.data.storeplatform.ProfileKind.KIND_ML_COMPOSER = r0
            com.apple.android.music.data.storeplatform.ProfileKind r0 = new com.apple.android.music.data.storeplatform.ProfileKind
            java.lang.String r1 = "KIND_ML_COMPILATIONS"
            r2 = 13
            r0.<init>(r1, r2)
            com.apple.android.music.data.storeplatform.ProfileKind.KIND_ML_COMPILATIONS = r0
            com.apple.android.music.data.storeplatform.ProfileKind[] r0 = $values()
            com.apple.android.music.data.storeplatform.ProfileKind.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.data.storeplatform.ProfileKind.$ENTRIES = r0
            com.apple.android.music.data.storeplatform.ProfileKind$Companion r0 = new com.apple.android.music.data.storeplatform.ProfileKind$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.data.storeplatform.ProfileKind.Companion = r0
            ai.m r0 = p020ai.m.PUBLICATION
            Sa.F r1 = new Sa.F
            r2 = 5
            r1.<init>(r2)
            ai.k r0 = p020ai.l.a(r0, r1)
            com.apple.android.music.data.storeplatform.ProfileKind.$cachedSerializer$delegate = r0
            return
    }

    private ProfileKind(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    private static final /* synthetic */ p044bk.c _init_$_anonymous_() {
            com.apple.android.music.data.storeplatform.ProfileKind[] r0 = values()
            java.lang.String r11 = "station"
            r12 = 0
            java.lang.String r1 = "album"
            java.lang.String r2 = "artist"
            java.lang.String r3 = "brand"
            java.lang.String r4 = "iTunesBrand"
            java.lang.String r5 = "musicVideo"
            java.lang.String r6 = "playlist"
            java.lang.String r7 = "radioStation"
            java.lang.String r8 = "song"
            java.lang.String r9 = "uploadedVideo"
            java.lang.String r10 = "uploadedAudio"
            r13 = 0
            r14 = 0
            java.lang.String[] r1 = new java.lang.String[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14}
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r15 = 0
            java.lang.annotation.Annotation[][] r2 = new java.lang.annotation.Annotation[][]{r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15}
            java.lang.String r3 = "com.apple.android.music.data.storeplatform.ProfileKind"
            fk.y r0 = L0.a.j(r3, r0, r1, r2)
            return r0
    }

    public static /* synthetic */ p044bk.c a() {
            bk.c r0 = _init_$_anonymous_()
            return r0
    }

    public static final /* synthetic */ p020ai.k access$get$cachedSerializer$delegate$cp() {
            ai.k<bk.c<java.lang.Object>> r0 = com.apple.android.music.data.storeplatform.ProfileKind.$cachedSerializer$delegate
            return r0
    }

    public static p169hi.a<com.apple.android.music.data.storeplatform.ProfileKind> getEntries() {
            hi.a r0 = com.apple.android.music.data.storeplatform.ProfileKind.$ENTRIES
            return r0
    }

    public static com.apple.android.music.data.storeplatform.ProfileKind valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.data.storeplatform.ProfileKind> r0 = com.apple.android.music.data.storeplatform.ProfileKind.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.data.storeplatform.ProfileKind r1 = (com.apple.android.music.data.storeplatform.ProfileKind) r1
            return r1
    }

    public static com.apple.android.music.data.storeplatform.ProfileKind[] values() {
            com.apple.android.music.data.storeplatform.ProfileKind[] r0 = com.apple.android.music.data.storeplatform.ProfileKind.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.data.storeplatform.ProfileKind[] r0 = (com.apple.android.music.data.storeplatform.ProfileKind[]) r0
            return r0
    }
}
