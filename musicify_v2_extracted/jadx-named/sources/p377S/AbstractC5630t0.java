package p377S;

import bi.C10086y;
import p294O0.InterfaceC4280i;
import p295O1.C4288b;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p757m1.InterfaceC20547u;
import p786o1.AbstractC20970L;
import p786o1.InterfaceC20950B;

/* JADX INFO: renamed from: S.t0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5630t0 extends InterfaceC4280i.c implements InterfaceC20950B {
    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: h */
    public int mo3007h(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        return interfaceC20547u.mo27068v(i10);
    }

    /* JADX INFO: renamed from: k */
    public int mo3008k(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        return interfaceC20547u.mo27067o(i10);
    }

    /* JADX INFO: renamed from: n */
    public int mo3009n(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        return interfaceC20547u.mo27066f(i10);
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: o */
    public final InterfaceC20510b0 mo2988o(InterfaceC20514d0 interfaceC20514d0, InterfaceC20506Z interfaceC20506Z, long j10) {
        long jMo8227r2 = mo8227r2(interfaceC20506Z, j10);
        if (mo8228s2()) {
            jMo8227r2 = C4288b.m6463e(j10, jMo8227r2);
        }
        AbstractC20556y0 abstractC20556y0Mo27057z = interfaceC20506Z.mo27057z(jMo8227r2);
        return interfaceC20514d0.mo9770G0(abstractC20556y0Mo27057z.f66670a, abstractC20556y0Mo27057z.f66671b, C10086y.f36820a, new C5627s0(0, abstractC20556y0Mo27057z));
    }

    /* JADX INFO: renamed from: r2 */
    public abstract long mo8227r2(InterfaceC20506Z interfaceC20506Z, long j10);

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: s */
    public int mo3010s(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        return interfaceC20547u.mo27069x(i10);
    }

    /* JADX INFO: renamed from: s2 */
    public abstract boolean mo8228s2();
}
