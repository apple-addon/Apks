package p389Sb;

import com.apple.android.music.concerts.ConcertHubLocationPickerFragment;
import com.apple.android.music.library3.librarypin.C13017o;
import java.io.Serializable;
import java.util.List;
import kotlin.Unit;
import p710j8.C19329C;
import p731k8.C19803i1;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.w2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C6167w2 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20791a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21233l f20792b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f20793c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Serializable f20794d;

    public /* synthetic */ C6167w2(List list, Serializable serializable, InterfaceC21233l interfaceC21233l, int i10) {
        this.f20793c = list;
        this.f20794d = serializable;
        this.f20792b = interfaceC21233l;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f20791a;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                int iM16738m = C13017o.m16738m(1);
                C6174x2.m8451a((List) this.f20793c, this.f20794d, this.f20792b, interfaceC25604n, iM16738m);
                break;
            default:
                int iM16738m2 = C13017o.m16738m(1);
                C19803i1.m26311c(this.f20792b, (C19329C) this.f20793c, (ConcertHubLocationPickerFragment.C12211c) this.f20794d, interfaceC25604n, iM16738m2);
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C6167w2(InterfaceC21233l interfaceC21233l, C19329C c19329c, ConcertHubLocationPickerFragment.C12211c c12211c, int i10) {
        this.f20792b = interfaceC21233l;
        this.f20793c = c19329c;
        this.f20794d = c12211c;
    }
}
