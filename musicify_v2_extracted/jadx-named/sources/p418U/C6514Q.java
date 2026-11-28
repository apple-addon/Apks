package p418U;

import bi.C10086y;
import p010Aa.C0095a;
import p294O0.InterfaceC4280i;
import p295O1.C4287a;
import p295O1.C4288b;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p786o1.InterfaceC20950B;
import p984z0.InterfaceC25516D1;

/* JADX INFO: renamed from: U.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6514Q extends InterfaceC4280i.c implements InterfaceC20950B {

    /* JADX INFO: renamed from: L */
    public float f21911L;

    /* JADX INFO: renamed from: M */
    public InterfaceC25516D1<Integer> f21912M;

    /* JADX INFO: renamed from: Q */
    public InterfaceC25516D1<Integer> f21913Q;

    public C6514Q() {
        throw null;
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: o */
    public final InterfaceC20510b0 mo2988o(InterfaceC20514d0 interfaceC20514d0, InterfaceC20506Z interfaceC20506Z, long j10) {
        InterfaceC25516D1<Integer> interfaceC25516D1 = this.f21912M;
        int iRound = (interfaceC25516D1 == null || interfaceC25516D1.getValue().intValue() == Integer.MAX_VALUE) ? Integer.MAX_VALUE : Math.round(interfaceC25516D1.getValue().floatValue() * this.f21911L);
        InterfaceC25516D1<Integer> interfaceC25516D2 = this.f21913Q;
        int iRound2 = (interfaceC25516D2 == null || interfaceC25516D2.getValue().intValue() == Integer.MAX_VALUE) ? Integer.MAX_VALUE : Math.round(interfaceC25516D2.getValue().floatValue() * this.f21911L);
        int iM6455j = iRound != Integer.MAX_VALUE ? iRound : C4287a.m6455j(j10);
        int iM6454i = iRound2 != Integer.MAX_VALUE ? iRound2 : C4287a.m6454i(j10);
        if (iRound == Integer.MAX_VALUE) {
            iRound = C4287a.m6453h(j10);
        }
        if (iRound2 == Integer.MAX_VALUE) {
            iRound2 = C4287a.m6452g(j10);
        }
        AbstractC20556y0 abstractC20556y0Mo27057z = interfaceC20506Z.mo27057z(C4288b.m6459a(iM6455j, iRound, iM6454i, iRound2));
        return interfaceC20514d0.mo9770G0(abstractC20556y0Mo27057z.f66670a, abstractC20556y0Mo27057z.f66671b, C10086y.f36820a, new C0095a(abstractC20556y0Mo27057z, 2));
    }
}
