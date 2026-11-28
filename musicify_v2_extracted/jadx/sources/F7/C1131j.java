package F7;

import E1.M;
import K.M0;
import O4.C1812w;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.listennow.ListenNowViewModel;
import com.apple.android.music.settings2.fragment.NotificationsSettingsFragment;
import com.apple.android.music.social.fragments.SocialProfileFragment;
import java.util.HashMap;
import kotlin.Unit;
import p233l0.b1;

/* JADX INFO: renamed from: F7.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1131j implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4003b;

    public /* synthetic */ C1131j(Object obj, int i10) {
        this.f4002a = i10;
        this.f4003b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f4003b;
        switch (this.f4002a) {
            case 0:
                return BaseCollectionViewModel.isAddMusicMode_delegate$lambda$2((BaseCollectionViewModel) obj);
            case 1:
                p252m1.A a10 = (p252m1.A) ((M0) obj).f9498c0.getValue();
                return new U0.c(a10 != null ? a10.I(0L) : 9205357640488583168L);
            case 2:
                C1812w c1812w = (C1812w) obj;
                c1812w.f14739f.f(c1812w.f14740g && c1812w.b() > 1);
                return Unit.f62964a;
            case 3:
                HashMap<String, String> map = PlaylistEditFragment.f38861e;
                ((PlaylistEditFragment) obj).A1().resetErrorAfterDisplay();
                return Unit.f62964a;
            case 4:
                int i10 = LibraryComposeContentFragment.f44381U;
                LibraryComposeContentFragment libraryComposeContentFragment = (LibraryComposeContentFragment) obj;
                libraryComposeContentFragment.getClass();
                if (D1.v.e().a().isLoggedIn()) {
                    Qb.a.f15781a.getClass();
                    if (Qb.a.j()) {
                        libraryComposeContentFragment.removeErrorPage();
                        libraryComposeContentFragment.B0();
                    }
                }
                return Unit.f62964a;
            case 5:
                p308oi.a<Unit> aVar = ((com.apple.android.music.library3.H) obj).f44345e;
                if (aVar != null) {
                    aVar.invoke();
                }
                return Unit.f62964a;
            case 6:
                return ListenNowViewModel.refreshForUpsellBanner$lambda$14((ListenNowViewModel) obj);
            case 7:
                int i11 = NotificationsSettingsFragment.f49458c;
                NotificationsSettingsFragment notificationsSettingsFragment = (NotificationsSettingsFragment) obj;
                Intent intentPutExtra = new Intent("android.settings.APP_NOTIFICATION_SETTINGS").putExtra("android.provider.extra.APP_PACKAGE", notificationsSettingsFragment.requireContext().getPackageName());
                kotlin.jvm.internal.l.f(intentPutExtra, "putExtra(...)");
                try {
                    notificationsSettingsFragment.startActivity(intentPutExtra);
                    break;
                } catch (ActivityNotFoundException unused) {
                }
                return Unit.f62964a;
            case 8:
                int i12 = SocialProfileFragment.f50066g;
                SocialProfileFragment socialProfileFragment = (SocialProfileFragment) obj;
                Yb.f.dismissModalBottomSheet$default(socialProfileFragment, null, 1, null);
                M9.p.p(M.g(socialProfileFragment), R.id.social_edit_profile, null, null, null, 14);
                return Unit.f62964a;
            case 9:
                return A.b.e("loadUserProfile() failed: ", ((IllegalStateException) obj).getMessage());
            default:
                b1 b1Var = (b1) obj;
                if (b1Var.f63171k0 != null) {
                    b1Var.x2().a();
                } else {
                    b1Var.y2(true);
                }
                return Unit.f62964a;
        }
    }
}
