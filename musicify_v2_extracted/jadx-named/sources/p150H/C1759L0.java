package p150H;

import ai.C8537n;
import bi.C10086y;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p170I.C2046C0;
import p170I.C2137p;
import p170I.InterfaceC2049E;
import p294O0.InterfaceC4274c;
import p295O1.C4288b;
import p295O1.C4296j;
import p295O1.C4298l;
import p295O1.EnumC4300n;
import p438V0.InterfaceC6967M;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: H.L0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1759L0 extends AbstractC1776U0 {

    /* JADX INFO: renamed from: L */
    public C2046C0<EnumC1818m0> f5685L;

    /* JADX INFO: renamed from: M */
    public C2046C0<EnumC1818m0>.a<C4298l, C2137p> f5686M;

    /* JADX INFO: renamed from: Q */
    public C2046C0<EnumC1818m0>.a<C4296j, C2137p> f5687Q;

    /* JADX INFO: renamed from: T */
    public C2046C0<EnumC1818m0>.a<C4296j, C2137p> f5688T;

    /* JADX INFO: renamed from: U */
    public AbstractC1761M0 f5689U;

    /* JADX INFO: renamed from: V */
    public AbstractC1765O0 f5690V;

    /* JADX INFO: renamed from: W */
    public InterfaceC21222a<Boolean> f5691W;

    /* JADX INFO: renamed from: X */
    public InterfaceC1774T0 f5692X;

    /* JADX INFO: renamed from: Y */
    public long f5693Y = C1779W.f5752a;

    /* JADX INFO: renamed from: Z */
    public InterfaceC4274c f5694Z;

    /* JADX INFO: renamed from: a0 */
    public final i f5695a0;

    /* JADX INFO: renamed from: b0 */
    public final j f5696b0;

    /* JADX INFO: renamed from: H.L0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f5697a;

        static {
            int[] iArr = new int[EnumC1818m0.values().length];
            try {
                iArr[EnumC1818m0.Visible.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1818m0.PreEnter.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC1818m0.PostExit.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f5697a = iArr;
        }
    }

    /* JADX INFO: renamed from: H.L0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21233l<AbstractC20556y0.a, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC20556y0 f5698a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC20556y0 abstractC20556y0) {
            super(1);
            this.f5698a = abstractC20556y0;
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(AbstractC20556y0.a aVar) {
            aVar.m27094h(this.f5698a, 0, 0, 0.0f);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: H.L0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19983n implements InterfaceC21233l<AbstractC20556y0.a, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC20556y0 f5699a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ long f5700b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ long f5701c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC21233l<InterfaceC6967M, Unit> f5702d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(AbstractC20556y0 abstractC20556y0, long j10, long j11, InterfaceC21233l<? super InterfaceC6967M, Unit> interfaceC21233l) {
            super(1);
            this.f5699a = abstractC20556y0;
            this.f5700b = j10;
            this.f5701c = j11;
            this.f5702d = interfaceC21233l;
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(AbstractC20556y0.a aVar) {
            long j10 = this.f5700b;
            long j11 = this.f5701c;
            aVar.m27095o(this.f5699a, ((int) (j10 >> 32)) + ((int) (j11 >> 32)), ((int) (j10 & 4294967295L)) + ((int) (j11 & 4294967295L)), 0.0f, this.f5702d);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: H.L0$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC19983n implements InterfaceC21233l<AbstractC20556y0.a, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC20556y0 f5703a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(AbstractC20556y0 abstractC20556y0) {
            super(1);
            this.f5703a = abstractC20556y0;
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(AbstractC20556y0.a aVar) {
            aVar.m27094h(this.f5703a, 0, 0, 0.0f);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: H.L0$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends AbstractC19983n implements InterfaceC21233l<EnumC1818m0, C4298l> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ long f5705b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(long j10) {
            super(1);
            this.f5705b = j10;
        }

        @Override // p803oi.InterfaceC21233l
        public final C4298l invoke(EnumC1818m0 enumC1818m0) {
            InterfaceC21233l<C4298l, C4298l> interfaceC21233l;
            InterfaceC21233l<C4298l, C4298l> interfaceC21233l2;
            C1759L0 c1759l0 = C1759L0.this;
            c1759l0.getClass();
            int i10 = a.f5697a[enumC1818m0.ordinal()];
            long j10 = this.f5705b;
            if (i10 != 1) {
                if (i10 == 2) {
                    C1781X c1781x = c1759l0.f5689U.mo2990a().f5840c;
                    if (c1781x != null && (interfaceC21233l = c1781x.f5754b) != null) {
                        j10 = interfaceC21233l.invoke(new C4298l(j10)).f14589a;
                    }
                } else {
                    if (i10 != 3) {
                        throw new C8537n();
                    }
                    C1781X c1781x2 = c1759l0.f5690V.mo2992a().f5840c;
                    if (c1781x2 != null && (interfaceC21233l2 = c1781x2.f5754b) != null) {
                        j10 = interfaceC21233l2.invoke(new C4298l(j10)).f14589a;
                    }
                }
            }
            return new C4298l(j10);
        }
    }

    /* JADX INFO: renamed from: H.L0$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends AbstractC19983n implements InterfaceC21233l<C2046C0.b<EnumC1818m0>, InterfaceC2049E<C4296j>> {

        /* JADX INFO: renamed from: a */
        public static final f f5706a = new f(1);

        @Override // p803oi.InterfaceC21233l
        public final InterfaceC2049E<C4296j> invoke(C2046C0.b<EnumC1818m0> bVar) {
            return C1824p0.f5894c;
        }
    }

    /* JADX INFO: renamed from: H.L0$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends AbstractC19983n implements InterfaceC21233l<EnumC1818m0, C4296j> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ long f5708b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(long j10) {
            super(1);
            this.f5708b = j10;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x006a  */
        @Override // p803oi.InterfaceC21233l
        public final C4296j invoke(EnumC1818m0 enumC1818m0) {
            long jM6483c;
            int i10;
            EnumC1818m0 enumC1818m1 = enumC1818m0;
            C1759L0 c1759l0 = C1759L0.this;
            if (c1759l0.f5694Z == null || c1759l0.m2989r2() == null || C19981l.m26521c(c1759l0.f5694Z, c1759l0.m2989r2()) || (i10 = a.f5697a[enumC1818m1.ordinal()]) == 1 || i10 == 2) {
                jM6483c = 0;
            } else {
                if (i10 != 3) {
                    throw new C8537n();
                }
                C1781X c1781x = c1759l0.f5690V.mo2992a().f5840c;
                if (c1781x != null) {
                    long j10 = this.f5708b;
                    long j11 = c1781x.f5754b.invoke(new C4298l(j10)).f14589a;
                    InterfaceC4274c interfaceC4274cM2989r2 = c1759l0.m2989r2();
                    C19981l.m26522d(interfaceC4274cM2989r2);
                    EnumC4300n enumC4300n = EnumC4300n.Ltr;
                    long jMo6428a = interfaceC4274cM2989r2.mo6428a(j10, j11, enumC4300n);
                    InterfaceC4274c interfaceC4274c = c1759l0.f5694Z;
                    C19981l.m26522d(interfaceC4274c);
                    jM6483c = C4296j.m6483c(jMo6428a, interfaceC4274c.mo6428a(j10, j11, enumC4300n));
                } else {
                    jM6483c = 0;
                }
            }
            return new C4296j(jM6483c);
        }
    }

    /* JADX INFO: renamed from: H.L0$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends AbstractC19983n implements InterfaceC21233l<EnumC1818m0, C4296j> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ long f5710b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(long j10) {
            super(1);
            this.f5710b = j10;
        }

        /* JADX WARN: Type inference failed for: r8v11, types: [kotlin.jvm.internal.n, oi.l] */
        /* JADX WARN: Type inference failed for: r8v8, types: [kotlin.jvm.internal.n, oi.l] */
        @Override // p803oi.InterfaceC21233l
        public final C4296j invoke(EnumC1818m0 enumC1818m0) {
            EnumC1818m0 enumC1818m1 = enumC1818m0;
            C1759L0 c1759l0 = C1759L0.this;
            C1795c1 c1795c1 = c1759l0.f5689U.mo2990a().f5839b;
            long j10 = this.f5710b;
            long j11 = 0;
            long j12 = c1795c1 != null ? ((C4296j) c1795c1.f5825a.invoke(new C4298l(j10))).f14583a : 0L;
            C1795c1 c1795c2 = c1759l0.f5690V.mo2992a().f5839b;
            long j13 = c1795c2 != null ? ((C4296j) c1795c2.f5825a.invoke(new C4298l(j10))).f14583a : 0L;
            int i10 = a.f5697a[enumC1818m1.ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    j11 = j12;
                } else {
                    if (i10 != 3) {
                        throw new C8537n();
                    }
                    j11 = j13;
                }
            }
            return new C4296j(j11);
        }
    }

    /* JADX INFO: renamed from: H.L0$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends AbstractC19983n implements InterfaceC21233l<C2046C0.b<EnumC1818m0>, InterfaceC2049E<C4298l>> {
        public i() {
            super(1);
        }

        @Override // p803oi.InterfaceC21233l
        public final InterfaceC2049E<C4298l> invoke(C2046C0.b<EnumC1818m0> bVar) {
            C2046C0.b<EnumC1818m0> bVar2 = bVar;
            EnumC1818m0 enumC1818m0 = EnumC1818m0.PreEnter;
            EnumC1818m0 enumC1818m1 = EnumC1818m0.Visible;
            boolean zM3406d = bVar2.m3406d(enumC1818m0, enumC1818m1);
            InterfaceC2049E<C4298l> interfaceC2049E = null;
            C1759L0 c1759l0 = C1759L0.this;
            if (zM3406d) {
                C1781X c1781x = c1759l0.f5689U.mo2990a().f5840c;
                if (c1781x != null) {
                    interfaceC2049E = c1781x.f5755c;
                }
            } else if (bVar2.m3406d(enumC1818m1, EnumC1818m0.PostExit)) {
                C1781X c1781x2 = c1759l0.f5690V.mo2992a().f5840c;
                if (c1781x2 != null) {
                    interfaceC2049E = c1781x2.f5755c;
                }
            } else {
                interfaceC2049E = C1824p0.f5895d;
            }
            return interfaceC2049E == null ? C1824p0.f5895d : interfaceC2049E;
        }
    }

    /* JADX INFO: renamed from: H.L0$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends AbstractC19983n implements InterfaceC21233l<C2046C0.b<EnumC1818m0>, InterfaceC2049E<C4296j>> {
        public j() {
            super(1);
        }

        @Override // p803oi.InterfaceC21233l
        public final InterfaceC2049E<C4296j> invoke(C2046C0.b<EnumC1818m0> bVar) {
            C2046C0.b<EnumC1818m0> bVar2 = bVar;
            EnumC1818m0 enumC1818m0 = EnumC1818m0.PreEnter;
            EnumC1818m0 enumC1818m1 = EnumC1818m0.Visible;
            boolean zM3406d = bVar2.m3406d(enumC1818m0, enumC1818m1);
            C1759L0 c1759l0 = C1759L0.this;
            if (zM3406d) {
                C1795c1 c1795c1 = c1759l0.f5689U.mo2990a().f5839b;
                return c1795c1 != null ? c1795c1.f5826b : C1824p0.f5894c;
            }
            if (!bVar2.m3406d(enumC1818m1, EnumC1818m0.PostExit)) {
                return C1824p0.f5894c;
            }
            C1795c1 c1795c2 = c1759l0.f5690V.mo2992a().f5839b;
            return c1795c2 != null ? c1795c2.f5826b : C1824p0.f5894c;
        }
    }

    public C1759L0(C2046C0<EnumC1818m0> c2046c0, C2046C0<EnumC1818m0>.a<C4298l, C2137p> aVar, C2046C0<EnumC1818m0>.a<C4296j, C2137p> aVar2, C2046C0<EnumC1818m0>.a<C4296j, C2137p> aVar3, AbstractC1761M0 abstractC1761M0, AbstractC1765O0 abstractC1765O0, InterfaceC21222a<Boolean> interfaceC21222a, InterfaceC1774T0 interfaceC1774T0) {
        this.f5685L = c2046c0;
        this.f5686M = aVar;
        this.f5687Q = aVar2;
        this.f5688T = aVar3;
        this.f5689U = abstractC1761M0;
        this.f5690V = abstractC1765O0;
        this.f5691W = interfaceC21222a;
        this.f5692X = interfaceC1774T0;
        C4288b.m6460b(0, 0, 15);
        this.f5695a0 = new i();
        this.f5696b0 = new j();
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: j2 */
    public final void mo2987j2() {
        this.f5693Y = C1779W.f5752a;
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: o */
    public final InterfaceC20510b0 mo2988o(InterfaceC20514d0 interfaceC20514d0, InterfaceC20506Z interfaceC20506Z, long j10) {
        C2046C0.a.C25966a c25966aM3404a;
        long j11;
        long j12;
        if (this.f5685L.f6622a.f6777b.getValue() == this.f5685L.f6625d.getValue()) {
            this.f5694Z = null;
        } else if (this.f5694Z == null) {
            InterfaceC4274c interfaceC4274cM2989r2 = m2989r2();
            if (interfaceC4274cM2989r2 == null) {
                interfaceC4274cM2989r2 = InterfaceC4274c.a.f14520a;
            }
            this.f5694Z = interfaceC4274cM2989r2;
        }
        boolean zMo9773k0 = interfaceC20514d0.mo9773k0();
        C10086y c10086y = C10086y.f36820a;
        if (zMo9773k0) {
            AbstractC20556y0 abstractC20556y0Mo27057z = interfaceC20506Z.mo27057z(j10);
            long j13 = (((long) abstractC20556y0Mo27057z.f66670a) << 32) | (((long) abstractC20556y0Mo27057z.f66671b) & 4294967295L);
            this.f5693Y = j13;
            return interfaceC20514d0.mo9770G0((int) (j13 >> 32), (int) (j13 & 4294967295L), c10086y, new b(abstractC20556y0Mo27057z));
        }
        if (!this.f5691W.invoke().booleanValue()) {
            AbstractC20556y0 abstractC20556y0Mo27057z2 = interfaceC20506Z.mo27057z(j10);
            return interfaceC20514d0.mo9770G0(abstractC20556y0Mo27057z2.f66670a, abstractC20556y0Mo27057z2.f66671b, c10086y, new d(abstractC20556y0Mo27057z2));
        }
        C1830s0 c1830s0Mo3004a = this.f5692X.mo3004a();
        AbstractC20556y0 abstractC20556y0Mo27057z3 = interfaceC20506Z.mo27057z(j10);
        long j14 = (((long) abstractC20556y0Mo27057z3.f66670a) << 32) | (((long) abstractC20556y0Mo27057z3.f66671b) & 4294967295L);
        long j15 = !C4298l.m6491b(this.f5693Y, C1779W.f5752a) ? this.f5693Y : j14;
        C2046C0<EnumC1818m0>.a<C4298l, C2137p> aVar = this.f5686M;
        if (aVar != null) {
            c25966aM3404a = aVar.m3404a(this.f5695a0, new e(j15));
        } else {
            c25966aM3404a = null;
        }
        if (c25966aM3404a != null) {
            j14 = ((C4298l) c25966aM3404a.getValue()).f14589a;
        }
        long jM6462d = C4288b.m6462d(j10, j14);
        C2046C0<EnumC1818m0>.a<C4296j, C2137p> aVar2 = this.f5687Q;
        long jMo6428a = 0;
        if (aVar2 != null) {
            j11 = ((C4296j) aVar2.m3404a(f.f5706a, new g(j15)).getValue()).f14583a;
        } else {
            j11 = 0;
        }
        C2046C0<EnumC1818m0>.a<C4296j, C2137p> aVar3 = this.f5688T;
        if (aVar3 != null) {
            j12 = ((C4296j) aVar3.m3404a(this.f5696b0, new h(j15)).getValue()).f14583a;
        } else {
            j12 = 0;
        }
        InterfaceC4274c interfaceC4274c = this.f5694Z;
        if (interfaceC4274c != null) {
            jMo6428a = interfaceC4274c.mo6428a(j15, jM6462d, EnumC4300n.Ltr);
        }
        return interfaceC20514d0.mo9770G0((int) (jM6462d >> 32), (int) (jM6462d & 4294967295L), c10086y, new c(abstractC20556y0Mo27057z3, C4296j.m6484d(jMo6428a, j12), j11, c1830s0Mo3004a));
    }

    /* JADX INFO: renamed from: r2 */
    public final InterfaceC4274c m2989r2() {
        InterfaceC4274c interfaceC4274c;
        InterfaceC4274c interfaceC4274c2;
        if (this.f5685L.m3398e().m3406d(EnumC1818m0.PreEnter, EnumC1818m0.Visible)) {
            C1781X c1781x = this.f5689U.mo2990a().f5840c;
            if (c1781x != null && (interfaceC4274c2 = c1781x.f5753a) != null) {
                return interfaceC4274c2;
            }
            C1781X c1781x2 = this.f5690V.mo2992a().f5840c;
            if (c1781x2 != null) {
                return c1781x2.f5753a;
            }
            return null;
        }
        C1781X c1781x3 = this.f5690V.mo2992a().f5840c;
        if (c1781x3 != null && (interfaceC4274c = c1781x3.f5753a) != null) {
            return interfaceC4274c;
        }
        C1781X c1781x4 = this.f5689U.mo2990a().f5840c;
        if (c1781x4 != null) {
            return c1781x4.f5753a;
        }
        return null;
    }
}
