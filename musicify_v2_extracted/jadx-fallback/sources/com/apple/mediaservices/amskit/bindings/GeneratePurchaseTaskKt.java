package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"generatePurchaseTask", "", "Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class GeneratePurchaseTaskKt {
    public static final void generatePurchaseTask(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r14) {
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r14, r1)
            java.lang.String r1 = "AMSCore::PurchaseTask::Options"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            org.bytedeco.javacpp.tools.Info r1 = r1.skipDefaults()
            java.lang.String r2 = "PurchaseTaskOptions"
            java.lang.String[] r3 = new java.lang.String[]{r2}
            r1.pointerTypes(r3)
            java.lang.String r1 = "AMSCore::PurchaseTask::OptionsBuilder"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            java.lang.String r3 = "PurchaseTaskOptionsBuilder"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r1.pointerTypes(r3)
            java.lang.String r1 = "std::shared_ptr<const AMSCore::PurchaseTask::Options>"
            java.lang.String r3 = "std::shared_ptr<const Options>"
            java.lang.String[] r1 = new java.lang.String[]{r1, r3}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            java.lang.String r3 = "@SharedPtr(\"const AMSCore::PurchaseTask::Options\")"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            org.bytedeco.javacpp.tools.Info r1 = r1.annotations(r3)
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            java.lang.String r1 = "AMSCore::PurchaseTask::perform"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            java.lang.String r2 = "@Namespace(\"AMSCore::PurchaseTask\")\n@ByVal\n@Name(\"perform\")\npublic static native PurchaseTaskResultTask performPurchaseTask(\n    @ByVal Session session, @ByRef(true) PurchaseTaskOptions options);"
            r1.javaText(r2)
            java.lang.String r1 = "AMSCore::PurchaseTask::Type"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            java.lang.String r2 = "byte"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r2)
            java.lang.String r2 = "@Cast(\"AMSCore::PurchaseTask::Type\")"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.annotations(r2)
            java.lang.String r1 = "AMSCore::PurchaseTask::IHandler"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            org.bytedeco.javacpp.tools.Info r1 = r1.skip()
            java.lang.String r2 = "com.apple.mediaservices.amskit.purchase.PurchaseHandlerAdaptor"
            java.lang.String[] r3 = new java.lang.String[]{r2}
            r1.pointerTypes(r3)
            java.lang.String r1 = "std::shared_ptr<AMSCore::PurchaseTask::IHandler>"
            java.lang.String r3 = "std::shared_ptr<IHandler>"
            java.lang.String[] r1 = new java.lang.String[]{r1, r3}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            java.lang.String r3 = "@SharedPtr"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            org.bytedeco.javacpp.tools.Info r1 = r1.annotations(r3)
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            java.lang.String r1 = "AMSCore::PurchaseTask::Options::Options(const AMSCore::PurchaseTask::Options &)"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::PurchaseTask::OptionsBuilder::peek"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::PurchaseTask::Options::KeyProductType"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::PurchaseTask::parseBuyParams"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            java.lang.String r2 = "@Namespace(\"AMSCore::PurchaseTask\")\n@ByVal\n@Name(\"parseBuyParams\")\npublic static native ExpectedAMSAnyMapImpl parseBuyParams(@StdString String buyParamsString);"
            r1.javaText(r2)
            r12 = 2032(0x7f0, float:2.847E-42)
            r13 = 0
            java.lang.String r1 = "AMSCore::PurchaseTask::Result"
            java.lang.String r2 = "PurchaseTaskResult"
            java.lang.String r3 = "PurchaseTaskResult"
            java.lang.String r4 = "PurchaseTaskResult"
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r0 = r14
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeTaskAndExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return
    }
}
