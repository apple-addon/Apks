package com.apple.android.music.data.subscription;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0006R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\r\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/apple/android/music/data/subscription/ChannelInfo;", "", "<init>", "()V", "isChannelFundedSubscription", "", "()Z", "carrierName", "", "getCarrierName", "()Ljava/lang/String;", "providerName", "getProviderName", "partnerSpecificLink", "getPartnerSpecificLink", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChannelInfo {
    private final java.lang.String carrierName;
    private final boolean isChannelFundedSubscription;
    private final java.lang.String partnerSpecificLink;
    private final java.lang.String providerName;

    public ChannelInfo() {
            r0 = this;
            r0.<init>()
            return
    }

    public final java.lang.String getCarrierName() {
            r0 = this;
            java.lang.String r0 = r0.carrierName
            return r0
    }

    public final java.lang.String getPartnerSpecificLink() {
            r0 = this;
            java.lang.String r0 = r0.partnerSpecificLink
            return r0
    }

    public final java.lang.String getProviderName() {
            r0 = this;
            java.lang.String r0 = r0.providerName
            return r0
    }

    public final boolean isChannelFundedSubscription() {
            r0 = this;
            boolean r0 = r0.isChannelFundedSubscription
            return r0
    }
}
