package com.apple.android.music.data.subscription;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ChildSubscription implements java.io.Serializable {
    private boolean isAutoRenewEnabled;
    private boolean isEligibleForTrialCancellation;
    private boolean isInFreeTrialPeriod;
    private java.lang.String serviceType;
    private int subscriptionId;

    public ChildSubscription() {
            r0 = this;
            r0.<init>()
            return
    }

    public boolean isEligibleForTrialCancellation() {
            r0 = this;
            boolean r0 = r0.isEligibleForTrialCancellation
            return r0
    }

    public boolean isInFreeTrialPeriod() {
            r0 = this;
            boolean r0 = r0.isInFreeTrialPeriod
            return r0
    }
}
