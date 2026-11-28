package p503Y5;

import bi.C10086y;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p111F2.C1236a;
import p194J2.C2443a;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4287a;
import p295O1.C4288b;
import p419U0.C6546f;
import p438V0.C7018z;
import p478X0.C7564a;
import p708j6.C19318d;
import p757m1.AbstractC20556y0;
import p757m1.C20475I0;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p757m1.InterfaceC20527k;
import p757m1.InterfaceC20547u;
import p786o1.AbstractC20970L;
import p786o1.C20962H;
import p786o1.InterfaceC20950B;
import p786o1.InterfaceC21022r;
import p803oi.InterfaceC21233l;
import p837qi.C22829a;
import p902ui.C23539j;

/* JADX INFO: renamed from: Y5.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7928k extends InterfaceC4280i.c implements InterfaceC21022r, InterfaceC20950B {

    /* JADX INFO: renamed from: L */
    public C7919b f27126L;

    /* JADX INFO: renamed from: M */
    public InterfaceC4274c f27127M;

    /* JADX INFO: renamed from: Q */
    public InterfaceC20527k f27128Q;

    /* JADX INFO: renamed from: T */
    public float f27129T;

    /* JADX INFO: renamed from: U */
    public C7018z f27130U;

    /* JADX INFO: renamed from: Y5.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21233l<AbstractC20556y0.a, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC20556y0 f27131a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC20556y0 abstractC20556y0) {
            super(1);
            this.f27131a = abstractC20556y0;
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(AbstractC20556y0.a aVar) {
            AbstractC20556y0.a.m27088k(aVar, this.f27131a, 0, 0);
            return Unit.f64582a;
        }
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: g2 */
    public final boolean mo4788g2() {
        return false;
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: h */
    public final int mo3007h(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        if (this.f27126L.mo1185h() == 9205357640488583168L) {
            return interfaceC20547u.mo27068v(i10);
        }
        int iMo27068v = interfaceC20547u.mo27068v(C4287a.m6452g(m10393s2(C4288b.m6460b(0, i10, 7))));
        return Math.max(C22829a.m29134b(C6546f.m8835d(m10392r2(C2443a.m3839b(iMo27068v, i10)))), iMo27068v);
    }

    @Override // p786o1.InterfaceC21022r
    /* JADX INFO: renamed from: i */
    public final void mo4790i(C20962H c20962h) {
        C7564a c7564a = c20962h.f68192a;
        long jM10392r2 = m10392r2(c7564a.mo10050c());
        InterfaceC4274c interfaceC4274c = this.f27127M;
        C19318d c19318d = C7940w.f27152b;
        long jM29134b = (((long) C22829a.m29134b(C6546f.m8835d(jM10392r2))) << 32) | (((long) C22829a.m29134b(C6546f.m8833b(jM10392r2))) & 4294967295L);
        long jMo10050c = c7564a.mo10050c();
        long jMo6428a = interfaceC4274c.mo6428a(jM29134b, (((long) C22829a.m29134b(C6546f.m8835d(jMo10050c))) << 32) | (((long) C22829a.m29134b(C6546f.m8833b(jMo10050c))) & 4294967295L), c20962h.getLayoutDirection());
        float f10 = (int) (jMo6428a >> 32);
        float f11 = (int) (jMo6428a & 4294967295L);
        c7564a.f25710b.f25717a.mo10027a(f10, f11);
        this.f27126L.m10564g(c20962h, jM10392r2, this.f27129T, this.f27130U);
        c7564a.f25710b.f25717a.mo10027a(-f10, -f11);
        c20962h.mo10035Z1();
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: k */
    public final int mo3008k(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        if (this.f27126L.mo1185h() == 9205357640488583168L) {
            return interfaceC20547u.mo27067o(i10);
        }
        int iMo27067o = interfaceC20547u.mo27067o(C4287a.m6453h(m10393s2(C4288b.m6460b(i10, 0, 13))));
        return Math.max(C22829a.m29134b(C6546f.m8833b(m10392r2(C2443a.m3839b(i10, iMo27067o)))), iMo27067o);
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: n */
    public final int mo3009n(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        if (this.f27126L.mo1185h() == 9205357640488583168L) {
            return interfaceC20547u.mo27066f(i10);
        }
        int iMo27066f = interfaceC20547u.mo27066f(C4287a.m6453h(m10393s2(C4288b.m6460b(i10, 0, 13))));
        return Math.max(C22829a.m29134b(C6546f.m8833b(m10392r2(C2443a.m3839b(i10, iMo27066f)))), iMo27066f);
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: o */
    public final InterfaceC20510b0 mo2988o(InterfaceC20514d0 interfaceC20514d0, InterfaceC20506Z interfaceC20506Z, long j10) {
        AbstractC20556y0 abstractC20556y0Mo27057z = interfaceC20506Z.mo27057z(m10393s2(j10));
        return interfaceC20514d0.mo9770G0(abstractC20556y0Mo27057z.f66670a, abstractC20556y0Mo27057z.f66671b, C10086y.f36820a, new a(abstractC20556y0Mo27057z));
    }

    /* JADX INFO: renamed from: r2 */
    public final long m10392r2(long j10) {
        if (C6546f.m8836e(j10)) {
            return 0L;
        }
        long jMo1185h = this.f27126L.mo1185h();
        if (jMo1185h != 9205357640488583168L) {
            float fM8835d = C6546f.m8835d(jMo1185h);
            if (Float.isInfinite(fM8835d) || Float.isNaN(fM8835d)) {
                fM8835d = C6546f.m8835d(j10);
            }
            float fM8833b = C6546f.m8833b(jMo1185h);
            if (Float.isInfinite(fM8833b) || Float.isNaN(fM8833b)) {
                fM8833b = C6546f.m8833b(j10);
            }
            long jM3839b = C2443a.m3839b(fM8835d, fM8833b);
            long jMo27071a = this.f27128Q.mo27071a(jM3839b, j10);
            int i10 = C20475I0.f66486a;
            float fIntBitsToFloat = Float.intBitsToFloat((int) (jMo27071a >> 32));
            if (!Float.isInfinite(fIntBitsToFloat) && !Float.isNaN(fIntBitsToFloat)) {
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (4294967295L & jMo27071a));
                if (!Float.isInfinite(fIntBitsToFloat2) && !Float.isNaN(fIntBitsToFloat2)) {
                    return C1236a.m2163o(jM3839b, jMo27071a);
                }
            }
        }
        return j10;
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: s */
    public final int mo3010s(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        if (this.f27126L.mo1185h() == 9205357640488583168L) {
            return interfaceC20547u.mo27069x(i10);
        }
        int iMo27069x = interfaceC20547u.mo27069x(C4287a.m6452g(m10393s2(C4288b.m6460b(0, i10, 7))));
        return Math.max(C22829a.m29134b(C6546f.m8835d(m10392r2(C2443a.m3839b(iMo27069x, i10)))), iMo27069x);
    }

    /* JADX INFO: renamed from: s2 */
    public final long m10393s2(long j10) {
        float fM6455j;
        int iM6454i;
        float fM29859g;
        boolean zM6451f = C4287a.m6451f(j10);
        boolean zM6450e = C4287a.m6450e(j10);
        if (!zM6451f || !zM6450e) {
            boolean z10 = C4287a.m6449d(j10) && C4287a.m6448c(j10);
            long jMo1185h = this.f27126L.mo1185h();
            if (jMo1185h != 9205357640488583168L) {
                if (!z10 || (!zM6451f && !zM6450e)) {
                    float fM8835d = C6546f.m8835d(jMo1185h);
                    float fM8833b = C6546f.m8833b(jMo1185h);
                    if (Float.isInfinite(fM8835d) || Float.isNaN(fM8835d)) {
                        fM6455j = C4287a.m6455j(j10);
                    } else {
                        C19318d c19318d = C7940w.f27152b;
                        fM6455j = C23539j.m29859g(fM8835d, C4287a.m6455j(j10), C4287a.m6453h(j10));
                    }
                    if (Float.isInfinite(fM8833b) || Float.isNaN(fM8833b)) {
                        iM6454i = C4287a.m6454i(j10);
                    } else {
                        C19318d c19318d2 = C7940w.f27152b;
                        fM29859g = C23539j.m29859g(fM8833b, C4287a.m6454i(j10), C4287a.m6452g(j10));
                    }
                    long jM10392r2 = m10392r2(C2443a.m3839b(fM6455j, fM29859g));
                    return C4287a.m6446a(j10, C4288b.m6465g(C22829a.m29134b(C6546f.m8835d(jM10392r2)), j10), 0, C4288b.m6464f(C22829a.m29134b(C6546f.m8833b(jM10392r2)), j10), 0, 10);
                }
                fM6455j = C4287a.m6453h(j10);
                iM6454i = C4287a.m6452g(j10);
                fM29859g = iM6454i;
                long jM10392r3 = m10392r2(C2443a.m3839b(fM6455j, fM29859g));
                return C4287a.m6446a(j10, C4288b.m6465g(C22829a.m29134b(C6546f.m8835d(jM10392r3)), j10), 0, C4288b.m6464f(C22829a.m29134b(C6546f.m8833b(jM10392r3)), j10), 0, 10);
            }
            if (z10) {
                return C4287a.m6446a(j10, C4287a.m6453h(j10), 0, C4287a.m6452g(j10), 0, 10);
            }
        }
        return j10;
    }
}
