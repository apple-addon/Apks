package com.apple.mediaservices.amskit.bindings;

import bi.C10076o;
import com.apple.android.music.playback.C13449BR;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.tools.Info;
import org.bytedeco.javacpp.tools.InfoMap;
import org.bytedeco.javacpp.tools.InfoMapper;
import p000A.C0001b;
import p000A.C0002c;
import p170I.C2052F0;
import p195J3.C2462J;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0017\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\f\u0010\b\u001a\u00020\u0005*\u00020\tH\u0014J\f\u0010\n\u001a\u00020\u0005*\u00020\tH\u0014J\f\u0010\u000b\u001a\u00020\u0005*\u00020\tH\u0014J\f\u0010\f\u001a\u00020\u0005*\u00020\tH\u0014J\f\u0010\r\u001a\u00020\u0005*\u00020\tH\u0004J\f\u0010\u000e\u001a\u00020\u0005*\u00020\tH\u0004J\n\u0010\u000f\u001a\u00020\u0005*\u00020\tJ\n\u0010\u0010\u001a\u00020\u0005*\u00020\tJ\f\u0010\u0011\u001a\u00020\u0005*\u00020\tH\u0004J\f\u0010\u0012\u001a\u00020\u0005*\u00020\tH\u0004J\f\u0010\u0013\u001a\u00020\u0005*\u00020\tH\u0002J\f\u0010\u0014\u001a\u00020\u0005*\u00020\tH\u0004J\f\u0010\u0015\u001a\u00020\u0005*\u00020\tH\u0004J\f\u0010\u0016\u001a\u00020\u0005*\u00020\tH\u0004J\f\u0010\u0017\u001a\u00020\u0005*\u00020\tH\u0004J\f\u0010\u0018\u001a\u00020\u0005*\u00020\tH\u0004¨\u0006\u001a"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;", "Lorg/bytedeco/javacpp/tools/InfoMapper;", "<init>", "()V", "map", "", "infoMap", "Lorg/bytedeco/javacpp/tools/InfoMap;", "applyExtras", "Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;", "applyTypeMappings", "applyModuleGenerators", "applyTaskInfos", "generateIBag", "generateBagValue", "mediaTokens", "metricsSamplingProvider", "generateExternalAppIntegrityProvider", "generateFPDIProvider", "generateChannelLinkTask", "generateAuthentication", "generateIdMS", "generateSession", "generateUrlPatternMatcher", "generateITFEProvider", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@Properties(global = "com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore", target = "com.apple.mediaservices.amskit.bindings", value = {@Platform(include = {"AMSKit/Android/library/src/main/cpp/AMSKit.hpp", "AMSKit/Android/library/src/main/cpp/Anisette/AnisetteV3.hpp", "AMSKit/Android/library/src/main/cpp/Authentication/AndroidAuthContext.hpp", "AMSKit/Android/library/src/main/cpp/Finance/FinanceRequestHandlerUtils.hpp", "AMSKit/Android/library/src/main/cpp/Finance/FinanceRequestHandlerWithDefaultAuthContext.hpp", "AMSKit/Android/library/src/main/cpp/IdMSBagUtils.hpp", "AMSKit/Core/Accounts/AccountCredential.hpp", "AMSKit/Core/Accounts/AccountProvider.hpp", "AMSKit/Core/Accounts/Authentication/AuthContext.hpp", "AMSKit/Core/Accounts/SignOutTask.hpp", "AMSKit/Core/Accounts/Authentication/AuthenticateRequest.hpp", "AMSKit/Core/Accounts/Authentication/AuthenticateResult.hpp", "AMSKit/Core/Accounts/Authentication/Commerce/CommerceAuthenticateOptions.hpp", "AMSKit/Core/Accounts/Authentication/Credentials/CredentialsAuthenticateOptions.hpp", "AMSKit/Core/Accounts/Authentication/Credentials/CredentialsAuthenticateTask.hpp", "AMSKit/Core/Accounts/Authentication/IdMSBackfill/IdMSBackfillAuthenticationTask.hpp", "AMSKit/Core/Age Assurance/ExternalAgeSignals.hpp", "AMSKit/Core/Age Assurance/GetAgeSignalsTask.hpp", "AMSKit/Core/Age Assurance/CheckAgeMismatchTask.hpp", "AMSKit/Core/Async Handling/Task.hpp", "AMSKit/Core/Bag/IBag.hpp", "AMSKit/Core/Bag/BagService.hpp", "AMSKit/Core/Bag/BagValue.hpp", "AMSKit/Core/Bag/SynchronousBagPolicy.hpp", "AMSKit/Core/Campaign Attribution/CampaignAttributionTaskOptions.hpp", "AMSKit/Core/ChannelLinking/ChannelLinkParams.hpp", "AMSKit/Core/ChannelLinking/ChannelLinkResult.hpp", "AMSKit/Core/ChannelLinking/ChannelLinkTask.hpp", "AMSKit/Core/ChannelLinking/ChannelLinkTaskOptions.hpp", "AMSKit/Core/Data Storage/Data.hpp", "AMSKit/Core/Data Storage/JsonEncode.hpp", "AMSKit/Core/Dialog Handling/DialogAction.hpp", "AMSKit/Core/Dialog Handling/DialogRequest.hpp", "AMSKit/Core/Dialog Handling/DialogResult.hpp", "AMSKit/Core/Dialog Handling/DialogTextField.hpp", "AMSKit/Core/Error Handling/Error.hpp", "AMSKit/Core/Error Handling/ErrorCode.hpp", "AMSKit/Core/FairPlay/AnisetteProvider.hpp", "AMSKit/Core/FairPlay/BuiltInAnisetteProvider.hpp", "AMSKit/Core/FairPlay/ExternalAppIntegrityProvider.hpp", "AMSKit/Core/FairPlay/FairPlayDeviceIdentityProvider.hpp", "AMSKit/Core/FairPlay/MescalProvider.hpp", "AMSKit/Core/FairPlay/NativeAnisetteProvider.hpp", "AMSKit/Core/ITFE/ITFEProvider.hpp", "AMSKit/Core/ICloud/iCloudAuthenticate.hpp", "AMSKit/Core/IdMS/Bag/BagService.hpp", "AMSKit/Core/IdMS/Bag/StaticBag.hpp", "AMSKit/Core/IdMS/Heartbeat/HeartbeatTask.hpp", "AMSKit/Core/IdMS/Environment.hpp", "AMSKit/Core/Logging/LoggingProvider.hpp", "AMSKit/Core/Marketing/FetchMarketingItemTaskOptions.hpp", "AMSKit/Core/Ratings/RatingsData.hpp", "AMSKit/Core/Ratings/RatingsProviderTask.hpp", "AMSKit/Core/Ratings/AgeGroupContentPolicyData.hpp", "AMSKit/Core/Ratings/AgeGroupContentPolicyOptions.hpp", "AMSKit/Core/Marketing/MarketingItem.hpp", "AMSKit/Core/Marketing/MarketingItemAction.hpp", "AMSKit/Core/Media/MediaArtwork.hpp", "AMSKit/Core/Media/MediaToken.hpp", "AMSKit/Core/Media/MediaTokenFetchProperties.hpp", "AMSKit/Core/Media/MediaTokenProvider.hpp", "AMSKit/Core/Media/MediaTokenProviderOptions.hpp", "AMSKit/Core/Media/MediaTokenStore.hpp", "AMSKit/Core/Media/NetworkMediaTokenProvider.hpp", "AMSKit/Core/Metrics/HTTPTransactionMetrics.hpp", "AMSKit/Core/Metrics/LoadURLMetricsEvent.hpp", "AMSKit/Core/Metrics/LoadURLMetricsEventConfig.hpp", "AMSKit/Core/Metrics/MetricsIdentifierKey.hpp", "AMSKit/Core/Metrics/MetricsIdentifierProvider.hpp", "AMSKit/Core/Metrics/MetricsLoggingEvent.hpp", "AMSKit/Core/Metrics/MetricsProvider.hpp", "AMSKit/Core/Metrics/MetricsSamplingProvider.hpp", "AMSKit/Core/Presentation/PageRequest.hpp", "AMSKit/Core/Presentation/PageRequestResult.hpp", "AMSKit/Core/Privacy/AcceptPrivacyTask.hpp", "AMSKit/Core/Purchases/PurchaseType.hpp", "AMSKit/Core/Purchases/PurchaseHandler.hpp", "AMSKit/Core/Purchases/PurchaseResult.hpp", "AMSKit/Core/Purchases/PurchaseOptions.hpp", "AMSKit/Core/Purchases/PurchaseTask.hpp", "AMSKit/Core/URL Handling/HTTPConstants.hpp", "AMSKit/Core/URL Handling/HTTPError.hpp", "AMSKit/Core/URL Handling/Request Encoding/EncodeHTTPRequestOptions.hpp", "AMSKit/Core/URL Handling/Request Executing/ExecuteHTTPRequestOptions.hpp", "AMSKit/Core/URL Handling/URLPatternMatcher.hpp", "AMSKit/Core/Utils/Interface.hpp", "AMSKit/Core/Utils/MapUtils.hpp", "AMSKit/Core/Utils/ServiceProvider.hpp", "AMSKit/Core/Utils/Session.hpp", "AMSKit/Core/Web Containers/Actions/BuyAction.hpp", "AMSKit/Core/Web Containers/Actions/OpenURLAction.hpp", "AMSKit/Core/Web Containers/Actions/WebActionRegistry.hpp", "AMSKit/Core/Web Containers/Actions/WebActionRunnerHandler.hpp", "AMSKit/Core/Web Containers/ViewControllers/ViewController.hpp", "AMSKit/Core/Web Containers/ViewControllers/WebContainerViewController.hpp", "AMSKit/Core/Web Containers/ViewControllers/WebPagePresenter.hpp", "AMSKit/Core/Web Containers/ViewControllers/WebPageViewController.hpp", "AMSKit/Core/Web Containers/Views/ActivityIndicatorView.hpp", "AMSKit/Core/Web Containers/Views/BarButtonItem.hpp", "AMSKit/Core/Web Containers/Views/Button.hpp", "AMSKit/Core/Web Containers/Views/Control.hpp", "AMSKit/Core/Web Containers/Views/ErrorView.hpp", "AMSKit/Core/Web Containers/Views/Label.hpp", "AMSKit/Core/Web Containers/Views/MessageLoadingView.hpp", "AMSKit/Core/Web Containers/Views/NavigationBar.hpp", "AMSKit/Core/Web Containers/Views/NavigationView.hpp", "AMSKit/Core/Web Containers/Views/SandboxedWebView.hpp", "AMSKit/Core/Web Containers/Views/View.hpp", "AMSKit/Core/Web Containers/Views/ViewAnimation.hpp", "AMSKit/Core/Web Containers/Views/ViewColor.hpp", "AMSKit/Core/Web Containers/Views/ViewUnits.hpp", "AMSKit/Core/Web Containers/Views/WebCameraReaderInfoView.hpp", "AMSKit/Core/Web Containers/Views/WebContainerView.hpp", "AMSKit/Core/Web Containers/Views/WebSnapshotView.hpp", "AMSKit/Core/Web Containers/WebJSRequest.hpp", "AMSKit/Core/Web Containers/WebJSResponse.hpp", "AMSKit/Core/Web Containers/Views/WebView.hpp", "AMSKit/Core/Web Containers/Views/Window.hpp", "AMSKit/Core/Web Containers/Views/WindowScene.hpp", "AMSKit/Core/Web Containers/NavigationItem.hpp", "AMSKit/Core/Web Containers/WebAppearance.hpp", "AMSKit/Core/Web Containers/ViewFactory.hpp", "AMSKit/Core/Web Containers/WebClientContext.hpp", "AMSKit/Core/Web Containers/JSAccountOption.hpp", "AMSKit/Core/Web Containers/Models/WebButtonModel.hpp", "AMSKit/Core/Web Containers/WebHandler.hpp", "AMSKit/Core/Web Containers/ViewControllers/WebViewController.hpp", "AMSKit/Core/Web Containers/ViewControllers/NavigationController.hpp", "AMSKit/Core/Web Containers/WebJSDataProvider.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AdaptorViewController.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidActivityIndicatorView.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidBarButtonItem.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidButton.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidControl.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidErrorView.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidLabel.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidMessageLoadingView.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidNavigationBar.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidNavigationView.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidSandboxedWebHandler.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidSandboxedWebView.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidView.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidViewEvents.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidViewColor.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidViewFactory.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidWebCameraReaderInfoView.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidWebContainerView.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidWebSnapshotView.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidWebView.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidWindow.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidWindowScene.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/Utils.hpp", "AMSKit/Core/Finance/FinanceMetricsEvent.hpp", "AMSKit/Core/Media/CachedTokenProvider.hpp"}, includepath = {NativeLibraryConfig.REPO_ROOT_DIR})})
public class NativeLibraryConfig implements InfoMapper {
    public static final String PACKAGE = "com.apple.mediaservices.amskit";
    public static final String REPO_ROOT_DIR = "../../../../../../..";

    private final void generateChannelLinkTask(CollectInfoMaps collectInfoMaps) {
        collectInfoMaps.Info("std::set<std::string>").pointerTypes("StringSet").define();
        collectInfoMaps.Info("AMSCore::ChannelLinkTask::Options").pointerTypes("ChannelLinkTaskOptions");
        collectInfoMaps.Info("AMSCore::ChannelLinkTask::OptionsBuilder").pointerTypes("ChannelLinkTaskOptionsBuilder");
        GenerateTasksKt.makeExpectedInfo$default(collectInfoMaps, "AMSCore::ChannelLinkTask::ChannelLinkParams", null, null, null, null, null, null, null, null, 510, null);
        GenerateTasksKt.makeTaskAndExpectedInfo$default(collectInfoMaps, "AMSCore::ChannelLinkTask::ChannelLinkResult", null, null, null, null, null, null, true, null, null, null, 1918, null);
        collectInfoMaps.Info("AMSCore::ChannelLinkTask::ChannelLinkResult::StatusCode").enumerate().pointerTypes("byte").annotations("@Cast(\"AMSCore::ChannelLinkTask::ChannelLinkResult::StatusCode\")");
        collectInfoMaps.Info("std::ostream &AMSCore::operator<<(std::ostream &, const AMSCore::ChannelLinkTask::ChannelLinkResult &)").skip();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit map$lambda$1(NativeLibraryConfig nativeLibraryConfig, InfoMap infoMap, CollectInfoMaps CollectInfoMaps) {
        C19981l.m26525g(CollectInfoMaps, "$this$CollectInfoMaps");
        nativeLibraryConfig.applyTypeMappings(CollectInfoMaps);
        nativeLibraryConfig.applyModuleGenerators(CollectInfoMaps);
        nativeLibraryConfig.applyTaskInfos(CollectInfoMaps);
        nativeLibraryConfig.applyExtras(CollectInfoMaps);
        Iterator<T> it = CollectInfoMaps.getInfoList$AMSKit_fullRelease().iterator();
        while (it.hasNext()) {
            infoMap.put((Info) it.next());
        }
        return Unit.f64582a;
    }

    public void applyExtras(CollectInfoMaps collectInfoMaps) {
        C19981l.m26525g(collectInfoMaps, "<this>");
    }

    public void applyModuleGenerators(CollectInfoMaps collectInfoMaps) {
        C19981l.m26525g(collectInfoMaps, "<this>");
        generateFPDIProvider(collectInfoMaps);
        GenerateAgeAssuranceKt.generateAgeAssurance(collectInfoMaps);
        generateExternalAppIntegrityProvider(collectInfoMaps);
        GenerateAcceptPrivacyTaskKt.generateAcceptPrivacyTask(collectInfoMaps);
        generateBagValue(collectInfoMaps);
        mediaTokens(collectInfoMaps);
        ErrorCodesKt.errorCodes(collectInfoMaps);
        GenerateMetricsKt.generateMetricsIdentifier(collectInfoMaps);
        GenerateMetricsKt.generateMetricsProvider(collectInfoMaps);
        metricsSamplingProvider(collectInfoMaps);
        GenerateNetworkingKt.generateNetworking(collectInfoMaps);
        generateIBag(collectInfoMaps);
        generateIdMS(collectInfoMaps);
        GenerateDialogHandlingKt.generateDialogHandling(collectInfoMaps);
        GenerateMarkentingKt.generateMarketing(collectInfoMaps);
        GenerateRatingsKt.generateRatings(collectInfoMaps);
        generateChannelLinkTask(collectInfoMaps);
        GeneratePurchaseTaskKt.generatePurchaseTask(collectInfoMaps);
        generateAuthentication(collectInfoMaps);
        generateSession(collectInfoMaps);
        generateUrlPatternMatcher(collectInfoMaps);
        GenerateWebContainersKt.generateWebContainers(collectInfoMaps);
        generateITFEProvider(collectInfoMaps);
        GenerateLoggerKt.generateLogger(collectInfoMaps);
    }

    public void applyTaskInfos(CollectInfoMaps collectInfoMaps) {
        C19981l.m26525g(collectInfoMaps, "<this>");
        GenerateTasksKt.makeExpectedInfo$default(collectInfoMaps, "std::vector<std::string>", "StringVector", null, null, null, null, null, null, null, 508, null);
        GenerateTasksKt.makeTaskAndExpectedInfo$default(collectInfoMaps, "AMSCore::PageRequestResult", null, null, null, null, null, null, true, null, null, null, 1918, null);
        GenerateTasksKt.makeTaskAndExpectedInfo$default(collectInfoMaps, "AMSCore::DataBuffer", "DataBuffer", null, null, null, null, null, true, null, null, new String[]{"AMSCore::Task<DataBuffer>"}, 892, null);
        GenerateTasksKt.makeTaskAndExpectedInfo$default(collectInfoMaps, "AMSCore::TimePoint", "Chrono.TimePoint", null, null, null, "ExpectedTimePoint", "TimePointTask", false, null, null, null, 1948, null);
        GenerateTasksKt.makeTaskAndExpectedInfo$default(collectInfoMaps, "AMSCore::HTTPResponse", "com.apple.mediaservices.amskit.bindings.HTTPResponse", null, null, null, "ExpectedHTTPResponse", "HTTPResponseTask", false, null, null, new String[]{"AMSCore::Task<HTTPResponse>"}, 924, null);
        GenerateTasksKt.makeTaskAndExpectedInfo$default(collectInfoMaps, "void", "Unit", null, null, null, null, null, true, null, null, null, 1916, null).annotations("@StdMove");
        GenerateTasksKt.makeGuaranteedTaskInfo$default(collectInfoMaps, "void", "Unit", null, null, null, null, true, 60, null).annotations("@StdMove");
        GenerateTasksKt.makeTaskAndExpectedInfo$default(collectInfoMaps, "AMSCore::MediaToken", null, null, null, null, null, null, false, null, null, null, 2046, null);
        GenerateTasksKt.makeTaskAndExpectedInfo$default(collectInfoMaps, "AMSCore::BagService", null, null, null, null, null, null, false, null, null, null, 2046, null);
        GenerateTasksKt.makeTaskAndExpectedInfo$default(collectInfoMaps, "AMSCore::AuthenticateResult", null, null, null, null, null, null, true, null, null, null, 1918, null);
        GenerateTasksKt.makeTaskAndExpectedInfo$default(collectInfoMaps, "AMSCore::AccountIdentity", "com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl", "AccountIdentityImpl", "com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl", null, null, null, false, null, null, null, 2032, null);
        GenerateTasksKt.makeTaskAndExpectedInfo$default(collectInfoMaps, "std::shared_ptr<AMSCore::IBundleInfo>", "com.apple.mediaservices.amskit.bindings.BundleInfoWrapper", "BundleInfoWrapper", "com.apple.mediaservices.amskit.bindings.BundleInfoWrapper", new StorageType.SharedPointer("AMSCore::IBundleInfo"), null, null, false, null, null, null, 2016, null);
        GenerateTasksKt.makeTaskAndExpectedInfo$default(collectInfoMaps, "AMSCore::Any", "com.apple.mediaservices.amskit.datastorage.AMSAnyImpl", "AMSAnyImpl", "com.apple.mediaservices.amskit.datastorage.AMSAnyImpl", null, null, null, true, null, null, null, 1904, null);
        GenerateTasksKt.makeTaskAndExpectedInfo$default(collectInfoMaps, "AMSCore::AnyMap", "com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl", "AMSAnyMapImpl", "com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl", null, null, null, false, null, null, null, 2032, null);
        GenerateTasksKt.makeTaskAndExpectedInfo$default(collectInfoMaps, "AMSCore::AnyVector", "com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl", "AMSAnyVectorImpl", "com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl", null, null, null, false, null, null, null, 2032, null);
        GenerateTasksKt.makeTaskAndExpectedInfo$default(collectInfoMaps, "std::unique_ptr<AMSCore::IMediaAccount>", "com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptorUptr", "MediaAccountAdaptorUptr", "com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptorUptr", new StorageType.UniquePointer("AMSCore::IMediaAccount"), null, null, true, null, null, null, 1888, null);
        GenerateTasksKt.makeTaskAndExpectedInfo$default(collectInfoMaps, "std::shared_ptr<AMSCore::IMediaAccount>", "com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor", "MediaAccountAdaptor", "com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor", new StorageType.SharedPointer("AMSCore::IMediaAccount"), null, null, false, null, null, null, 1888, null);
        GenerateTasksKt.makeTaskAndExpectedInfo$default(collectInfoMaps, "std::shared_ptr<AMSCore::IHTTPCookieProvider>", "com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderImpl", "HTTPCookieProviderImpl", "com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderImpl", new StorageType.SharedPointer("AMSCore::IHTTPCookieProvider"), null, null, true, null, null, null, 1888, null);
        GenerateTasksKt.makeTaskAndExpectedInfo$default(collectInfoMaps, "std::vector<std::unique_ptr<AMSCore::IMediaAccount> >", "IMediaAccountVector", null, null, null, null, null, true, null, null, null, 1916, null);
        GenerateTasksKt.makeExpectedInfo$default(collectInfoMaps, "AMSCore::HTTPTransactionMetrics", "HTTPTransactionMetrics", null, null, null, null, null, null, null, 508, null);
        GenerateTasksKt.makeGuaranteedTaskInfo$default(collectInfoMaps, "AMSCore::MediaTokenRefreshProperties", null, null, null, null, null, false, 126, null);
        GenerateTasksKt.makeTaskAndExpectedInfo$default(collectInfoMaps, "AMSCore::URL", "AMSURL", null, null, null, null, null, false, null, null, null, 2044, null);
        GenerateTasksKt.makeTaskAndExpectedInfo$default(collectInfoMaps, "AMSCore::EncodeHTTPRequestTask::OptionsBuilder", "EncodeHTTPRequestTaskOptionsBuilder", null, null, null, null, null, false, null, null, null, 2044, null);
        GenerateTasksKt.makeTaskAndExpectedInfo$default(collectInfoMaps, "std::vector<std::unique_ptr<AMSCore::HTTPCookie> >", "com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector", "HTTPCookieVector", "com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector", null, null, null, true, null, null, null, 1904, null);
    }

    public void applyTypeMappings(CollectInfoMaps collectInfoMaps) {
        C19981l.m26525g(collectInfoMaps, "<this>");
        collectInfoMaps.Info("std::string").annotations("@StdString", "@androidx.annotation.Nullable").valueTypes("BytePointer", "String").pointerTypes("BytePointer");
        collectInfoMaps.Info("std::map<std::string,std::string>").pointerTypes("StringStringMap").define();
        collectInfoMaps.Info("basic/containers").cppTypes("Expected", "AMSCore::Expected", "AMSCore::Task");
        collectInfoMaps.Info("AMSCore::AccountIdentity", "AccountIdentity").skip().pointerTypes("com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl");
        collectInfoMaps.Info("AMSCore::IMediaAccount", "IMediaAccount").skip().pointerTypes("com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor");
        collectInfoMaps.Info("tokenString()").skip();
        collectInfoMaps.Info("BytePointer tokenString").skip();
        collectInfoMaps.Info("AMSCore::TimePoint", "TimePoint").pointerTypes("Chrono.TimePoint");
        collectInfoMaps.Info("std::optional<AMSCore::TimePoint>", "std::optional<TimePoint>").annotations("@ByVal").valueTypes("Chrono.TimePoint.Optional");
        collectInfoMaps.Info("FloatSec").pointerTypes("Chrono.FloatSec");
        collectInfoMaps.Info("std::chrono::minutes").pointerTypes("Chrono.Minutes");
        collectInfoMaps.Info("std::chrono::milliseconds").pointerTypes("Chrono.Milliseconds");
        collectInfoMaps.Info("std::chrono::seconds").pointerTypes("Chrono.Seconds");
        collectInfoMaps.Info("AMSCORE_PRIVATE_EXPORT").annotations(new String[0]).skip();
        collectInfoMaps.Info("std::shared_ptr<AMSCore::INativeAnisetteProvider>", "std::shared_ptr<INativeAnisetteProvider>").annotations("@SharedPtr").pointerTypes("com.apple.mediaservices.amskit.fairplay.NativeAnisetteProviderAdaptor");
        collectInfoMaps.Info("AMSCore::WebClientContext::getIdMSBag").skip();
        collectInfoMaps.Info("AMSCore::WebClientContext::setIdMSBag").skip();
        collectInfoMaps.Info("AMSCore::BagKeys::auto").cppTypes("String");
        collectInfoMaps.Info("std::ostream &AMSCore::operator<<(std::ostream &, const Bag &)").skip();
        collectInfoMaps.Info("AMSCore::IBundleInfo::BagProfile").skip();
        collectInfoMaps.Info("AMSCore::IBundleInfo", "IBundleInfo").skip().pointerTypes("com.apple.mediaservices.amskit.bindings.BundleInfoWrapper");
        collectInfoMaps.Info("std::shared_ptr<AMSCore::IBundleInfo>").pointerTypes("com.apple.mediaservices.amskit.bindings.BundleInfoWrapper").annotations("@SharedPtr", "@Cast(\"AMSCore::IBundleInfo*\")");
        collectInfoMaps.Info("std::shared_ptr<const AMSCore::IBundleInfo>").pointerTypes("com.apple.mediaservices.amskit.bindings.BundleInfoWrapper").annotations("@SharedPtr", "@Cast(\"const AMSCore::IBundleInfo*\")");
        collectInfoMaps.Info("AMSCore::Clock", "Clock");
        collectInfoMaps.Info("AMSCore::Any", "Any").skip().pointerTypes("com.apple.mediaservices.amskit.datastorage.AMSAnyImpl");
        collectInfoMaps.Info("AMSCore::AnyMap", "AnyMap").skip().pointerTypes("com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl");
        collectInfoMaps.Info("std::shared_ptr<AMSCore::AnyMap>").annotations("@SharedPtr").pointerTypes("com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl.SPtr");
        collectInfoMaps.Info("std::shared_ptr<const AMSCore::AnyMap>", "AMSCore::AnyMapSCPtr").annotations("@SharedPtr", "@Cast(\"const AMSCore::AnyMap*\")").pointerTypes("com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl.SPtr");
        collectInfoMaps.Info("AMSCore::AnyVector", "AnyVector").skip().pointerTypes("com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl");
        collectInfoMaps.Info("AMSCore::DataBuffer", "DataBuffer").skip().pointerTypes("com.apple.mediaservices.amskit.bindings.DataBuffer");
        collectInfoMaps.Info("AMSCore::HTTPRequest", "HTTPRequest").skip().pointerTypes("com.apple.mediaservices.amskit.bindings.HTTPRequest");
        collectInfoMaps.Info("AMSCore::HTTPResponse", "HTTPResponse").skip().pointerTypes("com.apple.mediaservices.amskit.bindings.HTTPResponse");
        collectInfoMaps.Info("AMSCore::UUID", "UUID").skip().pointerTypes("com.apple.mediaservices.amskit.bindings.UUID");
        collectInfoMaps.Info("std::shared_ptr<AMSCore::BagDataSource>", "std::shared_ptr<BagDataSource>").skip();
        collectInfoMaps.Info("std::unique_ptr<AMSCore::IMediaAccount>").annotations("@UniquePtr").pointerTypes("com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor");
        collectInfoMaps.Info("const std::vector<std::unique_ptr<AMSCore::IMediaAccount> >", "std::vector<std::unique_ptr<AMSCore::IMediaAccount> >").pointerTypes("IMediaAccountVector").define().javaText("// This API takes the unique ptr member and returns it in a shared ptr\n// This is needed for some other account apis\n// This also prevents the ptr from being deleted when the vector is deleted\n@Adapter(\"AMSCore::UniqueToSharedPtrAdapter<AMSCore::IMediaAccount>\")\n@Name(\"at\")\npublic native com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor\ntoShared( @Cast(\"size_t\") long i);");
        collectInfoMaps.Info("std::vector<std::string>").pointerTypes("StringVector").define();
        collectInfoMaps.Info("std::vector<std::uint64_t>").pointerTypes("LongVector").define();
        collectInfoMaps.Info("std::set<char>").pointerTypes("CharSet").define();
        collectInfoMaps.Info("AMSCore::HTTPHeaders::auto").cppTypes("const char *");
        collectInfoMaps.Info("AMSCore::AllowedAuthTypeHeaderValues::auto").cppTypes("const char *");
        collectInfoMaps.Info("AMSCore::ContentEncodings::auto").cppTypes("const char *");
        collectInfoMaps.Info("AMSCore::ContentTypes::auto").cppTypes("const char *");
        collectInfoMaps.Info("std::string_view").pointerTypes("StringView");
        collectInfoMaps.Info("AMSCore::IHTTPMethod AMSCore::HTTPHeaders::toHTTPMethod(std::string_view method)").skip();
        collectInfoMaps.Info("AMSCore::toHTTPMethodFailing").skip();
        collectInfoMaps.Info("AMSCore::IHTTPMethod AMSCore::HTTPHeaders::toHTTPMethod").skip();
        collectInfoMaps.Info("IHTTPMethod AMSCore::HTTPHeaders::toHTTPMethod(std::string_view method)").skip();
        collectInfoMaps.Info("IHTTPMethod AMSCore::HTTPHeaders::toHTTPMethod").skip();
        collectInfoMaps.Info("int AMSCore::HTTPHeaders::toHTTPMethod(std::string_view method)").skip();
        collectInfoMaps.Info("int toHTTPMethod(std::string_view method)").skip();
        collectInfoMaps.Info("int toHTTPMethod").skip();
        collectInfoMaps.Info("AMSCore::AccountSaveOption").enumerate();
        collectInfoMaps.Info("AMSCore::IAccountProvider").skip().pointerTypes("com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl");
        collectInfoMaps.Info("AMSCore::IFairPlayCoreProvider").skip().pointerTypes("com.apple.mediaservices.amskit.bindings.FairPlayCoreProviderImpl");
        collectInfoMaps.Info("AMSCore::IHTTPProvider").skip().pointerTypes("com.apple.mediaservices.amskit.bindings.IAndroidHTTPProvider");
        collectInfoMaps.Info("AMSCore::JsonData::EncodeOptions").enumerate().annotations("@Cast(\"AMSCore::JsonData::EncodeOptions\")").pointerTypes("byte");
        collectInfoMaps.Info("AMSCore::IdMSBackfillAuthenticationTask::Internal::perform").skip();
        collectInfoMaps.Info("AMSCore::SignOutTask::Internal::perform").skip();
    }

    public final void generateAuthentication(CollectInfoMaps collectInfoMaps) {
        C19981l.m26525g(collectInfoMaps, "<this>");
        collectInfoMaps.Info("std::optional<AMSCore::AuthContext>", "std::optional<AuthContext>").pointerTypes("AuthContextOptional").define();
        collectInfoMaps.Info("AMSCore::AuthContext").skipDefaults();
        collectInfoMaps.Info("AMSCore::AuthContext::getOrigin").skip();
        collectInfoMaps.Info("AMSCore::AuthContext::AuthContext(AMSCore::AuthContext::Origin)").skip();
        collectInfoMaps.Info("AMSCore::AuthContext::CIP").pointerTypes("AuthContext.CIP");
        collectInfoMaps.Info("AMSCore::AuthContext::PurchaseOrFreeTrial").pointerTypes("AuthContext.PurchaseOrFreeTrial");
        collectInfoMaps.Info("AMSCore::AuthContext::Organic").pointerTypes("AuthContext.Organic");
        GenerateTasksKt.makeExpectedInfo$default(collectInfoMaps, "AMSCore::AuthContext::CIP", "AuthContext.CIP", "AuthContextCIP", "AuthContext.CIP", null, null, null, null, null, 496, null);
        GenerateTasksKt.makeExpectedInfo$default(collectInfoMaps, "AMSCore::AuthContext::PurchaseOrFreeTrial", "AuthContext.PurchaseOrFreeTrial", "AuthContextPurchaseOrFreeTrial", "AuthContext.PurchaseOrFreeTrial", null, null, null, null, null, 496, null);
        GenerateTasksKt.makeExpectedInfo$default(collectInfoMaps, "AMSCore::AuthContext::Organic", "AuthContext.Organic", "AuthContextOrganic", "AuthContext.Organic", null, null, null, null, null, 496, null);
        collectInfoMaps.Info("AMSCore::CommerceAuthenticateTask::Options").pointerTypes("CommerceAuthenticateTaskOptions");
        collectInfoMaps.Info("AMSCore::CommerceAuthenticateTask::OptionsBuilder").pointerTypes("CommerceAuthenticateTaskOptionsBuilder");
        collectInfoMaps.Info("AMSCore::CredentialsAuthenticateTask::Options").pointerTypes("CredentialsAuthenticateTaskOptions");
        collectInfoMaps.Info("AMSCore::CredentialsAuthenticateTask::perform").javaText("@Namespace(\"AMSCore::CredentialsAuthenticateTask\")\n@ByVal\npublic static native AuthenticateResultTask perform(\n    @ByVal Session session,\n    @ByRef(true) CredentialsAuthenticateTaskOptions options);");
        collectInfoMaps.Info("AMSCore::CredentialsAuthenticateTask::OptionsBuilder").pointerTypes("CredentialsAuthenticateTaskOptionsBuilder");
        collectInfoMaps.Info("AMSCore::CredentialsAuthenticateTask::OptionsBuilder::withSRPClient").skip();
        collectInfoMaps.Info("AMSCore::IInterruptHandler").cppText("AMSCore::IInterruptHandler").skip().pointerTypes("com.apple.mediaservices.amskit.authentication.IInterruptHandlerAdaptor");
        collectInfoMaps.Info("std::shared_ptr<AMSCore::IInterruptHandler>", "std::shared_ptr<IInterruptHandler>").annotations("@SharedPtr").pointerTypes("com.apple.mediaservices.amskit.authentication.IInterruptHandlerAdaptor");
        collectInfoMaps.Info("IHTTPHeader").pointerTypes("String");
        collectInfoMaps.Info("std::optional<IHTTPParameter>").annotations("@OptionalStringAdapter", "@androidx.annotation.Nullable").pointerTypes("String");
        collectInfoMaps.Info("IHTTPParameter").pointerTypes("String");
        collectInfoMaps.Info("AMSCore::CredentialsAuthenticateTask::Options::getHandler").skip();
        collectInfoMaps.Info("AMSCore::CredentialsAuthenticateTask::Options::getSRPClient").skip();
        collectInfoMaps.Info("AMSCore::CommerceAuthenticateTask::Options::getHandler").skip();
    }

    public final void generateBagValue(CollectInfoMaps collectInfoMaps) {
        CollectInfoMaps collectInfoMaps2 = collectInfoMaps;
        C19981l.m26525g(collectInfoMaps2, "<this>");
        collectInfoMaps2.Info("AMSCore::BagService::Key").annotations("@StdString").pointerTypes("String");
        collectInfoMaps2.Info("AMSCore::BagService::ChangedObserver").pointerTypes("BagUtils.ChangeObserver");
        collectInfoMaps2.Info("AMSCore::BagService::Changes").pointerTypes("BagUtils.Changes");
        collectInfoMaps2.Info("std::unordered_set<AMSCore::BagService::Key>").pointerTypes("BagUtils.StringSet");
        collectInfoMaps2.Info("AMSCore::BagService::ChangedObserverToken").pointerTypes("BagUtils.ChangeObserverToken");
        collectInfoMaps2.Info("AMSCore::BagService::getBundleInfo").skip();
        collectInfoMaps2.Info("AMSCore::BagService::InvalidatedObserverToken").pointerTypes("BagUtils.InvalidatedObserverToken");
        collectInfoMaps2.Info("AMSCore::BagService::InvalidatedObserver").pointerTypes("BagUtils.InvalidatedObserver");
        List<Pair> listM14390t = C10076o.m14390t(new Pair("bool", "Bool"), new Pair("double", "Double"), new Pair("std::int64_t", "Int"), new Pair("AMSCore::AnyMap", "AnyMap"), new Pair("AMSCore::URL", "AMSURL"), new Pair("AMSCore::AnyVector", "AnyVector"), new Pair("std::string", "String"), new Pair("AMSCore::Any", "AnyImpl"));
        collectInfoMaps2.Info("AMSCore::BagValue").skipDefaults();
        collectInfoMaps2.Info("std::shared_ptr<const AMSCore::IMediaAccount>").annotations("@SharedPtr").pointerTypes("com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor");
        collectInfoMaps2.Info("AMSCore::StringUtils::URLTemplateValueFromKey").skip();
        collectInfoMaps2.Info("AMSCore::BagValue::getURLValue(std::shared_ptr<const AMSCore::IMediaAccount>)").skip();
        collectInfoMaps2.Info("AMSCore::URL", "URL").skip().pointerTypes("com.apple.mediaservices.amskit.bindings.AMSURL");
        collectInfoMaps2.Info("AMSCore::BagValue::getUnsignedIntValue").skip();
        collectInfoMaps2.Info("std::shared_ptr<IDataProvider>", "std::shared_ptr<AMSCore::IDataProvider>").skip();
        for (Pair pair : listM14390t) {
            String str = (String) pair.component1();
            String strM5e = C0001b.m5e("BagValueItem", (String) pair.component2());
            collectInfoMaps2.Info(C2462J.m3878c('>', "AMSCore::BagValue::Item<", str)).pointerTypes(strM5e).skipDefaults();
            collectInfoMaps2.Info("AMSCore::Task<AMSCore::BagValue::Item<" + str + "> >").pointerTypes(C0002c.m10d(strM5e, "Task"));
            GenerateTasksKt.makeTaskAndExpectedInfo$default(collectInfoMaps2, C2462J.m3878c('>', "AMSCore::BagValue::Item<", str), C0001b.m5e("BagValue.", strM5e), strM5e, C0001b.m5e("BagValue.", strM5e), null, null, null, false, null, null, null, 2032, null);
            collectInfoMaps2 = collectInfoMaps;
        }
    }

    public final void generateExternalAppIntegrityProvider(CollectInfoMaps collectInfoMaps) {
        C19981l.m26525g(collectInfoMaps, "<this>");
        collectInfoMaps.Info("AMSCore::IExternalAppIntegrityProvider").virtualize();
        collectInfoMaps.Info("AMSCore::IExternalAppIntegrityProvider::IExternalAppIntegrityProvider").annotations("@SharedPtr", "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aIExternalAppIntegrityProvider>\")");
        collectInfoMaps.Info("AMSCore::ServiceProvider<IExternalAppIntegrityProvider>", "AMSCore::ServiceProvider<AMSCore::IExternalAppIntegrityProvider>").pointerTypes("Pointer");
        collectInfoMaps.Info("AMSCore::IExternalAppIntegrityProvider::Ignore").skip();
        collectInfoMaps.Info("AMSCore::IExternalAppIntegrityProvider::Result").skip();
        collectInfoMaps.Info("AMSCore::IExternalAppIntegrityProvider::makeDefault").skip();
        collectInfoMaps.Info("AMSCore::IExternalAppIntegrityProvider::AppIntegrityData", "IExternalAppIntegrityProvider::AppIntegrityData", "AppIntegrityData").pointerTypes("IExternalAppIntegrityProvider.AppIntegrityData");
        collectInfoMaps.Info("std::optional<AMSCore::IExternalAppIntegrityProvider::AppIntegrityData>", "std::optional<IExternalAppIntegrityProvider::AppIntegrityData>").pointerTypes("AppIntegrityDataOptional").define();
        GenerateTasksKt.makeTaskAndExpectedInfo$default(collectInfoMaps, "std::optional<AMSCore::IExternalAppIntegrityProvider::AppIntegrityData>", "AppIntegrityDataOptional", null, null, null, null, null, true, null, null, null, 1916, null).annotations("@StdMove");
        collectInfoMaps.Info("AMSCore::Task<std::optional<AMSCore::IExternalAppIntegrityProvider::AppIntegrityData> >", "Task<std::optional<AMSCore::IExternalAppIntegrityProvider::AppIntegrityData> >").pointerTypes("AppIntegrityDataOptionalTask").annotations("@StdMove");
    }

    public final void generateFPDIProvider(CollectInfoMaps collectInfoMaps) {
        C19981l.m26525g(collectInfoMaps, "<this>");
        collectInfoMaps.Info("AMSCore::ServiceProvider<IFairPlayDeviceIdentityProvider>", "AMSCore::ServiceProvider<AMSCore::IFairPlayDeviceIdentityProvider>").pointerTypes("Pointer");
        collectInfoMaps.Info("AMSCore::IFairPlayDeviceIdentityProvider").skipDefaults().purify();
        collectInfoMaps.Info("FairPlayDeviceIdentityProvider.hpp").linePatterns(".*operator<<.*").skip();
        collectInfoMaps.Info("AMSCore::IFairPlayDeviceIdentityProvider::sign").skip();
        collectInfoMaps.Info("AMSCore::IFairPlayDeviceIdentityProvider::FairPlayDeviceIdentityType").enumerate();
        collectInfoMaps.Info("std::shared_ptr<AMSCore::IFairPlayDeviceIdentityProvider>").annotations("@SharedPtr", "@Cast({\"\", \"std::shared_ptr<AMSCore::IFairPlayDeviceIdentityProvider>\"})").pointerTypes("FairPlayDeviceIdentityProviderImpl");
        GenerateTasksKt.makeExpectedInfo$default(collectInfoMaps, "std::shared_ptr<AMSCore::IFairPlayDeviceIdentityProvider>", "FairPlayDeviceIdentityProviderImpl", "IFairPlayDeviceIdentityProvider", "FairPlayDeviceIdentityProviderImpl", null, new StorageType.SharedPointer("AMSCore::IFairPlayDeviceIdentityProvider"), null, null, null, 464, null);
    }

    public final void generateIBag(CollectInfoMaps collectInfoMaps) {
        C19981l.m26525g(collectInfoMaps, "<this>");
        collectInfoMaps.Info("std::vector<std::unique_ptr<AMSCore::HTTPCookie> >", "std::vector<std::unique_ptr<HTTPCookie> >").skip();
        collectInfoMaps.Info("std::shared_ptr<IMediaAccount>", "std::shared_ptr<AMSCore::IMediaAccount>").annotations("@SharedPtr @ByPtr").pointerTypes("com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor");
        GenerateTasksKt.makeTaskAndExpectedInfo$default(collectInfoMaps, "std::shared_ptr<AMSCore::IBag>", "IBag", "IBag", null, new StorageType.SharedPointer("AMSCore::IBag"), null, null, false, null, null, null, 2024, null);
        collectInfoMaps.Info("std::shared_ptr<AMSCore::IBag>", "std::shared_ptr<IBag>").annotations("@SharedPtr @ByPtr").pointerTypes("IBag");
        GenerateTasksKt.makeExpectedInfo$default(collectInfoMaps, "bool", "Boolean", null, null, null, null, null, null, null, 508, null);
        GenerateTasksKt.makeExpectedInfo$default(collectInfoMaps, "double", "Double", null, null, null, null, null, null, null, 508, null);
        GenerateTasksKt.makeExpectedInfo$default(collectInfoMaps, "std::int64_t", "Long", null, null, null, null, null, null, null, 508, null);
        GenerateTasksKt.makeTaskAndExpectedInfo$default(collectInfoMaps, "std::string", "String", null, null, null, null, null, true, null, null, null, 1916, null);
        GenerateTasksKt.makeExpectedInfo$default(collectInfoMaps, "std::uint64_t", "Long", null, null, null, null, null, null, null, 508, null);
        GenerateTasksKt.makeExpectedInfo$default(collectInfoMaps, "std::uint32_t", "Integer", null, null, null, null, null, null, null, 508, null);
        GenerateTasksKt.makeExpectedInfo$default(collectInfoMaps, "std::uint8_t", "Byte", null, null, null, null, null, null, null, 508, null);
    }

    public final void generateITFEProvider(CollectInfoMaps collectInfoMaps) {
        C19981l.m26525g(collectInfoMaps, "<this>");
        collectInfoMaps.Info("AMSCore::ServiceProvider<ITFEProvider>", "AMSCore::ServiceProvider<AMSCore::ITFEProvider>").pointerTypes("Pointer");
        collectInfoMaps.Info("std::shared_ptr<AMSCore::ITFEProvider>").annotations("@SharedPtr").pointerTypes("ITFEProvider");
        collectInfoMaps.Info("AMSCore::ITFEProvider").skipDefaults().purify();
        collectInfoMaps.Info("AMSCore::ITFEProvider::ITFEProvider").skip();
        collectInfoMaps.Info("AMSCore::ITFEProvider::makeDefault").skip();
        collectInfoMaps.Info("AMSCore::ITFEProvider::getITFECookie").skip();
        collectInfoMaps.Info("AMSCore::ITFEProvider::validateITFE").skip();
        collectInfoMaps.Info("AMSCore::ITFEProvider::getITFEs").javaText("public native @ByVal @NoException(true) ExpectedStringVector getITFEs();");
    }

    public final void generateIdMS(CollectInfoMaps collectInfoMaps) {
        C19981l.m26525g(collectInfoMaps, "<this>");
        collectInfoMaps.Info("AMSCore::IdMS::Environment").enumerate().pointerTypes("byte").annotations("@Cast(\"AMSCore::IdMS::Environment\")");
        collectInfoMaps.Info("AMSCore::IdMS::BagKey").skip();
        collectInfoMaps.Info("AMSCore::IdMS::RemoteBag::config").skip();
        collectInfoMaps.Info("AMSCore::IdMS::RemoteBag").pointerTypes("IdMSRemoteBag");
        collectInfoMaps.Info("std::shared_ptr<const AMSCore::IdMS::RemoteBag>").annotations("@SharedPtr(\"const AMSCore::IdMS::RemoteBag\")").pointerTypes("IdMSRemoteBag");
        GenerateTasksKt.makeTaskAndExpectedInfo$default(collectInfoMaps, "std::shared_ptr<const AMSCore::IdMS::RemoteBag>", "IdMSRemoteBag", "IdMSRemoteBag", "IdMSRemoteBag", new StorageType.SharedPointer("const AMSCore::IdMS::RemoteBag"), null, null, false, null, null, null, 2016, null).annotations("@StdMove");
        collectInfoMaps.Info("AMSCore::IdMS::StaticBag").pointerTypes("IdMSStaticBag").skipDefaults();
        collectInfoMaps.Info("AMSCore::IdMS::StaticBag::Urls").skip();
        collectInfoMaps.Info("AMSCore::IdMS::StaticBag::StaticBag").skip();
        collectInfoMaps.Info("AMSCore::IdMS::StaticBag::getUrls").skip();
        collectInfoMaps.Info("AMSCore::IdMS::StaticBag::auto").cppTypes("String");
        collectInfoMaps.Info("std::shared_ptr<const AMSCore::IdMS::StaticBag>").annotations("@SharedPtr", "@Cast(\"const AMSCore::IdMS:StaticBag:*\")").pointerTypes("IdMSStaticBag");
        collectInfoMaps.Info("AMSCore::IdMS::BagService").pointerTypes("IdMSBagService");
        collectInfoMaps.Info("std::shared_ptr<AMSCore::IdMS::BagService>").annotations("@SharedPtr").pointerTypes("IdMSBagService");
        collectInfoMaps.Info("std::shared_ptr<AMSCore::IdMS::StaticBag>").annotations("@SharedPtr").pointerTypes("IdMSStaticBag");
        collectInfoMaps.Info("AMSCore::IdMS::BagSource").pointerTypes("IdMSBagSource");
        collectInfoMaps.Info("std::shared_ptr<AMSCore::IdMS::BagSource>").annotations("@SharedPtr").pointerTypes("IdMSBagSource");
        collectInfoMaps.Info("AMSCore::IdMS::BagKey::GSService").skip();
        collectInfoMaps.Info("AMSCore::IdMS::BagKey::MidFinishProvisioning").skip();
        collectInfoMaps.Info("AMSCore::IdMS::BagKey::MidStartProvisioning").skip();
        collectInfoMaps.Info("AMSCore::IdMS::BagKey::MidSyncMachine").skip();
        collectInfoMaps.Info("AMSCore::IdMS::BagKey::PostData").skip();
        collectInfoMaps.Info("AMSCore::IdMS::BagKey::SignOut").skip();
        collectInfoMaps.Info("AMSCore::IdMS::BagKey::TokenUpgrade").skip();
        GenerateTasksKt.makeTaskAndExpectedInfo$default(collectInfoMaps, "std::shared_ptr<const AMSCore::IdMS::StaticBag>", "IdMSStaticBag", null, null, new StorageType.SharedPointer("const AMSCore::IdMS::StaticBag"), "ExpectedIdMSStaticBag", "IdMSStaticBagTask", false, null, null, null, 1932, null);
        collectInfoMaps.Info("AMSCore::IdMS::NetworkSource").pointerTypes("IdMSNetworkSource");
    }

    public final void generateSession(CollectInfoMaps collectInfoMaps) {
        C19981l.m26525g(collectInfoMaps, "<this>");
        collectInfoMaps.Info("AMSCore::Session::get<AMSCore::IAccountProvider>").javaNames("getAccountProvider");
        collectInfoMaps.Info("AMSCore::Session::get<AMSCore::IFairPlayCoreProvider>").javaNames("getFairPlayCoreProvider");
        collectInfoMaps.Info("AMSCore::Session::get<AMSCore::IExternalAppIntegrityProvider>").javaNames("getExternalAppIntegrityProvider").javaText("public native @SharedPtr @Name(\"get<AMSCore::IExternalAppIntegrityProvider>\") @NoException(true) IExternalAppIntegrityProvider getExternalAppIntegrityProvider();");
        collectInfoMaps.Info("AMSCore::Session::set<AMSCore::IExternalAppIntegrityProvider>").javaNames("setExternalAppIntegrityProvider");
        collectInfoMaps.Info("std::shared_ptr<AMSCore::IExternalAppIntegrityProvider>").annotations("@SharedPtr").pointerTypes("IExternalAppIntegrityProvider");
        collectInfoMaps.Info("AMSCore::Session::get<AMSCore::IFairPlayDeviceIdentityProvider>").javaNames("getFairPlayDeviceIdentityProvider").javaText("public native @SharedPtr @Name(\"get<AMSCore::IFairPlayDeviceIdentityProvider>\") @NoException(true) FairPlayDeviceIdentityProviderImpl getFairPlayDeviceIdentityProvider();");
        collectInfoMaps.Info("AMSCore::Session::set<AMSCore::IFairPlayDeviceIdentityProvider>").javaNames("setFairPlayDeviceIdentityProvider");
        collectInfoMaps.Info("AMSCore::Session::set<AMSCore::IAnisetteProvider>").javaNames("setAnisetteProvider");
        collectInfoMaps.Info("AMSCore::Session::get<AMSCore::IAnisetteProvider>").javaNames("getAnisetteProvider");
        collectInfoMaps.Info("AMSCore::Session::get<AMSCore::IMescalProvider>").javaNames("getMescalProvider").javaText("public native @SharedPtr @Name(\"get<AMSCore::IMescalProvider>\") @NoException(true) MescalProviderImpl getMescalProvider();");
        collectInfoMaps.Info("std::shared_ptr<AMSCore::IMescalProvider>").annotations("@SharedPtr").pointerTypes("MescalProviderImpl");
        collectInfoMaps.Info("std::shared_ptr<AMSCore::IFairPlayDeviceIdentityProvider>").annotations("@SharedPtr").pointerTypes("FairPlayDeviceIdentityProviderImpl");
        collectInfoMaps.Info("std::shared_ptr<AMSCore::IFairPlayCoreProvider>").annotations("@SharedPtr").pointerTypes("com.apple.mediaservices.amskit.bindings.FairPlayCoreProviderImpl");
        collectInfoMaps.Info("AMSCore::Session::get<AMSCore::IMetricsProvider>").javaNames("getMetricsProvider");
        collectInfoMaps.Info("AMSCore::Session::get<AMSCore::IMetricsSamplingProvider>").javaNames("getMetricsSamplingProvider");
        collectInfoMaps.Info("AMSCore::Session::get<AMSCore::IMetricsIdentifierProvider>").javaNames("getMetricsIdentifierProvider");
        collectInfoMaps.Info("AMSCore::Session::get<AMSCore::ITFEProvider>").javaNames("getITFEProvider");
        GenerateTasksKt.makeExpectedInfo$default(collectInfoMaps, "AMSCore::Session", null, null, null, null, null, null, null, null, 510, null);
    }

    public final void generateUrlPatternMatcher(CollectInfoMaps collectInfoMaps) {
        C19981l.m26525g(collectInfoMaps, "<this>");
        collectInfoMaps.Info("AMSCORE_PUBLIC std::ostream &AMSCore::operator<<(std::ostream &os, const AMSCore::URLPatternMatcher::Type &)").skip();
        collectInfoMaps.Info("AMSCore::URLPatternMatcher::Type").enumerate();
        collectInfoMaps.Info("Expected<AMSCore::URLPatternMatcher::Type>").annotations("@ExpectedEnumAdapter").pointerTypes("ExpectedByte");
    }

    @Override // org.bytedeco.javacpp.tools.InfoMapper
    public void map(InfoMap infoMap) {
        C19981l.m26525g(infoMap, "infoMap");
        new CollectInfoMaps(new C2052F0(this, 5, infoMap));
    }

    public final void mediaTokens(CollectInfoMaps collectInfoMaps) {
        C19981l.m26525g(collectInfoMaps, "<this>");
        collectInfoMaps.Info("AMSCore::MediaTokenProvider").skipDefaults();
        collectInfoMaps.Info("AMSCore::MediaTokenStore").skipDefaults();
        collectInfoMaps.Info("AMSCore::NetworkMediaTokenProvider").skipDefaults();
        collectInfoMaps.Info("std::shared_ptr<AMSCore::MediaTokenProvider>").annotations("@SharedPtr").pointerTypes("MediaTokenProvider");
        collectInfoMaps.Info("std::shared_ptr<AMSCore::MediaTokenStore>").annotations("@SharedPtr").pointerTypes("MediaTokenStore");
        collectInfoMaps.Info("std::shared_ptr<AMSCore::NetworkMediaTokenProvider>").annotations("@SharedPtr").pointerTypes("MediaTokenProvider");
        collectInfoMaps.Info("AMSCore::MediaTokenProvider::load").javaText("public native @ByVal @NoException(true) MediaTokenTask load(\n    @SharedPtr @ByPtr @ByVal com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor account,\n    @StdMove @ByVal(nullValue = \"AMSCore::MediaTokenProviderOptions::Options{}\")\n    MediaTokenServiceOptions options);\n\npublic native @ByVal @NoException(true) MediaTokenTask load(\n    @SharedPtr @ByPtr @ByVal com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor account);");
        collectInfoMaps.Info("AMSCore::NetworkMediaTokenProvider::load").javaText("public native @ByVal @NoException(true) MediaTokenTask load(\n    @SharedPtr @ByPtr @ByVal com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor account,\n    @StdMove @ByVal(nullValue = \"AMSCore::MediaTokenProviderOptions::Options{}\")\n    MediaTokenServiceOptions options);\n\npublic native @ByVal @NoException(true) MediaTokenTask load(\n    @SharedPtr @ByPtr @ByVal com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor account);");
        collectInfoMaps.Info("AMSCore::CachedTokenProvider::load").javaText("public native @ByVal @NoException(true) MediaTokenTask load(\n    @SharedPtr @ByPtr @ByVal com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor account,\n    @StdMove @ByVal(nullValue = \"AMSCore::MediaTokenProviderOptions::Options{}\")\n    MediaTokenServiceOptions options);\n\npublic native @ByVal @NoException(true) MediaTokenTask load(\n    @SharedPtr @ByPtr @ByVal com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor account);");
        collectInfoMaps.Info("AMSCore::CachedTokenProvider").skipDefaults();
        collectInfoMaps.Info("std::shared_ptr<AMSCore::CachedTokenProvider>").annotations("@SharedPtr").pointerTypes("MediaTokenProvider");
        collectInfoMaps.Info("AMSCore::MediaTokenProviderOptions::Options").pointerTypes("MediaTokenServiceOptions");
        collectInfoMaps.Info("AMSCore::MediaTokenProviderOptions::Options::clone").skip();
        collectInfoMaps.Info("AMSCore::MediaTokenProviderOptions::OptionsBuilder").pointerTypes("MediaTokenServiceOptionsBuilder");
        collectInfoMaps.Info("AMSCore::MediaTokenThrottleState").skip();
        collectInfoMaps.Info("AMSCore::MediaTokenFetchProperties").skip();
        collectInfoMaps.Info("AMSCore::MediaTokenRefreshProperties").skipDefaults();
        collectInfoMaps.Info("std::shared_ptr<AMSCore::BagDataSource>", "std::shared_ptr<BagDataSource>").skip();
        collectInfoMaps.Info("AMSCORE_PUBLIC").cppTypes(new String[0]).annotations(new String[0]);
        ErrorCodesKt.errorCodes(collectInfoMaps);
    }

    public final void metricsSamplingProvider(CollectInfoMaps collectInfoMaps) {
        C19981l.m26525g(collectInfoMaps, "<this>");
        GenerateMetricsKt.generateProvider(collectInfoMaps, "IMetricsSamplingProvider");
        GenerateTasksKt.makeExpectedInfo$default(collectInfoMaps, "std::shared_ptr<AMSCore::IMetricsSamplingProvider>", "IMetricsSamplingProvider", "IMetricsSamplingProvider", "IMetricsSamplingProvider", null, new StorageType.SharedPointer("AMSCore::IMetricsSamplingProvider"), null, null, new String[]{"Expected<std::shared_ptr<AMSCore::IMetricsSamplingProvider> >"}, C13449BR.isButtonEnabled, null);
        collectInfoMaps.Info("AMSCore::ClockProvider").skip();
        collectInfoMaps.Info("AMSCore::internal::MetricsSamplingProvider").skip();
        collectInfoMaps.Info("AMSCore::LoadURLMetricsEventConfig").purify().skipDefaults();
        GenerateTasksKt.makeTaskAndExpectedInfo$default(collectInfoMaps, "AMSCore::LoadURLMetricsEventConfig", "LoadURLMetricsEventConfig", null, null, null, null, null, false, null, null, null, 2044, null);
        collectInfoMaps.Info("AMSCore::LoadURLMetricsEventConfig::cachedResponseSamplingRate").skip();
        collectInfoMaps.Info("AMSCore::LoadURLMetricsEventConfig::fromJson").skip();
        collectInfoMaps.Info("AMSCore::LoadURLMetricsEventConfig::samplingRate").skip();
        collectInfoMaps.Info("AMSCore::LoadURLMetricsEventConfig::sessionDuration").skip();
        collectInfoMaps.Info("AMSCore::LoadURLMetricsEventConfig::topic").skip();
        collectInfoMaps.Info("MetricsEventModifier::EventModifier::Sampling").skip();
    }
}
