package com.apple.android.music.p586ui.modal;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p151H0.C1853i;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5559T0;
import p539a0.C8365h;
import p568bc.C9916a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p920w0.C23864A;
import p920w0.C23958N2;
import p920w0.C24154n4;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.x0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15475x0 {
    /* JADX WARN: Code duplicated, block: B:100:0x0150  */
    /* JADX WARN: Code duplicated, block: B:104:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:72:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:73:0x00df  */
    /* JADX WARN: Code duplicated, block: B:81:0x0102  */
    /* JADX WARN: Code duplicated, block: B:83:0x010c  */
    /* JADX WARN: Code duplicated, block: B:90:0x0126 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0128  */
    /* JADX WARN: Code duplicated, block: B:92:0x012b  */
    /* JADX WARN: Code duplicated, block: B:95:0x0130  */
    /* JADX WARN: Code duplicated, block: B:96:0x0139  */
    /* JADX WARN: Code duplicated, block: B:99:0x0149  */
    /* JADX INFO: renamed from: a */
    public static final void m19265a(InterfaceC4280i interfaceC4280i, final C5559T0 c5559t0, final float f10, long j10, long j11, float f11, final C24154n4 sheetState, final InterfaceC21222a onDismissRequest, InterfaceC21233l interfaceC21233l, final InterfaceC21233l onDisplayItems, final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        InterfaceC4280i interfaceC4280i2;
        int i12;
        long j12;
        InterfaceC21233l interfaceC21233l2;
        InterfaceC4280i interfaceC4280i3;
        long jM30259b;
        long j13;
        int i13;
        float f12;
        InterfaceC21233l interfaceC21233l3;
        long j14;
        int i14;
        C25613q c25613q;
        final long j15;
        final InterfaceC4280i interfaceC4280i4;
        final long j16;
        final InterfaceC21233l interfaceC21233l4;
        final float f13;
        C25550S0 c25550s0M31919a0;
        int i15;
        C19981l.m26525g(sheetState, "sheetState");
        C19981l.m26525g(onDismissRequest, "onDismissRequest");
        C19981l.m26525g(onDisplayItems, "onDisplayItems");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1273608181);
        int i16 = i11 & 1;
        if (i16 != 0) {
            i12 = i10 | 6;
            interfaceC4280i2 = interfaceC4280i;
        } else if ((i10 & 6) == 0) {
            interfaceC4280i2 = interfaceC4280i;
            i12 = (c25613qMo31819i.mo31809O(interfaceC4280i2) ? 4 : 2) | i10;
        } else {
            interfaceC4280i2 = interfaceC4280i;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31809O(c5559t0) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31814d(f10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            if ((i11 & 8) == 0) {
                j12 = j10;
                int i17 = c25613qMo31819i.mo31816f(j12) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
                i12 |= i17;
            } else {
                j12 = j10;
            }
            i12 |= i17;
        } else {
            j12 = j10;
        }
        if ((i10 & 24576) == 0) {
            i12 |= C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        int i18 = i12 | 196608;
        if ((1572864 & i10) == 0) {
            i18 |= c25613qMo31819i.mo31809O(sheetState) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i18 |= c25613qMo31819i.mo31797C(onDismissRequest) ? 8388608 : 4194304;
        }
        int i19 = 256 & i11;
        if (i19 == 0) {
            if ((100663296 & i10) == 0) {
                interfaceC21233l2 = interfaceC21233l;
                i18 |= c25613qMo31819i.mo31797C(interfaceC21233l2) ? 67108864 : 33554432;
            }
            if ((i10 & C16311C.ENCODING_PCM_32BIT) == 0) {
                if (c25613qMo31819i.mo31797C(onDisplayItems)) {
                    i15 = 536870912;
                } else {
                    i15 = 268435456;
                }
                i18 |= i15;
            }
            if ((i18 & 306783379) == 306783378 || !c25613qMo31819i.mo31820j()) {
                c25613qMo31819i.m31941z0();
                if ((i10 & 1) != 0 || c25613qMo31819i.m31925g0()) {
                    if (i16 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if ((i11 & 8) != 0) {
                        C23864A c23864a = C23864A.f79700a;
                        jM30259b = C23864A.m30259b(c25613qMo31819i);
                        i18 &= -7169;
                    } else {
                        jM30259b = j12;
                    }
                    j13 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36207q;
                    i13 = i18 & (-57345);
                    f12 = C15375H.f52055c;
                    if (i19 != 0) {
                        interfaceC21233l3 = null;
                        i14 = i13;
                        j14 = j13;
                        j12 = jM30259b;
                    } else {
                        interfaceC21233l3 = interfaceC21233l2;
                        j14 = j13;
                        j12 = jM30259b;
                        i14 = i13;
                    }
                } else {
                    c25613qMo31819i.mo31803I();
                    if ((i11 & 8) != 0) {
                        i18 &= -7169;
                    }
                    j14 = j11;
                    f12 = f11;
                    interfaceC21233l3 = interfaceC21233l2;
                    i14 = i18 & (-57345);
                    interfaceC4280i3 = interfaceC4280i2;
                }
                c25613qMo31819i.m31918Z();
                c25613q = c25613qMo31819i;
                long j17 = j12;
                j15 = j14;
                interfaceC4280i4 = interfaceC4280i3;
                C23958N2.m30303a(onDismissRequest, interfaceC4280i4, sheetState, 0.0f, false, C8365h.m10885b(f12, f12, 0.0f, 0.0f, 12), j15, 0L, 0.0f, j17, C15393Q.f52136a, null, null, C1853i.m3073c(1721724371, true, new C15473w0(c1852h, f10, c5559t0, interfaceC21233l3, onDisplayItems), c25613qMo31819i), c25613q, ((i14 >> 21) & 14) | ((i14 << 3) & 112) | ((i14 >> 12) & 896) | ((i14 << 18) & 1879048192), 3078, 6552);
                j16 = j17;
                interfaceC21233l4 = interfaceC21233l3;
                f13 = f12;
            } else {
                c25613qMo31819i.mo31803I();
                j15 = j11;
                f13 = f11;
                interfaceC4280i4 = interfaceC4280i2;
                c25613q = c25613qMo31819i;
                interfaceC21233l4 = interfaceC21233l2;
                j16 = j12;
            }
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.android.music.ui.modal.v0
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        C5559T0 c5559t1 = c5559t0;
                        C1852h c1852h2 = c1852h;
                        int i20 = i11;
                        C15475x0.m19265a(interfaceC4280i4, c5559t1, f10, j16, j15, f13, sheetState, onDismissRequest, interfaceC21233l4, onDisplayItems, c1852h2, (InterfaceC25604n) obj, iM16738m, i20);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i18 |= 100663296;
        interfaceC21233l2 = interfaceC21233l;
        if ((i10 & C16311C.ENCODING_PCM_32BIT) == 0) {
            if (c25613qMo31819i.mo31797C(onDisplayItems)) {
                i15 = 536870912;
            } else {
                i15 = 268435456;
            }
            i18 |= i15;
        }
        if ((i18 & 306783379) == 306783378) {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0) {
                if (i16 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if ((i11 & 8) != 0) {
                    C23864A c23864a2 = C23864A.f79700a;
                    jM30259b = C23864A.m30259b(c25613qMo31819i);
                    i18 &= -7169;
                } else {
                    jM30259b = j12;
                }
                j13 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36207q;
                i13 = i18 & (-57345);
                f12 = C15375H.f52055c;
                if (i19 != 0) {
                    interfaceC21233l3 = null;
                    i14 = i13;
                    j14 = j13;
                    j12 = jM30259b;
                } else {
                    interfaceC21233l3 = interfaceC21233l2;
                    j14 = j13;
                    j12 = jM30259b;
                    i14 = i13;
                }
            } else {
                if (i16 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if ((i11 & 8) != 0) {
                    C23864A c23864a3 = C23864A.f79700a;
                    jM30259b = C23864A.m30259b(c25613qMo31819i);
                    i18 &= -7169;
                } else {
                    jM30259b = j12;
                }
                j13 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36207q;
                i13 = i18 & (-57345);
                f12 = C15375H.f52055c;
                if (i19 != 0) {
                    interfaceC21233l3 = null;
                    i14 = i13;
                    j14 = j13;
                    j12 = jM30259b;
                } else {
                    interfaceC21233l3 = interfaceC21233l2;
                    j14 = j13;
                    j12 = jM30259b;
                    i14 = i13;
                }
            }
            c25613qMo31819i.m31918Z();
            c25613q = c25613qMo31819i;
            long j18 = j12;
            j15 = j14;
            interfaceC4280i4 = interfaceC4280i3;
            C23958N2.m30303a(onDismissRequest, interfaceC4280i4, sheetState, 0.0f, false, C8365h.m10885b(f12, f12, 0.0f, 0.0f, 12), j15, 0L, 0.0f, j18, C15393Q.f52136a, null, null, C1853i.m3073c(1721724371, true, new C15473w0(c1852h, f10, c5559t0, interfaceC21233l3, onDisplayItems), c25613qMo31819i), c25613q, ((i14 >> 21) & 14) | ((i14 << 3) & 112) | ((i14 >> 12) & 896) | ((i14 << 18) & 1879048192), 3078, 6552);
            j16 = j18;
            interfaceC21233l4 = interfaceC21233l3;
            f13 = f12;
        } else {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0) {
                if (i16 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if ((i11 & 8) != 0) {
                    C23864A c23864a4 = C23864A.f79700a;
                    jM30259b = C23864A.m30259b(c25613qMo31819i);
                    i18 &= -7169;
                } else {
                    jM30259b = j12;
                }
                j13 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36207q;
                i13 = i18 & (-57345);
                f12 = C15375H.f52055c;
                if (i19 != 0) {
                    interfaceC21233l3 = null;
                    i14 = i13;
                    j14 = j13;
                    j12 = jM30259b;
                } else {
                    interfaceC21233l3 = interfaceC21233l2;
                    j14 = j13;
                    j12 = jM30259b;
                    i14 = i13;
                }
            } else {
                if (i16 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if ((i11 & 8) != 0) {
                    C23864A c23864a5 = C23864A.f79700a;
                    jM30259b = C23864A.m30259b(c25613qMo31819i);
                    i18 &= -7169;
                } else {
                    jM30259b = j12;
                }
                j13 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36207q;
                i13 = i18 & (-57345);
                f12 = C15375H.f52055c;
                if (i19 != 0) {
                    interfaceC21233l3 = null;
                    i14 = i13;
                    j14 = j13;
                    j12 = jM30259b;
                } else {
                    interfaceC21233l3 = interfaceC21233l2;
                    j14 = j13;
                    j12 = jM30259b;
                    i14 = i13;
                }
            }
            c25613qMo31819i.m31918Z();
            c25613q = c25613qMo31819i;
            long j19 = j12;
            j15 = j14;
            interfaceC4280i4 = interfaceC4280i3;
            C23958N2.m30303a(onDismissRequest, interfaceC4280i4, sheetState, 0.0f, false, C8365h.m10885b(f12, f12, 0.0f, 0.0f, 12), j15, 0L, 0.0f, j19, C15393Q.f52136a, null, null, C1853i.m3073c(1721724371, true, new C15473w0(c1852h, f10, c5559t0, interfaceC21233l3, onDisplayItems), c25613qMo31819i), c25613q, ((i14 >> 21) & 14) | ((i14 << 3) & 112) | ((i14 >> 12) & 896) | ((i14 << 18) & 1879048192), 3078, 6552);
            j16 = j19;
            interfaceC21233l4 = interfaceC21233l3;
            f13 = f12;
        }
        c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.android.music.ui.modal.v0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C5559T0 c5559t1 = c5559t0;
                    C1852h c1852h2 = c1852h;
                    int i20 = i11;
                    C15475x0.m19265a(interfaceC4280i4, c5559t1, f10, j16, j15, f13, sheetState, onDismissRequest, interfaceC21233l4, onDisplayItems, c1852h2, (InterfaceC25604n) obj, iM16738m, i20);
                    return Unit.f64582a;
                }
            };
        }
    }
}
