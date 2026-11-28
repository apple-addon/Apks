.class public Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfigLite;
.super Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0017\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000c\u0010\u0004\u001a\u00020\u0005*\u00020\u0006H\u0014J\u000c\u0010\u0007\u001a\u00020\u0005*\u00020\u0006H\u0014\u00a8\u0006\u0008"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfigLite;",
        "Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;",
        "<init>",
        "()V",
        "applyModuleGenerators",
        "",
        "Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;",
        "applyExtras",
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
                "AMSKit/Android/library/src/main/cpp/Finance/FinanceRequestHandlerWithDefaultAuthContext.hpp",
                "AMSKit/Core/Accounts/AccountCredential.hpp",
                "AMSKit/Core/Accounts/AccountProvider.hpp",
                "AMSKit/Core/Accounts/Authentication/AuthContext.hpp",
                "AMSKit/Core/Accounts/Authentication/AuthenticateRequest.hpp",
                "AMSKit/Core/Accounts/Authentication/AuthenticateResult.hpp",
                "AMSKit/Core/Async Handling/Task.hpp",
                "AMSKit/Core/Bag/IBag.hpp",
                "AMSKit/Core/Bag/BagService.hpp",
                "AMSKit/Core/Bag/BagValue.hpp",
                "AMSKit/Core/Bag/SynchronousBagPolicy.hpp",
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
                "AMSKit/Core/Logging/LoggingProvider.hpp",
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
                "AMSKit/Core/Purchases/PurchaseResult.hpp",
                "AMSKit/Core/URL Handling/HTTPConstants.hpp",
                "AMSKit/Core/URL Handling/HTTPError.hpp",
                "AMSKit/Core/URL Handling/Request Encoding/EncodeHTTPRequestOptions.hpp",
                "AMSKit/Core/URL Handling/Request Executing/ExecuteHTTPRequestOptions.hpp",
                "AMSKit/Core/URL Handling/URLPatternMatcher.hpp",
                "AMSKit/Core/Utils/Interface.hpp",
                "AMSKit/Core/Utils/MapUtils.hpp",
                "AMSKit/Core/Utils/ServiceProvider.hpp",
                "AMSKit/Core/Utils/Session.hpp",
                "AMSKit/Core/Finance/FinanceMetricsEvent.hpp",
                "AMSKit/Core/Media/CachedTokenProvider.hpp"
            }
            includepath = {
                "../../../../../../.."
            }
        .end subannotation
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public applyExtras(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V
    .locals 12

    .line 1
    const-string v1, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v1, "AMSCore::AuthContext::fromChannelLink"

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
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 17
    .line 18
    .line 19
    const/16 v10, 0x1fe

    .line 20
    .line 21
    const/4 v11, 0x0

    .line 22
    const-string v1, "AMSCore::MediaArtwork"

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    const/4 v3, 0x0

    .line 26
    const/4 v4, 0x0

    .line 27
    const/4 v5, 0x0

    .line 28
    const/4 v6, 0x0

    .line 29
    const/4 v7, 0x0

    .line 30
    const/4 v8, 0x0

    .line 31
    const/4 v9, 0x0

    .line 32
    move-object v0, p1

    .line 33
    invoke-static/range {v0 .. v11}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    const/16 v10, 0x1f0

    .line 37
    .line 38
    const-string v1, "AMSCore::MediaArtwork::Color"

    .line 39
    .line 40
    const-string v2, "com.apple.mediaservices.amskit.bindings.MediaArtwork.Color"

    .line 41
    .line 42
    const-string v3, "MediaArtworkColor"

    .line 43
    .line 44
    const-string v4, "com.apple.mediaservices.amskit.bindings.MediaArtwork.Color"

    .line 45
    .line 46
    invoke-static/range {v0 .. v11}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    const-string v1, "AMSCore::MediaArtwork::Formats"

    .line 50
    .line 51
    filled-new-array {v1}, [Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skipDefaults()Lorg/bytedeco/javacpp/tools/Info;

    .line 60
    .line 61
    .line 62
    const-string v1, "AMSCore::MediaArtwork::CropStyles"

    .line 63
    .line 64
    filled-new-array {v1}, [Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skipDefaults()Lorg/bytedeco/javacpp/tools/Info;

    .line 73
    .line 74
    .line 75
    const-string v1, "AMSCore::MediaArtwork::ColorKinds"

    .line 76
    .line 77
    filled-new-array {v1}, [Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skipDefaults()Lorg/bytedeco/javacpp/tools/Info;

    .line 86
    .line 87
    .line 88
    const-string v1, "std::reference_wrapper<const AMSCore::AnyMap>"

    .line 89
    .line 90
    filled-new-array {v1}, [Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    const-string v2, "AnyMapReferenceWrapper"

    .line 99
    .line 100
    filled-new-array {v2}, [Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 105
    .line 106
    .line 107
    const/16 v10, 0x1e0

    .line 108
    .line 109
    const-string v1, "std::reference_wrapper<const AMSCore::AnyMap>"

    .line 110
    .line 111
    const-string v2, "AnyMapReferenceWrapper"

    .line 112
    .line 113
    const-string v3, "AnyMapReferenceWrapper"

    .line 114
    .line 115
    const-string v4, "AnyMapReferenceWrapper"

    .line 116
    .line 117
    const-string v5, "ExpectedAnyMapReferenceWrapper"

    .line 118
    .line 119
    invoke-static/range {v0 .. v11}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    const-string v1, "AMSCore::AgeGroupContentPolicy"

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
    move-result-object v1

    .line 132
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 133
    .line 134
    .line 135
    const-string v1, "AMSCore::AgeGroupContentPolicyMediaType"

    .line 136
    .line 137
    filled-new-array {v1}, [Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 146
    .line 147
    .line 148
    const-string v1, "AMSCore::ContentRating"

    .line 149
    .line 150
    filled-new-array {v1}, [Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 159
    .line 160
    .line 161
    const-string v1, "AMSCore::RatingsInfoMediaType"

    .line 162
    .line 163
    filled-new-array {v1}, [Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v1

    .line 167
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 172
    .line 173
    .line 174
    const-string v1, "AMSCore::RatingsStorefront"

    .line 175
    .line 176
    filled-new-array {v1}, [Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 185
    .line 186
    .line 187
    const-string v1, "AMSCore::RatingSystem"

    .line 188
    .line 189
    filled-new-array {v1}, [Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v1

    .line 193
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 194
    .line 195
    .line 196
    move-result-object v1

    .line 197
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 198
    .line 199
    .line 200
    const-string v1, "AMSCore::IdMS::StaticBag"

    .line 201
    .line 202
    filled-new-array {v1}, [Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    invoke-virtual {p1, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 211
    .line 212
    .line 213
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
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;->generateExternalAppIntegrityProvider(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;->generateBagValue(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;->mediaTokens(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 16
    .line 17
    .line 18
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/ErrorCodesKt;->errorCodes(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 19
    .line 20
    .line 21
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/GenerateMetricsKt;->generateMetricsIdentifier(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 22
    .line 23
    .line 24
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/GenerateMetricsKt;->generateMetricsProvider(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;->metricsSamplingProvider(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 28
    .line 29
    .line 30
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/GenerateNetworkingKt;->generateNetworking(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;->generateIBag(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 34
    .line 35
    .line 36
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/GenerateDialogHandlingKt;->generateDialogHandling(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;->generateAuthentication(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;->generateSession(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;->generateUrlPatternMatcher(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;->generateITFEProvider(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 49
    .line 50
    .line 51
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/GenerateLoggerKt;->generateLogger(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 52
    .line 53
    .line 54
    return-void
.end method
