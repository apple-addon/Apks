package N5;

import android.net.Uri;
import androidx.work.impl.WorkDatabase_Impl;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.common.views.MenuItemC3531b0;
import com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.listennow.ListenNowFragment;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import com.apple.android.music.radio3.LiveRadioShowViewModel;
import com.apple.android.music.radio3.RadioScheduleFragment;
import com.apple.android.music.settings2.fragment.AccountSettingsFragment;
import com.apple.android.music.social.fragments.SocialEditProfileOptionsFragment;
import com.apple.android.music.social.viewmodel.ProfileEditViewModel;
import com.apple.android.music.ui.modal.b1;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.HashMap;
import kotlin.Unit;
import p291o1.C5583s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class P implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12990b;

    public /* synthetic */ P(Object obj, int i10) {
        this.f12989a = i10;
        this.f12990b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f12990b;
        switch (this.f12989a) {
            case 0:
                return new U5.S((WorkDatabase_Impl) obj);
            case 1:
                W.A.b bVar = ((W.A) obj).f24352j;
                if (bVar != null) {
                    C5583s.a(bVar);
                }
                return Unit.f62964a;
            case 2:
                int i10 = ICloudMemberEnterPasswordFragment.f43428e;
                ((ICloudMemberEnterPasswordFragment) obj).finish();
                return Unit.f62964a;
            case 3:
                return C4.f.h(Boolean.valueOf(((p079db.b) obj).f56695f));
            case 4:
                HashMap<String, String> map = PlaylistEditFragment.f38861e;
                ((p308oi.l) obj).invoke(Boolean.TRUE);
                return Unit.f62964a;
            case 5:
                int i11 = LibraryComposeContentFragment.f44381U;
                ((LibraryComposeContentFragment) obj).onOptionsItemSelected(new MenuItemC3531b0(R.id.new_playlist));
                return Unit.f62964a;
            case 6:
                BannerTargetLocation bannerTargetLocation = ListenNowFragment.f45070d0;
                return new ListenNowFragment.d((ListenNowFragment) obj);
            case 7:
                int i12 = AccountSettingsFragment.f49250U;
                AccountSettingsFragment accountSettingsFragment = (AccountSettingsFragment) obj;
                String string = accountSettingsFragment.getString(R.string.account_country_region);
                kotlin.jvm.internal.l.f(string, "getString(...)");
                C4609h0.h(accountSettingsFragment, string, "edit-country");
                return Unit.f62964a;
            case 8:
                float f10 = SocialEditProfileOptionsFragment.f50041g;
                SocialEditProfileOptionsFragment.h1((SocialEditProfileOptionsFragment) obj, null, Uri.EMPTY, 1);
                return Unit.f62964a;
            case 9:
                p308oi.a<Unit> aVar = ((b1) obj).f50856e;
                if (aVar != null) {
                    aVar.invoke();
                }
                return Unit.f62964a;
            case 10:
                return ProfileEditViewModel.validateAndGetDsid$lambda$3((Exception) obj);
            default:
                return new LiveRadioShowViewModel.a(((RadioScheduleFragment) obj).f48282a);
        }
    }
}
