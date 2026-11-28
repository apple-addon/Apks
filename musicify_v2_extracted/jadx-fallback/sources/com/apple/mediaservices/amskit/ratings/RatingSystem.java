package com.apple.mediaservices.amskit.ratings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003JK\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/apple/mediaservices/amskit/ratings/RatingSystem;", "", "ratingSystemID", "", "kind", "label", "contentRatings", "", "Lcom/apple/mediaservices/amskit/ratings/ContentRating;", "types", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getRatingSystemID", "()Ljava/lang/String;", "getKind", "getLabel", "getContentRatings", "()Ljava/util/List;", "getTypes", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RatingSystem {
    private final java.util.List<com.apple.mediaservices.amskit.ratings.ContentRating> contentRatings;
    private final java.lang.String kind;
    private final java.lang.String label;
    private final java.lang.String ratingSystemID;
    private final java.util.List<java.lang.String> types;

    public RatingSystem(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.util.List<com.apple.mediaservices.amskit.ratings.ContentRating> r5, java.util.List<java.lang.String> r6) {
            r1 = this;
            java.lang.String r0 = "ratingSystemID"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "contentRatings"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "types"
            kotlin.jvm.internal.l.g(r6, r0)
            r1.<init>()
            r1.ratingSystemID = r2
            r1.kind = r3
            r1.label = r4
            r1.contentRatings = r5
            r1.types = r6
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.ratings.RatingSystem copy$default(com.apple.mediaservices.amskit.ratings.RatingSystem r0, java.lang.String r1, java.lang.String r2, java.lang.String r3, java.util.List r4, java.util.List r5, int r6, java.lang.Object r7) {
            r7 = r6 & 1
            if (r7 == 0) goto L6
            java.lang.String r1 = r0.ratingSystemID
        L6:
            r7 = r6 & 2
            if (r7 == 0) goto Lc
            java.lang.String r2 = r0.kind
        Lc:
            r7 = r6 & 4
            if (r7 == 0) goto L12
            java.lang.String r3 = r0.label
        L12:
            r7 = r6 & 8
            if (r7 == 0) goto L18
            java.util.List<com.apple.mediaservices.amskit.ratings.ContentRating> r4 = r0.contentRatings
        L18:
            r6 = r6 & 16
            if (r6 == 0) goto L1e
            java.util.List<java.lang.String> r5 = r0.types
        L1e:
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r2 = r0
            r3 = r1
            com.apple.mediaservices.amskit.ratings.RatingSystem r0 = r2.copy(r3, r4, r5, r6, r7)
            return r0
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.ratingSystemID
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.kind
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.label
            return r0
    }

    public final java.util.List<com.apple.mediaservices.amskit.ratings.ContentRating> component4() {
            r0 = this;
            java.util.List<com.apple.mediaservices.amskit.ratings.ContentRating> r0 = r0.contentRatings
            return r0
    }

    public final java.util.List<java.lang.String> component5() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.types
            return r0
    }

    public final com.apple.mediaservices.amskit.ratings.RatingSystem copy(java.lang.String r7, java.lang.String r8, java.lang.String r9, java.util.List<com.apple.mediaservices.amskit.ratings.ContentRating> r10, java.util.List<java.lang.String> r11) {
            r6 = this;
            java.lang.String r6 = "ratingSystemID"
            kotlin.jvm.internal.l.g(r7, r6)
            java.lang.String r6 = "contentRatings"
            kotlin.jvm.internal.l.g(r10, r6)
            java.lang.String r6 = "types"
            kotlin.jvm.internal.l.g(r11, r6)
            com.apple.mediaservices.amskit.ratings.RatingSystem r0 = new com.apple.mediaservices.amskit.ratings.RatingSystem
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.mediaservices.amskit.ratings.RatingSystem
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.mediaservices.amskit.ratings.RatingSystem r5 = (com.apple.mediaservices.amskit.ratings.RatingSystem) r5
            java.lang.String r1 = r4.ratingSystemID
            java.lang.String r3 = r5.ratingSystemID
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.kind
            java.lang.String r3 = r5.kind
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.label
            java.lang.String r3 = r5.label
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.util.List<com.apple.mediaservices.amskit.ratings.ContentRating> r1 = r4.contentRatings
            java.util.List<com.apple.mediaservices.amskit.ratings.ContentRating> r3 = r5.contentRatings
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            java.util.List<java.lang.String> r4 = r4.types
            java.util.List<java.lang.String> r5 = r5.types
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L43
            return r2
        L43:
            return r0
    }

    public final java.util.List<com.apple.mediaservices.amskit.ratings.ContentRating> getContentRatings() {
            r0 = this;
            java.util.List<com.apple.mediaservices.amskit.ratings.ContentRating> r0 = r0.contentRatings
            return r0
    }

    public final java.lang.String getKind() {
            r0 = this;
            java.lang.String r0 = r0.kind
            return r0
    }

    public final java.lang.String getLabel() {
            r0 = this;
            java.lang.String r0 = r0.label
            return r0
    }

    public final java.lang.String getRatingSystemID() {
            r0 = this;
            java.lang.String r0 = r0.ratingSystemID
            return r0
    }

    public final java.util.List<java.lang.String> getTypes() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.types
            return r0
    }

    public int hashCode() {
            r4 = this;
            java.lang.String r0 = r4.ratingSystemID
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r4.kind
            r3 = 0
            if (r2 != 0) goto L10
            r2 = r3
            goto L14
        L10:
            int r2 = r2.hashCode()
        L14:
            int r0 = r0 + r2
            int r0 = r0 * r1
            java.lang.String r2 = r4.label
            if (r2 != 0) goto L1b
            goto L1f
        L1b:
            int r3 = r2.hashCode()
        L1f:
            int r0 = r0 + r3
            int r0 = r0 * r1
            java.util.List<com.apple.mediaservices.amskit.ratings.ContentRating> r2 = r4.contentRatings
            int r0 = F9.i.d(r0, r1, r2)
            java.util.List<java.lang.String> r4 = r4.types
            int r4 = r4.hashCode()
            int r4 = r4 + r0
            return r4
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "RatingSystem(ratingSystemID="
            r0.<init>(r1)
            java.lang.String r1 = r2.ratingSystemID
            r0.append(r1)
            java.lang.String r1 = ", kind="
            r0.append(r1)
            java.lang.String r1 = r2.kind
            r0.append(r1)
            java.lang.String r1 = ", label="
            r0.append(r1)
            java.lang.String r1 = r2.label
            r0.append(r1)
            java.lang.String r1 = ", contentRatings="
            r0.append(r1)
            java.util.List<com.apple.mediaservices.amskit.ratings.ContentRating> r1 = r2.contentRatings
            r0.append(r1)
            java.lang.String r1 = ", types="
            r0.append(r1)
            java.util.List<java.lang.String> r2 = r2.types
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
