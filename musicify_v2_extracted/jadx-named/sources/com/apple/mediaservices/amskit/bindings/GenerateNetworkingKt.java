package com.apple.mediaservices.amskit.bindings;

import com.apple.android.music.playback.C13449BR;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.tools.Info;
import p134G4.C1505A;
import p149Gj.C1728s;
import p196J4.C2802w1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\f\u0010\u0004\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a,\u0010\u0005\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0002\u001a\f\u0010\u000b\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\f\u0010\f\u001a\u00020\u0001*\u00020\u0002H\u0002¨\u0006\r"}, m26487d2 = {"generateNetworking", "", "Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;", "generateData", "mescalProvider", "createAnisetteProviderFunctionOverrides", "className", "", "name", "returnType", "args", "anisetteProvider", "nativeAnisetteProvider", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class GenerateNetworkingKt {
    private static final void anisetteProvider(CollectInfoMaps collectInfoMaps) {
        collectInfoMaps.Info("AMSCore::IAnisetteProvider").virtualize();
        collectInfoMaps.Info("AMSCore::BuiltInAnisetteProvider::BuiltInAnisetteProvider").annotations("@Name(\"std::make_shared<AMSCore::BuiltInAnisetteProvider>\")", "@SharedPtr");
        createAnisetteProviderFunctionOverrides(collectInfoMaps, "IAnisetteProvider", "request", "@StdMove(\"AMSCore::Task<AMSCore::INativeAnisetteProvider::OTPResponse>\") OTPResponseTask", "@Cast(\"std::uint64_t\") long dsid");
        createAnisetteProviderFunctionOverrides(collectInfoMaps, "IAnisetteProvider", "provision", "@StdMove(\"AMSCore::Task<>\") UnitTask", "@ByVal Session session,\n@ByVal DataBuffer spim,\n@Cast({\"\", \"std::shared_ptr<AMSCore::IMediaAccount>\"}) @SharedPtr(\"AMSCore::IMediaAccount\") @ByPtr @ByVal com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor account,\n@Cast(\"AMSCore::INativeAnisetteProvider::AnisetteType\") @ByVal int type,\n@Cast({\"\", \"std::shared_ptr<AMSCore::IBag>\"}) @SharedPtr(\"AMSCore::IBag\") IBag bag,\n@SharedPtr(\"const AMSCore::IBundleInfo\") @Cast({\"\", \"std::shared_ptr<const AMSCore::IBundleInfo>\"}) @ByVal BundleInfoWrapper bundleInfo");
        createAnisetteProviderFunctionOverrides(collectInfoMaps, "IAnisetteProvider", "eraseProvisioning", "@StdMove(\"AMSCore::Task<>\") UnitTask", "@Cast(\"std::uint64_t\") long dsid");
        createAnisetteProviderFunctionOverrides(collectInfoMaps, "IAnisetteProvider", "synchronize", "@StdMove(\"AMSCore::Task<>\") UnitTask", "@ByVal Session session,\n@ByVal DataBuffer sim,\n@ByVal com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl identity,\n@Cast(\"AMSCore::INativeAnisetteProvider::AnisetteType\") @ByVal int type,\n@Cast({\"\", \"std::shared_ptr<AMSCore::IBag>\"}) @SharedPtr(\"AMSCore::IBag\") IBag bag,\n@SharedPtr(\"const AMSCore::IBundleInfo\") @Cast({\"\", \"std::shared_ptr<const AMSCore::IBundleInfo>\"}) @ByVal BundleInfoWrapper bundleInfo");
    }

    private static final void createAnisetteProviderFunctionOverrides(CollectInfoMaps collectInfoMaps, String str, String str2, String str3, String str4) {
        Info Info = collectInfoMaps.Info(C2802w1.m4655d("AMSCore::", str, "::", str2));
        StringBuilder sb2 = new StringBuilder("\n            @Virtual(true)\n            public native @ByVal ");
        sb2.append(str3);
        sb2.append(' ');
        sb2.append(str2);
        sb2.append('(');
        C1505A.m2596c(sb2, str4, ");\n\n            @Name(\"", str2, "\")\n            public native @ByVal ");
        sb2.append(str3);
        sb2.append(' ');
        sb2.append(str2);
        sb2.append("Normally(");
        sb2.append(str4);
        sb2.append(");\n            ");
        Info.javaText(C1728s.m2962l(sb2.toString()));
    }

    private static final void generateData(CollectInfoMaps collectInfoMaps) {
        collectInfoMaps.Info("AMSCore::IData::Encoding").pointerTypes("byte").annotations("@Cast(\"AMSCore::IData::Encoding\")");
        collectInfoMaps.Info("AMSCore::IData::toEncoding").skip();
        collectInfoMaps.Info("AMSCore::IData::toContentType").skip();
        collectInfoMaps.Info("AMSCore::IData::operator<<", "std::ostream &AMSCore::IData::operator<<(std::ostream &os, const Encoding &encoding)", "std::ostream &operator<<(std::ostream &os, const Encoding &encoding)").skip();
        collectInfoMaps.Info("AMSCore::serialize").skip();
        collectInfoMaps.Info("AMSCore::serialize").skip();
        collectInfoMaps.Info("AMSCore::deserialize").skip();
    }

    public static final void generateNetworking(CollectInfoMaps collectInfoMaps) {
        C19981l.m26525g(collectInfoMaps, "<this>");
        collectInfoMaps.Info("AMSCore::EncodeHTTPRequestTask::Result", "Result");
        GenerateTasksKt.makeTaskAndExpectedInfo$default(collectInfoMaps, "AMSCore::EncodeHTTPRequestTask::Result", "com.apple.mediaservices.amskit.bindings.EncodeHttpRequestBindings.Result", "EncodeHttpRequestResult", "EncodeHttpRequestBindings.Result", null, null, null, false, null, null, null, 2032, null);
        collectInfoMaps.Info("AMSCore::HTTPError").pointerTypes("com.apple.mediaservices.amskit.bindings.HTTPError").define(false).skip();
        collectInfoMaps.Info("AMSCore::ExecuteHTTPRequestTask::Result", "Result").pointerTypes("com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestBindings.Result");
        GenerateTasksKt.makeTaskAndExpectedInfo$default(collectInfoMaps, "AMSCore::ExecuteHTTPRequestTask::Result", "com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestBindings.Result", "ExecuteHTTPRequestResult", "ExecuteHTTPRequestBindings.Result", null, null, null, false, "AMSCore::HTTPError", "HTTPError", null, 1264, null);
        collectInfoMaps.Info("AMSCore::ExecuteHTTPRequestTask::OptionsBuilder::peek").skip();
        collectInfoMaps.Info("AMSCore::ExecuteHTTPRequestTask::IHandler").skip().pointerTypes("com.apple.mediaservices.amskit.network.IHandlerAdaptor");
        collectInfoMaps.Info("std::shared_ptr<AMSCore::ExecuteHTTPRequestTask::IHandler>", "std::shared_ptr<IHandler>").annotations("@SharedPtr").pointerTypes("com.apple.mediaservices.amskit.network.IHandlerAdaptor");
        collectInfoMaps.Info("std::shared_ptr<AMSCore::FinanceRequestHandler>", "std::shared_ptr<FinanceRequestHandler>").annotations("@SharedPtr").pointerTypes("com.apple.mediaservices.amskit.network.FinanceRequestHandlerAdaptor");
        collectInfoMaps.Info("AMSCore::FinanceRequestHandlerWithDefaultAuthContext").skip();
        collectInfoMaps.Info("AMSCore::ExecuteHTTPRequestTask::Options").pointerTypes("ExecuteHTTPRequestBindings.Options").skip();
        collectInfoMaps.Info("AMSCore::EncodeHTTPRequestTask::Options").pointerTypes("EncodeHttpRequestBindings.Options").skip();
        collectInfoMaps.Info("AMSCore::EncodeHTTPRequestTask::OptionsBuilder").pointerTypes("EncodeHTTPRequestTaskOptionsBuilder");
        collectInfoMaps.Info("AMSCore::ExecuteHTTPRequestTask::OptionsBuilder").pointerTypes("ExecuteHTTPRequestTaskOptionsBuilder");
        collectInfoMaps.Info("AMSCore::ExecuteHTTPRequestTask::Options::LoadURLMetricsEventConfigProvider").skip();
        collectInfoMaps.Info("AMSCore::EncodeHTTPRequestTask::peek").skip();
        collectInfoMaps.Info("AMSCore::IHTTPHeaderMap").pointerTypes("IHTTPHeaderMap").skip();
        collectInfoMaps.Info("StringUtils::CaseInsensitiveUnorderedMultiMap<std::string,std::string>").pointerTypes("Pointer");
        collectInfoMaps.Info("AMSCore::EncodeHTTPRequestTask::Options::FPDIInfo").pointerTypes("com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl");
        collectInfoMaps.Info("std::optional<AMSCore::EncodeHTTPRequestTask::Options::FPDIInfo>").pointerTypes("com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl", "com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl.Optional");
        collectInfoMaps.Info("std::shared_ptr<const AMSCore::HTTPResponse>").annotations("@SharedPtr(\"const AMSCore::HTTPResponse\")", "@Cast({\"\", \"std::shared_ptr<const AMSCore::HTTPResponse>\"})", "@ByPtr").pointerTypes("HTTPResponse");
        collectInfoMaps.Info("std::shared_ptr<AMSCore::HTTPResponse>").annotations("@SharedPtr(\"AMSCore::HTTPResponse\")", "@Cast({\"\", \"std::shared_ptr<AMSCore::HTTPResponse>\"})", "@ByPtr").pointerTypes("HTTPResponse");
        collectInfoMaps.Info("AMSCore::PurchaseTask::Result", "Result").pointerTypes("PurchaseTaskResult");
        generateData(collectInfoMaps);
        mescalProvider(collectInfoMaps);
        anisetteProvider(collectInfoMaps);
        nativeAnisetteProvider(collectInfoMaps);
    }

    private static final void mescalProvider(CollectInfoMaps collectInfoMaps) {
        collectInfoMaps.Info("AMSCore::IMescalProvider::MescalType").pointerTypes("int").annotations("@Cast(\"AMSCore::IMescalProvider::MescalType\")");
        collectInfoMaps.Info("AMSCore::IMescalProvider::PrimeReason", "IMescalProvider::PrimeReason", "PrimeReason").pointerTypes("int").annotations("@Cast(\"AMSCore::IMescalProvider::PrimeReason\")");
        collectInfoMaps.Info("AMSCore::IMescalProvider").skipDefaults().purify();
        GenerateTasksKt.makeExpectedInfo$default(collectInfoMaps, "std::shared_ptr<AMSCore::IMescalProvider>", "MescalProviderImpl", "MescalProviderImpl", "MescalProviderImpl", null, new StorageType.SharedPointer("AMSCore::IMescalProvider"), null, null, new String[]{"Expected<std::shared_ptr<AMSCore::IMescalProvider> >"}, C13449BR.isButtonEnabled, null);
        collectInfoMaps.Info("AMSCore::ServiceProvider<AMSCore::IMescalProvider>").pointerTypes("Pointer");
        collectInfoMaps.Info("AMSCore::AsyncServiceProvider<AMSCore::IMescalProvider>").pointerTypes("Pointer");
        collectInfoMaps.Info("AMSCore::IMescalProvider::sign").skip();
        collectInfoMaps.Info("AMSCore::IMescalProvider::getDeviceType").skip();
    }

    private static final void nativeAnisetteProvider(CollectInfoMaps collectInfoMaps) {
        collectInfoMaps.Info("AMSCore::INativeAnisetteProvider::AnisetteType", "AMSCore::IAnisetteProvider::AnisetteType").pointerTypes("int").annotations("@Cast(\"AMSCore::INativeAnisetteProvider::AnisetteType\")");
        collectInfoMaps.Info("AMSCore::INativeAnisetteProvider").virtualize();
        collectInfoMaps.Info("DSID").pointerTypes("Long");
        collectInfoMaps.Info("AMSCore::INativeAnisetteProvider::INativeAnisetteProvider").annotations("@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aINativeAnisetteProvider>\")", "@SharedPtr");
        createAnisetteProviderFunctionOverrides(collectInfoMaps, "INativeAnisetteProvider", "request", "ExpectedOTPResponse", "@Cast(\"std::uint64_t\") long dsid");
        createAnisetteProviderFunctionOverrides(collectInfoMaps, "INativeAnisetteProvider", "startProvisioning", "ExpectedStartProvisionResponse", "@Cast(\"std::uint64_t\") long dsid, @ByVal DataBufferView spim");
        createAnisetteProviderFunctionOverrides(collectInfoMaps, "INativeAnisetteProvider", "eraseProvisioning", "ExpectedUnit", "@Cast(\"std::uint64_t\") long dsid");
        createAnisetteProviderFunctionOverrides(collectInfoMaps, "INativeAnisetteProvider", "synchronize", "ExpectedSyncResponse", "@Cast(\"std::uint64_t\") long dsid, @ByVal DataBufferView sim");
        createAnisetteProviderFunctionOverrides(collectInfoMaps, "INativeAnisetteProvider", "dispose", "void", "@Cast(\"AMSCore::IAnisetteProvider::ADISessionId\") long sessionId");
        createAnisetteProviderFunctionOverrides(collectInfoMaps, "INativeAnisetteProvider", "finishProvisioning", "ExpectedUnit", "@Cast(\"AMSCore::IAnisetteProvider::ADISessionId\") long sessionId,\n                    @ByVal DataBufferView ptm,\n                    @ByVal DataBufferView tk");
        collectInfoMaps.Info("AMSCore::ServiceProvider<AMSCore::IAnisetteProvider>").pointerTypes("Pointer");
        collectInfoMaps.Info("AMSCore::IAnisetteProvider::makeDefault").skip();
        GenerateTasksKt.makeTaskAndExpectedInfo$default(collectInfoMaps, "AMSCore::INativeAnisetteProvider::OTPResponse", "INativeAnisetteProvider.OTPResponse", "OTPResponse", "INativeAnisetteProvider.OTPResponse", null, null, null, true, null, null, null, 1904, null);
        collectInfoMaps.Info("AMSCore::Task<AMSCore::IAnisetteProvider::OTPResponse>", "Task<OTPResponse>").pointerTypes("OTPResponseTask");
        GenerateTasksKt.makeExpectedInfo$default(collectInfoMaps, "AMSCore::INativeAnisetteProvider::SyncResponse", "INativeAnisetteProvider.SyncResponse", "SyncResponse", "INativeAnisetteProvider.SyncResponse", null, null, null, null, null, 496, null);
        GenerateTasksKt.makeExpectedInfo$default(collectInfoMaps, "AMSCore::INativeAnisetteProvider::StartProvisionResponse", "INativeAnisetteProvider.StartProvisionResponse", "StartProvisionResponse", "INativeAnisetteProvider.StartProvisionResponse", null, null, null, null, null, 496, null);
    }
}
