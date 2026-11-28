package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\f\u0010\u0004\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a,\u0010\u0005\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0002\u001a\f\u0010\u000b\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\f\u0010\f\u001a\u00020\u0001*\u00020\u0002H\u0002¨\u0006\r"}, d2 = {"generateNetworking", "", "Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;", "generateData", "mescalProvider", "createAnisetteProviderFunctionOverrides", "className", "", "name", "returnType", "args", "anisetteProvider", "nativeAnisetteProvider", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class GenerateNetworkingKt {
    private static final void anisetteProvider(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r5) {
            java.lang.String r0 = "AMSCore::IAnisetteProvider"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r5.Info(r0)
            r0.virtualize()
            java.lang.String r0 = "AMSCore::BuiltInAnisetteProvider::BuiltInAnisetteProvider"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r5.Info(r0)
            java.lang.String r1 = "@Name(\"std::make_shared<AMSCore::BuiltInAnisetteProvider>\")"
            java.lang.String r2 = "@SharedPtr"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            r0.annotations(r1)
            java.lang.String r0 = "IAnisetteProvider"
            java.lang.String r1 = "request"
            java.lang.String r2 = "@StdMove(\"AMSCore::Task<AMSCore::INativeAnisetteProvider::OTPResponse>\") OTPResponseTask"
            java.lang.String r3 = "@Cast(\"std::uint64_t\") long dsid"
            createAnisetteProviderFunctionOverrides(r5, r0, r1, r2, r3)
            java.lang.String r1 = "@ByVal Session session,\n@ByVal DataBuffer spim,\n@Cast({\"\", \"std::shared_ptr<AMSCore::IMediaAccount>\"}) @SharedPtr(\"AMSCore::IMediaAccount\") @ByPtr @ByVal com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor account,\n@Cast(\"AMSCore::INativeAnisetteProvider::AnisetteType\") @ByVal int type,\n@Cast({\"\", \"std::shared_ptr<AMSCore::IBag>\"}) @SharedPtr(\"AMSCore::IBag\") IBag bag,\n@SharedPtr(\"const AMSCore::IBundleInfo\") @Cast({\"\", \"std::shared_ptr<const AMSCore::IBundleInfo>\"}) @ByVal BundleInfoWrapper bundleInfo"
            java.lang.String r2 = "provision"
            java.lang.String r4 = "@StdMove(\"AMSCore::Task<>\") UnitTask"
            createAnisetteProviderFunctionOverrides(r5, r0, r2, r4, r1)
            java.lang.String r1 = "eraseProvisioning"
            createAnisetteProviderFunctionOverrides(r5, r0, r1, r4, r3)
            java.lang.String r1 = "synchronize"
            java.lang.String r2 = "@ByVal Session session,\n@ByVal DataBuffer sim,\n@ByVal com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl identity,\n@Cast(\"AMSCore::INativeAnisetteProvider::AnisetteType\") @ByVal int type,\n@Cast({\"\", \"std::shared_ptr<AMSCore::IBag>\"}) @SharedPtr(\"AMSCore::IBag\") IBag bag,\n@SharedPtr(\"const AMSCore::IBundleInfo\") @Cast({\"\", \"std::shared_ptr<const AMSCore::IBundleInfo>\"}) @ByVal BundleInfoWrapper bundleInfo"
            createAnisetteProviderFunctionOverrides(r5, r0, r1, r4, r2)
            return
    }

    private static final void createAnisetteProviderFunctionOverrides(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7) {
            java.lang.String r0 = "AMSCore::"
            java.lang.String r1 = "::"
            java.lang.String r4 = J4.C1480w1.d(r0, r4, r1, r5)
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r3 = r3.Info(r4)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "\n            @Virtual(true)\n            public native @ByVal "
            r4.<init>(r0)
            r4.append(r6)
            r0 = 32
            r4.append(r0)
            r4.append(r5)
            r1 = 40
            r4.append(r1)
            java.lang.String r1 = ");\n\n            @Name(\""
            java.lang.String r2 = "\")\n            public native @ByVal "
            G4.A.c(r4, r7, r1, r5, r2)
            r4.append(r6)
            r4.append(r0)
            r4.append(r5)
            java.lang.String r5 = "Normally("
            r4.append(r5)
            r4.append(r7)
            java.lang.String r5 = ");\n            "
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.String r4 = Gj.s.l(r4)
            r3.javaText(r4)
            return
    }

    private static final void generateData(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r3) {
            java.lang.String r0 = "AMSCore::IData::Encoding"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r3.Info(r0)
            java.lang.String r1 = "byte"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r0 = r0.pointerTypes(r1)
            java.lang.String r1 = "@Cast(\"AMSCore::IData::Encoding\")"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r0.annotations(r1)
            java.lang.String r0 = "AMSCore::IData::toEncoding"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r3.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::IData::toContentType"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r3.Info(r0)
            r0.skip()
            java.lang.String r0 = "std::ostream &AMSCore::IData::operator<<(std::ostream &os, const Encoding &encoding)"
            java.lang.String r1 = "std::ostream &operator<<(std::ostream &os, const Encoding &encoding)"
            java.lang.String r2 = "AMSCore::IData::operator<<"
            java.lang.String[] r0 = new java.lang.String[]{r2, r0, r1}
            org.bytedeco.javacpp.tools.Info r0 = r3.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::serialize"
            java.lang.String[] r1 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r1 = r3.Info(r1)
            r1.skip()
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r3.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::deserialize"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r3 = r3.Info(r0)
            r3.skip()
            return
    }

    public static final void generateNetworking(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r15) {
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r15, r1)
            java.lang.String r1 = "AMSCore::EncodeHTTPRequestTask::Result"
            java.lang.String r14 = "Result"
            java.lang.String[] r1 = new java.lang.String[]{r1, r14}
            r15.Info(r1)
            r12 = 2032(0x7f0, float:2.847E-42)
            r13 = 0
            java.lang.String r1 = "AMSCore::EncodeHTTPRequestTask::Result"
            java.lang.String r2 = "com.apple.mediaservices.amskit.bindings.EncodeHttpRequestBindings.Result"
            java.lang.String r3 = "EncodeHttpRequestResult"
            java.lang.String r4 = "EncodeHttpRequestBindings.Result"
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r0 = r15
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeTaskAndExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            java.lang.String r1 = "AMSCore::HTTPError"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            java.lang.String r2 = "com.apple.mediaservices.amskit.bindings.HTTPError"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r2)
            r2 = 0
            org.bytedeco.javacpp.tools.Info r1 = r1.define(r2)
            r1.skip()
            java.lang.String r1 = "AMSCore::ExecuteHTTPRequestTask::Result"
            java.lang.String[] r1 = new java.lang.String[]{r1, r14}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            java.lang.String r2 = "com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestBindings.Result"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            r12 = 1264(0x4f0, float:1.771E-42)
            java.lang.String r1 = "AMSCore::ExecuteHTTPRequestTask::Result"
            java.lang.String r2 = "com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestBindings.Result"
            java.lang.String r3 = "ExecuteHTTPRequestResult"
            java.lang.String r4 = "ExecuteHTTPRequestBindings.Result"
            java.lang.String r9 = "AMSCore::HTTPError"
            java.lang.String r10 = "HTTPError"
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeTaskAndExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            java.lang.String r1 = "AMSCore::ExecuteHTTPRequestTask::OptionsBuilder::peek"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::ExecuteHTTPRequestTask::IHandler"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            org.bytedeco.javacpp.tools.Info r1 = r1.skip()
            java.lang.String r2 = "com.apple.mediaservices.amskit.network.IHandlerAdaptor"
            java.lang.String[] r3 = new java.lang.String[]{r2}
            r1.pointerTypes(r3)
            java.lang.String r1 = "std::shared_ptr<AMSCore::ExecuteHTTPRequestTask::IHandler>"
            java.lang.String r3 = "std::shared_ptr<IHandler>"
            java.lang.String[] r1 = new java.lang.String[]{r1, r3}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            java.lang.String r3 = "@SharedPtr"
            java.lang.String[] r4 = new java.lang.String[]{r3}
            org.bytedeco.javacpp.tools.Info r1 = r1.annotations(r4)
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            java.lang.String r1 = "std::shared_ptr<AMSCore::FinanceRequestHandler>"
            java.lang.String r2 = "std::shared_ptr<FinanceRequestHandler>"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            java.lang.String[] r2 = new java.lang.String[]{r3}
            org.bytedeco.javacpp.tools.Info r1 = r1.annotations(r2)
            java.lang.String r2 = "com.apple.mediaservices.amskit.network.FinanceRequestHandlerAdaptor"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            java.lang.String r1 = "AMSCore::FinanceRequestHandlerWithDefaultAuthContext"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::ExecuteHTTPRequestTask::Options"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            java.lang.String r2 = "ExecuteHTTPRequestBindings.Options"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r2)
            r1.skip()
            java.lang.String r1 = "AMSCore::EncodeHTTPRequestTask::Options"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            java.lang.String r2 = "EncodeHttpRequestBindings.Options"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r2)
            r1.skip()
            java.lang.String r1 = "AMSCore::EncodeHTTPRequestTask::OptionsBuilder"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            java.lang.String r2 = "EncodeHTTPRequestTaskOptionsBuilder"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            java.lang.String r1 = "AMSCore::ExecuteHTTPRequestTask::OptionsBuilder"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            java.lang.String r2 = "ExecuteHTTPRequestTaskOptionsBuilder"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            java.lang.String r1 = "AMSCore::ExecuteHTTPRequestTask::Options::LoadURLMetricsEventConfigProvider"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::EncodeHTTPRequestTask::peek"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::IHTTPHeaderMap"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            java.lang.String r2 = "IHTTPHeaderMap"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r2)
            r1.skip()
            java.lang.String r1 = "StringUtils::CaseInsensitiveUnorderedMultiMap<std::string,std::string>"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            java.lang.String r2 = "Pointer"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            java.lang.String r1 = "AMSCore::EncodeHTTPRequestTask::Options::FPDIInfo"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            java.lang.String r2 = "com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl"
            java.lang.String[] r3 = new java.lang.String[]{r2}
            r1.pointerTypes(r3)
            java.lang.String r1 = "std::optional<AMSCore::EncodeHTTPRequestTask::Options::FPDIInfo>"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            java.lang.String r3 = "com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl.Optional"
            java.lang.String[] r2 = new java.lang.String[]{r2, r3}
            r1.pointerTypes(r2)
            java.lang.String r1 = "std::shared_ptr<const AMSCore::HTTPResponse>"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            java.lang.String r2 = "@SharedPtr(\"const AMSCore::HTTPResponse\")"
            java.lang.String r3 = "@Cast({\"\", \"std::shared_ptr<const AMSCore::HTTPResponse>\"})"
            java.lang.String r4 = "@ByPtr"
            java.lang.String[] r2 = new java.lang.String[]{r2, r3, r4}
            org.bytedeco.javacpp.tools.Info r1 = r1.annotations(r2)
            java.lang.String r2 = "HTTPResponse"
            java.lang.String[] r3 = new java.lang.String[]{r2}
            r1.pointerTypes(r3)
            java.lang.String r1 = "std::shared_ptr<AMSCore::HTTPResponse>"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            java.lang.String r3 = "@SharedPtr(\"AMSCore::HTTPResponse\")"
            java.lang.String r5 = "@Cast({\"\", \"std::shared_ptr<AMSCore::HTTPResponse>\"})"
            java.lang.String[] r3 = new java.lang.String[]{r3, r5, r4}
            org.bytedeco.javacpp.tools.Info r1 = r1.annotations(r3)
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            java.lang.String r1 = "AMSCore::PurchaseTask::Result"
            java.lang.String[] r1 = new java.lang.String[]{r1, r14}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            java.lang.String r2 = "PurchaseTaskResult"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            generateData(r15)
            mescalProvider(r15)
            anisetteProvider(r15)
            nativeAnisetteProvider(r15)
            return
    }

    private static final void mescalProvider(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r14) {
            java.lang.String r0 = "AMSCore::IMescalProvider::MescalType"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r14.Info(r0)
            java.lang.String r1 = "int"
            java.lang.String[] r2 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r0 = r0.pointerTypes(r2)
            java.lang.String r2 = "@Cast(\"AMSCore::IMescalProvider::MescalType\")"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r0.annotations(r2)
            java.lang.String r0 = "IMescalProvider::PrimeReason"
            java.lang.String r2 = "PrimeReason"
            java.lang.String r3 = "AMSCore::IMescalProvider::PrimeReason"
            java.lang.String[] r0 = new java.lang.String[]{r3, r0, r2}
            org.bytedeco.javacpp.tools.Info r0 = r14.Info(r0)
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r0 = r0.pointerTypes(r1)
            java.lang.String r1 = "@Cast(\"AMSCore::IMescalProvider::PrimeReason\")"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r0.annotations(r1)
            java.lang.String r0 = "AMSCore::IMescalProvider"
            java.lang.String[] r1 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            org.bytedeco.javacpp.tools.Info r1 = r1.skipDefaults()
            r1.purify()
            com.apple.mediaservices.amskit.bindings.StorageType$SharedPointer r8 = new com.apple.mediaservices.amskit.bindings.StorageType$SharedPointer
            r8.<init>(r0)
            java.lang.String r0 = "Expected<std::shared_ptr<AMSCore::IMescalProvider> >"
            java.lang.String[] r11 = new java.lang.String[]{r0}
            r12 = 208(0xd0, float:2.91E-43)
            r13 = 0
            java.lang.String r3 = "std::shared_ptr<AMSCore::IMescalProvider>"
            java.lang.String r4 = "MescalProviderImpl"
            java.lang.String r5 = "MescalProviderImpl"
            java.lang.String r6 = "MescalProviderImpl"
            r7 = 0
            r9 = 0
            r10 = 0
            r2 = r14
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeExpectedInfo$default(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            java.lang.String r14 = "AMSCore::ServiceProvider<AMSCore::IMescalProvider>"
            java.lang.String[] r14 = new java.lang.String[]{r14}
            org.bytedeco.javacpp.tools.Info r14 = r2.Info(r14)
            java.lang.String r0 = "Pointer"
            java.lang.String[] r1 = new java.lang.String[]{r0}
            r14.pointerTypes(r1)
            java.lang.String r14 = "AMSCore::AsyncServiceProvider<AMSCore::IMescalProvider>"
            java.lang.String[] r14 = new java.lang.String[]{r14}
            org.bytedeco.javacpp.tools.Info r14 = r2.Info(r14)
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r14.pointerTypes(r0)
            java.lang.String r14 = "AMSCore::IMescalProvider::sign"
            java.lang.String[] r14 = new java.lang.String[]{r14}
            org.bytedeco.javacpp.tools.Info r14 = r2.Info(r14)
            r14.skip()
            java.lang.String r14 = "AMSCore::IMescalProvider::getDeviceType"
            java.lang.String[] r14 = new java.lang.String[]{r14}
            org.bytedeco.javacpp.tools.Info r14 = r2.Info(r14)
            r14.skip()
            return
    }

    private static final void nativeAnisetteProvider(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r14) {
            java.lang.String r1 = "AMSCore::INativeAnisetteProvider::AnisetteType"
            java.lang.String r2 = "AMSCore::IAnisetteProvider::AnisetteType"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            java.lang.String r2 = "int"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r2)
            java.lang.String r2 = "@Cast(\"AMSCore::INativeAnisetteProvider::AnisetteType\")"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.annotations(r2)
            java.lang.String r1 = "AMSCore::INativeAnisetteProvider"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            r1.virtualize()
            java.lang.String r1 = "DSID"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            java.lang.String r2 = "Long"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            java.lang.String r1 = "AMSCore::INativeAnisetteProvider::INativeAnisetteProvider"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            java.lang.String r2 = "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aINativeAnisetteProvider>\")"
            java.lang.String r3 = "@SharedPtr"
            java.lang.String[] r2 = new java.lang.String[]{r2, r3}
            r1.annotations(r2)
            java.lang.String r1 = "INativeAnisetteProvider"
            java.lang.String r2 = "request"
            java.lang.String r3 = "ExpectedOTPResponse"
            java.lang.String r4 = "@Cast(\"std::uint64_t\") long dsid"
            createAnisetteProviderFunctionOverrides(r14, r1, r2, r3, r4)
            java.lang.String r2 = "ExpectedStartProvisionResponse"
            java.lang.String r3 = "@Cast(\"std::uint64_t\") long dsid, @ByVal DataBufferView spim"
            java.lang.String r5 = "startProvisioning"
            createAnisetteProviderFunctionOverrides(r14, r1, r5, r2, r3)
            java.lang.String r2 = "eraseProvisioning"
            java.lang.String r3 = "ExpectedUnit"
            createAnisetteProviderFunctionOverrides(r14, r1, r2, r3, r4)
            java.lang.String r2 = "ExpectedSyncResponse"
            java.lang.String r4 = "@Cast(\"std::uint64_t\") long dsid, @ByVal DataBufferView sim"
            java.lang.String r5 = "synchronize"
            createAnisetteProviderFunctionOverrides(r14, r1, r5, r2, r4)
            java.lang.String r2 = "void"
            java.lang.String r4 = "@Cast(\"AMSCore::IAnisetteProvider::ADISessionId\") long sessionId"
            java.lang.String r5 = "dispose"
            createAnisetteProviderFunctionOverrides(r14, r1, r5, r2, r4)
            java.lang.String r2 = "finishProvisioning"
            java.lang.String r4 = "@Cast(\"AMSCore::IAnisetteProvider::ADISessionId\") long sessionId,\n                    @ByVal DataBufferView ptm,\n                    @ByVal DataBufferView tk"
            createAnisetteProviderFunctionOverrides(r14, r1, r2, r3, r4)
            java.lang.String r1 = "AMSCore::ServiceProvider<AMSCore::IAnisetteProvider>"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            java.lang.String r2 = "Pointer"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            java.lang.String r1 = "AMSCore::IAnisetteProvider::makeDefault"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            r1.skip()
            r12 = 1904(0x770, float:2.668E-42)
            r13 = 0
            java.lang.String r1 = "AMSCore::INativeAnisetteProvider::OTPResponse"
            java.lang.String r2 = "INativeAnisetteProvider.OTPResponse"
            java.lang.String r3 = "OTPResponse"
            java.lang.String r4 = "INativeAnisetteProvider.OTPResponse"
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 1
            r9 = 0
            r10 = 0
            r11 = 0
            r0 = r14
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeTaskAndExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            java.lang.String r1 = "AMSCore::Task<AMSCore::IAnisetteProvider::OTPResponse>"
            java.lang.String r2 = "Task<OTPResponse>"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            java.lang.String r2 = "OTPResponseTask"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            r10 = 496(0x1f0, float:6.95E-43)
            java.lang.String r1 = "AMSCore::INativeAnisetteProvider::SyncResponse"
            java.lang.String r2 = "INativeAnisetteProvider.SyncResponse"
            java.lang.String r3 = "SyncResponse"
            java.lang.String r4 = "INativeAnisetteProvider.SyncResponse"
            r8 = 0
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.String r1 = "AMSCore::INativeAnisetteProvider::StartProvisionResponse"
            java.lang.String r2 = "INativeAnisetteProvider.StartProvisionResponse"
            java.lang.String r3 = "StartProvisionResponse"
            java.lang.String r4 = "INativeAnisetteProvider.StartProvisionResponse"
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return
    }
}
