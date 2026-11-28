package N5;

import Nj.C1699g;
import U.InterfaceC2412l;
import U5.C2443q;
import android.app.PendingIntent;
import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.ActivityC2871t;
import androidx.work.impl.WorkDatabase_Impl;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment;
import com.apple.android.music.common.activity.PlayerActivity;
import com.apple.android.music.player.MediaPlaybackService;
import com.apple.android.music.profiles.CuratorLabelFragment;
import com.apple.android.music.settings2.fragment.AccountSettingsFragment;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.apple.android.music.social.fragments.SocialPrivacyConsentFragment;
import com.apple.android.music.social.viewmodel.ProfileEditViewModel;
import com.apple.android.music.utils.C4153i;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.List;
import kotlin.Unit;
import l0.b1.c;
import p233l0.b1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class T implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12996b;

    public /* synthetic */ T(Object obj, int i10) {
        this.f12995a = i10;
        this.f12996b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f12996b;
        switch (this.f12995a) {
            case 0:
                return new C2443q((WorkDatabase_Impl) obj);
            case 1:
                Yb.f.dismissModalBottomSheet$default((Yb.f) obj, null, 1, null);
                return Unit.f62964a;
            case 2:
                List<p079db.a> list = ((p079db.b) obj).f56694e;
                M0.q qVar = new M0.q();
                qVar.addAll(list);
                return qVar;
            case 3:
                InterfaceC2412l interfaceC2412l = (InterfaceC2412l) p042bi.v.m0(((U.L) obj).j().h());
                return Integer.valueOf(interfaceC2412l != null ? interfaceC2412l.getIndex() : 0);
            case 4:
                return ((AddMusicPickerSheetFragment) obj).getViewModelFactory();
            case 5:
                PlayerActivity.this.c1(true);
                return Unit.f62964a;
            case 6:
                int i10 = CuratorLabelFragment.f47557c;
                ((CuratorLabelFragment) obj).t1().getInvalidateMenuOptions().postValue(Boolean.TRUE);
                return Unit.f62964a;
            case 7:
                int i11 = AccountSettingsFragment.f49250U;
                AccountSettingsFragment accountSettingsFragment = (AccountSettingsFragment) obj;
                String string = accountSettingsFragment.getString(R.string.account_payment_history);
                kotlin.jvm.internal.l.f(string, "getString(...)");
                C4609h0.h(accountSettingsFragment, string, "commerce-ui-urls", "purchase-history");
                return Unit.f62964a;
            case 8:
                int i12 = InternalDebugSettingsFragment.f49374l0;
                ActivityC2871t activity = ((InternalDebugSettingsFragment) obj).getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, (Class<?>) MediaPlaybackService.class);
                    intent.setAction("KILL_SERVICE");
                    C4153i c4153i = C4153i.f51285a;
                    PendingIntent service = PendingIntent.getService(activity, 100, intent, 201326592);
                    activity.setMediaController(null);
                    try {
                        service.send();
                        Unit unit = Unit.f62964a;
                    } catch (Throwable th2) {
                        p020ai.r.a(th2);
                    }
                    break;
                }
                return Unit.f62964a;
            case 9:
                ((SocialPrivacyConsentFragment) obj).g1().updateUserPrivacyPreference(false, false);
                return Unit.f62964a;
            case 10:
                return ProfileEditViewModel.getImageAsByteArray$lambda$33((Uri) obj);
            case 11:
                b1 b1Var = (b1) obj;
                C1699g.c(b1Var.f2(), null, null, b1Var.new c(null), 3);
                return Boolean.TRUE;
            default:
                return "buildEndSwipeActions(): no swipe action for membership=" + ((D7.o) obj);
        }
    }
}
