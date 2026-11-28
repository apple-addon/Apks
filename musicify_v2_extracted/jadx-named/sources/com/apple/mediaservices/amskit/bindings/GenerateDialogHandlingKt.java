package com.apple.mediaservices.amskit.bindings;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, m26487d2 = {"generateDialogHandling", "", "Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class GenerateDialogHandlingKt {
    public static final void generateDialogHandling(CollectInfoMaps collectInfoMaps) {
        C19981l.m26525g(collectInfoMaps, "<this>");
        collectInfoMaps.Info("AMSCore::DialogAction").skipDefaults();
        collectInfoMaps.Info("std::shared_ptr<AMSCore::DialogAction>").annotations("@SharedPtr").pointerTypes("DialogAction");
        collectInfoMaps.Info("std::optional<AMSCore::DialogAction::DeepLink>", "std::optional<DialogAction::DeepLink>", "std::optional<DeepLink>").pointerTypes("DeepLinkOptional").define();
        collectInfoMaps.Info("AMSCore::DialogAction::DeepLink", "DialogAction::DeepLink", "DeepLink").pointerTypes("DialogAction.DeepLink");
        collectInfoMaps.Info("AMSCore::DialogRequest").skipDefaults();
        collectInfoMaps.Info("std::vector<AMSCore::DialogAction>", "std::vector<DialogAction>").pointerTypes("DialogActionsVector");
        collectInfoMaps.Info("std::vector<AMSCore::DialogTextField>", "std::vector<DialogTextField>").pointerTypes("DialogTextFieldVector");
        collectInfoMaps.Info("std::optional<AMSCore::FinanceMetricsEvent>", "std::optional<FinanceMetricsEvent>").pointerTypes("FinanceMetricsEventOptional").define();
        collectInfoMaps.Info("AMSCore::ExecuteHTTPRequestTask::IHandler::encodeRetryRequest").skip();
        collectInfoMaps.Info("AMSCore::ExecuteHTTPRequestTask::IHandler::handleResponse").skip();
        collectInfoMaps.Info("AMSCore::ExecuteHTTPRequestTask::IHandler::handleCompletion").skip();
        collectInfoMaps.Info("AMSCore::FinanceRequestHandler::handleResponse").skip();
        collectInfoMaps.Info("AMSCore::FinanceRequestHandler::handleCompletion").skip();
        collectInfoMaps.Info("AMSCore::FinanceRequestHandler::handleAuthentication").skip();
        collectInfoMaps.Info("AMSCore::processFinanceCookieHeaders").skip();
        collectInfoMaps.Info("AMSCore::Task<AMSCore::DialogResult>", "AMSCore::Task<DialogResult>").pointerTypes("DialogResultTask");
        GenerateTasksKt.makeTaskAndExpectedInfo$default(collectInfoMaps, "AMSCore::DialogResult", "DialogResult", null, null, null, null, null, true, null, null, null, 1916, null);
        GenerateTasksKt.makeTaskAndExpectedInfo$default(collectInfoMaps, "AMSCore::AuthenticateResult", "AuthenticateResult", null, null, null, null, null, true, null, null, null, 1916, null);
    }
}
