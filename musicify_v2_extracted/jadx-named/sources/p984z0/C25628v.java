package p984z0;

import bi.C10083v;
import bi.C10085x;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p108F.C1175B;
import p108F.C1184K;
import p108F.C1185L;
import p118F9.C1364j;

/* JADX INFO: renamed from: z0.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25628v {

    /* JADX INFO: renamed from: a */
    public static final C25638y0 f88104a = new C25638y0("provider");

    /* JADX INFO: renamed from: b */
    public static final C25638y0 f88105b = new C25638y0("provider");

    /* JADX INFO: renamed from: c */
    public static final C25638y0 f88106c = new C25638y0("compositionLocalMap");

    /* JADX INFO: renamed from: d */
    public static final C25638y0 f88107d = new C25638y0("providers");

    /* JADX INFO: renamed from: e */
    public static final C25638y0 f88108e = new C25638y0("reference");

    /* JADX INFO: renamed from: a */
    public static final void m31960a(String str) {
        throw new C25601m(C1364j.m2297c("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    /* JADX INFO: renamed from: b */
    public static final Void m31961b(String str) {
        throw new C25601m(C1364j.m2297c("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    /* JADX WARN: Code duplicated, block: B:82:0x01ca  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v5, types: [bi.x] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.util.ArrayList] */
    /* JADX INFO: renamed from: c */
    public static final C25608o0 m31962c(InterfaceC25536L interfaceC25536L, C25611p0 c25611p0, C25609o1 c25609o1, InterfaceC25571c<?> interfaceC25571c) {
        boolean z10;
        C25600l1 c25600l1;
        boolean z11;
        ?? arrayList;
        long[] jArr;
        int i10;
        C25600l1 c25600l2;
        int i11;
        int i12;
        long j10;
        int i13;
        boolean zM2081b;
        Object obj;
        long j11;
        C25600l1 c25600l3;
        int i14;
        int i15;
        Object obj2;
        C25611p0 c25611p1 = c25611p0;
        boolean z12 = true;
        C25600l1 c25600l4 = new C25600l1();
        if (c25609o1.f88002e != null) {
            c25600l4.m31788e();
        }
        if (c25609o1.f88003f != null) {
            c25600l4.f87987l = new C1175B<>();
        }
        int i16 = c25609o1.f88017t;
        if (interfaceC25571c != null && c25609o1.m31852F(i16) > 0) {
            int iM31853G = c25609o1.f88019v;
            while (iM31853G > 0 && !c25609o1.m31894y(iM31853G)) {
                iM31853G = c25609o1.m31853G(iM31853G, c25609o1.f87999b);
            }
            if (iM31853G >= 0 && c25609o1.m31894y(iM31853G)) {
                Object objM31851E = c25609o1.m31851E(iM31853G);
                int i17 = iM31853G + 1;
                int iM31890u = c25609o1.m31890u(iM31853G) + iM31853G;
                int iM31852F = 0;
                while (i17 < iM31890u) {
                    int iM31890u2 = c25609o1.m31890u(i17) + i17;
                    if (iM31890u2 > i16) {
                        break;
                    }
                    iM31852F += c25609o1.m31894y(i17) ? 1 : c25609o1.m31852F(i17);
                    i17 = iM31890u2;
                }
                int iM31852F2 = c25609o1.m31894y(i16) ? 1 : c25609o1.m31852F(i16);
                interfaceC25571c.mo28049j(objM31851E);
                interfaceC25571c.mo10097d(iM31852F, iM31852F2);
                interfaceC25571c.mo28050l();
            }
        }
        C25565a c25565a = c25611p1.f88028e;
        if (c25565a.m31761a()) {
            C19981l.m26523e(interfaceC25536L, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
            C25505A c25505a = (C25505A) interfaceC25536L;
            if (c25505a.f87722H.f3561e > 0) {
                arrayList = new ArrayList();
                C1184K<Object, Object> c1184k = c25505a.f87722H;
                long[] jArr2 = c1184k.f3557a;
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
                                    Object obj3 = c1184k.f3558b[i22];
                                    Object obj4 = c1184k.f3559c[i22];
                                    C19981l.m26523e(obj3, "null cannot be cast to non-null type Key of androidx.compose.runtime.collection.ScopeMap");
                                    if (obj4 instanceof C1185L) {
                                        C19981l.m26523e(obj4, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                                        C1185L c1185l = (C1185L) obj4;
                                        Object[] objArr = c1185l.f3565b;
                                        long[] jArr3 = c1185l.f3564a;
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
                                                            C25550S0 c25550s0 = (C25550S0) obj3;
                                                            obj2 = obj3;
                                                            C25565a c25565a2 = c25550s0.f87826c;
                                                            c25600l3 = c25600l4;
                                                            if (c25565a2 != null) {
                                                                int iM31873c = c25609o1.m31873c(c25565a);
                                                                i15 = i18;
                                                                int iM31837a = C25606n1.m31837a(iM31873c, c25609o1.f87999b) + iM31873c;
                                                                int i28 = c25565a2.f87904a;
                                                                if (iM31873c <= i28 && i28 < iM31837a) {
                                                                    arrayList.add(new Pair(c25550s0, obj5));
                                                                    c1185l.m2056m(i27);
                                                                }
                                                            } else {
                                                                i15 = i18;
                                                            }
                                                        } else {
                                                            j11 = j13;
                                                            c25600l3 = c25600l4;
                                                            i14 = i26;
                                                            i15 = i18;
                                                            obj2 = obj3;
                                                        }
                                                        j13 = j11 >> i23;
                                                        i26 = i14 + 1;
                                                        obj3 = obj2;
                                                        c25600l4 = c25600l3;
                                                        i18 = i15;
                                                    }
                                                    c25600l2 = c25600l4;
                                                    i12 = i18;
                                                    obj = obj3;
                                                    if (i25 != i23) {
                                                        break;
                                                    }
                                                } else {
                                                    c25600l2 = c25600l4;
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
                                                c25600l4 = c25600l2;
                                                i18 = i12;
                                                i23 = 8;
                                            }
                                        } else {
                                            c25600l2 = c25600l4;
                                            i11 = length;
                                            i12 = i18;
                                        }
                                        zM2081b = c1185l.m2081b();
                                    } else {
                                        c25600l2 = c25600l4;
                                        i11 = length;
                                        i12 = i18;
                                        j10 = j12;
                                        C19981l.m26523e(obj4, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                        C25550S0 c25550s1 = (C25550S0) obj3;
                                        C25565a c25565a3 = c25550s1.f87826c;
                                        if (c25565a3 != null) {
                                            int iM31873c2 = c25609o1.m31873c(c25565a);
                                            int iM31837a2 = C25606n1.m31837a(iM31873c2, c25609o1.f87999b) + iM31873c2;
                                            int i29 = c25565a3.f87904a;
                                            if (iM31873c2 > i29 || i29 >= iM31837a2) {
                                                zM2081b = false;
                                            } else {
                                                arrayList.add(new Pair(c25550s1, obj4));
                                                zM2081b = z10;
                                            }
                                        } else {
                                            zM2081b = false;
                                        }
                                    }
                                    if (zM2081b) {
                                        c1184k.m2045l(i22);
                                    }
                                    i13 = 8;
                                } else {
                                    c25600l2 = c25600l4;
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
                                c25600l4 = c25600l2;
                                i18 = i12;
                            }
                            c25600l1 = c25600l4;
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
                            c25600l1 = c25600l4;
                            jArr = jArr2;
                            i10 = i18;
                        }
                        if (i10 == length) {
                            break;
                        }
                        i18 = i10 + 1;
                        z12 = z10;
                        jArr2 = jArr;
                        c25600l4 = c25600l1;
                    }
                } else {
                    z10 = true;
                    c25600l1 = c25600l4;
                }
            } else {
                z10 = true;
                c25600l1 = c25600l4;
                arrayList = C10085x.f36819a;
            }
            c25611p1 = c25611p0;
            c25611p1.f88029f = C10083v.m14465u0((Iterable) arrayList, (Collection) c25611p1.f88029f);
        } else {
            z10 = true;
            c25600l1 = c25600l4;
        }
        C25609o1 c25609o1M31790g = c25600l1.m31790g();
        try {
            c25609o1M31790g.m31874d();
            C25605n0<Object> c25605n0 = c25611p1.f88024a;
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            c25609o1M31790g.m31865S(126665345, c25605n0, c26305a, false);
            C25609o1.m31846z(c25609o1M31790g);
            c25609o1M31790g.m31867U(c25611p1.f88025b);
            List listM31850D = c25609o1.m31850D(c25611p1.f88028e, c25609o1M31790g);
            c25609o1M31790g.m31860N();
            c25609o1M31790g.m31879j();
            c25609o1M31790g.m31880k();
            c25609o1M31790g.m31875e(z10);
            C25600l1 c25600l5 = c25600l1;
            C25608o0 c25608o0 = new C25608o0(c25600l5);
            List list = listM31850D;
            if (!list.isEmpty()) {
                int size = list.size();
                int i32 = 0;
                while (true) {
                    if (i32 >= size) {
                        z11 = false;
                        break;
                    }
                    C25565a c25565a4 = (C25565a) listM31850D.get(i32);
                    if (c25600l5.m31791q(c25565a4)) {
                        int iM31787d = c25600l5.m31787d(c25565a4);
                        int iM31839c = C25606n1.m31839c(iM31787d, c25600l5.f87977a);
                        int i33 = iM31787d + 1;
                        if (((i33 < c25600l5.f87978b ? c25600l5.f87977a[(i33 * 5) + 4] : c25600l5.f87979c.length) - iM31839c > 0 ? c25600l5.f87979c[iM31839c] : c26305a) instanceof C25550S0) {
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
                return c25608o0;
            }
            a aVar = new a(interfaceC25536L, c25611p1);
            C25609o1 c25609o1M31790g2 = c25600l5.m31790g();
            try {
                C25550S0.a.m31710a(c25609o1M31790g2, listM31850D, aVar);
                Unit unit = Unit.f64582a;
                boolean z13 = true;
                return c25608o0;
            } finally {
                c25609o1M31790g2.m31875e(false);
            }
        } catch (Throwable th2) {
            c25609o1M31790g.m31875e(false);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: z0.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC25552T0 {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC25536L f88109a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C25611p0 f88110b;

        public a(InterfaceC25536L interfaceC25536L, C25611p0 c25611p0) {
            this.f88109a = interfaceC25536L;
            this.f88110b = c25611p0;
        }

        @Override // p984z0.InterfaceC25552T0
        /* JADX INFO: renamed from: i */
        public final EnumC25572c0 mo31659i(C25550S0 c25550s0, Object obj) {
            EnumC25572c0 enumC25572c0Mo31659i;
            InterfaceC25536L interfaceC25536L = this.f88109a;
            InterfaceC25552T0 interfaceC25552T0 = interfaceC25536L instanceof InterfaceC25552T0 ? (InterfaceC25552T0) interfaceC25536L : null;
            if (interfaceC25552T0 == null || (enumC25572c0Mo31659i = interfaceC25552T0.mo31659i(c25550s0, obj)) == null) {
                enumC25572c0Mo31659i = EnumC25572c0.IGNORED;
            }
            if (enumC25572c0Mo31659i != EnumC25572c0.IGNORED) {
                return enumC25572c0Mo31659i;
            }
            C25611p0 c25611p0 = this.f88110b;
            c25611p0.f88029f = C10083v.m14466v0(new Pair(c25550s0, obj), (Collection) c25611p0.f88029f);
            return EnumC25572c0.SCHEDULED;
        }

        @Override // p984z0.InterfaceC25552T0
        /* JADX INFO: renamed from: d */
        public final void mo31654d() {
        }

        @Override // p984z0.InterfaceC25552T0
        /* JADX INFO: renamed from: a */
        public final void mo31652a(Object obj) {
        }
    }
}
