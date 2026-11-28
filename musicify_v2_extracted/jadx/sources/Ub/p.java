package Ub;

import Ba.W;
import Gj.A;
import H.C1154b0;
import H.C1155c;
import H.C1182p0;
import H.H0;
import H.N0;
import H.O0;
import H.P0;
import H.Q0;
import H.V0;
import H.X;
import H.c1;
import H.f1;
import I.C1231c;
import I.C1235e;
import I.C1250l0;
import I.C1251m;
import I.D;
import I.M;
import I.h1;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.InterfaceC2052c0;
import S.o1;
import Sa.C2138l;
import Sa.T;
import V0.AbstractC2555v;
import V0.B;
import V0.C2543i;
import V0.C2544j;
import V0.C2558y;
import V0.InterfaceC2557x;
import V0.L;
import V0.S;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import p024b0.L0;
import p024b0.M0;
import p042bi.y;
import p252m1.InterfaceC5434a0;
import p252m1.K0;
import p252m1.Z;
import p252m1.y0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p378s7.I;
import p446w0.S5;
import p447w1.v;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC6996r0;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.S0;
import p506z0.V;
import p507z1.C7015c;
import p507z1.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class p {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<InterfaceC2052c0, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List<C7015c> f22607a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f22608b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f22609c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Map<String, L0> f22610d;

        public a(List<C7015c> list, int i10, int i11, Map<String, L0> map) {
            this.f22607a = list;
            this.f22608b = i10;
            this.f22609c = i11;
            this.f22610d = map;
        }

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2052c0 interfaceC2052c0, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2052c0 FlowRow = interfaceC2052c0;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(FlowRow, "$this$FlowRow");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                int i10 = 0;
                for (Object obj : this.f22607a) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        p042bi.o.z();
                        throw null;
                    }
                    C7015c c7015c = (C7015c) obj;
                    if (i10 >= this.f22608b) {
                        c7015c = new C7015c("");
                    }
                    C7015c c7015c2 = c7015c;
                    p.a(C2062f1.f(O0.i.a.f14365a, I.f75345a), c7015c2, this.f22609c, this.f22610d, null, interfaceC6988n2, 6);
                    i10 = i11;
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.q<InterfaceC2052c0, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List<C7015c> f22611a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f22612b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Map<String, L0> f22613c;

        public b(List<C7015c> list, int i10, Map<String, L0> map) {
            this.f22611a = list;
            this.f22612b = i10;
            this.f22613c = map;
        }

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2052c0 interfaceC2052c0, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2052c0 FlowRow = interfaceC2052c0;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(FlowRow, "$this$FlowRow");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                Iterator<T> it = this.f22611a.iterator();
                while (it.hasNext()) {
                    p.e(C2062f1.f(O0.i.a.f14365a, I.f75345a), (C7015c) it.next(), this.f22612b, null, 0L, 0, 0, this.f22613c, interfaceC6988n2, 6, 120);
                }
            }
            return Unit.f62964a;
        }
    }

    public static final void a(final O0.i iVar, final C7015c text, final int i10, final Map map, C1154b0 c1154b0, InterfaceC6988n interfaceC6988n, final int i11) {
        C1154b0 c1154b1;
        int i12;
        final C1154b0 c1154b2;
        int i13 = 2;
        kotlin.jvm.internal.l.g(text, "text");
        C6994q c6994qI = interfaceC6988n.i(-1062751156);
        int i14 = i11 | (c6994qI.O(text) ? 32 : 16) | (c6994qI.e(i10) ? 256 : 128) | (c6994qI.C(map) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.e(BR.isSeeAllInvisible) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ) | C.DEFAULT_BUFFER_SEGMENT_SIZE;
        if ((74899 & i14) == 74898 && c6994qI.j()) {
            c6994qI.I();
            c1154b2 = c1154b0;
        } else {
            c6994qI.z0();
            int i15 = i11 & 1;
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (i15 == 0 || c6994qI.g0()) {
                N0 n0B = C1182p0.e(C1251m.f(BR.isSeeAllInvisible, 0, D.f6597d, 2), 2).b(C1182p0.g(C1251m.e(0.75f, 0.0f, null, 6), 0.9f));
                C1250l0 c1250l0E = C1251m.e(0.75f, 50.0f, null, 4);
                c6994qI.P(1211326915);
                Object objA = c6994qI.A();
                if (objA == c0912a) {
                    objA = new h1(2);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                N0 n0B2 = n0B.b(new N0(new f1((Q0) null, new c1(new H0((p308oi.l) objA), c1250l0E), (X) null, (V0) null, (LinkedHashMap) null, 125)));
                P0 p8 = O0.f5679a;
                int i16 = C1155c.f5745b;
                c1154b1 = new C1154b0(n0B2, p8);
                i12 = i14 & (-458753);
            } else {
                c6994qI.I();
                i12 = i14 & (-458753);
                c1154b1 = c1154b0;
            }
            c6994qI.Z();
            int i17 = i12;
            O0.e eVar = O0.c.a.f14343e;
            c6994qI.P(1211332944);
            boolean zC = c6994qI.C(c1154b1);
            Object objA2 = c6994qI.A();
            if (zC || objA2 == c0912a) {
                objA2 = new W(c1154b1, i13);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            C1155c.b(text, iVar, (p308oi.l) objA2, eVar, null, null, H0.i.c(1644902184, true, new k(iVar, i10, map), c6994qI), c6994qI, ((i17 >> 3) & 14) | 1575984, 48);
            c1154b2 = c1154b1;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(text, i10, map, c1154b2, i11) { // from class: Ub.h

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C7015c f22559b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ int f22560c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Map f22561d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ C1154b0 f22562e;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(7);
                    Map map2 = this.f22561d;
                    C1154b0 c1154b3 = this.f22562e;
                    p.a(this.f22558a, this.f22559b, this.f22560c, map2, c1154b3, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [z0.n, z0.q] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r13v30 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r6v18 */
    public static final void b(final O0.i iVar, final String str, final int i10, final int i11, float f10, final boolean z10, final Map map, final p308oi.a aVar, InterfaceC6988n interfaceC6988n, final int i12) {
        p308oi.a aVar2;
        int i13;
        ?? r11;
        final InterfaceC6996r0 interfaceC6996r0;
        final float f11;
        ?? I10 = interfaceC6988n.i(1278128215);
        int i14 = (i12 & 6) == 0 ? (I10.O(iVar) ? 4 : 2) | i12 : i12;
        if ((i12 & 48) == 0) {
            i14 |= I10.O(str) ? 32 : 16;
        }
        if ((i12 & BR.showDescription) == 0) {
            i14 |= I10.e(i10) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            i14 |= I10.e(i11) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        int i15 = i14 | 24576;
        if ((196608 & i12) == 0) {
            i15 |= I10.c(z10) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i12) == 0) {
            i15 |= I10.C(map) ? 1048576 : 524288;
        }
        if ((12582912 & i12) == 0) {
            i15 |= I10.C(null) ? 8388608 : 4194304;
        }
        if ((100663296 & i12) == 0) {
            aVar2 = aVar;
            i15 |= I10.C(aVar2) ? 67108864 : 33554432;
        } else {
            aVar2 = aVar;
        }
        if ((i15 & 38347923) == 38347922 && I10.j()) {
            I10.I();
            f11 = f10;
        } else {
            I10.P(1612125396);
            int i16 = i15 & 112;
            boolean zO = (i16 == 32) | I10.O(map);
            Object objA = I10.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO || objA == c0912a) {
                List<String> listA0 = A.a0(str, new String[]{" "}, 6);
                ArrayList arrayList = new ArrayList(p042bi.p.A(listA0, 10));
                for (String str2 : listA0) {
                    C7015c.b bVar = new C7015c.b();
                    if (map.keySet().contains(str2)) {
                        M0.a(bVar, str2);
                        bVar.c(" ");
                    } else {
                        bVar.c(str2);
                        bVar.c(" ");
                    }
                    arrayList.add(bVar.i());
                }
                I10.t(arrayList);
                objA = arrayList;
            }
            final List list = (List) objA;
            I10.Y(false);
            Object[] objArr = {str};
            I10.P(1612132323);
            Object objA2 = I10.A();
            Object obj = objA2;
            if (objA2 == c0912a) {
                C2138l c2138l = new C2138l(2);
                I10.t(c2138l);
                obj = c2138l;
            }
            I10.Y(false);
            InterfaceC6996r0 interfaceC6996r1 = (InterfaceC6996r0) L0.d.d(objArr, (p308oi.a) obj, I10, 48);
            Boolean boolValueOf = Boolean.valueOf(z10);
            I10.P(1612135032);
            boolean zO2 = ((57344 & i15) == 16384) | ((458752 & i15) == 131072) | I10.O(interfaceC6996r1) | I10.C(list) | ((234881024 & i15) == 67108864);
            Object objA3 = I10.A();
            if (zO2 || objA3 == c0912a) {
                p308oi.a aVar3 = aVar2;
                i13 = 8388608;
                r11 = 0;
                l lVar = new l(z10, list, aVar3, interfaceC6996r1, 0.5f, null);
                interfaceC6996r0 = interfaceC6996r1;
                I10.t(lVar);
                objA3 = lVar;
            } else {
                interfaceC6996r0 = interfaceC6996r1;
                i13 = 8388608;
                r11 = 0;
            }
            I10.Y(r11);
            V.f(str, boolValueOf, (p308oi.p) objA3, I10);
            I10.P(1612161171);
            ?? r13 = i16 == 32 ? 1 : r11;
            Object objA4 = I10.A();
            Object obj2 = objA4;
            if (r13 != 0 || objA4 == c0912a) {
                C7015c c7015c = new C7015c(str);
                I10.t(c7015c);
                obj2 = c7015c;
            }
            C7015c c7015c2 = (C7015c) obj2;
            I10.Y(r11);
            O0.i iVarE = C2062f1.e(iVar, 1.0f);
            I10.P(1612168647);
            boolean zO3 = I10.O(c7015c2);
            Object objA5 = I10.A();
            Object obj3 = objA5;
            if (zO3 || objA5 == c0912a) {
                U5.V v9 = new U5.V(c7015c2, 1);
                I10.t(v9);
                obj3 = v9;
            }
            I10.Y(r11);
            O0.i iVarA = v.a(iVarE, (p308oi.l) obj3);
            I10.P(1612172282);
            boolean z11 = (((((((I10.C(list) ? 1 : 0) | ((i15 & 896) == 256 ? 1 : r11)) | ((i15 & 7168) == 2048 ? 1 : r11)) == true ? 1 : 0) | (I10.C(map) ? 1 : 0)) | ((i15 & 29360128) == i13 ? 1 : r11)) == true ? 1 : 0) | (I10.O(interfaceC6996r0) ? 1 : 0);
            Object objA6 = I10.A();
            if (z11 != 0 || objA6 == c0912a) {
                p308oi.p pVar = new p308oi.p() { // from class: Ub.i
                    @Override // p308oi.p
                    public final Object invoke(Object obj4, Object obj5) {
                        p252m1.N0 SubcomposeLayout = (p252m1.N0) obj4;
                        O1.a aVar4 = (O1.a) obj5;
                        kotlin.jvm.internal.l.g(SubcomposeLayout, "$this$SubcomposeLayout");
                        List list2 = list;
                        int i17 = i10;
                        int i18 = i11;
                        Map map2 = map;
                        List<Z> listS = SubcomposeLayout.S("measuredText", new H0.h(681116455, new n(list2, i17, i18, map2), true));
                        ArrayList arrayList2 = new ArrayList(p042bi.p.A(listS, 10));
                        Iterator<T> it = listS.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(((Z) it.next()).z(aVar4.f14391a));
                        }
                        y0 y0Var = (y0) p042bi.v.d0(arrayList2);
                        int i19 = y0Var != null ? y0Var.f65020b : 0;
                        List<Z> listS2 = SubcomposeLayout.S("animatedText", new H0.h(-871533180, new m(list2, i17, i18, map2, interfaceC6996r0), true));
                        ArrayList arrayList3 = new ArrayList(p042bi.p.A(listS2, 10));
                        Iterator<T> it2 = listS2.iterator();
                        while (it2.hasNext()) {
                            arrayList3.add(((Z) it2.next()).z(i19 > 0 ? O1.a.a(aVar4.f14391a, 0, 0, i19, i19, 3) : aVar4.f14391a));
                            i19 = i19;
                        }
                        return SubcomposeLayout.G0(O1.a.h(aVar4.f14391a), i19, y.f36259a, new o1(arrayList3, 1));
                    }
                };
                I10.t(pVar);
                objA6 = pVar;
            }
            I10.Y(r11);
            K0.a(iVarA, (p308oi.p) objA6, I10, r11, r11);
            f11 = 0.5f;
        }
        S0 s0A0 = I10.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Ub.j
                @Override // p308oi.p
                public final Object invoke(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i12 | 1);
                    String str3 = str;
                    Map map2 = map;
                    p308oi.a aVar4 = aVar;
                    p.b(iVar, str3, i10, i11, f11, z10, map2, aVar4, (InterfaceC6988n) obj4, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(final O0.i iVar, final C7015c text, final int i10, final int i11, final boolean z10, M m10, final Map map, InterfaceC6988n interfaceC6988n, final int i12) {
        int i13;
        int i14;
        M mA;
        Object oVar;
        final C1231c c1231c;
        InterfaceC6988n.a.C0912a c0912a;
        C7015c c7015c;
        C6994q c6994q;
        final M m11;
        kotlin.jvm.internal.l.g(text, "text");
        C6994q c6994qI = interfaceC6988n.i(1498619153);
        if ((i12 & 6) == 0) {
            i13 = (c6994qI.O(iVar) ? 4 : 2) | i12;
        } else {
            i13 = i12;
        }
        if ((i12 & 48) == 0) {
            i13 |= c6994qI.O(text) ? 32 : 16;
        }
        if ((i12 & BR.showDescription) == 0) {
            i13 |= c6994qI.e(i10) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            i13 |= c6994qI.e(i11) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i12 & 24576) == 0) {
            i13 |= c6994qI.c(z10) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i12) == 0) {
            i13 |= C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i12) == 0) {
            i13 |= c6994qI.C(map) ? 1048576 : 524288;
        }
        if ((599187 & i13) == 599186 && c6994qI.j()) {
            c6994qI.I();
            m11 = m10;
            c6994q = c6994qI;
        } else {
            c6994qI.z0();
            if ((i12 & 1) == 0 || c6994qI.g0()) {
                i14 = i13 & (-458753);
                mA = C1251m.a(C1251m.f(1500, 0, D.f6597d, 2), null, 6);
            } else {
                c6994qI.I();
                i14 = i13 & (-458753);
                mA = m10;
            }
            int i15 = i14;
            c6994qI.Z();
            c6994qI.P(-859720457);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a2 = InterfaceC6988n.a.f86081a;
            if (objA == c0912a2) {
                objA = C4.f.h(null);
                c6994qI.t(objA);
            }
            final InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA;
            c6994qI.Y(false);
            c6994qI.P(-859717948);
            int i16 = i15 & 112;
            boolean z11 = i16 == 32;
            Object objA2 = c6994qI.A();
            if (z11 || objA2 == c0912a2) {
                objA2 = C1235e.a(0.0f);
                c6994qI.t(objA2);
            }
            C1231c c1231c2 = (C1231c) objA2;
            c6994qI.Y(false);
            Boolean boolValueOf = Boolean.valueOf(z10);
            c6994qI.P(-859715287);
            int i17 = i15 & 57344;
            boolean zC = (i17 == 16384) | (i16 == 32) | c6994qI.C(c1231c2) | c6994qI.C(mA);
            Object objA3 = c6994qI.A();
            if (zC || objA3 == c0912a2) {
                c1231c = c1231c2;
                c0912a = c0912a2;
                c7015c = text;
                oVar = new o(z10, c7015c, c1231c, mA, null);
                c6994qI.t(oVar);
            } else {
                oVar = objA3;
                c0912a = c0912a2;
                c1231c = c1231c2;
                c7015c = text;
            }
            c6994qI.Y(false);
            V.f(boolValueOf, c7015c, (p308oi.p) oVar, c6994qI);
            O0.i.a aVar = O0.i.a.f14365a;
            c6994qI.P(-859701240);
            Object objA4 = c6994qI.A();
            if (objA4 == c0912a) {
                objA4 = new T(2);
                c6994qI.t(objA4);
            }
            c6994qI.Y(false);
            O0.i iVarA = L.a(aVar, (p308oi.l) objA4);
            c6994qI.P(-859696105);
            boolean zC2 = (i17 == 16384) | c6994qI.C(c1231c);
            Object objA5 = c6994qI.A();
            if (zC2 || objA5 == c0912a) {
                objA5 = new p308oi.l() { // from class: Ub.c
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        S0.f drawWithCache = (S0.f) obj;
                        kotlin.jvm.internal.l.g(drawWithCache, "$this$drawWithCache");
                        float[] fArrA = V0.A.a();
                        fArrA[0] = 1.0f;
                        fArrA[1] = 0.0f;
                        fArrA[2] = 0.0f;
                        fArrA[3] = 0.0f;
                        fArrA[4] = 0.0f;
                        fArrA[5] = 0.0f;
                        fArrA[6] = 1.0f;
                        fArrA[7] = 0.0f;
                        fArrA[8] = 0.0f;
                        fArrA[9] = 0.0f;
                        fArrA[10] = 0.0f;
                        fArrA[11] = 0.0f;
                        fArrA[12] = 1.0f;
                        fArrA[13] = 0.0f;
                        fArrA[14] = 0.0f;
                        fArrA[15] = 0.0f;
                        fArrA[16] = 0.0f;
                        fArrA[17] = 0.0f;
                        fArrA[18] = 1.0f;
                        fArrA[19] = 0.0f;
                        fArrA[0] = 0.6f;
                        fArrA[6] = 0.6f;
                        fArrA[12] = 0.6f;
                        fArrA[18] = 1.0f;
                        B b10 = new B(fArrA);
                        final C2543i c2543iA = C2544j.a();
                        c2543iA.l(b10);
                        Float fValueOf = Float.valueOf(0.0f);
                        long j10 = C2558y.f23310h;
                        Pair pair = new Pair(fValueOf, new C2558y(j10));
                        Float fValueOf2 = Float.valueOf(0.09900001f);
                        long j11 = C2558y.f23307e;
                        final S sD = AbstractC2555v.a.d(new Pair[]{pair, new Pair(fValueOf2, new C2558y(C2558y.b(j11, 0.6f))), new Pair(Float.valueOf(0.165f), new C2558y(j11)), new Pair(Float.valueOf(0.231f), new C2558y(C2558y.b(j11, 0.6f))), new Pair(Float.valueOf(0.33f), new C2558y(j10))}, 0L, 0L, 14);
                        final float fIntBitsToFloat = Float.intBitsToFloat((int) (drawWithCache.f18920a.c() >> 32)) * 0.33f;
                        final float fIntBitsToFloat2 = Float.intBitsToFloat((int) (drawWithCache.f18920a.c() >> 32)) - 0.0f;
                        final C1231c c1231c3 = c1231c;
                        final InterfaceC7000t0 interfaceC7000t1 = interfaceC7000t0;
                        final boolean z12 = z10;
                        return drawWithCache.d(new p308oi.l() { // from class: Ub.f
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // p308oi.l
                            public final Object invoke(Object obj2) throws Throwable {
                                float f10;
                                float f11;
                                S s10 = sD;
                                X0.c onDrawWithContent = (X0.c) obj2;
                                kotlin.jvm.internal.l.g(onDrawWithContent, "$this$onDrawWithContent");
                                if (z12) {
                                    InterfaceC2557x interfaceC2557xA = onDrawWithContent.E1().a();
                                    char c10 = ' ';
                                    long j12 = 4294967295L;
                                    interfaceC2557xA.n(new U0.d(0.0f, 0.0f, Float.intBitsToFloat((int) (onDrawWithContent.c() >> 32)), Float.intBitsToFloat((int) (onDrawWithContent.c() & 4294967295L))), c2543iA);
                                    onDrawWithContent.Z1();
                                    interfaceC2557xA.g();
                                    Q q2 = (Q) interfaceC7000t1.getValue();
                                    int i18 = 0;
                                    int i19 = q2 != null ? q2.f86314b.f86402f : 0;
                                    while (i18 < i19) {
                                        float f12 = q2 != null ? q2.f86314b.f(i18) : 0.0f;
                                        float fB = (q2 != null ? q2.f86314b.b(i18) : 0.0f) - f12;
                                        float f13 = fIntBitsToFloat;
                                        float f14 = -f13;
                                        float fG = p425ui.j.g((((Number) c1231c3.d()).floatValue() * i19) - i18, 0.0f, 1.0f);
                                        float f15 = 2 * f13;
                                        float f16 = fIntBitsToFloat2;
                                        float f17 = f14 + 0.0f + ((f15 + f16) * fG);
                                        onDrawWithContent.E1().f25374a.a(f17, f12);
                                        try {
                                            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fB)) & j12) | (((long) Float.floatToRawIntBits(f16 * 0.33f)) << c10);
                                            Q q10 = q2;
                                            int i20 = i18;
                                            int i21 = i19;
                                            f10 = f12;
                                            f11 = f17;
                                            try {
                                                X0.e.J1(onDrawWithContent, s10, 0L, jFloatToRawIntBits, 0.0f, null, null, 9, 58);
                                                onDrawWithContent.E1().f25374a.a(-f11, -f10);
                                                i18 = i20 + 1;
                                                i19 = i21;
                                                q2 = q10;
                                                c10 = ' ';
                                                j12 = 4294967295L;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                onDrawWithContent.E1().f25374a.a(-f11, -f10);
                                                throw th;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            f10 = f12;
                                            f11 = f17;
                                        }
                                    }
                                } else {
                                    onDrawWithContent.Z1();
                                }
                                return Unit.f62964a;
                            }
                        });
                    }
                };
                c6994qI.t(objA5);
            }
            c6994qI.Y(false);
            O0.i iVarB = S0.l.b(iVarA, (p308oi.l) objA5);
            long j10 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35667z;
            O0.i iVarD1 = iVar.d1(iVarB);
            p507z1.X xD = ((p036bc.g) c6994qI.y(Rb.n.f17010e)).l.d(c6994qI);
            K1.h hVar = new K1.h(i10);
            c6994qI.P(-859584368);
            Object objA6 = c6994qI.A();
            if (objA6 == c0912a) {
                objA6 = new L0.g(interfaceC7000t0, 2);
                c6994qI.t(objA6);
            }
            c6994qI.Y(false);
            c6994q = c6994qI;
            S5.c(text, iVarD1, j10, 0L, 0L, hVar, 0L, 2, false, i11, 0, map, (p308oi.l) objA6, xD, c6994q, (i15 >> 3) & 14, ((i15 >> 6) & 14) | 12583296 | ((i15 << 3) & 57344) | (3670016 & i15), 44024);
            m11 = mA;
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Ub.d
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i12 | 1);
                    M m12 = m11;
                    Map map2 = map;
                    p.c(iVar, text, i10, i11, z10, m12, map2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void d(final List<C7015c> list, final int i10, final int i11, final int i12, final Map<String, L0> map, InterfaceC6988n interfaceC6988n, final int i13) {
        C6994q c6994qI = interfaceC6988n.i(-642067850);
        int i14 = i13 | (c6994qI.C(list) ? 4 : 2) | (c6994qI.e(i10) ? 32 : 16) | (c6994qI.e(i11) ? 256 : 128) | (c6994qI.e(i12) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.C(map) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ);
        if ((i14 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
        } else {
            S.S.b(C2062f1.e(O0.i.a.f14365a, 1.0f), null, C2057e.f18733c, null, 0, i12, H0.i.c(-1950183205, true, new a(list, i10, i11, map), c6994qI), c6994qI, ((i14 << 6) & 458752) | 1573254, 26);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(list, i10, i11, i12, map, i13) { // from class: Ub.b

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ List f22521a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ int f22522b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ int f22523c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ int f22524d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ Map f22525e;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    int i15 = this.f22524d;
                    Map map2 = this.f22525e;
                    p.d(this.f22521a, this.f22522b, this.f22523c, i15, map2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:45:0x007e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0081  */
    /* JADX WARN: Code duplicated, block: B:48:0x0085  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:68:0x010a  */
    /* JADX WARN: Code duplicated, block: B:69:0x010e  */
    /* JADX WARN: Code duplicated, block: B:73:0x0173  */
    /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
    public static final void e(final O0.i iVar, final C7015c text, final int i10, p507z1.X x10, long j10, int i11, int i12, final Map<String, L0> map, InterfaceC6988n interfaceC6988n, final int i13, final int i14) {
        int i15;
        int i16;
        int i17;
        long j11;
        int i18;
        int i19;
        int i20;
        p507z1.X x11;
        E.a aVar;
        C6994q c6994q;
        final long j12;
        final int i21;
        final int i22;
        final p507z1.X x12;
        S0 s0A0;
        int i23;
        kotlin.jvm.internal.l.g(text, "text");
        C6994q c6994qI = interfaceC6988n.i(1310611912);
        int i24 = 2;
        if ((i13 & 6) == 0) {
            i15 = (c6994qI.O(iVar) ? 4 : 2) | i13;
        } else {
            i15 = i13;
        }
        if ((i13 & 48) == 0) {
            i15 |= c6994qI.O(text) ? 32 : 16;
        }
        if ((i13 & BR.showDescription) == 0) {
            i15 |= c6994qI.e(i10) ? 256 : 128;
        }
        if ((i13 & 3072) == 0) {
            i15 |= 1024;
        }
        if ((i13 & 24576) == 0) {
            i15 |= C.ROLE_FLAG_EASY_TO_READ;
        }
        int i25 = i14 & 32;
        if (i25 == 0) {
            if ((196608 & i13) == 0) {
                i16 = i11;
                i15 |= c6994qI.e(i16) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            i17 = i15 | 1572864;
            if ((12582912 & i13) != 0) {
                if (c6994qI.C(map)) {
                    i23 = 8388608;
                } else {
                    i23 = 4194304;
                }
                i17 |= i23;
            }
            if ((4793491 & i17) == 4793490 || !c6994qI.j()) {
                c6994qI.z0();
                if ((i13 & 1) != 0 || c6994qI.g0()) {
                    p507z1.X xD = ((p036bc.g) c6994qI.y(Rb.n.f17010e)).l.d(c6994qI);
                    j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35615B;
                    i18 = i17 & (-64513);
                    if (i25 != 0) {
                        i19 = Log.LOG_LEVEL_OFF;
                    } else {
                        i19 = i16;
                    }
                    i20 = i19;
                    x11 = xD;
                } else {
                    c6994qI.I();
                    i18 = i17 & (-64513);
                    x11 = x10;
                    j11 = j10;
                    i24 = i12;
                    i20 = i16;
                }
                c6994qI.Z();
                InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14343e, false);
                int iHashCode = Long.hashCode(c6994qI.f86140T);
                J0 j0T = c6994qI.T();
                O0.i iVarC = O0.h.c(iVar, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
                H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
                H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
                int i26 = i18 >> 3;
                long j13 = j11;
                int i27 = i24;
                S5.c(text, null, j13, 0L, 0L, new K1.h(i10), 0L, i27, false, i20, 0, map, null, x11, c6994qI, i26 & 14, ((i18 >> 12) & 896) | ((i18 >> 6) & 14) | (57344 & i26) | (i26 & 3670016), 175098);
                c6994q = c6994qI;
                c6994q.Y(true);
                j12 = j13;
                i21 = i27;
                i22 = i20;
                x12 = x11;
            } else {
                c6994qI.I();
                j12 = j10;
                c6994q = c6994qI;
                i22 = i16;
                x12 = x10;
                i21 = i12;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: Ub.e
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i13 | 1);
                        Map map2 = map;
                        p.e(iVar, text, i10, x12, j12, i22, i21, map2, (InterfaceC6988n) obj, iM, i14);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i15 |= 196608;
        i16 = i11;
        i17 = i15 | 1572864;
        if ((12582912 & i13) != 0) {
            if (c6994qI.C(map)) {
                i23 = 8388608;
            } else {
                i23 = 4194304;
            }
            i17 |= i23;
        }
        if ((4793491 & i17) == 4793490) {
            c6994qI.z0();
            if ((i13 & 1) != 0) {
                p507z1.X xD2 = ((p036bc.g) c6994qI.y(Rb.n.f17010e)).l.d(c6994qI);
                j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35615B;
                i18 = i17 & (-64513);
                if (i25 != 0) {
                    i19 = Log.LOG_LEVEL_OFF;
                } else {
                    i19 = i16;
                }
                i20 = i19;
                x11 = xD2;
            } else {
                p507z1.X xD3 = ((p036bc.g) c6994qI.y(Rb.n.f17010e)).l.d(c6994qI);
                j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35615B;
                i18 = i17 & (-64513);
                if (i25 != 0) {
                    i19 = Log.LOG_LEVEL_OFF;
                } else {
                    i19 = i16;
                }
                i20 = i19;
                x11 = xD3;
            }
            c6994qI.Z();
            InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(O0.c.a.f14343e, false);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            O0.i iVarC2 = O0.h.c(iVar, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D2, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T2, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode2), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC2, InterfaceC5563g.a.f66769d, c6994qI);
            int i28 = i18 >> 3;
            long j14 = j11;
            int i29 = i24;
            S5.c(text, null, j14, 0L, 0L, new K1.h(i10), 0L, i29, false, i20, 0, map, null, x11, c6994qI, i28 & 14, ((i18 >> 12) & 896) | ((i18 >> 6) & 14) | (57344 & i28) | (i28 & 3670016), 175098);
            c6994q = c6994qI;
            c6994q.Y(true);
            j12 = j14;
            i21 = i29;
            i22 = i20;
            x12 = x11;
        } else {
            c6994qI.z0();
            if ((i13 & 1) != 0) {
                p507z1.X xD4 = ((p036bc.g) c6994qI.y(Rb.n.f17010e)).l.d(c6994qI);
                j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35615B;
                i18 = i17 & (-64513);
                if (i25 != 0) {
                    i19 = Log.LOG_LEVEL_OFF;
                } else {
                    i19 = i16;
                }
                i20 = i19;
                x11 = xD4;
            } else {
                p507z1.X xD5 = ((p036bc.g) c6994qI.y(Rb.n.f17010e)).l.d(c6994qI);
                j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35615B;
                i18 = i17 & (-64513);
                if (i25 != 0) {
                    i19 = Log.LOG_LEVEL_OFF;
                } else {
                    i19 = i16;
                }
                i20 = i19;
                x11 = xD5;
            }
            c6994qI.Z();
            InterfaceC5434a0 interfaceC5434a0D3 = C2076l.d(O0.c.a.f14343e, false);
            int iHashCode3 = Long.hashCode(c6994qI.f86140T);
            J0 j0T3 = c6994qI.T();
            O0.i iVarC3 = O0.h.c(iVar, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D3, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T3, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode3), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC3, InterfaceC5563g.a.f66769d, c6994qI);
            int i210 = i18 >> 3;
            long j15 = j11;
            int i211 = i24;
            S5.c(text, null, j15, 0L, 0L, new K1.h(i10), 0L, i211, false, i20, 0, map, null, x11, c6994qI, i210 & 14, ((i18 >> 12) & 896) | ((i18 >> 6) & 14) | (57344 & i210) | (i210 & 3670016), 175098);
            c6994q = c6994qI;
            c6994q.Y(true);
            j12 = j15;
            i21 = i211;
            i22 = i20;
            x12 = x11;
        }
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Ub.e
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i13 | 1);
                    Map map2 = map;
                    p.e(iVar, text, i10, x12, j12, i22, i21, map2, (InterfaceC6988n) obj, iM, i14);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void f(final List<C7015c> list, final int i10, final int i11, final Map<String, L0> map, InterfaceC6988n interfaceC6988n, final int i12) {
        C6994q c6994qI = interfaceC6988n.i(562843536);
        int i13 = i12 | (c6994qI.C(list) ? 4 : 2) | (c6994qI.e(i10) ? 32 : 16) | (c6994qI.e(i11) ? 256 : 128) | (c6994qI.C(map) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i13 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            S.S.b(C2062f1.e(O0.i.a.f14365a, 1.0f), null, C2057e.f18733c, null, 0, i11, H0.i.c(706021493, true, new b(list, i10, map), c6994qI), c6994qI, ((i13 << 9) & 458752) | 1573254, 26);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(list, i10, i11, map, i12) { // from class: Ub.g

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ List f22554a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ int f22555b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ int f22556c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Map f22557d;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    int i14 = this.f22556c;
                    Map map2 = this.f22557d;
                    p.f(this.f22554a, this.f22555b, i14, map2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
