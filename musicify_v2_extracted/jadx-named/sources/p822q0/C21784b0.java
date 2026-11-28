package p822q0;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p151H0.C1852h;
import p151H0.C1853i;
import p389Sb.C6101n;
import p803oi.InterfaceC21237p;
import p920w0.C24130k4;
import p920w0.C24167p1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: q0.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C21784b0 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f70799a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f70800b;

    public /* synthetic */ C21784b0(C1852h c1852h, int i10) {
        this.f70799a = 1;
        this.f70800b = c1852h;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f70799a) {
            case 0:
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (interfaceC25604n.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    C21800g1.m28486a(((C21803h1) interfaceC25604n.mo31835y(C21806i1.f70900b)).f70890k, C1853i.m3073c(-1686273317, true, new C6101n((C1852h) this.f70800b, 3), interfaceC25604n), interfaceC25604n, 48);
                } else {
                    interfaceC25604n.mo31803I();
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                C24130k4.m30387a((C1852h) this.f70800b, (InterfaceC25604n) obj, C13017o.m16738m(55));
                break;
            default:
                try {
                    ((C24167p1) this.f70800b).m30419f((Long) obj, (Long) obj2);
                    break;
                } catch (IllegalArgumentException unused) {
                }
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C21784b0(Object obj, int i10) {
        this.f70799a = i10;
        this.f70800b = obj;
    }
}
