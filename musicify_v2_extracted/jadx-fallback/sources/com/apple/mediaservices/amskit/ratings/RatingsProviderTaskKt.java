package com.apple.mediaservices.amskit.ratings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0004\u001a\u00020\u0005*\u00060\u0001j\u0002`\u0006H\u0002\u001a\u0010\u0010\u0004\u001a\u00020\u0007*\u00060\u0003j\u0002`\bH\u0002\u001a\f\u0010\u0004\u001a\u00020\t*\u00020\nH\u0002*\f\b\u0002\u0010\u0000\"\u00020\u00012\u00020\u0001*\f\b\u0002\u0010\u0002\"\u00020\u00032\u00020\u0003¨\u0006\u000b"}, d2 = {"NativeRatingsStorefront", "Lcom/apple/mediaservices/amskit/bindings/RatingsStorefront;", "NativeRatingSystem", "Lcom/apple/mediaservices/amskit/bindings/RatingSystem;", "toPublic", "Lcom/apple/mediaservices/amskit/ratings/RatingsStorefront;", "Lcom/apple/mediaservices/amskit/ratings/NativeRatingsStorefront;", "Lcom/apple/mediaservices/amskit/ratings/RatingSystem;", "Lcom/apple/mediaservices/amskit/ratings/NativeRatingSystem;", "Lcom/apple/mediaservices/amskit/ratings/ContentRating;", "Lcom/apple/mediaservices/amskit/bindings/ContentRating;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RatingsProviderTaskKt {
    public static final /* synthetic */ com.apple.mediaservices.amskit.ratings.RatingsStorefront access$toPublic(com.apple.mediaservices.amskit.bindings.RatingsStorefront r0) {
            com.apple.mediaservices.amskit.ratings.RatingsStorefront r0 = toPublic(r0)
            return r0
    }

    private static final com.apple.mediaservices.amskit.ratings.ContentRating toPublic(com.apple.mediaservices.amskit.bindings.ContentRating r9) {
            com.apple.mediaservices.amskit.ratings.ContentRating r0 = new com.apple.mediaservices.amskit.ratings.ContentRating
            org.bytedeco.javacpp.BytePointer r1 = r9.contentRatingID()
            java.lang.String r1 = com.apple.mediaservices.amskit.utils.BytePointerUtilsKt.stringOrEmpty(r1)
            java.lang.String r2 = r9.kind()
            java.lang.String r3 = r9.label()
            java.lang.String r4 = r9.name()
            java.lang.String r5 = r9.ratingDescription()
            com.apple.mediaservices.amskit.bindings.StringVector r6 = r9.types()
            java.lang.String r7 = "types(...)"
            kotlin.jvm.internal.l.f(r6, r7)
            Fj.i r6 = com.apple.mediaservices.amskit.bindings.StringVectorUtilsKt.asSequence(r6)
            java.util.List r6 = Fj.t.M(r6)
            boolean r7 = com.apple.mediaservices.amskit.bindings.ratings.ContentRatingHelpers.hasValue(r9)
            if (r7 == 0) goto L3d
            r7 = 0
            long r7 = com.apple.mediaservices.amskit.bindings.ratings.ContentRatingHelpers.valueOrDefault(r9, r7)
            java.lang.Long r9 = java.lang.Long.valueOf(r7)
        L3b:
            r7 = r9
            goto L3f
        L3d:
            r9 = 0
            goto L3b
        L3f:
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    private static final com.apple.mediaservices.amskit.ratings.RatingSystem toPublic(com.apple.mediaservices.amskit.bindings.RatingSystem r8) {
            com.apple.mediaservices.amskit.bindings.ContentRatingVector r0 = r8.contentRatings()
            long r1 = r0.size()
            ui.i r1 = p425ui.j.o(r1)
            java.util.ArrayList r6 = new java.util.ArrayList
            r2 = 10
            int r2 = p042bi.p.A(r1, r2)
            r6.<init>(r2)
            java.util.Iterator r1 = r1.iterator()
        L1b:
            r2 = r1
            ui.h r2 = (p425ui.h) r2
            boolean r2 = r2.f76989c
            if (r2 == 0) goto L3a
            r2 = r1
            bi.E r2 = (p042bi.E) r2
            long r2 = r2.a()
            com.apple.mediaservices.amskit.bindings.ContentRating r2 = r0.get(r2)
            java.lang.String r3 = "get(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            com.apple.mediaservices.amskit.ratings.ContentRating r2 = toPublic(r2)
            r6.add(r2)
            goto L1b
        L3a:
            com.apple.mediaservices.amskit.ratings.RatingSystem r2 = new com.apple.mediaservices.amskit.ratings.RatingSystem
            org.bytedeco.javacpp.BytePointer r0 = r8.ratingSystemID()
            java.lang.String r3 = com.apple.mediaservices.amskit.utils.BytePointerUtilsKt.stringOrEmpty(r0)
            java.lang.String r4 = r8.kind()
            java.lang.String r5 = r8.label()
            com.apple.mediaservices.amskit.bindings.StringVector r8 = r8.types()
            java.lang.String r0 = "types(...)"
            kotlin.jvm.internal.l.f(r8, r0)
            Fj.i r8 = com.apple.mediaservices.amskit.bindings.StringVectorUtilsKt.asSequence(r8)
            java.util.List r7 = Fj.t.M(r8)
            r2.<init>(r3, r4, r5, r6, r7)
            return r2
    }

    private static final com.apple.mediaservices.amskit.ratings.RatingsStorefront toPublic(com.apple.mediaservices.amskit.bindings.RatingsStorefront r9) {
            com.apple.mediaservices.amskit.bindings.RatingSystemVector r0 = r9.ratingSystems()
            long r1 = r0.size()
            ui.i r1 = p425ui.j.o(r1)
            java.util.ArrayList r8 = new java.util.ArrayList
            r2 = 10
            int r2 = p042bi.p.A(r1, r2)
            r8.<init>(r2)
            java.util.Iterator r1 = r1.iterator()
        L1b:
            r2 = r1
            ui.h r2 = (p425ui.h) r2
            boolean r2 = r2.f76989c
            if (r2 == 0) goto L3a
            r2 = r1
            bi.E r2 = (p042bi.E) r2
            long r2 = r2.a()
            com.apple.mediaservices.amskit.bindings.RatingSystem r2 = r0.get(r2)
            java.lang.String r3 = "get(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            com.apple.mediaservices.amskit.ratings.RatingSystem r2 = toPublic(r2)
            r8.add(r2)
            goto L1b
        L3a:
            com.apple.mediaservices.amskit.ratings.RatingsStorefront r2 = new com.apple.mediaservices.amskit.ratings.RatingsStorefront
            org.bytedeco.javacpp.BytePointer r0 = r9.storefrontID()
            java.lang.String r3 = com.apple.mediaservices.amskit.utils.BytePointerUtilsKt.stringOrEmpty(r0)
            org.bytedeco.javacpp.BytePointer r0 = r9.name()
            java.lang.String r4 = com.apple.mediaservices.amskit.utils.BytePointerUtilsKt.stringOrEmpty(r0)
            org.bytedeco.javacpp.BytePointer r0 = r9.defaultLanguage()
            java.lang.String r5 = com.apple.mediaservices.amskit.utils.BytePointerUtilsKt.stringOrEmpty(r0)
            com.apple.mediaservices.amskit.bindings.StringVector r0 = r9.supportedLanguages()
            java.lang.String r1 = "supportedLanguages(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            Fj.i r0 = com.apple.mediaservices.amskit.bindings.StringVectorUtilsKt.asSequence(r0)
            java.util.List r6 = Fj.t.M(r0)
            com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType$Companion r0 = com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType.Companion
            byte r9 = r9.mediaType()
            com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType r7 = r0.fromNative(r9)
            r2.<init>(r3, r4, r5, r6, r7, r8)
            return r2
    }
}
