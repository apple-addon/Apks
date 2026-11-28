package com.apple.android.music.playback.player.drm;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u0000 !2\u00020\u0001:\u0002\"!B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\nJ\u001f\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0015J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 ¨\u0006#"}, d2 = {"Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$CertType;", "certType", "", "getCertFilename", "(Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$CertType;)Ljava/lang/String;", "getPlaybackAssetsDirectory", "()Ljava/lang/String;", "getCertFilePath", "Lz3/w;", "mediaItem", "getCertUrl", "(Lz3/w;Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$CertType;)Ljava/lang/String;", "certUrl", "", "readCertificateFromRemote", "(Ljava/lang/String;)[B", "filename", "readCertificateFromLocalFile", "cert", "", "writeCertificateToLocalFile", "(Ljava/lang/String;[B)V", "fetchCertificate", "(Lz3/w;Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$CertType;)[B", "removeCertFile", "(Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$CertType;)V", "Landroid/content/Context;", "Companion", "CertType", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlayerPlaybackCertManager {
    public static final com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager.Companion Companion = null;
    public static final java.lang.String DEFAULT_FAIRPLAY_CERT_URL = "https://init.itunes.apple.com/WebObjects/MZInit.woa/wa/fpsCertificate";
    public static final java.lang.String DEFAULT_WIDEVINE_CERT_URL = "https://play.itunes.apple.com/WebObjects/MZPlay.woa/wa/widevineCert";
    public static final java.lang.String FAIRPLAY_CERT = "fairplay_cert";
    public static final java.lang.String PLAYBACK_ASSETS_DIRECTORY = "playback_assets";
    public static final java.lang.String TAG = "PlayerCertManager";
    public static final java.lang.String WIDEVINE_CERT = "widevine_cert";
    private final android.content.Context context;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$CertType;", "", "<init>", "(Ljava/lang/String;I)V", "Widevine", "FairPlay", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum CertType extends java.lang.Enum<com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager.CertType> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager.CertType[] $VALUES = null;
        public static final com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager.CertType FairPlay = null;
        public static final com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager.CertType Widevine = null;

        private static final /* synthetic */ com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager.CertType[] $values() {
                com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager$CertType r0 = com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager.CertType.Widevine
                com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager$CertType r1 = com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager.CertType.FairPlay
                com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager$CertType[] r0 = new com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager.CertType[]{r0, r1}
                return r0
        }

        static {
                com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager$CertType r0 = new com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager$CertType
                java.lang.String r1 = "Widevine"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager.CertType.Widevine = r0
                com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager$CertType r0 = new com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager$CertType
                java.lang.String r1 = "FairPlay"
                r2 = 1
                r0.<init>(r1, r2)
                com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager.CertType.FairPlay = r0
                com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager$CertType[] r0 = $values()
                com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager.CertType.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager.CertType.$ENTRIES = r0
                return
        }

        private CertType(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static p169hi.a<com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager.CertType> getEntries() {
                hi.a r0 = com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager.CertType.$ENTRIES
                return r0
        }

        public static com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager.CertType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager$CertType> r0 = com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager.CertType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager$CertType r1 = (com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager.CertType) r1
                return r1
        }

        public static com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager.CertType[] values() {
                com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager$CertType[] r0 = com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager.CertType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager$CertType[] r0 = (com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager.CertType[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/apple/android/music/playback/player/drm/PlayerPlaybackCertManager$Companion;", "", "<init>", "()V", "TAG", "", "WIDEVINE_CERT", "FAIRPLAY_CERT", "PLAYBACK_ASSETS_DIRECTORY", "DEFAULT_WIDEVINE_CERT_URL", "DEFAULT_FAIRPLAY_CERT_URL", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager$CertType[] r0 = com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager.CertType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager$CertType r1 = com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager.CertType.Widevine     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager$CertType r1 = com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager.CertType.FairPlay     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager$readCertificateFromRemote$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)I"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager$readCertificateFromRemote$1", f = "PlayerPlaybackCertManager.kt", l = {85}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Integer>, java.lang.Object> {
        final /* synthetic */ kotlin.jvm.internal.F<byte[]> $cert;
        final /* synthetic */ java.lang.String $certUrl;
        java.lang.Object L$0;
        int label;

        public AnonymousClass1(kotlin.jvm.internal.F<byte[]> r1, java.lang.String r2, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager.AnonymousClass1> r3) {
                r0 = this;
                r0.$cert = r1
                r0.$certUrl = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager$readCertificateFromRemote$1 r2 = new com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager$readCertificateFromRemote$1
                kotlin.jvm.internal.F<byte[]> r0 = r1.$cert
                java.lang.String r1 = r1.$certUrl
                r2.<init>(r0, r1, r3)
                return r2
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Integer> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager$readCertificateFromRemote$1 r0 = (com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager.AnonymousClass1) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Integer> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.label
                r2 = 1
                if (r1 == 0) goto L19
                if (r1 != r2) goto L11
                java.lang.Object r0 = r3.L$0
                kotlin.jvm.internal.F r0 = (kotlin.jvm.internal.F) r0
                p020ai.r.b(r4)
                goto L30
            L11:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L19:
                p020ai.r.b(r4)
                kotlin.jvm.internal.F<byte[]> r4 = r3.$cert
                D1.v.e()
                java.lang.String r1 = r3.$certUrl
                r3.L$0 = r4
                r3.label = r2
                java.io.Serializable r1 = p516zb.d.a(r1, r3)
                if (r1 != r0) goto L2e
                return r0
            L2e:
                r0 = r4
                r4 = r1
            L30:
                r0.f62969a = r4
                kotlin.jvm.internal.F<byte[]> r3 = r3.$cert
                T r3 = r3.f62969a
                byte[] r3 = (byte[]) r3
                int r3 = r3.length
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                java.lang.String r0 = "readCertificateFromRemote() certSize: "
                r4.<init>(r0)
                r4.append(r3)
                java.lang.String r3 = r4.toString()
                java.lang.String r4 = "PlayerCertManager"
                int r3 = android.util.Log.d(r4, r3)
                java.lang.Integer r4 = new java.lang.Integer
                r4.<init>(r3)
                return r4
        }
    }

    static {
            com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager$Companion r0 = new com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager.Companion = r0
            return
    }

    public PlayerPlaybackCertManager(android.content.Context r2) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.context = r2
            return
    }

    public static /* synthetic */ byte[] fetchCertificate$default(com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager r0, p509z3.C7059w r1, com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager.CertType r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L6
            com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager$CertType r2 = com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager.CertType.Widevine
        L6:
            byte[] r0 = r0.fetchCertificate(r1, r2)
            return r0
    }

    private final java.lang.String getCertFilePath(com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager.CertType r3) {
            r2 = this;
            java.lang.String r0 = r2.getPlaybackAssetsDirectory()
            java.lang.String r1 = java.io.File.separator
            java.lang.String r2 = r2.getCertFilename(r3)
            java.lang.String r2 = J3.C1334e.a(r0, r1, r2)
            return r2
    }

    private final java.lang.String getCertFilename(com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager.CertType r1) {
            r0 = this;
            int[] r0 = com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager.WhenMappings.$EnumSwitchMapping$0
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto L17
            r1 = 2
            if (r0 != r1) goto L11
            java.lang.String r0 = "fairplay_cert"
            return r0
        L11:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L17:
            java.lang.String r0 = "widevine_cert"
            return r0
    }

    private final java.lang.String getCertUrl(p509z3.C7059w r1, com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager.CertType r2) {
            r0 = this;
            int[] r0 = com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager.WhenMappings.$EnumSwitchMapping$0
            int r2 = r2.ordinal()
            r0 = r0[r2]
            r2 = 1
            if (r0 == r2) goto L27
            r2 = 2
            if (r0 != r2) goto L21
            z3.y r0 = r1.f86992d
            android.os.Bundle r0 = r0.f87167J
            if (r0 == 0) goto L1e
            java.lang.String r1 = "fpsCertificateUrl"
            java.lang.String r0 = r0.getString(r1)
            if (r0 != 0) goto L1d
            goto L1e
        L1d:
            return r0
        L1e:
            java.lang.String r0 = "https://init.itunes.apple.com/WebObjects/MZInit.woa/wa/fpsCertificate"
            return r0
        L21:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L27:
            z3.y r0 = r1.f86992d
            android.os.Bundle r0 = r0.f87167J
            if (r0 == 0) goto L37
            java.lang.String r1 = "widevineCertificateUrl"
            java.lang.String r0 = r0.getString(r1)
            if (r0 != 0) goto L36
            goto L37
        L36:
            return r0
        L37:
            java.lang.String r0 = "https://play.itunes.apple.com/WebObjects/MZPlay.woa/wa/widevineCert"
            return r0
    }

    private final java.lang.String getPlaybackAssetsDirectory() {
            r2 = this;
            android.content.Context r2 = r2.context
            java.io.File r2 = r2.getFilesDir()
            java.lang.String r0 = java.io.File.separator
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r2)
            r1.append(r0)
            java.lang.String r2 = "playback_assets"
            r1.append(r2)
            java.lang.String r2 = r1.toString()
            return r2
    }

    private final byte[] readCertificateFromLocalFile(java.lang.String r5) {
            r4 = this;
            r0 = 0
            byte[] r0 = new byte[r0]
            com.apple.android.music.playback.util.FileUtils r1 = new com.apple.android.music.playback.util.FileUtils     // Catch: java.lang.Exception -> L27
            android.content.Context r2 = r4.context     // Catch: java.lang.Exception -> L27
            r1.<init>(r2)     // Catch: java.lang.Exception -> L27
            java.lang.String r4 = r4.getPlaybackAssetsDirectory()     // Catch: java.lang.Exception -> L27
            java.lang.String r2 = java.io.File.separator     // Catch: java.lang.Exception -> L27
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L27
            r3.<init>()     // Catch: java.lang.Exception -> L27
            r3.append(r4)     // Catch: java.lang.Exception -> L27
            r3.append(r2)     // Catch: java.lang.Exception -> L27
            r3.append(r5)     // Catch: java.lang.Exception -> L27
            java.lang.String r4 = r3.toString()     // Catch: java.lang.Exception -> L27
            byte[] r4 = r1.readFromFile(r4)     // Catch: java.lang.Exception -> L27
            return r4
        L27:
            r4 = move-exception
            r4.getMessage()
            return r0
    }

    private final byte[] readCertificateFromRemote(java.lang.String r3) {
            r2 = this;
            kotlin.jvm.internal.F r2 = new kotlin.jvm.internal.F
            r2.<init>()
            r0 = 0
            byte[] r0 = new byte[r0]
            r2.f62969a = r0
            com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager$readCertificateFromRemote$1 r0 = new com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager$readCertificateFromRemote$1
            r1 = 0
            r0.<init>(r2, r3, r1)
            Nj.C1699g.e(r0)
            T r2 = r2.f62969a
            byte[] r2 = (byte[]) r2
            return r2
    }

    private final void writeCertificateToLocalFile(java.lang.String r4, byte[] r5) {
            r3 = this;
            com.apple.android.music.playback.util.FileUtils r0 = new com.apple.android.music.playback.util.FileUtils     // Catch: java.lang.Exception -> L26
            android.content.Context r1 = r3.context     // Catch: java.lang.Exception -> L26
            r0.<init>(r1)     // Catch: java.lang.Exception -> L26
            java.lang.String r3 = r3.getPlaybackAssetsDirectory()     // Catch: java.lang.Exception -> L26
            r0.createDirectoryIfNeeded(r3)     // Catch: java.lang.Exception -> L26
            java.lang.String r1 = java.io.File.separator     // Catch: java.lang.Exception -> L26
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L26
            r2.<init>()     // Catch: java.lang.Exception -> L26
            r2.append(r3)     // Catch: java.lang.Exception -> L26
            r2.append(r1)     // Catch: java.lang.Exception -> L26
            r2.append(r4)     // Catch: java.lang.Exception -> L26
            java.lang.String r3 = r2.toString()     // Catch: java.lang.Exception -> L26
            r0.writeToFile(r3, r5)     // Catch: java.lang.Exception -> L26
            return
        L26:
            r3 = move-exception
            r3.getMessage()
            return
    }

    public final synchronized byte[] fetchCertificate(p509z3.C7059w r5, com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager.CertType r6) {
            r4 = this;
            monitor-enter(r4)
            java.lang.String r0 = "mediaItem"
            kotlin.jvm.internal.l.g(r5, r0)     // Catch: java.lang.Throwable -> L38
            java.lang.String r0 = "certType"
            kotlin.jvm.internal.l.g(r6, r0)     // Catch: java.lang.Throwable -> L38
            r6.name()     // Catch: java.lang.Throwable -> L38
            java.lang.String r0 = r4.getCertFilename(r6)     // Catch: java.lang.Throwable -> L38
            byte[] r0 = r4.readCertificateFromLocalFile(r0)     // Catch: java.lang.Throwable -> L38
            int r1 = r0.length     // Catch: java.lang.Throwable -> L38
            r2 = 0
            r3 = 1
            if (r1 != 0) goto L1d
            r1 = r3
            goto L1e
        L1d:
            r1 = r2
        L1e:
            if (r1 != 0) goto L22
            monitor-exit(r4)
            return r0
        L22:
            java.lang.String r5 = r4.getCertUrl(r5, r6)     // Catch: java.lang.Throwable -> L38
            byte[] r5 = r4.readCertificateFromRemote(r5)     // Catch: java.lang.Throwable -> L38
            int r0 = r5.length     // Catch: java.lang.Throwable -> L38
            if (r0 != 0) goto L2e
            r2 = r3
        L2e:
            if (r2 != 0) goto L3a
            java.lang.String r6 = r4.getCertFilename(r6)     // Catch: java.lang.Throwable -> L38
            r4.writeCertificateToLocalFile(r6, r5)     // Catch: java.lang.Throwable -> L38
            goto L3a
        L38:
            r5 = move-exception
            goto L3c
        L3a:
            monitor-exit(r4)
            return r5
        L3c:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L38
            throw r5
    }

    public final void removeCertFile(com.apple.android.music.playback.player.drm.PlayerPlaybackCertManager.CertType r2) {
            r1 = this;
            java.lang.String r0 = "certType"
            kotlin.jvm.internal.l.g(r2, r0)
            r2.name()
            java.lang.String r2 = r1.getCertFilePath(r2)
            com.apple.android.music.playback.util.FileUtils r0 = new com.apple.android.music.playback.util.FileUtils
            android.content.Context r1 = r1.context
            r0.<init>(r1)
            r0.deleteFile(r2)
            return
    }
}
