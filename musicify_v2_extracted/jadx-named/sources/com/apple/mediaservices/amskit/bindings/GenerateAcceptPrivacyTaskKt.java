package com.apple.mediaservices.amskit.bindings;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, m26487d2 = {"generateAcceptPrivacyTask", "", "Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class GenerateAcceptPrivacyTaskKt {
    public static final void generateAcceptPrivacyTask(CollectInfoMaps collectInfoMaps) {
        C19981l.m26525g(collectInfoMaps, "<this>");
        collectInfoMaps.Info("AMSCore::AcceptPrivacyTask::Status").enumerate();
        collectInfoMaps.Info("AMSCore::AcceptPrivacyTask::MergeResult").enumerate();
        collectInfoMaps.Info("AMSCore::AcceptPrivacyTask::merge").skip();
        collectInfoMaps.Info("AMSCore::AcceptPrivacyTask::SyncOption").skip();
        collectInfoMaps.Info("AMSCore::AcceptPrivacyTask::SyncOptions::Sync").skip();
        collectInfoMaps.Info("AMSCore::AcceptPrivacyTask::SyncOptions::NoSync").skip();
        collectInfoMaps.Info("AMSCore::AcceptPrivacyTask::accept").skip();
        collectInfoMaps.Info("AMSCore::AcceptPrivacyTask::getNeedsAcceptance").skip();
        collectInfoMaps.Info("AMSCore::AcceptPrivacyTask::getStatus").skip();
        collectInfoMaps.Info("std::shared_ptr<AMSCore::IPrivacyProvider>", "std::shared_ptr<IPrivacyProvider>").skip();
    }
}
