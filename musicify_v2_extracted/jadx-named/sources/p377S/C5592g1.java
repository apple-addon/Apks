package p377S;

import bi.C10086y;
import p294O0.InterfaceC4280i;
import p295O1.C4287a;
import p295O1.C4288b;
import p361R4.C5013j;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p757m1.InterfaceC20547u;
import p757m1.InterfaceC20549v;
import p786o1.AbstractC20970L;
import p786o1.InterfaceC20950B;

/* JADX INFO: renamed from: S.g1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5592g1 extends InterfaceC4280i.c implements InterfaceC20950B {

    /* JADX INFO: renamed from: L */
    public float f19011L;

    /* JADX INFO: renamed from: M */
    public float f19012M;

    /* JADX INFO: renamed from: Q */
    public float f19013Q;

    /* JADX INFO: renamed from: T */
    public float f19014T;

    /* JADX INFO: renamed from: U */
    public boolean f19015U;

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: h */
    public final int mo3007h(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        long jM8218r2 = m8218r2(abstractC20970L);
        if (C4287a.m6451f(jM8218r2)) {
            return C4287a.m6453h(jM8218r2);
        }
        if (!this.f19015U) {
            i10 = C4288b.m6464f(i10, jM8218r2);
        }
        return C4288b.m6465g(interfaceC20547u.mo27068v(i10), jM8218r2);
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: k */
    public final int mo3008k(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        long jM8218r2 = m8218r2(abstractC20970L);
        if (C4287a.m6450e(jM8218r2)) {
            return C4287a.m6452g(jM8218r2);
        }
        if (!this.f19015U) {
            i10 = C4288b.m6465g(i10, jM8218r2);
        }
        return C4288b.m6464f(interfaceC20547u.mo27067o(i10), jM8218r2);
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: n */
    public final int mo3009n(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        long jM8218r2 = m8218r2(abstractC20970L);
        if (C4287a.m6450e(jM8218r2)) {
            return C4287a.m6452g(jM8218r2);
        }
        if (!this.f19015U) {
            i10 = C4288b.m6465g(i10, jM8218r2);
        }
        return C4288b.m6464f(interfaceC20547u.mo27066f(i10), jM8218r2);
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: o */
    public final InterfaceC20510b0 mo2988o(InterfaceC20514d0 interfaceC20514d0, InterfaceC20506Z interfaceC20506Z, long j10) {
        int iM6455j;
        int iM6453h;
        int iM6454i;
        int iM6452g;
        long jM6459a;
        long jM8218r2 = m8218r2(interfaceC20514d0);
        if (this.f19015U) {
            jM6459a = C4288b.m6463e(j10, jM8218r2);
        } else {
            if (Float.isNaN(this.f19011L)) {
                iM6455j = C4287a.m6455j(j10);
                int iM6453h2 = C4287a.m6453h(jM8218r2);
                if (iM6455j > iM6453h2) {
                    iM6455j = iM6453h2;
                }
            } else {
                iM6455j = C4287a.m6455j(jM8218r2);
            }
            if (Float.isNaN(this.f19013Q)) {
                iM6453h = C4287a.m6453h(j10);
                int iM6455j2 = C4287a.m6455j(jM8218r2);
                if (iM6453h < iM6455j2) {
                    iM6453h = iM6455j2;
                }
            } else {
                iM6453h = C4287a.m6453h(jM8218r2);
            }
            if (Float.isNaN(this.f19012M)) {
                iM6454i = C4287a.m6454i(j10);
                int iM6452g2 = C4287a.m6452g(jM8218r2);
                if (iM6454i > iM6452g2) {
                    iM6454i = iM6452g2;
                }
            } else {
                iM6454i = C4287a.m6454i(jM8218r2);
            }
            if (Float.isNaN(this.f19014T)) {
                iM6452g = C4287a.m6452g(j10);
                int iM6454i2 = C4287a.m6454i(jM8218r2);
                if (iM6452g < iM6454i2) {
                    iM6452g = iM6454i2;
                }
            } else {
                iM6452g = C4287a.m6452g(jM8218r2);
            }
            jM6459a = C4288b.m6459a(iM6455j, iM6453h, iM6454i, iM6452g);
        }
        AbstractC20556y0 abstractC20556y0Mo27057z = interfaceC20506Z.mo27057z(jM6459a);
        return interfaceC20514d0.mo9770G0(abstractC20556y0Mo27057z.f66670a, abstractC20556y0Mo27057z.f66671b, C10086y.f36820a, new C5013j(abstractC20556y0Mo27057z, 1));
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX INFO: renamed from: r2 */
    public final long m8218r2(InterfaceC20549v interfaceC20549v) {
        int iMo6324x0;
        int iMo6324x1;
        int iMo6324x2;
        int i10 = 0;
        if (Float.isNaN(this.f19013Q)) {
            iMo6324x0 = Integer.MAX_VALUE;
        } else {
            iMo6324x0 = interfaceC20549v.mo6324x0(this.f19013Q);
            if (iMo6324x0 < 0) {
                iMo6324x0 = 0;
            }
        }
        if (Float.isNaN(this.f19014T)) {
            iMo6324x1 = Integer.MAX_VALUE;
        } else {
            iMo6324x1 = interfaceC20549v.mo6324x0(this.f19014T);
            if (iMo6324x1 < 0) {
                iMo6324x1 = 0;
            }
        }
        if (Float.isNaN(this.f19011L)) {
            iMo6324x2 = 0;
        } else {
            iMo6324x2 = interfaceC20549v.mo6324x0(this.f19011L);
            if (iMo6324x2 < 0) {
                iMo6324x2 = 0;
            }
            if (iMo6324x2 > iMo6324x0) {
                iMo6324x2 = iMo6324x0;
            }
            if (iMo6324x2 == Integer.MAX_VALUE) {
                iMo6324x2 = 0;
            }
        }
        if (!Float.isNaN(this.f19012M)) {
            int iMo6324x3 = interfaceC20549v.mo6324x0(this.f19012M);
            if (iMo6324x3 < 0) {
                iMo6324x3 = 0;
            }
            if (iMo6324x3 > iMo6324x1) {
                iMo6324x3 = iMo6324x1;
            }
            if (iMo6324x3 != Integer.MAX_VALUE) {
                i10 = iMo6324x3;
            }
        }
        return C4288b.m6459a(iMo6324x2, iMo6324x0, i10, iMo6324x1);
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: s */
    public final int mo3010s(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        long jM8218r2 = m8218r2(abstractC20970L);
        if (C4287a.m6451f(jM8218r2)) {
            return C4287a.m6453h(jM8218r2);
        }
        if (!this.f19015U) {
            i10 = C4288b.m6464f(i10, jM8218r2);
        }
        return C4288b.m6465g(interfaceC20547u.mo27069x(i10), jM8218r2);
    }
}
