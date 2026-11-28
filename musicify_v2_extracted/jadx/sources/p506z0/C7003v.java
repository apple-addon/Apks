package p506z0;

import F.B;
import F.K;
import F.L;
import F9.j;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p042bi.v;
import p042bi.x;

/* JADX INFO: renamed from: z0.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7003v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C7010y0 f86189a = new C7010y0("provider");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C7010y0 f86190b = new C7010y0("provider");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C7010y0 f86191c = new C7010y0("compositionLocalMap");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C7010y0 f86192d = new C7010y0("providers");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C7010y0 f86193e = new C7010y0("reference");

    public static final void a(String str) {
        throw new C6986m(j.c("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    public static final Void b(String str) {
        throw new C6986m(j.c("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    /* JADX WARN: Code duplicated, block: B:82:0x01ca  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v5, types: [bi.x] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.util.ArrayList] */
    public static final C6991o0 c(L l, C6993p0 c6993p0, o1 o1Var, InterfaceC6959c<?> interfaceC6959c) {
        boolean z10;
        l1 l1Var;
        boolean z11;
        ?? arrayList;
        long[] jArr;
        int i10;
        l1 l1Var2;
        int i11;
        int i12;
        long j10;
        int i13;
        boolean zB;
        Object obj;
        long j11;
        l1 l1Var3;
        int i14;
        int i15;
        Object obj2;
        C6993p0 c6993p1 = c6993p0;
        boolean z12 = true;
        l1 l1Var4 = new l1();
        if (o1Var.f86091e != null) {
            l1Var4.e();
        }
        if (o1Var.f86092f != null) {
            l1Var4.l = new B<>();
        }
        int i16 = o1Var.f86105t;
        if (interfaceC6959c != null && o1Var.F(i16) > 0) {
            int iG = o1Var.f86107v;
            while (iG > 0 && !o1Var.y(iG)) {
                iG = o1Var.G(iG, o1Var.f86088b);
            }
            if (iG >= 0 && o1Var.y(iG)) {
                Object objE = o1Var.E(iG);
                int i17 = iG + 1;
                int iU = o1Var.u(iG) + iG;
                int iF = 0;
                while (i17 < iU) {
                    int iU2 = o1Var.u(i17) + i17;
                    if (iU2 > i16) {
                        break;
                    }
                    iF += o1Var.y(i17) ? 1 : o1Var.F(i17);
                    i17 = iU2;
                }
                int iF2 = o1Var.y(i16) ? 1 : o1Var.F(i16);
                interfaceC6959c.j(objE);
                interfaceC6959c.d(iF, iF2);
                interfaceC6959c.l();
            }
        }
        C6953a c6953a = c6993p1.f86115e;
        if (c6953a.a()) {
            l.e(l, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
            A a10 = (A) l;
            if (a10.f85818H.f3551e > 0) {
                arrayList = new ArrayList();
                K<Object, Object> k10 = a10.f85818H;
                long[] jArr2 = k10.f3547a;
                int length = jArr2.length - 2;
                if (length >= 0) {
                    int i18 = 0;
                    while (true) {
                        long j12 = jArr2[i18];
                        if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i19 = 8;
                            int i20 = 8 - ((~(i18 - length)) >>> 31);
                            z10 = z12;
                            int i21 = 0;
                            while (i21 < i20) {
                                if ((j12 & 255) < 128) {
                                    int i22 = (i18 << 3) + i21;
                                    int i23 = i19;
                                    Object obj3 = k10.f3548b[i22];
                                    Object obj4 = k10.f3549c[i22];
                                    l.e(obj3, "null cannot be cast to non-null type Key of androidx.compose.runtime.collection.ScopeMap");
                                    if (obj4 instanceof L) {
                                        l.e(obj4, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                                        L l10 = (L) obj4;
                                        Object[] objArr = l10.f3555b;
                                        long[] jArr3 = l10.f3554a;
                                        j10 = j12;
                                        int length2 = jArr3.length - 2;
                                        if (length2 >= 0) {
                                            int i24 = 0;
                                            while (true) {
                                                long j13 = jArr3[i24];
                                                long[] jArr4 = jArr3;
                                                i11 = length;
                                                if ((((~j13) << 7) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i25 = 8 - ((~(i24 - length2)) >>> 31);
                                                    int i26 = 0;
                                                    while (i26 < i25) {
                                                        if ((j13 & 255) < 128) {
                                                            j11 = j13;
                                                            int i27 = (i24 << 3) + i26;
                                                            Object obj5 = objArr[i27];
                                                            i14 = i26;
                                                            S0 s10 = (S0) obj3;
                                                            obj2 = obj3;
                                                            C6953a c6953a2 = s10.f85920c;
                                                            l1Var3 = l1Var4;
                                                            if (c6953a2 != null) {
                                                                int iC = o1Var.c(c6953a);
                                                                i15 = i18;
                                                                int iA = n1.a(iC, o1Var.f86088b) + iC;
                                                                int i28 = c6953a2.f85995a;
                                                                if (iC <= i28 && i28 < iA) {
                                                                    arrayList.add(new Pair(s10, obj5));
                                                                    l10.m(i27);
                                                                }
                                                            } else {
                                                                i15 = i18;
                                                            }
                                                        } else {
                                                            j11 = j13;
                                                            l1Var3 = l1Var4;
                                                            i14 = i26;
                                                            i15 = i18;
                                                            obj2 = obj3;
                                                        }
                                                        j13 = j11 >> i23;
                                                        i26 = i14 + 1;
                                                        obj3 = obj2;
                                                        l1Var4 = l1Var3;
                                                        i18 = i15;
                                                    }
                                                    l1Var2 = l1Var4;
                                                    i12 = i18;
                                                    obj = obj3;
                                                    if (i25 != i23) {
                                                        break;
                                                    }
                                                } else {
                                                    l1Var2 = l1Var4;
                                                    i12 = i18;
                                                    obj = obj3;
                                                }
                                                if (i24 == length2) {
                                                    break;
                                                }
                                                i24++;
                                                length = i11;
                                                jArr3 = jArr4;
                                                obj3 = obj;
                                                l1Var4 = l1Var2;
                                                i18 = i12;
                                                i23 = 8;
                                            }
                                        } else {
                                            l1Var2 = l1Var4;
                                            i11 = length;
                                            i12 = i18;
                                        }
                                        zB = l10.b();
                                    } else {
                                        l1Var2 = l1Var4;
                                        i11 = length;
                                        i12 = i18;
                                        j10 = j12;
                                        l.e(obj4, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                        S0 s11 = (S0) obj3;
                                        C6953a c6953a3 = s11.f85920c;
                                        if (c6953a3 != null) {
                                            int iC2 = o1Var.c(c6953a);
                                            int iA2 = n1.a(iC2, o1Var.f86088b) + iC2;
                                            int i29 = c6953a3.f85995a;
                                            if (iC2 > i29 || i29 >= iA2) {
                                                zB = false;
                                            } else {
                                                arrayList.add(new Pair(s11, obj4));
                                                zB = z10;
                                            }
                                        } else {
                                            zB = false;
                                        }
                                    }
                                    if (zB) {
                                        k10.l(i22);
                                    }
                                    i13 = 8;
                                } else {
                                    l1Var2 = l1Var4;
                                    i11 = length;
                                    i12 = i18;
                                    j10 = j12;
                                    i13 = i19;
                                }
                                j12 = j10 >> i13;
                                i21++;
                                i19 = i13;
                                jArr2 = jArr2;
                                length = i11;
                                l1Var4 = l1Var2;
                                i18 = i12;
                            }
                            l1Var = l1Var4;
                            jArr = jArr2;
                            int i30 = length;
                            int i31 = i18;
                            if (i20 != i19) {
                                break;
                            }
                            length = i30;
                            i10 = i31;
                        } else {
                            z10 = z12;
                            l1Var = l1Var4;
                            jArr = jArr2;
                            i10 = i18;
                        }
                        if (i10 == length) {
                            break;
                        }
                        i18 = i10 + 1;
                        z12 = z10;
                        jArr2 = jArr;
                        l1Var4 = l1Var;
                    }
                } else {
                    z10 = true;
                    l1Var = l1Var4;
                }
            } else {
                z10 = true;
                l1Var = l1Var4;
                arrayList = x.f36258a;
            }
            c6993p1 = c6993p0;
            c6993p1.f86116f = v.u0((Iterable) arrayList, (Collection) c6993p1.f86116f);
        } else {
            z10 = true;
            l1Var = l1Var4;
        }
        o1 o1VarG = l1Var.g();
        try {
            o1VarG.d();
            C6989n0<Object> c6989n0 = c6993p1.f86111a;
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            o1VarG.S(126665345, c6989n0, c0912a, false);
            o1.z(o1VarG);
            o1VarG.U(c6993p1.f86112b);
            List listD = o1Var.D(c6993p1.f86115e, o1VarG);
            o1VarG.N();
            o1VarG.j();
            o1VarG.k();
            o1VarG.e(z10);
            l1 l1Var5 = l1Var;
            C6991o0 c6991o0 = new C6991o0(l1Var5);
            List list = listD;
            if (!list.isEmpty()) {
                int size = list.size();
                int i32 = 0;
                while (true) {
                    if (i32 >= size) {
                        z11 = false;
                        break;
                    }
                    C6953a c6953a4 = (C6953a) listD.get(i32);
                    if (l1Var5.q(c6953a4)) {
                        int iD = l1Var5.d(c6953a4);
                        int iC3 = n1.c(iD, l1Var5.f86067a);
                        int i33 = iD + 1;
                        if (((i33 < l1Var5.f86068b ? l1Var5.f86067a[(i33 * 5) + 4] : l1Var5.f86069c.length) - iC3 > 0 ? l1Var5.f86069c[iC3] : c0912a) instanceof S0) {
                            z11 = true;
                            break;
                        }
                    }
                    i32++;
                }
            } else {
                z11 = false;
                break;
            }
            if (!z11) {
                return c6991o0;
            }
            a aVar = new a(l, c6993p1);
            o1 o1VarG2 = l1Var5.g();
            try {
                S0.a.a(o1VarG2, listD, aVar);
                Unit unit = Unit.f62964a;
                boolean z13 = true;
                return c6991o0;
            } finally {
                o1VarG2.e(false);
            }
        } catch (Throwable th2) {
            o1VarG.e(false);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: z0.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements T0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ L f86194a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C6993p0 f86195b;

        public a(L l, C6993p0 c6993p0) {
            this.f86194a = l;
            this.f86195b = c6993p0;
        }

        @Override // p506z0.T0
        public final EnumC6960c0 i(S0 s10, Object obj) {
            EnumC6960c0 enumC6960c0I;
            L l = this.f86194a;
            T0 t9 = l instanceof T0 ? (T0) l : null;
            if (t9 == null || (enumC6960c0I = t9.i(s10, obj)) == null) {
                enumC6960c0I = EnumC6960c0.IGNORED;
            }
            if (enumC6960c0I != EnumC6960c0.IGNORED) {
                return enumC6960c0I;
            }
            C6993p0 c6993p0 = this.f86195b;
            c6993p0.f86116f = v.v0(new Pair(s10, obj), (Collection) c6993p0.f86116f);
            return EnumC6960c0.SCHEDULED;
        }

        @Override // p506z0.T0
        public final void d() {
        }

        @Override // p506z0.T0
        public final void a(Object obj) {
        }
    }
}
