package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\u00020\u0005*\u00020\u0006H\u0014J\f\u0010\u0007\u001a\u00020\u0005*\u00020\u0006H\u0014¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfigLite;", "Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;", "<init>", "()V", "applyModuleGenerators", "", "Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;", "applyExtras", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@org.bytedeco.javacpp.annotation.Properties(global = "com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore", target = "com.apple.mediaservices.amskit.bindings", value = {@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Android/library/src/main/cpp/AMSKit.hpp", "AMSKit/Android/library/src/main/cpp/Anisette/AnisetteV3.hpp", "AMSKit/Android/library/src/main/cpp/Authentication/AndroidAuthContext.hpp", "AMSKit/Android/library/src/main/cpp/Finance/FinanceRequestHandlerWithDefaultAuthContext.hpp", "AMSKit/Core/Accounts/AccountCredential.hpp", "AMSKit/Core/Accounts/AccountProvider.hpp", "AMSKit/Core/Accounts/Authentication/AuthContext.hpp", "AMSKit/Core/Accounts/Authentication/AuthenticateRequest.hpp", "AMSKit/Core/Accounts/Authentication/AuthenticateResult.hpp", "AMSKit/Core/Async Handling/Task.hpp", "AMSKit/Core/Bag/IBag.hpp", "AMSKit/Core/Bag/BagService.hpp", "AMSKit/Core/Bag/BagValue.hpp", "AMSKit/Core/Bag/SynchronousBagPolicy.hpp", "AMSKit/Core/Data Storage/Data.hpp", "AMSKit/Core/Data Storage/JsonEncode.hpp", "AMSKit/Core/Dialog Handling/DialogAction.hpp", "AMSKit/Core/Dialog Handling/DialogRequest.hpp", "AMSKit/Core/Dialog Handling/DialogResult.hpp", "AMSKit/Core/Dialog Handling/DialogTextField.hpp", "AMSKit/Core/Error Handling/Error.hpp", "AMSKit/Core/Error Handling/ErrorCode.hpp", "AMSKit/Core/FairPlay/AnisetteProvider.hpp", "AMSKit/Core/FairPlay/BuiltInAnisetteProvider.hpp", "AMSKit/Core/FairPlay/ExternalAppIntegrityProvider.hpp", "AMSKit/Core/FairPlay/FairPlayDeviceIdentityProvider.hpp", "AMSKit/Core/FairPlay/MescalProvider.hpp", "AMSKit/Core/FairPlay/NativeAnisetteProvider.hpp", "AMSKit/Core/ITFE/ITFEProvider.hpp", "AMSKit/Core/Logging/LoggingProvider.hpp", "AMSKit/Core/Media/MediaArtwork.hpp", "AMSKit/Core/Media/MediaToken.hpp", "AMSKit/Core/Media/MediaTokenFetchProperties.hpp", "AMSKit/Core/Media/MediaTokenProvider.hpp", "AMSKit/Core/Media/MediaTokenProviderOptions.hpp", "AMSKit/Core/Media/MediaTokenStore.hpp", "AMSKit/Core/Media/NetworkMediaTokenProvider.hpp", "AMSKit/Core/Metrics/HTTPTransactionMetrics.hpp", "AMSKit/Core/Metrics/LoadURLMetricsEvent.hpp", "AMSKit/Core/Metrics/LoadURLMetricsEventConfig.hpp", "AMSKit/Core/Metrics/MetricsIdentifierKey.hpp", "AMSKit/Core/Metrics/MetricsIdentifierProvider.hpp", "AMSKit/Core/Metrics/MetricsLoggingEvent.hpp", "AMSKit/Core/Metrics/MetricsProvider.hpp", "AMSKit/Core/Metrics/MetricsSamplingProvider.hpp", "AMSKit/Core/Presentation/PageRequest.hpp", "AMSKit/Core/Presentation/PageRequestResult.hpp", "AMSKit/Core/Purchases/PurchaseResult.hpp", "AMSKit/Core/URL Handling/HTTPConstants.hpp", "AMSKit/Core/URL Handling/HTTPError.hpp", "AMSKit/Core/URL Handling/Request Encoding/EncodeHTTPRequestOptions.hpp", "AMSKit/Core/URL Handling/Request Executing/ExecuteHTTPRequestOptions.hpp", "AMSKit/Core/URL Handling/URLPatternMatcher.hpp", "AMSKit/Core/Utils/Interface.hpp", "AMSKit/Core/Utils/MapUtils.hpp", "AMSKit/Core/Utils/ServiceProvider.hpp", "AMSKit/Core/Utils/Session.hpp", "AMSKit/Core/Finance/FinanceMetricsEvent.hpp", "AMSKit/Core/Media/CachedTokenProvider.hpp"}, includepath = {"../../../../../../.."})})
public class NativeLibraryConfigLite extends com.apple.mediaservices.amskit.bindings.NativeLibraryConfig {
    public NativeLibraryConfigLite() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.NativeLibraryConfig
    public void applyExtras(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r13) {
            r12 = this;
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r13, r1)
            java.lang.String r1 = "AMSCore::AuthContext::fromChannelLink"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r13.Info(r1)
            r1.skip()
            r10 = 510(0x1fe, float:7.15E-43)
            r11 = 0
            java.lang.String r1 = "AMSCore::MediaArtwork"
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r0 = r13
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r10 = 496(0x1f0, float:6.95E-43)
            java.lang.String r1 = "AMSCore::MediaArtwork::Color"
            java.lang.String r2 = "com.apple.mediaservices.amskit.bindings.MediaArtwork.Color"
            java.lang.String r3 = "MediaArtworkColor"
            java.lang.String r4 = "com.apple.mediaservices.amskit.bindings.MediaArtwork.Color"
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.String r1 = "AMSCore::MediaArtwork::Formats"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r13.Info(r1)
            r1.skipDefaults()
            java.lang.String r1 = "AMSCore::MediaArtwork::CropStyles"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r13.Info(r1)
            r1.skipDefaults()
            java.lang.String r1 = "AMSCore::MediaArtwork::ColorKinds"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r13.Info(r1)
            r1.skipDefaults()
            java.lang.String r1 = "std::reference_wrapper<const AMSCore::AnyMap>"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r13.Info(r1)
            java.lang.String r2 = "AnyMapReferenceWrapper"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            r10 = 480(0x1e0, float:6.73E-43)
            java.lang.String r1 = "std::reference_wrapper<const AMSCore::AnyMap>"
            java.lang.String r2 = "AnyMapReferenceWrapper"
            java.lang.String r3 = "AnyMapReferenceWrapper"
            java.lang.String r4 = "AnyMapReferenceWrapper"
            java.lang.String r5 = "ExpectedAnyMapReferenceWrapper"
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.String r1 = "AMSCore::AgeGroupContentPolicy"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r13.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::AgeGroupContentPolicyMediaType"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r13.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::ContentRating"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r13.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::RatingsInfoMediaType"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r13.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::RatingsStorefront"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r13.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::RatingSystem"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r13.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::IdMS::StaticBag"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r0 = r13.Info(r1)
            r0.skip()
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.NativeLibraryConfig
    public void applyModuleGenerators(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r2) {
            r1 = this;
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.generateFPDIProvider(r2)
            r1.generateExternalAppIntegrityProvider(r2)
            r1.generateBagValue(r2)
            r1.mediaTokens(r2)
            com.apple.mediaservices.amskit.bindings.ErrorCodesKt.errorCodes(r2)
            com.apple.mediaservices.amskit.bindings.GenerateMetricsKt.generateMetricsIdentifier(r2)
            com.apple.mediaservices.amskit.bindings.GenerateMetricsKt.generateMetricsProvider(r2)
            r1.metricsSamplingProvider(r2)
            com.apple.mediaservices.amskit.bindings.GenerateNetworkingKt.generateNetworking(r2)
            r1.generateIBag(r2)
            com.apple.mediaservices.amskit.bindings.GenerateDialogHandlingKt.generateDialogHandling(r2)
            r1.generateAuthentication(r2)
            r1.generateSession(r2)
            r1.generateUrlPatternMatcher(r2)
            r1.generateITFEProvider(r2)
            com.apple.mediaservices.amskit.bindings.GenerateLoggerKt.generateLogger(r2)
            return
    }
}
