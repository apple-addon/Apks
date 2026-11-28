package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"generateDialogHandling", "", "Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class GenerateDialogHandlingKt {
    public static final void generateDialogHandling(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r14) {
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r14, r1)
            java.lang.String r1 = "AMSCore::DialogAction"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            r1.skipDefaults()
            java.lang.String r1 = "std::shared_ptr<AMSCore::DialogAction>"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            java.lang.String r2 = "@SharedPtr"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.annotations(r2)
            java.lang.String r2 = "DialogAction"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            java.lang.String r1 = "std::optional<DialogAction::DeepLink>"
            java.lang.String r2 = "std::optional<DeepLink>"
            java.lang.String r3 = "std::optional<AMSCore::DialogAction::DeepLink>"
            java.lang.String[] r1 = new java.lang.String[]{r3, r1, r2}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            java.lang.String r2 = "DeepLinkOptional"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r2)
            r1.define()
            java.lang.String r1 = "DialogAction::DeepLink"
            java.lang.String r2 = "DeepLink"
            java.lang.String r3 = "AMSCore::DialogAction::DeepLink"
            java.lang.String[] r1 = new java.lang.String[]{r3, r1, r2}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            java.lang.String r2 = "DialogAction.DeepLink"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            java.lang.String r1 = "AMSCore::DialogRequest"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            r1.skipDefaults()
            java.lang.String r1 = "std::vector<AMSCore::DialogAction>"
            java.lang.String r2 = "std::vector<DialogAction>"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            java.lang.String r2 = "DialogActionsVector"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            java.lang.String r1 = "std::vector<AMSCore::DialogTextField>"
            java.lang.String r2 = "std::vector<DialogTextField>"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            java.lang.String r2 = "DialogTextFieldVector"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            java.lang.String r1 = "std::optional<AMSCore::FinanceMetricsEvent>"
            java.lang.String r2 = "std::optional<FinanceMetricsEvent>"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            java.lang.String r2 = "FinanceMetricsEventOptional"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r2)
            r1.define()
            java.lang.String r1 = "AMSCore::ExecuteHTTPRequestTask::IHandler::encodeRetryRequest"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::ExecuteHTTPRequestTask::IHandler::handleResponse"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::ExecuteHTTPRequestTask::IHandler::handleCompletion"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::FinanceRequestHandler::handleResponse"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::FinanceRequestHandler::handleCompletion"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::FinanceRequestHandler::handleAuthentication"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::processFinanceCookieHeaders"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::Task<AMSCore::DialogResult>"
            java.lang.String r2 = "AMSCore::Task<DialogResult>"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            java.lang.String r2 = "DialogResultTask"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            r12 = 1916(0x77c, float:2.685E-42)
            r13 = 0
            java.lang.String r1 = "AMSCore::DialogResult"
            java.lang.String r2 = "DialogResult"
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 1
            r9 = 0
            r10 = 0
            r11 = 0
            r0 = r14
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeTaskAndExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            java.lang.String r1 = "AMSCore::AuthenticateResult"
            java.lang.String r2 = "AuthenticateResult"
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeTaskAndExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return
    }
}
