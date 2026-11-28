package p116F7;

import androidx.fragment.app.ActivityC9033t;
import com.apple.android.music.collection2.viewmodel.AlbumViewModel;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.player2.EnumC13977m;
import com.apple.android.music.player2.FullScreenVideoViewModel;
import com.apple.android.music.search.fragments.viewpager.C14719b;
import com.apple.android.music.settings2.fragment.AccountSettingsFragment;
import com.apple.android.music.social.fragments.SocialProfileFragment;
import com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface;
import kotlin.Unit;
import lb.C20307b;
import p089E1.C0953M;
import p170I.C2098c;
import p418U.C6525k;
import p477X.C7541d;
import p508Yb.AbstractC7972f;
import p694ic.C19137a;
import p785o0.C20939i;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: F7.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1320c implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4005a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f4006b;

    public /* synthetic */ C1320c(Object obj, int i10) {
        this.f4005a = i10;
        this.f4006b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f4006b;
        switch (this.f4005a) {
            case 0:
                return AlbumViewModel.sortedViews_delegate$lambda$14((AlbumViewModel) obj);
            case 1:
                return new C6525k((InterfaceC21233l) ((InterfaceC25623t0) obj).getValue());
            case 2:
                return Float.valueOf(((Number) ((C2098c) obj).m3481d()).floatValue());
            case 3:
                return Integer.valueOf(((C7541d) obj).mo9986o());
            case 4:
                int i10 = LibraryComposeContentFragment.f45610U;
                LibraryComposeContentFragment libraryComposeContentFragment = (LibraryComposeContentFragment) obj;
                libraryComposeContentFragment.getLibraryViewModel().setIgnoreAllLibraryImportUpdates(true);
                libraryComposeContentFragment.getLibraryViewModel().notifyProgressBannerChanged(null);
                return Unit.f64582a;
            case 5:
                FullScreenVideoViewModel fullScreenVideoViewModel = (FullScreenVideoViewModel) obj;
                fullScreenVideoViewModel.setBottomSheetMenuId(EnumC13977m.LANGUAGES.getId());
                fullScreenVideoViewModel.setShowBottomSheet(true);
                return Unit.f64582a;
            case 6:
                int i11 = C14719b.f50351n0;
                C14719b c14719b = (C14719b) obj;
                ActivityC9033t activity = c14719b.getActivity();
                c14719b.getParentFragment();
                return new C19137a(activity);
            case 7:
                AccountSettingsFragment accountSettingsFragment = (AccountSettingsFragment) obj;
                if (accountSettingsFragment.isAdded()) {
                    C0953M.m1666g(accountSettingsFragment).m6721f();
                }
                return Unit.f64582a;
            case 8:
                int i12 = SocialProfileFragment.f51437g;
                SocialProfileFragment socialProfileFragment = (SocialProfileFragment) obj;
                AbstractC7972f.dismissModalBottomSheet$default(socialProfileFragment, null, 1, null);
                socialProfileFragment.m19144v1(true);
                return Unit.f64582a;
            case 9:
                return "Error approving follow request " + ((String) obj);
            case 10:
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) obj;
                if (interfaceC21222a != null) {
                    interfaceC21222a.invoke();
                }
                return Unit.f64582a;
            case 11:
                return (UserProfileStoreInterface) ((C20307b) obj).f65938d.getValue();
            default:
                return ((C20939i) obj).f68041d.f68054a;
        }
    }
}
