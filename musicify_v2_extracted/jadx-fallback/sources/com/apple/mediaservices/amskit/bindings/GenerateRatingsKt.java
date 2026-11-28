package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\f\u0010\u0003\u001a\u00020\u0001*\u00020\u0002H\u0002¨\u0006\u0004"}, d2 = {"generateRatings", "", "Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;", "generateRatingsProviderTask", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class GenerateRatingsKt {
    public static final void generateRatings(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r14) {
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r14, r1)
            java.lang.String r1 = "AMSCore::ContentRating::fromMap"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::ContentRating::fromVector"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::ContentRating::operator=="
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            r1.skip()
            java.lang.String r1 = "std::ostream &AMSCore::operator<<(std::ostream &, const AMSCore::ContentRating &)"
            java.lang.String r2 = "std::ostream &AMSCore::operator<<(std::ostream &, const ContentRating &)"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::ContentRating::imageURL"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::ContentRating::value"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            r1.skip()
            java.lang.String r1 = "std::vector<AMSCore::ContentRating>"
            java.lang.String r2 = "std::vector<ContentRating>"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            java.lang.String r2 = "ContentRatingVector"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r2)
            r1.define()
            java.lang.String r1 = "AMSCore::AgeGroupContentPolicy::fromMap"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::AgeGroupContentPolicy::operator=="
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            r1.skip()
            java.lang.String r1 = "std::ostream &AMSCore::operator<<(std::ostream &, const AMSCore::AgeGroupContentPolicy &)"
            java.lang.String r2 = "std::ostream &AMSCore::operator<<(std::ostream &, const AgeGroupContentPolicy &)"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            r1.skip()
            java.lang.String r1 = "std::vector<AMSCore::AgeGroupContentPolicy>"
            java.lang.String r2 = "std::vector<AgeGroupContentPolicy>"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            java.lang.String r2 = "AgeGroupContentPolicyVector"
            java.lang.String[] r3 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r3)
            r1.define()
            java.lang.String r1 = "AMSCore::AgeGroupContentPolicyResult"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            r1.base(r2)
            java.lang.String r1 = "AMSCore::AgeGroupContentPolicyResult::fromMap"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::AgeGroupContentPolicyMediaType"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            org.bytedeco.javacpp.tools.Info r1 = r1.enumerate()
            java.lang.String r2 = "byte"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r2)
            java.lang.String r2 = "@Cast(\"AMSCore::AgeGroupContentPolicyMediaType\")"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.annotations(r2)
            java.lang.String r1 = "std::ostream &AMSCore::operator<<(std::ostream &, const AMSCore::AgeGroupContentPolicyMediaType &)"
            java.lang.String r2 = "std::ostream &AMSCore::operator<<(std::ostream &, const AgeGroupContentPolicyMediaType &)"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::AgeGroupContentPolicyTask::Options"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            java.lang.String r2 = "AgeGroupContentPolicyTaskOptions"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            java.lang.String r1 = "AMSCore::AgeGroupContentPolicyTask::OptionsBuilder"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r14.Info(r1)
            java.lang.String r2 = "AgeGroupContentPolicyTaskOptionsBuilder"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            r12 = 2046(0x7fe, float:2.867E-42)
            r13 = 0
            java.lang.String r1 = "AMSCore::AgeGroupContentPolicyResult"
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r0 = r14
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeTaskAndExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            generateRatingsProviderTask(r14)
            return
    }

    private static final void generateRatingsProviderTask(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r15) {
            java.lang.String r0 = "AMSCore::RatingsInfoMediaType"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r15.Info(r0)
            org.bytedeco.javacpp.tools.Info r0 = r0.enumerate()
            java.lang.String r1 = "byte"
            java.lang.String[] r2 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r0 = r0.pointerTypes(r2)
            java.lang.String r2 = "@Cast(\"AMSCore::RatingsInfoMediaType\")"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r0.annotations(r2)
            java.lang.String r0 = "std::ostream &AMSCore::operator<<(std::ostream &, const AMSCore::RatingsInfoMediaType &)"
            java.lang.String r2 = "std::ostream &AMSCore::operator<<(std::ostream &, const RatingsInfoMediaType &)"
            java.lang.String[] r0 = new java.lang.String[]{r0, r2}
            org.bytedeco.javacpp.tools.Info r0 = r15.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::RatingsUseCase"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r15.Info(r0)
            org.bytedeco.javacpp.tools.Info r0 = r0.enumerate()
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r0 = r0.pointerTypes(r1)
            java.lang.String r1 = "@Cast(\"AMSCore::RatingsUseCase\")"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r0.annotations(r1)
            java.lang.String r0 = "AMSCore::RatingSystem::fromMap"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r15.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::RatingSystem::operator=="
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r15.Info(r0)
            r0.skip()
            java.lang.String r0 = "std::ostream &AMSCore::operator<<(std::ostream &, const AMSCore::RatingSystem &)"
            java.lang.String r1 = "std::ostream &AMSCore::operator<<(std::ostream &, const RatingSystem &)"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            org.bytedeco.javacpp.tools.Info r0 = r15.Info(r0)
            r0.skip()
            java.lang.String r0 = "std::vector<AMSCore::RatingSystem>"
            java.lang.String r1 = "std::vector<RatingSystem>"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            org.bytedeco.javacpp.tools.Info r0 = r15.Info(r0)
            java.lang.String r1 = "RatingSystemVector"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r0 = r0.pointerTypes(r1)
            r0.define()
            java.lang.String r0 = "AMSCore::RatingsStorefront::fromMap"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r15.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::RatingsStorefront::operator=="
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r15.Info(r0)
            r0.skip()
            java.lang.String r0 = "std::ostream &AMSCore::operator<<(std::ostream &, const AMSCore::RatingsStorefront &)"
            java.lang.String r1 = "std::ostream &AMSCore::operator<<(std::ostream &, const RatingsStorefront &)"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            org.bytedeco.javacpp.tools.Info r0 = r15.Info(r0)
            r0.skip()
            java.lang.String r0 = "std::vector<AMSCore::RatingsStorefront>"
            java.lang.String r1 = "std::vector<RatingsStorefront>"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            org.bytedeco.javacpp.tools.Info r0 = r15.Info(r0)
            java.lang.String r1 = "RatingsStorefrontVector"
            java.lang.String[] r2 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r0 = r0.pointerTypes(r2)
            r0.define()
            java.lang.String r0 = "AMSCore::RatingsProviderResult"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r15.Info(r0)
            r0.base(r1)
            java.lang.String r0 = "AMSCore::RatingsProviderResult::fromMap"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r15.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::RatingsProviderResult::ratingWithValue"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r15.Info(r0)
            r0.skip()
            r13 = 2046(0x7fe, float:2.867E-42)
            r14 = 0
            java.lang.String r2 = "AMSCore::RatingsStorefront"
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r1 = r15
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeTaskAndExpectedInfo$default(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            java.lang.String r15 = "AMSCore::RatingsProviderTask::getAll"
            java.lang.String[] r15 = new java.lang.String[]{r15}
            org.bytedeco.javacpp.tools.Info r15 = r1.Info(r15)
            r15.skip()
            java.lang.String r15 = "AMSCore::RatingsProviderTask::getApps"
            java.lang.String[] r15 = new java.lang.String[]{r15}
            org.bytedeco.javacpp.tools.Info r15 = r1.Info(r15)
            r15.skip()
            java.lang.String r15 = "AMSCore::RatingsProviderTask::getBooks"
            java.lang.String[] r15 = new java.lang.String[]{r15}
            org.bytedeco.javacpp.tools.Info r15 = r1.Info(r15)
            r15.skip()
            java.lang.String r15 = "AMSCore::RatingsProviderTask::getMusic"
            java.lang.String[] r15 = new java.lang.String[]{r15}
            org.bytedeco.javacpp.tools.Info r15 = r1.Info(r15)
            r15.skip()
            java.lang.String r15 = "AMSCore::RatingsProviderTask::getPodcasts"
            java.lang.String[] r15 = new java.lang.String[]{r15}
            org.bytedeco.javacpp.tools.Info r15 = r1.Info(r15)
            r15.skip()
            java.lang.String r15 = "AMSCore::RatingsProviderTask::getVideo"
            java.lang.String[] r15 = new java.lang.String[]{r15}
            org.bytedeco.javacpp.tools.Info r15 = r1.Info(r15)
            r15.skip()
            return
    }
}
