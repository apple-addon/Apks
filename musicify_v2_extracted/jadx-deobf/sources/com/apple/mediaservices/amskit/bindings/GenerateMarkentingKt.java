package com.apple.mediaservices.amskit.bindings;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, m26487d2 = {"generateMarketing", "", "Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class GenerateMarkentingKt {
    public static final void generateMarketing(CollectInfoMaps collectInfoMaps) {
        C19981l.m26525g(collectInfoMaps, "<this>");
        collectInfoMaps.Info("AMSCore::PurchaseTask::BuyParams").pointerTypes("com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl");
        collectInfoMaps.Info("std::reference_wrapper<const std::string>").pointerTypes("StringReferenceWrapper");
        collectInfoMaps.Info("std::reference_wrapper<const AMSCore::AnyMap>").pointerTypes("AnyMapReferenceWrapper");
        GenerateTasksKt.makeExpectedInfo$default(collectInfoMaps, "std::reference_wrapper<const AMSCore::AnyMap>", "AnyMapReferenceWrapper", "AnyMapReferenceWrapper", "AnyMapReferenceWrapper", "ExpectedAnyMapReferenceWrapper", null, null, null, null, 480, null);
        collectInfoMaps.Info("AMSCore::MarketingItem::MediaArtworkMap", "std::map<MediaArtwork::Flavor, MediaArtwork, std::less<>>").pointerTypes("com.apple.mediaservices.amskit.bindings.marketing.MediaArtworkMap");
        collectInfoMaps.Info("std::shared_ptr<const AMSCore::AnyMap>").annotations("@SharedPtr(\"const AMSCore::AnyMap\")", "@Const").pointerTypes("com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl");
        GenerateTasksKt.makeTaskAndExpectedInfo$default(collectInfoMaps, "AMSCore::MarketingItem", null, null, null, null, null, null, false, null, null, null, 2046, null);
        collectInfoMaps.Info("AMSCore::Task<AMSCore::MarketingItem>", "Task<MarketingItem>").pointerTypes("MarketingItemTask");
        collectInfoMaps.Info("std::shared_ptr<AMSCore::MediaService>", "std::shared_ptr<MediaService>").skip();
        GenerateTasksKt.makeExpectedInfo$default(collectInfoMaps, "AMSCore::MarketingItemAction", null, null, null, null, null, null, null, null, 510, null);
        GenerateTasksKt.makeExpectedInfo$default(collectInfoMaps, "AMSCore::MediaArtwork", null, null, null, null, null, null, null, null, 510, null);
        GenerateTasksKt.makeExpectedInfo$default(collectInfoMaps, "AMSCore::MediaArtwork::Color", "com.apple.mediaservices.amskit.bindings.MediaArtwork.Color", "MediaArtworkColor", "com.apple.mediaservices.amskit.bindings.MediaArtwork.Color", null, null, null, null, null, 496, null);
        collectInfoMaps.Info("AMSCore::MediaArtwork::Formats").skipDefaults();
        collectInfoMaps.Info("AMSCore::MediaArtwork::CropStyles").skipDefaults();
        collectInfoMaps.Info("AMSCore::MediaArtwork::ColorKinds").skipDefaults();
        collectInfoMaps.Info("AMSCore::FetchMarketingItemTask::Options").pointerTypes("FetchMarketingItemTaskOptions");
        collectInfoMaps.Info("AMSCore::FetchMarketingItemTask::OptionsBuilder").pointerTypes("FetchMarketingItemTaskOptionsBuilder");
    }
}
