package p377S;

import bi.C10086y;
import com.google.android.exoplayer2.util.Log;
import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p295O1.C4287a;
import p295O1.C4288b;
import p295O1.C4296j;
import p295O1.C4298l;
import p295O1.EnumC4300n;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p786o1.InterfaceC20950B;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p902ui.C23539j;

/* JADX INFO: renamed from: S.I1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5538I1 extends InterfaceC4280i.c implements InterfaceC20950B {

    /* JADX INFO: renamed from: L */
    public EnumC5530G f18836L;

    /* JADX INFO: renamed from: M */
    public boolean f18837M;

    /* JADX INFO: renamed from: Q */
    public InterfaceC21237p<? super C4298l, ? super EnumC4300n, C4296j> f18838Q;

    public C5538I1() {
        throw null;
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: o */
    public final InterfaceC20510b0 mo2988o(final InterfaceC20514d0 interfaceC20514d0, InterfaceC20506Z interfaceC20506Z, long j10) {
        EnumC5530G enumC5530G = this.f18836L;
        EnumC5530G enumC5530G2 = EnumC5530G.Vertical;
        int iM6455j = enumC5530G != enumC5530G2 ? 0 : C4287a.m6455j(j10);
        EnumC5530G enumC5530G3 = this.f18836L;
        EnumC5530G enumC5530G4 = EnumC5530G.Horizontal;
        int iM6454i = enumC5530G3 == enumC5530G4 ? C4287a.m6454i(j10) : 0;
        EnumC5530G enumC5530G5 = this.f18836L;
        int iM6452g = Log.LOG_LEVEL_OFF;
        int iM6453h = (enumC5530G5 == enumC5530G2 || !this.f18837M) ? C4287a.m6453h(j10) : Integer.MAX_VALUE;
        if (this.f18836L == enumC5530G4 || !this.f18837M) {
            iM6452g = C4287a.m6452g(j10);
        }
        final AbstractC20556y0 abstractC20556y0Mo27057z = interfaceC20506Z.mo27057z(C4288b.m6459a(iM6455j, iM6453h, iM6454i, iM6452g));
        final int iM29860h = C23539j.m29860h(abstractC20556y0Mo27057z.f66670a, C4287a.m6455j(j10), C4287a.m6453h(j10));
        final int iM29860h2 = C23539j.m29860h(abstractC20556y0Mo27057z.f66671b, C4287a.m6454i(j10), C4287a.m6452g(j10));
        return interfaceC20514d0.mo9770G0(iM29860h, iM29860h2, C10086y.f36820a, new InterfaceC21233l() { // from class: S.H1
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) {
                InterfaceC21237p<? super C4298l, ? super EnumC4300n, C4296j> interfaceC21237p = this.f18827a.f18838Q;
                AbstractC20556y0 abstractC20556y0 = abstractC20556y0Mo27057z;
                AbstractC20556y0.a.m27087j((AbstractC20556y0.a) obj, abstractC20556y0, interfaceC21237p.invoke(new C4298l((((long) (iM29860h - abstractC20556y0.f66670a)) << 32) | (((long) (iM29860h2 - abstractC20556y0.f66671b)) & 4294967295L)), interfaceC20514d0.getLayoutDirection()).f14583a);
                return Unit.f64582a;
            }
        });
    }
}
