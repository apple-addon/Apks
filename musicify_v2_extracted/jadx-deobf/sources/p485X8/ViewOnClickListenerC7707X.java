package p485X8;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: X8.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC7707X implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f26312a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f26313b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f26314c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f26315d;

    public /* synthetic */ ViewOnClickListenerC7707X(int i10, int i11, Object obj, Object obj2) {
        this.f26312a = i11;
        this.f26314c = obj;
        this.f26315d = obj2;
        this.f26313b = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SingleLiveEventObservable<Pair<Intent, Integer>> startIntentLiveData;
        int i10 = this.f26313b;
        Object obj = this.f26315d;
        Object obj2 = this.f26314c;
        switch (this.f26312a) {
            case 0:
                MediaEntity mediaEntity = (MediaEntity) obj2;
                mediaEntity.getTitle();
                mediaEntity.getId();
                C19981l.m26522d(view);
                ((C11950t0) obj).mo2719j(mediaEntity, view, i10, null);
                break;
            default:
                AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment = (AccountSettingsSubscriptionFragment) obj2;
                String str = accountSettingsSubscriptionFragment.f50493b;
                AccountSettingsSubscriptionFragment.C14775b c14775b = (AccountSettingsSubscriptionFragment.C14775b) obj;
                c14775b.f50502d.get(i10).getSubscriptionId();
                Intent intent = new Intent(accountSettingsSubscriptionFragment.requireContext(), (Class<?>) AccountSettingsSubscriptionFragment.class);
                Bundle bundle = new Bundle();
                bundle.putString("show_subscription_detail", c14775b.f50502d.get(i10).getSubscriptionId());
                intent.putExtras(bundle);
                ManageSubscriptionsBaseVM manageSubscriptionsBaseVM = accountSettingsSubscriptionFragment.f50498g;
                if (manageSubscriptionsBaseVM != null && (startIntentLiveData = manageSubscriptionsBaseVM.getStartIntentLiveData()) != null) {
                    startIntentLiveData.postValue(new Pair<>(intent, 32));
                    break;
                }
                break;
        }
    }
}
