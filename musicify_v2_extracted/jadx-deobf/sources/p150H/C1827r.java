package p150H;

import bi.C10086y;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p108F.C1184K;
import p108F.C1195W;
import p170I.C2046C0;
import p170I.C2079T0;
import p170I.C2126l0;
import p170I.C2128m;
import p170I.C2137p;
import p170I.InterfaceC2049E;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4298l;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p757m1.InterfaceC20550v0;
import p786o1.AbstractC20986Y;
import p803oi.InterfaceC21233l;
import p984z0.C25512C0;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: H.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1827r<S> implements InterfaceC1825q<S> {

    /* JADX INFO: renamed from: a */
    public final C2046C0<S> f5900a;

    /* JADX INFO: renamed from: b */
    public InterfaceC4274c f5901b;

    /* JADX INFO: renamed from: c */
    public EnumC4300n f5902c;

    /* JADX INFO: renamed from: d */
    public final C25512C0 f5903d = C0558f.m1093h(new C4298l(0));

    /* JADX INFO: renamed from: e */
    public final C1184K<S, InterfaceC25516D1<C4298l>> f5904e = C1195W.m2076b();

    /* JADX INFO: renamed from: f */
    public C2046C0.a.C25966a f5905f;

    /* JADX INFO: renamed from: H.r$b */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00030\u0002¨\u0006\u0004"}, m26487d2 = {"LH/r$b;", "S", "Lo1/Y;", "LH/r$c;", "animation"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
    public static final class b<S> extends AbstractC20986Y<c<S>> {

        /* JADX INFO: renamed from: a */
        public final C2046C0<S>.a<C4298l, C2137p> f5907a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC25623t0 f5908b;

        /* JADX INFO: renamed from: c */
        public final C1827r<S> f5909c;

        public b(C2046C0.a aVar, InterfaceC25623t0 interfaceC25623t0, C1827r c1827r) {
            this.f5907a = aVar;
            this.f5908b = interfaceC25623t0;
            this.f5909c = c1827r;
        }

        @Override // p786o1.AbstractC20986Y
        /* JADX INFO: renamed from: a */
        public final InterfaceC4280i.c mo3013a() {
            c cVar = new c();
            cVar.f5910L = this.f5907a;
            cVar.f5911M = this.f5908b;
            cVar.f5912Q = this.f5909c;
            cVar.f5913T = C1793c.f5790a;
            return cVar;
        }

        @Override // p786o1.AbstractC20986Y
        /* JADX INFO: renamed from: c */
        public final void mo3014c(InterfaceC4280i.c cVar) {
            c cVar2 = (c) cVar;
            cVar2.f5910L = this.f5907a;
            cVar2.f5911M = this.f5908b;
            cVar2.f5912Q = this.f5909c;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return C19981l.m26521c(bVar.f5907a, this.f5907a) && C19981l.m26521c(bVar.f5908b, this.f5908b);
        }

        public final int hashCode() {
            int iHashCode = this.f5909c.hashCode() * 31;
            C2046C0<S>.a<C4298l, C2137p> aVar = this.f5907a;
            return this.f5908b.hashCode() + ((iHashCode + (aVar != null ? aVar.hashCode() : 0)) * 31);
        }
    }

    /* JADX INFO: renamed from: H.r$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c<S> extends AbstractC1776U0 {

        /* JADX INFO: renamed from: L */
        public C2046C0<S>.a<C4298l, C2137p> f5910L;

        /* JADX INFO: renamed from: M */
        public InterfaceC25623t0 f5911M;

        /* JADX INFO: renamed from: Q */
        public C1827r<S> f5912Q;

        /* JADX INFO: renamed from: T */
        public long f5913T;

        /* JADX INFO: renamed from: H.r$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends AbstractC19983n implements InterfaceC21233l<AbstractC20556y0.a, Unit> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ c<S> f5914a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ AbstractC20556y0 f5915b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ long f5916c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(c<S> cVar, AbstractC20556y0 abstractC20556y0, long j10) {
                super(1);
                this.f5914a = cVar;
                this.f5915b = abstractC20556y0;
                this.f5916c = j10;
            }

            @Override // p803oi.InterfaceC21233l
            public final Unit invoke(AbstractC20556y0.a aVar) {
                InterfaceC4274c interfaceC4274c = this.f5914a.f5912Q.f5901b;
                AbstractC20556y0 abstractC20556y0 = this.f5915b;
                AbstractC20556y0.a.m27087j(aVar, abstractC20556y0, interfaceC4274c.mo6428a((((long) abstractC20556y0.f66671b) & 4294967295L) | (((long) abstractC20556y0.f66670a) << 32), this.f5916c, EnumC4300n.Ltr));
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: H.r$c$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends AbstractC19983n implements InterfaceC21233l<C2046C0.b<S>, InterfaceC2049E<C4298l>> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ c<S> f5917a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ long f5918b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(c<S> cVar, long j10) {
                super(1);
                this.f5917a = cVar;
                this.f5918b = j10;
            }

            @Override // p803oi.InterfaceC21233l
            public final InterfaceC2049E<C4298l> invoke(Object obj) {
                long j10;
                InterfaceC2049E<C4298l> interfaceC2049EMo3025b;
                C2046C0.b bVar = (C2046C0.b) obj;
                Object objMo3056e = bVar.mo3056e();
                c<S> cVar = this.f5917a;
                if (C19981l.m26521c(objMo3056e, cVar.f5912Q.mo3056e())) {
                    j10 = C4298l.m6491b(cVar.f5913T, C1793c.f5790a) ? this.f5918b : cVar.f5913T;
                } else {
                    InterfaceC25516D1<C4298l> interfaceC25516D1M2072d = cVar.f5912Q.f5904e.m2072d((S) bVar.mo3056e());
                    j10 = interfaceC25516D1M2072d != null ? interfaceC25516D1M2072d.getValue().f14589a : 0L;
                }
                InterfaceC25516D1<C4298l> interfaceC25516D1M2072d2 = cVar.f5912Q.f5904e.m2072d((S) bVar.mo3055b());
                long j11 = interfaceC25516D1M2072d2 != null ? interfaceC25516D1M2072d2.getValue().f14589a : 0L;
                InterfaceC1789a1 interfaceC1789a1 = (InterfaceC1789a1) cVar.f5911M.getValue();
                return (interfaceC1789a1 == null || (interfaceC2049EMo3025b = interfaceC1789a1.mo3025b(j10, j11)) == null) ? C2128m.m3508e(0.0f, 400.0f, null, 5) : interfaceC2049EMo3025b;
            }
        }

        /* JADX INFO: renamed from: H.r$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C25965c extends AbstractC19983n implements InterfaceC21233l<S, C4298l> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ c<S> f5919a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ long f5920b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C25965c(c<S> cVar, long j10) {
                super(1);
                this.f5919a = cVar;
                this.f5920b = j10;
            }

            @Override // p803oi.InterfaceC21233l
            public final C4298l invoke(Object obj) {
                long j10;
                c<S> cVar = this.f5919a;
                if (C19981l.m26521c(obj, cVar.f5912Q.mo3056e())) {
                    j10 = C4298l.m6491b(cVar.f5913T, C1793c.f5790a) ? this.f5920b : cVar.f5913T;
                } else {
                    InterfaceC25516D1<C4298l> interfaceC25516D1M2072d = cVar.f5912Q.f5904e.m2072d(obj);
                    j10 = interfaceC25516D1M2072d != null ? interfaceC25516D1M2072d.getValue().f14589a : 0L;
                }
                return new C4298l(j10);
            }
        }

        public c() {
            throw null;
        }

        @Override // p294O0.InterfaceC4280i.c
        /* JADX INFO: renamed from: l2 */
        public final void mo3015l2() {
            this.f5913T = C1793c.f5790a;
        }

        @Override // p786o1.InterfaceC20950B
        /* JADX INFO: renamed from: o */
        public final InterfaceC20510b0 mo2988o(InterfaceC20514d0 interfaceC20514d0, InterfaceC20506Z interfaceC20506Z, long j10) {
            long j11;
            AbstractC20556y0 abstractC20556y0Mo27057z = interfaceC20506Z.mo27057z(j10);
            if (interfaceC20514d0.mo9773k0()) {
                j11 = (((long) abstractC20556y0Mo27057z.f66670a) << 32) | (((long) abstractC20556y0Mo27057z.f66671b) & 4294967295L);
            } else {
                C2046C0<S>.a<C4298l, C2137p> aVar = this.f5910L;
                if (aVar == null) {
                    j11 = (((long) abstractC20556y0Mo27057z.f66670a) << 32) | (((long) abstractC20556y0Mo27057z.f66671b) & 4294967295L);
                    this.f5913T = j11;
                } else {
                    long j12 = (((long) abstractC20556y0Mo27057z.f66671b) & 4294967295L) | (((long) abstractC20556y0Mo27057z.f66670a) << 32);
                    C2046C0.a.C25966a c25966aM3404a = aVar.m3404a(new b(this, j12), new C25965c(this, j12));
                    this.f5912Q.f5905f = c25966aM3404a;
                    j11 = ((C4298l) c25966aM3404a.getValue()).f14589a;
                    this.f5913T = ((C4298l) c25966aM3404a.getValue()).f14589a;
                }
            }
            return interfaceC20514d0.mo9770G0((int) (j11 >> 32), (int) (4294967295L & j11), C10086y.f36820a, new a(this, abstractC20556y0Mo27057z, j11));
        }
    }

    public C1827r(C2046C0<S> c2046c0, InterfaceC4274c interfaceC4274c, EnumC4300n enumC4300n) {
        this.f5900a = c2046c0;
        this.f5901b = interfaceC4274c;
        this.f5902c = enumC4300n;
    }

    /* JADX INFO: renamed from: g */
    public static final long m3053g(C1827r c1827r, long j10, long j11) {
        return c1827r.f5901b.mo6428a(j10, j11, EnumC4300n.Ltr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public static final long m3054h(C1827r c1827r) {
        C2046C0.a.C25966a c25966a = c1827r.f5905f;
        return c25966a != null ? ((C4298l) c25966a.getValue()).f14589a : ((C4298l) c1827r.f5903d.getValue()).f14589a;
    }

    @Override // p150H.InterfaceC1825q
    /* JADX INFO: renamed from: a */
    public final C1767P0 mo3050a(int i10, C2126l0 c2126l0, InterfaceC21233l interfaceC21233l) {
        if (i10 == 0 || ((i10 == 4 && this.f5902c == EnumC4300n.Ltr) || (i10 == 5 && this.f5902c == EnumC4300n.Rtl))) {
            C1837w c1837w = new C1837w(this, interfaceC21233l);
            C2079T0 c2079t0 = C1824p0.f5892a;
            return new C1767P0(new C1804f1((C1769Q0) null, new C1795c1(new C1753I0(c1837w), c2126l0), (C1781X) null, (C1778V0) null, (LinkedHashMap) null, 125));
        }
        if (i10 == 1 || ((i10 == 4 && this.f5902c == EnumC4300n.Rtl) || (i10 == 5 && this.f5902c == EnumC4300n.Ltr))) {
            C1839x c1839x = new C1839x(this, 0, interfaceC21233l);
            C2079T0 c2079t1 = C1824p0.f5892a;
            return new C1767P0(new C1804f1((C1769Q0) null, new C1795c1(new C1753I0(c1839x), c2126l0), (C1781X) null, (C1778V0) null, (LinkedHashMap) null, 125));
        }
        if (i10 == 2) {
            C1841y c1841y = new C1841y(this, interfaceC21233l);
            C2079T0 c2079t2 = C1824p0.f5892a;
            return new C1767P0(new C1804f1((C1769Q0) null, new C1795c1(new C1757K0(c1841y), c2126l0), (C1781X) null, (C1778V0) null, (LinkedHashMap) null, 125));
        }
        if (i10 != 3) {
            return AbstractC1765O0.f5725a;
        }
        C1843z c1843z = new C1843z(this, interfaceC21233l);
        C2079T0 c2079t3 = C1824p0.f5892a;
        return new C1767P0(new C1804f1((C1769Q0) null, new C1795c1(new C1757K0(c1843z), c2126l0), (C1781X) null, (C1778V0) null, (LinkedHashMap) null, 125));
    }

    @Override // p170I.C2046C0.b
    /* JADX INFO: renamed from: b */
    public final S mo3055b() {
        return this.f5900a.m3398e().mo3055b();
    }

    @Override // p150H.InterfaceC1825q
    /* JADX INFO: renamed from: c */
    public final C1763N0 mo3051c(int i10, C2126l0 c2126l0, InterfaceC21233l interfaceC21233l) {
        if (i10 == 0 || ((i10 == 4 && this.f5902c == EnumC4300n.Ltr) || (i10 == 5 && this.f5902c == EnumC4300n.Rtl))) {
            C1829s c1829s = new C1829s(this, interfaceC21233l);
            C2079T0 c2079t0 = C1824p0.f5892a;
            return new C1763N0(new C1804f1((C1769Q0) null, new C1795c1(new C1747F0(c1829s), c2126l0), (C1781X) null, (C1778V0) null, (LinkedHashMap) null, 125));
        }
        if (i10 == 1 || ((i10 == 4 && this.f5902c == EnumC4300n.Rtl) || (i10 == 5 && this.f5902c == EnumC4300n.Ltr))) {
            C1831t c1831t = new C1831t(this, interfaceC21233l);
            C2079T0 c2079t1 = C1824p0.f5892a;
            return new C1763N0(new C1804f1((C1769Q0) null, new C1795c1(new C1747F0(c1831t), c2126l0), (C1781X) null, (C1778V0) null, (LinkedHashMap) null, 125));
        }
        if (i10 == 2) {
            C1833u c1833u = new C1833u(this, interfaceC21233l);
            C2079T0 c2079t2 = C1824p0.f5892a;
            return new C1763N0(new C1804f1((C1769Q0) null, new C1795c1(new C1751H0(c1833u), c2126l0), (C1781X) null, (C1778V0) null, (LinkedHashMap) null, 125));
        }
        if (i10 != 3) {
            return AbstractC1761M0.f5720a;
        }
        C1835v c1835v = new C1835v(this, interfaceC21233l);
        C2079T0 c2079t3 = C1824p0.f5892a;
        return new C1763N0(new C1804f1((C1769Q0) null, new C1795c1(new C1751H0(c1835v), c2126l0), (C1781X) null, (C1778V0) null, (LinkedHashMap) null, 125));
    }

    @Override // p170I.C2046C0.b
    /* JADX INFO: renamed from: e */
    public final S mo3056e() {
        return this.f5900a.m3398e().mo3056e();
    }

    @Override // p150H.InterfaceC1825q
    /* JADX INFO: renamed from: f */
    public final C1791b0 mo3052f(C1791b0 c1791b0, C1792b1 c1792b1) {
        c1791b0.f5787d = c1792b1;
        return c1791b0;
    }

    /* JADX INFO: renamed from: H.r$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC20550v0 {

        /* JADX INFO: renamed from: a */
        public final C25512C0 f5906a;

        public a(boolean z10) {
            this.f5906a = C0558f.m1093h(Boolean.valueOf(z10));
        }

        @Override // p757m1.InterfaceC20550v0
        /* JADX INFO: renamed from: q */
        public final Object mo3057q(InterfaceC4289c interfaceC4289c, Object obj) {
            return this;
        }
    }
}
