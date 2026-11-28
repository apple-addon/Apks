package com.apple.android.music.ui.modal;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p446w0.C6461n4;
import p446w0.N2;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4132x0 {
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
    public static final void a(O0.i iVar, final S.T0 t9, final float f10, long j10, long j11, float f11, final C6461n4 sheetState, final p308oi.a onDismissRequest, p308oi.l lVar, final p308oi.l onDisplayItems, final H0.h hVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        O0.i iVar2;
        int i12;
        long j12;
        p308oi.l lVar2;
        O0.i iVar3;
        long jB;
        long j13;
        int i13;
        float f12;
        p308oi.l lVar3;
        long j14;
        int i14;
        C6994q c6994q;
        final long j15;
        final O0.i iVar4;
        final long j16;
        final p308oi.l lVar4;
        final float f13;
        p506z0.S0 s0A0;
        int i15;
        kotlin.jvm.internal.l.g(sheetState, "sheetState");
        kotlin.jvm.internal.l.g(onDismissRequest, "onDismissRequest");
        kotlin.jvm.internal.l.g(onDisplayItems, "onDisplayItems");
        C6994q c6994qI = interfaceC6988n.i(1273608181);
        int i16 = i11 & 1;
        if (i16 != 0) {
            i12 = i10 | 6;
            iVar2 = iVar;
        } else if ((i10 & 6) == 0) {
            iVar2 = iVar;
            i12 = (c6994qI.O(iVar2) ? 4 : 2) | i10;
        } else {
            iVar2 = iVar;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c6994qI.O(t9) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.d(f10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            if ((i11 & 8) == 0) {
                j12 = j10;
                int i17 = c6994qI.f(j12) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
                i12 |= i17;
            } else {
                j12 = j10;
            }
            i12 |= i17;
        } else {
            j12 = j10;
        }
        if ((i10 & 24576) == 0) {
            i12 |= com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        int i18 = i12 | 196608;
        if ((1572864 & i10) == 0) {
            i18 |= c6994qI.O(sheetState) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i18 |= c6994qI.C(onDismissRequest) ? 8388608 : 4194304;
        }
        int i19 = 256 & i11;
        if (i19 == 0) {
            if ((100663296 & i10) == 0) {
                lVar2 = lVar;
                i18 |= c6994qI.C(lVar2) ? 67108864 : 33554432;
            }
            if ((i10 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) == 0) {
                if (c6994qI.C(onDisplayItems)) {
                    i15 = 536870912;
                } else {
                    i15 = 268435456;
                }
                i18 |= i15;
            }
            if ((i18 & 306783379) == 306783378 || !c6994qI.j()) {
                c6994qI.z0();
                if ((i10 & 1) != 0 || c6994qI.g0()) {
                    if (i16 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if ((i11 & 8) != 0) {
                        p446w0.A a10 = p446w0.A.f77935a;
                        jB = p446w0.A.b(c6994qI);
                        i18 &= -7169;
                    } else {
                        jB = j12;
                    }
                    j13 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35659q;
                    i13 = i18 & (-57345);
                    f12 = H.f50682c;
                    if (i19 != 0) {
                        lVar3 = null;
                        i14 = i13;
                        j14 = j13;
                        j12 = jB;
                    } else {
                        lVar3 = lVar2;
                        j14 = j13;
                        j12 = jB;
                        i14 = i13;
                    }
                } else {
                    c6994qI.I();
                    if ((i11 & 8) != 0) {
                        i18 &= -7169;
                    }
                    j14 = j11;
                    f12 = f11;
                    lVar3 = lVar2;
                    i14 = i18 & (-57345);
                    iVar3 = iVar2;
                }
                c6994qI.Z();
                c6994q = c6994qI;
                long j17 = j12;
                j15 = j14;
                iVar4 = iVar3;
                N2.a(onDismissRequest, iVar4, sheetState, 0.0f, false, p003a0.h.b(f12, f12, 0.0f, 0.0f, 12), j15, 0L, 0.0f, j17, Q.f50761a, null, null, H0.i.c(1721724371, true, new C4130w0(hVar, f10, t9, lVar3, onDisplayItems), c6994qI), c6994q, ((i14 >> 21) & 14) | ((i14 << 3) & 112) | ((i14 >> 12) & 896) | ((i14 << 18) & 1879048192), 3078, 6552);
                j16 = j17;
                lVar4 = lVar3;
                f13 = f12;
            } else {
                c6994qI.I();
                j15 = j11;
                f13 = f11;
                iVar4 = iVar2;
                c6994q = c6994qI;
                lVar4 = lVar2;
                j16 = j12;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: com.apple.android.music.ui.modal.v0
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                        S.T0 t10 = t9;
                        H0.h hVar2 = hVar;
                        int i20 = i11;
                        C4132x0.a(iVar4, t10, f10, j16, j15, f13, sheetState, onDismissRequest, lVar4, onDisplayItems, hVar2, (InterfaceC6988n) obj, iM, i20);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i18 |= 100663296;
        lVar2 = lVar;
        if ((i10 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) == 0) {
            if (c6994qI.C(onDisplayItems)) {
                i15 = 536870912;
            } else {
                i15 = 268435456;
            }
            i18 |= i15;
        }
        if ((i18 & 306783379) == 306783378) {
            c6994qI.z0();
            if ((i10 & 1) != 0) {
                if (i16 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if ((i11 & 8) != 0) {
                    p446w0.A a11 = p446w0.A.f77935a;
                    jB = p446w0.A.b(c6994qI);
                    i18 &= -7169;
                } else {
                    jB = j12;
                }
                j13 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35659q;
                i13 = i18 & (-57345);
                f12 = H.f50682c;
                if (i19 != 0) {
                    lVar3 = null;
                    i14 = i13;
                    j14 = j13;
                    j12 = jB;
                } else {
                    lVar3 = lVar2;
                    j14 = j13;
                    j12 = jB;
                    i14 = i13;
                }
            } else {
                if (i16 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if ((i11 & 8) != 0) {
                    p446w0.A a12 = p446w0.A.f77935a;
                    jB = p446w0.A.b(c6994qI);
                    i18 &= -7169;
                } else {
                    jB = j12;
                }
                j13 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35659q;
                i13 = i18 & (-57345);
                f12 = H.f50682c;
                if (i19 != 0) {
                    lVar3 = null;
                    i14 = i13;
                    j14 = j13;
                    j12 = jB;
                } else {
                    lVar3 = lVar2;
                    j14 = j13;
                    j12 = jB;
                    i14 = i13;
                }
            }
            c6994qI.Z();
            c6994q = c6994qI;
            long j18 = j12;
            j15 = j14;
            iVar4 = iVar3;
            N2.a(onDismissRequest, iVar4, sheetState, 0.0f, false, p003a0.h.b(f12, f12, 0.0f, 0.0f, 12), j15, 0L, 0.0f, j18, Q.f50761a, null, null, H0.i.c(1721724371, true, new C4130w0(hVar, f10, t9, lVar3, onDisplayItems), c6994qI), c6994q, ((i14 >> 21) & 14) | ((i14 << 3) & 112) | ((i14 >> 12) & 896) | ((i14 << 18) & 1879048192), 3078, 6552);
            j16 = j18;
            lVar4 = lVar3;
            f13 = f12;
        } else {
            c6994qI.z0();
            if ((i10 & 1) != 0) {
                if (i16 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if ((i11 & 8) != 0) {
                    p446w0.A a13 = p446w0.A.f77935a;
                    jB = p446w0.A.b(c6994qI);
                    i18 &= -7169;
                } else {
                    jB = j12;
                }
                j13 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35659q;
                i13 = i18 & (-57345);
                f12 = H.f50682c;
                if (i19 != 0) {
                    lVar3 = null;
                    i14 = i13;
                    j14 = j13;
                    j12 = jB;
                } else {
                    lVar3 = lVar2;
                    j14 = j13;
                    j12 = jB;
                    i14 = i13;
                }
            } else {
                if (i16 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if ((i11 & 8) != 0) {
                    p446w0.A a14 = p446w0.A.f77935a;
                    jB = p446w0.A.b(c6994qI);
                    i18 &= -7169;
                } else {
                    jB = j12;
                }
                j13 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35659q;
                i13 = i18 & (-57345);
                f12 = H.f50682c;
                if (i19 != 0) {
                    lVar3 = null;
                    i14 = i13;
                    j14 = j13;
                    j12 = jB;
                } else {
                    lVar3 = lVar2;
                    j14 = j13;
                    j12 = jB;
                    i14 = i13;
                }
            }
            c6994qI.Z();
            c6994q = c6994qI;
            long j19 = j12;
            j15 = j14;
            iVar4 = iVar3;
            N2.a(onDismissRequest, iVar4, sheetState, 0.0f, false, p003a0.h.b(f12, f12, 0.0f, 0.0f, 12), j15, 0L, 0.0f, j19, Q.f50761a, null, null, H0.i.c(1721724371, true, new C4130w0(hVar, f10, t9, lVar3, onDisplayItems), c6994qI), c6994q, ((i14 >> 21) & 14) | ((i14 << 3) & 112) | ((i14 >> 12) & 896) | ((i14 << 18) & 1879048192), 3078, 6552);
            j16 = j19;
            lVar4 = lVar3;
            f13 = f12;
        }
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.android.music.ui.modal.v0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    S.T0 t10 = t9;
                    H0.h hVar2 = hVar;
                    int i20 = i11;
                    C4132x0.a(iVar4, t10, f10, j16, j15, f13, sheetState, onDismissRequest, lVar4, onDisplayItems, hVar2, (InterfaceC6988n) obj, iM, i20);
                    return Unit.f62964a;
                }
            };
        }
    }
}
