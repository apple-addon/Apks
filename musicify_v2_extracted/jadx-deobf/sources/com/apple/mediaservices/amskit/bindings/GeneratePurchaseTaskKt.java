package com.apple.mediaservices.amskit.bindings;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, m26487d2 = {"generatePurchaseTask", "", "Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class GeneratePurchaseTaskKt {
    public static final void generatePurchaseTask(CollectInfoMaps collectInfoMaps) {
        C19981l.m26525g(collectInfoMaps, "<this>");
        collectInfoMaps.Info("AMSCore::PurchaseTask::Options").skipDefaults().pointerTypes("PurchaseTaskOptions");
        collectInfoMaps.Info("AMSCore::PurchaseTask::OptionsBuilder").pointerTypes("PurchaseTaskOptionsBuilder");
        collectInfoMaps.Info("std::shared_ptr<const AMSCore::PurchaseTask::Options>", "std::shared_ptr<const Options>").annotations("@SharedPtr(\"const AMSCore::PurchaseTask::Options\")").pointerTypes("PurchaseTaskOptions");
        collectInfoMaps.Info("AMSCore::PurchaseTask::perform").javaText("@Namespace(\"AMSCore::PurchaseTask\")\n@ByVal\n@Name(\"perform\")\npublic static native PurchaseTaskResultTask performPurchaseTask(\n    @ByVal Session session, @ByRef(true) PurchaseTaskOptions options);");
        collectInfoMaps.Info("AMSCore::PurchaseTask::Type").pointerTypes("byte").annotations("@Cast(\"AMSCore::PurchaseTask::Type\")");
        collectInfoMaps.Info("AMSCore::PurchaseTask::IHandler").skip().pointerTypes("com.apple.mediaservices.amskit.purchase.PurchaseHandlerAdaptor");
        collectInfoMaps.Info("std::shared_ptr<AMSCore::PurchaseTask::IHandler>", "std::shared_ptr<IHandler>").annotations("@SharedPtr").pointerTypes("com.apple.mediaservices.amskit.purchase.PurchaseHandlerAdaptor");
        collectInfoMaps.Info("AMSCore::PurchaseTask::Options::Options(const AMSCore::PurchaseTask::Options &)").skip();
        collectInfoMaps.Info("AMSCore::PurchaseTask::OptionsBuilder::peek").skip();
        collectInfoMaps.Info("AMSCore::PurchaseTask::Options::KeyProductType").skip();
        collectInfoMaps.Info("AMSCore::PurchaseTask::parseBuyParams").javaText("@Namespace(\"AMSCore::PurchaseTask\")\n@ByVal\n@Name(\"parseBuyParams\")\npublic static native ExpectedAMSAnyMapImpl parseBuyParams(@StdString String buyParamsString);");
        GenerateTasksKt.makeTaskAndExpectedInfo$default(collectInfoMaps, "AMSCore::PurchaseTask::Result", "PurchaseTaskResult", "PurchaseTaskResult", "PurchaseTaskResult", null, null, null, false, null, null, null, 2032, null);
    }
}
