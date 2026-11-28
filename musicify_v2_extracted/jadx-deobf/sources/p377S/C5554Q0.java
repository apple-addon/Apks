package p377S;

import bi.C10086y;
import p294O0.InterfaceC4280i;
import p295O1.C4288b;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p786o1.InterfaceC20950B;

/* JADX INFO: renamed from: S.Q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5554Q0 extends InterfaceC4280i.c implements InterfaceC20950B {

    /* JADX INFO: renamed from: L */
    public float f18895L;

    /* JADX INFO: renamed from: M */
    public float f18896M;

    /* JADX INFO: renamed from: Q */
    public float f18897Q;

    /* JADX INFO: renamed from: T */
    public float f18898T;

    /* JADX INFO: renamed from: U */
    public boolean f18899U;

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: o */
    public final InterfaceC20510b0 mo2988o(InterfaceC20514d0 interfaceC20514d0, InterfaceC20506Z interfaceC20506Z, long j10) {
        int iMo6324x0 = interfaceC20514d0.mo6324x0(this.f18897Q) + interfaceC20514d0.mo6324x0(this.f18895L);
        int iMo6324x1 = interfaceC20514d0.mo6324x0(this.f18898T) + interfaceC20514d0.mo6324x0(this.f18896M);
        AbstractC20556y0 abstractC20556y0Mo27057z = interfaceC20506Z.mo27057z(C4288b.m6467i(-iMo6324x0, -iMo6324x1, j10));
        return interfaceC20514d0.mo9770G0(C4288b.m6465g(abstractC20556y0Mo27057z.f66670a + iMo6324x0, j10), C4288b.m6464f(abstractC20556y0Mo27057z.f66671b + iMo6324x1, j10), C10086y.f36820a, new C5552P0(this, 0, abstractC20556y0Mo27057z));
    }
}
