package com.apple.android.music.data.subscription;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SubscriptionInfoState implements java.io.Serializable {
    public boolean hasSubscriptionRenewalOptions;
    public boolean isActive;
    public boolean isActiveOrRenewJobStillAround;
    public boolean isAutoRenewEnabled;
    public boolean isDiscontinued;
    public boolean isRenewJobStillAround;
    public boolean isSubscriptionActive;
    public boolean isSubscriptionInFreeTrialPeriod;
    public boolean isSubscriptionInactiveDueToExpiry;
    public boolean isSubscriptionInactiveDueToRefund;
    public boolean isSubscriptionPriceIncreased;
    public boolean shouldHideSubscription;
    public boolean showAutoRenewForInactiveSubscription;
    public boolean subscriptionActiveAndAutorenew;

    public SubscriptionInfoState() {
            r1 = this;
            r1.<init>()
            r0 = 1
            r1.isAutoRenewEnabled = r0
            return
    }

    public boolean isActive() {
            r0 = this;
            boolean r0 = r0.isActive
            return r0
    }

    public boolean isAutoRenewEnabled() {
            r0 = this;
            boolean r0 = r0.isAutoRenewEnabled
            return r0
    }

    public boolean isSubscriptionActive() {
            r0 = this;
            boolean r0 = r0.isSubscriptionActive
            return r0
    }

    public void setActive(boolean r1) {
            r0 = this;
            r0.isActive = r1
            return
    }

    public void setAutoRenewEnabled(boolean r1) {
            r0 = this;
            r0.isAutoRenewEnabled = r1
            return
    }

    public void setSubscriptionActive(boolean r1) {
            r0 = this;
            r0.isSubscriptionActive = r1
            return
    }
}
