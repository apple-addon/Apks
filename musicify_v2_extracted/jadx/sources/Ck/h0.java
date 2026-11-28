package Ck;

import Nj.C1699g;
import Sb.C2279s1;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.net.Uri;
import android.widget.Toast;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.mli.MLIViewModel;
import com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment;
import com.apple.android.music.settings2.fragment.AccountSettingsFragment;
import com.apple.android.music.settings2.fragment.AccountSettingsFragment.c;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.apple.android.music.social.fragments.SocialEditProfileOptionsFragment;
import com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment;
import com.apple.android.music.utils.J0;
import com.apple.android.music.utils.K0;
import java.util.HashMap;
import kotlin.Unit;
import p031b7.C3064b;
import p233l0.b1;
import p242la.C5335f0;
import p291o1.C5571k;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2336b;

    public /* synthetic */ h0(Object obj, int i10) {
        this.f2335a = i10;
        this.f2336b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        p152h.c<p152h.k> cVar;
        boolean z10 = false;
        Object obj = this.f2336b;
        switch (this.f2335a) {
            case 0:
                return ((r0) obj).f();
            case 1:
                ((InterfaceC7000t0) obj).setValue(Boolean.FALSE);
                return Unit.f62964a;
            case 2:
                C3064b c3064b = (C3064b) obj;
                return new p031b7.B(c3064b.f35245a, c3064b.f35250f);
            case 3:
                return D1.c.s((Object[]) obj);
            case 4:
                HashMap<String, String> map = PlaylistEditFragment.f38861e;
                Ta.n0 value = ((PlaylistEditFragment) obj).A1().getShaderState().getValue();
                value.getClass();
                return Boolean.valueOf(value instanceof Ta.n0.b);
            case 5:
                int i10 = AlbumPageFragment.f39671k;
                ActivityC2871t activityC2871tRequireActivity = ((AlbumPageFragment) obj).requireActivity();
                kotlin.jvm.internal.l.f(activityC2871tRequireActivity, "requireActivity(...)");
                return new p297o7.E(activityC2871tRequireActivity);
            case 6:
                return MLIViewModel.postInitialTransferBanner$lambda$11$lambda$10((MLIViewModel) obj);
            case 7:
                com.apple.android.music.search.d dVar = SearchLandingFragment.l;
                return new p184ic.a(((SearchLandingFragment) obj).getActivity());
            case 8:
                int i11 = AccountSettingsFragment.f49250U;
                AccountSettingsFragment accountSettingsFragment = (AccountSettingsFragment) obj;
                ActivityC2871t activity = accountSettingsFragment.getActivity();
                BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
                if (baseActivity != null && J0.h(baseActivity, "goslo")) {
                    z10 = true;
                }
                if (baseActivity == null || !z10) {
                    androidx.lifecycle.C viewLifecycleOwner = accountSettingsFragment.getViewLifecycleOwner();
                    kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                    C1699g.c(E.a.g(viewLifecycleOwner), null, null, accountSettingsFragment.new c(null), 3);
                } else {
                    HashMap<String, String> mapB = J3.B.b("sku_to_buy", "family");
                    K0 k10 = new K0("goslo");
                    k10.f51144d = mapB;
                    baseActivity.W(k10);
                }
                return Unit.f62964a;
            case 9:
                int i12 = InternalDebugSettingsFragment.f49374l0;
                Context context = ((InternalDebugSettingsFragment) obj).getContext();
                if (context != null) {
                    Object systemService = context.getSystemService("clipboard");
                    ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
                    if (clipboardManager != null) {
                        clipboardManager.setPrimaryClip(ClipData.newPlainText("GUID", C5335f0.z().a().a()));
                    }
                    Toast.makeText(context, "Copied GUID to ClipBoard", 0).show();
                }
                return Unit.f62964a;
            case 10:
                C2279s1 c2279s1 = ((SocialEditProfileOptionsFragment) obj).f50044f;
                if (c2279s1 != null && (cVar = c2279s1.f20448b.f62969a) != null) {
                    cVar.a(p152h.l.a(), null);
                }
                return Unit.f62964a;
            case 11:
                ((ProfileSetupStepFragment) obj).h1().getPickedImageUri().setValue(Uri.EMPTY);
                return Unit.f62964a;
            case 12:
                C5571k.d((b1) obj);
                return Unit.f62964a;
            default:
                return Float.valueOf(((p331q0.M) obj).a().A1(p331q0.L.f68977b));
        }
    }
}
