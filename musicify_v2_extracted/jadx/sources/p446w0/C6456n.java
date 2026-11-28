package p446w0;

import H0.h;
import O0.i;
import S1.H;
import V0.f0;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import p308oi.a;
import p308oi.p;
import p486y0.C6895o;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: renamed from: w0.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6456n {
    /* JADX WARN: Code duplicated, block: B:101:0x0143  */
    /* JADX WARN: Code duplicated, block: B:104:0x014d  */
    /* JADX WARN: Code duplicated, block: B:118:0x018c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x018e  */
    /* JADX WARN: Code duplicated, block: B:122:0x0196  */
    /* JADX WARN: Code duplicated, block: B:124:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:127:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:130:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:132:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:134:0x021a  */
    /* JADX WARN: Code duplicated, block: B:137:0x0232  */
    /* JADX WARN: Code duplicated, block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0092  */
    /* JADX WARN: Code duplicated, block: B:49:0x009a  */
    /* JADX WARN: Code duplicated, block: B:50:0x009d  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:71:0x00db  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:86:0x0105  */
    /* JADX WARN: Code duplicated, block: B:87:0x010d  */
    /* JADX WARN: Code duplicated, block: B:89:0x0111  */
    /* JADX WARN: Code duplicated, block: B:92:0x011a  */
    /* JADX WARN: Code duplicated, block: B:94:0x0125  */
    public static final void a(final a aVar, final h hVar, final i iVar, final p pVar, p pVar2, final h hVar2, f0 f0Var, long j10, long j11, long j12, long j13, float f10, H h3, InterfaceC6988n interfaceC6988n, final int i10, final int i11, final int i12) {
        a aVar2;
        int i13;
        h hVar3;
        i iVar2;
        p pVar3;
        p pVar4;
        f0 f0Var2;
        boolean z10;
        long jE;
        int i14;
        int i15;
        int i16;
        int i17;
        H h10;
        int i18;
        int i19;
        boolean z11;
        C6994q c6994q;
        final long j14;
        final long j15;
        final float f11;
        final H h11;
        final long j16;
        final p pVar5;
        final long j17;
        final f0 f0Var3;
        S0 s0A0;
        f0 f0VarB;
        int i20;
        int i21;
        int i22;
        float f12;
        H h12;
        long j18;
        long j19;
        long j20;
        long j21;
        int i23;
        int i24;
        C6994q c6994qI = interfaceC6988n.i(94478519);
        if ((i10 & 6) == 0) {
            aVar2 = aVar;
            i13 = (c6994qI.C(aVar2) ? 4 : 2) | i10;
        } else {
            aVar2 = aVar;
            i13 = i10;
        }
        if ((i10 & 48) == 0) {
            hVar3 = hVar;
            i13 |= c6994qI.C(hVar3) ? 32 : 16;
        } else {
            hVar3 = hVar;
        }
        if ((i10 & BR.showDescription) == 0) {
            iVar2 = iVar;
            i13 |= c6994qI.O(iVar2) ? 256 : 128;
        } else {
            iVar2 = iVar;
        }
        int i25 = i10 & 3072;
        int i26 = C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
        if (i25 == 0) {
            pVar3 = pVar;
            i13 |= c6994qI.C(pVar3) ? 2048 : 1024;
        } else {
            pVar3 = pVar;
        }
        int i27 = i13 | 24576;
        int i28 = 32 & i12;
        if (i28 == 0) {
            if ((196608 & i10) == 0) {
                pVar4 = pVar2;
                i27 |= c6994qI.C(pVar4) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            if ((i10 & 1572864) != 0) {
                if (c6994qI.C(hVar2)) {
                    i24 = 1048576;
                } else {
                    i24 = 524288;
                }
                i27 |= i24;
            }
            if ((i10 & 12582912) == 0) {
                z10 = true;
                if ((i12 & 128) == 0) {
                    f0Var2 = f0Var;
                    int i29 = c6994qI.O(f0Var2) ? 8388608 : 4194304;
                    i27 |= i29;
                } else {
                    f0Var2 = f0Var;
                }
                i27 |= i29;
            } else {
                f0Var2 = f0Var;
                z10 = true;
            }
            if ((i10 & 100663296) == 0) {
                jE = j10;
                if ((i12 & 256) == 0 || !c6994qI.f(jE)) {
                    i23 = 33554432;
                } else {
                    i23 = 67108864;
                }
                i27 |= i23;
            } else {
                jE = j10;
            }
            if ((i10 & C.ENCODING_PCM_32BIT) == 0) {
                i27 |= 268435456;
            }
            if ((i11 & 6) == 0) {
                i14 = i11 | 2;
            } else {
                i14 = i11;
            }
            if ((i11 & 48) == 0) {
                i14 |= 16;
            }
            i15 = i14;
            i16 = i15 | BR.showDescription;
            i17 = i12 & C.ROLE_FLAG_EASY_TO_READ;
            if (i17 != 0) {
                i18 = i15 | 3456;
                h10 = h3;
            } else if ((i11 & 3072) == 0) {
                h10 = h3;
                if (!c6994qI.O(h10)) {
                    i26 = 1024;
                }
                i18 = i16 | i26;
            } else {
                h10 = h3;
                i18 = i16;
            }
            i19 = i27;
            if ((i27 & 306783379) == 306783378 || (i18 & 1171) != 1170) {
                z11 = z10;
            } else {
                z11 = false;
            }
            if (c6994qI.s(i19 & 1, z11)) {
                c6994qI.z0();
                if ((i10 & 1) != 0 || c6994qI.g0()) {
                    if (i28 != 0) {
                        pVar4 = null;
                    }
                    if ((i12 & 128) != 0) {
                        float f13 = C6365a.f78864a;
                        f0VarB = C6391d4.b(C6895o.f84670d, c6994qI);
                        i20 = i19 & (-29360129);
                    } else {
                        f0VarB = f0Var2;
                        i20 = i19;
                    }
                    if ((256 & i12) != 0) {
                        float f14 = C6365a.f78864a;
                        jE = C6478q0.e(C6895o.f84669c, c6994qI);
                        i20 &= -234881025;
                    }
                    float f15 = C6365a.f78864a;
                    long jE2 = C6478q0.e(C6895o.f84675i, c6994qI);
                    i21 = (-1879048193) & i20;
                    long jE3 = C6478q0.e(C6895o.f84671e, c6994qI);
                    long jE4 = C6478q0.e(C6895o.f84673g, c6994qI);
                    i22 = i18 & (-127);
                    f12 = C6365a.f78864a;
                    if (i17 != 0) {
                        i22 = i22;
                        h12 = new H(7, false, false);
                    } else {
                        h12 = h3;
                    }
                    j18 = jE4;
                    j19 = jE3;
                    j20 = jE2;
                    j21 = jE;
                } else {
                    c6994qI.I();
                    int i30 = (128 & i12) != 0 ? i19 & (-29360129) : i19;
                    if ((256 & i12) != 0) {
                        i30 &= -234881025;
                    }
                    i21 = i30 & (-1879048193);
                    i22 = i18 & (-127);
                    j20 = j11;
                    j19 = j12;
                    j18 = j13;
                    f12 = f10;
                    f0VarB = f0Var2;
                    j21 = jE;
                    h12 = h10;
                }
                c6994qI.Z();
                p pVar6 = pVar3;
                p pVar7 = pVar4;
                c6994q = c6994qI;
                C6442l.c(aVar2, hVar3, iVar2, pVar6, pVar7, hVar2, f0VarB, j21, j20, j19, j18, f12, h12, c6994q, i21 & 2147483646, i22 & 8190);
                pVar5 = pVar7;
                f0Var3 = f0VarB;
                j16 = j21;
                j17 = j20;
                j14 = j19;
                j15 = j18;
                f11 = f12;
                h11 = h12;
            } else {
                c6994q = c6994qI;
                c6994q.I();
                j14 = j12;
                j15 = j13;
                f11 = f10;
                h11 = h3;
                j16 = jE;
                pVar5 = pVar4;
                j17 = j11;
                f0Var3 = f0Var2;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: w0.m
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i10 | 1);
                        int iM2 = o.m(i11);
                        h hVar4 = hVar;
                        H h13 = h11;
                        int i31 = i12;
                        C6456n.a(aVar, hVar4, iVar, pVar, pVar5, hVar2, f0Var3, j16, j17, j14, j15, f11, h13, (InterfaceC6988n) obj, iM, iM2, i31);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i27 = 221184 | i13;
        pVar4 = pVar2;
        if ((i10 & 1572864) != 0) {
            if (c6994qI.C(hVar2)) {
                i24 = 1048576;
            } else {
                i24 = 524288;
            }
            i27 |= i24;
        }
        if ((i10 & 12582912) == 0) {
            z10 = true;
            if ((i12 & 128) == 0) {
                f0Var2 = f0Var;
                if (c6994qI.O(f0Var2)) {
                }
                i27 |= i29;
            } else {
                f0Var2 = f0Var;
            }
            i27 |= i29;
        } else {
            f0Var2 = f0Var;
            z10 = true;
        }
        if ((i10 & 100663296) == 0) {
            jE = j10;
            if ((i12 & 256) == 0) {
                i23 = 33554432;
            } else {
                i23 = 33554432;
            }
            i27 |= i23;
        } else {
            jE = j10;
        }
        if ((i10 & C.ENCODING_PCM_32BIT) == 0) {
            i27 |= 268435456;
        }
        if ((i11 & 6) == 0) {
            i14 = i11 | 2;
        } else {
            i14 = i11;
        }
        if ((i11 & 48) == 0) {
            i14 |= 16;
        }
        i15 = i14;
        i16 = i15 | BR.showDescription;
        i17 = i12 & C.ROLE_FLAG_EASY_TO_READ;
        if (i17 != 0) {
            i18 = i15 | 3456;
            h10 = h3;
        } else if ((i11 & 3072) == 0) {
            h10 = h3;
            if (!c6994qI.O(h10)) {
                i26 = 1024;
            }
            i18 = i16 | i26;
        } else {
            h10 = h3;
            i18 = i16;
        }
        i19 = i27;
        if ((i27 & 306783379) == 306783378) {
            z11 = z10;
        } else {
            z11 = z10;
        }
        if (c6994qI.s(i19 & 1, z11)) {
            c6994qI.z0();
            if ((i10 & 1) != 0) {
                if (i28 != 0) {
                    pVar4 = null;
                }
                if ((i12 & 128) != 0) {
                    float f16 = C6365a.f78864a;
                    f0VarB = C6391d4.b(C6895o.f84670d, c6994qI);
                    i20 = i19 & (-29360129);
                } else {
                    f0VarB = f0Var2;
                    i20 = i19;
                }
                if ((256 & i12) != 0) {
                    float f17 = C6365a.f78864a;
                    jE = C6478q0.e(C6895o.f84669c, c6994qI);
                    i20 &= -234881025;
                }
                float f18 = C6365a.f78864a;
                long jE5 = C6478q0.e(C6895o.f84675i, c6994qI);
                i21 = (-1879048193) & i20;
                long jE6 = C6478q0.e(C6895o.f84671e, c6994qI);
                long jE7 = C6478q0.e(C6895o.f84673g, c6994qI);
                i22 = i18 & (-127);
                f12 = C6365a.f78864a;
                if (i17 != 0) {
                    i22 = i22;
                    h12 = new H(7, false, false);
                } else {
                    h12 = h3;
                }
                j18 = jE7;
                j19 = jE6;
                j20 = jE5;
                j21 = jE;
            } else {
                if (i28 != 0) {
                    pVar4 = null;
                }
                if ((i12 & 128) != 0) {
                    float f19 = C6365a.f78864a;
                    f0VarB = C6391d4.b(C6895o.f84670d, c6994qI);
                    i20 = i19 & (-29360129);
                } else {
                    f0VarB = f0Var2;
                    i20 = i19;
                }
                if ((256 & i12) != 0) {
                    float f110 = C6365a.f78864a;
                    jE = C6478q0.e(C6895o.f84669c, c6994qI);
                    i20 &= -234881025;
                }
                float f111 = C6365a.f78864a;
                long jE8 = C6478q0.e(C6895o.f84675i, c6994qI);
                i21 = (-1879048193) & i20;
                long jE9 = C6478q0.e(C6895o.f84671e, c6994qI);
                long jE10 = C6478q0.e(C6895o.f84673g, c6994qI);
                i22 = i18 & (-127);
                f12 = C6365a.f78864a;
                if (i17 != 0) {
                    i22 = i22;
                    h12 = new H(7, false, false);
                } else {
                    h12 = h3;
                }
                j18 = jE10;
                j19 = jE9;
                j20 = jE8;
                j21 = jE;
            }
            c6994qI.Z();
            p pVar8 = pVar3;
            p pVar9 = pVar4;
            c6994q = c6994qI;
            C6442l.c(aVar2, hVar3, iVar2, pVar8, pVar9, hVar2, f0VarB, j21, j20, j19, j18, f12, h12, c6994q, i21 & 2147483646, i22 & 8190);
            pVar5 = pVar9;
            f0Var3 = f0VarB;
            j16 = j21;
            j17 = j20;
            j14 = j19;
            j15 = j18;
            f11 = f12;
            h11 = h12;
        } else {
            c6994q = c6994qI;
            c6994q.I();
            j14 = j12;
            j15 = j13;
            f11 = f10;
            h11 = h3;
            j16 = jE;
            pVar5 = pVar4;
            j17 = j11;
            f0Var3 = f0Var2;
        }
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w0.m
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    int iM2 = o.m(i11);
                    h hVar4 = hVar;
                    H h13 = h11;
                    int i31 = i12;
                    C6456n.a(aVar, hVar4, iVar, pVar, pVar5, hVar2, f0Var3, j16, j17, j14, j15, f11, h13, (InterfaceC6988n) obj, iM, iM2, i31);
                    return Unit.f62964a;
                }
            };
        }
    }
}
