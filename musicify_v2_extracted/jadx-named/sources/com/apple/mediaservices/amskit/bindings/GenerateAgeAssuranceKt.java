package com.apple.mediaservices.amskit.bindings;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\f\u0010\u0006\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\f\u0010\u0007\u001a\u00020\u0001*\u00020\u0002H\u0002\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, m26487d2 = {"generateAgeAssurance", "", "Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;", "generateExternalAgeSignals", "MEDIA_ACCOUNT_PARAM", "", "generateGetAgeSignalsTask", "generateCheckAgeMismatchTask", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class GenerateAgeAssuranceKt {
    private static final String MEDIA_ACCOUNT_PARAM = "@SharedPtr @ByPtr @ByVal com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor account";

    public static final void generateAgeAssurance(CollectInfoMaps collectInfoMaps) {
        C19981l.m26525g(collectInfoMaps, "<this>");
        generateExternalAgeSignals(collectInfoMaps);
        generateGetAgeSignalsTask(collectInfoMaps);
        generateCheckAgeMismatchTask(collectInfoMaps);
    }

    private static final void generateCheckAgeMismatchTask(CollectInfoMaps collectInfoMaps) {
        collectInfoMaps.Info("AMSCore::CheckAgeMismatchTask::perform").javaText("@Namespace(\"AMSCore::CheckAgeMismatchTask\")\n@StdMove(\"AMSCore::Task<>\")\n@Name(\"perform\")\npublic static native UnitTask performCheckAgeMismatchTask(\n    @ByVal Session session,\n    @SharedPtr @ByPtr @ByVal com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor account,\n    @ByVal BagService bag,\n    @Cast({\"\", \"std::shared_ptr<AMSCore::ExecuteHTTPRequestTask::IHandler>\"}) @SharedPtr(\"AMSCore::ExecuteHTTPRequestTask::IHandler\") @ByPtr @ByVal com.apple.mediaservices.amskit.network.IHandlerAdaptor handler,\n    @ByVal ExternalAgeSignalsOptional externalSignals);");
    }

    private static final void generateExternalAgeSignals(CollectInfoMaps collectInfoMaps) {
        collectInfoMaps.Info("AMSCore::ExternalAgeSignals::ageUpper").skip();
        collectInfoMaps.Info("std::optional<AMSCore::ExternalAgeSignals>", "std::optional<ExternalAgeSignals>").pointerTypes("ExternalAgeSignalsOptional").define();
    }

    private static final void generateGetAgeSignalsTask(CollectInfoMaps collectInfoMaps) {
        collectInfoMaps.Info("AMSCore::GetAgeSignalsTask::AgeCategory").enumerate();
        collectInfoMaps.Info("AMSCore::GetAgeSignalsTask::AgeSignals::fromAppleAgeSignals").skip();
        collectInfoMaps.Info("AMSCore::GetAgeSignalsTask::AgeSignals::fromExternalAgeSignals").skip();
        collectInfoMaps.Info("std::optional<AMSCore::GetAgeSignalsTask::AgeSignals>", "std::optional<GetAgeSignalsTask::AgeSignals>").pointerTypes("AgeSignalsOptional").define();
        GenerateTasksKt.makeTaskAndExpectedInfo$default(collectInfoMaps, "std::optional<AMSCore::GetAgeSignalsTask::AgeSignals>", "AgeSignalsOptional", null, null, null, null, null, true, null, null, new String[]{"Task<std::optional<AMSCore::GetAgeSignalsTask::AgeSignals> >"}, 892, null).annotations("@StdMove");
        collectInfoMaps.Info("AMSCore::GetAgeSignalsTask::perform").javaText("@Namespace(\"AMSCore::GetAgeSignalsTask\")\n@ByVal\n@Name(\"perform\")\npublic static native AgeSignalsOptionalTask performGetAgeSignalsTask(\n    @ByVal Session session,\n    @SharedPtr @ByPtr @ByVal com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor account,\n    @ByVal BagService bag,\n    @ByVal ExternalAgeSignalsOptional externalSignals);");
    }
}
