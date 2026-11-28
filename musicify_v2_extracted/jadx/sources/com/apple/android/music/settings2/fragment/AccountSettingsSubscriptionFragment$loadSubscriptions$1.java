package com.apple.android.music.settings2.fragment;

import androidx.lifecycle.H;
import androidx.lifecycle.K;
import com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment$loadSubscriptions$1", "Landroidx/lifecycle/K;", "", "value", "", "onChanged", "(Z)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AccountSettingsSubscriptionFragment$loadSubscriptions$1 implements K<Boolean> {
    final /* synthetic */ H<Boolean> $isReadyLiveData;
    final /* synthetic */ ManageSubscriptionsBaseVM $manageSubscriptions;

    public AccountSettingsSubscriptionFragment$loadSubscriptions$1(H<Boolean> h3, ManageSubscriptionsBaseVM manageSubscriptionsBaseVM) {
        this.$isReadyLiveData = h3;
        this.$manageSubscriptions = manageSubscriptionsBaseVM;
    }

    @Override // androidx.lifecycle.K
    public /* bridge */ /* synthetic */ void onChanged(Boolean bool) {
        onChanged(bool.booleanValue());
    }

    public void onChanged(boolean value) {
        if (value) {
            this.$isReadyLiveData.removeObserver(this);
            this.$manageSubscriptions.loadSubscriptionData();
        }
    }
}
