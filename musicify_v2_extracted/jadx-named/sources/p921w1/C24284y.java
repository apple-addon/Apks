package p921w1;

import bi.C10083v;
import bi.C10085x;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p022B0.C0212c;
import p149Gj.C1710a;
import p294O0.InterfaceC4280i;
import p419U0.C6544d;
import p786o1.AbstractC20995d0;
import p786o1.AbstractC21012m;
import p786o1.C20956E;
import p786o1.C21008k;
import p786o1.InterfaceC20961G0;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: w1.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24284y {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c f82013a;

    /* JADX INFO: renamed from: b */
    public final boolean f82014b;

    /* JADX INFO: renamed from: c */
    public final C20956E f82015c;

    /* JADX INFO: renamed from: d */
    public final C24276q f82016d;

    /* JADX INFO: renamed from: e */
    public boolean f82017e;

    /* JADX INFO: renamed from: f */
    public C24284y f82018f;

    /* JADX INFO: renamed from: g */
    public final int f82019g;

    /* JADX INFO: renamed from: w1.y$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends InterfaceC4280i.c implements InterfaceC20961G0 {

        /* JADX INFO: renamed from: L */
        public final /* synthetic */ AbstractC19983n f82020L;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC21233l<? super InterfaceC24253L, Unit> interfaceC21233l) {
            this.f82020L = (AbstractC19983n) interfaceC21233l;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.internal.n, oi.l] */
        @Override // p786o1.InterfaceC20961G0
        /* JADX INFO: renamed from: I0 */
        public final void mo4787I0(InterfaceC24253L interfaceC24253L) {
            this.f82020L.invoke(interfaceC24253L);
        }
    }

    public C24284y(InterfaceC4280i.c cVar, boolean z10, C20956E c20956e, C24276q c24276q) {
        this.f82013a = cVar;
        this.f82014b = z10;
        this.f82015c = c20956e;
        this.f82016d = c24276q;
        this.f82019g = c20956e.f68149b;
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ List m30494j(int i10, C24284y c24284y) {
        return c24284y.m30503i((i10 & 1) != 0 ? !c24284y.f82014b : false, (i10 & 2) == 0);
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
    /* JADX INFO: renamed from: a */
    public final C6544d m30495a(AbstractC20995d0 abstractC20995d0) {
        ?? M27765b;
        C24284y c24284yM30505l = m30505l();
        if (c24284yM30505l == null) {
            return C6544d.f22020e;
        }
        InterfaceC4280i.c cVar = c24284yM30505l.f82015c.f68163i0.f68354f;
        if ((cVar.f14552d & 8) == 0) {
            M27765b = 0;
            break;
        }
        loop0: while (true) {
            if (cVar != null) {
                if ((cVar.f14551c & 8) != 0) {
                    M27765b = cVar;
                    ?? c0212c = 0;
                    while (M27765b != 0) {
                        if (M27765b instanceof InterfaceC20961G0) {
                            if (((InterfaceC20961G0) M27765b).mo4789w()) {
                                break loop0;
                            }
                        } else if ((M27765b.f14551c & 8) != 0 && (M27765b instanceof AbstractC21012m)) {
                            InterfaceC4280i.c cVar2 = ((AbstractC21012m) M27765b).f68456M;
                            int i10 = 0;
                            M27765b = M27765b;
                            c0212c = c0212c;
                            while (cVar2 != null) {
                                if ((cVar2.f14551c & 8) != 0) {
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
                        M27765b = C21008k.m27765b(c0212c);
                    }
                }
                if ((cVar.f14552d & 8) != 0) {
                    cVar = cVar.f14554f;
                }
            }
            M27765b = 0;
            break;
        }
        InterfaceC20961G0 interfaceC20961G0 = (InterfaceC20961G0) M27765b;
        AbstractC20995d0 abstractC20995d0M27768e = interfaceC20961G0 != null ? C21008k.m27768e(interfaceC20961G0, 8) : null;
        return abstractC20995d0M27768e == null ? c24284yM30505l.m30495a(abstractC20995d0) : abstractC20995d0M27768e.mo26996N(abstractC20995d0, true);
    }

    /* JADX INFO: renamed from: b */
    public final C24284y m30496b(C24271l c24271l, InterfaceC21233l<? super InterfaceC24253L, Unit> interfaceC21233l) {
        C24276q c24276q = new C24276q();
        c24276q.f82007c = false;
        c24276q.f82008d = false;
        interfaceC21233l.invoke(c24276q);
        C24284y c24284y = new C24284y(new a(interfaceC21233l), false, new C20956E(true, this.f82019g + (c24271l != null ? 1000000000 : 2000000000)), c24276q);
        c24284y.f82017e = true;
        c24284y.f82018f = this;
        return c24284y;
    }

    /* JADX INFO: renamed from: c */
    public final void m30497c(C20956E c20956e, ArrayList arrayList) {
        C0212c<C20956E> c0212cM27565J = c20956e.m27565J();
        C20956E[] c20956eArr = c0212cM27565J.f732a;
        int i10 = c0212cM27565J.f734c;
        for (int i11 = 0; i11 < i10; i11++) {
            C20956E c20956e2 = c20956eArr[i11];
            if (c20956e2.mo27013b() && !c20956e2.f68177t0) {
                if (c20956e2.f68163i0.m27708d(8)) {
                    arrayList.add(C24285z.m30511a(c20956e2, this.f82014b));
                } else {
                    m30497c(c20956e2, arrayList);
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC20995d0 m30498d() {
        if (!this.f82017e) {
            InterfaceC20961G0 interfaceC20961G0M30500f = m30500f();
            return interfaceC20961G0M30500f != null ? C21008k.m27768e(interfaceC20961G0M30500f, 8) : this.f82015c.f68163i0.f68351c;
        }
        C24284y c24284yM30505l = m30505l();
        if (c24284yM30505l != null) {
            return c24284yM30505l.m30498d();
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final void m30499e(ArrayList arrayList, ArrayList arrayList2) {
        m30510q(arrayList, false);
        int size = arrayList.size();
        for (int size2 = arrayList.size(); size2 < size; size2++) {
            C24284y c24284y = (C24284y) arrayList.get(size2);
            if (c24284y.m30507n()) {
                arrayList2.add(c24284y);
            } else if (!c24284y.f82016d.f82008d) {
                c24284y.m30499e(arrayList, arrayList2);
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
    /* JADX INFO: renamed from: f */
    public final InterfaceC20961G0 m30500f() {
        ?? M27765b;
        boolean z10 = this.f82016d.f82007c;
        C20956E c20956e = this.f82015c;
        ?? r10 = 0;
        r10 = 0;
        r10 = 0;
        r10 = 0;
        if (!z10) {
            InterfaceC4280i.c cVar = c20956e.f68163i0.f68354f;
            if ((cVar.f14552d & 8) != 0) {
                loop3: while (cVar != null) {
                    if ((cVar.f14551c & 8) != 0) {
                        M27765b = cVar;
                        ?? c0212c = 0;
                        while (true) {
                            if (M27765b != 0) {
                                if (M27765b instanceof InterfaceC20961G0) {
                                    if (((InterfaceC20961G0) M27765b).mo4789w()) {
                                        r10 = M27765b;
                                    }
                                } else if ((M27765b.f14551c & 8) != 0 && (M27765b instanceof AbstractC21012m)) {
                                    InterfaceC4280i.c cVar2 = ((AbstractC21012m) M27765b).f68456M;
                                    int i10 = 0;
                                    M27765b = M27765b;
                                    c0212c = c0212c;
                                    while (cVar2 != null) {
                                        if ((cVar2.f14551c & 8) != 0) {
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
                                M27765b = C21008k.m27765b(c0212c);
                            }
                        }
                    }
                    if ((cVar.f14552d & 8) == 0) {
                        break;
                    }
                    cVar = cVar.f14554f;
                }
            }
        } else {
            InterfaceC4280i.c cVar3 = c20956e.f68163i0.f68354f;
            if ((cVar3.f14552d & 8) != 0) {
                M27765b = 0;
                while (cVar3 != null) {
                    if ((cVar3.f14551c & 8) != 0) {
                        ?? M27765b2 = cVar3;
                        ?? c0212c2 = 0;
                        while (M27765b2 != 0) {
                            if (M27765b2 instanceof InterfaceC20961G0) {
                                InterfaceC20961G0 interfaceC20961G0 = (InterfaceC20961G0) M27765b2;
                                if (interfaceC20961G0.mo4789w()) {
                                    if (interfaceC20961G0.mo4828X1()) {
                                        return interfaceC20961G0;
                                    }
                                    if (M27765b == 0) {
                                        M27765b = interfaceC20961G0;
                                    }
                                }
                            } else if ((M27765b2.f14551c & 8) != 0 && (M27765b2 instanceof AbstractC21012m)) {
                                InterfaceC4280i.c cVar4 = ((AbstractC21012m) M27765b2).f68456M;
                                int i11 = 0;
                                M27765b2 = M27765b2;
                                c0212c2 = c0212c2;
                                while (cVar4 != null) {
                                    if ((cVar4.f14551c & 8) != 0) {
                                        i11++;
                                        c0212c2 = c0212c2;
                                        if (i11 == 1) {
                                            M27765b2 = cVar4;
                                        } else {
                                            if (c0212c2 == 0) {
                                                c0212c2 = new C0212c(0, new InterfaceC4280i.c[16]);
                                            }
                                            if (M27765b2 != 0) {
                                                c0212c2.m403e(M27765b2);
                                                M27765b2 = 0;
                                            }
                                            c0212c2.m403e(cVar4);
                                        }
                                    }
                                    cVar4 = cVar4.f14554f;
                                    M27765b2 = M27765b2;
                                    c0212c2 = c0212c2;
                                }
                                if (i11 == 1) {
                                }
                            }
                            M27765b2 = C21008k.m27765b(c0212c2);
                        }
                    }
                    if ((cVar3.f14552d & 8) == 0) {
                        break;
                    }
                    cVar3 = cVar3.f14554f;
                    M27765b = M27765b;
                }
                r10 = M27765b;
            }
        }
        return (InterfaceC20961G0) r10;
    }

    /* JADX INFO: renamed from: g */
    public final C6544d m30501g() {
        AbstractC20995d0 abstractC20995d0M30498d = m30498d();
        if (abstractC20995d0M30498d != null) {
            if (!abstractC20995d0M30498d.mo27548n1().f14548H) {
                abstractC20995d0M30498d = null;
            }
            if (abstractC20995d0M30498d != null) {
                return C1710a.m2899m(abstractC20995d0M30498d).mo26996N(abstractC20995d0M30498d, true);
            }
        }
        return C6544d.f22020e;
    }

    /* JADX INFO: renamed from: h */
    public final C6544d m30502h() {
        AbstractC20995d0 abstractC20995d0M30498d = m30498d();
        if (abstractC20995d0M30498d != null) {
            if (!abstractC20995d0M30498d.mo27548n1().f14548H) {
                abstractC20995d0M30498d = null;
            }
            if (abstractC20995d0M30498d != null) {
                return C1710a.m2893g(abstractC20995d0M30498d, true);
            }
        }
        return C6544d.f22020e;
    }

    /* JADX INFO: renamed from: i */
    public final List m30503i(boolean z10, boolean z11) {
        if (!z10 && this.f82016d.f82008d) {
            return C10085x.f36819a;
        }
        ArrayList arrayList = new ArrayList();
        if (!m30507n()) {
            return m30510q(arrayList, z11);
        }
        ArrayList arrayList2 = new ArrayList();
        m30499e(arrayList, arrayList2);
        return arrayList2;
    }

    /* JADX INFO: renamed from: k */
    public final C24276q m30504k() {
        boolean zM30507n = m30507n();
        C24276q c24276q = this.f82016d;
        if (!zM30507n) {
            return c24276q;
        }
        C24276q c24276qM30487f = c24276q.m30487f();
        m30509p(new ArrayList(), c24276qM30487f);
        return c24276qM30487f;
    }

    /* JADX INFO: renamed from: l */
    public final C24284y m30505l() {
        C20956E c20956eM27563H;
        C24284y c24284y = this.f82018f;
        if (c24284y != null) {
            return c24284y;
        }
        C20956E c20956e = this.f82015c;
        boolean z10 = this.f82014b;
        if (!z10) {
            c20956eM27563H = null;
            break;
        }
        c20956eM27563H = c20956e.m27563H();
        while (true) {
            if (c20956eM27563H == null) {
                c20956eM27563H = null;
                break;
            }
            C24276q c24276qMo27604u = c20956eM27563H.mo27604u();
            if (c24276qMo27604u != null && c24276qMo27604u.f82007c) {
                break;
            }
            c20956eM27563H = c20956eM27563H.m27563H();
        }
        if (c20956eM27563H == null) {
            for (C20956E c20956eM27563H2 = c20956e.m27563H(); c20956eM27563H2 != null; c20956eM27563H2 = c20956eM27563H2.m27563H()) {
                if (c20956eM27563H2.f68163i0.m27708d(8)) {
                    c20956eM27563H = c20956eM27563H2;
                }
            }
            c20956eM27563H = null;
        }
        if (c20956eM27563H == null) {
            return null;
        }
        return C24285z.m30511a(c20956eM27563H, z10);
    }

    /* JADX INFO: renamed from: m */
    public final C24276q m30506m() {
        return this.f82016d;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m30507n() {
        return this.f82014b && this.f82016d.f82007c;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: o */
    public final boolean m30508o() {
        if (this.f82017e || !m30494j(4, this).isEmpty()) {
            return false;
        }
        C20956E c20956eM27563H = this.f82015c.m27563H();
        while (c20956eM27563H != null) {
            C24276q c24276qMo27604u = c20956eM27563H.mo27604u();
            if (c24276qMo27604u != null && c24276qMo27604u.f82007c) {
                if (c20956eM27563H == null) {
                    return true;
                }
                return false;
            }
            c20956eM27563H = c20956eM27563H.m27563H();
        }
        c20956eM27563H = null;
        if (c20956eM27563H == null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: p */
    public final void m30509p(ArrayList arrayList, C24276q c24276q) {
        if (this.f82016d.f82008d) {
            return;
        }
        m30510q(arrayList, false);
        int size = arrayList.size();
        for (int size2 = arrayList.size(); size2 < size; size2++) {
            C24284y c24284y = (C24284y) arrayList.get(size2);
            if (!c24284y.m30507n()) {
                c24276q.m30490s(c24284y.f82016d);
                c24284y.m30509p(arrayList, c24276q);
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public final List m30510q(ArrayList arrayList, boolean z10) {
        if (this.f82017e) {
            return C10085x.f36819a;
        }
        m30497c(this.f82015c, arrayList);
        if (z10) {
            C24252K<C24271l> c24252k = C24245D.f81913y;
            C24276q c24276q = this.f82016d;
            C24271l c24271l = (C24271l) C24277r.m30491a(c24276q, c24252k);
            if (c24271l != null && c24276q.f82007c && !arrayList.isEmpty()) {
                arrayList.add(m30496b(c24271l, new C24282w(c24271l)));
            }
            C24252K<List<String>> c24252k2 = C24245D.f81889a;
            if (c24276q.f82005a.m2070b(c24252k2) && !arrayList.isEmpty() && c24276q.f82007c) {
                List list = (List) C24277r.m30491a(c24276q, c24252k2);
                String str = list != null ? (String) C10083v.m14448d0(list) : null;
                if (str != null) {
                    arrayList.add(0, m30496b(null, new C24283x(str)));
                }
            }
        }
        return arrayList;
    }
}
