package com.apple.android.music.playback.player.kotlinlease.lease;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@gk.q
@kotlin.Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u0000 <2\u00020\u0001:\u0002=<B]\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eBg\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\r\u0010\u0013J'\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001eJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001eJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u001eJ\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u001eJ\u0018\u0010%\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b%\u0010&Jj\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b)\u0010\u001eJ\u0010\u0010*\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b*\u0010+J\u001a\u0010.\u001a\u00020-2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b.\u0010/R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00100\u001a\u0004\b1\u0010\u001eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u00100\u001a\u0004\b2\u0010\u001eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u00100\u001a\u0004\b3\u0010\u001eR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u00104\u0012\u0004\b6\u00107\u001a\u0004\b5\u0010\"R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u00100\u001a\u0004\b8\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u00100\u001a\u0004\b9\u0010\u001eR\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\f\u0010:\u001a\u0004\b;\u0010&¨\u0006>"}, d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;", "", "", "URL", "artworkURL", "downloadKey", "", "fileSize", "flavor", "md5", "", "Lcom/apple/android/music/playback/player/kotlinlease/lease/Sinf;", "sinfs", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaPlayback_fuseRelease", "(Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/lang/Long;", "component5", "component6", "component7", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getURL", "getArtworkURL", "getDownloadKey", "Ljava/lang/Long;", "getFileSize", "getFileSize$annotations", "()V", "getFlavor", "getMd5", "Ljava/util/List;", "getSinfs", "Companion", "$serializer", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class PlaybackAsset {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset.Companion Companion = null;
    private final java.lang.String URL;
    private final java.lang.String artworkURL;
    private final java.lang.String downloadKey;
    private final java.lang.Long fileSize;
    private final java.lang.String flavor;
    private final java.lang.String md5;
    private final java.util.List<com.apple.android.music.playback.player.kotlinlease.lease.Sinf> sinfs;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;", "serializer", "()Lbk/c;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset> serializer() {
                r0 = this;
                com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset$$serializer r0 = com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset$Companion r0 = new com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset.Companion = r0
            fk.e r0 = new fk.e
            com.apple.android.music.playback.player.kotlinlease.lease.Sinf$$serializer r2 = com.apple.android.music.playback.player.kotlinlease.lease.Sinf$$serializer.INSTANCE
            r0.<init>(r2)
            r2 = 7
            bk.c[] r2 = new p044bk.c[r2]
            r3 = 0
            r2[r3] = r1
            r3 = 1
            r2[r3] = r1
            r3 = 2
            r2[r3] = r1
            r3 = 3
            r2[r3] = r1
            r3 = 4
            r2[r3] = r1
            r3 = 5
            r2[r3] = r1
            r1 = 6
            r2[r1] = r0
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset.$childSerializers = r2
            return
    }

    public /* synthetic */ PlaybackAsset(int r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.Long r7, java.lang.String r8, java.lang.String r9, java.util.List r10, fk.k0 r11) {
            r2 = this;
            r11 = r3 & 17
            r0 = 0
            r1 = 17
            if (r1 != r11) goto L44
            r2.<init>()
            r2.URL = r4
            r4 = r3 & 2
            if (r4 != 0) goto L13
            r2.artworkURL = r0
            goto L15
        L13:
            r2.artworkURL = r5
        L15:
            r4 = r3 & 4
            if (r4 != 0) goto L1c
            r2.downloadKey = r0
            goto L1e
        L1c:
            r2.downloadKey = r6
        L1e:
            r4 = r3 & 8
            if (r4 != 0) goto L2b
            r4 = 0
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            r2.fileSize = r4
            goto L2d
        L2b:
            r2.fileSize = r7
        L2d:
            r2.flavor = r8
            r4 = r3 & 32
            if (r4 != 0) goto L36
            r2.md5 = r0
            goto L38
        L36:
            r2.md5 = r9
        L38:
            r3 = r3 & 64
            if (r3 != 0) goto L41
            bi.x r3 = p042bi.x.f36258a
            r2.sinfs = r3
            return
        L41:
            r2.sinfs = r10
            return
        L44:
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset$$serializer r2 = com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset$$serializer.INSTANCE
            dk.e r2 = r2.getDescriptor()
            Ji.e.h(r3, r1, r2)
            throw r0
    }

    public PlaybackAsset(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.Long r4, java.lang.String r5, java.lang.String r6, java.util.List<com.apple.android.music.playback.player.kotlinlease.lease.Sinf> r7) {
            r0 = this;
            r0.<init>()
            r0.URL = r1
            r0.artworkURL = r2
            r0.downloadKey = r3
            r0.fileSize = r4
            r0.flavor = r5
            r0.md5 = r6
            r0.sinfs = r7
            return
    }

    public /* synthetic */ PlaybackAsset(java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.Long r7, java.lang.String r8, java.lang.String r9, java.util.List r10, int r11, kotlin.jvm.internal.C5263g r12) {
            r3 = this;
            r12 = r11 & 2
            r0 = 0
            if (r12 == 0) goto L6
            r5 = r0
        L6:
            r12 = r11 & 4
            if (r12 == 0) goto Lb
            r6 = r0
        Lb:
            r12 = r11 & 8
            if (r12 == 0) goto L15
            r1 = 0
            java.lang.Long r7 = java.lang.Long.valueOf(r1)
        L15:
            r12 = r11 & 32
            if (r12 == 0) goto L1a
            r9 = r0
        L1a:
            r11 = r11 & 64
            if (r11 == 0) goto L20
            bi.x r10 = p042bi.x.f36258a
        L20:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset.$childSerializers
            return r0
    }

    public static /* synthetic */ com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset copy$default(com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset r0, java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.Long r4, java.lang.String r5, java.lang.String r6, java.util.List r7, int r8, java.lang.Object r9) {
            r9 = r8 & 1
            if (r9 == 0) goto L6
            java.lang.String r1 = r0.URL
        L6:
            r9 = r8 & 2
            if (r9 == 0) goto Lc
            java.lang.String r2 = r0.artworkURL
        Lc:
            r9 = r8 & 4
            if (r9 == 0) goto L12
            java.lang.String r3 = r0.downloadKey
        L12:
            r9 = r8 & 8
            if (r9 == 0) goto L18
            java.lang.Long r4 = r0.fileSize
        L18:
            r9 = r8 & 16
            if (r9 == 0) goto L1e
            java.lang.String r5 = r0.flavor
        L1e:
            r9 = r8 & 32
            if (r9 == 0) goto L24
            java.lang.String r6 = r0.md5
        L24:
            r8 = r8 & 64
            if (r8 == 0) goto L2a
            java.util.List<com.apple.android.music.playback.player.kotlinlease.lease.Sinf> r7 = r0.sinfs
        L2a:
            r8 = r6
            r9 = r7
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r2 = r0
            r3 = r1
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset r0 = r2.copy(r3, r4, r5, r6, r7, r8, r9)
            return r0
    }

    public static /* synthetic */ void getFileSize$annotations() {
            return
    }

    public static final /* synthetic */ void write$Self$SV_MediaPlayback_fuseRelease(com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset r6, ek.b r7, p088dk.e r8) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset.$childSerializers
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r6.URL
            r3 = 0
            r7.Z(r8, r3, r1, r2)
            boolean r2 = r7.u0(r8)
            if (r2 == 0) goto L11
            goto L15
        L11:
            java.lang.String r2 = r6.artworkURL
            if (r2 == 0) goto L1b
        L15:
            java.lang.String r2 = r6.artworkURL
            r3 = 1
            r7.Z(r8, r3, r1, r2)
        L1b:
            boolean r2 = r7.u0(r8)
            if (r2 == 0) goto L22
            goto L26
        L22:
            java.lang.String r2 = r6.downloadKey
            if (r2 == 0) goto L2c
        L26:
            java.lang.String r2 = r6.downloadKey
            r3 = 2
            r7.Z(r8, r3, r1, r2)
        L2c:
            boolean r2 = r7.u0(r8)
            if (r2 == 0) goto L33
            goto L42
        L33:
            java.lang.Long r2 = r6.fileSize
            if (r2 != 0) goto L38
            goto L42
        L38:
            long r2 = r2.longValue()
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L4a
        L42:
            fk.S r2 = fk.S.f58280a
            java.lang.Long r3 = r6.fileSize
            r4 = 3
            r7.Z(r8, r4, r2, r3)
        L4a:
            java.lang.String r2 = r6.flavor
            r3 = 4
            r7.Z(r8, r3, r1, r2)
            boolean r2 = r7.u0(r8)
            if (r2 == 0) goto L57
            goto L5b
        L57:
            java.lang.String r2 = r6.md5
            if (r2 == 0) goto L61
        L5b:
            java.lang.String r2 = r6.md5
            r3 = 5
            r7.Z(r8, r3, r1, r2)
        L61:
            boolean r1 = r7.u0(r8)
            if (r1 == 0) goto L68
            goto L72
        L68:
            java.util.List<com.apple.android.music.playback.player.kotlinlease.lease.Sinf> r1 = r6.sinfs
            bi.x r2 = p042bi.x.f36258a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 != 0) goto L7a
        L72:
            r1 = 6
            r0 = r0[r1]
            java.util.List<com.apple.android.music.playback.player.kotlinlease.lease.Sinf> r6 = r6.sinfs
            r7.Z(r8, r1, r0, r6)
        L7a:
            return
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.URL
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.artworkURL
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.downloadKey
            return r0
    }

    public final java.lang.Long component4() {
            r0 = this;
            java.lang.Long r0 = r0.fileSize
            return r0
    }

    public final java.lang.String component5() {
            r0 = this;
            java.lang.String r0 = r0.flavor
            return r0
    }

    public final java.lang.String component6() {
            r0 = this;
            java.lang.String r0 = r0.md5
            return r0
    }

    public final java.util.List<com.apple.android.music.playback.player.kotlinlease.lease.Sinf> component7() {
            r0 = this;
            java.util.List<com.apple.android.music.playback.player.kotlinlease.lease.Sinf> r0 = r0.sinfs
            return r0
    }

    public final com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset copy(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.Long r4, java.lang.String r5, java.lang.String r6, java.util.List<com.apple.android.music.playback.player.kotlinlease.lease.Sinf> r7) {
            r0 = this;
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset r0 = new com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset r5 = (com.apple.android.music.playback.player.kotlinlease.lease.PlaybackAsset) r5
            java.lang.String r1 = r4.URL
            java.lang.String r3 = r5.URL
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.artworkURL
            java.lang.String r3 = r5.artworkURL
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.downloadKey
            java.lang.String r3 = r5.downloadKey
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.Long r1 = r4.fileSize
            java.lang.Long r3 = r5.fileSize
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            java.lang.String r1 = r4.flavor
            java.lang.String r3 = r5.flavor
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            java.lang.String r1 = r4.md5
            java.lang.String r3 = r5.md5
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L4e
            return r2
        L4e:
            java.util.List<com.apple.android.music.playback.player.kotlinlease.lease.Sinf> r4 = r4.sinfs
            java.util.List<com.apple.android.music.playback.player.kotlinlease.lease.Sinf> r5 = r5.sinfs
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L59
            return r2
        L59:
            return r0
    }

    public final java.lang.String getArtworkURL() {
            r0 = this;
            java.lang.String r0 = r0.artworkURL
            return r0
    }

    public final java.lang.String getDownloadKey() {
            r0 = this;
            java.lang.String r0 = r0.downloadKey
            return r0
    }

    public final java.lang.Long getFileSize() {
            r0 = this;
            java.lang.Long r0 = r0.fileSize
            return r0
    }

    public final java.lang.String getFlavor() {
            r0 = this;
            java.lang.String r0 = r0.flavor
            return r0
    }

    public final java.lang.String getMd5() {
            r0 = this;
            java.lang.String r0 = r0.md5
            return r0
    }

    public final java.util.List<com.apple.android.music.playback.player.kotlinlease.lease.Sinf> getSinfs() {
            r0 = this;
            java.util.List<com.apple.android.music.playback.player.kotlinlease.lease.Sinf> r0 = r0.sinfs
            return r0
    }

    public final java.lang.String getURL() {
            r0 = this;
            java.lang.String r0 = r0.URL
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.URL
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.lang.String r2 = r3.artworkURL
            if (r2 != 0) goto L13
            r2 = r1
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.downloadKey
            if (r2 != 0) goto L20
            r2 = r1
            goto L24
        L20:
            int r2 = r2.hashCode()
        L24:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Long r2 = r3.fileSize
            if (r2 != 0) goto L2d
            r2 = r1
            goto L31
        L2d:
            int r2 = r2.hashCode()
        L31:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.flavor
            if (r2 != 0) goto L3a
            r2 = r1
            goto L3e
        L3a:
            int r2 = r2.hashCode()
        L3e:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.md5
            if (r2 != 0) goto L47
            r2 = r1
            goto L4b
        L47:
            int r2 = r2.hashCode()
        L4b:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.util.List<com.apple.android.music.playback.player.kotlinlease.lease.Sinf> r3 = r3.sinfs
            if (r3 != 0) goto L53
            goto L57
        L53:
            int r1 = r3.hashCode()
        L57:
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r9 = this;
            java.lang.String r0 = r9.URL
            java.lang.String r1 = r9.artworkURL
            java.lang.String r2 = r9.downloadKey
            java.lang.Long r3 = r9.fileSize
            java.lang.String r4 = r9.flavor
            java.lang.String r5 = r9.md5
            java.util.List<com.apple.android.music.playback.player.kotlinlease.lease.Sinf> r9 = r9.sinfs
            java.lang.String r6 = "PlaybackAsset(URL="
            java.lang.String r7 = ", artworkURL="
            java.lang.String r8 = ", downloadKey="
            java.lang.StringBuilder r0 = A6.m.b(r6, r0, r7, r1, r8)
            r0.append(r2)
            java.lang.String r1 = ", fileSize="
            r0.append(r1)
            r0.append(r3)
            java.lang.String r1 = ", flavor="
            r0.append(r1)
            java.lang.String r1 = ", md5="
            java.lang.String r2 = ", sinfs="
            G4.A.c(r0, r4, r1, r5, r2)
            java.lang.String r1 = ")"
            java.lang.String r9 = G4.I.b(r0, r9, r1)
            return r9
    }
}
