package com.apple.android.music.storeapi.model.responses.commerce;

import com.apple.android.music.mediaapi.models.Recommendation;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p006A6.C0087m;
import p195J3.C2446B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/commerce/PlacardData;", "", "tyPlacard", "", "title", Recommendation.DisplayDecoration.EXPLANATION, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTyPlacard", "()Ljava/lang/String;", "getTitle", "getExplanation", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class PlacardData {

    @SerializedName(Recommendation.DisplayDecoration.EXPLANATION)
    private final String explanation;

    @SerializedName("title")
    private final String title;

    @SerializedName("tyPlacard")
    private final String tyPlacard;

    public PlacardData() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ PlacardData copy$default(PlacardData placardData, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = placardData.tyPlacard;
        }
        if ((i10 & 2) != 0) {
            str2 = placardData.title;
        }
        if ((i10 & 4) != 0) {
            str3 = placardData.explanation;
        }
        return placardData.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTyPlacard() {
        return this.tyPlacard;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getExplanation() {
        return this.explanation;
    }

    public final PlacardData copy(String tyPlacard, String title, String explanation) {
        return new PlacardData(tyPlacard, title, explanation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlacardData)) {
            return false;
        }
        PlacardData placardData = (PlacardData) other;
        return C19981l.m26521c(this.tyPlacard, placardData.tyPlacard) && C19981l.m26521c(this.title, placardData.title) && C19981l.m26521c(this.explanation, placardData.explanation);
    }

    public final String getExplanation() {
        return this.explanation;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTyPlacard() {
        return this.tyPlacard;
    }

    public int hashCode() {
        String str = this.tyPlacard;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.explanation;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        String str = this.tyPlacard;
        String str2 = this.title;
        return C2446B.m3847a(C0087m.m226b("PlacardData(tyPlacard=", str, ", title=", str2, ", explanation="), this.explanation, ")");
    }

    public PlacardData(String str, String str2, String str3) {
        this.tyPlacard = str;
        this.title = str2;
        this.explanation = str3;
    }

    public /* synthetic */ PlacardData(String str, String str2, String str3, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
    }
}
