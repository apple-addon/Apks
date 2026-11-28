package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0017\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\f\u0010\b\u001a\u00020\u0005*\u00020\tH\u0014J\f\u0010\n\u001a\u00020\u0005*\u00020\tH\u0014J\f\u0010\u000b\u001a\u00020\u0005*\u00020\tH\u0014J\f\u0010\f\u001a\u00020\u0005*\u00020\tH\u0014J\f\u0010\r\u001a\u00020\u0005*\u00020\tH\u0004J\f\u0010\u000e\u001a\u00020\u0005*\u00020\tH\u0004J\n\u0010\u000f\u001a\u00020\u0005*\u00020\tJ\n\u0010\u0010\u001a\u00020\u0005*\u00020\tJ\f\u0010\u0011\u001a\u00020\u0005*\u00020\tH\u0004J\f\u0010\u0012\u001a\u00020\u0005*\u00020\tH\u0004J\f\u0010\u0013\u001a\u00020\u0005*\u00020\tH\u0002J\f\u0010\u0014\u001a\u00020\u0005*\u00020\tH\u0004J\f\u0010\u0015\u001a\u00020\u0005*\u00020\tH\u0004J\f\u0010\u0016\u001a\u00020\u0005*\u00020\tH\u0004J\f\u0010\u0017\u001a\u00020\u0005*\u00020\tH\u0004J\f\u0010\u0018\u001a\u00020\u0005*\u00020\tH\u0004¨\u0006\u001a"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;", "Lorg/bytedeco/javacpp/tools/InfoMapper;", "<init>", "()V", "map", "", "infoMap", "Lorg/bytedeco/javacpp/tools/InfoMap;", "applyExtras", "Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;", "applyTypeMappings", "applyModuleGenerators", "applyTaskInfos", "generateIBag", "generateBagValue", "mediaTokens", "metricsSamplingProvider", "generateExternalAppIntegrityProvider", "generateFPDIProvider", "generateChannelLinkTask", "generateAuthentication", "generateIdMS", "generateSession", "generateUrlPatternMatcher", "generateITFEProvider", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@org.bytedeco.javacpp.annotation.Properties(global = "com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore", target = "com.apple.mediaservices.amskit.bindings", value = {@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Android/library/src/main/cpp/AMSKit.hpp", "AMSKit/Android/library/src/main/cpp/Anisette/AnisetteV3.hpp", "AMSKit/Android/library/src/main/cpp/Authentication/AndroidAuthContext.hpp", "AMSKit/Android/library/src/main/cpp/Finance/FinanceRequestHandlerUtils.hpp", "AMSKit/Android/library/src/main/cpp/Finance/FinanceRequestHandlerWithDefaultAuthContext.hpp", "AMSKit/Android/library/src/main/cpp/IdMSBagUtils.hpp", "AMSKit/Core/Accounts/AccountCredential.hpp", "AMSKit/Core/Accounts/AccountProvider.hpp", "AMSKit/Core/Accounts/Authentication/AuthContext.hpp", "AMSKit/Core/Accounts/SignOutTask.hpp", "AMSKit/Core/Accounts/Authentication/AuthenticateRequest.hpp", "AMSKit/Core/Accounts/Authentication/AuthenticateResult.hpp", "AMSKit/Core/Accounts/Authentication/Commerce/CommerceAuthenticateOptions.hpp", "AMSKit/Core/Accounts/Authentication/Credentials/CredentialsAuthenticateOptions.hpp", "AMSKit/Core/Accounts/Authentication/Credentials/CredentialsAuthenticateTask.hpp", "AMSKit/Core/Accounts/Authentication/IdMSBackfill/IdMSBackfillAuthenticationTask.hpp", "AMSKit/Core/Age Assurance/ExternalAgeSignals.hpp", "AMSKit/Core/Age Assurance/GetAgeSignalsTask.hpp", "AMSKit/Core/Age Assurance/CheckAgeMismatchTask.hpp", "AMSKit/Core/Async Handling/Task.hpp", "AMSKit/Core/Bag/IBag.hpp", "AMSKit/Core/Bag/BagService.hpp", "AMSKit/Core/Bag/BagValue.hpp", "AMSKit/Core/Bag/SynchronousBagPolicy.hpp", "AMSKit/Core/Campaign Attribution/CampaignAttributionTaskOptions.hpp", "AMSKit/Core/ChannelLinking/ChannelLinkParams.hpp", "AMSKit/Core/ChannelLinking/ChannelLinkResult.hpp", "AMSKit/Core/ChannelLinking/ChannelLinkTask.hpp", "AMSKit/Core/ChannelLinking/ChannelLinkTaskOptions.hpp", "AMSKit/Core/Data Storage/Data.hpp", "AMSKit/Core/Data Storage/JsonEncode.hpp", "AMSKit/Core/Dialog Handling/DialogAction.hpp", "AMSKit/Core/Dialog Handling/DialogRequest.hpp", "AMSKit/Core/Dialog Handling/DialogResult.hpp", "AMSKit/Core/Dialog Handling/DialogTextField.hpp", "AMSKit/Core/Error Handling/Error.hpp", "AMSKit/Core/Error Handling/ErrorCode.hpp", "AMSKit/Core/FairPlay/AnisetteProvider.hpp", "AMSKit/Core/FairPlay/BuiltInAnisetteProvider.hpp", "AMSKit/Core/FairPlay/ExternalAppIntegrityProvider.hpp", "AMSKit/Core/FairPlay/FairPlayDeviceIdentityProvider.hpp", "AMSKit/Core/FairPlay/MescalProvider.hpp", "AMSKit/Core/FairPlay/NativeAnisetteProvider.hpp", "AMSKit/Core/ITFE/ITFEProvider.hpp", "AMSKit/Core/ICloud/iCloudAuthenticate.hpp", "AMSKit/Core/IdMS/Bag/BagService.hpp", "AMSKit/Core/IdMS/Bag/StaticBag.hpp", "AMSKit/Core/IdMS/Heartbeat/HeartbeatTask.hpp", "AMSKit/Core/IdMS/Environment.hpp", "AMSKit/Core/Logging/LoggingProvider.hpp", "AMSKit/Core/Marketing/FetchMarketingItemTaskOptions.hpp", "AMSKit/Core/Ratings/RatingsData.hpp", "AMSKit/Core/Ratings/RatingsProviderTask.hpp", "AMSKit/Core/Ratings/AgeGroupContentPolicyData.hpp", "AMSKit/Core/Ratings/AgeGroupContentPolicyOptions.hpp", "AMSKit/Core/Marketing/MarketingItem.hpp", "AMSKit/Core/Marketing/MarketingItemAction.hpp", "AMSKit/Core/Media/MediaArtwork.hpp", "AMSKit/Core/Media/MediaToken.hpp", "AMSKit/Core/Media/MediaTokenFetchProperties.hpp", "AMSKit/Core/Media/MediaTokenProvider.hpp", "AMSKit/Core/Media/MediaTokenProviderOptions.hpp", "AMSKit/Core/Media/MediaTokenStore.hpp", "AMSKit/Core/Media/NetworkMediaTokenProvider.hpp", "AMSKit/Core/Metrics/HTTPTransactionMetrics.hpp", "AMSKit/Core/Metrics/LoadURLMetricsEvent.hpp", "AMSKit/Core/Metrics/LoadURLMetricsEventConfig.hpp", "AMSKit/Core/Metrics/MetricsIdentifierKey.hpp", "AMSKit/Core/Metrics/MetricsIdentifierProvider.hpp", "AMSKit/Core/Metrics/MetricsLoggingEvent.hpp", "AMSKit/Core/Metrics/MetricsProvider.hpp", "AMSKit/Core/Metrics/MetricsSamplingProvider.hpp", "AMSKit/Core/Presentation/PageRequest.hpp", "AMSKit/Core/Presentation/PageRequestResult.hpp", "AMSKit/Core/Privacy/AcceptPrivacyTask.hpp", "AMSKit/Core/Purchases/PurchaseType.hpp", "AMSKit/Core/Purchases/PurchaseHandler.hpp", "AMSKit/Core/Purchases/PurchaseResult.hpp", "AMSKit/Core/Purchases/PurchaseOptions.hpp", "AMSKit/Core/Purchases/PurchaseTask.hpp", "AMSKit/Core/URL Handling/HTTPConstants.hpp", "AMSKit/Core/URL Handling/HTTPError.hpp", "AMSKit/Core/URL Handling/Request Encoding/EncodeHTTPRequestOptions.hpp", "AMSKit/Core/URL Handling/Request Executing/ExecuteHTTPRequestOptions.hpp", "AMSKit/Core/URL Handling/URLPatternMatcher.hpp", "AMSKit/Core/Utils/Interface.hpp", "AMSKit/Core/Utils/MapUtils.hpp", "AMSKit/Core/Utils/ServiceProvider.hpp", "AMSKit/Core/Utils/Session.hpp", "AMSKit/Core/Web Containers/Actions/BuyAction.hpp", "AMSKit/Core/Web Containers/Actions/OpenURLAction.hpp", "AMSKit/Core/Web Containers/Actions/WebActionRegistry.hpp", "AMSKit/Core/Web Containers/Actions/WebActionRunnerHandler.hpp", "AMSKit/Core/Web Containers/ViewControllers/ViewController.hpp", "AMSKit/Core/Web Containers/ViewControllers/WebContainerViewController.hpp", "AMSKit/Core/Web Containers/ViewControllers/WebPagePresenter.hpp", "AMSKit/Core/Web Containers/ViewControllers/WebPageViewController.hpp", "AMSKit/Core/Web Containers/Views/ActivityIndicatorView.hpp", "AMSKit/Core/Web Containers/Views/BarButtonItem.hpp", "AMSKit/Core/Web Containers/Views/Button.hpp", "AMSKit/Core/Web Containers/Views/Control.hpp", "AMSKit/Core/Web Containers/Views/ErrorView.hpp", "AMSKit/Core/Web Containers/Views/Label.hpp", "AMSKit/Core/Web Containers/Views/MessageLoadingView.hpp", "AMSKit/Core/Web Containers/Views/NavigationBar.hpp", "AMSKit/Core/Web Containers/Views/NavigationView.hpp", "AMSKit/Core/Web Containers/Views/SandboxedWebView.hpp", "AMSKit/Core/Web Containers/Views/View.hpp", "AMSKit/Core/Web Containers/Views/ViewAnimation.hpp", "AMSKit/Core/Web Containers/Views/ViewColor.hpp", "AMSKit/Core/Web Containers/Views/ViewUnits.hpp", "AMSKit/Core/Web Containers/Views/WebCameraReaderInfoView.hpp", "AMSKit/Core/Web Containers/Views/WebContainerView.hpp", "AMSKit/Core/Web Containers/Views/WebSnapshotView.hpp", "AMSKit/Core/Web Containers/WebJSRequest.hpp", "AMSKit/Core/Web Containers/WebJSResponse.hpp", "AMSKit/Core/Web Containers/Views/WebView.hpp", "AMSKit/Core/Web Containers/Views/Window.hpp", "AMSKit/Core/Web Containers/Views/WindowScene.hpp", "AMSKit/Core/Web Containers/NavigationItem.hpp", "AMSKit/Core/Web Containers/WebAppearance.hpp", "AMSKit/Core/Web Containers/ViewFactory.hpp", "AMSKit/Core/Web Containers/WebClientContext.hpp", "AMSKit/Core/Web Containers/JSAccountOption.hpp", "AMSKit/Core/Web Containers/Models/WebButtonModel.hpp", "AMSKit/Core/Web Containers/WebHandler.hpp", "AMSKit/Core/Web Containers/ViewControllers/WebViewController.hpp", "AMSKit/Core/Web Containers/ViewControllers/NavigationController.hpp", "AMSKit/Core/Web Containers/WebJSDataProvider.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AdaptorViewController.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidActivityIndicatorView.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidBarButtonItem.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidButton.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidControl.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidErrorView.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidLabel.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidMessageLoadingView.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidNavigationBar.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidNavigationView.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidSandboxedWebHandler.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidSandboxedWebView.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidView.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidViewEvents.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidViewColor.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidViewFactory.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidWebCameraReaderInfoView.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidWebContainerView.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidWebSnapshotView.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidWebView.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidWindow.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/AndroidWindowScene.hpp", "AMSKit/Android/library/src/main/cpp/WebContainers/Utils.hpp", "AMSKit/Core/Finance/FinanceMetricsEvent.hpp", "AMSKit/Core/Media/CachedTokenProvider.hpp"}, includepath = {"../../../../../../.."})})
public class NativeLibraryConfig implements org.bytedeco.javacpp.tools.InfoMapper {
    public static final com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.Companion Companion = null;
    public static final java.lang.String PACKAGE = "com.apple.mediaservices.amskit";
    public static final java.lang.String REPO_ROOT_DIR = "../../../../../../..";

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig$Companion;", "", "<init>", "()V", "REPO_ROOT_DIR", "", "PACKAGE", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            com.apple.mediaservices.amskit.bindings.NativeLibraryConfig$Companion r0 = new com.apple.mediaservices.amskit.bindings.NativeLibraryConfig$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.Companion = r0
            return
    }

    public NativeLibraryConfig() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ kotlin.Unit a(com.apple.mediaservices.amskit.bindings.NativeLibraryConfig r0, org.bytedeco.javacpp.tools.InfoMap r1, com.apple.mediaservices.amskit.bindings.CollectInfoMaps r2) {
            kotlin.Unit r0 = map$lambda$1(r0, r1, r2)
            return r0
    }

    private final void generateChannelLinkTask(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r15) {
            r14 = this;
            java.lang.String r1 = "std::set<std::string>"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            java.lang.String r2 = "StringSet"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r2)
            r1.define()
            java.lang.String r1 = "AMSCore::ChannelLinkTask::Options"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            java.lang.String r2 = "ChannelLinkTaskOptions"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            java.lang.String r1 = "AMSCore::ChannelLinkTask::OptionsBuilder"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            java.lang.String r2 = "ChannelLinkTaskOptionsBuilder"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            r10 = 510(0x1fe, float:7.15E-43)
            r11 = 0
            java.lang.String r1 = "AMSCore::ChannelLinkTask::ChannelLinkParams"
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r0 = r15
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r12 = 1918(0x77e, float:2.688E-42)
            r13 = 0
            java.lang.String r1 = "AMSCore::ChannelLinkTask::ChannelLinkResult"
            r8 = 1
            r10 = 0
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeTaskAndExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            java.lang.String r1 = "AMSCore::ChannelLinkTask::ChannelLinkResult::StatusCode"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            org.bytedeco.javacpp.tools.Info r1 = r1.enumerate()
            java.lang.String r2 = "byte"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r2)
            java.lang.String r2 = "@Cast(\"AMSCore::ChannelLinkTask::ChannelLinkResult::StatusCode\")"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.annotations(r2)
            java.lang.String r1 = "std::ostream &AMSCore::operator<<(std::ostream &, const AMSCore::ChannelLinkTask::ChannelLinkResult &)"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r0 = r15.Info(r1)
            r0.skip()
            return
    }

    private static final kotlin.Unit map$lambda$1(com.apple.mediaservices.amskit.bindings.NativeLibraryConfig r1, org.bytedeco.javacpp.tools.InfoMap r2, com.apple.mediaservices.amskit.bindings.CollectInfoMaps r3) {
            java.lang.String r0 = "$this$CollectInfoMaps"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.applyTypeMappings(r3)
            r1.applyModuleGenerators(r3)
            r1.applyTaskInfos(r3)
            r1.applyExtras(r3)
            java.util.List r1 = r3.getInfoList$AMSKit_fullRelease()
            java.util.Iterator r1 = r1.iterator()
        L19:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L29
            java.lang.Object r3 = r1.next()
            org.bytedeco.javacpp.tools.Info r3 = (org.bytedeco.javacpp.tools.Info) r3
            r2.put(r3)
            goto L19
        L29:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    public void applyExtras(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r1) {
            r0 = this;
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    public void applyModuleGenerators(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r2) {
            r1 = this;
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.generateFPDIProvider(r2)
            com.apple.mediaservices.amskit.bindings.GenerateAgeAssuranceKt.generateAgeAssurance(r2)
            r1.generateExternalAppIntegrityProvider(r2)
            com.apple.mediaservices.amskit.bindings.GenerateAcceptPrivacyTaskKt.generateAcceptPrivacyTask(r2)
            r1.generateBagValue(r2)
            r1.mediaTokens(r2)
            com.apple.mediaservices.amskit.bindings.ErrorCodesKt.errorCodes(r2)
            com.apple.mediaservices.amskit.bindings.GenerateMetricsKt.generateMetricsIdentifier(r2)
            com.apple.mediaservices.amskit.bindings.GenerateMetricsKt.generateMetricsProvider(r2)
            r1.metricsSamplingProvider(r2)
            com.apple.mediaservices.amskit.bindings.GenerateNetworkingKt.generateNetworking(r2)
            r1.generateIBag(r2)
            r1.generateIdMS(r2)
            com.apple.mediaservices.amskit.bindings.GenerateDialogHandlingKt.generateDialogHandling(r2)
            com.apple.mediaservices.amskit.bindings.GenerateMarkentingKt.generateMarketing(r2)
            com.apple.mediaservices.amskit.bindings.GenerateRatingsKt.generateRatings(r2)
            r1.generateChannelLinkTask(r2)
            com.apple.mediaservices.amskit.bindings.GeneratePurchaseTaskKt.generatePurchaseTask(r2)
            r1.generateAuthentication(r2)
            r1.generateSession(r2)
            r1.generateUrlPatternMatcher(r2)
            com.apple.mediaservices.amskit.bindings.GenerateWebContainersKt.generateWebContainers(r2)
            r1.generateITFEProvider(r2)
            com.apple.mediaservices.amskit.bindings.GenerateLoggerKt.generateLogger(r2)
            return
    }

    public void applyTaskInfos(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r15) {
            r14 = this;
            java.lang.String r14 = "<this>"
            kotlin.jvm.internal.l.g(r15, r14)
            r10 = 508(0x1fc, float:7.12E-43)
            r11 = 0
            java.lang.String r1 = "std::vector<std::string>"
            java.lang.String r2 = "StringVector"
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r0 = r15
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r12 = 1918(0x77e, float:2.688E-42)
            r13 = 0
            java.lang.String r1 = "AMSCore::PageRequestResult"
            r2 = 0
            r8 = 1
            r10 = 0
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeTaskAndExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            java.lang.String r14 = "AMSCore::Task<DataBuffer>"
            java.lang.String[] r11 = new java.lang.String[]{r14}
            r12 = 892(0x37c, float:1.25E-42)
            java.lang.String r1 = "AMSCore::DataBuffer"
            java.lang.String r2 = "DataBuffer"
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeTaskAndExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r12 = 1948(0x79c, float:2.73E-42)
            java.lang.String r1 = "AMSCore::TimePoint"
            java.lang.String r2 = "Chrono.TimePoint"
            java.lang.String r6 = "ExpectedTimePoint"
            java.lang.String r7 = "TimePointTask"
            r8 = 0
            r11 = 0
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeTaskAndExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            java.lang.String r14 = "AMSCore::Task<HTTPResponse>"
            java.lang.String[] r11 = new java.lang.String[]{r14}
            r12 = 924(0x39c, float:1.295E-42)
            java.lang.String r1 = "AMSCore::HTTPResponse"
            java.lang.String r2 = "com.apple.mediaservices.amskit.bindings.HTTPResponse"
            java.lang.String r6 = "ExpectedHTTPResponse"
            java.lang.String r7 = "HTTPResponseTask"
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeTaskAndExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r12 = 1916(0x77c, float:2.685E-42)
            java.lang.String r1 = "void"
            java.lang.String r2 = "Unit"
            r6 = 0
            r7 = 0
            r8 = 1
            r11 = 0
            org.bytedeco.javacpp.tools.Info r14 = com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeTaskAndExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            java.lang.String r10 = "@StdMove"
            java.lang.String[] r0 = new java.lang.String[]{r10}
            r14.annotations(r0)
            r8 = 60
            java.lang.String r1 = "void"
            java.lang.String r2 = "Unit"
            r7 = 1
            r0 = r15
            org.bytedeco.javacpp.tools.Info r14 = com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeGuaranteedTaskInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            java.lang.String[] r0 = new java.lang.String[]{r10}
            r14.annotations(r0)
            r12 = 2046(0x7fe, float:2.867E-42)
            java.lang.String r1 = "AMSCore::MediaToken"
            r2 = 0
            r7 = 0
            r8 = 0
            r10 = 0
            r0 = r15
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeTaskAndExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            java.lang.String r1 = "AMSCore::BagService"
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeTaskAndExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r12 = 1918(0x77e, float:2.688E-42)
            java.lang.String r1 = "AMSCore::AuthenticateResult"
            r8 = 1
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeTaskAndExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r12 = 2032(0x7f0, float:2.847E-42)
            java.lang.String r1 = "AMSCore::AccountIdentity"
            java.lang.String r2 = "com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl"
            java.lang.String r3 = "AccountIdentityImpl"
            java.lang.String r4 = "com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl"
            r8 = 0
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeTaskAndExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            com.apple.mediaservices.amskit.bindings.StorageType$SharedPointer r5 = new com.apple.mediaservices.amskit.bindings.StorageType$SharedPointer
            java.lang.String r14 = "AMSCore::IBundleInfo"
            r5.<init>(r14)
            r12 = 2016(0x7e0, float:2.825E-42)
            java.lang.String r1 = "std::shared_ptr<AMSCore::IBundleInfo>"
            java.lang.String r2 = "com.apple.mediaservices.amskit.bindings.BundleInfoWrapper"
            java.lang.String r3 = "BundleInfoWrapper"
            java.lang.String r4 = "com.apple.mediaservices.amskit.bindings.BundleInfoWrapper"
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeTaskAndExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r12 = 1904(0x770, float:2.668E-42)
            java.lang.String r1 = "AMSCore::Any"
            java.lang.String r2 = "com.apple.mediaservices.amskit.datastorage.AMSAnyImpl"
            java.lang.String r3 = "AMSAnyImpl"
            java.lang.String r4 = "com.apple.mediaservices.amskit.datastorage.AMSAnyImpl"
            r5 = 0
            r8 = 1
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeTaskAndExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r12 = 2032(0x7f0, float:2.847E-42)
            java.lang.String r1 = "AMSCore::AnyMap"
            java.lang.String r2 = "com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl"
            java.lang.String r3 = "AMSAnyMapImpl"
            java.lang.String r4 = "com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl"
            r8 = 0
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeTaskAndExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            java.lang.String r1 = "AMSCore::AnyVector"
            java.lang.String r2 = "com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl"
            java.lang.String r3 = "AMSAnyVectorImpl"
            java.lang.String r4 = "com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl"
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeTaskAndExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            com.apple.mediaservices.amskit.bindings.StorageType$UniquePointer r5 = new com.apple.mediaservices.amskit.bindings.StorageType$UniquePointer
            java.lang.String r14 = "AMSCore::IMediaAccount"
            r5.<init>(r14)
            r12 = 1888(0x760, float:2.646E-42)
            java.lang.String r1 = "std::unique_ptr<AMSCore::IMediaAccount>"
            java.lang.String r2 = "com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptorUptr"
            java.lang.String r3 = "MediaAccountAdaptorUptr"
            java.lang.String r4 = "com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptorUptr"
            r8 = 1
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeTaskAndExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            com.apple.mediaservices.amskit.bindings.StorageType$SharedPointer r5 = new com.apple.mediaservices.amskit.bindings.StorageType$SharedPointer
            r5.<init>(r14)
            java.lang.String r1 = "std::shared_ptr<AMSCore::IMediaAccount>"
            java.lang.String r2 = "com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor"
            java.lang.String r3 = "MediaAccountAdaptor"
            java.lang.String r4 = "com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor"
            r8 = 0
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeTaskAndExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            com.apple.mediaservices.amskit.bindings.StorageType$SharedPointer r5 = new com.apple.mediaservices.amskit.bindings.StorageType$SharedPointer
            java.lang.String r14 = "AMSCore::IHTTPCookieProvider"
            r5.<init>(r14)
            java.lang.String r1 = "std::shared_ptr<AMSCore::IHTTPCookieProvider>"
            java.lang.String r2 = "com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderImpl"
            java.lang.String r3 = "HTTPCookieProviderImpl"
            java.lang.String r4 = "com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderImpl"
            r8 = 1
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeTaskAndExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r12 = 1916(0x77c, float:2.685E-42)
            java.lang.String r1 = "std::vector<std::unique_ptr<AMSCore::IMediaAccount> >"
            java.lang.String r2 = "IMediaAccountVector"
            r3 = 0
            r4 = 0
            r5 = 0
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeTaskAndExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r10 = 508(0x1fc, float:7.12E-43)
            java.lang.String r1 = "AMSCore::HTTPTransactionMetrics"
            java.lang.String r2 = "HTTPTransactionMetrics"
            r8 = 0
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r8 = 126(0x7e, float:1.77E-43)
            java.lang.String r1 = "AMSCore::MediaTokenRefreshProperties"
            r2 = 0
            r7 = 0
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeGuaranteedTaskInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r12 = 2044(0x7fc, float:2.864E-42)
            java.lang.String r1 = "AMSCore::URL"
            java.lang.String r2 = "AMSURL"
            r7 = 0
            r8 = 0
            r10 = 0
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeTaskAndExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            java.lang.String r1 = "AMSCore::EncodeHTTPRequestTask::OptionsBuilder"
            java.lang.String r2 = "EncodeHTTPRequestTaskOptionsBuilder"
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeTaskAndExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r12 = 1904(0x770, float:2.668E-42)
            java.lang.String r1 = "std::vector<std::unique_ptr<AMSCore::HTTPCookie> >"
            java.lang.String r2 = "com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector"
            java.lang.String r3 = "HTTPCookieVector"
            java.lang.String r4 = "com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector"
            r8 = 1
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeTaskAndExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return
    }

    public void applyTypeMappings(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r5) {
            r4 = this;
            java.lang.String r4 = "<this>"
            kotlin.jvm.internal.l.g(r5, r4)
            java.lang.String r4 = "std::string"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            java.lang.String r0 = "@StdString"
            java.lang.String r1 = "@androidx.annotation.Nullable"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            org.bytedeco.javacpp.tools.Info r4 = r4.annotations(r0)
            java.lang.String r0 = "BytePointer"
            java.lang.String r1 = "String"
            java.lang.String[] r2 = new java.lang.String[]{r0, r1}
            org.bytedeco.javacpp.tools.Info r4 = r4.valueTypes(r2)
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r4.pointerTypes(r0)
            java.lang.String r4 = "std::map<std::string,std::string>"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            java.lang.String r0 = "StringStringMap"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r4 = r4.pointerTypes(r0)
            r4.define()
            java.lang.String r4 = "basic/containers"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            java.lang.String r0 = "AMSCore::Expected"
            java.lang.String r2 = "AMSCore::Task"
            java.lang.String r3 = "Expected"
            java.lang.String[] r0 = new java.lang.String[]{r3, r0, r2}
            r4.cppTypes(r0)
            java.lang.String r4 = "AMSCore::AccountIdentity"
            java.lang.String r0 = "AccountIdentity"
            java.lang.String[] r4 = new java.lang.String[]{r4, r0}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            org.bytedeco.javacpp.tools.Info r4 = r4.skip()
            java.lang.String r0 = "com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r4.pointerTypes(r0)
            java.lang.String r4 = "AMSCore::IMediaAccount"
            java.lang.String r0 = "IMediaAccount"
            java.lang.String[] r4 = new java.lang.String[]{r4, r0}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            org.bytedeco.javacpp.tools.Info r4 = r4.skip()
            java.lang.String r0 = "com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor"
            java.lang.String[] r2 = new java.lang.String[]{r0}
            r4.pointerTypes(r2)
            java.lang.String r4 = "tokenString()"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            r4.skip()
            java.lang.String r4 = "BytePointer tokenString"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            r4.skip()
            java.lang.String r4 = "AMSCore::TimePoint"
            java.lang.String r2 = "TimePoint"
            java.lang.String[] r4 = new java.lang.String[]{r4, r2}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            java.lang.String r2 = "Chrono.TimePoint"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r4.pointerTypes(r2)
            java.lang.String r4 = "std::optional<AMSCore::TimePoint>"
            java.lang.String r2 = "std::optional<TimePoint>"
            java.lang.String[] r4 = new java.lang.String[]{r4, r2}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            java.lang.String r2 = "@ByVal"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r4 = r4.annotations(r2)
            java.lang.String r2 = "Chrono.TimePoint.Optional"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r4.valueTypes(r2)
            java.lang.String r4 = "FloatSec"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            java.lang.String r2 = "Chrono.FloatSec"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r4.pointerTypes(r2)
            java.lang.String r4 = "std::chrono::minutes"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            java.lang.String r2 = "Chrono.Minutes"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r4.pointerTypes(r2)
            java.lang.String r4 = "std::chrono::milliseconds"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            java.lang.String r2 = "Chrono.Milliseconds"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r4.pointerTypes(r2)
            java.lang.String r4 = "std::chrono::seconds"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            java.lang.String r2 = "Chrono.Seconds"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r4.pointerTypes(r2)
            java.lang.String r4 = "AMSCORE_PRIVATE_EXPORT"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            r2 = 0
            java.lang.String[] r2 = new java.lang.String[r2]
            org.bytedeco.javacpp.tools.Info r4 = r4.annotations(r2)
            r4.skip()
            java.lang.String r4 = "std::shared_ptr<AMSCore::INativeAnisetteProvider>"
            java.lang.String r2 = "std::shared_ptr<INativeAnisetteProvider>"
            java.lang.String[] r4 = new java.lang.String[]{r4, r2}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            java.lang.String r2 = "@SharedPtr"
            java.lang.String[] r3 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r4 = r4.annotations(r3)
            java.lang.String r3 = "com.apple.mediaservices.amskit.fairplay.NativeAnisetteProviderAdaptor"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r4.pointerTypes(r3)
            java.lang.String r4 = "AMSCore::WebClientContext::getIdMSBag"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            r4.skip()
            java.lang.String r4 = "AMSCore::WebClientContext::setIdMSBag"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            r4.skip()
            java.lang.String r4 = "AMSCore::BagKeys::auto"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r4.cppTypes(r1)
            java.lang.String r4 = "std::ostream &AMSCore::operator<<(std::ostream &, const Bag &)"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            r4.skip()
            java.lang.String r4 = "AMSCore::IBundleInfo::BagProfile"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            r4.skip()
            java.lang.String r4 = "AMSCore::IBundleInfo"
            java.lang.String r1 = "IBundleInfo"
            java.lang.String[] r4 = new java.lang.String[]{r4, r1}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            org.bytedeco.javacpp.tools.Info r4 = r4.skip()
            java.lang.String r1 = "com.apple.mediaservices.amskit.bindings.BundleInfoWrapper"
            java.lang.String[] r3 = new java.lang.String[]{r1}
            r4.pointerTypes(r3)
            java.lang.String r4 = "std::shared_ptr<AMSCore::IBundleInfo>"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            java.lang.String[] r3 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r4 = r4.pointerTypes(r3)
            java.lang.String r3 = "@Cast(\"AMSCore::IBundleInfo*\")"
            java.lang.String[] r3 = new java.lang.String[]{r2, r3}
            r4.annotations(r3)
            java.lang.String r4 = "std::shared_ptr<const AMSCore::IBundleInfo>"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r4 = r4.pointerTypes(r1)
            java.lang.String r1 = "@Cast(\"const AMSCore::IBundleInfo*\")"
            java.lang.String[] r1 = new java.lang.String[]{r2, r1}
            r4.annotations(r1)
            java.lang.String r4 = "AMSCore::Clock"
            java.lang.String r1 = "Clock"
            java.lang.String[] r4 = new java.lang.String[]{r4, r1}
            r5.Info(r4)
            java.lang.String r4 = "AMSCore::Any"
            java.lang.String r1 = "Any"
            java.lang.String[] r4 = new java.lang.String[]{r4, r1}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            org.bytedeco.javacpp.tools.Info r4 = r4.skip()
            java.lang.String r1 = "com.apple.mediaservices.amskit.datastorage.AMSAnyImpl"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r4.pointerTypes(r1)
            java.lang.String r4 = "AMSCore::AnyMap"
            java.lang.String r1 = "AnyMap"
            java.lang.String[] r4 = new java.lang.String[]{r4, r1}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            org.bytedeco.javacpp.tools.Info r4 = r4.skip()
            java.lang.String r1 = "com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r4.pointerTypes(r1)
            java.lang.String r4 = "std::shared_ptr<AMSCore::AnyMap>"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            java.lang.String[] r1 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r4 = r4.annotations(r1)
            java.lang.String r1 = "com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl.SPtr"
            java.lang.String[] r3 = new java.lang.String[]{r1}
            r4.pointerTypes(r3)
            java.lang.String r4 = "std::shared_ptr<const AMSCore::AnyMap>"
            java.lang.String r3 = "AMSCore::AnyMapSCPtr"
            java.lang.String[] r4 = new java.lang.String[]{r4, r3}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            java.lang.String r3 = "@Cast(\"const AMSCore::AnyMap*\")"
            java.lang.String[] r2 = new java.lang.String[]{r2, r3}
            org.bytedeco.javacpp.tools.Info r4 = r4.annotations(r2)
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r4.pointerTypes(r1)
            java.lang.String r4 = "AMSCore::AnyVector"
            java.lang.String r1 = "AnyVector"
            java.lang.String[] r4 = new java.lang.String[]{r4, r1}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            org.bytedeco.javacpp.tools.Info r4 = r4.skip()
            java.lang.String r1 = "com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r4.pointerTypes(r1)
            java.lang.String r4 = "AMSCore::DataBuffer"
            java.lang.String r1 = "DataBuffer"
            java.lang.String[] r4 = new java.lang.String[]{r4, r1}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            org.bytedeco.javacpp.tools.Info r4 = r4.skip()
            java.lang.String r1 = "com.apple.mediaservices.amskit.bindings.DataBuffer"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r4.pointerTypes(r1)
            java.lang.String r4 = "AMSCore::HTTPRequest"
            java.lang.String r1 = "HTTPRequest"
            java.lang.String[] r4 = new java.lang.String[]{r4, r1}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            org.bytedeco.javacpp.tools.Info r4 = r4.skip()
            java.lang.String r1 = "com.apple.mediaservices.amskit.bindings.HTTPRequest"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r4.pointerTypes(r1)
            java.lang.String r4 = "AMSCore::HTTPResponse"
            java.lang.String r1 = "HTTPResponse"
            java.lang.String[] r4 = new java.lang.String[]{r4, r1}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            org.bytedeco.javacpp.tools.Info r4 = r4.skip()
            java.lang.String r1 = "com.apple.mediaservices.amskit.bindings.HTTPResponse"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r4.pointerTypes(r1)
            java.lang.String r4 = "AMSCore::UUID"
            java.lang.String r1 = "UUID"
            java.lang.String[] r4 = new java.lang.String[]{r4, r1}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            org.bytedeco.javacpp.tools.Info r4 = r4.skip()
            java.lang.String r1 = "com.apple.mediaservices.amskit.bindings.UUID"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r4.pointerTypes(r1)
            java.lang.String r4 = "std::shared_ptr<AMSCore::BagDataSource>"
            java.lang.String r1 = "std::shared_ptr<BagDataSource>"
            java.lang.String[] r4 = new java.lang.String[]{r4, r1}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            r4.skip()
            java.lang.String r4 = "std::unique_ptr<AMSCore::IMediaAccount>"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            java.lang.String r1 = "@UniquePtr"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r4 = r4.annotations(r1)
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r4.pointerTypes(r0)
            java.lang.String r4 = "const std::vector<std::unique_ptr<AMSCore::IMediaAccount> >"
            java.lang.String r0 = "std::vector<std::unique_ptr<AMSCore::IMediaAccount> >"
            java.lang.String[] r4 = new java.lang.String[]{r4, r0}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            java.lang.String r0 = "IMediaAccountVector"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r4 = r4.pointerTypes(r0)
            org.bytedeco.javacpp.tools.Info r4 = r4.define()
            java.lang.String r0 = "// This API takes the unique ptr member and returns it in a shared ptr\n// This is needed for some other account apis\n// This also prevents the ptr from being deleted when the vector is deleted\n@Adapter(\"AMSCore::UniqueToSharedPtrAdapter<AMSCore::IMediaAccount>\")\n@Name(\"at\")\npublic native com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor\ntoShared( @Cast(\"size_t\") long i);"
            r4.javaText(r0)
            java.lang.String r4 = "std::vector<std::string>"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            java.lang.String r0 = "StringVector"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r4 = r4.pointerTypes(r0)
            r4.define()
            java.lang.String r4 = "std::vector<std::uint64_t>"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            java.lang.String r0 = "LongVector"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r4 = r4.pointerTypes(r0)
            r4.define()
            java.lang.String r4 = "std::set<char>"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            java.lang.String r0 = "CharSet"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r4 = r4.pointerTypes(r0)
            r4.define()
            java.lang.String r4 = "AMSCore::HTTPHeaders::auto"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            java.lang.String r0 = "const char *"
            java.lang.String[] r1 = new java.lang.String[]{r0}
            r4.cppTypes(r1)
            java.lang.String r4 = "AMSCore::AllowedAuthTypeHeaderValues::auto"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            java.lang.String[] r1 = new java.lang.String[]{r0}
            r4.cppTypes(r1)
            java.lang.String r4 = "AMSCore::ContentEncodings::auto"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            java.lang.String[] r1 = new java.lang.String[]{r0}
            r4.cppTypes(r1)
            java.lang.String r4 = "AMSCore::ContentTypes::auto"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r4.cppTypes(r0)
            java.lang.String r4 = "std::string_view"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            java.lang.String r0 = "StringView"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r4.pointerTypes(r0)
            java.lang.String r4 = "AMSCore::IHTTPMethod AMSCore::HTTPHeaders::toHTTPMethod(std::string_view method)"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            r4.skip()
            java.lang.String r4 = "AMSCore::toHTTPMethodFailing"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            r4.skip()
            java.lang.String r4 = "AMSCore::IHTTPMethod AMSCore::HTTPHeaders::toHTTPMethod"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            r4.skip()
            java.lang.String r4 = "IHTTPMethod AMSCore::HTTPHeaders::toHTTPMethod(std::string_view method)"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            r4.skip()
            java.lang.String r4 = "IHTTPMethod AMSCore::HTTPHeaders::toHTTPMethod"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            r4.skip()
            java.lang.String r4 = "int AMSCore::HTTPHeaders::toHTTPMethod(std::string_view method)"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            r4.skip()
            java.lang.String r4 = "int toHTTPMethod(std::string_view method)"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            r4.skip()
            java.lang.String r4 = "int toHTTPMethod"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            r4.skip()
            java.lang.String r4 = "AMSCore::AccountSaveOption"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            r4.enumerate()
            java.lang.String r4 = "AMSCore::IAccountProvider"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            org.bytedeco.javacpp.tools.Info r4 = r4.skip()
            java.lang.String r0 = "com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r4.pointerTypes(r0)
            java.lang.String r4 = "AMSCore::IFairPlayCoreProvider"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            org.bytedeco.javacpp.tools.Info r4 = r4.skip()
            java.lang.String r0 = "com.apple.mediaservices.amskit.bindings.FairPlayCoreProviderImpl"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r4.pointerTypes(r0)
            java.lang.String r4 = "AMSCore::IHTTPProvider"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            org.bytedeco.javacpp.tools.Info r4 = r4.skip()
            java.lang.String r0 = "com.apple.mediaservices.amskit.bindings.IAndroidHTTPProvider"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r4.pointerTypes(r0)
            java.lang.String r4 = "AMSCore::JsonData::EncodeOptions"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            org.bytedeco.javacpp.tools.Info r4 = r4.enumerate()
            java.lang.String r0 = "@Cast(\"AMSCore::JsonData::EncodeOptions\")"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r4 = r4.annotations(r0)
            java.lang.String r0 = "byte"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r4.pointerTypes(r0)
            java.lang.String r4 = "AMSCore::IdMSBackfillAuthenticationTask::Internal::perform"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            r4.skip()
            java.lang.String r4 = "AMSCore::SignOutTask::Internal::perform"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r4 = r5.Info(r4)
            r4.skip()
            return
    }

    public final void generateAuthentication(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r13) {
            r12 = this;
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r13, r1)
            java.lang.String r1 = "std::optional<AMSCore::AuthContext>"
            java.lang.String r2 = "std::optional<AuthContext>"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            org.bytedeco.javacpp.tools.Info r1 = r13.Info(r1)
            java.lang.String r2 = "AuthContextOptional"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r2)
            r1.define()
            java.lang.String r1 = "AMSCore::AuthContext"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r13.Info(r1)
            r1.skipDefaults()
            java.lang.String r1 = "AMSCore::AuthContext::getOrigin"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r13.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::AuthContext::AuthContext(AMSCore::AuthContext::Origin)"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r13.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::AuthContext::CIP"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r13.Info(r1)
            java.lang.String r2 = "AuthContext.CIP"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            java.lang.String r1 = "AMSCore::AuthContext::PurchaseOrFreeTrial"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r13.Info(r1)
            java.lang.String r2 = "AuthContext.PurchaseOrFreeTrial"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            java.lang.String r1 = "AMSCore::AuthContext::Organic"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r13.Info(r1)
            java.lang.String r2 = "AuthContext.Organic"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            r10 = 496(0x1f0, float:6.95E-43)
            r11 = 0
            java.lang.String r1 = "AMSCore::AuthContext::CIP"
            java.lang.String r2 = "AuthContext.CIP"
            java.lang.String r3 = "AuthContextCIP"
            java.lang.String r4 = "AuthContext.CIP"
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r0 = r13
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.String r1 = "AMSCore::AuthContext::PurchaseOrFreeTrial"
            java.lang.String r2 = "AuthContext.PurchaseOrFreeTrial"
            java.lang.String r3 = "AuthContextPurchaseOrFreeTrial"
            java.lang.String r4 = "AuthContext.PurchaseOrFreeTrial"
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.String r1 = "AMSCore::AuthContext::Organic"
            java.lang.String r2 = "AuthContext.Organic"
            java.lang.String r3 = "AuthContextOrganic"
            java.lang.String r4 = "AuthContext.Organic"
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.String r1 = "AMSCore::CommerceAuthenticateTask::Options"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r13.Info(r1)
            java.lang.String r2 = "CommerceAuthenticateTaskOptions"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            java.lang.String r1 = "AMSCore::CommerceAuthenticateTask::OptionsBuilder"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r13.Info(r1)
            java.lang.String r2 = "CommerceAuthenticateTaskOptionsBuilder"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            java.lang.String r1 = "AMSCore::CredentialsAuthenticateTask::Options"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r13.Info(r1)
            java.lang.String r2 = "CredentialsAuthenticateTaskOptions"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            java.lang.String r1 = "AMSCore::CredentialsAuthenticateTask::perform"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r13.Info(r1)
            java.lang.String r2 = "@Namespace(\"AMSCore::CredentialsAuthenticateTask\")\n@ByVal\npublic static native AuthenticateResultTask perform(\n    @ByVal Session session,\n    @ByRef(true) CredentialsAuthenticateTaskOptions options);"
            r1.javaText(r2)
            java.lang.String r1 = "AMSCore::CredentialsAuthenticateTask::OptionsBuilder"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r13.Info(r1)
            java.lang.String r2 = "CredentialsAuthenticateTaskOptionsBuilder"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            java.lang.String r1 = "AMSCore::CredentialsAuthenticateTask::OptionsBuilder::withSRPClient"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r13.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::IInterruptHandler"
            java.lang.String[] r2 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r2 = r13.Info(r2)
            org.bytedeco.javacpp.tools.Info r1 = r2.cppText(r1)
            org.bytedeco.javacpp.tools.Info r1 = r1.skip()
            java.lang.String r2 = "com.apple.mediaservices.amskit.authentication.IInterruptHandlerAdaptor"
            java.lang.String[] r3 = new java.lang.String[]{r2}
            r1.pointerTypes(r3)
            java.lang.String r1 = "std::shared_ptr<AMSCore::IInterruptHandler>"
            java.lang.String r3 = "std::shared_ptr<IInterruptHandler>"
            java.lang.String[] r1 = new java.lang.String[]{r1, r3}
            org.bytedeco.javacpp.tools.Info r1 = r13.Info(r1)
            java.lang.String r3 = "@SharedPtr"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            org.bytedeco.javacpp.tools.Info r1 = r1.annotations(r3)
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            java.lang.String r1 = "IHTTPHeader"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r13.Info(r1)
            java.lang.String r2 = "String"
            java.lang.String[] r3 = new java.lang.String[]{r2}
            r1.pointerTypes(r3)
            java.lang.String r1 = "std::optional<IHTTPParameter>"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r13.Info(r1)
            java.lang.String r3 = "@OptionalStringAdapter"
            java.lang.String r4 = "@androidx.annotation.Nullable"
            java.lang.String[] r3 = new java.lang.String[]{r3, r4}
            org.bytedeco.javacpp.tools.Info r1 = r1.annotations(r3)
            java.lang.String[] r3 = new java.lang.String[]{r2}
            r1.pointerTypes(r3)
            java.lang.String r1 = "IHTTPParameter"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r13.Info(r1)
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            java.lang.String r1 = "AMSCore::CredentialsAuthenticateTask::Options::getHandler"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r13.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::CredentialsAuthenticateTask::Options::getSRPClient"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r13.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::CommerceAuthenticateTask::Options::getHandler"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r0 = r13.Info(r1)
            r0.skip()
            return
    }

    public final void generateBagValue(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r17) {
            r16 = this;
            r0 = r17
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r0, r1)
            java.lang.String r1 = "AMSCore::BagService::Key"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String r2 = "@StdString"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.annotations(r2)
            java.lang.String r2 = "String"
            java.lang.String[] r3 = new java.lang.String[]{r2}
            r1.pointerTypes(r3)
            java.lang.String r1 = "AMSCore::BagService::ChangedObserver"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String r3 = "BagUtils.ChangeObserver"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r1.pointerTypes(r3)
            java.lang.String r1 = "AMSCore::BagService::Changes"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String r3 = "BagUtils.Changes"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r1.pointerTypes(r3)
            java.lang.String r1 = "std::unordered_set<AMSCore::BagService::Key>"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String r3 = "BagUtils.StringSet"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r1.pointerTypes(r3)
            java.lang.String r1 = "AMSCore::BagService::ChangedObserverToken"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String r3 = "BagUtils.ChangeObserverToken"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r1.pointerTypes(r3)
            java.lang.String r1 = "AMSCore::BagService::getBundleInfo"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::BagService::InvalidatedObserverToken"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String r3 = "BagUtils.InvalidatedObserverToken"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r1.pointerTypes(r3)
            java.lang.String r1 = "AMSCore::BagService::InvalidatedObserver"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String r3 = "BagUtils.InvalidatedObserver"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r1.pointerTypes(r3)
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.String r1 = "bool"
            java.lang.String r3 = "Bool"
            r4.<init>(r1, r3)
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r1 = "double"
            java.lang.String r3 = "Double"
            r5.<init>(r1, r3)
            kotlin.Pair r6 = new kotlin.Pair
            java.lang.String r1 = "std::int64_t"
            java.lang.String r3 = "Int"
            r6.<init>(r1, r3)
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.String r1 = "AMSCore::AnyMap"
            java.lang.String r3 = "AnyMap"
            r7.<init>(r1, r3)
            kotlin.Pair r8 = new kotlin.Pair
            java.lang.String r1 = "AMSCore::URL"
            java.lang.String r3 = "AMSURL"
            r8.<init>(r1, r3)
            kotlin.Pair r9 = new kotlin.Pair
            java.lang.String r3 = "AMSCore::AnyVector"
            java.lang.String r10 = "AnyVector"
            r9.<init>(r3, r10)
            kotlin.Pair r10 = new kotlin.Pair
            java.lang.String r3 = "std::string"
            r10.<init>(r3, r2)
            kotlin.Pair r11 = new kotlin.Pair
            java.lang.String r2 = "AMSCore::Any"
            java.lang.String r3 = "AnyImpl"
            r11.<init>(r2, r3)
            kotlin.Pair[] r2 = new kotlin.Pair[]{r4, r5, r6, r7, r8, r9, r10, r11}
            java.util.List r2 = p042bi.o.t(r2)
            java.lang.String r3 = "AMSCore::BagValue"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            org.bytedeco.javacpp.tools.Info r3 = r0.Info(r3)
            r3.skipDefaults()
            java.lang.String r3 = "std::shared_ptr<const AMSCore::IMediaAccount>"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            org.bytedeco.javacpp.tools.Info r3 = r0.Info(r3)
            java.lang.String r4 = "@SharedPtr"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r3 = r3.annotations(r4)
            java.lang.String r4 = "com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            r3.pointerTypes(r4)
            java.lang.String r3 = "AMSCore::StringUtils::URLTemplateValueFromKey"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            org.bytedeco.javacpp.tools.Info r3 = r0.Info(r3)
            r3.skip()
            java.lang.String r3 = "AMSCore::BagValue::getURLValue(std::shared_ptr<const AMSCore::IMediaAccount>)"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            org.bytedeco.javacpp.tools.Info r3 = r0.Info(r3)
            r3.skip()
            java.lang.String r3 = "URL"
            java.lang.String[] r1 = new java.lang.String[]{r1, r3}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            org.bytedeco.javacpp.tools.Info r1 = r1.skip()
            java.lang.String r3 = "com.apple.mediaservices.amskit.bindings.AMSURL"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r1.pointerTypes(r3)
            java.lang.String r1 = "AMSCore::BagValue::getUnsignedIntValue"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            r1.skip()
            java.lang.String r1 = "std::shared_ptr<IDataProvider>"
            java.lang.String r3 = "std::shared_ptr<AMSCore::IDataProvider>"
            java.lang.String[] r1 = new java.lang.String[]{r1, r3}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            r1.skip()
            java.util.Iterator r14 = r2.iterator()
        L16c:
            boolean r1 = r14.hasNext()
            if (r1 == 0) goto L1ef
            java.lang.Object r1 = r14.next()
            kotlin.Pair r1 = (kotlin.Pair) r1
            java.lang.Object r2 = r1.component1()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r1.component2()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r3 = "BagValueItem"
            java.lang.String r3 = A.b.e(r3, r1)
            java.lang.String r1 = "AMSCore::BagValue::Item<"
            r4 = 62
            java.lang.String r5 = J3.J.c(r4, r1, r2)
            java.lang.String[] r5 = new java.lang.String[]{r5}
            org.bytedeco.javacpp.tools.Info r5 = r0.Info(r5)
            java.lang.String[] r6 = new java.lang.String[]{r3}
            org.bytedeco.javacpp.tools.Info r5 = r5.pointerTypes(r6)
            r5.skipDefaults()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "AMSCore::Task<AMSCore::BagValue::Item<"
            r5.<init>(r6)
            r5.append(r2)
            java.lang.String r6 = "> >"
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            java.lang.String[] r5 = new java.lang.String[]{r5}
            org.bytedeco.javacpp.tools.Info r5 = r0.Info(r5)
            java.lang.String r6 = "Task"
            java.lang.String r6 = A.c.d(r3, r6)
            java.lang.String[] r6 = new java.lang.String[]{r6}
            r5.pointerTypes(r6)
            java.lang.String r1 = J3.J.c(r4, r1, r2)
            java.lang.String r2 = "BagValue."
            java.lang.String r4 = A.b.e(r2, r3)
            java.lang.String r2 = A.b.e(r2, r3)
            r12 = 2032(0x7f0, float:2.847E-42)
            r13 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r15 = r4
            r4 = r2
            r2 = r15
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeTaskAndExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r0 = r17
            goto L16c
        L1ef:
            return
    }

    public final void generateExternalAppIntegrityProvider(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r15) {
            r14 = this;
            java.lang.String r14 = "<this>"
            kotlin.jvm.internal.l.g(r15, r14)
            java.lang.String r14 = "AMSCore::IExternalAppIntegrityProvider"
            java.lang.String[] r14 = new java.lang.String[]{r14}
            org.bytedeco.javacpp.tools.Info r14 = r15.Info(r14)
            r14.virtualize()
            java.lang.String r14 = "AMSCore::IExternalAppIntegrityProvider::IExternalAppIntegrityProvider"
            java.lang.String[] r14 = new java.lang.String[]{r14}
            org.bytedeco.javacpp.tools.Info r14 = r15.Info(r14)
            java.lang.String r0 = "@SharedPtr"
            java.lang.String r1 = "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aIExternalAppIntegrityProvider>\")"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            r14.annotations(r0)
            java.lang.String r14 = "AMSCore::ServiceProvider<IExternalAppIntegrityProvider>"
            java.lang.String r0 = "AMSCore::ServiceProvider<AMSCore::IExternalAppIntegrityProvider>"
            java.lang.String[] r14 = new java.lang.String[]{r14, r0}
            org.bytedeco.javacpp.tools.Info r14 = r15.Info(r14)
            java.lang.String r0 = "Pointer"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r14.pointerTypes(r0)
            java.lang.String r14 = "AMSCore::IExternalAppIntegrityProvider::Ignore"
            java.lang.String[] r14 = new java.lang.String[]{r14}
            org.bytedeco.javacpp.tools.Info r14 = r15.Info(r14)
            r14.skip()
            java.lang.String r14 = "AMSCore::IExternalAppIntegrityProvider::Result"
            java.lang.String[] r14 = new java.lang.String[]{r14}
            org.bytedeco.javacpp.tools.Info r14 = r15.Info(r14)
            r14.skip()
            java.lang.String r14 = "AMSCore::IExternalAppIntegrityProvider::makeDefault"
            java.lang.String[] r14 = new java.lang.String[]{r14}
            org.bytedeco.javacpp.tools.Info r14 = r15.Info(r14)
            r14.skip()
            java.lang.String r14 = "IExternalAppIntegrityProvider::AppIntegrityData"
            java.lang.String r0 = "AppIntegrityData"
            java.lang.String r1 = "AMSCore::IExternalAppIntegrityProvider::AppIntegrityData"
            java.lang.String[] r14 = new java.lang.String[]{r1, r14, r0}
            org.bytedeco.javacpp.tools.Info r14 = r15.Info(r14)
            java.lang.String r0 = "IExternalAppIntegrityProvider.AppIntegrityData"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r14.pointerTypes(r0)
            java.lang.String r14 = "std::optional<AMSCore::IExternalAppIntegrityProvider::AppIntegrityData>"
            java.lang.String r0 = "std::optional<IExternalAppIntegrityProvider::AppIntegrityData>"
            java.lang.String[] r14 = new java.lang.String[]{r14, r0}
            org.bytedeco.javacpp.tools.Info r14 = r15.Info(r14)
            java.lang.String r0 = "AppIntegrityDataOptional"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r14 = r14.pointerTypes(r0)
            r14.define()
            r12 = 1916(0x77c, float:2.685E-42)
            r13 = 0
            java.lang.String r1 = "std::optional<AMSCore::IExternalAppIntegrityProvider::AppIntegrityData>"
            java.lang.String r2 = "AppIntegrityDataOptional"
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 1
            r9 = 0
            r10 = 0
            r11 = 0
            r0 = r15
            org.bytedeco.javacpp.tools.Info r14 = com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeTaskAndExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            java.lang.String r15 = "@StdMove"
            java.lang.String[] r1 = new java.lang.String[]{r15}
            r14.annotations(r1)
            java.lang.String r14 = "AMSCore::Task<std::optional<AMSCore::IExternalAppIntegrityProvider::AppIntegrityData> >"
            java.lang.String r1 = "Task<std::optional<AMSCore::IExternalAppIntegrityProvider::AppIntegrityData> >"
            java.lang.String[] r14 = new java.lang.String[]{r14, r1}
            org.bytedeco.javacpp.tools.Info r14 = r0.Info(r14)
            java.lang.String r0 = "AppIntegrityDataOptionalTask"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r14 = r14.pointerTypes(r0)
            java.lang.String[] r15 = new java.lang.String[]{r15}
            r14.annotations(r15)
            return
    }

    public final void generateFPDIProvider(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r15) {
            r14 = this;
            java.lang.String r14 = "<this>"
            kotlin.jvm.internal.l.g(r15, r14)
            java.lang.String r14 = "AMSCore::ServiceProvider<IFairPlayDeviceIdentityProvider>"
            java.lang.String r0 = "AMSCore::ServiceProvider<AMSCore::IFairPlayDeviceIdentityProvider>"
            java.lang.String[] r14 = new java.lang.String[]{r14, r0}
            org.bytedeco.javacpp.tools.Info r14 = r15.Info(r14)
            java.lang.String r0 = "Pointer"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r14.pointerTypes(r0)
            java.lang.String r14 = "AMSCore::IFairPlayDeviceIdentityProvider"
            java.lang.String[] r0 = new java.lang.String[]{r14}
            org.bytedeco.javacpp.tools.Info r0 = r15.Info(r0)
            org.bytedeco.javacpp.tools.Info r0 = r0.skipDefaults()
            r0.purify()
            java.lang.String r0 = "FairPlayDeviceIdentityProvider.hpp"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r15.Info(r0)
            java.lang.String r1 = ".*operator<<.*"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r0 = r0.linePatterns(r1)
            r0.skip()
            java.lang.String r0 = "AMSCore::IFairPlayDeviceIdentityProvider::sign"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r15.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::IFairPlayDeviceIdentityProvider::FairPlayDeviceIdentityType"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r15.Info(r0)
            r0.enumerate()
            java.lang.String r0 = "std::shared_ptr<AMSCore::IFairPlayDeviceIdentityProvider>"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r15.Info(r0)
            java.lang.String r1 = "@SharedPtr"
            java.lang.String r2 = "@Cast({\"\", \"std::shared_ptr<AMSCore::IFairPlayDeviceIdentityProvider>\"})"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            org.bytedeco.javacpp.tools.Info r0 = r0.annotations(r1)
            java.lang.String r1 = "FairPlayDeviceIdentityProviderImpl"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r0.pointerTypes(r1)
            com.apple.mediaservices.amskit.bindings.StorageType$SharedPointer r8 = new com.apple.mediaservices.amskit.bindings.StorageType$SharedPointer
            r8.<init>(r14)
            r12 = 464(0x1d0, float:6.5E-43)
            r13 = 0
            java.lang.String r3 = "std::shared_ptr<AMSCore::IFairPlayDeviceIdentityProvider>"
            java.lang.String r4 = "FairPlayDeviceIdentityProviderImpl"
            java.lang.String r5 = "IFairPlayDeviceIdentityProvider"
            java.lang.String r6 = "FairPlayDeviceIdentityProviderImpl"
            r7 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r2 = r15
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeExpectedInfo$default(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return
    }

    public final void generateIBag(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r16) {
            r15 = this;
            r0 = r16
            java.lang.String r15 = "<this>"
            kotlin.jvm.internal.l.g(r0, r15)
            java.lang.String r15 = "std::vector<std::unique_ptr<AMSCore::HTTPCookie> >"
            java.lang.String r1 = "std::vector<std::unique_ptr<HTTPCookie> >"
            java.lang.String[] r15 = new java.lang.String[]{r15, r1}
            org.bytedeco.javacpp.tools.Info r15 = r0.Info(r15)
            r15.skip()
            java.lang.String r15 = "std::shared_ptr<IMediaAccount>"
            java.lang.String r1 = "std::shared_ptr<AMSCore::IMediaAccount>"
            java.lang.String[] r15 = new java.lang.String[]{r15, r1}
            org.bytedeco.javacpp.tools.Info r15 = r0.Info(r15)
            java.lang.String r14 = "@SharedPtr @ByPtr"
            java.lang.String[] r1 = new java.lang.String[]{r14}
            org.bytedeco.javacpp.tools.Info r15 = r15.annotations(r1)
            java.lang.String r1 = "com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r15.pointerTypes(r1)
            com.apple.mediaservices.amskit.bindings.StorageType$SharedPointer r5 = new com.apple.mediaservices.amskit.bindings.StorageType$SharedPointer
            java.lang.String r15 = "AMSCore::IBag"
            r5.<init>(r15)
            r12 = 2024(0x7e8, float:2.836E-42)
            r13 = 0
            java.lang.String r1 = "std::shared_ptr<AMSCore::IBag>"
            java.lang.String r2 = "IBag"
            java.lang.String r3 = "IBag"
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeTaskAndExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            java.lang.String r15 = "std::shared_ptr<AMSCore::IBag>"
            java.lang.String r1 = "std::shared_ptr<IBag>"
            java.lang.String[] r15 = new java.lang.String[]{r15, r1}
            org.bytedeco.javacpp.tools.Info r15 = r0.Info(r15)
            java.lang.String[] r1 = new java.lang.String[]{r14}
            org.bytedeco.javacpp.tools.Info r15 = r15.annotations(r1)
            java.lang.String r1 = "IBag"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r15.pointerTypes(r1)
            r10 = 508(0x1fc, float:7.12E-43)
            java.lang.String r1 = "bool"
            java.lang.String r2 = "Boolean"
            r3 = 0
            r5 = 0
            r8 = 0
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.String r1 = "double"
            java.lang.String r2 = "Double"
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.String r1 = "std::int64_t"
            java.lang.String r2 = "Long"
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r12 = 1916(0x77c, float:2.685E-42)
            java.lang.String r1 = "std::string"
            java.lang.String r2 = "String"
            r8 = 1
            r10 = 0
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeTaskAndExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r10 = 508(0x1fc, float:7.12E-43)
            java.lang.String r1 = "std::uint64_t"
            java.lang.String r2 = "Long"
            r8 = 0
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.String r1 = "std::uint32_t"
            java.lang.String r2 = "Integer"
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.String r1 = "std::uint8_t"
            java.lang.String r2 = "Byte"
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return
    }

    public final void generateITFEProvider(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r2) {
            r1 = this;
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r2, r1)
            java.lang.String r1 = "AMSCore::ServiceProvider<ITFEProvider>"
            java.lang.String r0 = "AMSCore::ServiceProvider<AMSCore::ITFEProvider>"
            java.lang.String[] r1 = new java.lang.String[]{r1, r0}
            org.bytedeco.javacpp.tools.Info r1 = r2.Info(r1)
            java.lang.String r0 = "Pointer"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r1.pointerTypes(r0)
            java.lang.String r1 = "std::shared_ptr<AMSCore::ITFEProvider>"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r2.Info(r1)
            java.lang.String r0 = "@SharedPtr"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r1 = r1.annotations(r0)
            java.lang.String r0 = "ITFEProvider"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r1.pointerTypes(r0)
            java.lang.String r1 = "AMSCore::ITFEProvider"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r2.Info(r1)
            org.bytedeco.javacpp.tools.Info r1 = r1.skipDefaults()
            r1.purify()
            java.lang.String r1 = "AMSCore::ITFEProvider::ITFEProvider"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r2.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::ITFEProvider::makeDefault"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r2.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::ITFEProvider::getITFECookie"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r2.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::ITFEProvider::validateITFE"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r2.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::ITFEProvider::getITFEs"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r2.Info(r1)
            java.lang.String r2 = "public native @ByVal @NoException(true) ExpectedStringVector getITFEs();"
            r1.javaText(r2)
            return
    }

    public final void generateIdMS(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r15) {
            r14 = this;
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r15, r1)
            java.lang.String r1 = "AMSCore::IdMS::Environment"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            org.bytedeco.javacpp.tools.Info r1 = r1.enumerate()
            java.lang.String r2 = "byte"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r2)
            java.lang.String r2 = "@Cast(\"AMSCore::IdMS::Environment\")"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.annotations(r2)
            java.lang.String r1 = "AMSCore::IdMS::BagKey"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::IdMS::RemoteBag::config"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::IdMS::RemoteBag"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            java.lang.String r2 = "IdMSRemoteBag"
            java.lang.String[] r3 = new java.lang.String[]{r2}
            r1.pointerTypes(r3)
            java.lang.String r1 = "std::shared_ptr<const AMSCore::IdMS::RemoteBag>"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            java.lang.String r3 = "@SharedPtr(\"const AMSCore::IdMS::RemoteBag\")"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            org.bytedeco.javacpp.tools.Info r1 = r1.annotations(r3)
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            com.apple.mediaservices.amskit.bindings.StorageType$SharedPointer r5 = new com.apple.mediaservices.amskit.bindings.StorageType$SharedPointer
            java.lang.String r1 = "const AMSCore::IdMS::RemoteBag"
            r5.<init>(r1)
            r12 = 2016(0x7e0, float:2.825E-42)
            r13 = 0
            java.lang.String r1 = "std::shared_ptr<const AMSCore::IdMS::RemoteBag>"
            java.lang.String r2 = "IdMSRemoteBag"
            java.lang.String r3 = "IdMSRemoteBag"
            java.lang.String r4 = "IdMSRemoteBag"
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r0 = r15
            org.bytedeco.javacpp.tools.Info r1 = com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeTaskAndExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            java.lang.String r2 = "@StdMove"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.annotations(r2)
            java.lang.String r1 = "AMSCore::IdMS::StaticBag"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            java.lang.String r2 = "IdMSStaticBag"
            java.lang.String[] r3 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r3)
            r1.skipDefaults()
            java.lang.String r1 = "AMSCore::IdMS::StaticBag::Urls"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::IdMS::StaticBag::StaticBag"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::IdMS::StaticBag::getUrls"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::IdMS::StaticBag::auto"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            java.lang.String r3 = "String"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r1.cppTypes(r3)
            java.lang.String r1 = "std::shared_ptr<const AMSCore::IdMS::StaticBag>"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            java.lang.String r3 = "@Cast(\"const AMSCore::IdMS:StaticBag:*\")"
            java.lang.String r4 = "@SharedPtr"
            java.lang.String[] r3 = new java.lang.String[]{r4, r3}
            org.bytedeco.javacpp.tools.Info r1 = r1.annotations(r3)
            java.lang.String[] r3 = new java.lang.String[]{r2}
            r1.pointerTypes(r3)
            java.lang.String r1 = "AMSCore::IdMS::BagService"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            java.lang.String r3 = "IdMSBagService"
            java.lang.String[] r5 = new java.lang.String[]{r3}
            r1.pointerTypes(r5)
            java.lang.String r1 = "std::shared_ptr<AMSCore::IdMS::BagService>"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            java.lang.String[] r5 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r1 = r1.annotations(r5)
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r1.pointerTypes(r3)
            java.lang.String r1 = "std::shared_ptr<AMSCore::IdMS::StaticBag>"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            java.lang.String[] r3 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r1 = r1.annotations(r3)
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            java.lang.String r1 = "AMSCore::IdMS::BagSource"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            java.lang.String r2 = "IdMSBagSource"
            java.lang.String[] r3 = new java.lang.String[]{r2}
            r1.pointerTypes(r3)
            java.lang.String r1 = "std::shared_ptr<AMSCore::IdMS::BagSource>"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            java.lang.String[] r3 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r1 = r1.annotations(r3)
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            java.lang.String r1 = "AMSCore::IdMS::BagKey::GSService"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::IdMS::BagKey::MidFinishProvisioning"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::IdMS::BagKey::MidStartProvisioning"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::IdMS::BagKey::MidSyncMachine"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::IdMS::BagKey::PostData"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::IdMS::BagKey::SignOut"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::IdMS::BagKey::TokenUpgrade"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            r1.skip()
            com.apple.mediaservices.amskit.bindings.StorageType$SharedPointer r5 = new com.apple.mediaservices.amskit.bindings.StorageType$SharedPointer
            java.lang.String r1 = "const AMSCore::IdMS::StaticBag"
            r5.<init>(r1)
            r12 = 1932(0x78c, float:2.707E-42)
            java.lang.String r1 = "std::shared_ptr<const AMSCore::IdMS::StaticBag>"
            java.lang.String r2 = "IdMSStaticBag"
            r3 = 0
            r4 = 0
            java.lang.String r6 = "ExpectedIdMSStaticBag"
            java.lang.String r7 = "IdMSStaticBagTask"
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeTaskAndExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            java.lang.String r1 = "AMSCore::IdMS::NetworkSource"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r0 = r15.Info(r1)
            java.lang.String r1 = "IdMSNetworkSource"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r0.pointerTypes(r1)
            return
    }

    public final void generateSession(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r14) {
            r13 = this;
            java.lang.String r13 = "<this>"
            kotlin.jvm.internal.l.g(r14, r13)
            java.lang.String r13 = "AMSCore::Session::get<AMSCore::IAccountProvider>"
            java.lang.String[] r13 = new java.lang.String[]{r13}
            org.bytedeco.javacpp.tools.Info r13 = r14.Info(r13)
            java.lang.String r0 = "getAccountProvider"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r13.javaNames(r0)
            java.lang.String r13 = "AMSCore::Session::get<AMSCore::IFairPlayCoreProvider>"
            java.lang.String[] r13 = new java.lang.String[]{r13}
            org.bytedeco.javacpp.tools.Info r13 = r14.Info(r13)
            java.lang.String r0 = "getFairPlayCoreProvider"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r13.javaNames(r0)
            java.lang.String r13 = "AMSCore::Session::get<AMSCore::IExternalAppIntegrityProvider>"
            java.lang.String[] r13 = new java.lang.String[]{r13}
            org.bytedeco.javacpp.tools.Info r13 = r14.Info(r13)
            java.lang.String r0 = "getExternalAppIntegrityProvider"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r13 = r13.javaNames(r0)
            java.lang.String r0 = "public native @SharedPtr @Name(\"get<AMSCore::IExternalAppIntegrityProvider>\") @NoException(true) IExternalAppIntegrityProvider getExternalAppIntegrityProvider();"
            r13.javaText(r0)
            java.lang.String r13 = "AMSCore::Session::set<AMSCore::IExternalAppIntegrityProvider>"
            java.lang.String[] r13 = new java.lang.String[]{r13}
            org.bytedeco.javacpp.tools.Info r13 = r14.Info(r13)
            java.lang.String r0 = "setExternalAppIntegrityProvider"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r13.javaNames(r0)
            java.lang.String r13 = "std::shared_ptr<AMSCore::IExternalAppIntegrityProvider>"
            java.lang.String[] r13 = new java.lang.String[]{r13}
            org.bytedeco.javacpp.tools.Info r13 = r14.Info(r13)
            java.lang.String r0 = "@SharedPtr"
            java.lang.String[] r1 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r13 = r13.annotations(r1)
            java.lang.String r1 = "IExternalAppIntegrityProvider"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r13.pointerTypes(r1)
            java.lang.String r13 = "AMSCore::Session::get<AMSCore::IFairPlayDeviceIdentityProvider>"
            java.lang.String[] r13 = new java.lang.String[]{r13}
            org.bytedeco.javacpp.tools.Info r13 = r14.Info(r13)
            java.lang.String r1 = "getFairPlayDeviceIdentityProvider"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r13 = r13.javaNames(r1)
            java.lang.String r1 = "public native @SharedPtr @Name(\"get<AMSCore::IFairPlayDeviceIdentityProvider>\") @NoException(true) FairPlayDeviceIdentityProviderImpl getFairPlayDeviceIdentityProvider();"
            r13.javaText(r1)
            java.lang.String r13 = "AMSCore::Session::set<AMSCore::IFairPlayDeviceIdentityProvider>"
            java.lang.String[] r13 = new java.lang.String[]{r13}
            org.bytedeco.javacpp.tools.Info r13 = r14.Info(r13)
            java.lang.String r1 = "setFairPlayDeviceIdentityProvider"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r13.javaNames(r1)
            java.lang.String r13 = "AMSCore::Session::set<AMSCore::IAnisetteProvider>"
            java.lang.String[] r13 = new java.lang.String[]{r13}
            org.bytedeco.javacpp.tools.Info r13 = r14.Info(r13)
            java.lang.String r1 = "setAnisetteProvider"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r13.javaNames(r1)
            java.lang.String r13 = "AMSCore::Session::get<AMSCore::IAnisetteProvider>"
            java.lang.String[] r13 = new java.lang.String[]{r13}
            org.bytedeco.javacpp.tools.Info r13 = r14.Info(r13)
            java.lang.String r1 = "getAnisetteProvider"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r13.javaNames(r1)
            java.lang.String r13 = "AMSCore::Session::get<AMSCore::IMescalProvider>"
            java.lang.String[] r13 = new java.lang.String[]{r13}
            org.bytedeco.javacpp.tools.Info r13 = r14.Info(r13)
            java.lang.String r1 = "getMescalProvider"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r13 = r13.javaNames(r1)
            java.lang.String r1 = "public native @SharedPtr @Name(\"get<AMSCore::IMescalProvider>\") @NoException(true) MescalProviderImpl getMescalProvider();"
            r13.javaText(r1)
            java.lang.String r13 = "std::shared_ptr<AMSCore::IMescalProvider>"
            java.lang.String[] r13 = new java.lang.String[]{r13}
            org.bytedeco.javacpp.tools.Info r13 = r14.Info(r13)
            java.lang.String[] r1 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r13 = r13.annotations(r1)
            java.lang.String r1 = "MescalProviderImpl"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r13.pointerTypes(r1)
            java.lang.String r13 = "std::shared_ptr<AMSCore::IFairPlayDeviceIdentityProvider>"
            java.lang.String[] r13 = new java.lang.String[]{r13}
            org.bytedeco.javacpp.tools.Info r13 = r14.Info(r13)
            java.lang.String[] r1 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r13 = r13.annotations(r1)
            java.lang.String r1 = "FairPlayDeviceIdentityProviderImpl"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r13.pointerTypes(r1)
            java.lang.String r13 = "std::shared_ptr<AMSCore::IFairPlayCoreProvider>"
            java.lang.String[] r13 = new java.lang.String[]{r13}
            org.bytedeco.javacpp.tools.Info r13 = r14.Info(r13)
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r13 = r13.annotations(r0)
            java.lang.String r0 = "com.apple.mediaservices.amskit.bindings.FairPlayCoreProviderImpl"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r13.pointerTypes(r0)
            java.lang.String r13 = "AMSCore::Session::get<AMSCore::IMetricsProvider>"
            java.lang.String[] r13 = new java.lang.String[]{r13}
            org.bytedeco.javacpp.tools.Info r13 = r14.Info(r13)
            java.lang.String r0 = "getMetricsProvider"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r13.javaNames(r0)
            java.lang.String r13 = "AMSCore::Session::get<AMSCore::IMetricsSamplingProvider>"
            java.lang.String[] r13 = new java.lang.String[]{r13}
            org.bytedeco.javacpp.tools.Info r13 = r14.Info(r13)
            java.lang.String r0 = "getMetricsSamplingProvider"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r13.javaNames(r0)
            java.lang.String r13 = "AMSCore::Session::get<AMSCore::IMetricsIdentifierProvider>"
            java.lang.String[] r13 = new java.lang.String[]{r13}
            org.bytedeco.javacpp.tools.Info r13 = r14.Info(r13)
            java.lang.String r0 = "getMetricsIdentifierProvider"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r13.javaNames(r0)
            java.lang.String r13 = "AMSCore::Session::get<AMSCore::ITFEProvider>"
            java.lang.String[] r13 = new java.lang.String[]{r13}
            org.bytedeco.javacpp.tools.Info r13 = r14.Info(r13)
            java.lang.String r0 = "getITFEProvider"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r13.javaNames(r0)
            r11 = 510(0x1fe, float:7.15E-43)
            r12 = 0
            java.lang.String r2 = "AMSCore::Session"
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r1 = r14
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeExpectedInfo$default(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
    }

    public final void generateUrlPatternMatcher(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r1) {
            r0 = this;
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "AMSCORE_PUBLIC std::ostream &AMSCore::operator<<(std::ostream &os, const AMSCore::URLPatternMatcher::Type &)"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r1.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::URLPatternMatcher::Type"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r1.Info(r0)
            r0.enumerate()
            java.lang.String r0 = "Expected<AMSCore::URLPatternMatcher::Type>"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r1.Info(r0)
            java.lang.String r1 = "@ExpectedEnumAdapter"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r0 = r0.annotations(r1)
            java.lang.String r1 = "ExpectedByte"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r0.pointerTypes(r1)
            return
    }

    @Override // org.bytedeco.javacpp.tools.InfoMapper
    public void map(org.bytedeco.javacpp.tools.InfoMap r4) {
            r3 = this;
            java.lang.String r0 = "infoMap"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.mediaservices.amskit.bindings.CollectInfoMaps r0 = new com.apple.mediaservices.amskit.bindings.CollectInfoMaps
            I.F0 r1 = new I.F0
            r2 = 5
            r1.<init>(r3, r2, r4)
            r0.<init>(r1)
            return
    }

    public final void mediaTokens(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r4) {
            r3 = this;
            java.lang.String r3 = "<this>"
            kotlin.jvm.internal.l.g(r4, r3)
            java.lang.String r3 = "AMSCore::MediaTokenProvider"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            org.bytedeco.javacpp.tools.Info r3 = r4.Info(r3)
            r3.skipDefaults()
            java.lang.String r3 = "AMSCore::MediaTokenStore"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            org.bytedeco.javacpp.tools.Info r3 = r4.Info(r3)
            r3.skipDefaults()
            java.lang.String r3 = "AMSCore::NetworkMediaTokenProvider"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            org.bytedeco.javacpp.tools.Info r3 = r4.Info(r3)
            r3.skipDefaults()
            java.lang.String r3 = "std::shared_ptr<AMSCore::MediaTokenProvider>"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            org.bytedeco.javacpp.tools.Info r3 = r4.Info(r3)
            java.lang.String r0 = "@SharedPtr"
            java.lang.String[] r1 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r3 = r3.annotations(r1)
            java.lang.String r1 = "MediaTokenProvider"
            java.lang.String[] r2 = new java.lang.String[]{r1}
            r3.pointerTypes(r2)
            java.lang.String r3 = "std::shared_ptr<AMSCore::MediaTokenStore>"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            org.bytedeco.javacpp.tools.Info r3 = r4.Info(r3)
            java.lang.String[] r2 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r3 = r3.annotations(r2)
            java.lang.String r2 = "MediaTokenStore"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r3.pointerTypes(r2)
            java.lang.String r3 = "std::shared_ptr<AMSCore::NetworkMediaTokenProvider>"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            org.bytedeco.javacpp.tools.Info r3 = r4.Info(r3)
            java.lang.String[] r2 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r3 = r3.annotations(r2)
            java.lang.String[] r2 = new java.lang.String[]{r1}
            r3.pointerTypes(r2)
            java.lang.String r3 = "AMSCore::MediaTokenProvider::load"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            org.bytedeco.javacpp.tools.Info r3 = r4.Info(r3)
            java.lang.String r2 = "public native @ByVal @NoException(true) MediaTokenTask load(\n    @SharedPtr @ByPtr @ByVal com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor account,\n    @StdMove @ByVal(nullValue = \"AMSCore::MediaTokenProviderOptions::Options{}\")\n    MediaTokenServiceOptions options);\n\npublic native @ByVal @NoException(true) MediaTokenTask load(\n    @SharedPtr @ByPtr @ByVal com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor account);"
            r3.javaText(r2)
            java.lang.String r3 = "AMSCore::NetworkMediaTokenProvider::load"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            org.bytedeco.javacpp.tools.Info r3 = r4.Info(r3)
            r3.javaText(r2)
            java.lang.String r3 = "AMSCore::CachedTokenProvider::load"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            org.bytedeco.javacpp.tools.Info r3 = r4.Info(r3)
            r3.javaText(r2)
            java.lang.String r3 = "AMSCore::CachedTokenProvider"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            org.bytedeco.javacpp.tools.Info r3 = r4.Info(r3)
            r3.skipDefaults()
            java.lang.String r3 = "std::shared_ptr<AMSCore::CachedTokenProvider>"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            org.bytedeco.javacpp.tools.Info r3 = r4.Info(r3)
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r3 = r3.annotations(r0)
            java.lang.String[] r0 = new java.lang.String[]{r1}
            r3.pointerTypes(r0)
            java.lang.String r3 = "AMSCore::MediaTokenProviderOptions::Options"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            org.bytedeco.javacpp.tools.Info r3 = r4.Info(r3)
            java.lang.String r0 = "MediaTokenServiceOptions"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r3.pointerTypes(r0)
            java.lang.String r3 = "AMSCore::MediaTokenProviderOptions::Options::clone"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            org.bytedeco.javacpp.tools.Info r3 = r4.Info(r3)
            r3.skip()
            java.lang.String r3 = "AMSCore::MediaTokenProviderOptions::OptionsBuilder"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            org.bytedeco.javacpp.tools.Info r3 = r4.Info(r3)
            java.lang.String r0 = "MediaTokenServiceOptionsBuilder"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r3.pointerTypes(r0)
            java.lang.String r3 = "AMSCore::MediaTokenThrottleState"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            org.bytedeco.javacpp.tools.Info r3 = r4.Info(r3)
            r3.skip()
            java.lang.String r3 = "AMSCore::MediaTokenFetchProperties"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            org.bytedeco.javacpp.tools.Info r3 = r4.Info(r3)
            r3.skip()
            java.lang.String r3 = "AMSCore::MediaTokenRefreshProperties"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            org.bytedeco.javacpp.tools.Info r3 = r4.Info(r3)
            r3.skipDefaults()
            java.lang.String r3 = "std::shared_ptr<AMSCore::BagDataSource>"
            java.lang.String r0 = "std::shared_ptr<BagDataSource>"
            java.lang.String[] r3 = new java.lang.String[]{r3, r0}
            org.bytedeco.javacpp.tools.Info r3 = r4.Info(r3)
            r3.skip()
            java.lang.String r3 = "AMSCORE_PUBLIC"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            org.bytedeco.javacpp.tools.Info r3 = r4.Info(r3)
            r0 = 0
            java.lang.String[] r1 = new java.lang.String[r0]
            org.bytedeco.javacpp.tools.Info r3 = r3.cppTypes(r1)
            java.lang.String[] r0 = new java.lang.String[r0]
            r3.annotations(r0)
            com.apple.mediaservices.amskit.bindings.ErrorCodesKt.errorCodes(r4)
            return
    }

    public final void metricsSamplingProvider(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r15) {
            r14 = this;
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r15, r1)
            java.lang.String r1 = "IMetricsSamplingProvider"
            com.apple.mediaservices.amskit.bindings.GenerateMetricsKt.generateProvider(r15, r1)
            com.apple.mediaservices.amskit.bindings.StorageType$SharedPointer r6 = new com.apple.mediaservices.amskit.bindings.StorageType$SharedPointer
            java.lang.String r1 = "AMSCore::IMetricsSamplingProvider"
            r6.<init>(r1)
            java.lang.String r1 = "Expected<std::shared_ptr<AMSCore::IMetricsSamplingProvider> >"
            java.lang.String[] r9 = new java.lang.String[]{r1}
            r10 = 208(0xd0, float:2.91E-43)
            r11 = 0
            java.lang.String r1 = "std::shared_ptr<AMSCore::IMetricsSamplingProvider>"
            java.lang.String r2 = "IMetricsSamplingProvider"
            java.lang.String r3 = "IMetricsSamplingProvider"
            java.lang.String r4 = "IMetricsSamplingProvider"
            r5 = 0
            r7 = 0
            r8 = 0
            r0 = r15
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.String r1 = "AMSCore::ClockProvider"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::internal::MetricsSamplingProvider"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::LoadURLMetricsEventConfig"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            org.bytedeco.javacpp.tools.Info r1 = r1.purify()
            r1.skipDefaults()
            r12 = 2044(0x7fc, float:2.864E-42)
            r13 = 0
            java.lang.String r1 = "AMSCore::LoadURLMetricsEventConfig"
            java.lang.String r2 = "LoadURLMetricsEventConfig"
            r3 = 0
            r4 = 0
            r6 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeTaskAndExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            java.lang.String r1 = "AMSCore::LoadURLMetricsEventConfig::cachedResponseSamplingRate"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::LoadURLMetricsEventConfig::fromJson"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::LoadURLMetricsEventConfig::samplingRate"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::LoadURLMetricsEventConfig::sessionDuration"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::LoadURLMetricsEventConfig::topic"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            r1.skip()
            java.lang.String r1 = "MetricsEventModifier::EventModifier::Sampling"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r0 = r15.Info(r1)
            r0.skip()
            return
    }
}
