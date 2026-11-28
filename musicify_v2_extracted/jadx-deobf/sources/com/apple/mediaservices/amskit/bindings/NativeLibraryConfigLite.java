package com.apple.mediaservices.amskit.bindings;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\u00020\u0005*\u00020\u0006H\u0014J\f\u0010\u0007\u001a\u00020\u0005*\u00020\u0006H\u0014¨\u0006\b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfigLite;", "Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;", "<init>", "()V", "applyModuleGenerators", "", "Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;", "applyExtras", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@Properties(global = "com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore", target = "com.apple.mediaservices.amskit.bindings", value = {@Platform(include = {"AMSKit/Android/library/src/main/cpp/AMSKit.hpp", "AMSKit/Android/library/src/main/cpp/Anisette/AnisetteV3.hpp", "AMSKit/Android/library/src/main/cpp/Authentication/AndroidAuthContext.hpp", "AMSKit/Android/library/src/main/cpp/Finance/FinanceRequestHandlerWithDefaultAuthContext.hpp", "AMSKit/Core/Accounts/AccountCredential.hpp", "AMSKit/Core/Accounts/AccountProvider.hpp", "AMSKit/Core/Accounts/Authentication/AuthContext.hpp", "AMSKit/Core/Accounts/Authentication/AuthenticateRequest.hpp", "AMSKit/Core/Accounts/Authentication/AuthenticateResult.hpp", "AMSKit/Core/Async Handling/Task.hpp", "AMSKit/Core/Bag/IBag.hpp", "AMSKit/Core/Bag/BagService.hpp", "AMSKit/Core/Bag/BagValue.hpp", "AMSKit/Core/Bag/SynchronousBagPolicy.hpp", "AMSKit/Core/Data Storage/Data.hpp", "AMSKit/Core/Data Storage/JsonEncode.hpp", "AMSKit/Core/Dialog Handling/DialogAction.hpp", "AMSKit/Core/Dialog Handling/DialogRequest.hpp", "AMSKit/Core/Dialog Handling/DialogResult.hpp", "AMSKit/Core/Dialog Handling/DialogTextField.hpp", "AMSKit/Core/Error Handling/Error.hpp", "AMSKit/Core/Error Handling/ErrorCode.hpp", "AMSKit/Core/FairPlay/AnisetteProvider.hpp", "AMSKit/Core/FairPlay/BuiltInAnisetteProvider.hpp", "AMSKit/Core/FairPlay/ExternalAppIntegrityProvider.hpp", "AMSKit/Core/FairPlay/FairPlayDeviceIdentityProvider.hpp", "AMSKit/Core/FairPlay/MescalProvider.hpp", "AMSKit/Core/FairPlay/NativeAnisetteProvider.hpp", "AMSKit/Core/ITFE/ITFEProvider.hpp", "AMSKit/Core/Logging/LoggingProvider.hpp", "AMSKit/Core/Media/MediaArtwork.hpp", "AMSKit/Core/Media/MediaToken.hpp", "AMSKit/Core/Media/MediaTokenFetchProperties.hpp", "AMSKit/Core/Media/MediaTokenProvider.hpp", "AMSKit/Core/Media/MediaTokenProviderOptions.hpp", "AMSKit/Core/Media/MediaTokenStore.hpp", "AMSKit/Core/Media/NetworkMediaTokenProvider.hpp", "AMSKit/Core/Metrics/HTTPTransactionMetrics.hpp", "AMSKit/Core/Metrics/LoadURLMetricsEvent.hpp", "AMSKit/Core/Metrics/LoadURLMetricsEventConfig.hpp", "AMSKit/Core/Metrics/MetricsIdentifierKey.hpp", "AMSKit/Core/Metrics/MetricsIdentifierProvider.hpp", "AMSKit/Core/Metrics/MetricsLoggingEvent.hpp", "AMSKit/Core/Metrics/MetricsProvider.hpp", "AMSKit/Core/Metrics/MetricsSamplingProvider.hpp", "AMSKit/Core/Presentation/PageRequest.hpp", "AMSKit/Core/Presentation/PageRequestResult.hpp", "AMSKit/Core/Purchases/PurchaseResult.hpp", "AMSKit/Core/URL Handling/HTTPConstants.hpp", "AMSKit/Core/URL Handling/HTTPError.hpp", "AMSKit/Core/URL Handling/Request Encoding/EncodeHTTPRequestOptions.hpp", "AMSKit/Core/URL Handling/Request Executing/ExecuteHTTPRequestOptions.hpp", "AMSKit/Core/URL Handling/URLPatternMatcher.hpp", "AMSKit/Core/Utils/Interface.hpp", "AMSKit/Core/Utils/MapUtils.hpp", "AMSKit/Core/Utils/ServiceProvider.hpp", "AMSKit/Core/Utils/Session.hpp", "AMSKit/Core/Finance/FinanceMetricsEvent.hpp", "AMSKit/Core/Media/CachedTokenProvider.hpp"}, includepath = {NativeLibraryConfig.REPO_ROOT_DIR})})
public class NativeLibraryConfigLite extends NativeLibraryConfig {
    @Override // com.apple.mediaservices.amskit.bindings.NativeLibraryConfig
    public void applyExtras(CollectInfoMaps collectInfoMaps) {
        C19981l.m26525g(collectInfoMaps, "<this>");
        collectInfoMaps.Info("AMSCore::AuthContext::fromChannelLink").skip();
        GenerateTasksKt.makeExpectedInfo$default(collectInfoMaps, "AMSCore::MediaArtwork", null, null, null, null, null, null, null, null, 510, null);
        GenerateTasksKt.makeExpectedInfo$default(collectInfoMaps, "AMSCore::MediaArtwork::Color", "com.apple.mediaservices.amskit.bindings.MediaArtwork.Color", "MediaArtworkColor", "com.apple.mediaservices.amskit.bindings.MediaArtwork.Color", null, null, null, null, null, 496, null);
        collectInfoMaps.Info("AMSCore::MediaArtwork::Formats").skipDefaults();
        collectInfoMaps.Info("AMSCore::MediaArtwork::CropStyles").skipDefaults();
        collectInfoMaps.Info("AMSCore::MediaArtwork::ColorKinds").skipDefaults();
        collectInfoMaps.Info("std::reference_wrapper<const AMSCore::AnyMap>").pointerTypes("AnyMapReferenceWrapper");
        GenerateTasksKt.makeExpectedInfo$default(collectInfoMaps, "std::reference_wrapper<const AMSCore::AnyMap>", "AnyMapReferenceWrapper", "AnyMapReferenceWrapper", "AnyMapReferenceWrapper", "ExpectedAnyMapReferenceWrapper", null, null, null, null, 480, null);
        collectInfoMaps.Info("AMSCore::AgeGroupContentPolicy").skip();
        collectInfoMaps.Info("AMSCore::AgeGroupContentPolicyMediaType").skip();
        collectInfoMaps.Info("AMSCore::ContentRating").skip();
        collectInfoMaps.Info("AMSCore::RatingsInfoMediaType").skip();
        collectInfoMaps.Info("AMSCore::RatingsStorefront").skip();
        collectInfoMaps.Info("AMSCore::RatingSystem").skip();
        collectInfoMaps.Info("AMSCore::IdMS::StaticBag").skip();
    }

    @Override // com.apple.mediaservices.amskit.bindings.NativeLibraryConfig
    public void applyModuleGenerators(CollectInfoMaps collectInfoMaps) {
        C19981l.m26525g(collectInfoMaps, "<this>");
        generateFPDIProvider(collectInfoMaps);
        generateExternalAppIntegrityProvider(collectInfoMaps);
        generateBagValue(collectInfoMaps);
        mediaTokens(collectInfoMaps);
        ErrorCodesKt.errorCodes(collectInfoMaps);
        GenerateMetricsKt.generateMetricsIdentifier(collectInfoMaps);
        GenerateMetricsKt.generateMetricsProvider(collectInfoMaps);
        metricsSamplingProvider(collectInfoMaps);
        GenerateNetworkingKt.generateNetworking(collectInfoMaps);
        generateIBag(collectInfoMaps);
        GenerateDialogHandlingKt.generateDialogHandling(collectInfoMaps);
        generateAuthentication(collectInfoMaps);
        generateSession(collectInfoMaps);
        generateUrlPatternMatcher(collectInfoMaps);
        generateITFEProvider(collectInfoMaps);
        GenerateLoggerKt.generateLogger(collectInfoMaps);
    }
}
