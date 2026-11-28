package com.apple.mediaservices.amskit.ratings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0007\u001a\u00020\u0002*\u00060\u0004j\u0002`\bH\u0002\u001a\u0010\u0010\u0007\u001a\u00020\t*\u00060\u0006j\u0002`\nH\u0002*\u0016\u0010\u0000\"\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0001*\f\b\u0002\u0010\u0003\"\u00020\u00042\u00020\u0004*\f\b\u0002\u0010\u0005\"\u00020\u00062\u00020\u0006¨\u0006\u000b"}, d2 = {"AgeGroupContentPolicyResult", "", "Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicy;", "NativeAgeGroupContentPolicy", "Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicy;", "NativeContentRating", "Lcom/apple/mediaservices/amskit/bindings/ContentRating;", "toPublic", "Lcom/apple/mediaservices/amskit/ratings/NativeAgeGroupContentPolicy;", "Lcom/apple/mediaservices/amskit/ratings/ContentRating;", "Lcom/apple/mediaservices/amskit/ratings/NativeContentRating;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AgeGroupContentPolicyTaskKt {
    public static final /* synthetic */ com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicy access$toPublic(com.apple.mediaservices.amskit.bindings.AgeGroupContentPolicy r0) {
            com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicy r0 = toPublic(r0)
            return r0
    }

    private static final com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicy toPublic(com.apple.mediaservices.amskit.bindings.AgeGroupContentPolicy r5) {
            com.apple.mediaservices.amskit.bindings.ContentRatingVector r0 = r5.recommendedContentRatings()
            long r1 = r0.size()
            ui.i r1 = p425ui.j.o(r1)
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = p042bi.p.A(r1, r3)
            r2.<init>(r3)
            java.util.Iterator r1 = r1.iterator()
        L1b:
            r3 = r1
            ui.h r3 = (p425ui.h) r3
            boolean r3 = r3.f76989c
            if (r3 == 0) goto L3a
            r3 = r1
            bi.E r3 = (p042bi.E) r3
            long r3 = r3.a()
            com.apple.mediaservices.amskit.bindings.ContentRating r3 = r0.get(r3)
            java.lang.String r4 = "get(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            com.apple.mediaservices.amskit.ratings.ContentRating r3 = toPublic(r3)
            r2.add(r3)
            goto L1b
        L3a:
            com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicy r0 = new com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicy
            org.bytedeco.javacpp.BytePointer r1 = r5.identifier()
            java.lang.String r1 = com.apple.mediaservices.amskit.utils.BytePointerUtilsKt.stringOrEmpty(r1)
            java.lang.String r3 = r5.ageGroup()
            boolean r5 = r5.allowPurchases()
            r0.<init>(r1, r3, r5, r2)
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
}
