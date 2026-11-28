package com.apple.mediaservices.amskit.bindings;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\f\u0010\u0003\u001a\u00020\u0001*\u00020\u0002H\u0002¨\u0006\u0004"}, m26487d2 = {"generateRatings", "", "Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;", "generateRatingsProviderTask", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class GenerateRatingsKt {
    public static final void generateRatings(CollectInfoMaps collectInfoMaps) {
        C19981l.m26525g(collectInfoMaps, "<this>");
        collectInfoMaps.Info("AMSCore::ContentRating::fromMap").skip();
        collectInfoMaps.Info("AMSCore::ContentRating::fromVector").skip();
        collectInfoMaps.Info("AMSCore::ContentRating::operator==").skip();
        collectInfoMaps.Info("std::ostream &AMSCore::operator<<(std::ostream &, const AMSCore::ContentRating &)", "std::ostream &AMSCore::operator<<(std::ostream &, const ContentRating &)").skip();
        collectInfoMaps.Info("AMSCore::ContentRating::imageURL").skip();
        collectInfoMaps.Info("AMSCore::ContentRating::value").skip();
        collectInfoMaps.Info("std::vector<AMSCore::ContentRating>", "std::vector<ContentRating>").pointerTypes("ContentRatingVector").define();
        collectInfoMaps.Info("AMSCore::AgeGroupContentPolicy::fromMap").skip();
        collectInfoMaps.Info("AMSCore::AgeGroupContentPolicy::operator==").skip();
        collectInfoMaps.Info("std::ostream &AMSCore::operator<<(std::ostream &, const AMSCore::AgeGroupContentPolicy &)", "std::ostream &AMSCore::operator<<(std::ostream &, const AgeGroupContentPolicy &)").skip();
        collectInfoMaps.Info("std::vector<AMSCore::AgeGroupContentPolicy>", "std::vector<AgeGroupContentPolicy>").pointerTypes("AgeGroupContentPolicyVector").define();
        collectInfoMaps.Info("AMSCore::AgeGroupContentPolicyResult").base("AgeGroupContentPolicyVector");
        collectInfoMaps.Info("AMSCore::AgeGroupContentPolicyResult::fromMap").skip();
        collectInfoMaps.Info("AMSCore::AgeGroupContentPolicyMediaType").enumerate().pointerTypes("byte").annotations("@Cast(\"AMSCore::AgeGroupContentPolicyMediaType\")");
        collectInfoMaps.Info("std::ostream &AMSCore::operator<<(std::ostream &, const AMSCore::AgeGroupContentPolicyMediaType &)", "std::ostream &AMSCore::operator<<(std::ostream &, const AgeGroupContentPolicyMediaType &)").skip();
        collectInfoMaps.Info("AMSCore::AgeGroupContentPolicyTask::Options").pointerTypes("AgeGroupContentPolicyTaskOptions");
        collectInfoMaps.Info("AMSCore::AgeGroupContentPolicyTask::OptionsBuilder").pointerTypes("AgeGroupContentPolicyTaskOptionsBuilder");
        GenerateTasksKt.makeTaskAndExpectedInfo$default(collectInfoMaps, "AMSCore::AgeGroupContentPolicyResult", null, null, null, null, null, null, false, null, null, null, 2046, null);
        generateRatingsProviderTask(collectInfoMaps);
    }

    private static final void generateRatingsProviderTask(CollectInfoMaps collectInfoMaps) {
        collectInfoMaps.Info("AMSCore::RatingsInfoMediaType").enumerate().pointerTypes("byte").annotations("@Cast(\"AMSCore::RatingsInfoMediaType\")");
        collectInfoMaps.Info("std::ostream &AMSCore::operator<<(std::ostream &, const AMSCore::RatingsInfoMediaType &)", "std::ostream &AMSCore::operator<<(std::ostream &, const RatingsInfoMediaType &)").skip();
        collectInfoMaps.Info("AMSCore::RatingsUseCase").enumerate().pointerTypes("byte").annotations("@Cast(\"AMSCore::RatingsUseCase\")");
        collectInfoMaps.Info("AMSCore::RatingSystem::fromMap").skip();
        collectInfoMaps.Info("AMSCore::RatingSystem::operator==").skip();
        collectInfoMaps.Info("std::ostream &AMSCore::operator<<(std::ostream &, const AMSCore::RatingSystem &)", "std::ostream &AMSCore::operator<<(std::ostream &, const RatingSystem &)").skip();
        collectInfoMaps.Info("std::vector<AMSCore::RatingSystem>", "std::vector<RatingSystem>").pointerTypes("RatingSystemVector").define();
        collectInfoMaps.Info("AMSCore::RatingsStorefront::fromMap").skip();
        collectInfoMaps.Info("AMSCore::RatingsStorefront::operator==").skip();
        collectInfoMaps.Info("std::ostream &AMSCore::operator<<(std::ostream &, const AMSCore::RatingsStorefront &)", "std::ostream &AMSCore::operator<<(std::ostream &, const RatingsStorefront &)").skip();
        collectInfoMaps.Info("std::vector<AMSCore::RatingsStorefront>", "std::vector<RatingsStorefront>").pointerTypes("RatingsStorefrontVector").define();
        collectInfoMaps.Info("AMSCore::RatingsProviderResult").base("RatingsStorefrontVector");
        collectInfoMaps.Info("AMSCore::RatingsProviderResult::fromMap").skip();
        collectInfoMaps.Info("AMSCore::RatingsProviderResult::ratingWithValue").skip();
        GenerateTasksKt.makeTaskAndExpectedInfo$default(collectInfoMaps, "AMSCore::RatingsStorefront", null, null, null, null, null, null, false, null, null, null, 2046, null);
        collectInfoMaps.Info("AMSCore::RatingsProviderTask::getAll").skip();
        collectInfoMaps.Info("AMSCore::RatingsProviderTask::getApps").skip();
        collectInfoMaps.Info("AMSCore::RatingsProviderTask::getBooks").skip();
        collectInfoMaps.Info("AMSCore::RatingsProviderTask::getMusic").skip();
        collectInfoMaps.Info("AMSCore::RatingsProviderTask::getPodcasts").skip();
        collectInfoMaps.Info("AMSCore::RatingsProviderTask::getVideo").skip();
    }
}
