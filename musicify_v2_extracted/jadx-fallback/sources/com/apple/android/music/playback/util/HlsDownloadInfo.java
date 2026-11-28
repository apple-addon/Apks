package com.apple.android.music.playback.util;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b \b\u0087\b\u0018\u0000 ;2\u00020\u0001:\u0002;<BC\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fBS\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000b\u0010\u0010J'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u001d¢\u0006\u0004\b \u0010\u001fJ\r\u0010!\u001a\u00020\u001d¢\u0006\u0004\b!\u0010\u001fJ\u0010\u0010\"\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b$\u0010#J\u0010\u0010%\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b%\u0010#J\u0010\u0010&\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b&\u0010#J\u0010\u0010'\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b)\u0010*JL\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b-\u0010#J\u0010\u0010.\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b.\u0010(J\u001a\u00100\u001a\u00020\u001a2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b0\u00101R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00102\u001a\u0004\b3\u0010#R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u00102\u001a\u0004\b4\u0010#R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u00102\u001a\u0004\b5\u0010#R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u00102\u001a\u0004\b6\u0010#R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u00107\u001a\u0004\b8\u0010(R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u00109\u001a\u0004\b:\u0010*¨\u0006="}, d2 = {"Lcom/apple/android/music/playback/util/HlsDownloadInfo;", "", "", "downloadLocation", "masterManifest", "playlistManifest", "assetFilename", "", "variantIndex", "", "assetSize", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJ)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJLfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaPlayback_fuseRelease", "(Lcom/apple/android/music/playback/util/HlsDownloadInfo;Lek/b;Ldk/e;)V", "write$Self", "", "isValid", "()Z", "Ljava/io/File;", "getMasterManifestFile", "()Ljava/io/File;", "getPlaylistManifestFile", "getAssetFile", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()I", "component6", "()J", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJ)Lcom/apple/android/music/playback/util/HlsDownloadInfo;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDownloadLocation", "getMasterManifest", "getPlaylistManifest", "getAssetFilename", "I", "getVariantIndex", "J", "getAssetSize", "Companion", "$serializer", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class HlsDownloadInfo {
    public static final com.apple.android.music.playback.util.HlsDownloadInfo.Companion Companion = null;
    private static final java.lang.String TAG = "HlsDownloadInfo";
    public static final java.lang.String downloadInfoFileName = "download.nfo";
    private static final gk.AbstractC5005c json = null;
    private final java.lang.String assetFilename;
    private final long assetSize;
    private final java.lang.String downloadLocation;
    private final java.lang.String masterManifest;
    private final java.lang.String playlistManifest;
    private final int variantIndex;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\r¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/apple/android/music/playback/util/HlsDownloadInfo$Companion;", "", "<init>", "()V", "Ljava/io/File;", "downloadDir", "Lcom/apple/android/music/playback/util/HlsDownloadInfo;", "hlsDownloadInfo", "", "serializing", "(Ljava/io/File;Lcom/apple/android/music/playback/util/HlsDownloadInfo;)V", "deserializing", "(Ljava/io/File;)Lcom/apple/android/music/playback/util/HlsDownloadInfo;", "Lbk/c;", "serializer", "()Lbk/c;", "", "TAG", "Ljava/lang/String;", "downloadInfoFileName", "Lgk/c;", "json", "Lgk/c;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.playback.util.HlsDownloadInfo deserializing(java.io.File r11) {
                r10 = this;
                java.lang.String r10 = "downloadDir"
                kotlin.jvm.internal.l.g(r11, r10)
                java.io.File r10 = new java.io.File
                java.lang.String r0 = "download.nfo"
                r10.<init>(r11, r0)
                boolean r11 = r10.exists()
                if (r11 != 0) goto L22
                com.apple.android.music.playback.util.HlsDownloadInfo r0 = new com.apple.android.music.playback.util.HlsDownloadInfo
                r5 = 0
                r6 = 0
                r1 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                r8 = 63
                r9 = 0
                r0.<init>(r1, r2, r3, r4, r5, r6, r8, r9)
                return r0
            L22:
                java.nio.charset.Charset r11 = Gj.C1150b.f5517b     // Catch: java.lang.Exception -> L51
                java.lang.String r10 = li.d.j(r10, r11)     // Catch: java.lang.Exception -> L51
                gk.c r11 = com.apple.android.music.playback.util.HlsDownloadInfo.access$getJson$cp()     // Catch: java.lang.IllegalArgumentException -> L3c java.lang.Exception -> L51
                r11.getClass()     // Catch: java.lang.IllegalArgumentException -> L3c java.lang.Exception -> L51
                com.apple.android.music.playback.util.HlsDownloadInfo$Companion r0 = com.apple.android.music.playback.util.HlsDownloadInfo.Companion     // Catch: java.lang.IllegalArgumentException -> L3c java.lang.Exception -> L51
                bk.c r0 = r0.serializer()     // Catch: java.lang.IllegalArgumentException -> L3c java.lang.Exception -> L51
                java.lang.Object r10 = r11.b(r0, r10)     // Catch: java.lang.IllegalArgumentException -> L3c java.lang.Exception -> L51
                com.apple.android.music.playback.util.HlsDownloadInfo r10 = (com.apple.android.music.playback.util.HlsDownloadInfo) r10     // Catch: java.lang.IllegalArgumentException -> L3c java.lang.Exception -> L51
                goto L66
            L3c:
                r0 = move-exception
                r10 = r0
                r10.toString()     // Catch: java.lang.Exception -> L51
                com.apple.android.music.playback.util.HlsDownloadInfo r0 = new com.apple.android.music.playback.util.HlsDownloadInfo     // Catch: java.lang.Exception -> L51
                r5 = 0
                r6 = 0
                r8 = 63
                r9 = 0
                r1 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                r0.<init>(r1, r2, r3, r4, r5, r6, r8, r9)     // Catch: java.lang.Exception -> L51
                goto L65
            L51:
                r0 = move-exception
                r10 = r0
                r10.toString()
                com.apple.android.music.playback.util.HlsDownloadInfo r0 = new com.apple.android.music.playback.util.HlsDownloadInfo
                r5 = 0
                r6 = 0
                r1 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                r8 = 63
                r9 = 0
                r0.<init>(r1, r2, r3, r4, r5, r6, r8, r9)
            L65:
                r10 = r0
            L66:
                return r10
        }

        public final p044bk.c<com.apple.android.music.playback.util.HlsDownloadInfo> serializer() {
                r0 = this;
                com.apple.android.music.playback.util.HlsDownloadInfo$$serializer r0 = com.apple.android.music.playback.util.HlsDownloadInfo$$serializer.INSTANCE
                return r0
        }

        public final void serializing(java.io.File r2, com.apple.android.music.playback.util.HlsDownloadInfo r3) {
                r1 = this;
                java.lang.String r1 = "downloadDir"
                kotlin.jvm.internal.l.g(r2, r1)
                java.lang.String r1 = "hlsDownloadInfo"
                kotlin.jvm.internal.l.g(r3, r1)
                java.io.File r1 = new java.io.File
                java.lang.String r0 = "download.nfo"
                r1.<init>(r2, r0)
                gk.c r2 = com.apple.android.music.playback.util.HlsDownloadInfo.access$getJson$cp()
                r2.getClass()
                com.apple.android.music.playback.util.HlsDownloadInfo$Companion r0 = com.apple.android.music.playback.util.HlsDownloadInfo.Companion
                bk.c r0 = r0.serializer()
                java.lang.String r2 = r2.d(r0, r3)
                li.d.l(r1, r2)
                return
        }
    }

    static {
            com.apple.android.music.playback.util.HlsDownloadInfo$Companion r0 = new com.apple.android.music.playback.util.HlsDownloadInfo$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.util.HlsDownloadInfo.Companion = r0
            Bc.a r0 = new Bc.a
            r1 = 3
            r0.<init>(r1)
            gk.r r0 = gk.s.a(r0)
            com.apple.android.music.playback.util.HlsDownloadInfo.json = r0
            return
    }

    public HlsDownloadInfo() {
            r10 = this;
            r8 = 63
            r9 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r0 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r8, r9)
            return
    }

    public /* synthetic */ HlsDownloadInfo(int r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, int r7, long r8, fk.k0 r10) {
            r1 = this;
            r1.<init>()
            r10 = r2 & 1
            java.lang.String r0 = ""
            if (r10 != 0) goto Lc
            r1.downloadLocation = r0
            goto Le
        Lc:
            r1.downloadLocation = r3
        Le:
            r3 = r2 & 2
            if (r3 != 0) goto L15
            r1.masterManifest = r0
            goto L17
        L15:
            r1.masterManifest = r4
        L17:
            r3 = r2 & 4
            if (r3 != 0) goto L1e
            r1.playlistManifest = r0
            goto L20
        L1e:
            r1.playlistManifest = r5
        L20:
            r3 = r2 & 8
            if (r3 != 0) goto L27
            r1.assetFilename = r0
            goto L29
        L27:
            r1.assetFilename = r6
        L29:
            r3 = r2 & 16
            if (r3 != 0) goto L31
            r3 = 0
            r1.variantIndex = r3
            goto L33
        L31:
            r1.variantIndex = r7
        L33:
            r2 = r2 & 32
            if (r2 != 0) goto L3c
            r2 = -1
            r1.assetSize = r2
            return
        L3c:
            r1.assetSize = r8
            return
    }

    public HlsDownloadInfo(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, int r6, long r7) {
            r1 = this;
            java.lang.String r0 = "downloadLocation"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "masterManifest"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "playlistManifest"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "assetFilename"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>()
            r1.downloadLocation = r2
            r1.masterManifest = r3
            r1.playlistManifest = r4
            r1.assetFilename = r5
            r1.variantIndex = r6
            r1.assetSize = r7
            return
    }

    public /* synthetic */ HlsDownloadInfo(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, int r6, long r7, int r9, kotlin.jvm.internal.C5263g r10) {
            r1 = this;
            r10 = r9 & 1
            java.lang.String r0 = ""
            if (r10 == 0) goto L7
            r2 = r0
        L7:
            r10 = r9 & 2
            if (r10 == 0) goto Lc
            r3 = r0
        Lc:
            r10 = r9 & 4
            if (r10 == 0) goto L11
            r4 = r0
        L11:
            r10 = r9 & 8
            if (r10 == 0) goto L16
            r5 = r0
        L16:
            r10 = r9 & 16
            if (r10 == 0) goto L1b
            r6 = 0
        L1b:
            r9 = r9 & 32
            if (r9 == 0) goto L21
            r7 = -1
        L21:
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return
    }

    public static /* synthetic */ kotlin.Unit a(gk.g r0) {
            kotlin.Unit r0 = json$lambda$0(r0)
            return r0
    }

    public static final /* synthetic */ gk.AbstractC5005c access$getJson$cp() {
            gk.c r0 = com.apple.android.music.playback.util.HlsDownloadInfo.json
            return r0
    }

    public static /* synthetic */ com.apple.android.music.playback.util.HlsDownloadInfo copy$default(com.apple.android.music.playback.util.HlsDownloadInfo r0, java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, int r5, long r6, int r8, java.lang.Object r9) {
            r9 = r8 & 1
            if (r9 == 0) goto L6
            java.lang.String r1 = r0.downloadLocation
        L6:
            r9 = r8 & 2
            if (r9 == 0) goto Lc
            java.lang.String r2 = r0.masterManifest
        Lc:
            r9 = r8 & 4
            if (r9 == 0) goto L12
            java.lang.String r3 = r0.playlistManifest
        L12:
            r9 = r8 & 8
            if (r9 == 0) goto L18
            java.lang.String r4 = r0.assetFilename
        L18:
            r9 = r8 & 16
            if (r9 == 0) goto L1e
            int r5 = r0.variantIndex
        L1e:
            r8 = r8 & 32
            if (r8 == 0) goto L24
            long r6 = r0.assetSize
        L24:
            r8 = r6
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r2 = r0
            r3 = r1
            com.apple.android.music.playback.util.HlsDownloadInfo r0 = r2.copy(r3, r4, r5, r6, r7, r8)
            return r0
    }

    private static final kotlin.Unit json$lambda$0(gk.g r1) {
            java.lang.String r0 = "$this$Json"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 1
            r1.f58912c = r0
            r1.f58913d = r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    public static final /* synthetic */ void write$Self$SV_MediaPlayback_fuseRelease(com.apple.android.music.playback.util.HlsDownloadInfo r4, ek.b r5, p088dk.e r6) {
            boolean r0 = r5.u0(r6)
            java.lang.String r1 = ""
            if (r0 == 0) goto L9
            goto L11
        L9:
            java.lang.String r0 = r4.downloadLocation
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L17
        L11:
            java.lang.String r0 = r4.downloadLocation
            r2 = 0
            r5.w0(r6, r2, r0)
        L17:
            boolean r0 = r5.u0(r6)
            if (r0 == 0) goto L1e
            goto L26
        L1e:
            java.lang.String r0 = r4.masterManifest
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L2c
        L26:
            java.lang.String r0 = r4.masterManifest
            r2 = 1
            r5.w0(r6, r2, r0)
        L2c:
            boolean r0 = r5.u0(r6)
            if (r0 == 0) goto L33
            goto L3b
        L33:
            java.lang.String r0 = r4.playlistManifest
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L41
        L3b:
            java.lang.String r0 = r4.playlistManifest
            r2 = 2
            r5.w0(r6, r2, r0)
        L41:
            boolean r0 = r5.u0(r6)
            if (r0 == 0) goto L48
            goto L50
        L48:
            java.lang.String r0 = r4.assetFilename
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L56
        L50:
            java.lang.String r0 = r4.assetFilename
            r1 = 3
            r5.w0(r6, r1, r0)
        L56:
            boolean r0 = r5.u0(r6)
            if (r0 == 0) goto L5d
            goto L61
        L5d:
            int r0 = r4.variantIndex
            if (r0 == 0) goto L67
        L61:
            int r0 = r4.variantIndex
            r1 = 4
            r5.Y(r1, r0, r6)
        L67:
            boolean r0 = r5.u0(r6)
            if (r0 == 0) goto L6e
            goto L76
        L6e:
            long r0 = r4.assetSize
            r2 = -1
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L7c
        L76:
            long r0 = r4.assetSize
            r4 = 5
            r5.S(r6, r4, r0)
        L7c:
            return
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.downloadLocation
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.masterManifest
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.playlistManifest
            return r0
    }

    public final java.lang.String component4() {
            r0 = this;
            java.lang.String r0 = r0.assetFilename
            return r0
    }

    public final int component5() {
            r0 = this;
            int r0 = r0.variantIndex
            return r0
    }

    public final long component6() {
            r2 = this;
            long r0 = r2.assetSize
            return r0
    }

    public final com.apple.android.music.playback.util.HlsDownloadInfo copy(java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, int r13, long r14) {
            r8 = this;
            java.lang.String r8 = "downloadLocation"
            kotlin.jvm.internal.l.g(r9, r8)
            java.lang.String r8 = "masterManifest"
            kotlin.jvm.internal.l.g(r10, r8)
            java.lang.String r8 = "playlistManifest"
            kotlin.jvm.internal.l.g(r11, r8)
            java.lang.String r8 = "assetFilename"
            kotlin.jvm.internal.l.g(r12, r8)
            com.apple.android.music.playback.util.HlsDownloadInfo r0 = new com.apple.android.music.playback.util.HlsDownloadInfo
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    public boolean equals(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            if (r5 != r6) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof com.apple.android.music.playback.util.HlsDownloadInfo
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.playback.util.HlsDownloadInfo r6 = (com.apple.android.music.playback.util.HlsDownloadInfo) r6
            java.lang.String r1 = r5.downloadLocation
            java.lang.String r3 = r6.downloadLocation
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r5.masterManifest
            java.lang.String r3 = r6.masterManifest
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r5.playlistManifest
            java.lang.String r3 = r6.playlistManifest
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r1 = r5.assetFilename
            java.lang.String r3 = r6.assetFilename
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            int r1 = r5.variantIndex
            int r3 = r6.variantIndex
            if (r1 == r3) goto L3f
            return r2
        L3f:
            long r3 = r5.assetSize
            long r5 = r6.assetSize
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 == 0) goto L48
            return r2
        L48:
            return r0
    }

    public final java.io.File getAssetFile() {
            r2 = this;
            java.io.File r0 = new java.io.File
            java.lang.String r1 = r2.downloadLocation
            java.lang.String r2 = r2.assetFilename
            r0.<init>(r1, r2)
            return r0
    }

    public final java.lang.String getAssetFilename() {
            r0 = this;
            java.lang.String r0 = r0.assetFilename
            return r0
    }

    public final long getAssetSize() {
            r2 = this;
            long r0 = r2.assetSize
            return r0
    }

    public final java.lang.String getDownloadLocation() {
            r0 = this;
            java.lang.String r0 = r0.downloadLocation
            return r0
    }

    public final java.lang.String getMasterManifest() {
            r0 = this;
            java.lang.String r0 = r0.masterManifest
            return r0
    }

    public final java.io.File getMasterManifestFile() {
            r2 = this;
            java.io.File r0 = new java.io.File
            java.lang.String r1 = r2.downloadLocation
            java.lang.String r2 = r2.masterManifest
            r0.<init>(r1, r2)
            return r0
    }

    public final java.lang.String getPlaylistManifest() {
            r0 = this;
            java.lang.String r0 = r0.playlistManifest
            return r0
    }

    public final java.io.File getPlaylistManifestFile() {
            r2 = this;
            java.io.File r0 = new java.io.File
            java.lang.String r1 = r2.downloadLocation
            java.lang.String r2 = r2.playlistManifest
            r0.<init>(r1, r2)
            return r0
    }

    public final int getVariantIndex() {
            r0 = this;
            int r0 = r0.variantIndex
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.downloadLocation
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r3.masterManifest
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r3.playlistManifest
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r3.assetFilename
            int r0 = J3.C.a(r0, r1, r2)
            int r2 = r3.variantIndex
            int r0 = I.W.a(r2, r0, r1)
            long r1 = r3.assetSize
            int r3 = java.lang.Long.hashCode(r1)
            int r3 = r3 + r0
            return r3
    }

    public final boolean isValid() {
            r4 = this;
            java.lang.String r0 = r4.downloadLocation
            int r0 = r0.length()
            if (r0 != 0) goto L9
            goto L25
        L9:
            java.lang.String r0 = r4.assetFilename
            int r0 = r0.length()
            if (r0 != 0) goto L12
            goto L25
        L12:
            java.lang.String r0 = r4.playlistManifest
            int r0 = r0.length()
            if (r0 != 0) goto L1b
            goto L25
        L1b:
            long r0 = r4.assetSize
            r2 = -1
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L25
            r4 = 1
            return r4
        L25:
            r4 = 0
            return r4
    }

    public java.lang.String toString() {
            r9 = this;
            java.lang.String r0 = r9.downloadLocation
            java.lang.String r1 = r9.masterManifest
            java.lang.String r2 = r9.playlistManifest
            java.lang.String r3 = r9.assetFilename
            int r4 = r9.variantIndex
            long r5 = r9.assetSize
            java.lang.String r9 = "HlsDownloadInfo(downloadLocation="
            java.lang.String r7 = ", masterManifest="
            java.lang.String r8 = ", playlistManifest="
            java.lang.StringBuilder r9 = A6.m.b(r9, r0, r7, r1, r8)
            java.lang.String r0 = ", assetFilename="
            java.lang.String r1 = ", variantIndex="
            G4.A.c(r9, r2, r0, r3, r1)
            r9.append(r4)
            java.lang.String r0 = ", assetSize="
            r9.append(r0)
            r9.append(r5)
            java.lang.String r0 = ")"
            r9.append(r0)
            java.lang.String r9 = r9.toString()
            return r9
    }
}
