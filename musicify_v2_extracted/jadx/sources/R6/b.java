package R6;

import B0.c;
import Hi.K;
import I.C1255o;
import I.InterfaceC1274y;
import O0.i;
import Re.Q;
import V0.L;
import com.airbnb.epoxy.k0;
import com.google.android.gms.internal.measurement.C4690s5;
import com.google.android.gms.internal.measurement.InterfaceC4683r5;
import com.google.android.gms.internal.measurement.L5;
import com.google.android.gms.internal.measurement.P5;
import gk.r;
import hk.T;
import kotlin.jvm.internal.l;
import p291o1.AbstractC5575m;
import p291o1.C5554b0;
import p291o1.C5571k;
import p291o1.E;
import p291o1.InterfaceC5569j;
import p291o1.K0;
import p291o1.L0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Q, k0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static W6.a f16945b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f16946c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f16947d = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16948a;

    public /* synthetic */ b(int i10) {
        this.f16948a = i10;
    }

    public static final T c(r json, K k10, char[] cArr) {
        l.g(json, "json");
        return new T(k10, cArr);
    }

    public static final i d(i iVar, float f10) {
        return f10 == 1.0f ? iVar : L.c(iVar, 0.0f, 0.0f, f10, 0.0f, null, true, 520187);
    }

    public static final float e(InterfaceC1274y interfaceC1274y, float f10, float f11) {
        return ((C1255o) interfaceC1274y.a().b(new C1255o(f10), new C1255o(f11))).f6810a;
    }

    public static int f(String str, String str2, boolean z10) {
        W6.a aVar = f16945b;
        if (aVar == null) {
            return 0;
        }
        return aVar.a(3, str, str2, null, z10);
    }

    public static synchronized void g() {
        W6.a aVar = f16945b;
        if (aVar != null) {
            aVar.getClass();
            ((Xh.a) aVar.f24791a).c(new V6.a(-2, 0, 0, "clear", "", false));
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
    public static final L0 h(i.c cVar, Object obj) {
        C5554b0 c5554b0;
        if (!cVar.f14367a.f14366H) {
            p234l1.a.b("visitAncestors called on an unattached node");
        }
        i.c cVar2 = cVar.f14367a.f14371e;
        E eG = C5571k.g(cVar);
        while (eG != null) {
            if ((eG.f66494i0.f66680f.f14370d & 262144) != 0) {
                while (cVar2 != null) {
                    if ((cVar2.f14369c & 262144) != 0) {
                        ?? B10 = cVar2;
                        ?? cVar3 = 0;
                        while (B10 != 0) {
                            if (B10 instanceof L0) {
                                L0 l10 = (L0) B10;
                                if (l.c(obj, l10.x())) {
                                    return l10;
                                }
                            } else if ((B10.f14369c & 262144) != 0 && (B10 instanceof AbstractC5575m)) {
                                i.c cVar4 = ((AbstractC5575m) B10).f66782M;
                                int i10 = 0;
                                B10 = B10;
                                cVar3 = cVar3;
                                while (cVar4 != null) {
                                    if ((cVar4.f14369c & 262144) != 0) {
                                        i10++;
                                        cVar3 = cVar3;
                                        if (i10 == 1) {
                                            B10 = cVar4;
                                        } else {
                                            if (cVar3 == 0) {
                                                cVar3 = new c(0, new i.c[16]);
                                            }
                                            if (B10 != 0) {
                                                cVar3.e(B10);
                                                B10 = 0;
                                            }
                                            cVar3.e(cVar4);
                                        }
                                    }
                                    cVar4 = cVar4.f14372f;
                                    B10 = B10;
                                    cVar3 = cVar3;
                                }
                                if (i10 == 1) {
                                }
                            }
                            B10 = C5571k.b(cVar3);
                        }
                    }
                    cVar2 = cVar2.f14371e;
                }
            }
            eG = eG.H();
            cVar2 = (eG == null || (c5554b0 = eG.f66494i0) == null) ? null : c5554b0.f66679e;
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
    public static final void i(InterfaceC5569j interfaceC5569j, Object obj, p308oi.l lVar) {
        C5554b0 c5554b0;
        if (!interfaceC5569j.g().f14366H) {
            p234l1.a.b("visitAncestors called on an unattached node");
        }
        i.c cVar = interfaceC5569j.g().f14371e;
        E eG = C5571k.g(interfaceC5569j);
        while (eG != null) {
            if ((eG.f66494i0.f66680f.f14370d & 262144) != 0) {
                while (cVar != null) {
                    if ((cVar.f14369c & 262144) != 0) {
                        ?? B10 = cVar;
                        ?? cVar2 = 0;
                        while (B10 != 0) {
                            if (B10 instanceof L0) {
                                L0 l10 = (L0) B10;
                                if (!(l.c(obj, l10.x()) ? ((Boolean) lVar.invoke(l10)).booleanValue() : true)) {
                                    return;
                                }
                            } else {
                                if (((B10.f14369c & 262144) != 0) && (B10 instanceof AbstractC5575m)) {
                                    i.c cVar3 = ((AbstractC5575m) B10).f66782M;
                                    int i10 = 0;
                                    B10 = B10;
                                    cVar2 = cVar2;
                                    while (cVar3 != null) {
                                        if ((cVar3.f14369c & 262144) != 0) {
                                            i10++;
                                            cVar2 = cVar2;
                                            if (i10 == 1) {
                                                B10 = cVar3;
                                            } else {
                                                if (cVar2 == 0) {
                                                    cVar2 = new c(0, new i.c[16]);
                                                }
                                                if (B10 != 0) {
                                                    cVar2.e(B10);
                                                    B10 = 0;
                                                }
                                                cVar2.e(cVar3);
                                            }
                                        }
                                        cVar3 = cVar3.f14372f;
                                        B10 = B10;
                                        cVar2 = cVar2;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                            }
                            B10 = C5571k.b(cVar2);
                        }
                    }
                    cVar = cVar.f14371e;
                }
            }
            eG = eG.H();
            cVar = (eG == null || (c5554b0 = eG.f66494i0) == null) ? null : c5554b0.f66679e;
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
    public static final void j(L0 l10, p308oi.l lVar) {
        C5554b0 c5554b0;
        i.c cVar = (i.c) l10;
        if (!cVar.f14367a.f14366H) {
            p234l1.a.b("visitAncestors called on an unattached node");
        }
        i.c cVar2 = cVar.f14367a.f14371e;
        E eG = C5571k.g(l10);
        while (eG != null) {
            if ((eG.f66494i0.f66680f.f14370d & 262144) != 0) {
                while (cVar2 != null) {
                    if ((cVar2.f14369c & 262144) != 0) {
                        ?? B10 = cVar2;
                        ?? cVar3 = 0;
                        while (B10 != 0) {
                            boolean zBooleanValue = true;
                            if (B10 instanceof L0) {
                                L0 l11 = (L0) B10;
                                if (l.c(l10.x(), l11.x()) && l10.getClass() == l11.getClass()) {
                                    zBooleanValue = ((Boolean) lVar.invoke(l11)).booleanValue();
                                }
                                if (!zBooleanValue) {
                                    return;
                                }
                            } else {
                                if (((B10.f14369c & 262144) != 0) && (B10 instanceof AbstractC5575m)) {
                                    i.c cVar4 = ((AbstractC5575m) B10).f66782M;
                                    int i10 = 0;
                                    B10 = B10;
                                    cVar3 = cVar3;
                                    while (cVar4 != null) {
                                        if ((cVar4.f14369c & 262144) != 0) {
                                            i10++;
                                            cVar3 = cVar3;
                                            if (i10 == 1) {
                                                B10 = cVar4;
                                            } else {
                                                if (cVar3 == 0) {
                                                    cVar3 = new c(0, new i.c[16]);
                                                }
                                                if (B10 != 0) {
                                                    cVar3.e(B10);
                                                    B10 = 0;
                                                }
                                                cVar3.e(cVar4);
                                            }
                                        }
                                        cVar4 = cVar4.f14372f;
                                        B10 = B10;
                                        cVar3 = cVar3;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                            }
                            B10 = C5571k.b(cVar3);
                        }
                    }
                    cVar2 = cVar2.f14371e;
                }
            }
            eG = eG.H();
            cVar2 = (eG == null || (c5554b0 = eG.f66494i0) == null) ? null : c5554b0.f66679e;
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
    public static final void k(InterfaceC5569j interfaceC5569j, String str, p308oi.l lVar) {
        if (!interfaceC5569j.g().f14366H) {
            p234l1.a.b("visitSubtreeIf called on an unattached node");
        }
        c cVar = new c(0, new i.c[16]);
        i.c cVar2 = interfaceC5569j.g().f14372f;
        if (cVar2 == null) {
            C5571k.a(cVar, interfaceC5569j.g());
        } else {
            cVar.e(cVar2);
        }
        while (true) {
            int i10 = cVar.f757c;
            if (i10 == 0) {
                return;
            }
            i.c cVar3 = (i.c) cVar.t(i10 - 1);
            if ((cVar3.f14370d & 262144) != 0) {
                i.c cVar4 = cVar3;
                while (true) {
                    if (cVar4 != null && cVar4.f14366H) {
                        if ((cVar4.f14369c & 262144) != 0) {
                            ?? B10 = cVar4;
                            ?? cVar5 = 0;
                            while (B10 != 0) {
                                if (B10 instanceof L0) {
                                    L0 l10 = (L0) B10;
                                    K0 k10 = str.equals(l10.x()) ? (K0) lVar.invoke(l10) : K0.ContinueTraversal;
                                    if (k10 != K0.CancelTraversal) {
                                        if (k10 == K0.SkipSubtreeAndContinueTraversal) {
                                            break;
                                        }
                                    } else {
                                        return;
                                    }
                                } else if ((B10.f14369c & 262144) != 0 && (B10 instanceof AbstractC5575m)) {
                                    i.c cVar6 = ((AbstractC5575m) B10).f66782M;
                                    int i11 = 0;
                                    B10 = B10;
                                    cVar5 = cVar5;
                                    while (cVar6 != null) {
                                        if ((cVar6.f14369c & 262144) != 0) {
                                            i11++;
                                            cVar5 = cVar5;
                                            if (i11 == 1) {
                                                B10 = cVar6;
                                            } else {
                                                if (cVar5 == 0) {
                                                    cVar5 = new c(0, new i.c[16]);
                                                }
                                                if (B10 != 0) {
                                                    cVar5.e(B10);
                                                    B10 = 0;
                                                }
                                                cVar5.e(cVar6);
                                            }
                                        }
                                        cVar6 = cVar6.f14372f;
                                        B10 = B10;
                                        cVar5 = cVar5;
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                B10 = C5571k.b(cVar5);
                            }
                        }
                        cVar4 = cVar4.f14372f;
                    }
                }
            }
            C5571k.a(cVar, cVar3);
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
    public static final void l(L0 l10, p308oi.l lVar) {
        if (!l10.g().f14366H) {
            p234l1.a.b("visitSubtreeIf called on an unattached node");
        }
        c cVar = new c(0, new i.c[16]);
        i.c cVar2 = l10.g().f14372f;
        if (cVar2 == null) {
            C5571k.a(cVar, l10.g());
        } else {
            cVar.e(cVar2);
        }
        while (true) {
            int i10 = cVar.f757c;
            if (i10 == 0) {
                return;
            }
            i.c cVar3 = (i.c) cVar.t(i10 - 1);
            if ((cVar3.f14370d & 262144) != 0) {
                i.c cVar4 = cVar3;
                while (true) {
                    if (cVar4 != null && cVar4.f14366H) {
                        if ((cVar4.f14369c & 262144) != 0) {
                            ?? B10 = cVar4;
                            ?? cVar5 = 0;
                            while (B10 != 0) {
                                if (B10 instanceof L0) {
                                    L0 l11 = (L0) B10;
                                    K0 k10 = (l.c(l10.x(), l11.x()) && l10.getClass() == l11.getClass()) ? (K0) lVar.invoke(l11) : K0.ContinueTraversal;
                                    if (k10 != K0.CancelTraversal) {
                                        if (k10 == K0.SkipSubtreeAndContinueTraversal) {
                                            break;
                                        }
                                    } else {
                                        return;
                                    }
                                } else if ((B10.f14369c & 262144) != 0 && (B10 instanceof AbstractC5575m)) {
                                    i.c cVar6 = ((AbstractC5575m) B10).f66782M;
                                    int i11 = 0;
                                    B10 = B10;
                                    cVar5 = cVar5;
                                    while (cVar6 != null) {
                                        if ((cVar6.f14369c & 262144) != 0) {
                                            i11++;
                                            cVar5 = cVar5;
                                            if (i11 == 1) {
                                                B10 = cVar6;
                                            } else {
                                                if (cVar5 == 0) {
                                                    cVar5 = new c(0, new i.c[16]);
                                                }
                                                if (B10 != 0) {
                                                    cVar5.e(B10);
                                                    B10 = 0;
                                                }
                                                cVar5.e(cVar6);
                                            }
                                        }
                                        cVar6 = cVar6.f14372f;
                                        B10 = B10;
                                        cVar5 = cVar5;
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                B10 = C5571k.b(cVar5);
                            }
                        }
                        cVar4 = cVar4.f14372f;
                    }
                }
            }
            C5571k.a(cVar, cVar3);
        }
    }

    public static void m(String str, String str2) {
        W6.a aVar = f16945b;
        if (aVar == null) {
            return;
        }
        aVar.a(5, str, str2, null, false);
    }

    public static boolean n(byte b10) {
        return b10 > -65;
    }

    @Override // Re.Q
    public Object a() {
        switch (this.f16948a) {
            case 2:
                return Boolean.valueOf(((P5) L5.f53551b.get()).a());
            default:
                return Long.valueOf(((InterfaceC4683r5) C4690s5.f53879b.get()).f());
        }
    }

    @Override // com.airbnb.epoxy.k0
    public void stop() {
    }

    @Override // com.airbnb.epoxy.k0
    public void b(String str) {
    }
}
