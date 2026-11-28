package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\f\u0010\u0006\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\f\u0010\u0007\u001a\u00020\u0001*\u00020\u0002H\u0002\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"generateAgeAssurance", "", "Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;", "generateExternalAgeSignals", "MEDIA_ACCOUNT_PARAM", "", "generateGetAgeSignalsTask", "generateCheckAgeMismatchTask", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class GenerateAgeAssuranceKt {
    private static final java.lang.String MEDIA_ACCOUNT_PARAM = "@SharedPtr @ByPtr @ByVal com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor account";

    public static final void generateAgeAssurance(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            generateExternalAgeSignals(r1)
            generateGetAgeSignalsTask(r1)
            generateCheckAgeMismatchTask(r1)
            return
    }

    private static final void generateCheckAgeMismatchTask(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r1) {
            java.lang.String r0 = "AMSCore::CheckAgeMismatchTask::perform"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r1 = r1.Info(r0)
            java.lang.String r0 = "@Namespace(\"AMSCore::CheckAgeMismatchTask\")\n@StdMove(\"AMSCore::Task<>\")\n@Name(\"perform\")\npublic static native UnitTask performCheckAgeMismatchTask(\n    @ByVal Session session,\n    @SharedPtr @ByPtr @ByVal com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor account,\n    @ByVal BagService bag,\n    @Cast({\"\", \"std::shared_ptr<AMSCore::ExecuteHTTPRequestTask::IHandler>\"}) @SharedPtr(\"AMSCore::ExecuteHTTPRequestTask::IHandler\") @ByPtr @ByVal com.apple.mediaservices.amskit.network.IHandlerAdaptor handler,\n    @ByVal ExternalAgeSignalsOptional externalSignals);"
            r1.javaText(r0)
            return
    }

    private static final void generateExternalAgeSignals(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r2) {
            java.lang.String r0 = "AMSCore::ExternalAgeSignals::ageUpper"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r2.Info(r0)
            r0.skip()
            java.lang.String r0 = "std::optional<AMSCore::ExternalAgeSignals>"
            java.lang.String r1 = "std::optional<ExternalAgeSignals>"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            org.bytedeco.javacpp.tools.Info r2 = r2.Info(r0)
            java.lang.String r0 = "ExternalAgeSignalsOptional"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r2 = r2.pointerTypes(r0)
            r2.define()
            return
    }

    private static final void generateGetAgeSignalsTask(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r15) {
            java.lang.String r0 = "AMSCore::GetAgeSignalsTask::AgeCategory"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r15.Info(r0)
            r0.enumerate()
            java.lang.String r0 = "AMSCore::GetAgeSignalsTask::AgeSignals::fromAppleAgeSignals"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r15.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::GetAgeSignalsTask::AgeSignals::fromExternalAgeSignals"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r15.Info(r0)
            r0.skip()
            java.lang.String r0 = "std::optional<AMSCore::GetAgeSignalsTask::AgeSignals>"
            java.lang.String r1 = "std::optional<GetAgeSignalsTask::AgeSignals>"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            org.bytedeco.javacpp.tools.Info r0 = r15.Info(r0)
            java.lang.String r1 = "AgeSignalsOptional"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r0 = r0.pointerTypes(r1)
            r0.define()
            java.lang.String r0 = "Task<std::optional<AMSCore::GetAgeSignalsTask::AgeSignals> >"
            java.lang.String[] r12 = new java.lang.String[]{r0}
            r13 = 892(0x37c, float:1.25E-42)
            r14 = 0
            java.lang.String r2 = "std::optional<AMSCore::GetAgeSignalsTask::AgeSignals>"
            java.lang.String r3 = "AgeSignalsOptional"
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 1
            r10 = 0
            r11 = 0
            r1 = r15
            org.bytedeco.javacpp.tools.Info r15 = com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeTaskAndExpectedInfo$default(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            java.lang.String r0 = "@StdMove"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r15.annotations(r0)
            java.lang.String r15 = "AMSCore::GetAgeSignalsTask::perform"
            java.lang.String[] r15 = new java.lang.String[]{r15}
            org.bytedeco.javacpp.tools.Info r15 = r1.Info(r15)
            java.lang.String r0 = "@Namespace(\"AMSCore::GetAgeSignalsTask\")\n@ByVal\n@Name(\"perform\")\npublic static native AgeSignalsOptionalTask performGetAgeSignalsTask(\n    @ByVal Session session,\n    @SharedPtr @ByPtr @ByVal com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor account,\n    @ByVal BagService bag,\n    @ByVal ExternalAgeSignalsOptional externalSignals);"
            r15.javaText(r0)
            return
    }
}
