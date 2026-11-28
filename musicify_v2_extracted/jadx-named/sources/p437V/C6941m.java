package p437V;

import kotlin.Unit;
import p066D0.C0732b;
import p151H0.C1852h;
import p298O4.C4391x;
import p457W.AbstractC7348r;
import p457W.C7363y0;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21239r;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: V.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6941m extends AbstractC7348r<C6937i> implements InterfaceC6912M {

    /* JADX INFO: renamed from: d */
    public static final C6940l f23442d = new C6940l();

    /* JADX INFO: renamed from: a */
    public final C6917S f23443a = new C6917S(this);

    /* JADX INFO: renamed from: b */
    public final C7363y0<C6937i> f23444b = new C7363y0<>();

    /* JADX INFO: renamed from: c */
    public boolean f23445c;

    public C6941m(InterfaceC21233l<? super InterfaceC6912M, Unit> interfaceC21233l) {
        interfaceC21233l.invoke(this);
    }

    @Override // p437V.InterfaceC6912M
    /* JADX INFO: renamed from: a */
    public final void mo9302a(Object obj, InterfaceC21233l interfaceC21233l, final C1852h c1852h) {
        this.f23444b.m9805a(1, new C6937i(obj != null ? new C0732b(obj, 2) : null, new C6938j(interfaceC21233l, 0), new C4391x(3), new C1852h(-291643851, new InterfaceC21239r() { // from class: V.k
            @Override // p803oi.InterfaceC21239r
            public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                InterfaceC6950v interfaceC6950v = (InterfaceC6950v) obj2;
                ((Integer) obj3).getClass();
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj4;
                int iIntValue = ((Integer) obj5).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= interfaceC25604n.mo31809O(interfaceC6950v) ? 4 : 2;
                }
                if (interfaceC25604n.mo31829s(iIntValue & 1, (iIntValue & 131) != 130)) {
                    c1852h.invoke(interfaceC6950v, interfaceC25604n, Integer.valueOf(iIntValue & 14));
                } else {
                    interfaceC25604n.mo31803I();
                }
                return Unit.f64582a;
            }
        }, true)));
        this.f23445c = true;
    }

    @Override // p437V.InterfaceC6912M
    /* JADX INFO: renamed from: h */
    public final void mo9303h(int i10, InterfaceC21233l interfaceC21233l, InterfaceC21237p interfaceC21237p, InterfaceC21233l interfaceC21233l2, C1852h c1852h) {
        this.f23444b.m9805a(i10, new C6937i(interfaceC21233l, interfaceC21237p == null ? f23442d : interfaceC21237p, interfaceC21233l2, c1852h));
        if (interfaceC21237p != null) {
            this.f23445c = true;
        }
    }

    @Override // p457W.AbstractC7348r
    /* JADX INFO: renamed from: i */
    public final C7363y0 mo8784i() {
        return this.f23444b;
    }
}
