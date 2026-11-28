package p252m1;

import B0.c;
import D0.n;
import F.A;
import F.B;
import F.C;
import F.C1100h;
import F.C1104l;
import F.C1106n;
import I.H0;
import Nj.C1727u0;
import O1.a;
import O1.b;
import S.C2046a0;
import S.C2057e;
import S.E;
import S.EnumC2098w0;
import S.J0;
import S.M;
import S.Q;
import S.S;
import S.T;
import S.V;
import S.W;
import S.Z;
import com.apple.android.music.library3.X0;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.jvm.internal.F;
import kotlin.jvm.internal.l;
import p042bi.v;
import p042bi.x;
import p042bi.y;
import p291o1.X;

/* JADX INFO: renamed from: m1.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5452j0 implements InterfaceC5434a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2046a0 f64978a;

    public C5452j0(C2046a0 c2046a0) {
        this.f64978a = c2046a0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5452j0) && l.c(this.f64978a, ((C5452j0) obj).f64978a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00a9  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p252m1.InterfaceC5434a0
    public final int g(InterfaceC5474v interfaceC5474v, List<? extends InterfaceC5472u> list, int i10) {
        int i11;
        C1100h c1100h;
        int i12;
        long jA;
        T.a aVar;
        char c10 = 2;
        int i13 = 1;
        ArrayList arrayListA = X.a(interfaceC5474v);
        C2046a0 c2046a0 = this.f64978a;
        c2046a0.getClass();
        List list2 = (List) v.e0(1, arrayListA);
        InterfaceC5472u interfaceC5472u = list2 != null ? (InterfaceC5472u) v.d0(list2) : null;
        List list3 = (List) v.e0(2, arrayListA);
        c2046a0.f18718g.b(interfaceC5472u, list3 != null ? (InterfaceC5472u) v.d0(list3) : null, b.b(0, i10, 7));
        List list4 = x.f36258a;
        List list5 = (List) v.d0(arrayListA);
        if (list5 != null) {
            list4 = list5;
        }
        int iX0 = interfaceC5474v.x0(c2046a0.f18714c);
        int iX1 = interfaceC5474v.x0(c2046a0.f18716e);
        W w = c2046a0.f18718g;
        int i14 = c2046a0.f18717f;
        c2046a0.getClass();
        if (list4.isEmpty()) {
            return 0;
        }
        int size = list4.size();
        int[] iArr = new int[size];
        int size2 = list4.size();
        int[] iArr2 = new int[size2];
        List list6 = list4;
        int size3 = list6.size();
        int i15 = 0;
        while (i15 < size3) {
            InterfaceC5472u interfaceC5472u2 = (InterfaceC5472u) list4.get(i15);
            char c11 = c10;
            int iV = interfaceC5472u2.v(i10);
            iArr[i15] = iV;
            iArr2[i15] = interfaceC5472u2.o(iV);
            i15++;
            c10 = c11;
        }
        if (Integer.MAX_VALUE >= list4.size() || !((aVar = w.f18683a) == T.a.ExpandIndicator || aVar == T.a.ExpandOrCollapseIndicator)) {
            if (Integer.MAX_VALUE >= list4.size()) {
                w.getClass();
                if (i14 >= 0) {
                    i11 = w.f18683a == T.a.ExpandOrCollapseIndicator ? 1 : 0;
                }
            }
        }
        int iMin = Math.min(Log.LOG_LEVEL_OFF - i11, list4.size());
        int i16 = 0;
        for (int i17 = 0; i17 < size; i17++) {
            i16 += iArr[i17];
        }
        int size4 = ((list4.size() - 1) * iX0) + i16;
        if (size2 == 0) {
            throw new NoSuchElementException();
        }
        int i18 = iArr2[0];
        int i19 = size2 - 1;
        int i20 = 0;
        if (1 <= i19) {
            int i21 = 1;
            while (true) {
                int i22 = iArr2[i21];
                if (i18 < i22) {
                    i18 = i22;
                }
                if (i21 == i19) {
                    break;
                }
                i21++;
            }
        }
        if (size == 0) {
            throw new NoSuchElementException();
        }
        int i23 = iArr[0];
        int i24 = size - 1;
        if (1 <= i24) {
            int i25 = 1;
            while (true) {
                int i26 = iArr[i25];
                if (i23 < i26) {
                    i23 = i26;
                }
                if (i25 == i24) {
                    break;
                }
                i25++;
            }
        }
        int i27 = size4;
        while (i23 <= i27 && i18 != i10) {
            int i28 = (i23 + i27) / 2;
            int i29 = S.f18666a;
            if (list4.isEmpty()) {
                int i30 = i20;
                jA = C1100h.a(i30, i30);
                i12 = i28;
                i13 = i13;
                iArr = iArr;
                iArr2 = iArr2;
            } else {
                int i31 = i20;
                iArr2 = iArr2;
                M m10 = new M(w, b.a(i31, i28, i31, Log.LOG_LEVEL_OFF), i14, iX0, iX1);
                InterfaceC5472u interfaceC5472u3 = (InterfaceC5472u) v.e0(i31, list4);
                int i32 = interfaceC5472u3 != null ? iArr2[i31] : i31;
                int i33 = interfaceC5472u3 != null ? iArr[i31] : 0;
                boolean z10 = list4.size() > i13 ? i13 : 0;
                long jA2 = C1100h.a(i28, Log.LOG_LEVEL_OFF);
                if (interfaceC5472u3 == null) {
                    i13 = i13;
                    c1100h = null;
                } else {
                    i13 = i13;
                    c1100h = new C1100h(C1100h.a(i33, i32));
                }
                int i34 = 0;
                int i35 = 0;
                if (m10.b(z10, 0, jA2, c1100h, 0, 0, 0, false, false).f18625b) {
                    C1100h c1100hA = w.a(0, 0, interfaceC5472u3 != null ? i13 : 0);
                    jA = C1100h.a(c1100hA != null ? (int) (c1100hA.f3635a & 4294967295L) : 0, 0);
                    i12 = i28;
                } else {
                    int size5 = list6.size();
                    int i36 = i28;
                    int i37 = 0;
                    int i38 = i33;
                    int i39 = 0;
                    int i40 = 0;
                    int i41 = i32;
                    int i42 = 0;
                    while (true) {
                        if (i40 >= size5) {
                            i12 = i28;
                            break;
                        }
                        int i43 = i36 - i38;
                        i37 = i40 + 1;
                        int iMax = Math.max(i39, i41);
                        InterfaceC5472u interfaceC5472u4 = (InterfaceC5472u) v.e0(i37, list4);
                        i41 = interfaceC5472u4 != null ? iArr2[i37] : 0;
                        int i44 = interfaceC5472u4 != null ? iArr[i37] + iX0 : 0;
                        i12 = i28;
                        int i45 = i37 - i42;
                        M.b bVarB = m10.b(i40 + 2 < list4.size() ? i13 : 0, i45, C1100h.a(i43, Log.LOG_LEVEL_OFF), interfaceC5472u4 == 0 ? null : new C1100h(C1100h.a(i44, i41)), i34, i35, iMax, false, false);
                        if (bVarB.f18624a) {
                            int i46 = iMax + iX1 + i35;
                            int i47 = i34;
                            M.a aVarA = m10.a(bVarB, interfaceC5472u4 != null ? i13 : 0, i47, i46, i43, i45);
                            int i48 = i44 - iX0;
                            i34 = i47 + 1;
                            if (bVarB.f18625b) {
                                if (aVarA != null && !aVarA.f18623d) {
                                    i46 = ((int) (aVarA.f18622c & 4294967295L)) + iX1 + i46;
                                }
                                i35 = i46;
                                break;
                            }
                            i38 = i48;
                            i42 = i37;
                            i35 = i46;
                            i36 = i12;
                            i39 = 0;
                        } else {
                            i38 = i44;
                            i36 = i43;
                            i39 = iMax;
                        }
                        size5 = size5;
                        i40 = i37;
                        i28 = i12;
                    }
                    jA = C1100h.a(i35 - iX1, i37);
                }
            }
            i18 = (int) (jA >> 32);
            int i49 = (int) (jA & 4294967295L);
            if (i18 > i10 || i49 < iMin) {
                int i50 = i12 + 1;
                if (i50 > i27) {
                    return i50;
                }
                i23 = i50;
            } else {
                if (i18 >= i10) {
                    return i12;
                }
                i27 = i12 - 1;
                i23 = i23;
            }
            size4 = i12;
            i20 = 0;
        }
        return size4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [S.a0] */
    /* JADX WARN: Type inference failed for: r0v18, types: [S.W0] */
    /* JADX WARN: Type inference failed for: r15v20, types: [T, m1.y0] */
    /* JADX WARN: Type inference failed for: r15v24, types: [T, m1.y0] */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r3v1, types: [S.Y, S.a0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v3, types: [S.Y] */
    /* JADX WARN: Type inference failed for: r8v5, types: [m1.y0[]] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p252m1.InterfaceC5434a0
    public final InterfaceC5436b0 h(InterfaceC5440d0 interfaceC5440d0, List<? extends Z> list, long j10) {
        n nVar;
        C1100h c1100h;
        M.b bVar;
        M.a aVarA;
        char c10;
        int i10;
        C1100h c1100h2;
        C1100h c1100h3;
        M.b bVar2;
        int i11;
        A a10;
        A a11;
        int i12;
        long jA;
        int i13;
        int i14;
        long jA2;
        int i15 = 0;
        ArrayList arrayListA = X.a(interfaceC5440d0);
        final ?? r10 = this.f64978a;
        int i16 = r10.f18717f;
        y yVar = y.f36259a;
        if (i16 != 0 && !arrayListA.isEmpty()) {
            int iG = a.g(j10);
            final W w = r10.f18718g;
            if (iG != 0 || w.f18683a == T.a.Visible) {
                List list2 = (List) v.b0(arrayListA);
                if (list2.isEmpty()) {
                    return interfaceC5440d0.G0(0, 0, yVar, new Z(0));
                }
                List list3 = (List) v.e0(1, arrayListA);
                Z z10 = list3 != null ? (Z) v.d0(list3) : null;
                List list4 = (List) v.e0(2, arrayListA);
                Z z11 = list4 != null ? (Z) v.d0(list4) : null;
                list2.size();
                w.getClass();
                EnumC2098w0 enumC2098w0 = EnumC2098w0.Horizontal;
                long jE = J0.e(J0.c(10, J0.b(j10, enumC2098w0)), enumC2098w0);
                if (z10 != null) {
                    S.c(z10, r10, jE, new p308oi.l() { // from class: S.U
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            int iD;
                            int iA;
                            p252m1.y0 y0Var = (p252m1.y0) obj;
                            if (y0Var != null) {
                                C2046a0 c2046a0 = r10;
                                iD = c2046a0.d(y0Var);
                                iA = c2046a0.a(y0Var);
                            } else {
                                iD = 0;
                                iA = 0;
                            }
                            C1100h c1100h4 = new C1100h(C1100h.a(iD, iA));
                            W w10 = w;
                            w10.f18688f = c1100h4;
                            w10.f18685c = y0Var;
                            return Unit.f62964a;
                        }
                    });
                    w.f18684b = z10;
                }
                if (z11 != null) {
                    S.c(z11, r10, jE, new V(w, i15, r10));
                    w.f18686d = z11;
                }
                Iterator it = list2.iterator();
                long jB = J0.b(j10, enumC2098w0);
                int i17 = S.f18666a;
                c cVar = new c(0, new InterfaceC5436b0[16]);
                int iH = a.h(jB);
                int iJ = a.j(jB);
                int iG2 = a.g(jB);
                B b10 = C1104l.f3644a;
                B b11 = new B();
                ArrayList arrayList = new ArrayList();
                int iCeil = (int) Math.ceil(interfaceC5440d0.A1(r10.f18714c));
                int iCeil2 = (int) Math.ceil(interfaceC5440d0.A1(r10.f18716e));
                long jA3 = b.a(0, iH, 0, iG2);
                long jE2 = J0.e(J0.c(14, jA3), enumC2098w0);
                F f10 = new F();
                if (it instanceof E) {
                    interfaceC5440d0.q1(iH);
                    interfaceC5440d0.q1(iG2);
                    nVar = new n(4);
                } else {
                    nVar = null;
                }
                Z zD = !it.hasNext() ? null : S.d(it, nVar);
                float f11 = 0.0f;
                if (zD != null) {
                    if (X0.e(X0.d(zD)) == 0.0f) {
                        X0.d(zD);
                        ?? Z10 = zD.z(jE2);
                        f10.f62969a = Z10;
                        Unit unit = Unit.f62964a;
                        jA2 = C1100h.a(r10.d(Z10), r10.a(Z10));
                    } else {
                        int iV = zD.v(Log.LOG_LEVEL_OFF);
                        jA2 = C1100h.a(iV, zD.o(iV));
                    }
                    c1100h = new C1100h(jA2);
                } else {
                    f11 = 0.0f;
                    c1100h = null;
                }
                Integer numValueOf = c1100h != null ? Integer.valueOf((int) (c1100h.f3635a >> 32)) : null;
                Integer numValueOf2 = c1100h != null ? Integer.valueOf((int) (c1100h.f3635a & 4294967295L)) : null;
                A a12 = new A();
                Integer numValueOf3 = numValueOf2;
                A a13 = new A();
                int[] iArr = C1106n.f3649a;
                C1100h c1100h4 = c1100h;
                C c11 = new C((Object) null);
                int i18 = r10.f18717f;
                W w10 = r10.f18718g;
                M m10 = new M(w10, jB, i18, iCeil, iCeil2);
                M.b bVarB = m10.b(it.hasNext(), 0, C1100h.a(iH, iG2), c1100h4, 0, 0, 0, false, false);
                int i19 = iCeil;
                if (bVarB.f18625b) {
                    bVar = bVarB;
                    aVarA = m10.a(bVar, c1100h4 != null, -1, 0, iH, 0);
                } else {
                    bVar = bVarB;
                    aVarA = null;
                }
                int i20 = iH;
                C c12 = c11;
                M.a aVar = aVarA;
                Z z12 = zD;
                A a14 = a13;
                A a15 = a12;
                M.b bVar3 = bVar;
                int i21 = iJ;
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                int i25 = 0;
                int i26 = 0;
                int i27 = i20;
                int i28 = iG2;
                int i29 = 0;
                ?? r11 = r10;
                while (!bVar3.f18625b && z12 != null) {
                    l.d(numValueOf);
                    int iIntValue = numValueOf.intValue();
                    l.d(numValueOf3);
                    int i30 = i20;
                    int i31 = i23 + iIntValue;
                    int iMax = Math.max(i29, numValueOf3.intValue());
                    int i32 = i27 - iIntValue;
                    int i33 = i22 + 1;
                    w10.getClass();
                    arrayList.add(z12);
                    b11.i(i22, f10.f62969a);
                    boolean z13 = z12.d() instanceof S.X0;
                    int i34 = i33 - i24;
                    boolean z14 = i34 < Integer.MAX_VALUE;
                    if (nVar != null) {
                        if (z14) {
                            int i35 = i32 - i19;
                            i10 = i34;
                            i13 = i35 < 0 ? 0 : i35;
                        } else {
                            i10 = i34;
                            i13 = i30;
                        }
                        interfaceC5440d0.q1(i13);
                        if (z14) {
                            i14 = i28;
                        } else {
                            i14 = (i28 - iMax) - iCeil2;
                            if (i14 < 0) {
                                i14 = 0;
                            }
                        }
                        interfaceC5440d0.q1(i14);
                        Unit unit2 = Unit.f62964a;
                    } else {
                        i10 = i34;
                    }
                    Z zD2 = !it.hasNext() ? null : S.d(it, nVar);
                    f10.f62969a = null;
                    if (zD2 != null) {
                        if (X0.e(X0.d(zD2)) == f11) {
                            X0.d(zD2);
                            ?? Z11 = zD2.z(jE2);
                            f10.f62969a = Z11;
                            Unit unit3 = Unit.f62964a;
                            jA = C1100h.a(r11.d(Z11), r11.a(Z11));
                        } else {
                            int iV2 = zD2.v(Log.LOG_LEVEL_OFF);
                            jA = C1100h.a(iV2, zD2.o(iV2));
                        }
                        c1100h2 = new C1100h(jA);
                    } else {
                        it = it;
                        c1100h2 = null;
                    }
                    Integer numValueOf4 = c1100h2 != null ? Integer.valueOf(((int) (c1100h2.f3635a >> 32)) + i19) : null;
                    numValueOf3 = c1100h2 != null ? Integer.valueOf((int) (c1100h2.f3635a & 4294967295L)) : null;
                    boolean zHasNext = it.hasNext();
                    int i36 = i25;
                    long jA4 = C1100h.a(i32, i28);
                    if (c1100h2 == null) {
                        c1100h3 = null;
                    } else {
                        l.d(numValueOf4);
                        int iIntValue2 = numValueOf4.intValue();
                        l.d(numValueOf3);
                        c1100h3 = new C1100h(C1100h.a(iIntValue2, numValueOf3.intValue()));
                    }
                    M.b bVarB2 = m10.b(zHasNext, i10, jA4, c1100h3, i36, i26, iMax, false, false);
                    int i37 = iMax;
                    if (bVarB2.f18624a) {
                        i12 = i30;
                        int iMin = Math.min(Math.max(i21, i31), i12);
                        int i38 = i26 + i37;
                        bVar2 = bVarB2;
                        M.a aVarA2 = m10.a(bVar2, c1100h2 != null, i36, i38, i32, i10);
                        a11 = a14;
                        a11.e(i37);
                        i28 = (iG2 - i38) - iCeil2;
                        A a16 = a15;
                        a16.e(i33);
                        i25 = i36 + 1;
                        i26 = i38 + iCeil2;
                        aVar = aVarA2;
                        a10 = a16;
                        i11 = i12;
                        i24 = i33;
                        numValueOf = numValueOf4 != null ? Integer.valueOf(numValueOf4.intValue() - i19) : null;
                        i37 = 0;
                        i21 = iMin;
                        i31 = 0;
                    } else {
                        bVar2 = bVarB2;
                        i11 = i32;
                        a10 = a15;
                        a11 = a14;
                        i12 = i30;
                        numValueOf = numValueOf4;
                        i25 = i36;
                    }
                    a15 = a10;
                    a14 = a11;
                    z12 = zD2;
                    bVar3 = bVar2;
                    i23 = i31;
                    i20 = i12;
                    r11 = r11;
                    i22 = i33;
                    i29 = i37;
                    it = it;
                    i27 = i11;
                }
                ?? r15 = r11;
                A a17 = a15;
                A a18 = a14;
                if (aVar != null) {
                    M.a aVar2 = aVar;
                    arrayList.add(aVar2.f18620a);
                    b11.i(arrayList.size() - 1, aVar2.f18621b);
                    int i39 = a17.f3637b - 1;
                    boolean z15 = aVar2.f18623d;
                    long j11 = aVar2.f18622c;
                    if (z15) {
                        a18.i(i39, Math.max(a18.b(i39), (int) (j11 & 4294967295L)));
                        a17.i(i39, a17.c() + 1);
                        Unit unit4 = Unit.f62964a;
                    } else {
                        a18.e((int) (j11 & 4294967295L));
                        a17.e(a17.c() + 1);
                    }
                }
                int size = arrayList.size();
                int i40 = i21;
                ?? r12 = new y0[size];
                for (int i41 = 0; i41 < size; i41++) {
                    r12[i41] = b11.b(i41);
                }
                int i42 = a17.f3637b;
                int[] iArr2 = new int[i42];
                int[] iArr3 = new int[i42];
                int[] iArr4 = a17.f3636a;
                int iMax2 = i40;
                int i43 = 0;
                int i44 = 0;
                int i45 = 0;
                while (i44 < i42) {
                    ArrayList arrayList2 = arrayList;
                    int i46 = iArr4[i44];
                    int iB = a18.b(i44);
                    C c13 = c12;
                    if (c13.a(i44)) {
                        c10 = 65535;
                    } else {
                        c10 = 65535;
                        iB = a.g(jA3) == Integer.MAX_VALUE ? Integer.MAX_VALUE : a.g(jA3) - i45;
                    }
                    c12 = c13;
                    A a19 = a18;
                    int i47 = i19;
                    int[] iArr5 = iArr4;
                    ?? r13 = r15;
                    c cVar2 = cVar;
                    InterfaceC5436b0 interfaceC5436b0N = C1727u0.n(r13, iMax2, a.i(jA3), a.h(jA3), iB, i47, interfaceC5440d0, arrayList2, r12, i43, i46, iArr2, i44);
                    int iG3 = interfaceC5436b0N.g();
                    int iE = interfaceC5436b0N.e();
                    iArr3[i44] = iE;
                    i45 += iE;
                    iMax2 = Math.max(iMax2, iG3);
                    cVar2.e(interfaceC5436b0N);
                    i44++;
                    i43 = i46;
                    cVar = cVar2;
                    i19 = i47;
                    a18 = a19;
                    r15 = r13;
                    arrayList = arrayList2;
                    iArr4 = iArr5;
                }
                ?? r14 = r15;
                c cVar3 = cVar;
                if (cVar3.f757c == 0) {
                    iMax2 = 0;
                    i45 = 0;
                }
                C2057e.m mVar = r14.f18713b;
                int iX0 = ((cVar3.f757c - 1) * interfaceC5440d0.x0(mVar.a())) + i45;
                int i48 = a.i(jB);
                int iG4 = a.g(jB);
                if (iX0 < i48) {
                    iX0 = i48;
                }
                if (iX0 <= iG4) {
                    iG4 = iX0;
                }
                mVar.b(interfaceC5440d0, iG4, iArr3, iArr2);
                int iJ2 = a.j(jB);
                int iH2 = a.h(jB);
                if (iMax2 < iJ2) {
                    iMax2 = iJ2;
                }
                if (iMax2 <= iH2) {
                    iH2 = iMax2;
                }
                return interfaceC5440d0.G0(iH2, iG4, yVar, new Q(cVar3, 0));
            }
        }
        return interfaceC5440d0.G0(0, 0, yVar, new H0(1));
    }

    public final int hashCode() {
        return this.f64978a.hashCode();
    }

    @Override // p252m1.InterfaceC5434a0
    public final int j(InterfaceC5474v interfaceC5474v, List<? extends InterfaceC5472u> list, int i10) {
        ArrayList arrayListA = X.a(interfaceC5474v);
        C2046a0 c2046a0 = this.f64978a;
        c2046a0.getClass();
        List list2 = (List) v.e0(1, arrayListA);
        InterfaceC5472u interfaceC5472u = list2 != null ? (InterfaceC5472u) v.d0(list2) : null;
        List list3 = (List) v.e0(2, arrayListA);
        c2046a0.f18718g.b(interfaceC5472u, list3 != null ? (InterfaceC5472u) v.d0(list3) : null, b.b(i10, 0, 13));
        x xVar = x.f36258a;
        List list4 = (List) v.d0(arrayListA);
        return c2046a0.g(list4 == null ? xVar : list4, i10, interfaceC5474v.x0(c2046a0.f18714c), interfaceC5474v.x0(c2046a0.f18716e), c2046a0.f18717f, c2046a0.f18718g);
    }

    @Override // p252m1.InterfaceC5434a0
    public final int k(InterfaceC5474v interfaceC5474v, List<? extends InterfaceC5472u> list, int i10) {
        ArrayList arrayListA = X.a(interfaceC5474v);
        C2046a0 c2046a0 = this.f64978a;
        c2046a0.getClass();
        List list2 = (List) v.e0(1, arrayListA);
        InterfaceC5472u interfaceC5472u = list2 != null ? (InterfaceC5472u) v.d0(list2) : null;
        List list3 = (List) v.e0(2, arrayListA);
        c2046a0.f18718g.b(interfaceC5472u, list3 != null ? (InterfaceC5472u) v.d0(list3) : null, b.b(i10, 0, 13));
        x xVar = x.f36258a;
        List list4 = (List) v.d0(arrayListA);
        return c2046a0.g(list4 == null ? xVar : list4, i10, interfaceC5474v.x0(c2046a0.f18714c), interfaceC5474v.x0(c2046a0.f18716e), c2046a0.f18717f, c2046a0.f18718g);
    }

    @Override // p252m1.InterfaceC5434a0
    public final int l(InterfaceC5474v interfaceC5474v, List<? extends InterfaceC5472u> list, int i10) {
        ArrayList arrayListA = X.a(interfaceC5474v);
        C2046a0 c2046a0 = this.f64978a;
        c2046a0.getClass();
        List list2 = (List) v.e0(1, arrayListA);
        InterfaceC5472u interfaceC5472u = list2 != null ? (InterfaceC5472u) v.d0(list2) : null;
        List list3 = (List) v.e0(2, arrayListA);
        c2046a0.f18718g.b(interfaceC5472u, list3 != null ? (InterfaceC5472u) v.d0(list3) : null, b.b(0, i10, 7));
        List list4 = x.f36258a;
        List list5 = (List) v.d0(arrayListA);
        if (list5 != null) {
            list4 = list5;
        }
        int iX0 = interfaceC5474v.x0(c2046a0.f18714c);
        c2046a0.getClass();
        int size = list4.size();
        int i11 = 0;
        int iMax = 0;
        int i12 = 0;
        int i13 = 0;
        while (i11 < size) {
            int iX = ((InterfaceC5472u) list4.get(i11)).x(i10) + iX0;
            int i14 = i11 + 1;
            if (i14 - i12 == Integer.MAX_VALUE || i14 == list4.size()) {
                iMax = Math.max(iMax, (i13 + iX) - iX0);
                i13 = 0;
                i12 = i11;
            } else {
                i13 += iX;
            }
            i11 = i14;
        }
        return iMax;
    }

    public final String toString() {
        return "MultiContentMeasurePolicyImpl(measurePolicy=" + this.f64978a + ')';
    }
}
