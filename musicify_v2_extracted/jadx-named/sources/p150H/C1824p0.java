package p150H;

import com.apple.android.music.playback.C13449BR;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p170I.C2046C0;
import p170I.C2072P0;
import p170I.C2079T0;
import p170I.C2096b0;
import p170I.C2118i1;
import p170I.C2126l0;
import p170I.C2128m;
import p170I.C2137p;
import p170I.InterfaceC2049E;
import p294O0.C4276e;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4296j;
import p295O1.C4298l;
import p438V0.C6966L;
import p438V0.C7003l0;
import p438V0.C7009q;
import p458W0.C7370e;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p984z0.C25512C0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: H.p0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1824p0 {

    /* JADX INFO: renamed from: a */
    public static final C2079T0 f5892a = new C2079T0(a.f5896a, b.f5897a);

    /* JADX INFO: renamed from: b */
    public static final C2126l0<Float> f5893b = C2128m.m3508e(0.0f, 400.0f, null, 5);

    /* JADX INFO: renamed from: c */
    public static final C2126l0<C4296j> f5894c;

    /* JADX INFO: renamed from: d */
    public static final C2126l0<C4298l> f5895d;

    /* JADX INFO: renamed from: H.p0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21233l<C7003l0, C2137p> {

        /* JADX INFO: renamed from: a */
        public static final a f5896a = new a(1);

        @Override // p803oi.InterfaceC21233l
        public final C2137p invoke(C7003l0 c7003l0) {
            long j10 = c7003l0.f23591a;
            return new C2137p(C7003l0.m9446b(j10), C7003l0.m9447c(j10));
        }
    }

    /* JADX INFO: renamed from: H.p0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21233l<C2137p, C7003l0> {

        /* JADX INFO: renamed from: a */
        public static final b f5897a = new b(1);

        @Override // p803oi.InterfaceC21233l
        public final C7003l0 invoke(C2137p c2137p) {
            C2137p c2137p2 = c2137p;
            return new C7003l0(C7009q.m9456a(c2137p2.f6879a, c2137p2.f6880b));
        }
    }

    static {
        long j10 = 1;
        long j11 = (j10 & 4294967295L) | (j10 << 32);
        f5894c = C2128m.m3508e(0.0f, 400.0f, new C4296j(j11), 1);
        f5895d = C2128m.m3508e(0.0f, 400.0f, new C4298l(j11), 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final InterfaceC4280i m3038a(final C2046C0 c2046c0, AbstractC1761M0 abstractC1761M0, AbstractC1765O0 abstractC1765O0, String str, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        C2046C0.a aVar;
        C2046C0.a aVar2;
        C2046C0.a aVar3;
        C2046C0.a aVarM3419b;
        C2046C0.a aVar4;
        C2046C0 c2046c1;
        C2046C0.a aVar5;
        InterfaceC25604n interfaceC25604n2;
        C2046C0.a aVarM3419b2;
        Object obj;
        InterfaceC25604n interfaceC25604n3;
        final AbstractC1765O0 abstractC1765O1;
        final AbstractC1761M0 abstractC1761M1;
        InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (objMo31795A == c26305a) {
            objMo31795A = C1840x0.f5950a;
            interfaceC25604n.mo31830t(objMo31795A);
        }
        InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A;
        int i12 = i10 & 14;
        boolean z10 = ((i12 ^ 6) > 4 && interfaceC25604n.mo31809O(c2046c0)) || (i10 & 6) == 4;
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (z10 || objMo31795A2 == c26305a) {
            objMo31795A2 = C0558f.m1093h(abstractC1761M0);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A2;
        T value = c2046c0.f6622a.f6777b.getValue();
        C25512C0 c25512c0 = c2046c0.f6625d;
        T value2 = c25512c0.getValue();
        C2096b0 c2096b0 = c2046c0.f6622a;
        if (value == value2 && c2096b0.f6777b.getValue() == EnumC1818m0.Visible) {
            if (c2046c0.m3399f()) {
                interfaceC25623t0.setValue(abstractC1761M0);
            } else {
                interfaceC25623t0.setValue(AbstractC1761M0.f5720a);
            }
        } else if (c25512c0.getValue() == EnumC1818m0.Visible) {
            interfaceC25623t0.setValue(((AbstractC1761M0) interfaceC25623t0.getValue()).m2991b(abstractC1761M0));
        }
        AbstractC1761M0 abstractC1761M2 = (AbstractC1761M0) interfaceC25623t0.getValue();
        int i13 = i10 >> 3;
        int i14 = (i13 & 112) | i12;
        boolean z11 = (((i14 & 14) ^ 6) > 4 && interfaceC25604n.mo31809O(c2046c0)) || (i14 & 6) == 4;
        Object objMo31795A3 = interfaceC25604n.mo31795A();
        if (z11 || objMo31795A3 == c26305a) {
            objMo31795A3 = C0558f.m1093h(abstractC1765O0);
            interfaceC25604n.mo31830t(objMo31795A3);
        }
        InterfaceC25623t0 interfaceC25623t1 = (InterfaceC25623t0) objMo31795A3;
        if (c2096b0.f6777b.getValue() == c25512c0.getValue() && c2096b0.f6777b.getValue() == EnumC1818m0.Visible) {
            if (c2046c0.m3399f()) {
                interfaceC25623t1.setValue(abstractC1765O0);
            } else {
                interfaceC25623t1.setValue(AbstractC1765O0.f5725a);
            }
        } else if (c25512c0.getValue() != EnumC1818m0.Visible) {
            interfaceC25623t1.setValue(((AbstractC1765O0) interfaceC25623t1.getValue()).m2993b(abstractC1765O0));
        }
        AbstractC1765O0 abstractC1765O2 = (AbstractC1765O0) interfaceC25623t1.getValue();
        abstractC1761M2.mo2990a().getClass();
        abstractC1765O2.mo2992a().getClass();
        boolean z12 = (abstractC1761M2.mo2990a().f5839b == null && abstractC1765O2.mo2992a().f5839b == null) ? false : true;
        boolean z13 = (abstractC1761M2.mo2990a().f5840c == null && abstractC1765O2.mo2992a().f5840c == null) ? false : true;
        C2079T0 c2079t0 = C2118i1.f6839g;
        if (z12) {
            interfaceC25604n.mo31810P(133792645);
            Object objMo31795A4 = interfaceC25604n.mo31795A();
            if (objMo31795A4 == c26305a) {
                objMo31795A4 = str.concat(" slide");
                interfaceC25604n.mo31830t(objMo31795A4);
            }
            i11 = i13;
            C2046C0.a aVarM3419b3 = C2072P0.m3419b(c2046c0, c2079t0, (String) objMo31795A4, interfaceC25604n, i12 | C13449BR.showDescription, 0);
            interfaceC25604n.mo31804J();
            aVar = aVarM3419b3;
        } else {
            i11 = i13;
            interfaceC25604n.mo31810P(133898448);
            interfaceC25604n.mo31804J();
            aVar = null;
        }
        if (z13) {
            interfaceC25604n.mo31810P(133990239);
            C2079T0 c2079t1 = C2118i1.f6840h;
            Object objMo31795A5 = interfaceC25604n.mo31795A();
            if (objMo31795A5 == c26305a) {
                objMo31795A5 = str.concat(" shrink/expand");
                interfaceC25604n.mo31830t(objMo31795A5);
            }
            C2046C0.a aVarM3419b4 = C2072P0.m3419b(c2046c0, c2079t1, (String) objMo31795A5, interfaceC25604n, i12 | C13449BR.showDescription, 0);
            interfaceC25604n.mo31804J();
            aVar2 = aVarM3419b4;
        } else {
            interfaceC25604n.mo31810P(134101063);
            interfaceC25604n.mo31804J();
            aVar2 = null;
        }
        if (z13) {
            interfaceC25604n.mo31810P(134174689);
            Object objMo31795A6 = interfaceC25604n.mo31795A();
            if (objMo31795A6 == c26305a) {
                objMo31795A6 = str.concat(" InterruptionHandlingOffset");
                interfaceC25604n.mo31830t(objMo31795A6);
            }
            C2046C0.a aVarM3419b5 = C2072P0.m3419b(c2046c0, c2079t0, (String) objMo31795A6, interfaceC25604n, i12 | C13449BR.showDescription, 0);
            interfaceC25604n.mo31804J();
            aVar3 = aVarM3419b5;
        } else {
            interfaceC25604n.mo31810P(134345095);
            interfaceC25604n.mo31804J();
            aVar3 = null;
        }
        C1781X c1781x = abstractC1761M2.mo2990a().f5840c;
        C1781X c1781x2 = abstractC1765O2.mo2992a().f5840c;
        boolean z14 = !z13;
        abstractC1761M2.mo2990a().getClass();
        abstractC1761M2.mo2990a().getClass();
        abstractC1765O2.mo2992a().getClass();
        abstractC1765O2.mo2992a().getClass();
        float[] fArr = C7370e.f24984a;
        interfaceC25604n.mo31810P(135150476);
        interfaceC25604n.mo31804J();
        InterfaceC4280i.a aVar6 = InterfaceC4280i.a.f14547a;
        abstractC1761M2.mo2990a().getClass();
        abstractC1765O2.mo2992a().getClass();
        int i15 = i12 | (i11 & 7168);
        boolean z15 = (abstractC1761M2.mo2990a().f5838a == null && abstractC1765O2.mo2992a().f5838a == null) ? false : true;
        boolean z16 = (abstractC1761M2.mo2990a().f5841d == null && abstractC1765O2.mo2992a().f5841d == null) ? false : true;
        boolean z17 = z15;
        C2079T0 c2079t2 = C2118i1.f6833a;
        if (z17) {
            interfaceC25604n.mo31810P(-703879421);
            Object objMo31795A7 = interfaceC25604n.mo31795A();
            if (objMo31795A7 == c26305a) {
                objMo31795A7 = str.concat(" alpha");
                interfaceC25604n.mo31830t(objMo31795A7);
            }
            aVarM3419b = C2072P0.m3419b(c2046c0, c2079t2, (String) objMo31795A7, interfaceC25604n, (i15 & 14) | C13449BR.showDescription, 0);
            interfaceC25604n.mo31804J();
        } else {
            interfaceC25604n.mo31810P(-703709976);
            interfaceC25604n.mo31804J();
            aVarM3419b = null;
        }
        if (z16) {
            interfaceC25604n.mo31810P(-703642333);
            Object objMo31795A8 = interfaceC25604n.mo31795A();
            if (objMo31795A8 == c26305a) {
                objMo31795A8 = str.concat(" scale");
                interfaceC25604n.mo31830t(objMo31795A8);
            }
            C2046C0.a aVarM3419b6 = C2072P0.m3419b(c2046c0, c2079t2, (String) objMo31795A8, interfaceC25604n, (i15 & 14) | C13449BR.showDescription, 0);
            interfaceC25604n.mo31804J();
            aVar4 = aVarM3419b6;
        } else {
            interfaceC25604n.mo31810P(-703472888);
            interfaceC25604n.mo31804J();
            aVar4 = null;
        }
        if (z16) {
            interfaceC25604n.mo31810P(-703395232);
            aVar5 = aVar4;
            c2046c1 = c2046c0;
            aVarM3419b2 = C2072P0.m3419b(c2046c1, f5892a, "TransformOriginInterruptionHandling", interfaceC25604n, (i15 & 14) | C13449BR.showDescription, 0);
            interfaceC25604n2 = interfaceC25604n;
            interfaceC25604n2.mo31804J();
        } else {
            c2046c1 = c2046c0;
            aVar5 = aVar4;
            interfaceC25604n2 = interfaceC25604n;
            interfaceC25604n2.mo31810P(-703222904);
            interfaceC25604n2.mo31804J();
            aVarM3419b2 = null;
        }
        boolean zMo31797C = interfaceC25604n2.mo31797C(aVarM3419b) | interfaceC25604n2.mo31809O(abstractC1761M2) | interfaceC25604n2.mo31809O(abstractC1765O2) | interfaceC25604n2.mo31797C(aVar5) | ((((i15 & 14) ^ 6) > 4 && interfaceC25604n2.mo31809O(c2046c1)) || (i15 & 6) == 4) | interfaceC25604n2.mo31797C(aVarM3419b2);
        Object objMo31795A9 = interfaceC25604n2.mo31795A();
        if (zMo31797C || objMo31795A9 == c26305a) {
            final C2046C0.a aVar7 = aVarM3419b;
            final C2046C0.a aVar8 = aVarM3419b2;
            interfaceC25604n3 = interfaceC25604n2;
            abstractC1765O1 = abstractC1765O2;
            final C2046C0.a aVar9 = aVar5;
            abstractC1761M1 = abstractC1761M2;
            obj = new InterfaceC1774T0() { // from class: H.o0
                /* JADX WARN: Code duplicated, block: B:18:0x005b  */
                @Override // p150H.InterfaceC1774T0
                /* JADX INFO: renamed from: a */
                public final C1830s0 mo3004a() {
                    C7003l0 c7003l0;
                    AbstractC1761M0 abstractC1761M3 = abstractC1761M1;
                    C2046C0.a aVar10 = aVar7;
                    AbstractC1765O0 abstractC1765O3 = abstractC1765O1;
                    C2046C0.a.C25966a c25966aM3404a = null;
                    C2046C0.a.C25966a c25966aM3404a2 = aVar10 != null ? aVar10.m3404a(new C1826q0(abstractC1761M3, abstractC1765O3), new C1828r0(abstractC1761M3, abstractC1765O3)) : null;
                    C2046C0.a aVar11 = aVar9;
                    C2046C0.a.C25966a c25966aM3404a3 = aVar11 != null ? aVar11.m3404a(new C1832t0(abstractC1761M3, abstractC1765O3), new C1834u0(abstractC1761M3, abstractC1765O3)) : null;
                    if (c2046c0.f6622a.f6777b.getValue() == EnumC1818m0.PreEnter) {
                        C1778V0 c1778v0 = abstractC1761M3.mo2990a().f5841d;
                        if (c1778v0 != null) {
                            c7003l0 = new C7003l0(c1778v0.f5750b);
                        } else {
                            C1778V0 c1778v1 = abstractC1765O3.mo2992a().f5841d;
                            if (c1778v1 != null) {
                                c7003l0 = new C7003l0(c1778v1.f5750b);
                            } else {
                                c7003l0 = null;
                            }
                        }
                    } else {
                        C1778V0 c1778v2 = abstractC1765O3.mo2992a().f5841d;
                        if (c1778v2 != null) {
                            c7003l0 = new C7003l0(c1778v2.f5750b);
                        } else {
                            C1778V0 c1778v3 = abstractC1761M3.mo2990a().f5841d;
                            if (c1778v3 != null) {
                                c7003l0 = new C7003l0(c1778v3.f5750b);
                            } else {
                                c7003l0 = null;
                            }
                        }
                    }
                    C2046C0.a aVar12 = aVar8;
                    if (aVar12 != null) {
                        c25966aM3404a = aVar12.m3404a(C1836v0.f5940a, new C1838w0(c7003l0, abstractC1761M3, abstractC1765O3));
                    }
                    return new C1830s0(c25966aM3404a2, c25966aM3404a3, c25966aM3404a);
                }
            };
            interfaceC25604n3.mo31830t(obj);
        } else {
            interfaceC25604n3 = interfaceC25604n2;
            obj = objMo31795A9;
            abstractC1765O1 = abstractC1765O2;
            abstractC1761M1 = abstractC1761M2;
        }
        InterfaceC1774T0 interfaceC1774T0 = (InterfaceC1774T0) obj;
        boolean zMo31813c = interfaceC25604n3.mo31813c(z14) | ((((i10 & 7168) ^ 3072) > 2048 && interfaceC25604n3.mo31809O(interfaceC21222a)) || (i10 & 3072) == 2048);
        Object objMo31795A10 = interfaceC25604n3.mo31795A();
        if (zMo31813c || objMo31795A10 == c26305a) {
            objMo31795A10 = new C1842y0(interfaceC21222a, z14);
            interfaceC25604n3.mo31830t(objMo31795A10);
        }
        return C6966L.m9336a(aVar6, (InterfaceC21233l) objMo31795A10).mo6436d1(new C1820n0(c2046c0, aVar2, aVar3, aVar, abstractC1761M1, abstractC1765O1, interfaceC21222a, interfaceC1774T0)).mo6436d1(aVar6);
    }

    /* JADX INFO: renamed from: b */
    public static C1763N0 m3039b(InterfaceC2049E interfaceC2049E, C4276e.a aVar, int i10) {
        C4276e c4276e;
        if ((i10 & 1) != 0) {
            long j10 = 1;
            interfaceC2049E = C2128m.m3508e(0.0f, 400.0f, new C4298l((j10 & 4294967295L) | (j10 << 32)), 1);
        }
        int i11 = i10 & 2;
        C4276e.a aVar2 = InterfaceC4274c.a.f14534o;
        if (i11 != 0) {
            aVar = aVar2;
        }
        if (C19981l.m26521c(aVar, InterfaceC4274c.a.f14532m)) {
            c4276e = InterfaceC4274c.a.f14523d;
        } else {
            c4276e = C19981l.m26521c(aVar, aVar2) ? InterfaceC4274c.a.f14525f : InterfaceC4274c.a.f14524e;
        }
        return m3040c(interfaceC2049E, c4276e, new C1737A0(C1844z0.f5957a));
    }

    /* JADX INFO: renamed from: c */
    public static final C1763N0 m3040c(InterfaceC2049E interfaceC2049E, InterfaceC4274c interfaceC4274c, InterfaceC21233l interfaceC21233l) {
        return new C1763N0(new C1804f1((C1769Q0) null, (C1795c1) null, new C1781X(interfaceC2049E, interfaceC4274c, interfaceC21233l), (C1778V0) null, (LinkedHashMap) null, C13449BR.elapsedTimeFormatted));
    }

    /* JADX INFO: renamed from: d */
    public static C1763N0 m3041d(int i10) {
        C4276e c4276e = InterfaceC4274c.a.f14524e;
        long j10 = 1;
        C2126l0 c2126l0M3508e = C2128m.m3508e(0.0f, 400.0f, new C4298l((j10 & 4294967295L) | (j10 << 32)), 1);
        if ((i10 & 2) != 0) {
            c4276e = InterfaceC4274c.a.f14528i;
        }
        return m3040c(c2126l0M3508e, c4276e, C1739B0.f5634a);
    }

    /* JADX INFO: renamed from: e */
    public static C1763N0 m3042e(InterfaceC2049E interfaceC2049E, int i10) {
        if ((i10 & 1) != 0) {
            interfaceC2049E = C2128m.m3508e(0.0f, 400.0f, null, 5);
        }
        return new C1763N0(new C1804f1(new C1769Q0(interfaceC2049E), (C1795c1) null, (C1781X) null, (C1778V0) null, (LinkedHashMap) null, 126));
    }

    /* JADX INFO: renamed from: f */
    public static C1767P0 m3043f(InterfaceC2049E interfaceC2049E, int i10) {
        if ((i10 & 1) != 0) {
            interfaceC2049E = C2128m.m3508e(0.0f, 400.0f, null, 5);
        }
        return new C1767P0(new C1804f1(new C1769Q0(interfaceC2049E), (C1795c1) null, (C1781X) null, (C1778V0) null, (LinkedHashMap) null, 126));
    }

    /* JADX INFO: renamed from: g */
    public static C1763N0 m3044g(InterfaceC2049E interfaceC2049E, float f10) {
        return new C1763N0(new C1804f1((C1769Q0) null, (C1795c1) null, (C1781X) null, new C1778V0(f10, C7003l0.f23589b, interfaceC2049E), (LinkedHashMap) null, C13449BR.duration));
    }

    /* JADX INFO: renamed from: h */
    public static C1767P0 m3045h(InterfaceC2049E interfaceC2049E) {
        return new C1767P0(new C1804f1((C1769Q0) null, (C1795c1) null, (C1781X) null, new C1778V0(0.9f, C7003l0.f23589b, interfaceC2049E), (LinkedHashMap) null, C13449BR.duration));
    }

    /* JADX INFO: renamed from: i */
    public static C1767P0 m3046i(InterfaceC2049E interfaceC2049E, C4276e.a aVar, int i10) {
        C4276e c4276e;
        if ((i10 & 1) != 0) {
            long j10 = 1;
            interfaceC2049E = C2128m.m3508e(0.0f, 400.0f, new C4298l((j10 & 4294967295L) | (j10 << 32)), 1);
        }
        int i11 = i10 & 2;
        C4276e.a aVar2 = InterfaceC4274c.a.f14534o;
        if (i11 != 0) {
            aVar = aVar2;
        }
        if (C19981l.m26521c(aVar, InterfaceC4274c.a.f14532m)) {
            c4276e = InterfaceC4274c.a.f14523d;
        } else {
            c4276e = C19981l.m26521c(aVar, aVar2) ? InterfaceC4274c.a.f14525f : InterfaceC4274c.a.f14524e;
        }
        return m3047j(interfaceC2049E, c4276e, new C1743D0(C1741C0.f5643a));
    }

    /* JADX INFO: renamed from: j */
    public static final C1767P0 m3047j(InterfaceC2049E interfaceC2049E, InterfaceC4274c interfaceC4274c, InterfaceC21233l interfaceC21233l) {
        return new C1767P0(new C1804f1((C1769Q0) null, (C1795c1) null, new C1781X(interfaceC2049E, interfaceC4274c, interfaceC21233l), (C1778V0) null, (LinkedHashMap) null, C13449BR.elapsedTimeFormatted));
    }

    /* JADX INFO: renamed from: k */
    public static C1763N0 m3048k(InterfaceC21233l interfaceC21233l, int i10) {
        long j10 = 1;
        C2126l0 c2126l0M3508e = C2128m.m3508e(0.0f, 400.0f, new C4296j((j10 & 4294967295L) | (j10 << 32)), 1);
        if ((i10 & 2) != 0) {
            interfaceC21233l = C1749G0.f5663a;
        }
        return new C1763N0(new C1804f1((C1769Q0) null, new C1795c1(new C1751H0(interfaceC21233l), c2126l0M3508e), (C1781X) null, (C1778V0) null, (LinkedHashMap) null, 125));
    }

    /* JADX INFO: renamed from: l */
    public static C1767P0 m3049l(InterfaceC21233l interfaceC21233l, int i10) {
        long j10 = 1;
        C2126l0 c2126l0M3508e = C2128m.m3508e(0.0f, 400.0f, new C4296j((j10 & 4294967295L) | (j10 << 32)), 1);
        if ((i10 & 2) != 0) {
            interfaceC21233l = C1755J0.f5674a;
        }
        return new C1767P0(new C1804f1((C1769Q0) null, new C1795c1(new C1757K0(interfaceC21233l), c2126l0M3508e), (C1781X) null, (C1778V0) null, (LinkedHashMap) null, 125));
    }
}
