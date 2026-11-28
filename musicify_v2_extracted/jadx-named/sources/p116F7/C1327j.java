package p116F7;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel;
import com.apple.android.music.library3.C12891H;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.listennow.ListenNowViewModel;
import com.apple.android.music.settings2.fragment.NotificationsSettingsFragment;
import com.apple.android.music.social.fragments.SocialProfileFragment;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p067D1.C0767v;
import p089E1.C0953M;
import p212K.C2966M0;
import p262M9.C3671p;
import p298O4.C4390w;
import p347Qb.C4777a;
import p419U0.C6543c;
import p508Yb.AbstractC7972f;
import p740l0.C20052b1;
import p757m1.InterfaceC20458A;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: F7.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1327j implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4015a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f4016b;

    public /* synthetic */ C1327j(Object obj, int i10) {
        this.f4015a = i10;
        this.f4016b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f4016b;
        switch (this.f4015a) {
            case 0:
                return BaseCollectionViewModel.isAddMusicMode_delegate$lambda$2((BaseCollectionViewModel) obj);
            case 1:
                InterfaceC20458A interfaceC20458A = (InterfaceC20458A) ((C2966M0) obj).f9610c0.getValue();
                return new C6543c(interfaceC20458A != null ? interfaceC20458A.mo26995I(0L) : 9205357640488583168L);
            case 2:
                C4390w c4390w = (C4390w) obj;
                c4390w.f14927f.m24230f(c4390w.f14928g && c4390w.m6717b() > 1);
                return Unit.f64582a;
            case 3:
                HashMap<String, String> map = PlaylistEditFragment.f40032e;
                ((PlaylistEditFragment) obj).m15517A1().resetErrorAfterDisplay();
                return Unit.f64582a;
            case 4:
                int i10 = LibraryComposeContentFragment.f45610U;
                LibraryComposeContentFragment libraryComposeContentFragment = (LibraryComposeContentFragment) obj;
                libraryComposeContentFragment.getClass();
                if (C0767v.m1394e().m26791a().isLoggedIn()) {
                    C4777a.f15977a.getClass();
                    if (C4777a.m7056j()) {
                        libraryComposeContentFragment.removeErrorPage();
                        libraryComposeContentFragment.m16540B0();
                    }
                }
                return Unit.f64582a;
            case 5:
                InterfaceC21222a<Unit> interfaceC21222a = ((C12891H) obj).f45574e;
                if (interfaceC21222a != null) {
                    interfaceC21222a.invoke();
                }
                return Unit.f64582a;
            case 6:
                return ListenNowViewModel.refreshForUpsellBanner$lambda$14((ListenNowViewModel) obj);
            case 7:
                int i11 = NotificationsSettingsFragment.f50828c;
                NotificationsSettingsFragment notificationsSettingsFragment = (NotificationsSettingsFragment) obj;
                Intent intentPutExtra = new Intent("android.settings.APP_NOTIFICATION_SETTINGS").putExtra("android.provider.extra.APP_PACKAGE", notificationsSettingsFragment.requireContext().getPackageName());
                C19981l.m26524f(intentPutExtra, "putExtra(...)");
                try {
                    notificationsSettingsFragment.startActivity(intentPutExtra);
                    break;
                } catch (ActivityNotFoundException unused) {
                }
                return Unit.f64582a;
            case 8:
                int i12 = SocialProfileFragment.f51437g;
                SocialProfileFragment socialProfileFragment = (SocialProfileFragment) obj;
                AbstractC7972f.dismissModalBottomSheet$default(socialProfileFragment, null, 1, null);
                C3671p.m5699p(C0953M.m1666g(socialProfileFragment), R.id.social_edit_profile, null, null, null, 14);
                return Unit.f64582a;
            case 9:
                return C0001b.m5e("loadUserProfile() failed: ", ((IllegalStateException) obj).getMessage());
            default:
                C20052b1 c20052b1 = (C20052b1) obj;
                if (c20052b1.f64792k0 != null) {
                    c20052b1.m26579x2().mo28177a();
                } else {
                    c20052b1.m26580y2(true);
                }
                return Unit.f64582a;
        }
    }
}
