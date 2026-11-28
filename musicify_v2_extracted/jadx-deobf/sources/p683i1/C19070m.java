package p683i1;

import bi.C10085x;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p022B0.C0212c;
import p108F.C1181H;
import p108F.C1226u;
import p294O0.InterfaceC4280i;
import p419U0.C6543c;
import p703j1.C19260c;
import p757m1.InterfaceC20458A;
import p786o1.AbstractC20995d0;
import p786o1.AbstractC21012m;
import p786o1.C21008k;
import p786o1.InterfaceC20955D0;

/* JADX INFO: renamed from: i1.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19070m extends C19071n {

    /* JADX INFO: renamed from: c */
    public final InterfaceC4280i.c f61070c;

    /* JADX INFO: renamed from: d */
    public final C19260c f61071d;

    /* JADX INFO: renamed from: e */
    public final C1226u<C19081x> f61072e;

    /* JADX INFO: renamed from: f */
    public AbstractC20995d0 f61073f;

    /* JADX INFO: renamed from: g */
    public C19072o f61074g;

    /* JADX INFO: renamed from: h */
    public boolean f61075h;

    /* JADX INFO: renamed from: i */
    public boolean f61076i;

    /* JADX INFO: renamed from: j */
    public boolean f61077j;

    public C19070m(InterfaceC4280i.c cVar) {
        this.f61070c = cVar;
        C19260c c19260c = new C19260c();
        c19260c.f61556b = new long[2];
        this.f61071d = c19260c;
        this.f61072e = new C1226u<>(2);
        this.f61076i = true;
        this.f61077j = true;
    }

    /* JADX WARN: Code duplicated, block: B:158:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:64:0x016b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v0, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r5v1, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v36, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r5v37, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r5v43 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [int] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    @Override // p683i1.C19071n
    /* JADX INFO: renamed from: a */
    public final boolean mo25288a(C1226u<C19081x> c1226u, InterfaceC20458A interfaceC20458A, C19067j c19067j, boolean z10) {
        C1226u<C19081x> c1226u2;
        C19260c c19260c;
        Object obj;
        boolean z11;
        boolean z12;
        C19072o c19072o;
        int i10;
        int i11;
        boolean z13;
        boolean zMo25288a = super.mo25288a(c1226u, interfaceC20458A, c19067j, z10);
        ?? M27765b = this.f61070c;
        boolean z14 = true;
        if (M27765b.f14548H) {
            ?? c0212c = 0;
            while (M27765b != 0) {
                if (M27765b instanceof InterfaceC20955D0) {
                    this.f61073f = C21008k.m27768e((InterfaceC20955D0) M27765b, 16);
                } else if ((M27765b.f14551c & 16) != 0 && (M27765b instanceof AbstractC21012m)) {
                    InterfaceC4280i.c cVar = ((AbstractC21012m) M27765b).f68456M;
                    int i12 = 0;
                    M27765b = M27765b;
                    c0212c = c0212c;
                    while (cVar != null) {
                        if ((cVar.f14551c & 16) != 0) {
                            i12++;
                            c0212c = c0212c;
                            if (i12 == 1) {
                                M27765b = cVar;
                            } else {
                                if (c0212c == 0) {
                                    c0212c = new C0212c(0, new InterfaceC4280i.c[16]);
                                }
                                if (M27765b != 0) {
                                    c0212c.m403e(M27765b);
                                    M27765b = 0;
                                }
                                c0212c.m403e(cVar);
                            }
                        }
                        cVar = cVar.f14554f;
                        M27765b = M27765b;
                        c0212c = c0212c;
                    }
                    if (i12 == 1) {
                    }
                }
                M27765b = C21008k.m27765b(c0212c);
            }
            if (this.f61073f != null) {
                int iM2131k = c1226u.m2131k();
                int i13 = 0;
                while (true) {
                    c1226u2 = this.f61072e;
                    c19260c = this.f61071d;
                    if (i13 >= iM2131k) {
                        break;
                    }
                    long jM2128h = c1226u.m2128h(i13);
                    C19081x c19081xM2132l = c1226u.m2132l(i13);
                    if (c19260c.m25614b(jM2128h)) {
                        boolean z15 = z14;
                        long j10 = c19081xM2132l.f61099g;
                        if ((((j10 & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                            long j11 = c19081xM2132l.f61095c;
                            if ((((j11 & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                                z13 = z15;
                                List list = c19081xM2132l.f61103k;
                                C10085x c10085x = C10085x.f36819a;
                                if (list == null) {
                                    list = c10085x;
                                }
                                ArrayList arrayList = new ArrayList(list.size());
                                List list2 = c19081xM2132l.f61103k;
                                if (list2 == null) {
                                    list2 = c10085x;
                                }
                                int size = list2.size();
                                int i14 = 0;
                                while (i14 < size) {
                                    int i15 = size;
                                    C19062e c19062e = (C19062e) list2.get(i14);
                                    long j12 = jM2128h;
                                    long j13 = c19062e.f61042b;
                                    if ((((j13 & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                                        AbstractC20995d0 abstractC20995d0 = this.f61073f;
                                        C19981l.m26522d(abstractC20995d0);
                                        arrayList.add(new C19062e(c19062e.f61041a, abstractC20995d0.mo26994H(interfaceC20458A, j13), c19062e.f61043c));
                                    }
                                    i14++;
                                    size = i15;
                                    jM2128h = j12;
                                }
                                long j14 = jM2128h;
                                AbstractC20995d0 abstractC20995d1 = this.f61073f;
                                C19981l.m26522d(abstractC20995d1);
                                long jMo26994H = abstractC20995d1.mo26994H(interfaceC20458A, j10);
                                AbstractC20995d0 abstractC20995d2 = this.f61073f;
                                C19981l.m26522d(abstractC20995d2);
                                C19081x c19081x = new C19081x(c19081xM2132l.f61093a, c19081xM2132l.f61094b, abstractC20995d2.mo26994H(interfaceC20458A, j11), c19081xM2132l.f61096d, c19081xM2132l.f61097e, c19081xM2132l.f61098f, jMo26994H, c19081xM2132l.f61100h, c19081xM2132l.f61101i, arrayList, c19081xM2132l.f61102j, c19081xM2132l.f61104l);
                                C19081x c19081x2 = c19081xM2132l.f61107o;
                                if (c19081x2 == null) {
                                    c19081x2 = c19081xM2132l;
                                }
                                c19081x.f61107o = c19081x2;
                                C19081x c19081x3 = c19081xM2132l.f61107o;
                                if (c19081x3 != null) {
                                    c19081xM2132l = c19081x3;
                                }
                                c19081x.f61107o = c19081xM2132l;
                                c1226u2.m2129i(j14, c19081x);
                            } else {
                                z13 = z15;
                            }
                        } else {
                            z13 = z15;
                        }
                    } else {
                        z13 = z14;
                    }
                    i13++;
                    z14 = z13;
                    zMo25288a = zMo25288a;
                    iM2131k = iM2131k;
                }
                boolean z16 = zMo25288a;
                boolean z17 = z14;
                if (c1226u2.m2127f()) {
                    c19260c.f61555a = 0;
                    this.f61078a.m408o();
                    return z17;
                }
                int i16 = c19260c.f61555a;
                while (true) {
                    i16--;
                    if (-1 >= i16) {
                        break;
                    }
                    if (c1226u.m2126c(c19260c.f61556b[i16]) < 0 && i16 < (i11 = c19260c.f61555a)) {
                        int i17 = i11 - 1;
                        int i18 = i16;
                        while (i18 < i17) {
                            long[] jArr = c19260c.f61556b;
                            int i19 = i18 + 1;
                            jArr[i18] = jArr[i19];
                            i18 = i19;
                        }
                        c19260c.f61555a--;
                    }
                }
                ArrayList arrayList2 = new ArrayList(c1226u2.m2131k());
                int iM2131k2 = c1226u2.m2131k();
                for (int i20 = 0; i20 < iM2131k2; i20++) {
                    arrayList2.add(c1226u2.m2132l(i20));
                }
                C19072o c19072o2 = new C19072o(arrayList2, c19067j);
                int size2 = arrayList2.size();
                int i21 = 0;
                while (true) {
                    if (i21 >= size2) {
                        obj = null;
                        break;
                    }
                    obj = arrayList2.get(i21);
                    if (c19067j.m25283a(((C19081x) obj).f61093a)) {
                        break;
                    }
                    i21++;
                }
                C19081x c19081x4 = (C19081x) obj;
                if (c19081x4 != null) {
                    boolean z18 = c19081x4.f61096d;
                    if (z10) {
                        z11 = false;
                        if (!this.f61076i && (z18 || c19081x4.f61100h)) {
                            AbstractC20995d0 abstractC20995d3 = this.f61073f;
                            C19981l.m26522d(abstractC20995d3);
                            long j15 = abstractC20995d3.f66672c;
                            long j16 = c19081x4.f61095c;
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (j16 >> 32));
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j16 & 4294967295L));
                            int i22 = (int) (j15 >> 32);
                            this.f61076i = !((fIntBitsToFloat2 > ((float) ((int) (j15 & 4294967295L))) ? z17 : false) | (fIntBitsToFloat > ((float) i22) ? z17 : false) | (fIntBitsToFloat < 0.0f ? z17 : false) | (fIntBitsToFloat2 < 0.0f ? z17 : false));
                        }
                    } else {
                        z11 = false;
                        this.f61076i = false;
                    }
                    boolean z19 = this.f61076i;
                    boolean z20 = this.f61075h;
                    if (z19 == z20 || !((i10 = c19072o2.f61085f) == 3 || i10 == 4 || i10 == 5)) {
                        int i23 = c19072o2.f61085f;
                        if (i23 == 4 && z20 && !this.f61077j) {
                            c19072o2.f61085f = 3;
                        } else if (i23 == 5 && z19 && z18) {
                            c19072o2.f61085f = 3;
                        }
                    } else {
                        c19072o2.f61085f = z19 ? 4 : 5;
                    }
                } else {
                    z11 = false;
                }
                if (!z16 && c19072o2.f61085f == 3 && (c19072o = this.f61074g) != null) {
                    ?? r10 = c19072o.f61080a;
                    int size3 = r10.size();
                    ?? r11 = c19072o2.f61080a;
                    if (size3 != r11.size()) {
                        z12 = z17;
                        break;
                    }
                    int size4 = r11.size();
                    ?? r12 = z11;
                    while (true) {
                        if (r12 >= size4) {
                            z12 = z11;
                            break;
                        }
                        if (!C6543c.m8812b(((C19081x) r10.get(r12)).f61095c, ((C19081x) r11.get(r12)).f61095c)) {
                            z12 = z17;
                            break;
                        }
                        r12++;
                    }
                } else {
                    z12 = z17;
                    break;
                }
                this.f61074g = c19072o2;
                return z12;
            }
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // p683i1.C19071n
    /* JADX INFO: renamed from: b */
    public final void mo25289b(C19067j c19067j) {
        super.mo25289b(c19067j);
        C19072o c19072o = this.f61074g;
        if (c19072o == null) {
            return;
        }
        this.f61075h = this.f61076i;
        ?? r10 = c19072o.f61080a;
        int size = ((Collection) r10).size();
        for (int i10 = 0; i10 < size; i10++) {
            C19081x c19081x = (C19081x) r10.get(i10);
            boolean z10 = c19081x.f61096d;
            long j10 = c19081x.f61093a;
            boolean zM25283a = c19067j.m25283a(j10);
            boolean z11 = this.f61076i;
            if ((!z10 && !zM25283a) || (!z10 && !z11)) {
                this.f61071d.m25615c(j10);
            }
        }
        this.f61076i = false;
        this.f61077j = c19072o.f61085f == 5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r8v1, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v2, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX INFO: renamed from: c */
    public final void m25290c() {
        C0212c<C19070m> c0212c = this.f61078a;
        C19070m[] c19070mArr = c0212c.f732a;
        int i10 = c0212c.f734c;
        for (int i11 = 0; i11 < i10; i11++) {
            c19070mArr[i11].m25290c();
        }
        ?? M27765b = this.f61070c;
        ?? c0212c2 = 0;
        while (M27765b != 0) {
            if (M27765b instanceof InterfaceC20955D0) {
                ((InterfaceC20955D0) M27765b).mo4807m1();
            } else if ((M27765b.f14551c & 16) != 0 && (M27765b instanceof AbstractC21012m)) {
                InterfaceC4280i.c cVar = ((AbstractC21012m) M27765b).f68456M;
                int i12 = 0;
                c0212c2 = c0212c2;
                M27765b = M27765b;
                while (cVar != null) {
                    if ((cVar.f14551c & 16) != 0) {
                        i12++;
                        c0212c2 = c0212c2;
                        if (i12 == 1) {
                            M27765b = cVar;
                        } else {
                            if (c0212c2 == 0) {
                                c0212c2 = new C0212c(0, new InterfaceC4280i.c[16]);
                            }
                            if (M27765b != 0) {
                                c0212c2.m403e(M27765b);
                                M27765b = 0;
                            }
                            c0212c2.m403e(cVar);
                        }
                    }
                    cVar = cVar.f14554f;
                    c0212c2 = c0212c2;
                    M27765b = M27765b;
                }
                if (i12 == 1) {
                }
            }
            M27765b = C21008k.m27765b(c0212c2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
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
    /* JADX INFO: renamed from: d */
    public final boolean m25291d(C19067j c19067j) {
        C1226u<C19081x> c1226u = this.f61072e;
        boolean z10 = false;
        z10 = false;
        if (!c1226u.m2127f()) {
            InterfaceC4280i.c cVar = this.f61070c;
            if (cVar.f14548H) {
                C19072o c19072o = this.f61074g;
                C19981l.m26522d(c19072o);
                AbstractC20995d0 abstractC20995d0 = this.f61073f;
                C19981l.m26522d(abstractC20995d0);
                long j10 = abstractC20995d0.f66672c;
                ?? M27765b = cVar;
                ?? c0212c = 0;
                while (M27765b != 0) {
                    if (M27765b instanceof InterfaceC20955D0) {
                        ((InterfaceC20955D0) M27765b).mo4808p0(c19072o, EnumC19073p.Final, j10);
                    } else if ((M27765b.f14551c & 16) != 0 && (M27765b instanceof AbstractC21012m)) {
                        InterfaceC4280i.c cVar2 = ((AbstractC21012m) M27765b).f68456M;
                        int i10 = 0;
                        M27765b = M27765b;
                        c0212c = c0212c;
                        while (cVar2 != null) {
                            if ((cVar2.f14551c & 16) != 0) {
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
                if (cVar.f14548H) {
                    C0212c<C19070m> c0212c2 = this.f61078a;
                    C19070m[] c19070mArr = c0212c2.f732a;
                    int i11 = c0212c2.f734c;
                    for (int i12 = 0; i12 < i11; i12++) {
                        c19070mArr[i12].m25291d(c19067j);
                    }
                }
                z10 = true;
            }
        }
        mo25289b(c19067j);
        c1226u.m2124a();
        this.f61073f = null;
        return z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v2, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r0v3, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r6v10, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX INFO: renamed from: e */
    public final boolean m25292e(C19067j c19067j, boolean z10) {
        if (!this.f61072e.m2127f()) {
            ?? M27765b = this.f61070c;
            if (M27765b.f14548H) {
                C19072o c19072o = this.f61074g;
                C19981l.m26522d(c19072o);
                AbstractC20995d0 abstractC20995d0 = this.f61073f;
                C19981l.m26522d(abstractC20995d0);
                long j10 = abstractC20995d0.f66672c;
                ?? M27765b2 = M27765b;
                ?? c0212c = 0;
                while (M27765b2 != 0) {
                    if (M27765b2 instanceof InterfaceC20955D0) {
                        ((InterfaceC20955D0) M27765b2).mo4808p0(c19072o, EnumC19073p.Initial, j10);
                    } else if ((M27765b2.f14551c & 16) != 0 && (M27765b2 instanceof AbstractC21012m)) {
                        InterfaceC4280i.c cVar = ((AbstractC21012m) M27765b2).f68456M;
                        int i10 = 0;
                        M27765b2 = M27765b2;
                        c0212c = c0212c;
                        while (cVar != null) {
                            if ((cVar.f14551c & 16) != 0) {
                                i10++;
                                c0212c = c0212c;
                                if (i10 == 1) {
                                    M27765b2 = cVar;
                                } else {
                                    if (c0212c == 0) {
                                        c0212c = new C0212c(0, new InterfaceC4280i.c[16]);
                                    }
                                    if (M27765b2 != 0) {
                                        c0212c.m403e(M27765b2);
                                        M27765b2 = 0;
                                    }
                                    c0212c.m403e(cVar);
                                }
                            }
                            cVar = cVar.f14554f;
                            M27765b2 = M27765b2;
                            c0212c = c0212c;
                        }
                        if (i10 == 1) {
                        }
                    }
                    M27765b2 = C21008k.m27765b(c0212c);
                }
                if (M27765b.f14548H) {
                    C0212c<C19070m> c0212c2 = this.f61078a;
                    C19070m[] c19070mArr = c0212c2.f732a;
                    int i11 = c0212c2.f734c;
                    for (int i12 = 0; i12 < i11; i12++) {
                        C19070m c19070m = c19070mArr[i12];
                        C19981l.m26522d(this.f61073f);
                        c19070m.m25292e(c19067j, z10);
                    }
                }
                if (M27765b.f14548H) {
                    ?? c0212c3 = 0;
                    while (M27765b != 0) {
                        if (M27765b instanceof InterfaceC20955D0) {
                            ((InterfaceC20955D0) M27765b).mo4808p0(c19072o, EnumC19073p.Main, j10);
                        } else if ((M27765b.f14551c & 16) != 0 && (M27765b instanceof AbstractC21012m)) {
                            InterfaceC4280i.c cVar2 = ((AbstractC21012m) M27765b).f68456M;
                            int i13 = 0;
                            M27765b = M27765b;
                            c0212c3 = c0212c3;
                            while (cVar2 != null) {
                                if ((cVar2.f14551c & 16) != 0) {
                                    i13++;
                                    c0212c3 = c0212c3;
                                    if (i13 == 1) {
                                        M27765b = cVar2;
                                    } else {
                                        if (c0212c3 == 0) {
                                            c0212c3 = new C0212c(0, new InterfaceC4280i.c[16]);
                                        }
                                        if (M27765b != 0) {
                                            c0212c3.m403e(M27765b);
                                            M27765b = 0;
                                        }
                                        c0212c3.m403e(cVar2);
                                    }
                                }
                                cVar2 = cVar2.f14554f;
                                M27765b = M27765b;
                                c0212c3 = c0212c3;
                            }
                            if (i13 == 1) {
                            }
                        }
                        M27765b = C21008k.m27765b(c0212c3);
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m25293f(long j10, C1181H<C19070m> c1181h) {
        C19260c c19260c = this.f61071d;
        if (c19260c.m25614b(j10) && c1181h.m2062c(this) < 0) {
            c19260c.m25615c(j10);
            this.f61072e.m2130j(j10);
        }
        C0212c<C19070m> c0212c = this.f61078a;
        C19070m[] c19070mArr = c0212c.f732a;
        int i10 = c0212c.f734c;
        for (int i11 = 0; i11 < i10; i11++) {
            c19070mArr[i11].m25293f(j10, c1181h);
        }
    }

    public final String toString() {
        return "Node(modifierNode=" + this.f61070c + ", children=" + this.f61078a + ", pointerIds=" + this.f61071d + ')';
    }
}
