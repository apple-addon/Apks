package p279N5;

import ai.C8541r;
import android.app.PendingIntent;
import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.ActivityC9033t;
import androidx.work.impl.WorkDatabase_Impl;
import bi.C10083v;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment;
import com.apple.android.music.common.activity.PlayerActivity;
import com.apple.android.music.player.MediaPlaybackService;
import com.apple.android.music.profiles.CuratorLabelFragment;
import com.apple.android.music.settings2.fragment.AccountSettingsFragment;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.apple.android.music.social.fragments.SocialPrivacyConsentFragment;
import com.apple.android.music.social.viewmodel.ProfileEditViewModel;
import com.apple.android.music.utils.C15564i;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p073D7.InterfaceC0809o;
import p253M0.C3584q;
import p292Nj.C4101g;
import p418U.C6509L;
import p418U.InterfaceC6526l;
import p424U5.C6656q;
import p508Yb.AbstractC7972f;
import p602db.C18075a;
import p602db.C18076b;
import p740l0.C20052b1;
import p740l0.C20052b1.c;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: N5.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3864T implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13158a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f13159b;

    public /* synthetic */ C3864T(Object obj, int i10) {
        this.f13158a = i10;
        this.f13159b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f13159b;
        switch (this.f13158a) {
            case 0:
                return new C6656q((WorkDatabase_Impl) obj);
            case 1:
                AbstractC7972f.dismissModalBottomSheet$default((AbstractC7972f) obj, null, 1, null);
                return Unit.f64582a;
            case 2:
                List<C18075a> list = ((C18076b) obj).f58200e;
                C3584q c3584q = new C3584q();
                c3584q.addAll(list);
                return c3584q;
            case 3:
                InterfaceC6526l interfaceC6526l = (InterfaceC6526l) C10083v.m14457m0(((C6509L) obj).m8759j().mo8799h());
                return Integer.valueOf(interfaceC6526l != null ? interfaceC6526l.getIndex() : 0);
            case 4:
                return ((AddMusicPickerSheetFragment) obj).getViewModelFactory();
            case 5:
                PlayerActivity.this.m15990c1(true);
                return Unit.f64582a;
            case 6:
                int i10 = CuratorLabelFragment.f48844c;
                ((CuratorLabelFragment) obj).m17603t1().getInvalidateMenuOptions().postValue(Boolean.TRUE);
                return Unit.f64582a;
            case 7:
                int i11 = AccountSettingsFragment.f50618U;
                AccountSettingsFragment accountSettingsFragment = (AccountSettingsFragment) obj;
                String string = accountSettingsFragment.getString(R.string.account_payment_history);
                C19981l.m26524f(string, "getString(...)");
                C17167h0.m21480h(accountSettingsFragment, string, "commerce-ui-urls", "purchase-history");
                return Unit.f64582a;
            case 8:
                int i12 = InternalDebugSettingsFragment.f50743l0;
                ActivityC9033t activity = ((InternalDebugSettingsFragment) obj).getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, (Class<?>) MediaPlaybackService.class);
                    intent.setAction("KILL_SERVICE");
                    C15564i c15564i = C15564i.f52666a;
                    PendingIntent service = PendingIntent.getService(activity, 100, intent, 201326592);
                    activity.setMediaController(null);
                    try {
                        service.send();
                        Unit unit = Unit.f64582a;
                    } catch (Throwable th2) {
                        C8541r.m11033a(th2);
                    }
                    break;
                }
                return Unit.f64582a;
            case 9:
                ((SocialPrivacyConsentFragment) obj).m19139g1().updateUserPrivacyPreference(false, false);
                return Unit.f64582a;
            case 10:
                return ProfileEditViewModel.getImageAsByteArray$lambda$33((Uri) obj);
            case 11:
                C20052b1 c20052b1 = (C20052b1) obj;
                C4101g.m6221c(c20052b1.m6437f2(), null, null, c20052b1.new c(null), 3);
                return Boolean.TRUE;
            default:
                return "buildEndSwipeActions(): no swipe action for membership=" + ((InterfaceC0809o) obj);
        }
    }
}
