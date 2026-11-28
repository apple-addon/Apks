package p731k8;

import android.os.Bundle;
import bi.C10075n;
import bi.C10076o;
import com.apple.android.music.concerts.InterfaceC12278y;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library3.C12960X0;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C16311C;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mh.C20704w;
import p048C4.C0558f;
import p118F9.C1365k;
import p149Gj.C1715f;
import p150H.C1771S;
import p150H.C1824p0;
import p151H0.C1852h;
import p151H0.C1853i;
import p195J3.C2444A;
import p195J3.C2448C;
import p195J3.C2533x;
import p234L0.C3408a;
import p282N8.C3932d;
import p282N8.InterfaceC3945q;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5054I;
import p368Rb.C5068n;
import p377S.C5515B;
import p377S.C5522D0;
import p377S.C5550O0;
import p377S.C5559T0;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5641x;
import p377S.C5647z;
import p389Sb.C5852E1;
import p389Sb.C5944R3;
import p389Sb.C6045f1;
import p389Sb.C6157v;
import p418U.C6509L;
import p418U.C6512O;
import p418U.C6517c;
import p418U.InterfaceC6502E;
import p419U0.C6544d;
import p558b0.C9702n0;
import p567b9.C9891l;
import p568bc.C9927l;
import p581cb.C10214Y;
import p710j8.C19329C;
import p710j8.C19361x;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.C25520F;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: k8.S1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19747S1 {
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
    /* JADX INFO: renamed from: a */
    public static final void m26287a(final InterfaceC12278y shelvesUiState, final InterfaceC21233l onDatesUpdated, final InterfaceC21233l onGenresUpdated, final C19329C c19329c, final C19361x c19361x, final Set genreFilterState, final InterfaceC21237p onHeaderClicked, final InterfaceC21238q onLockupClicked, final InterfaceC21238q onLockupLongClicked, final MediaEntity[] mediaEntityArr, final InterfaceC25623t0 showDateBottomSheetState, final InterfaceC21222a showGenresBottomSheet, final InterfaceC21222a dismissGenresBottomSheet, final InterfaceC21222a onShowLocationPicker, InterfaceC21222a onRemoveFiltersClicked, final InterfaceC21233l onLocationUpdated, final C19329C c19329c2, final InterfaceC21233l dismissLocationTooltip, List list, InterfaceC25604n interfaceC25604n, final int i10) {
        ?? r10;
        boolean z10;
        C5559T0 c5559t0M8447g;
        Object obj;
        Object obj2;
        int i11;
        final InterfaceC21222a interfaceC21222a;
        InterfaceC25623t0 interfaceC25623t0;
        InterfaceC12278y interfaceC12278y;
        C25613q c25613q;
        Object obj3;
        C25613q c25613q2;
        boolean z11;
        InterfaceC21222a interfaceC21222a2;
        List list2;
        Object objMo31795A;
        C25613q c25613q3;
        C19981l.m26525g(shelvesUiState, "shelvesUiState");
        C19981l.m26525g(onDatesUpdated, "onDatesUpdated");
        C19981l.m26525g(onGenresUpdated, "onGenresUpdated");
        C19981l.m26525g(genreFilterState, "genreFilterState");
        C19981l.m26525g(onHeaderClicked, "onHeaderClicked");
        C19981l.m26525g(onLockupClicked, "onLockupClicked");
        C19981l.m26525g(onLockupLongClicked, "onLockupLongClicked");
        C19981l.m26525g(showDateBottomSheetState, "showDateBottomSheetState");
        C19981l.m26525g(showGenresBottomSheet, "showGenresBottomSheet");
        C19981l.m26525g(dismissGenresBottomSheet, "dismissGenresBottomSheet");
        C19981l.m26525g(onShowLocationPicker, "onShowLocationPicker");
        C19981l.m26525g(onRemoveFiltersClicked, "onRemoveFiltersClicked");
        C19981l.m26525g(onLocationUpdated, "onLocationUpdated");
        C19981l.m26525g(dismissLocationTooltip, "dismissLocationTooltip");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-983161281);
        int i12 = i10 | (c25613qMo31819i.mo31809O(shelvesUiState) ? 4 : 2) | (c25613qMo31819i.mo31797C(onDatesUpdated) ? 32 : 16) | (c25613qMo31819i.mo31797C(onGenresUpdated) ? 256 : 128) | (c25613qMo31819i.mo31809O(c19329c) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        boolean zMo31809O = c25613qMo31819i.mo31809O(c19361x);
        int i13 = C16311C.ROLE_FLAG_EASY_TO_READ;
        int i14 = i12 | (zMo31809O ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : 8192);
        boolean zMo31797C = c25613qMo31819i.mo31797C(genreFilterState);
        int i15 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        int i16 = i14 | (zMo31797C ? 131072 : 65536) | (c25613qMo31819i.mo31797C(onHeaderClicked) ? 1048576 : 524288) | (c25613qMo31819i.mo31797C(onLockupClicked) ? 8388608 : 4194304) | (c25613qMo31819i.mo31797C(onLockupLongClicked) ? 67108864 : 33554432) | (c25613qMo31819i.mo31797C(mediaEntityArr) ? 536870912 : 268435456);
        int i17 = (c25613qMo31819i.mo31809O(showDateBottomSheetState) ? 4 : 2) | (c25613qMo31819i.mo31797C(showGenresBottomSheet) ? 32 : 16) | (c25613qMo31819i.mo31797C(dismissGenresBottomSheet) ? 256 : 128) | (c25613qMo31819i.mo31797C(onShowLocationPicker) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if (c25613qMo31819i.mo31797C(onRemoveFiltersClicked)) {
            i13 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
        }
        int i18 = i17 | i13;
        if (c25613qMo31819i.mo31797C(onLocationUpdated)) {
            i15 = 131072;
        }
        int i19 = i18 | i15 | (c25613qMo31819i.mo31809O(c19329c2) ? 1048576 : 524288) | (c25613qMo31819i.mo31797C(dismissLocationTooltip) ? 8388608 : 4194304) | (c25613qMo31819i.mo31797C(list) ? 67108864 : 33554432);
        if ((i16 & 306783379) == 306783378 && (38347923 & i19) == 38347922 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC21222a2 = onRemoveFiltersClicked;
            c25613q3 = c25613qMo31819i;
            interfaceC21222a = onShowLocationPicker;
            list2 = list;
            interfaceC12278y = shelvesUiState;
        } else {
            C6509L c6509lM8762a = C6512O.m8762a(0, c25613qMo31819i, 3);
            final float f10 = ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36370b;
            C6544d c6544dM5300e = C3408a.m5300e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
            c25613qMo31819i.mo31810P(-1879121757);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            Object obj4 = InterfaceC25604n.a.f87992a;
            if (objMo31795A2 == obj4) {
                objMo31795A2 = C0558f.m1093h(c6544dM5300e);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            final InterfaceC25623t0 interfaceC25623t1 = (InterfaceC25623t0) objMo31795A2;
            Object objM3855d = C2448C.m3855d(-1879119475, c25613qMo31819i, false);
            if (objM3855d == obj4) {
                objM3855d = C0558f.m1091f(new C10214Y(c6509lM8762a, 1));
                c25613qMo31819i.mo31830t(objM3855d);
            }
            InterfaceC25516D1 interfaceC25516D1 = (InterfaceC25516D1) objM3855d;
            c25613qMo31819i.m31917Y(false);
            final C3932d f27290a = ((InterfaceC3945q) c25613qMo31819i.mo31835y(C5068n.f17230i)).getF27290a();
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM19296b = ExtensionsKt.m19296b(aVar, "concert_hub_screen", c25613qMo31819i);
            C4276e c4276e = InterfaceC4274c.a.f14520a;
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(c4276e, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM19296b, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            C20704w c20704wM2927m = C1715f.m2927m(c25613qMo31819i);
            c25613qMo31819i.mo31810P(-552186891);
            InterfaceC4280i interfaceC4280iM2925k = C1715f.m2925k(C5589f1.m8193d(aVar, 1.0f), c20704wM2927m, 0.0f, 6);
            c25613qMo31819i.mo31810P(-552185731);
            boolean z12 = shelvesUiState instanceof InterfaceC12278y.f;
            if (z12) {
                r10 = 0;
            } else {
                C6157v.f20766a.getClass();
                r10 = 0;
                interfaceC4280iM2925k = C5550O0.m8152j(interfaceC4280iM2925k, 0.0f, 0.0f, 0.0f, C6157v.m8445e(false, 0.0f, c25613qMo31819i, C13449BR.showDescription, 3).f18914e, 7);
            }
            InterfaceC4280i interfaceC4280i = interfaceC4280iM2925k;
            c25613qMo31819i.m31917Y(r10);
            c25613qMo31819i.m31917Y(r10);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, r10);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280i, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
            C5515B c5515b = C5515B.f18790a;
            if (z12 != 0) {
                c25613qMo31819i.mo31810P(-704101849);
                C6157v.f20766a.getClass();
                z10 = false;
                c5559t0M8447g = C6157v.m8445e(false, 0.0f, c25613qMo31819i, C13449BR.showDescription, 3);
                c25613qMo31819i.m31917Y(false);
            } else {
                z10 = false;
                c25613qMo31819i.mo31810P(-704030208);
                C6157v.f20766a.getClass();
                c5559t0M8447g = C6157v.m8447g(false, c25613qMo31819i, 48, 1);
                c25613qMo31819i.m31917Y(false);
            }
            C5559T0 c5559t0 = c5559t0M8447g;
            c25613qMo31819i.mo31810P(2055503836);
            boolean zMo31797C2 = ((i16 & 234881024) == 67108864) | ((i16 & 112) == 32 ? true : z10) | ((i16 & 896) == 256) | ((i16 & 7168) == 2048) | ((57344 & i16) == 16384) | c25613qMo31819i.mo31797C(genreFilterState) | c25613qMo31819i.mo31797C(mediaEntityArr) | ((i19 & 14) == 4) | ((i19 & 112) == 32) | ((i19 & 896) == 256) | ((i19 & 7168) == 2048) | ((i16 & 14) == 4) | c25613qMo31819i.mo31814d(f10) | ((3670016 & i16) == 1048576) | ((29360128 & i16) == 8388608) | c25613qMo31819i.mo31797C(f27290a);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31797C2) {
                obj = obj4;
            } else {
                obj = obj4;
                if (objMo31795A3 != obj) {
                    interfaceC12278y = shelvesUiState;
                    interfaceC21222a = onShowLocationPicker;
                    i11 = i19;
                    obj2 = obj;
                    c25613q = c25613qMo31819i;
                    obj3 = objMo31795A3;
                    interfaceC25623t0 = interfaceC25623t1;
                }
                c25613q.m31917Y(false);
                C25613q c25613q4 = c25613q;
                C6517c.m8768a(null, c6509lM8762a, c5559t0, null, null, null, false, null, (InterfaceC21233l) obj3, c25613q4, 0, 505);
                c25613q2 = c25613q4;
                if (interfaceC12278y instanceof InterfaceC12278y.d) {
                    c25613q2.mo31810P(-702106937);
                    z11 = true;
                    C5852E1.m8326b(c5515b.mo8121a(1.0f, true), c25613q2, 0, 0);
                    c25613q2.m31917Y(false);
                } else {
                    z11 = true;
                    if (interfaceC12278y instanceof InterfaceC12278y.e) {
                        c25613q2.mo31810P(-701923014);
                        C19715H1.m26281a((i11 >> 6) & 112, c5515b.mo8121a(1.0f, true), interfaceC21222a, c25613q2);
                        c25613q2.m31917Y(false);
                    } else {
                        if (interfaceC12278y instanceof InterfaceC12278y.b) {
                            c25613q2.mo31810P(-701656290);
                            C19834r0.m26325a(c5515b.mo8121a(1.0f, true), null, c25613q2, 0, 2);
                            c25613q2.m31917Y(false);
                        } else if (interfaceC12278y instanceof InterfaceC12278y.a) {
                            c25613q2.mo31810P(-701454666);
                            interfaceC21222a2 = onRemoveFiltersClicked;
                            C19834r0.m26325a(c5515b.mo8121a(1.0f, true), interfaceC21222a2, c25613q2, (i11 >> 9) & 112, 0);
                            c25613q2.m31917Y(false);
                        } else {
                            interfaceC21222a2 = onRemoveFiltersClicked;
                            if (interfaceC12278y instanceof InterfaceC12278y.c) {
                                c25613q2.mo31810P(-701196901);
                                C6045f1.m8396b(c5515b.mo8121a(1.0f, true), ((InterfaceC12278y.c) interfaceC12278y).f44105a, null, c25613q2, C13449BR.showDescription);
                                c25613q2.m31917Y(false);
                            } else {
                                if (z12) {
                                    throw C2444A.m3845a(2055560290, c25613q2, false);
                                }
                                c25613q2.mo31810P(-700916568);
                                c25613q2.m31917Y(false);
                            }
                        }
                        c25613q2.m31917Y(z11);
                        list2 = list;
                        C25520F.m31681a(C5068n.f17223b.mo31680b(c20704wM2927m), C1853i.m3073c(-1319956551, z11, new C19736O1(list2), c25613q2), c25613q2, 56);
                        c25613q2.m31917Y(z11);
                        c25613q3 = c25613q2;
                        c25613q3 = c25613q2;
                        if (c19329c2 != null && c19329c != null) {
                            c25613q2.mo31810P(-1878970945);
                            objMo31795A = c25613q2.mo31795A();
                            if (objMo31795A == obj2) {
                                objMo31795A = new C19724K1(interfaceC25623t0, 0);
                                c25613q2.mo31830t(objMo31795A);
                            }
                            c25613q2.m31917Y(false);
                            InterfaceC4280i interfaceC4280iM16708j = C12960X0.m16708j(C5522D0.m8127a(aVar, (InterfaceC21233l) objMo31795A));
                            InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(c4276e, false);
                            int iHashCode3 = Long.hashCode(c25613q2.f88053T);
                            InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613q2.m31912T();
                            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM16708j, c25613q2);
                            c25613q2.mo31801G();
                            if (c25613q2.f88052S) {
                                c25613q2.mo31802H(aVar2);
                            } else {
                                c25613q2.mo31828r();
                            }
                            C25528H1.m31692c(interfaceC20508a0M8225d2, cVar, c25613q2);
                            C25528H1.m31692c(interfaceC25533J0M31912T3, eVar, c25613q2);
                            C2533x.m4044f(iHashCode3, c25613q2, bVar, c25613q2, c26255a);
                            C25528H1.m31692c(interfaceC4280iM6435c3, dVar, c25613q2);
                            C1771S.m2999d(((Boolean) interfaceC25516D1.getValue()).booleanValue(), null, C1824p0.m3042e(null, 3), C1824p0.m3043f(null, 3), null, C1853i.m3073c(-114869274, z11, new C19739P1(onLocationUpdated, dismissLocationTooltip, c19329c2, c19329c, interfaceC25623t0), c25613q2), c25613q2, 200064, 18);
                            c25613q2.m31917Y(z11);
                            c25613q3 = c25613q2;
                        }
                    }
                }
                interfaceC21222a2 = onRemoveFiltersClicked;
                c25613q2.m31917Y(z11);
                list2 = list;
                C25520F.m31681a(C5068n.f17223b.mo31680b(c20704wM2927m), C1853i.m3073c(-1319956551, z11, new C19736O1(list2), c25613q2), c25613q2, 56);
                c25613q2.m31917Y(z11);
                c25613q3 = c25613q2;
                c25613q3 = c25613q2;
                if (c19329c2 != null) {
                    c25613q2.mo31810P(-1878970945);
                    objMo31795A = c25613q2.mo31795A();
                    if (objMo31795A == obj2) {
                        objMo31795A = new C19724K1(interfaceC25623t0, 0);
                        c25613q2.mo31830t(objMo31795A);
                    }
                    c25613q2.m31917Y(false);
                    InterfaceC4280i interfaceC4280iM16708j2 = C12960X0.m16708j(C5522D0.m8127a(aVar, (InterfaceC21233l) objMo31795A));
                    InterfaceC20508a0 interfaceC20508a0M8225d3 = C5605l.m8225d(c4276e, false);
                    int iHashCode4 = Long.hashCode(c25613q2.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T4 = c25613q2.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c4 = C4279h.m6435c(interfaceC4280iM16708j2, c25613q2);
                    c25613q2.mo31801G();
                    if (c25613q2.f88052S) {
                        c25613q2.mo31802H(aVar2);
                    } else {
                        c25613q2.mo31828r();
                    }
                    C25528H1.m31692c(interfaceC20508a0M8225d3, cVar, c25613q2);
                    C25528H1.m31692c(interfaceC25533J0M31912T4, eVar, c25613q2);
                    C2533x.m4044f(iHashCode4, c25613q2, bVar, c25613q2, c26255a);
                    C25528H1.m31692c(interfaceC4280iM6435c4, dVar, c25613q2);
                    C1771S.m2999d(((Boolean) interfaceC25516D1.getValue()).booleanValue(), null, C1824p0.m3042e(null, 3), C1824p0.m3043f(null, 3), null, C1853i.m3073c(-114869274, z11, new C19739P1(onLocationUpdated, dismissLocationTooltip, c19329c2, c19329c, interfaceC25623t0), c25613q2), c25613q2, 200064, 18);
                    c25613q2.m31917Y(z11);
                    c25613q3 = c25613q2;
                }
            }
            obj2 = obj;
            i11 = i19;
            obj3 = new InterfaceC21233l() { // from class: k8.J1
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r10v2, types: [oi.a] */
                @Override // p803oi.InterfaceC21233l
                public final Object invoke(Object obj5) {
                    boolean z13;
                    char c10;
                    InterfaceC12278y.f fVar;
                    int i20;
                    InterfaceC6502E LazyColumn = (InterfaceC6502E) obj5;
                    C19981l.m26525g(LazyColumn, "$this$LazyColumn");
                    List list3 = null;
                    char c11 = 3;
                    InterfaceC6502E.m8744f(LazyColumn, null, C19827p.f64085a, 3);
                    boolean z14 = true;
                    InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(-1610614985, new C19733N1(onDatesUpdated, onGenresUpdated, c19329c, c19361x, genreFilterState, mediaEntityArr, showDateBottomSheetState, showGenresBottomSheet, dismissGenresBottomSheet, onShowLocationPicker, interfaceC25623t1), true), 3);
                    InterfaceC12278y interfaceC12278y2 = shelvesUiState;
                    if (interfaceC12278y2 instanceof InterfaceC12278y.f) {
                        InterfaceC12278y.f fVar2 = (InterfaceC12278y.f) interfaceC12278y2;
                        final int i21 = 0;
                        for (Object obj6 : fVar2.f44109b) {
                            int i22 = i21 + 1;
                            if (i21 < 0) {
                                C10076o.m14396z();
                                throw null;
                            }
                            Pair pair = (Pair) obj6;
                            String str = (String) pair.getFirst();
                            Relationship relationship = (Relationship) pair.getSecond();
                            MediaEntity[] entities = relationship.getEntities();
                            List listM14379m0 = entities != null ? C10075n.m14379m0(entities) : list3;
                            String href = relationship.getHref();
                            String str2 = str + "_separator_" + i21;
                            List list4 = listM14379m0;
                            if (list4 == null || list4.isEmpty()) {
                                z13 = z14;
                                c10 = c11;
                                fVar = fVar2;
                            } else {
                                boolean zM26521c = C19981l.m26521c(str, "favorite-artists-concerts");
                                InterfaceC21237p interfaceC21237p = onHeaderClicked;
                                final InterfaceC21238q interfaceC21238q = onLockupClicked;
                                InterfaceC21238q interfaceC21238q2 = onLockupLongClicked;
                                if (zM26521c || C19981l.m26521c(str, "popular-concerts")) {
                                    fVar = fVar2;
                                    i20 = i21;
                                    z13 = z14;
                                    String strM2299c = C1365k.m2299c(new StringBuilder(), fVar.f44108a, "-", str);
                                    C19744R1 c19744r1 = new C19744R1(relationship, listM14379m0, i20, str2, href, interfaceC21237p, str, interfaceC21238q, interfaceC21238q2);
                                    str2 = str2;
                                    InterfaceC6502E.m8744f(LazyColumn, strM2299c, new C1852h(-1131955172, c19744r1, z13), 2);
                                } else {
                                    InterfaceC4280i.a aVar3 = InterfaceC4280i.a.f14547a;
                                    float f11 = f10;
                                    InterfaceC12278y.f fVar3 = fVar2;
                                    InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(aVar3, f11, 0.0f, 2);
                                    InterfaceC4280i interfaceC4280iM8150h2 = C5550O0.m8150h(aVar3, f11, 0.0f, 2);
                                    String title = relationship.getTitle();
                                    Object c9891l = (href == null || href.length() == 0) ? list3 : new C9891l(interfaceC21237p, str, href, 1);
                                    z13 = z14;
                                    fVar = fVar3;
                                    i20 = i21;
                                    C5944R3.m8358a(LazyColumn, interfaceC4280iM8150h, interfaceC4280iM8150h2, title, listM14379m0, str2, null, 0, 0.0f, c9891l, new InterfaceC21238q() { // from class: k8.M1
                                        @Override // p803oi.InterfaceC21238q
                                        public final Object invoke(Object obj7, Object obj8, Object obj9) {
                                            Integer num = (Integer) obj7;
                                            num.intValue();
                                            List entitiesInShelf = (List) obj8;
                                            ClickEvent.ClickTargetType targetType = (ClickEvent.ClickTargetType) obj9;
                                            C19981l.m26525g(entitiesInShelf, "entitiesInShelf");
                                            C19981l.m26525g(targetType, "targetType");
                                            Bundle bundle = new Bundle();
                                            bundle.putInt("KEY_SHELF_INDEX", i21);
                                            bundle.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", targetType.ordinal());
                                            interfaceC21238q.invoke(num, entitiesInShelf, bundle);
                                            return Unit.f64582a;
                                        }
                                    }, new C9702n0(interfaceC21238q2), C13449BR.useBigFont);
                                }
                                c10 = 3;
                                InterfaceC6502E.m8744f(LazyColumn, null, C19827p.f64086b, 3);
                                C3932d c3932d = f27290a;
                                if (c3932d != null) {
                                    C5054I.m7347c(str2, i20, "shelf", 0, null, relationship.getTitle(), null, null, false, null, c3932d, null, null, 7128);
                                }
                            }
                            z14 = z13;
                            fVar2 = fVar;
                            i21 = i22;
                            list3 = null;
                            c11 = c10;
                        }
                    }
                    return Unit.f64582a;
                }
            };
            interfaceC12278y = shelvesUiState;
            interfaceC21222a = onShowLocationPicker;
            interfaceC25623t0 = interfaceC25623t1;
            C25613q c25613q5 = c25613qMo31819i;
            c25613q5.mo31830t(obj3);
            c25613q = c25613q5;
            c25613q.m31917Y(false);
            C25613q c25613q6 = c25613q;
            C6517c.m8768a(null, c6509lM8762a, c5559t0, null, null, null, false, null, (InterfaceC21233l) obj3, c25613q6, 0, 505);
            c25613q2 = c25613q6;
            if (interfaceC12278y instanceof InterfaceC12278y.d) {
                c25613q2.mo31810P(-702106937);
                z11 = true;
                C5852E1.m8326b(c5515b.mo8121a(1.0f, true), c25613q2, 0, 0);
                c25613q2.m31917Y(false);
            } else {
                z11 = true;
                if (interfaceC12278y instanceof InterfaceC12278y.e) {
                    c25613q2.mo31810P(-701923014);
                    C19715H1.m26281a((i11 >> 6) & 112, c5515b.mo8121a(1.0f, true), interfaceC21222a, c25613q2);
                    c25613q2.m31917Y(false);
                } else {
                    if (interfaceC12278y instanceof InterfaceC12278y.b) {
                        c25613q2.mo31810P(-701656290);
                        C19834r0.m26325a(c5515b.mo8121a(1.0f, true), null, c25613q2, 0, 2);
                        c25613q2.m31917Y(false);
                    } else if (interfaceC12278y instanceof InterfaceC12278y.a) {
                        c25613q2.mo31810P(-701454666);
                        interfaceC21222a2 = onRemoveFiltersClicked;
                        C19834r0.m26325a(c5515b.mo8121a(1.0f, true), interfaceC21222a2, c25613q2, (i11 >> 9) & 112, 0);
                        c25613q2.m31917Y(false);
                    } else {
                        interfaceC21222a2 = onRemoveFiltersClicked;
                        if (interfaceC12278y instanceof InterfaceC12278y.c) {
                            c25613q2.mo31810P(-701196901);
                            C6045f1.m8396b(c5515b.mo8121a(1.0f, true), ((InterfaceC12278y.c) interfaceC12278y).f44105a, null, c25613q2, C13449BR.showDescription);
                            c25613q2.m31917Y(false);
                        } else {
                            if (z12) {
                                throw C2444A.m3845a(2055560290, c25613q2, false);
                            }
                            c25613q2.mo31810P(-700916568);
                            c25613q2.m31917Y(false);
                        }
                    }
                    c25613q2.m31917Y(z11);
                    list2 = list;
                    C25520F.m31681a(C5068n.f17223b.mo31680b(c20704wM2927m), C1853i.m3073c(-1319956551, z11, new C19736O1(list2), c25613q2), c25613q2, 56);
                    c25613q2.m31917Y(z11);
                    c25613q3 = c25613q2;
                    c25613q3 = c25613q2;
                    if (c19329c2 != null) {
                        c25613q2.mo31810P(-1878970945);
                        objMo31795A = c25613q2.mo31795A();
                        if (objMo31795A == obj2) {
                            objMo31795A = new C19724K1(interfaceC25623t0, 0);
                            c25613q2.mo31830t(objMo31795A);
                        }
                        c25613q2.m31917Y(false);
                        InterfaceC4280i interfaceC4280iM16708j3 = C12960X0.m16708j(C5522D0.m8127a(aVar, (InterfaceC21233l) objMo31795A));
                        InterfaceC20508a0 interfaceC20508a0M8225d4 = C5605l.m8225d(c4276e, false);
                        int iHashCode5 = Long.hashCode(c25613q2.f88053T);
                        InterfaceC25533J0 interfaceC25533J0M31912T5 = c25613q2.m31912T();
                        InterfaceC4280i interfaceC4280iM6435c5 = C4279h.m6435c(interfaceC4280iM16708j3, c25613q2);
                        c25613q2.mo31801G();
                        if (c25613q2.f88052S) {
                            c25613q2.mo31802H(aVar2);
                        } else {
                            c25613q2.mo31828r();
                        }
                        C25528H1.m31692c(interfaceC20508a0M8225d4, cVar, c25613q2);
                        C25528H1.m31692c(interfaceC25533J0M31912T5, eVar, c25613q2);
                        C2533x.m4044f(iHashCode5, c25613q2, bVar, c25613q2, c26255a);
                        C25528H1.m31692c(interfaceC4280iM6435c5, dVar, c25613q2);
                        C1771S.m2999d(((Boolean) interfaceC25516D1.getValue()).booleanValue(), null, C1824p0.m3042e(null, 3), C1824p0.m3043f(null, 3), null, C1853i.m3073c(-114869274, z11, new C19739P1(onLocationUpdated, dismissLocationTooltip, c19329c2, c19329c, interfaceC25623t0), c25613q2), c25613q2, 200064, 18);
                        c25613q2.m31917Y(z11);
                        c25613q3 = c25613q2;
                    }
                }
            }
            interfaceC21222a2 = onRemoveFiltersClicked;
            c25613q2.m31917Y(z11);
            list2 = list;
            C25520F.m31681a(C5068n.f17223b.mo31680b(c20704wM2927m), C1853i.m3073c(-1319956551, z11, new C19736O1(list2), c25613q2), c25613q2, 56);
            c25613q2.m31917Y(z11);
            c25613q3 = c25613q2;
            c25613q3 = c25613q2;
            if (c19329c2 != null) {
                c25613q2.mo31810P(-1878970945);
                objMo31795A = c25613q2.mo31795A();
                if (objMo31795A == obj2) {
                    objMo31795A = new C19724K1(interfaceC25623t0, 0);
                    c25613q2.mo31830t(objMo31795A);
                }
                c25613q2.m31917Y(false);
                InterfaceC4280i interfaceC4280iM16708j4 = C12960X0.m16708j(C5522D0.m8127a(aVar, (InterfaceC21233l) objMo31795A));
                InterfaceC20508a0 interfaceC20508a0M8225d5 = C5605l.m8225d(c4276e, false);
                int iHashCode6 = Long.hashCode(c25613q2.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T6 = c25613q2.m31912T();
                InterfaceC4280i interfaceC4280iM6435c6 = C4279h.m6435c(interfaceC4280iM16708j4, c25613q2);
                c25613q2.mo31801G();
                if (c25613q2.f88052S) {
                    c25613q2.mo31802H(aVar2);
                } else {
                    c25613q2.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d5, cVar, c25613q2);
                C25528H1.m31692c(interfaceC25533J0M31912T6, eVar, c25613q2);
                C2533x.m4044f(iHashCode6, c25613q2, bVar, c25613q2, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c6, dVar, c25613q2);
                C1771S.m2999d(((Boolean) interfaceC25516D1.getValue()).booleanValue(), null, C1824p0.m3042e(null, 3), C1824p0.m3043f(null, 3), null, C1853i.m3073c(-114869274, z11, new C19739P1(onLocationUpdated, dismissLocationTooltip, c19329c2, c19329c, interfaceC25623t0), c25613q2), c25613q2, 200064, 18);
                c25613q2.m31917Y(z11);
                c25613q3 = c25613q2;
            }
        }
        C25550S0 c25550s0M31919a0 = c25613q3.m31919a0();
        if (c25550s0M31919a0 != null) {
            final InterfaceC21222a interfaceC21222a3 = interfaceC21222a2;
            final List list3 = list2;
            final InterfaceC12278y interfaceC12278y2 = interfaceC12278y;
            c25550s0M31919a0.f87827d = new InterfaceC21237p(onDatesUpdated, onGenresUpdated, c19329c, c19361x, genreFilterState, onHeaderClicked, onLockupClicked, onLockupLongClicked, mediaEntityArr, showDateBottomSheetState, showGenresBottomSheet, dismissGenresBottomSheet, interfaceC21222a, interfaceC21222a3, onLocationUpdated, c19329c2, dismissLocationTooltip, list3, i10) { // from class: k8.L1

                /* JADX INFO: renamed from: H */
                public final /* synthetic */ InterfaceC21222a f63658H;

                /* JADX INFO: renamed from: L */
                public final /* synthetic */ InterfaceC21222a f63659L;

                /* JADX INFO: renamed from: M */
                public final /* synthetic */ InterfaceC21233l f63660M;

                /* JADX INFO: renamed from: Q */
                public final /* synthetic */ C19329C f63661Q;

                /* JADX INFO: renamed from: T */
                public final /* synthetic */ InterfaceC21233l f63662T;

                /* JADX INFO: renamed from: U */
                public final /* synthetic */ List f63663U;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC21233l f63665b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC21233l f63666c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ C19329C f63667d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ C19361x f63668e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ Set f63669f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ InterfaceC21237p f63670g;

                /* JADX INFO: renamed from: h */
                public final /* synthetic */ InterfaceC21238q f63671h;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ InterfaceC21238q f63672j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ MediaEntity[] f63673k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ InterfaceC25623t0 f63674l;

                /* JADX INFO: renamed from: x */
                public final /* synthetic */ InterfaceC21222a f63675x;

                /* JADX INFO: renamed from: y */
                public final /* synthetic */ InterfaceC21222a f63676y;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj5, Object obj6) {
                    ((Integer) obj6).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    InterfaceC21233l interfaceC21233l = this.f63662T;
                    List list4 = this.f63663U;
                    C19747S1.m26287a(this.f63664a, this.f63665b, this.f63666c, this.f63667d, this.f63668e, this.f63669f, this.f63670g, this.f63671h, this.f63672j, this.f63673k, this.f63674l, this.f63675x, this.f63676y, this.f63658H, this.f63659L, this.f63660M, this.f63661Q, interfaceC21233l, list4, (InterfaceC25604n) obj5, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
