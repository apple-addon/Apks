package com.apple.mediaservices.amskit.ratings;

import com.google.firebase.messaging.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p118F9.C1363i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0017Jd\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017¨\u0006("}, m26487d2 = {"Lcom/apple/mediaservices/amskit/ratings/ContentRating;", "", "contentRatingID", "", "kind", Constants.ScionAnalytics.PARAM_LABEL, "name", "ratingDescription", "types", "", "value", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Long;)V", "getContentRatingID", "()Ljava/lang/String;", "getKind", "getLabel", "getName", "getRatingDescription", "getTypes", "()Ljava/util/List;", "getValue", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Long;)Lcom/apple/mediaservices/amskit/ratings/ContentRating;", "equals", "", "other", "hashCode", "", "toString", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class ContentRating {
    private final String contentRatingID;
    private final String kind;
    private final String label;
    private final String name;
    private final String ratingDescription;
    private final List<String> types;
    private final Long value;

    public ContentRating(String contentRatingID, String str, String str2, String str3, String str4, List<String> types, Long l) {
        C19981l.m26525g(contentRatingID, "contentRatingID");
        C19981l.m26525g(types, "types");
        this.contentRatingID = contentRatingID;
        this.kind = str;
        this.label = str2;
        this.name = str3;
        this.ratingDescription = str4;
        this.types = types;
        this.value = l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ContentRating copy$default(ContentRating contentRating, String str, String str2, String str3, String str4, String str5, List list, Long l, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = contentRating.contentRatingID;
        }
        if ((i10 & 2) != 0) {
            str2 = contentRating.kind;
        }
        if ((i10 & 4) != 0) {
            str3 = contentRating.label;
        }
        if ((i10 & 8) != 0) {
            str4 = contentRating.name;
        }
        if ((i10 & 16) != 0) {
            str5 = contentRating.ratingDescription;
        }
        if ((i10 & 32) != 0) {
            list = contentRating.types;
        }
        if ((i10 & 64) != 0) {
            l = contentRating.value;
        }
        List list2 = list;
        Long l10 = l;
        String str6 = str5;
        String str7 = str3;
        return contentRating.copy(str, str2, str7, str4, str6, list2, l10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getContentRatingID() {
        return this.contentRatingID;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRatingDescription() {
        return this.ratingDescription;
    }

    public final List<String> component6() {
        return this.types;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Long getValue() {
        return this.value;
    }

    public final ContentRating copy(String contentRatingID, String kind, String label, String name, String ratingDescription, List<String> types, Long value) {
        C19981l.m26525g(contentRatingID, "contentRatingID");
        C19981l.m26525g(types, "types");
        return new ContentRating(contentRatingID, kind, label, name, ratingDescription, types, value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContentRating)) {
            return false;
        }
        ContentRating contentRating = (ContentRating) other;
        return C19981l.m26521c(this.contentRatingID, contentRating.contentRatingID) && C19981l.m26521c(this.kind, contentRating.kind) && C19981l.m26521c(this.label, contentRating.label) && C19981l.m26521c(this.name, contentRating.name) && C19981l.m26521c(this.ratingDescription, contentRating.ratingDescription) && C19981l.m26521c(this.types, contentRating.types) && C19981l.m26521c(this.value, contentRating.value);
    }

    public final String getContentRatingID() {
        return this.contentRatingID;
    }

    public final String getKind() {
        return this.kind;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getName() {
        return this.name;
    }

    public final String getRatingDescription() {
        return this.ratingDescription;
    }

    public final List<String> getTypes() {
        return this.types;
    }

    public final Long getValue() {
        return this.value;
    }

    public int hashCode() {
        int iHashCode = this.contentRatingID.hashCode() * 31;
        String str = this.kind;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.label;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.name;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.ratingDescription;
        int iM2293d = C1363i.m2293d((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.types);
        Long l = this.value;
        return iM2293d + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        return "ContentRating(contentRatingID=" + this.contentRatingID + ", kind=" + this.kind + ", label=" + this.label + ", name=" + this.name + ", ratingDescription=" + this.ratingDescription + ", types=" + this.types + ", value=" + this.value + ')';
    }

    public /* synthetic */ ContentRating(String str, String str2, String str3, String str4, String str5, List list, Long l, int i10, C19976g c19976g) {
        this(str, str2, str3, str4, str5, list, (i10 & 64) != 0 ? null : l);
    }
}
