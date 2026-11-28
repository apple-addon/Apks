package com.apple.android.music.storeapi.model.content;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b%\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00100\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010\"J\u0010\u00101\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u0010$J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u009e\u0001\u00103\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00104J\u0013\u00105\u001a\u00020\u00112\b\u00106\u001a\u0004\u0018\u000107HÖ\u0003J\t\u00108\u001a\u00020\u000fHÖ\u0001J\t\u00109\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\n\n\u0002\u0010%\u001a\u0004\b\u0010\u0010$R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0016¨\u0006:"}, d2 = {"Lcom/apple/android/music/storeapi/model/content/PlaylistItem;", "Lcom/apple/android/music/storeapi/model/content/ContentItem;", "id", "", "kind", "name", "url", "artwork", "Lcom/apple/android/music/storeapi/model/content/Artwork;", "curatorName", "playlistType", "description", "Lcom/apple/android/music/storeapi/model/content/Description;", "lastModifiedDate", "trackCount", "", "isChart", "", "libraryPlaylistId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/storeapi/model/content/Artwork;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/storeapi/model/content/Description;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getKind", "getName", "getUrl", "getArtwork", "()Lcom/apple/android/music/storeapi/model/content/Artwork;", "getCuratorName", "getPlaylistType", "getDescription", "()Lcom/apple/android/music/storeapi/model/content/Description;", "getLastModifiedDate", "getTrackCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getLibraryPlaylistId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/storeapi/model/content/Artwork;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/storeapi/model/content/Description;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/apple/android/music/storeapi/model/content/PlaylistItem;", "equals", "other", "", "hashCode", "toString", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlaylistItem extends com.apple.android.music.storeapi.model.content.ContentItem {
    private final com.apple.android.music.storeapi.model.content.Artwork artwork;
    private final java.lang.String curatorName;
    private final com.apple.android.music.storeapi.model.content.Description description;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final java.lang.String f50580id;
    private final java.lang.Boolean isChart;
    private final java.lang.String kind;
    private final java.lang.String lastModifiedDate;
    private final java.lang.String libraryPlaylistId;
    private final java.lang.String name;
    private final java.lang.String playlistType;
    private final java.lang.Integer trackCount;
    private final java.lang.String url;

    public PlaylistItem() {
            r15 = this;
            r13 = 4095(0xfff, float:5.738E-42)
            r14 = 0
            r1 = 0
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
            r12 = 0
            r0 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return
    }

    public PlaylistItem(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, com.apple.android.music.storeapi.model.content.Artwork r6, java.lang.String r7, java.lang.String r8, com.apple.android.music.storeapi.model.content.Description r9, java.lang.String r10, java.lang.Integer r11, java.lang.Boolean r12, java.lang.String r13) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.f50580id = r2
            r1.kind = r3
            r1.name = r4
            r1.url = r5
            r1.artwork = r6
            r1.curatorName = r7
            r1.playlistType = r8
            r1.description = r9
            r1.lastModifiedDate = r10
            r1.trackCount = r11
            r1.isChart = r12
            r1.libraryPlaylistId = r13
            return
    }

    public /* synthetic */ PlaylistItem(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, com.apple.android.music.storeapi.model.content.Artwork r6, java.lang.String r7, java.lang.String r8, com.apple.android.music.storeapi.model.content.Description r9, java.lang.String r10, java.lang.Integer r11, java.lang.Boolean r12, java.lang.String r13, int r14, kotlin.jvm.internal.C5263g r15) {
            r1 = this;
            r15 = r14 & 1
            r0 = 0
            if (r15 == 0) goto L6
            r2 = r0
        L6:
            r15 = r14 & 2
            if (r15 == 0) goto Lc
            java.lang.String r3 = "playlist"
        Lc:
            r15 = r14 & 4
            if (r15 == 0) goto L11
            r4 = r0
        L11:
            r15 = r14 & 8
            if (r15 == 0) goto L16
            r5 = r0
        L16:
            r15 = r14 & 16
            if (r15 == 0) goto L1b
            r6 = r0
        L1b:
            r15 = r14 & 32
            if (r15 == 0) goto L20
            r7 = r0
        L20:
            r15 = r14 & 64
            if (r15 == 0) goto L25
            r8 = r0
        L25:
            r15 = r14 & 128(0x80, float:1.8E-43)
            if (r15 == 0) goto L2a
            r9 = r0
        L2a:
            r15 = r14 & 256(0x100, float:3.59E-43)
            if (r15 == 0) goto L2f
            r10 = r0
        L2f:
            r15 = r14 & 512(0x200, float:7.17E-43)
            if (r15 == 0) goto L34
            r11 = r0
        L34:
            r15 = r14 & 1024(0x400, float:1.435E-42)
            if (r15 == 0) goto L39
            r12 = r0
        L39:
            r14 = r14 & 2048(0x800, float:2.87E-42)
            if (r14 == 0) goto L3e
            r13 = r0
        L3e:
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.content.PlaylistItem copy$default(com.apple.android.music.storeapi.model.content.PlaylistItem r0, java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, com.apple.android.music.storeapi.model.content.Artwork r5, java.lang.String r6, java.lang.String r7, com.apple.android.music.storeapi.model.content.Description r8, java.lang.String r9, java.lang.Integer r10, java.lang.Boolean r11, java.lang.String r12, int r13, java.lang.Object r14) {
            r14 = r13 & 1
            if (r14 == 0) goto L6
            java.lang.String r1 = r0.f50580id
        L6:
            r14 = r13 & 2
            if (r14 == 0) goto Lc
            java.lang.String r2 = r0.kind
        Lc:
            r14 = r13 & 4
            if (r14 == 0) goto L12
            java.lang.String r3 = r0.name
        L12:
            r14 = r13 & 8
            if (r14 == 0) goto L18
            java.lang.String r4 = r0.url
        L18:
            r14 = r13 & 16
            if (r14 == 0) goto L1e
            com.apple.android.music.storeapi.model.content.Artwork r5 = r0.artwork
        L1e:
            r14 = r13 & 32
            if (r14 == 0) goto L24
            java.lang.String r6 = r0.curatorName
        L24:
            r14 = r13 & 64
            if (r14 == 0) goto L2a
            java.lang.String r7 = r0.playlistType
        L2a:
            r14 = r13 & 128(0x80, float:1.8E-43)
            if (r14 == 0) goto L30
            com.apple.android.music.storeapi.model.content.Description r8 = r0.description
        L30:
            r14 = r13 & 256(0x100, float:3.59E-43)
            if (r14 == 0) goto L36
            java.lang.String r9 = r0.lastModifiedDate
        L36:
            r14 = r13 & 512(0x200, float:7.17E-43)
            if (r14 == 0) goto L3c
            java.lang.Integer r10 = r0.trackCount
        L3c:
            r14 = r13 & 1024(0x400, float:1.435E-42)
            if (r14 == 0) goto L42
            java.lang.Boolean r11 = r0.isChart
        L42:
            r13 = r13 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L48
            java.lang.String r12 = r0.libraryPlaylistId
        L48:
            r13 = r11
            r14 = r12
            r11 = r9
            r12 = r10
            r9 = r7
            r10 = r8
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
            r2 = r0
            com.apple.android.music.storeapi.model.content.PlaylistItem r0 = r2.copy(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return r0
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.f50580id
            return r0
    }

    public final java.lang.Integer component10() {
            r0 = this;
            java.lang.Integer r0 = r0.trackCount
            return r0
    }

    public final java.lang.Boolean component11() {
            r0 = this;
            java.lang.Boolean r0 = r0.isChart
            return r0
    }

    public final java.lang.String component12() {
            r0 = this;
            java.lang.String r0 = r0.libraryPlaylistId
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.kind
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.name
            return r0
    }

    public final java.lang.String component4() {
            r0 = this;
            java.lang.String r0 = r0.url
            return r0
    }

    public final com.apple.android.music.storeapi.model.content.Artwork component5() {
            r0 = this;
            com.apple.android.music.storeapi.model.content.Artwork r0 = r0.artwork
            return r0
    }

    public final java.lang.String component6() {
            r0 = this;
            java.lang.String r0 = r0.curatorName
            return r0
    }

    public final java.lang.String component7() {
            r0 = this;
            java.lang.String r0 = r0.playlistType
            return r0
    }

    public final com.apple.android.music.storeapi.model.content.Description component8() {
            r0 = this;
            com.apple.android.music.storeapi.model.content.Description r0 = r0.description
            return r0
    }

    public final java.lang.String component9() {
            r0 = this;
            java.lang.String r0 = r0.lastModifiedDate
            return r0
    }

    public final com.apple.android.music.storeapi.model.content.PlaylistItem copy(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, com.apple.android.music.storeapi.model.content.Artwork r5, java.lang.String r6, java.lang.String r7, com.apple.android.music.storeapi.model.content.Description r8, java.lang.String r9, java.lang.Integer r10, java.lang.Boolean r11, java.lang.String r12) {
            r0 = this;
            com.apple.android.music.storeapi.model.content.PlaylistItem r0 = new com.apple.android.music.storeapi.model.content.PlaylistItem
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.content.PlaylistItem
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.content.PlaylistItem r5 = (com.apple.android.music.storeapi.model.content.PlaylistItem) r5
            java.lang.String r1 = r4.f50580id
            java.lang.String r3 = r5.f50580id
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.kind
            java.lang.String r3 = r5.kind
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.name
            java.lang.String r3 = r5.name
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r1 = r4.url
            java.lang.String r3 = r5.url
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            com.apple.android.music.storeapi.model.content.Artwork r1 = r4.artwork
            com.apple.android.music.storeapi.model.content.Artwork r3 = r5.artwork
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            java.lang.String r1 = r4.curatorName
            java.lang.String r3 = r5.curatorName
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L4e
            return r2
        L4e:
            java.lang.String r1 = r4.playlistType
            java.lang.String r3 = r5.playlistType
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L59
            return r2
        L59:
            com.apple.android.music.storeapi.model.content.Description r1 = r4.description
            com.apple.android.music.storeapi.model.content.Description r3 = r5.description
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L64
            return r2
        L64:
            java.lang.String r1 = r4.lastModifiedDate
            java.lang.String r3 = r5.lastModifiedDate
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L6f
            return r2
        L6f:
            java.lang.Integer r1 = r4.trackCount
            java.lang.Integer r3 = r5.trackCount
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L7a
            return r2
        L7a:
            java.lang.Boolean r1 = r4.isChart
            java.lang.Boolean r3 = r5.isChart
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L85
            return r2
        L85:
            java.lang.String r4 = r4.libraryPlaylistId
            java.lang.String r5 = r5.libraryPlaylistId
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L90
            return r2
        L90:
            return r0
    }

    @Override // com.apple.android.music.storeapi.model.content.ContentItem
    public com.apple.android.music.storeapi.model.content.Artwork getArtwork() {
            r0 = this;
            com.apple.android.music.storeapi.model.content.Artwork r0 = r0.artwork
            return r0
    }

    public final java.lang.String getCuratorName() {
            r0 = this;
            java.lang.String r0 = r0.curatorName
            return r0
    }

    public final com.apple.android.music.storeapi.model.content.Description getDescription() {
            r0 = this;
            com.apple.android.music.storeapi.model.content.Description r0 = r0.description
            return r0
    }

    @Override // com.apple.android.music.storeapi.model.content.ContentItem
    public java.lang.String getId() {
            r0 = this;
            java.lang.String r0 = r0.f50580id
            return r0
    }

    @Override // com.apple.android.music.storeapi.model.content.ContentItem
    public java.lang.String getKind() {
            r0 = this;
            java.lang.String r0 = r0.kind
            return r0
    }

    public final java.lang.String getLastModifiedDate() {
            r0 = this;
            java.lang.String r0 = r0.lastModifiedDate
            return r0
    }

    public final java.lang.String getLibraryPlaylistId() {
            r0 = this;
            java.lang.String r0 = r0.libraryPlaylistId
            return r0
    }

    @Override // com.apple.android.music.storeapi.model.content.ContentItem
    public java.lang.String getName() {
            r0 = this;
            java.lang.String r0 = r0.name
            return r0
    }

    public final java.lang.String getPlaylistType() {
            r0 = this;
            java.lang.String r0 = r0.playlistType
            return r0
    }

    public final java.lang.Integer getTrackCount() {
            r0 = this;
            java.lang.Integer r0 = r0.trackCount
            return r0
    }

    @Override // com.apple.android.music.storeapi.model.content.ContentItem
    public java.lang.String getUrl() {
            r0 = this;
            java.lang.String r0 = r0.url
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f50580id
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.lang.String r2 = r3.kind
            if (r2 != 0) goto L13
            r2 = r1
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.name
            if (r2 != 0) goto L20
            r2 = r1
            goto L24
        L20:
            int r2 = r2.hashCode()
        L24:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.url
            if (r2 != 0) goto L2d
            r2 = r1
            goto L31
        L2d:
            int r2 = r2.hashCode()
        L31:
            int r0 = r0 + r2
            int r0 = r0 * 31
            com.apple.android.music.storeapi.model.content.Artwork r2 = r3.artwork
            if (r2 != 0) goto L3a
            r2 = r1
            goto L3e
        L3a:
            int r2 = r2.hashCode()
        L3e:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.curatorName
            if (r2 != 0) goto L47
            r2 = r1
            goto L4b
        L47:
            int r2 = r2.hashCode()
        L4b:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.playlistType
            if (r2 != 0) goto L54
            r2 = r1
            goto L58
        L54:
            int r2 = r2.hashCode()
        L58:
            int r0 = r0 + r2
            int r0 = r0 * 31
            com.apple.android.music.storeapi.model.content.Description r2 = r3.description
            if (r2 != 0) goto L61
            r2 = r1
            goto L65
        L61:
            int r2 = r2.hashCode()
        L65:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.lastModifiedDate
            if (r2 != 0) goto L6e
            r2 = r1
            goto L72
        L6e:
            int r2 = r2.hashCode()
        L72:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Integer r2 = r3.trackCount
            if (r2 != 0) goto L7b
            r2 = r1
            goto L7f
        L7b:
            int r2 = r2.hashCode()
        L7f:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Boolean r2 = r3.isChart
            if (r2 != 0) goto L88
            r2 = r1
            goto L8c
        L88:
            int r2 = r2.hashCode()
        L8c:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r3 = r3.libraryPlaylistId
            if (r3 != 0) goto L94
            goto L98
        L94:
            int r1 = r3.hashCode()
        L98:
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.Boolean isChart() {
            r0 = this;
            java.lang.Boolean r0 = r0.isChart
            return r0
    }

    public java.lang.String toString() {
            r14 = this;
            java.lang.String r0 = r14.f50580id
            java.lang.String r1 = r14.kind
            java.lang.String r2 = r14.name
            java.lang.String r3 = r14.url
            com.apple.android.music.storeapi.model.content.Artwork r4 = r14.artwork
            java.lang.String r5 = r14.curatorName
            java.lang.String r6 = r14.playlistType
            com.apple.android.music.storeapi.model.content.Description r7 = r14.description
            java.lang.String r8 = r14.lastModifiedDate
            java.lang.Integer r9 = r14.trackCount
            java.lang.Boolean r10 = r14.isChart
            java.lang.String r14 = r14.libraryPlaylistId
            java.lang.String r11 = "PlaylistItem(id="
            java.lang.String r12 = ", kind="
            java.lang.String r13 = ", name="
            java.lang.StringBuilder r0 = A6.m.b(r11, r0, r12, r1, r13)
            java.lang.String r1 = ", url="
            java.lang.String r11 = ", artwork="
            G4.A.c(r0, r2, r1, r3, r11)
            r0.append(r4)
            java.lang.String r1 = ", curatorName="
            r0.append(r1)
            r0.append(r5)
            java.lang.String r1 = ", playlistType="
            r0.append(r1)
            r0.append(r6)
            java.lang.String r1 = ", description="
            r0.append(r1)
            r0.append(r7)
            java.lang.String r1 = ", lastModifiedDate="
            r0.append(r1)
            r0.append(r8)
            java.lang.String r1 = ", trackCount="
            r0.append(r1)
            r0.append(r9)
            java.lang.String r1 = ", isChart="
            r0.append(r1)
            r0.append(r10)
            java.lang.String r1 = ", libraryPlaylistId="
            r0.append(r1)
            r0.append(r14)
            java.lang.String r14 = ")"
            r0.append(r14)
            java.lang.String r14 = r0.toString()
            return r14
    }
}
