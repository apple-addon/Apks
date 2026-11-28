package com.apple.android.music.playback.configurations;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\bf\u0018\u0000 ;2\u00020\u0001:\u0001;J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004J#\u0010\n\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\u0004J\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H&¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0002H&¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0002H&¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0002H&¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u0002H&¢\u0006\u0004\b\u001d\u0010\u0004J\u0017\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u0002H&¢\u0006\u0004\b\u001f\u0010\u000fJ\u0017\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u0002H&¢\u0006\u0004\b!\u0010\u000fJ\u000f\u0010\"\u001a\u00020\u0002H&¢\u0006\u0004\b\"\u0010\u0004J\u0017\u0010$\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u0002H&¢\u0006\u0004\b$\u0010\u000fJ\u000f\u0010%\u001a\u00020\u0002H&¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\u0002H&¢\u0006\u0004\b&\u0010\u0004J\u0010\u0010'\u001a\u00020\bH¦@¢\u0006\u0004\b'\u0010(JK\u0010-\u001a\u00020\b2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010)2\"\b\u0002\u0010\t\u001a\u001c\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\b\u0018\u00010,H&¢\u0006\u0004\b-\u0010.R\u001e\u00103\u001a\u0004\u0018\u00010)8&@&X¦\u000e¢\u0006\f\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001c\u0010*\u001a\u00020)8&@&X¦\u000e¢\u0006\f\u001a\u0004\b4\u00100\"\u0004\b5\u00102R\u001c\u0010+\u001a\u00020)8&@&X¦\u000e¢\u0006\f\u001a\u0004\b6\u00100\"\u0004\b7\u00102R\u001c\u0010:\u001a\u00020)8&@&X¦\u000e¢\u0006\f\u001a\u0004\b8\u00100\"\u0004\b9\u00102¨\u0006<"}, d2 = {"Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;", "", "", "isEnhancedAudioEnabled", "()Z", "areMusicVideosAllowed", "isHlsConfigurationValid", "Lkotlin/Function1;", "", "callback", "refreshAccountFlags", "(Loi/l;)V", "getAutoplayAccountFlag", "enabled", "updateAutoPlayAccountFlags", "(Z)V", "Lcom/apple/android/music/playback/model/PlayerMediaItem;", "mediaItem", "Lcom/apple/android/music/playback/model/MediaAssetInfo;", "assetInfo", "Ljava/io/IOException;", "shouldAssetRequestCompletionContinue", "(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/model/MediaAssetInfo;)Ljava/io/IOException;", "isFHPersistentKeySupported", "hasValidFairplaySubscriptionStatus", "", "fairplaySubscriptionStatus", "()I", "deviceHasOfflineSlot", "isThirdPartyAccountValid", "isMUTValid", "setThirdPartyMUTValidity", "isSubscriptionValid", "setThirdPartySubscriptionValidity", "isAutomotive", "cellularDataEnabled", "setCellularDataEnabled", "isConfigurationReady", "shouldAcquireLeaseFromLicense", "awaitConfigurationReady", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "certificateUrl", "licenseServerUrl", "Lkotlin/Function3;", "populateHlsAssetUrls", "(Ljava/lang/String;Ljava/lang/String;Loi/q;)V", "getUserStoreFront", "()Ljava/lang/String;", "setUserStoreFront", "(Ljava/lang/String;)V", "userStoreFront", "getCertificateUrl", "setCertificateUrl", "getLicenseServerUrl", "setLicenseServerUrl", "getSharedLicenseKeyUri", "setSharedLicenseKeyUri", "sharedLicenseKeyUri", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PlaybackStoreConfiguration {
    public static final com.apple.android.music.playback.configurations.PlaybackStoreConfiguration.Companion Companion = null;
    public static final java.lang.String DEFAULT_ASSET_ID = "0";
    public static final java.lang.String DEFAULT_CERTIFICATE_URL = "https://s.mzstatic.com/skdtool_2021_certbundle.bin";
    public static final java.lang.String DEFAULT_KEY_FORMAT = "com.apple.streamingkeydelivery";
    public static final java.lang.String DEFAULT_KEY_FORMAT_VERSION = "1";
    public static final java.lang.String DEFAULT_LICENSE_SERVER_URL = "https://play.itunes.apple.com/WebObjects/MZPlay.woa/music/fps";
    public static final java.lang.String DEFAULT_RADIO_CERTIFICATE_URL = "https://init.itunes.apple.com/WebObjects/MZInit.woa/wa/fpsCertificate";
    public static final java.lang.String DEFAULT_SERVER_PROTOCOL = "simplified";
    public static final java.lang.String DEFAULT_SHARED_LICENSE_KEY_URI = "skd://itunes.apple.com/P000000000/s1/e1";
    public static final java.lang.String KEY_SERVER_PROTOCOL_SIMPLIFIED = "simplified";
    public static final java.lang.String KEY_SERVER_PROTOCOL_STANDARD = "standard";
    public static final java.lang.String KEY_SERVER_PROTOCOL_WEBPLAYBACK = "webplayback";

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration$Companion;", "", "<init>", "()V", "DEFAULT_CERTIFICATE_URL", "", "DEFAULT_RADIO_CERTIFICATE_URL", "DEFAULT_LICENSE_SERVER_URL", "DEFAULT_ASSET_ID", "KEY_SERVER_PROTOCOL_STANDARD", "KEY_SERVER_PROTOCOL_SIMPLIFIED", "KEY_SERVER_PROTOCOL_WEBPLAYBACK", "DEFAULT_SERVER_PROTOCOL", "DEFAULT_KEY_FORMAT", "DEFAULT_KEY_FORMAT_VERSION", "DEFAULT_SHARED_LICENSE_KEY_URI", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ com.apple.android.music.playback.configurations.PlaybackStoreConfiguration.Companion $$INSTANCE = null;
        public static final java.lang.String DEFAULT_ASSET_ID = "0";
        public static final java.lang.String DEFAULT_CERTIFICATE_URL = "https://s.mzstatic.com/skdtool_2021_certbundle.bin";
        public static final java.lang.String DEFAULT_KEY_FORMAT = "com.apple.streamingkeydelivery";
        public static final java.lang.String DEFAULT_KEY_FORMAT_VERSION = "1";
        public static final java.lang.String DEFAULT_LICENSE_SERVER_URL = "https://play.itunes.apple.com/WebObjects/MZPlay.woa/music/fps";
        public static final java.lang.String DEFAULT_RADIO_CERTIFICATE_URL = "https://init.itunes.apple.com/WebObjects/MZInit.woa/wa/fpsCertificate";
        public static final java.lang.String DEFAULT_SERVER_PROTOCOL = "simplified";
        public static final java.lang.String DEFAULT_SHARED_LICENSE_KEY_URI = "skd://itunes.apple.com/P000000000/s1/e1";
        public static final java.lang.String KEY_SERVER_PROTOCOL_SIMPLIFIED = "simplified";
        public static final java.lang.String KEY_SERVER_PROTOCOL_STANDARD = "standard";
        public static final java.lang.String KEY_SERVER_PROTOCOL_WEBPLAYBACK = "webplayback";

        static {
                com.apple.android.music.playback.configurations.PlaybackStoreConfiguration$Companion r0 = new com.apple.android.music.playback.configurations.PlaybackStoreConfiguration$Companion
                r0.<init>()
                com.apple.android.music.playback.configurations.PlaybackStoreConfiguration.Companion.$$INSTANCE = r0
                return
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void populateHlsAssetUrls$default(com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r1, java.lang.String r2, java.lang.String r3, p308oi.q r4, int r5, java.lang.Object r6) {
                if (r6 != 0) goto L16
                r6 = r5 & 1
                r0 = 0
                if (r6 == 0) goto L8
                r2 = r0
            L8:
                r6 = r5 & 2
                if (r6 == 0) goto Ld
                r3 = r0
            Ld:
                r5 = r5 & 4
                if (r5 == 0) goto L12
                r4 = r0
            L12:
                r1.populateHlsAssetUrls(r2, r3, r4)
                return
            L16:
                java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
                java.lang.String r2 = "Super calls with default arguments not supported in this target, function: populateHlsAssetUrls"
                r1.<init>(r2)
                throw r1
        }
    }

    static {
            com.apple.android.music.playback.configurations.PlaybackStoreConfiguration$Companion r0 = com.apple.android.music.playback.configurations.PlaybackStoreConfiguration.Companion.$$INSTANCE
            com.apple.android.music.playback.configurations.PlaybackStoreConfiguration.Companion = r0
            return
    }

    boolean areMusicVideosAllowed();

    java.lang.Object awaitConfigurationReady(kotlin.coroutines.Continuation<? super kotlin.Unit> r1);

    boolean deviceHasOfflineSlot();

    int fairplaySubscriptionStatus();

    boolean getAutoplayAccountFlag();

    java.lang.String getCertificateUrl();

    java.lang.String getLicenseServerUrl();

    java.lang.String getSharedLicenseKeyUri();

    java.lang.String getUserStoreFront();

    boolean hasValidFairplaySubscriptionStatus();

    boolean isAutomotive();

    boolean isConfigurationReady();

    boolean isEnhancedAudioEnabled();

    boolean isFHPersistentKeySupported();

    boolean isHlsConfigurationValid();

    boolean isThirdPartyAccountValid();

    void populateHlsAssetUrls(java.lang.String r1, java.lang.String r2, p308oi.q<? super java.lang.String, ? super java.lang.String, ? super java.lang.String, kotlin.Unit> r3);

    void refreshAccountFlags(p308oi.l<? super java.lang.Boolean, kotlin.Unit> r1);

    void setCellularDataEnabled(boolean r1);

    void setCertificateUrl(java.lang.String r1);

    void setLicenseServerUrl(java.lang.String r1);

    void setSharedLicenseKeyUri(java.lang.String r1);

    void setThirdPartyMUTValidity(boolean r1);

    void setThirdPartySubscriptionValidity(boolean r1);

    void setUserStoreFront(java.lang.String r1);

    boolean shouldAcquireLeaseFromLicense();

    java.io.IOException shouldAssetRequestCompletionContinue(com.apple.android.music.playback.model.PlayerMediaItem r1, com.apple.android.music.playback.model.MediaAssetInfo r2);

    void updateAutoPlayAccountFlags(boolean r1);
}
