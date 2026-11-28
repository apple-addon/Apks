package com.apple.android.music.storeapi.model.responses.subscription;

import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p006A6.C0087m;
import p118F9.C1364j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\nHÆ\u0003JI\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/subscription/PartnerSubscriptionInfo;", "", "currentSkuId", "", "renewingSkuId", "isAutoRenewing", "", "isActive", "isOnFreeTrial", "expireDateMillis", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZZJ)V", "getCurrentSkuId", "()Ljava/lang/String;", "getRenewingSkuId", "()Z", "getExpireDateMillis", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class PartnerSubscriptionInfo {
    private final String currentSkuId;
    private final long expireDateMillis;
    private final boolean isActive;
    private final boolean isAutoRenewing;
    private final boolean isOnFreeTrial;
    private final String renewingSkuId;

    public PartnerSubscriptionInfo() {
        this(null, null, false, false, false, 0L, 63, null);
    }

    public static /* synthetic */ PartnerSubscriptionInfo copy$default(PartnerSubscriptionInfo partnerSubscriptionInfo, String str, String str2, boolean z10, boolean z11, boolean z12, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = partnerSubscriptionInfo.currentSkuId;
        }
        if ((i10 & 2) != 0) {
            str2 = partnerSubscriptionInfo.renewingSkuId;
        }
        if ((i10 & 4) != 0) {
            z10 = partnerSubscriptionInfo.isAutoRenewing;
        }
        if ((i10 & 8) != 0) {
            z11 = partnerSubscriptionInfo.isActive;
        }
        if ((i10 & 16) != 0) {
            z12 = partnerSubscriptionInfo.isOnFreeTrial;
        }
        if ((i10 & 32) != 0) {
            j10 = partnerSubscriptionInfo.expireDateMillis;
        }
        long j11 = j10;
        boolean z13 = z12;
        boolean z14 = z10;
        return partnerSubscriptionInfo.copy(str, str2, z14, z11, z13, j11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCurrentSkuId() {
        return this.currentSkuId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRenewingSkuId() {
        return this.renewingSkuId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsAutoRenewing() {
        return this.isAutoRenewing;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsActive() {
        return this.isActive;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsOnFreeTrial() {
        return this.isOnFreeTrial;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getExpireDateMillis() {
        return this.expireDateMillis;
    }

    public final PartnerSubscriptionInfo copy(String currentSkuId, String renewingSkuId, boolean isAutoRenewing, boolean isActive, boolean isOnFreeTrial, long expireDateMillis) {
        return new PartnerSubscriptionInfo(currentSkuId, renewingSkuId, isAutoRenewing, isActive, isOnFreeTrial, expireDateMillis);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartnerSubscriptionInfo)) {
            return false;
        }
        PartnerSubscriptionInfo partnerSubscriptionInfo = (PartnerSubscriptionInfo) other;
        return C19981l.m26521c(this.currentSkuId, partnerSubscriptionInfo.currentSkuId) && C19981l.m26521c(this.renewingSkuId, partnerSubscriptionInfo.renewingSkuId) && this.isAutoRenewing == partnerSubscriptionInfo.isAutoRenewing && this.isActive == partnerSubscriptionInfo.isActive && this.isOnFreeTrial == partnerSubscriptionInfo.isOnFreeTrial && this.expireDateMillis == partnerSubscriptionInfo.expireDateMillis;
    }

    public final String getCurrentSkuId() {
        return this.currentSkuId;
    }

    public final long getExpireDateMillis() {
        return this.expireDateMillis;
    }

    public final String getRenewingSkuId() {
        return this.renewingSkuId;
    }

    public int hashCode() {
        String str = this.currentSkuId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.renewingSkuId;
        return Long.hashCode(this.expireDateMillis) + C1364j.m2296b(C1364j.m2296b(C1364j.m2296b((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.isAutoRenewing), 31, this.isActive), 31, this.isOnFreeTrial);
    }

    public final boolean isActive() {
        return this.isActive;
    }

    public final boolean isAutoRenewing() {
        return this.isAutoRenewing;
    }

    public final boolean isOnFreeTrial() {
        return this.isOnFreeTrial;
    }

    public String toString() {
        String str = this.currentSkuId;
        String str2 = this.renewingSkuId;
        boolean z10 = this.isAutoRenewing;
        boolean z11 = this.isActive;
        boolean z12 = this.isOnFreeTrial;
        long j10 = this.expireDateMillis;
        StringBuilder sbM226b = C0087m.m226b("PartnerSubscriptionInfo(currentSkuId=", str, ", renewingSkuId=", str2, ", isAutoRenewing=");
        sbM226b.append(z10);
        sbM226b.append(", isActive=");
        sbM226b.append(z11);
        sbM226b.append(", isOnFreeTrial=");
        sbM226b.append(z12);
        sbM226b.append(", expireDateMillis=");
        sbM226b.append(j10);
        sbM226b.append(")");
        return sbM226b.toString();
    }

    public PartnerSubscriptionInfo(String str, String str2, boolean z10, boolean z11, boolean z12, long j10) {
        this.currentSkuId = str;
        this.renewingSkuId = str2;
        this.isAutoRenewing = z10;
        this.isActive = z11;
        this.isOnFreeTrial = z12;
        this.expireDateMillis = j10;
    }

    public /* synthetic */ PartnerSubscriptionInfo(String str, String str2, boolean z10, boolean z11, boolean z12, long j10, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? false : z11, (i10 & 16) != 0 ? false : z12, (i10 & 32) != 0 ? 0L : j10);
    }
}
