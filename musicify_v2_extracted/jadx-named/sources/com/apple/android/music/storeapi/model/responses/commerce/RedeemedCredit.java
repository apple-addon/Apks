package com.apple.android.music.storeapi.model.responses.commerce;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\nJ&\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u0004\u0010\n¨\u0006\u0015"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemedCredit;", "", "totalCredit", "", "isAMCCard", "", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "getTotalCredit", "()Ljava/lang/String;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;)Lcom/apple/android/music/storeapi/model/responses/commerce/RedeemedCredit;", "equals", "other", "hashCode", "", "toString", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class RedeemedCredit {

    @SerializedName("isAMCCard")
    private final Boolean isAMCCard;

    @SerializedName("totalCredit")
    private final String totalCredit;

    /* JADX WARN: Multi-variable type inference failed */
    public RedeemedCredit() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ RedeemedCredit copy$default(RedeemedCredit redeemedCredit, String str, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = redeemedCredit.totalCredit;
        }
        if ((i10 & 2) != 0) {
            bool = redeemedCredit.isAMCCard;
        }
        return redeemedCredit.copy(str, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTotalCredit() {
        return this.totalCredit;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getIsAMCCard() {
        return this.isAMCCard;
    }

    public final RedeemedCredit copy(String totalCredit, Boolean isAMCCard) {
        return new RedeemedCredit(totalCredit, isAMCCard);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RedeemedCredit)) {
            return false;
        }
        RedeemedCredit redeemedCredit = (RedeemedCredit) other;
        return C19981l.m26521c(this.totalCredit, redeemedCredit.totalCredit) && C19981l.m26521c(this.isAMCCard, redeemedCredit.isAMCCard);
    }

    public final String getTotalCredit() {
        return this.totalCredit;
    }

    public int hashCode() {
        String str = this.totalCredit;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.isAMCCard;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final Boolean isAMCCard() {
        return this.isAMCCard;
    }

    public String toString() {
        return "RedeemedCredit(totalCredit=" + this.totalCredit + ", isAMCCard=" + this.isAMCCard + ")";
    }

    public RedeemedCredit(String str, Boolean bool) {
        this.totalCredit = str;
        this.isAMCCard = bool;
    }

    public /* synthetic */ RedeemedCredit(String str, Boolean bool, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : bool);
    }
}
