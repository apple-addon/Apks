package p731k8;

import com.apple.android.music.concerts.ConcertHubLocationPickerFragment;
import com.apple.android.music.concerts.InterfaceC12279z;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p195J3.C2444A;
import p282N8.InterfaceC3945q;
import p389Sb.C5833B3;
import p389Sb.C6045f1;
import p389Sb.C6097m2;
import p418U.C6509L;
import p418U.C6517c;
import p418U.InterfaceC6502E;
import p437V.C6954z;
import p710j8.C19329C;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k8.U0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19752U0 {
    /* JADX WARN: Code duplicated, block: B:146:0x024c  */
    /* JADX WARN: Code duplicated, block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final void m26288a(final C6509L listState, final String str, final InterfaceC12279z searchResultUiState, final C19329C c19329c, final C5833B3 recentLocationsState, final C19329C c19329c2, final InterfaceC21233l onUpdateSelection, final ConcertHubLocationPickerFragment.C12211c c12211c, final ConcertHubLocationPickerFragment.C12212d c12212d, final float f10, final InterfaceC3945q metricProvider, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C19329C c19329c3;
        C19329C c19329c4;
        boolean z10;
        C25613q c25613q;
        boolean z11;
        C25550S0 c25550s0M31919a0;
        C19981l.m26525g(listState, "listState");
        C19981l.m26525g(searchResultUiState, "searchResultUiState");
        C19981l.m26525g(recentLocationsState, "recentLocationsState");
        C19981l.m26525g(onUpdateSelection, "onUpdateSelection");
        C19981l.m26525g(metricProvider, "metricProvider");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-268093853);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(listState) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(str) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31809O(searchResultUiState) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            c19329c3 = c19329c;
            i11 |= c25613qMo31819i.mo31809O(c19329c3) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        } else {
            c19329c3 = c19329c;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31809O(recentLocationsState) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            c19329c4 = c19329c2;
            i11 |= c25613qMo31819i.mo31809O(c19329c4) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        } else {
            c19329c4 = c19329c2;
        }
        if ((i10 & 1572864) == 0) {
            i11 |= c25613qMo31819i.mo31797C(onUpdateSelection) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c12211c) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c12212d) ? 67108864 : 33554432;
        }
        if ((i10 & C16311C.ENCODING_PCM_32BIT) == 0) {
            i11 |= c25613qMo31819i.mo31814d(f10) ? 536870912 : 268435456;
        }
        char c10 = c25613qMo31819i.mo31797C(metricProvider) ? (char) 4 : (char) 2;
        if ((i11 & 306783379) != 306783378 || (c10 & 3) != 2 || !c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31810P(1689864577);
            boolean zMo31797C = ((3670016 & i11) == 1048576) | c25613qMo31819i.mo31797C(metricProvider);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31797C || objMo31795A == c26305a) {
                objMo31795A = new C6954z(onUpdateSelection, 4, metricProvider);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            final InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            if (str == null || str.length() == 0) {
                c25613qMo31819i.mo31810P(846558401);
                c25613qMo31819i.mo31810P(1689878268);
                int i12 = i11;
                boolean zMo31809O = ((i11 & 7168) == 2048) | ((458752 & i11) == 131072) | c25613qMo31819i.mo31809O(interfaceC21233l) | ((i12 & 29360128) == 8388608) | ((i12 & 57344) == 16384) | ((i12 & 234881024) == 67108864) | c25613qMo31819i.mo31797C(metricProvider) | ((i12 & 1879048192) == 536870912);
                Object objMo31795A2 = c25613qMo31819i.mo31795A();
                if (zMo31809O || objMo31795A2 == c26305a) {
                    final C19329C c19329c5 = c19329c3;
                    final C19329C c19329c6 = c19329c4;
                    z10 = false;
                    InterfaceC21233l interfaceC21233l2 = new InterfaceC21233l() { // from class: k8.Q0
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj) {
                            InterfaceC6502E LazyColumn = (InterfaceC6502E) obj;
                            C19981l.m26525g(LazyColumn, "$this$LazyColumn");
                            C19329C c19329c7 = c19329c6;
                            if (c19329c7 != null) {
                                InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(467064942, new C6097m2(c19329c7, 1), true), 3);
                            }
                            ConcertHubLocationPickerFragment.C12211c c12211c2 = c12211c;
                            InterfaceC21233l interfaceC21233l3 = interfaceC21233l;
                            InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(-2095921581, new C19746S0(c12211c2, c19329c5, interfaceC21233l3), true), 3);
                            InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(422305098, new C19749T0(recentLocationsState, interfaceC21233l3, c12212d, metricProvider, f10), true), 3);
                            return Unit.f64582a;
                        }
                    };
                    c25613qMo31819i.mo31830t(interfaceC21233l2);
                    objMo31795A2 = interfaceC21233l2;
                } else {
                    z10 = false;
                }
                c25613qMo31819i.m31917Y(z10);
                c25613q = c25613qMo31819i;
                C6517c.m8768a(null, listState, null, null, null, null, false, null, (InterfaceC21233l) objMo31795A2, c25613q, (i12 << 3) & 112, 509);
                c25613q.m31917Y(z10);
            } else {
                c25613qMo31819i.mo31810P(847823325);
                if (searchResultUiState instanceof InterfaceC12279z.c) {
                    c25613qMo31819i.mo31810P(847898252);
                    C19844u1.m26328a(interfaceC21233l, ((InterfaceC12279z.c) searchResultUiState).f44111a, c25613qMo31819i, 6);
                    z11 = false;
                    c25613qMo31819i.m31917Y(false);
                } else {
                    z11 = false;
                    if (searchResultUiState instanceof InterfaceC12279z.b) {
                        c25613qMo31819i.mo31810P(848193403);
                        C6045f1.m8398d(null, null, c25613qMo31819i, 0, 2);
                        c25613qMo31819i.m31917Y(false);
                    } else {
                        if (!(searchResultUiState instanceof InterfaceC12279z.a)) {
                            throw C2444A.m3845a(1689917429, c25613qMo31819i, false);
                        }
                        c25613qMo31819i.mo31810P(848320627);
                        C19767Z0.m26298a(i11 & 112, null, str, c25613qMo31819i);
                        c25613qMo31819i.m31917Y(false);
                    }
                }
                c25613qMo31819i.m31917Y(z11);
            }
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: k8.R0
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        ConcertHubLocationPickerFragment.C12211c c12211c2 = c12211c;
                        ConcertHubLocationPickerFragment.C12212d c12212d2 = c12212d;
                        float f11 = f10;
                        InterfaceC3945q interfaceC3945q = metricProvider;
                        C19752U0.m26288a(listState, str, searchResultUiState, c19329c, recentLocationsState, c19329c2, onUpdateSelection, c12211c2, c12212d2, f11, interfaceC3945q, (InterfaceC25604n) obj, iM16738m);
                        return Unit.f64582a;
                    }
                };
            }
        }
        c25613qMo31819i.mo31803I();
        c25613q = c25613qMo31819i;
        c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: k8.R0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    ConcertHubLocationPickerFragment.C12211c c12211c2 = c12211c;
                    ConcertHubLocationPickerFragment.C12212d c12212d2 = c12212d;
                    float f11 = f10;
                    InterfaceC3945q interfaceC3945q = metricProvider;
                    C19752U0.m26288a(listState, str, searchResultUiState, c19329c, recentLocationsState, c19329c2, onUpdateSelection, c12211c2, c12212d2, f11, interfaceC3945q, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
