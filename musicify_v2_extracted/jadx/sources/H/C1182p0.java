package H;

import I.C1230b0;
import I.C1250l0;
import I.C1251m;
import I.C1257p;
import I.i1;
import V0.C2551q;
import com.apple.android.music.playback.BR;
import java.util.LinkedHashMap;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: H.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1182p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final I.T0 f5846a = new I.T0(a.f5850a, b.f5851a);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C1250l0<Float> f5847b = C1251m.e(0.0f, 400.0f, null, 5);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C1250l0<O1.j> f5848c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C1250l0<O1.l> f5849d;

    /* JADX INFO: renamed from: H.p0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<V0.l0, C1257p> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f5850a = new a(1);

        @Override // p308oi.l
        public final C1257p invoke(V0.l0 l0Var) {
            long j10 = l0Var.f23290a;
            return new C1257p(V0.l0.b(j10), V0.l0.c(j10));
        }
    }

    /* JADX INFO: renamed from: H.p0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.l<C1257p, V0.l0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f5851a = new b(1);

        @Override // p308oi.l
        public final V0.l0 invoke(C1257p c1257p) {
            C1257p c1257p2 = c1257p;
            return new V0.l0(C2551q.a(c1257p2.f6814a, c1257p2.f6815b));
        }
    }

    static {
        long j10 = 1;
        long j11 = (j10 & 4294967295L) | (j10 << 32);
        f5848c = C1251m.e(0.0f, 400.0f, new O1.j(j11), 1);
        f5849d = C1251m.e(0.0f, 400.0f, new O1.l(j11), 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final O0.i a(final I.C0 c10, M0 m10, O0 o10, String str, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        I.C0.a aVar;
        I.C0.a aVar2;
        I.C0.a aVar3;
        I.C0.a aVarB;
        I.C0.a aVar4;
        I.C0 c11;
        I.C0.a aVar5;
        InterfaceC6988n interfaceC6988n2;
        I.C0.a aVarB2;
        Object obj;
        InterfaceC6988n interfaceC6988n3;
        final O0 o11;
        final M0 m11;
        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
        Object objA = interfaceC6988n.A();
        if (objA == c0912a) {
            objA = C1197x0.f5904a;
            interfaceC6988n.t(objA);
        }
        p308oi.a aVar6 = (p308oi.a) objA;
        int i12 = i10 & 14;
        boolean z10 = ((i12 ^ 6) > 4 && interfaceC6988n.O(c10)) || (i10 & 6) == 4;
        Object objA2 = interfaceC6988n.A();
        if (z10 || objA2 == c0912a) {
            objA2 = C4.f.h(m10);
            interfaceC6988n.t(objA2);
        }
        InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA2;
        T value = c10.f6558a.f6712b.getValue();
        p506z0.C0 c12 = c10.f6561d;
        T value2 = c12.getValue();
        C1230b0 c1230b0 = c10.f6558a;
        if (value == value2 && c1230b0.f6712b.getValue() == EnumC1176m0.Visible) {
            if (c10.f()) {
                interfaceC7000t0.setValue(m10);
            } else {
                interfaceC7000t0.setValue(M0.f5674a);
            }
        } else if (c12.getValue() == EnumC1176m0.Visible) {
            interfaceC7000t0.setValue(((M0) interfaceC7000t0.getValue()).b(m10));
        }
        M0 m12 = (M0) interfaceC7000t0.getValue();
        int i13 = i10 >> 3;
        int i14 = (i13 & 112) | i12;
        boolean z11 = (((i14 & 14) ^ 6) > 4 && interfaceC6988n.O(c10)) || (i14 & 6) == 4;
        Object objA3 = interfaceC6988n.A();
        if (z11 || objA3 == c0912a) {
            objA3 = C4.f.h(o10);
            interfaceC6988n.t(objA3);
        }
        InterfaceC7000t0 interfaceC7000t1 = (InterfaceC7000t0) objA3;
        if (c1230b0.f6712b.getValue() == c12.getValue() && c1230b0.f6712b.getValue() == EnumC1176m0.Visible) {
            if (c10.f()) {
                interfaceC7000t1.setValue(o10);
            } else {
                interfaceC7000t1.setValue(O0.f5679a);
            }
        } else if (c12.getValue() != EnumC1176m0.Visible) {
            interfaceC7000t1.setValue(((O0) interfaceC7000t1.getValue()).b(o10));
        }
        O0 o12 = (O0) interfaceC7000t1.getValue();
        m12.a().getClass();
        o12.a().getClass();
        boolean z12 = (m12.a().f5793b == null && o12.a().f5793b == null) ? false : true;
        boolean z13 = (m12.a().f5794c == null && o12.a().f5794c == null) ? false : true;
        I.T0 t9 = i1.f6774g;
        if (z12) {
            interfaceC6988n.P(133792645);
            Object objA4 = interfaceC6988n.A();
            if (objA4 == c0912a) {
                objA4 = str.concat(" slide");
                interfaceC6988n.t(objA4);
            }
            i11 = i13;
            I.C0.a aVarB3 = I.P0.b(c10, t9, (String) objA4, interfaceC6988n, i12 | BR.showDescription, 0);
            interfaceC6988n.J();
            aVar = aVarB3;
        } else {
            i11 = i13;
            interfaceC6988n.P(133898448);
            interfaceC6988n.J();
            aVar = null;
        }
        if (z13) {
            interfaceC6988n.P(133990239);
            I.T0 t10 = i1.f6775h;
            Object objA5 = interfaceC6988n.A();
            if (objA5 == c0912a) {
                objA5 = str.concat(" shrink/expand");
                interfaceC6988n.t(objA5);
            }
            I.C0.a aVarB4 = I.P0.b(c10, t10, (String) objA5, interfaceC6988n, i12 | BR.showDescription, 0);
            interfaceC6988n.J();
            aVar2 = aVarB4;
        } else {
            interfaceC6988n.P(134101063);
            interfaceC6988n.J();
            aVar2 = null;
        }
        if (z13) {
            interfaceC6988n.P(134174689);
            Object objA6 = interfaceC6988n.A();
            if (objA6 == c0912a) {
                objA6 = str.concat(" InterruptionHandlingOffset");
                interfaceC6988n.t(objA6);
            }
            I.C0.a aVarB5 = I.P0.b(c10, t9, (String) objA6, interfaceC6988n, i12 | BR.showDescription, 0);
            interfaceC6988n.J();
            aVar3 = aVarB5;
        } else {
            interfaceC6988n.P(134345095);
            interfaceC6988n.J();
            aVar3 = null;
        }
        X x10 = m12.a().f5794c;
        X x11 = o12.a().f5794c;
        boolean z14 = !z13;
        m12.a().getClass();
        m12.a().getClass();
        o12.a().getClass();
        o12.a().getClass();
        float[] fArr = W0.e.f24662a;
        interfaceC6988n.P(135150476);
        interfaceC6988n.J();
        O0.i.a aVar7 = O0.i.a.f14365a;
        m12.a().getClass();
        o12.a().getClass();
        int i15 = i12 | (i11 & 7168);
        boolean z15 = (m12.a().f5792a == null && o12.a().f5792a == null) ? false : true;
        boolean z16 = (m12.a().f5795d == null && o12.a().f5795d == null) ? false : true;
        boolean z17 = z15;
        I.T0 t11 = i1.f6768a;
        if (z17) {
            interfaceC6988n.P(-703879421);
            Object objA7 = interfaceC6988n.A();
            if (objA7 == c0912a) {
                objA7 = str.concat(" alpha");
                interfaceC6988n.t(objA7);
            }
            aVarB = I.P0.b(c10, t11, (String) objA7, interfaceC6988n, (i15 & 14) | BR.showDescription, 0);
            interfaceC6988n.J();
        } else {
            interfaceC6988n.P(-703709976);
            interfaceC6988n.J();
            aVarB = null;
        }
        if (z16) {
            interfaceC6988n.P(-703642333);
            Object objA8 = interfaceC6988n.A();
            if (objA8 == c0912a) {
                objA8 = str.concat(" scale");
                interfaceC6988n.t(objA8);
            }
            I.C0.a aVarB6 = I.P0.b(c10, t11, (String) objA8, interfaceC6988n, (i15 & 14) | BR.showDescription, 0);
            interfaceC6988n.J();
            aVar4 = aVarB6;
        } else {
            interfaceC6988n.P(-703472888);
            interfaceC6988n.J();
            aVar4 = null;
        }
        if (z16) {
            interfaceC6988n.P(-703395232);
            aVar5 = aVar4;
            c11 = c10;
            aVarB2 = I.P0.b(c11, f5846a, "TransformOriginInterruptionHandling", interfaceC6988n, (i15 & 14) | BR.showDescription, 0);
            interfaceC6988n2 = interfaceC6988n;
            interfaceC6988n2.J();
        } else {
            c11 = c10;
            aVar5 = aVar4;
            interfaceC6988n2 = interfaceC6988n;
            interfaceC6988n2.P(-703222904);
            interfaceC6988n2.J();
            aVarB2 = null;
        }
        boolean zC = interfaceC6988n2.C(aVarB) | interfaceC6988n2.O(m12) | interfaceC6988n2.O(o12) | interfaceC6988n2.C(aVar5) | ((((i15 & 14) ^ 6) > 4 && interfaceC6988n2.O(c11)) || (i15 & 6) == 4) | interfaceC6988n2.C(aVarB2);
        Object objA9 = interfaceC6988n2.A();
        if (zC || objA9 == c0912a) {
            final I.C0.a aVar8 = aVarB;
            final I.C0.a aVar9 = aVarB2;
            interfaceC6988n3 = interfaceC6988n2;
            o11 = o12;
            final I.C0.a aVar10 = aVar5;
            m11 = m12;
            obj = new T0() { // from class: H.o0
                /* JADX WARN: Code duplicated, block: B:18:0x005b  */
                @Override // H.T0
                public final C1187s0 a() {
                    V0.l0 l0Var;
                    M0 m13 = m11;
                    I.C0.a aVar11 = aVar8;
                    O0 o13 = o11;
                    I.C0.a.C0066a c0066aA = null;
                    I.C0.a.C0066a c0066aA2 = aVar11 != null ? aVar11.a(new C1184q0(m13, o13), new C1185r0(m13, o13)) : null;
                    I.C0.a aVar12 = aVar10;
                    I.C0.a.C0066a c0066aA3 = aVar12 != null ? aVar12.a(new C1189t0(m13, o13), new C1191u0(m13, o13)) : null;
                    if (c10.f6558a.f6712b.getValue() == EnumC1176m0.PreEnter) {
                        V0 v9 = m13.a().f5795d;
                        if (v9 != null) {
                            l0Var = new V0.l0(v9.f5704b);
                        } else {
                            V0 v10 = o13.a().f5795d;
                            if (v10 != null) {
                                l0Var = new V0.l0(v10.f5704b);
                            } else {
                                l0Var = null;
                            }
                        }
                    } else {
                        V0 v11 = o13.a().f5795d;
                        if (v11 != null) {
                            l0Var = new V0.l0(v11.f5704b);
                        } else {
                            V0 v12 = m13.a().f5795d;
                            if (v12 != null) {
                                l0Var = new V0.l0(v12.f5704b);
                            } else {
                                l0Var = null;
                            }
                        }
                    }
                    I.C0.a aVar13 = aVar9;
                    if (aVar13 != null) {
                        c0066aA = aVar13.a(C1193v0.f5894a, new C1195w0(l0Var, m13, o13));
                    }
                    return new C1187s0(c0066aA2, c0066aA3, c0066aA);
                }
            };
            interfaceC6988n3.t(obj);
        } else {
            interfaceC6988n3 = interfaceC6988n2;
            obj = objA9;
            o11 = o12;
            m11 = m12;
        }
        T0 t12 = (T0) obj;
        boolean zC2 = interfaceC6988n3.c(z14) | ((((i10 & 7168) ^ 3072) > 2048 && interfaceC6988n3.O(aVar6)) || (i10 & 3072) == 2048);
        Object objA10 = interfaceC6988n3.A();
        if (zC2 || objA10 == c0912a) {
            objA10 = new C1199y0(aVar6, z14);
            interfaceC6988n3.t(objA10);
        }
        return V0.L.a(aVar7, (p308oi.l) objA10).d1(new C1178n0(c10, aVar2, aVar3, aVar, m11, o11, aVar6, t12)).d1(aVar7);
    }

    public static N0 b(I.E e10, O0.e.a aVar, int i10) {
        O0.e eVar;
        if ((i10 & 1) != 0) {
            long j10 = 1;
            e10 = C1251m.e(0.0f, 400.0f, new O1.l((j10 & 4294967295L) | (j10 << 32)), 1);
        }
        int i11 = i10 & 2;
        O0.e.a aVar2 = O0.c.a.f14352o;
        if (i11 != 0) {
            aVar = aVar2;
        }
        if (kotlin.jvm.internal.l.c(aVar, O0.c.a.f14350m)) {
            eVar = O0.c.a.f14342d;
        } else {
            eVar = kotlin.jvm.internal.l.c(aVar, aVar2) ? O0.c.a.f14344f : O0.c.a.f14343e;
        }
        return c(e10, eVar, new A0(C1201z0.f5911a));
    }

    public static final N0 c(I.E e10, O0.c cVar, p308oi.l lVar) {
        return new N0(new f1((Q0) null, (c1) null, new X(e10, cVar, lVar), (V0) null, (LinkedHashMap) null, BR.elapsedTimeFormatted));
    }

    public static N0 d(int i10) {
        O0.e eVar = O0.c.a.f14343e;
        long j10 = 1;
        C1250l0 c1250l0E = C1251m.e(0.0f, 400.0f, new O1.l((j10 & 4294967295L) | (j10 << 32)), 1);
        if ((i10 & 2) != 0) {
            eVar = O0.c.a.f14347i;
        }
        return c(c1250l0E, eVar, B0.f5588a);
    }

    public static N0 e(I.E e10, int i10) {
        if ((i10 & 1) != 0) {
            e10 = C1251m.e(0.0f, 400.0f, null, 5);
        }
        return new N0(new f1(new Q0(e10), (c1) null, (X) null, (V0) null, (LinkedHashMap) null, 126));
    }

    public static P0 f(I.E e10, int i10) {
        if ((i10 & 1) != 0) {
            e10 = C1251m.e(0.0f, 400.0f, null, 5);
        }
        return new P0(new f1(new Q0(e10), (c1) null, (X) null, (V0) null, (LinkedHashMap) null, 126));
    }

    public static N0 g(I.E e10, float f10) {
        return new N0(new f1((Q0) null, (c1) null, (X) null, new V0(f10, V0.l0.f23288b, e10), (LinkedHashMap) null, BR.duration));
    }

    public static P0 h(I.E e10) {
        return new P0(new f1((Q0) null, (c1) null, (X) null, new V0(0.9f, V0.l0.f23288b, e10), (LinkedHashMap) null, BR.duration));
    }

    public static P0 i(I.E e10, O0.e.a aVar, int i10) {
        O0.e eVar;
        if ((i10 & 1) != 0) {
            long j10 = 1;
            e10 = C1251m.e(0.0f, 400.0f, new O1.l((j10 & 4294967295L) | (j10 << 32)), 1);
        }
        int i11 = i10 & 2;
        O0.e.a aVar2 = O0.c.a.f14352o;
        if (i11 != 0) {
            aVar = aVar2;
        }
        if (kotlin.jvm.internal.l.c(aVar, O0.c.a.f14350m)) {
            eVar = O0.c.a.f14342d;
        } else {
            eVar = kotlin.jvm.internal.l.c(aVar, aVar2) ? O0.c.a.f14344f : O0.c.a.f14343e;
        }
        return j(e10, eVar, new D0(C0.f5597a));
    }

    public static final P0 j(I.E e10, O0.c cVar, p308oi.l lVar) {
        return new P0(new f1((Q0) null, (c1) null, new X(e10, cVar, lVar), (V0) null, (LinkedHashMap) null, BR.elapsedTimeFormatted));
    }

    public static N0 k(p308oi.l lVar, int i10) {
        long j10 = 1;
        C1250l0 c1250l0E = C1251m.e(0.0f, 400.0f, new O1.j((j10 & 4294967295L) | (j10 << 32)), 1);
        if ((i10 & 2) != 0) {
            lVar = G0.f5617a;
        }
        return new N0(new f1((Q0) null, new c1(new H0(lVar), c1250l0E), (X) null, (V0) null, (LinkedHashMap) null, 125));
    }

    public static P0 l(p308oi.l lVar, int i10) {
        long j10 = 1;
        C1250l0 c1250l0E = C1251m.e(0.0f, 400.0f, new O1.j((j10 & 4294967295L) | (j10 << 32)), 1);
        if ((i10 & 2) != 0) {
            lVar = J0.f5628a;
        }
        return new P0(new f1((Q0) null, new c1(new K0(lVar), c1250l0E), (X) null, (V0) null, (LinkedHashMap) null, 125));
    }
}
