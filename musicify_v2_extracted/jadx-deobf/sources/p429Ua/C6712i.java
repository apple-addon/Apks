package p429Ua;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Pair;
import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p408Ta.C6421m;
import p731k8.C19782d0;
import p803oi.InterfaceC21237p;
import p920w0.C24167p1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Ua.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C6712i implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22724a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f22725b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f22726c;

    public /* synthetic */ C6712i(int i10, int i11, Object obj, Object obj2) {
        this.f22724a = i11;
        this.f22725b = obj;
        this.f22726c = obj2;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f22724a;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                C6677B.m9042c((Pair) this.f22725b, (C6421m) this.f22726c, interfaceC25604n, C13017o.m16738m(1));
                break;
            default:
                int iM16738m = C13017o.m16738m(1);
                C19782d0.m26304c((InterfaceC4280i) this.f22725b, (C24167p1) this.f22726c, interfaceC25604n, iM16738m);
                break;
        }
        return Unit.f64582a;
    }
}
