package p757m1;

import bi.C10083v;
import bi.C10085x;
import bi.C10086y;
import com.apple.android.music.library3.C12960X0;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p022B0.C0212c;
import p066D0.C0744n;
import p108F.C1174A;
import p108F.C1175B;
import p108F.C1176C;
import p108F.C1213h;
import p108F.C1217l;
import p108F.C1219n;
import p170I.C2056H0;
import p292Nj.C4130u0;
import p295O1.C4287a;
import p295O1.C4288b;
import p377S.AbstractC5558T;
import p377S.C5524E;
import p377S.C5540J0;
import p377S.C5545M;
import p377S.C5553Q;
import p377S.C5556S;
import p377S.C5562V;
import p377S.C5564W;
import p377S.C5567X0;
import p377S.C5570Z;
import p377S.C5573a0;
import p377S.C5584e;
import p377S.EnumC5639w0;
import p757m1.AbstractC20556y0;
import p786o1.C20985X;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: m1.j0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20526j0 implements InterfaceC20508a0 {

    /* JADX INFO: renamed from: a */
    public final C5573a0 f66629a;

    public C20526j0(C5573a0 c5573a0) {
        this.f66629a = c5573a0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C20526j0) && C19981l.m26521c(this.f66629a, ((C20526j0) obj).f66629a);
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
    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: g */
    public final int mo2982g(InterfaceC20549v interfaceC20549v, List<? extends InterfaceC20547u> list, int i10) {
        int i11;
        C1213h c1213h;
        int i12;
        long jM2113a;
        AbstractC5558T.a aVar;
        char c10 = 2;
        int i13 = 1;
        ArrayList arrayListM27696a = C20985X.m27696a(interfaceC20549v);
        C5573a0 c5573a0 = this.f66629a;
        c5573a0.getClass();
        List list2 = (List) C10083v.m14449e0(1, arrayListM27696a);
        InterfaceC20547u interfaceC20547u = list2 != null ? (InterfaceC20547u) C10083v.m14448d0(list2) : null;
        List list3 = (List) C10083v.m14449e0(2, arrayListM27696a);
        c5573a0.f18959g.m8162b(interfaceC20547u, list3 != null ? (InterfaceC20547u) C10083v.m14448d0(list3) : null, C4288b.m6460b(0, i10, 7));
        List list4 = C10085x.f36819a;
        List list5 = (List) C10083v.m14448d0(arrayListM27696a);
        if (list5 != null) {
            list4 = list5;
        }
        int iMo6324x0 = interfaceC20549v.mo6324x0(c5573a0.f18955c);
        int iMo6324x1 = interfaceC20549v.mo6324x0(c5573a0.f18957e);
        C5564W c5564w = c5573a0.f18959g;
        int i14 = c5573a0.f18958f;
        c5573a0.getClass();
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
            InterfaceC20547u interfaceC20547u2 = (InterfaceC20547u) list4.get(i15);
            char c11 = c10;
            int iMo27068v = interfaceC20547u2.mo27068v(i10);
            iArr[i15] = iMo27068v;
            iArr2[i15] = interfaceC20547u2.mo27067o(iMo27068v);
            i15++;
            c10 = c11;
        }
        if (Integer.MAX_VALUE >= list4.size() || !((aVar = c5564w.f18924a) == AbstractC5558T.a.ExpandIndicator || aVar == AbstractC5558T.a.ExpandOrCollapseIndicator)) {
            if (Integer.MAX_VALUE >= list4.size()) {
                c5564w.getClass();
                if (i14 >= 0) {
                    i11 = c5564w.f18924a == AbstractC5558T.a.ExpandOrCollapseIndicator ? 1 : 0;
                }
            }
        }
        int iMin = Math.min(Log.LOG_LEVEL_OFF - i11, list4.size());
        int i16 = 0;
        for (int i17 = 0; i17 < size; i17++) {
            i16 += iArr[i17];
        }
        int size4 = ((list4.size() - 1) * iMo6324x0) + i16;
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
            int i29 = C5556S.f18907a;
            if (list4.isEmpty()) {
                int i30 = i20;
                jM2113a = C1213h.m2113a(i30, i30);
                i12 = i28;
                i13 = i13;
                iArr = iArr;
                iArr2 = iArr2;
            } else {
                int i31 = i20;
                iArr2 = iArr2;
                C5545M c5545m = new C5545M(c5564w, C4288b.m6459a(i31, i28, i31, Log.LOG_LEVEL_OFF), i14, iMo6324x0, iMo6324x1);
                InterfaceC20547u interfaceC20547u3 = (InterfaceC20547u) C10083v.m14449e0(i31, list4);
                int i32 = interfaceC20547u3 != null ? iArr2[i31] : i31;
                int i33 = interfaceC20547u3 != null ? iArr[i31] : 0;
                boolean z10 = list4.size() > i13 ? i13 : 0;
                long jM2113a2 = C1213h.m2113a(i28, Log.LOG_LEVEL_OFF);
                if (interfaceC20547u3 == null) {
                    i13 = i13;
                    c1213h = null;
                } else {
                    i13 = i13;
                    c1213h = new C1213h(C1213h.m2113a(i33, i32));
                }
                int i34 = 0;
                int i35 = 0;
                if (c5545m.m8142b(z10, 0, jM2113a2, c1213h, 0, 0, 0, false, false).f18866b) {
                    C1213h c1213hM8161a = c5564w.m8161a(0, 0, interfaceC20547u3 != null ? i13 : 0);
                    jM2113a = C1213h.m2113a(c1213hM8161a != null ? (int) (c1213hM8161a.f3645a & 4294967295L) : 0, 0);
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
                        InterfaceC20547u interfaceC20547u4 = (InterfaceC20547u) C10083v.m14449e0(i37, list4);
                        i41 = interfaceC20547u4 != null ? iArr2[i37] : 0;
                        int i44 = interfaceC20547u4 != null ? iArr[i37] + iMo6324x0 : 0;
                        i12 = i28;
                        int i45 = i37 - i42;
                        C5545M.b bVarM8142b = c5545m.m8142b(i40 + 2 < list4.size() ? i13 : 0, i45, C1213h.m2113a(i43, Log.LOG_LEVEL_OFF), interfaceC20547u4 == 0 ? null : new C1213h(C1213h.m2113a(i44, i41)), i34, i35, iMax, false, false);
                        if (bVarM8142b.f18865a) {
                            int i46 = iMax + iMo6324x1 + i35;
                            int i47 = i34;
                            C5545M.a aVarM8141a = c5545m.m8141a(bVarM8142b, interfaceC20547u4 != null ? i13 : 0, i47, i46, i43, i45);
                            int i48 = i44 - iMo6324x0;
                            i34 = i47 + 1;
                            if (bVarM8142b.f18866b) {
                                if (aVarM8141a != null && !aVarM8141a.f18864d) {
                                    i46 = ((int) (aVarM8141a.f18863c & 4294967295L)) + iMo6324x1 + i46;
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
                    jM2113a = C1213h.m2113a(i35 - iMo6324x1, i37);
                }
            }
            i18 = (int) (jM2113a >> 32);
            int i49 = (int) (jM2113a & 4294967295L);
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
    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: h */
    public final InterfaceC20510b0 mo2983h(InterfaceC20514d0 interfaceC20514d0, List<? extends InterfaceC20506Z> list, long j10) {
        C0744n c0744n;
        C1213h c1213h;
        C5545M.b bVar;
        C5545M.a aVarM8141a;
        char c10;
        int i10;
        C1213h c1213h2;
        C1213h c1213h3;
        C5545M.b bVar2;
        int i11;
        C1174A c1174a;
        C1174A c1174a2;
        int i12;
        long jM2113a;
        int i13;
        int i14;
        long jM2113a2;
        int i15 = 0;
        ArrayList arrayListM27696a = C20985X.m27696a(interfaceC20514d0);
        final ?? r10 = this.f66629a;
        int i16 = r10.f18958f;
        C10086y c10086y = C10086y.f36820a;
        if (i16 != 0 && !arrayListM27696a.isEmpty()) {
            int iM6452g = C4287a.m6452g(j10);
            final C5564W c5564w = r10.f18959g;
            if (iM6452g != 0 || c5564w.f18924a == AbstractC5558T.a.Visible) {
                List list2 = (List) C10083v.m14446b0(arrayListM27696a);
                if (list2.isEmpty()) {
                    return interfaceC20514d0.mo9770G0(0, 0, c10086y, new C5570Z(0));
                }
                List list3 = (List) C10083v.m14449e0(1, arrayListM27696a);
                InterfaceC20506Z interfaceC20506Z = list3 != null ? (InterfaceC20506Z) C10083v.m14448d0(list3) : null;
                List list4 = (List) C10083v.m14449e0(2, arrayListM27696a);
                InterfaceC20506Z interfaceC20506Z2 = list4 != null ? (InterfaceC20506Z) C10083v.m14448d0(list4) : null;
                list2.size();
                c5564w.getClass();
                EnumC5639w0 enumC5639w0 = EnumC5639w0.Horizontal;
                long jM8140e = C5540J0.m8140e(C5540J0.m8138c(10, C5540J0.m8137b(j10, enumC5639w0)), enumC5639w0);
                if (interfaceC20506Z != null) {
                    C5556S.m8159c(interfaceC20506Z, r10, jM8140e, new InterfaceC21233l() { // from class: S.U
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj) {
                            int iMo8166d;
                            int iMo8163a;
                            AbstractC20556y0 abstractC20556y0 = (AbstractC20556y0) obj;
                            if (abstractC20556y0 != null) {
                                C5573a0 c5573a0 = r10;
                                iMo8166d = c5573a0.mo8166d(abstractC20556y0);
                                iMo8163a = c5573a0.mo8163a(abstractC20556y0);
                            } else {
                                iMo8166d = 0;
                                iMo8163a = 0;
                            }
                            C1213h c1213h4 = new C1213h(C1213h.m2113a(iMo8166d, iMo8163a));
                            C5564W c5564w2 = c5564w;
                            c5564w2.f18929f = c1213h4;
                            c5564w2.f18926c = abstractC20556y0;
                            return Unit.f64582a;
                        }
                    });
                    c5564w.f18925b = interfaceC20506Z;
                }
                if (interfaceC20506Z2 != null) {
                    C5556S.m8159c(interfaceC20506Z2, r10, jM8140e, new C5562V(c5564w, i15, r10));
                    c5564w.f18927d = interfaceC20506Z2;
                }
                Iterator it = list2.iterator();
                long jM8137b = C5540J0.m8137b(j10, enumC5639w0);
                int i17 = C5556S.f18907a;
                C0212c c0212c = new C0212c(0, new InterfaceC20510b0[16]);
                int iM6453h = C4287a.m6453h(jM8137b);
                int iM6455j = C4287a.m6455j(jM8137b);
                int iM6452g2 = C4287a.m6452g(jM8137b);
                C1175B c1175b = C1217l.f3654a;
                C1175B c1175b2 = new C1175B();
                ArrayList arrayList = new ArrayList();
                int iCeil = (int) Math.ceil(interfaceC20514d0.mo6312A1(r10.f18955c));
                int iCeil2 = (int) Math.ceil(interfaceC20514d0.mo6312A1(r10.f18957e));
                long jM6459a = C4288b.m6459a(0, iM6453h, 0, iM6452g2);
                long jM8140e2 = C5540J0.m8140e(C5540J0.m8138c(14, jM6459a), enumC5639w0);
                C19964F c19964f = new C19964F();
                if (it instanceof C5524E) {
                    interfaceC20514d0.mo6322q1(iM6453h);
                    interfaceC20514d0.mo6322q1(iM6452g2);
                    c0744n = new C0744n(4);
                } else {
                    c0744n = null;
                }
                InterfaceC20506Z interfaceC20506ZM8160d = !it.hasNext() ? null : C5556S.m8160d(it, c0744n);
                float f10 = 0.0f;
                if (interfaceC20506ZM8160d != null) {
                    if (C12960X0.m16704e(C12960X0.m16703d(interfaceC20506ZM8160d)) == 0.0f) {
                        C12960X0.m16703d(interfaceC20506ZM8160d);
                        ?? Mo27057z = interfaceC20506ZM8160d.mo27057z(jM8140e2);
                        c19964f.f64587a = Mo27057z;
                        Unit unit = Unit.f64582a;
                        jM2113a2 = C1213h.m2113a(r10.mo8166d(Mo27057z), r10.mo8163a(Mo27057z));
                    } else {
                        int iMo27068v = interfaceC20506ZM8160d.mo27068v(Log.LOG_LEVEL_OFF);
                        jM2113a2 = C1213h.m2113a(iMo27068v, interfaceC20506ZM8160d.mo27067o(iMo27068v));
                    }
                    c1213h = new C1213h(jM2113a2);
                } else {
                    f10 = 0.0f;
                    c1213h = null;
                }
                Integer numValueOf = c1213h != null ? Integer.valueOf((int) (c1213h.f3645a >> 32)) : null;
                Integer numValueOf2 = c1213h != null ? Integer.valueOf((int) (c1213h.f3645a & 4294967295L)) : null;
                C1174A c1174a3 = new C1174A();
                Integer numValueOf3 = numValueOf2;
                C1174A c1174a4 = new C1174A();
                int[] iArr = C1219n.f3659a;
                C1213h c1213h4 = c1213h;
                C1176C c1176c = new C1176C((Object) null);
                int i18 = r10.f18958f;
                C5564W c5564w2 = r10.f18959g;
                C5545M c5545m = new C5545M(c5564w2, jM8137b, i18, iCeil, iCeil2);
                C5545M.b bVarM8142b = c5545m.m8142b(it.hasNext(), 0, C1213h.m2113a(iM6453h, iM6452g2), c1213h4, 0, 0, 0, false, false);
                int i19 = iCeil;
                if (bVarM8142b.f18866b) {
                    bVar = bVarM8142b;
                    aVarM8141a = c5545m.m8141a(bVar, c1213h4 != null, -1, 0, iM6453h, 0);
                } else {
                    bVar = bVarM8142b;
                    aVarM8141a = null;
                }
                int i20 = iM6453h;
                C1176C c1176c2 = c1176c;
                C5545M.a aVar = aVarM8141a;
                InterfaceC20506Z interfaceC20506Z3 = interfaceC20506ZM8160d;
                C1174A c1174a5 = c1174a4;
                C1174A c1174a6 = c1174a3;
                C5545M.b bVar3 = bVar;
                int i21 = iM6455j;
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                int i25 = 0;
                int i26 = 0;
                int i27 = i20;
                int i28 = iM6452g2;
                int i29 = 0;
                ?? r11 = r10;
                while (!bVar3.f18866b && interfaceC20506Z3 != null) {
                    C19981l.m26522d(numValueOf);
                    int iIntValue = numValueOf.intValue();
                    C19981l.m26522d(numValueOf3);
                    int i30 = i20;
                    int i31 = i23 + iIntValue;
                    int iMax = Math.max(i29, numValueOf3.intValue());
                    int i32 = i27 - iIntValue;
                    int i33 = i22 + 1;
                    c5564w2.getClass();
                    arrayList.add(interfaceC20506Z3);
                    c1175b2.m2002i(i22, c19964f.f64587a);
                    boolean z10 = interfaceC20506Z3.mo27064d() instanceof C5567X0;
                    int i34 = i33 - i24;
                    boolean z11 = i34 < Integer.MAX_VALUE;
                    if (c0744n != null) {
                        if (z11) {
                            int i35 = i32 - i19;
                            i10 = i34;
                            i13 = i35 < 0 ? 0 : i35;
                        } else {
                            i10 = i34;
                            i13 = i30;
                        }
                        interfaceC20514d0.mo6322q1(i13);
                        if (z11) {
                            i14 = i28;
                        } else {
                            i14 = (i28 - iMax) - iCeil2;
                            if (i14 < 0) {
                                i14 = 0;
                            }
                        }
                        interfaceC20514d0.mo6322q1(i14);
                        Unit unit2 = Unit.f64582a;
                    } else {
                        i10 = i34;
                    }
                    InterfaceC20506Z interfaceC20506ZM8160d2 = !it.hasNext() ? null : C5556S.m8160d(it, c0744n);
                    c19964f.f64587a = null;
                    if (interfaceC20506ZM8160d2 != null) {
                        if (C12960X0.m16704e(C12960X0.m16703d(interfaceC20506ZM8160d2)) == f10) {
                            C12960X0.m16703d(interfaceC20506ZM8160d2);
                            ?? Mo27057z2 = interfaceC20506ZM8160d2.mo27057z(jM8140e2);
                            c19964f.f64587a = Mo27057z2;
                            Unit unit3 = Unit.f64582a;
                            jM2113a = C1213h.m2113a(r11.mo8166d(Mo27057z2), r11.mo8163a(Mo27057z2));
                        } else {
                            int iMo27068v2 = interfaceC20506ZM8160d2.mo27068v(Log.LOG_LEVEL_OFF);
                            jM2113a = C1213h.m2113a(iMo27068v2, interfaceC20506ZM8160d2.mo27067o(iMo27068v2));
                        }
                        c1213h2 = new C1213h(jM2113a);
                    } else {
                        it = it;
                        c1213h2 = null;
                    }
                    Integer numValueOf4 = c1213h2 != null ? Integer.valueOf(((int) (c1213h2.f3645a >> 32)) + i19) : null;
                    numValueOf3 = c1213h2 != null ? Integer.valueOf((int) (c1213h2.f3645a & 4294967295L)) : null;
                    boolean zHasNext = it.hasNext();
                    int i36 = i25;
                    long jM2113a3 = C1213h.m2113a(i32, i28);
                    if (c1213h2 == null) {
                        c1213h3 = null;
                    } else {
                        C19981l.m26522d(numValueOf4);
                        int iIntValue2 = numValueOf4.intValue();
                        C19981l.m26522d(numValueOf3);
                        c1213h3 = new C1213h(C1213h.m2113a(iIntValue2, numValueOf3.intValue()));
                    }
                    C5545M.b bVarM8142b2 = c5545m.m8142b(zHasNext, i10, jM2113a3, c1213h3, i36, i26, iMax, false, false);
                    int i37 = iMax;
                    if (bVarM8142b2.f18865a) {
                        i12 = i30;
                        int iMin = Math.min(Math.max(i21, i31), i12);
                        int i38 = i26 + i37;
                        bVar2 = bVarM8142b2;
                        C5545M.a aVarM8141a2 = c5545m.m8141a(bVar2, c1213h2 != null, i36, i38, i32, i10);
                        c1174a2 = c1174a5;
                        c1174a2.m1991e(i37);
                        i28 = (iM6452g2 - i38) - iCeil2;
                        C1174A c1174a7 = c1174a6;
                        c1174a7.m1991e(i33);
                        i25 = i36 + 1;
                        i26 = i38 + iCeil2;
                        aVar = aVarM8141a2;
                        c1174a = c1174a7;
                        i11 = i12;
                        i24 = i33;
                        numValueOf = numValueOf4 != null ? Integer.valueOf(numValueOf4.intValue() - i19) : null;
                        i37 = 0;
                        i21 = iMin;
                        i31 = 0;
                    } else {
                        bVar2 = bVarM8142b2;
                        i11 = i32;
                        c1174a = c1174a6;
                        c1174a2 = c1174a5;
                        i12 = i30;
                        numValueOf = numValueOf4;
                        i25 = i36;
                    }
                    c1174a6 = c1174a;
                    c1174a5 = c1174a2;
                    interfaceC20506Z3 = interfaceC20506ZM8160d2;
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
                C1174A c1174a8 = c1174a6;
                C1174A c1174a9 = c1174a5;
                if (aVar != null) {
                    C5545M.a aVar2 = aVar;
                    arrayList.add(aVar2.f18861a);
                    c1175b2.m2002i(arrayList.size() - 1, aVar2.f18862b);
                    int i39 = c1174a8.f3647b - 1;
                    boolean z12 = aVar2.f18864d;
                    long j11 = aVar2.f18863c;
                    if (z12) {
                        c1174a9.m1995i(i39, Math.max(c1174a9.m2115b(i39), (int) (j11 & 4294967295L)));
                        c1174a8.m1995i(i39, c1174a8.m2116c() + 1);
                        Unit unit4 = Unit.f64582a;
                    } else {
                        c1174a9.m1991e((int) (j11 & 4294967295L));
                        c1174a8.m1991e(c1174a8.m2116c() + 1);
                    }
                }
                int size = arrayList.size();
                int i40 = i21;
                ?? r12 = new AbstractC20556y0[size];
                for (int i41 = 0; i41 < size; i41++) {
                    r12[i41] = c1175b2.m2118b(i41);
                }
                int i42 = c1174a8.f3647b;
                int[] iArr2 = new int[i42];
                int[] iArr3 = new int[i42];
                int[] iArr4 = c1174a8.f3646a;
                int iMax2 = i40;
                int i43 = 0;
                int i44 = 0;
                int i45 = 0;
                while (i44 < i42) {
                    ArrayList arrayList2 = arrayList;
                    int i46 = iArr4[i44];
                    int iM2115b = c1174a9.m2115b(i44);
                    C1176C c1176c3 = c1176c2;
                    if (c1176c3.m2120a(i44)) {
                        c10 = 65535;
                    } else {
                        c10 = 65535;
                        iM2115b = C4287a.m6452g(jM6459a) == Integer.MAX_VALUE ? Integer.MAX_VALUE : C4287a.m6452g(jM6459a) - i45;
                    }
                    c1176c2 = c1176c3;
                    C1174A c1174a10 = c1174a9;
                    int i47 = i19;
                    int[] iArr5 = iArr4;
                    ?? r13 = r15;
                    C0212c c0212c2 = c0212c;
                    InterfaceC20510b0 interfaceC20510b0M6270n = C4130u0.m6270n(r13, iMax2, C4287a.m6454i(jM6459a), C4287a.m6453h(jM6459a), iM2115b, i47, interfaceC20514d0, arrayList2, r12, i43, i46, iArr2, i44);
                    int iMo8764g = interfaceC20510b0M6270n.mo8764g();
                    int iMo8763e = interfaceC20510b0M6270n.mo8763e();
                    iArr3[i44] = iMo8763e;
                    i45 += iMo8763e;
                    iMax2 = Math.max(iMax2, iMo8764g);
                    c0212c2.m403e(interfaceC20510b0M6270n);
                    i44++;
                    i43 = i46;
                    c0212c = c0212c2;
                    i19 = i47;
                    c1174a9 = c1174a10;
                    r15 = r13;
                    arrayList = arrayList2;
                    iArr4 = iArr5;
                }
                ?? r14 = r15;
                C0212c c0212c3 = c0212c;
                if (c0212c3.f734c == 0) {
                    iMax2 = 0;
                    i45 = 0;
                }
                C5584e.m mVar = r14.f18954b;
                int iMo6324x0 = ((c0212c3.f734c - 1) * interfaceC20514d0.mo6324x0(mVar.mo8189a())) + i45;
                int iM6454i = C4287a.m6454i(jM8137b);
                int iM6452g3 = C4287a.m6452g(jM8137b);
                if (iMo6324x0 < iM6454i) {
                    iMo6324x0 = iM6454i;
                }
                if (iMo6324x0 <= iM6452g3) {
                    iM6452g3 = iMo6324x0;
                }
                mVar.mo8188b(interfaceC20514d0, iM6452g3, iArr3, iArr2);
                int iM6455j2 = C4287a.m6455j(jM8137b);
                int iM6453h2 = C4287a.m6453h(jM8137b);
                if (iMax2 < iM6455j2) {
                    iMax2 = iM6455j2;
                }
                if (iMax2 <= iM6453h2) {
                    iM6453h2 = iMax2;
                }
                return interfaceC20514d0.mo9770G0(iM6453h2, iM6452g3, c10086y, new C5553Q(c0212c3, 0));
            }
        }
        return interfaceC20514d0.mo9770G0(0, 0, c10086y, new C2056H0(1));
    }

    public final int hashCode() {
        return this.f66629a.hashCode();
    }

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: j */
    public final int mo2984j(InterfaceC20549v interfaceC20549v, List<? extends InterfaceC20547u> list, int i10) {
        ArrayList arrayListM27696a = C20985X.m27696a(interfaceC20549v);
        C5573a0 c5573a0 = this.f66629a;
        c5573a0.getClass();
        List list2 = (List) C10083v.m14449e0(1, arrayListM27696a);
        InterfaceC20547u interfaceC20547u = list2 != null ? (InterfaceC20547u) C10083v.m14448d0(list2) : null;
        List list3 = (List) C10083v.m14449e0(2, arrayListM27696a);
        c5573a0.f18959g.m8162b(interfaceC20547u, list3 != null ? (InterfaceC20547u) C10083v.m14448d0(list3) : null, C4288b.m6460b(i10, 0, 13));
        C10085x c10085x = C10085x.f36819a;
        List list4 = (List) C10083v.m14448d0(arrayListM27696a);
        return c5573a0.m8173g(list4 == null ? c10085x : list4, i10, interfaceC20549v.mo6324x0(c5573a0.f18955c), interfaceC20549v.mo6324x0(c5573a0.f18957e), c5573a0.f18958f, c5573a0.f18959g);
    }

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: k */
    public final int mo2985k(InterfaceC20549v interfaceC20549v, List<? extends InterfaceC20547u> list, int i10) {
        ArrayList arrayListM27696a = C20985X.m27696a(interfaceC20549v);
        C5573a0 c5573a0 = this.f66629a;
        c5573a0.getClass();
        List list2 = (List) C10083v.m14449e0(1, arrayListM27696a);
        InterfaceC20547u interfaceC20547u = list2 != null ? (InterfaceC20547u) C10083v.m14448d0(list2) : null;
        List list3 = (List) C10083v.m14449e0(2, arrayListM27696a);
        c5573a0.f18959g.m8162b(interfaceC20547u, list3 != null ? (InterfaceC20547u) C10083v.m14448d0(list3) : null, C4288b.m6460b(i10, 0, 13));
        C10085x c10085x = C10085x.f36819a;
        List list4 = (List) C10083v.m14448d0(arrayListM27696a);
        return c5573a0.m8173g(list4 == null ? c10085x : list4, i10, interfaceC20549v.mo6324x0(c5573a0.f18955c), interfaceC20549v.mo6324x0(c5573a0.f18957e), c5573a0.f18958f, c5573a0.f18959g);
    }

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: l */
    public final int mo2986l(InterfaceC20549v interfaceC20549v, List<? extends InterfaceC20547u> list, int i10) {
        ArrayList arrayListM27696a = C20985X.m27696a(interfaceC20549v);
        C5573a0 c5573a0 = this.f66629a;
        c5573a0.getClass();
        List list2 = (List) C10083v.m14449e0(1, arrayListM27696a);
        InterfaceC20547u interfaceC20547u = list2 != null ? (InterfaceC20547u) C10083v.m14448d0(list2) : null;
        List list3 = (List) C10083v.m14449e0(2, arrayListM27696a);
        c5573a0.f18959g.m8162b(interfaceC20547u, list3 != null ? (InterfaceC20547u) C10083v.m14448d0(list3) : null, C4288b.m6460b(0, i10, 7));
        List list4 = C10085x.f36819a;
        List list5 = (List) C10083v.m14448d0(arrayListM27696a);
        if (list5 != null) {
            list4 = list5;
        }
        int iMo6324x0 = interfaceC20549v.mo6324x0(c5573a0.f18955c);
        c5573a0.getClass();
        int size = list4.size();
        int i11 = 0;
        int iMax = 0;
        int i12 = 0;
        int i13 = 0;
        while (i11 < size) {
            int iMo27069x = ((InterfaceC20547u) list4.get(i11)).mo27069x(i10) + iMo6324x0;
            int i14 = i11 + 1;
            if (i14 - i12 == Integer.MAX_VALUE || i14 == list4.size()) {
                iMax = Math.max(iMax, (i13 + iMo27069x) - iMo6324x0);
                i13 = 0;
                i12 = i11;
            } else {
                i13 += iMo27069x;
            }
            i11 = i14;
        }
        return iMax;
    }

    public final String toString() {
        return "MultiContentMeasurePolicyImpl(measurePolicy=" + this.f66629a + ')';
    }
}
