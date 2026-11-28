package U;

import E1.C1059s;
import O.D0;
import S.C2057e;
import S.O0;
import S.T0;
import Sb.K1;
import W.C2658q;
import W.K0;
import W.V;
import W.X;
import W.Z;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import p042bi.C3148l;
import p252m1.InterfaceC5436b0;
import p252m1.N0;
import p252m1.y0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u implements V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ L f21707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f21708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ T0 f21709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p445vi.m f21710d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C2057e.m f21711e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C2057e.InterfaceC0196e f21712f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Nj.G f21713g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ V0.I f21714h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ K0.a f21715i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ O0.e.a f21716j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ O0.e.b f21717k;

    public u(L l, boolean z10, T0 t9, p445vi.m mVar, C2057e.m mVar2, C2057e.InterfaceC0196e interfaceC0196e, Nj.G g10, V0.I i10, K0.a aVar, O0.e.a aVar2, O0.e.b bVar) {
        this.f21707a = l;
        this.f21708b = z10;
        this.f21709c = t9;
        this.f21710d = mVar;
        this.f21711e = mVar2;
        this.f21712f = interfaceC0196e;
        this.f21713g = g10;
        this.f21714h = i10;
        this.f21715i = aVar;
        this.f21716j = aVar2;
        this.f21717k = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:300:0x06fd  */
    /* JADX WARN: Code duplicated, block: B:301:0x0702  */
    /* JADX WARN: Code duplicated, block: B:304:0x070c  */
    /* JADX WARN: Code duplicated, block: B:305:0x0711  */
    /* JADX WARN: Code duplicated, block: B:308:0x0732  */
    /* JADX WARN: Code duplicated, block: B:310:0x073a  */
    /* JADX WARN: Code duplicated, block: B:311:0x0741  */
    /* JADX WARN: Code duplicated, block: B:312:0x0744  */
    /* JADX WARN: Code duplicated, block: B:314:0x074c  */
    /* JADX WARN: Code duplicated, block: B:316:0x0754  */
    /* JADX WARN: Code duplicated, block: B:318:0x075c  */
    /* JADX WARN: Code duplicated, block: B:319:0x0763  */
    /* JADX WARN: Code duplicated, block: B:321:0x076b  */
    /* JADX WARN: Code duplicated, block: B:326:0x0778  */
    /* JADX WARN: Code duplicated, block: B:329:0x079c  */
    /* JADX WARN: Code duplicated, block: B:330:0x07a1  */
    /* JADX WARN: Code duplicated, block: B:332:0x07a4  */
    /* JADX WARN: Code duplicated, block: B:333:0x07a9  */
    /* JADX WARN: Code duplicated, block: B:336:0x07b0  */
    /* JADX WARN: Code duplicated, block: B:338:0x07b5  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // W.V
    public final InterfaceC5436b0 a(X x10, long j10) {
        float fA;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        A a10;
        A a11;
        int i15;
        C2057e.InterfaceC0196e interfaceC0196e;
        List arrayList;
        int i16;
        int i17;
        ArrayList arrayList2;
        int i18;
        boolean z10;
        Nj.G g10;
        int i19;
        int i20;
        A a12;
        int i21;
        A a13;
        int i22;
        A a14;
        Integer numValueOf;
        A a15;
        boolean z11;
        int iIntValue;
        int iIntValue2;
        D0 d10;
        z zVar;
        L l;
        N0 n10;
        A a16;
        A a17;
        int[] iArr;
        L l10 = this.f21707a;
        l10.f21620s.getValue();
        boolean z12 = l10.f21604b;
        N0 n11 = x10.f24445b;
        boolean z13 = z12 || n11.k0();
        boolean z14 = this.f21708b;
        p378s7.x.c(j10, z14 ? D0.Vertical : D0.Horizontal);
        T0 t9 = this.f21709c;
        int iX0 = z14 ? n11.x0(t9.c(n11.getLayoutDirection())) : n11.x0(O0.d(t9, n11.getLayoutDirection()));
        int iX1 = z14 ? n11.x0(t9.b(n11.getLayoutDirection())) : n11.x0(O0.c(t9, n11.getLayoutDirection()));
        int iX2 = n11.x0(t9.f18671c);
        int iX3 = n11.x0(t9.f18673e) + iX2;
        int i23 = iX0 + iX1;
        int i24 = z14 ? iX3 : i23;
        int i25 = z14 ? iX2 : !z14 ? iX0 : iX1;
        int i26 = i24 - i25;
        long jI = O1.b.i(-i23, -iX3, j10);
        InterfaceC2413m interfaceC2413m = (InterfaceC2413m) this.f21710d.invoke();
        C2405e c2405eE = interfaceC2413m.e();
        int iH = O1.a.h(jI);
        int iG = O1.a.g(jI);
        c2405eE.f21657a.f(iH);
        c2405eE.f21658b.f(iG);
        C2057e.InterfaceC0196e interfaceC0196e2 = this.f21712f;
        C2057e.m mVar = this.f21711e;
        if (z14) {
            if (mVar == null) {
                R.d.b("null verticalArrangement when isVertical == true");
                throw new p020ai.h();
            }
            fA = mVar.a();
        } else {
            if (interfaceC0196e2 == null) {
                R.d.b("null horizontalAlignment when isVertical == false");
                throw new p020ai.h();
            }
            fA = interfaceC0196e2.a();
        }
        int iX4 = n11.x0(fA);
        int itemCount = interfaceC2413m.getItemCount();
        C2057e.InterfaceC0196e interfaceC0196e3 = interfaceC0196e2;
        int iG2 = z14 ? O1.a.g(j10) - iX3 : O1.a.h(j10) - i23;
        int i27 = i25;
        t tVar = new t(jI, this.f21708b, interfaceC2413m, x10, itemCount, iX4, this.f21716j, this.f21717k, i27, i26, (((long) iX0) << 32) | (((long) iX2) & 4294967295L), this.f21707a);
        int i28 = i27;
        M0.g gVarA = M0.g.a.a();
        Integer numValueOf2 = null;
        p308oi.l<Object, Unit> lVarE = gVarA != null ? gVarA.e() : null;
        M0.g gVarB = M0.g.a.b(gVarA);
        try {
            int iH2 = l10.h();
            F f10 = l10.f21607e;
            int iJ = G.b.j(iH2, interfaceC2413m, f10.f21590d);
            if (iH2 != iJ) {
                f10.f21587a.f(iJ);
                f10.f21591e.d(iH2);
            }
            int i29 = l10.i();
            Unit unit = Unit.f62964a;
            M0.g.a.d(gVarA, gVarB, lVarE);
            List<Integer> listA = C2658q.a(interfaceC2413m, l10.f21619r, l10.f21616o);
            float fFloatValue = (n11.k0() || !z13) ? l10.f21610h : ((Number) l10.w.f24510b.f6803b.getValue()).floatValue();
            boolean zK0 = n11.k0();
            if (i28 < 0) {
                R.d.a("invalid beforeContentPadding");
            }
            if (i26 < 0) {
                R.d.a("invalid afterContentPadding");
            }
            p042bi.x xVar = p042bi.x.f36258a;
            p042bi.y yVar = p042bi.y.f36259a;
            W.A<A> a18 = l10.f21615n;
            InterfaceC2413m interfaceC2413m2 = tVar.f21581b;
            int i30 = itemCount;
            boolean z15 = this.f21708b;
            Nj.G g11 = this.f21713g;
            V0.I i31 = this.f21714h;
            if (i30 <= 0) {
                int iJ2 = O1.a.j(jI);
                int i32 = O1.a.i(jI);
                a18.d(0, iJ2, i32, new ArrayList(), interfaceC2413m2.a(), tVar, z15, zK0, 1, z13, 0, 0, g11, i31);
                if (!zK0) {
                    long jB = a18.b();
                    if (!O1.l.b(jB, 0L)) {
                        iJ2 = O1.b.g((int) (jB >> 32), jI);
                        i32 = O1.b.f((int) (jB & 4294967295L), jI);
                    }
                }
                n10 = n11;
                zVar = new z(null, 0, false, 0.0f, n11.G0(O1.b.g(iJ2 + i23, j10), O1.b.f(i32 + iX3, j10), yVar, new x(0)), 0.0f, false, g11, x10, tVar.f21583d, xVar, -i28, iG2 + i26, 0, z15 ? D0.Vertical : D0.Horizontal, i26, iX4);
                l = l10;
            } else {
                int i33 = i29;
                int i34 = iG2;
                p042bi.x xVar2 = xVar;
                if (iJ >= i30) {
                    iJ = i30 - 1;
                    i33 = 0;
                }
                int iRound = Math.round(fFloatValue);
                int i35 = i33 - iRound;
                if (iJ == 0 && i35 < 0) {
                    iRound += i35;
                    i35 = 0;
                }
                C3148l c3148l = new C3148l();
                int i36 = -i28;
                int i37 = i36 + (iX4 < 0 ? iX4 : 0);
                int i38 = iJ;
                int i39 = i35 + i37;
                int iMax = 0;
                while (i39 < 0 && i38 > 0) {
                    float f11 = fFloatValue;
                    int i40 = i38 - 1;
                    int i41 = i36;
                    A aF = B.F(tVar, i40);
                    c3148l.add(0, aF);
                    iMax = Math.max(iMax, aF.f21576s);
                    i39 += aF.f21575r;
                    i38 = i40;
                    fFloatValue = f11;
                    i36 = i41;
                    xVar2 = xVar2;
                }
                float f12 = fFloatValue;
                int i42 = i36;
                p042bi.x xVar3 = xVar2;
                if (i39 < i37) {
                    iRound -= i37 - i39;
                    i39 = i37;
                }
                int i43 = iRound;
                int i44 = i39 - i37;
                int i45 = i34 + i26;
                int i46 = i45 < 0 ? 0 : i45;
                int i47 = iMax;
                int i48 = -i44;
                int i49 = i44;
                int i50 = i38;
                int i51 = 0;
                boolean z16 = false;
                while (i51 < c3148l.f36250c) {
                    if (i48 >= i46) {
                        c3148l.e(i51);
                        Unit unit2 = Unit.f62964a;
                        z16 = true;
                    } else {
                        i50++;
                        i48 += ((A) c3148l.get(i51)).f21575r;
                        i51++;
                    }
                }
                int i52 = i38;
                boolean z17 = z16;
                int i53 = i52;
                int iMax2 = i47;
                int i54 = i50;
                while (i54 < i30 && (i48 < i46 || i48 <= 0 || c3148l.isEmpty())) {
                    int i55 = i30;
                    A aF2 = B.F(tVar, i54);
                    int i56 = i46;
                    int i57 = aF2.f21575r;
                    i48 += i57;
                    int i58 = i37;
                    if (i48 > i37 || i54 == i55 - 1) {
                        int iMax3 = Math.max(iMax2, aF2.f21576s);
                        c3148l.addLast(aF2);
                        iMax2 = iMax3;
                    } else {
                        i49 -= i57;
                        Unit unit3 = Unit.f62964a;
                        i53 = i54 + 1;
                        z17 = true;
                    }
                    i54++;
                    i30 = i55;
                    i46 = i56;
                    i37 = i58;
                }
                int i59 = i30;
                if (i48 < i34) {
                    int i60 = i34 - i48;
                    i48 += i60;
                    i13 = i49 - i60;
                    while (i13 < i28 && i53 > 0) {
                        int i61 = i53 - 1;
                        int i62 = i60;
                        A aF3 = B.F(tVar, i61);
                        c3148l.add(0, aF3);
                        iMax2 = Math.max(iMax2, aF3.f21576s);
                        i13 += aF3.f21575r;
                        i53 = i61;
                        i60 = i62;
                        i28 = i28;
                    }
                    i10 = i28;
                    i11 = i43 + i60;
                    if (i13 < 0) {
                        i11 += i13;
                        i48 += i13;
                        i12 = i53;
                        i13 = 0;
                    } else {
                        i12 = i53;
                    }
                } else {
                    i10 = i28;
                    i11 = i43;
                    i12 = i53;
                    i13 = i49;
                }
                int i63 = iMax2;
                float f13 = (Integer.signum(Math.round(f12)) != Integer.signum(i11) || Math.abs(Math.round(f12)) < Math.abs(i11)) ? f12 : i11;
                float f14 = f12 - f13;
                float f15 = 0.0f;
                if (zK0 && i11 > i43 && f14 <= 0.0f) {
                    f15 = (i11 - i43) + f14;
                }
                if (i13 < 0) {
                    R.d.a("negative currentFirstItemScrollOffset");
                }
                int i64 = -i13;
                A a19 = (A) c3148l.first();
                if (i10 > 0 || iX4 < 0) {
                    int iD = c3148l.d();
                    int i65 = i13;
                    A a20 = a19;
                    int i66 = 0;
                    while (true) {
                        if (i66 >= iD) {
                            i14 = i65;
                            a10 = a20;
                            break;
                        }
                        a10 = a20;
                        int i67 = ((A) c3148l.get(i66)).f21575r;
                        if (i65 == 0 || i67 > i65) {
                            i14 = i65;
                            break;
                        }
                        i14 = i65;
                        if (i66 == p042bi.o.s(c3148l)) {
                            break;
                        }
                        i65 = i14 - i67;
                        i66++;
                        a20 = (A) c3148l.get(i66);
                    }
                    a11 = a10;
                    i15 = i14;
                } else {
                    i15 = i13;
                    a11 = a19;
                }
                int iMax4 = Math.max(0, i12);
                int i68 = i12 - 1;
                if (iMax4 <= i68) {
                    List arrayList3 = null;
                    while (true) {
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                        }
                        arrayList = arrayList3;
                        interfaceC0196e = interfaceC0196e3;
                        arrayList.add(B.F(tVar, i68));
                        if (i68 == iMax4) {
                            break;
                        }
                        i68--;
                        interfaceC0196e3 = interfaceC0196e;
                        arrayList3 = arrayList;
                    }
                } else {
                    interfaceC0196e = interfaceC0196e3;
                    arrayList = null;
                }
                List<Integer> list = listA;
                int size = list.size() - 1;
                if (size >= 0) {
                    while (true) {
                        int i69 = size - 1;
                        int iIntValue3 = listA.get(size).intValue();
                        if (iIntValue3 < iMax4) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(B.F(tVar, iIntValue3));
                        }
                        if (i69 < 0) {
                            break;
                        }
                        size = i69;
                    }
                }
                if (arrayList == null) {
                    arrayList = xVar3;
                }
                List list2 = arrayList;
                int size2 = list2.size();
                int iMax5 = i63;
                for (int i70 = 0; i70 < size2; i70++) {
                    iMax5 = Math.max(iMax5, ((A) arrayList.get(i70)).f21576s);
                }
                int iMin = Math.min(((A) p042bi.v.l0(c3148l)).f21559a, i59 - 1);
                int i71 = ((A) p042bi.v.l0(c3148l)).f21559a + 1;
                if (i71 <= iMin) {
                    ArrayList arrayList4 = null;
                    while (true) {
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                        }
                        i16 = iMax5;
                        arrayList2 = arrayList4;
                        i17 = i54;
                        arrayList2.add(B.F(tVar, i71));
                        if (i71 == iMin) {
                            break;
                        }
                        i71++;
                        i54 = i17;
                        arrayList4 = arrayList2;
                        iMax5 = i16;
                    }
                } else {
                    i16 = iMax5;
                    i17 = i54;
                    arrayList2 = null;
                }
                if (arrayList2 != null && ((A) p042bi.v.l0(arrayList2)).f21559a > iMin) {
                    iMin = ((A) p042bi.v.l0(arrayList2)).f21559a;
                }
                int size3 = list.size();
                List arrayList5 = arrayList2;
                int i72 = 0;
                while (i72 < size3) {
                    List<Integer> list3 = listA;
                    int iIntValue4 = listA.get(i72).intValue();
                    if (iIntValue4 > iMin) {
                        if (arrayList5 == null) {
                            arrayList5 = new ArrayList();
                        }
                        arrayList5.add(B.F(tVar, iIntValue4));
                    }
                    i72++;
                    listA = list3;
                }
                if (arrayList5 == null) {
                    arrayList5 = xVar3;
                }
                List list4 = arrayList5;
                int size4 = list4.size();
                int iMax6 = i16;
                int i73 = 0;
                while (i73 < size4) {
                    iMax6 = Math.max(iMax6, ((A) arrayList5.get(i73)).f21576s);
                    i73++;
                    list4 = list4;
                }
                List list5 = list4;
                boolean z18 = kotlin.jvm.internal.l.c(a11, c3148l.first()) && arrayList.isEmpty() && arrayList5.isEmpty();
                int iG3 = O1.b.g(z15 ? iMax6 : i48, jI);
                if (z15) {
                    iMax6 = i48;
                }
                int iF = O1.b.f(iMax6, jI);
                if (z15) {
                    iG3 = iF;
                }
                boolean z19 = i48 < Math.min(iG3, i34);
                if (z19 && i64 != 0) {
                    R.d.c("non-zero itemsScrollOffset");
                }
                A a21 = a11;
                final ArrayList arrayList6 = new ArrayList(arrayList5.size() + arrayList.size() + c3148l.d());
                if (z19) {
                    if (!arrayList.isEmpty() || !arrayList5.isEmpty()) {
                        R.d.a("no extra items");
                    }
                    int iD2 = c3148l.d();
                    i18 = iG3;
                    int[] iArr2 = new int[iD2];
                    for (int i74 = 0; i74 < iD2; i74++) {
                        iArr2[i74] = ((A) c3148l.get(i74)).f21573p;
                    }
                    int[] iArr3 = new int[iD2];
                    if (z15) {
                        if (mVar == null) {
                            R.d.b("null verticalArrangement when isVertical == true");
                            throw new p020ai.h();
                        }
                        mVar.b(x10, iG3, iArr2, iArr3);
                        iArr = iArr3;
                    } else {
                        if (interfaceC0196e == null) {
                            R.d.b("null horizontalArrangement when isVertical == false");
                            throw new p020ai.h();
                        }
                        iArr = iArr3;
                        interfaceC0196e.c(x10, iG3, iArr2, O1.n.Ltr, iArr);
                    }
                    p425ui.f fVarT = p042bi.n.T(iArr);
                    int i75 = fVarT.f76976a;
                    int i76 = fVarT.f76977b;
                    int i77 = fVarT.f76978c;
                    if ((i77 > 0 && i75 <= i76) || (i77 < 0 && i76 <= i75)) {
                        while (true) {
                            int i78 = iArr[i75];
                            A a22 = (A) c3148l.get(i75);
                            a22.h(i78, i18, iF);
                            arrayList6.add(a22);
                            if (i75 == i76) {
                                break;
                            }
                            i75 += i77;
                        }
                    }
                } else {
                    i34 = i34;
                    i18 = iG3;
                    int size5 = list2.size();
                    int i79 = i64;
                    int i80 = 0;
                    while (i80 < size5) {
                        int i81 = size5;
                        A a23 = (A) arrayList.get(i80);
                        i79 -= a23.f21575r;
                        a23.h(i79, i18, iF);
                        arrayList6.add(a23);
                        i80++;
                        size5 = i81;
                    }
                    int iD3 = c3148l.d();
                    int i82 = i64;
                    for (int i83 = 0; i83 < iD3; i83++) {
                        A a24 = (A) c3148l.get(i83);
                        a24.h(i82, i18, iF);
                        arrayList6.add(a24);
                        i82 += a24.f21575r;
                    }
                    int size6 = list5.size();
                    for (int i84 = 0; i84 < size6; i84++) {
                        A a25 = (A) arrayList5.get(i84);
                        a25.h(i82, i18, iF);
                        arrayList6.add(a25);
                        i82 += a25.f21575r;
                    }
                }
                float f16 = f13;
                int i85 = i34;
                int i86 = i17;
                int i87 = i48;
                a18.d((int) f13, i18, iF, arrayList6, interfaceC2413m2.a(), tVar, z15, zK0, 1, z13, i15, i87, r19, i31);
                int i88 = i15;
                if (zK0) {
                    z10 = zK0;
                    g10 = g11;
                } else {
                    long jB2 = a18.b();
                    z10 = zK0;
                    g10 = g11;
                    if (!O1.l.b(jB2, 0L)) {
                        int i89 = z15 ? iF : i18;
                        int iG4 = O1.b.g(Math.max(i18, (int) (jB2 >> 32)), r53);
                        int iF2 = O1.b.f(Math.max(iF, (int) (jB2 & 4294967295L)), jI);
                        int i90 = z15 ? iF2 : iG4;
                        if (i90 != i89) {
                            int size7 = arrayList6.size();
                            for (int i91 = 0; i91 < size7; i91++) {
                                A a26 = (A) arrayList6.get(i91);
                                a26.f21578u = i90;
                                a26.w = a26.f21566h + i90;
                            }
                        }
                        i19 = iG4;
                        i20 = iF2;
                    }
                    a12 = (A) c3148l.q();
                    if (a12 != null) {
                        i21 = a12.f21559a;
                    } else {
                        i21 = 0;
                    }
                    a13 = (A) c3148l.u();
                    if (a13 != null) {
                        i22 = a13.f21559a;
                    } else {
                        i22 = 0;
                    }
                    int i92 = i19;
                    final List listD = C1059s.d(this.f21715i, i21, i22, arrayList6, interfaceC2413m2.c(), i10, i26, i92, i20, new K1(tVar, 1));
                    if (z18) {
                        a17 = (A) p042bi.v.d0(arrayList6);
                        if (a17 != null) {
                            numValueOf = Integer.valueOf(a17.f21559a);
                        } else {
                            numValueOf = null;
                        }
                    } else {
                        a14 = (A) c3148l.q();
                        if (a14 != null) {
                            numValueOf = Integer.valueOf(a14.f21559a);
                        } else {
                            numValueOf = null;
                        }
                    }
                    if (z18) {
                        a16 = (A) p042bi.v.m0(arrayList6);
                        if (a16 != null) {
                            numValueOf2 = Integer.valueOf(a16.f21559a);
                        }
                    } else {
                        a15 = (A) c3148l.u();
                        if (a15 != null) {
                            numValueOf2 = Integer.valueOf(a15.f21559a);
                        }
                    }
                    if (i86 >= i59 || i87 > i85) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    final InterfaceC7000t0<Unit> interfaceC7000t0 = l10.f21623v;
                    final boolean z20 = z10;
                    InterfaceC5436b0 interfaceC5436b0G0 = n11.G0(O1.b.g(i92 + i23, j10), O1.b.f(i20 + iX3, j10), yVar, new p308oi.l() { // from class: U.y
                        /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            boolean z21;
                            y0.a aVar = (y0.a) obj;
                            ArrayList arrayList7 = arrayList6;
                            ?? r10 = listD;
                            aVar.f65024a = true;
                            int size8 = arrayList7.size();
                            int i93 = 0;
                            while (true) {
                                z21 = z20;
                                if (i93 >= size8) {
                                    break;
                                }
                                ((A) arrayList7.get(i93)).f(aVar, z21);
                                i93++;
                            }
                            int size9 = ((Collection) r10).size();
                            for (int i94 = 0; i94 < size9; i94++) {
                                ((A) r10.get(i94)).f(aVar, z21);
                            }
                            Unit unit4 = Unit.f62964a;
                            aVar.f65024a = false;
                            interfaceC7000t0.getValue();
                            return Unit.f62964a;
                        }
                    });
                    if (numValueOf != null) {
                        iIntValue = numValueOf.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    if (numValueOf2 != null) {
                        iIntValue2 = numValueOf2.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    List listA2 = Z.a(iIntValue, iIntValue2, arrayList6, listD);
                    if (z15) {
                        d10 = D0.Vertical;
                    } else {
                        d10 = D0.Horizontal;
                    }
                    l = l10;
                    n10 = n11;
                    zVar = new z(a21, i88, z11, f16, interfaceC5436b0G0, f15, z17, g10, x10, tVar.f21583d, listA2, i42, i45, i59, d10, i26, iX4);
                }
                i19 = i18;
                i20 = iF;
                a12 = (A) c3148l.q();
                if (a12 != null) {
                    i21 = a12.f21559a;
                } else {
                    i21 = 0;
                }
                a13 = (A) c3148l.u();
                if (a13 != null) {
                    i22 = a13.f21559a;
                } else {
                    i22 = 0;
                }
                int i93 = i19;
                final List listD2 = C1059s.d(this.f21715i, i21, i22, arrayList6, interfaceC2413m2.c(), i10, i26, i93, i20, new K1(tVar, 1));
                if (z18) {
                    a17 = (A) p042bi.v.d0(arrayList6);
                    if (a17 != null) {
                        numValueOf = Integer.valueOf(a17.f21559a);
                    } else {
                        numValueOf = null;
                    }
                } else {
                    a14 = (A) c3148l.q();
                    if (a14 != null) {
                        numValueOf = Integer.valueOf(a14.f21559a);
                    } else {
                        numValueOf = null;
                    }
                }
                if (z18) {
                    a16 = (A) p042bi.v.m0(arrayList6);
                    if (a16 != null) {
                        numValueOf2 = Integer.valueOf(a16.f21559a);
                    }
                } else {
                    a15 = (A) c3148l.u();
                    if (a15 != null) {
                        numValueOf2 = Integer.valueOf(a15.f21559a);
                    }
                }
                if (i86 >= i59) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                final InterfaceC7000t0 interfaceC7000t1 = l10.f21623v;
                final boolean z21 = z10;
                InterfaceC5436b0 interfaceC5436b0G1 = n11.G0(O1.b.g(i93 + i23, j10), O1.b.f(i20 + iX3, j10), yVar, new p308oi.l() { // from class: U.y
                    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        boolean z22;
                        y0.a aVar = (y0.a) obj;
                        ArrayList arrayList7 = arrayList6;
                        ?? r10 = listD2;
                        aVar.f65024a = true;
                        int size8 = arrayList7.size();
                        int i94 = 0;
                        while (true) {
                            z22 = z21;
                            if (i94 >= size8) {
                                break;
                            }
                            ((A) arrayList7.get(i94)).f(aVar, z22);
                            i94++;
                        }
                        int size9 = ((Collection) r10).size();
                        for (int i95 = 0; i95 < size9; i95++) {
                            ((A) r10.get(i95)).f(aVar, z22);
                        }
                        Unit unit4 = Unit.f62964a;
                        aVar.f65024a = false;
                        interfaceC7000t1.getValue();
                        return Unit.f62964a;
                    }
                });
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = 0;
                }
                if (numValueOf2 != null) {
                    iIntValue2 = numValueOf2.intValue();
                } else {
                    iIntValue2 = 0;
                }
                List listA3 = Z.a(iIntValue, iIntValue2, arrayList6, listD2);
                if (z15) {
                    d10 = D0.Vertical;
                } else {
                    d10 = D0.Horizontal;
                }
                l = l10;
                n10 = n11;
                zVar = new z(a21, i88, z11, f16, interfaceC5436b0G1, f15, z17, g10, x10, tVar.f21583d, listA3, i42, i45, i59, d10, i26, iX4);
            }
            L l11 = l;
            l11.g(zVar, n10.k0(), false);
            C2401a c2401a = l11.f21603a;
            return zVar;
        } catch (Throwable th2) {
            M0.g.a.d(gVarA, gVarB, lVarE);
            throw th2;
        }
    }
}
