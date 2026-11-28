package p683i1;

import java.util.Collection;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19960B;
import kotlin.jvm.internal.C19964F;
import p294O0.InterfaceC4280i;
import p295O1.InterfaceC4289c;
import p363R6.C5033b;
import p786o1.C20967J0;
import p786o1.C21008k;
import p786o1.C21020q;
import p786o1.EnumC20969K0;
import p786o1.InterfaceC20955D0;
import p786o1.InterfaceC20971L0;
import p786o1.InterfaceC21002h;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: i1.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC19065h extends InterfaceC4280i.c implements InterfaceC20971L0, InterfaceC20955D0, InterfaceC21002h {

    /* JADX INFO: renamed from: L */
    public C21020q f61055L;

    /* JADX INFO: renamed from: M */
    public C19059b f61056M;

    /* JADX INFO: renamed from: Q */
    public boolean f61057Q;

    /* JADX INFO: renamed from: i1.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21233l<AbstractC19065h, EnumC20969K0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C19960B f61058a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C19960B c19960b) {
            super(1);
            this.f61058a = c19960b;
        }

        @Override // p803oi.InterfaceC21233l
        public final EnumC20969K0 invoke(AbstractC19065h abstractC19065h) {
            if (!abstractC19065h.f61057Q) {
                return EnumC20969K0.ContinueTraversal;
            }
            this.f61058a.f64583a = false;
            return EnumC20969K0.CancelTraversal;
        }
    }

    public AbstractC19065h(C19059b c19059b, C21020q c21020q) {
        this.f61055L = c21020q;
        this.f61056M = c19059b;
    }

    @Override // p786o1.InterfaceC20955D0
    /* JADX INFO: renamed from: S0 */
    public final long mo25279S0() {
        C21020q c21020q = this.f61055L;
        if (c21020q == null) {
            return C20967J0.f68216a;
        }
        InterfaceC4289c interfaceC4289c = C21008k.m27770g(this).f68150b0;
        int i10 = C20967J0.f68217b;
        return C20967J0.a.m27631b(interfaceC4289c.mo6324x0(c21020q.f68466a), interfaceC4289c.mo6324x0(c21020q.f68467b), interfaceC4289c.mo6324x0(c21020q.f68468c), interfaceC4289c.mo6324x0(c21020q.f68469d));
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: k2 */
    public final void mo4791k2() {
        m25282v2();
    }

    @Override // p786o1.InterfaceC20955D0
    /* JADX INFO: renamed from: m1 */
    public final void mo4807m1() {
        m25282v2();
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, java.util.List] */
    @Override // p786o1.InterfaceC20955D0
    /* JADX INFO: renamed from: p0 */
    public final void mo4808p0(C19072o c19072o, EnumC19073p enumC19073p, long j10) {
        if (enumC19073p == EnumC19073p.Main) {
            ?? r10 = c19072o.f61080a;
            int size = ((Collection) r10).size();
            for (int i10 = 0; i10 < size; i10++) {
                if (mo25263u2(((C19081x) r10.get(i10)).f61101i)) {
                    int i11 = c19072o.f61085f;
                    if (i11 == 4) {
                        this.f61057Q = true;
                        m25281t2();
                        return;
                    } else {
                        if (i11 == 5) {
                            m25282v2();
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: r2 */
    public final void m25280r2() {
        C19059b c19059b;
        C19964F c19964f = new C19964F();
        C5033b.m7334j(this, new C19066i(1));
        AbstractC19065h abstractC19065h = (AbstractC19065h) c19964f.f64587a;
        if (abstractC19065h == null || (c19059b = abstractC19065h.f61056M) == null) {
            c19059b = this.f61056M;
        }
        mo25262s2(c19059b);
    }

    /* JADX INFO: renamed from: s2 */
    public abstract void mo25262s2(InterfaceC19077t interfaceC19077t);

    /* JADX INFO: renamed from: t2 */
    public final void m25281t2() {
        C19960B c19960b = new C19960B();
        c19960b.f64583a = true;
        C5033b.m7336l(this, new a(c19960b));
        if (c19960b.f64583a) {
            m25280r2();
        }
    }

    /* JADX INFO: renamed from: u2 */
    public abstract boolean mo25263u2(int i10);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: v2 */
    public final void m25282v2() {
        if (this.f61057Q) {
            this.f61057Q = false;
            if (this.f14548H) {
                C19964F c19964f = new C19964F();
                C5033b.m7334j(this, new C19064g(c19964f));
                AbstractC19065h abstractC19065h = (AbstractC19065h) c19964f.f64587a;
                if (abstractC19065h != null) {
                    abstractC19065h.m25280r2();
                } else {
                    mo25262s2(null);
                }
            }
        }
    }
}
