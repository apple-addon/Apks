package com.apple.mediaservices.amskit.ratings;

import bi.AbstractC10053E;
import bi.C10077p;
import com.apple.mediaservices.amskit.bindings.ContentRatingVector;
import com.apple.mediaservices.amskit.bindings.RatingSystemVector;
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
@Metadata(m26486d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0004\u001a\u00020\u0005*\u00060\u0001j\u0002`\u0006H\u0002\u001a\u0010\u0010\u0004\u001a\u00020\u0007*\u00060\u0003j\u0002`\bH\u0002\u001a\f\u0010\u0004\u001a\u00020\t*\u00020\nH\u0002*\f\b\u0002\u0010\u0000\"\u00020\u00012\u00020\u0001*\f\b\u0002\u0010\u0002\"\u00020\u00032\u00020\u0003¨\u0006\u000b"}, m26487d2 = {"NativeRatingsStorefront", "Lcom/apple/mediaservices/amskit/bindings/RatingsStorefront;", "NativeRatingSystem", "Lcom/apple/mediaservices/amskit/bindings/RatingSystem;", "toPublic", "Lcom/apple/mediaservices/amskit/ratings/RatingsStorefront;", "Lcom/apple/mediaservices/amskit/ratings/NativeRatingsStorefront;", "Lcom/apple/mediaservices/amskit/ratings/RatingSystem;", "Lcom/apple/mediaservices/amskit/ratings/NativeRatingSystem;", "Lcom/apple/mediaservices/amskit/ratings/ContentRating;", "Lcom/apple/mediaservices/amskit/bindings/ContentRating;", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class RatingsProviderTaskKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final RatingsStorefront toPublic(com.apple.mediaservices.amskit.bindings.RatingsStorefront ratingsStorefront) {
        RatingSystemVector ratingSystemVectorRatingSystems = ratingsStorefront.ratingSystems();
        C23538i c23538iM29867o = C23539j.m29867o(ratingSystemVectorRatingSystems.size());
        ArrayList arrayList = new ArrayList(C10077p.m14397A(c23538iM29867o, 10));
        Iterator<Long> it = c23538iM29867o.iterator();
        while (((C23537h) it).f78745c) {
            com.apple.mediaservices.amskit.bindings.RatingSystem ratingSystem = ratingSystemVectorRatingSystems.get(((AbstractC10053E) it).mo14315a());
            C19981l.m26524f(ratingSystem, "get(...)");
            arrayList.add(toPublic(ratingSystem));
        }
        String strStringOrEmpty = BytePointerUtilsKt.stringOrEmpty(ratingsStorefront.storefrontID());
        String strStringOrEmpty2 = BytePointerUtilsKt.stringOrEmpty(ratingsStorefront.name());
        String strStringOrEmpty3 = BytePointerUtilsKt.stringOrEmpty(ratingsStorefront.defaultLanguage());
        StringVector stringVectorSupportedLanguages = ratingsStorefront.supportedLanguages();
        C19981l.m26524f(stringVectorSupportedLanguages, "supportedLanguages(...)");
        return new RatingsStorefront(strStringOrEmpty, strStringOrEmpty2, strStringOrEmpty3, C1471t.m2521M(StringVectorUtilsKt.asSequence(stringVectorSupportedLanguages)), RatingsInfoMediaType.INSTANCE.fromNative(ratingsStorefront.mediaType()), arrayList);
    }

    private static final RatingSystem toPublic(com.apple.mediaservices.amskit.bindings.RatingSystem ratingSystem) {
        ContentRatingVector contentRatingVectorContentRatings = ratingSystem.contentRatings();
        C23538i c23538iM29867o = C23539j.m29867o(contentRatingVectorContentRatings.size());
        ArrayList arrayList = new ArrayList(C10077p.m14397A(c23538iM29867o, 10));
        Iterator<Long> it = c23538iM29867o.iterator();
        while (((C23537h) it).f78745c) {
            com.apple.mediaservices.amskit.bindings.ContentRating contentRating = contentRatingVectorContentRatings.get(((AbstractC10053E) it).mo14315a());
            C19981l.m26524f(contentRating, "get(...)");
            arrayList.add(toPublic(contentRating));
        }
        String strStringOrEmpty = BytePointerUtilsKt.stringOrEmpty(ratingSystem.ratingSystemID());
        String strKind = ratingSystem.kind();
        String strLabel = ratingSystem.label();
        StringVector stringVectorTypes = ratingSystem.types();
        C19981l.m26524f(stringVectorTypes, "types(...)");
        return new RatingSystem(strStringOrEmpty, strKind, strLabel, arrayList, C1471t.m2521M(StringVectorUtilsKt.asSequence(stringVectorTypes)));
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
