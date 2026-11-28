package p447w1;

import B0.c;
import Gj.C1149a;
import O0.i;
import U0.d;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p042bi.v;
import p042bi.x;
import p291o1.AbstractC5558d0;
import p291o1.AbstractC5575m;
import p291o1.C5571k;
import p291o1.E;
import p291o1.G0;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i.c f80186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f80187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final E f80188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C6562q f80189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f80190e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public y f80191f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f80192g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends i.c implements G0 {

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public final /* synthetic */ n f80193L;

        /* JADX WARN: Multi-variable type inference failed */
        public a(l<? super L, Unit> lVar) {
            this.f80193L = (n) lVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.internal.n, oi.l] */
        @Override // p291o1.G0
        public final void I0(L l) {
            this.f80193L.invoke(l);
        }
    }

    public y(i.c cVar, boolean z10, E e10, C6562q c6562q) {
        this.f80186a = cVar;
        this.f80187b = z10;
        this.f80188c = e10;
        this.f80189d = c6562q;
        this.f80192g = e10.f66480b;
    }

    public static /* synthetic */ List j(int i10, y yVar) {
        return yVar.i((i10 & 1) != 0 ? !yVar.f80187b : false, (i10 & 2) == 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v9 */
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
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v7 */
    public final d a(AbstractC5558d0 abstractC5558d0) {
        ?? B10;
        y yVarL = l();
        if (yVarL == null) {
            return d.f21744e;
        }
        i.c cVar = yVarL.f80188c.f66494i0.f66680f;
        if ((cVar.f14370d & 8) == 0) {
            B10 = 0;
            break;
        }
        loop0: while (true) {
            if (cVar != null) {
                if ((cVar.f14369c & 8) != 0) {
                    B10 = cVar;
                    ?? cVar2 = 0;
                    while (B10 != 0) {
                        if (B10 instanceof G0) {
                            if (((G0) B10).w()) {
                                break loop0;
                            }
                        } else if ((B10.f14369c & 8) != 0 && (B10 instanceof AbstractC5575m)) {
                            i.c cVar3 = ((AbstractC5575m) B10).f66782M;
                            int i10 = 0;
                            B10 = B10;
                            cVar2 = cVar2;
                            while (cVar3 != null) {
                                if ((cVar3.f14369c & 8) != 0) {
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
                        B10 = C5571k.b(cVar2);
                    }
                }
                if ((cVar.f14370d & 8) != 0) {
                    cVar = cVar.f14372f;
                }
            }
            B10 = 0;
            break;
        }
        G0 g10 = (G0) B10;
        AbstractC5558d0 abstractC5558d0E = g10 != null ? C5571k.e(g10, 8) : null;
        return abstractC5558d0E == null ? yVarL.a(abstractC5558d0) : abstractC5558d0E.N(abstractC5558d0, true);
    }

    public final y b(C6557l c6557l, l<? super L, Unit> lVar) {
        C6562q c6562q = new C6562q();
        c6562q.f80180c = false;
        c6562q.f80181d = false;
        lVar.invoke(c6562q);
        y yVar = new y(new a(lVar), false, new E(true, this.f80192g + (c6557l != null ? 1000000000 : 2000000000)), c6562q);
        yVar.f80190e = true;
        yVar.f80191f = this;
        return yVar;
    }

    public final void c(E e10, ArrayList arrayList) {
        c<E> cVarJ = e10.J();
        E[] eArr = cVarJ.f755a;
        int i10 = cVarJ.f757c;
        for (int i11 = 0; i11 < i10; i11++) {
            E e11 = eArr[i11];
            if (e11.b() && !e11.f66507t0) {
                if (e11.f66494i0.d(8)) {
                    arrayList.add(z.a(e11, this.f80187b));
                } else {
                    c(e11, arrayList);
                }
            }
        }
    }

    public final AbstractC5558d0 d() {
        if (!this.f80190e) {
            G0 g0F = f();
            return g0F != null ? C5571k.e(g0F, 8) : this.f80188c.f66494i0.f66677c;
        }
        y yVarL = l();
        if (yVarL != null) {
            return yVarL.d();
        }
        return null;
    }

    public final void e(ArrayList arrayList, ArrayList arrayList2) {
        q(arrayList, false);
        int size = arrayList.size();
        for (int size2 = arrayList.size(); size2 < size; size2++) {
            y yVar = (y) arrayList.get(size2);
            if (yVar.n()) {
                arrayList2.add(yVar);
            } else if (!yVar.f80189d.f80181d) {
                yVar.e(arrayList, arrayList2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r5v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v3, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r7v10 */
    public final G0 f() {
        ?? B10;
        boolean z10 = this.f80189d.f80180c;
        E e10 = this.f80188c;
        ?? r10 = 0;
        r10 = 0;
        r10 = 0;
        r10 = 0;
        if (!z10) {
            i.c cVar = e10.f66494i0.f66680f;
            if ((cVar.f14370d & 8) != 0) {
                loop3: while (cVar != null) {
                    if ((cVar.f14369c & 8) != 0) {
                        B10 = cVar;
                        ?? cVar2 = 0;
                        while (true) {
                            if (B10 != 0) {
                                if (B10 instanceof G0) {
                                    if (((G0) B10).w()) {
                                        r10 = B10;
                                    }
                                } else if ((B10.f14369c & 8) != 0 && (B10 instanceof AbstractC5575m)) {
                                    i.c cVar3 = ((AbstractC5575m) B10).f66782M;
                                    int i10 = 0;
                                    B10 = B10;
                                    cVar2 = cVar2;
                                    while (cVar3 != null) {
                                        if ((cVar3.f14369c & 8) != 0) {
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
                                B10 = C5571k.b(cVar2);
                            }
                        }
                    }
                    if ((cVar.f14370d & 8) == 0) {
                        break;
                    }
                    cVar = cVar.f14372f;
                }
            }
        } else {
            i.c cVar4 = e10.f66494i0.f66680f;
            if ((cVar4.f14370d & 8) != 0) {
                B10 = 0;
                while (cVar4 != null) {
                    if ((cVar4.f14369c & 8) != 0) {
                        ?? B11 = cVar4;
                        ?? cVar5 = 0;
                        while (B11 != 0) {
                            if (B11 instanceof G0) {
                                G0 g10 = (G0) B11;
                                if (g10.w()) {
                                    if (g10.X1()) {
                                        return g10;
                                    }
                                    if (B10 == 0) {
                                        B10 = g10;
                                    }
                                }
                            } else if ((B11.f14369c & 8) != 0 && (B11 instanceof AbstractC5575m)) {
                                i.c cVar6 = ((AbstractC5575m) B11).f66782M;
                                int i11 = 0;
                                B11 = B11;
                                cVar5 = cVar5;
                                while (cVar6 != null) {
                                    if ((cVar6.f14369c & 8) != 0) {
                                        i11++;
                                        cVar5 = cVar5;
                                        if (i11 == 1) {
                                            B11 = cVar6;
                                        } else {
                                            if (cVar5 == 0) {
                                                cVar5 = new c(0, new i.c[16]);
                                            }
                                            if (B11 != 0) {
                                                cVar5.e(B11);
                                                B11 = 0;
                                            }
                                            cVar5.e(cVar6);
                                        }
                                    }
                                    cVar6 = cVar6.f14372f;
                                    B11 = B11;
                                    cVar5 = cVar5;
                                }
                                if (i11 == 1) {
                                }
                            }
                            B11 = C5571k.b(cVar5);
                        }
                    }
                    if ((cVar4.f14370d & 8) == 0) {
                        break;
                    }
                    cVar4 = cVar4.f14372f;
                    B10 = B10;
                }
                r10 = B10;
            }
        }
        return (G0) r10;
    }

    public final d g() {
        AbstractC5558d0 abstractC5558d0D = d();
        if (abstractC5558d0D != null) {
            if (!abstractC5558d0D.n1().f14366H) {
                abstractC5558d0D = null;
            }
            if (abstractC5558d0D != null) {
                return C1149a.m(abstractC5558d0D).N(abstractC5558d0D, true);
            }
        }
        return d.f21744e;
    }

    public final d h() {
        AbstractC5558d0 abstractC5558d0D = d();
        if (abstractC5558d0D != null) {
            if (!abstractC5558d0D.n1().f14366H) {
                abstractC5558d0D = null;
            }
            if (abstractC5558d0D != null) {
                return C1149a.g(abstractC5558d0D, true);
            }
        }
        return d.f21744e;
    }

    public final List i(boolean z10, boolean z11) {
        if (!z10 && this.f80189d.f80181d) {
            return x.f36258a;
        }
        ArrayList arrayList = new ArrayList();
        if (!n()) {
            return q(arrayList, z11);
        }
        ArrayList arrayList2 = new ArrayList();
        e(arrayList, arrayList2);
        return arrayList2;
    }

    public final C6562q k() {
        boolean zN = n();
        C6562q c6562q = this.f80189d;
        if (!zN) {
            return c6562q;
        }
        C6562q c6562qF = c6562q.f();
        p(new ArrayList(), c6562qF);
        return c6562qF;
    }

    public final y l() {
        E eH;
        y yVar = this.f80191f;
        if (yVar != null) {
            return yVar;
        }
        E e10 = this.f80188c;
        boolean z10 = this.f80187b;
        if (!z10) {
            eH = null;
            break;
        }
        eH = e10.H();
        while (true) {
            if (eH == null) {
                eH = null;
                break;
            }
            C6562q c6562qU = eH.u();
            if (c6562qU != null && c6562qU.f80180c) {
                break;
            }
            eH = eH.H();
        }
        if (eH == null) {
            for (E eH2 = e10.H(); eH2 != null; eH2 = eH2.H()) {
                if (eH2.f66494i0.d(8)) {
                    eH = eH2;
                }
            }
            eH = null;
        }
        if (eH == null) {
            return null;
        }
        return z.a(eH, z10);
    }

    public final C6562q m() {
        return this.f80189d;
    }

    public final boolean n() {
        return this.f80187b && this.f80189d.f80180c;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:? A[RETURN, SYNTHETIC] */
    public final boolean o() {
        if (this.f80190e || !j(4, this).isEmpty()) {
            return false;
        }
        E eH = this.f80188c.H();
        while (eH != null) {
            C6562q c6562qU = eH.u();
            if (c6562qU != null && c6562qU.f80180c) {
                if (eH == null) {
                    return true;
                }
                return false;
            }
            eH = eH.H();
        }
        eH = null;
        if (eH == null) {
            return true;
        }
        return false;
    }

    public final void p(ArrayList arrayList, C6562q c6562q) {
        if (this.f80189d.f80181d) {
            return;
        }
        q(arrayList, false);
        int size = arrayList.size();
        for (int size2 = arrayList.size(); size2 < size; size2++) {
            y yVar = (y) arrayList.get(size2);
            if (!yVar.n()) {
                c6562q.s(yVar.f80189d);
                yVar.p(arrayList, c6562q);
            }
        }
    }

    public final List q(ArrayList arrayList, boolean z10) {
        if (this.f80190e) {
            return x.f36258a;
        }
        c(this.f80188c, arrayList);
        if (z10) {
            K<C6557l> k10 = D.f80088y;
            C6562q c6562q = this.f80189d;
            C6557l c6557l = (C6557l) r.a(c6562q, k10);
            if (c6557l != null && c6562q.f80180c && !arrayList.isEmpty()) {
                arrayList.add(b(c6557l, new w(c6557l)));
            }
            K<List<String>> k11 = D.f80066a;
            if (c6562q.f80178a.b(k11) && !arrayList.isEmpty() && c6562q.f80180c) {
                List list = (List) r.a(c6562q, k11);
                String str = list != null ? (String) v.d0(list) : null;
                if (str != null) {
                    arrayList.add(0, b(null, new x(str)));
                }
            }
        }
        return arrayList;
    }
}
