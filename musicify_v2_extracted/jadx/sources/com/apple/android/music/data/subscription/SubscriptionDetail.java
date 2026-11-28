package com.apple.android.music.data.subscription;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SubscriptionDetail extends Subscription2 {
    private ChannelInfo channelInfo;
    private Plan nextPlan;
    private List<RenewalOptions> renewalOptions;

    public ChannelInfo getChannelInfo() {
        return this.channelInfo;
    }

    public RenewalOptions getCurrentRenewalOptions() {
        for (RenewalOptions renewalOptions : this.renewalOptions) {
            if (renewalOptions.isSalableSelected()) {
                return renewalOptions;
            }
        }
        return null;
    }

    @Override // com.apple.android.music.data.subscription.Subscription2
    public String getExpirationDate() {
        return super.getExpirationDate() != null ? super.getExpirationDate() : getLatestPlan().getExpirationDateFormattedInShortMonthDayYear();
    }

    public Plan getNextPlan() {
        return this.nextPlan;
    }

    public List<RenewalOptions> getRenewalOptions() {
        if (!isServiceTypeBundle()) {
            return this.renewalOptions;
        }
        List<RenewalOptions> list = this.renewalOptions;
        if (list == null || list.isEmpty()) {
            return null;
        }
        for (RenewalOptions renewalOptions : this.renewalOptions) {
            if (renewalOptions.isSalableSelected()) {
                return Arrays.asList(renewalOptions);
            }
        }
        return null;
    }

    public boolean isServiceTypeBundle() {
        return "bundle".equalsIgnoreCase(getServiceType()) || SubscriptionTypes.APPLEONE.getTypeString().equalsIgnoreCase(getServiceType());
    }

    public boolean isServiceTypeMusic() {
        return "music".equalsIgnoreCase(getServiceType()) || "AppleMusic".equalsIgnoreCase(getServiceType());
    }

    public void setRenewalOptions(List<RenewalOptions> list) {
        this.renewalOptions = list;
    }
}
