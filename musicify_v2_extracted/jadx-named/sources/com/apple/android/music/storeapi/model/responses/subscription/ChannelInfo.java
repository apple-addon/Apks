package com.apple.android.music.storeapi.model.responses.subscription;

import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p174I3.C2212d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J7\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u0019"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/subscription/ChannelInfo;", "", "isChannelFundedSubscription", "", "carrierName", "", "providerName", "partnerSpecificLink", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "()Z", "getCarrierName", "()Ljava/lang/String;", "getProviderName", "getPartnerSpecificLink", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class ChannelInfo {
    private final String carrierName;
    private final boolean isChannelFundedSubscription;
    private final String partnerSpecificLink;
    private final String providerName;

    public ChannelInfo() {
        this(false, null, null, null, 15, null);
    }

    public static /* synthetic */ ChannelInfo copy$default(ChannelInfo channelInfo, boolean z10, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = channelInfo.isChannelFundedSubscription;
        }
        if ((i10 & 2) != 0) {
            str = channelInfo.carrierName;
        }
        if ((i10 & 4) != 0) {
            str2 = channelInfo.providerName;
        }
        if ((i10 & 8) != 0) {
            str3 = channelInfo.partnerSpecificLink;
        }
        return channelInfo.copy(z10, str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsChannelFundedSubscription() {
        return this.isChannelFundedSubscription;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCarrierName() {
        return this.carrierName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProviderName() {
        return this.providerName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPartnerSpecificLink() {
        return this.partnerSpecificLink;
    }

    public final ChannelInfo copy(boolean isChannelFundedSubscription, String carrierName, String providerName, String partnerSpecificLink) {
        return new ChannelInfo(isChannelFundedSubscription, carrierName, providerName, partnerSpecificLink);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChannelInfo)) {
            return false;
        }
        ChannelInfo channelInfo = (ChannelInfo) other;
        return this.isChannelFundedSubscription == channelInfo.isChannelFundedSubscription && C19981l.m26521c(this.carrierName, channelInfo.carrierName) && C19981l.m26521c(this.providerName, channelInfo.providerName) && C19981l.m26521c(this.partnerSpecificLink, channelInfo.partnerSpecificLink);
    }

    public final String getCarrierName() {
        return this.carrierName;
    }

    public final String getPartnerSpecificLink() {
        return this.partnerSpecificLink;
    }

    public final String getProviderName() {
        return this.providerName;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isChannelFundedSubscription) * 31;
        String str = this.carrierName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.providerName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.partnerSpecificLink;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final boolean isChannelFundedSubscription() {
        return this.isChannelFundedSubscription;
    }

    public String toString() {
        boolean z10 = this.isChannelFundedSubscription;
        String str = this.carrierName;
        String str2 = this.providerName;
        String str3 = this.partnerSpecificLink;
        StringBuilder sb2 = new StringBuilder("ChannelInfo(isChannelFundedSubscription=");
        sb2.append(z10);
        sb2.append(", carrierName=");
        sb2.append(str);
        sb2.append(", providerName=");
        return C2212d.m3578e(sb2, str2, ", partnerSpecificLink=", str3, ")");
    }

    public ChannelInfo(boolean z10, String str, String str2, String str3) {
        this.isChannelFundedSubscription = z10;
        this.carrierName = str;
        this.providerName = str2;
        this.partnerSpecificLink = str3;
    }

    public /* synthetic */ ChannelInfo(boolean z10, String str, String str2, String str3, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3);
    }
}
