package p363R6;

import com.airbnb.epoxy.InterfaceC10431k0;
import com.google.android.gms.internal.measurement.C17013L5;
import com.google.android.gms.internal.measurement.C17249s5;
import com.google.android.gms.internal.measurement.InterfaceC17041P5;
import com.google.android.gms.internal.measurement.InterfaceC17242r5;
import hk.C18986T;
import kotlin.jvm.internal.C19981l;
import p022B0.C0212c;
import p168Hi.C1987K;
import p170I.C2134o;
import p170I.InterfaceC2164y;
import p294O0.InterfaceC4280i;
import p371Re.InterfaceC5193Q;
import p438V0.C6966L;
import p444V6.C7047a;
import p464W6.C7418a;
import p494Xh.C7845a;
import p660gk.C18823r;
import p741l1.C20115a;
import p786o1.AbstractC21012m;
import p786o1.C20956E;
import p786o1.C20991b0;
import p786o1.C21008k;
import p786o1.EnumC20969K0;
import p786o1.InterfaceC20971L0;
import p786o1.InterfaceC21006j;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: R6.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5033b implements InterfaceC5193Q, InterfaceC10431k0 {

    /* JADX INFO: renamed from: b */
    public static C7418a f17161b = null;

    /* JADX INFO: renamed from: c */
    public static String f17162c = null;

    /* JADX INFO: renamed from: d */
    public static boolean f17163d = false;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17164a;

    public /* synthetic */ C5033b(int i10) {
        this.f17164a = i10;
    }

    /* JADX INFO: renamed from: c */
    public static final C18986T m7327c(C18823r json, C1987K c1987k, char[] cArr) {
        C19981l.m26525g(json, "json");
        return new C18986T(c1987k, cArr);
    }

    /* JADX INFO: renamed from: d */
    public static final InterfaceC4280i m7328d(InterfaceC4280i interfaceC4280i, float f10) {
        return f10 == 1.0f ? interfaceC4280i : C6966L.m9338c(interfaceC4280i, 0.0f, 0.0f, f10, 0.0f, null, true, 520187);
    }

    /* JADX INFO: renamed from: e */
    public static final float m7329e(InterfaceC2164y interfaceC2164y, float f10, float f11) {
        return ((C2134o) interfaceC2164y.mo3540a().m3520b(new C2134o(f10), new C2134o(f11))).f6875a;
    }

    /* JADX INFO: renamed from: f */
    public static int m7330f(String str, String str2, boolean z10) {
        C7418a c7418a = f17161b;
        if (c7418a == null) {
            return 0;
        }
        return c7418a.m9859a(3, str, str2, null, z10);
    }

    /* JADX INFO: renamed from: g */
    public static synchronized void m7331g() {
        C7418a c7418a = f17161b;
        if (c7418a != null) {
            c7418a.getClass();
            ((C7845a) c7418a.f25121a).mo1744c(new C7047a(-2, 0, 0, "clear", "", false));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX INFO: renamed from: h */
    public static final InterfaceC20971L0 m7332h(InterfaceC4280i.c cVar, Object obj) {
        C20991b0 c20991b0;
        if (!cVar.f14549a.f14548H) {
            C20115a.m26657b("visitAncestors called on an unattached node");
        }
        InterfaceC4280i.c cVar2 = cVar.f14549a.f14553e;
        C20956E c20956eM27770g = C21008k.m27770g(cVar);
        while (c20956eM27770g != null) {
            if ((c20956eM27770g.f68163i0.f68354f.f14552d & 262144) != 0) {
                while (cVar2 != null) {
                    if ((cVar2.f14551c & 262144) != 0) {
                        ?? M27765b = cVar2;
                        ?? c0212c = 0;
                        while (M27765b != 0) {
                            if (M27765b instanceof InterfaceC20971L0) {
                                InterfaceC20971L0 interfaceC20971L0 = (InterfaceC20971L0) M27765b;
                                if (C19981l.m26521c(obj, interfaceC20971L0.mo4831x())) {
                                    return interfaceC20971L0;
                                }
                            } else if ((M27765b.f14551c & 262144) != 0 && (M27765b instanceof AbstractC21012m)) {
                                InterfaceC4280i.c cVar3 = ((AbstractC21012m) M27765b).f68456M;
                                int i10 = 0;
                                M27765b = M27765b;
                                c0212c = c0212c;
                                while (cVar3 != null) {
                                    if ((cVar3.f14551c & 262144) != 0) {
                                        i10++;
                                        c0212c = c0212c;
                                        if (i10 == 1) {
                                            M27765b = cVar3;
                                        } else {
                                            if (c0212c == 0) {
                                                c0212c = new C0212c(0, new InterfaceC4280i.c[16]);
                                            }
                                            if (M27765b != 0) {
                                                c0212c.m403e(M27765b);
                                                M27765b = 0;
                                            }
                                            c0212c.m403e(cVar3);
                                        }
                                    }
                                    cVar3 = cVar3.f14554f;
                                    M27765b = M27765b;
                                    c0212c = c0212c;
                                }
                                if (i10 == 1) {
                                }
                            }
                            M27765b = C21008k.m27765b(c0212c);
                        }
                    }
                    cVar2 = cVar2.f14553e;
                }
            }
            c20956eM27770g = c20956eM27770g.m27563H();
            cVar2 = (c20956eM27770g == null || (c20991b0 = c20956eM27770g.f68163i0) == null) ? null : c20991b0.f68353e;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX INFO: renamed from: i */
    public static final void m7333i(InterfaceC21006j interfaceC21006j, Object obj, InterfaceC21233l interfaceC21233l) {
        C20991b0 c20991b0;
        if (!interfaceC21006j.mo6438g().f14548H) {
            C20115a.m26657b("visitAncestors called on an unattached node");
        }
        InterfaceC4280i.c cVar = interfaceC21006j.mo6438g().f14553e;
        C20956E c20956eM27770g = C21008k.m27770g(interfaceC21006j);
        while (c20956eM27770g != null) {
            if ((c20956eM27770g.f68163i0.f68354f.f14552d & 262144) != 0) {
                while (cVar != null) {
                    if ((cVar.f14551c & 262144) != 0) {
                        ?? M27765b = cVar;
                        ?? c0212c = 0;
                        while (M27765b != 0) {
                            if (M27765b instanceof InterfaceC20971L0) {
                                InterfaceC20971L0 interfaceC20971L0 = (InterfaceC20971L0) M27765b;
                                if (!(C19981l.m26521c(obj, interfaceC20971L0.mo4831x()) ? ((Boolean) interfaceC21233l.invoke(interfaceC20971L0)).booleanValue() : true)) {
                                    return;
                                }
                            } else {
                                if (((M27765b.f14551c & 262144) != 0) && (M27765b instanceof AbstractC21012m)) {
                                    InterfaceC4280i.c cVar2 = ((AbstractC21012m) M27765b).f68456M;
                                    int i10 = 0;
                                    M27765b = M27765b;
                                    c0212c = c0212c;
                                    while (cVar2 != null) {
                                        if ((cVar2.f14551c & 262144) != 0) {
                                            i10++;
                                            c0212c = c0212c;
                                            if (i10 == 1) {
                                                M27765b = cVar2;
                                            } else {
                                                if (c0212c == 0) {
                                                    c0212c = new C0212c(0, new InterfaceC4280i.c[16]);
                                                }
                                                if (M27765b != 0) {
                                                    c0212c.m403e(M27765b);
                                                    M27765b = 0;
                                                }
                                                c0212c.m403e(cVar2);
                                            }
                                        }
                                        cVar2 = cVar2.f14554f;
                                        M27765b = M27765b;
                                        c0212c = c0212c;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                            }
                            M27765b = C21008k.m27765b(c0212c);
                        }
                    }
                    cVar = cVar.f14553e;
                }
            }
            c20956eM27770g = c20956eM27770g.m27563H();
            cVar = (c20956eM27770g == null || (c20991b0 = c20956eM27770g.f68163i0) == null) ? null : c20991b0.f68353e;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, o1.L0, o1.j] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX INFO: renamed from: j */
    public static final void m7334j(InterfaceC20971L0 interfaceC20971L0, InterfaceC21233l interfaceC21233l) {
        C20991b0 c20991b0;
        InterfaceC4280i.c cVar = (InterfaceC4280i.c) interfaceC20971L0;
        if (!cVar.f14549a.f14548H) {
            C20115a.m26657b("visitAncestors called on an unattached node");
        }
        InterfaceC4280i.c cVar2 = cVar.f14549a.f14553e;
        C20956E c20956eM27770g = C21008k.m27770g(interfaceC20971L0);
        while (c20956eM27770g != null) {
            if ((c20956eM27770g.f68163i0.f68354f.f14552d & 262144) != 0) {
                while (cVar2 != null) {
                    if ((cVar2.f14551c & 262144) != 0) {
                        ?? M27765b = cVar2;
                        ?? c0212c = 0;
                        while (M27765b != 0) {
                            boolean zBooleanValue = true;
                            if (M27765b instanceof InterfaceC20971L0) {
                                InterfaceC20971L0 interfaceC20971L1 = (InterfaceC20971L0) M27765b;
                                if (C19981l.m26521c(interfaceC20971L0.mo4831x(), interfaceC20971L1.mo4831x()) && interfaceC20971L0.getClass() == interfaceC20971L1.getClass()) {
                                    zBooleanValue = ((Boolean) interfaceC21233l.invoke(interfaceC20971L1)).booleanValue();
                                }
                                if (!zBooleanValue) {
                                    return;
                                }
                            } else {
                                if (((M27765b.f14551c & 262144) != 0) && (M27765b instanceof AbstractC21012m)) {
                                    InterfaceC4280i.c cVar3 = ((AbstractC21012m) M27765b).f68456M;
                                    int i10 = 0;
                                    M27765b = M27765b;
                                    c0212c = c0212c;
                                    while (cVar3 != null) {
                                        if ((cVar3.f14551c & 262144) != 0) {
                                            i10++;
                                            c0212c = c0212c;
                                            if (i10 == 1) {
                                                M27765b = cVar3;
                                            } else {
                                                if (c0212c == 0) {
                                                    c0212c = new C0212c(0, new InterfaceC4280i.c[16]);
                                                }
                                                if (M27765b != 0) {
                                                    c0212c.m403e(M27765b);
                                                    M27765b = 0;
                                                }
                                                c0212c.m403e(cVar3);
                                            }
                                        }
                                        cVar3 = cVar3.f14554f;
                                        M27765b = M27765b;
                                        c0212c = c0212c;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                            }
                            M27765b = C21008k.m27765b(c0212c);
                        }
                    }
                    cVar2 = cVar2.f14553e;
                }
            }
            c20956eM27770g = c20956eM27770g.m27563H();
            cVar2 = (c20956eM27770g == null || (c20991b0 = c20956eM27770g.f68163i0) == null) ? null : c20991b0.f68353e;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX INFO: renamed from: k */
    public static final void m7335k(InterfaceC21006j interfaceC21006j, String str, InterfaceC21233l interfaceC21233l) {
        if (!interfaceC21006j.mo6438g().f14548H) {
            C20115a.m26657b("visitSubtreeIf called on an unattached node");
        }
        C0212c c0212c = new C0212c(0, new InterfaceC4280i.c[16]);
        InterfaceC4280i.c cVar = interfaceC21006j.mo6438g().f14554f;
        if (cVar == null) {
            C21008k.m27764a(c0212c, interfaceC21006j.mo6438g());
        } else {
            c0212c.m403e(cVar);
        }
        while (true) {
            int i10 = c0212c.f734c;
            if (i10 == 0) {
                return;
            }
            InterfaceC4280i.c cVar2 = (InterfaceC4280i.c) c0212c.m412t(i10 - 1);
            if ((cVar2.f14552d & 262144) != 0) {
                InterfaceC4280i.c cVar3 = cVar2;
                while (true) {
                    if (cVar3 != null && cVar3.f14548H) {
                        if ((cVar3.f14551c & 262144) != 0) {
                            ?? M27765b = cVar3;
                            ?? c0212c2 = 0;
                            while (M27765b != 0) {
                                if (M27765b instanceof InterfaceC20971L0) {
                                    InterfaceC20971L0 interfaceC20971L0 = (InterfaceC20971L0) M27765b;
                                    EnumC20969K0 enumC20969K0 = str.equals(interfaceC20971L0.mo4831x()) ? (EnumC20969K0) interfaceC21233l.invoke(interfaceC20971L0) : EnumC20969K0.ContinueTraversal;
                                    if (enumC20969K0 != EnumC20969K0.CancelTraversal) {
                                        if (enumC20969K0 == EnumC20969K0.SkipSubtreeAndContinueTraversal) {
                                            break;
                                        }
                                    } else {
                                        return;
                                    }
                                } else if ((M27765b.f14551c & 262144) != 0 && (M27765b instanceof AbstractC21012m)) {
                                    InterfaceC4280i.c cVar4 = ((AbstractC21012m) M27765b).f68456M;
                                    int i11 = 0;
                                    M27765b = M27765b;
                                    c0212c2 = c0212c2;
                                    while (cVar4 != null) {
                                        if ((cVar4.f14551c & 262144) != 0) {
                                            i11++;
                                            c0212c2 = c0212c2;
                                            if (i11 == 1) {
                                                M27765b = cVar4;
                                            } else {
                                                if (c0212c2 == 0) {
                                                    c0212c2 = new C0212c(0, new InterfaceC4280i.c[16]);
                                                }
                                                if (M27765b != 0) {
                                                    c0212c2.m403e(M27765b);
                                                    M27765b = 0;
                                                }
                                                c0212c2.m403e(cVar4);
                                            }
                                        }
                                        cVar4 = cVar4.f14554f;
                                        M27765b = M27765b;
                                        c0212c2 = c0212c2;
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                M27765b = C21008k.m27765b(c0212c2);
                            }
                        }
                        cVar3 = cVar3.f14554f;
                    }
                }
            }
            C21008k.m27764a(c0212c, cVar2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX INFO: renamed from: l */
    public static final void m7336l(InterfaceC20971L0 interfaceC20971L0, InterfaceC21233l interfaceC21233l) {
        if (!interfaceC20971L0.mo6438g().f14548H) {
            C20115a.m26657b("visitSubtreeIf called on an unattached node");
        }
        C0212c c0212c = new C0212c(0, new InterfaceC4280i.c[16]);
        InterfaceC4280i.c cVar = interfaceC20971L0.mo6438g().f14554f;
        if (cVar == null) {
            C21008k.m27764a(c0212c, interfaceC20971L0.mo6438g());
        } else {
            c0212c.m403e(cVar);
        }
        while (true) {
            int i10 = c0212c.f734c;
            if (i10 == 0) {
                return;
            }
            InterfaceC4280i.c cVar2 = (InterfaceC4280i.c) c0212c.m412t(i10 - 1);
            if ((cVar2.f14552d & 262144) != 0) {
                InterfaceC4280i.c cVar3 = cVar2;
                while (true) {
                    if (cVar3 != null && cVar3.f14548H) {
                        if ((cVar3.f14551c & 262144) != 0) {
                            ?? M27765b = cVar3;
                            ?? c0212c2 = 0;
                            while (M27765b != 0) {
                                if (M27765b instanceof InterfaceC20971L0) {
                                    InterfaceC20971L0 interfaceC20971L1 = (InterfaceC20971L0) M27765b;
                                    EnumC20969K0 enumC20969K0 = (C19981l.m26521c(interfaceC20971L0.mo4831x(), interfaceC20971L1.mo4831x()) && interfaceC20971L0.getClass() == interfaceC20971L1.getClass()) ? (EnumC20969K0) interfaceC21233l.invoke(interfaceC20971L1) : EnumC20969K0.ContinueTraversal;
                                    if (enumC20969K0 != EnumC20969K0.CancelTraversal) {
                                        if (enumC20969K0 == EnumC20969K0.SkipSubtreeAndContinueTraversal) {
                                            break;
                                        }
                                    } else {
                                        return;
                                    }
                                } else if ((M27765b.f14551c & 262144) != 0 && (M27765b instanceof AbstractC21012m)) {
                                    InterfaceC4280i.c cVar4 = ((AbstractC21012m) M27765b).f68456M;
                                    int i11 = 0;
                                    M27765b = M27765b;
                                    c0212c2 = c0212c2;
                                    while (cVar4 != null) {
                                        if ((cVar4.f14551c & 262144) != 0) {
                                            i11++;
                                            c0212c2 = c0212c2;
                                            if (i11 == 1) {
                                                M27765b = cVar4;
                                            } else {
                                                if (c0212c2 == 0) {
                                                    c0212c2 = new C0212c(0, new InterfaceC4280i.c[16]);
                                                }
                                                if (M27765b != 0) {
                                                    c0212c2.m403e(M27765b);
                                                    M27765b = 0;
                                                }
                                                c0212c2.m403e(cVar4);
                                            }
                                        }
                                        cVar4 = cVar4.f14554f;
                                        M27765b = M27765b;
                                        c0212c2 = c0212c2;
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                M27765b = C21008k.m27765b(c0212c2);
                            }
                        }
                        cVar3 = cVar3.f14554f;
                    }
                }
            }
            C21008k.m27764a(c0212c, cVar2);
        }
    }

    /* JADX INFO: renamed from: m */
    public static void m7337m(String str, String str2) {
        C7418a c7418a = f17161b;
        if (c7418a == null) {
            return;
        }
        c7418a.m9859a(5, str, str2, null, false);
    }

    /* JADX INFO: renamed from: n */
    public static boolean m7338n(byte b10) {
        return b10 > -65;
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f17164a) {
            case 2:
                return Boolean.valueOf(((InterfaceC17041P5) C17013L5.f54994b.get()).mo21013a());
            default:
                return Long.valueOf(((InterfaceC17242r5) C17249s5.f55324b.get()).mo21675f());
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10431k0
    public void stop() {
    }

    @Override // com.airbnb.epoxy.InterfaceC10431k0
    /* JADX INFO: renamed from: b */
    public void mo7339b(String str) {
    }
}
