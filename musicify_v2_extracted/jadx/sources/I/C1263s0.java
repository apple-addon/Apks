package I;

import K2.InterfaceC1581i;
import T0.InterfaceC2347o;
import android.content.Context;
import androidx.lifecycle.CoroutineLiveData;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment;
import com.apple.android.music.replayinapp.ReplayInAppFragment;
import com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment;
import com.apple.android.music.search2.SearchLandingEpoxyController;
import com.apple.android.music.settings2.fragment.AccountSettingsFragment;
import com.apple.android.music.ui.modal.C4086a;
import kotlin.Unit;
import p033b9.AbstractC3088b;
import p291o1.C5567i;
import p312p1.C5675o0;

/* JADX INFO: renamed from: I.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1263s0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6855b;

    public /* synthetic */ C1263s0(Object obj, int i10) {
        this.f6854a = i10;
        this.f6855b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        boolean z10 = true;
        Object obj = this.f6855b;
        switch (this.f6854a) {
            case 0:
                ((C1253n) obj).f6807f = false;
                return Unit.f62964a;
            case 1:
                return CoroutineLiveData._init_$lambda$0((CoroutineLiveData) obj);
            case 2:
                int i10 = AbstractC3088b.f35476d;
                ((AbstractC3088b) obj).x1();
                return Unit.f62964a;
            case 3:
                int i11 = IcloudMemberInviteOptionsFragment.f43438f;
                ((IcloudMemberInviteOptionsFragment) obj).f43439e.setValue(Boolean.TRUE);
                return Unit.f62964a;
            case 4:
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                p445vi.l<Object>[] lVarArr = p202ja.C0.f60403a;
                return new p202ja.E0((InterfaceC1581i) p202ja.C0.f60404b.a((AppleMusicApplication) obj, p202ja.C0.f60403a[0]));
            case 5:
                com.apple.android.music.search.d dVar = SearchLandingFragment.l;
                SearchLandingFragment searchLandingFragment = (SearchLandingFragment) obj;
                return new SearchLandingEpoxyController(searchLandingFragment.getContext(), searchLandingFragment.t1(), (Ga.c) searchLandingFragment.f48843f.getValue());
            case 6:
                int i12 = AccountSettingsFragment.f49250U;
                ((AccountSettingsFragment) obj).s1().setSignOutDialogOpen(true);
                return Unit.f62964a;
            case 7:
                p233l0.b1 b1Var = (p233l0.b1) obj;
                int iA = b1Var.f63158X.a();
                if (iA == 6) {
                    ((InterfaceC2347o) C5567i.a(b1Var, C5675o0.f67967i)).d(1);
                } else if (iA == 5) {
                    ((InterfaceC2347o) C5567i.a(b1Var, C5675o0.f67967i)).d(2);
                } else if (iA == 7) {
                    b1Var.x2().b();
                } else {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            default:
                int i13 = ReplayInAppFragment.f48404e;
                ReplayInAppFragment replayInAppFragment = (ReplayInAppFragment) obj;
                Context context = replayInAppFragment.getContext();
                replayInAppFragment.showAlertDialog(new C4086a(context != null ? context.getString(R.string.replay_asset_sharing_error_message) : null, null, new N5.Q(replayInAppFragment, 10)));
                return Unit.f62964a;
        }
    }
}
