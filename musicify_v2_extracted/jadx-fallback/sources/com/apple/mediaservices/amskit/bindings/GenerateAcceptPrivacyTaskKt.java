package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"generateAcceptPrivacyTask", "", "Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class GenerateAcceptPrivacyTaskKt {
    public static final void generateAcceptPrivacyTask(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "AMSCore::AcceptPrivacyTask::Status"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r2.Info(r0)
            r0.enumerate()
            java.lang.String r0 = "AMSCore::AcceptPrivacyTask::MergeResult"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r2.Info(r0)
            r0.enumerate()
            java.lang.String r0 = "AMSCore::AcceptPrivacyTask::merge"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r2.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::AcceptPrivacyTask::SyncOption"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r2.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::AcceptPrivacyTask::SyncOptions::Sync"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r2.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::AcceptPrivacyTask::SyncOptions::NoSync"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r2.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::AcceptPrivacyTask::accept"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r2.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::AcceptPrivacyTask::getNeedsAcceptance"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r2.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::AcceptPrivacyTask::getStatus"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r2.Info(r0)
            r0.skip()
            java.lang.String r0 = "std::shared_ptr<AMSCore::IPrivacyProvider>"
            java.lang.String r1 = "std::shared_ptr<IPrivacyProvider>"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            org.bytedeco.javacpp.tools.Info r2 = r2.Info(r0)
            r2.skip()
            return
    }
}
