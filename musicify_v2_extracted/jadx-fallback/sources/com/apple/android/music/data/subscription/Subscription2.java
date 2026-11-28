package com.apple.android.music.data.subscription;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class Subscription2 implements java.io.Serializable {
    public static final java.lang.String SERVICETYPE_BUNDLE = "bundle";
    public static final java.lang.String SERVICETYPE_MUSIC = "music";
    public static final java.lang.String SERVICETYPE_MUSIC_V3 = "AppleMusic";
    private java.util.List<com.apple.android.music.data.subscription.SubscriptionDetail> childSubscriptions;
    private java.lang.String dayBefore;
    private java.lang.String expirationDate;
    private long expirationTimestamp;
    private java.lang.String familyName;
    private boolean isAutoRenewEnabled;
    private boolean isEligibleForTrialCancellation;
    private boolean isInFreeTrialPeriod;
    private com.apple.android.music.data.subscription.Plan latestPlan;
    private java.lang.String publicationName;
    private java.lang.String serviceType;
    private boolean showFamilyName;
    private java.lang.String status;
    private java.lang.String subscriptionId;

    public Subscription2() {
            r0 = this;
            r0.<init>()
            return
    }

    public java.util.List<com.apple.android.music.data.subscription.SubscriptionDetail> getChildSubscriptions() {
            r0 = this;
            java.util.List<com.apple.android.music.data.subscription.SubscriptionDetail> r0 = r0.childSubscriptions
            return r0
    }

    public java.lang.String getDayBefore() {
            r0 = this;
            java.lang.String r0 = r0.dayBefore
            return r0
    }

    public java.lang.String getExpirationDate() {
            r0 = this;
            java.lang.String r0 = r0.expirationDate
            return r0
    }

    public long getExpirationTimestamp() {
            r2 = this;
            long r0 = r2.expirationTimestamp
            return r0
    }

    public java.lang.String getFamilyName() {
            r0 = this;
            java.lang.String r0 = r0.familyName
            return r0
    }

    public com.apple.android.music.data.subscription.Plan getLatestPlan() {
            r0 = this;
            com.apple.android.music.data.subscription.Plan r0 = r0.latestPlan
            return r0
    }

    public java.lang.String getPublicationName() {
            r0 = this;
            java.lang.String r0 = r0.publicationName
            return r0
    }

    public java.lang.String getServiceType() {
            r0 = this;
            java.lang.String r0 = r0.serviceType
            return r0
    }

    public java.lang.String getStatus() {
            r0 = this;
            java.lang.String r0 = r0.status
            return r0
    }

    public java.lang.String getSubscriptionId() {
            r0 = this;
            java.lang.String r0 = r0.subscriptionId
            return r0
    }

    public boolean isAutoRenewEnabled() {
            r0 = this;
            boolean r0 = r0.isAutoRenewEnabled
            return r0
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

    public boolean isShowFamilyName() {
            r0 = this;
            boolean r0 = r0.showFamilyName
            return r0
    }

    public void setAutoRenewEnabled(boolean r1) {
            r0 = this;
            r0.isAutoRenewEnabled = r1
            return
    }

    public void setChildSubscriptions(java.util.List<com.apple.android.music.data.subscription.SubscriptionDetail> r1) {
            r0 = this;
            r0.childSubscriptions = r1
            return
    }

    public void setEligibleForTrialCancellation(boolean r1) {
            r0 = this;
            r0.isEligibleForTrialCancellation = r1
            return
    }

    public void setInFreeTrialPeriod(boolean r1) {
            r0 = this;
            r0.isInFreeTrialPeriod = r1
            return
    }

    public void setServiceType(java.lang.String r1) {
            r0 = this;
            r0.serviceType = r1
            return
    }

    public void setSubscriptionId(java.lang.String r1) {
            r0 = this;
            r0.subscriptionId = r1
            return
    }
}
