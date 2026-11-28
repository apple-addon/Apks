package p173i1;

import F.C1112u;
import F.H;
import O0.i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.l;
import p042bi.x;
import p193j1.c;
import p252m1.A;
import p291o1.AbstractC5558d0;
import p291o1.AbstractC5575m;
import p291o1.C5571k;
import p291o1.D0;

/* JADX INFO: renamed from: i1.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5056m extends C5057n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i.c f59508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f59509d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C1112u<x> f59510e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AbstractC5558d0 f59511f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C5058o f59512g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f59513h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f59514i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f59515j;

    public C5056m(i.c cVar) {
        this.f59508c = cVar;
        c cVar2 = new c();
        cVar2.f59986b = new long[2];
        this.f59509d = cVar2;
        this.f59510e = new C1112u<>(2);
        this.f59514i = true;
        this.f59515j = true;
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
    @Override // p173i1.C5057n
    public final boolean a(C1112u<x> c1112u, A a10, C5053j c5053j, boolean z10) {
        C1112u<x> c1112u2;
        c cVar;
        Object obj;
        boolean z11;
        boolean z12;
        C5058o c5058o;
        int i10;
        int i11;
        boolean z13;
        boolean zA = super.a(c1112u, a10, c5053j, z10);
        ?? B10 = this.f59508c;
        boolean z14 = true;
        if (B10.f14366H) {
            ?? cVar2 = 0;
            while (B10 != 0) {
                if (B10 instanceof D0) {
                    this.f59511f = C5571k.e((D0) B10, 16);
                } else if ((B10.f14369c & 16) != 0 && (B10 instanceof AbstractC5575m)) {
                    i.c cVar3 = ((AbstractC5575m) B10).f66782M;
                    int i12 = 0;
                    B10 = B10;
                    cVar2 = cVar2;
                    while (cVar3 != null) {
                        if ((cVar3.f14369c & 16) != 0) {
                            i12++;
                            cVar2 = cVar2;
                            if (i12 == 1) {
                                B10 = cVar3;
                            } else {
                                if (cVar2 == 0) {
                                    cVar2 = new B0.c(0, new i.c[16]);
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
                    if (i12 == 1) {
                    }
                }
                B10 = C5571k.b(cVar2);
            }
            if (this.f59511f != null) {
                int iK = c1112u.k();
                int i13 = 0;
                while (true) {
                    c1112u2 = this.f59510e;
                    cVar = this.f59509d;
                    if (i13 >= iK) {
                        break;
                    }
                    long jH = c1112u.h(i13);
                    x xVarL = c1112u.l(i13);
                    if (cVar.b(jH)) {
                        boolean z15 = z14;
                        long j10 = xVarL.f59537g;
                        if ((((j10 & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                            long j11 = xVarL.f59533c;
                            if ((((j11 & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                                z13 = z15;
                                List list = xVarL.f59541k;
                                x xVar = x.f36258a;
                                if (list == null) {
                                    list = xVar;
                                }
                                ArrayList arrayList = new ArrayList(list.size());
                                List list2 = xVarL.f59541k;
                                if (list2 == null) {
                                    list2 = xVar;
                                }
                                int size = list2.size();
                                int i14 = 0;
                                while (i14 < size) {
                                    int i15 = size;
                                    C5048e c5048e = (C5048e) list2.get(i14);
                                    long j12 = jH;
                                    long j13 = c5048e.f59480b;
                                    if ((((j13 & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                                        AbstractC5558d0 abstractC5558d0 = this.f59511f;
                                        l.d(abstractC5558d0);
                                        arrayList.add(new C5048e(c5048e.f59479a, abstractC5558d0.H(a10, j13), c5048e.f59481c));
                                    }
                                    i14++;
                                    size = i15;
                                    jH = j12;
                                }
                                long j14 = jH;
                                AbstractC5558d0 abstractC5558d1 = this.f59511f;
                                l.d(abstractC5558d1);
                                long jH2 = abstractC5558d1.H(a10, j10);
                                AbstractC5558d0 abstractC5558d2 = this.f59511f;
                                l.d(abstractC5558d2);
                                x xVar2 = new x(xVarL.f59531a, xVarL.f59532b, abstractC5558d2.H(a10, j11), xVarL.f59534d, xVarL.f59535e, xVarL.f59536f, jH2, xVarL.f59538h, xVarL.f59539i, arrayList, xVarL.f59540j, xVarL.l);
                                x xVar3 = xVarL.f59544o;
                                if (xVar3 == null) {
                                    xVar3 = xVarL;
                                }
                                xVar2.f59544o = xVar3;
                                x xVar4 = xVarL.f59544o;
                                if (xVar4 != null) {
                                    xVarL = xVar4;
                                }
                                xVar2.f59544o = xVarL;
                                c1112u2.i(j14, xVar2);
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
                    zA = zA;
                    iK = iK;
                }
                boolean z16 = zA;
                boolean z17 = z14;
                if (c1112u2.f()) {
                    cVar.f59985a = 0;
                    this.f59516a.o();
                    return z17;
                }
                int i16 = cVar.f59985a;
                while (true) {
                    i16--;
                    if (-1 >= i16) {
                        break;
                    }
                    if (c1112u.c(cVar.f59986b[i16]) < 0 && i16 < (i11 = cVar.f59985a)) {
                        int i17 = i11 - 1;
                        int i18 = i16;
                        while (i18 < i17) {
                            long[] jArr = cVar.f59986b;
                            int i19 = i18 + 1;
                            jArr[i18] = jArr[i19];
                            i18 = i19;
                        }
                        cVar.f59985a--;
                    }
                }
                ArrayList arrayList2 = new ArrayList(c1112u2.k());
                int iK2 = c1112u2.k();
                for (int i20 = 0; i20 < iK2; i20++) {
                    arrayList2.add(c1112u2.l(i20));
                }
                C5058o c5058o2 = new C5058o(arrayList2, c5053j);
                int size2 = arrayList2.size();
                int i21 = 0;
                while (true) {
                    if (i21 >= size2) {
                        obj = null;
                        break;
                    }
                    obj = arrayList2.get(i21);
                    if (c5053j.a(((x) obj).f59531a)) {
                        break;
                    }
                    i21++;
                }
                x xVar5 = (x) obj;
                if (xVar5 != null) {
                    boolean z18 = xVar5.f59534d;
                    if (z10) {
                        z11 = false;
                        if (!this.f59514i && (z18 || xVar5.f59538h)) {
                            AbstractC5558d0 abstractC5558d3 = this.f59511f;
                            l.d(abstractC5558d3);
                            long j15 = abstractC5558d3.f65021c;
                            long j16 = xVar5.f59533c;
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (j16 >> 32));
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j16 & 4294967295L));
                            int i22 = (int) (j15 >> 32);
                            this.f59514i = !((fIntBitsToFloat2 > ((float) ((int) (j15 & 4294967295L))) ? z17 : false) | (fIntBitsToFloat > ((float) i22) ? z17 : false) | (fIntBitsToFloat < 0.0f ? z17 : false) | (fIntBitsToFloat2 < 0.0f ? z17 : false));
                        }
                    } else {
                        z11 = false;
                        this.f59514i = false;
                    }
                    boolean z19 = this.f59514i;
                    boolean z20 = this.f59513h;
                    if (z19 == z20 || !((i10 = c5058o2.f59523f) == 3 || i10 == 4 || i10 == 5)) {
                        int i23 = c5058o2.f59523f;
                        if (i23 == 4 && z20 && !this.f59515j) {
                            c5058o2.f59523f = 3;
                        } else if (i23 == 5 && z19 && z18) {
                            c5058o2.f59523f = 3;
                        }
                    } else {
                        c5058o2.f59523f = z19 ? 4 : 5;
                    }
                } else {
                    z11 = false;
                }
                if (!z16 && c5058o2.f59523f == 3 && (c5058o = this.f59512g) != null) {
                    ?? r10 = c5058o.f59518a;
                    int size3 = r10.size();
                    ?? r11 = c5058o2.f59518a;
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
                        if (!U0.c.b(((x) r10.get(r12)).f59533c, ((x) r11.get(r12)).f59533c)) {
                            z12 = z17;
                            break;
                        }
                        r12++;
                    }
                } else {
                    z12 = z17;
                    break;
                }
                this.f59512g = c5058o2;
                return z12;
            }
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // p173i1.C5057n
    public final void b(C5053j c5053j) {
        super.b(c5053j);
        C5058o c5058o = this.f59512g;
        if (c5058o == null) {
            return;
        }
        this.f59513h = this.f59514i;
        ?? r10 = c5058o.f59518a;
        int size = ((Collection) r10).size();
        for (int i10 = 0; i10 < size; i10++) {
            x xVar = (x) r10.get(i10);
            boolean z10 = xVar.f59534d;
            long j10 = xVar.f59531a;
            boolean zA = c5053j.a(j10);
            boolean z11 = this.f59514i;
            if ((!z10 && !zA) || (!z10 && !z11)) {
                this.f59509d.c(j10);
            }
        }
        this.f59514i = false;
        this.f59515j = c5058o.f59523f == 5;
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
    public final void c() {
        B0.c<C5056m> cVar = this.f59516a;
        C5056m[] c5056mArr = cVar.f755a;
        int i10 = cVar.f757c;
        for (int i11 = 0; i11 < i10; i11++) {
            c5056mArr[i11].c();
        }
        ?? B10 = this.f59508c;
        ?? cVar2 = 0;
        while (B10 != 0) {
            if (B10 instanceof D0) {
                ((D0) B10).m1();
            } else if ((B10.f14369c & 16) != 0 && (B10 instanceof AbstractC5575m)) {
                i.c cVar3 = ((AbstractC5575m) B10).f66782M;
                int i12 = 0;
                cVar2 = cVar2;
                B10 = B10;
                while (cVar3 != null) {
                    if ((cVar3.f14369c & 16) != 0) {
                        i12++;
                        cVar2 = cVar2;
                        if (i12 == 1) {
                            B10 = cVar3;
                        } else {
                            if (cVar2 == 0) {
                                cVar2 = new B0.c(0, new i.c[16]);
                            }
                            if (B10 != 0) {
                                cVar2.e(B10);
                                B10 = 0;
                            }
                            cVar2.e(cVar3);
                        }
                    }
                    cVar3 = cVar3.f14372f;
                    cVar2 = cVar2;
                    B10 = B10;
                }
                if (i12 == 1) {
                }
            }
            B10 = C5571k.b(cVar2);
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
    public final boolean d(C5053j c5053j) {
        C1112u<x> c1112u = this.f59510e;
        boolean z10 = false;
        z10 = false;
        if (!c1112u.f()) {
            i.c cVar = this.f59508c;
            if (cVar.f14366H) {
                C5058o c5058o = this.f59512g;
                l.d(c5058o);
                AbstractC5558d0 abstractC5558d0 = this.f59511f;
                l.d(abstractC5558d0);
                long j10 = abstractC5558d0.f65021c;
                ?? B10 = cVar;
                ?? cVar2 = 0;
                while (B10 != 0) {
                    if (B10 instanceof D0) {
                        ((D0) B10).p0(c5058o, EnumC5059p.Final, j10);
                    } else if ((B10.f14369c & 16) != 0 && (B10 instanceof AbstractC5575m)) {
                        i.c cVar3 = ((AbstractC5575m) B10).f66782M;
                        int i10 = 0;
                        B10 = B10;
                        cVar2 = cVar2;
                        while (cVar3 != null) {
                            if ((cVar3.f14369c & 16) != 0) {
                                i10++;
                                cVar2 = cVar2;
                                if (i10 == 1) {
                                    B10 = cVar3;
                                } else {
                                    if (cVar2 == 0) {
                                        cVar2 = new B0.c(0, new i.c[16]);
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
                if (cVar.f14366H) {
                    B0.c<C5056m> cVar4 = this.f59516a;
                    C5056m[] c5056mArr = cVar4.f755a;
                    int i11 = cVar4.f757c;
                    for (int i12 = 0; i12 < i11; i12++) {
                        c5056mArr[i12].d(c5053j);
                    }
                }
                z10 = true;
            }
        }
        b(c5053j);
        c1112u.a();
        this.f59511f = null;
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
    public final boolean e(C5053j c5053j, boolean z10) {
        if (!this.f59510e.f()) {
            ?? B10 = this.f59508c;
            if (B10.f14366H) {
                C5058o c5058o = this.f59512g;
                l.d(c5058o);
                AbstractC5558d0 abstractC5558d0 = this.f59511f;
                l.d(abstractC5558d0);
                long j10 = abstractC5558d0.f65021c;
                ?? B11 = B10;
                ?? cVar = 0;
                while (B11 != 0) {
                    if (B11 instanceof D0) {
                        ((D0) B11).p0(c5058o, EnumC5059p.Initial, j10);
                    } else if ((B11.f14369c & 16) != 0 && (B11 instanceof AbstractC5575m)) {
                        i.c cVar2 = ((AbstractC5575m) B11).f66782M;
                        int i10 = 0;
                        B11 = B11;
                        cVar = cVar;
                        while (cVar2 != null) {
                            if ((cVar2.f14369c & 16) != 0) {
                                i10++;
                                cVar = cVar;
                                if (i10 == 1) {
                                    B11 = cVar2;
                                } else {
                                    if (cVar == 0) {
                                        cVar = new B0.c(0, new i.c[16]);
                                    }
                                    if (B11 != 0) {
                                        cVar.e(B11);
                                        B11 = 0;
                                    }
                                    cVar.e(cVar2);
                                }
                            }
                            cVar2 = cVar2.f14372f;
                            B11 = B11;
                            cVar = cVar;
                        }
                        if (i10 == 1) {
                        }
                    }
                    B11 = C5571k.b(cVar);
                }
                if (B10.f14366H) {
                    B0.c<C5056m> cVar3 = this.f59516a;
                    C5056m[] c5056mArr = cVar3.f755a;
                    int i11 = cVar3.f757c;
                    for (int i12 = 0; i12 < i11; i12++) {
                        C5056m c5056m = c5056mArr[i12];
                        l.d(this.f59511f);
                        c5056m.e(c5053j, z10);
                    }
                }
                if (B10.f14366H) {
                    ?? cVar4 = 0;
                    while (B10 != 0) {
                        if (B10 instanceof D0) {
                            ((D0) B10).p0(c5058o, EnumC5059p.Main, j10);
                        } else if ((B10.f14369c & 16) != 0 && (B10 instanceof AbstractC5575m)) {
                            i.c cVar5 = ((AbstractC5575m) B10).f66782M;
                            int i13 = 0;
                            B10 = B10;
                            cVar4 = cVar4;
                            while (cVar5 != null) {
                                if ((cVar5.f14369c & 16) != 0) {
                                    i13++;
                                    cVar4 = cVar4;
                                    if (i13 == 1) {
                                        B10 = cVar5;
                                    } else {
                                        if (cVar4 == 0) {
                                            cVar4 = new B0.c(0, new i.c[16]);
                                        }
                                        if (B10 != 0) {
                                            cVar4.e(B10);
                                            B10 = 0;
                                        }
                                        cVar4.e(cVar5);
                                    }
                                }
                                cVar5 = cVar5.f14372f;
                                B10 = B10;
                                cVar4 = cVar4;
                            }
                            if (i13 == 1) {
                            }
                        }
                        B10 = C5571k.b(cVar4);
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void f(long j10, H<C5056m> h3) {
        c cVar = this.f59509d;
        if (cVar.b(j10) && h3.c(this) < 0) {
            cVar.c(j10);
            this.f59510e.j(j10);
        }
        B0.c<C5056m> cVar2 = this.f59516a;
        C5056m[] c5056mArr = cVar2.f755a;
        int i10 = cVar2.f757c;
        for (int i11 = 0; i11 < i10; i11++) {
            c5056mArr[i11].f(j10, h3);
        }
    }

    public final String toString() {
        return "Node(modifierNode=" + this.f59508c + ", children=" + this.f59516a + ", pointerIds=" + this.f59509d + ')';
    }
}
