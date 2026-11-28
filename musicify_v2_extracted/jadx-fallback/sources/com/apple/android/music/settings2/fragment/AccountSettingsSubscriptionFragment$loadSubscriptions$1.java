package com.apple.android.music.settings2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment$loadSubscriptions$1", "Landroidx/lifecycle/K;", "", "value", "", "onChanged", "(Z)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AccountSettingsSubscriptionFragment$loadSubscriptions$1 implements androidx.lifecycle.K<java.lang.Boolean> {
    final /* synthetic */ androidx.lifecycle.H<java.lang.Boolean> $isReadyLiveData;
    final /* synthetic */ com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM $manageSubscriptions;

    public AccountSettingsSubscriptionFragment$loadSubscriptions$1(androidx.lifecycle.H<java.lang.Boolean> r1, com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r2) {
            r0 = this;
            r0.$isReadyLiveData = r1
            r0.$manageSubscriptions = r2
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.K
    public /* bridge */ /* synthetic */ void onChanged(java.lang.Boolean r1) {
            r0 = this;
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            r0.onChanged(r1)
            return
    }

    public void onChanged(boolean r1) {
            r0 = this;
            if (r1 != 0) goto L3
            return
        L3:
            androidx.lifecycle.H<java.lang.Boolean> r1 = r0.$isReadyLiveData
            r1.removeObserver(r0)
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r0 = r0.$manageSubscriptions
            r0.loadSubscriptionData()
            return
    }
}
