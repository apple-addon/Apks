package X8;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import kotlin.Pair;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class X implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f25964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f25965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f25966d;

    public /* synthetic */ X(int i10, int i11, Object obj, Object obj2) {
        this.f25963a = i11;
        this.f25965c = obj;
        this.f25966d = obj2;
        this.f25964b = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SingleLiveEventObservable<Pair<Intent, Integer>> startIntentLiveData;
        int i10 = this.f25964b;
        Object obj = this.f25966d;
        Object obj2 = this.f25965c;
        switch (this.f25963a) {
            case 0:
                MediaEntity mediaEntity = (MediaEntity) obj2;
                mediaEntity.getTitle();
                mediaEntity.getId();
                kotlin.jvm.internal.l.d(view);
                ((C3492t0) obj).j(mediaEntity, view, i10, null);
                break;
            default:
                AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment = (AccountSettingsSubscriptionFragment) obj2;
                String str = accountSettingsSubscriptionFragment.f49126b;
                AccountSettingsSubscriptionFragment.b bVar = (AccountSettingsSubscriptionFragment.b) obj;
                bVar.f49135d.get(i10).getSubscriptionId();
                Intent intent = new Intent(accountSettingsSubscriptionFragment.requireContext(), (Class<?>) AccountSettingsSubscriptionFragment.class);
                Bundle bundle = new Bundle();
                bundle.putString("show_subscription_detail", bVar.f49135d.get(i10).getSubscriptionId());
                intent.putExtras(bundle);
                ManageSubscriptionsBaseVM manageSubscriptionsBaseVM = accountSettingsSubscriptionFragment.f49131g;
                if (manageSubscriptionsBaseVM != null && (startIntentLiveData = manageSubscriptionsBaseVM.getStartIntentLiveData()) != null) {
                    startIntentLiveData.postValue(new Pair<>(intent, 32));
                    break;
                }
                break;
        }
    }
}
