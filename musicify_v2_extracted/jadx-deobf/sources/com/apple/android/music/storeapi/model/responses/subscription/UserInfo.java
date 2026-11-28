package com.apple.android.music.storeapi.model.responses.subscription;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0003J3\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\nR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/subscription/UserInfo;", "", "isEligibleForFreeTrial", "", "isStudent", "isValidStudent", "partnerSubscriptionInfo", "Lcom/apple/android/music/storeapi/model/responses/subscription/PartnerSubscriptionInfo;", "<init>", "(ZZZLcom/apple/android/music/storeapi/model/responses/subscription/PartnerSubscriptionInfo;)V", "()Z", "getPartnerSubscriptionInfo", "()Lcom/apple/android/music/storeapi/model/responses/subscription/PartnerSubscriptionInfo;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class UserInfo {
    private final boolean isEligibleForFreeTrial;
    private final boolean isStudent;
    private final boolean isValidStudent;

    @SerializedName("subscriptionInfo")
    private final PartnerSubscriptionInfo partnerSubscriptionInfo;

    public UserInfo() {
        this(false, false, false, null, 15, null);
    }

    public static /* synthetic */ UserInfo copy$default(UserInfo userInfo, boolean z10, boolean z11, boolean z12, PartnerSubscriptionInfo partnerSubscriptionInfo, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = userInfo.isEligibleForFreeTrial;
        }
        if ((i10 & 2) != 0) {
            z11 = userInfo.isStudent;
        }
        if ((i10 & 4) != 0) {
            z12 = userInfo.isValidStudent;
        }
        if ((i10 & 8) != 0) {
            partnerSubscriptionInfo = userInfo.partnerSubscriptionInfo;
        }
        return userInfo.copy(z10, z11, z12, partnerSubscriptionInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsEligibleForFreeTrial() {
        return this.isEligibleForFreeTrial;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsStudent() {
        return this.isStudent;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsValidStudent() {
        return this.isValidStudent;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PartnerSubscriptionInfo getPartnerSubscriptionInfo() {
        return this.partnerSubscriptionInfo;
    }

    public final UserInfo copy(boolean isEligibleForFreeTrial, boolean isStudent, boolean isValidStudent, PartnerSubscriptionInfo partnerSubscriptionInfo) {
        return new UserInfo(isEligibleForFreeTrial, isStudent, isValidStudent, partnerSubscriptionInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserInfo)) {
            return false;
        }
        UserInfo userInfo = (UserInfo) other;
        return this.isEligibleForFreeTrial == userInfo.isEligibleForFreeTrial && this.isStudent == userInfo.isStudent && this.isValidStudent == userInfo.isValidStudent && C19981l.m26521c(this.partnerSubscriptionInfo, userInfo.partnerSubscriptionInfo);
    }

    public final PartnerSubscriptionInfo getPartnerSubscriptionInfo() {
        return this.partnerSubscriptionInfo;
    }

    public int hashCode() {
        int iM2296b = C1364j.m2296b(C1364j.m2296b(Boolean.hashCode(this.isEligibleForFreeTrial) * 31, 31, this.isStudent), 31, this.isValidStudent);
        PartnerSubscriptionInfo partnerSubscriptionInfo = this.partnerSubscriptionInfo;
        return iM2296b + (partnerSubscriptionInfo == null ? 0 : partnerSubscriptionInfo.hashCode());
    }

    public final boolean isEligibleForFreeTrial() {
        return this.isEligibleForFreeTrial;
    }

    public final boolean isStudent() {
        return this.isStudent;
    }

    public final boolean isValidStudent() {
        return this.isValidStudent;
    }

    public String toString() {
        return "UserInfo(isEligibleForFreeTrial=" + this.isEligibleForFreeTrial + ", isStudent=" + this.isStudent + ", isValidStudent=" + this.isValidStudent + ", partnerSubscriptionInfo=" + this.partnerSubscriptionInfo + ")";
    }

    public UserInfo(boolean z10, boolean z11, boolean z12, PartnerSubscriptionInfo partnerSubscriptionInfo) {
        this.isEligibleForFreeTrial = z10;
        this.isStudent = z11;
        this.isValidStudent = z12;
        this.partnerSubscriptionInfo = partnerSubscriptionInfo;
    }

    public /* synthetic */ UserInfo(boolean z10, boolean z11, boolean z12, PartnerSubscriptionInfo partnerSubscriptionInfo, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? false : z12, (i10 & 8) != 0 ? null : partnerSubscriptionInfo);
    }
}
