package com.apple.android.music.model.subscription;

import com.apple.android.music.storeapi.model.responses.subscription.Plan;
import com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail;
import com.apple.android.music.utils.C15513O0;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SubscriptionsList {
    private SubscriptionDetail bundleSubscription;
    private SubscriptionDetail cipSubscription;
    private List<SubscriptionDetail> fuseSubscriptions;
    private SubscriptionDetail musicSubscription;

    public SubscriptionDetail getActiveBundleSubscription() {
        SubscriptionDetail subscriptionDetail = this.bundleSubscription;
        if (subscriptionDetail == null || !subscriptionDetail.getStatus().equalsIgnoreCase(C15513O0.b.ACTIVE.m19375a())) {
            return null;
        }
        return this.bundleSubscription;
    }

    public SubscriptionDetail getCipSubscription() {
        return this.cipSubscription;
    }

    public SubscriptionDetail getExpiredOrCancelledSubscription() {
        SubscriptionDetail subscriptionDetail = this.musicSubscription;
        if (subscriptionDetail == null) {
            return null;
        }
        Plan latestPlan = subscriptionDetail.getLatestPlan();
        boolean z10 = latestPlan != null && latestPlan.getInGracePeriod();
        if (C15513O0.b.EXPIRED.m19375a().equalsIgnoreCase(this.musicSubscription.getStatus()) && z10) {
            return this.musicSubscription;
        }
        if (!this.musicSubscription.getStatus().equalsIgnoreCase(C15513O0.b.CANCELLED.m19375a()) || this.musicSubscription.isInFreeTrialPeriod()) {
            return null;
        }
        return this.musicSubscription;
    }

    public List<SubscriptionDetail> getFuseSubscriptions() {
        return this.fuseSubscriptions;
    }

    public SubscriptionDetail getactiveAMSubscription() {
        SubscriptionDetail subscriptionDetail = this.musicSubscription;
        if (subscriptionDetail == null || !subscriptionDetail.getStatus().equalsIgnoreCase(C15513O0.b.ACTIVE.m19375a())) {
            return null;
        }
        return this.musicSubscription;
    }

    public void setBundleSubscription(SubscriptionDetail subscriptionDetail) {
        this.bundleSubscription = subscriptionDetail;
    }

    public void setCipSubscription(SubscriptionDetail subscriptionDetail) {
        this.cipSubscription = subscriptionDetail;
    }

    public void setFuseSubscriptions(List<SubscriptionDetail> list) {
        this.fuseSubscriptions = list;
    }

    public void setMusicSubscription(SubscriptionDetail subscriptionDetail) {
        this.musicSubscription = subscriptionDetail;
    }
}
