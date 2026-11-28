package com.apple.android.music.model.subscription;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SubscriptionsList {
    private com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail bundleSubscription;
    private com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail cipSubscription;
    private java.util.List<com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail> fuseSubscriptions;
    private com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail musicSubscription;

    public SubscriptionsList() {
            r0 = this;
            r0.<init>()
            return
    }

    public com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail getActiveBundleSubscription() {
            r2 = this;
            com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail r0 = r2.bundleSubscription
            if (r0 == 0) goto L17
            java.lang.String r0 = r0.getStatus()
            com.apple.android.music.utils.O0$b r1 = com.apple.android.music.utils.O0.b.ACTIVE
            java.lang.String r1 = r1.a()
            boolean r0 = r0.equalsIgnoreCase(r1)
            if (r0 == 0) goto L17
            com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail r2 = r2.bundleSubscription
            return r2
        L17:
            r2 = 0
            return r2
    }

    public com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail getCipSubscription() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail r0 = r0.cipSubscription
            return r0
    }

    public com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail getExpiredOrCancelledSubscription() {
            r3 = this;
            com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail r0 = r3.musicSubscription
            if (r0 == 0) goto L47
            com.apple.android.music.storeapi.model.responses.subscription.Plan r0 = r0.getLatestPlan()
            if (r0 == 0) goto L12
            boolean r0 = r0.getInGracePeriod()
            if (r0 == 0) goto L12
            r0 = 1
            goto L13
        L12:
            r0 = 0
        L13:
            com.apple.android.music.utils.O0$b r1 = com.apple.android.music.utils.O0.b.EXPIRED
            java.lang.String r1 = r1.a()
            com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail r2 = r3.musicSubscription
            java.lang.String r2 = r2.getStatus()
            boolean r1 = r1.equalsIgnoreCase(r2)
            if (r1 == 0) goto L2a
            if (r0 == 0) goto L2a
            com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail r3 = r3.musicSubscription
            return r3
        L2a:
            com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail r0 = r3.musicSubscription
            java.lang.String r0 = r0.getStatus()
            com.apple.android.music.utils.O0$b r1 = com.apple.android.music.utils.O0.b.CANCELLED
            java.lang.String r1 = r1.a()
            boolean r0 = r0.equalsIgnoreCase(r1)
            if (r0 == 0) goto L47
            com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail r0 = r3.musicSubscription
            boolean r0 = r0.isInFreeTrialPeriod()
            if (r0 != 0) goto L47
            com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail r3 = r3.musicSubscription
            return r3
        L47:
            r3 = 0
            return r3
    }

    public java.util.List<com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail> getFuseSubscriptions() {
            r0 = this;
            java.util.List<com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail> r0 = r0.fuseSubscriptions
            return r0
    }

    public com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail getactiveAMSubscription() {
            r2 = this;
            com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail r0 = r2.musicSubscription
            if (r0 == 0) goto L17
            java.lang.String r0 = r0.getStatus()
            com.apple.android.music.utils.O0$b r1 = com.apple.android.music.utils.O0.b.ACTIVE
            java.lang.String r1 = r1.a()
            boolean r0 = r0.equalsIgnoreCase(r1)
            if (r0 == 0) goto L17
            com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail r2 = r2.musicSubscription
            return r2
        L17:
            r2 = 0
            return r2
    }

    public void setBundleSubscription(com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail r1) {
            r0 = this;
            r0.bundleSubscription = r1
            return
    }

    public void setCipSubscription(com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail r1) {
            r0 = this;
            r0.cipSubscription = r1
            return
    }

    public void setFuseSubscriptions(java.util.List<com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail> r1) {
            r0 = this;
            r0.fuseSubscriptions = r1
            return
    }

    public void setMusicSubscription(com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail r1) {
            r0 = this;
            r0.musicSubscription = r1
            return
    }
}
