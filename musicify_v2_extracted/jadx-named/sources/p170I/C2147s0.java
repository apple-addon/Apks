package p170I;

import android.content.Context;
import androidx.lifecycle.CoroutineLiveData;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment;
import com.apple.android.music.p586ui.modal.C15412a;
import com.apple.android.music.replayinapp.ReplayInAppFragment;
import com.apple.android.music.search.C14660d;
import com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment;
import com.apple.android.music.search2.SearchLandingEpoxyController;
import com.apple.android.music.settings2.fragment.AccountSettingsFragment;
import kotlin.Unit;
import p140Ga.C1628c;
import p215K2.InterfaceC3125i;
import p279N5.C3862Q;
import p398T0.InterfaceC6251o;
import p567b9.AbstractC9876b;
import p712ja.C19370C0;
import p712ja.C19374E0;
import p740l0.C20052b1;
import p786o1.C21004i;
import p803oi.InterfaceC21222a;
import p808p1.C21471o0;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: I.s0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2147s0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6919a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f6920b;

    public /* synthetic */ C2147s0(Object obj, int i10) {
        this.f6919a = i10;
        this.f6920b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        boolean z10 = true;
        Object obj = this.f6920b;
        switch (this.f6919a) {
            case 0:
                ((C2131n) obj).f6872f = false;
                return Unit.f64582a;
            case 1:
                return CoroutineLiveData._init_$lambda$0((CoroutineLiveData) obj);
            case 2:
                int i10 = AbstractC9876b.f36023d;
                ((AbstractC9876b) obj).m14180x1();
                return Unit.f64582a;
            case 3:
                int i11 = IcloudMemberInviteOptionsFragment.f44656f;
                ((IcloudMemberInviteOptionsFragment) obj).f44657e.setValue(Boolean.TRUE);
                return Unit.f64582a;
            case 4:
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                InterfaceC23823l<Object>[] interfaceC23823lArr = C19370C0.f61976a;
                return new C19374E0((InterfaceC3125i) C19370C0.f61977b.m5777a((AppleMusicApplication) obj, C19370C0.f61976a[0]));
            case 5:
                C14660d c14660d = SearchLandingFragment.f50202l;
                SearchLandingFragment searchLandingFragment = (SearchLandingFragment) obj;
                return new SearchLandingEpoxyController(searchLandingFragment.getContext(), searchLandingFragment.m18877t1(), (C1628c) searchLandingFragment.f50208f.getValue());
            case 6:
                int i12 = AccountSettingsFragment.f50618U;
                ((AccountSettingsFragment) obj).m18984s1().setSignOutDialogOpen(true);
                return Unit.f64582a;
            case 7:
                C20052b1 c20052b1 = (C20052b1) obj;
                int iM13995a = c20052b1.f64779X.m13995a();
                if (iM13995a == 6) {
                    ((InterfaceC6251o) C21004i.m27763a(c20052b1, C21471o0.f69652i)).mo8555d(1);
                } else if (iM13995a == 5) {
                    ((InterfaceC6251o) C21004i.m27763a(c20052b1, C21471o0.f69652i)).mo8555d(2);
                } else if (iM13995a == 7) {
                    c20052b1.m26579x2().mo28178b();
                } else {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            default:
                int i13 = ReplayInAppFragment.f49762e;
                ReplayInAppFragment replayInAppFragment = (ReplayInAppFragment) obj;
                Context context = replayInAppFragment.getContext();
                replayInAppFragment.showAlertDialog(new C15412a(context != null ? context.getString(R.string.replay_asset_sharing_error_message) : null, null, new C3862Q(replayInAppFragment, 10)));
                return Unit.f64582a;
        }
    }
}
