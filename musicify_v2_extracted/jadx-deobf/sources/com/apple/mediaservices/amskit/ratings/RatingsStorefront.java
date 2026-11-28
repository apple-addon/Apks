package com.apple.mediaservices.amskit.ratings;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p118F9.C1363i;
import p195J3.C2448C;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007HÆ\u0003JQ\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013¨\u0006$"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/ratings/RatingsStorefront;", "", "storefrontID", "", "name", "defaultLanguage", "supportedLanguages", "", "mediaType", "Lcom/apple/mediaservices/amskit/ratings/RatingsInfoMediaType;", "ratingSystems", "Lcom/apple/mediaservices/amskit/ratings/RatingSystem;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/apple/mediaservices/amskit/ratings/RatingsInfoMediaType;Ljava/util/List;)V", "getStorefrontID", "()Ljava/lang/String;", "getName", "getDefaultLanguage", "getSupportedLanguages", "()Ljava/util/List;", "getMediaType", "()Lcom/apple/mediaservices/amskit/ratings/RatingsInfoMediaType;", "getRatingSystems", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class RatingsStorefront {
    private final String defaultLanguage;
    private final RatingsInfoMediaType mediaType;
    private final String name;
    private final List<RatingSystem> ratingSystems;
    private final String storefrontID;
    private final List<String> supportedLanguages;

    public RatingsStorefront(String storefrontID, String name, String defaultLanguage, List<String> supportedLanguages, RatingsInfoMediaType mediaType, List<RatingSystem> ratingSystems) {
        C19981l.m26525g(storefrontID, "storefrontID");
        C19981l.m26525g(name, "name");
        C19981l.m26525g(defaultLanguage, "defaultLanguage");
        C19981l.m26525g(supportedLanguages, "supportedLanguages");
        C19981l.m26525g(mediaType, "mediaType");
        C19981l.m26525g(ratingSystems, "ratingSystems");
        this.storefrontID = storefrontID;
        this.name = name;
        this.defaultLanguage = defaultLanguage;
        this.supportedLanguages = supportedLanguages;
        this.mediaType = mediaType;
        this.ratingSystems = ratingSystems;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RatingsStorefront copy$default(RatingsStorefront ratingsStorefront, String str, String str2, String str3, List list, RatingsInfoMediaType ratingsInfoMediaType, List list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = ratingsStorefront.storefrontID;
        }
        if ((i10 & 2) != 0) {
            str2 = ratingsStorefront.name;
        }
        if ((i10 & 4) != 0) {
            str3 = ratingsStorefront.defaultLanguage;
        }
        if ((i10 & 8) != 0) {
            list = ratingsStorefront.supportedLanguages;
        }
        if ((i10 & 16) != 0) {
            ratingsInfoMediaType = ratingsStorefront.mediaType;
        }
        if ((i10 & 32) != 0) {
            list2 = ratingsStorefront.ratingSystems;
        }
        RatingsInfoMediaType ratingsInfoMediaType2 = ratingsInfoMediaType;
        List list3 = list2;
        return ratingsStorefront.copy(str, str2, str3, list, ratingsInfoMediaType2, list3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStorefrontID() {
        return this.storefrontID;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDefaultLanguage() {
        return this.defaultLanguage;
    }

    public final List<String> component4() {
        return this.supportedLanguages;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final RatingsInfoMediaType getMediaType() {
        return this.mediaType;
    }

    public final List<RatingSystem> component6() {
        return this.ratingSystems;
    }

    public final RatingsStorefront copy(String storefrontID, String name, String defaultLanguage, List<String> supportedLanguages, RatingsInfoMediaType mediaType, List<RatingSystem> ratingSystems) {
        C19981l.m26525g(storefrontID, "storefrontID");
        C19981l.m26525g(name, "name");
        C19981l.m26525g(defaultLanguage, "defaultLanguage");
        C19981l.m26525g(supportedLanguages, "supportedLanguages");
        C19981l.m26525g(mediaType, "mediaType");
        C19981l.m26525g(ratingSystems, "ratingSystems");
        return new RatingsStorefront(storefrontID, name, defaultLanguage, supportedLanguages, mediaType, ratingSystems);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RatingsStorefront)) {
            return false;
        }
        RatingsStorefront ratingsStorefront = (RatingsStorefront) other;
        return C19981l.m26521c(this.storefrontID, ratingsStorefront.storefrontID) && C19981l.m26521c(this.name, ratingsStorefront.name) && C19981l.m26521c(this.defaultLanguage, ratingsStorefront.defaultLanguage) && C19981l.m26521c(this.supportedLanguages, ratingsStorefront.supportedLanguages) && this.mediaType == ratingsStorefront.mediaType && C19981l.m26521c(this.ratingSystems, ratingsStorefront.ratingSystems);
    }

    public final String getDefaultLanguage() {
        return this.defaultLanguage;
    }

    public final RatingsInfoMediaType getMediaType() {
        return this.mediaType;
    }

    public final String getName() {
        return this.name;
    }

    public final List<RatingSystem> getRatingSystems() {
        return this.ratingSystems;
    }

    public final String getStorefrontID() {
        return this.storefrontID;
    }

    public final List<String> getSupportedLanguages() {
        return this.supportedLanguages;
    }

    public int hashCode() {
        return this.ratingSystems.hashCode() + ((this.mediaType.hashCode() + C1363i.m2293d(C2448C.m3853a(C2448C.m3853a(this.storefrontID.hashCode() * 31, 31, this.name), 31, this.defaultLanguage), 31, this.supportedLanguages)) * 31);
    }

    public String toString() {
        return "RatingsStorefront(storefrontID=" + this.storefrontID + ", name=" + this.name + ", defaultLanguage=" + this.defaultLanguage + ", supportedLanguages=" + this.supportedLanguages + ", mediaType=" + this.mediaType + ", ratingSystems=" + this.ratingSystems + ')';
    }
}
