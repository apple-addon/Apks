package com.apple.android.music.settings2.fragment;

import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.InterfaceC9141K;
import com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m26487d2 = {"com/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragment$loadSubscriptions$1", "Landroidx/lifecycle/K;", "", "value", "", "onChanged", "(Z)V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AccountSettingsSubscriptionFragment$loadSubscriptions$1 implements InterfaceC9141K<Boolean> {
    final /* synthetic */ AbstractC9138H<Boolean> $isReadyLiveData;
    final /* synthetic */ ManageSubscriptionsBaseVM $manageSubscriptions;

    public AccountSettingsSubscriptionFragment$loadSubscriptions$1(AbstractC9138H<Boolean> abstractC9138H, ManageSubscriptionsBaseVM manageSubscriptionsBaseVM) {
        this.$isReadyLiveData = abstractC9138H;
        this.$manageSubscriptions = manageSubscriptionsBaseVM;
    }

    @Override // androidx.lifecycle.InterfaceC9141K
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
