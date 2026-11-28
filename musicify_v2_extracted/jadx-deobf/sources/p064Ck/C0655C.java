package p064Ck;

import com.apple.android.music.library2.InterfaceC12784J;
import com.apple.android.music.settings2.fragment.DownloadedMusicFragment;
import com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment;
import fk.C18540b0;
import fk.C18542c0;
import fk.InterfaceC18513C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p089E1.C0953M;
import p212K.AbstractC2998c;
import p212K.C2950E0;
import p212K.InterfaceC2944B0;
import p212K.InterfaceC2958I0;
import p298O4.C4348E;
import p347Qb.C4777a;
import p356R.C4907d;
import p569bk.InterfaceC10091c;
import p786o1.C21004i;
import p786o1.InterfaceC21006j;
import p803oi.InterfaceC21222a;
import p941x0.C24841v;
import p984z0.C25512C0;

/* JADX INFO: renamed from: Ck.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C0655C implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2199a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2200b;

    public /* synthetic */ C0655C(Object obj, int i10) {
        this.f2199a = i10;
        this.f2200b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        InterfaceC21006j interfaceC21006j;
        InterfaceC10091c<?>[] interfaceC10091cArrChildSerializers;
        Object obj = this.f2200b;
        switch (this.f2199a) {
            case 0:
                return Boolean.valueOf(((C0663K) obj).f2226k.getValue() != 0);
            case 1:
                AbstractC2998c abstractC2998c = (AbstractC2998c) obj;
                InterfaceC2944B0 interfaceC2944B0 = (InterfaceC2944B0) C21004i.m27763a(abstractC2998c, C2950E0.f9550a);
                if (!(interfaceC2944B0 instanceof InterfaceC2958I0)) {
                    C4907d.m7139a("clickable only supports IndicationNodeFactory instances provided to LocalIndication, but Indication was provided instead. Either migrate the Indication implementation to implement IndicationNodeFactory, or use the other clickable overload that takes an Indication parameter, and explicitly pass LocalIndication.current there. The Indication instance provided here was: " + interfaceC2944B0);
                }
                InterfaceC2958I0 interfaceC2958I0 = abstractC2998c.f9703a0;
                InterfaceC2958I0 interfaceC2958I1 = (InterfaceC2958I0) interfaceC2944B0;
                abstractC2998c.f9703a0 = interfaceC2958I1;
                if (interfaceC2958I0 != null && !C19981l.m26521c(interfaceC2958I1, interfaceC2958I0) && ((interfaceC21006j = abstractC2998c.f9705c0) != null || !abstractC2998c.f9712j0)) {
                    if (interfaceC21006j != null) {
                        abstractC2998c.m27775s2(interfaceC21006j);
                    }
                    abstractC2998c.f9705c0 = null;
                    abstractC2998c.m4823B2();
                }
                return Unit.f64582a;
            case 2:
                ((C0657E) obj).invoke();
                return Unit.f64582a;
            case 3:
                String uriPattern = (String) obj;
                C19981l.m26525g(uriPattern, "uriPattern");
                return new C4348E(uriPattern, null, null);
            case 4:
                InterfaceC12784J.a aVar = InterfaceC12784J.f45292t;
                if (C0001b.m7g()) {
                    C4777a.f15977a.getClass();
                    if (C4777a.m7056j()) {
                        ((InterfaceC12784J) obj).m16540B0();
                    }
                }
                return Unit.f64582a;
            case 5:
                int i10 = DownloadedMusicFragment.f50731b;
                ((DownloadedMusicFragment) obj).m18998s1().setEditMode(true);
                return Unit.f64582a;
            case 6:
                C0953M.m1666g((FollowFriendsStepFragment) obj).m6721f();
                return Unit.f64582a;
            case 7:
                InterfaceC18513C<?> interfaceC18513C = ((C18540b0) obj).f59848b;
                return (interfaceC18513C == null || (interfaceC10091cArrChildSerializers = interfaceC18513C.childSerializers()) == null) ? C18542c0.f59859a : interfaceC10091cArrChildSerializers;
            default:
                C24841v c24841v = (C24841v) obj;
                T value = c24841v.f84567l.getValue();
                if (value != 0) {
                    return value;
                }
                float fMo31756a = c24841v.f84565j.mo31756a();
                boolean zIsNaN = Float.isNaN(fMo31756a);
                C25512C0 c25512c0 = c24841v.f84562g;
                return !zIsNaN ? c24841v.m30889c(fMo31756a, 0.0f, c25512c0.getValue()) : c25512c0.getValue();
        }
    }
}
