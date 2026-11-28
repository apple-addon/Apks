package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"generateMarketing", "", "Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class GenerateMarkentingKt {
    public static final void generateMarketing(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r14) {
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r14, r1)
            java.lang.String r1 = "AMSCore::PurchaseTask::BuyParams"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            java.lang.String r12 = "com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl"
            java.lang.String[] r2 = new java.lang.String[]{r12}
            r1.pointerTypes(r2)
            java.lang.String r1 = "std::reference_wrapper<const std::string>"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            java.lang.String r2 = "StringReferenceWrapper"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            java.lang.String r1 = "std::reference_wrapper<const AMSCore::AnyMap>"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            java.lang.String r2 = "AnyMapReferenceWrapper"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            r10 = 480(0x1e0, float:6.73E-43)
            r11 = 0
            java.lang.String r1 = "std::reference_wrapper<const AMSCore::AnyMap>"
            java.lang.String r2 = "AnyMapReferenceWrapper"
            java.lang.String r3 = "AnyMapReferenceWrapper"
            java.lang.String r4 = "AnyMapReferenceWrapper"
            java.lang.String r5 = "ExpectedAnyMapReferenceWrapper"
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r0 = r14
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.String r1 = "AMSCore::MarketingItem::MediaArtworkMap"
            java.lang.String r2 = "std::map<MediaArtwork::Flavor, MediaArtwork, std::less<>>"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            java.lang.String r2 = "com.apple.mediaservices.amskit.bindings.marketing.MediaArtworkMap"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            java.lang.String r1 = "std::shared_ptr<const AMSCore::AnyMap>"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            java.lang.String r2 = "@SharedPtr(\"const AMSCore::AnyMap\")"
            java.lang.String r3 = "@Const"
            java.lang.String[] r2 = new java.lang.String[]{r2, r3}
            org.bytedeco.javacpp.tools.Info r1 = r1.annotations(r2)
            java.lang.String[] r2 = new java.lang.String[]{r12}
            r1.pointerTypes(r2)
            r12 = 2046(0x7fe, float:2.867E-42)
            r13 = 0
            java.lang.String r1 = "AMSCore::MarketingItem"
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r8 = 0
            r10 = 0
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeTaskAndExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            java.lang.String r1 = "AMSCore::Task<AMSCore::MarketingItem>"
            java.lang.String r2 = "Task<MarketingItem>"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            java.lang.String r2 = "MarketingItemTask"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            java.lang.String r1 = "std::shared_ptr<AMSCore::MediaService>"
            java.lang.String r2 = "std::shared_ptr<MediaService>"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            r1.skip()
            r10 = 510(0x1fe, float:7.15E-43)
            java.lang.String r1 = "AMSCore::MarketingItemAction"
            r2 = 0
            r8 = 0
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.String r1 = "AMSCore::MediaArtwork"
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r10 = 496(0x1f0, float:6.95E-43)
            java.lang.String r1 = "AMSCore::MediaArtwork::Color"
            java.lang.String r2 = "com.apple.mediaservices.amskit.bindings.MediaArtwork.Color"
            java.lang.String r3 = "MediaArtworkColor"
            java.lang.String r4 = "com.apple.mediaservices.amskit.bindings.MediaArtwork.Color"
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.String r1 = "AMSCore::MediaArtwork::Formats"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            r1.skipDefaults()
            java.lang.String r1 = "AMSCore::MediaArtwork::CropStyles"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            r1.skipDefaults()
            java.lang.String r1 = "AMSCore::MediaArtwork::ColorKinds"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            r1.skipDefaults()
            java.lang.String r1 = "AMSCore::FetchMarketingItemTask::Options"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            java.lang.String r2 = "FetchMarketingItemTaskOptions"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            java.lang.String r1 = "AMSCore::FetchMarketingItemTask::OptionsBuilder"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r0 = r14.Info(r1)
            java.lang.String r1 = "FetchMarketingItemTaskOptionsBuilder"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r0.pointerTypes(r1)
            return
    }
}
