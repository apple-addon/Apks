package p740l0;

import kotlin.Unit;
import p022B0.C0212c;
import p558b0.C9664b1;
import p723k0.C19631a;
import p723k0.C19635e;
import p769n0.EnumC20716c;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: l0.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20004E {

    /* JADX INFO: renamed from: a */
    public final C20085m1 f64648a;

    /* JADX INFO: renamed from: b */
    public int f64649b;

    /* JADX INFO: renamed from: c */
    public final C0212c<InterfaceC21233l<C19631a, Unit>> f64650c = new C0212c<>(0, new InterfaceC21233l[16]);

    public C20004E(C20085m1 c20085m1) {
        this.f64648a = c20085m1;
    }

    /* JADX INFO: renamed from: a */
    public final void m26541a() {
        this.f64649b++;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m26542b() {
        int i10 = this.f64649b - 1;
        this.f64649b = i10;
        if (i10 == 0) {
            C0212c<InterfaceC21233l<C19631a, Unit>> c0212c = this.f64650c;
            if (c0212c.f734c != 0) {
                C20085m1 c20085m1 = this.f64648a;
                C19635e c19635e = c20085m1.f64948a;
                C9664b1 c9664b1 = c20085m1.f64949b;
                EnumC20716c enumC20716c = EnumC20716c.MergeIfPossible;
                c19635e.f63351b.m26195a().m26636b();
                C19631a c19631a = c19635e.f63351b;
                InterfaceC21233l<C19631a, Unit>[] interfaceC21233lArr = c0212c.f732a;
                int i11 = c0212c.f734c;
                for (int i12 = 0; i12 < i11; i12++) {
                    interfaceC21233lArr[i12].invoke(c19631a);
                }
                c20085m1.m26633l(c19631a);
                C19635e.m26201a(c19635e, c9664b1, false, enumC20716c);
                c0212c.m408o();
            }
        }
        return this.f64649b > 0;
    }
}
