package p221k8;

import H0.h;
import J3.A;
import N8.q;
import Sb.B3;
import Sb.C2189f1;
import Sb.C2239m2;
import U.C2403c;
import U.E;
import U.L;
import V.C2534z;
import com.apple.android.music.concerts.ConcertHubLocationPickerFragment;
import com.apple.android.music.concerts.z;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p200j8.C;
import p308oi.l;
import p308oi.p;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class U0 {
    /* JADX WARN: Code duplicated, block: B:146:0x024c  */
    /* JADX WARN: Code duplicated, block: B:148:? A[RETURN, SYNTHETIC] */
    public static final void a(final L listState, final String str, final z searchResultUiState, final C c10, final B3 recentLocationsState, final C c11, final l onUpdateSelection, final ConcertHubLocationPickerFragment.c cVar, final ConcertHubLocationPickerFragment.d dVar, final float f10, final q metricProvider, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C c12;
        C c13;
        boolean z10;
        C6994q c6994q;
        boolean z11;
        S0 s0A0;
        kotlin.jvm.internal.l.g(listState, "listState");
        kotlin.jvm.internal.l.g(searchResultUiState, "searchResultUiState");
        kotlin.jvm.internal.l.g(recentLocationsState, "recentLocationsState");
        kotlin.jvm.internal.l.g(onUpdateSelection, "onUpdateSelection");
        kotlin.jvm.internal.l.g(metricProvider, "metricProvider");
        C6994q c6994qI = interfaceC6988n.i(-268093853);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(listState) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(str) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.O(searchResultUiState) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            c12 = c10;
            i11 |= c6994qI.O(c12) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        } else {
            c12 = c10;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.O(recentLocationsState) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            c13 = c11;
            i11 |= c6994qI.O(c13) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        } else {
            c13 = c11;
        }
        if ((i10 & 1572864) == 0) {
            i11 |= c6994qI.C(onUpdateSelection) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i11 |= c6994qI.C(cVar) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i11 |= c6994qI.C(dVar) ? 67108864 : 33554432;
        }
        if ((i10 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) == 0) {
            i11 |= c6994qI.d(f10) ? 536870912 : 268435456;
        }
        char c14 = c6994qI.C(metricProvider) ? (char) 4 : (char) 2;
        if ((i11 & 306783379) != 306783378 || (c14 & 3) != 2 || !c6994qI.j()) {
            c6994qI.P(1689864577);
            boolean zC = ((3670016 & i11) == 1048576) | c6994qI.C(metricProvider);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zC || objA == c0912a) {
                objA = new C2534z(onUpdateSelection, 4, metricProvider);
                c6994qI.t(objA);
            }
            final l lVar = (l) objA;
            c6994qI.Y(false);
            if (str == null || str.length() == 0) {
                c6994qI.P(846558401);
                c6994qI.P(1689878268);
                int i12 = i11;
                boolean zO = ((i11 & 7168) == 2048) | ((458752 & i11) == 131072) | c6994qI.O(lVar) | ((i12 & 29360128) == 8388608) | ((i12 & 57344) == 16384) | ((i12 & 234881024) == 67108864) | c6994qI.C(metricProvider) | ((i12 & 1879048192) == 536870912);
                Object objA2 = c6994qI.A();
                if (zO || objA2 == c0912a) {
                    final C c15 = c12;
                    final C c16 = c13;
                    z10 = false;
                    l lVar2 = new l() { // from class: k8.Q0
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            E LazyColumn = (E) obj;
                            kotlin.jvm.internal.l.g(LazyColumn, "$this$LazyColumn");
                            C c17 = c16;
                            if (c17 != null) {
                                E.f(LazyColumn, null, new h(467064942, new C2239m2(c17, 1), true), 3);
                            }
                            ConcertHubLocationPickerFragment.c cVar2 = cVar;
                            l lVar3 = lVar;
                            E.f(LazyColumn, null, new h(-2095921581, new S0(cVar2, c15, lVar3), true), 3);
                            E.f(LazyColumn, null, new h(422305098, new T0(recentLocationsState, lVar3, dVar, metricProvider, f10), true), 3);
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(lVar2);
                    objA2 = lVar2;
                } else {
                    z10 = false;
                }
                c6994qI.Y(z10);
                c6994q = c6994qI;
                C2403c.a(null, listState, null, null, null, null, false, null, (l) objA2, c6994q, (i12 << 3) & 112, 509);
                c6994q.Y(z10);
            } else {
                c6994qI.P(847823325);
                if (searchResultUiState instanceof z.c) {
                    c6994qI.P(847898252);
                    C5231u1.a(lVar, ((z.c) searchResultUiState).f42903a, c6994qI, 6);
                    z11 = false;
                    c6994qI.Y(false);
                } else {
                    z11 = false;
                    if (searchResultUiState instanceof z.b) {
                        c6994qI.P(848193403);
                        C2189f1.d(null, null, c6994qI, 0, 2);
                        c6994qI.Y(false);
                    } else {
                        if (!(searchResultUiState instanceof z.a)) {
                            throw A.a(1689917429, c6994qI, false);
                        }
                        c6994qI.P(848320627);
                        Z0.a(i11 & 112, null, str, c6994qI);
                        c6994qI.Y(false);
                    }
                }
                c6994qI.Y(z11);
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: k8.R0
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i10 | 1);
                        ConcertHubLocationPickerFragment.c cVar2 = cVar;
                        ConcertHubLocationPickerFragment.d dVar2 = dVar;
                        float f11 = f10;
                        q qVar = metricProvider;
                        U0.a(listState, str, searchResultUiState, c10, recentLocationsState, c11, onUpdateSelection, cVar2, dVar2, f11, qVar, (InterfaceC6988n) obj, iM);
                        return Unit.f62964a;
                    }
                };
            }
        }
        c6994qI.I();
        c6994q = c6994qI;
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: k8.R0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    ConcertHubLocationPickerFragment.c cVar2 = cVar;
                    ConcertHubLocationPickerFragment.d dVar2 = dVar;
                    float f11 = f10;
                    q qVar = metricProvider;
                    U0.a(listState, str, searchResultUiState, c10, recentLocationsState, c11, onUpdateSelection, cVar2, dVar2, f11, qVar, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
