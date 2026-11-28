package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u0000 72\u00020\u0001:\u000287BG\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rBS\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\f\u0010\u0011J'\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u001cJR\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b&\u0010\u001cJ\u0010\u0010'\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010,\u001a\u00020+2\b\u0010*\u001a\u0004\u0018\u00010)HÖ\u0003¢\u0006\u0004\b,\u0010-R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010.\u001a\u0004\b/\u0010\u001cR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00100\u001a\u0004\b1\u0010\u001eR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u00102\u001a\u0004\b3\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u00104\u001a\u0004\b5\u0010\"R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010.\u001a\u0004\b6\u0010\u001c¨\u00069"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/MovieClip;", "Ljava/io/Serializable;", "", "title", "Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "previewArtwork", "", "Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;", "clipAssets", "", "durationInMilliseconds", "hlsUrl", "<init>", "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Artwork;[Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;Ljava/lang/Integer;Ljava/lang/String;)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Artwork;[Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;Ljava/lang/Integer;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/MovieClip;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "component3", "()[Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;", "component4", "()Ljava/lang/Integer;", "component5", "copy", "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Artwork;[Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;Ljava/lang/Integer;Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/MovieClip;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "getPreviewArtwork", "[Lcom/apple/android/music/mediaapi/models/internals/ClipAsset;", "getClipAssets", "Ljava/lang/Integer;", "getDurationInMilliseconds", "getHlsUrl", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class MovieClip implements java.io.Serializable {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final com.apple.android.music.mediaapi.models.internals.MovieClip.Companion Companion = null;
    private final com.apple.android.music.mediaapi.models.internals.ClipAsset[] clipAssets;
    private final java.lang.Integer durationInMilliseconds;
    private final java.lang.String hlsUrl;
    private final com.apple.android.music.mediaapi.models.internals.Artwork previewArtwork;
    private final java.lang.String title;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/MovieClip$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/MovieClip;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.internals.MovieClip> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.internals.MovieClip$$serializer r0 = com.apple.android.music.mediaapi.models.internals.MovieClip$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.internals.MovieClip$Companion r0 = new com.apple.android.music.mediaapi.models.internals.MovieClip$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.internals.MovieClip.Companion = r0
            fk.i0 r0 = new fk.i0
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.mediaapi.models.internals.ClipAsset> r3 = com.apple.android.music.mediaapi.models.internals.ClipAsset.class
            vi.d r2 = r2.b(r3)
            com.apple.android.music.mediaapi.models.internals.ClipAsset$$serializer r3 = com.apple.android.music.mediaapi.models.internals.ClipAsset$$serializer.INSTANCE
            r0.<init>(r2, r3)
            r2 = 5
            bk.c[] r2 = new p044bk.c[r2]
            r3 = 0
            r2[r3] = r1
            r3 = 1
            r2[r3] = r1
            r3 = 2
            r2[r3] = r0
            r0 = 3
            r2[r0] = r1
            r0 = 4
            r2[r0] = r1
            com.apple.android.music.mediaapi.models.internals.MovieClip.$childSerializers = r2
            return
    }

    public /* synthetic */ MovieClip(int r3, java.lang.String r4, com.apple.android.music.mediaapi.models.internals.Artwork r5, com.apple.android.music.mediaapi.models.internals.ClipAsset[] r6, java.lang.Integer r7, java.lang.String r8, fk.k0 r9) {
            r2 = this;
            r9 = r3 & 16
            r0 = 0
            r1 = 16
            if (r1 != r9) goto L36
            r2.<init>()
            r9 = r3 & 1
            if (r9 != 0) goto L11
            r2.title = r0
            goto L13
        L11:
            r2.title = r4
        L13:
            r4 = r3 & 2
            if (r4 != 0) goto L1a
            r2.previewArtwork = r0
            goto L1c
        L1a:
            r2.previewArtwork = r5
        L1c:
            r4 = r3 & 4
            if (r4 != 0) goto L23
            r2.clipAssets = r0
            goto L25
        L23:
            r2.clipAssets = r6
        L25:
            r3 = r3 & 8
            if (r3 != 0) goto L31
            r3 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r2.durationInMilliseconds = r3
            goto L33
        L31:
            r2.durationInMilliseconds = r7
        L33:
            r2.hlsUrl = r8
            return
        L36:
            com.apple.android.music.mediaapi.models.internals.MovieClip$$serializer r2 = com.apple.android.music.mediaapi.models.internals.MovieClip$$serializer.INSTANCE
            dk.e r2 = r2.getDescriptor()
            Ji.e.h(r3, r1, r2)
            throw r0
    }

    public MovieClip(java.lang.String r1, com.apple.android.music.mediaapi.models.internals.Artwork r2, com.apple.android.music.mediaapi.models.internals.ClipAsset[] r3, java.lang.Integer r4, java.lang.String r5) {
            r0 = this;
            r0.<init>()
            r0.title = r1
            r0.previewArtwork = r2
            r0.clipAssets = r3
            r0.durationInMilliseconds = r4
            r0.hlsUrl = r5
            return
    }

    public /* synthetic */ MovieClip(java.lang.String r2, com.apple.android.music.mediaapi.models.internals.Artwork r3, com.apple.android.music.mediaapi.models.internals.ClipAsset[] r4, java.lang.Integer r5, java.lang.String r6, int r7, kotlin.jvm.internal.C5263g r8) {
            r1 = this;
            r8 = r7 & 1
            r0 = 0
            if (r8 == 0) goto L6
            r2 = r0
        L6:
            r8 = r7 & 2
            if (r8 == 0) goto Lb
            r3 = r0
        Lb:
            r8 = r7 & 4
            if (r8 == 0) goto L10
            r4 = r0
        L10:
            r7 = r7 & 8
            if (r7 == 0) goto L19
            r5 = 0
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
        L19:
            r1.<init>(r2, r3, r4, r5, r6)
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.internals.MovieClip.$childSerializers
            return r0
    }

    public static /* synthetic */ com.apple.android.music.mediaapi.models.internals.MovieClip copy$default(com.apple.android.music.mediaapi.models.internals.MovieClip r0, java.lang.String r1, com.apple.android.music.mediaapi.models.internals.Artwork r2, com.apple.android.music.mediaapi.models.internals.ClipAsset[] r3, java.lang.Integer r4, java.lang.String r5, int r6, java.lang.Object r7) {
            r7 = r6 & 1
            if (r7 == 0) goto L6
            java.lang.String r1 = r0.title
        L6:
            r7 = r6 & 2
            if (r7 == 0) goto Lc
            com.apple.android.music.mediaapi.models.internals.Artwork r2 = r0.previewArtwork
        Lc:
            r7 = r6 & 4
            if (r7 == 0) goto L12
            com.apple.android.music.mediaapi.models.internals.ClipAsset[] r3 = r0.clipAssets
        L12:
            r7 = r6 & 8
            if (r7 == 0) goto L18
            java.lang.Integer r4 = r0.durationInMilliseconds
        L18:
            r6 = r6 & 16
            if (r6 == 0) goto L1e
            java.lang.String r5 = r0.hlsUrl
        L1e:
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r2 = r0
            r3 = r1
            com.apple.android.music.mediaapi.models.internals.MovieClip r0 = r2.copy(r3, r4, r5, r6, r7)
            return r0
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.internals.MovieClip r4, ek.b r5, p088dk.e r6) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.internals.MovieClip.$childSerializers
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L9
            goto Ld
        L9:
            java.lang.String r1 = r4.title
            if (r1 == 0) goto L15
        Ld:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.title
            r3 = 0
            r5.Z(r6, r3, r1, r2)
        L15:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L1c
            goto L20
        L1c:
            com.apple.android.music.mediaapi.models.internals.Artwork r1 = r4.previewArtwork
            if (r1 == 0) goto L28
        L20:
            com.apple.android.music.mediaapi.models.internals.Artwork$$serializer r1 = com.apple.android.music.mediaapi.models.internals.Artwork$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.Artwork r2 = r4.previewArtwork
            r3 = 1
            r5.Z(r6, r3, r1, r2)
        L28:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L2f
            goto L33
        L2f:
            com.apple.android.music.mediaapi.models.internals.ClipAsset[] r1 = r4.clipAssets
            if (r1 == 0) goto L3b
        L33:
            r1 = 2
            r0 = r0[r1]
            com.apple.android.music.mediaapi.models.internals.ClipAsset[] r2 = r4.clipAssets
            r5.Z(r6, r1, r0, r2)
        L3b:
            boolean r0 = r5.u0(r6)
            if (r0 == 0) goto L42
            goto L4d
        L42:
            java.lang.Integer r0 = r4.durationInMilliseconds
            if (r0 != 0) goto L47
            goto L4d
        L47:
            int r0 = r0.intValue()
            if (r0 == 0) goto L55
        L4d:
            fk.J r0 = fk.J.f58272a
            java.lang.Integer r1 = r4.durationInMilliseconds
            r2 = 3
            r5.Z(r6, r2, r0, r1)
        L55:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r4 = r4.hlsUrl
            r1 = 4
            r5.Z(r6, r1, r0, r4)
            return
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.title
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.Artwork component2() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Artwork r0 = r0.previewArtwork
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.ClipAsset[] component3() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.ClipAsset[] r0 = r0.clipAssets
            return r0
    }

    public final java.lang.Integer component4() {
            r0 = this;
            java.lang.Integer r0 = r0.durationInMilliseconds
            return r0
    }

    public final java.lang.String component5() {
            r0 = this;
            java.lang.String r0 = r0.hlsUrl
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.MovieClip copy(java.lang.String r1, com.apple.android.music.mediaapi.models.internals.Artwork r2, com.apple.android.music.mediaapi.models.internals.ClipAsset[] r3, java.lang.Integer r4, java.lang.String r5) {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.MovieClip r0 = new com.apple.android.music.mediaapi.models.internals.MovieClip
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.mediaapi.models.internals.MovieClip
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.mediaapi.models.internals.MovieClip r5 = (com.apple.android.music.mediaapi.models.internals.MovieClip) r5
            java.lang.String r1 = r4.title
            java.lang.String r3 = r5.title
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            com.apple.android.music.mediaapi.models.internals.Artwork r1 = r4.previewArtwork
            com.apple.android.music.mediaapi.models.internals.Artwork r3 = r5.previewArtwork
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            com.apple.android.music.mediaapi.models.internals.ClipAsset[] r1 = r4.clipAssets
            com.apple.android.music.mediaapi.models.internals.ClipAsset[] r3 = r5.clipAssets
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.Integer r1 = r4.durationInMilliseconds
            java.lang.Integer r3 = r5.durationInMilliseconds
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            java.lang.String r4 = r4.hlsUrl
            java.lang.String r5 = r5.hlsUrl
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L43
            return r2
        L43:
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.ClipAsset[] getClipAssets() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.ClipAsset[] r0 = r0.clipAssets
            return r0
    }

    public final java.lang.Integer getDurationInMilliseconds() {
            r0 = this;
            java.lang.Integer r0 = r0.durationInMilliseconds
            return r0
    }

    public final java.lang.String getHlsUrl() {
            r0 = this;
            java.lang.String r0 = r0.hlsUrl
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.Artwork getPreviewArtwork() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Artwork r0 = r0.previewArtwork
            return r0
    }

    public final java.lang.String getTitle() {
            r0 = this;
            java.lang.String r0 = r0.title
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.title
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            com.apple.android.music.mediaapi.models.internals.Artwork r2 = r3.previewArtwork
            if (r2 != 0) goto L13
            r2 = r1
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r0 = r0 + r2
            int r0 = r0 * 31
            com.apple.android.music.mediaapi.models.internals.ClipAsset[] r2 = r3.clipAssets
            if (r2 != 0) goto L20
            r2 = r1
            goto L24
        L20:
            int r2 = java.util.Arrays.hashCode(r2)
        L24:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Integer r2 = r3.durationInMilliseconds
            if (r2 != 0) goto L2d
            r2 = r1
            goto L31
        L2d:
            int r2 = r2.hashCode()
        L31:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r3 = r3.hlsUrl
            if (r3 != 0) goto L39
            goto L3d
        L39:
            int r1 = r3.hashCode()
        L3d:
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r6 = this;
            java.lang.String r0 = r6.title
            com.apple.android.music.mediaapi.models.internals.Artwork r1 = r6.previewArtwork
            com.apple.android.music.mediaapi.models.internals.ClipAsset[] r2 = r6.clipAssets
            java.lang.String r2 = java.util.Arrays.toString(r2)
            java.lang.Integer r3 = r6.durationInMilliseconds
            java.lang.String r6 = r6.hlsUrl
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "MovieClip(title="
            r4.<init>(r5)
            r4.append(r0)
            java.lang.String r0 = ", previewArtwork="
            r4.append(r0)
            r4.append(r1)
            java.lang.String r0 = ", clipAssets="
            r4.append(r0)
            r4.append(r2)
            java.lang.String r0 = ", durationInMilliseconds="
            r4.append(r0)
            r4.append(r3)
            java.lang.String r0 = ", hlsUrl="
            r4.append(r0)
            java.lang.String r0 = ")"
            java.lang.String r6 = J3.B.a(r4, r6, r0)
            return r6
    }
}
