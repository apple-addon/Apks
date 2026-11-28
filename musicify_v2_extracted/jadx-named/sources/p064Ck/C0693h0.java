package p064Ck;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.net.Uri;
import android.widget.Toast;
import androidx.fragment.app.ActivityC9033t;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.mli.MLIViewModel;
import com.apple.android.music.search.C14660d;
import com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment;
import com.apple.android.music.settings2.fragment.AccountSettingsFragment;
import com.apple.android.music.settings2.fragment.AccountSettingsFragment.C14825c;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.apple.android.music.social.fragments.SocialEditProfileOptionsFragment;
import com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment;
import com.apple.android.music.utils.C15502J0;
import com.apple.android.music.utils.C15504K0;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p067D1.C0748c;
import p087E.C0911a;
import p195J3.C2446B;
import p292Nj.C4101g;
import p389Sb.C6138s1;
import p408Ta.AbstractC6424n0;
import p565b7.C9797B;
import p565b7.C9821b;
import p661h.AbstractC18834c;
import p661h.C18842k;
import p661h.C18843l;
import p694ic.C19137a;
import p740l0.C20052b1;
import p786o1.C21008k;
import p792o7.C21062E;
import p803oi.InterfaceC21222a;
import p822q0.C21751L;
import p822q0.C21753M;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Ck.h0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C0693h0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2334a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2335b;

    public /* synthetic */ C0693h0(Object obj, int i10) {
        this.f2334a = i10;
        this.f2335b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        AbstractC18834c<C18842k> abstractC18834c;
        boolean z10 = false;
        Object obj = this.f2335b;
        switch (this.f2334a) {
            case 0:
                return ((C0713r0) obj).m1258f();
            case 1:
                ((InterfaceC25623t0) obj).setValue(Boolean.FALSE);
                return Unit.f64582a;
            case 2:
                C9821b c9821b = (C9821b) obj;
                return new C9797B(c9821b.f35792a, c9821b.f35797f);
            case 3:
                return C0748c.m1378s((Object[]) obj);
            case 4:
                HashMap<String, String> map = PlaylistEditFragment.f40032e;
                AbstractC6424n0 value = ((PlaylistEditFragment) obj).m15517A1().getShaderState().getValue();
                value.getClass();
                return Boolean.valueOf(value instanceof AbstractC6424n0.b);
            case 5:
                int i10 = AlbumPageFragment.f40849k;
                ActivityC9033t activityC9033tRequireActivity = ((AlbumPageFragment) obj).requireActivity();
                C19981l.m26524f(activityC9033tRequireActivity, "requireActivity(...)");
                return new C21062E(activityC9033tRequireActivity);
            case 6:
                return MLIViewModel.postInitialTransferBanner$lambda$11$lambda$10((MLIViewModel) obj);
            case 7:
                C14660d c14660d = SearchLandingFragment.f50202l;
                return new C19137a(((SearchLandingFragment) obj).getActivity());
            case 8:
                int i11 = AccountSettingsFragment.f50618U;
                AccountSettingsFragment accountSettingsFragment = (AccountSettingsFragment) obj;
                ActivityC9033t activity = accountSettingsFragment.getActivity();
                BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
                if (baseActivity != null && C15502J0.m19364h(baseActivity, "goslo")) {
                    z10 = true;
                }
                if (baseActivity == null || !z10) {
                    InterfaceC9131C viewLifecycleOwner = accountSettingsFragment.getViewLifecycleOwner();
                    C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                    C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, accountSettingsFragment.new C14825c(null), 3);
                } else {
                    HashMap<String, String> mapM3848b = C2446B.m3848b("sku_to_buy", "family");
                    C15504K0 c15504k0 = new C15504K0("goslo");
                    c15504k0.f52524d = mapM3848b;
                    baseActivity.m15658W(c15504k0);
                }
                return Unit.f64582a;
            case 9:
                int i12 = InternalDebugSettingsFragment.f50743l0;
                Context context = ((InternalDebugSettingsFragment) obj).getContext();
                if (context != null) {
                    Object systemService = context.getSystemService("clipboard");
                    ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
                    if (clipboardManager != null) {
                        clipboardManager.setPrimaryClip(ClipData.newPlainText("GUID", C20236f0.m26744z().m6894a().m16345a()));
                    }
                    Toast.makeText(context, "Copied GUID to ClipBoard", 0).show();
                }
                return Unit.f64582a;
            case 10:
                C6138s1 c6138s1 = ((SocialEditProfileOptionsFragment) obj).f51415f;
                if (c6138s1 != null && (abstractC18834c = c6138s1.f20710b.f64587a) != null) {
                    abstractC18834c.mo12333a(C18843l.m25087a(), null);
                }
                return Unit.f64582a;
            case 11:
                ((ProfileSetupStepFragment) obj).m19151h1().getPickedImageUri().setValue(Uri.EMPTY);
                return Unit.f64582a;
            case 12:
                C21008k.m27767d((C20052b1) obj);
                return Unit.f64582a;
            default:
                return Float.valueOf(((C21753M) obj).m28472a().mo6312A1(C21751L.f70674b));
        }
    }
}
