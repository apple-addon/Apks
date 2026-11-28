.class public interface abstract Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration$Companion;,
        Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration$DefaultImpls;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u000f\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0010\u0008f\u0018\u0000 ;2\u00020\u0001:\u0001;J\u000f\u0010\u0003\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\u0006\u0010\u0004J#\u0010\n\u001a\u00020\u00082\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00080\u0007H&\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000f\u0010\u000c\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\u000c\u0010\u0004J\u0017\u0010\u000e\u001a\u00020\u00082\u0006\u0010\r\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ#\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u0012H&\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\u0018\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0019H&\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\u001d\u0010\u0004J\u0017\u0010\u001f\u001a\u00020\u00082\u0006\u0010\u001e\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\u001f\u0010\u000fJ\u0017\u0010!\u001a\u00020\u00082\u0006\u0010 \u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008!\u0010\u000fJ\u000f\u0010\"\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\"\u0010\u0004J\u0017\u0010$\u001a\u00020\u00082\u0006\u0010#\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008$\u0010\u000fJ\u000f\u0010%\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008%\u0010\u0004J\u000f\u0010&\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008&\u0010\u0004J\u0010\u0010\'\u001a\u00020\u0008H\u00a6@\u00a2\u0006\u0004\u0008\'\u0010(JK\u0010-\u001a\u00020\u00082\n\u0008\u0002\u0010*\u001a\u0004\u0018\u00010)2\n\u0008\u0002\u0010+\u001a\u0004\u0018\u00010)2\"\u0008\u0002\u0010\t\u001a\u001c\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u0008\u0018\u00010,H&\u00a2\u0006\u0004\u0008-\u0010.R\u001e\u00103\u001a\u0004\u0018\u00010)8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008/\u00100\"\u0004\u00081\u00102R\u001c\u0010*\u001a\u00020)8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u00084\u00100\"\u0004\u00085\u00102R\u001c\u0010+\u001a\u00020)8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u00086\u00100\"\u0004\u00087\u00102R\u001c\u0010:\u001a\u00020)8&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u00088\u00100\"\u0004\u00089\u00102\u00a8\u0006<"
    }
    d2 = {
        "Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;",
        "",
        "",
        "isEnhancedAudioEnabled",
        "()Z",
        "areMusicVideosAllowed",
        "isHlsConfigurationValid",
        "Lkotlin/Function1;",
        "",
        "callback",
        "refreshAccountFlags",
        "(Loi/l;)V",
        "getAutoplayAccountFlag",
        "enabled",
        "updateAutoPlayAccountFlags",
        "(Z)V",
        "Lcom/apple/android/music/playback/model/PlayerMediaItem;",
        "mediaItem",
        "Lcom/apple/android/music/playback/model/MediaAssetInfo;",
        "assetInfo",
        "Ljava/io/IOException;",
        "shouldAssetRequestCompletionContinue",
        "(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/model/MediaAssetInfo;)Ljava/io/IOException;",
        "isFHPersistentKeySupported",
        "hasValidFairplaySubscriptionStatus",
        "",
        "fairplaySubscriptionStatus",
        "()I",
        "deviceHasOfflineSlot",
        "isThirdPartyAccountValid",
        "isMUTValid",
        "setThirdPartyMUTValidity",
        "isSubscriptionValid",
        "setThirdPartySubscriptionValidity",
        "isAutomotive",
        "cellularDataEnabled",
        "setCellularDataEnabled",
        "isConfigurationReady",
        "shouldAcquireLeaseFromLicense",
        "awaitConfigurationReady",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "certificateUrl",
        "licenseServerUrl",
        "Lkotlin/Function3;",
        "populateHlsAssetUrls",
        "(Ljava/lang/String;Ljava/lang/String;Loi/q;)V",
        "getUserStoreFront",
        "()Ljava/lang/String;",
        "setUserStoreFront",
        "(Ljava/lang/String;)V",
        "userStoreFront",
        "getCertificateUrl",
        "setCertificateUrl",
        "getLicenseServerUrl",
        "setLicenseServerUrl",
        "getSharedLicenseKeyUri",
        "setSharedLicenseKeyUri",
        "sharedLicenseKeyUri",
        "Companion",
        "SV_MediaPlayback_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final Companion:Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration$Companion;

.field public static final DEFAULT_ASSET_ID:Ljava/lang/String; = "0"

.field public static final DEFAULT_CERTIFICATE_URL:Ljava/lang/String; = "https://s.mzstatic.com/skdtool_2021_certbundle.bin"

.field public static final DEFAULT_KEY_FORMAT:Ljava/lang/String; = "com.apple.streamingkeydelivery"

.field public static final DEFAULT_KEY_FORMAT_VERSION:Ljava/lang/String; = "1"

.field public static final DEFAULT_LICENSE_SERVER_URL:Ljava/lang/String; = "https://play.itunes.apple.com/WebObjects/MZPlay.woa/music/fps"

.field public static final DEFAULT_RADIO_CERTIFICATE_URL:Ljava/lang/String; = "https://init.itunes.apple.com/WebObjects/MZInit.woa/wa/fpsCertificate"

.field public static final DEFAULT_SERVER_PROTOCOL:Ljava/lang/String; = "simplified"

.field public static final DEFAULT_SHARED_LICENSE_KEY_URI:Ljava/lang/String; = "skd://itunes.apple.com/P000000000/s1/e1"

.field public static final KEY_SERVER_PROTOCOL_SIMPLIFIED:Ljava/lang/String; = "simplified"

.field public static final KEY_SERVER_PROTOCOL_STANDARD:Ljava/lang/String; = "standard"

.field public static final KEY_SERVER_PROTOCOL_WEBPLAYBACK:Ljava/lang/String; = "webplayback"


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration$Companion;->$$INSTANCE:Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration$Companion;

    .line 2
    .line 3
    sput-object v0, Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;->Companion:Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration$Companion;

    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public abstract areMusicVideosAllowed()Z
.end method

.method public abstract awaitConfigurationReady(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation
.end method

.method public abstract deviceHasOfflineSlot()Z
.end method

.method public abstract fairplaySubscriptionStatus()I
.end method

.method public abstract getAutoplayAccountFlag()Z
.end method

.method public abstract getCertificateUrl()Ljava/lang/String;
.end method

.method public abstract getLicenseServerUrl()Ljava/lang/String;
.end method

.method public abstract getSharedLicenseKeyUri()Ljava/lang/String;
.end method

.method public abstract getUserStoreFront()Ljava/lang/String;
.end method

.method public abstract hasValidFairplaySubscriptionStatus()Z
.end method

.method public abstract isAutomotive()Z
.end method

.method public abstract isConfigurationReady()Z
.end method

.method public abstract isEnhancedAudioEnabled()Z
.end method

.method public abstract isFHPersistentKeySupported()Z
.end method

.method public abstract isHlsConfigurationValid()Z
.end method

.method public abstract isThirdPartyAccountValid()Z
.end method

.method public abstract populateHlsAssetUrls(Ljava/lang/String;Ljava/lang/String;Loi/q;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Loi/q<",
            "-",
            "Ljava/lang/String;",
            "-",
            "Ljava/lang/String;",
            "-",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract refreshAccountFlags(Loi/l;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract setCellularDataEnabled(Z)V
.end method

.method public abstract setCertificateUrl(Ljava/lang/String;)V
.end method

.method public abstract setLicenseServerUrl(Ljava/lang/String;)V
.end method

.method public abstract setSharedLicenseKeyUri(Ljava/lang/String;)V
.end method

.method public abstract setThirdPartyMUTValidity(Z)V
.end method

.method public abstract setThirdPartySubscriptionValidity(Z)V
.end method

.method public abstract setUserStoreFront(Ljava/lang/String;)V
.end method

.method public abstract shouldAcquireLeaseFromLicense()Z
.end method

.method public abstract shouldAssetRequestCompletionContinue(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/model/MediaAssetInfo;)Ljava/io/IOException;
.end method

.method public abstract updateAutoPlayAccountFlags(Z)V
.end method
