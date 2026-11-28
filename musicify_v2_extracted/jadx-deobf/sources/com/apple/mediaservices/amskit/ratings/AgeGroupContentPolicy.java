package com.apple.mediaservices.amskit.ratings;

import com.apple.mediaservices.amskit.device.AMSStableIdentifier;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J9\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicy;", "", AMSStableIdentifier.COLUMN_IDENTIFIER, "", "ageGroup", "allowPurchases", "", "recommendedContentRatings", "", "Lcom/apple/mediaservices/amskit/ratings/ContentRating;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;)V", "getIdentifier", "()Ljava/lang/String;", "getAgeGroup", "getAllowPurchases", "()Z", "getRecommendedContentRatings", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class AgeGroupContentPolicy {
    private final String ageGroup;
    private final boolean allowPurchases;
    private final String identifier;
    private final List<ContentRating> recommendedContentRatings;

    public AgeGroupContentPolicy(String identifier, String str, boolean z10, List<ContentRating> recommendedContentRatings) {
        C19981l.m26525g(identifier, "identifier");
        C19981l.m26525g(recommendedContentRatings, "recommendedContentRatings");
        this.identifier = identifier;
        this.ageGroup = str;
        this.allowPurchases = z10;
        this.recommendedContentRatings = recommendedContentRatings;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AgeGroupContentPolicy copy$default(AgeGroupContentPolicy ageGroupContentPolicy, String str, String str2, boolean z10, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = ageGroupContentPolicy.identifier;
        }
        if ((i10 & 2) != 0) {
            str2 = ageGroupContentPolicy.ageGroup;
        }
        if ((i10 & 4) != 0) {
            z10 = ageGroupContentPolicy.allowPurchases;
        }
        if ((i10 & 8) != 0) {
            list = ageGroupContentPolicy.recommendedContentRatings;
        }
        return ageGroupContentPolicy.copy(str, str2, z10, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIdentifier() {
        return this.identifier;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAgeGroup() {
        return this.ageGroup;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getAllowPurchases() {
        return this.allowPurchases;
    }

    public final List<ContentRating> component4() {
        return this.recommendedContentRatings;
    }

    public final AgeGroupContentPolicy copy(String identifier, String ageGroup, boolean allowPurchases, List<ContentRating> recommendedContentRatings) {
        C19981l.m26525g(identifier, "identifier");
        C19981l.m26525g(recommendedContentRatings, "recommendedContentRatings");
        return new AgeGroupContentPolicy(identifier, ageGroup, allowPurchases, recommendedContentRatings);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AgeGroupContentPolicy)) {
            return false;
        }
        AgeGroupContentPolicy ageGroupContentPolicy = (AgeGroupContentPolicy) other;
        return C19981l.m26521c(this.identifier, ageGroupContentPolicy.identifier) && C19981l.m26521c(this.ageGroup, ageGroupContentPolicy.ageGroup) && this.allowPurchases == ageGroupContentPolicy.allowPurchases && C19981l.m26521c(this.recommendedContentRatings, ageGroupContentPolicy.recommendedContentRatings);
    }

    public final String getAgeGroup() {
        return this.ageGroup;
    }

    public final boolean getAllowPurchases() {
        return this.allowPurchases;
    }

    public final String getIdentifier() {
        return this.identifier;
    }

    public final List<ContentRating> getRecommendedContentRatings() {
        return this.recommendedContentRatings;
    }

    public int hashCode() {
        int iHashCode = this.identifier.hashCode() * 31;
        String str = this.ageGroup;
        return this.recommendedContentRatings.hashCode() + C1364j.m2296b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.allowPurchases);
    }

    public String toString() {
        return "AgeGroupContentPolicy(identifier=" + this.identifier + ", ageGroup=" + this.ageGroup + ", allowPurchases=" + this.allowPurchases + ", recommendedContentRatings=" + this.recommendedContentRatings + ')';
    }
}
