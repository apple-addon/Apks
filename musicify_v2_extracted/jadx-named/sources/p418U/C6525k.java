package p418U;

import kotlin.Unit;
import p066D0.C0732b;
import p108F.C1174A;
import p151H0.C1852h;
import p212K.C2996b0;
import p457W.AbstractC7348r;
import p457W.C7363y0;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p803oi.InterfaceC21239r;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: U.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6525k extends AbstractC7348r<C6522h> implements InterfaceC6502E {

    /* JADX INFO: renamed from: a */
    public final C7363y0<C6522h> f21942a = new C7363y0<>();

    /* JADX INFO: renamed from: b */
    public C1174A f21943b;

    public C6525k(InterfaceC21233l<? super InterfaceC6502E, Unit> interfaceC21233l) {
        interfaceC21233l.invoke(this);
    }

    @Override // p418U.InterfaceC6502E
    /* JADX INFO: renamed from: b */
    public final void mo8745b(int i10, InterfaceC21233l interfaceC21233l, InterfaceC21233l interfaceC21233l2, C1852h c1852h) {
        this.f21942a.m9805a(i10, new C6522h(interfaceC21233l, interfaceC21233l2, c1852h));
    }

    @Override // p418U.InterfaceC6502E
    /* JADX INFO: renamed from: e */
    public final void mo8746e(String str, final C1852h c1852h) {
        C1174A c1174a = this.f21943b;
        if (c1174a == null) {
            c1174a = new C1174A();
            this.f21943b = c1174a;
        }
        C7363y0<C6522h> c7363y0 = this.f21942a;
        c1174a.m1991e(c7363y0.f24968b);
        final int i10 = c7363y0.f24968b;
        mo8747g(str, null, new C1852h(-1588696110, new InterfaceC21238q() { // from class: U.j
            @Override // p803oi.InterfaceC21238q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                InterfaceC6518d interfaceC6518d = (InterfaceC6518d) obj;
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= interfaceC25604n.mo31809O(interfaceC6518d) ? 4 : 2;
                }
                if (interfaceC25604n.mo31829s(iIntValue & 1, (iIntValue & 19) != 18)) {
                    c1852h.invoke(interfaceC6518d, Integer.valueOf(i10), interfaceC25604n, Integer.valueOf(iIntValue & 14));
                } else {
                    interfaceC25604n.mo31803I();
                }
                return Unit.f64582a;
            }
        }, true));
    }

    @Override // p418U.InterfaceC6502E
    /* JADX INFO: renamed from: g */
    public final void mo8747g(Object obj, String str, final InterfaceC21238q interfaceC21238q) {
        this.f21942a.m9805a(1, new C6522h(obj != null ? new C0732b(obj, 2) : null, new C2996b0(str, 2), new C1852h(-857469575, new InterfaceC21239r() { // from class: U.i
            @Override // p803oi.InterfaceC21239r
            public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                InterfaceC6518d interfaceC6518d = (InterfaceC6518d) obj2;
                ((Integer) obj3).intValue();
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj4;
                int iIntValue = ((Integer) obj5).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= interfaceC25604n.mo31809O(interfaceC6518d) ? 4 : 2;
                }
                if (interfaceC25604n.mo31829s(iIntValue & 1, (iIntValue & 131) != 130)) {
                    interfaceC21238q.invoke(interfaceC6518d, interfaceC25604n, Integer.valueOf(iIntValue & 14));
                } else {
                    interfaceC25604n.mo31803I();
                }
                return Unit.f64582a;
            }
        }, true)));
    }

    @Override // p457W.AbstractC7348r
    /* JADX INFO: renamed from: i */
    public final C7363y0 mo8784i() {
        return this.f21942a;
    }
}
