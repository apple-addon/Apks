.class public final Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$Companion;,
        Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$MobileNetworkConstraint;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u0014\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0008\u0014\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u0000 O2\u00020\u0001:\u0002OPB\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005JE\u0010\u000c\u001a\u00020\n2\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u00062 \u0010\u000b\u001a\u001c\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J#\u0010\u0012\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\u0011H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0010J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J#\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0019\u001a\u00020\u00182\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u001f\u0010\u0010J\u000f\u0010 \u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008 \u0010\u0010J\u000f\u0010\"\u001a\u00020!H\u0016\u00a2\u0006\u0004\u0008\"\u0010#J\u000f\u0010$\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008$\u0010\u0010J\u000f\u0010%\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008%\u0010\u0010J\u0017\u0010\'\u001a\u00020\n2\u0006\u0010&\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\'\u0010\u0017J\u0017\u0010)\u001a\u00020\n2\u0006\u0010(\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008)\u0010\u0017J\u000f\u0010*\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008*\u0010\u0010J\u000f\u0010+\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008+\u0010\u0010J\u000f\u0010,\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008,\u0010\u0010J\u0017\u0010.\u001a\u00020\n2\u0006\u0010-\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008.\u0010\u0017J\u000f\u0010/\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008/\u0010\u0010J\u000f\u00100\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u00080\u0010\u0010J\u0010\u00101\u001a\u00020\nH\u0096@\u00a2\u0006\u0004\u00081\u00102J\u0017\u00104\u001a\u00020!2\u0006\u00103\u001a\u00020!H\u0002\u00a2\u0006\u0004\u00084\u00105J\u001b\u00108\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020706H\u0002\u00a2\u0006\u0004\u00088\u00109R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010:R$\u0010;\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008;\u0010<\u001a\u0004\u0008=\u0010>\"\u0004\u0008?\u0010@R\"\u0010\u0007\u001a\u00020\u00068\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0007\u0010<\u001a\u0004\u0008A\u0010>\"\u0004\u0008B\u0010@R\"\u0010\u0008\u001a\u00020\u00068\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0008\u0010<\u001a\u0004\u0008C\u0010>\"\u0004\u0008D\u0010@R\"\u0010E\u001a\u00020\u00068\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008E\u0010<\u001a\u0004\u0008F\u0010>\"\u0004\u0008G\u0010@R\u001c\u0010I\u001a\n H*\u0004\u0018\u00010\u00060\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008I\u0010<R\u0014\u0010J\u001a\u00020\u000e8\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\u0008J\u0010KR\u0016\u0010M\u001a\u00020L8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008M\u0010N\u00a8\u0006Q"
    }
    d2 = {
        "Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;",
        "Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;",
        "Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;",
        "mediaPlaybackPreferences",
        "<init>",
        "(Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;)V",
        "",
        "certificateUrl",
        "licenseServerUrl",
        "Lkotlin/Function3;",
        "",
        "callback",
        "populateHlsAssetUrls",
        "(Ljava/lang/String;Ljava/lang/String;Loi/q;)V",
        "",
        "isEnhancedAudioEnabled",
        "()Z",
        "Lkotlin/Function1;",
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
        "isHlsConfigurationValid",
        "areMusicVideosAllowed",
        "isAutomotive",
        "cellularDataEnabled",
        "setCellularDataEnabled",
        "isConfigurationReady",
        "shouldAcquireLeaseFromLicense",
        "awaitConfigurationReady",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "mediaItemType",
        "contentTypeFromMediaItemType",
        "(I)I",
        "",
        "Ldc/b;",
        "getBagDownloadConstraints",
        "()Ljava/util/Map;",
        "Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;",
        "userStoreFront",
        "Ljava/lang/String;",
        "getUserStoreFront",
        "()Ljava/lang/String;",
        "setUserStoreFront",
        "(Ljava/lang/String;)V",
        "getCertificateUrl",
        "setCertificateUrl",
        "getLicenseServerUrl",
        "setLicenseServerUrl",
        "sharedLicenseKeyUri",
        "getSharedLicenseKeyUri",
        "setSharedLicenseKeyUri",
        "kotlin.jvm.PlatformType",
        "TAG",
        "DEFAULT_AUTOPLAY_FLAG",
        "Z",
        "LNj/G;",
        "coroutineScope",
        "LNj/G;",
        "Companion",
        "MobileNetworkConstraint",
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
.field public static final Companion:Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$Companion;

.field private static playbackStoreConfiguration:Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;


# instance fields
.field private final DEFAULT_AUTOPLAY_FLAG:Z

.field private final TAG:Ljava/lang/String;

.field private certificateUrl:Ljava/lang/String;

.field private coroutineScope:LNj/G;

.field private licenseServerUrl:Ljava/lang/String;

.field private final mediaPlaybackPreferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

.field private sharedLicenseKeyUri:Ljava/lang/String;

.field private userStoreFront:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->Companion:Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$Companion;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;)V
    .locals 6

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->mediaPlaybackPreferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 3
    const-string p1, ""

    iput-object p1, p0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->certificateUrl:Ljava/lang/String;

    .line 4
    iput-object p1, p0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->licenseServerUrl:Ljava/lang/String;

    .line 5
    iput-object p1, p0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->sharedLicenseKeyUri:Ljava/lang/String;

    .line 6
    const-string p1, "PlaybackStoreConfigurationImpl"

    iput-object p1, p0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->TAG:Ljava/lang/String;

    const/4 p1, 0x1

    .line 7
    iput-boolean p1, p0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->DEFAULT_AUTOPLAY_FLAG:Z

    .line 8
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 9
    sget-object p1, LXj/b;->b:LXj/b;

    .line 10
    invoke-static {p1}, LNj/H;->a(Lei/e;)LUj/d;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->coroutineScope:LNj/G;

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v1, 0x0

    const/4 v4, 0x7

    const/4 v5, 0x0

    move-object v0, p0

    .line 11
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration$DefaultImpls;->populateHlsAssetUrls$default(Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;Ljava/lang/String;Ljava/lang/String;Loi/q;ILjava/lang/Object;)V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;-><init>(Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;)V

    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;Loi/q;Lcom/apple/android/music/storeapi/model/BagConfig;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->populateHlsAssetUrls$lambda$0(Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;Loi/q;Lcom/apple/android/music/storeapi/model/BagConfig;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getPlaybackStoreConfiguration$cp()Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->playbackStoreConfiguration:Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getTAG$p(Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$setPlaybackStoreConfiguration$cp(Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->playbackStoreConfiguration:Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    .line 2
    .line 3
    return-void
.end method

.method public static synthetic b(Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;Ljava/lang/Throwable;LNj/G;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->populateHlsAssetUrls$lambda$1(Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;Ljava/lang/Throwable;LNj/G;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final contentTypeFromMediaItemType(I)I
    .locals 1

    .line 1
    const/4 p0, 0x0

    .line 2
    if-eqz p1, :cond_6

    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    if-eq p1, v0, :cond_5

    .line 6
    .line 7
    const/4 v0, 0x3

    .line 8
    if-eq p1, v0, :cond_4

    .line 9
    .line 10
    const/4 v0, 0x4

    .line 11
    if-eq p1, v0, :cond_3

    .line 12
    .line 13
    const/4 v0, 0x5

    .line 14
    if-eq p1, v0, :cond_2

    .line 15
    .line 16
    const/4 v0, 0x6

    .line 17
    if-eq p1, v0, :cond_1

    .line 18
    .line 19
    const/4 v0, 0x7

    .line 20
    if-eq p1, v0, :cond_0

    .line 21
    .line 22
    return p0

    .line 23
    :cond_0
    const/16 p0, 0x1f

    .line 24
    .line 25
    return p0

    .line 26
    :cond_1
    const/16 p0, 0xe

    .line 27
    .line 28
    return p0

    .line 29
    :cond_2
    const/16 p0, 0x2a

    .line 30
    .line 31
    return p0

    .line 32
    :cond_3
    const/16 p0, 0x1b

    .line 33
    .line 34
    return p0

    .line 35
    :cond_4
    const/16 p0, 0x1e

    .line 36
    .line 37
    return p0

    .line 38
    :cond_5
    return v0

    .line 39
    :cond_6
    return p0
.end method

.method private final getBagDownloadConstraints()Ljava/util/Map;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ldc/b;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p0, LF/a;

    .line 2
    .line 3
    invoke-direct {p0}, LF/a;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig;->getMobileNetworkConstraints()Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    sget-object v1, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$MobileNetworkConstraint;->Companion:Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$MobileNetworkConstraint$Companion;

    .line 19
    .line 20
    invoke-virtual {v1, v0}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$MobileNetworkConstraint$Companion;->fromList(Ljava/util/List;)Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    :cond_1
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_a

    .line 33
    .line 34
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$MobileNetworkConstraint;

    .line 39
    .line 40
    :try_start_0
    invoke-virtual {v1}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$MobileNetworkConstraint;->getKinds()Ljava/util/List;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    :cond_2
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    if-eqz v3, :cond_1

    .line 53
    .line 54
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    check-cast v3, Ljava/lang/String;

    .line 59
    .line 60
    sget-object v4, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 61
    .line 62
    invoke-virtual {v3, v4}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    const-string v4, "toLowerCase(...)"

    .line 67
    .line 68
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 72
    .line 73
    .line 74
    move-result v4

    .line 75
    const/16 v5, 0x1b

    .line 76
    .line 77
    const/16 v6, 0x1e

    .line 78
    .line 79
    sparse-switch v4, :sswitch_data_0

    .line 80
    .line 81
    .line 82
    goto :goto_3

    .line 83
    :sswitch_0
    const-string v4, "feature-movie"

    .line 84
    .line 85
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v3

    .line 89
    if-nez v3, :cond_3

    .line 90
    .line 91
    goto :goto_3

    .line 92
    :cond_3
    move v3, v6

    .line 93
    goto :goto_4

    .line 94
    :catch_0
    move-exception v1

    .line 95
    goto/16 :goto_7

    .line 96
    .line 97
    :sswitch_1
    const-string v4, "music-video"

    .line 98
    .line 99
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v3

    .line 103
    if-eqz v3, :cond_5

    .line 104
    .line 105
    const/4 v3, 0x2

    .line 106
    goto :goto_4

    .line 107
    :sswitch_2
    const-string v4, "song"

    .line 108
    .line 109
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v3

    .line 113
    if-nez v3, :cond_4

    .line 114
    .line 115
    goto :goto_3

    .line 116
    :cond_4
    const/4 v3, 0x1

    .line 117
    goto :goto_4

    .line 118
    :sswitch_3
    const-string v4, "tv-episode"

    .line 119
    .line 120
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v3

    .line 124
    if-nez v3, :cond_6

    .line 125
    .line 126
    :cond_5
    :goto_3
    const/4 v3, 0x0

    .line 127
    goto :goto_4

    .line 128
    :cond_6
    move v3, v5

    .line 129
    :goto_4
    if-eqz v3, :cond_2

    .line 130
    .line 131
    new-instance v4, Ldc/b;

    .line 132
    .line 133
    invoke-virtual {v1}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$MobileNetworkConstraint;->getEnabled()Z

    .line 134
    .line 135
    .line 136
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 137
    .line 138
    .line 139
    new-instance v7, Ljava/util/LinkedHashMap;

    .line 140
    .line 141
    invoke-direct {v7}, Ljava/util/LinkedHashMap;-><init>()V

    .line 142
    .line 143
    .line 144
    iput-object v7, v4, Ldc/b;->a:Ljava/util/LinkedHashMap;

    .line 145
    .line 146
    invoke-virtual {v1}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$MobileNetworkConstraint;->getSizeLimits()Ljava/util/Map;

    .line 147
    .line 148
    .line 149
    move-result-object v7

    .line 150
    invoke-interface {v7}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 151
    .line 152
    .line 153
    move-result-object v7

    .line 154
    invoke-interface {v7}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 155
    .line 156
    .line 157
    move-result-object v7

    .line 158
    :goto_5
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 159
    .line 160
    .line 161
    move-result v8

    .line 162
    if-eqz v8, :cond_9

    .line 163
    .line 164
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v8

    .line 168
    check-cast v8, Ljava/util/Map$Entry;

    .line 169
    .line 170
    invoke-interface {v8}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v9

    .line 174
    check-cast v9, Ljava/lang/String;

    .line 175
    .line 176
    invoke-interface {v8}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v8

    .line 180
    const-string v10, "null cannot be cast to non-null type kotlin.Number"

    .line 181
    .line 182
    invoke-static {v8, v10}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    check-cast v8, Ljava/lang/Number;

    .line 186
    .line 187
    invoke-virtual {v8}, Ljava/lang/Number;->longValue()J

    .line 188
    .line 189
    .line 190
    move-result-wide v10

    .line 191
    if-eq v3, v5, :cond_7

    .line 192
    .line 193
    if-eq v3, v6, :cond_7

    .line 194
    .line 195
    goto :goto_6

    .line 196
    :cond_7
    const-wide/16 v12, 0x1

    .line 197
    .line 198
    cmp-long v8, v10, v12

    .line 199
    .line 200
    if-nez v8, :cond_8

    .line 201
    .line 202
    const-wide/32 v10, 0x8f0d180

    .line 203
    .line 204
    .line 205
    :cond_8
    :goto_6
    const-string v8, "networkName"

    .line 206
    .line 207
    invoke-static {v9, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 211
    .line 212
    .line 213
    move-result-object v8

    .line 214
    iget-object v10, v4, Ldc/b;->a:Ljava/util/LinkedHashMap;

    .line 215
    .line 216
    invoke-interface {v10, v9, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    goto :goto_5

    .line 220
    :cond_9
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 221
    .line 222
    .line 223
    move-result-object v3

    .line 224
    invoke-virtual {p0, v3, v4}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 225
    .line 226
    .line 227
    goto/16 :goto_2

    .line 228
    .line 229
    :goto_7
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    invoke-static {v1}, Ldc/c;->c(Ljava/lang/Throwable;)V

    .line 233
    .line 234
    .line 235
    goto/16 :goto_1

    .line 236
    .line 237
    :cond_a
    return-object p0

    .line 238
    nop

    .line 239
    :sswitch_data_0
    .sparse-switch
        -0x10a6f250 -> :sswitch_3
        0x35f515 -> :sswitch_2
        0x98d26d3 -> :sswitch_1
        0x649a3d99 -> :sswitch_0
    .end sparse-switch
.end method

.method public static final getInstance()Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->Companion:Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$Companion;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$Companion;->getInstance()Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method private static final populateHlsAssetUrls$lambda$0(Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;Loi/q;Lcom/apple/android/music/storeapi/model/BagConfig;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "bagConfig"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2}, Lcom/apple/android/music/storeapi/model/BagConfig;->getFpsCertUrl()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->setCertificateUrl(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p2}, Lcom/apple/android/music/storeapi/model/BagConfig;->getHlsServerUrl()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->setLicenseServerUrl(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p2}, Lcom/apple/android/music/storeapi/model/BagConfig;->getHlsPrefetchKeyUrl()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    invoke-virtual {p0, p2}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->setSharedLicenseKeyUri(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    if-eqz p1, :cond_0

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->getCertificateUrl()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-virtual {p0}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->getLicenseServerUrl()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {p0}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->getSharedLicenseKeyUri()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-interface {p1, p2, v0, p0}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 45
    .line 46
    return-object p0
.end method

.method private static final populateHlsAssetUrls$lambda$1(Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;Ljava/lang/Throwable;LNj/G;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "cause"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "scope"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->TAG:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    new-instance p0, Ljava/lang/Throwable;

    .line 17
    .line 18
    invoke-direct {p0}, Ljava/lang/Throwable;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Ljava/lang/Throwable;->fillInStackTrace()Ljava/lang/Throwable;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 29
    .line 30
    return-object p0
.end method

.method public static final with(Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;)Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->Companion:Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$Companion;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$Companion;->with(Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;)Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method


# virtual methods
.method public areMusicVideosAllowed()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->mediaPlaybackPreferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->areMusicVideosAllowed()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public awaitConfigurationReady(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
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

    .line 1
    new-instance p0, LNj/l;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 v0, 0x1

    .line 8
    invoke-direct {p0, v0, p1}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, LNj/l;->s()V

    .line 12
    .line 13
    .line 14
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object p1, p0, LNj/l;->e:Lei/e;

    .line 23
    .line 24
    invoke-static {p1}, LNj/H;->a(Lei/e;)LUj/d;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v2, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$awaitConfigurationReady$2$1;

    .line 29
    .line 30
    invoke-direct {v2, p0}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$awaitConfigurationReady$2$1;-><init>(LNj/j;)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$awaitConfigurationReady$2$2;

    .line 34
    .line 35
    invoke-direct {v3, p0}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$awaitConfigurationReady$2$2;-><init>(LNj/j;)V

    .line 36
    .line 37
    .line 38
    const/4 v7, 0x0

    .line 39
    const-wide/16 v4, 0x0

    .line 40
    .line 41
    const/16 v6, 0x8

    .line 42
    .line 43
    invoke-static/range {v0 .. v7}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->awaitBagConfigWithTimeout$default(Lcom/apple/android/music/storeapi/stores/ConfigurationStore;LNj/G;Loi/l;Loi/p;JILjava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0}, LNj/l;->r()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 51
    .line 52
    if-ne p0, p1, :cond_0

    .line 53
    .line 54
    return-object p0

    .line 55
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 56
    .line 57
    return-object p0
.end method

.method public deviceHasOfflineSlot()Z
    .locals 9

    .line 1
    const/4 p0, 0x0

    .line 2
    :try_start_0
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    invoke-virtual {v0}, Llb/b;->h()Llb/b$b;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v0, v0, Llb/b$b;->b:Lcom/apple/android/music/foothill/impl/e;

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/apple/android/music/foothill/impl/e;->a()Ljava/util/ArrayList;

    .line 13
    .line 14
    .line 15
    move-result-object v0
    :try_end_0
    .catch LR8/b; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    invoke-static {}, LJ3/F;->b()J

    .line 17
    .line 18
    .line 19
    move-result-wide v1

    .line 20
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-eqz v3, :cond_3

    .line 29
    .line 30
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    check-cast v3, LS8/f;

    .line 35
    .line 36
    iget-wide v4, v3, LS8/f;->a:J

    .line 37
    .line 38
    const/4 v6, 0x3

    .line 39
    const/4 v7, 0x2

    .line 40
    const/4 v8, 0x1

    .line 41
    iget v3, v3, LS8/f;->b:I

    .line 42
    .line 43
    if-eq v3, v7, :cond_2

    .line 44
    .line 45
    if-ne v3, v6, :cond_1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    move v3, p0

    .line 49
    goto :goto_1

    .line 50
    :cond_2
    :goto_0
    move v3, v8

    .line 51
    :goto_1
    cmp-long v4, v1, v4

    .line 52
    .line 53
    if-nez v4, :cond_0

    .line 54
    .line 55
    if-eqz v3, :cond_0

    .line 56
    .line 57
    return v8

    .line 58
    :cond_3
    return p0

    .line 59
    :catch_0
    move-exception v0

    .line 60
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    return p0
.end method

.method public fairplaySubscriptionStatus()I
    .locals 9

    .line 1
    invoke-static {}, LJ3/F;->b()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    :try_start_0
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Llb/b;->h()Llb/b$b;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    iget-object p0, p0, Llb/b$b;->b:Lcom/apple/android/music/foothill/impl/e;

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/foothill/impl/e;->a()Ljava/util/ArrayList;

    .line 16
    .line 17
    .line 18
    move-result-object p0
    :try_end_0
    .catch LR8/b; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 20
    .line 21
    .line 22
    invoke-interface {p0}, Ljava/util/Collection;->size()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    const/4 v3, -0x1

    .line 27
    const/4 v4, 0x0

    .line 28
    :goto_0
    if-ge v4, v2, :cond_8

    .line 29
    .line 30
    invoke-virtual {p0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    check-cast v5, LS8/f;

    .line 35
    .line 36
    iget-wide v6, v5, LS8/f;->a:J

    .line 37
    .line 38
    cmp-long v8, v6, v0

    .line 39
    .line 40
    if-eqz v8, :cond_0

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_0
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    iget v5, v5, LS8/f;->b:I

    .line 48
    .line 49
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    .line 51
    .line 52
    move-result-object v6

    .line 53
    const/4 v7, 0x3

    .line 54
    if-nez v5, :cond_1

    .line 55
    .line 56
    const-string v8, "kFPSubscriptionInitialState"

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_1
    const/4 v8, 0x1

    .line 60
    if-ne v5, v8, :cond_2

    .line 61
    .line 62
    const-string v8, "kFPSubscriptionCanStreamContent"

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_2
    const/4 v8, 0x2

    .line 66
    if-ne v5, v8, :cond_3

    .line 67
    .line 68
    const-string v8, "kFPSubscriptionCanPlayContent"

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_3
    if-ne v5, v7, :cond_4

    .line 72
    .line 73
    const-string v8, "kFPSubscriptionCanStreamAndPlayContent"

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_4
    const/4 v8, 0x4

    .line 77
    if-ne v5, v8, :cond_5

    .line 78
    .line 79
    const-string v8, "kFPSubscriptionCanPlayContentButExpired"

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_5
    const/16 v8, 0x8

    .line 83
    .line 84
    if-ne v5, v8, :cond_6

    .line 85
    .line 86
    const-string v8, "kFPSubscriptionHasBeenCleaned"

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_6
    const/16 v8, 0x9

    .line 90
    .line 91
    if-ne v5, v8, :cond_7

    .line 92
    .line 93
    const-string v8, "kFPSubscriptionHasBeenRemoved"

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_7
    const-string v8, "Unknown Subscription State: "

    .line 97
    .line 98
    invoke-static {v5, v8}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v8

    .line 102
    :goto_1
    filled-new-array {v3, v6, v8}, [Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    invoke-static {v3, v7}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    const-string v6, "getSubscriptionStatus() FairPlay account id (%d) currentFairPlaySubscriptionStatus: %d - %s "

    .line 111
    .line 112
    invoke-static {v6, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move v3, v5

    .line 116
    :goto_2
    add-int/lit8 v4, v4, 0x1

    .line 117
    .line 118
    goto :goto_0

    .line 119
    :cond_8
    return v3

    .line 120
    :catch_0
    move-exception p0

    .line 121
    invoke-virtual {p0}, LR8/b;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    new-instance v0, Ljava/io/IOException;

    .line 125
    .line 126
    new-instance v1, Ljava/lang/StringBuilder;

    .line 127
    .line 128
    const-string v2, "Error getting subscription status. "

    .line 129
    .line 130
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    invoke-direct {v0, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    throw v0
.end method

.method public getAutoplayAccountFlag()Z
    .locals 3

    .line 1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->activeAccount()Lcom/apple/android/music/storeapi/model/Account;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x0

    .line 16
    return p0

    .line 17
    :cond_0
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/Account;->flags()Lcom/apple/android/music/storeapi/model/AccountFlags;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const-string v2, "autoPlay"

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Lcom/apple/android/music/storeapi/model/AccountFlags;->hasFlag(Ljava/lang/String;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-nez v1, :cond_1

    .line 28
    .line 29
    iget-boolean p0, p0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->DEFAULT_AUTOPLAY_FLAG:Z

    .line 30
    .line 31
    return p0

    .line 32
    :cond_1
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/Account;->flags()Lcom/apple/android/music/storeapi/model/AccountFlags;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iget-boolean p0, p0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->DEFAULT_AUTOPLAY_FLAG:Z

    .line 37
    .line 38
    invoke-virtual {v0, v2, p0}, Lcom/apple/android/music/storeapi/model/AccountFlags;->getFlag(Ljava/lang/String;Z)Z

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    return p0
.end method

.method public getCertificateUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->certificateUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getLicenseServerUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->licenseServerUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSharedLicenseKeyUri()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->sharedLicenseKeyUri:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getUserStoreFront()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->userStoreFront:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public hasValidFairplaySubscriptionStatus()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->fairplaySubscriptionStatus()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x4

    .line 8
    if-eq p0, v0, :cond_0

    .line 9
    .line 10
    const/4 p0, 0x1

    .line 11
    return p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0
.end method

.method public isAutomotive()Z
    .locals 0

    .line 1
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Llb/a;->m()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public isConfigurationReady()Z
    .locals 0

    .line 1
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public isEnhancedAudioEnabled()Z
    .locals 1

    .line 1
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig;->isEnhancedAudioEnabled()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->mediaPlaybackPreferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isEnhancedAudioEnabled()Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0
.end method

.method public isFHPersistentKeySupported()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public isHlsConfigurationValid()Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->getCertificateUrl()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-lez v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->getLicenseServerUrl()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-lez v0, :cond_0

    .line 21
    .line 22
    return v1

    .line 23
    :cond_0
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig;->getFpsCertUrl()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {p0, v2}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->setCertificateUrl(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig;->getHlsServerUrl()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {p0, v2}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->setLicenseServerUrl(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig;->getHlsPrefetchKeyUrl()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->setSharedLicenseKeyUri(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->getCertificateUrl()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-lez v0, :cond_2

    .line 59
    .line 60
    invoke-virtual {p0}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->getLicenseServerUrl()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 65
    .line 66
    .line 67
    move-result p0

    .line 68
    if-lez p0, :cond_2

    .line 69
    .line 70
    return v1

    .line 71
    :cond_2
    const/4 p0, 0x0

    .line 72
    return p0
.end method

.method public isThirdPartyAccountValid()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public populateHlsAssetUrls(Ljava/lang/String;Ljava/lang/String;Loi/q;)V
    .locals 8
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

    .line 1
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_1

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/BagConfig;->getFpsCertUrl()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-virtual {p0, p2}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->setCertificateUrl(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/BagConfig;->getHlsServerUrl()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    invoke-virtual {p0, p2}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->setLicenseServerUrl(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/BagConfig;->getHlsPrefetchKeyUrl()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->setSharedLicenseKeyUri(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    if-eqz p3, :cond_0

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->getCertificateUrl()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->getLicenseServerUrl()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    invoke-virtual {p0}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->getSharedLicenseKeyUri()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-interface {p3, p1, p2, p0}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    :cond_0
    return-void

    .line 46
    :cond_1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p1}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 55
    .line 56
    sget-object p1, LXj/b;->b:LXj/b;

    .line 57
    .line 58
    invoke-static {p1}, LNj/H;->a(Lei/e;)LUj/d;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    new-instance v2, LAa/h;

    .line 63
    .line 64
    const/4 p1, 0x7

    .line 65
    invoke-direct {v2, p0, p1, p3}, LAa/h;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    new-instance v3, Lcom/apple/android/music/browse/i;

    .line 69
    .line 70
    const/4 p1, 0x1

    .line 71
    invoke-direct {v3, p0, p1}, Lcom/apple/android/music/browse/i;-><init>(Ljava/lang/Object;I)V

    .line 72
    .line 73
    .line 74
    const/4 v7, 0x0

    .line 75
    const-wide/16 v4, 0x0

    .line 76
    .line 77
    const/16 v6, 0x8

    .line 78
    .line 79
    invoke-static/range {v0 .. v7}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->awaitBagConfigWithTimeout$default(Lcom/apple/android/music/storeapi/stores/ConfigurationStore;LNj/G;Loi/l;Loi/p;JILjava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    return-void
.end method

.method public refreshAccountFlags(Loi/l;)V
    .locals 4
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

    .line 1
    const-string v0, "callback"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LNj/D$a;->a:LNj/D$a;

    .line 7
    .line 8
    new-instance v1, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$refreshAccountFlags$$inlined$CoroutineExceptionHandler$1;

    .line 9
    .line 10
    invoke-direct {v1, v0, p0, p1}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$refreshAccountFlags$$inlined$CoroutineExceptionHandler$1;-><init>(LNj/D$a;Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;Loi/l;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->coroutineScope:LNj/G;

    .line 14
    .line 15
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 16
    .line 17
    sget-object v2, LXj/b;->b:LXj/b;

    .line 18
    .line 19
    invoke-interface {v1, v2}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    new-instance v2, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$refreshAccountFlags$1;

    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    invoke-direct {v2, p0, p1, v3}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$refreshAccountFlags$1;-><init>(Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;Loi/l;Lkotlin/coroutines/Continuation;)V

    .line 27
    .line 28
    .line 29
    const/4 p0, 0x2

    .line 30
    invoke-static {v0, v1, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public setCellularDataEnabled(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->mediaPlaybackPreferences:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->setPlaybackUseCellular(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setCertificateUrl(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->certificateUrl:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public setLicenseServerUrl(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->licenseServerUrl:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public setSharedLicenseKeyUri(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->sharedLicenseKeyUri:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public setThirdPartyMUTValidity(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public setThirdPartySubscriptionValidity(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public setUserStoreFront(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->userStoreFront:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public shouldAcquireLeaseFromLicense()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public shouldAssetRequestCompletionContinue(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/model/MediaAssetInfo;)Ljava/io/IOException;
    .locals 4

    .line 1
    const-string v0, "mediaItem"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Llb/a;->f()Lmb/a;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v1}, Llb/a;->a()LCk/b0;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    iget-object v1, v1, LCk/b0;->a:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v1, Landroid/content/Context;

    .line 25
    .line 26
    check-cast v0, Lmb/b;

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Lmb/b;->d(Landroid/content/Context;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-direct {p0}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->getBagDownloadConstraints()Ljava/util/Map;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getType()I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->contentTypeFromMediaItemType(I)I

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-interface {v1, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    const-wide/16 v2, 0x0

    .line 53
    .line 54
    if-eqz p1, :cond_0

    .line 55
    .line 56
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    invoke-interface {v1, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    check-cast p0, Ldc/b;

    .line 65
    .line 66
    if-eqz p0, :cond_0

    .line 67
    .line 68
    iget-object p0, p0, Ldc/b;->a:Ljava/util/LinkedHashMap;

    .line 69
    .line 70
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-virtual {p0, v0, p1}, Ljava/util/LinkedHashMap;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    check-cast p0, Ljava/lang/Number;

    .line 79
    .line 80
    invoke-virtual {p0}, Ljava/lang/Number;->longValue()J

    .line 81
    .line 82
    .line 83
    move-result-wide p0

    .line 84
    goto :goto_0

    .line 85
    :cond_0
    const-wide p0, 0x7fffffffffffffffL

    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    :goto_0
    if-eqz p2, :cond_1

    .line 91
    .line 92
    invoke-virtual {p2}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->getFileSize()J

    .line 93
    .line 94
    .line 95
    move-result-wide v0

    .line 96
    goto :goto_1

    .line 97
    :cond_1
    move-wide v0, p0

    .line 98
    :goto_1
    cmp-long p2, p0, v2

    .line 99
    .line 100
    const/4 v2, 0x1

    .line 101
    const/4 v3, 0x0

    .line 102
    if-lez p2, :cond_2

    .line 103
    .line 104
    move p2, v2

    .line 105
    goto :goto_2

    .line 106
    :cond_2
    move p2, v3

    .line 107
    :goto_2
    cmp-long p0, v0, p0

    .line 108
    .line 109
    if-lez p0, :cond_3

    .line 110
    .line 111
    move p0, v2

    .line 112
    goto :goto_3

    .line 113
    :cond_3
    move p0, v3

    .line 114
    :goto_3
    if-eqz p2, :cond_4

    .line 115
    .line 116
    if-eqz p0, :cond_4

    .line 117
    .line 118
    goto :goto_4

    .line 119
    :cond_4
    move v2, v3

    .line 120
    :goto_4
    const/4 p0, 0x0

    .line 121
    if-nez v2, :cond_5

    .line 122
    .line 123
    return-object p0

    .line 124
    :cond_5
    new-instance p1, Lcom/apple/android/music/playback/model/MediaPlayerException;

    .line 125
    .line 126
    const/16 p2, 0x8

    .line 127
    .line 128
    invoke-direct {p1, p2, p0}, Lcom/apple/android/music/playback/model/MediaPlayerException;-><init>(ILjava/lang/Throwable;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {p1, v3}, Lcom/apple/android/music/playback/model/MediaPlayerException;->setCanSuppressSequential(Z)V

    .line 132
    .line 133
    .line 134
    return-object p1
.end method

.method public updateAutoPlayAccountFlags(Z)V
    .locals 4

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const-string v1, "autoPlay"

    .line 11
    .line 12
    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    sget-object p1, LNj/D$a;->a:LNj/D$a;

    .line 16
    .line 17
    new-instance v1, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$updateAutoPlayAccountFlags$$inlined$CoroutineExceptionHandler$1;

    .line 18
    .line 19
    invoke-direct {v1, p1, p0}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$updateAutoPlayAccountFlags$$inlined$CoroutineExceptionHandler$1;-><init>(LNj/D$a;Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;)V

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->coroutineScope:LNj/G;

    .line 23
    .line 24
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 25
    .line 26
    sget-object v2, LXj/b;->b:LXj/b;

    .line 27
    .line 28
    invoke-virtual {v2, v1}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    new-instance v2, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$updateAutoPlayAccountFlags$1;

    .line 33
    .line 34
    const/4 v3, 0x0

    .line 35
    invoke-direct {v2, v0, p0, v3}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$updateAutoPlayAccountFlags$1;-><init>(Ljava/util/HashMap;Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;Lkotlin/coroutines/Continuation;)V

    .line 36
    .line 37
    .line 38
    const/4 p0, 0x2

    .line 39
    invoke-static {p1, v1, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 40
    .line 41
    .line 42
    return-void
.end method
