package p221k8;

import C4.f;
import F9.k;
import H.C1182p0;
import H.S;
import J3.A;
import J3.C1366x;
import O0.c;
import O0.e;
import O0.h;
import O0.i;
import Rb.I;
import Rb.n;
import S.B;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2099x;
import S.C2103z;
import S.D0;
import S.O0;
import S.T0;
import Sb.C2189f1;
import Sb.C2298v;
import Sb.E1;
import Sb.R3;
import U.C2403c;
import U.L;
import U.O;
import U0.d;
import android.os.Bundle;
import com.apple.android.music.concerts.y;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library3.X0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import p024b0.C3026n0;
import p033b9.C3098l;
import p042bi.o;
import p057cb.Y;
import p200j8.C;
import p200j8.x;
import p252m1.InterfaceC5434a0;
import p268mh.C5525w;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.l;
import p308oi.p;
import p308oi.q;
import p506z0.C6994q;
import p506z0.D1;
import p506z0.F;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class S1 {
    /* JADX WARN: Code duplicated, block: B:160:0x0460  */
    /* JADX WARN: Code duplicated, block: B:162:0x0479  */
    /* JADX WARN: Code duplicated, block: B:164:0x0482  */
    /* JADX WARN: Code duplicated, block: B:165:0x0497  */
    /* JADX WARN: Code duplicated, block: B:167:0x049b  */
    /* JADX WARN: Code duplicated, block: B:168:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:170:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:171:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:173:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:174:0x04e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:175:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:178:0x0514 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:181:0x0524  */
    /* JADX WARN: Code duplicated, block: B:184:0x0557  */
    /* JADX WARN: Code duplicated, block: B:186:0x055f  */
    /* JADX WARN: Code duplicated, block: B:192:0x05e6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v27 */
    public static final void a(final y shelvesUiState, final l onDatesUpdated, final l onGenresUpdated, final C c10, final x xVar, final Set genreFilterState, final p onHeaderClicked, final q onLockupClicked, final q onLockupLongClicked, final MediaEntity[] mediaEntityArr, final InterfaceC7000t0 showDateBottomSheetState, final a showGenresBottomSheet, final a dismissGenresBottomSheet, final a onShowLocationPicker, a onRemoveFiltersClicked, final l onLocationUpdated, final C c11, final l dismissLocationTooltip, List list, InterfaceC6988n interfaceC6988n, final int i10) {
        ?? r10;
        boolean z10;
        T0 t0G;
        Object obj;
        Object obj2;
        int i11;
        final a aVar;
        InterfaceC7000t0 interfaceC7000t0;
        y yVar;
        C6994q c6994q;
        Object obj3;
        C6994q c6994q2;
        boolean z11;
        a aVar2;
        List list2;
        Object objA;
        C6994q c6994q3;
        kotlin.jvm.internal.l.g(shelvesUiState, "shelvesUiState");
        kotlin.jvm.internal.l.g(onDatesUpdated, "onDatesUpdated");
        kotlin.jvm.internal.l.g(onGenresUpdated, "onGenresUpdated");
        kotlin.jvm.internal.l.g(genreFilterState, "genreFilterState");
        kotlin.jvm.internal.l.g(onHeaderClicked, "onHeaderClicked");
        kotlin.jvm.internal.l.g(onLockupClicked, "onLockupClicked");
        kotlin.jvm.internal.l.g(onLockupLongClicked, "onLockupLongClicked");
        kotlin.jvm.internal.l.g(showDateBottomSheetState, "showDateBottomSheetState");
        kotlin.jvm.internal.l.g(showGenresBottomSheet, "showGenresBottomSheet");
        kotlin.jvm.internal.l.g(dismissGenresBottomSheet, "dismissGenresBottomSheet");
        kotlin.jvm.internal.l.g(onShowLocationPicker, "onShowLocationPicker");
        kotlin.jvm.internal.l.g(onRemoveFiltersClicked, "onRemoveFiltersClicked");
        kotlin.jvm.internal.l.g(onLocationUpdated, "onLocationUpdated");
        kotlin.jvm.internal.l.g(dismissLocationTooltip, "dismissLocationTooltip");
        C6994q c6994qI = interfaceC6988n.i(-983161281);
        int i12 = i10 | (c6994qI.O(shelvesUiState) ? 4 : 2) | (c6994qI.C(onDatesUpdated) ? 32 : 16) | (c6994qI.C(onGenresUpdated) ? 256 : 128) | (c6994qI.O(c10) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        boolean zO = c6994qI.O(xVar);
        int i13 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        int i14 = i12 | (zO ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : 8192);
        boolean zC = c6994qI.C(genreFilterState);
        int i15 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        int i16 = i14 | (zC ? 131072 : 65536) | (c6994qI.C(onHeaderClicked) ? 1048576 : 524288) | (c6994qI.C(onLockupClicked) ? 8388608 : 4194304) | (c6994qI.C(onLockupLongClicked) ? 67108864 : 33554432) | (c6994qI.C(mediaEntityArr) ? 536870912 : 268435456);
        int i17 = (c6994qI.O(showDateBottomSheetState) ? 4 : 2) | (c6994qI.C(showGenresBottomSheet) ? 32 : 16) | (c6994qI.C(dismissGenresBottomSheet) ? 256 : 128) | (c6994qI.C(onShowLocationPicker) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if (c6994qI.C(onRemoveFiltersClicked)) {
            i13 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
        }
        int i18 = i17 | i13;
        if (c6994qI.C(onLocationUpdated)) {
            i15 = 131072;
        }
        int i19 = i18 | i15 | (c6994qI.O(c11) ? 1048576 : 524288) | (c6994qI.C(dismissLocationTooltip) ? 8388608 : 4194304) | (c6994qI.C(list) ? 67108864 : 33554432);
        if ((i16 & 306783379) == 306783378 && (38347923 & i19) == 38347922 && c6994qI.j()) {
            c6994qI.I();
            aVar2 = onRemoveFiltersClicked;
            c6994q3 = c6994qI;
            aVar = onShowLocationPicker;
            list2 = list;
            yVar = shelvesUiState;
        } else {
            L lA = O.a(0, c6994qI, 3);
            final float f10 = ((p036bc.l) c6994qI.y(n.f17008c)).f35817b;
            d dVarE = L0.a.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
            c6994qI.P(-1879121757);
            Object objA2 = c6994qI.A();
            Object obj4 = InterfaceC6988n.a.f86081a;
            if (objA2 == obj4) {
                objA2 = f.h(dVarE);
                c6994qI.t(objA2);
            }
            final InterfaceC7000t0 interfaceC7000t1 = (InterfaceC7000t0) objA2;
            Object objD = J3.C.d(-1879119475, c6994qI, false);
            if (objD == obj4) {
                objD = f.f(new Y(lA, 1));
                c6994qI.t(objD);
            }
            D1 d10 = (D1) objD;
            c6994qI.Y(false);
            final N8.d f26924a = ((N8.q) c6994qI.y(n.f17014i)).getF26924a();
            i.a aVar3 = i.a.f14365a;
            i iVarB = ExtensionsKt.b(aVar3, "concert_hub_screen", c6994qI);
            e eVar = c.a.f14339a;
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(eVar, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarB, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar4 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(interfaceC5434a0D, cVar, c6994qI);
            InterfaceC5563g.a.e eVar2 = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar2, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            C5525w c5525wM = Gj.f.m(c6994qI);
            c6994qI.P(-552186891);
            i iVarK = Gj.f.k(C2062f1.d(aVar3, 1.0f), c5525wM, 0.0f, 6);
            c6994qI.P(-552185731);
            boolean z12 = shelvesUiState instanceof y.f;
            if (z12) {
                r10 = 0;
            } else {
                C2298v.f20504a.getClass();
                r10 = 0;
                iVarK = O0.j(iVarK, 0.0f, 0.0f, 0.0f, C2298v.e(false, 0.0f, c6994qI, BR.showDescription, 3).f18673e, 7);
            }
            i iVar = iVarK;
            c6994qI.Y(r10);
            c6994qI.Y(r10);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14350m, c6994qI, r10);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            i iVarC2 = h.c(iVar, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, cVar, c6994qI);
            H1.c(j0T2, eVar2, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC2, dVar, c6994qI);
            B b10 = B.f18549a;
            if (z12 != 0) {
                c6994qI.P(-704101849);
                C2298v.f20504a.getClass();
                z10 = false;
                t0G = C2298v.e(false, 0.0f, c6994qI, BR.showDescription, 3);
                c6994qI.Y(false);
            } else {
                z10 = false;
                c6994qI.P(-704030208);
                C2298v.f20504a.getClass();
                t0G = C2298v.g(false, c6994qI, 48, 1);
                c6994qI.Y(false);
            }
            T0 t9 = t0G;
            c6994qI.P(2055503836);
            boolean zC2 = ((i16 & 234881024) == 67108864) | ((i16 & 112) == 32 ? true : z10) | ((i16 & 896) == 256) | ((i16 & 7168) == 2048) | ((57344 & i16) == 16384) | c6994qI.C(genreFilterState) | c6994qI.C(mediaEntityArr) | ((i19 & 14) == 4) | ((i19 & 112) == 32) | ((i19 & 896) == 256) | ((i19 & 7168) == 2048) | ((i16 & 14) == 4) | c6994qI.d(f10) | ((3670016 & i16) == 1048576) | ((29360128 & i16) == 8388608) | c6994qI.C(f26924a);
            Object objA3 = c6994qI.A();
            if (zC2) {
                obj = obj4;
            } else {
                obj = obj4;
                if (objA3 != obj) {
                    yVar = shelvesUiState;
                    aVar = onShowLocationPicker;
                    i11 = i19;
                    obj2 = obj;
                    c6994q = c6994qI;
                    obj3 = objA3;
                    interfaceC7000t0 = interfaceC7000t1;
                }
                c6994q.Y(false);
                C6994q c6994q4 = c6994q;
                C2403c.a(null, lA, t9, null, null, null, false, null, (l) obj3, c6994q4, 0, 505);
                c6994q2 = c6994q4;
                if (yVar instanceof y.d) {
                    c6994q2.P(-702106937);
                    z11 = true;
                    E1.b(b10.a(1.0f, true), c6994q2, 0, 0);
                    c6994q2.Y(false);
                } else {
                    z11 = true;
                    if (yVar instanceof y.e) {
                        c6994q2.P(-701923014);
                        H1.a((i11 >> 6) & 112, b10.a(1.0f, true), aVar, c6994q2);
                        c6994q2.Y(false);
                    } else {
                        if (yVar instanceof y.b) {
                            c6994q2.P(-701656290);
                            C5221r0.a(b10.a(1.0f, true), null, c6994q2, 0, 2);
                            c6994q2.Y(false);
                        } else if (yVar instanceof y.a) {
                            c6994q2.P(-701454666);
                            aVar2 = onRemoveFiltersClicked;
                            C5221r0.a(b10.a(1.0f, true), aVar2, c6994q2, (i11 >> 9) & 112, 0);
                            c6994q2.Y(false);
                        } else {
                            aVar2 = onRemoveFiltersClicked;
                            if (yVar instanceof y.c) {
                                c6994q2.P(-701196901);
                                C2189f1.b(b10.a(1.0f, true), ((y.c) yVar).f42897a, null, c6994q2, BR.showDescription);
                                c6994q2.Y(false);
                            } else {
                                if (z12) {
                                    throw A.a(2055560290, c6994q2, false);
                                }
                                c6994q2.P(-700916568);
                                c6994q2.Y(false);
                            }
                        }
                        c6994q2.Y(z11);
                        list2 = list;
                        F.a(n.f17007b.b(c5525wM), H0.i.c(-1319956551, z11, new O1(list2), c6994q2), c6994q2, 56);
                        c6994q2.Y(z11);
                        c6994q3 = c6994q2;
                        c6994q3 = c6994q2;
                        if (c11 != null && c10 != null) {
                            c6994q2.P(-1878970945);
                            objA = c6994q2.A();
                            if (objA == obj2) {
                                objA = new K1(interfaceC7000t0, 0);
                                c6994q2.t(objA);
                            }
                            c6994q2.Y(false);
                            i iVarJ = X0.j(D0.a(aVar3, (l) objA));
                            InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(eVar, false);
                            int iHashCode3 = Long.hashCode(c6994q2.f86140T);
                            J0 j0T3 = c6994q2.T();
                            i iVarC3 = h.c(iVarJ, c6994q2);
                            c6994q2.G();
                            if (c6994q2.f86139S) {
                                c6994q2.H(aVar4);
                            } else {
                                c6994q2.r();
                            }
                            H1.c(interfaceC5434a0D2, cVar, c6994q2);
                            H1.c(j0T3, eVar2, c6994q2);
                            C1366x.f(iHashCode3, c6994q2, bVar, c6994q2, c0784a);
                            H1.c(iVarC3, dVar, c6994q2);
                            S.d(((Boolean) d10.getValue()).booleanValue(), null, C1182p0.e(null, 3), C1182p0.f(null, 3), null, H0.i.c(-114869274, z11, new P1(onLocationUpdated, dismissLocationTooltip, c11, c10, interfaceC7000t0), c6994q2), c6994q2, 200064, 18);
                            c6994q2.Y(z11);
                            c6994q3 = c6994q2;
                        }
                    }
                }
                aVar2 = onRemoveFiltersClicked;
                c6994q2.Y(z11);
                list2 = list;
                F.a(n.f17007b.b(c5525wM), H0.i.c(-1319956551, z11, new O1(list2), c6994q2), c6994q2, 56);
                c6994q2.Y(z11);
                c6994q3 = c6994q2;
                c6994q3 = c6994q2;
                if (c11 != null) {
                    c6994q2.P(-1878970945);
                    objA = c6994q2.A();
                    if (objA == obj2) {
                        objA = new K1(interfaceC7000t0, 0);
                        c6994q2.t(objA);
                    }
                    c6994q2.Y(false);
                    i iVarJ2 = X0.j(D0.a(aVar3, (l) objA));
                    InterfaceC5434a0 interfaceC5434a0D3 = C2076l.d(eVar, false);
                    int iHashCode4 = Long.hashCode(c6994q2.f86140T);
                    J0 j0T4 = c6994q2.T();
                    i iVarC4 = h.c(iVarJ2, c6994q2);
                    c6994q2.G();
                    if (c6994q2.f86139S) {
                        c6994q2.H(aVar4);
                    } else {
                        c6994q2.r();
                    }
                    H1.c(interfaceC5434a0D3, cVar, c6994q2);
                    H1.c(j0T4, eVar2, c6994q2);
                    C1366x.f(iHashCode4, c6994q2, bVar, c6994q2, c0784a);
                    H1.c(iVarC4, dVar, c6994q2);
                    S.d(((Boolean) d10.getValue()).booleanValue(), null, C1182p0.e(null, 3), C1182p0.f(null, 3), null, H0.i.c(-114869274, z11, new P1(onLocationUpdated, dismissLocationTooltip, c11, c10, interfaceC7000t0), c6994q2), c6994q2, 200064, 18);
                    c6994q2.Y(z11);
                    c6994q3 = c6994q2;
                }
            }
            obj2 = obj;
            i11 = i19;
            obj3 = new l() { // from class: k8.J1
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r10v2, types: [oi.a] */
                @Override // p308oi.l
                public final Object invoke(Object obj5) {
                    boolean z13;
                    char c12;
                    y.f fVar;
                    int i20;
                    U.E LazyColumn = (U.E) obj5;
                    kotlin.jvm.internal.l.g(LazyColumn, "$this$LazyColumn");
                    List list3 = null;
                    char c13 = 3;
                    U.E.f(LazyColumn, null, C5215p.f62471a, 3);
                    boolean z14 = true;
                    U.E.f(LazyColumn, null, new H0.h(-1610614985, new N1(onDatesUpdated, onGenresUpdated, c10, xVar, genreFilterState, mediaEntityArr, showDateBottomSheetState, showGenresBottomSheet, dismissGenresBottomSheet, onShowLocationPicker, interfaceC7000t1), true), 3);
                    y yVar2 = shelvesUiState;
                    if (yVar2 instanceof y.f) {
                        y.f fVar2 = (y.f) yVar2;
                        final int i21 = 0;
                        for (Object obj6 : fVar2.f42901b) {
                            int i22 = i21 + 1;
                            if (i21 < 0) {
                                o.z();
                                throw null;
                            }
                            Pair pair = (Pair) obj6;
                            String str = (String) pair.getFirst();
                            Relationship relationship = (Relationship) pair.getSecond();
                            MediaEntity[] entities = relationship.getEntities();
                            List listM0 = entities != null ? p042bi.n.m0(entities) : list3;
                            String href = relationship.getHref();
                            String str2 = str + "_separator_" + i21;
                            List list4 = listM0;
                            if (list4 == null || list4.isEmpty()) {
                                z13 = z14;
                                c12 = c13;
                                fVar = fVar2;
                            } else {
                                boolean zC3 = kotlin.jvm.internal.l.c(str, "favorite-artists-concerts");
                                p pVar = onHeaderClicked;
                                final q qVar = onLockupClicked;
                                q qVar2 = onLockupLongClicked;
                                if (zC3 || kotlin.jvm.internal.l.c(str, "popular-concerts")) {
                                    fVar = fVar2;
                                    i20 = i21;
                                    z13 = z14;
                                    String strC = k.c(new StringBuilder(), fVar.f42900a, "-", str);
                                    R1 r11 = new R1(relationship, listM0, i20, str2, href, pVar, str, qVar, qVar2);
                                    str2 = str2;
                                    U.E.f(LazyColumn, strC, new H0.h(-1131955172, r11, z13), 2);
                                } else {
                                    i.a aVar5 = i.a.f14365a;
                                    float f11 = f10;
                                    y.f fVar3 = fVar2;
                                    i iVarH = O0.h(aVar5, f11, 0.0f, 2);
                                    i iVarH2 = O0.h(aVar5, f11, 0.0f, 2);
                                    String title = relationship.getTitle();
                                    Object c3098l = (href == null || href.length() == 0) ? list3 : new C3098l(pVar, str, href, 1);
                                    z13 = z14;
                                    fVar = fVar3;
                                    i20 = i21;
                                    R3.a(LazyColumn, iVarH, iVarH2, title, listM0, str2, null, 0, 0.0f, c3098l, new q() { // from class: k8.M1
                                        @Override // p308oi.q
                                        public final Object invoke(Object obj7, Object obj8, Object obj9) {
                                            Integer num = (Integer) obj7;
                                            num.intValue();
                                            List entitiesInShelf = (List) obj8;
                                            ClickEvent.ClickTargetType targetType = (ClickEvent.ClickTargetType) obj9;
                                            kotlin.jvm.internal.l.g(entitiesInShelf, "entitiesInShelf");
                                            kotlin.jvm.internal.l.g(targetType, "targetType");
                                            Bundle bundle = new Bundle();
                                            bundle.putInt("KEY_SHELF_INDEX", i21);
                                            bundle.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", targetType.ordinal());
                                            qVar.invoke(num, entitiesInShelf, bundle);
                                            return Unit.f62964a;
                                        }
                                    }, new C3026n0(qVar2), BR.useBigFont);
                                }
                                c12 = 3;
                                U.E.f(LazyColumn, null, C5215p.f62472b, 3);
                                N8.d dVar2 = f26924a;
                                if (dVar2 != null) {
                                    I.c(str2, i20, "shelf", 0, null, relationship.getTitle(), null, null, false, null, dVar2, null, null, 7128);
                                }
                            }
                            z14 = z13;
                            fVar2 = fVar;
                            i21 = i22;
                            list3 = null;
                            c13 = c12;
                        }
                    }
                    return Unit.f62964a;
                }
            };
            yVar = shelvesUiState;
            aVar = onShowLocationPicker;
            interfaceC7000t0 = interfaceC7000t1;
            C6994q c6994q5 = c6994qI;
            c6994q5.t(obj3);
            c6994q = c6994q5;
            c6994q.Y(false);
            C6994q c6994q6 = c6994q;
            C2403c.a(null, lA, t9, null, null, null, false, null, (l) obj3, c6994q6, 0, 505);
            c6994q2 = c6994q6;
            if (yVar instanceof y.d) {
                c6994q2.P(-702106937);
                z11 = true;
                E1.b(b10.a(1.0f, true), c6994q2, 0, 0);
                c6994q2.Y(false);
            } else {
                z11 = true;
                if (yVar instanceof y.e) {
                    c6994q2.P(-701923014);
                    H1.a((i11 >> 6) & 112, b10.a(1.0f, true), aVar, c6994q2);
                    c6994q2.Y(false);
                } else {
                    if (yVar instanceof y.b) {
                        c6994q2.P(-701656290);
                        C5221r0.a(b10.a(1.0f, true), null, c6994q2, 0, 2);
                        c6994q2.Y(false);
                    } else if (yVar instanceof y.a) {
                        c6994q2.P(-701454666);
                        aVar2 = onRemoveFiltersClicked;
                        C5221r0.a(b10.a(1.0f, true), aVar2, c6994q2, (i11 >> 9) & 112, 0);
                        c6994q2.Y(false);
                    } else {
                        aVar2 = onRemoveFiltersClicked;
                        if (yVar instanceof y.c) {
                            c6994q2.P(-701196901);
                            C2189f1.b(b10.a(1.0f, true), ((y.c) yVar).f42897a, null, c6994q2, BR.showDescription);
                            c6994q2.Y(false);
                        } else {
                            if (z12) {
                                throw A.a(2055560290, c6994q2, false);
                            }
                            c6994q2.P(-700916568);
                            c6994q2.Y(false);
                        }
                    }
                    c6994q2.Y(z11);
                    list2 = list;
                    F.a(n.f17007b.b(c5525wM), H0.i.c(-1319956551, z11, new O1(list2), c6994q2), c6994q2, 56);
                    c6994q2.Y(z11);
                    c6994q3 = c6994q2;
                    c6994q3 = c6994q2;
                    if (c11 != null) {
                        c6994q2.P(-1878970945);
                        objA = c6994q2.A();
                        if (objA == obj2) {
                            objA = new K1(interfaceC7000t0, 0);
                            c6994q2.t(objA);
                        }
                        c6994q2.Y(false);
                        i iVarJ3 = X0.j(D0.a(aVar3, (l) objA));
                        InterfaceC5434a0 interfaceC5434a0D4 = C2076l.d(eVar, false);
                        int iHashCode5 = Long.hashCode(c6994q2.f86140T);
                        J0 j0T5 = c6994q2.T();
                        i iVarC5 = h.c(iVarJ3, c6994q2);
                        c6994q2.G();
                        if (c6994q2.f86139S) {
                            c6994q2.H(aVar4);
                        } else {
                            c6994q2.r();
                        }
                        H1.c(interfaceC5434a0D4, cVar, c6994q2);
                        H1.c(j0T5, eVar2, c6994q2);
                        C1366x.f(iHashCode5, c6994q2, bVar, c6994q2, c0784a);
                        H1.c(iVarC5, dVar, c6994q2);
                        S.d(((Boolean) d10.getValue()).booleanValue(), null, C1182p0.e(null, 3), C1182p0.f(null, 3), null, H0.i.c(-114869274, z11, new P1(onLocationUpdated, dismissLocationTooltip, c11, c10, interfaceC7000t0), c6994q2), c6994q2, 200064, 18);
                        c6994q2.Y(z11);
                        c6994q3 = c6994q2;
                    }
                }
            }
            aVar2 = onRemoveFiltersClicked;
            c6994q2.Y(z11);
            list2 = list;
            F.a(n.f17007b.b(c5525wM), H0.i.c(-1319956551, z11, new O1(list2), c6994q2), c6994q2, 56);
            c6994q2.Y(z11);
            c6994q3 = c6994q2;
            c6994q3 = c6994q2;
            if (c11 != null) {
                c6994q2.P(-1878970945);
                objA = c6994q2.A();
                if (objA == obj2) {
                    objA = new K1(interfaceC7000t0, 0);
                    c6994q2.t(objA);
                }
                c6994q2.Y(false);
                i iVarJ4 = X0.j(D0.a(aVar3, (l) objA));
                InterfaceC5434a0 interfaceC5434a0D5 = C2076l.d(eVar, false);
                int iHashCode6 = Long.hashCode(c6994q2.f86140T);
                J0 j0T6 = c6994q2.T();
                i iVarC6 = h.c(iVarJ4, c6994q2);
                c6994q2.G();
                if (c6994q2.f86139S) {
                    c6994q2.H(aVar4);
                } else {
                    c6994q2.r();
                }
                H1.c(interfaceC5434a0D5, cVar, c6994q2);
                H1.c(j0T6, eVar2, c6994q2);
                C1366x.f(iHashCode6, c6994q2, bVar, c6994q2, c0784a);
                H1.c(iVarC6, dVar, c6994q2);
                S.d(((Boolean) d10.getValue()).booleanValue(), null, C1182p0.e(null, 3), C1182p0.f(null, 3), null, H0.i.c(-114869274, z11, new P1(onLocationUpdated, dismissLocationTooltip, c11, c10, interfaceC7000t0), c6994q2), c6994q2, 200064, 18);
                c6994q2.Y(z11);
                c6994q3 = c6994q2;
            }
        }
        S0 s0A0 = c6994q3.a0();
        if (s0A0 != null) {
            final a aVar5 = aVar2;
            final List list3 = list2;
            final y yVar2 = yVar;
            s0A0.f85921d = new p(onDatesUpdated, onGenresUpdated, c10, xVar, genreFilterState, onHeaderClicked, onLockupClicked, onLockupLongClicked, mediaEntityArr, showDateBottomSheetState, showGenresBottomSheet, dismissGenresBottomSheet, aVar, aVar5, onLocationUpdated, c11, dismissLocationTooltip, list3, i10) { // from class: k8.L1

                /* JADX INFO: renamed from: H, reason: collision with root package name */
                public final /* synthetic */ a f62051H;

                /* JADX INFO: renamed from: L, reason: collision with root package name */
                public final /* synthetic */ a f62052L;

                /* JADX INFO: renamed from: M, reason: collision with root package name */
                public final /* synthetic */ l f62053M;

                /* JADX INFO: renamed from: Q, reason: collision with root package name */
                public final /* synthetic */ C f62054Q;

                /* JADX INFO: renamed from: T, reason: collision with root package name */
                public final /* synthetic */ l f62055T;

                /* JADX INFO: renamed from: U, reason: collision with root package name */
                public final /* synthetic */ List f62056U;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ l f62058b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ l f62059c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ C f62060d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ x f62061e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ Set f62062f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ p f62063g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ q f62064h;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ q f62065j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ MediaEntity[] f62066k;
                public final /* synthetic */ InterfaceC7000t0 l;

                /* JADX INFO: renamed from: x, reason: collision with root package name */
                public final /* synthetic */ a f62067x;

                /* JADX INFO: renamed from: y, reason: collision with root package name */
                public final /* synthetic */ a f62068y;

                @Override // p308oi.p
                public final Object invoke(Object obj5, Object obj6) {
                    ((Integer) obj6).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    l lVar = this.f62055T;
                    List list4 = this.f62056U;
                    S1.a(this.f62057a, this.f62058b, this.f62059c, this.f62060d, this.f62061e, this.f62062f, this.f62063g, this.f62064h, this.f62065j, this.f62066k, this.l, this.f62067x, this.f62068y, this.f62051H, this.f62052L, this.f62053M, this.f62054Q, lVar, list4, (InterfaceC6988n) obj5, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
