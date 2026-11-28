package com.apple.android.music.mediaapi.models;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ.\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003J0\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0002R*\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;", "", "itemId", "", "itemType", "containerId", "containerType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "data", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getData$annotations", "()V", "getData", "()Ljava/util/List;", "setData", "(Ljava/util/List;)V", "addData", "", "generateEntry", "Companion", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h(with = com.apple.android.music.mediaapi.models.AutoPlayRequestBodySerializer.class)
public final class AutoPlayRequestBody {
    public static final com.apple.android.music.mediaapi.models.AutoPlayRequestBody.Companion Companion = null;
    private java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> data;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/AutoPlayRequestBody;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.AutoPlayRequestBody> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.AutoPlayRequestBodySerializer r0 = com.apple.android.music.mediaapi.models.AutoPlayRequestBodySerializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.AutoPlayRequestBody$Companion r0 = new com.apple.android.music.mediaapi.models.AutoPlayRequestBody$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.AutoPlayRequestBody.Companion = r0
            return
    }

    public AutoPlayRequestBody(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5) {
            r1 = this;
            java.lang.String r0 = "itemId"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "itemType"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.data = r0
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r1.generateEntry(r2, r3, r4, r5)
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = new com.apple.android.music.mediaapi.models.MediaEntity[]{r2}
            java.util.ArrayList r2 = p042bi.o.v(r2)
            r1.data = r2
            return
    }

    public /* synthetic */ AutoPlayRequestBody(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, int r6, kotlin.jvm.internal.C5263g r7) {
            r1 = this;
            r7 = r6 & 4
            r0 = 0
            if (r7 == 0) goto L6
            r4 = r0
        L6:
            r6 = r6 & 8
            if (r6 == 0) goto Lb
            r5 = r0
        Lb:
            r1.<init>(r2, r3, r4, r5)
            return
    }

    public static /* synthetic */ void addData$default(com.apple.android.music.mediaapi.models.AutoPlayRequestBody r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, int r6, java.lang.Object r7) {
            r7 = r6 & 4
            r0 = 0
            if (r7 == 0) goto L6
            r4 = r0
        L6:
            r6 = r6 & 8
            if (r6 == 0) goto Lb
            r5 = r0
        Lb:
            r1.addData(r2, r3, r4, r5)
            return
    }

    private final com.apple.android.music.mediaapi.models.MediaEntity generateEntry(java.lang.String r31, java.lang.String r32, java.lang.String r33, java.lang.String r34) {
            r30 = this;
            r0 = r31
            r1 = r32
            r2 = r33
            r3 = r34
            com.apple.android.music.mediaapi.models.Type r4 = com.apple.android.music.mediaapi.models.Type.LIBRARY_SONGS
            java.lang.String r4 = r4.getType()
            boolean r4 = kotlin.jvm.internal.l.c(r1, r4)
            if (r4 == 0) goto L1a
            com.apple.android.music.mediaapi.models.LibrarySong r1 = new com.apple.android.music.mediaapi.models.LibrarySong
            r1.<init>(r0)
            goto L31
        L1a:
            com.apple.android.music.mediaapi.models.Type r4 = com.apple.android.music.mediaapi.models.Type.MUSIC_VIDEOS
            java.lang.String r4 = r4.getType()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r4)
            if (r1 == 0) goto L2c
            com.apple.android.music.mediaapi.models.MusicVideo r1 = new com.apple.android.music.mediaapi.models.MusicVideo
            r1.<init>(r0)
            goto L31
        L2c:
            com.apple.android.music.mediaapi.models.Song r1 = new com.apple.android.music.mediaapi.models.Song
            r1.<init>(r0)
        L31:
            if (r2 == 0) goto L14f
            int r0 = r2.length()
            if (r0 != 0) goto L3b
            goto L14f
        L3b:
            if (r3 == 0) goto L14f
            int r0 = r3.length()
            if (r0 != 0) goto L45
            goto L14f
        L45:
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.PLAYLISTS
            java.lang.String r0 = r0.getType()
            boolean r0 = kotlin.jvm.internal.l.c(r3, r0)
            if (r0 == 0) goto L87
            com.apple.android.music.mediaapi.models.internals.Meta r0 = new com.apple.android.music.mediaapi.models.internals.Meta
            com.apple.android.music.mediaapi.models.Playlist r15 = new com.apple.android.music.mediaapi.models.Playlist
            r15.<init>(r2)
            r28 = 33550335(0x1ffefff, float:9.4016584E-38)
            r29 = 0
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
            r13 = 0
            r14 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29)
            goto L14c
        L87:
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.LIBRARY_PLAYLISTS
            java.lang.String r0 = r0.getType()
            boolean r0 = kotlin.jvm.internal.l.c(r3, r0)
            if (r0 == 0) goto Lc9
            com.apple.android.music.mediaapi.models.internals.Meta r0 = new com.apple.android.music.mediaapi.models.internals.Meta
            com.apple.android.music.mediaapi.models.LibraryPlaylist r15 = new com.apple.android.music.mediaapi.models.LibraryPlaylist
            r15.<init>(r2)
            r28 = 33550335(0x1ffefff, float:9.4016584E-38)
            r29 = 0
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
            r13 = 0
            r14 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29)
            goto L14c
        Lc9:
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.ALBUMS
            java.lang.String r0 = r0.getType()
            boolean r0 = kotlin.jvm.internal.l.c(r3, r0)
            if (r0 == 0) goto L10a
            com.apple.android.music.mediaapi.models.internals.Meta r0 = new com.apple.android.music.mediaapi.models.internals.Meta
            com.apple.android.music.mediaapi.models.Album r15 = new com.apple.android.music.mediaapi.models.Album
            r15.<init>(r2)
            r28 = 33550335(0x1ffefff, float:9.4016584E-38)
            r29 = 0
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
            r13 = 0
            r14 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29)
            goto L14c
        L10a:
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.LIBRARY_ALBUM
            java.lang.String r0 = r0.getType()
            boolean r0 = kotlin.jvm.internal.l.c(r3, r0)
            if (r0 == 0) goto L14b
            com.apple.android.music.mediaapi.models.internals.Meta r0 = new com.apple.android.music.mediaapi.models.internals.Meta
            com.apple.android.music.mediaapi.models.LibraryAlbum r15 = new com.apple.android.music.mediaapi.models.LibraryAlbum
            r15.<init>(r2)
            r28 = 33550335(0x1ffefff, float:9.4016584E-38)
            r29 = 0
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
            r13 = 0
            r14 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29)
            goto L14c
        L14b:
            r0 = 0
        L14c:
            r1.setMeta(r0)
        L14f:
            return r1
    }

    public static /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity generateEntry$default(com.apple.android.music.mediaapi.models.AutoPlayRequestBody r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, int r6, java.lang.Object r7) {
            r7 = r6 & 4
            r0 = 0
            if (r7 == 0) goto L6
            r4 = r0
        L6:
            r6 = r6 & 8
            if (r6 == 0) goto Lb
            r5 = r0
        Lb:
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.generateEntry(r2, r3, r4, r5)
            return r1
    }

    public static /* synthetic */ void getData$annotations() {
            return
    }

    public final void addData(java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6) {
            r2 = this;
            java.lang.String r0 = "itemId"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "itemType"
            kotlin.jvm.internal.l.g(r4, r0)
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r2.data
            int r0 = r0.size()
            r1 = 10
            if (r0 >= r1) goto L1d
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r2.data
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r2.generateEntry(r3, r4, r5, r6)
            r0.add(r2)
        L1d:
            return
    }

    public final java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> getData() {
            r0 = this;
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r0.data
            return r0
    }

    public final void setData(java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.data = r2
            return
    }
}
