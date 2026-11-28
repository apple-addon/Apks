package com.apple.mediaservices.amskit.ratings;

import com.google.firebase.messaging.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p118F9.C1363i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003JK\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u001f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/ratings/RatingSystem;", "", "ratingSystemID", "", "kind", Constants.ScionAnalytics.PARAM_LABEL, "contentRatings", "", "Lcom/apple/mediaservices/amskit/ratings/ContentRating;", "types", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getRatingSystemID", "()Ljava/lang/String;", "getKind", "getLabel", "getContentRatings", "()Ljava/util/List;", "getTypes", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class RatingSystem {
    private final List<ContentRating> contentRatings;
    private final String kind;
    private final String label;
    private final String ratingSystemID;
    private final List<String> types;

    public RatingSystem(String ratingSystemID, String str, String str2, List<ContentRating> contentRatings, List<String> types) {
        C19981l.m26525g(ratingSystemID, "ratingSystemID");
        C19981l.m26525g(contentRatings, "contentRatings");
        C19981l.m26525g(types, "types");
        this.ratingSystemID = ratingSystemID;
        this.kind = str;
        this.label = str2;
        this.contentRatings = contentRatings;
        this.types = types;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RatingSystem copy$default(RatingSystem ratingSystem, String str, String str2, String str3, List list, List list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = ratingSystem.ratingSystemID;
        }
        if ((i10 & 2) != 0) {
            str2 = ratingSystem.kind;
        }
        if ((i10 & 4) != 0) {
            str3 = ratingSystem.label;
        }
        if ((i10 & 8) != 0) {
            list = ratingSystem.contentRatings;
        }
        if ((i10 & 16) != 0) {
            list2 = ratingSystem.types;
        }
        List list3 = list2;
        String str4 = str3;
        return ratingSystem.copy(str, str2, str4, list, list3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRatingSystemID() {
        return this.ratingSystemID;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    public final List<ContentRating> component4() {
        return this.contentRatings;
    }

    public final List<String> component5() {
        return this.types;
    }

    public final RatingSystem copy(String ratingSystemID, String kind, String label, List<ContentRating> contentRatings, List<String> types) {
        C19981l.m26525g(ratingSystemID, "ratingSystemID");
        C19981l.m26525g(contentRatings, "contentRatings");
        C19981l.m26525g(types, "types");
        return new RatingSystem(ratingSystemID, kind, label, contentRatings, types);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RatingSystem)) {
            return false;
        }
        RatingSystem ratingSystem = (RatingSystem) other;
        return C19981l.m26521c(this.ratingSystemID, ratingSystem.ratingSystemID) && C19981l.m26521c(this.kind, ratingSystem.kind) && C19981l.m26521c(this.label, ratingSystem.label) && C19981l.m26521c(this.contentRatings, ratingSystem.contentRatings) && C19981l.m26521c(this.types, ratingSystem.types);
    }

    public final List<ContentRating> getContentRatings() {
        return this.contentRatings;
    }

    public final String getKind() {
        return this.kind;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getRatingSystemID() {
        return this.ratingSystemID;
    }

    public final List<String> getTypes() {
        return this.types;
    }

    public int hashCode() {
        int iHashCode = this.ratingSystemID.hashCode() * 31;
        String str = this.kind;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.label;
        return this.types.hashCode() + C1363i.m2293d((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.contentRatings);
    }

    public String toString() {
        return "RatingSystem(ratingSystemID=" + this.ratingSystemID + ", kind=" + this.kind + ", label=" + this.label + ", contentRatings=" + this.contentRatings + ", types=" + this.types + ')';
    }
}
