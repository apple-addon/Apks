package F7;

import I.E0;
import K.C1545l0;
import W.L;
import androidx.fragment.app.ActivityC2871t;
import androidx.lifecycle.U;
import androidx.lifecycle.g0;
import androidx.work.Worker;
import com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel;
import com.apple.android.music.connect.fragments.ReportConcernFragment;
import com.apple.android.music.replayinapp.ReplayInAppFragment;
import com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment;
import com.apple.android.music.social.fragments.SocialProfileFragment;
import com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface;
import com.apple.android.music.utils.J0;
import com.apple.android.music.viewmodel.SocialBadgingViewModel;
import kotlin.Unit;
import p233l0.b1;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: F7.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1127f implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3997b;

    public /* synthetic */ C1127f(Object obj, int i10) {
        this.f3996a = i10;
        this.f3997b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f3997b;
        switch (this.f3996a) {
            case 0:
                return BaseCollectionViewModel.nowPlaying_delegate$lambda$0((BaseCollectionViewModel) obj);
            case 1:
                return ((Worker) obj).doWork();
            case 2:
                return (L) ((p308oi.a) ((InterfaceC7000t0) obj).getValue()).invoke();
            case 3:
                return U.c((g0) obj);
            case 4:
                return new p035bb.i(((com.apple.android.music.social.lightidentity.a) obj).getArguments());
            case 5:
                p044bk.f fVar = (p044bk.f) obj;
                p088dk.f fVarC = p088dk.h.c("kotlinx.serialization.Polymorphic", dk.c.a.f56950a, new p088dk.e[0], new E0(fVar, 2));
                p445vi.d<T> context = fVar.f36347a;
                kotlin.jvm.internal.l.g(context, "context");
                return new p088dk.b(fVarC, context);
            case 6:
                ((p308oi.a) obj).invoke();
                return Unit.f62964a;
            case 7:
                U.L l = (U.L) obj;
                return Boolean.valueOf(l.h() > 0 || l.i() > 0);
            case 8:
                int i10 = ReportConcernFragment.f42932c;
                ((ReportConcernFragment) obj).finish();
                return Unit.f62964a;
            case 9:
                int i11 = Search2LibraryFragment.f48885o0;
                Search2LibraryFragment search2LibraryFragment = (Search2LibraryFragment) obj;
                ActivityC2871t activity = search2LibraryFragment.getActivity();
                search2LibraryFragment.getParentFragment();
                return new p184ic.a(activity);
            case 10:
                int i12 = SocialProfileFragment.f50066g;
                SocialProfileFragment socialProfileFragment = (SocialProfileFragment) obj;
                socialProfileFragment.f50069c.setValue(Boolean.FALSE);
                socialProfileFragment.startActivityOrFragment(J0.e(socialProfileFragment.requireActivity(), "subscriptionoffers", "offers", null, "socialUpsell", null), 0);
                return Unit.f62964a;
            case 11:
                return SocialBadgingViewModel.mSocialBadgingResult_delegate$lambda$3((SocialBadgingViewModel) obj);
            case 12:
                b1 b1Var = (b1) obj;
                if (b1Var.w2()) {
                    b1Var.x2().a();
                } else {
                    C1545l0 c1545l0 = b1Var.f63163c0;
                    if (c1545l0.f14366H) {
                        c1545l0.f9735X.v(7);
                    }
                }
                return Boolean.TRUE;
            case 13:
                return (DeviceStoreInterface) ((p243lb.b) obj).f64300g.getValue();
            default:
                int i13 = ReplayInAppFragment.f48404e;
                ((ReplayInAppFragment) obj).t1().reload();
                return Unit.f62964a;
        }
    }
}
