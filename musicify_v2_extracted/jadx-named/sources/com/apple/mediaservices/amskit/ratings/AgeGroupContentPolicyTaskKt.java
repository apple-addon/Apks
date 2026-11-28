package com.apple.mediaservices.amskit.ratings;

import bi.AbstractC10053E;
import bi.C10077p;
import com.apple.mediaservices.amskit.bindings.ContentRatingVector;
import com.apple.mediaservices.amskit.bindings.StringVector;
import com.apple.mediaservices.amskit.bindings.StringVectorUtilsKt;
import com.apple.mediaservices.amskit.bindings.ratings.ContentRatingHelpers;
import com.apple.mediaservices.amskit.utils.BytePointerUtilsKt;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p128Fj.C1471t;
import p902ui.C23537h;
import p902ui.C23538i;
import p902ui.C23539j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000&\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0007\u001a\u00020\u0002*\u00060\u0004j\u0002`\bH\u0002\u001a\u0010\u0010\u0007\u001a\u00020\t*\u00060\u0006j\u0002`\nH\u0002*\u0016\u0010\u0000\"\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0001*\f\b\u0002\u0010\u0003\"\u00020\u00042\u00020\u0004*\f\b\u0002\u0010\u0005\"\u00020\u00062\u00020\u0006¨\u0006\u000b"}, m26487d2 = {"AgeGroupContentPolicyResult", "", "Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicy;", "NativeAgeGroupContentPolicy", "Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicy;", "NativeContentRating", "Lcom/apple/mediaservices/amskit/bindings/ContentRating;", "toPublic", "Lcom/apple/mediaservices/amskit/ratings/NativeAgeGroupContentPolicy;", "Lcom/apple/mediaservices/amskit/ratings/ContentRating;", "Lcom/apple/mediaservices/amskit/ratings/NativeContentRating;", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AgeGroupContentPolicyTaskKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final AgeGroupContentPolicy toPublic(com.apple.mediaservices.amskit.bindings.AgeGroupContentPolicy ageGroupContentPolicy) {
        ContentRatingVector contentRatingVectorRecommendedContentRatings = ageGroupContentPolicy.recommendedContentRatings();
        C23538i c23538iM29867o = C23539j.m29867o(contentRatingVectorRecommendedContentRatings.size());
        ArrayList arrayList = new ArrayList(C10077p.m14397A(c23538iM29867o, 10));
        Iterator<Long> it = c23538iM29867o.iterator();
        while (((C23537h) it).f78745c) {
            com.apple.mediaservices.amskit.bindings.ContentRating contentRating = contentRatingVectorRecommendedContentRatings.get(((AbstractC10053E) it).mo14315a());
            C19981l.m26524f(contentRating, "get(...)");
            arrayList.add(toPublic(contentRating));
        }
        return new AgeGroupContentPolicy(BytePointerUtilsKt.stringOrEmpty(ageGroupContentPolicy.identifier()), ageGroupContentPolicy.ageGroup(), ageGroupContentPolicy.allowPurchases(), arrayList);
    }

    private static final ContentRating toPublic(com.apple.mediaservices.amskit.bindings.ContentRating contentRating) {
        String strStringOrEmpty = BytePointerUtilsKt.stringOrEmpty(contentRating.contentRatingID());
        String strKind = contentRating.kind();
        String strLabel = contentRating.label();
        String strName = contentRating.name();
        String strRatingDescription = contentRating.ratingDescription();
        StringVector stringVectorTypes = contentRating.types();
        C19981l.m26524f(stringVectorTypes, "types(...)");
        return new ContentRating(strStringOrEmpty, strKind, strLabel, strName, strRatingDescription, C1471t.m2521M(StringVectorUtilsKt.asSequence(stringVectorTypes)), ContentRatingHelpers.hasValue(contentRating) ? Long.valueOf(ContentRatingHelpers.valueOrDefault(contentRating, 0L)) : null);
    }
}
