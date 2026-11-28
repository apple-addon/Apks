package bb;

import com.apple.android.music.R;
import com.apple.android.music.player2.EnumC13977m;
import com.apple.android.music.player2.FullScreenVideoViewModel;
import com.apple.android.music.profiles.CuratorViewModel;
import com.apple.android.music.social.fragments.SocialProfileFragment;
import com.apple.android.music.social.lightidentity.C15221a;
import com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface;
import kotlin.Unit;
import la.C20227d;
import lb.C20307b;
import p170I.C2046C0;
import p295O1.C4298l;
import p419U0.C6543c;
import p756m0.C20437f;
import p756m0.C20440i;
import p756m0.C20448q;
import p803oi.InterfaceC21222a;
import p829q8.AbstractC22462i7;

/* JADX INFO: renamed from: bb.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C9908b implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36142a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f36143b;

    public /* synthetic */ C9908b(Object obj, int i10) {
        this.f36142a = i10;
        this.f36143b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f36143b;
        switch (this.f36142a) {
            case 0:
                AbstractC22462i7 abstractC22462i7 = ((C15221a) obj).f51660b;
                if (abstractC22462i7 != null) {
                    abstractC22462i7.mo28930o0(null);
                }
                return Unit.f64582a;
            case 1:
                FullScreenVideoViewModel fullScreenVideoViewModel = (FullScreenVideoViewModel) obj;
                fullScreenVideoViewModel.setBottomSheetMenuId(EnumC13977m.OVERFLOW.getId());
                fullScreenVideoViewModel.setShowBottomSheet(true);
                return Unit.f64582a;
            case 2:
                return CuratorViewModel.fetchAppleCuratorGrouping$lambda$3((String) obj);
            case 3:
                int i10 = SocialProfileFragment.f51437g;
                ((SocialProfileFragment) obj).m19144v1(false);
                return Unit.f64582a;
            case 4:
                ((C20227d) obj).f65538m.invoke(Integer.valueOf(R.id.action_overflow));
                return Unit.f64582a;
            case 5:
                return (CookieStoreInterface) ((C20307b) obj).f65940f.getValue();
            case 6:
                C20440i c20440i = (C20440i) obj;
                return (c20440i.f66355V || ((C20448q.a) c20440i.f66353T.f66405r.getValue()) == C20448q.a.Touch) ? new C6543c(C20437f.m26954a(c20440i.f66352Q, c20440i.f66353T, c20440i.f66354U, ((C4298l) c20440i.f66356W.getValue()).f14589a)) : new C6543c(9205357640488583168L);
            case 7:
                ((InterfaceC21222a) obj).invoke();
                return Boolean.TRUE;
            default:
                return Boolean.valueOf(((Number) ((C2046C0.d) obj).f6649h.getValue()).floatValue() > 0.0f);
        }
    }
}
