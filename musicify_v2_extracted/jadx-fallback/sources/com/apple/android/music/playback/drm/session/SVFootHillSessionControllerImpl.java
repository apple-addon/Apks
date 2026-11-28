package com.apple.android.music.playback.drm.session;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001BC\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010!\u001a\u00020\"H\u0016J0\u0010#\u001a\u00020$2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u00112\b\u0010%\u001a\u0004\u0018\u00010\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u0011H\u0016J\n\u0010&\u001a\u0004\u0018\u00010\u0011H\u0016J\n\u0010'\u001a\u0004\u0018\u00010\u0011H\u0016J\n\u0010(\u001a\u0004\u0018\u00010\u0011H\u0016J\n\u0010)\u001a\u0004\u0018\u00010\u0011H\u0016J\u0018\u0010*\u001a\u00020\"2\u0006\u0010+\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u0011H\u0016J\u001e\u0010-\u001a\u00020\u001c2\u0006\u0010+\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010.J*\u0010/\u001a\u00020\"2\u0006\u00100\u001a\u00020\u00112\u0006\u00101\u001a\u00020\u00112\b\u00102\u001a\u0004\u0018\u00010\u00112\u0006\u00103\u001a\u00020\"H\u0016JP\u00104\u001a\u00020\u001e2\u0006\u00100\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u00112\u0006\u00105\u001a\u00020\u00112\u0006\u00106\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u00112\b\u00102\u001a\u0004\u0018\u00010\u00112\u0006\u00107\u001a\u00020\"H\u0096@¢\u0006\u0002\u00108JH\u00104\u001a\u00020\u001e2\u0006\u00100\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u00112\u0006\u00105\u001a\u00020\u00112\u0006\u00106\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u00112\b\u00102\u001a\u0004\u0018\u00010\u0011H\u0096@¢\u0006\u0002\u00109J\n\u0010:\u001a\u0004\u0018\u00010\u001eH\u0016J\u0012\u0010;\u001a\u0004\u0018\u00010\u001e2\u0006\u0010<\u001a\u00020\u0011H\u0016J\u0010\u0010=\u001a\u00020\"2\u0006\u0010<\u001a\u00020\u0011H\u0016J\u0010\u0010>\u001a\u00020$2\u0006\u00100\u001a\u00020\u0011H\u0016J\u0010\u0010?\u001a\u00020$2\u0006\u0010@\u001a\u00020\u0011H\u0016J\b\u0010A\u001a\u00020$H\u0016J\b\u0010B\u001a\u00020\u0011H\u0016J\u0012\u0010C\u001a\u0004\u0018\u00010\u00112\u0006\u0010+\u001a\u00020\u0011H\u0002J(\u0010D\u001a\u00020$2\u0006\u00100\u001a\u00020\u00112\u0006\u0010E\u001a\u00020\u00112\u0006\u00105\u001a\u00020\u00112\u0006\u0010F\u001a\u00020\"H\u0002J,\u0010G\u001a\u0004\u0018\u00010\u001e2\u0006\u00100\u001a\u00020\u00112\u0006\u00101\u001a\u00020\u00112\b\u00102\u001a\u0004\u0018\u00010\u00112\u0006\u00103\u001a\u00020\"H\u0002J\u0012\u0010H\u001a\u0004\u0018\u00010\u001e2\u0006\u00103\u001a\u00020\"H\u0002J\u0010\u0010I\u001a\u00020\"2\u0006\u0010J\u001a\u00020\u001eH\u0002J\u0018\u0010K\u001a\u00020\u00112\u0006\u00100\u001a\u00020\u00112\u0006\u00101\u001a\u00020\u0011H\u0002J\u001c\u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110M2\u0006\u0010@\u001a\u00020\u0011H\u0002J\u0010\u0010N\u001a\u00020$2\u0006\u00100\u001a\u00020\u0011H\u0002J\u0010\u0010O\u001a\u00020$2\u0006\u0010P\u001a\u00020 H\u0002JX\u0010Q\u001a\u00020\u001e2\u0006\u00100\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u00112\u0006\u00105\u001a\u00020\u00112\u0006\u00106\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u00112\u0006\u0010E\u001a\u00020\u00112\u0006\u0010R\u001a\u00020\"2\b\u00102\u001a\u0004\u0018\u00010\u0011H\u0082@¢\u0006\u0002\u0010SJN\u0010T\u001a\u00020\u001e2\u0006\u00100\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u00112\u0006\u00105\u001a\u00020\u00112\u0006\u00106\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u00112\u0006\u0010E\u001a\u00020\u00112\u0006\u0010R\u001a\u00020\"H\u0082@¢\u0006\u0002\u00108J\u0018\u0010U\u001a\u00020$2\u0006\u0010+\u001a\u00020\u00112\u0006\u0010V\u001a\u00020\u001cH\u0002J\u0010\u0010W\u001a\u00020$2\u0006\u0010+\u001a\u00020\u0011H\u0002J\u001a\u0010X\u001a\u00020$2\u0006\u0010J\u001a\u00020\u001e2\b\u00102\u001a\u0004\u0018\u00010\u0011H\u0002J\u0010\u0010Y\u001a\u00020$2\u0006\u0010J\u001a\u00020\u001eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0010\u001a\n \u0012*\u0004\u0018\u00010\u00110\u0011X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u001c0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u001e0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u001e0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006Z"}, d2 = {"Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;", "Lcom/apple/android/music/playback/drm/session/SVFootHillSessionController;", "playerContext", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "leaseManager", "Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;", "footHillLibraryPtr", "Lcom/apple/android/music/foothill/javanative/SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr;", "drmCache", "Lcom/apple/android/music/playback/drm/cache/DrmCache;", "drmNetworking", "Lcom/apple/android/music/playback/drm/network/DrmNetworking;", "playbackStoreConfiguration", "Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;", "<init>", "(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;Lcom/apple/android/music/foothill/javanative/SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr;Lcom/apple/android/music/playback/drm/cache/DrmCache;Lcom/apple/android/music/playback/drm/network/DrmNetworking;Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;)V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "TIME_IN_HRS_TO_CLEAR_IN_MEMORY_KEY_IF_NOT_EXPIRED", "", "assetCertificateUrl", "radioCertificateUrl", "sharedLicenseKeyServerUrl", "sharedLicenseKeyUri", "certificateUrlToCertificateData", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/apple/android/music/playback/drm/model/CertificateData;", "assetIdLicenseKeyUriToLicenseKeyData", "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "expiredLicenseKeyHashToNewLicenseKeyData", "", "hasInitAssetUrls", "", "saveInitAssetUrls", "", "licenseServerUrl", "getAssetCertificateUrl", "getRadioCertificateUrl", "getSharedLicenseKeyServerUrl", "getSharedLicenseKeyUri", "hasValidCertificateData", "certificateUrl", "keyVersion", "provisionCertificate", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hasValidLocalLicenseKey", "assetId", "keyUri", "licenseKeyDir", "canUseOfflineKey", "provisionLicenseKey", "licenseKeyUri", "keyServerProtocol", "ignoreCache", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkExpiredDecryptionKeys", "obtainNewLicense", "key", "hasNewLicense", "releaseSource", "clear", "assetIdLicenseKeyUri", "release", "toString", "getCertificate", "prepareLeaseOrThrow", "certificate", "hasValidLocalData", "getValidLocalLicenseKeyData", "getSharedLicenseKeyData", "isLicenseScheduledForRefresh", "licenseKeyData", "composeLicenseDataMapKey", "decomposeLicenseDataMapKey", "Lkotlin/Pair;", "clearKeysInMemory", "removeExpiredKeysIfAvailable", "keyHashCode", "prepareLicenseKeyData", "isOfflineKey", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchLicenseKeyDataFromNetwork", "writeCertificateToMemoryAndCache", "certData", "clearCertificateFromMemoryAndCache", "writeLicenseKeyDataToDirectory", "clearLicenseKeyDataFromCache", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SVFootHillSessionControllerImpl implements com.apple.android.music.playback.drm.session.SVFootHillSessionController {
    private final java.lang.String TAG;
    private final double TIME_IN_HRS_TO_CLEAR_IN_MEMORY_KEY_IF_NOT_EXPIRED;
    private java.lang.String assetCertificateUrl;
    private final java.util.concurrent.ConcurrentHashMap<java.lang.String, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> assetIdLicenseKeyUriToLicenseKeyData;
    private final java.util.concurrent.ConcurrentHashMap<java.lang.String, com.apple.android.music.playback.drm.model.CertificateData> certificateUrlToCertificateData;
    private final com.apple.android.music.playback.drm.cache.DrmCache drmCache;
    private final com.apple.android.music.playback.drm.network.DrmNetworking drmNetworking;
    private final java.util.concurrent.ConcurrentHashMap<java.lang.Integer, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> expiredLicenseKeyHashToNewLicenseKeyData;
    private final com.apple.android.music.foothill.javanative.SVFootHillSessionCtrlJNI.SVFootHillSessionCtrlPtr footHillLibraryPtr;
    private final com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager leaseManager;
    private final com.apple.android.music.playback.configurations.PlaybackStoreConfiguration playbackStoreConfiguration;
    private final com.apple.android.music.playback.player.MediaPlayerContext playerContext;
    private java.lang.String radioCertificateUrl;
    private java.lang.String sharedLicenseKeyServerUrl;
    private java.lang.String sharedLicenseKeyUri;

    /* JADX INFO: renamed from: com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl$fetchLicenseKeyDataFromNetwork$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl", f = "SVFootHillSessionControllerImpl.kt", l = {573}, m = "fetchLicenseKeyDataFromNetwork")
    public static final class AnonymousClass1 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        java.lang.Object L$4;
        java.lang.Object L$5;
        boolean Z$0;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl this$0;

        public AnonymousClass1(com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                r10 = this;
                r10.result = r11
                int r11 = r10.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r11 = r11 | r0
                r10.label = r11
                com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl r0 = r10.this$0
                r7 = 0
                r8 = 0
                r1 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                r5 = 0
                r6 = 0
                r9 = r10
                java.lang.Object r10 = com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl.access$fetchLicenseKeyDataFromNetwork(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
                return r10
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl$prepareLicenseKeyData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl", f = "SVFootHillSessionControllerImpl.kt", l = {519}, m = "prepareLicenseKeyData")
    public static final class C38491 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        java.lang.Object L$4;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl this$0;

        public C38491(com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl.C38491> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                r11 = this;
                r11.result = r12
                int r12 = r11.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r12 = r12 | r0
                r11.label = r12
                com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl r0 = r11.this$0
                r8 = 0
                r9 = 0
                r1 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                r5 = 0
                r6 = 0
                r7 = 0
                r10 = r11
                java.lang.Object r11 = com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl.access$prepareLicenseKeyData(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
                return r11
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl$provisionCertificate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl", f = "SVFootHillSessionControllerImpl.kt", l = {99}, m = "provisionCertificate")
    public static final class C38501 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl this$0;

        public C38501(com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl.C38501> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.provisionCertificate(r0, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl$provisionLicenseKey$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl", f = "SVFootHillSessionControllerImpl.kt", l = {150, 164, 179}, m = "provisionLicenseKey")
    public static final class C38511 extends p150gi.c {
        int I$0;
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        java.lang.Object L$4;
        java.lang.Object L$5;
        java.lang.Object L$6;
        java.lang.Object L$7;
        java.lang.Object L$8;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl this$0;

        public C38511(com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl.C38511> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                r10 = this;
                r10.result = r11
                int r11 = r10.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r11 = r11 | r0
                r10.label = r11
                com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl r0 = r10.this$0
                r7 = 0
                r8 = 0
                r1 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                r5 = 0
                r6 = 0
                r9 = r10
                java.lang.Object r10 = r0.provisionLicenseKey(r1, r2, r3, r4, r5, r6, r7, r8, r9)
                return r10
        }
    }

    public SVFootHillSessionControllerImpl(com.apple.android.music.playback.player.MediaPlayerContext r11) {
            r10 = this;
            java.lang.String r0 = "playerContext"
            kotlin.jvm.internal.l.g(r11, r0)
            r8 = 62
            r9 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r1 = r10
            r2 = r11
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    public SVFootHillSessionControllerImpl(com.apple.android.music.playback.player.MediaPlayerContext r11, com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager r12) {
            r10 = this;
            java.lang.String r0 = "playerContext"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "leaseManager"
            kotlin.jvm.internal.l.g(r12, r0)
            r8 = 60
            r9 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r1 = r10
            r2 = r11
            r3 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    public SVFootHillSessionControllerImpl(com.apple.android.music.playback.player.MediaPlayerContext r11, com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager r12, com.apple.android.music.foothill.javanative.SVFootHillSessionCtrlJNI.SVFootHillSessionCtrlPtr r13) {
            r10 = this;
            java.lang.String r0 = "playerContext"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "leaseManager"
            kotlin.jvm.internal.l.g(r12, r0)
            java.lang.String r0 = "footHillLibraryPtr"
            kotlin.jvm.internal.l.g(r13, r0)
            r8 = 56
            r9 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    public SVFootHillSessionControllerImpl(com.apple.android.music.playback.player.MediaPlayerContext r11, com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager r12, com.apple.android.music.foothill.javanative.SVFootHillSessionCtrlJNI.SVFootHillSessionCtrlPtr r13, com.apple.android.music.playback.drm.cache.DrmCache r14) {
            r10 = this;
            java.lang.String r0 = "playerContext"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "leaseManager"
            kotlin.jvm.internal.l.g(r12, r0)
            java.lang.String r0 = "footHillLibraryPtr"
            kotlin.jvm.internal.l.g(r13, r0)
            java.lang.String r0 = "drmCache"
            kotlin.jvm.internal.l.g(r14, r0)
            r8 = 48
            r9 = 0
            r6 = 0
            r7 = 0
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    public SVFootHillSessionControllerImpl(com.apple.android.music.playback.player.MediaPlayerContext r11, com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager r12, com.apple.android.music.foothill.javanative.SVFootHillSessionCtrlJNI.SVFootHillSessionCtrlPtr r13, com.apple.android.music.playback.drm.cache.DrmCache r14, com.apple.android.music.playback.drm.network.DrmNetworking r15) {
            r10 = this;
            java.lang.String r0 = "playerContext"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "leaseManager"
            kotlin.jvm.internal.l.g(r12, r0)
            java.lang.String r0 = "footHillLibraryPtr"
            kotlin.jvm.internal.l.g(r13, r0)
            java.lang.String r0 = "drmCache"
            kotlin.jvm.internal.l.g(r14, r0)
            java.lang.String r0 = "drmNetworking"
            kotlin.jvm.internal.l.g(r15, r0)
            r8 = 32
            r9 = 0
            r7 = 0
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    public SVFootHillSessionControllerImpl(com.apple.android.music.playback.player.MediaPlayerContext r2, com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager r3, com.apple.android.music.foothill.javanative.SVFootHillSessionCtrlJNI.SVFootHillSessionCtrlPtr r4, com.apple.android.music.playback.drm.cache.DrmCache r5, com.apple.android.music.playback.drm.network.DrmNetworking r6, com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r7) {
            r1 = this;
            java.lang.String r0 = "playerContext"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "leaseManager"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "footHillLibraryPtr"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "drmCache"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "drmNetworking"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "playbackStoreConfiguration"
            kotlin.jvm.internal.l.g(r7, r0)
            r1.<init>()
            r1.playerContext = r2
            r1.leaseManager = r3
            r1.footHillLibraryPtr = r4
            r1.drmCache = r5
            r1.drmNetworking = r6
            r1.playbackStoreConfiguration = r7
            java.lang.String r2 = "SVFootHillSessionControllerImpl"
            r1.TAG = r2
            r2 = 4598175219545276416(0x3fd0000000000000, double:0.25)
            r1.TIME_IN_HRS_TO_CLEAR_IN_MEMORY_KEY_IF_NOT_EXPIRED = r2
            java.util.concurrent.ConcurrentHashMap r2 = new java.util.concurrent.ConcurrentHashMap
            r2.<init>()
            r1.certificateUrlToCertificateData = r2
            java.util.concurrent.ConcurrentHashMap r2 = new java.util.concurrent.ConcurrentHashMap
            r2.<init>()
            r1.assetIdLicenseKeyUriToLicenseKeyData = r2
            java.util.concurrent.ConcurrentHashMap r2 = new java.util.concurrent.ConcurrentHashMap
            r2.<init>()
            r1.expiredLicenseKeyHashToNewLicenseKeyData = r2
            return
    }

    public /* synthetic */ SVFootHillSessionControllerImpl(com.apple.android.music.playback.player.MediaPlayerContext r7, com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager r8, com.apple.android.music.foothill.javanative.SVFootHillSessionCtrlJNI.SVFootHillSessionCtrlPtr r9, com.apple.android.music.playback.drm.cache.DrmCache r10, com.apple.android.music.playback.drm.network.DrmNetworking r11, com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r12, int r13, kotlin.jvm.internal.C5263g r14) {
            r6 = this;
            r14 = r13 & 2
            if (r14 == 0) goto Lf
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl r0 = new com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl
            r4 = 6
            r5 = 0
            r2 = 0
            r3 = 0
            r1 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            r8 = r0
        Lf:
            r14 = r13 & 4
            if (r14 == 0) goto L17
            com.apple.android.music.foothill.javanative.SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr r9 = com.apple.android.music.foothill.javanative.SVFootHillSessionCtrlJNI.SVFootHillSessionCtrlPtr.instance()
        L17:
            r14 = r13 & 8
            if (r14 == 0) goto L20
            com.apple.android.music.playback.drm.cache.PlayerDrmCache r10 = new com.apple.android.music.playback.drm.cache.PlayerDrmCache
            r10.<init>(r7)
        L20:
            r14 = r13 & 16
            if (r14 == 0) goto L2a
            com.apple.android.music.playback.drm.network.DrmNetworkingFactory r11 = com.apple.android.music.playback.drm.network.DrmNetworkingFactory.INSTANCE
            com.apple.android.music.playback.drm.network.DrmNetworking r11 = r11.create(r7, r8)
        L2a:
            r13 = r13 & 32
            if (r13 == 0) goto L34
            com.apple.android.music.playback.configuration.PlaybackStoreConfigurationImpl$Companion r12 = com.apple.android.music.playback.configuration.PlaybackStoreConfigurationImpl.Companion
            com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r12 = r12.getInstance()
        L34:
            r6.<init>(r7, r8, r9, r10, r11, r12)
            return
    }

    public static final /* synthetic */ java.lang.Object access$fetchLicenseKeyDataFromNetwork(com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl r0, java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, boolean r8, kotlin.coroutines.Continuation r9) {
            java.lang.Object r0 = r0.fetchLicenseKeyDataFromNetwork(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$prepareLicenseKeyData(com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl r0, java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, boolean r8, java.lang.String r9, kotlin.coroutines.Continuation r10) {
            java.lang.Object r0 = r0.prepareLicenseKeyData(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r0
    }

    private final void clearCertificateFromMemoryAndCache(java.lang.String r2) {
            r1 = this;
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.apple.android.music.playback.drm.model.CertificateData> r0 = r1.certificateUrlToCertificateData
            r0.remove(r2)
            java.lang.String r0 = r1.assetCertificateUrl
            boolean r0 = kotlin.jvm.internal.l.c(r2, r0)
            if (r0 == 0) goto L13
            com.apple.android.music.playback.drm.cache.DrmCache r1 = r1.drmCache
            r1.clearAssetCertificateData()
            return
        L13:
            java.lang.String r0 = r1.radioCertificateUrl
            boolean r2 = kotlin.jvm.internal.l.c(r2, r0)
            if (r2 == 0) goto L20
            com.apple.android.music.playback.drm.cache.DrmCache r1 = r1.drmCache
            r1.clearRadioCertificateData()
        L20:
            return
    }

    private final void clearKeysInMemory(java.lang.String r5) {
            r4 = this;
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> r0 = r4.assetIdLicenseKeyUriToLicenseKeyData
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        La:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L3f
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r1 = r1.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> r2 = r4.assetIdLicenseKeyUriToLicenseKeyData
            java.lang.Object r2 = r2.get(r1)
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r2 = (com.google.android.exoplayer2.drm.appledrm.LicenseKeyData) r2
            if (r2 != 0) goto L27
            goto La
        L27:
            r3 = 0
            boolean r3 = Gj.w.E(r1, r5, r3)
            if (r3 == 0) goto La
            java.lang.String r2 = r2.getKey()
            int r2 = r2.hashCode()
            r4.removeExpiredKeysIfAvailable(r2)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> r2 = r4.assetIdLicenseKeyUriToLicenseKeyData
            r2.remove(r1)
            goto La
        L3f:
            return
    }

    private final void clearLicenseKeyDataFromCache(com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r3) {
            r2 = this;
            java.lang.String r0 = r3.getKeyUri()
            java.lang.String r1 = r2.sharedLicenseKeyUri
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L12
            com.apple.android.music.playback.drm.cache.DrmCache r2 = r2.drmCache
            r2.clearSharedLicenseKeyData()
            return
        L12:
            com.apple.android.music.playback.drm.cache.DrmCache r2 = r2.drmCache
            java.lang.String r3 = r3.getAssetId()
            r2.clearContentLicenseKeyData(r3)
            return
    }

    private final java.lang.String composeLicenseDataMapKey(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            java.lang.String r0 = "__"
            java.lang.String r0 = J3.C1334e.a(r1, r0, r2)
            return r0
    }

    private final kotlin.Pair<java.lang.String, java.lang.String> decomposeLicenseDataMapKey(java.lang.String r3) {
            r2 = this;
            java.lang.String r2 = "__"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r0 = 6
            java.util.List r2 = Gj.A.a0(r3, r2, r0)
            int r0 = r2.size()
            r1 = 2
            if (r0 != r1) goto L26
            r3 = 0
            java.lang.Object r3 = r2.get(r3)
            java.lang.String r3 = (java.lang.String) r3
            r0 = 1
            java.lang.Object r2 = r2.get(r0)
            java.lang.String r2 = (java.lang.String) r2
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r3, r2)
            return r0
        L26:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "decomposeLicenseDataMapKey() invalid parameter: "
            java.lang.String r3 = r0.concat(r3)
            r2.<init>(r3)
            throw r2
    }

    private final java.lang.Object fetchLicenseKeyDataFromNetwork(java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, boolean r26, kotlin.coroutines.Continuation<? super com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> r27) {
            r18 = this;
            r1 = r18
            r9 = r19
            r4 = r21
            r0 = r25
            r2 = r27
            java.lang.String r3 = "Exchange data is invalid. spc: "
            java.lang.String r12 = "Error creating decryption key "
            boolean r5 = r2 instanceof com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl.AnonymousClass1
            if (r5 == 0) goto L22
            r5 = r2
            com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl$fetchLicenseKeyDataFromNetwork$1 r5 = (com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl.AnonymousClass1) r5
            int r6 = r5.label
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            r8 = r6 & r7
            if (r8 == 0) goto L22
            int r6 = r6 - r7
            r5.label = r6
        L20:
            r11 = r5
            goto L28
        L22:
            com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl$fetchLicenseKeyDataFromNetwork$1 r5 = new com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl$fetchLicenseKeyDataFromNetwork$1
            r5.<init>(r1, r2)
            goto L20
        L28:
            java.lang.Object r2 = r11.result
            fi.a r13 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r11.label
            java.lang.String r14 = ", extras: "
            r15 = 0
            r6 = 1
            if (r5 == 0) goto L6a
            if (r5 != r6) goto L62
            boolean r0 = r11.Z$0
            java.lang.Object r1 = r11.L$5
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r3 = r11.L$4
            com.apple.android.music.foothill.javanative.SVFootHillPExchangeDataJNI$SVFootHillPExchangeDataPtr r3 = (com.apple.android.music.foothill.javanative.SVFootHillPExchangeDataJNI.SVFootHillPExchangeDataPtr) r3
            java.lang.Object r4 = r11.L$3
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r11.L$2
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r7 = r11.L$1
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r8 = r11.L$0
            com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl r8 = (com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl) r8
            p020ai.r.b(r2)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5e
            r17 = r1
            r15 = r6
            r1 = r0
            r0 = r4
            goto Le4
        L5a:
            r0 = move-exception
        L5b:
            r2 = r6
            goto L26c
        L5e:
            r0 = move-exception
            r2 = r6
            goto L265
        L62:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L6a:
            p020ai.r.b(r2)
            com.apple.android.music.foothill.javanative.SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr r2 = r1.footHillLibraryPtr
            r5 = r23
            com.apple.android.music.foothill.javanative.SVFootHillPExchangeDataJNI$SVFootHillPExchangeDataPtr r2 = r2.createServerPlaybackContext(r0, r4, r9, r5)
            if (r2 == 0) goto L85
            r2.deallocate(r15)     // Catch: java.lang.Throwable -> L7b java.lang.Exception -> L7e
            goto L85
        L7b:
            r0 = move-exception
            r3 = r2
            goto L5b
        L7e:
            r0 = move-exception
            r8 = r1
            r3 = r2
            r2 = r6
            r7 = r9
            goto L265
        L85:
            if (r2 == 0) goto L249
            com.apple.android.music.foothill.javanative.SVFootHillPExchangeDataJNI$SVFootHillPExchangeData r7 = r2.get()     // Catch: java.lang.Throwable -> L1fb java.lang.Exception -> L200
            if (r7 == 0) goto L249
            r8 = r7
            java.lang.String r7 = r8.spc()     // Catch: java.lang.Throwable -> L1fb java.lang.Exception -> L200
            java.lang.String r10 = r8.movieId()     // Catch: java.lang.Throwable -> L1fb java.lang.Exception -> L200
            int r15 = r8.errorCode()     // Catch: java.lang.Throwable -> L1fb java.lang.Exception -> L200
            java.lang.String r8 = r8.extras()     // Catch: java.lang.Throwable -> L1fb java.lang.Exception -> L200
            if (r7 == 0) goto L1f5
            int r16 = r7.length()     // Catch: java.lang.Throwable -> L1fb java.lang.Exception -> L200
            if (r16 == 0) goto L1f5
            if (r10 == 0) goto L1f5
            int r16 = r10.length()     // Catch: java.lang.Throwable -> L1fb java.lang.Exception -> L200
            if (r16 == 0) goto L1f5
            if (r15 != 0) goto L1f5
            r7.length()     // Catch: java.lang.Throwable -> L1eb java.lang.Exception -> L1f0
            com.apple.android.music.playback.drm.network.DrmNetworking r3 = r1.drmNetworking     // Catch: java.lang.Throwable -> L1eb java.lang.Exception -> L1f0
            r11.L$0 = r1     // Catch: java.lang.Throwable -> L1eb java.lang.Exception -> L1f0
            r11.L$1 = r9     // Catch: java.lang.Throwable -> L1eb java.lang.Exception -> L1f0
            r11.L$2 = r4     // Catch: java.lang.Throwable -> L1eb java.lang.Exception -> L1f0
            r11.L$3 = r0     // Catch: java.lang.Throwable -> L1eb java.lang.Exception -> L1f0
            r11.L$4 = r2     // Catch: java.lang.Throwable -> L1eb java.lang.Exception -> L1f0
            r11.L$5 = r10     // Catch: java.lang.Throwable -> L1eb java.lang.Exception -> L1f0
            r8 = r26
            r11.Z$0 = r8     // Catch: java.lang.Throwable -> L1eb java.lang.Exception -> L1f0
            r11.label = r6     // Catch: java.lang.Throwable -> L1eb java.lang.Exception -> L1f0
            r16 = r2
            r2 = r3
            r15 = r6
            r17 = r10
            r3 = r20
            r10 = r24
            r6 = r5
            r5 = r22
            java.lang.Object r2 = r2.getLicenseKeyData(r3, r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L1dc java.lang.Exception -> L1e2
            if (r2 != r13) goto Ldb
            return r13
        Ldb:
            r7 = r19
            r5 = r21
            r8 = r1
            r3 = r16
            r1 = r26
        Le4:
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r2 = (com.google.android.exoplayer2.drm.appledrm.LicenseKeyData) r2     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L160
            java.lang.String r4 = r8.TAG     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L160
            r2.getAssetId()     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L160
            r2.getCreationTimeInMillis()     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L160
            r2.getRenewAfterInSecs()     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L160
            r2.getExpiryTimeInMillis()     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L160
            java.lang.String r4 = r2.getKey()     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L160
            r4.length()     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L160
            com.apple.android.music.foothill.javanative.SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr r4 = r8.footHillLibraryPtr     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L160
            java.lang.String r6 = r2.getKey()     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L160
            r19 = r0
            r24 = r1
            r18 = r4
            r21 = r5
            r20 = r6
            r23 = r7
            r22 = r17
            com.apple.android.music.foothill.javanative.SVFootHillPKeyJNI$SVFootHillPKeyPtr r0 = r18.createLicenseSessionData(r19, r20, r21, r22, r23, r24)     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L1d8
            r7 = r23
            if (r0 == 0) goto L1be
            com.apple.android.music.foothill.javanative.SVFootHillPKeyJNI$SVFootHillPKey r0 = r0.get()     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L160
            if (r0 == 0) goto L164
            int r1 = r0.errorCode()     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L160
            if (r1 != 0) goto L164
            java.lang.String r1 = r0.contextKey()     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L160
            if (r1 == 0) goto L164
            int r1 = r1.length()     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L160
            if (r1 != 0) goto L130
            goto L164
        L130:
            r0.extras()     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L160
            java.lang.String r0 = r0.contextKey()     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L160
            java.lang.String r1 = "contextKey(...)"
            kotlin.jvm.internal.l.f(r0, r1)     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L160
            long r4 = r2.getRenewAfterInSecs()     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L160
            long r9 = r2.getCreationTimeInMillis()     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L160
            long r11 = r2.getExpiryTimeInMillis()     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L160
            r19 = r0
            r18 = r2
            r20 = r4
            r22 = r9
            r24 = r11
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r0 = r18.copyWithNewDecryptionKey(r19, r20, r22, r24)     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L160
            if (r3 == 0) goto L15b
            r3.deallocate(r15)
        L15b:
            return r0
        L15c:
            r0 = move-exception
            r2 = r15
            goto L26c
        L160:
            r0 = move-exception
        L161:
            r2 = r15
            goto L265
        L164:
            r1 = 0
            if (r0 == 0) goto L171
            int r2 = r0.errorCode()     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L160
            java.lang.Integer r4 = new java.lang.Integer     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L160
            r4.<init>(r2)     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L160
            goto L172
        L171:
            r4 = r1
        L172:
            if (r0 == 0) goto L179
            java.lang.String r2 = r0.contextKey()     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L160
            goto L17a
        L179:
            r2 = r1
        L17a:
            if (r2 == 0) goto L185
            int r2 = r2.length()     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L160
            if (r2 != 0) goto L183
            goto L185
        L183:
            r2 = 0
            goto L186
        L185:
            r2 = r15
        L186:
            if (r0 == 0) goto L18c
            java.lang.String r1 = r0.extras()     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L160
        L18c:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L160
            r0.<init>(r12)     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L160
            r0.append(r4)     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L160
            java.lang.String r4 = ". keyIsEmpty: "
            r0.append(r4)     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L160
            r0.append(r2)     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L160
            r0.append(r14)     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L160
            r0.append(r1)     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L160
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L160
            com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException r1 = new com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L160
            r2 = 4
            r4 = 0
            r5 = -1
            r6 = 0
            r20 = r0
            r18 = r1
            r22 = r2
            r23 = r4
            r19 = r5
            r21 = r6
            r18.<init>(r19, r20, r21, r22, r23)     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L160
            r0 = r18
            throw r0     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L160
        L1be:
            java.lang.String r0 = "keyPtr is invalid. footHillPKeyPtr is null"
            com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException r1 = new com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L160
            r2 = 4
            r4 = 0
            r5 = -1
            r6 = 0
            r20 = r0
            r18 = r1
            r22 = r2
            r23 = r4
            r19 = r5
            r21 = r6
            r18.<init>(r19, r20, r21, r22, r23)     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L160
            r0 = r18
            throw r0     // Catch: java.lang.Throwable -> L15c java.lang.Exception -> L160
        L1d8:
            r0 = move-exception
            r7 = r23
            goto L161
        L1dc:
            r0 = move-exception
        L1dd:
            r2 = r15
        L1de:
            r3 = r16
            goto L26c
        L1e2:
            r0 = move-exception
        L1e3:
            r7 = r19
            r8 = r1
            r2 = r15
        L1e7:
            r3 = r16
            goto L265
        L1eb:
            r0 = move-exception
            r16 = r2
            r15 = r6
            goto L1dd
        L1f0:
            r0 = move-exception
            r16 = r2
            r15 = r6
            goto L1e3
        L1f5:
            r16 = r2
            r2 = r6
            r17 = r10
            goto L208
        L1fb:
            r0 = move-exception
            r16 = r2
            r2 = r6
            goto L1de
        L200:
            r0 = move-exception
            r16 = r2
            r2 = r6
        L204:
            r7 = r19
            r8 = r1
            goto L1e7
        L208:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L245 java.lang.Exception -> L247
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L245 java.lang.Exception -> L247
            r0.append(r7)     // Catch: java.lang.Throwable -> L245 java.lang.Exception -> L247
            java.lang.String r3 = ", movieId: "
            r0.append(r3)     // Catch: java.lang.Throwable -> L245 java.lang.Exception -> L247
            r3 = r17
            r0.append(r3)     // Catch: java.lang.Throwable -> L245 java.lang.Exception -> L247
            java.lang.String r3 = ", errorCode: "
            r0.append(r3)     // Catch: java.lang.Throwable -> L245 java.lang.Exception -> L247
            r0.append(r15)     // Catch: java.lang.Throwable -> L245 java.lang.Exception -> L247
            r0.append(r14)     // Catch: java.lang.Throwable -> L245 java.lang.Exception -> L247
            r0.append(r8)     // Catch: java.lang.Throwable -> L245 java.lang.Exception -> L247
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L245 java.lang.Exception -> L247
            com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException r3 = new com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException     // Catch: java.lang.Throwable -> L245 java.lang.Exception -> L247
            r4 = 4
            r5 = 0
            r6 = -25
            r7 = 0
            r22 = r0
            r20 = r3
            r24 = r4
            r25 = r5
            r21 = r6
            r23 = r7
            r20.<init>(r21, r22, r23, r24, r25)     // Catch: java.lang.Throwable -> L245 java.lang.Exception -> L247
            r0 = r20
            throw r0     // Catch: java.lang.Throwable -> L245 java.lang.Exception -> L247
        L245:
            r0 = move-exception
            goto L1de
        L247:
            r0 = move-exception
            goto L204
        L249:
            r16 = r2
            r2 = r6
            com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException r0 = new com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException     // Catch: java.lang.Throwable -> L245 java.lang.Exception -> L247
            java.lang.String r3 = "Exchange Data is invalid. exchangeDataPtr is null"
            r4 = 4
            r5 = 0
            r6 = -25
            r7 = 0
            r20 = r0
            r22 = r3
            r24 = r4
            r25 = r5
            r21 = r6
            r23 = r7
            r20.<init>(r21, r22, r23, r24, r25)     // Catch: java.lang.Throwable -> L245 java.lang.Exception -> L247
            throw r0     // Catch: java.lang.Throwable -> L245 java.lang.Exception -> L247
        L265:
            com.apple.android.music.foothill.javanative.SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr r1 = r8.footHillLibraryPtr     // Catch: java.lang.Throwable -> L26b
            r1.clear(r7)     // Catch: java.lang.Throwable -> L26b
            throw r0     // Catch: java.lang.Throwable -> L26b
        L26b:
            r0 = move-exception
        L26c:
            if (r3 == 0) goto L271
            r3.deallocate(r2)
        L271:
            throw r0
    }

    private final java.lang.String getCertificate(java.lang.String r3) {
            r2 = this;
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.apple.android.music.playback.drm.model.CertificateData> r0 = r2.certificateUrlToCertificateData
            java.lang.Object r0 = r0.get(r3)
            com.apple.android.music.playback.drm.model.CertificateData r0 = (com.apple.android.music.playback.drm.model.CertificateData) r0
            r1 = 0
            if (r0 != 0) goto L38
            java.lang.String r0 = r2.assetCertificateUrl
            boolean r0 = kotlin.jvm.internal.l.c(r3, r0)
            if (r0 == 0) goto L21
            com.apple.android.music.playback.drm.cache.DrmCache r0 = r2.drmCache
            com.apple.android.music.playback.drm.model.CertificateData r0 = r0.readAssetCertificateData()
            if (r0 == 0) goto L38
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.apple.android.music.playback.drm.model.CertificateData> r2 = r2.certificateUrlToCertificateData
            r2.put(r3, r0)
            goto L38
        L21:
            java.lang.String r0 = r2.radioCertificateUrl
            boolean r0 = kotlin.jvm.internal.l.c(r3, r0)
            if (r0 == 0) goto L37
            com.apple.android.music.playback.drm.cache.DrmCache r0 = r2.drmCache
            com.apple.android.music.playback.drm.model.CertificateData r0 = r0.readRadioCertificateData()
            if (r0 == 0) goto L38
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.apple.android.music.playback.drm.model.CertificateData> r2 = r2.certificateUrlToCertificateData
            r2.put(r3, r0)
            goto L38
        L37:
            r0 = r1
        L38:
            if (r0 == 0) goto L3f
            java.lang.String r2 = r0.getCertificate()
            return r2
        L3f:
            return r1
    }

    private final com.google.android.exoplayer2.drm.appledrm.LicenseKeyData getSharedLicenseKeyData(boolean r6) {
            r5 = this;
            java.lang.String r0 = r5.sharedLicenseKeyUri
            r1 = 0
            if (r0 == 0) goto L4a
            int r2 = r0.length()
            if (r2 != 0) goto Lc
            goto L4a
        Lc:
            java.lang.String r2 = "0"
            java.lang.String r0 = r5.composeLicenseDataMapKey(r2, r0)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> r2 = r5.assetIdLicenseKeyUriToLicenseKeyData
            java.lang.Object r2 = r2.get(r0)
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r2 = (com.google.android.exoplayer2.drm.appledrm.LicenseKeyData) r2
            if (r2 != 0) goto L22
            com.apple.android.music.playback.drm.cache.DrmCache r2 = r5.drmCache
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r2 = r2.readSharedLicenseKeyData()
        L22:
            if (r2 == 0) goto L3b
            boolean r3 = r2.isOffline()
            r4 = 1
            if (r3 != r4) goto L3b
            if (r6 == 0) goto L3b
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> r6 = r5.assetIdLicenseKeyUriToLicenseKeyData
            boolean r6 = r6.containsKey(r0)
            if (r6 != 0) goto L3a
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> r5 = r5.assetIdLicenseKeyUriToLicenseKeyData
            r5.put(r0, r2)
        L3a:
            return r2
        L3b:
            if (r2 == 0) goto L4a
            boolean r6 = r2.requiresRefresh()
            if (r6 == 0) goto L44
            goto L4a
        L44:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> r5 = r5.assetIdLicenseKeyUriToLicenseKeyData
            r5.put(r0, r2)
            return r2
        L4a:
            return r1
    }

    private final com.google.android.exoplayer2.drm.appledrm.LicenseKeyData getValidLocalLicenseKeyData(java.lang.String r4, java.lang.String r5, java.lang.String r6, boolean r7) {
            r3 = this;
            java.lang.String r0 = r3.sharedLicenseKeyUri
            boolean r0 = kotlin.jvm.internal.l.c(r5, r0)
            if (r0 == 0) goto Ld
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r3 = r3.getSharedLicenseKeyData(r7)
            return r3
        Ld:
            java.lang.String r0 = r3.composeLicenseDataMapKey(r4, r5)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> r1 = r3.assetIdLicenseKeyUriToLicenseKeyData
            java.lang.Object r1 = r1.get(r0)
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r1 = (com.google.android.exoplayer2.drm.appledrm.LicenseKeyData) r1
            r2 = 0
            if (r1 != 0) goto L27
            if (r7 == 0) goto L26
            com.apple.android.music.playback.drm.cache.DrmCache r1 = r3.drmCache
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r4 = r1.readContentLicenseKeyData(r4, r6)
            r1 = r4
            goto L27
        L26:
            r1 = r2
        L27:
            if (r1 == 0) goto L3a
            java.lang.String r4 = r1.getKeyUri()
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L3a
            r1.getKeyUri()
            r1.getAssetId()
            return r2
        L3a:
            if (r1 == 0) goto L46
            boolean r4 = r1.isOffline()
            r5 = 1
            if (r4 != r5) goto L46
            if (r7 == 0) goto L46
            return r1
        L46:
            if (r1 == 0) goto L55
            boolean r4 = r1.requiresRefresh()
            if (r4 == 0) goto L4f
            goto L55
        L4f:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> r3 = r3.assetIdLicenseKeyUriToLicenseKeyData
            r3.put(r0, r1)
            return r1
        L55:
            if (r1 == 0) goto L5a
            r1.requiresRefresh()
        L5a:
            return r2
    }

    private final boolean isLicenseScheduledForRefresh(com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r1) {
            r0 = this;
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> r0 = r0.expiredLicenseKeyHashToNewLicenseKeyData
            java.lang.String r1 = r1.getKey()
            int r1 = r1.hashCode()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object r0 = r0.get(r1)
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r0 = (com.google.android.exoplayer2.drm.appledrm.LicenseKeyData) r0
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData$Companion r1 = com.google.android.exoplayer2.drm.appledrm.LicenseKeyData.Companion
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r1 = r1.getEMPTY_LICENSE_KEY_DATA()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            return r0
    }

    private final void prepareLeaseOrThrow(java.lang.String r7, java.lang.String r8, java.lang.String r9, boolean r10) {
            r6 = this;
            com.apple.android.music.playback.player.MediaPlayerContext r8 = r6.playerContext
            r8.shouldUseLeaseForSubscriptionPlayback()
            com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r8 = r6.playbackStoreConfiguration
            boolean r8 = r8.shouldAcquireLeaseFromLicense()
            if (r8 == 0) goto Le
            goto L78
        Le:
            java.lang.String r8 = r6.sharedLicenseKeyUri
            boolean r8 = kotlin.jvm.internal.l.c(r9, r8)
            if (r8 == 0) goto L17
            goto L78
        L17:
            com.apple.android.music.playback.player.MediaPlayerContext r8 = r6.playerContext
            boolean r8 = r8.shouldUseLeaseForSubscriptionPlayback()
            if (r8 == 0) goto L78
            com.apple.android.music.playback.player.MediaPlayerContext r8 = r6.playerContext
            com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r8 = r8.getPlaybackStoreConfiguration()
            boolean r8 = r8.hasValidFairplaySubscriptionStatus()
            if (r8 == 0) goto L30
            if (r10 != 0) goto L2e
            goto L30
        L2e:
            r8 = 0
            goto L31
        L30:
            r8 = 1
        L31:
            if (r8 == 0) goto L72
            com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager r6 = r6.leaseManager     // Catch: java.lang.Exception -> L49
            boolean r6 = r6.requestLeaseAwait(r7)     // Catch: java.lang.Exception -> L49
            if (r6 == 0) goto L3c
            goto L78
        L3c:
            com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException r0 = new com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException     // Catch: java.lang.Exception -> L49
            java.lang.String r2 = "Unable to prepare Lease"
            r4 = 4
            r5 = 0
            r1 = -84
            r3 = 0
            r0.<init>(r1, r2, r3, r4, r5)     // Catch: java.lang.Exception -> L49
            throw r0     // Catch: java.lang.Exception -> L49
        L49:
            r0 = move-exception
            r6 = r0
            boolean r7 = r6 instanceof com.apple.android.music.playback.model.NetworkConnectionDeniedException
            java.lang.String r8 = "."
            java.lang.String r9 = "Unable to prepare Lease msg. "
            if (r7 == 0) goto L63
            com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException r7 = new com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException
            java.lang.String r10 = r6.getMessage()
            java.lang.String r8 = F9.j.c(r9, r10, r8)
            r9 = -100
            r7.<init>(r9, r8, r6)
            throw r7
        L63:
            com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException r7 = new com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException
            java.lang.String r10 = r6.getMessage()
            java.lang.String r8 = F9.j.c(r9, r10, r8)
            r9 = -1
            r7.<init>(r9, r8, r6)
            throw r7
        L72:
            com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager r6 = r6.leaseManager
            r8 = 0
            r6.requestLeaseAsync(r7, r8)
        L78:
            return
    }

    private final java.lang.Object prepareLicenseKeyData(java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, boolean r22, java.lang.String r23, kotlin.coroutines.Continuation<? super com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> r24) {
            r14 = this;
            r3 = r17
            r0 = r24
            boolean r1 = r0 instanceof com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl.C38491
            if (r1 == 0) goto L18
            r1 = r0
            com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl$prepareLicenseKeyData$1 r1 = (com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl.C38491) r1
            int r2 = r1.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r2 & r4
            if (r5 == 0) goto L18
            int r2 = r2 - r4
            r1.label = r2
        L16:
            r9 = r1
            goto L1e
        L18:
            com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl$prepareLicenseKeyData$1 r1 = new com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl$prepareLicenseKeyData$1
            r1.<init>(r14, r0)
            goto L16
        L1e:
            java.lang.Object r0 = r9.result
            fi.a r10 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r9.label
            r2 = 1
            if (r1 == 0) goto L4a
            if (r1 != r2) goto L42
            java.lang.Object r14 = r9.L$4
            kotlin.jvm.internal.F r14 = (kotlin.jvm.internal.F) r14
            java.lang.Object r15 = r9.L$3
            kotlin.jvm.internal.F r15 = (kotlin.jvm.internal.F) r15
            java.lang.Object r1 = r9.L$2
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r9.L$1
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r9.L$0
            com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl r3 = (com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl) r3
            p020ai.r.b(r0)
            r13 = r2
            goto L8f
        L42:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L4a:
            p020ai.r.b(r0)
            java.lang.String r0 = r14.sharedLicenseKeyUri
            boolean r0 = kotlin.jvm.internal.l.c(r3, r0)
            if (r0 == 0) goto L5d
            java.lang.String r0 = "0"
            java.lang.String r0 = r14.composeLicenseDataMapKey(r0, r3)
        L5b:
            r11 = r0
            goto L62
        L5d:
            java.lang.String r0 = r14.composeLicenseDataMapKey(r15, r3)
            goto L5b
        L62:
            kotlin.jvm.internal.F r12 = new kotlin.jvm.internal.F
            r12.<init>()
            r9.L$0 = r14
            r13 = r23
            r9.L$1 = r13
            r9.L$2 = r11
            r9.L$3 = r12
            r9.L$4 = r12
            r9.label = r2
            r0 = r14
            r1 = r15
            r2 = r16
            r4 = r18
            r5 = r19
            r6 = r20
            r7 = r21
            r8 = r22
            java.lang.Object r15 = r0.fetchLicenseKeyDataFromNetwork(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            if (r15 != r10) goto L8a
            return r10
        L8a:
            r3 = r14
            r0 = r15
            r1 = r11
            r14 = r12
            r15 = r14
        L8f:
            r14.f62969a = r0
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> r14 = r3.assetIdLicenseKeyUriToLicenseKeyData
            java.lang.Object r14 = r14.get(r1)
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r14 = (com.google.android.exoplayer2.drm.appledrm.LicenseKeyData) r14
            if (r14 == 0) goto Lc2
            T r0 = r15.f62969a
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r0 = (com.google.android.exoplayer2.drm.appledrm.LicenseKeyData) r0
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r0 = r0.copyWithPreviousLicenseKeyData(r14)
            r15.f62969a = r0
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> r0 = r3.expiredLicenseKeyHashToNewLicenseKeyData
            java.lang.String r2 = r14.getKey()
            int r2 = r2.hashCode()
            java.lang.Integer r4 = new java.lang.Integer
            r4.<init>(r2)
            T r2 = r15.f62969a
            r0.put(r4, r2)
            boolean r0 = r14.isOffline()
            if (r0 == 0) goto Lc2
            r3.clearLicenseKeyDataFromCache(r14)
        Lc2:
            T r0 = r15.f62969a
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r0 = (com.google.android.exoplayer2.drm.appledrm.LicenseKeyData) r0
            boolean r0 = r0.isOffline()
            if (r0 == 0) goto Ld4
            T r0 = r15.f62969a
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r0 = (com.google.android.exoplayer2.drm.appledrm.LicenseKeyData) r0
            r3.writeLicenseKeyDataToDirectory(r0, r13)
            goto Ldb
        Ld4:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> r0 = r3.assetIdLicenseKeyUriToLicenseKeyData
            T r2 = r15.f62969a
            r0.put(r1, r2)
        Ldb:
            T r0 = r15.f62969a
            java.util.Objects.toString(r14)
            java.util.Objects.toString(r0)
            T r14 = r15.f62969a
            return r14
    }

    private final void removeExpiredKeysIfAvailable(int r4) {
            r3 = this;
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
        L9:
            boolean r1 = r0.add(r4)
            if (r1 == 0) goto L38
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> r1 = r3.expiredLicenseKeyHashToNewLicenseKeyData
            java.lang.Object r1 = r1.get(r4)
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r1 = (com.google.android.exoplayer2.drm.appledrm.LicenseKeyData) r1
            if (r1 == 0) goto L38
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData$Companion r2 = com.google.android.exoplayer2.drm.appledrm.LicenseKeyData.Companion
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r2 = r2.getEMPTY_LICENSE_KEY_DATA()
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L26
            goto L38
        L26:
            java.lang.String r1 = r1.getKey()
            int r1 = r1.hashCode()
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> r2 = r3.expiredLicenseKeyHashToNewLicenseKeyData
            r2.remove(r4)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
            goto L9
        L38:
            return
    }

    private final void writeCertificateToMemoryAndCache(java.lang.String r2, com.apple.android.music.playback.drm.model.CertificateData r3) {
            r1 = this;
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.apple.android.music.playback.drm.model.CertificateData> r0 = r1.certificateUrlToCertificateData
            r0.put(r2, r3)
            java.lang.String r0 = r1.assetCertificateUrl
            boolean r0 = kotlin.jvm.internal.l.c(r2, r0)
            if (r0 == 0) goto L13
            com.apple.android.music.playback.drm.cache.DrmCache r1 = r1.drmCache
            r1.writeAssetCertificateData(r3)
            return
        L13:
            java.lang.String r0 = r1.radioCertificateUrl
            boolean r2 = kotlin.jvm.internal.l.c(r2, r0)
            if (r2 == 0) goto L20
            com.apple.android.music.playback.drm.cache.DrmCache r1 = r1.drmCache
            r1.writeRadioCertificateData(r3)
        L20:
            return
    }

    private final void writeLicenseKeyDataToDirectory(com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r3, java.lang.String r4) {
            r2 = this;
            java.lang.String r0 = r3.getKeyUri()
            java.lang.String r1 = r2.sharedLicenseKeyUri
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L21
            com.apple.android.music.playback.drm.cache.DrmCache r4 = r2.drmCache
            r4.writeSharedLicenseKeyData(r3)
            java.lang.String r4 = "0"
            java.lang.String r0 = r3.getKeyUri()
            java.lang.String r4 = r2.composeLicenseDataMapKey(r4, r0)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> r2 = r2.assetIdLicenseKeyUriToLicenseKeyData
            r2.put(r4, r3)
            return
        L21:
            com.apple.android.music.playback.drm.cache.DrmCache r2 = r2.drmCache
            java.lang.String r0 = r3.getAssetId()
            r2.writeContentLicenseKeyData(r3, r0, r4)
            return
    }

    @Override // com.apple.android.music.playback.drm.session.SVFootHillSessionController
    public com.google.android.exoplayer2.drm.appledrm.LicenseKeyData checkExpiredDecryptionKeys() {
            r7 = this;
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> r0 = r7.assetIdLicenseKeyUriToLicenseKeyData
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        La:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lac
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getValue()
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r2 = (com.google.android.exoplayer2.drm.appledrm.LicenseKeyData) r2
            long r3 = r2.getSourceReleasedTimeMillis()
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 <= 0) goto L3c
            boolean r3 = r2.requiresRefresh()
            if (r3 == 0) goto L3c
            r2.getAssetId()
            r2.getSourceReleasedTimeMillis()
            java.lang.Object r1 = r1.getKey()
            java.lang.String r1 = (java.lang.String) r1
            r7.clear(r1)
            goto La
        L3c:
            long r3 = r2.getSourceReleasedTimeMillis()
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 <= 0) goto L5c
            long r3 = r2.getRenewAfterInSecs()
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 >= 0) goto L5c
            r2.getAssetId()
            r2.getSourceReleasedTimeMillis()
            java.lang.Object r1 = r1.getKey()
            java.lang.String r1 = (java.lang.String) r1
            r7.clear(r1)
            goto La
        L5c:
            double r3 = r7.TIME_IN_HRS_TO_CLEAR_IN_MEMORY_KEY_IF_NOT_EXPIRED
            boolean r3 = r2.isSourceReleasedTimeAfterHrs(r3)
            if (r3 == 0) goto L71
            r2.getAssetId()
            java.lang.Object r1 = r1.getKey()
            java.lang.String r1 = (java.lang.String) r1
            r7.clear(r1)
            goto La
        L71:
            boolean r1 = r2.requiresRefresh()
            if (r1 != 0) goto L7d
            boolean r1 = r2.isUpForDailyUpdate()
            if (r1 == 0) goto La
        L7d:
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> r1 = r7.expiredLicenseKeyHashToNewLicenseKeyData
            java.lang.String r3 = r2.getKey()
            int r3 = r3.hashCode()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            boolean r1 = r1.containsKey(r3)
            if (r1 != 0) goto La
            r2.getAssetId()
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> r7 = r7.expiredLicenseKeyHashToNewLicenseKeyData
            java.lang.String r0 = r2.getKey()
            int r0 = r0.hashCode()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData$Companion r1 = com.google.android.exoplayer2.drm.appledrm.LicenseKeyData.Companion
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r1 = r1.getEMPTY_LICENSE_KEY_DATA()
            r7.put(r0, r1)
            return r2
        Lac:
            r7 = 0
            return r7
    }

    @Override // com.apple.android.music.playback.drm.session.SVFootHillSessionController
    public void clear(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "assetIdLicenseKeyUri"
            kotlin.jvm.internal.l.g(r2, r0)
            kotlin.Pair r2 = r1.decomposeLicenseDataMapKey(r2)
            java.lang.Object r2 = r2.component1()
            java.lang.String r2 = (java.lang.String) r2
            com.apple.android.music.foothill.javanative.SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr r0 = r1.footHillLibraryPtr
            r0.clear(r2)
            r1.clearKeysInMemory(r2)
            return
    }

    @Override // com.apple.android.music.playback.drm.session.SVFootHillSessionController
    public java.lang.String getAssetCertificateUrl() {
            r0 = this;
            java.lang.String r0 = r0.assetCertificateUrl
            return r0
    }

    @Override // com.apple.android.music.playback.drm.session.SVFootHillSessionController
    public java.lang.String getRadioCertificateUrl() {
            r0 = this;
            java.lang.String r0 = r0.radioCertificateUrl
            return r0
    }

    @Override // com.apple.android.music.playback.drm.session.SVFootHillSessionController
    public java.lang.String getSharedLicenseKeyServerUrl() {
            r0 = this;
            java.lang.String r0 = r0.sharedLicenseKeyServerUrl
            return r0
    }

    @Override // com.apple.android.music.playback.drm.session.SVFootHillSessionController
    public java.lang.String getSharedLicenseKeyUri() {
            r0 = this;
            java.lang.String r0 = r0.sharedLicenseKeyUri
            return r0
    }

    @Override // com.apple.android.music.playback.drm.session.SVFootHillSessionController
    public boolean hasInitAssetUrls() {
            r1 = this;
            java.lang.String r0 = r1.assetCertificateUrl
            if (r0 == 0) goto L2e
            int r0 = r0.length()
            if (r0 != 0) goto Lb
            goto L2e
        Lb:
            java.lang.String r0 = r1.radioCertificateUrl
            if (r0 == 0) goto L2e
            int r0 = r0.length()
            if (r0 != 0) goto L16
            goto L2e
        L16:
            java.lang.String r0 = r1.sharedLicenseKeyServerUrl
            if (r0 == 0) goto L2e
            int r0 = r0.length()
            if (r0 != 0) goto L21
            goto L2e
        L21:
            java.lang.String r1 = r1.sharedLicenseKeyUri
            if (r1 == 0) goto L2e
            int r1 = r1.length()
            if (r1 != 0) goto L2c
            goto L2e
        L2c:
            r1 = 1
            return r1
        L2e:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.playback.drm.session.SVFootHillSessionController
    public boolean hasNewLicense(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r1 = r1.obtainNewLicense(r2)
            if (r1 == 0) goto Ld
            r1 = 1
            return r1
        Ld:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.playback.drm.session.SVFootHillSessionController
    public boolean hasValidCertificateData(java.lang.String r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "certificateUrl"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "keyVersion"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r2 = r1.getCertificate(r2)
            if (r2 == 0) goto L21
            int r0 = r2.length()
            if (r0 != 0) goto L17
            goto L21
        L17:
            com.apple.android.music.foothill.javanative.SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr r1 = r1.footHillLibraryPtr
            boolean r1 = r1.isCertificateValid(r2, r3)
            if (r1 == 0) goto L21
            r1 = 1
            return r1
        L21:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.playback.drm.session.SVFootHillSessionController
    public boolean hasValidLocalLicenseKey(java.lang.String r2, java.lang.String r3, java.lang.String r4, boolean r5) {
            r1 = this;
            java.lang.String r0 = "assetId"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "keyUri"
            kotlin.jvm.internal.l.g(r3, r0)
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r1 = r1.getValidLocalLicenseKeyData(r2, r3, r4, r5)
            if (r1 == 0) goto L22
            java.lang.String r2 = r1.getKey()
            int r2 = r2.length()
            if (r2 <= 0) goto L22
            boolean r1 = r1.requiresRefresh()
            if (r1 != 0) goto L22
            r1 = 1
            return r1
        L22:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.playback.drm.session.SVFootHillSessionController
    public com.google.android.exoplayer2.drm.appledrm.LicenseKeyData obtainNewLicense(java.lang.String r24) {
            r23 = this;
            r0 = r23
            java.lang.String r1 = "key"
            r2 = r24
            kotlin.jvm.internal.l.g(r2, r1)
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> r1 = r0.expiredLicenseKeyHashToNewLicenseKeyData
            int r2 = r2.hashCode()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r1 = r1.get(r2)
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r1 = (com.google.android.exoplayer2.drm.appledrm.LicenseKeyData) r1
            r2 = 0
            r3 = r1
            r1 = r2
        L1c:
            if (r3 == 0) goto L59
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData$Companion r4 = com.google.android.exoplayer2.drm.appledrm.LicenseKeyData.Companion
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r4 = r4.getEMPTY_LICENSE_KEY_DATA()
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L59
            r21 = 8191(0x1fff, float:1.1478E-41)
            r22 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r14 = 0
            r16 = 0
            r18 = 0
            r20 = 0
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r1 = com.google.android.exoplayer2.drm.appledrm.LicenseKeyData.copy$default(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r14, r16, r18, r20, r21, r22)
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> r4 = r0.expiredLicenseKeyHashToNewLicenseKeyData
            java.lang.String r3 = r3.getKey()
            int r3 = r3.hashCode()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r3 = r4.get(r3)
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r3 = (com.google.android.exoplayer2.drm.appledrm.LicenseKeyData) r3
            goto L1c
        L59:
            if (r1 == 0) goto L63
            boolean r0 = r1.requiresRefresh()
            if (r0 == 0) goto L62
            goto L63
        L62:
            return r1
        L63:
            return r2
    }

    @Override // com.apple.android.music.playback.drm.session.SVFootHillSessionController
    public java.lang.Object provisionCertificate(java.lang.String r7, java.lang.String r8, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.drm.model.CertificateData> r9) throws com.apple.android.music.playback.drm.exceptions.DrmCertificateException {
            r6 = this;
            boolean r0 = r9 instanceof com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl.C38501
            if (r0 == 0) goto L13
            r0 = r9
            com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl$provisionCertificate$1 r0 = (com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl.C38501) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl$provisionCertificate$1 r0 = new com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl$provisionCertificate$1
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L40
            if (r2 != r3) goto L38
            java.lang.Object r6 = r0.L$2
            r8 = r6
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r6 = r0.L$1
            r7 = r6
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r6 = r0.L$0
            com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl r6 = (com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl) r6
            p020ai.r.b(r9)     // Catch: java.lang.Exception -> L35
            goto L72
        L35:
            r0 = move-exception
            r7 = r0
            goto La3
        L38:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L40:
            p020ai.r.b(r9)
            java.lang.String r9 = r6.getCertificate(r7)
            if (r9 == 0) goto L5e
            int r2 = r9.length()
            if (r2 != 0) goto L50
            goto L5e
        L50:
            com.apple.android.music.foothill.javanative.SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr r2 = r6.footHillLibraryPtr
            boolean r2 = r2.isCertificateValid(r9, r8)
            if (r2 == 0) goto L5e
            com.apple.android.music.playback.drm.model.CertificateData r6 = new com.apple.android.music.playback.drm.model.CertificateData
            r6.<init>(r9)
            return r6
        L5e:
            r6.clearCertificateFromMemoryAndCache(r7)
            com.apple.android.music.playback.drm.network.DrmNetworking r9 = r6.drmNetworking     // Catch: java.lang.Exception -> L35
            r0.L$0 = r6     // Catch: java.lang.Exception -> L35
            r0.L$1 = r7     // Catch: java.lang.Exception -> L35
            r0.L$2 = r8     // Catch: java.lang.Exception -> L35
            r0.label = r3     // Catch: java.lang.Exception -> L35
            java.lang.Object r9 = r9.getCertificateData(r7, r0)     // Catch: java.lang.Exception -> L35
            if (r9 != r1) goto L72
            return r1
        L72:
            com.apple.android.music.playback.drm.model.CertificateData r9 = (com.apple.android.music.playback.drm.model.CertificateData) r9     // Catch: java.lang.Exception -> L35
            java.lang.String r0 = r6.TAG     // Catch: java.lang.Exception -> L35
            java.lang.String r0 = r9.getCertificate()     // Catch: java.lang.Exception -> L35
            r0.length()     // Catch: java.lang.Exception -> L35
            java.lang.String r0 = r9.getCertificate()     // Catch: java.lang.Exception -> L35
            int r0 = r0.length()     // Catch: java.lang.Exception -> L35
            if (r0 <= 0) goto L97
            com.apple.android.music.foothill.javanative.SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr r0 = r6.footHillLibraryPtr     // Catch: java.lang.Exception -> L35
            java.lang.String r1 = r9.getCertificate()     // Catch: java.lang.Exception -> L35
            boolean r8 = r0.isCertificateValid(r1, r8)     // Catch: java.lang.Exception -> L35
            if (r8 == 0) goto L97
            r6.writeCertificateToMemoryAndCache(r7, r9)     // Catch: java.lang.Exception -> L35
            return r9
        L97:
            com.apple.android.music.playback.drm.exceptions.DrmCertificateException r0 = new com.apple.android.music.playback.drm.exceptions.DrmCertificateException     // Catch: java.lang.Exception -> L35
            java.lang.String r2 = "provisionCertificate() Invalid Certificate"
            r4 = 4
            r5 = 0
            r1 = -1
            r3 = 0
            r0.<init>(r1, r2, r3, r4, r5)     // Catch: java.lang.Exception -> L35
            throw r0     // Catch: java.lang.Exception -> L35
        La3:
            boolean r8 = r7 instanceof java.util.concurrent.CancellationException
            if (r8 != 0) goto Lc9
            boolean r8 = r7 instanceof com.apple.android.music.playback.drm.exceptions.DrmCertificateException
            if (r8 == 0) goto Lac
            throw r7
        Lac:
            java.lang.String r6 = r6.TAG
            r7.toString()
            com.apple.android.music.playback.drm.exceptions.DrmCertificateException r0 = new com.apple.android.music.playback.drm.exceptions.DrmCertificateException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r8 = "provisionCertificate() Error Provisioning Certificate! "
            r6.<init>(r8)
            r6.append(r7)
            java.lang.String r2 = r6.toString()
            r4 = 4
            r5 = 0
            r1 = -1
            r3 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            throw r0
        Lc9:
            throw r7
    }

    @Override // com.apple.android.music.playback.drm.session.SVFootHillSessionController
    public java.lang.Object provisionLicenseKey(java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, kotlin.coroutines.Continuation<? super com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> r18) {
            r10 = this;
            r8 = 0
            r0 = r10
            r1 = r11
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            r9 = r18
            java.lang.Object r10 = r0.provisionLicenseKey(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r10
    }

    @Override // com.apple.android.music.playback.drm.session.SVFootHillSessionController
    public java.lang.Object provisionLicenseKey(java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, boolean r27, kotlin.coroutines.Continuation<? super com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> r28) throws com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException, com.apple.android.music.playback.drm.exceptions.DrmCertificateException {
            r19 = this;
            r1 = r19
            r2 = r22
            r3 = r23
            r4 = r24
            r5 = r25
            r0 = r28
            boolean r6 = r0 instanceof com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl.C38511
            if (r6 == 0) goto L1f
            r6 = r0
            com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl$provisionLicenseKey$1 r6 = (com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl.C38511) r6
            int r7 = r6.label
            r8 = -2147483648(0xffffffff80000000, float:-0.0)
            r9 = r7 & r8
            if (r9 == 0) goto L1f
            int r7 = r7 - r8
            r6.label = r7
            goto L24
        L1f:
            com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl$provisionLicenseKey$1 r6 = new com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl$provisionLicenseKey$1
            r6.<init>(r1, r0)
        L24:
            java.lang.Object r0 = r6.result
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            int r8 = r6.label
            java.lang.String r9 = "0"
            r10 = 3
            r11 = 2
            r13 = 1
            if (r8 == 0) goto Le5
            if (r8 == r13) goto La0
            if (r8 == r11) goto L75
            if (r8 != r10) goto L6d
            boolean r1 = r6.Z$0
            java.lang.Object r2 = r6.L$7
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r2 = r6.L$6
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r6.L$5
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r6.L$4
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r6.L$3
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r7 = r6.L$2
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r8 = r6.L$1
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r6 = r6.L$0
            com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl r6 = (com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl) r6
            p020ai.r.b(r0)     // Catch: java.lang.Exception -> L62
            r13 = r2
            r12 = r3
            r11 = r4
            r10 = r5
            goto L251
        L62:
            r0 = move-exception
            r13 = r2
            r12 = r3
            r11 = r4
            r10 = r5
            r9 = r7
            r3 = r1
            r7 = r6
            r1 = r8
            goto L28b
        L6d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L75:
            boolean r1 = r6.Z$0
            java.lang.Object r2 = r6.L$7
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r2 = r6.L$6
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r6.L$5
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r6.L$4
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r6.L$3
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r7 = r6.L$2
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r8 = r6.L$1
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r6 = r6.L$0
            com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl r6 = (com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl) r6
            p020ai.r.b(r0)     // Catch: java.lang.Exception -> L62
            r13 = r2
            r12 = r3
            r11 = r4
            r10 = r5
            goto L1c9
        La0:
            int r1 = r6.I$0
            boolean r2 = r6.Z$1
            boolean r3 = r6.Z$0
            java.lang.Object r4 = r6.L$8
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r6.L$7
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r8 = r6.L$6
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r14 = r6.L$5
            java.lang.String r14 = (java.lang.String) r14
            java.lang.Object r15 = r6.L$4
            java.lang.String r15 = (java.lang.String) r15
            java.lang.Object r12 = r6.L$3
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r10 = r6.L$2
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r11 = r6.L$1
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r13 = r6.L$0
            com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl r13 = (com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl) r13
            p020ai.r.b(r0)     // Catch: java.lang.Exception -> Ldb
            r18 = r2
            r2 = r1
            r1 = r11
            r11 = r15
            r15 = r9
            r9 = r10
            r10 = r12
            r12 = r14
            r14 = r4
            r4 = r18
            goto L15f
        Ldb:
            r0 = move-exception
            r9 = r10
            r1 = r11
            r10 = r12
            r7 = r13
            r12 = r14
            r11 = r15
        Le2:
            r13 = r8
            goto L28b
        Le5:
            p020ai.r.b(r0)
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r1.playerContext     // Catch: java.lang.Exception -> L287
            r0.shouldUseLeaseForSubscriptionPlayback()     // Catch: java.lang.Exception -> L287
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r1.playerContext     // Catch: java.lang.Exception -> L287
            r0.isSubscriptionEnabled()     // Catch: java.lang.Exception -> L287
            java.lang.String r0 = r1.sharedLicenseKeyUri     // Catch: java.lang.Exception -> L287
            boolean r0 = kotlin.jvm.internal.l.c(r2, r0)     // Catch: java.lang.Exception -> L287
            if (r0 == 0) goto Lfc
            r0 = r9
            goto Lfe
        Lfc:
            r0 = r20
        Lfe:
            com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r8 = r1.playbackStoreConfiguration     // Catch: java.lang.Exception -> L287
            boolean r8 = r8.deviceHasOfflineSlot()     // Catch: java.lang.Exception -> L287
            if (r8 == 0) goto L11e
            java.lang.String r10 = "simplified"
            boolean r10 = kotlin.jvm.internal.l.c(r3, r10)     // Catch: java.lang.Exception -> L110
            if (r10 == 0) goto L11e
            r10 = 1
            goto L11f
        L110:
            r0 = move-exception
            r9 = r21
            r7 = r1
            r10 = r2
            r11 = r3
            r12 = r4
            r13 = r5
            r1 = r20
            r3 = r27
            goto L28b
        L11e:
            r10 = 0
        L11f:
            r6.L$0 = r1     // Catch: java.lang.Exception -> L287
            r11 = r20
            r6.L$1 = r11     // Catch: java.lang.Exception -> L283
            r12 = r21
            r6.L$2 = r12     // Catch: java.lang.Exception -> L27f
            r6.L$3 = r2     // Catch: java.lang.Exception -> L27f
            r6.L$4 = r3     // Catch: java.lang.Exception -> L27f
            r6.L$5 = r4     // Catch: java.lang.Exception -> L27f
            r6.L$6 = r5     // Catch: java.lang.Exception -> L27f
            r13 = r26
            r6.L$7 = r13     // Catch: java.lang.Exception -> L27f
            r6.L$8 = r0     // Catch: java.lang.Exception -> L27f
            r14 = r27
            r6.Z$0 = r14     // Catch: java.lang.Exception -> L275
            r6.Z$1 = r8     // Catch: java.lang.Exception -> L275
            r6.I$0 = r10     // Catch: java.lang.Exception -> L275
            r15 = 1
            r6.label = r15     // Catch: java.lang.Exception -> L275
            java.lang.Object r15 = r1.provisionCertificate(r5, r4, r6)     // Catch: java.lang.Exception -> L275
            if (r15 != r7) goto L14b
            r0 = r7
            goto L24b
        L14b:
            r18 = r14
            r14 = r0
            r0 = r15
            r15 = r9
            r9 = r12
            r12 = r4
            r4 = r8
            r8 = r5
            r5 = r13
            r13 = r1
            r1 = r11
            r11 = r3
            r3 = r18
            r18 = r10
            r10 = r2
            r2 = r18
        L15f:
            com.apple.android.music.playback.drm.model.CertificateData r0 = (com.apple.android.music.playback.drm.model.CertificateData) r0     // Catch: java.lang.Exception -> L176
            java.lang.String r0 = r0.getCertificate()     // Catch: java.lang.Exception -> L176
            r19 = r2
            if (r3 != 0) goto L17a
            if (r2 == 0) goto L16d
            r2 = 1
            goto L16e
        L16d:
            r2 = 0
        L16e:
            boolean r2 = r13.hasValidLocalLicenseKey(r14, r10, r5, r2)     // Catch: java.lang.Exception -> L176
            if (r2 == 0) goto L17a
            r2 = 1
            goto L17b
        L176:
            r0 = move-exception
            r7 = r13
            goto Le2
        L17a:
            r2 = 0
        L17b:
            if (r4 == 0) goto L17f
            if (r3 == 0) goto L182
        L17f:
            r13.prepareLeaseOrThrow(r14, r0, r10, r2)     // Catch: java.lang.Exception -> L176
        L182:
            r2 = 0
            if (r3 == 0) goto L187
            r4 = r2
            goto L190
        L187:
            if (r19 == 0) goto L18b
            r4 = 1
            goto L18c
        L18b:
            r4 = 0
        L18c:
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r4 = r13.getValidLocalLicenseKeyData(r14, r10, r5, r4)     // Catch: java.lang.Exception -> L176
        L190:
            if (r4 != 0) goto L1d8
            java.lang.String r4 = r13.TAG     // Catch: java.lang.Exception -> L176
            if (r19 == 0) goto L198
            r15 = 1
            goto L199
        L198:
            r15 = 0
        L199:
            r6.L$0 = r13     // Catch: java.lang.Exception -> L176
            r6.L$1 = r1     // Catch: java.lang.Exception -> L176
            r6.L$2 = r9     // Catch: java.lang.Exception -> L176
            r6.L$3 = r10     // Catch: java.lang.Exception -> L176
            r6.L$4 = r11     // Catch: java.lang.Exception -> L176
            r6.L$5 = r12     // Catch: java.lang.Exception -> L176
            r6.L$6 = r8     // Catch: java.lang.Exception -> L176
            r6.L$7 = r14     // Catch: java.lang.Exception -> L176
            r6.L$8 = r2     // Catch: java.lang.Exception -> L176
            r6.Z$0 = r3     // Catch: java.lang.Exception -> L176
            r2 = 2
            r6.label = r2     // Catch: java.lang.Exception -> L176
            r16 = r14
            r14 = r0
            r0 = r7
            r7 = r13
            r13 = r8
            r8 = r16
            r16 = r5
            r17 = r6
            java.lang.Object r2 = r7.prepareLicenseKeyData(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)     // Catch: java.lang.Exception -> L1d5
            if (r2 != r0) goto L1c4
            goto L24b
        L1c4:
            r8 = r1
            r0 = r2
            r1 = r3
            r6 = r7
            r7 = r9
        L1c9:
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r0 = (com.google.android.exoplayer2.drm.appledrm.LicenseKeyData) r0     // Catch: java.lang.Exception -> L1ce
            java.lang.String r1 = r6.TAG     // Catch: java.lang.Exception -> L1ce
            return r0
        L1ce:
            r0 = move-exception
            r3 = r1
            r9 = r7
            r1 = r8
            r7 = r6
            goto L28b
        L1d5:
            r0 = move-exception
            goto L28b
        L1d8:
            r16 = r14
            r14 = r0
            r0 = r7
            r7 = r13
            r13 = r8
            r8 = r16
            r16 = r5
            java.lang.String r5 = r7.TAG     // Catch: java.lang.Exception -> L1d5
            boolean r5 = r4.isOffline()     // Catch: java.lang.Exception -> L1d5
            r25 = r3
            r2 = 0
            if (r5 == 0) goto L218
            com.apple.android.music.foothill.javanative.SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr r0 = r7.footHillLibraryPtr     // Catch: java.lang.Exception -> L20d
            java.lang.String r5 = r4.getKey()     // Catch: java.lang.Exception -> L20d
            r19 = r0
            r22 = r5
            r23 = r8
            r24 = r10
            r21 = r12
            r20 = r14
            r19.createLicenseSessionData(r20, r21, r22, r23, r24)     // Catch: java.lang.Exception -> L212
            r12 = r21
            r10 = r24
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r0 = r4.copyWithSourceReleaseTime(r2)     // Catch: java.lang.Exception -> L20d
            goto L274
        L20d:
            r0 = move-exception
        L20e:
            r3 = r25
            goto L28b
        L212:
            r0 = move-exception
            r12 = r21
            r10 = r24
            goto L20e
        L218:
            com.apple.android.music.foothill.javanative.SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr r5 = r7.footHillLibraryPtr     // Catch: java.lang.Exception -> L20d
            java.lang.String r2 = r4.getKey()     // Catch: java.lang.Exception -> L20d
            boolean r2 = r5.isLicenseSessionDataAvailable(r8, r10, r2)     // Catch: java.lang.Exception -> L20d
            if (r2 != 0) goto L256
            if (r19 == 0) goto L228
            r15 = 1
            goto L229
        L228:
            r15 = 0
        L229:
            r6.L$0 = r7     // Catch: java.lang.Exception -> L20d
            r6.L$1 = r1     // Catch: java.lang.Exception -> L20d
            r6.L$2 = r9     // Catch: java.lang.Exception -> L20d
            r6.L$3 = r10     // Catch: java.lang.Exception -> L20d
            r6.L$4 = r11     // Catch: java.lang.Exception -> L20d
            r6.L$5 = r12     // Catch: java.lang.Exception -> L20d
            r6.L$6 = r13     // Catch: java.lang.Exception -> L20d
            r6.L$7 = r8     // Catch: java.lang.Exception -> L20d
            r2 = 0
            r6.L$8 = r2     // Catch: java.lang.Exception -> L20d
            r3 = r25
            r6.Z$0 = r3     // Catch: java.lang.Exception -> L1d5
            r2 = 3
            r6.label = r2     // Catch: java.lang.Exception -> L1d5
            r17 = r6
            java.lang.Object r2 = r7.prepareLicenseKeyData(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)     // Catch: java.lang.Exception -> L1d5
            if (r2 != r0) goto L24c
        L24b:
            return r0
        L24c:
            r8 = r1
            r0 = r2
            r1 = r3
            r6 = r7
            r7 = r9
        L251:
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r0 = (com.google.android.exoplayer2.drm.appledrm.LicenseKeyData) r0     // Catch: java.lang.Exception -> L1ce
            java.lang.String r1 = r6.TAG     // Catch: java.lang.Exception -> L1ce
            return r0
        L256:
            r3 = r25
            r5 = 0
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r0 = r4.copyWithSourceReleaseTime(r5)     // Catch: java.lang.Exception -> L1d5
            java.lang.String r2 = r7.sharedLicenseKeyUri     // Catch: java.lang.Exception -> L1d5
            boolean r2 = kotlin.jvm.internal.l.c(r10, r2)     // Catch: java.lang.Exception -> L1d5
            if (r2 == 0) goto L26b
            java.lang.String r2 = r7.composeLicenseDataMapKey(r15, r10)     // Catch: java.lang.Exception -> L1d5
            goto L26f
        L26b:
            java.lang.String r2 = r7.composeLicenseDataMapKey(r8, r10)     // Catch: java.lang.Exception -> L1d5
        L26f:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> r4 = r7.assetIdLicenseKeyUriToLicenseKeyData     // Catch: java.lang.Exception -> L1d5
            r4.put(r2, r0)     // Catch: java.lang.Exception -> L1d5
        L274:
            return r0
        L275:
            r0 = move-exception
        L276:
            r7 = r1
            r10 = r2
            r13 = r5
            r1 = r11
            r9 = r12
            r11 = r3
            r12 = r4
            r3 = r14
            goto L28b
        L27f:
            r0 = move-exception
        L280:
            r14 = r27
            goto L276
        L283:
            r0 = move-exception
        L284:
            r12 = r21
            goto L280
        L287:
            r0 = move-exception
            r11 = r20
            goto L284
        L28b:
            boolean r2 = r0 instanceof java.util.concurrent.CancellationException
            if (r2 != 0) goto L317
            com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager r2 = r7.leaseManager
            java.lang.String r4 = "provisionLicenseKey() error occurred. assetId: "
            java.lang.String r5 = ", licenseKeyUri: "
            java.lang.String r6 = ", licenseServerUrl: "
            java.lang.StringBuilder r1 = A6.m.b(r4, r1, r5, r10, r6)
            java.lang.String r4 = ", keyServerProtocol: "
            java.lang.String r5 = ", certificateUrl: "
            G4.A.c(r1, r9, r4, r11, r5)
            java.lang.String r4 = ", keyVersion: "
            java.lang.String r5 = ", ignoreCache: "
            G4.A.c(r1, r13, r4, r12, r5)
            r1.append(r3)
            java.lang.String r3 = ", exception: "
            r1.append(r3)
            r1.append(r0)
            java.lang.String r3 = ", LeaseManagerInformation: "
            r1.append(r3)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            boolean r2 = r0 instanceof com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException
            if (r2 == 0) goto L2f8
            r3 = r0
            com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException r3 = (com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException) r3
            int r3 = r3.getErrorCode()
            r4 = -84
            if (r3 == r4) goto L2d0
            goto L2f8
        L2d0:
            com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException r2 = new com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException
            java.lang.String r0 = r0.getMessage()
            java.lang.String r3 = "Could not fetch license key data due to upstream error: "
            java.lang.String r4 = ". Extra error info: "
            java.lang.String r0 = J4.C1480w1.d(r3, r0, r4, r1)
            r1 = 4
            r3 = 0
            r4 = -84
            r5 = 0
            r21 = r0
            r23 = r1
            r19 = r2
            r24 = r3
            r20 = r4
            r22 = r5
            r19.<init>(r20, r21, r22, r23, r24)
            r0 = r19
            p080dc.c.c(r0)
            throw r0
        L2f8:
            if (r2 == 0) goto L2fb
            throw r0
        L2fb:
            com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException r0 = new com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException
            java.lang.String r2 = "Error provisioning license key. "
            java.lang.String r1 = A.b.e(r2, r1)
            r2 = 4
            r3 = 0
            r4 = -1
            r5 = 0
            r19 = r0
            r21 = r1
            r23 = r2
            r24 = r3
            r20 = r4
            r22 = r5
            r19.<init>(r20, r21, r22, r23, r24)
            throw r0
        L317:
            throw r0
    }

    @Override // com.apple.android.music.playback.drm.session.SVFootHillSessionController
    public void release() {
            r1 = this;
            com.apple.android.music.foothill.javanative.SVFootHillSessionCtrlJNI.SVFootHillSessionCtrlPtr.destroy()
            com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager r0 = r1.leaseManager
            r0.release()
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.apple.android.music.playback.drm.model.CertificateData> r0 = r1.certificateUrlToCertificateData
            r0.clear()
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> r0 = r1.assetIdLicenseKeyUriToLicenseKeyData
            r0.clear()
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> r0 = r1.expiredLicenseKeyHashToNewLicenseKeyData
            r0.clear()
            r0 = 0
            r1.assetCertificateUrl = r0
            r1.radioCertificateUrl = r0
            r1.sharedLicenseKeyServerUrl = r0
            r1.sharedLicenseKeyUri = r0
            return
    }

    @Override // com.apple.android.music.playback.drm.session.SVFootHillSessionController
    public void releaseSource(java.lang.String r8) {
            r7 = this;
            java.lang.String r0 = "assetId"
            kotlin.jvm.internal.l.g(r8, r0)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> r0 = r7.assetIdLicenseKeyUriToLicenseKeyData
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
            r2 = r1
        L11:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L43
            java.lang.Object r3 = r0.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r3 = r3.getKey()
            java.lang.String r3 = (java.lang.String) r3
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> r4 = r7.assetIdLicenseKeyUriToLicenseKeyData
            java.lang.Object r4 = r4.get(r3)
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r4 = (com.google.android.exoplayer2.drm.appledrm.LicenseKeyData) r4
            if (r4 != 0) goto L2e
            goto L11
        L2e:
            boolean r5 = Gj.w.E(r3, r8, r1)
            if (r5 == 0) goto L11
            long r5 = java.lang.System.currentTimeMillis()
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r2 = r4.copyWithSourceReleaseTime(r5)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> r4 = r7.assetIdLicenseKeyUriToLicenseKeyData
            r4.put(r3, r2)
            r2 = 1
            goto L11
        L43:
            if (r2 != 0) goto L4a
            com.apple.android.music.foothill.javanative.SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr r7 = r7.footHillLibraryPtr
            r7.clear(r8)
        L4a:
            return
    }

    @Override // com.apple.android.music.playback.drm.session.SVFootHillSessionController
    public void saveInitAssetUrls(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4) {
            r0 = this;
            r0.assetCertificateUrl = r1
            r0.radioCertificateUrl = r2
            r0.sharedLicenseKeyServerUrl = r3
            r0.sharedLicenseKeyUri = r4
            return
    }

    public java.lang.String toString() {
            r14 = this;
            java.lang.String r0 = r14.assetCertificateUrl
            java.lang.String r1 = r14.radioCertificateUrl
            java.lang.String r2 = r14.sharedLicenseKeyServerUrl
            java.lang.String r3 = r14.sharedLicenseKeyUri
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.apple.android.music.playback.drm.model.CertificateData> r4 = r14.certificateUrlToCertificateData
            int r4 = r4.size()
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.apple.android.music.playback.drm.model.CertificateData> r5 = r14.certificateUrlToCertificateData
            java.util.Set r5 = r5.keySet()
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> r6 = r14.assetIdLicenseKeyUriToLicenseKeyData
            int r6 = r6.size()
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> r7 = r14.assetIdLicenseKeyUriToLicenseKeyData
            java.util.Set r7 = r7.keySet()
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> r8 = r14.expiredLicenseKeyHashToNewLicenseKeyData
            int r8 = r8.size()
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> r9 = r14.expiredLicenseKeyHashToNewLicenseKeyData
            java.util.Set r9 = r9.keySet()
            com.apple.android.music.playback.player.mediasource.PlaybackLeaseManager r10 = r14.leaseManager
            java.lang.String r10 = r10.getCurrentLeaseInformation()
            com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r14 = r14.playbackStoreConfiguration
            boolean r14 = r14.deviceHasOfflineSlot()
            java.lang.String r11 = " assetCertificateUrl: "
            java.lang.String r12 = " radioCertificateUrl: "
            java.lang.String r13 = "sharedLicenseKeyServerUrl: "
            java.lang.StringBuilder r0 = A6.m.b(r11, r0, r12, r1, r13)
            java.lang.String r1 = "sharedLicenseKeyUri: "
            java.lang.String r11 = "certificateUrlToCertificateData.size: "
            G4.A.c(r0, r2, r1, r3, r11)
            r0.append(r4)
            java.lang.String r1 = "certificateUrlToCertificateData.keys: "
            r0.append(r1)
            r0.append(r5)
            java.lang.String r1 = "assetIdLicenseKeyUriToLicenseKeyData.size: "
            r0.append(r1)
            r0.append(r6)
            java.lang.String r1 = "assetIdLicenseKeyUriToLicenseKeyData.keys: "
            r0.append(r1)
            r0.append(r7)
            java.lang.String r1 = "expiredLicenseKeyHashToNewLicenseKeyData.size: "
            r0.append(r1)
            r0.append(r8)
            java.lang.String r1 = "expiredLicenseKeyHashToNewLicenseKeyData.keys: "
            r0.append(r1)
            r0.append(r9)
            r0.append(r10)
            java.lang.String r1 = "offlineSlot: "
            r0.append(r1)
            r0.append(r14)
            java.lang.String r14 = r0.toString()
            return r14
    }
}
