package p279N5;

import android.net.Uri;
import androidx.work.impl.WorkDatabase_Impl;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.C10979g;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.common.EnumC12179z;
import com.apple.android.music.common.views.MenuItemC12124b0;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.listennow.ListenNowFragment;
import com.apple.android.music.navigation.deeplink.C13394b;
import com.apple.android.music.profiles.CuratorLabelFragment;
import com.apple.android.music.settings2.fragment.AccountSettingsFragment;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.apple.android.music.social.fragments.SocialPrivacyConsentFragment;
import com.apple.android.music.social.viewmodel.ProfileEditViewModel;
import com.apple.mediaservices.amskit.webcontainers.IErrorView;
import com.apple.mediaservices.amsuikit.pageview.sheets.SendSMSViewKt;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitErrorViewKt;
import kotlin.Unit;
import p089E1.C0953M;
import p262M9.C3671p;
import p424U5.C6638W;
import p508Yb.AbstractC7972f;
import p742l2.C20117a;
import p803oi.InterfaceC21222a;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: N5.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3863S implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13156a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f13157b;

    public /* synthetic */ C3863S(Object obj, int i10) {
        this.f13156a = i10;
        this.f13157b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f13157b;
        switch (this.f13156a) {
            case 0:
                return new C6638W((WorkDatabase_Impl) obj);
            case 1:
                AbstractC7972f.dismissModalBottomSheet$default((AbstractC7972f) obj, null, 1, null);
                return Unit.f64582a;
            case 2:
                int i10 = AlbumPageFragment.f40849k;
                AlbumPageFragment albumPageFragment = (AlbumPageFragment) obj;
                albumPageFragment.f40857h.setValue(null);
                albumPageFragment.m15607y1().reloadData();
                return Unit.f64582a;
            case 3:
                int i11 = LibraryComposeContentFragment.f45610U;
                ((LibraryComposeContentFragment) obj).m16646A1();
                return Unit.f64582a;
            case 4:
                return ListenNowFragment.m16823w1((ListenNowFragment) obj);
            case 5:
                ((CuratorLabelFragment) obj).onOptionsItemSelected(new MenuItemC12124b0(R.id.action_overflow));
                return Unit.f64582a;
            case 6:
                int i12 = AccountSettingsFragment.f50618U;
                AccountSettingsFragment accountSettingsFragment = (AccountSettingsFragment) obj;
                C3671p.f12515f.mo6950e(new C13394b(R.id.action_social_profile, null, EnumC12179z.HOME, accountSettingsFragment.f50625b, false, 18));
                C0953M.m1666g(accountSettingsFragment).m6720e(R.id.action_pop_to_music_content, null, null, null);
                return Unit.f64582a;
            case 7:
                int i13 = InternalDebugSettingsFragment.f50743l0;
                InternalDebugSettingsFragment internalDebugSettingsFragment = (InternalDebugSettingsFragment) obj;
                if (!((Boolean) internalDebugSettingsFragment.f50759c.getValue()).booleanValue()) {
                    internalDebugSettingsFragment.m19003w1(R.string.copy_db_saved, R.string.copy_db_failed, new C10979g(internalDebugSettingsFragment, 4), new InternalDebugSettingsFragment.C14896g(2, null));
                }
                return Unit.f64582a;
            case 8:
                SocialPrivacyConsentFragment socialPrivacyConsentFragment = (SocialPrivacyConsentFragment) obj;
                if (C20117a.m26661a(socialPrivacyConsentFragment.requireContext(), "android.permission.READ_CONTACTS") == 0) {
                    socialPrivacyConsentFragment.m19139g1().updateUserPrivacyPreference(true, true);
                } else {
                    socialPrivacyConsentFragment.f51423f.mo12333a("android.permission.READ_CONTACTS", null);
                }
                return Unit.f64582a;
            case 9:
                return SendSMSViewKt.SendSMSView$lambda$11$lambda$10((InterfaceC21222a) obj);
            case 10:
                return UIKitErrorViewKt.UIKitErrorViewPreview$lambda$2$lambda$1$lambda$0((IErrorView) obj);
            case 11:
                return ProfileEditViewModel.getImageAsByteArray$lambda$32((Uri) obj);
            default:
                ((InterfaceC25623t0) obj).setValue(Boolean.FALSE);
                return Unit.f64582a;
        }
    }
}
