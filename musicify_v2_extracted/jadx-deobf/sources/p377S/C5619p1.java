package p377S;

import bi.C10086y;
import p294O0.InterfaceC4280i;
import p295O1.C4287a;
import p295O1.C4288b;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p757m1.InterfaceC20547u;
import p786o1.AbstractC20970L;
import p786o1.InterfaceC20950B;

/* JADX INFO: renamed from: S.p1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5619p1 extends InterfaceC4280i.c implements InterfaceC20950B {

    /* JADX INFO: renamed from: L */
    public float f19075L;

    /* JADX INFO: renamed from: M */
    public float f19076M;

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: h */
    public final int mo3007h(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        int iMo27068v = interfaceC20547u.mo27068v(i10);
        int iMo6324x0 = !Float.isNaN(this.f19075L) ? abstractC20970L.mo6324x0(this.f19075L) : 0;
        return iMo27068v < iMo6324x0 ? iMo6324x0 : iMo27068v;
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: k */
    public final int mo3008k(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        int iMo27067o = interfaceC20547u.mo27067o(i10);
        int iMo6324x0 = !Float.isNaN(this.f19076M) ? abstractC20970L.mo6324x0(this.f19076M) : 0;
        return iMo27067o < iMo6324x0 ? iMo6324x0 : iMo27067o;
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: n */
    public final int mo3009n(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        int iMo27066f = interfaceC20547u.mo27066f(i10);
        int iMo6324x0 = !Float.isNaN(this.f19076M) ? abstractC20970L.mo6324x0(this.f19076M) : 0;
        return iMo27066f < iMo6324x0 ? iMo6324x0 : iMo27066f;
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: o */
    public final InterfaceC20510b0 mo2988o(InterfaceC20514d0 interfaceC20514d0, InterfaceC20506Z interfaceC20506Z, long j10) {
        int iM6455j;
        int iM6454i;
        if (Float.isNaN(this.f19075L) || C4287a.m6455j(j10) != 0) {
            iM6455j = C4287a.m6455j(j10);
        } else {
            int iMo6324x0 = interfaceC20514d0.mo6324x0(this.f19075L);
            iM6455j = C4287a.m6453h(j10);
            if (iMo6324x0 < 0) {
                iMo6324x0 = 0;
            }
            if (iMo6324x0 <= iM6455j) {
                iM6455j = iMo6324x0;
            }
        }
        int iM6453h = C4287a.m6453h(j10);
        if (Float.isNaN(this.f19076M) || C4287a.m6454i(j10) != 0) {
            iM6454i = C4287a.m6454i(j10);
        } else {
            int iMo6324x1 = interfaceC20514d0.mo6324x0(this.f19076M);
            iM6454i = C4287a.m6452g(j10);
            int i10 = iMo6324x1 >= 0 ? iMo6324x1 : 0;
            if (i10 <= iM6454i) {
                iM6454i = i10;
            }
        }
        AbstractC20556y0 abstractC20556y0Mo27057z = interfaceC20506Z.mo27057z(C4288b.m6459a(iM6455j, iM6453h, iM6454i, C4287a.m6452g(j10)));
        return interfaceC20514d0.mo9770G0(abstractC20556y0Mo27057z.f66670a, abstractC20556y0Mo27057z.f66671b, C10086y.f36820a, new C5616o1(abstractC20556y0Mo27057z, 0));
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: s */
    public final int mo3010s(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        int iMo27069x = interfaceC20547u.mo27069x(i10);
        int iMo6324x0 = !Float.isNaN(this.f19075L) ? abstractC20970L.mo6324x0(this.f19075L) : 0;
        return iMo27069x < iMo6324x0 ? iMo6324x0 : iMo27069x;
    }
}
