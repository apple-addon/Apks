.class public Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore;
.super Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewRectEdges;,
        Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ViewAnimation;,
        Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$UserInterfaceStyle;,
        Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Type;,
        Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Status;,
        Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MergeResult;,
        Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MetricsLogLevel;,
        Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AgeGroupContentPolicyMediaType;,
        Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsUseCase;,
        Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$RatingsInfoMediaType;,
        Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Level;,
        Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Environment;,
        Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AgeAssuranceErrorCode;,
        Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ICloudErrorCode;,
        Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$WebContainerErrorCode;,
        Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ChannelLinkErrorCode;,
        Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$PurchaseErrorCode;,
        Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$IdMSErrorCode;,
        Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AppleErrorCode;,
        Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MetricsErrorCode;,
        Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DataErrorCode;,
        Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$CompressionErrorCode;,
        Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;,
        Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$FairPlayErrorCode;,
        Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$JNIErrorCode;,
        Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MediaAPIErrorCode;,
        Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;,
        Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$BagErrorCode;,
        Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AccountsErrorCode;,
        Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;,
        Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$EncodeOptions;,
        Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AgeCategory;,
        Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AccountSaveOption;
    }
.end annotation


# static fields
.field public static final AMSKIT_PACKAGE_ROOT:Ljava/lang/String; = "com/apple/mediaservices/amskit"

.field public static final AMS_COMPILE_TIME_LOG_LEVEL:I = 0x0

.field public static final AMS_LOG_LEVEL_DEBUG:I = 0x1

.field public static final AMS_LOG_LEVEL_ERROR:I = 0x4

.field public static final AMS_LOG_LEVEL_FATAL:I = 0x5

.field public static final AMS_LOG_LEVEL_INFO:I = 0x2

.field public static final AMS_LOG_LEVEL_NONE:I = 0x6

.field public static final AMS_LOG_LEVEL_VERBOSE:I = 0x0

.field public static final AMS_LOG_LEVEL_WARNING:I = 0x3

.field public static final BiometricRatchetStateChanged:B = 0x7t

.field public static final ExternalClient:B = 0x6t

.field public static final OSUpdate:B = 0x3t

.field public static final PasscodeRemoved:B = 0x4t

.field public static final PostSignIn:B = 0x5t

.field public static final PushTokenChange:B = 0x2t

.field public static final Scheduled:B = 0x1t

.field public static final Unknown:B = 0x0t

.field public static final attemptApp:B = 0x1t

.field public static final backgroundUpdate:B = 0x0t

.field public static final buy:B = 0x1t

.field public static final bypassUniversalLink:B = 0x3t

.field public static final center:B = 0x2t

.field public static final connect:I = 0x0

.field public static final coverVertical:B = 0x0t

.field public static final crossDissolve:B = 0x1t

.field public static final defaultPlatformBackground:I = 0x0

.field public static final del:I = 0x1

.field public static final download:B = 0x2t

.field public static final formSheet:B = 0x0t

.field public static final fullScreen:B = 0x1t

.field public static final get:I = 0x2

.field public static final head:I = 0x3

.field public static final inApp:B = 0x3t

.field public static final json:B = 0x1t

.field public static final justified:B = 0x4t

.field public static final left:B = 0x1t

.field public static final natural:B = 0x0t

.field public static final options:I = 0x4

.field public static final patch:I = 0x5

.field public static final percent:B = 0x2t

.field public static final plist:B = 0x3t

.field public static final post:I = 0x6

.field public static final put:I = 0x7

.field public static final raw:B = 0x0t

.field public static final right:B = 0x3t

.field public static final secondarySystemBackground:I = 0x5

.field public static final secondarySystemGroupedBackground:I = 0x6

.field public static final standard:B = 0x0t

.field public static final systemBackground:I = 0x1

.field public static final systemBlue:I = 0x2

.field public static final systemClear:I = 0x3

.field public static final systemGroupedBackground:I = 0x4

.field public static final tertiarySystemBackground:I = 0x7

.field public static final tertiarySystemGroupedBackground:I = 0x8

.field public static final trace:I = 0x8

.field public static final universalLink:B = 0x2t

.field public static final update:B = 0x4t

.field public static final utf8String:B = 0x4t

.field public static final volumeStoreDownload:B = 0x5t


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/Loader;->load()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static native Accept()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native AcceptLanguage()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native AccessibilityChange()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const AMSCore::WebJSEvent*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::WebJSEvents"
    .end annotation
.end method

.method public static native AccountChange()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const AMSCore::WebJSEvent*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::WebJSEvents"
    .end annotation
.end method

.method public static native AccountFlags()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::WebJSAccountParameters"
    .end annotation
.end method

.method public static native AccountFlagsURL()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native AccountFlowURLPatterns()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native AccountImageTTL()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native AccountImageURL()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native Accounts()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const AMSCore::Log::Category*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::Log::Categories"
    .end annotation
.end method

.method public static native Active()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::WebJSAccountParameters"
    .end annotation
.end method

.method public static native AgeAssurance()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const AMSCore::Log::Category*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::Log::Categories"
    .end annotation
.end method

.method public static native AgeGroupContentPolicyVideoURLKey()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native AgeSignalResolutionEnabled()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native AltDSID()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native AndroidErrnoCode()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation
.end method

.method public static native AnisetteAMDDomains()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native AnisetteAMDFinishProvisioning()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native AnisetteAMDMachineSyncURL()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native AnisetteMDDomains()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native AnisetteMDFinishProvisioning()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native AnisetteMDMachineSyncURL()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native AppContext()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native AppleAgeData()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native AppleAgeSignal()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native AppleTimingApp()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native ApsRelayDidFallback()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native Attributes()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MarketingItemProperties"
    .end annotation
.end method

.method public static native AuthenticateBasicURL()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native Authorization()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native BackgroundUpdateProduct()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native Badge()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MarketingItemProperties"
    .end annotation
.end method

.method public static native Bag()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const AMSCore::Log::Category*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::Log::Categories"
    .end annotation
.end method

.method public static native BatchMarketingItemsMediaAPIHost()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native BootstrapUpgradeToken()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native Buy()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MarketingItemActionProperties"
    .end annotation
.end method

.method public static native BuyConfirmed()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const AMSCore::WebJSEvent*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::WebJSEvents"
    .end annotation
.end method

.method public static native BuyParams()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MarketingItemActionProperties"
    .end annotation
.end method

.method public static native BuyProduct()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native BuyProductOverrideAddOn()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native BuyProductOverrideAppSalableBundle()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native BuyProductOverrideApplication()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native BuyProductOverrideBooklet()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native BuyProductOverridePiece()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native BuyProductOverridePlayList()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native BuyProductOverridePublication()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native BuyProductOverridePublicationChapter()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native BuyProductOverrideSeasonPass()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native BuyProductOverrideSoftware()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native BuyProductOverrideSong()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native BuyProductOverrideVideo()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native CacheControl()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native CachePolicy()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native CallToActionLabel()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MarketingItemActionProperties"
    .end annotation
.end method

.method public static native CampaignAttribution()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const AMSCore::Log::Category*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::Log::Categories"
    .end annotation
.end method

.method public static native CampaignEndpointV2()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native CampaignIdentifier()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MarketingItemProperties"
    .end annotation
.end method

.method public static native CampaignIgnoreMarketingQueryParam()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native CampaignOnDeviceCleanupDisabled()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native CampaignQueryParamsGatingServerCall()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native CampaignQueryParamsToBeIgnored()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native CampaignQueryParamsToBeRemoved()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native CarrierLink()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MarketingItemActionProperties"
    .end annotation
.end method

.method public static native ChannelLink()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const AMSCore::Log::Category*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::Log::Categories"
    .end annotation
.end method

.method public static native ClientApplication()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native ClientCorrelationKey()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native CommerceBuyURLs()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native CommerceUIURLPatterns()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys::CommerceUIURLsKeys"
    .end annotation
.end method

.method public static native CommerceUIURLs()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native ContentEncoding()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native ContentType()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native Contents()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MarketingItemProperties"
    .end annotation
.end method

.method public static native Cookie()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native CountryCode()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native Credits()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::WebJSAccountParameters"
    .end annotation
.end method

.method public static native CryptoErrorCode()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation
.end method

.method public static native DSID()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native Data()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const AMSCore::Log::Category*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::Log::Categories"
    .end annotation
.end method

.method public static native DeResFields()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys::MetricsProperty"
    .end annotation
.end method

.method public static native Default()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const AMSCore::Log::Category*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::Log::Categories"
    .end annotation
.end method

.method public static native DeniedEvents()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys::MetricsProperty"
    .end annotation
.end method

.method public static native DeniedFields()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys::MetricsProperty"
    .end annotation
.end method

.method public static native Details()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MarketingItemActionProperties"
    .end annotation
.end method

.method public static native Dialog()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const AMSCore::Log::Category*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::Log::Categories"
    .end annotation
.end method

.method public static native DidAppear()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const AMSCore::WebJSEvent*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::WebJSEvents"
    .end annotation
.end method

.method public static native DidDisappear()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const AMSCore::WebJSEvent*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::WebJSEvents"
    .end annotation
.end method

.method public static native Disabled()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys::MetricsProperty"
    .end annotation
.end method

.method public static native DisclaimerText()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MarketingItemActionProperties"
    .end annotation
.end method

.method public static native Display()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MarketingItemProperties"
    .end annotation
.end method

.method public static native DownloadProduct()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native DynamicUI()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MetricsLoggingSubsystems"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public static native DynamicURLPatterns()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys::CommerceUIURLsKeys"
    .end annotation
.end method

.method public static native Engagement()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MetricsLoggingSubsystems"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public static native EngagementPresented()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation
.end method

.method public static native ErrorDescription()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation
.end method

.method public static native ErrorFailureReason()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation
.end method

.method public static native ErrorStatusCode()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation
.end method

.method public static native ErrorURL()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation
.end method

.method public static native Etag()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native Expires()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native ExternalAppIntegrityHeaders()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native ExternalAppIntegrityPaths()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native FPDI()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MetricsLoggingSubsystems"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public static native FairPlay()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const AMSCore::Log::Category*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::Log::Categories"
    .end annotation
.end method

.method public static native FieldName()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys::MetricsProperty::DeResFieldProperties"
    .end annotation
.end method

.method public static native FinanceErrorCode()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation
.end method

.method public static native FinanceErrorFailureType()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation
.end method

.method public static native FirstName()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::WebJSAccountParameters"
    .end annotation
.end method

.method public static native GSTokenIdentifier()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native GUIDHeaderRegexes()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native GUIDRegexes()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native GUIDSchemes()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native Gzip()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::ContentEncodings"
    .end annotation
.end method

.method public static native HAR()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const AMSCore::Log::Category*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::Log::Categories"
    .end annotation
.end method

.method public static native HTTPResponseBody()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation
.end method

.method public static native HeaderDate()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native ITFE()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const AMSCore::Log::Category*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::Log::Categories"
    .end annotation
.end method

.method public static native IdMSServerProvidedData()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::WebJSAccountParameters"
    .end annotation
.end method

.method public static native IdMSServerResponseMessage()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation
.end method

.method public static native IdMSServerResponseStatusCode()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation
.end method

.method public static native Identifier()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MarketingItemProperties"
    .end annotation
.end method

.method public static native InAppBuy()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native InAppPurchaseOfferName()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MarketingItemActionProperties"
    .end annotation
.end method

.method public static native Info()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MarketingItemActionProperties"
    .end annotation
.end method

.method public static native IsActiveSubscription()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MarketingItemActionProperties"
    .end annotation
.end method

.method public static native IsDefault()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MarketingItemActionProperties"
    .end annotation
.end method

.method public static native IsFamily()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MarketingItemActionProperties"
    .end annotation
.end method

.method public static native IsRecommended()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MarketingItemActionProperties"
    .end annotation
.end method

.method public static native IssuingProcess()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native Json()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::ContentTypes"
    .end annotation
.end method

.method public static native Kind()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MarketingItemActionProperties"
    .end annotation
.end method

.method public static native LanguageTag()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native LastName()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::WebJSAccountParameters"
    .end annotation
.end method

.method public static native Link()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MarketingItemActionProperties"
    .end annotation
.end method

.method public static native LinkParams()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MarketingItemActionProperties"
    .end annotation
.end method

.method public static native LinkURL()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MarketingItemActionProperties"
    .end annotation
.end method

.method public static native Location()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native LogOut()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native Loud()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::AllowedAuthTypeHeaderValues"
    .end annotation
.end method

.method public static native MMeDeviceID()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native Magnitude()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys::MetricsProperty::DeResFieldProperties"
    .end annotation
.end method

.method public static native ManagedAppleID()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::WebJSAccountParameters"
    .end annotation
.end method

.method public static native MappedURLs()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys::CommerceUIURLsKeys"
    .end annotation
.end method

.method public static native MarketingArtwork()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MarketingItemProperties"
    .end annotation
.end method

.method public static native MarketingItemMediaAPIPath()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native MarketingItemMediaAPIRealmMappings()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native MediaAPI()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const AMSCore::Log::Category*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::Log::Categories"
    .end annotation
.end method

.method public static native MediaQueryResultsChange()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const AMSCore::WebJSEvent*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::WebJSEvents"
    .end annotation
.end method

.method public static native MescalSignSAPRequests()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native MescalSignSAPSetUp()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native MescalSignSAPSetUpCertificate()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native MescalSignedActions()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native Metrics()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native MetricsAutoDecorateConfigAccountSpecificField()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native MetricsAutoDecorateConfigDeviceSpecificField()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native MetricsAutoDecorateConfigFieldName()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native MetricsAutoDecorateConfigRotationInterval()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native MetricsAutoDecorateConfigs()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native MetricsAutoDecorateTopics()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native MetricsEventKeysActionType()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "ActionType"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MetricsEventKeys"
    .end annotation
.end method

.method public static native MetricsEventKeysAnonymous()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "Anonymous"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MetricsEventKeys"
    .end annotation
.end method

.method public static native MetricsEventKeysBaseVersion()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "BaseVersion"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MetricsEventKeys"
    .end annotation
.end method

.method public static native MetricsEventKeysBundleIdentifier()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "BundleIdentifier"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MetricsEventKeys"
    .end annotation
.end method

.method public static native MetricsEventKeysBundleVersion()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "BundleVersion"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MetricsEventKeys"
    .end annotation
.end method

.method public static native MetricsEventKeysCanaryIdentifier()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "CanaryIdentifier"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MetricsEventKeys"
    .end annotation
.end method

.method public static native MetricsEventKeysClientBuildType()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "ClientBuildType"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MetricsEventKeys"
    .end annotation
.end method

.method public static native MetricsEventKeysClientIdentifier()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "ClientIdentifier"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MetricsEventKeys"
    .end annotation
.end method

.method public static native MetricsEventKeysEngagementMetrics()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "EngagementMetrics"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MetricsEventKeys"
    .end annotation
.end method

.method public static native MetricsEventKeysHardwareBrand()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "HardwareBrand"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MetricsEventKeys"
    .end annotation
.end method

.method public static native MetricsEventKeysHardwareFamily()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "HardwareFamily"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MetricsEventKeys"
    .end annotation
.end method

.method public static native MetricsEventKeysHardwareModel()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "HardwareModel"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MetricsEventKeys"
    .end annotation
.end method

.method public static native MetricsEventKeysIdentifier()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "Identifier"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MetricsEventKeys"
    .end annotation
.end method

.method public static native MetricsEventKeysOperatingSystemBuildNumber()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "OperatingSystemBuildNumber"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MetricsEventKeys"
    .end annotation
.end method

.method public static native MetricsEventKeysOperatingSystemName()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "OperatingSystemName"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MetricsEventKeys"
    .end annotation
.end method

.method public static native MetricsEventKeysPageContext()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "PageContext"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MetricsEventKeys"
    .end annotation
.end method

.method public static native MetricsEventKeysPageDetails()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "PageDetails"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MetricsEventKeys"
    .end annotation
.end method

.method public static native MetricsEventKeysPageIdentifier()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "PageIdentifier"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MetricsEventKeys"
    .end annotation
.end method

.method public static native MetricsEventKeysPageType()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "PageType"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MetricsEventKeys"
    .end annotation
.end method

.method public static native MetricsEventKeysPageUrl()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "PageUrl"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MetricsEventKeys"
    .end annotation
.end method

.method public static native MetricsEventKeysPlatform()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "Platform"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MetricsEventKeys"
    .end annotation
.end method

.method public static native MetricsEventKeysPlatformVersion()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "PlatformVersion"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MetricsEventKeys"
    .end annotation
.end method

.method public static native MetricsEventKeysStorefrontHeader()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "StorefrontHeader"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MetricsEventKeys"
    .end annotation
.end method

.method public static native MetricsEventKeysTargetIdentifier()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "TargetIdentifier"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MetricsEventKeys"
    .end annotation
.end method

.method public static native MetricsEventKeysTargetType()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "TargetType"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MetricsEventKeys"
    .end annotation
.end method

.method public static native MetricsEventKeysTimePoint()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "TimePoint"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MetricsEventKeys"
    .end annotation
.end method

.method public static native MetricsEventKeysTimezoneOffset()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "TimezoneOffset"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MetricsEventKeys"
    .end annotation
.end method

.method public static native MetricsEventKeysTopic()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "Topic"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MetricsEventKeys"
    .end annotation
.end method

.method public static native MetricsEventKeysType()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "Type"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MetricsEventKeys"
    .end annotation
.end method

.method public static native MetricsEventKeysVersion()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "Version"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MetricsEventKeys"
    .end annotation
.end method

.method public static native MetricsPerformanceCachedResponseSamplingRate()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native MetricsPerformanceLoadURLTopic()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native MetricsPerformanceSamplingRate()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native MetricsPerformanceSessionDuration()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native MetricsURL()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys::MetricsProperty"
    .end annotation
.end method

.method public static native MetricsUnregister()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native Network()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const AMSCore::Log::Category*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::Log::Categories"
    .end annotation
.end method

.method public static native OTPReceived()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const AMSCore::WebJSEvent*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::WebJSEvents"
    .end annotation
.end method

.method public static native OfferName()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MarketingItemActionProperties"
    .end annotation
.end method

.method public static native Offers()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MarketingItemProperties"
    .end annotation
.end method

.method public static native OperatingSystemBuildVersion()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MetricsEventKeys"
    .end annotation
.end method

.method public static native Percent()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::ContentTypes"
    .end annotation
.end method

.method public static native Placement()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MarketingItemProperties"
    .end annotation
.end method

.method public static native Plist()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::ContentTypes"
    .end annotation
.end method

.method public static native PostFrequency()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys::MetricsProperty"
    .end annotation
.end method

.method public static native PriceDifferenceForDisplay()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MarketingItemActionProperties"
    .end annotation
.end method

.method public static native PriceForDisplay()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MarketingItemActionProperties"
    .end annotation
.end method

.method public static native Privacy()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const AMSCore::Log::Category*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::Log::Categories"
    .end annotation
.end method

.method public static native PrivacyAcknowledgementURL()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native ProductCode()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MarketingItemActionProperties"
    .end annotation
.end method

.method public static native Purchase()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const AMSCore::Log::Category*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::Log::Categories"
    .end annotation
.end method

.method public static native Push()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const AMSCore::Log::Category*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::Log::Categories"
    .end annotation
.end method

.method public static native Ratings()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const AMSCore::Log::Category*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::Log::Categories"
    .end annotation
.end method

.method public static native RatingsProviderAppsAllURLKey()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native RatingsProviderAppsURLKey()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native RatingsProviderBooksAllURLKey()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native RatingsProviderBooksURLKey()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native RatingsProviderMediaAllURLKey()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native RatingsProviderMediaURLKey()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native RatingsProviderMusicAllURLKey()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native RatingsProviderMusicURLKey()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native RatingsProviderPodcastsAllURLKey()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native RatingsProviderPodcastsURLKey()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native RatingsProviderVideoAllURLKey()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native RatingsProviderVideoURLKey()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native Relationships()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MarketingItemProperties"
    .end annotation
.end method

.method public static native RequestStorefront()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native RequestingProcess()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native ReviewGating()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const AMSCore::Log::Category*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::Log::Categories"
    .end annotation
.end method

.method public static native ReviewGatingEnabled()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native ReviewGatingGatingGroups()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native ReviewGatingGatingGroupsBundleIds()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native ReviewGatingGatingGroupsMinPromptInterval()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native ReviewGatingPromptInterval()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native ReviewGatingSessionCount()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native ReviewGatingSessionInterval()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native RouteResolve()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const AMSCore::WebJSEvent*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::WebJSEvents"
    .end annotation
.end method

.method public static native SafariCallback()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const AMSCore::WebJSEvent*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::WebJSEvents"
    .end annotation
.end method

.method public static native SafeAreaInsetsDidChange()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const AMSCore::WebJSEvent*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::WebJSEvents"
    .end annotation
.end method

.method public static native SamplingDuration()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys::MetricsProperty"
    .end annotation
.end method

.method public static native SamplingPercentage()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys::MetricsProperty"
    .end annotation
.end method

.method public static native Scheduling()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const AMSCore::Log::Category*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::Log::Categories"
    .end annotation
.end method

.method public static native SecondaryDeviceCreate()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native SecondaryDeviceStatus()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native SendDisabled()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys::MetricsProperty"
    .end annotation
.end method

.method public static native ServerErrorCode()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation
.end method

.method public static native ServiceTitle()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MarketingItemActionProperties"
    .end annotation
.end method

.method public static native ServiceType()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MarketingItemProperties"
    .end annotation
.end method

.method public static native ServiceTypes()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MarketingItemActionProperties"
    .end annotation
.end method

.method public static native ServiceTypesUsingGetUpsellAPI()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native SetCookie()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native SetStorefront()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native SignificantDigits()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys::MetricsProperty::DeResFieldProperties"
    .end annotation
.end method

.method public static native Silent()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::AllowedAuthTypeHeaderValues"
    .end annotation
.end method

.method public static native Storefront()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native StorefrontSuffix()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native SubscriptionChanged()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const AMSCore::WebJSEvent*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::WebJSEvents"
    .end annotation
.end method

.method public static native Subsystem()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::Log"
    .end annotation
.end method

.method public static native Subtitle()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MarketingItemProperties"
    .end annotation
.end method

.method public static native SuccessAction()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MarketingItemActionProperties"
    .end annotation
.end method

.method public static native TelephonyChange()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const AMSCore::WebJSEvent*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::WebJSEvents"
    .end annotation
.end method

.method public static native Template()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MarketingItemProperties"
    .end annotation
.end method

.method public static native TemplateParameters()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MarketingItemProperties"
    .end annotation
.end method

.method public static native Timestamp()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native TimezoneOffset()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native Title()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MarketingItemProperties"
    .end annotation
.end method

.method public static native TokenBackoffInterval()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native TokenBackoffMax()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native TokenRefreshPercentage()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native TokenRefreshTime()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native TokenServiceEnabled()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native Topic()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys::MetricsUnregisterProperty"
    .end annotation
.end method

.method public static native TrustedDomains()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native Type()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MarketingItemProperties"
    .end annotation
.end method

.method public static native UTF8String()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::ContentTypes"
    .end annotation
.end method

.method public static native UpdateProduct()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native UserAgent()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native Username()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::WebJSAccountParameters"
    .end annotation
.end method

.method public static native ValueProposition()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::MarketingItemActionProperties"
    .end annotation
.end method

.method public static native VideoAuthorizationDenied()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const AMSCore::WebJSEvent*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::WebJSEvents"
    .end annotation
.end method

.method public static native ViewIndexNotFound()J
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const AMSCore::ViewIndex"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation
.end method

.method public static native VolumeStoreDownloadProduct()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native WT()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native WebAccountSummary()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native WebAuth()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys"
    .end annotation
.end method

.method public static native WebContainer()Lcom/apple/mediaservices/amskit/bindings/StringView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const AMSCore::Log::Category*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::Log::Categories"
    .end annotation
.end method

.method public static native WebURLPatterns()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::BagKeys::CommerceUIURLsKeys"
    .end annotation
.end method

.method public static native XAppleAMD()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XAppleAMDAction()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XAppleAMDData()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XAppleAMDM()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XAppleActionSignature()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XAppleAllowAuthTypes()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XAppleAlternateId()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XAppleApplicationSite()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XAppleAuthServices()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XAppleClientAppVerification()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XAppleDSID()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XAppleFPDISignature()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XAppleGSToken()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XAppleHBToken()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XAppleIAppProvidedContext()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XAppleIAppleID()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XAppleICK()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XAppleICKGen()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XAppleIClientBundleId()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XAppleIDDeviceUdid()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XAppleIMD()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XAppleIMDData()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XAppleIMDM()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XAppleIMDRInfo()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XAppleIProxiedBundleId()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XAppleIStableId()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XAppleIdMSInternal()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XAppleIdentityToken()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XAppleIgnoreAccountConversion()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XAppleInvokeAuth()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XAppleJETT()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XAppleMD()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XAppleMDAction()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XAppleMDData()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XAppleMDM()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XAppleOriginalURL()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XApplePEToken()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XAppleRedirectURL()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XAppleSBackoff()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XAppleSBackoffServerInfo()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XAppleSetCookie()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XAppleSetUserCookie()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XAppleUserAgent()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XAppleVersionNumber()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XCache()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XGuid()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XMMeClientInfo()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XMmeDeviceId()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XPlist()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::ContentTypes"
    .end annotation
.end method

.method public static native XToken()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native XXDC()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native createEmptyIdMSBagService(Lcom/apple/mediaservices/amskit/bindings/Session;)Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/Session;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::IdMS"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method

.method public static native createEmptyIdMSBagService(Lcom/apple/mediaservices/amskit/bindings/Session;B)Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/Session;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p1    # B
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::IdMS::Environment"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::IdMS"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method

.method public static native createFakeIdMSBagService(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/StringStringMap;)Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/Session;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/StringStringMap;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::IdMS"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method

.method public static native createFakeIdMSBagService(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/StringStringMap;B)Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/Session;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/StringStringMap;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # B
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::IdMS::Environment"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::IdMS"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method

.method public static native createIdMSBagService(Lcom/apple/mediaservices/amskit/bindings/Session;)Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/Session;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::IdMS"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method

.method public static native createIdMSBagService(Lcom/apple/mediaservices/amskit/bindings/Session;B)Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/Session;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p1    # B
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::IdMS::Environment"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::IdMS"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method

.method public static native defaultUrlMetricsConfig()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEventConfig;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::IdMS"
    .end annotation
.end method

.method public static native encode(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;)Lcom/apple/mediaservices/amskit/bindings/DataBuffer;
    .param p0    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::JsonData"
    .end annotation
.end method

.method public static native encode(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;B)Lcom/apple/mediaservices/amskit/bindings/DataBuffer;
    .param p0    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p1    # B
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::JsonData::EncodeOptions"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::JsonData"
    .end annotation
.end method

.method public static native encode(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)Lcom/apple/mediaservices/amskit/bindings/DataBuffer;
    .param p0    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::JsonData"
    .end annotation
.end method

.method public static native encode(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;B)Lcom/apple/mediaservices/amskit/bindings/DataBuffer;
    .param p0    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p1    # B
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::JsonData::EncodeOptions"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::JsonData"
    .end annotation
.end method

.method public static native encode(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;)Lcom/apple/mediaservices/amskit/bindings/DataBuffer;
    .param p0    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::JsonData"
    .end annotation
.end method

.method public static native encode(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;B)Lcom/apple/mediaservices/amskit/bindings/DataBuffer;
    .param p0    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p1    # B
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::JsonData::EncodeOptions"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::JsonData"
    .end annotation
.end method

.method public static native encode(Lorg/bytedeco/javacpp/Pointer;B)Lorg/bytedeco/javacpp/Pointer;
    .param p0    # Lorg/bytedeco/javacpp/Pointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::ostream*"
            }
        .end annotation
    .end param
    .param p1    # B
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::AgeGroupContentPolicyMediaType"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "std::ostream*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::JsonData"
    .end annotation
.end method

.method public static native encode(Lorg/bytedeco/javacpp/Pointer;Lcom/apple/mediaservices/amskit/bindings/AMSURL;)Lorg/bytedeco/javacpp/Pointer;
    .param p0    # Lorg/bytedeco/javacpp/Pointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::ostream*"
            }
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/AMSURL;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "std::ostream*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::JsonData"
    .end annotation
.end method

.method public static native encode(Lorg/bytedeco/javacpp/Pointer;Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicy;)Lorg/bytedeco/javacpp/Pointer;
    .param p0    # Lorg/bytedeco/javacpp/Pointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::ostream*"
            }
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicy;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "std::ostream*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::JsonData"
    .end annotation
.end method

.method public static native encode(Lorg/bytedeco/javacpp/Pointer;Lcom/apple/mediaservices/amskit/bindings/ContentRating;)Lorg/bytedeco/javacpp/Pointer;
    .param p0    # Lorg/bytedeco/javacpp/Pointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::ostream*"
            }
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/ContentRating;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "std::ostream*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::JsonData"
    .end annotation
.end method

.method public static native encode(Lorg/bytedeco/javacpp/Pointer;Lcom/apple/mediaservices/amskit/bindings/Error;)Lorg/bytedeco/javacpp/Pointer;
    .param p0    # Lorg/bytedeco/javacpp/Pointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::ostream*"
            }
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Error;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "std::ostream*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::JsonData"
    .end annotation
.end method

.method public static native encode(Lorg/bytedeco/javacpp/Pointer;Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;)Lorg/bytedeco/javacpp/Pointer;
    .param p0    # Lorg/bytedeco/javacpp/Pointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::ostream*"
            }
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/ExecuteHTTPRequestBindings$Options;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "std::ostream*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::JsonData"
    .end annotation
.end method

.method public static native encode(Lorg/bytedeco/javacpp/Pointer;Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;)Lorg/bytedeco/javacpp/Pointer;
    .param p0    # Lorg/bytedeco/javacpp/Pointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::ostream*"
            }
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "std::ostream*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::JsonData"
    .end annotation
.end method

.method public static native encode(Lorg/bytedeco/javacpp/Pointer;Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;)Lorg/bytedeco/javacpp/Pointer;
    .param p0    # Lorg/bytedeco/javacpp/Pointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::ostream*"
            }
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/HTTPResponse;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "std::ostream*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::JsonData"
    .end annotation
.end method

.method public static native encode(Lorg/bytedeco/javacpp/Pointer;Lcom/apple/mediaservices/amskit/bindings/IdMSStaticBag;)Lorg/bytedeco/javacpp/Pointer;
    .param p0    # Lorg/bytedeco/javacpp/Pointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::ostream*"
            }
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/IdMSStaticBag;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "std::ostream*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::JsonData"
    .end annotation
.end method

.method public static native encode(Lorg/bytedeco/javacpp/Pointer;Lcom/apple/mediaservices/amskit/bindings/RatingSystem;)Lorg/bytedeco/javacpp/Pointer;
    .param p0    # Lorg/bytedeco/javacpp/Pointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::ostream*"
            }
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/RatingSystem;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "std::ostream*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::JsonData"
    .end annotation
.end method

.method public static native encode(Lorg/bytedeco/javacpp/Pointer;Lcom/apple/mediaservices/amskit/bindings/RatingsStorefront;)Lorg/bytedeco/javacpp/Pointer;
    .param p0    # Lorg/bytedeco/javacpp/Pointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::ostream*"
            }
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/RatingsStorefront;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "std::ostream*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::JsonData"
    .end annotation
.end method

.method public static native encode(Lorg/bytedeco/javacpp/Pointer;Lcom/apple/mediaservices/amskit/bindings/WebClientContext;)Lorg/bytedeco/javacpp/Pointer;
    .param p0    # Lorg/bytedeco/javacpp/Pointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::ostream*"
            }
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/WebClientContext;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "std::ostream*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::JsonData"
    .end annotation
.end method

.method public static native encode(Lorg/bytedeco/javacpp/Pointer;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;)Lorg/bytedeco/javacpp/Pointer;
    .param p0    # Lorg/bytedeco/javacpp/Pointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::ostream*"
            }
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "std::ostream*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::JsonData"
    .end annotation
.end method

.method public static native encode(Lorg/bytedeco/javacpp/Pointer;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)Lorg/bytedeco/javacpp/Pointer;
    .param p0    # Lorg/bytedeco/javacpp/Pointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::ostream*"
            }
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "std::ostream*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::JsonData"
    .end annotation
.end method

.method public static native encode(Lorg/bytedeco/javacpp/Pointer;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;)Lorg/bytedeco/javacpp/Pointer;
    .param p0    # Lorg/bytedeco/javacpp/Pointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::ostream*"
            }
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "std::ostream*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::JsonData"
    .end annotation
.end method

.method public static native equals(Lcom/apple/mediaservices/amskit/bindings/AccountChangedMetadata;Lcom/apple/mediaservices/amskit/bindings/AccountChangedMetadata;)Z
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/AccountChangedMetadata;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/AccountChangedMetadata;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "bool"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator =="
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation
.end method

.method public static native equals(Lcom/apple/mediaservices/amskit/bindings/Error;Lcom/apple/mediaservices/amskit/bindings/Error;)Z
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/Error;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Error;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "bool"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator =="
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation
.end method

.method public static native getEncodeOptions(Lorg/bytedeco/javacpp/Pointer;)B
    .param p0    # Lorg/bytedeco/javacpp/Pointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::ostream*"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "AMSCore::JsonData::EncodeOptions"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::JsonData"
    .end annotation
.end method

.method public static native getHTTPParameterAction()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public static native getHTTPParameterAppleAccount()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public static native getHTTPParameterCacheBuster()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public static native getHTTPParameterCreateSession()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public static native getHTTPParameterDSID()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public static native getHTTPParameterDeviceGUID()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public static native getHTTPParameterPassword()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public static native getHTTPParameterRememberMyPassword()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public static native getHTTPParameterURL()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public static native getHTTPParameterUsername()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public static native getIHandlerAsFinanceHandler(Lcom/apple/mediaservices/amskit/network/IHandlerAdaptor;)Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;
    .param p0    # Lcom/apple/mediaservices/amskit/network/IHandlerAdaptor;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method

.method public static native iCloudDSID()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "const char*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HTTPHeaders"
    .end annotation
.end method

.method public static native logCurrentException()V
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation
.end method

.method public static native makeAnisetteV3Provider(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/fairplay/NativeAnisetteProviderAdaptor;)V
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/Session;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/fairplay/NativeAnisetteProviderAdaptor;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation
.end method

.method public static native makeBuyAction(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;Lcom/apple/mediaservices/amskit/bindings/WebClientContext;)Lcom/apple/mediaservices/amskit/bindings/ExpectedIWebAction;
    .param p0    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/WebClientContext;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "std::shared_ptr<AMSCore::WebClientContext>"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "make"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::WebActions::Buy"
    .end annotation
.end method

.method public static native makeDlopenNativeFairPlayDeviceIdentityProvider(Lcom/apple/mediaservices/amskit/bindings/Session;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/ExpectedIFairPlayDeviceIdentityProvider;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/Session;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation
.end method

.method public static native makeDlopenNativeFairPlayDeviceIdentityProvider(Lcom/apple/mediaservices/amskit/bindings/Session;Lorg/bytedeco/javacpp/BytePointer;)Lcom/apple/mediaservices/amskit/bindings/ExpectedIFairPlayDeviceIdentityProvider;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/Session;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p1    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation
.end method

.method public static native map(Lcom/apple/mediaservices/amskit/bindings/AMSURL;Lcom/apple/mediaservices/amskit/bindings/IBag;)Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSURL;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/AMSURL;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/IBag;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::URLPatternMatcher"
    .end annotation
.end method

.method public static native match(Lcom/apple/mediaservices/amskit/bindings/AMSURL;Lcom/apple/mediaservices/amskit/bindings/IBag;)Lcom/apple/mediaservices/amskit/bindings/ExpectedByte;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/AMSURL;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/IBag;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
    .annotation runtime Lcom/apple/mediaservices/amskit/bindings/ExpectedEnumAdapter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::URLPatternMatcher"
    .end annotation
.end method

.method public static native notEquals(Lcom/apple/mediaservices/amskit/bindings/Error;Lcom/apple/mediaservices/amskit/bindings/Error;)Z
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/Error;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Error;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "bool"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator !="
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation
.end method

.method public static native parseBuyParams(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSAnyMapImpl;
    .param p0    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "parseBuyParams"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::PurchaseTask"
    .end annotation
.end method

.method public static native perform(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/BagService;Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Lcom/apple/mediaservices/amskit/bindings/AuthenticateResultTask;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/Session;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/BagService;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .param p3    # Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByPtr;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::IdMSBackfillAuthenticationTask"
    .end annotation
.end method

.method public static native perform(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptions;)Lcom/apple/mediaservices/amskit/bindings/AuthenticateResultTask;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/Session;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/CredentialsAuthenticateTaskOptions;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
            value = true
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::CredentialsAuthenticateTask"
    .end annotation
.end method

.method public static native perform(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/ChannelLinkTaskOptions;)Lcom/apple/mediaservices/amskit/bindings/ChannelLinkResultTask;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/Session;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/ChannelLinkTaskOptions;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::ChannelLinkTask"
    .end annotation
.end method

.method public static native perform(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/DialogResult;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/Session;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/DialogResult;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "const AMSCore::IBundleInfo*"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::HandleDialogResultTask"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdMove;
    .end annotation
.end method

.method public static native perform(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;B)Lcom/apple/mediaservices/amskit/bindings/UnitTask;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/Session;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByPtr;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .param p3    # B
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::IdMS::HeartbeatTask::LivenessReason"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::IdMS::HeartbeatTask"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdMove;
    .end annotation
.end method

.method public static native performCheckAgeMismatchTask(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/BagService;Lcom/apple/mediaservices/amskit/network/IHandlerAdaptor;Lcom/apple/mediaservices/amskit/bindings/ExternalAgeSignalsOptional;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/Session;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByPtr;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/BagService;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p3    # Lcom/apple/mediaservices/amskit/network/IHandlerAdaptor;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByPtr;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "std::shared_ptr<AMSCore::ExecuteHTTPRequestTask::IHandler>"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
            value = "AMSCore::ExecuteHTTPRequestTask::IHandler"
        .end annotation
    .end param
    .param p4    # Lcom/apple/mediaservices/amskit/bindings/ExternalAgeSignalsOptional;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "perform"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::CheckAgeMismatchTask"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdMove;
        value = "AMSCore::Task<>"
    .end annotation
.end method

.method public static native performGetAgeSignalsTask(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/BagService;Lcom/apple/mediaservices/amskit/bindings/ExternalAgeSignalsOptional;)Lcom/apple/mediaservices/amskit/bindings/AgeSignalsOptionalTask;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/Session;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByPtr;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/BagService;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p3    # Lcom/apple/mediaservices/amskit/bindings/ExternalAgeSignalsOptional;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "perform"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::GetAgeSignalsTask"
    .end annotation
.end method

.method public static native performICloudAuthentication(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;Lcom/apple/mediaservices/amskit/bindings/AMSURL;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/HTTPResponseTask;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/Session;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/AMSURL;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation
.end method

.method public static native performICloudAuthentication(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;Lcom/apple/mediaservices/amskit/bindings/AMSURL;Lorg/bytedeco/javacpp/BytePointer;)Lcom/apple/mediaservices/amskit/bindings/HTTPResponseTask;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/Session;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/AMSURL;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p3    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation
.end method

.method public static native performPurchaseTask(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;)Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskResultTask;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/Session;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
            value = true
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "perform"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::PurchaseTask"
    .end annotation
.end method

.method public static native performScheduled(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Lcom/apple/mediaservices/amskit/bindings/TimePointTask;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/Session;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByPtr;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::IdMS::HeartbeatTask"
    .end annotation
.end method

.method public static native performScheduled(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;ZLcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)Lcom/apple/mediaservices/amskit/bindings/TimePointTask;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/Session;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByPtr;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .param p3    # Z
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "bool"
            }
        .end annotation
    .end param
    .param p4    # Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
            nullValue = "AMSCore::TimePoint(AMSCore::Clock::now())"
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::IdMS::HeartbeatTask"
    .end annotation
.end method

.method public static native performSignOut(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/bindings/BagService;Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/Session;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/BagService;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/IdMSBagService;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .param p3    # Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByPtr;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::SignOutTask"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdMove;
    .end annotation
.end method

.method public static native setRedaction(Lorg/bytedeco/javacpp/Pointer;)Lorg/bytedeco/javacpp/Pointer;
    .param p0    # Lorg/bytedeco/javacpp/Pointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::ostream*"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "std::ostream*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::Log"
    .end annotation
.end method

.method public static native setRedaction(Lorg/bytedeco/javacpp/Pointer;Z)Lorg/bytedeco/javacpp/Pointer;
    .param p0    # Lorg/bytedeco/javacpp/Pointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::ostream*"
            }
        .end annotation
    .end param
    .param p1    # Z
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "bool"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "std::ostream*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::Log"
    .end annotation
.end method

.method public static native shiftLeft(Lorg/bytedeco/javacpp/Pointer;B)Lorg/bytedeco/javacpp/Pointer;
    .param p0    # Lorg/bytedeco/javacpp/Pointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::ostream*"
            }
        .end annotation
    .end param
    .param p1    # B
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::IData::Encoding"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "std::ostream*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator <<"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::IData"
    .end annotation
.end method

.method public static native shiftLeft(Lorg/bytedeco/javacpp/Pointer;I)Lorg/bytedeco/javacpp/Pointer;
    .param p0    # Lorg/bytedeco/javacpp/Pointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::ostream*"
            }
        .end annotation
    .end param
    .param p1    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::INativeAnisetteProvider::AnisetteType"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "std::ostream*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator <<"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation
.end method

.method public static native shiftLeft(Lorg/bytedeco/javacpp/Pointer;Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicy;)Lorg/bytedeco/javacpp/Pointer;
    .param p0    # Lorg/bytedeco/javacpp/Pointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::ostream*"
            }
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicy;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "std::ostream*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator <<"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation
.end method

.method public static native shiftLeft(Lorg/bytedeco/javacpp/Pointer;Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Status;)Lorg/bytedeco/javacpp/Pointer;
    .param p0    # Lorg/bytedeco/javacpp/Pointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::ostream*"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "std::ostream*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator <<"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::AcceptPrivacyTask"
    .end annotation
.end method

.method public static native shiftLeft(Lorg/bytedeco/javacpp/Pointer;Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$Type;)Lorg/bytedeco/javacpp/Pointer;
    .param p0    # Lorg/bytedeco/javacpp/Pointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::ostream*"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "std::ostream*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator <<"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation
.end method

.method public static native shiftLeft(Lorg/bytedeco/javacpp/Pointer;Lcom/apple/mediaservices/amskit/bindings/BagService;)Lorg/bytedeco/javacpp/Pointer;
    .param p0    # Lorg/bytedeco/javacpp/Pointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::ostream*"
            }
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/BagService;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "std::ostream*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator <<"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation
.end method

.method public static native shiftLeft(Lorg/bytedeco/javacpp/Pointer;Lcom/apple/mediaservices/amskit/bindings/ContentRating;)Lorg/bytedeco/javacpp/Pointer;
    .param p0    # Lorg/bytedeco/javacpp/Pointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::ostream*"
            }
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/ContentRating;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "std::ostream*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator <<"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation
.end method

.method public static native shiftLeft(Lorg/bytedeco/javacpp/Pointer;Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$OTPResponse;)Lorg/bytedeco/javacpp/Pointer;
    .param p0    # Lorg/bytedeco/javacpp/Pointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::ostream*"
            }
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$OTPResponse;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "std::ostream*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator <<"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation
.end method

.method public static native shiftLeft(Lorg/bytedeco/javacpp/Pointer;Lcom/apple/mediaservices/amskit/bindings/MarketingItem;)Lorg/bytedeco/javacpp/Pointer;
    .param p0    # Lorg/bytedeco/javacpp/Pointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::ostream*"
            }
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/MarketingItem;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "std::ostream*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator <<"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation
.end method

.method public static native shiftLeft(Lorg/bytedeco/javacpp/Pointer;Lcom/apple/mediaservices/amskit/bindings/RatingSystem;)Lorg/bytedeco/javacpp/Pointer;
    .param p0    # Lorg/bytedeco/javacpp/Pointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::ostream*"
            }
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/RatingSystem;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "std::ostream*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator <<"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation
.end method

.method public static native shiftLeft(Lorg/bytedeco/javacpp/Pointer;Lcom/apple/mediaservices/amskit/bindings/RatingsStorefront;)Lorg/bytedeco/javacpp/Pointer;
    .param p0    # Lorg/bytedeco/javacpp/Pointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::ostream*"
            }
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/RatingsStorefront;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "std::ostream*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator <<"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation
.end method

.method public static native shouldRedact()Z
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "bool"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::Log"
    .end annotation
.end method

.method public static native shouldRedact(Lorg/bytedeco/javacpp/Pointer;)Z
    .param p0    # Lorg/bytedeco/javacpp/Pointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::ostream*"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "bool"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::Log"
    .end annotation
.end method

.method public static native toHTTPMethod(Lcom/apple/mediaservices/amskit/bindings/StringView;)I
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/StringView;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "AMSCore::IHTTPMethod"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation
.end method

.method public static native toString(B)Lcom/apple/mediaservices/amskit/bindings/StringView;
    .param p0    # B
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::Log::Level"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation
.end method

.method public static native toString(I)Lorg/bytedeco/javacpp/BytePointer;
    .param p0    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::IMescalProvider::MescalType"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public static native wrapFinanceRequestHandlerWithDefaultAuthContext(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;Lcom/apple/mediaservices/amskit/bindings/AuthContext;)Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/Session;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p1    # Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/AuthContext;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method
