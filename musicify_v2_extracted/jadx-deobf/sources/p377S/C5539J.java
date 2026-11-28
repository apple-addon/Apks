package p377S;

import bi.C10086y;
import p170I.C2150t0;
import p294O0.InterfaceC4280i;
import p295O1.C4287a;
import p295O1.C4288b;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p786o1.InterfaceC20950B;

/* JADX INFO: renamed from: S.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5539J extends InterfaceC4280i.c implements InterfaceC20950B {

    /* JADX INFO: renamed from: L */
    public EnumC5530G f18839L;

    /* JADX INFO: renamed from: M */
    public float f18840M;

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: o */
    public final InterfaceC20510b0 mo2988o(InterfaceC20514d0 interfaceC20514d0, InterfaceC20506Z interfaceC20506Z, long j10) {
        int iM6455j;
        int iM6453h;
        int iM6452g;
        int i10;
        if (!C4287a.m6449d(j10) || this.f18839L == EnumC5530G.Vertical) {
            iM6455j = C4287a.m6455j(j10);
            iM6453h = C4287a.m6453h(j10);
        } else {
            int iRound = Math.round(C4287a.m6453h(j10) * this.f18840M);
            int iM6455j2 = C4287a.m6455j(j10);
            iM6455j = C4287a.m6453h(j10);
            if (iRound < iM6455j2) {
                iRound = iM6455j2;
            }
            if (iRound <= iM6455j) {
                iM6455j = iRound;
            }
            iM6453h = iM6455j;
        }
        if (!C4287a.m6448c(j10) || this.f18839L == EnumC5530G.Horizontal) {
            int iM6454i = C4287a.m6454i(j10);
            int iM6452g2 = C4287a.m6452g(j10);
            iM6452g = iM6454i;
            i10 = iM6452g2;
        } else {
            int iRound2 = Math.round(C4287a.m6452g(j10) * this.f18840M);
            int iM6454i2 = C4287a.m6454i(j10);
            iM6452g = C4287a.m6452g(j10);
            if (iRound2 < iM6454i2) {
                iRound2 = iM6454i2;
            }
            if (iRound2 <= iM6452g) {
                iM6452g = iRound2;
            }
            i10 = iM6452g;
        }
        AbstractC20556y0 abstractC20556y0Mo27057z = interfaceC20506Z.mo27057z(C4288b.m6459a(iM6455j, iM6453h, iM6452g, i10));
        return interfaceC20514d0.mo9770G0(abstractC20556y0Mo27057z.f66670a, abstractC20556y0Mo27057z.f66671b, C10086y.f36820a, new C2150t0(abstractC20556y0Mo27057z, 1));
    }
}
