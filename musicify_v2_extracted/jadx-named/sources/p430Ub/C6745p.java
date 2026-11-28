package p430Ub;

import bi.C10076o;
import bi.C10077p;
import bi.C10083v;
import bi.C10086y;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0299W;
import p048C4.C0558f;
import p149Gj.C1708A;
import p150H.AbstractC1765O0;
import p150H.C1751H0;
import p150H.C1763N0;
import p150H.C1767P0;
import p150H.C1769Q0;
import p150H.C1778V0;
import p150H.C1781X;
import p150H.C1791b0;
import p150H.C1793c;
import p150H.C1795c1;
import p150H.C1804f1;
import p150H.C1824p0;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2047D;
import p170I.C2065M;
import p170I.C2098c;
import p170I.C2104e;
import p170I.C2115h1;
import p170I.C2126l0;
import p170I.C2128m;
import p214K1.C3076h;
import p234L0.C3411d;
import p234L0.C3414g;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4287a;
import p368Rb.C5068n;
import p377S.C5556S;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5616o1;
import p377S.InterfaceC5579c0;
import p378S0.C5656f;
import p378S0.C5662l;
import p388Sa.C5782T;
import p388Sa.C5807l;
import p419U0.C6544d;
import p424U5.C6637V;
import p438V0.AbstractC7014v;
import p438V0.C6955A;
import p438V0.C6956B;
import p438V0.C6966L;
import p438V0.C6972S;
import p438V0.C6996i;
import p438V0.C6998j;
import p438V0.C7017y;
import p438V0.InterfaceC7016x;
import p478X0.InterfaceC7566c;
import p478X0.InterfaceC7568e;
import p558b0.C9615L0;
import p558b0.C9618M0;
import p568bc.C9916a;
import p568bc.C9922g;
import p757m1.AbstractC20556y0;
import p757m1.C20479K0;
import p757m1.InterfaceC20485N0;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p869s7.C23091I;
import p902ui.C23539j;
import p920w0.C23995S5;
import p921w1.C24281v;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25617r0;
import p984z0.InterfaceC25623t0;
import p985z1.C25659Q;
import p985z1.C25665X;
import p985z1.C25672c;

/* JADX INFO: renamed from: Ub.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6745p {

    /* JADX INFO: renamed from: Ub.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21238q<InterfaceC5579c0, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ List<C25672c> f22897a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f22898b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f22899c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ Map<String, C9615L0> f22900d;

        public a(List<C25672c> list, int i10, int i11, Map<String, C9615L0> map) {
            this.f22897a = list;
            this.f22898b = i10;
            this.f22899c = i11;
            this.f22900d = map;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC5579c0 interfaceC5579c0, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC5579c0 FlowRow = interfaceC5579c0;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(FlowRow, "$this$FlowRow");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                int i10 = 0;
                for (Object obj : this.f22897a) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        C10076o.m14396z();
                        throw null;
                    }
                    C25672c c25672c = (C25672c) obj;
                    if (i10 >= this.f22898b) {
                        c25672c = new C25672c("");
                    }
                    C25672c c25672c2 = c25672c;
                    C6745p.m9050a(C5589f1.m8195f(InterfaceC4280i.a.f14547a, C23091I.f77073a), c25672c2, this.f22899c, this.f22900d, null, interfaceC25604n2, 6);
                    i10 = i11;
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Ub.p$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21238q<InterfaceC5579c0, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ List<C25672c> f22901a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f22902b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Map<String, C9615L0> f22903c;

        public b(List<C25672c> list, int i10, Map<String, C9615L0> map) {
            this.f22901a = list;
            this.f22902b = i10;
            this.f22903c = map;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC5579c0 interfaceC5579c0, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC5579c0 FlowRow = interfaceC5579c0;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(FlowRow, "$this$FlowRow");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                Iterator<T> it = this.f22901a.iterator();
                while (it.hasNext()) {
                    C6745p.m9054e(C5589f1.m8195f(InterfaceC4280i.a.f14547a, C23091I.f77073a), (C25672c) it.next(), this.f22902b, null, 0L, 0, 0, this.f22903c, interfaceC25604n2, 6, 120);
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m9050a(final InterfaceC4280i interfaceC4280i, final C25672c text, final int i10, final Map map, C1791b0 c1791b0, InterfaceC25604n interfaceC25604n, final int i11) {
        C1791b0 c1791b1;
        int i12;
        final C1791b0 c1791b2;
        int i13 = 2;
        C19981l.m26525g(text, "text");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1062751156);
        int i14 = i11 | (c25613qMo31819i.mo31809O(text) ? 32 : 16) | (c25613qMo31819i.mo31815e(i10) ? 256 : 128) | (c25613qMo31819i.mo31797C(map) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31815e(C13449BR.isSeeAllInvisible) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        if ((74899 & i14) == 74898 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c1791b2 = c1791b0;
        } else {
            c25613qMo31819i.m31941z0();
            int i15 = i11 & 1;
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (i15 == 0 || c25613qMo31819i.m31925g0()) {
                C1763N0 c1763n0M2991b = C1824p0.m3042e(C2128m.m3509f(C13449BR.isSeeAllInvisible, 0, C2047D.f6662d, 2), 2).m2991b(C1824p0.m3044g(C2128m.m3508e(0.75f, 0.0f, null, 6), 0.9f));
                C2126l0 c2126l0M3508e = C2128m.m3508e(0.75f, 50.0f, null, 4);
                c25613qMo31819i.mo31810P(1211326915);
                Object objMo31795A = c25613qMo31819i.mo31795A();
                if (objMo31795A == c26305a) {
                    objMo31795A = new C2115h1(2);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                C1763N0 c1763n0M2991b2 = c1763n0M2991b.m2991b(new C1763N0(new C1804f1((C1769Q0) null, new C1795c1(new C1751H0((InterfaceC21233l) objMo31795A), c2126l0M3508e), (C1781X) null, (C1778V0) null, (LinkedHashMap) null, 125)));
                C1767P0 c1767p0 = AbstractC1765O0.f5725a;
                int i16 = C1793c.f5791b;
                c1791b1 = new C1791b0(c1763n0M2991b2, c1767p0);
                i12 = i14 & (-458753);
            } else {
                c25613qMo31819i.mo31803I();
                i12 = i14 & (-458753);
                c1791b1 = c1791b0;
            }
            c25613qMo31819i.m31918Z();
            int i17 = i12;
            C4276e c4276e = InterfaceC4274c.a.f14524e;
            c25613qMo31819i.mo31810P(1211332944);
            boolean zMo31797C = c25613qMo31819i.mo31797C(c1791b1);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A2 == c26305a) {
                objMo31795A2 = new C0299W(c1791b1, i13);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            C1793c.m3028b(text, interfaceC4280i, (InterfaceC21233l) objMo31795A2, c4276e, null, null, C1853i.m3073c(1644902184, true, new C6740k(interfaceC4280i, i10, map), c25613qMo31819i), c25613qMo31819i, ((i17 >> 3) & 14) | 1575984, 48);
            c1791b2 = c1791b1;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(text, i10, map, c1791b2, i11) { // from class: Ub.h

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C25672c f22848b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ int f22849c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ Map f22850d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ C1791b0 f22851e;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(7);
                    Map map2 = this.f22850d;
                    C1791b0 c1791b3 = this.f22851e;
                    C6745p.m9050a(this.f22847a, this.f22848b, this.f22849c, map2, c1791b3, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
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
    /* JADX INFO: renamed from: b */
    public static final void m9051b(final InterfaceC4280i interfaceC4280i, final String str, final int i10, final int i11, float f10, final boolean z10, final Map map, final InterfaceC21222a interfaceC21222a, InterfaceC25604n interfaceC25604n, final int i12) {
        InterfaceC21222a interfaceC21222a2;
        int i13;
        ?? r11;
        final InterfaceC25617r0 interfaceC25617r0;
        final float f11;
        ?? Mo31819i = interfaceC25604n.mo31819i(1278128215);
        int i14 = (i12 & 6) == 0 ? (Mo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i12 : i12;
        if ((i12 & 48) == 0) {
            i14 |= Mo31819i.mo31809O(str) ? 32 : 16;
        }
        if ((i12 & C13449BR.showDescription) == 0) {
            i14 |= Mo31819i.mo31815e(i10) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            i14 |= Mo31819i.mo31815e(i11) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        int i15 = i14 | 24576;
        if ((196608 & i12) == 0) {
            i15 |= Mo31819i.mo31813c(z10) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i12) == 0) {
            i15 |= Mo31819i.mo31797C(map) ? 1048576 : 524288;
        }
        if ((12582912 & i12) == 0) {
            i15 |= Mo31819i.mo31797C(null) ? 8388608 : 4194304;
        }
        if ((100663296 & i12) == 0) {
            interfaceC21222a2 = interfaceC21222a;
            i15 |= Mo31819i.mo31797C(interfaceC21222a2) ? 67108864 : 33554432;
        } else {
            interfaceC21222a2 = interfaceC21222a;
        }
        if ((i15 & 38347923) == 38347922 && Mo31819i.mo31820j()) {
            Mo31819i.mo31803I();
            f11 = f10;
        } else {
            Mo31819i.mo31810P(1612125396);
            int i16 = i15 & 112;
            boolean zMo31809O = (i16 == 32) | Mo31819i.mo31809O(map);
            Object objMo31795A = Mo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31809O || objMo31795A == c26305a) {
                List<String> listM2870a0 = C1708A.m2870a0(str, new String[]{" "}, 6);
                ArrayList arrayList = new ArrayList(C10077p.m14397A(listM2870a0, 10));
                for (String str2 : listM2870a0) {
                    C25672c.b bVar = new C25672c.b();
                    if (map.keySet().contains(str2)) {
                        C9618M0.m13979a(bVar, str2);
                        bVar.m32018c(" ");
                    } else {
                        bVar.m32018c(str2);
                        bVar.m32018c(" ");
                    }
                    arrayList.add(bVar.m32024i());
                }
                Mo31819i.mo31830t(arrayList);
                objMo31795A = arrayList;
            }
            final List list = (List) objMo31795A;
            Mo31819i.m31917Y(false);
            Object[] objArr = {str};
            Mo31819i.mo31810P(1612132323);
            Object objMo31795A2 = Mo31819i.mo31795A();
            Object obj = objMo31795A2;
            if (objMo31795A2 == c26305a) {
                C5807l c5807l = new C5807l(2);
                Mo31819i.mo31830t(c5807l);
                obj = c5807l;
            }
            Mo31819i.m31917Y(false);
            InterfaceC25617r0 interfaceC25617r1 = (InterfaceC25617r0) C3411d.m5323d(objArr, (InterfaceC21222a) obj, Mo31819i, 48);
            Boolean boolValueOf = Boolean.valueOf(z10);
            Mo31819i.mo31810P(1612135032);
            boolean zMo31809O2 = ((57344 & i15) == 16384) | ((458752 & i15) == 131072) | Mo31819i.mo31809O(interfaceC25617r1) | Mo31819i.mo31797C(list) | ((234881024 & i15) == 67108864);
            Object objMo31795A3 = Mo31819i.mo31795A();
            if (zMo31809O2 || objMo31795A3 == c26305a) {
                InterfaceC21222a interfaceC21222a3 = interfaceC21222a2;
                i13 = 8388608;
                r11 = 0;
                C6741l c6741l = new C6741l(z10, list, interfaceC21222a3, interfaceC25617r1, 0.5f, null);
                interfaceC25617r0 = interfaceC25617r1;
                Mo31819i.mo31830t(c6741l);
                objMo31795A3 = c6741l;
            } else {
                interfaceC25617r0 = interfaceC25617r1;
                i13 = 8388608;
                r11 = 0;
            }
            Mo31819i.m31917Y(r11);
            C25555V.m31753f(str, boolValueOf, (InterfaceC21237p) objMo31795A3, Mo31819i);
            Mo31819i.mo31810P(1612161171);
            ?? r13 = i16 == 32 ? 1 : r11;
            Object objMo31795A4 = Mo31819i.mo31795A();
            Object obj2 = objMo31795A4;
            if (r13 != 0 || objMo31795A4 == c26305a) {
                C25672c c25672c = new C25672c(str);
                Mo31819i.mo31830t(c25672c);
                obj2 = c25672c;
            }
            C25672c c25672c2 = (C25672c) obj2;
            Mo31819i.m31917Y(r11);
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(interfaceC4280i, 1.0f);
            Mo31819i.mo31810P(1612168647);
            boolean zMo31809O3 = Mo31819i.mo31809O(c25672c2);
            Object objMo31795A5 = Mo31819i.mo31795A();
            Object obj3 = objMo31795A5;
            if (zMo31809O3 || objMo31795A5 == c26305a) {
                C6637V c6637v = new C6637V(c25672c2, 1);
                Mo31819i.mo31830t(c6637v);
                obj3 = c6637v;
            }
            Mo31819i.m31917Y(r11);
            InterfaceC4280i interfaceC4280iM30492a = C24281v.m30492a(interfaceC4280iM8194e, (InterfaceC21233l) obj3);
            Mo31819i.mo31810P(1612172282);
            boolean z11 = (((((((Mo31819i.mo31797C(list) ? 1 : 0) | ((i15 & 896) == 256 ? 1 : r11)) | ((i15 & 7168) == 2048 ? 1 : r11)) == true ? 1 : 0) | (Mo31819i.mo31797C(map) ? 1 : 0)) | ((i15 & 29360128) == i13 ? 1 : r11)) == true ? 1 : 0) | (Mo31819i.mo31809O(interfaceC25617r0) ? 1 : 0);
            Object objMo31795A6 = Mo31819i.mo31795A();
            if (z11 != 0 || objMo31795A6 == c26305a) {
                InterfaceC21237p interfaceC21237p = new InterfaceC21237p() { // from class: Ub.i
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj4, Object obj5) {
                        InterfaceC20485N0 SubcomposeLayout = (InterfaceC20485N0) obj4;
                        C4287a c4287a = (C4287a) obj5;
                        C19981l.m26525g(SubcomposeLayout, "$this$SubcomposeLayout");
                        List list2 = list;
                        int i17 = i10;
                        int i18 = i11;
                        Map map2 = map;
                        List<InterfaceC20506Z> listMo27036S = SubcomposeLayout.mo27036S("measuredText", new C1852h(681116455, new C6743n(list2, i17, i18, map2), true));
                        ArrayList arrayList2 = new ArrayList(C10077p.m14397A(listMo27036S, 10));
                        Iterator<T> it = listMo27036S.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(((InterfaceC20506Z) it.next()).mo27057z(c4287a.f14574a));
                        }
                        AbstractC20556y0 abstractC20556y0 = (AbstractC20556y0) C10083v.m14448d0(arrayList2);
                        int i19 = abstractC20556y0 != null ? abstractC20556y0.f66671b : 0;
                        List<InterfaceC20506Z> listMo27036S2 = SubcomposeLayout.mo27036S("animatedText", new C1852h(-871533180, new C6742m(list2, i17, i18, map2, interfaceC25617r0), true));
                        ArrayList arrayList3 = new ArrayList(C10077p.m14397A(listMo27036S2, 10));
                        Iterator<T> it2 = listMo27036S2.iterator();
                        while (it2.hasNext()) {
                            arrayList3.add(((InterfaceC20506Z) it2.next()).mo27057z(i19 > 0 ? C4287a.m6446a(c4287a.f14574a, 0, 0, i19, i19, 3) : c4287a.f14574a));
                            i19 = i19;
                        }
                        return SubcomposeLayout.mo9770G0(C4287a.m6453h(c4287a.f14574a), i19, C10086y.f36820a, new C5616o1(arrayList3, 1));
                    }
                };
                Mo31819i.mo31830t(interfaceC21237p);
                objMo31795A6 = interfaceC21237p;
            }
            Mo31819i.m31917Y(r11);
            C20479K0.m27022a(interfaceC4280iM30492a, (InterfaceC21237p) objMo31795A6, Mo31819i, r11, r11);
            f11 = 0.5f;
        }
        C25550S0 c25550s0M31919a0 = Mo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Ub.j
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    int iM16738m = C13017o.m16738m(i12 | 1);
                    String str3 = str;
                    Map map2 = map;
                    InterfaceC21222a interfaceC21222a4 = interfaceC21222a;
                    C6745p.m9051b(interfaceC4280i, str3, i10, i11, f11, z10, map2, interfaceC21222a4, (InterfaceC25604n) obj4, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m9052c(final InterfaceC4280i interfaceC4280i, final C25672c text, final int i10, final int i11, final boolean z10, C2065M c2065m, final Map map, InterfaceC25604n interfaceC25604n, final int i12) {
        int i13;
        int i14;
        C2065M c2065mM3504a;
        Object c6744o;
        final C2098c c2098c;
        InterfaceC25604n.a.C26305a c26305a;
        C25672c c25672c;
        C25613q c25613q;
        final C2065M c2065m2;
        C19981l.m26525g(text, "text");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1498619153);
        if ((i12 & 6) == 0) {
            i13 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i12;
        } else {
            i13 = i12;
        }
        if ((i12 & 48) == 0) {
            i13 |= c25613qMo31819i.mo31809O(text) ? 32 : 16;
        }
        if ((i12 & C13449BR.showDescription) == 0) {
            i13 |= c25613qMo31819i.mo31815e(i10) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            i13 |= c25613qMo31819i.mo31815e(i11) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i12 & 24576) == 0) {
            i13 |= c25613qMo31819i.mo31813c(z10) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i12) == 0) {
            i13 |= C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i12) == 0) {
            i13 |= c25613qMo31819i.mo31797C(map) ? 1048576 : 524288;
        }
        if ((599187 & i13) == 599186 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c2065m2 = c2065m;
            c25613q = c25613qMo31819i;
        } else {
            c25613qMo31819i.m31941z0();
            if ((i12 & 1) == 0 || c25613qMo31819i.m31925g0()) {
                i14 = i13 & (-458753);
                c2065mM3504a = C2128m.m3504a(C2128m.m3509f(1500, 0, C2047D.f6662d, 2), null, 6);
            } else {
                c25613qMo31819i.mo31803I();
                i14 = i13 & (-458753);
                c2065mM3504a = c2065m;
            }
            int i15 = i14;
            c25613qMo31819i.m31918Z();
            c25613qMo31819i.mo31810P(-859720457);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a2 = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a2) {
                objMo31795A = C0558f.m1093h(null);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            final InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-859717948);
            int i16 = i15 & 112;
            boolean z11 = i16 == 32;
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z11 || objMo31795A2 == c26305a2) {
                objMo31795A2 = C2104e.m3484a(0.0f);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            C2098c c2098c2 = (C2098c) objMo31795A2;
            c25613qMo31819i.m31917Y(false);
            Boolean boolValueOf = Boolean.valueOf(z10);
            c25613qMo31819i.mo31810P(-859715287);
            int i17 = i15 & 57344;
            boolean zMo31797C = (i17 == 16384) | (i16 == 32) | c25613qMo31819i.mo31797C(c2098c2) | c25613qMo31819i.mo31797C(c2065mM3504a);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A3 == c26305a2) {
                c2098c = c2098c2;
                c26305a = c26305a2;
                c25672c = text;
                c6744o = new C6744o(z10, c25672c, c2098c, c2065mM3504a, null);
                c25613qMo31819i.mo31830t(c6744o);
            } else {
                c6744o = objMo31795A3;
                c26305a = c26305a2;
                c2098c = c2098c2;
                c25672c = text;
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31753f(boolValueOf, c25672c, (InterfaceC21237p) c6744o, c25613qMo31819i);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            c25613qMo31819i.mo31810P(-859701240);
            Object objMo31795A4 = c25613qMo31819i.mo31795A();
            if (objMo31795A4 == c26305a) {
                objMo31795A4 = new C5782T(2);
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM9336a = C6966L.m9336a(aVar, (InterfaceC21233l) objMo31795A4);
            c25613qMo31819i.mo31810P(-859696105);
            boolean zMo31797C2 = (i17 == 16384) | c25613qMo31819i.mo31797C(c2098c);
            Object objMo31795A5 = c25613qMo31819i.mo31795A();
            if (zMo31797C2 || objMo31795A5 == c26305a) {
                objMo31795A5 = new InterfaceC21233l() { // from class: Ub.c
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        C5656f drawWithCache = (C5656f) obj;
                        C19981l.m26525g(drawWithCache, "$this$drawWithCache");
                        float[] fArrM9329a = C6955A.m9329a();
                        fArrM9329a[0] = 1.0f;
                        fArrM9329a[1] = 0.0f;
                        fArrM9329a[2] = 0.0f;
                        fArrM9329a[3] = 0.0f;
                        fArrM9329a[4] = 0.0f;
                        fArrM9329a[5] = 0.0f;
                        fArrM9329a[6] = 1.0f;
                        fArrM9329a[7] = 0.0f;
                        fArrM9329a[8] = 0.0f;
                        fArrM9329a[9] = 0.0f;
                        fArrM9329a[10] = 0.0f;
                        fArrM9329a[11] = 0.0f;
                        fArrM9329a[12] = 1.0f;
                        fArrM9329a[13] = 0.0f;
                        fArrM9329a[14] = 0.0f;
                        fArrM9329a[15] = 0.0f;
                        fArrM9329a[16] = 0.0f;
                        fArrM9329a[17] = 0.0f;
                        fArrM9329a[18] = 1.0f;
                        fArrM9329a[19] = 0.0f;
                        fArrM9329a[0] = 0.6f;
                        fArrM9329a[6] = 0.6f;
                        fArrM9329a[12] = 0.6f;
                        fArrM9329a[18] = 1.0f;
                        C6956B c6956b = new C6956B(fArrM9329a);
                        final C6996i c6996iM9441a = C6998j.m9441a();
                        c6996iM9441a.m9436l(c6956b);
                        Float fValueOf = Float.valueOf(0.0f);
                        long j10 = C7017y.f23611h;
                        Pair pair = new Pair(fValueOf, new C7017y(j10));
                        Float fValueOf2 = Float.valueOf(0.09900001f);
                        long j11 = C7017y.f23608e;
                        final C6972S c6972sM9461d = AbstractC7014v.a.m9461d(new Pair[]{pair, new Pair(fValueOf2, new C7017y(C7017y.m9469b(j11, 0.6f))), new Pair(Float.valueOf(0.165f), new C7017y(j11)), new Pair(Float.valueOf(0.231f), new C7017y(C7017y.m9469b(j11, 0.6f))), new Pair(Float.valueOf(0.33f), new C7017y(j10))}, 0L, 0L, 14);
                        final float fIntBitsToFloat = Float.intBitsToFloat((int) (drawWithCache.f19163a.mo8250c() >> 32)) * 0.33f;
                        final float fIntBitsToFloat2 = Float.intBitsToFloat((int) (drawWithCache.f19163a.mo8250c() >> 32)) - 0.0f;
                        final C2098c c2098c3 = c2098c;
                        final InterfaceC25623t0 interfaceC25623t1 = interfaceC25623t0;
                        final boolean z12 = z10;
                        return drawWithCache.m8254d(new InterfaceC21233l() { // from class: Ub.f
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // p803oi.InterfaceC21233l
                            public final Object invoke(Object obj2) throws Throwable {
                                float f10;
                                float f11;
                                C6972S c6972s = c6972sM9461d;
                                InterfaceC7566c onDrawWithContent = (InterfaceC7566c) obj2;
                                C19981l.m26525g(onDrawWithContent, "$this$onDrawWithContent");
                                if (z12) {
                                    InterfaceC7016x interfaceC7016xM10019a = onDrawWithContent.mo10004E1().m10019a();
                                    char c10 = ' ';
                                    long j12 = 4294967295L;
                                    interfaceC7016xM10019a.mo9419n(new C6544d(0.0f, 0.0f, Float.intBitsToFloat((int) (onDrawWithContent.mo10050c() >> 32)), Float.intBitsToFloat((int) (onDrawWithContent.mo10050c() & 4294967295L))), c6996iM9441a);
                                    onDrawWithContent.mo10035Z1();
                                    interfaceC7016xM10019a.mo9412g();
                                    C25659Q c25659q = (C25659Q) interfaceC25623t1.getValue();
                                    int i18 = 0;
                                    int i19 = c25659q != null ? c25659q.f88232b.f88320f : 0;
                                    while (i18 < i19) {
                                        float fM32041f = c25659q != null ? c25659q.f88232b.m32041f(i18) : 0.0f;
                                        float fM32037b = (c25659q != null ? c25659q.f88232b.m32037b(i18) : 0.0f) - fM32041f;
                                        float f12 = fIntBitsToFloat;
                                        float f13 = -f12;
                                        float fM29859g = C23539j.m29859g((((Number) c2098c3.m3481d()).floatValue() * i19) - i18, 0.0f, 1.0f);
                                        float f14 = 2 * f12;
                                        float f15 = fIntBitsToFloat2;
                                        float f16 = f13 + 0.0f + ((f14 + f15) * fM29859g);
                                        onDrawWithContent.mo10004E1().f25717a.mo10027a(f16, fM32041f);
                                        try {
                                            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fM32037b)) & j12) | (((long) Float.floatToRawIntBits(f15 * 0.33f)) << c10);
                                            C25659Q c25659q2 = c25659q;
                                            int i20 = i18;
                                            int i21 = i19;
                                            f10 = fM32041f;
                                            f11 = f16;
                                            try {
                                                InterfaceC7568e.m10037J1(onDrawWithContent, c6972s, 0L, jFloatToRawIntBits, 0.0f, null, null, 9, 58);
                                                onDrawWithContent.mo10004E1().f25717a.mo10027a(-f11, -f10);
                                                i18 = i20 + 1;
                                                i19 = i21;
                                                c25659q = c25659q2;
                                                c10 = ' ';
                                                j12 = 4294967295L;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                onDrawWithContent.mo10004E1().f25717a.mo10027a(-f11, -f10);
                                                throw th;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            f10 = fM32041f;
                                            f11 = f16;
                                        }
                                    }
                                } else {
                                    onDrawWithContent.mo10035Z1();
                                }
                                return Unit.f64582a;
                            }
                        });
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A5);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM8257b = C5662l.m8257b(interfaceC4280iM9336a, (InterfaceC21233l) objMo31795A5);
            long j10 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z;
            InterfaceC4280i interfaceC4280iMo6436d1 = interfaceC4280i.mo6436d1(interfaceC4280iM8257b);
            C25665X c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36258l.m24823d(c25613qMo31819i);
            C3076h c3076h = new C3076h(i10);
            c25613qMo31819i.mo31810P(-859584368);
            Object objMo31795A6 = c25613qMo31819i.mo31795A();
            if (objMo31795A6 == c26305a) {
                objMo31795A6 = new C3414g(interfaceC25623t0, 2);
                c25613qMo31819i.mo31830t(objMo31795A6);
            }
            c25613qMo31819i.m31917Y(false);
            c25613q = c25613qMo31819i;
            C23995S5.m30326c(text, interfaceC4280iMo6436d1, j10, 0L, 0L, c3076h, 0L, 2, false, i11, 0, map, (InterfaceC21233l) objMo31795A6, c25665xM24823d, c25613q, (i15 >> 3) & 14, ((i15 >> 6) & 14) | 12583296 | ((i15 << 3) & 57344) | (3670016 & i15), 44024);
            c2065m2 = c2065mM3504a;
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Ub.d
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i12 | 1);
                    C2065M c2065m3 = c2065m2;
                    Map map2 = map;
                    C6745p.m9052c(interfaceC4280i, text, i10, i11, z10, c2065m3, map2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m9053d(final List<C25672c> list, final int i10, final int i11, final int i12, final Map<String, C9615L0> map, InterfaceC25604n interfaceC25604n, final int i13) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-642067850);
        int i14 = i13 | (c25613qMo31819i.mo31797C(list) ? 4 : 2) | (c25613qMo31819i.mo31815e(i10) ? 32 : 16) | (c25613qMo31819i.mo31815e(i11) ? 256 : 128) | (c25613qMo31819i.mo31815e(i12) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31797C(map) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ);
        if ((i14 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C5556S.m8158b(C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f), null, C5584e.f18974c, null, 0, i12, C1853i.m3073c(-1950183205, true, new a(list, i10, i11, map), c25613qMo31819i), c25613qMo31819i, ((i14 << 6) & 458752) | 1573254, 26);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(list, i10, i11, i12, map, i13) { // from class: Ub.b

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ List f22810a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ int f22811b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ int f22812c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ int f22813d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Map f22814e;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    int i15 = this.f22813d;
                    Map map2 = this.f22814e;
                    C6745p.m9053d(this.f22810a, this.f22811b, this.f22812c, i15, map2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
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
    /* JADX INFO: renamed from: e */
    public static final void m9054e(final InterfaceC4280i interfaceC4280i, final C25672c text, final int i10, C25665X c25665x, long j10, int i11, int i12, final Map<String, C9615L0> map, InterfaceC25604n interfaceC25604n, final int i13, final int i14) {
        int i15;
        int i16;
        int i17;
        long j11;
        int i18;
        int i19;
        int i20;
        C25665X c25665x2;
        C20956E.a aVar;
        C25613q c25613q;
        final long j12;
        final int i21;
        final int i22;
        final C25665X c25665x3;
        C25550S0 c25550s0M31919a0;
        int i23;
        C19981l.m26525g(text, "text");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1310611912);
        int i24 = 2;
        if ((i13 & 6) == 0) {
            i15 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i13;
        } else {
            i15 = i13;
        }
        if ((i13 & 48) == 0) {
            i15 |= c25613qMo31819i.mo31809O(text) ? 32 : 16;
        }
        if ((i13 & C13449BR.showDescription) == 0) {
            i15 |= c25613qMo31819i.mo31815e(i10) ? 256 : 128;
        }
        if ((i13 & 3072) == 0) {
            i15 |= 1024;
        }
        if ((i13 & 24576) == 0) {
            i15 |= C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        int i25 = i14 & 32;
        if (i25 == 0) {
            if ((196608 & i13) == 0) {
                i16 = i11;
                i15 |= c25613qMo31819i.mo31815e(i16) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            i17 = i15 | 1572864;
            if ((12582912 & i13) != 0) {
                if (c25613qMo31819i.mo31797C(map)) {
                    i23 = 8388608;
                } else {
                    i23 = 4194304;
                }
                i17 |= i23;
            }
            if ((4793491 & i17) == 4793490 || !c25613qMo31819i.mo31820j()) {
                c25613qMo31819i.m31941z0();
                if ((i13 & 1) != 0 || c25613qMo31819i.m31925g0()) {
                    C25665X c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36258l.m24823d(c25613qMo31819i);
                    j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36162B;
                    i18 = i17 & (-64513);
                    if (i25 != 0) {
                        i19 = Log.LOG_LEVEL_OFF;
                    } else {
                        i19 = i16;
                    }
                    i20 = i19;
                    c25665x2 = c25665xM24823d;
                } else {
                    c25613qMo31819i.mo31803I();
                    i18 = i17 & (-64513);
                    c25665x2 = c25665x;
                    j11 = j10;
                    i24 = i12;
                    i20 = i16;
                }
                c25613qMo31819i.m31918Z();
                InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
                int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280i, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                int i26 = i18 >> 3;
                long j13 = j11;
                int i27 = i24;
                C23995S5.m30326c(text, null, j13, 0L, 0L, new C3076h(i10), 0L, i27, false, i20, 0, map, null, c25665x2, c25613qMo31819i, i26 & 14, ((i18 >> 12) & 896) | ((i18 >> 6) & 14) | (57344 & i26) | (i26 & 3670016), 175098);
                c25613q = c25613qMo31819i;
                c25613q.m31917Y(true);
                j12 = j13;
                i21 = i27;
                i22 = i20;
                c25665x3 = c25665x2;
            } else {
                c25613qMo31819i.mo31803I();
                j12 = j10;
                c25613q = c25613qMo31819i;
                i22 = i16;
                c25665x3 = c25665x;
                i21 = i12;
            }
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Ub.e
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i13 | 1);
                        Map map2 = map;
                        C6745p.m9054e(interfaceC4280i, text, i10, c25665x3, j12, i22, i21, map2, (InterfaceC25604n) obj, iM16738m, i14);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i15 |= 196608;
        i16 = i11;
        i17 = i15 | 1572864;
        if ((12582912 & i13) != 0) {
            if (c25613qMo31819i.mo31797C(map)) {
                i23 = 8388608;
            } else {
                i23 = 4194304;
            }
            i17 |= i23;
        }
        if ((4793491 & i17) == 4793490) {
            c25613qMo31819i.m31941z0();
            if ((i13 & 1) != 0) {
                C25665X c25665xM24823d2 = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36258l.m24823d(c25613qMo31819i);
                j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36162B;
                i18 = i17 & (-64513);
                if (i25 != 0) {
                    i19 = Log.LOG_LEVEL_OFF;
                } else {
                    i19 = i16;
                }
                i20 = i19;
                c25665x2 = c25665xM24823d2;
            } else {
                C25665X c25665xM24823d3 = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36258l.m24823d(c25613qMo31819i);
                j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36162B;
                i18 = i17 & (-64513);
                if (i25 != 0) {
                    i19 = Log.LOG_LEVEL_OFF;
                } else {
                    i19 = i16;
                }
                i20 = i19;
                c25665x2 = c25665xM24823d3;
            }
            c25613qMo31819i.m31918Z();
            InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280i, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d2, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode2), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c2, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            int i28 = i18 >> 3;
            long j14 = j11;
            int i29 = i24;
            C23995S5.m30326c(text, null, j14, 0L, 0L, new C3076h(i10), 0L, i29, false, i20, 0, map, null, c25665x2, c25613qMo31819i, i28 & 14, ((i18 >> 12) & 896) | ((i18 >> 6) & 14) | (57344 & i28) | (i28 & 3670016), 175098);
            c25613q = c25613qMo31819i;
            c25613q.m31917Y(true);
            j12 = j14;
            i21 = i29;
            i22 = i20;
            c25665x3 = c25665x2;
        } else {
            c25613qMo31819i.m31941z0();
            if ((i13 & 1) != 0) {
                C25665X c25665xM24823d4 = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36258l.m24823d(c25613qMo31819i);
                j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36162B;
                i18 = i17 & (-64513);
                if (i25 != 0) {
                    i19 = Log.LOG_LEVEL_OFF;
                } else {
                    i19 = i16;
                }
                i20 = i19;
                c25665x2 = c25665xM24823d4;
            } else {
                C25665X c25665xM24823d5 = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36258l.m24823d(c25613qMo31819i);
                j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36162B;
                i18 = i17 & (-64513);
                if (i25 != 0) {
                    i19 = Log.LOG_LEVEL_OFF;
                } else {
                    i19 = i16;
                }
                i20 = i19;
                c25665x2 = c25665xM24823d5;
            }
            c25613qMo31819i.m31918Z();
            InterfaceC20508a0 interfaceC20508a0M8225d3 = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
            int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280i, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d3, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T3, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode3), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c3, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            int i210 = i18 >> 3;
            long j15 = j11;
            int i211 = i24;
            C23995S5.m30326c(text, null, j15, 0L, 0L, new C3076h(i10), 0L, i211, false, i20, 0, map, null, c25665x2, c25613qMo31819i, i210 & 14, ((i18 >> 12) & 896) | ((i18 >> 6) & 14) | (57344 & i210) | (i210 & 3670016), 175098);
            c25613q = c25613qMo31819i;
            c25613q.m31917Y(true);
            j12 = j15;
            i21 = i211;
            i22 = i20;
            c25665x3 = c25665x2;
        }
        c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Ub.e
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i13 | 1);
                    Map map2 = map;
                    C6745p.m9054e(interfaceC4280i, text, i10, c25665x3, j12, i22, i21, map2, (InterfaceC25604n) obj, iM16738m, i14);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m9055f(final List<C25672c> list, final int i10, final int i11, final Map<String, C9615L0> map, InterfaceC25604n interfaceC25604n, final int i12) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(562843536);
        int i13 = i12 | (c25613qMo31819i.mo31797C(list) ? 4 : 2) | (c25613qMo31819i.mo31815e(i10) ? 32 : 16) | (c25613qMo31819i.mo31815e(i11) ? 256 : 128) | (c25613qMo31819i.mo31797C(map) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i13 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C5556S.m8158b(C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f), null, C5584e.f18974c, null, 0, i11, C1853i.m3073c(706021493, true, new b(list, i10, map), c25613qMo31819i), c25613qMo31819i, ((i13 << 9) & 458752) | 1573254, 26);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(list, i10, i11, map, i12) { // from class: Ub.g

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ List f22843a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ int f22844b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ int f22845c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ Map f22846d;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    int i14 = this.f22845c;
                    Map map2 = this.f22846d;
                    C6745p.m9055f(this.f22843a, this.f22844b, i14, map2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
