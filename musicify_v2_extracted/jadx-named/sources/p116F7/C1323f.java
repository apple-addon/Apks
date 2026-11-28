package p116F7;

import androidx.fragment.app.ActivityC9033t;
import androidx.lifecycle.C9150U;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.work.Worker;
import bb.C9915i;
import com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel;
import com.apple.android.music.connect.fragments.ReportConcernFragment;
import com.apple.android.music.replayinapp.ReplayInAppFragment;
import com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment;
import com.apple.android.music.social.fragments.SocialProfileFragment;
import com.apple.android.music.social.lightidentity.C15221a;
import com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface;
import com.apple.android.music.utils.C15502J0;
import com.apple.android.music.viewmodel.SocialBadgingViewModel;
import dk.AbstractC18175c;
import dk.C18174b;
import dk.C18178f;
import dk.C18180h;
import dk.InterfaceC18177e;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import lb.C20307b;
import p170I.C2050E0;
import p212K.C3026l0;
import p418U.C6509L;
import p457W.InterfaceC7298L;
import p569bk.C10094f;
import p694ic.C19137a;
import p740l0.C20052b1;
import p803oi.InterfaceC21222a;
import p984z0.InterfaceC25623t0;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: F7.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1323f implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4009a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f4010b;

    public /* synthetic */ C1323f(Object obj, int i10) {
        this.f4009a = i10;
        this.f4010b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f4010b;
        switch (this.f4009a) {
            case 0:
                return BaseCollectionViewModel.nowPlaying_delegate$lambda$0((BaseCollectionViewModel) obj);
            case 1:
                return ((Worker) obj).doWork();
            case 2:
                return (InterfaceC7298L) ((InterfaceC21222a) ((InterfaceC25623t0) obj).getValue()).invoke();
            case 3:
                return C9150U.m12799c((InterfaceC9169g0) obj);
            case 4:
                return new C9915i(((C15221a) obj).getArguments());
            case 5:
                C10094f c10094f = (C10094f) obj;
                C18178f c18178fM24206c = C18180h.m24206c("kotlinx.serialization.Polymorphic", AbstractC18175c.a.f58461a, new InterfaceC18177e[0], new C2050E0(c10094f, 2));
                InterfaceC23815d<T> context = c10094f.f36911a;
                C19981l.m26525g(context, "context");
                return new C18174b(c18178fM24206c, context);
            case 6:
                ((InterfaceC21222a) obj).invoke();
                return Unit.f64582a;
            case 7:
                C6509L c6509l = (C6509L) obj;
                return Boolean.valueOf(c6509l.m8757h() > 0 || c6509l.m8758i() > 0);
            case 8:
                int i10 = ReportConcernFragment.f44140c;
                ((ReportConcernFragment) obj).finish();
                return Unit.f64582a;
            case 9:
                int i11 = Search2LibraryFragment.f50250o0;
                Search2LibraryFragment search2LibraryFragment = (Search2LibraryFragment) obj;
                ActivityC9033t activity = search2LibraryFragment.getActivity();
                search2LibraryFragment.getParentFragment();
                return new C19137a(activity);
            case 10:
                int i12 = SocialProfileFragment.f51437g;
                SocialProfileFragment socialProfileFragment = (SocialProfileFragment) obj;
                socialProfileFragment.f51440c.setValue(Boolean.FALSE);
                socialProfileFragment.startActivityOrFragment(C15502J0.m19361e(socialProfileFragment.requireActivity(), "subscriptionoffers", "offers", null, "socialUpsell", null), 0);
                return Unit.f64582a;
            case 11:
                return SocialBadgingViewModel.mSocialBadgingResult_delegate$lambda$3((SocialBadgingViewModel) obj);
            case 12:
                C20052b1 c20052b1 = (C20052b1) obj;
                if (c20052b1.m26578w2()) {
                    c20052b1.m26579x2().mo28177a();
                } else {
                    C3026l0 c3026l0 = c20052b1.f64784c0;
                    if (c3026l0.f14548H) {
                        c3026l0.f9847X.mo8508v(7);
                    }
                }
                return Boolean.TRUE;
            case 13:
                return (DeviceStoreInterface) ((C20307b) obj).f65941g.getValue();
            default:
                int i13 = ReplayInAppFragment.f49762e;
                ((ReplayInAppFragment) obj).m18798t1().reload();
                return Unit.f64582a;
        }
    }
}
