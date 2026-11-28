package com.apple.mediaservices.amskit.ratings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J9\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicy;", "", "identifier", "", "ageGroup", "allowPurchases", "", "recommendedContentRatings", "", "Lcom/apple/mediaservices/amskit/ratings/ContentRating;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;)V", "getIdentifier", "()Ljava/lang/String;", "getAgeGroup", "getAllowPurchases", "()Z", "getRecommendedContentRatings", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AgeGroupContentPolicy {
    private final java.lang.String ageGroup;
    private final boolean allowPurchases;
    private final java.lang.String identifier;
    private final java.util.List<com.apple.mediaservices.amskit.ratings.ContentRating> recommendedContentRatings;

    public AgeGroupContentPolicy(java.lang.String r2, java.lang.String r3, boolean r4, java.util.List<com.apple.mediaservices.amskit.ratings.ContentRating> r5) {
            r1 = this;
            java.lang.String r0 = "identifier"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "recommendedContentRatings"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>()
            r1.identifier = r2
            r1.ageGroup = r3
            r1.allowPurchases = r4
            r1.recommendedContentRatings = r5
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicy copy$default(com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicy r0, java.lang.String r1, java.lang.String r2, boolean r3, java.util.List r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L6
            java.lang.String r1 = r0.identifier
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lc
            java.lang.String r2 = r0.ageGroup
        Lc:
            r6 = r5 & 4
            if (r6 == 0) goto L12
            boolean r3 = r0.allowPurchases
        L12:
            r5 = r5 & 8
            if (r5 == 0) goto L18
            java.util.List<com.apple.mediaservices.amskit.ratings.ContentRating> r4 = r0.recommendedContentRatings
        L18:
            com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicy r0 = r0.copy(r1, r2, r3, r4)
            return r0
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.identifier
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.ageGroup
            return r0
    }

    public final boolean component3() {
            r0 = this;
            boolean r0 = r0.allowPurchases
            return r0
    }

    public final java.util.List<com.apple.mediaservices.amskit.ratings.ContentRating> component4() {
            r0 = this;
            java.util.List<com.apple.mediaservices.amskit.ratings.ContentRating> r0 = r0.recommendedContentRatings
            return r0
    }

    public final com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicy copy(java.lang.String r1, java.lang.String r2, boolean r3, java.util.List<com.apple.mediaservices.amskit.ratings.ContentRating> r4) {
            r0 = this;
            java.lang.String r0 = "identifier"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "recommendedContentRatings"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicy r0 = new com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicy
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicy
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicy r5 = (com.apple.mediaservices.amskit.ratings.AgeGroupContentPolicy) r5
            java.lang.String r1 = r4.identifier
            java.lang.String r3 = r5.identifier
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.ageGroup
            java.lang.String r3 = r5.ageGroup
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            boolean r1 = r4.allowPurchases
            boolean r3 = r5.allowPurchases
            if (r1 == r3) goto L29
            return r2
        L29:
            java.util.List<com.apple.mediaservices.amskit.ratings.ContentRating> r4 = r4.recommendedContentRatings
            java.util.List<com.apple.mediaservices.amskit.ratings.ContentRating> r5 = r5.recommendedContentRatings
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L34
            return r2
        L34:
            return r0
    }

    public final java.lang.String getAgeGroup() {
            r0 = this;
            java.lang.String r0 = r0.ageGroup
            return r0
    }

    public final boolean getAllowPurchases() {
            r0 = this;
            boolean r0 = r0.allowPurchases
            return r0
    }

    public final java.lang.String getIdentifier() {
            r0 = this;
            java.lang.String r0 = r0.identifier
            return r0
    }

    public final java.util.List<com.apple.mediaservices.amskit.ratings.ContentRating> getRecommendedContentRatings() {
            r0 = this;
            java.util.List<com.apple.mediaservices.amskit.ratings.ContentRating> r0 = r0.recommendedContentRatings
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.identifier
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r3.ageGroup
            if (r2 != 0) goto Lf
            r2 = 0
            goto L13
        Lf:
            int r2 = r2.hashCode()
        L13:
            int r0 = r0 + r2
            int r0 = r0 * r1
            boolean r2 = r3.allowPurchases
            int r0 = F9.j.b(r0, r1, r2)
            java.util.List<com.apple.mediaservices.amskit.ratings.ContentRating> r3 = r3.recommendedContentRatings
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            return r3
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AgeGroupContentPolicy(identifier="
            r0.<init>(r1)
            java.lang.String r1 = r2.identifier
            r0.append(r1)
            java.lang.String r1 = ", ageGroup="
            r0.append(r1)
            java.lang.String r1 = r2.ageGroup
            r0.append(r1)
            java.lang.String r1 = ", allowPurchases="
            r0.append(r1)
            boolean r1 = r2.allowPurchases
            r0.append(r1)
            java.lang.String r1 = ", recommendedContentRatings="
            r0.append(r1)
            java.util.List<com.apple.mediaservices.amskit.ratings.ContentRating> r2 = r2.recommendedContentRatings
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
