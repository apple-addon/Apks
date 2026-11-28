package p279N5;

import android.net.Uri;
import androidx.work.impl.WorkDatabase_Impl;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.common.views.MenuItemC12124b0;
import com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.listennow.ListenNowFragment;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import com.apple.android.music.p586ui.modal.C15417b1;
import com.apple.android.music.radio3.LiveRadioShowViewModel;
import com.apple.android.music.radio3.RadioScheduleFragment;
import com.apple.android.music.settings2.fragment.AccountSettingsFragment;
import com.apple.android.music.social.fragments.SocialEditProfileOptionsFragment;
import com.apple.android.music.social.viewmodel.ProfileEditViewModel;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p424U5.C6634S;
import p457W.C7276A;
import p602db.C18076b;
import p786o1.C21024s;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: N5.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3861P implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13152a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f13153b;

    public /* synthetic */ C3861P(Object obj, int i10) {
        this.f13152a = i10;
        this.f13153b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f13153b;
        switch (this.f13152a) {
            case 0:
                return new C6634S((WorkDatabase_Impl) obj);
            case 1:
                C7276A.b bVar = ((C7276A) obj).f24671j;
                if (bVar != null) {
                    C21024s.m27795a(bVar);
                }
                return Unit.f64582a;
            case 2:
                int i10 = ICloudMemberEnterPasswordFragment.f44646e;
                ((ICloudMemberEnterPasswordFragment) obj).finish();
                return Unit.f64582a;
            case 3:
                return C0558f.m1093h(Boolean.valueOf(((C18076b) obj).f58201f));
            case 4:
                HashMap<String, String> map = PlaylistEditFragment.f40032e;
                ((InterfaceC21233l) obj).invoke(Boolean.TRUE);
                return Unit.f64582a;
            case 5:
                int i11 = LibraryComposeContentFragment.f45610U;
                ((LibraryComposeContentFragment) obj).onOptionsItemSelected(new MenuItemC12124b0(R.id.new_playlist));
                return Unit.f64582a;
            case 6:
                BannerTargetLocation bannerTargetLocation = ListenNowFragment.f46303d0;
                return new ListenNowFragment.C13125d((ListenNowFragment) obj);
            case 7:
                int i12 = AccountSettingsFragment.f50618U;
                AccountSettingsFragment accountSettingsFragment = (AccountSettingsFragment) obj;
                String string = accountSettingsFragment.getString(R.string.account_country_region);
                C19981l.m26524f(string, "getString(...)");
                C17167h0.m21480h(accountSettingsFragment, string, "edit-country");
                return Unit.f64582a;
            case 8:
                float f10 = SocialEditProfileOptionsFragment.f51412g;
                SocialEditProfileOptionsFragment.m19137h1((SocialEditProfileOptionsFragment) obj, null, Uri.EMPTY, 1);
                return Unit.f64582a;
            case 9:
                InterfaceC21222a<Unit> interfaceC21222a = ((C15417b1) obj).f52232e;
                if (interfaceC21222a != null) {
                    interfaceC21222a.invoke();
                }
                return Unit.f64582a;
            case 10:
                return ProfileEditViewModel.validateAndGetDsid$lambda$3((Exception) obj);
            default:
                return new LiveRadioShowViewModel.C14266a(((RadioScheduleFragment) obj).f49583a);
        }
    }
}
