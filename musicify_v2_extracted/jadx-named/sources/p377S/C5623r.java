package p377S;

import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.library3.librarypin.C13017o;
import java.util.List;
import kotlin.Unit;
import p151H0.C1852h;
import p295O1.C4287a;
import p757m1.InterfaceC20485N0;
import p757m1.InterfaceC20508a0;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: S.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5623r implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19080a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f19081b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f19082c;

    public /* synthetic */ C5623r(LibraryComposeContentFragment libraryComposeContentFragment, List list, int i10) {
        this.f19081b = libraryComposeContentFragment;
        this.f19082c = list;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f19082c;
        Object obj4 = this.f19081b;
        switch (this.f19080a) {
            case 0:
                InterfaceC20485N0 interfaceC20485N0 = (InterfaceC20485N0) obj;
                C4287a c4287a = (C4287a) obj2;
                return ((InterfaceC20508a0) obj4).mo2983h(interfaceC20485N0, interfaceC20485N0.mo27036S(Unit.f64582a, new C1852h(-431986394, new C5629t((C1852h) obj3, new C5638w(interfaceC20485N0, c4287a.f14574a)), true)), c4287a.f14574a);
            default:
                ((Integer) obj2).getClass();
                int i10 = LibraryComposeContentFragment.f45610U;
                ((LibraryComposeContentFragment) obj4).m16651v1((List) obj3, (InterfaceC25604n) obj, C13017o.m16738m(1));
                return Unit.f64582a;
        }
    }

    public /* synthetic */ C5623r(InterfaceC20508a0 interfaceC20508a0, C1852h c1852h) {
        this.f19081b = interfaceC20508a0;
        this.f19082c = c1852h;
    }
}
