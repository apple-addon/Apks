package F7;

import E1.M;
import I.C1231c;
import U.C2411k;
import X.C2677d;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.collection2.viewmodel.AlbumViewModel;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.player2.EnumC3996m;
import com.apple.android.music.player2.FullScreenVideoViewModel;
import com.apple.android.music.search.fragments.viewpager.C4063b;
import com.apple.android.music.settings2.fragment.AccountSettingsFragment;
import com.apple.android.music.social.fragments.SocialProfileFragment;
import com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface;
import kotlin.Unit;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: F7.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1124c implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3993b;

    public /* synthetic */ C1124c(Object obj, int i10) {
        this.f3992a = i10;
        this.f3993b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f3993b;
        switch (this.f3992a) {
            case 0:
                return AlbumViewModel.sortedViews_delegate$lambda$14((AlbumViewModel) obj);
            case 1:
                return new C2411k((p308oi.l) ((InterfaceC7000t0) obj).getValue());
            case 2:
                return Float.valueOf(((Number) ((C1231c) obj).d()).floatValue());
            case 3:
                return Integer.valueOf(((C2677d) obj).o());
            case 4:
                int i10 = LibraryComposeContentFragment.f44381U;
                LibraryComposeContentFragment libraryComposeContentFragment = (LibraryComposeContentFragment) obj;
                libraryComposeContentFragment.getLibraryViewModel().setIgnoreAllLibraryImportUpdates(true);
                libraryComposeContentFragment.getLibraryViewModel().notifyProgressBannerChanged(null);
                return Unit.f62964a;
            case 5:
                FullScreenVideoViewModel fullScreenVideoViewModel = (FullScreenVideoViewModel) obj;
                fullScreenVideoViewModel.setBottomSheetMenuId(EnumC3996m.LANGUAGES.getId());
                fullScreenVideoViewModel.setShowBottomSheet(true);
                return Unit.f62964a;
            case 6:
                int i11 = C4063b.f48984n0;
                C4063b c4063b = (C4063b) obj;
                ActivityC2871t activity = c4063b.getActivity();
                c4063b.getParentFragment();
                return new p184ic.a(activity);
            case 7:
                AccountSettingsFragment accountSettingsFragment = (AccountSettingsFragment) obj;
                if (accountSettingsFragment.isAdded()) {
                    M.g(accountSettingsFragment).f();
                }
                return Unit.f62964a;
            case 8:
                int i12 = SocialProfileFragment.f50066g;
                SocialProfileFragment socialProfileFragment = (SocialProfileFragment) obj;
                Yb.f.dismissModalBottomSheet$default(socialProfileFragment, null, 1, null);
                socialProfileFragment.v1(true);
                return Unit.f62964a;
            case 9:
                return "Error approving follow request " + ((String) obj);
            case 10:
                p308oi.a aVar = (p308oi.a) obj;
                if (aVar != null) {
                    aVar.invoke();
                }
                return Unit.f62964a;
            case 11:
                return (UserProfileStoreInterface) ((p243lb.b) obj).f64297d.getValue();
            default:
                return ((p290o0.i) obj).f66373d.f66386a;
        }
    }
}
