package p031b7;

import Sa.EnumC2148w;
import android.content.Context;
import androidx.fragment.app.ActivityC2871t;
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
import com.apple.android.music.utils.J0;
import com.apple.android.music.utils.K0;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p042bi.n;
import p184ic.c;
import p233l0.b1;
import p291o1.C5571k;
import p308oi.a;
import p455w9.InterfaceC6589a;

/* JADX INFO: renamed from: b7.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3063a implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f35242b;

    public /* synthetic */ C3063a(Object obj, int i10) {
        this.f35241a = i10;
        this.f35242b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        String strX0;
        Object obj = this.f35242b;
        switch (this.f35241a) {
            case 0:
                C3064b c3064b = (C3064b) obj;
                return new Y(c3064b.f35245a, c3064b.f35250f, (InterfaceC6589a) c3064b.f35249e.getValue());
            case 1:
                int i10 = AlbumPageFragment.f39671k;
                AlbumPageFragment albumPageFragment = (AlbumPageFragment) obj;
                return new p184ic.a(albumPageFragment.requireActivity(), new PageRenderEvent(albumPageFragment));
            case 2:
                int i11 = LibraryComposeContentFragment.f44381U;
                LibraryComposeContentFragment libraryComposeContentFragment = (LibraryComposeContentFragment) obj;
                Qb.a.f15781a.getClass();
                if (Qb.a.k()) {
                    StoreListener.c(new StoreListener.c(null));
                } else if (libraryComposeContentFragment.canLoadContent()) {
                    Context context = libraryComposeContentFragment.getContext();
                    BaseActivity baseActivity = context instanceof BaseActivity ? (BaseActivity) context : null;
                    if (baseActivity == null || (strX0 = baseActivity.x0()) == null) {
                        strX0 = "library";
                    }
                    ((ActivityViewModel) libraryComposeContentFragment.f44392f.getValue()).notifyEvent(15, new CommerceUIPageEventPayload("subscriptionoffers", strX0, "LibraryCTA"));
                } else {
                    libraryComposeContentFragment.showNetworkErrorPage();
                }
                return Unit.f62964a;
            case 3:
                int i12 = CuratorLabelFragment.f47557c;
                CuratorLabelFragment curatorLabelFragment = (CuratorLabelFragment) obj;
                return new c(curatorLabelFragment.getActivity(), curatorLabelFragment.getArguments());
            case 4:
                int i13 = AccountSettingsFragment.f49250U;
                AccountSettingsFragment accountSettingsFragment = (AccountSettingsFragment) obj;
                ActivityC2871t activity = accountSettingsFragment.getActivity();
                BaseActivity baseActivity2 = activity instanceof BaseActivity ? (BaseActivity) activity : null;
                boolean z10 = baseActivity2 != null && J0.h(baseActivity2, "subscribe");
                accountSettingsFragment.getActivity();
                if (baseActivity2 != null) {
                    if (z10) {
                        baseActivity2.W(new K0("subscribe"));
                    } else {
                        baseActivity2.s0(J0.e(baseActivity2, "subscriptionoffers", "offers", null, "settings", null), 1001);
                    }
                }
                return Unit.f62964a;
            case 5:
                int i14 = InternalDebugSettingsFragment.f49374l0;
                InternalDebugSettingsFragment internalDebugSettingsFragment = (InternalDebugSettingsFragment) obj;
                String[] stringArray = internalDebugSettingsFragment.getResources().getStringArray(R.array.asset_flavor_selection_entries);
                l.f(stringArray, "getStringArray(...)");
                String str = (String) n.W(((MediaPlaybackPreferences.FlavorSelection) internalDebugSettingsFragment.f49388b.getValue()).ordinal() - 1, stringArray);
                if (str == null) {
                    str = "";
                }
                internalDebugSettingsFragment.v1().showSelectionDialog(EnumC2148w.ASSET_FLAVOR, str);
                return Unit.f62964a;
            case 6:
                C5571k.d((b1) obj);
                return Unit.f62964a;
            default:
                int i15 = RadioFragment.f48273c;
                ((RadioFragment) obj).t1().reload();
                return Unit.f62964a;
        }
    }
}
