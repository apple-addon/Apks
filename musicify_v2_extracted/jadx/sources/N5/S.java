package N5;

import android.net.Uri;
import androidx.work.impl.WorkDatabase_Impl;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.C3282g;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.common.EnumC3570z;
import com.apple.android.music.common.views.MenuItemC3531b0;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.listennow.ListenNowFragment;
import com.apple.android.music.navigation.deeplink.C3833b;
import com.apple.android.music.profiles.CuratorLabelFragment;
import com.apple.android.music.settings2.fragment.AccountSettingsFragment;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.apple.android.music.social.fragments.SocialPrivacyConsentFragment;
import com.apple.android.music.social.viewmodel.ProfileEditViewModel;
import com.apple.mediaservices.amskit.webcontainers.IErrorView;
import com.apple.mediaservices.amsuikit.pageview.sheets.SendSMSViewKt;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitErrorViewKt;
import kotlin.Unit;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class S implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12994b;

    public /* synthetic */ S(Object obj, int i10) {
        this.f12993a = i10;
        this.f12994b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f12994b;
        switch (this.f12993a) {
            case 0:
                return new U5.W((WorkDatabase_Impl) obj);
            case 1:
                Yb.f.dismissModalBottomSheet$default((Yb.f) obj, null, 1, null);
                return Unit.f62964a;
            case 2:
                int i10 = AlbumPageFragment.f39671k;
                AlbumPageFragment albumPageFragment = (AlbumPageFragment) obj;
                albumPageFragment.f39679h.setValue(null);
                albumPageFragment.y1().reloadData();
                return Unit.f62964a;
            case 3:
                int i11 = LibraryComposeContentFragment.f44381U;
                ((LibraryComposeContentFragment) obj).A1();
                return Unit.f62964a;
            case 4:
                return ListenNowFragment.w1((ListenNowFragment) obj);
            case 5:
                ((CuratorLabelFragment) obj).onOptionsItemSelected(new MenuItemC3531b0(R.id.action_overflow));
                return Unit.f62964a;
            case 6:
                int i12 = AccountSettingsFragment.f49250U;
                AccountSettingsFragment accountSettingsFragment = (AccountSettingsFragment) obj;
                M9.p.f12363f.e(new C3833b(R.id.action_social_profile, null, EnumC3570z.HOME, accountSettingsFragment.f49257b, false, 18));
                E1.M.g(accountSettingsFragment).e(R.id.action_pop_to_music_content, null, null, null);
                return Unit.f62964a;
            case 7:
                int i13 = InternalDebugSettingsFragment.f49374l0;
                InternalDebugSettingsFragment internalDebugSettingsFragment = (InternalDebugSettingsFragment) obj;
                if (!((Boolean) internalDebugSettingsFragment.f49390c.getValue()).booleanValue()) {
                    internalDebugSettingsFragment.w1(R.string.copy_db_saved, R.string.copy_db_failed, new C3282g(internalDebugSettingsFragment, 4), new InternalDebugSettingsFragment.g(2, null));
                }
                return Unit.f62964a;
            case 8:
                SocialPrivacyConsentFragment socialPrivacyConsentFragment = (SocialPrivacyConsentFragment) obj;
                if (p235l2.a.a(socialPrivacyConsentFragment.requireContext(), "android.permission.READ_CONTACTS") == 0) {
                    socialPrivacyConsentFragment.g1().updateUserPrivacyPreference(true, true);
                } else {
                    socialPrivacyConsentFragment.f50052f.a("android.permission.READ_CONTACTS", null);
                }
                return Unit.f62964a;
            case 9:
                return SendSMSViewKt.SendSMSView$lambda$11$lambda$10((p308oi.a) obj);
            case 10:
                return UIKitErrorViewKt.UIKitErrorViewPreview$lambda$2$lambda$1$lambda$0((IErrorView) obj);
            case 11:
                return ProfileEditViewModel.getImageAsByteArray$lambda$32((Uri) obj);
            default:
                ((InterfaceC7000t0) obj).setValue(Boolean.FALSE);
                return Unit.f62964a;
        }
    }
}
