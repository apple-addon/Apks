package com.apple.mediaservices.amskit.ratings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007HÆ\u0003JQ\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013¨\u0006$"}, d2 = {"Lcom/apple/mediaservices/amskit/ratings/RatingsStorefront;", "", "storefrontID", "", "name", "defaultLanguage", "supportedLanguages", "", "mediaType", "Lcom/apple/mediaservices/amskit/ratings/RatingsInfoMediaType;", "ratingSystems", "Lcom/apple/mediaservices/amskit/ratings/RatingSystem;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/apple/mediaservices/amskit/ratings/RatingsInfoMediaType;Ljava/util/List;)V", "getStorefrontID", "()Ljava/lang/String;", "getName", "getDefaultLanguage", "getSupportedLanguages", "()Ljava/util/List;", "getMediaType", "()Lcom/apple/mediaservices/amskit/ratings/RatingsInfoMediaType;", "getRatingSystems", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RatingsStorefront {
    private final java.lang.String defaultLanguage;
    private final com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType mediaType;
    private final java.lang.String name;
    private final java.util.List<com.apple.mediaservices.amskit.ratings.RatingSystem> ratingSystems;
    private final java.lang.String storefrontID;
    private final java.util.List<java.lang.String> supportedLanguages;

    public RatingsStorefront(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.util.List<java.lang.String> r5, com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType r6, java.util.List<com.apple.mediaservices.amskit.ratings.RatingSystem> r7) {
            r1 = this;
            java.lang.String r0 = "storefrontID"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "defaultLanguage"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "supportedLanguages"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "mediaType"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "ratingSystems"
            kotlin.jvm.internal.l.g(r7, r0)
            r1.<init>()
            r1.storefrontID = r2
            r1.name = r3
            r1.defaultLanguage = r4
            r1.supportedLanguages = r5
            r1.mediaType = r6
            r1.ratingSystems = r7
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.ratings.RatingsStorefront copy$default(com.apple.mediaservices.amskit.ratings.RatingsStorefront r0, java.lang.String r1, java.lang.String r2, java.lang.String r3, java.util.List r4, com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType r5, java.util.List r6, int r7, java.lang.Object r8) {
            r8 = r7 & 1
            if (r8 == 0) goto L6
            java.lang.String r1 = r0.storefrontID
        L6:
            r8 = r7 & 2
            if (r8 == 0) goto Lc
            java.lang.String r2 = r0.name
        Lc:
            r8 = r7 & 4
            if (r8 == 0) goto L12
            java.lang.String r3 = r0.defaultLanguage
        L12:
            r8 = r7 & 8
            if (r8 == 0) goto L18
            java.util.List<java.lang.String> r4 = r0.supportedLanguages
        L18:
            r8 = r7 & 16
            if (r8 == 0) goto L1e
            com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType r5 = r0.mediaType
        L1e:
            r7 = r7 & 32
            if (r7 == 0) goto L24
            java.util.List<com.apple.mediaservices.amskit.ratings.RatingSystem> r6 = r0.ratingSystems
        L24:
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
            r2 = r0
            com.apple.mediaservices.amskit.ratings.RatingsStorefront r0 = r2.copy(r3, r4, r5, r6, r7, r8)
            return r0
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.storefrontID
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.name
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.defaultLanguage
            return r0
    }

    public final java.util.List<java.lang.String> component4() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.supportedLanguages
            return r0
    }

    public final com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType component5() {
            r0 = this;
            com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType r0 = r0.mediaType
            return r0
    }

    public final java.util.List<com.apple.mediaservices.amskit.ratings.RatingSystem> component6() {
            r0 = this;
            java.util.List<com.apple.mediaservices.amskit.ratings.RatingSystem> r0 = r0.ratingSystems
            return r0
    }

    public final com.apple.mediaservices.amskit.ratings.RatingsStorefront copy(java.lang.String r8, java.lang.String r9, java.lang.String r10, java.util.List<java.lang.String> r11, com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType r12, java.util.List<com.apple.mediaservices.amskit.ratings.RatingSystem> r13) {
            r7 = this;
            java.lang.String r7 = "storefrontID"
            kotlin.jvm.internal.l.g(r8, r7)
            java.lang.String r7 = "name"
            kotlin.jvm.internal.l.g(r9, r7)
            java.lang.String r7 = "defaultLanguage"
            kotlin.jvm.internal.l.g(r10, r7)
            java.lang.String r7 = "supportedLanguages"
            kotlin.jvm.internal.l.g(r11, r7)
            java.lang.String r7 = "mediaType"
            kotlin.jvm.internal.l.g(r12, r7)
            java.lang.String r7 = "ratingSystems"
            kotlin.jvm.internal.l.g(r13, r7)
            com.apple.mediaservices.amskit.ratings.RatingsStorefront r0 = new com.apple.mediaservices.amskit.ratings.RatingsStorefront
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.mediaservices.amskit.ratings.RatingsStorefront
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.mediaservices.amskit.ratings.RatingsStorefront r5 = (com.apple.mediaservices.amskit.ratings.RatingsStorefront) r5
            java.lang.String r1 = r4.storefrontID
            java.lang.String r3 = r5.storefrontID
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.name
            java.lang.String r3 = r5.name
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.defaultLanguage
            java.lang.String r3 = r5.defaultLanguage
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.util.List<java.lang.String> r1 = r4.supportedLanguages
            java.util.List<java.lang.String> r3 = r5.supportedLanguages
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType r1 = r4.mediaType
            com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType r3 = r5.mediaType
            if (r1 == r3) goto L3f
            return r2
        L3f:
            java.util.List<com.apple.mediaservices.amskit.ratings.RatingSystem> r4 = r4.ratingSystems
            java.util.List<com.apple.mediaservices.amskit.ratings.RatingSystem> r5 = r5.ratingSystems
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L4a
            return r2
        L4a:
            return r0
    }

    public final java.lang.String getDefaultLanguage() {
            r0 = this;
            java.lang.String r0 = r0.defaultLanguage
            return r0
    }

    public final com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType getMediaType() {
            r0 = this;
            com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType r0 = r0.mediaType
            return r0
    }

    public final java.lang.String getName() {
            r0 = this;
            java.lang.String r0 = r0.name
            return r0
    }

    public final java.util.List<com.apple.mediaservices.amskit.ratings.RatingSystem> getRatingSystems() {
            r0 = this;
            java.util.List<com.apple.mediaservices.amskit.ratings.RatingSystem> r0 = r0.ratingSystems
            return r0
    }

    public final java.lang.String getStorefrontID() {
            r0 = this;
            java.lang.String r0 = r0.storefrontID
            return r0
    }

    public final java.util.List<java.lang.String> getSupportedLanguages() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.supportedLanguages
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.storefrontID
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r3.name
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r3.defaultLanguage
            int r0 = J3.C.a(r0, r1, r2)
            java.util.List<java.lang.String> r2 = r3.supportedLanguages
            int r0 = F9.i.d(r0, r1, r2)
            com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType r2 = r3.mediaType
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            java.util.List<com.apple.mediaservices.amskit.ratings.RatingSystem> r3 = r3.ratingSystems
            int r3 = r3.hashCode()
            int r3 = r3 + r2
            return r3
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "RatingsStorefront(storefrontID="
            r0.<init>(r1)
            java.lang.String r1 = r2.storefrontID
            r0.append(r1)
            java.lang.String r1 = ", name="
            r0.append(r1)
            java.lang.String r1 = r2.name
            r0.append(r1)
            java.lang.String r1 = ", defaultLanguage="
            r0.append(r1)
            java.lang.String r1 = r2.defaultLanguage
            r0.append(r1)
            java.lang.String r1 = ", supportedLanguages="
            r0.append(r1)
            java.util.List<java.lang.String> r1 = r2.supportedLanguages
            r0.append(r1)
            java.lang.String r1 = ", mediaType="
            r0.append(r1)
            com.apple.mediaservices.amskit.ratings.RatingsInfoMediaType r1 = r2.mediaType
            r0.append(r1)
            java.lang.String r1 = ", ratingSystems="
            r0.append(r1)
            java.util.List<com.apple.mediaservices.amskit.ratings.RatingSystem> r2 = r2.ratingSystems
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
