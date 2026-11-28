package com.apple.android.music.data.subscription;

import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0006R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\r\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u000f"}, m26487d2 = {"Lcom/apple/android/music/data/subscription/ChannelInfo;", "", "<init>", "()V", "isChannelFundedSubscription", "", "()Z", "carrierName", "", "getCarrierName", "()Ljava/lang/String;", "providerName", "getProviderName", "partnerSpecificLink", "getPartnerSpecificLink", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ChannelInfo {
    private final String carrierName;
    private final boolean isChannelFundedSubscription;
    private final String partnerSpecificLink;
    private final String providerName;

    public final String getCarrierName() {
        return this.carrierName;
    }

    public final String getPartnerSpecificLink() {
        return this.partnerSpecificLink;
    }

    public final String getProviderName() {
        return this.providerName;
    }

    /* JADX INFO: renamed from: isChannelFundedSubscription, reason: from getter */
    public final boolean getIsChannelFundedSubscription() {
        return this.isChannelFundedSubscription;
    }
}
