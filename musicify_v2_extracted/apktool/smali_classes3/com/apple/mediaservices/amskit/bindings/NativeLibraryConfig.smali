.class public Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lorg/bytedeco/javacpp/tools/InfoMapper;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0011\u0008\u0017\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u000c\u0010\u0008\u001a\u00020\u0005*\u00020\tH\u0014J\u000c\u0010\n\u001a\u00020\u0005*\u00020\tH\u0014J\u000c\u0010\u000b\u001a\u00020\u0005*\u00020\tH\u0014J\u000c\u0010\u000c\u001a\u00020\u0005*\u00020\tH\u0014J\u000c\u0010\r\u001a\u00020\u0005*\u00020\tH\u0004J\u000c\u0010\u000e\u001a\u00020\u0005*\u00020\tH\u0004J\n\u0010\u000f\u001a\u00020\u0005*\u00020\tJ\n\u0010\u0010\u001a\u00020\u0005*\u00020\tJ\u000c\u0010\u0011\u001a\u00020\u0005*\u00020\tH\u0004J\u000c\u0010\u0012\u001a\u00020\u0005*\u00020\tH\u0004J\u000c\u0010\u0013\u001a\u00020\u0005*\u00020\tH\u0002J\u000c\u0010\u0014\u001a\u00020\u0005*\u00020\tH\u0004J\u000c\u0010\u0015\u001a\u00020\u0005*\u00020\tH\u0004J\u000c\u0010\u0016\u001a\u00020\u0005*\u00020\tH\u0004J\u000c\u0010\u0017\u001a\u00020\u0005*\u00020\tH\u0004J\u000c\u0010\u0018\u001a\u00020\u0005*\u00020\tH\u0004\u00a8\u0006\u001a"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;",
        "Lorg/bytedeco/javacpp/tools/InfoMapper;",
        "<init>",
        "()V",
        "map",
        "",
        "infoMap",
        "Lorg/bytedeco/javacpp/tools/InfoMap;",
        "applyExtras",
        "Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;",
        "applyTypeMappings",
        "applyModuleGenerators",
        "applyTaskInfos",
        "generateIBag",
        "generateBagValue",
        "mediaTokens",
        "metricsSamplingProvider",
        "generateExternalAppIntegrityProvider",
        "generateFPDIProvider",
        "generateChannelLinkTask",
        "generateAuthentication",
        "generateIdMS",
        "generateSession",
        "generateUrlPatternMatcher",
        "generateITFEProvider",
        "Companion",
        "AMSKit_fullRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Properties;
    global = "com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore"
    target = "com.apple.mediaservices.amskit.bindings"
    value = {
        .subannotation Lorg/bytedeco/javacpp/annotation/Platform;
            include = {
                "AMSKit/Android/library/src/main/cpp/AMSKit.hpp",
                "AMSKit/Android/library/src/main/cpp/Anisette/AnisetteV3.hpp",
                "AMSKit/Android/library/src/main/cpp/Authentication/AndroidAuthContext.hpp",
                "AMSKit/Android/library/src/main/cpp/Finance/FinanceRequestHandlerUtils.hpp",
                "AMSKit/Android/library/src/main/cpp/Finance/FinanceRequestHandlerWithDefaultAuthContext.hpp",
                "AMSKit/Android/library/src/main/cpp/IdMSBagUtils.hpp",
                "AMSKit/Core/Accounts/AccountCredential.hpp",
                "AMSKit/Core/Accounts/AccountProvider.hpp",
                "AMSKit/Core/Accounts/Authentication/AuthContext.hpp",
                "AMSKit/Core/Accounts/SignOutTask.hpp",
                "AMSKit/Core/Accounts/Authentication/AuthenticateRequest.hpp",
                "AMSKit/Core/Accounts/Authentication/AuthenticateResult.hpp",
                "AMSKit/Core/Accounts/Authentication/Commerce/CommerceAuthenticateOptions.hpp",
                "AMSKit/Core/Accounts/Authentication/Credentials/CredentialsAuthenticateOptions.hpp",
                "AMSKit/Core/Accounts/Authentication/Credentials/CredentialsAuthenticateTask.hpp",
                "AMSKit/Core/Accounts/Authentication/IdMSBackfill/IdMSBackfillAuthenticationTask.hpp",
                "AMSKit/Core/Age Assurance/ExternalAgeSignals.hpp",
                "AMSKit/Core/Age Assurance/GetAgeSignalsTask.hpp",
                "AMSKit/Core/Age Assurance/CheckAgeMismatchTask.hpp",
                "AMSKit/Core/Async Handling/Task.hpp",
                "AMSKit/Core/Bag/IBag.hpp",
                "AMSKit/Core/Bag/BagService.hpp",
                "AMSKit/Core/Bag/BagValue.hpp",
                "AMSKit/Core/Bag/SynchronousBagPolicy.hpp",
                "AMSKit/Core/Campaign Attribution/CampaignAttributionTaskOptions.hpp",
                "AMSKit/Core/ChannelLinking/ChannelLinkParams.hpp",
                "AMSKit/Core/ChannelLinking/ChannelLinkResult.hpp",
                "AMSKit/Core/ChannelLinking/ChannelLinkTask.hpp",
                "AMSKit/Core/ChannelLinking/ChannelLinkTaskOptions.hpp",
                "AMSKit/Core/Data Storage/Data.hpp",
                "AMSKit/Core/Data Storage/JsonEncode.hpp",
                "AMSKit/Core/Dialog Handling/DialogAction.hpp",
                "AMSKit/Core/Dialog Handling/DialogRequest.hpp",
                "AMSKit/Core/Dialog Handling/DialogResult.hpp",
                "AMSKit/Core/Dialog Handling/DialogTextField.hpp",
                "AMSKit/Core/Error Handling/Error.hpp",
                "AMSKit/Core/Error Handling/ErrorCode.hpp",
                "AMSKit/Core/FairPlay/AnisetteProvider.hpp",
                "AMSKit/Core/FairPlay/BuiltInAnisetteProvider.hpp",
                "AMSKit/Core/FairPlay/ExternalAppIntegrityProvider.hpp",
                "AMSKit/Core/FairPlay/FairPlayDeviceIdentityProvider.hpp",
                "AMSKit/Core/FairPlay/MescalProvider.hpp",
                "AMSKit/Core/FairPlay/NativeAnisetteProvider.hpp",
                "AMSKit/Core/ITFE/ITFEProvider.hpp",
                "AMSKit/Core/ICloud/iCloudAuthenticate.hpp",
                "AMSKit/Core/IdMS/Bag/BagService.hpp",
                "AMSKit/Core/IdMS/Bag/StaticBag.hpp",
                "AMSKit/Core/IdMS/Heartbeat/HeartbeatTask.hpp",
                "AMSKit/Core/IdMS/Environment.hpp",
                "AMSKit/Core/Logging/LoggingProvider.hpp",
                "AMSKit/Core/Marketing/FetchMarketingItemTaskOptions.hpp",
                "AMSKit/Core/Ratings/RatingsData.hpp",
                "AMSKit/Core/Ratings/RatingsProviderTask.hpp",
                "AMSKit/Core/Ratings/AgeGroupContentPolicyData.hpp",
                "AMSKit/Core/Ratings/AgeGroupContentPolicyOptions.hpp",
                "AMSKit/Core/Marketing/MarketingItem.hpp",
                "AMSKit/Core/Marketing/MarketingItemAction.hpp",
                "AMSKit/Core/Media/MediaArtwork.hpp",
                "AMSKit/Core/Media/MediaToken.hpp",
                "AMSKit/Core/Media/MediaTokenFetchProperties.hpp",
                "AMSKit/Core/Media/MediaTokenProvider.hpp",
                "AMSKit/Core/Media/MediaTokenProviderOptions.hpp",
                "AMSKit/Core/Media/MediaTokenStore.hpp",
                "AMSKit/Core/Media/NetworkMediaTokenProvider.hpp",
                "AMSKit/Core/Metrics/HTTPTransactionMetrics.hpp",
                "AMSKit/Core/Metrics/LoadURLMetricsEvent.hpp",
                "AMSKit/Core/Metrics/LoadURLMetricsEventConfig.hpp",
                "AMSKit/Core/Metrics/MetricsIdentifierKey.hpp",
                "AMSKit/Core/Metrics/MetricsIdentifierProvider.hpp",
                "AMSKit/Core/Metrics/MetricsLoggingEvent.hpp",
                "AMSKit/Core/Metrics/MetricsProvider.hpp",
                "AMSKit/Core/Metrics/MetricsSamplingProvider.hpp",
                "AMSKit/Core/Presentation/PageRequest.hpp",
                "AMSKit/Core/Presentation/PageRequestResult.hpp",
                "AMSKit/Core/Privacy/AcceptPrivacyTask.hpp",
                "AMSKit/Core/Purchases/PurchaseType.hpp",
                "AMSKit/Core/Purchases/PurchaseHandler.hpp",
                "AMSKit/Core/Purchases/PurchaseResult.hpp",
                "AMSKit/Core/Purchases/PurchaseOptions.hpp",
                "AMSKit/Core/Purchases/PurchaseTask.hpp",
                "AMSKit/Core/URL Handling/HTTPConstants.hpp",
                "AMSKit/Core/URL Handling/HTTPError.hpp",
                "AMSKit/Core/URL Handling/Request Encoding/EncodeHTTPRequestOptions.hpp",
                "AMSKit/Core/URL Handling/Request Executing/ExecuteHTTPRequestOptions.hpp",
                "AMSKit/Core/URL Handling/URLPatternMatcher.hpp",
                "AMSKit/Core/Utils/Interface.hpp",
                "AMSKit/Core/Utils/MapUtils.hpp",
                "AMSKit/Core/Utils/ServiceProvider.hpp",
                "AMSKit/Core/Utils/Session.hpp",
                "AMSKit/Core/Web Containers/Actions/BuyAction.hpp",
                "AMSKit/Core/Web Containers/Actions/OpenURLAction.hpp",
                "AMSKit/Core/Web Containers/Actions/WebActionRegistry.hpp",
                "AMSKit/Core/Web Containers/Actions/WebActionRunnerHandler.hpp",
                "AMSKit/Core/Web Containers/ViewControllers/ViewController.hpp",
                "AMSKit/Core/Web Containers/ViewControllers/WebContainerViewController.hpp",
                "AMSKit/Core/Web Containers/ViewControllers/WebPagePresenter.hpp",
                "AMSKit/Core/Web Containers/ViewControllers/WebPageViewController.hpp",
                "AMSKit/Core/Web Containers/Views/ActivityIndicatorView.hpp",
                "AMSKit/Core/Web Containers/Views/BarButtonItem.hpp",
                "AMSKit/Core/Web Containers/Views/Button.hpp",
                "AMSKit/Core/Web Containers/Views/Control.hpp",
                "AMSKit/Core/Web Containers/Views/ErrorView.hpp",
                "AMSKit/Core/Web Containers/Views/Label.hpp",
                "AMSKit/Core/Web Containers/Views/MessageLoadingView.hpp",
                "AMSKit/Core/Web Containers/Views/NavigationBar.hpp",
                "AMSKit/Core/Web Containers/Views/NavigationView.hpp",
                "AMSKit/Core/Web Containers/Views/SandboxedWebView.hpp",
                "AMSKit/Core/Web Containers/Views/View.hpp",
                "AMSKit/Core/Web Containers/Views/ViewAnimation.hpp",
                "AMSKit/Core/Web Containers/Views/ViewColor.hpp",
                "AMSKit/Core/Web Containers/Views/ViewUnits.hpp",
                "AMSKit/Core/Web Containers/Views/WebCameraReaderInfoView.hpp",
                "AMSKit/Core/Web Containers/Views/WebContainerView.hpp",
                "AMSKit/Core/Web Containers/Views/WebSnapshotView.hpp",
                "AMSKit/Core/Web Containers/WebJSRequest.hpp",
                "AMSKit/Core/Web Containers/WebJSResponse.hpp",
                "AMSKit/Core/Web Containers/Views/WebView.hpp",
                "AMSKit/Core/Web Containers/Views/Window.hpp",
                "AMSKit/Core/Web Containers/Views/WindowScene.hpp",
                "AMSKit/Core/Web Containers/NavigationItem.hpp",
                "AMSKit/Core/Web Containers/WebAppearance.hpp",
                "AMSKit/Core/Web Containers/ViewFactory.hpp",
                "AMSKit/Core/Web Containers/WebClientContext.hpp",
                "AMSKit/Core/Web Containers/JSAccountOption.hpp",
                "AMSKit/Core/Web Containers/Models/WebButtonModel.hpp",
                "AMSKit/Core/Web Containers/WebHandler.hpp",
                "AMSKit/Core/Web Containers/ViewControllers/WebViewController.hpp",
                "AMSKit/Core/Web Containers/ViewControllers/NavigationController.hpp",
                "AMSKit/Core/Web Containers/WebJSDataProvider.hpp",
                "AMSKit/Android/library/src/main/cpp/WebContainers/AdaptorViewController.hpp",
                "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidActivityIndicatorView.hpp",
                "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidBarButtonItem.hpp",
                "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidButton.hpp",
                "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidControl.hpp",
                "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidErrorView.hpp",
                "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidLabel.hpp",
                "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidMessageLoadingView.hpp",
                "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidNavigationBar.hpp",
                "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidNavigationView.hpp",
                "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidSandboxedWebHandler.hpp",
                "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidSandboxedWebView.hpp",
                "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidView.hpp",
                "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidViewEvents.hpp",
                "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidViewColor.hpp",
                "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidViewFactory.hpp",
                "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidWebCameraReaderInfoView.hpp",
                "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidWebContainerView.hpp",
                "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidWebSnapshotView.hpp",
                "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidWebView.hpp",
                "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidWindow.hpp",
                "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidWindowScene.hpp",
                "AMSKit/Android/library/src/main/cpp/WebContainers/Utils.hpp",
                "AMSKit/Core/Finance/FinanceMetricsEvent.hpp",
                "AMSKit/Core/Media/CachedTokenProvider.hpp"
            }
            includepath = {
                "../../../../../../.."
            }
        .end subannotation
    }
.end annotation


# static fields
.field public static final Companion:Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig$Companion;

.field public static final PACKAGE:Ljava/lang/String; = "com.apple.mediaservices.amskit"

.field public static final REPO_ROOT_DIR:Ljava/lang/String; = "../../../../../../.."


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;->Companion:Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;Lorg/bytedeco/javacpp/tools/InfoMap;Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;->map$lambda$1(Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;Lorg/bytedeco/javacpp/tools/InfoMap;Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final generateChannelLinkTask(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V
    .locals 14

    .line 1
    const-string v1, "std::set<std::string>"

    .line 2
    .line 3
    filled-new-array {v1}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-string v2, "StringSet"

    .line 12
    .line 13
    filled-new-array {v2}, [Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->define()Lorg/bytedeco/javacpp/tools/Info;

    .line 22
    .line 23
    .line 24
    const-string v1, "AMSCore::ChannelLinkTask::Options"

    .line 25
    .line 26
    filled-new-array {v1}, [Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    const-string v2, "ChannelLinkTaskOptions"

    .line 35
    .line 36
    filled-new-array {v2}, [Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 41
    .line 42
    .line 43
    const-string v1, "AMSCore::ChannelLinkTask::OptionsBuilder"

    .line 44
    .line 45
    filled-new-array {v1}, [Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    const-string v2, "ChannelLinkTaskOptionsBuilder"

    .line 54
    .line 55
    filled-new-array {v2}, [Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 60
    .line 61
    .line 62
    const/16 v10, 0x1fe

    .line 63
    .line 64
    const/4 v11, 0x0

    .line 65
    const-string v1, "AMSCore::ChannelLinkTask::ChannelLinkParams"

    .line 66
    .line 67
    const/4 v2, 0x0

    .line 68
    const/4 v3, 0x0

    .line 69
    const/4 v4, 0x0

    .line 70
    const/4 v5, 0x0

    .line 71
    const/4 v6, 0x0

    .line 72
    const/4 v7, 0x0

    .line 73
    const/4 v8, 0x0

    .line 74
    const/4 v9, 0x0

    .line 75
    move-object v0, p1

    .line 76
    invoke-static/range {v0 .. v11}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    const/16 v12, 0x77e

    .line 80
    .line 81
    const/4 v13, 0x0

    .line 82
    const-string v1, "AMSCore::ChannelLinkTask::ChannelLinkResult"

    .line 83
    .line 84
    const/4 v8, 0x1

    .line 85
    const/4 v10, 0x0

    .line 86
    invoke-static/range {v0 .. v13}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeTaskAndExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)Lorg/bytedeco/javacpp/tools/Info;

    .line 87
    .line 88
    .line 89
    const-string v1, "AMSCore::ChannelLinkTask::ChannelLinkResult::StatusCode"

    .line 90
    .line 91
    filled-new-array {v1}, [Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->enumerate()Lorg/bytedeco/javacpp/tools/Info;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    const-string v2, "byte"

    .line 104
    .line 105
    filled-new-array {v2}, [Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    const-string v2, "@Cast(\"AMSCore::ChannelLinkTask::ChannelLinkResult::StatusCode\")"

    .line 114
    .line 115
    filled-new-array {v2}, [Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 120
    .line 121
    .line 122
    const-string v1, "std::ostream &AMSCore::operator<<(std::ostream &, const AMSCore::ChannelLinkTask::ChannelLinkResult &)"

    .line 123
    .line 124
    filled-new-array {v1}, [Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 133
    .line 134
    .line 135
    return-void
.end method

.method private static final map$lambda$1(Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;Lorg/bytedeco/javacpp/tools/InfoMap;Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "$this$CollectInfoMaps"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p2}, Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;->applyTypeMappings(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, p2}, Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;->applyModuleGenerators(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, p2}, Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;->applyTaskInfos(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, p2}, Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;->applyExtras(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->getInfoList$AMSKit_fullRelease()Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result p2

    .line 30
    if-eqz p2, :cond_0

    .line 31
    .line 32
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    check-cast p2, Lorg/bytedeco/javacpp/tools/Info;

    .line 37
    .line 38
    invoke-virtual {p1, p2}, Lorg/bytedeco/javacpp/tools/InfoMap;->put(Lorg/bytedeco/javacpp/tools/Info;)Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    .line 44
    return-object p0
.end method


# virtual methods
.method public applyExtras(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V
    .locals 0

    .line 1
    const-string p0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public applyModuleGenerators(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;->generateFPDIProvider(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 7
    .line 8
    .line 9
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/GenerateAgeAssuranceKt;->generateAgeAssurance(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;->generateExternalAppIntegrityProvider(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 13
    .line 14
    .line 15
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/GenerateAcceptPrivacyTaskKt;->generateAcceptPrivacyTask(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;->generateBagValue(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;->mediaTokens(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 22
    .line 23
    .line 24
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/ErrorCodesKt;->errorCodes(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/GenerateMetricsKt;->generateMetricsIdentifier(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 28
    .line 29
    .line 30
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/GenerateMetricsKt;->generateMetricsProvider(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;->metricsSamplingProvider(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 34
    .line 35
    .line 36
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/GenerateNetworkingKt;->generateNetworking(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;->generateIBag(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;->generateIdMS(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 43
    .line 44
    .line 45
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/GenerateDialogHandlingKt;->generateDialogHandling(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 46
    .line 47
    .line 48
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/GenerateMarkentingKt;->generateMarketing(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 49
    .line 50
    .line 51
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/GenerateRatingsKt;->generateRatings(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 52
    .line 53
    .line 54
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;->generateChannelLinkTask(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 55
    .line 56
    .line 57
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/GeneratePurchaseTaskKt;->generatePurchaseTask(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;->generateAuthentication(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;->generateSession(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;->generateUrlPatternMatcher(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 67
    .line 68
    .line 69
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/GenerateWebContainersKt;->generateWebContainers(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;->generateITFEProvider(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 73
    .line 74
    .line 75
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/GenerateLoggerKt;->generateLogger(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 76
    .line 77
    .line 78
    return-void
.end method

.method public applyTaskInfos(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V
    .locals 14

    .line 1
    const-string p0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/16 v10, 0x1fc

    .line 7
    .line 8
    const/4 v11, 0x0

    .line 9
    const-string v1, "std::vector<std::string>"

    .line 10
    .line 11
    const-string v2, "StringVector"

    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    const/4 v4, 0x0

    .line 15
    const/4 v5, 0x0

    .line 16
    const/4 v6, 0x0

    .line 17
    const/4 v7, 0x0

    .line 18
    const/4 v8, 0x0

    .line 19
    const/4 v9, 0x0

    .line 20
    move-object v0, p1

    .line 21
    invoke-static/range {v0 .. v11}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    const/16 v12, 0x77e

    .line 25
    .line 26
    const/4 v13, 0x0

    .line 27
    const-string v1, "AMSCore::PageRequestResult"

    .line 28
    .line 29
    const/4 v2, 0x0

    .line 30
    const/4 v8, 0x1

    .line 31
    const/4 v10, 0x0

    .line 32
    invoke-static/range {v0 .. v13}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeTaskAndExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)Lorg/bytedeco/javacpp/tools/Info;

    .line 33
    .line 34
    .line 35
    const-string p0, "AMSCore::Task<DataBuffer>"

    .line 36
    .line 37
    filled-new-array {p0}, [Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v11

    .line 41
    const/16 v12, 0x37c

    .line 42
    .line 43
    const-string v1, "AMSCore::DataBuffer"

    .line 44
    .line 45
    const-string v2, "DataBuffer"

    .line 46
    .line 47
    invoke-static/range {v0 .. v13}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeTaskAndExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)Lorg/bytedeco/javacpp/tools/Info;

    .line 48
    .line 49
    .line 50
    const/16 v12, 0x79c

    .line 51
    .line 52
    const-string v1, "AMSCore::TimePoint"

    .line 53
    .line 54
    const-string v2, "Chrono.TimePoint"

    .line 55
    .line 56
    const-string v6, "ExpectedTimePoint"

    .line 57
    .line 58
    const-string v7, "TimePointTask"

    .line 59
    .line 60
    const/4 v8, 0x0

    .line 61
    const/4 v11, 0x0

    .line 62
    invoke-static/range {v0 .. v13}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeTaskAndExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)Lorg/bytedeco/javacpp/tools/Info;

    .line 63
    .line 64
    .line 65
    const-string p0, "AMSCore::Task<HTTPResponse>"

    .line 66
    .line 67
    filled-new-array {p0}, [Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v11

    .line 71
    const/16 v12, 0x39c

    .line 72
    .line 73
    const-string v1, "AMSCore::HTTPResponse"

    .line 74
    .line 75
    const-string v2, "com.apple.mediaservices.amskit.bindings.HTTPResponse"

    .line 76
    .line 77
    const-string v6, "ExpectedHTTPResponse"

    .line 78
    .line 79
    const-string v7, "HTTPResponseTask"

    .line 80
    .line 81
    invoke-static/range {v0 .. v13}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeTaskAndExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)Lorg/bytedeco/javacpp/tools/Info;

    .line 82
    .line 83
    .line 84
    const/16 v12, 0x77c

    .line 85
    .line 86
    const-string v1, "void"

    .line 87
    .line 88
    const-string v2, "Unit"

    .line 89
    .line 90
    const/4 v6, 0x0

    .line 91
    const/4 v7, 0x0

    .line 92
    const/4 v8, 0x1

    .line 93
    const/4 v11, 0x0

    .line 94
    invoke-static/range {v0 .. v13}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeTaskAndExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)Lorg/bytedeco/javacpp/tools/Info;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    const-string v10, "@StdMove"

    .line 99
    .line 100
    filled-new-array {v10}, [Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 105
    .line 106
    .line 107
    const/16 v8, 0x3c

    .line 108
    .line 109
    const-string v1, "void"

    .line 110
    .line 111
    const-string v2, "Unit"

    .line 112
    .line 113
    const/4 v7, 0x1

    .line 114
    move-object v0, p1

    .line 115
    invoke-static/range {v0 .. v9}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeGuaranteedTaskInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;ZILjava/lang/Object;)Lorg/bytedeco/javacpp/tools/Info;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    filled-new-array {v10}, [Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 124
    .line 125
    .line 126
    const/16 v12, 0x7fe

    .line 127
    .line 128
    const-string v1, "AMSCore::MediaToken"

    .line 129
    .line 130
    const/4 v2, 0x0

    .line 131
    const/4 v7, 0x0

    .line 132
    const/4 v8, 0x0

    .line 133
    const/4 v10, 0x0

    .line 134
    move-object v0, p1

    .line 135
    invoke-static/range {v0 .. v13}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeTaskAndExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)Lorg/bytedeco/javacpp/tools/Info;

    .line 136
    .line 137
    .line 138
    const-string v1, "AMSCore::BagService"

    .line 139
    .line 140
    invoke-static/range {v0 .. v13}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeTaskAndExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)Lorg/bytedeco/javacpp/tools/Info;

    .line 141
    .line 142
    .line 143
    const/16 v12, 0x77e

    .line 144
    .line 145
    const-string v1, "AMSCore::AuthenticateResult"

    .line 146
    .line 147
    const/4 v8, 0x1

    .line 148
    invoke-static/range {v0 .. v13}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeTaskAndExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)Lorg/bytedeco/javacpp/tools/Info;

    .line 149
    .line 150
    .line 151
    const/16 v12, 0x7f0

    .line 152
    .line 153
    const-string v1, "AMSCore::AccountIdentity"

    .line 154
    .line 155
    const-string v2, "com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl"

    .line 156
    .line 157
    const-string v3, "AccountIdentityImpl"

    .line 158
    .line 159
    const-string v4, "com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl"

    .line 160
    .line 161
    const/4 v8, 0x0

    .line 162
    invoke-static/range {v0 .. v13}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeTaskAndExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)Lorg/bytedeco/javacpp/tools/Info;

    .line 163
    .line 164
    .line 165
    new-instance v5, Lcom/apple/mediaservices/amskit/bindings/StorageType$SharedPointer;

    .line 166
    .line 167
    const-string p0, "AMSCore::IBundleInfo"

    .line 168
    .line 169
    invoke-direct {v5, p0}, Lcom/apple/mediaservices/amskit/bindings/StorageType$SharedPointer;-><init>(Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    const/16 v12, 0x7e0

    .line 173
    .line 174
    const-string v1, "std::shared_ptr<AMSCore::IBundleInfo>"

    .line 175
    .line 176
    const-string v2, "com.apple.mediaservices.amskit.bindings.BundleInfoWrapper"

    .line 177
    .line 178
    const-string v3, "BundleInfoWrapper"

    .line 179
    .line 180
    const-string v4, "com.apple.mediaservices.amskit.bindings.BundleInfoWrapper"

    .line 181
    .line 182
    invoke-static/range {v0 .. v13}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeTaskAndExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)Lorg/bytedeco/javacpp/tools/Info;

    .line 183
    .line 184
    .line 185
    const/16 v12, 0x770

    .line 186
    .line 187
    const-string v1, "AMSCore::Any"

    .line 188
    .line 189
    const-string v2, "com.apple.mediaservices.amskit.datastorage.AMSAnyImpl"

    .line 190
    .line 191
    const-string v3, "AMSAnyImpl"

    .line 192
    .line 193
    const-string v4, "com.apple.mediaservices.amskit.datastorage.AMSAnyImpl"

    .line 194
    .line 195
    const/4 v5, 0x0

    .line 196
    const/4 v8, 0x1

    .line 197
    invoke-static/range {v0 .. v13}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeTaskAndExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)Lorg/bytedeco/javacpp/tools/Info;

    .line 198
    .line 199
    .line 200
    const/16 v12, 0x7f0

    .line 201
    .line 202
    const-string v1, "AMSCore::AnyMap"

    .line 203
    .line 204
    const-string v2, "com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl"

    .line 205
    .line 206
    const-string v3, "AMSAnyMapImpl"

    .line 207
    .line 208
    const-string v4, "com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl"

    .line 209
    .line 210
    const/4 v8, 0x0

    .line 211
    invoke-static/range {v0 .. v13}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeTaskAndExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)Lorg/bytedeco/javacpp/tools/Info;

    .line 212
    .line 213
    .line 214
    const-string v1, "AMSCore::AnyVector"

    .line 215
    .line 216
    const-string v2, "com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl"

    .line 217
    .line 218
    const-string v3, "AMSAnyVectorImpl"

    .line 219
    .line 220
    const-string v4, "com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl"

    .line 221
    .line 222
    invoke-static/range {v0 .. v13}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeTaskAndExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)Lorg/bytedeco/javacpp/tools/Info;

    .line 223
    .line 224
    .line 225
    new-instance v5, Lcom/apple/mediaservices/amskit/bindings/StorageType$UniquePointer;

    .line 226
    .line 227
    const-string p0, "AMSCore::IMediaAccount"

    .line 228
    .line 229
    invoke-direct {v5, p0}, Lcom/apple/mediaservices/amskit/bindings/StorageType$UniquePointer;-><init>(Ljava/lang/String;)V

    .line 230
    .line 231
    .line 232
    const/16 v12, 0x760

    .line 233
    .line 234
    const-string v1, "std::unique_ptr<AMSCore::IMediaAccount>"

    .line 235
    .line 236
    const-string v2, "com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptorUptr"

    .line 237
    .line 238
    const-string v3, "MediaAccountAdaptorUptr"

    .line 239
    .line 240
    const-string v4, "com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptorUptr"

    .line 241
    .line 242
    const/4 v8, 0x1

    .line 243
    invoke-static/range {v0 .. v13}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeTaskAndExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)Lorg/bytedeco/javacpp/tools/Info;

    .line 244
    .line 245
    .line 246
    new-instance v5, Lcom/apple/mediaservices/amskit/bindings/StorageType$SharedPointer;

    .line 247
    .line 248
    invoke-direct {v5, p0}, Lcom/apple/mediaservices/amskit/bindings/StorageType$SharedPointer;-><init>(Ljava/lang/String;)V

    .line 249
    .line 250
    .line 251
    const-string v1, "std::shared_ptr<AMSCore::IMediaAccount>"

    .line 252
    .line 253
    const-string v2, "com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor"

    .line 254
    .line 255
    const-string v3, "MediaAccountAdaptor"

    .line 256
    .line 257
    const-string v4, "com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor"

    .line 258
    .line 259
    const/4 v8, 0x0

    .line 260
    invoke-static/range {v0 .. v13}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeTaskAndExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)Lorg/bytedeco/javacpp/tools/Info;

    .line 261
    .line 262
    .line 263
    new-instance v5, Lcom/apple/mediaservices/amskit/bindings/StorageType$SharedPointer;

    .line 264
    .line 265
    const-string p0, "AMSCore::IHTTPCookieProvider"

    .line 266
    .line 267
    invoke-direct {v5, p0}, Lcom/apple/mediaservices/amskit/bindings/StorageType$SharedPointer;-><init>(Ljava/lang/String;)V

    .line 268
    .line 269
    .line 270
    const-string v1, "std::shared_ptr<AMSCore::IHTTPCookieProvider>"

    .line 271
    .line 272
    const-string v2, "com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderImpl"

    .line 273
    .line 274
    const-string v3, "HTTPCookieProviderImpl"

    .line 275
    .line 276
    const-string v4, "com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderImpl"

    .line 277
    .line 278
    const/4 v8, 0x1

    .line 279
    invoke-static/range {v0 .. v13}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeTaskAndExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)Lorg/bytedeco/javacpp/tools/Info;

    .line 280
    .line 281
    .line 282
    const/16 v12, 0x77c

    .line 283
    .line 284
    const-string v1, "std::vector<std::unique_ptr<AMSCore::IMediaAccount> >"

    .line 285
    .line 286
    const-string v2, "IMediaAccountVector"

    .line 287
    .line 288
    const/4 v3, 0x0

    .line 289
    const/4 v4, 0x0

    .line 290
    const/4 v5, 0x0

    .line 291
    invoke-static/range {v0 .. v13}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeTaskAndExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)Lorg/bytedeco/javacpp/tools/Info;

    .line 292
    .line 293
    .line 294
    const/16 v10, 0x1fc

    .line 295
    .line 296
    const-string v1, "AMSCore::HTTPTransactionMetrics"

    .line 297
    .line 298
    const-string v2, "HTTPTransactionMetrics"

    .line 299
    .line 300
    const/4 v8, 0x0

    .line 301
    invoke-static/range {v0 .. v11}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)V

    .line 302
    .line 303
    .line 304
    const/16 v8, 0x7e

    .line 305
    .line 306
    const-string v1, "AMSCore::MediaTokenRefreshProperties"

    .line 307
    .line 308
    const/4 v2, 0x0

    .line 309
    const/4 v7, 0x0

    .line 310
    invoke-static/range {v0 .. v9}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeGuaranteedTaskInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;ZILjava/lang/Object;)Lorg/bytedeco/javacpp/tools/Info;

    .line 311
    .line 312
    .line 313
    const/16 v12, 0x7fc

    .line 314
    .line 315
    const-string v1, "AMSCore::URL"

    .line 316
    .line 317
    const-string v2, "AMSURL"

    .line 318
    .line 319
    const/4 v7, 0x0

    .line 320
    const/4 v8, 0x0

    .line 321
    const/4 v10, 0x0

    .line 322
    invoke-static/range {v0 .. v13}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeTaskAndExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)Lorg/bytedeco/javacpp/tools/Info;

    .line 323
    .line 324
    .line 325
    const-string v1, "AMSCore::EncodeHTTPRequestTask::OptionsBuilder"

    .line 326
    .line 327
    const-string v2, "EncodeHTTPRequestTaskOptionsBuilder"

    .line 328
    .line 329
    invoke-static/range {v0 .. v13}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeTaskAndExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)Lorg/bytedeco/javacpp/tools/Info;

    .line 330
    .line 331
    .line 332
    const/16 v12, 0x770

    .line 333
    .line 334
    const-string v1, "std::vector<std::unique_ptr<AMSCore::HTTPCookie> >"

    .line 335
    .line 336
    const-string v2, "com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector"

    .line 337
    .line 338
    const-string v3, "HTTPCookieVector"

    .line 339
    .line 340
    const-string v4, "com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector"

    .line 341
    .line 342
    const/4 v8, 0x1

    .line 343
    invoke-static/range {v0 .. v13}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeTaskAndExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)Lorg/bytedeco/javacpp/tools/Info;

    .line 344
    .line 345
    .line 346
    return-void
.end method

.method public applyTypeMappings(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V
    .locals 4

    .line 1
    const-string p0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "std::string"

    .line 7
    .line 8
    filled-new-array {p0}, [Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    const-string v0, "@StdString"

    .line 17
    .line 18
    const-string v1, "@androidx.annotation.Nullable"

    .line 19
    .line 20
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    const-string v0, "BytePointer"

    .line 29
    .line 30
    const-string v1, "String"

    .line 31
    .line 32
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {p0, v2}, Lorg/bytedeco/javacpp/tools/Info;->valueTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    filled-new-array {v0}, [Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 45
    .line 46
    .line 47
    const-string p0, "std::map<std::string,std::string>"

    .line 48
    .line 49
    filled-new-array {p0}, [Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    const-string v0, "StringStringMap"

    .line 58
    .line 59
    filled-new-array {v0}, [Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->define()Lorg/bytedeco/javacpp/tools/Info;

    .line 68
    .line 69
    .line 70
    const-string p0, "basic/containers"

    .line 71
    .line 72
    filled-new-array {p0}, [Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    const-string v0, "AMSCore::Expected"

    .line 81
    .line 82
    const-string v2, "AMSCore::Task"

    .line 83
    .line 84
    const-string v3, "Expected"

    .line 85
    .line 86
    filled-new-array {v3, v0, v2}, [Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->cppTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 91
    .line 92
    .line 93
    const-string p0, "AMSCore::AccountIdentity"

    .line 94
    .line 95
    const-string v0, "AccountIdentity"

    .line 96
    .line 97
    filled-new-array {p0, v0}, [Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    const-string v0, "com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl"

    .line 110
    .line 111
    filled-new-array {v0}, [Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 116
    .line 117
    .line 118
    const-string p0, "AMSCore::IMediaAccount"

    .line 119
    .line 120
    const-string v0, "IMediaAccount"

    .line 121
    .line 122
    filled-new-array {p0, v0}, [Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    const-string v0, "com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor"

    .line 135
    .line 136
    filled-new-array {v0}, [Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    invoke-virtual {p0, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 141
    .line 142
    .line 143
    const-string p0, "tokenString()"

    .line 144
    .line 145
    filled-new-array {p0}, [Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 150
    .line 151
    .line 152
    move-result-object p0

    .line 153
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 154
    .line 155
    .line 156
    const-string p0, "BytePointer tokenString"

    .line 157
    .line 158
    filled-new-array {p0}, [Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 163
    .line 164
    .line 165
    move-result-object p0

    .line 166
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 167
    .line 168
    .line 169
    const-string p0, "AMSCore::TimePoint"

    .line 170
    .line 171
    const-string v2, "TimePoint"

    .line 172
    .line 173
    filled-new-array {p0, v2}, [Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object p0

    .line 177
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 178
    .line 179
    .line 180
    move-result-object p0

    .line 181
    const-string v2, "Chrono.TimePoint"

    .line 182
    .line 183
    filled-new-array {v2}, [Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v2

    .line 187
    invoke-virtual {p0, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 188
    .line 189
    .line 190
    const-string p0, "std::optional<AMSCore::TimePoint>"

    .line 191
    .line 192
    const-string v2, "std::optional<TimePoint>"

    .line 193
    .line 194
    filled-new-array {p0, v2}, [Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object p0

    .line 198
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 199
    .line 200
    .line 201
    move-result-object p0

    .line 202
    const-string v2, "@ByVal"

    .line 203
    .line 204
    filled-new-array {v2}, [Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v2

    .line 208
    invoke-virtual {p0, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 209
    .line 210
    .line 211
    move-result-object p0

    .line 212
    const-string v2, "Chrono.TimePoint.Optional"

    .line 213
    .line 214
    filled-new-array {v2}, [Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v2

    .line 218
    invoke-virtual {p0, v2}, Lorg/bytedeco/javacpp/tools/Info;->valueTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 219
    .line 220
    .line 221
    const-string p0, "FloatSec"

    .line 222
    .line 223
    filled-new-array {p0}, [Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object p0

    .line 227
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 228
    .line 229
    .line 230
    move-result-object p0

    .line 231
    const-string v2, "Chrono.FloatSec"

    .line 232
    .line 233
    filled-new-array {v2}, [Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v2

    .line 237
    invoke-virtual {p0, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 238
    .line 239
    .line 240
    const-string p0, "std::chrono::minutes"

    .line 241
    .line 242
    filled-new-array {p0}, [Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object p0

    .line 246
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 247
    .line 248
    .line 249
    move-result-object p0

    .line 250
    const-string v2, "Chrono.Minutes"

    .line 251
    .line 252
    filled-new-array {v2}, [Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v2

    .line 256
    invoke-virtual {p0, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 257
    .line 258
    .line 259
    const-string p0, "std::chrono::milliseconds"

    .line 260
    .line 261
    filled-new-array {p0}, [Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object p0

    .line 265
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 266
    .line 267
    .line 268
    move-result-object p0

    .line 269
    const-string v2, "Chrono.Milliseconds"

    .line 270
    .line 271
    filled-new-array {v2}, [Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object v2

    .line 275
    invoke-virtual {p0, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 276
    .line 277
    .line 278
    const-string p0, "std::chrono::seconds"

    .line 279
    .line 280
    filled-new-array {p0}, [Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object p0

    .line 284
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 285
    .line 286
    .line 287
    move-result-object p0

    .line 288
    const-string v2, "Chrono.Seconds"

    .line 289
    .line 290
    filled-new-array {v2}, [Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object v2

    .line 294
    invoke-virtual {p0, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 295
    .line 296
    .line 297
    const-string p0, "AMSCORE_PRIVATE_EXPORT"

    .line 298
    .line 299
    filled-new-array {p0}, [Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object p0

    .line 303
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 304
    .line 305
    .line 306
    move-result-object p0

    .line 307
    const/4 v2, 0x0

    .line 308
    new-array v2, v2, [Ljava/lang/String;

    .line 309
    .line 310
    invoke-virtual {p0, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 311
    .line 312
    .line 313
    move-result-object p0

    .line 314
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 315
    .line 316
    .line 317
    const-string p0, "std::shared_ptr<AMSCore::INativeAnisetteProvider>"

    .line 318
    .line 319
    const-string v2, "std::shared_ptr<INativeAnisetteProvider>"

    .line 320
    .line 321
    filled-new-array {p0, v2}, [Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object p0

    .line 325
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 326
    .line 327
    .line 328
    move-result-object p0

    .line 329
    const-string v2, "@SharedPtr"

    .line 330
    .line 331
    filled-new-array {v2}, [Ljava/lang/String;

    .line 332
    .line 333
    .line 334
    move-result-object v3

    .line 335
    invoke-virtual {p0, v3}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 336
    .line 337
    .line 338
    move-result-object p0

    .line 339
    const-string v3, "com.apple.mediaservices.amskit.fairplay.NativeAnisetteProviderAdaptor"

    .line 340
    .line 341
    filled-new-array {v3}, [Ljava/lang/String;

    .line 342
    .line 343
    .line 344
    move-result-object v3

    .line 345
    invoke-virtual {p0, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 346
    .line 347
    .line 348
    const-string p0, "AMSCore::WebClientContext::getIdMSBag"

    .line 349
    .line 350
    filled-new-array {p0}, [Ljava/lang/String;

    .line 351
    .line 352
    .line 353
    move-result-object p0

    .line 354
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 355
    .line 356
    .line 357
    move-result-object p0

    .line 358
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 359
    .line 360
    .line 361
    const-string p0, "AMSCore::WebClientContext::setIdMSBag"

    .line 362
    .line 363
    filled-new-array {p0}, [Ljava/lang/String;

    .line 364
    .line 365
    .line 366
    move-result-object p0

    .line 367
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 368
    .line 369
    .line 370
    move-result-object p0

    .line 371
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 372
    .line 373
    .line 374
    const-string p0, "AMSCore::BagKeys::auto"

    .line 375
    .line 376
    filled-new-array {p0}, [Ljava/lang/String;

    .line 377
    .line 378
    .line 379
    move-result-object p0

    .line 380
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 381
    .line 382
    .line 383
    move-result-object p0

    .line 384
    filled-new-array {v1}, [Ljava/lang/String;

    .line 385
    .line 386
    .line 387
    move-result-object v1

    .line 388
    invoke-virtual {p0, v1}, Lorg/bytedeco/javacpp/tools/Info;->cppTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 389
    .line 390
    .line 391
    const-string p0, "std::ostream &AMSCore::operator<<(std::ostream &, const Bag &)"

    .line 392
    .line 393
    filled-new-array {p0}, [Ljava/lang/String;

    .line 394
    .line 395
    .line 396
    move-result-object p0

    .line 397
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 398
    .line 399
    .line 400
    move-result-object p0

    .line 401
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 402
    .line 403
    .line 404
    const-string p0, "AMSCore::IBundleInfo::BagProfile"

    .line 405
    .line 406
    filled-new-array {p0}, [Ljava/lang/String;

    .line 407
    .line 408
    .line 409
    move-result-object p0

    .line 410
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 411
    .line 412
    .line 413
    move-result-object p0

    .line 414
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 415
    .line 416
    .line 417
    const-string p0, "AMSCore::IBundleInfo"

    .line 418
    .line 419
    const-string v1, "IBundleInfo"

    .line 420
    .line 421
    filled-new-array {p0, v1}, [Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    move-result-object p0

    .line 425
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 426
    .line 427
    .line 428
    move-result-object p0

    .line 429
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 430
    .line 431
    .line 432
    move-result-object p0

    .line 433
    const-string v1, "com.apple.mediaservices.amskit.bindings.BundleInfoWrapper"

    .line 434
    .line 435
    filled-new-array {v1}, [Ljava/lang/String;

    .line 436
    .line 437
    .line 438
    move-result-object v3

    .line 439
    invoke-virtual {p0, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 440
    .line 441
    .line 442
    const-string p0, "std::shared_ptr<AMSCore::IBundleInfo>"

    .line 443
    .line 444
    filled-new-array {p0}, [Ljava/lang/String;

    .line 445
    .line 446
    .line 447
    move-result-object p0

    .line 448
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 449
    .line 450
    .line 451
    move-result-object p0

    .line 452
    filled-new-array {v1}, [Ljava/lang/String;

    .line 453
    .line 454
    .line 455
    move-result-object v3

    .line 456
    invoke-virtual {p0, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 457
    .line 458
    .line 459
    move-result-object p0

    .line 460
    const-string v3, "@Cast(\"AMSCore::IBundleInfo*\")"

    .line 461
    .line 462
    filled-new-array {v2, v3}, [Ljava/lang/String;

    .line 463
    .line 464
    .line 465
    move-result-object v3

    .line 466
    invoke-virtual {p0, v3}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 467
    .line 468
    .line 469
    const-string p0, "std::shared_ptr<const AMSCore::IBundleInfo>"

    .line 470
    .line 471
    filled-new-array {p0}, [Ljava/lang/String;

    .line 472
    .line 473
    .line 474
    move-result-object p0

    .line 475
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 476
    .line 477
    .line 478
    move-result-object p0

    .line 479
    filled-new-array {v1}, [Ljava/lang/String;

    .line 480
    .line 481
    .line 482
    move-result-object v1

    .line 483
    invoke-virtual {p0, v1}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 484
    .line 485
    .line 486
    move-result-object p0

    .line 487
    const-string v1, "@Cast(\"const AMSCore::IBundleInfo*\")"

    .line 488
    .line 489
    filled-new-array {v2, v1}, [Ljava/lang/String;

    .line 490
    .line 491
    .line 492
    move-result-object v1

    .line 493
    invoke-virtual {p0, v1}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 494
    .line 495
    .line 496
    const-string p0, "AMSCore::Clock"

    .line 497
    .line 498
    const-string v1, "Clock"

    .line 499
    .line 500
    filled-new-array {p0, v1}, [Ljava/lang/String;

    .line 501
    .line 502
    .line 503
    move-result-object p0

    .line 504
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 505
    .line 506
    .line 507
    const-string p0, "AMSCore::Any"

    .line 508
    .line 509
    const-string v1, "Any"

    .line 510
    .line 511
    filled-new-array {p0, v1}, [Ljava/lang/String;

    .line 512
    .line 513
    .line 514
    move-result-object p0

    .line 515
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 516
    .line 517
    .line 518
    move-result-object p0

    .line 519
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 520
    .line 521
    .line 522
    move-result-object p0

    .line 523
    const-string v1, "com.apple.mediaservices.amskit.datastorage.AMSAnyImpl"

    .line 524
    .line 525
    filled-new-array {v1}, [Ljava/lang/String;

    .line 526
    .line 527
    .line 528
    move-result-object v1

    .line 529
    invoke-virtual {p0, v1}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 530
    .line 531
    .line 532
    const-string p0, "AMSCore::AnyMap"

    .line 533
    .line 534
    const-string v1, "AnyMap"

    .line 535
    .line 536
    filled-new-array {p0, v1}, [Ljava/lang/String;

    .line 537
    .line 538
    .line 539
    move-result-object p0

    .line 540
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 541
    .line 542
    .line 543
    move-result-object p0

    .line 544
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 545
    .line 546
    .line 547
    move-result-object p0

    .line 548
    const-string v1, "com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl"

    .line 549
    .line 550
    filled-new-array {v1}, [Ljava/lang/String;

    .line 551
    .line 552
    .line 553
    move-result-object v1

    .line 554
    invoke-virtual {p0, v1}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 555
    .line 556
    .line 557
    const-string p0, "std::shared_ptr<AMSCore::AnyMap>"

    .line 558
    .line 559
    filled-new-array {p0}, [Ljava/lang/String;

    .line 560
    .line 561
    .line 562
    move-result-object p0

    .line 563
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 564
    .line 565
    .line 566
    move-result-object p0

    .line 567
    filled-new-array {v2}, [Ljava/lang/String;

    .line 568
    .line 569
    .line 570
    move-result-object v1

    .line 571
    invoke-virtual {p0, v1}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 572
    .line 573
    .line 574
    move-result-object p0

    .line 575
    const-string v1, "com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl.SPtr"

    .line 576
    .line 577
    filled-new-array {v1}, [Ljava/lang/String;

    .line 578
    .line 579
    .line 580
    move-result-object v3

    .line 581
    invoke-virtual {p0, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 582
    .line 583
    .line 584
    const-string p0, "std::shared_ptr<const AMSCore::AnyMap>"

    .line 585
    .line 586
    const-string v3, "AMSCore::AnyMapSCPtr"

    .line 587
    .line 588
    filled-new-array {p0, v3}, [Ljava/lang/String;

    .line 589
    .line 590
    .line 591
    move-result-object p0

    .line 592
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 593
    .line 594
    .line 595
    move-result-object p0

    .line 596
    const-string v3, "@Cast(\"const AMSCore::AnyMap*\")"

    .line 597
    .line 598
    filled-new-array {v2, v3}, [Ljava/lang/String;

    .line 599
    .line 600
    .line 601
    move-result-object v2

    .line 602
    invoke-virtual {p0, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 603
    .line 604
    .line 605
    move-result-object p0

    .line 606
    filled-new-array {v1}, [Ljava/lang/String;

    .line 607
    .line 608
    .line 609
    move-result-object v1

    .line 610
    invoke-virtual {p0, v1}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 611
    .line 612
    .line 613
    const-string p0, "AMSCore::AnyVector"

    .line 614
    .line 615
    const-string v1, "AnyVector"

    .line 616
    .line 617
    filled-new-array {p0, v1}, [Ljava/lang/String;

    .line 618
    .line 619
    .line 620
    move-result-object p0

    .line 621
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 622
    .line 623
    .line 624
    move-result-object p0

    .line 625
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 626
    .line 627
    .line 628
    move-result-object p0

    .line 629
    const-string v1, "com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl"

    .line 630
    .line 631
    filled-new-array {v1}, [Ljava/lang/String;

    .line 632
    .line 633
    .line 634
    move-result-object v1

    .line 635
    invoke-virtual {p0, v1}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 636
    .line 637
    .line 638
    const-string p0, "AMSCore::DataBuffer"

    .line 639
    .line 640
    const-string v1, "DataBuffer"

    .line 641
    .line 642
    filled-new-array {p0, v1}, [Ljava/lang/String;

    .line 643
    .line 644
    .line 645
    move-result-object p0

    .line 646
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 647
    .line 648
    .line 649
    move-result-object p0

    .line 650
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 651
    .line 652
    .line 653
    move-result-object p0

    .line 654
    const-string v1, "com.apple.mediaservices.amskit.bindings.DataBuffer"

    .line 655
    .line 656
    filled-new-array {v1}, [Ljava/lang/String;

    .line 657
    .line 658
    .line 659
    move-result-object v1

    .line 660
    invoke-virtual {p0, v1}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 661
    .line 662
    .line 663
    const-string p0, "AMSCore::HTTPRequest"

    .line 664
    .line 665
    const-string v1, "HTTPRequest"

    .line 666
    .line 667
    filled-new-array {p0, v1}, [Ljava/lang/String;

    .line 668
    .line 669
    .line 670
    move-result-object p0

    .line 671
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 672
    .line 673
    .line 674
    move-result-object p0

    .line 675
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 676
    .line 677
    .line 678
    move-result-object p0

    .line 679
    const-string v1, "com.apple.mediaservices.amskit.bindings.HTTPRequest"

    .line 680
    .line 681
    filled-new-array {v1}, [Ljava/lang/String;

    .line 682
    .line 683
    .line 684
    move-result-object v1

    .line 685
    invoke-virtual {p0, v1}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 686
    .line 687
    .line 688
    const-string p0, "AMSCore::HTTPResponse"

    .line 689
    .line 690
    const-string v1, "HTTPResponse"

    .line 691
    .line 692
    filled-new-array {p0, v1}, [Ljava/lang/String;

    .line 693
    .line 694
    .line 695
    move-result-object p0

    .line 696
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 697
    .line 698
    .line 699
    move-result-object p0

    .line 700
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 701
    .line 702
    .line 703
    move-result-object p0

    .line 704
    const-string v1, "com.apple.mediaservices.amskit.bindings.HTTPResponse"

    .line 705
    .line 706
    filled-new-array {v1}, [Ljava/lang/String;

    .line 707
    .line 708
    .line 709
    move-result-object v1

    .line 710
    invoke-virtual {p0, v1}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 711
    .line 712
    .line 713
    const-string p0, "AMSCore::UUID"

    .line 714
    .line 715
    const-string v1, "UUID"

    .line 716
    .line 717
    filled-new-array {p0, v1}, [Ljava/lang/String;

    .line 718
    .line 719
    .line 720
    move-result-object p0

    .line 721
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 722
    .line 723
    .line 724
    move-result-object p0

    .line 725
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 726
    .line 727
    .line 728
    move-result-object p0

    .line 729
    const-string v1, "com.apple.mediaservices.amskit.bindings.UUID"

    .line 730
    .line 731
    filled-new-array {v1}, [Ljava/lang/String;

    .line 732
    .line 733
    .line 734
    move-result-object v1

    .line 735
    invoke-virtual {p0, v1}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 736
    .line 737
    .line 738
    const-string p0, "std::shared_ptr<AMSCore::BagDataSource>"

    .line 739
    .line 740
    const-string v1, "std::shared_ptr<BagDataSource>"

    .line 741
    .line 742
    filled-new-array {p0, v1}, [Ljava/lang/String;

    .line 743
    .line 744
    .line 745
    move-result-object p0

    .line 746
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 747
    .line 748
    .line 749
    move-result-object p0

    .line 750
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 751
    .line 752
    .line 753
    const-string p0, "std::unique_ptr<AMSCore::IMediaAccount>"

    .line 754
    .line 755
    filled-new-array {p0}, [Ljava/lang/String;

    .line 756
    .line 757
    .line 758
    move-result-object p0

    .line 759
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 760
    .line 761
    .line 762
    move-result-object p0

    .line 763
    const-string v1, "@UniquePtr"

    .line 764
    .line 765
    filled-new-array {v1}, [Ljava/lang/String;

    .line 766
    .line 767
    .line 768
    move-result-object v1

    .line 769
    invoke-virtual {p0, v1}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 770
    .line 771
    .line 772
    move-result-object p0

    .line 773
    filled-new-array {v0}, [Ljava/lang/String;

    .line 774
    .line 775
    .line 776
    move-result-object v0

    .line 777
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 778
    .line 779
    .line 780
    const-string p0, "const std::vector<std::unique_ptr<AMSCore::IMediaAccount> >"

    .line 781
    .line 782
    const-string v0, "std::vector<std::unique_ptr<AMSCore::IMediaAccount> >"

    .line 783
    .line 784
    filled-new-array {p0, v0}, [Ljava/lang/String;

    .line 785
    .line 786
    .line 787
    move-result-object p0

    .line 788
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 789
    .line 790
    .line 791
    move-result-object p0

    .line 792
    const-string v0, "IMediaAccountVector"

    .line 793
    .line 794
    filled-new-array {v0}, [Ljava/lang/String;

    .line 795
    .line 796
    .line 797
    move-result-object v0

    .line 798
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 799
    .line 800
    .line 801
    move-result-object p0

    .line 802
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->define()Lorg/bytedeco/javacpp/tools/Info;

    .line 803
    .line 804
    .line 805
    move-result-object p0

    .line 806
    const-string v0, "// This API takes the unique ptr member and returns it in a shared ptr\n// This is needed for some other account apis\n// This also prevents the ptr from being deleted when the vector is deleted\n@Adapter(\"AMSCore::UniqueToSharedPtrAdapter<AMSCore::IMediaAccount>\")\n@Name(\"at\")\npublic native com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor\ntoShared( @Cast(\"size_t\") long i);"

    .line 807
    .line 808
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 809
    .line 810
    .line 811
    const-string p0, "std::vector<std::string>"

    .line 812
    .line 813
    filled-new-array {p0}, [Ljava/lang/String;

    .line 814
    .line 815
    .line 816
    move-result-object p0

    .line 817
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 818
    .line 819
    .line 820
    move-result-object p0

    .line 821
    const-string v0, "StringVector"

    .line 822
    .line 823
    filled-new-array {v0}, [Ljava/lang/String;

    .line 824
    .line 825
    .line 826
    move-result-object v0

    .line 827
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 828
    .line 829
    .line 830
    move-result-object p0

    .line 831
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->define()Lorg/bytedeco/javacpp/tools/Info;

    .line 832
    .line 833
    .line 834
    const-string p0, "std::vector<std::uint64_t>"

    .line 835
    .line 836
    filled-new-array {p0}, [Ljava/lang/String;

    .line 837
    .line 838
    .line 839
    move-result-object p0

    .line 840
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 841
    .line 842
    .line 843
    move-result-object p0

    .line 844
    const-string v0, "LongVector"

    .line 845
    .line 846
    filled-new-array {v0}, [Ljava/lang/String;

    .line 847
    .line 848
    .line 849
    move-result-object v0

    .line 850
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 851
    .line 852
    .line 853
    move-result-object p0

    .line 854
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->define()Lorg/bytedeco/javacpp/tools/Info;

    .line 855
    .line 856
    .line 857
    const-string p0, "std::set<char>"

    .line 858
    .line 859
    filled-new-array {p0}, [Ljava/lang/String;

    .line 860
    .line 861
    .line 862
    move-result-object p0

    .line 863
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 864
    .line 865
    .line 866
    move-result-object p0

    .line 867
    const-string v0, "CharSet"

    .line 868
    .line 869
    filled-new-array {v0}, [Ljava/lang/String;

    .line 870
    .line 871
    .line 872
    move-result-object v0

    .line 873
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 874
    .line 875
    .line 876
    move-result-object p0

    .line 877
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->define()Lorg/bytedeco/javacpp/tools/Info;

    .line 878
    .line 879
    .line 880
    const-string p0, "AMSCore::HTTPHeaders::auto"

    .line 881
    .line 882
    filled-new-array {p0}, [Ljava/lang/String;

    .line 883
    .line 884
    .line 885
    move-result-object p0

    .line 886
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 887
    .line 888
    .line 889
    move-result-object p0

    .line 890
    const-string v0, "const char *"

    .line 891
    .line 892
    filled-new-array {v0}, [Ljava/lang/String;

    .line 893
    .line 894
    .line 895
    move-result-object v1

    .line 896
    invoke-virtual {p0, v1}, Lorg/bytedeco/javacpp/tools/Info;->cppTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 897
    .line 898
    .line 899
    const-string p0, "AMSCore::AllowedAuthTypeHeaderValues::auto"

    .line 900
    .line 901
    filled-new-array {p0}, [Ljava/lang/String;

    .line 902
    .line 903
    .line 904
    move-result-object p0

    .line 905
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 906
    .line 907
    .line 908
    move-result-object p0

    .line 909
    filled-new-array {v0}, [Ljava/lang/String;

    .line 910
    .line 911
    .line 912
    move-result-object v1

    .line 913
    invoke-virtual {p0, v1}, Lorg/bytedeco/javacpp/tools/Info;->cppTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 914
    .line 915
    .line 916
    const-string p0, "AMSCore::ContentEncodings::auto"

    .line 917
    .line 918
    filled-new-array {p0}, [Ljava/lang/String;

    .line 919
    .line 920
    .line 921
    move-result-object p0

    .line 922
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 923
    .line 924
    .line 925
    move-result-object p0

    .line 926
    filled-new-array {v0}, [Ljava/lang/String;

    .line 927
    .line 928
    .line 929
    move-result-object v1

    .line 930
    invoke-virtual {p0, v1}, Lorg/bytedeco/javacpp/tools/Info;->cppTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 931
    .line 932
    .line 933
    const-string p0, "AMSCore::ContentTypes::auto"

    .line 934
    .line 935
    filled-new-array {p0}, [Ljava/lang/String;

    .line 936
    .line 937
    .line 938
    move-result-object p0

    .line 939
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 940
    .line 941
    .line 942
    move-result-object p0

    .line 943
    filled-new-array {v0}, [Ljava/lang/String;

    .line 944
    .line 945
    .line 946
    move-result-object v0

    .line 947
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->cppTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 948
    .line 949
    .line 950
    const-string p0, "std::string_view"

    .line 951
    .line 952
    filled-new-array {p0}, [Ljava/lang/String;

    .line 953
    .line 954
    .line 955
    move-result-object p0

    .line 956
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 957
    .line 958
    .line 959
    move-result-object p0

    .line 960
    const-string v0, "StringView"

    .line 961
    .line 962
    filled-new-array {v0}, [Ljava/lang/String;

    .line 963
    .line 964
    .line 965
    move-result-object v0

    .line 966
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 967
    .line 968
    .line 969
    const-string p0, "AMSCore::IHTTPMethod AMSCore::HTTPHeaders::toHTTPMethod(std::string_view method)"

    .line 970
    .line 971
    filled-new-array {p0}, [Ljava/lang/String;

    .line 972
    .line 973
    .line 974
    move-result-object p0

    .line 975
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 976
    .line 977
    .line 978
    move-result-object p0

    .line 979
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 980
    .line 981
    .line 982
    const-string p0, "AMSCore::toHTTPMethodFailing"

    .line 983
    .line 984
    filled-new-array {p0}, [Ljava/lang/String;

    .line 985
    .line 986
    .line 987
    move-result-object p0

    .line 988
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 989
    .line 990
    .line 991
    move-result-object p0

    .line 992
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 993
    .line 994
    .line 995
    const-string p0, "AMSCore::IHTTPMethod AMSCore::HTTPHeaders::toHTTPMethod"

    .line 996
    .line 997
    filled-new-array {p0}, [Ljava/lang/String;

    .line 998
    .line 999
    .line 1000
    move-result-object p0

    .line 1001
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1002
    .line 1003
    .line 1004
    move-result-object p0

    .line 1005
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 1006
    .line 1007
    .line 1008
    const-string p0, "IHTTPMethod AMSCore::HTTPHeaders::toHTTPMethod(std::string_view method)"

    .line 1009
    .line 1010
    filled-new-array {p0}, [Ljava/lang/String;

    .line 1011
    .line 1012
    .line 1013
    move-result-object p0

    .line 1014
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1015
    .line 1016
    .line 1017
    move-result-object p0

    .line 1018
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 1019
    .line 1020
    .line 1021
    const-string p0, "IHTTPMethod AMSCore::HTTPHeaders::toHTTPMethod"

    .line 1022
    .line 1023
    filled-new-array {p0}, [Ljava/lang/String;

    .line 1024
    .line 1025
    .line 1026
    move-result-object p0

    .line 1027
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1028
    .line 1029
    .line 1030
    move-result-object p0

    .line 1031
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 1032
    .line 1033
    .line 1034
    const-string p0, "int AMSCore::HTTPHeaders::toHTTPMethod(std::string_view method)"

    .line 1035
    .line 1036
    filled-new-array {p0}, [Ljava/lang/String;

    .line 1037
    .line 1038
    .line 1039
    move-result-object p0

    .line 1040
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1041
    .line 1042
    .line 1043
    move-result-object p0

    .line 1044
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 1045
    .line 1046
    .line 1047
    const-string p0, "int toHTTPMethod(std::string_view method)"

    .line 1048
    .line 1049
    filled-new-array {p0}, [Ljava/lang/String;

    .line 1050
    .line 1051
    .line 1052
    move-result-object p0

    .line 1053
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1054
    .line 1055
    .line 1056
    move-result-object p0

    .line 1057
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 1058
    .line 1059
    .line 1060
    const-string p0, "int toHTTPMethod"

    .line 1061
    .line 1062
    filled-new-array {p0}, [Ljava/lang/String;

    .line 1063
    .line 1064
    .line 1065
    move-result-object p0

    .line 1066
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1067
    .line 1068
    .line 1069
    move-result-object p0

    .line 1070
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 1071
    .line 1072
    .line 1073
    const-string p0, "AMSCore::AccountSaveOption"

    .line 1074
    .line 1075
    filled-new-array {p0}, [Ljava/lang/String;

    .line 1076
    .line 1077
    .line 1078
    move-result-object p0

    .line 1079
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1080
    .line 1081
    .line 1082
    move-result-object p0

    .line 1083
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->enumerate()Lorg/bytedeco/javacpp/tools/Info;

    .line 1084
    .line 1085
    .line 1086
    const-string p0, "AMSCore::IAccountProvider"

    .line 1087
    .line 1088
    filled-new-array {p0}, [Ljava/lang/String;

    .line 1089
    .line 1090
    .line 1091
    move-result-object p0

    .line 1092
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1093
    .line 1094
    .line 1095
    move-result-object p0

    .line 1096
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 1097
    .line 1098
    .line 1099
    move-result-object p0

    .line 1100
    const-string v0, "com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl"

    .line 1101
    .line 1102
    filled-new-array {v0}, [Ljava/lang/String;

    .line 1103
    .line 1104
    .line 1105
    move-result-object v0

    .line 1106
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1107
    .line 1108
    .line 1109
    const-string p0, "AMSCore::IFairPlayCoreProvider"

    .line 1110
    .line 1111
    filled-new-array {p0}, [Ljava/lang/String;

    .line 1112
    .line 1113
    .line 1114
    move-result-object p0

    .line 1115
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1116
    .line 1117
    .line 1118
    move-result-object p0

    .line 1119
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 1120
    .line 1121
    .line 1122
    move-result-object p0

    .line 1123
    const-string v0, "com.apple.mediaservices.amskit.bindings.FairPlayCoreProviderImpl"

    .line 1124
    .line 1125
    filled-new-array {v0}, [Ljava/lang/String;

    .line 1126
    .line 1127
    .line 1128
    move-result-object v0

    .line 1129
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1130
    .line 1131
    .line 1132
    const-string p0, "AMSCore::IHTTPProvider"

    .line 1133
    .line 1134
    filled-new-array {p0}, [Ljava/lang/String;

    .line 1135
    .line 1136
    .line 1137
    move-result-object p0

    .line 1138
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1139
    .line 1140
    .line 1141
    move-result-object p0

    .line 1142
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 1143
    .line 1144
    .line 1145
    move-result-object p0

    .line 1146
    const-string v0, "com.apple.mediaservices.amskit.bindings.IAndroidHTTPProvider"

    .line 1147
    .line 1148
    filled-new-array {v0}, [Ljava/lang/String;

    .line 1149
    .line 1150
    .line 1151
    move-result-object v0

    .line 1152
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1153
    .line 1154
    .line 1155
    const-string p0, "AMSCore::JsonData::EncodeOptions"

    .line 1156
    .line 1157
    filled-new-array {p0}, [Ljava/lang/String;

    .line 1158
    .line 1159
    .line 1160
    move-result-object p0

    .line 1161
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1162
    .line 1163
    .line 1164
    move-result-object p0

    .line 1165
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->enumerate()Lorg/bytedeco/javacpp/tools/Info;

    .line 1166
    .line 1167
    .line 1168
    move-result-object p0

    .line 1169
    const-string v0, "@Cast(\"AMSCore::JsonData::EncodeOptions\")"

    .line 1170
    .line 1171
    filled-new-array {v0}, [Ljava/lang/String;

    .line 1172
    .line 1173
    .line 1174
    move-result-object v0

    .line 1175
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1176
    .line 1177
    .line 1178
    move-result-object p0

    .line 1179
    const-string v0, "byte"

    .line 1180
    .line 1181
    filled-new-array {v0}, [Ljava/lang/String;

    .line 1182
    .line 1183
    .line 1184
    move-result-object v0

    .line 1185
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1186
    .line 1187
    .line 1188
    const-string p0, "AMSCore::IdMSBackfillAuthenticationTask::Internal::perform"

    .line 1189
    .line 1190
    filled-new-array {p0}, [Ljava/lang/String;

    .line 1191
    .line 1192
    .line 1193
    move-result-object p0

    .line 1194
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1195
    .line 1196
    .line 1197
    move-result-object p0

    .line 1198
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 1199
    .line 1200
    .line 1201
    const-string p0, "AMSCore::SignOutTask::Internal::perform"

    .line 1202
    .line 1203
    filled-new-array {p0}, [Ljava/lang/String;

    .line 1204
    .line 1205
    .line 1206
    move-result-object p0

    .line 1207
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1208
    .line 1209
    .line 1210
    move-result-object p0

    .line 1211
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 1212
    .line 1213
    .line 1214
    return-void
.end method

.method public final generateAuthentication(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V
    .locals 12

    .line 1
    const-string v1, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v1, "std::optional<AMSCore::AuthContext>"

    .line 7
    .line 8
    const-string v2, "std::optional<AuthContext>"

    .line 9
    .line 10
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const-string v2, "AuthContextOptional"

    .line 19
    .line 20
    filled-new-array {v2}, [Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->define()Lorg/bytedeco/javacpp/tools/Info;

    .line 29
    .line 30
    .line 31
    const-string v1, "AMSCore::AuthContext"

    .line 32
    .line 33
    filled-new-array {v1}, [Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skipDefaults()Lorg/bytedeco/javacpp/tools/Info;

    .line 42
    .line 43
    .line 44
    const-string v1, "AMSCore::AuthContext::getOrigin"

    .line 45
    .line 46
    filled-new-array {v1}, [Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 55
    .line 56
    .line 57
    const-string v1, "AMSCore::AuthContext::AuthContext(AMSCore::AuthContext::Origin)"

    .line 58
    .line 59
    filled-new-array {v1}, [Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 68
    .line 69
    .line 70
    const-string v1, "AMSCore::AuthContext::CIP"

    .line 71
    .line 72
    filled-new-array {v1}, [Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    const-string v2, "AuthContext.CIP"

    .line 81
    .line 82
    filled-new-array {v2}, [Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 87
    .line 88
    .line 89
    const-string v1, "AMSCore::AuthContext::PurchaseOrFreeTrial"

    .line 90
    .line 91
    filled-new-array {v1}, [Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    const-string v2, "AuthContext.PurchaseOrFreeTrial"

    .line 100
    .line 101
    filled-new-array {v2}, [Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 106
    .line 107
    .line 108
    const-string v1, "AMSCore::AuthContext::Organic"

    .line 109
    .line 110
    filled-new-array {v1}, [Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    const-string v2, "AuthContext.Organic"

    .line 119
    .line 120
    filled-new-array {v2}, [Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 125
    .line 126
    .line 127
    const/16 v10, 0x1f0

    .line 128
    .line 129
    const/4 v11, 0x0

    .line 130
    const-string v1, "AMSCore::AuthContext::CIP"

    .line 131
    .line 132
    const-string v2, "AuthContext.CIP"

    .line 133
    .line 134
    const-string v3, "AuthContextCIP"

    .line 135
    .line 136
    const-string v4, "AuthContext.CIP"

    .line 137
    .line 138
    const/4 v5, 0x0

    .line 139
    const/4 v6, 0x0

    .line 140
    const/4 v7, 0x0

    .line 141
    const/4 v8, 0x0

    .line 142
    const/4 v9, 0x0

    .line 143
    move-object v0, p1

    .line 144
    invoke-static/range {v0 .. v11}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    const-string v1, "AMSCore::AuthContext::PurchaseOrFreeTrial"

    .line 148
    .line 149
    const-string v2, "AuthContext.PurchaseOrFreeTrial"

    .line 150
    .line 151
    const-string v3, "AuthContextPurchaseOrFreeTrial"

    .line 152
    .line 153
    const-string v4, "AuthContext.PurchaseOrFreeTrial"

    .line 154
    .line 155
    invoke-static/range {v0 .. v11}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    const-string v1, "AMSCore::AuthContext::Organic"

    .line 159
    .line 160
    const-string v2, "AuthContext.Organic"

    .line 161
    .line 162
    const-string v3, "AuthContextOrganic"

    .line 163
    .line 164
    const-string v4, "AuthContext.Organic"

    .line 165
    .line 166
    invoke-static/range {v0 .. v11}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)V

    .line 167
    .line 168
    .line 169
    const-string v1, "AMSCore::CommerceAuthenticateTask::Options"

    .line 170
    .line 171
    filled-new-array {v1}, [Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v1

    .line 175
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    const-string v2, "CommerceAuthenticateTaskOptions"

    .line 180
    .line 181
    filled-new-array {v2}, [Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v2

    .line 185
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 186
    .line 187
    .line 188
    const-string v1, "AMSCore::CommerceAuthenticateTask::OptionsBuilder"

    .line 189
    .line 190
    filled-new-array {v1}, [Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v1

    .line 194
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 195
    .line 196
    .line 197
    move-result-object v1

    .line 198
    const-string v2, "CommerceAuthenticateTaskOptionsBuilder"

    .line 199
    .line 200
    filled-new-array {v2}, [Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v2

    .line 204
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 205
    .line 206
    .line 207
    const-string v1, "AMSCore::CredentialsAuthenticateTask::Options"

    .line 208
    .line 209
    filled-new-array {v1}, [Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v1

    .line 213
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 214
    .line 215
    .line 216
    move-result-object v1

    .line 217
    const-string v2, "CredentialsAuthenticateTaskOptions"

    .line 218
    .line 219
    filled-new-array {v2}, [Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v2

    .line 223
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 224
    .line 225
    .line 226
    const-string v1, "AMSCore::CredentialsAuthenticateTask::perform"

    .line 227
    .line 228
    filled-new-array {v1}, [Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object v1

    .line 232
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 233
    .line 234
    .line 235
    move-result-object v1

    .line 236
    const-string v2, "@Namespace(\"AMSCore::CredentialsAuthenticateTask\")\n@ByVal\npublic static native AuthenticateResultTask perform(\n    @ByVal Session session,\n    @ByRef(true) CredentialsAuthenticateTaskOptions options);"

    .line 237
    .line 238
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 239
    .line 240
    .line 241
    const-string v1, "AMSCore::CredentialsAuthenticateTask::OptionsBuilder"

    .line 242
    .line 243
    filled-new-array {v1}, [Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object v1

    .line 247
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 248
    .line 249
    .line 250
    move-result-object v1

    .line 251
    const-string v2, "CredentialsAuthenticateTaskOptionsBuilder"

    .line 252
    .line 253
    filled-new-array {v2}, [Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object v2

    .line 257
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 258
    .line 259
    .line 260
    const-string v1, "AMSCore::CredentialsAuthenticateTask::OptionsBuilder::withSRPClient"

    .line 261
    .line 262
    filled-new-array {v1}, [Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object v1

    .line 266
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 267
    .line 268
    .line 269
    move-result-object v1

    .line 270
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 271
    .line 272
    .line 273
    const-string v1, "AMSCore::IInterruptHandler"

    .line 274
    .line 275
    filled-new-array {v1}, [Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v2

    .line 279
    invoke-virtual {p1, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 280
    .line 281
    .line 282
    move-result-object v2

    .line 283
    invoke-virtual {v2, v1}, Lorg/bytedeco/javacpp/tools/Info;->cppText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 284
    .line 285
    .line 286
    move-result-object v1

    .line 287
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 288
    .line 289
    .line 290
    move-result-object v1

    .line 291
    const-string v2, "com.apple.mediaservices.amskit.authentication.IInterruptHandlerAdaptor"

    .line 292
    .line 293
    filled-new-array {v2}, [Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v3

    .line 297
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 298
    .line 299
    .line 300
    const-string v1, "std::shared_ptr<AMSCore::IInterruptHandler>"

    .line 301
    .line 302
    const-string v3, "std::shared_ptr<IInterruptHandler>"

    .line 303
    .line 304
    filled-new-array {v1, v3}, [Ljava/lang/String;

    .line 305
    .line 306
    .line 307
    move-result-object v1

    .line 308
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 309
    .line 310
    .line 311
    move-result-object v1

    .line 312
    const-string v3, "@SharedPtr"

    .line 313
    .line 314
    filled-new-array {v3}, [Ljava/lang/String;

    .line 315
    .line 316
    .line 317
    move-result-object v3

    .line 318
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 319
    .line 320
    .line 321
    move-result-object v1

    .line 322
    filled-new-array {v2}, [Ljava/lang/String;

    .line 323
    .line 324
    .line 325
    move-result-object v2

    .line 326
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 327
    .line 328
    .line 329
    const-string v1, "IHTTPHeader"

    .line 330
    .line 331
    filled-new-array {v1}, [Ljava/lang/String;

    .line 332
    .line 333
    .line 334
    move-result-object v1

    .line 335
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 336
    .line 337
    .line 338
    move-result-object v1

    .line 339
    const-string v2, "String"

    .line 340
    .line 341
    filled-new-array {v2}, [Ljava/lang/String;

    .line 342
    .line 343
    .line 344
    move-result-object v3

    .line 345
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 346
    .line 347
    .line 348
    const-string v1, "std::optional<IHTTPParameter>"

    .line 349
    .line 350
    filled-new-array {v1}, [Ljava/lang/String;

    .line 351
    .line 352
    .line 353
    move-result-object v1

    .line 354
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 355
    .line 356
    .line 357
    move-result-object v1

    .line 358
    const-string v3, "@OptionalStringAdapter"

    .line 359
    .line 360
    const-string v4, "@androidx.annotation.Nullable"

    .line 361
    .line 362
    filled-new-array {v3, v4}, [Ljava/lang/String;

    .line 363
    .line 364
    .line 365
    move-result-object v3

    .line 366
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 367
    .line 368
    .line 369
    move-result-object v1

    .line 370
    filled-new-array {v2}, [Ljava/lang/String;

    .line 371
    .line 372
    .line 373
    move-result-object v3

    .line 374
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 375
    .line 376
    .line 377
    const-string v1, "IHTTPParameter"

    .line 378
    .line 379
    filled-new-array {v1}, [Ljava/lang/String;

    .line 380
    .line 381
    .line 382
    move-result-object v1

    .line 383
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 384
    .line 385
    .line 386
    move-result-object v1

    .line 387
    filled-new-array {v2}, [Ljava/lang/String;

    .line 388
    .line 389
    .line 390
    move-result-object v2

    .line 391
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 392
    .line 393
    .line 394
    const-string v1, "AMSCore::CredentialsAuthenticateTask::Options::getHandler"

    .line 395
    .line 396
    filled-new-array {v1}, [Ljava/lang/String;

    .line 397
    .line 398
    .line 399
    move-result-object v1

    .line 400
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 401
    .line 402
    .line 403
    move-result-object v1

    .line 404
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 405
    .line 406
    .line 407
    const-string v1, "AMSCore::CredentialsAuthenticateTask::Options::getSRPClient"

    .line 408
    .line 409
    filled-new-array {v1}, [Ljava/lang/String;

    .line 410
    .line 411
    .line 412
    move-result-object v1

    .line 413
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 414
    .line 415
    .line 416
    move-result-object v1

    .line 417
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 418
    .line 419
    .line 420
    const-string v1, "AMSCore::CommerceAuthenticateTask::Options::getHandler"

    .line 421
    .line 422
    filled-new-array {v1}, [Ljava/lang/String;

    .line 423
    .line 424
    .line 425
    move-result-object v1

    .line 426
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 427
    .line 428
    .line 429
    move-result-object v0

    .line 430
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 431
    .line 432
    .line 433
    return-void
.end method

.method public final generateBagValue(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V
    .locals 16

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string v1, "<this>"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "AMSCore::BagService::Key"

    .line 9
    .line 10
    filled-new-array {v1}, [Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const-string v2, "@StdString"

    .line 19
    .line 20
    filled-new-array {v2}, [Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const-string v2, "String"

    .line 29
    .line 30
    filled-new-array {v2}, [Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 35
    .line 36
    .line 37
    const-string v1, "AMSCore::BagService::ChangedObserver"

    .line 38
    .line 39
    filled-new-array {v1}, [Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    const-string v3, "BagUtils.ChangeObserver"

    .line 48
    .line 49
    filled-new-array {v3}, [Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 54
    .line 55
    .line 56
    const-string v1, "AMSCore::BagService::Changes"

    .line 57
    .line 58
    filled-new-array {v1}, [Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    const-string v3, "BagUtils.Changes"

    .line 67
    .line 68
    filled-new-array {v3}, [Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 73
    .line 74
    .line 75
    const-string v1, "std::unordered_set<AMSCore::BagService::Key>"

    .line 76
    .line 77
    filled-new-array {v1}, [Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    const-string v3, "BagUtils.StringSet"

    .line 86
    .line 87
    filled-new-array {v3}, [Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 92
    .line 93
    .line 94
    const-string v1, "AMSCore::BagService::ChangedObserverToken"

    .line 95
    .line 96
    filled-new-array {v1}, [Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    const-string v3, "BagUtils.ChangeObserverToken"

    .line 105
    .line 106
    filled-new-array {v3}, [Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 111
    .line 112
    .line 113
    const-string v1, "AMSCore::BagService::getBundleInfo"

    .line 114
    .line 115
    filled-new-array {v1}, [Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 124
    .line 125
    .line 126
    const-string v1, "AMSCore::BagService::InvalidatedObserverToken"

    .line 127
    .line 128
    filled-new-array {v1}, [Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    const-string v3, "BagUtils.InvalidatedObserverToken"

    .line 137
    .line 138
    filled-new-array {v3}, [Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v3

    .line 142
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 143
    .line 144
    .line 145
    const-string v1, "AMSCore::BagService::InvalidatedObserver"

    .line 146
    .line 147
    filled-new-array {v1}, [Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v1

    .line 151
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    const-string v3, "BagUtils.InvalidatedObserver"

    .line 156
    .line 157
    filled-new-array {v3}, [Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v3

    .line 161
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 162
    .line 163
    .line 164
    new-instance v4, Lkotlin/Pair;

    .line 165
    .line 166
    const-string v1, "bool"

    .line 167
    .line 168
    const-string v3, "Bool"

    .line 169
    .line 170
    invoke-direct {v4, v1, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 171
    .line 172
    .line 173
    new-instance v5, Lkotlin/Pair;

    .line 174
    .line 175
    const-string v1, "double"

    .line 176
    .line 177
    const-string v3, "Double"

    .line 178
    .line 179
    invoke-direct {v5, v1, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 180
    .line 181
    .line 182
    new-instance v6, Lkotlin/Pair;

    .line 183
    .line 184
    const-string v1, "std::int64_t"

    .line 185
    .line 186
    const-string v3, "Int"

    .line 187
    .line 188
    invoke-direct {v6, v1, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 189
    .line 190
    .line 191
    new-instance v7, Lkotlin/Pair;

    .line 192
    .line 193
    const-string v1, "AMSCore::AnyMap"

    .line 194
    .line 195
    const-string v3, "AnyMap"

    .line 196
    .line 197
    invoke-direct {v7, v1, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 198
    .line 199
    .line 200
    new-instance v8, Lkotlin/Pair;

    .line 201
    .line 202
    const-string v1, "AMSCore::URL"

    .line 203
    .line 204
    const-string v3, "AMSURL"

    .line 205
    .line 206
    invoke-direct {v8, v1, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 207
    .line 208
    .line 209
    new-instance v9, Lkotlin/Pair;

    .line 210
    .line 211
    const-string v3, "AMSCore::AnyVector"

    .line 212
    .line 213
    const-string v10, "AnyVector"

    .line 214
    .line 215
    invoke-direct {v9, v3, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 216
    .line 217
    .line 218
    new-instance v10, Lkotlin/Pair;

    .line 219
    .line 220
    const-string v3, "std::string"

    .line 221
    .line 222
    invoke-direct {v10, v3, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 223
    .line 224
    .line 225
    new-instance v11, Lkotlin/Pair;

    .line 226
    .line 227
    const-string v2, "AMSCore::Any"

    .line 228
    .line 229
    const-string v3, "AnyImpl"

    .line 230
    .line 231
    invoke-direct {v11, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 232
    .line 233
    .line 234
    filled-new-array/range {v4 .. v11}, [Lkotlin/Pair;

    .line 235
    .line 236
    .line 237
    move-result-object v2

    .line 238
    invoke-static {v2}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 239
    .line 240
    .line 241
    move-result-object v2

    .line 242
    const-string v3, "AMSCore::BagValue"

    .line 243
    .line 244
    filled-new-array {v3}, [Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v3

    .line 248
    invoke-virtual {v0, v3}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 249
    .line 250
    .line 251
    move-result-object v3

    .line 252
    invoke-virtual {v3}, Lorg/bytedeco/javacpp/tools/Info;->skipDefaults()Lorg/bytedeco/javacpp/tools/Info;

    .line 253
    .line 254
    .line 255
    const-string v3, "std::shared_ptr<const AMSCore::IMediaAccount>"

    .line 256
    .line 257
    filled-new-array {v3}, [Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v3

    .line 261
    invoke-virtual {v0, v3}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 262
    .line 263
    .line 264
    move-result-object v3

    .line 265
    const-string v4, "@SharedPtr"

    .line 266
    .line 267
    filled-new-array {v4}, [Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    move-result-object v4

    .line 271
    invoke-virtual {v3, v4}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 272
    .line 273
    .line 274
    move-result-object v3

    .line 275
    const-string v4, "com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor"

    .line 276
    .line 277
    filled-new-array {v4}, [Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v4

    .line 281
    invoke-virtual {v3, v4}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 282
    .line 283
    .line 284
    const-string v3, "AMSCore::StringUtils::URLTemplateValueFromKey"

    .line 285
    .line 286
    filled-new-array {v3}, [Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object v3

    .line 290
    invoke-virtual {v0, v3}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 291
    .line 292
    .line 293
    move-result-object v3

    .line 294
    invoke-virtual {v3}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 295
    .line 296
    .line 297
    const-string v3, "AMSCore::BagValue::getURLValue(std::shared_ptr<const AMSCore::IMediaAccount>)"

    .line 298
    .line 299
    filled-new-array {v3}, [Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v3

    .line 303
    invoke-virtual {v0, v3}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 304
    .line 305
    .line 306
    move-result-object v3

    .line 307
    invoke-virtual {v3}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 308
    .line 309
    .line 310
    const-string v3, "URL"

    .line 311
    .line 312
    filled-new-array {v1, v3}, [Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object v1

    .line 316
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 317
    .line 318
    .line 319
    move-result-object v1

    .line 320
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 321
    .line 322
    .line 323
    move-result-object v1

    .line 324
    const-string v3, "com.apple.mediaservices.amskit.bindings.AMSURL"

    .line 325
    .line 326
    filled-new-array {v3}, [Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    move-result-object v3

    .line 330
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 331
    .line 332
    .line 333
    const-string v1, "AMSCore::BagValue::getUnsignedIntValue"

    .line 334
    .line 335
    filled-new-array {v1}, [Ljava/lang/String;

    .line 336
    .line 337
    .line 338
    move-result-object v1

    .line 339
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 340
    .line 341
    .line 342
    move-result-object v1

    .line 343
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 344
    .line 345
    .line 346
    const-string v1, "std::shared_ptr<IDataProvider>"

    .line 347
    .line 348
    const-string v3, "std::shared_ptr<AMSCore::IDataProvider>"

    .line 349
    .line 350
    filled-new-array {v1, v3}, [Ljava/lang/String;

    .line 351
    .line 352
    .line 353
    move-result-object v1

    .line 354
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 355
    .line 356
    .line 357
    move-result-object v1

    .line 358
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 359
    .line 360
    .line 361
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 362
    .line 363
    .line 364
    move-result-object v14

    .line 365
    :goto_0
    invoke-interface {v14}, Ljava/util/Iterator;->hasNext()Z

    .line 366
    .line 367
    .line 368
    move-result v1

    .line 369
    if-eqz v1, :cond_0

    .line 370
    .line 371
    invoke-interface {v14}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 372
    .line 373
    .line 374
    move-result-object v1

    .line 375
    check-cast v1, Lkotlin/Pair;

    .line 376
    .line 377
    invoke-virtual {v1}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 378
    .line 379
    .line 380
    move-result-object v2

    .line 381
    check-cast v2, Ljava/lang/String;

    .line 382
    .line 383
    invoke-virtual {v1}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 384
    .line 385
    .line 386
    move-result-object v1

    .line 387
    check-cast v1, Ljava/lang/String;

    .line 388
    .line 389
    const-string v3, "BagValueItem"

    .line 390
    .line 391
    invoke-static {v3, v1}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 392
    .line 393
    .line 394
    move-result-object v3

    .line 395
    const-string v1, "AMSCore::BagValue::Item<"

    .line 396
    .line 397
    const/16 v4, 0x3e

    .line 398
    .line 399
    invoke-static {v4, v1, v2}, LJ3/J;->c(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 400
    .line 401
    .line 402
    move-result-object v5

    .line 403
    filled-new-array {v5}, [Ljava/lang/String;

    .line 404
    .line 405
    .line 406
    move-result-object v5

    .line 407
    invoke-virtual {v0, v5}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 408
    .line 409
    .line 410
    move-result-object v5

    .line 411
    filled-new-array {v3}, [Ljava/lang/String;

    .line 412
    .line 413
    .line 414
    move-result-object v6

    .line 415
    invoke-virtual {v5, v6}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 416
    .line 417
    .line 418
    move-result-object v5

    .line 419
    invoke-virtual {v5}, Lorg/bytedeco/javacpp/tools/Info;->skipDefaults()Lorg/bytedeco/javacpp/tools/Info;

    .line 420
    .line 421
    .line 422
    new-instance v5, Ljava/lang/StringBuilder;

    .line 423
    .line 424
    const-string v6, "AMSCore::Task<AMSCore::BagValue::Item<"

    .line 425
    .line 426
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 427
    .line 428
    .line 429
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 430
    .line 431
    .line 432
    const-string v6, "> >"

    .line 433
    .line 434
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 435
    .line 436
    .line 437
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 438
    .line 439
    .line 440
    move-result-object v5

    .line 441
    filled-new-array {v5}, [Ljava/lang/String;

    .line 442
    .line 443
    .line 444
    move-result-object v5

    .line 445
    invoke-virtual {v0, v5}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 446
    .line 447
    .line 448
    move-result-object v5

    .line 449
    const-string v6, "Task"

    .line 450
    .line 451
    invoke-static {v3, v6}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 452
    .line 453
    .line 454
    move-result-object v6

    .line 455
    filled-new-array {v6}, [Ljava/lang/String;

    .line 456
    .line 457
    .line 458
    move-result-object v6

    .line 459
    invoke-virtual {v5, v6}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 460
    .line 461
    .line 462
    invoke-static {v4, v1, v2}, LJ3/J;->c(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 463
    .line 464
    .line 465
    move-result-object v1

    .line 466
    const-string v2, "BagValue."

    .line 467
    .line 468
    invoke-static {v2, v3}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 469
    .line 470
    .line 471
    move-result-object v4

    .line 472
    invoke-static {v2, v3}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 473
    .line 474
    .line 475
    move-result-object v2

    .line 476
    const/16 v12, 0x7f0

    .line 477
    .line 478
    const/4 v13, 0x0

    .line 479
    const/4 v5, 0x0

    .line 480
    const/4 v6, 0x0

    .line 481
    const/4 v7, 0x0

    .line 482
    const/4 v8, 0x0

    .line 483
    const/4 v9, 0x0

    .line 484
    const/4 v10, 0x0

    .line 485
    const/4 v11, 0x0

    .line 486
    move-object v15, v4

    .line 487
    move-object v4, v2

    .line 488
    move-object v2, v15

    .line 489
    invoke-static/range {v0 .. v13}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeTaskAndExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)Lorg/bytedeco/javacpp/tools/Info;

    .line 490
    .line 491
    .line 492
    move-object/from16 v0, p1

    .line 493
    .line 494
    goto/16 :goto_0

    .line 495
    .line 496
    :cond_0
    return-void
.end method

.method public final generateExternalAppIntegrityProvider(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V
    .locals 14

    .line 1
    const-string p0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "AMSCore::IExternalAppIntegrityProvider"

    .line 7
    .line 8
    filled-new-array {p0}, [Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 17
    .line 18
    .line 19
    const-string p0, "AMSCore::IExternalAppIntegrityProvider::IExternalAppIntegrityProvider"

    .line 20
    .line 21
    filled-new-array {p0}, [Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    const-string v0, "@SharedPtr"

    .line 30
    .line 31
    const-string v1, "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aIExternalAppIntegrityProvider>\")"

    .line 32
    .line 33
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 38
    .line 39
    .line 40
    const-string p0, "AMSCore::ServiceProvider<IExternalAppIntegrityProvider>"

    .line 41
    .line 42
    const-string v0, "AMSCore::ServiceProvider<AMSCore::IExternalAppIntegrityProvider>"

    .line 43
    .line 44
    filled-new-array {p0, v0}, [Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    const-string v0, "Pointer"

    .line 53
    .line 54
    filled-new-array {v0}, [Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 59
    .line 60
    .line 61
    const-string p0, "AMSCore::IExternalAppIntegrityProvider::Ignore"

    .line 62
    .line 63
    filled-new-array {p0}, [Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 72
    .line 73
    .line 74
    const-string p0, "AMSCore::IExternalAppIntegrityProvider::Result"

    .line 75
    .line 76
    filled-new-array {p0}, [Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 85
    .line 86
    .line 87
    const-string p0, "AMSCore::IExternalAppIntegrityProvider::makeDefault"

    .line 88
    .line 89
    filled-new-array {p0}, [Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 98
    .line 99
    .line 100
    const-string p0, "IExternalAppIntegrityProvider::AppIntegrityData"

    .line 101
    .line 102
    const-string v0, "AppIntegrityData"

    .line 103
    .line 104
    const-string v1, "AMSCore::IExternalAppIntegrityProvider::AppIntegrityData"

    .line 105
    .line 106
    filled-new-array {v1, p0, v0}, [Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    const-string v0, "IExternalAppIntegrityProvider.AppIntegrityData"

    .line 115
    .line 116
    filled-new-array {v0}, [Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 121
    .line 122
    .line 123
    const-string p0, "std::optional<AMSCore::IExternalAppIntegrityProvider::AppIntegrityData>"

    .line 124
    .line 125
    const-string v0, "std::optional<IExternalAppIntegrityProvider::AppIntegrityData>"

    .line 126
    .line 127
    filled-new-array {p0, v0}, [Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object p0

    .line 131
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    const-string v0, "AppIntegrityDataOptional"

    .line 136
    .line 137
    filled-new-array {v0}, [Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->define()Lorg/bytedeco/javacpp/tools/Info;

    .line 146
    .line 147
    .line 148
    const/16 v12, 0x77c

    .line 149
    .line 150
    const/4 v13, 0x0

    .line 151
    const-string v1, "std::optional<AMSCore::IExternalAppIntegrityProvider::AppIntegrityData>"

    .line 152
    .line 153
    const-string v2, "AppIntegrityDataOptional"

    .line 154
    .line 155
    const/4 v3, 0x0

    .line 156
    const/4 v4, 0x0

    .line 157
    const/4 v5, 0x0

    .line 158
    const/4 v6, 0x0

    .line 159
    const/4 v7, 0x0

    .line 160
    const/4 v8, 0x1

    .line 161
    const/4 v9, 0x0

    .line 162
    const/4 v10, 0x0

    .line 163
    const/4 v11, 0x0

    .line 164
    move-object v0, p1

    .line 165
    invoke-static/range {v0 .. v13}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeTaskAndExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)Lorg/bytedeco/javacpp/tools/Info;

    .line 166
    .line 167
    .line 168
    move-result-object p0

    .line 169
    const-string p1, "@StdMove"

    .line 170
    .line 171
    filled-new-array {p1}, [Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v1

    .line 175
    invoke-virtual {p0, v1}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 176
    .line 177
    .line 178
    const-string p0, "AMSCore::Task<std::optional<AMSCore::IExternalAppIntegrityProvider::AppIntegrityData> >"

    .line 179
    .line 180
    const-string v1, "Task<std::optional<AMSCore::IExternalAppIntegrityProvider::AppIntegrityData> >"

    .line 181
    .line 182
    filled-new-array {p0, v1}, [Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object p0

    .line 186
    invoke-virtual {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 187
    .line 188
    .line 189
    move-result-object p0

    .line 190
    const-string v0, "AppIntegrityDataOptionalTask"

    .line 191
    .line 192
    filled-new-array {v0}, [Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 197
    .line 198
    .line 199
    move-result-object p0

    .line 200
    filled-new-array {p1}, [Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object p1

    .line 204
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 205
    .line 206
    .line 207
    return-void
.end method

.method public final generateFPDIProvider(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V
    .locals 14

    .line 1
    const-string p0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "AMSCore::ServiceProvider<IFairPlayDeviceIdentityProvider>"

    .line 7
    .line 8
    const-string v0, "AMSCore::ServiceProvider<AMSCore::IFairPlayDeviceIdentityProvider>"

    .line 9
    .line 10
    filled-new-array {p0, v0}, [Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const-string v0, "Pointer"

    .line 19
    .line 20
    filled-new-array {v0}, [Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 25
    .line 26
    .line 27
    const-string p0, "AMSCore::IFairPlayDeviceIdentityProvider"

    .line 28
    .line 29
    filled-new-array {p0}, [Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {p1, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skipDefaults()Lorg/bytedeco/javacpp/tools/Info;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->purify()Lorg/bytedeco/javacpp/tools/Info;

    .line 42
    .line 43
    .line 44
    const-string v0, "FairPlayDeviceIdentityProvider.hpp"

    .line 45
    .line 46
    filled-new-array {v0}, [Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {p1, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    const-string v1, ".*operator<<.*"

    .line 55
    .line 56
    filled-new-array {v1}, [Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->linePatterns([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 65
    .line 66
    .line 67
    const-string v0, "AMSCore::IFairPlayDeviceIdentityProvider::sign"

    .line 68
    .line 69
    filled-new-array {v0}, [Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {p1, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 78
    .line 79
    .line 80
    const-string v0, "AMSCore::IFairPlayDeviceIdentityProvider::FairPlayDeviceIdentityType"

    .line 81
    .line 82
    filled-new-array {v0}, [Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-virtual {p1, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->enumerate()Lorg/bytedeco/javacpp/tools/Info;

    .line 91
    .line 92
    .line 93
    const-string v0, "std::shared_ptr<AMSCore::IFairPlayDeviceIdentityProvider>"

    .line 94
    .line 95
    filled-new-array {v0}, [Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-virtual {p1, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    const-string v1, "@SharedPtr"

    .line 104
    .line 105
    const-string v2, "@Cast({\"\", \"std::shared_ptr<AMSCore::IFairPlayDeviceIdentityProvider>\"})"

    .line 106
    .line 107
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    const-string v1, "FairPlayDeviceIdentityProviderImpl"

    .line 116
    .line 117
    filled-new-array {v1}, [Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 122
    .line 123
    .line 124
    new-instance v8, Lcom/apple/mediaservices/amskit/bindings/StorageType$SharedPointer;

    .line 125
    .line 126
    invoke-direct {v8, p0}, Lcom/apple/mediaservices/amskit/bindings/StorageType$SharedPointer;-><init>(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    const/16 v12, 0x1d0

    .line 130
    .line 131
    const/4 v13, 0x0

    .line 132
    const-string v3, "std::shared_ptr<AMSCore::IFairPlayDeviceIdentityProvider>"

    .line 133
    .line 134
    const-string v4, "FairPlayDeviceIdentityProviderImpl"

    .line 135
    .line 136
    const-string v5, "IFairPlayDeviceIdentityProvider"

    .line 137
    .line 138
    const-string v6, "FairPlayDeviceIdentityProviderImpl"

    .line 139
    .line 140
    const/4 v7, 0x0

    .line 141
    const/4 v9, 0x0

    .line 142
    const/4 v10, 0x0

    .line 143
    const/4 v11, 0x0

    .line 144
    move-object v2, p1

    .line 145
    invoke-static/range {v2 .. v13}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    return-void
.end method

.method public final generateIBag(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V
    .locals 15

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string p0, "<this>"

    .line 4
    .line 5
    invoke-static {v0, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string p0, "std::vector<std::unique_ptr<AMSCore::HTTPCookie> >"

    .line 9
    .line 10
    const-string v1, "std::vector<std::unique_ptr<HTTPCookie> >"

    .line 11
    .line 12
    filled-new-array {p0, v1}, [Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 21
    .line 22
    .line 23
    const-string p0, "std::shared_ptr<IMediaAccount>"

    .line 24
    .line 25
    const-string v1, "std::shared_ptr<AMSCore::IMediaAccount>"

    .line 26
    .line 27
    filled-new-array {p0, v1}, [Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-virtual {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    const-string v14, "@SharedPtr @ByPtr"

    .line 36
    .line 37
    filled-new-array {v14}, [Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {p0, v1}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    const-string v1, "com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor"

    .line 46
    .line 47
    filled-new-array {v1}, [Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {p0, v1}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 52
    .line 53
    .line 54
    new-instance v5, Lcom/apple/mediaservices/amskit/bindings/StorageType$SharedPointer;

    .line 55
    .line 56
    const-string p0, "AMSCore::IBag"

    .line 57
    .line 58
    invoke-direct {v5, p0}, Lcom/apple/mediaservices/amskit/bindings/StorageType$SharedPointer;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    const/16 v12, 0x7e8

    .line 62
    .line 63
    const/4 v13, 0x0

    .line 64
    const-string v1, "std::shared_ptr<AMSCore::IBag>"

    .line 65
    .line 66
    const-string v2, "IBag"

    .line 67
    .line 68
    const-string v3, "IBag"

    .line 69
    .line 70
    const/4 v4, 0x0

    .line 71
    const/4 v6, 0x0

    .line 72
    const/4 v7, 0x0

    .line 73
    const/4 v8, 0x0

    .line 74
    const/4 v9, 0x0

    .line 75
    const/4 v10, 0x0

    .line 76
    const/4 v11, 0x0

    .line 77
    invoke-static/range {v0 .. v13}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeTaskAndExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)Lorg/bytedeco/javacpp/tools/Info;

    .line 78
    .line 79
    .line 80
    const-string p0, "std::shared_ptr<AMSCore::IBag>"

    .line 81
    .line 82
    const-string v1, "std::shared_ptr<IBag>"

    .line 83
    .line 84
    filled-new-array {p0, v1}, [Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    invoke-virtual {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    filled-new-array {v14}, [Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    invoke-virtual {p0, v1}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    const-string v1, "IBag"

    .line 101
    .line 102
    filled-new-array {v1}, [Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-virtual {p0, v1}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 107
    .line 108
    .line 109
    const/16 v10, 0x1fc

    .line 110
    .line 111
    const-string v1, "bool"

    .line 112
    .line 113
    const-string v2, "Boolean"

    .line 114
    .line 115
    const/4 v3, 0x0

    .line 116
    const/4 v5, 0x0

    .line 117
    const/4 v8, 0x0

    .line 118
    invoke-static/range {v0 .. v11}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    const-string v1, "double"

    .line 122
    .line 123
    const-string v2, "Double"

    .line 124
    .line 125
    invoke-static/range {v0 .. v11}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    const-string v1, "std::int64_t"

    .line 129
    .line 130
    const-string v2, "Long"

    .line 131
    .line 132
    invoke-static/range {v0 .. v11}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    const/16 v12, 0x77c

    .line 136
    .line 137
    const-string v1, "std::string"

    .line 138
    .line 139
    const-string v2, "String"

    .line 140
    .line 141
    const/4 v8, 0x1

    .line 142
    const/4 v10, 0x0

    .line 143
    invoke-static/range {v0 .. v13}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeTaskAndExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)Lorg/bytedeco/javacpp/tools/Info;

    .line 144
    .line 145
    .line 146
    const/16 v10, 0x1fc

    .line 147
    .line 148
    const-string v1, "std::uint64_t"

    .line 149
    .line 150
    const-string v2, "Long"

    .line 151
    .line 152
    const/4 v8, 0x0

    .line 153
    invoke-static/range {v0 .. v11}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)V

    .line 154
    .line 155
    .line 156
    const-string v1, "std::uint32_t"

    .line 157
    .line 158
    const-string v2, "Integer"

    .line 159
    .line 160
    invoke-static/range {v0 .. v11}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)V

    .line 161
    .line 162
    .line 163
    const-string v1, "std::uint8_t"

    .line 164
    .line 165
    const-string v2, "Byte"

    .line 166
    .line 167
    invoke-static/range {v0 .. v11}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)V

    .line 168
    .line 169
    .line 170
    return-void
.end method

.method public final generateITFEProvider(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V
    .locals 1

    .line 1
    const-string p0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "AMSCore::ServiceProvider<ITFEProvider>"

    .line 7
    .line 8
    const-string v0, "AMSCore::ServiceProvider<AMSCore::ITFEProvider>"

    .line 9
    .line 10
    filled-new-array {p0, v0}, [Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const-string v0, "Pointer"

    .line 19
    .line 20
    filled-new-array {v0}, [Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 25
    .line 26
    .line 27
    const-string p0, "std::shared_ptr<AMSCore::ITFEProvider>"

    .line 28
    .line 29
    filled-new-array {p0}, [Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    const-string v0, "@SharedPtr"

    .line 38
    .line 39
    filled-new-array {v0}, [Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    const-string v0, "ITFEProvider"

    .line 48
    .line 49
    filled-new-array {v0}, [Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 54
    .line 55
    .line 56
    const-string p0, "AMSCore::ITFEProvider"

    .line 57
    .line 58
    filled-new-array {p0}, [Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skipDefaults()Lorg/bytedeco/javacpp/tools/Info;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->purify()Lorg/bytedeco/javacpp/tools/Info;

    .line 71
    .line 72
    .line 73
    const-string p0, "AMSCore::ITFEProvider::ITFEProvider"

    .line 74
    .line 75
    filled-new-array {p0}, [Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 84
    .line 85
    .line 86
    const-string p0, "AMSCore::ITFEProvider::makeDefault"

    .line 87
    .line 88
    filled-new-array {p0}, [Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 97
    .line 98
    .line 99
    const-string p0, "AMSCore::ITFEProvider::getITFECookie"

    .line 100
    .line 101
    filled-new-array {p0}, [Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 110
    .line 111
    .line 112
    const-string p0, "AMSCore::ITFEProvider::validateITFE"

    .line 113
    .line 114
    filled-new-array {p0}, [Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 123
    .line 124
    .line 125
    const-string p0, "AMSCore::ITFEProvider::getITFEs"

    .line 126
    .line 127
    filled-new-array {p0}, [Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object p0

    .line 131
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    const-string p1, "public native @ByVal @NoException(true) ExpectedStringVector getITFEs();"

    .line 136
    .line 137
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 138
    .line 139
    .line 140
    return-void
.end method

.method public final generateIdMS(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V
    .locals 14

    .line 1
    const-string v1, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v1, "AMSCore::IdMS::Environment"

    .line 7
    .line 8
    filled-new-array {v1}, [Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->enumerate()Lorg/bytedeco/javacpp/tools/Info;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    const-string v2, "byte"

    .line 21
    .line 22
    filled-new-array {v2}, [Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    const-string v2, "@Cast(\"AMSCore::IdMS::Environment\")"

    .line 31
    .line 32
    filled-new-array {v2}, [Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 37
    .line 38
    .line 39
    const-string v1, "AMSCore::IdMS::BagKey"

    .line 40
    .line 41
    filled-new-array {v1}, [Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 50
    .line 51
    .line 52
    const-string v1, "AMSCore::IdMS::RemoteBag::config"

    .line 53
    .line 54
    filled-new-array {v1}, [Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 63
    .line 64
    .line 65
    const-string v1, "AMSCore::IdMS::RemoteBag"

    .line 66
    .line 67
    filled-new-array {v1}, [Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    const-string v2, "IdMSRemoteBag"

    .line 76
    .line 77
    filled-new-array {v2}, [Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 82
    .line 83
    .line 84
    const-string v1, "std::shared_ptr<const AMSCore::IdMS::RemoteBag>"

    .line 85
    .line 86
    filled-new-array {v1}, [Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    const-string v3, "@SharedPtr(\"const AMSCore::IdMS::RemoteBag\")"

    .line 95
    .line 96
    filled-new-array {v3}, [Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    filled-new-array {v2}, [Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 109
    .line 110
    .line 111
    new-instance v5, Lcom/apple/mediaservices/amskit/bindings/StorageType$SharedPointer;

    .line 112
    .line 113
    const-string v1, "const AMSCore::IdMS::RemoteBag"

    .line 114
    .line 115
    invoke-direct {v5, v1}, Lcom/apple/mediaservices/amskit/bindings/StorageType$SharedPointer;-><init>(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    const/16 v12, 0x7e0

    .line 119
    .line 120
    const/4 v13, 0x0

    .line 121
    const-string v1, "std::shared_ptr<const AMSCore::IdMS::RemoteBag>"

    .line 122
    .line 123
    const-string v2, "IdMSRemoteBag"

    .line 124
    .line 125
    const-string v3, "IdMSRemoteBag"

    .line 126
    .line 127
    const-string v4, "IdMSRemoteBag"

    .line 128
    .line 129
    const/4 v6, 0x0

    .line 130
    const/4 v7, 0x0

    .line 131
    const/4 v8, 0x0

    .line 132
    const/4 v9, 0x0

    .line 133
    const/4 v10, 0x0

    .line 134
    const/4 v11, 0x0

    .line 135
    move-object v0, p1

    .line 136
    invoke-static/range {v0 .. v13}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeTaskAndExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)Lorg/bytedeco/javacpp/tools/Info;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    const-string v2, "@StdMove"

    .line 141
    .line 142
    filled-new-array {v2}, [Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 147
    .line 148
    .line 149
    const-string v1, "AMSCore::IdMS::StaticBag"

    .line 150
    .line 151
    filled-new-array {v1}, [Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    const-string v2, "IdMSStaticBag"

    .line 160
    .line 161
    filled-new-array {v2}, [Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v3

    .line 165
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 166
    .line 167
    .line 168
    move-result-object v1

    .line 169
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skipDefaults()Lorg/bytedeco/javacpp/tools/Info;

    .line 170
    .line 171
    .line 172
    const-string v1, "AMSCore::IdMS::StaticBag::Urls"

    .line 173
    .line 174
    filled-new-array {v1}, [Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v1

    .line 178
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 179
    .line 180
    .line 181
    move-result-object v1

    .line 182
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 183
    .line 184
    .line 185
    const-string v1, "AMSCore::IdMS::StaticBag::StaticBag"

    .line 186
    .line 187
    filled-new-array {v1}, [Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v1

    .line 191
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 192
    .line 193
    .line 194
    move-result-object v1

    .line 195
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 196
    .line 197
    .line 198
    const-string v1, "AMSCore::IdMS::StaticBag::getUrls"

    .line 199
    .line 200
    filled-new-array {v1}, [Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v1

    .line 204
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 205
    .line 206
    .line 207
    move-result-object v1

    .line 208
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 209
    .line 210
    .line 211
    const-string v1, "AMSCore::IdMS::StaticBag::auto"

    .line 212
    .line 213
    filled-new-array {v1}, [Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v1

    .line 217
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 218
    .line 219
    .line 220
    move-result-object v1

    .line 221
    const-string v3, "String"

    .line 222
    .line 223
    filled-new-array {v3}, [Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v3

    .line 227
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Info;->cppTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 228
    .line 229
    .line 230
    const-string v1, "std::shared_ptr<const AMSCore::IdMS::StaticBag>"

    .line 231
    .line 232
    filled-new-array {v1}, [Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v1

    .line 236
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 237
    .line 238
    .line 239
    move-result-object v1

    .line 240
    const-string v3, "@Cast(\"const AMSCore::IdMS:StaticBag:*\")"

    .line 241
    .line 242
    const-string v4, "@SharedPtr"

    .line 243
    .line 244
    filled-new-array {v4, v3}, [Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v3

    .line 248
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 249
    .line 250
    .line 251
    move-result-object v1

    .line 252
    filled-new-array {v2}, [Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v3

    .line 256
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 257
    .line 258
    .line 259
    const-string v1, "AMSCore::IdMS::BagService"

    .line 260
    .line 261
    filled-new-array {v1}, [Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v1

    .line 265
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 266
    .line 267
    .line 268
    move-result-object v1

    .line 269
    const-string v3, "IdMSBagService"

    .line 270
    .line 271
    filled-new-array {v3}, [Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object v5

    .line 275
    invoke-virtual {v1, v5}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 276
    .line 277
    .line 278
    const-string v1, "std::shared_ptr<AMSCore::IdMS::BagService>"

    .line 279
    .line 280
    filled-new-array {v1}, [Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v1

    .line 284
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 285
    .line 286
    .line 287
    move-result-object v1

    .line 288
    filled-new-array {v4}, [Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    move-result-object v5

    .line 292
    invoke-virtual {v1, v5}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 293
    .line 294
    .line 295
    move-result-object v1

    .line 296
    filled-new-array {v3}, [Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object v3

    .line 300
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 301
    .line 302
    .line 303
    const-string v1, "std::shared_ptr<AMSCore::IdMS::StaticBag>"

    .line 304
    .line 305
    filled-new-array {v1}, [Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object v1

    .line 309
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 310
    .line 311
    .line 312
    move-result-object v1

    .line 313
    filled-new-array {v4}, [Ljava/lang/String;

    .line 314
    .line 315
    .line 316
    move-result-object v3

    .line 317
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 318
    .line 319
    .line 320
    move-result-object v1

    .line 321
    filled-new-array {v2}, [Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object v2

    .line 325
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 326
    .line 327
    .line 328
    const-string v1, "AMSCore::IdMS::BagSource"

    .line 329
    .line 330
    filled-new-array {v1}, [Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    move-result-object v1

    .line 334
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 335
    .line 336
    .line 337
    move-result-object v1

    .line 338
    const-string v2, "IdMSBagSource"

    .line 339
    .line 340
    filled-new-array {v2}, [Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object v3

    .line 344
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 345
    .line 346
    .line 347
    const-string v1, "std::shared_ptr<AMSCore::IdMS::BagSource>"

    .line 348
    .line 349
    filled-new-array {v1}, [Ljava/lang/String;

    .line 350
    .line 351
    .line 352
    move-result-object v1

    .line 353
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 354
    .line 355
    .line 356
    move-result-object v1

    .line 357
    filled-new-array {v4}, [Ljava/lang/String;

    .line 358
    .line 359
    .line 360
    move-result-object v3

    .line 361
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 362
    .line 363
    .line 364
    move-result-object v1

    .line 365
    filled-new-array {v2}, [Ljava/lang/String;

    .line 366
    .line 367
    .line 368
    move-result-object v2

    .line 369
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 370
    .line 371
    .line 372
    const-string v1, "AMSCore::IdMS::BagKey::GSService"

    .line 373
    .line 374
    filled-new-array {v1}, [Ljava/lang/String;

    .line 375
    .line 376
    .line 377
    move-result-object v1

    .line 378
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 379
    .line 380
    .line 381
    move-result-object v1

    .line 382
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 383
    .line 384
    .line 385
    const-string v1, "AMSCore::IdMS::BagKey::MidFinishProvisioning"

    .line 386
    .line 387
    filled-new-array {v1}, [Ljava/lang/String;

    .line 388
    .line 389
    .line 390
    move-result-object v1

    .line 391
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 392
    .line 393
    .line 394
    move-result-object v1

    .line 395
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 396
    .line 397
    .line 398
    const-string v1, "AMSCore::IdMS::BagKey::MidStartProvisioning"

    .line 399
    .line 400
    filled-new-array {v1}, [Ljava/lang/String;

    .line 401
    .line 402
    .line 403
    move-result-object v1

    .line 404
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 405
    .line 406
    .line 407
    move-result-object v1

    .line 408
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 409
    .line 410
    .line 411
    const-string v1, "AMSCore::IdMS::BagKey::MidSyncMachine"

    .line 412
    .line 413
    filled-new-array {v1}, [Ljava/lang/String;

    .line 414
    .line 415
    .line 416
    move-result-object v1

    .line 417
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 418
    .line 419
    .line 420
    move-result-object v1

    .line 421
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 422
    .line 423
    .line 424
    const-string v1, "AMSCore::IdMS::BagKey::PostData"

    .line 425
    .line 426
    filled-new-array {v1}, [Ljava/lang/String;

    .line 427
    .line 428
    .line 429
    move-result-object v1

    .line 430
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 431
    .line 432
    .line 433
    move-result-object v1

    .line 434
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 435
    .line 436
    .line 437
    const-string v1, "AMSCore::IdMS::BagKey::SignOut"

    .line 438
    .line 439
    filled-new-array {v1}, [Ljava/lang/String;

    .line 440
    .line 441
    .line 442
    move-result-object v1

    .line 443
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 444
    .line 445
    .line 446
    move-result-object v1

    .line 447
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 448
    .line 449
    .line 450
    const-string v1, "AMSCore::IdMS::BagKey::TokenUpgrade"

    .line 451
    .line 452
    filled-new-array {v1}, [Ljava/lang/String;

    .line 453
    .line 454
    .line 455
    move-result-object v1

    .line 456
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 457
    .line 458
    .line 459
    move-result-object v1

    .line 460
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 461
    .line 462
    .line 463
    new-instance v5, Lcom/apple/mediaservices/amskit/bindings/StorageType$SharedPointer;

    .line 464
    .line 465
    const-string v1, "const AMSCore::IdMS::StaticBag"

    .line 466
    .line 467
    invoke-direct {v5, v1}, Lcom/apple/mediaservices/amskit/bindings/StorageType$SharedPointer;-><init>(Ljava/lang/String;)V

    .line 468
    .line 469
    .line 470
    const/16 v12, 0x78c

    .line 471
    .line 472
    const-string v1, "std::shared_ptr<const AMSCore::IdMS::StaticBag>"

    .line 473
    .line 474
    const-string v2, "IdMSStaticBag"

    .line 475
    .line 476
    const/4 v3, 0x0

    .line 477
    const/4 v4, 0x0

    .line 478
    const-string v6, "ExpectedIdMSStaticBag"

    .line 479
    .line 480
    const-string v7, "IdMSStaticBagTask"

    .line 481
    .line 482
    invoke-static/range {v0 .. v13}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeTaskAndExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)Lorg/bytedeco/javacpp/tools/Info;

    .line 483
    .line 484
    .line 485
    const-string v1, "AMSCore::IdMS::NetworkSource"

    .line 486
    .line 487
    filled-new-array {v1}, [Ljava/lang/String;

    .line 488
    .line 489
    .line 490
    move-result-object v1

    .line 491
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 492
    .line 493
    .line 494
    move-result-object v0

    .line 495
    const-string v1, "IdMSNetworkSource"

    .line 496
    .line 497
    filled-new-array {v1}, [Ljava/lang/String;

    .line 498
    .line 499
    .line 500
    move-result-object v1

    .line 501
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 502
    .line 503
    .line 504
    return-void
.end method

.method public final generateSession(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V
    .locals 13

    .line 1
    const-string p0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "AMSCore::Session::get<AMSCore::IAccountProvider>"

    .line 7
    .line 8
    filled-new-array {p0}, [Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    const-string v0, "getAccountProvider"

    .line 17
    .line 18
    filled-new-array {v0}, [Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 23
    .line 24
    .line 25
    const-string p0, "AMSCore::Session::get<AMSCore::IFairPlayCoreProvider>"

    .line 26
    .line 27
    filled-new-array {p0}, [Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    const-string v0, "getFairPlayCoreProvider"

    .line 36
    .line 37
    filled-new-array {v0}, [Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 42
    .line 43
    .line 44
    const-string p0, "AMSCore::Session::get<AMSCore::IExternalAppIntegrityProvider>"

    .line 45
    .line 46
    filled-new-array {p0}, [Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    const-string v0, "getExternalAppIntegrityProvider"

    .line 55
    .line 56
    filled-new-array {v0}, [Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    const-string v0, "public native @SharedPtr @Name(\"get<AMSCore::IExternalAppIntegrityProvider>\") @NoException(true) IExternalAppIntegrityProvider getExternalAppIntegrityProvider();"

    .line 65
    .line 66
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 67
    .line 68
    .line 69
    const-string p0, "AMSCore::Session::set<AMSCore::IExternalAppIntegrityProvider>"

    .line 70
    .line 71
    filled-new-array {p0}, [Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    const-string v0, "setExternalAppIntegrityProvider"

    .line 80
    .line 81
    filled-new-array {v0}, [Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 86
    .line 87
    .line 88
    const-string p0, "std::shared_ptr<AMSCore::IExternalAppIntegrityProvider>"

    .line 89
    .line 90
    filled-new-array {p0}, [Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    const-string v0, "@SharedPtr"

    .line 99
    .line 100
    filled-new-array {v0}, [Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    invoke-virtual {p0, v1}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    const-string v1, "IExternalAppIntegrityProvider"

    .line 109
    .line 110
    filled-new-array {v1}, [Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    invoke-virtual {p0, v1}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 115
    .line 116
    .line 117
    const-string p0, "AMSCore::Session::get<AMSCore::IFairPlayDeviceIdentityProvider>"

    .line 118
    .line 119
    filled-new-array {p0}, [Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    const-string v1, "getFairPlayDeviceIdentityProvider"

    .line 128
    .line 129
    filled-new-array {v1}, [Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    invoke-virtual {p0, v1}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    const-string v1, "public native @SharedPtr @Name(\"get<AMSCore::IFairPlayDeviceIdentityProvider>\") @NoException(true) FairPlayDeviceIdentityProviderImpl getFairPlayDeviceIdentityProvider();"

    .line 138
    .line 139
    invoke-virtual {p0, v1}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 140
    .line 141
    .line 142
    const-string p0, "AMSCore::Session::set<AMSCore::IFairPlayDeviceIdentityProvider>"

    .line 143
    .line 144
    filled-new-array {p0}, [Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    const-string v1, "setFairPlayDeviceIdentityProvider"

    .line 153
    .line 154
    filled-new-array {v1}, [Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    invoke-virtual {p0, v1}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 159
    .line 160
    .line 161
    const-string p0, "AMSCore::Session::set<AMSCore::IAnisetteProvider>"

    .line 162
    .line 163
    filled-new-array {p0}, [Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object p0

    .line 167
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 168
    .line 169
    .line 170
    move-result-object p0

    .line 171
    const-string v1, "setAnisetteProvider"

    .line 172
    .line 173
    filled-new-array {v1}, [Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    invoke-virtual {p0, v1}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 178
    .line 179
    .line 180
    const-string p0, "AMSCore::Session::get<AMSCore::IAnisetteProvider>"

    .line 181
    .line 182
    filled-new-array {p0}, [Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object p0

    .line 186
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 187
    .line 188
    .line 189
    move-result-object p0

    .line 190
    const-string v1, "getAnisetteProvider"

    .line 191
    .line 192
    filled-new-array {v1}, [Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v1

    .line 196
    invoke-virtual {p0, v1}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 197
    .line 198
    .line 199
    const-string p0, "AMSCore::Session::get<AMSCore::IMescalProvider>"

    .line 200
    .line 201
    filled-new-array {p0}, [Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object p0

    .line 205
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 206
    .line 207
    .line 208
    move-result-object p0

    .line 209
    const-string v1, "getMescalProvider"

    .line 210
    .line 211
    filled-new-array {v1}, [Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v1

    .line 215
    invoke-virtual {p0, v1}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 216
    .line 217
    .line 218
    move-result-object p0

    .line 219
    const-string v1, "public native @SharedPtr @Name(\"get<AMSCore::IMescalProvider>\") @NoException(true) MescalProviderImpl getMescalProvider();"

    .line 220
    .line 221
    invoke-virtual {p0, v1}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 222
    .line 223
    .line 224
    const-string p0, "std::shared_ptr<AMSCore::IMescalProvider>"

    .line 225
    .line 226
    filled-new-array {p0}, [Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object p0

    .line 230
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 231
    .line 232
    .line 233
    move-result-object p0

    .line 234
    filled-new-array {v0}, [Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object v1

    .line 238
    invoke-virtual {p0, v1}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 239
    .line 240
    .line 241
    move-result-object p0

    .line 242
    const-string v1, "MescalProviderImpl"

    .line 243
    .line 244
    filled-new-array {v1}, [Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v1

    .line 248
    invoke-virtual {p0, v1}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 249
    .line 250
    .line 251
    const-string p0, "std::shared_ptr<AMSCore::IFairPlayDeviceIdentityProvider>"

    .line 252
    .line 253
    filled-new-array {p0}, [Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object p0

    .line 257
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 258
    .line 259
    .line 260
    move-result-object p0

    .line 261
    filled-new-array {v0}, [Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v1

    .line 265
    invoke-virtual {p0, v1}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 266
    .line 267
    .line 268
    move-result-object p0

    .line 269
    const-string v1, "FairPlayDeviceIdentityProviderImpl"

    .line 270
    .line 271
    filled-new-array {v1}, [Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object v1

    .line 275
    invoke-virtual {p0, v1}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 276
    .line 277
    .line 278
    const-string p0, "std::shared_ptr<AMSCore::IFairPlayCoreProvider>"

    .line 279
    .line 280
    filled-new-array {p0}, [Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object p0

    .line 284
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 285
    .line 286
    .line 287
    move-result-object p0

    .line 288
    filled-new-array {v0}, [Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    move-result-object v0

    .line 292
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 293
    .line 294
    .line 295
    move-result-object p0

    .line 296
    const-string v0, "com.apple.mediaservices.amskit.bindings.FairPlayCoreProviderImpl"

    .line 297
    .line 298
    filled-new-array {v0}, [Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 303
    .line 304
    .line 305
    const-string p0, "AMSCore::Session::get<AMSCore::IMetricsProvider>"

    .line 306
    .line 307
    filled-new-array {p0}, [Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object p0

    .line 311
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 312
    .line 313
    .line 314
    move-result-object p0

    .line 315
    const-string v0, "getMetricsProvider"

    .line 316
    .line 317
    filled-new-array {v0}, [Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    move-result-object v0

    .line 321
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 322
    .line 323
    .line 324
    const-string p0, "AMSCore::Session::get<AMSCore::IMetricsSamplingProvider>"

    .line 325
    .line 326
    filled-new-array {p0}, [Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    move-result-object p0

    .line 330
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 331
    .line 332
    .line 333
    move-result-object p0

    .line 334
    const-string v0, "getMetricsSamplingProvider"

    .line 335
    .line 336
    filled-new-array {v0}, [Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object v0

    .line 340
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 341
    .line 342
    .line 343
    const-string p0, "AMSCore::Session::get<AMSCore::IMetricsIdentifierProvider>"

    .line 344
    .line 345
    filled-new-array {p0}, [Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    move-result-object p0

    .line 349
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 350
    .line 351
    .line 352
    move-result-object p0

    .line 353
    const-string v0, "getMetricsIdentifierProvider"

    .line 354
    .line 355
    filled-new-array {v0}, [Ljava/lang/String;

    .line 356
    .line 357
    .line 358
    move-result-object v0

    .line 359
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 360
    .line 361
    .line 362
    const-string p0, "AMSCore::Session::get<AMSCore::ITFEProvider>"

    .line 363
    .line 364
    filled-new-array {p0}, [Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    move-result-object p0

    .line 368
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 369
    .line 370
    .line 371
    move-result-object p0

    .line 372
    const-string v0, "getITFEProvider"

    .line 373
    .line 374
    filled-new-array {v0}, [Ljava/lang/String;

    .line 375
    .line 376
    .line 377
    move-result-object v0

    .line 378
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 379
    .line 380
    .line 381
    const/16 v11, 0x1fe

    .line 382
    .line 383
    const/4 v12, 0x0

    .line 384
    const-string v2, "AMSCore::Session"

    .line 385
    .line 386
    const/4 v3, 0x0

    .line 387
    const/4 v4, 0x0

    .line 388
    const/4 v5, 0x0

    .line 389
    const/4 v6, 0x0

    .line 390
    const/4 v7, 0x0

    .line 391
    const/4 v8, 0x0

    .line 392
    const/4 v9, 0x0

    .line 393
    const/4 v10, 0x0

    .line 394
    move-object v1, p1

    .line 395
    invoke-static/range {v1 .. v12}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)V

    .line 396
    .line 397
    .line 398
    return-void
.end method

.method public final generateUrlPatternMatcher(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V
    .locals 0

    .line 1
    const-string p0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "AMSCORE_PUBLIC std::ostream &AMSCore::operator<<(std::ostream &os, const AMSCore::URLPatternMatcher::Type &)"

    .line 7
    .line 8
    filled-new-array {p0}, [Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 17
    .line 18
    .line 19
    const-string p0, "AMSCore::URLPatternMatcher::Type"

    .line 20
    .line 21
    filled-new-array {p0}, [Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->enumerate()Lorg/bytedeco/javacpp/tools/Info;

    .line 30
    .line 31
    .line 32
    const-string p0, "Expected<AMSCore::URLPatternMatcher::Type>"

    .line 33
    .line 34
    filled-new-array {p0}, [Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    const-string p1, "@ExpectedEnumAdapter"

    .line 43
    .line 44
    filled-new-array {p1}, [Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    const-string p1, "ExpectedByte"

    .line 53
    .line 54
    filled-new-array {p1}, [Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public map(Lorg/bytedeco/javacpp/tools/InfoMap;)V
    .locals 3

    .line 1
    const-string v0, "infoMap"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;

    .line 7
    .line 8
    new-instance v1, LI/F0;

    .line 9
    .line 10
    const/4 v2, 0x5

    .line 11
    invoke-direct {v1, p0, v2, p1}, LI/F0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;-><init>(Loi/l;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final mediaTokens(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V
    .locals 3

    .line 1
    const-string p0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "AMSCore::MediaTokenProvider"

    .line 7
    .line 8
    filled-new-array {p0}, [Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skipDefaults()Lorg/bytedeco/javacpp/tools/Info;

    .line 17
    .line 18
    .line 19
    const-string p0, "AMSCore::MediaTokenStore"

    .line 20
    .line 21
    filled-new-array {p0}, [Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skipDefaults()Lorg/bytedeco/javacpp/tools/Info;

    .line 30
    .line 31
    .line 32
    const-string p0, "AMSCore::NetworkMediaTokenProvider"

    .line 33
    .line 34
    filled-new-array {p0}, [Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skipDefaults()Lorg/bytedeco/javacpp/tools/Info;

    .line 43
    .line 44
    .line 45
    const-string p0, "std::shared_ptr<AMSCore::MediaTokenProvider>"

    .line 46
    .line 47
    filled-new-array {p0}, [Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    const-string v0, "@SharedPtr"

    .line 56
    .line 57
    filled-new-array {v0}, [Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {p0, v1}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    const-string v1, "MediaTokenProvider"

    .line 66
    .line 67
    filled-new-array {v1}, [Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    invoke-virtual {p0, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 72
    .line 73
    .line 74
    const-string p0, "std::shared_ptr<AMSCore::MediaTokenStore>"

    .line 75
    .line 76
    filled-new-array {p0}, [Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    filled-new-array {v0}, [Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    invoke-virtual {p0, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    const-string v2, "MediaTokenStore"

    .line 93
    .line 94
    filled-new-array {v2}, [Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    invoke-virtual {p0, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 99
    .line 100
    .line 101
    const-string p0, "std::shared_ptr<AMSCore::NetworkMediaTokenProvider>"

    .line 102
    .line 103
    filled-new-array {p0}, [Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    filled-new-array {v0}, [Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    invoke-virtual {p0, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    filled-new-array {v1}, [Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    invoke-virtual {p0, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 124
    .line 125
    .line 126
    const-string p0, "AMSCore::MediaTokenProvider::load"

    .line 127
    .line 128
    filled-new-array {p0}, [Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    const-string v2, "public native @ByVal @NoException(true) MediaTokenTask load(\n    @SharedPtr @ByPtr @ByVal com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor account,\n    @StdMove @ByVal(nullValue = \"AMSCore::MediaTokenProviderOptions::Options{}\")\n    MediaTokenServiceOptions options);\n\npublic native @ByVal @NoException(true) MediaTokenTask load(\n    @SharedPtr @ByPtr @ByVal com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor account);"

    .line 137
    .line 138
    invoke-virtual {p0, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 139
    .line 140
    .line 141
    const-string p0, "AMSCore::NetworkMediaTokenProvider::load"

    .line 142
    .line 143
    filled-new-array {p0}, [Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object p0

    .line 147
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    invoke-virtual {p0, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 152
    .line 153
    .line 154
    const-string p0, "AMSCore::CachedTokenProvider::load"

    .line 155
    .line 156
    filled-new-array {p0}, [Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object p0

    .line 160
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 161
    .line 162
    .line 163
    move-result-object p0

    .line 164
    invoke-virtual {p0, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 165
    .line 166
    .line 167
    const-string p0, "AMSCore::CachedTokenProvider"

    .line 168
    .line 169
    filled-new-array {p0}, [Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object p0

    .line 173
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 174
    .line 175
    .line 176
    move-result-object p0

    .line 177
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skipDefaults()Lorg/bytedeco/javacpp/tools/Info;

    .line 178
    .line 179
    .line 180
    const-string p0, "std::shared_ptr<AMSCore::CachedTokenProvider>"

    .line 181
    .line 182
    filled-new-array {p0}, [Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object p0

    .line 186
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 187
    .line 188
    .line 189
    move-result-object p0

    .line 190
    filled-new-array {v0}, [Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 195
    .line 196
    .line 197
    move-result-object p0

    .line 198
    filled-new-array {v1}, [Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 203
    .line 204
    .line 205
    const-string p0, "AMSCore::MediaTokenProviderOptions::Options"

    .line 206
    .line 207
    filled-new-array {p0}, [Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object p0

    .line 211
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 212
    .line 213
    .line 214
    move-result-object p0

    .line 215
    const-string v0, "MediaTokenServiceOptions"

    .line 216
    .line 217
    filled-new-array {v0}, [Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 222
    .line 223
    .line 224
    const-string p0, "AMSCore::MediaTokenProviderOptions::Options::clone"

    .line 225
    .line 226
    filled-new-array {p0}, [Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object p0

    .line 230
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 231
    .line 232
    .line 233
    move-result-object p0

    .line 234
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 235
    .line 236
    .line 237
    const-string p0, "AMSCore::MediaTokenProviderOptions::OptionsBuilder"

    .line 238
    .line 239
    filled-new-array {p0}, [Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object p0

    .line 243
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 244
    .line 245
    .line 246
    move-result-object p0

    .line 247
    const-string v0, "MediaTokenServiceOptionsBuilder"

    .line 248
    .line 249
    filled-new-array {v0}, [Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object v0

    .line 253
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 254
    .line 255
    .line 256
    const-string p0, "AMSCore::MediaTokenThrottleState"

    .line 257
    .line 258
    filled-new-array {p0}, [Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object p0

    .line 262
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 263
    .line 264
    .line 265
    move-result-object p0

    .line 266
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 267
    .line 268
    .line 269
    const-string p0, "AMSCore::MediaTokenFetchProperties"

    .line 270
    .line 271
    filled-new-array {p0}, [Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object p0

    .line 275
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 276
    .line 277
    .line 278
    move-result-object p0

    .line 279
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 280
    .line 281
    .line 282
    const-string p0, "AMSCore::MediaTokenRefreshProperties"

    .line 283
    .line 284
    filled-new-array {p0}, [Ljava/lang/String;

    .line 285
    .line 286
    .line 287
    move-result-object p0

    .line 288
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 289
    .line 290
    .line 291
    move-result-object p0

    .line 292
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skipDefaults()Lorg/bytedeco/javacpp/tools/Info;

    .line 293
    .line 294
    .line 295
    const-string p0, "std::shared_ptr<AMSCore::BagDataSource>"

    .line 296
    .line 297
    const-string v0, "std::shared_ptr<BagDataSource>"

    .line 298
    .line 299
    filled-new-array {p0, v0}, [Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object p0

    .line 303
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 304
    .line 305
    .line 306
    move-result-object p0

    .line 307
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 308
    .line 309
    .line 310
    const-string p0, "AMSCORE_PUBLIC"

    .line 311
    .line 312
    filled-new-array {p0}, [Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object p0

    .line 316
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 317
    .line 318
    .line 319
    move-result-object p0

    .line 320
    const/4 v0, 0x0

    .line 321
    new-array v1, v0, [Ljava/lang/String;

    .line 322
    .line 323
    invoke-virtual {p0, v1}, Lorg/bytedeco/javacpp/tools/Info;->cppTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 324
    .line 325
    .line 326
    move-result-object p0

    .line 327
    new-array v0, v0, [Ljava/lang/String;

    .line 328
    .line 329
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 330
    .line 331
    .line 332
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/ErrorCodesKt;->errorCodes(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 333
    .line 334
    .line 335
    return-void
.end method

.method public final metricsSamplingProvider(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V
    .locals 14

    .line 1
    const-string v1, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v1, "IMetricsSamplingProvider"

    .line 7
    .line 8
    invoke-static {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/GenerateMetricsKt;->generateProvider(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 9
    .line 10
    .line 11
    new-instance v6, Lcom/apple/mediaservices/amskit/bindings/StorageType$SharedPointer;

    .line 12
    .line 13
    const-string v1, "AMSCore::IMetricsSamplingProvider"

    .line 14
    .line 15
    invoke-direct {v6, v1}, Lcom/apple/mediaservices/amskit/bindings/StorageType$SharedPointer;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string v1, "Expected<std::shared_ptr<AMSCore::IMetricsSamplingProvider> >"

    .line 19
    .line 20
    filled-new-array {v1}, [Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v9

    .line 24
    const/16 v10, 0xd0

    .line 25
    .line 26
    const/4 v11, 0x0

    .line 27
    const-string v1, "std::shared_ptr<AMSCore::IMetricsSamplingProvider>"

    .line 28
    .line 29
    const-string v2, "IMetricsSamplingProvider"

    .line 30
    .line 31
    const-string v3, "IMetricsSamplingProvider"

    .line 32
    .line 33
    const-string v4, "IMetricsSamplingProvider"

    .line 34
    .line 35
    const/4 v5, 0x0

    .line 36
    const/4 v7, 0x0

    .line 37
    const/4 v8, 0x0

    .line 38
    move-object v0, p1

    .line 39
    invoke-static/range {v0 .. v11}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    const-string v1, "AMSCore::ClockProvider"

    .line 43
    .line 44
    filled-new-array {v1}, [Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 53
    .line 54
    .line 55
    const-string v1, "AMSCore::internal::MetricsSamplingProvider"

    .line 56
    .line 57
    filled-new-array {v1}, [Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 66
    .line 67
    .line 68
    const-string v1, "AMSCore::LoadURLMetricsEventConfig"

    .line 69
    .line 70
    filled-new-array {v1}, [Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->purify()Lorg/bytedeco/javacpp/tools/Info;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skipDefaults()Lorg/bytedeco/javacpp/tools/Info;

    .line 83
    .line 84
    .line 85
    const/16 v12, 0x7fc

    .line 86
    .line 87
    const/4 v13, 0x0

    .line 88
    const-string v1, "AMSCore::LoadURLMetricsEventConfig"

    .line 89
    .line 90
    const-string v2, "LoadURLMetricsEventConfig"

    .line 91
    .line 92
    const/4 v3, 0x0

    .line 93
    const/4 v4, 0x0

    .line 94
    const/4 v6, 0x0

    .line 95
    const/4 v8, 0x0

    .line 96
    const/4 v9, 0x0

    .line 97
    const/4 v10, 0x0

    .line 98
    invoke-static/range {v0 .. v13}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeTaskAndExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)Lorg/bytedeco/javacpp/tools/Info;

    .line 99
    .line 100
    .line 101
    const-string v1, "AMSCore::LoadURLMetricsEventConfig::cachedResponseSamplingRate"

    .line 102
    .line 103
    filled-new-array {v1}, [Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 112
    .line 113
    .line 114
    const-string v1, "AMSCore::LoadURLMetricsEventConfig::fromJson"

    .line 115
    .line 116
    filled-new-array {v1}, [Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 125
    .line 126
    .line 127
    const-string v1, "AMSCore::LoadURLMetricsEventConfig::samplingRate"

    .line 128
    .line 129
    filled-new-array {v1}, [Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 138
    .line 139
    .line 140
    const-string v1, "AMSCore::LoadURLMetricsEventConfig::sessionDuration"

    .line 141
    .line 142
    filled-new-array {v1}, [Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 151
    .line 152
    .line 153
    const-string v1, "AMSCore::LoadURLMetricsEventConfig::topic"

    .line 154
    .line 155
    filled-new-array {v1}, [Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 164
    .line 165
    .line 166
    const-string v1, "MetricsEventModifier::EventModifier::Sampling"

    .line 167
    .line 168
    filled-new-array {v1}, [Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 177
    .line 178
    .line 179
    return-void
.end method
