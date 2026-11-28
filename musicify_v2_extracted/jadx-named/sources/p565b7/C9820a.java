package p565b7;

import android.content.Context;
import androidx.fragment.app.ActivityC9033t;
import bi.C10075n;
import com.apple.android.music.R;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.common.ActivityViewModel;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.profiles.CuratorLabelFragment;
import com.apple.android.music.radio3.RadioFragment;
import com.apple.android.music.settings2.fragment.AccountSettingsFragment;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.apple.android.music.utils.C15502J0;
import com.apple.android.music.utils.C15504K0;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p347Qb.C4777a;
import p388Sa.EnumC5818w;
import p694ic.C19137a;
import p694ic.C19139c;
import p740l0.C20052b1;
import p786o1.C21008k;
import p803oi.InterfaceC21222a;
import p929w9.InterfaceC24474a;

/* JADX INFO: renamed from: b7.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C9820a implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f35788a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f35789b;

    public /* synthetic */ C9820a(Object obj, int i10) {
        this.f35788a = i10;
        this.f35789b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        String strMo15980x0;
        Object obj = this.f35789b;
        switch (this.f35788a) {
            case 0:
                C9821b c9821b = (C9821b) obj;
                return new C9819Y(c9821b.f35792a, c9821b.f35797f, (InterfaceC24474a) c9821b.f35796e.getValue());
            case 1:
                int i10 = AlbumPageFragment.f40849k;
                AlbumPageFragment albumPageFragment = (AlbumPageFragment) obj;
                return new C19137a(albumPageFragment.requireActivity(), new PageRenderEvent(albumPageFragment));
            case 2:
                int i11 = LibraryComposeContentFragment.f45610U;
                LibraryComposeContentFragment libraryComposeContentFragment = (LibraryComposeContentFragment) obj;
                C4777a.f15977a.getClass();
                if (C4777a.m7057k()) {
                    StoreListener.m19379c(new StoreListener.C15523c(null));
                } else if (libraryComposeContentFragment.canLoadContent()) {
                    Context context = libraryComposeContentFragment.getContext();
                    BaseActivity baseActivity = context instanceof BaseActivity ? (BaseActivity) context : null;
                    if (baseActivity == null || (strMo15980x0 = baseActivity.mo15980x0()) == null) {
                        strMo15980x0 = "library";
                    }
                    ((ActivityViewModel) libraryComposeContentFragment.f45621f.getValue()).notifyEvent(15, new CommerceUIPageEventPayload("subscriptionoffers", strMo15980x0, "LibraryCTA"));
                } else {
                    libraryComposeContentFragment.showNetworkErrorPage();
                }
                return Unit.f64582a;
            case 3:
                int i12 = CuratorLabelFragment.f48844c;
                CuratorLabelFragment curatorLabelFragment = (CuratorLabelFragment) obj;
                return new C19139c(curatorLabelFragment.getActivity(), curatorLabelFragment.getArguments());
            case 4:
                int i13 = AccountSettingsFragment.f50618U;
                AccountSettingsFragment accountSettingsFragment = (AccountSettingsFragment) obj;
                ActivityC9033t activity = accountSettingsFragment.getActivity();
                BaseActivity baseActivity2 = activity instanceof BaseActivity ? (BaseActivity) activity : null;
                boolean z10 = baseActivity2 != null && C15502J0.m19364h(baseActivity2, "subscribe");
                accountSettingsFragment.getActivity();
                if (baseActivity2 != null) {
                    if (z10) {
                        baseActivity2.m15658W(new C15504K0("subscribe"));
                    } else {
                        baseActivity2.m15653s0(C15502J0.m19361e(baseActivity2, "subscriptionoffers", "offers", null, "settings", null), 1001);
                    }
                }
                return Unit.f64582a;
            case 5:
                int i14 = InternalDebugSettingsFragment.f50743l0;
                InternalDebugSettingsFragment internalDebugSettingsFragment = (InternalDebugSettingsFragment) obj;
                String[] stringArray = internalDebugSettingsFragment.getResources().getStringArray(R.array.asset_flavor_selection_entries);
                C19981l.m26524f(stringArray, "getStringArray(...)");
                String str = (String) C10075n.m14363W(((MediaPlaybackPreferences.FlavorSelection) internalDebugSettingsFragment.f50757b.getValue()).ordinal() - 1, stringArray);
                if (str == null) {
                    str = "";
                }
                internalDebugSettingsFragment.m19002v1().showSelectionDialog(EnumC5818w.ASSET_FLAVOR, str);
                return Unit.f64582a;
            case 6:
                C21008k.m27767d((C20052b1) obj);
                return Unit.f64582a;
            default:
                int i15 = RadioFragment.f49574c;
                ((RadioFragment) obj).m17705t1().reload();
                return Unit.f64582a;
        }
    }
}
