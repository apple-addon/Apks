package p446w0;

import D1.f;
import D1.n;
import G1.c;
import H0.h;
import I.E0;
import K1.a;
import O0.i;
import Sa.E;
import V0.C2558y;
import V0.e0;
import Vb.O;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.Log;
import java.util.Map;
import kotlin.Unit;
import p024b0.S;
import p042bi.y;
import p308oi.l;
import p308oi.p;
import p506z0.C6994q;
import p506z0.F;
import p506z0.InterfaceC6988n;
import p506z0.S0;
import p506z0.T;
import p507z1.C7015c;
import p507z1.L;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final T f78580a = new T(new O(8));

    public static final void a(final X x10, final h hVar, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(15327438);
        int i11 = (c6994qI.O(x10) ? 4 : 2) | i10;
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(hVar) ? 32 : 16;
        }
        if (c6994qI.s(i11 & 1, (i11 & 19) != 18)) {
            T t9 = f78580a;
            F.a(t9.b(((X) c6994qI.y(t9)).d(x10)), hVar, c6994qI, (i11 & 112) | 8);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w0.R5
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    h hVar2 = hVar;
                    S5.a(x10, hVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0138  */
    /* JADX WARN: Code duplicated, block: B:101:0x013b  */
    /* JADX WARN: Code duplicated, block: B:105:0x0143  */
    /* JADX WARN: Code duplicated, block: B:106:0x014a  */
    /* JADX WARN: Code duplicated, block: B:108:0x014e  */
    /* JADX WARN: Code duplicated, block: B:110:0x0158  */
    /* JADX WARN: Code duplicated, block: B:111:0x015b  */
    /* JADX WARN: Code duplicated, block: B:113:0x0160  */
    /* JADX WARN: Code duplicated, block: B:116:0x016a  */
    /* JADX WARN: Code duplicated, block: B:118:0x0173  */
    /* JADX WARN: Code duplicated, block: B:120:0x0179  */
    /* JADX WARN: Code duplicated, block: B:122:0x017f  */
    /* JADX WARN: Code duplicated, block: B:123:0x0182  */
    /* JADX WARN: Code duplicated, block: B:127:0x018b  */
    /* JADX WARN: Code duplicated, block: B:129:0x0190  */
    /* JADX WARN: Code duplicated, block: B:131:0x0194  */
    /* JADX WARN: Code duplicated, block: B:133:0x019c  */
    /* JADX WARN: Code duplicated, block: B:134:0x019f  */
    /* JADX WARN: Code duplicated, block: B:138:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:139:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:141:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:144:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:146:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:149:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:151:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:153:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:156:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:160:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:161:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:163:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:165:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:166:0x0201  */
    /* JADX WARN: Code duplicated, block: B:170:0x0209  */
    /* JADX WARN: Code duplicated, block: B:171:0x020e  */
    /* JADX WARN: Code duplicated, block: B:173:0x0214  */
    /* JADX WARN: Code duplicated, block: B:175:0x021a  */
    /* JADX WARN: Code duplicated, block: B:179:0x0222  */
    /* JADX WARN: Code duplicated, block: B:181:0x0228  */
    /* JADX WARN: Code duplicated, block: B:185:0x0233  */
    /* JADX WARN: Code duplicated, block: B:188:0x0241  */
    /* JADX WARN: Code duplicated, block: B:192:0x024e  */
    /* JADX WARN: Code duplicated, block: B:195:0x0258  */
    /* JADX WARN: Code duplicated, block: B:197:0x025f  */
    /* JADX WARN: Code duplicated, block: B:204:0x028b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:205:0x028d  */
    /* JADX WARN: Code duplicated, block: B:207:0x0292  */
    /* JADX WARN: Code duplicated, block: B:208:0x0295  */
    /* JADX WARN: Code duplicated, block: B:210:0x0299  */
    /* JADX WARN: Code duplicated, block: B:211:0x029c  */
    /* JADX WARN: Code duplicated, block: B:213:0x029f  */
    /* JADX WARN: Code duplicated, block: B:215:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:217:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:218:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:220:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:221:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:223:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:224:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:226:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:227:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:229:0x02be  */
    /* JADX WARN: Code duplicated, block: B:230:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:232:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:234:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:235:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:237:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:238:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:23:0x0042  */
    /* JADX WARN: Code duplicated, block: B:241:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:243:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:244:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:247:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:248:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:24:0x0047  */
    /* JADX WARN: Code duplicated, block: B:251:0x0307  */
    /* JADX WARN: Code duplicated, block: B:252:0x030b  */
    /* JADX WARN: Code duplicated, block: B:255:0x031f  */
    /* JADX WARN: Code duplicated, block: B:259:0x0334  */
    /* JADX WARN: Code duplicated, block: B:261:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:264:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:266:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0053  */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:33:0x0063  */
    /* JADX WARN: Code duplicated, block: B:34:0x0066  */
    /* JADX WARN: Code duplicated, block: B:36:0x006a  */
    /* JADX WARN: Code duplicated, block: B:38:0x0070  */
    /* JADX WARN: Code duplicated, block: B:39:0x0073  */
    /* JADX WARN: Code duplicated, block: B:43:0x007e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0083  */
    /* JADX WARN: Code duplicated, block: B:46:0x0089  */
    /* JADX WARN: Code duplicated, block: B:48:0x008f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0092  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:80:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:84:0x0106  */
    /* JADX WARN: Code duplicated, block: B:85:0x010b  */
    /* JADX WARN: Code duplicated, block: B:87:0x0111  */
    /* JADX WARN: Code duplicated, block: B:89:0x0117  */
    /* JADX WARN: Code duplicated, block: B:90:0x011a  */
    /* JADX WARN: Code duplicated, block: B:94:0x0123  */
    /* JADX WARN: Code duplicated, block: B:96:0x012a  */
    /* JADX WARN: Code duplicated, block: B:98:0x012e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v49 */
    /* JADX WARN: Type inference failed for: r0v77 */
    /* JADX WARN: Type inference failed for: r0v78 */
    /* JADX WARN: Type inference failed for: r56v1 */
    public static final void b(final String str, i iVar, long j10, long j11, n nVar, D1.p pVar, f fVar, long j12, K1.i iVar2, K1.h hVar, long j13, int i10, boolean z10, int i11, int i12, l lVar, X x10, InterfaceC6988n interfaceC6988n, final int i13, final int i14, final int i15) {
        int i16;
        i iVar3;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        long j14;
        int i24;
        int i25;
        n nVar2;
        int i26;
        int i27;
        D1.p pVar2;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int i40;
        int i41;
        int i42;
        int i43;
        int i44;
        int i45;
        int i46;
        int i47;
        int i48;
        int i49;
        int i50;
        int i51;
        int i52;
        boolean z11;
        final long j15;
        final K1.i iVar4;
        final boolean z12;
        final int i53;
        final int i54;
        final l lVar2;
        final X x11;
        final int i55;
        final n nVar3;
        final i iVar5;
        final long j16;
        final D1.p pVar3;
        final f fVar2;
        final long j17;
        final K1.h hVar2;
        final long j18;
        C6994q c6994q;
        S0 s0A0;
        long j19;
        long j20;
        f fVar3;
        long j21;
        K1.i iVar6;
        K1.h hVar3;
        long j22;
        boolean z13;
        int i56;
        int i57;
        l lVar3;
        X x12;
        long j23;
        long jB;
        boolean z14;
        long j24;
        ?? r10;
        C6994q c6994qI = interfaceC6988n.i(1809465675);
        if ((i13 & 6) == 0) {
            i16 = (c6994qI.O(str) ? 4 : 2) | i13;
        } else {
            i16 = i13;
        }
        int i58 = i15 & 2;
        if (i58 == 0) {
            if ((i13 & 48) == 0) {
                iVar3 = iVar;
                i16 |= c6994qI.O(iVar3) ? 32 : 16;
            }
            i17 = i15 & 4;
            if (i17 != 0) {
                i16 |= BR.showDescription;
            } else if ((i13 & BR.showDescription) == 0) {
                if (c6994qI.f(j10)) {
                    i18 = 256;
                } else {
                    i18 = 128;
                }
                i16 |= i18;
            }
            i19 = i15 & 8;
            i20 = C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            if (i19 != 0) {
                i16 |= 3072;
            } else if ((i13 & 3072) == 0) {
                if (c6994qI.C(null)) {
                    i21 = 2048;
                } else {
                    i21 = 1024;
                }
                i16 |= i21;
            }
            i22 = i15 & 16;
            i23 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            if (i22 != 0) {
                i16 |= 24576;
                j14 = j11;
            } else {
                j14 = j11;
                if ((i13 & 24576) == 0) {
                    if (c6994qI.f(j14)) {
                        i24 = 16384;
                    } else {
                        i24 = 8192;
                    }
                    i16 |= i24;
                }
            }
            i25 = i15 & 32;
            if (i25 != 0) {
                i16 |= 196608;
                nVar2 = nVar;
            } else {
                nVar2 = nVar;
                if ((i13 & 196608) == 0) {
                    if (c6994qI.O(nVar2)) {
                        i26 = 131072;
                    } else {
                        i26 = 65536;
                    }
                    i16 |= i26;
                }
            }
            i27 = i15 & 64;
            if (i27 != 0) {
                i16 |= 1572864;
                pVar2 = pVar;
            } else {
                pVar2 = pVar;
                if ((i13 & 1572864) == 0) {
                    if (c6994qI.O(pVar2)) {
                        i28 = 1048576;
                    } else {
                        i28 = 524288;
                    }
                    i16 |= i28;
                }
            }
            i29 = i15 & 128;
            i30 = 4194304;
            if (i29 != 0) {
                if ((i13 & 12582912) == 0) {
                    if (c6994qI.O(fVar)) {
                        i31 = 8388608;
                    } else {
                        i31 = 4194304;
                    }
                    i16 |= i31;
                }
                i32 = i15 & 256;
                if (i32 != 0) {
                    i16 |= 100663296;
                } else if ((i13 & 100663296) == 0) {
                    if (c6994qI.f(j12)) {
                        i33 = 67108864;
                    } else {
                        i33 = 33554432;
                    }
                    i16 |= i33;
                }
                i34 = i15 & 512;
                if (i34 != 0) {
                    if ((i13 & C.ENCODING_PCM_32BIT) == 0) {
                        if (c6994qI.O(iVar2)) {
                            i35 = 536870912;
                        } else {
                            i35 = 268435456;
                        }
                        i16 |= i35;
                    }
                    i36 = i15 & 1024;
                    if (i36 != 0) {
                        i37 = i14 | 6;
                    } else if ((i14 & 6) == 0) {
                        if (c6994qI.O(hVar)) {
                            i38 = 4;
                        } else {
                            i38 = 2;
                        }
                        i37 = i14 | i38;
                    } else {
                        i37 = i14;
                    }
                    i39 = i15 & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    if (i39 != 0) {
                        i37 |= 48;
                    } else if ((i14 & 48) == 0) {
                        if (c6994qI.f(j13)) {
                            i40 = 32;
                        } else {
                            i40 = 16;
                        }
                        i37 |= i40;
                    }
                    i41 = i37;
                    i42 = i15 & 4096;
                    if (i42 != 0) {
                        if ((i14 & BR.showDescription) == 0) {
                            i43 = i10;
                            if (c6994qI.e(i43)) {
                                i44 = 256;
                            } else {
                                i44 = 128;
                            }
                            i41 |= i44;
                        }
                        i45 = i15 & C.ROLE_FLAG_EASY_TO_READ;
                        if (i45 != 0) {
                            i47 = i41 | 3072;
                        } else {
                            i46 = i41;
                            if ((i14 & 3072) == 0) {
                                if (!c6994qI.c(z10)) {
                                    i20 = 1024;
                                }
                                i47 = i46 | i20;
                            } else {
                                i47 = i46;
                            }
                        }
                        i48 = i15 & C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                        if (i48 != 0) {
                            i49 = i47;
                            if ((i14 & 24576) == 0) {
                                if (!c6994qI.e(i11)) {
                                    i23 = 8192;
                                }
                                i49 |= i23;
                            }
                            i50 = i15 & 32768;
                            if (i50 != 0) {
                                i49 |= 196608;
                            } else if ((i14 & 196608) == 0) {
                                if (c6994qI.e(i12)) {
                                    i51 = 131072;
                                } else {
                                    i51 = 65536;
                                }
                                i49 |= i51;
                            }
                            i52 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
                            if (i52 != 0) {
                                i49 |= 1572864;
                            } else if ((i14 & 1572864) == 0) {
                                i49 |= c6994qI.C(lVar) ? 1048576 : 524288;
                            }
                            if ((i14 & 12582912) != 0) {
                                if ((i15 & 131072) == 0 && c6994qI.O(x10)) {
                                    i30 = 8388608;
                                }
                                i49 |= i30;
                            }
                            if ((i16 & 306783379) == 306783378 || (i49 & 4793491) != 4793490) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (c6994qI.s(i16 & 1, z11)) {
                                c6994qI.z0();
                                if ((i13 & 1) != 0 || c6994qI.g0()) {
                                    if (i58 != 0) {
                                        iVar3 = i.a.f14365a;
                                    }
                                    if (i17 != 0) {
                                        j19 = C2558y.f23311i;
                                    } else {
                                        j19 = j10;
                                    }
                                    if (i22 != 0) {
                                        j20 = O1.p.f14409c;
                                    } else {
                                        j20 = j14;
                                    }
                                    if (i25 != 0) {
                                        nVar2 = null;
                                    }
                                    if (i27 != 0) {
                                        pVar2 = null;
                                    }
                                    if (i29 != 0) {
                                        fVar3 = null;
                                    } else {
                                        fVar3 = fVar;
                                    }
                                    if (i32 != 0) {
                                        j21 = O1.p.f14409c;
                                    } else {
                                        j21 = j12;
                                    }
                                    if (i34 != 0) {
                                        iVar6 = null;
                                    } else {
                                        iVar6 = iVar2;
                                    }
                                    if (i36 != 0) {
                                        hVar3 = null;
                                    } else {
                                        hVar3 = hVar;
                                    }
                                    if (i39 != 0) {
                                        j22 = O1.p.f14409c;
                                    } else {
                                        j22 = j13;
                                    }
                                    if (i42 != 0) {
                                        i43 = 1;
                                    }
                                    if (i45 != 0) {
                                        z13 = true;
                                    } else {
                                        z13 = z10;
                                    }
                                    if (i48 != 0) {
                                        i56 = Log.LOG_LEVEL_OFF;
                                    } else {
                                        i56 = i11;
                                    }
                                    i57 = i50 == 0 ? i12 : 1;
                                    if (i52 != 0) {
                                        lVar3 = null;
                                    } else {
                                        lVar3 = lVar;
                                    }
                                    if ((i15 & 131072) != 0) {
                                        x12 = (X) c6994qI.y(f78580a);
                                        i49 &= -29360129;
                                    } else {
                                        x12 = x10;
                                    }
                                } else {
                                    c6994qI.I();
                                    if ((i15 & 131072) != 0) {
                                        i49 &= -29360129;
                                    }
                                    j19 = j10;
                                    fVar3 = fVar;
                                    j21 = j12;
                                    iVar6 = iVar2;
                                    hVar3 = hVar;
                                    j22 = j13;
                                    i56 = i11;
                                    i57 = i12;
                                    lVar3 = lVar;
                                    x12 = x10;
                                    j20 = j14;
                                    z13 = z10;
                                }
                                c6994qI.Z();
                                j23 = j19;
                                c6994qI.P(-565217106);
                                if (j23 != 16) {
                                    j24 = j23;
                                    z14 = false;
                                } else {
                                    c6994qI.P(-565216333);
                                    jB = x12.b();
                                    if (jB == 16) {
                                        jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                                    }
                                    long j25 = jB;
                                    z14 = false;
                                    c6994qI.Y(false);
                                    j24 = j25;
                                }
                                c6994qI.Y(z14);
                                r10 = z14;
                                if (hVar3 != null) {
                                    r10 = hVar3.f9874a;
                                }
                                int i59 = i49 << 6;
                                int i60 = i56;
                                int i61 = i43;
                                i iVar7 = iVar3;
                                boolean z15 = z13;
                                l lVar4 = lVar3;
                                int i62 = i57;
                                S.b(str, iVar7, X.e(x12, j24, j20, pVar2, nVar2, fVar3, j21, iVar6, r10 == true ? 1 : 0, j22, 16609104), lVar4, i61, z15, i60, i62, null, c6994qI, ((i49 >> 9) & 7168) | (i16 & 126) | (i59 & 57344) | (i59 & 458752) | (i59 & 3670016) | (i59 & 29360128) | ((i16 << 18) & 1879048192), 256);
                                c6994q = c6994qI;
                                x11 = x12;
                                i53 = i56;
                                i55 = i43;
                                nVar3 = nVar2;
                                iVar5 = iVar3;
                                z12 = z13;
                                lVar2 = lVar3;
                                i54 = i57;
                                j15 = j23;
                                fVar2 = fVar3;
                                pVar3 = pVar2;
                                j18 = j22;
                                long j26 = j20;
                                iVar4 = iVar6;
                                hVar2 = hVar3;
                                j16 = j26;
                                j17 = j21;
                            } else {
                                C6994q c6994q2 = c6994qI;
                                c6994q2.I();
                                j15 = j10;
                                iVar4 = iVar2;
                                z12 = z10;
                                i53 = i11;
                                i54 = i12;
                                lVar2 = lVar;
                                x11 = x10;
                                i55 = i43;
                                nVar3 = nVar2;
                                iVar5 = iVar3;
                                j16 = j14;
                                pVar3 = pVar2;
                                fVar2 = fVar;
                                j17 = j12;
                                hVar2 = hVar;
                                j18 = j13;
                                c6994q = c6994q2;
                            }
                            s0A0 = c6994q.a0();
                            if (s0A0 != null) {
                                s0A0.f85921d = new p() { // from class: w0.Q5
                                    @Override // p308oi.p
                                    public final Object invoke(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        int iM = o.m(i13 | 1);
                                        int iM2 = o.m(i14);
                                        X x13 = x11;
                                        int i63 = i15;
                                        S5.b(str, iVar5, j15, j16, nVar3, pVar3, fVar2, j17, iVar4, hVar2, j18, i55, z12, i53, i54, lVar2, x13, (InterfaceC6988n) obj, iM, iM2, i63);
                                        return Unit.f62964a;
                                    }
                                };
                            }
                        }
                        i49 = i47 | 24576;
                        i50 = i15 & 32768;
                        if (i50 != 0) {
                            i49 |= 196608;
                        } else if ((i14 & 196608) == 0) {
                            if (c6994qI.e(i12)) {
                                i51 = 131072;
                            } else {
                                i51 = 65536;
                            }
                            i49 |= i51;
                        }
                        i52 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        if (i52 != 0) {
                            i49 |= 1572864;
                        } else if ((i14 & 1572864) == 0) {
                            i49 |= c6994qI.C(lVar) ? 1048576 : 524288;
                        }
                        if ((i14 & 12582912) != 0) {
                            if ((i15 & 131072) == 0) {
                                i30 = 8388608;
                            }
                            i49 |= i30;
                        }
                        if ((i16 & 306783379) == 306783378) {
                            z11 = true;
                        } else {
                            z11 = true;
                        }
                        if (c6994qI.s(i16 & 1, z11)) {
                            c6994qI.z0();
                            if ((i13 & 1) != 0) {
                                if (i58 != 0) {
                                    iVar3 = i.a.f14365a;
                                }
                                if (i17 != 0) {
                                    j19 = C2558y.f23311i;
                                } else {
                                    j19 = j10;
                                }
                                if (i22 != 0) {
                                    j20 = O1.p.f14409c;
                                } else {
                                    j20 = j14;
                                }
                                if (i25 != 0) {
                                    nVar2 = null;
                                }
                                if (i27 != 0) {
                                    pVar2 = null;
                                }
                                if (i29 != 0) {
                                    fVar3 = null;
                                } else {
                                    fVar3 = fVar;
                                }
                                if (i32 != 0) {
                                    j21 = O1.p.f14409c;
                                } else {
                                    j21 = j12;
                                }
                                if (i34 != 0) {
                                    iVar6 = null;
                                } else {
                                    iVar6 = iVar2;
                                }
                                if (i36 != 0) {
                                    hVar3 = null;
                                } else {
                                    hVar3 = hVar;
                                }
                                if (i39 != 0) {
                                    j22 = O1.p.f14409c;
                                } else {
                                    j22 = j13;
                                }
                                if (i42 != 0) {
                                    i43 = 1;
                                }
                                if (i45 != 0) {
                                    z13 = true;
                                } else {
                                    z13 = z10;
                                }
                                if (i48 != 0) {
                                    i56 = Log.LOG_LEVEL_OFF;
                                } else {
                                    i56 = i11;
                                }
                                if (i50 == 0) {
                                }
                                if (i52 != 0) {
                                    lVar3 = null;
                                } else {
                                    lVar3 = lVar;
                                }
                                if ((i15 & 131072) != 0) {
                                    x12 = (X) c6994qI.y(f78580a);
                                    i49 &= -29360129;
                                } else {
                                    x12 = x10;
                                }
                            } else {
                                if (i58 != 0) {
                                    iVar3 = i.a.f14365a;
                                }
                                if (i17 != 0) {
                                    j19 = C2558y.f23311i;
                                } else {
                                    j19 = j10;
                                }
                                if (i22 != 0) {
                                    j20 = O1.p.f14409c;
                                } else {
                                    j20 = j14;
                                }
                                if (i25 != 0) {
                                    nVar2 = null;
                                }
                                if (i27 != 0) {
                                    pVar2 = null;
                                }
                                if (i29 != 0) {
                                    fVar3 = null;
                                } else {
                                    fVar3 = fVar;
                                }
                                if (i32 != 0) {
                                    j21 = O1.p.f14409c;
                                } else {
                                    j21 = j12;
                                }
                                if (i34 != 0) {
                                    iVar6 = null;
                                } else {
                                    iVar6 = iVar2;
                                }
                                if (i36 != 0) {
                                    hVar3 = null;
                                } else {
                                    hVar3 = hVar;
                                }
                                if (i39 != 0) {
                                    j22 = O1.p.f14409c;
                                } else {
                                    j22 = j13;
                                }
                                if (i42 != 0) {
                                    i43 = 1;
                                }
                                if (i45 != 0) {
                                    z13 = true;
                                } else {
                                    z13 = z10;
                                }
                                if (i48 != 0) {
                                    i56 = Log.LOG_LEVEL_OFF;
                                } else {
                                    i56 = i11;
                                }
                                if (i50 == 0) {
                                }
                                if (i52 != 0) {
                                    lVar3 = null;
                                } else {
                                    lVar3 = lVar;
                                }
                                if ((i15 & 131072) != 0) {
                                    x12 = (X) c6994qI.y(f78580a);
                                    i49 &= -29360129;
                                } else {
                                    x12 = x10;
                                }
                            }
                            c6994qI.Z();
                            j23 = j19;
                            c6994qI.P(-565217106);
                            if (j23 != 16) {
                                j24 = j23;
                                z14 = false;
                            } else {
                                c6994qI.P(-565216333);
                                jB = x12.b();
                                if (jB == 16) {
                                    jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                                }
                                long j27 = jB;
                                z14 = false;
                                c6994qI.Y(false);
                                j24 = j27;
                            }
                            c6994qI.Y(z14);
                            r10 = z14;
                            if (hVar3 != null) {
                                r10 = hVar3.f9874a;
                            }
                            int i510 = i49 << 6;
                            int i63 = i56;
                            int i64 = i43;
                            i iVar8 = iVar3;
                            boolean z16 = z13;
                            l lVar5 = lVar3;
                            int i65 = i57;
                            S.b(str, iVar8, X.e(x12, j24, j20, pVar2, nVar2, fVar3, j21, iVar6, r10 == true ? 1 : 0, j22, 16609104), lVar5, i64, z16, i63, i65, null, c6994qI, ((i49 >> 9) & 7168) | (i16 & 126) | (i510 & 57344) | (i510 & 458752) | (i510 & 3670016) | (i510 & 29360128) | ((i16 << 18) & 1879048192), 256);
                            c6994q = c6994qI;
                            x11 = x12;
                            i53 = i56;
                            i55 = i43;
                            nVar3 = nVar2;
                            iVar5 = iVar3;
                            z12 = z13;
                            lVar2 = lVar3;
                            i54 = i57;
                            j15 = j23;
                            fVar2 = fVar3;
                            pVar3 = pVar2;
                            j18 = j22;
                            long j28 = j20;
                            iVar4 = iVar6;
                            hVar2 = hVar3;
                            j16 = j28;
                            j17 = j21;
                        } else {
                            C6994q c6994q3 = c6994qI;
                            c6994q3.I();
                            j15 = j10;
                            iVar4 = iVar2;
                            z12 = z10;
                            i53 = i11;
                            i54 = i12;
                            lVar2 = lVar;
                            x11 = x10;
                            i55 = i43;
                            nVar3 = nVar2;
                            iVar5 = iVar3;
                            j16 = j14;
                            pVar3 = pVar2;
                            fVar2 = fVar;
                            j17 = j12;
                            hVar2 = hVar;
                            j18 = j13;
                            c6994q = c6994q3;
                        }
                        s0A0 = c6994q.a0();
                        if (s0A0 != null) {
                            s0A0.f85921d = new p() { // from class: w0.Q5
                                @Override // p308oi.p
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iM = o.m(i13 | 1);
                                    int iM2 = o.m(i14);
                                    X x13 = x11;
                                    int i66 = i15;
                                    S5.b(str, iVar5, j15, j16, nVar3, pVar3, fVar2, j17, iVar4, hVar2, j18, i55, z12, i53, i54, lVar2, x13, (InterfaceC6988n) obj, iM, iM2, i66);
                                    return Unit.f62964a;
                                }
                            };
                        }
                    }
                    i41 |= BR.showDescription;
                    i43 = i10;
                    i45 = i15 & C.ROLE_FLAG_EASY_TO_READ;
                    if (i45 != 0) {
                        i47 = i41 | 3072;
                    } else {
                        i46 = i41;
                        if ((i14 & 3072) == 0) {
                            if (!c6994qI.c(z10)) {
                                i20 = 1024;
                            }
                            i47 = i46 | i20;
                        } else {
                            i47 = i46;
                        }
                    }
                    i48 = i15 & C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    if (i48 != 0) {
                        i49 = i47;
                        if ((i14 & 24576) == 0) {
                            if (!c6994qI.e(i11)) {
                                i23 = 8192;
                            }
                            i49 |= i23;
                        }
                        i50 = i15 & 32768;
                        if (i50 != 0) {
                            i49 |= 196608;
                        } else if ((i14 & 196608) == 0) {
                            if (c6994qI.e(i12)) {
                                i51 = 131072;
                            } else {
                                i51 = 65536;
                            }
                            i49 |= i51;
                        }
                        i52 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        if (i52 != 0) {
                            i49 |= 1572864;
                        } else if ((i14 & 1572864) == 0) {
                            i49 |= c6994qI.C(lVar) ? 1048576 : 524288;
                        }
                        if ((i14 & 12582912) != 0) {
                            if ((i15 & 131072) == 0) {
                                i30 = 8388608;
                            }
                            i49 |= i30;
                        }
                        if ((i16 & 306783379) == 306783378) {
                            z11 = true;
                        } else {
                            z11 = true;
                        }
                        if (c6994qI.s(i16 & 1, z11)) {
                            c6994qI.z0();
                            if ((i13 & 1) != 0) {
                                if (i58 != 0) {
                                    iVar3 = i.a.f14365a;
                                }
                                if (i17 != 0) {
                                    j19 = C2558y.f23311i;
                                } else {
                                    j19 = j10;
                                }
                                if (i22 != 0) {
                                    j20 = O1.p.f14409c;
                                } else {
                                    j20 = j14;
                                }
                                if (i25 != 0) {
                                    nVar2 = null;
                                }
                                if (i27 != 0) {
                                    pVar2 = null;
                                }
                                if (i29 != 0) {
                                    fVar3 = null;
                                } else {
                                    fVar3 = fVar;
                                }
                                if (i32 != 0) {
                                    j21 = O1.p.f14409c;
                                } else {
                                    j21 = j12;
                                }
                                if (i34 != 0) {
                                    iVar6 = null;
                                } else {
                                    iVar6 = iVar2;
                                }
                                if (i36 != 0) {
                                    hVar3 = null;
                                } else {
                                    hVar3 = hVar;
                                }
                                if (i39 != 0) {
                                    j22 = O1.p.f14409c;
                                } else {
                                    j22 = j13;
                                }
                                if (i42 != 0) {
                                    i43 = 1;
                                }
                                if (i45 != 0) {
                                    z13 = true;
                                } else {
                                    z13 = z10;
                                }
                                if (i48 != 0) {
                                    i56 = Log.LOG_LEVEL_OFF;
                                } else {
                                    i56 = i11;
                                }
                                if (i50 == 0) {
                                }
                                if (i52 != 0) {
                                    lVar3 = null;
                                } else {
                                    lVar3 = lVar;
                                }
                                if ((i15 & 131072) != 0) {
                                    x12 = (X) c6994qI.y(f78580a);
                                    i49 &= -29360129;
                                } else {
                                    x12 = x10;
                                }
                            } else {
                                if (i58 != 0) {
                                    iVar3 = i.a.f14365a;
                                }
                                if (i17 != 0) {
                                    j19 = C2558y.f23311i;
                                } else {
                                    j19 = j10;
                                }
                                if (i22 != 0) {
                                    j20 = O1.p.f14409c;
                                } else {
                                    j20 = j14;
                                }
                                if (i25 != 0) {
                                    nVar2 = null;
                                }
                                if (i27 != 0) {
                                    pVar2 = null;
                                }
                                if (i29 != 0) {
                                    fVar3 = null;
                                } else {
                                    fVar3 = fVar;
                                }
                                if (i32 != 0) {
                                    j21 = O1.p.f14409c;
                                } else {
                                    j21 = j12;
                                }
                                if (i34 != 0) {
                                    iVar6 = null;
                                } else {
                                    iVar6 = iVar2;
                                }
                                if (i36 != 0) {
                                    hVar3 = null;
                                } else {
                                    hVar3 = hVar;
                                }
                                if (i39 != 0) {
                                    j22 = O1.p.f14409c;
                                } else {
                                    j22 = j13;
                                }
                                if (i42 != 0) {
                                    i43 = 1;
                                }
                                if (i45 != 0) {
                                    z13 = true;
                                } else {
                                    z13 = z10;
                                }
                                if (i48 != 0) {
                                    i56 = Log.LOG_LEVEL_OFF;
                                } else {
                                    i56 = i11;
                                }
                                if (i50 == 0) {
                                }
                                if (i52 != 0) {
                                    lVar3 = null;
                                } else {
                                    lVar3 = lVar;
                                }
                                if ((i15 & 131072) != 0) {
                                    x12 = (X) c6994qI.y(f78580a);
                                    i49 &= -29360129;
                                } else {
                                    x12 = x10;
                                }
                            }
                            c6994qI.Z();
                            j23 = j19;
                            c6994qI.P(-565217106);
                            if (j23 != 16) {
                                j24 = j23;
                                z14 = false;
                            } else {
                                c6994qI.P(-565216333);
                                jB = x12.b();
                                if (jB == 16) {
                                    jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                                }
                                long j29 = jB;
                                z14 = false;
                                c6994qI.Y(false);
                                j24 = j29;
                            }
                            c6994qI.Y(z14);
                            r10 = z14;
                            if (hVar3 != null) {
                                r10 = hVar3.f9874a;
                            }
                            int i511 = i49 << 6;
                            int i66 = i56;
                            int i67 = i43;
                            i iVar9 = iVar3;
                            boolean z17 = z13;
                            l lVar6 = lVar3;
                            int i68 = i57;
                            S.b(str, iVar9, X.e(x12, j24, j20, pVar2, nVar2, fVar3, j21, iVar6, r10 == true ? 1 : 0, j22, 16609104), lVar6, i67, z17, i66, i68, null, c6994qI, ((i49 >> 9) & 7168) | (i16 & 126) | (i511 & 57344) | (i511 & 458752) | (i511 & 3670016) | (i511 & 29360128) | ((i16 << 18) & 1879048192), 256);
                            c6994q = c6994qI;
                            x11 = x12;
                            i53 = i56;
                            i55 = i43;
                            nVar3 = nVar2;
                            iVar5 = iVar3;
                            z12 = z13;
                            lVar2 = lVar3;
                            i54 = i57;
                            j15 = j23;
                            fVar2 = fVar3;
                            pVar3 = pVar2;
                            j18 = j22;
                            long j210 = j20;
                            iVar4 = iVar6;
                            hVar2 = hVar3;
                            j16 = j210;
                            j17 = j21;
                        } else {
                            C6994q c6994q4 = c6994qI;
                            c6994q4.I();
                            j15 = j10;
                            iVar4 = iVar2;
                            z12 = z10;
                            i53 = i11;
                            i54 = i12;
                            lVar2 = lVar;
                            x11 = x10;
                            i55 = i43;
                            nVar3 = nVar2;
                            iVar5 = iVar3;
                            j16 = j14;
                            pVar3 = pVar2;
                            fVar2 = fVar;
                            j17 = j12;
                            hVar2 = hVar;
                            j18 = j13;
                            c6994q = c6994q4;
                        }
                        s0A0 = c6994q.a0();
                        if (s0A0 != null) {
                            s0A0.f85921d = new p() { // from class: w0.Q5
                                @Override // p308oi.p
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iM = o.m(i13 | 1);
                                    int iM2 = o.m(i14);
                                    X x13 = x11;
                                    int i69 = i15;
                                    S5.b(str, iVar5, j15, j16, nVar3, pVar3, fVar2, j17, iVar4, hVar2, j18, i55, z12, i53, i54, lVar2, x13, (InterfaceC6988n) obj, iM, iM2, i69);
                                    return Unit.f62964a;
                                }
                            };
                        }
                    }
                    i49 = i47 | 24576;
                    i50 = i15 & 32768;
                    if (i50 != 0) {
                        i49 |= 196608;
                    } else if ((i14 & 196608) == 0) {
                        if (c6994qI.e(i12)) {
                            i51 = 131072;
                        } else {
                            i51 = 65536;
                        }
                        i49 |= i51;
                    }
                    i52 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    if (i52 != 0) {
                        i49 |= 1572864;
                    } else if ((i14 & 1572864) == 0) {
                        i49 |= c6994qI.C(lVar) ? 1048576 : 524288;
                    }
                    if ((i14 & 12582912) != 0) {
                        if ((i15 & 131072) == 0) {
                            i30 = 8388608;
                        }
                        i49 |= i30;
                    }
                    if ((i16 & 306783379) == 306783378) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    if (c6994qI.s(i16 & 1, z11)) {
                        c6994qI.z0();
                        if ((i13 & 1) != 0) {
                            if (i58 != 0) {
                                iVar3 = i.a.f14365a;
                            }
                            if (i17 != 0) {
                                j19 = C2558y.f23311i;
                            } else {
                                j19 = j10;
                            }
                            if (i22 != 0) {
                                j20 = O1.p.f14409c;
                            } else {
                                j20 = j14;
                            }
                            if (i25 != 0) {
                                nVar2 = null;
                            }
                            if (i27 != 0) {
                                pVar2 = null;
                            }
                            if (i29 != 0) {
                                fVar3 = null;
                            } else {
                                fVar3 = fVar;
                            }
                            if (i32 != 0) {
                                j21 = O1.p.f14409c;
                            } else {
                                j21 = j12;
                            }
                            if (i34 != 0) {
                                iVar6 = null;
                            } else {
                                iVar6 = iVar2;
                            }
                            if (i36 != 0) {
                                hVar3 = null;
                            } else {
                                hVar3 = hVar;
                            }
                            if (i39 != 0) {
                                j22 = O1.p.f14409c;
                            } else {
                                j22 = j13;
                            }
                            if (i42 != 0) {
                                i43 = 1;
                            }
                            if (i45 != 0) {
                                z13 = true;
                            } else {
                                z13 = z10;
                            }
                            if (i48 != 0) {
                                i56 = Log.LOG_LEVEL_OFF;
                            } else {
                                i56 = i11;
                            }
                            if (i50 == 0) {
                            }
                            if (i52 != 0) {
                                lVar3 = null;
                            } else {
                                lVar3 = lVar;
                            }
                            if ((i15 & 131072) != 0) {
                                x12 = (X) c6994qI.y(f78580a);
                                i49 &= -29360129;
                            } else {
                                x12 = x10;
                            }
                        } else {
                            if (i58 != 0) {
                                iVar3 = i.a.f14365a;
                            }
                            if (i17 != 0) {
                                j19 = C2558y.f23311i;
                            } else {
                                j19 = j10;
                            }
                            if (i22 != 0) {
                                j20 = O1.p.f14409c;
                            } else {
                                j20 = j14;
                            }
                            if (i25 != 0) {
                                nVar2 = null;
                            }
                            if (i27 != 0) {
                                pVar2 = null;
                            }
                            if (i29 != 0) {
                                fVar3 = null;
                            } else {
                                fVar3 = fVar;
                            }
                            if (i32 != 0) {
                                j21 = O1.p.f14409c;
                            } else {
                                j21 = j12;
                            }
                            if (i34 != 0) {
                                iVar6 = null;
                            } else {
                                iVar6 = iVar2;
                            }
                            if (i36 != 0) {
                                hVar3 = null;
                            } else {
                                hVar3 = hVar;
                            }
                            if (i39 != 0) {
                                j22 = O1.p.f14409c;
                            } else {
                                j22 = j13;
                            }
                            if (i42 != 0) {
                                i43 = 1;
                            }
                            if (i45 != 0) {
                                z13 = true;
                            } else {
                                z13 = z10;
                            }
                            if (i48 != 0) {
                                i56 = Log.LOG_LEVEL_OFF;
                            } else {
                                i56 = i11;
                            }
                            if (i50 == 0) {
                            }
                            if (i52 != 0) {
                                lVar3 = null;
                            } else {
                                lVar3 = lVar;
                            }
                            if ((i15 & 131072) != 0) {
                                x12 = (X) c6994qI.y(f78580a);
                                i49 &= -29360129;
                            } else {
                                x12 = x10;
                            }
                        }
                        c6994qI.Z();
                        j23 = j19;
                        c6994qI.P(-565217106);
                        if (j23 != 16) {
                            j24 = j23;
                            z14 = false;
                        } else {
                            c6994qI.P(-565216333);
                            jB = x12.b();
                            if (jB == 16) {
                                jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                            }
                            long j211 = jB;
                            z14 = false;
                            c6994qI.Y(false);
                            j24 = j211;
                        }
                        c6994qI.Y(z14);
                        r10 = z14;
                        if (hVar3 != null) {
                            r10 = hVar3.f9874a;
                        }
                        int i512 = i49 << 6;
                        int i69 = i56;
                        int i610 = i43;
                        i iVar10 = iVar3;
                        boolean z18 = z13;
                        l lVar7 = lVar3;
                        int i611 = i57;
                        S.b(str, iVar10, X.e(x12, j24, j20, pVar2, nVar2, fVar3, j21, iVar6, r10 == true ? 1 : 0, j22, 16609104), lVar7, i610, z18, i69, i611, null, c6994qI, ((i49 >> 9) & 7168) | (i16 & 126) | (i512 & 57344) | (i512 & 458752) | (i512 & 3670016) | (i512 & 29360128) | ((i16 << 18) & 1879048192), 256);
                        c6994q = c6994qI;
                        x11 = x12;
                        i53 = i56;
                        i55 = i43;
                        nVar3 = nVar2;
                        iVar5 = iVar3;
                        z12 = z13;
                        lVar2 = lVar3;
                        i54 = i57;
                        j15 = j23;
                        fVar2 = fVar3;
                        pVar3 = pVar2;
                        j18 = j22;
                        long j212 = j20;
                        iVar4 = iVar6;
                        hVar2 = hVar3;
                        j16 = j212;
                        j17 = j21;
                    } else {
                        C6994q c6994q5 = c6994qI;
                        c6994q5.I();
                        j15 = j10;
                        iVar4 = iVar2;
                        z12 = z10;
                        i53 = i11;
                        i54 = i12;
                        lVar2 = lVar;
                        x11 = x10;
                        i55 = i43;
                        nVar3 = nVar2;
                        iVar5 = iVar3;
                        j16 = j14;
                        pVar3 = pVar2;
                        fVar2 = fVar;
                        j17 = j12;
                        hVar2 = hVar;
                        j18 = j13;
                        c6994q = c6994q5;
                    }
                    s0A0 = c6994q.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p() { // from class: w0.Q5
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = o.m(i13 | 1);
                                int iM2 = o.m(i14);
                                X x13 = x11;
                                int i612 = i15;
                                S5.b(str, iVar5, j15, j16, nVar3, pVar3, fVar2, j17, iVar4, hVar2, j18, i55, z12, i53, i54, lVar2, x13, (InterfaceC6988n) obj, iM, iM2, i612);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i16 |= C.ENCODING_PCM_32BIT;
                i36 = i15 & 1024;
                if (i36 != 0) {
                    i37 = i14 | 6;
                } else if ((i14 & 6) == 0) {
                    if (c6994qI.O(hVar)) {
                        i38 = 4;
                    } else {
                        i38 = 2;
                    }
                    i37 = i14 | i38;
                } else {
                    i37 = i14;
                }
                i39 = i15 & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                if (i39 != 0) {
                    i37 |= 48;
                } else if ((i14 & 48) == 0) {
                    if (c6994qI.f(j13)) {
                        i40 = 32;
                    } else {
                        i40 = 16;
                    }
                    i37 |= i40;
                }
                i41 = i37;
                i42 = i15 & 4096;
                if (i42 != 0) {
                    if ((i14 & BR.showDescription) == 0) {
                        i43 = i10;
                        if (c6994qI.e(i43)) {
                            i44 = 256;
                        } else {
                            i44 = 128;
                        }
                        i41 |= i44;
                    }
                    i45 = i15 & C.ROLE_FLAG_EASY_TO_READ;
                    if (i45 != 0) {
                        i47 = i41 | 3072;
                    } else {
                        i46 = i41;
                        if ((i14 & 3072) == 0) {
                            if (!c6994qI.c(z10)) {
                                i20 = 1024;
                            }
                            i47 = i46 | i20;
                        } else {
                            i47 = i46;
                        }
                    }
                    i48 = i15 & C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    if (i48 != 0) {
                        i49 = i47;
                        if ((i14 & 24576) == 0) {
                            if (!c6994qI.e(i11)) {
                                i23 = 8192;
                            }
                            i49 |= i23;
                        }
                        i50 = i15 & 32768;
                        if (i50 != 0) {
                            i49 |= 196608;
                        } else if ((i14 & 196608) == 0) {
                            if (c6994qI.e(i12)) {
                                i51 = 131072;
                            } else {
                                i51 = 65536;
                            }
                            i49 |= i51;
                        }
                        i52 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        if (i52 != 0) {
                            i49 |= 1572864;
                        } else if ((i14 & 1572864) == 0) {
                            i49 |= c6994qI.C(lVar) ? 1048576 : 524288;
                        }
                        if ((i14 & 12582912) != 0) {
                            if ((i15 & 131072) == 0) {
                                i30 = 8388608;
                            }
                            i49 |= i30;
                        }
                        if ((i16 & 306783379) == 306783378) {
                            z11 = true;
                        } else {
                            z11 = true;
                        }
                        if (c6994qI.s(i16 & 1, z11)) {
                            c6994qI.z0();
                            if ((i13 & 1) != 0) {
                                if (i58 != 0) {
                                    iVar3 = i.a.f14365a;
                                }
                                if (i17 != 0) {
                                    j19 = C2558y.f23311i;
                                } else {
                                    j19 = j10;
                                }
                                if (i22 != 0) {
                                    j20 = O1.p.f14409c;
                                } else {
                                    j20 = j14;
                                }
                                if (i25 != 0) {
                                    nVar2 = null;
                                }
                                if (i27 != 0) {
                                    pVar2 = null;
                                }
                                if (i29 != 0) {
                                    fVar3 = null;
                                } else {
                                    fVar3 = fVar;
                                }
                                if (i32 != 0) {
                                    j21 = O1.p.f14409c;
                                } else {
                                    j21 = j12;
                                }
                                if (i34 != 0) {
                                    iVar6 = null;
                                } else {
                                    iVar6 = iVar2;
                                }
                                if (i36 != 0) {
                                    hVar3 = null;
                                } else {
                                    hVar3 = hVar;
                                }
                                if (i39 != 0) {
                                    j22 = O1.p.f14409c;
                                } else {
                                    j22 = j13;
                                }
                                if (i42 != 0) {
                                    i43 = 1;
                                }
                                if (i45 != 0) {
                                    z13 = true;
                                } else {
                                    z13 = z10;
                                }
                                if (i48 != 0) {
                                    i56 = Log.LOG_LEVEL_OFF;
                                } else {
                                    i56 = i11;
                                }
                                if (i50 == 0) {
                                }
                                if (i52 != 0) {
                                    lVar3 = null;
                                } else {
                                    lVar3 = lVar;
                                }
                                if ((i15 & 131072) != 0) {
                                    x12 = (X) c6994qI.y(f78580a);
                                    i49 &= -29360129;
                                } else {
                                    x12 = x10;
                                }
                            } else {
                                if (i58 != 0) {
                                    iVar3 = i.a.f14365a;
                                }
                                if (i17 != 0) {
                                    j19 = C2558y.f23311i;
                                } else {
                                    j19 = j10;
                                }
                                if (i22 != 0) {
                                    j20 = O1.p.f14409c;
                                } else {
                                    j20 = j14;
                                }
                                if (i25 != 0) {
                                    nVar2 = null;
                                }
                                if (i27 != 0) {
                                    pVar2 = null;
                                }
                                if (i29 != 0) {
                                    fVar3 = null;
                                } else {
                                    fVar3 = fVar;
                                }
                                if (i32 != 0) {
                                    j21 = O1.p.f14409c;
                                } else {
                                    j21 = j12;
                                }
                                if (i34 != 0) {
                                    iVar6 = null;
                                } else {
                                    iVar6 = iVar2;
                                }
                                if (i36 != 0) {
                                    hVar3 = null;
                                } else {
                                    hVar3 = hVar;
                                }
                                if (i39 != 0) {
                                    j22 = O1.p.f14409c;
                                } else {
                                    j22 = j13;
                                }
                                if (i42 != 0) {
                                    i43 = 1;
                                }
                                if (i45 != 0) {
                                    z13 = true;
                                } else {
                                    z13 = z10;
                                }
                                if (i48 != 0) {
                                    i56 = Log.LOG_LEVEL_OFF;
                                } else {
                                    i56 = i11;
                                }
                                if (i50 == 0) {
                                }
                                if (i52 != 0) {
                                    lVar3 = null;
                                } else {
                                    lVar3 = lVar;
                                }
                                if ((i15 & 131072) != 0) {
                                    x12 = (X) c6994qI.y(f78580a);
                                    i49 &= -29360129;
                                } else {
                                    x12 = x10;
                                }
                            }
                            c6994qI.Z();
                            j23 = j19;
                            c6994qI.P(-565217106);
                            if (j23 != 16) {
                                j24 = j23;
                                z14 = false;
                            } else {
                                c6994qI.P(-565216333);
                                jB = x12.b();
                                if (jB == 16) {
                                    jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                                }
                                long j213 = jB;
                                z14 = false;
                                c6994qI.Y(false);
                                j24 = j213;
                            }
                            c6994qI.Y(z14);
                            r10 = z14;
                            if (hVar3 != null) {
                                r10 = hVar3.f9874a;
                            }
                            int i513 = i49 << 6;
                            int i612 = i56;
                            int i613 = i43;
                            i iVar11 = iVar3;
                            boolean z19 = z13;
                            l lVar8 = lVar3;
                            int i614 = i57;
                            S.b(str, iVar11, X.e(x12, j24, j20, pVar2, nVar2, fVar3, j21, iVar6, r10 == true ? 1 : 0, j22, 16609104), lVar8, i613, z19, i612, i614, null, c6994qI, ((i49 >> 9) & 7168) | (i16 & 126) | (i513 & 57344) | (i513 & 458752) | (i513 & 3670016) | (i513 & 29360128) | ((i16 << 18) & 1879048192), 256);
                            c6994q = c6994qI;
                            x11 = x12;
                            i53 = i56;
                            i55 = i43;
                            nVar3 = nVar2;
                            iVar5 = iVar3;
                            z12 = z13;
                            lVar2 = lVar3;
                            i54 = i57;
                            j15 = j23;
                            fVar2 = fVar3;
                            pVar3 = pVar2;
                            j18 = j22;
                            long j214 = j20;
                            iVar4 = iVar6;
                            hVar2 = hVar3;
                            j16 = j214;
                            j17 = j21;
                        } else {
                            C6994q c6994q6 = c6994qI;
                            c6994q6.I();
                            j15 = j10;
                            iVar4 = iVar2;
                            z12 = z10;
                            i53 = i11;
                            i54 = i12;
                            lVar2 = lVar;
                            x11 = x10;
                            i55 = i43;
                            nVar3 = nVar2;
                            iVar5 = iVar3;
                            j16 = j14;
                            pVar3 = pVar2;
                            fVar2 = fVar;
                            j17 = j12;
                            hVar2 = hVar;
                            j18 = j13;
                            c6994q = c6994q6;
                        }
                        s0A0 = c6994q.a0();
                        if (s0A0 != null) {
                            s0A0.f85921d = new p() { // from class: w0.Q5
                                @Override // p308oi.p
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iM = o.m(i13 | 1);
                                    int iM2 = o.m(i14);
                                    X x13 = x11;
                                    int i615 = i15;
                                    S5.b(str, iVar5, j15, j16, nVar3, pVar3, fVar2, j17, iVar4, hVar2, j18, i55, z12, i53, i54, lVar2, x13, (InterfaceC6988n) obj, iM, iM2, i615);
                                    return Unit.f62964a;
                                }
                            };
                        }
                    }
                    i49 = i47 | 24576;
                    i50 = i15 & 32768;
                    if (i50 != 0) {
                        i49 |= 196608;
                    } else if ((i14 & 196608) == 0) {
                        if (c6994qI.e(i12)) {
                            i51 = 131072;
                        } else {
                            i51 = 65536;
                        }
                        i49 |= i51;
                    }
                    i52 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    if (i52 != 0) {
                        i49 |= 1572864;
                    } else if ((i14 & 1572864) == 0) {
                        i49 |= c6994qI.C(lVar) ? 1048576 : 524288;
                    }
                    if ((i14 & 12582912) != 0) {
                        if ((i15 & 131072) == 0) {
                            i30 = 8388608;
                        }
                        i49 |= i30;
                    }
                    if ((i16 & 306783379) == 306783378) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    if (c6994qI.s(i16 & 1, z11)) {
                        c6994qI.z0();
                        if ((i13 & 1) != 0) {
                            if (i58 != 0) {
                                iVar3 = i.a.f14365a;
                            }
                            if (i17 != 0) {
                                j19 = C2558y.f23311i;
                            } else {
                                j19 = j10;
                            }
                            if (i22 != 0) {
                                j20 = O1.p.f14409c;
                            } else {
                                j20 = j14;
                            }
                            if (i25 != 0) {
                                nVar2 = null;
                            }
                            if (i27 != 0) {
                                pVar2 = null;
                            }
                            if (i29 != 0) {
                                fVar3 = null;
                            } else {
                                fVar3 = fVar;
                            }
                            if (i32 != 0) {
                                j21 = O1.p.f14409c;
                            } else {
                                j21 = j12;
                            }
                            if (i34 != 0) {
                                iVar6 = null;
                            } else {
                                iVar6 = iVar2;
                            }
                            if (i36 != 0) {
                                hVar3 = null;
                            } else {
                                hVar3 = hVar;
                            }
                            if (i39 != 0) {
                                j22 = O1.p.f14409c;
                            } else {
                                j22 = j13;
                            }
                            if (i42 != 0) {
                                i43 = 1;
                            }
                            if (i45 != 0) {
                                z13 = true;
                            } else {
                                z13 = z10;
                            }
                            if (i48 != 0) {
                                i56 = Log.LOG_LEVEL_OFF;
                            } else {
                                i56 = i11;
                            }
                            if (i50 == 0) {
                            }
                            if (i52 != 0) {
                                lVar3 = null;
                            } else {
                                lVar3 = lVar;
                            }
                            if ((i15 & 131072) != 0) {
                                x12 = (X) c6994qI.y(f78580a);
                                i49 &= -29360129;
                            } else {
                                x12 = x10;
                            }
                        } else {
                            if (i58 != 0) {
                                iVar3 = i.a.f14365a;
                            }
                            if (i17 != 0) {
                                j19 = C2558y.f23311i;
                            } else {
                                j19 = j10;
                            }
                            if (i22 != 0) {
                                j20 = O1.p.f14409c;
                            } else {
                                j20 = j14;
                            }
                            if (i25 != 0) {
                                nVar2 = null;
                            }
                            if (i27 != 0) {
                                pVar2 = null;
                            }
                            if (i29 != 0) {
                                fVar3 = null;
                            } else {
                                fVar3 = fVar;
                            }
                            if (i32 != 0) {
                                j21 = O1.p.f14409c;
                            } else {
                                j21 = j12;
                            }
                            if (i34 != 0) {
                                iVar6 = null;
                            } else {
                                iVar6 = iVar2;
                            }
                            if (i36 != 0) {
                                hVar3 = null;
                            } else {
                                hVar3 = hVar;
                            }
                            if (i39 != 0) {
                                j22 = O1.p.f14409c;
                            } else {
                                j22 = j13;
                            }
                            if (i42 != 0) {
                                i43 = 1;
                            }
                            if (i45 != 0) {
                                z13 = true;
                            } else {
                                z13 = z10;
                            }
                            if (i48 != 0) {
                                i56 = Log.LOG_LEVEL_OFF;
                            } else {
                                i56 = i11;
                            }
                            if (i50 == 0) {
                            }
                            if (i52 != 0) {
                                lVar3 = null;
                            } else {
                                lVar3 = lVar;
                            }
                            if ((i15 & 131072) != 0) {
                                x12 = (X) c6994qI.y(f78580a);
                                i49 &= -29360129;
                            } else {
                                x12 = x10;
                            }
                        }
                        c6994qI.Z();
                        j23 = j19;
                        c6994qI.P(-565217106);
                        if (j23 != 16) {
                            j24 = j23;
                            z14 = false;
                        } else {
                            c6994qI.P(-565216333);
                            jB = x12.b();
                            if (jB == 16) {
                                jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                            }
                            long j215 = jB;
                            z14 = false;
                            c6994qI.Y(false);
                            j24 = j215;
                        }
                        c6994qI.Y(z14);
                        r10 = z14;
                        if (hVar3 != null) {
                            r10 = hVar3.f9874a;
                        }
                        int i514 = i49 << 6;
                        int i615 = i56;
                        int i616 = i43;
                        i iVar12 = iVar3;
                        boolean z110 = z13;
                        l lVar9 = lVar3;
                        int i617 = i57;
                        S.b(str, iVar12, X.e(x12, j24, j20, pVar2, nVar2, fVar3, j21, iVar6, r10 == true ? 1 : 0, j22, 16609104), lVar9, i616, z110, i615, i617, null, c6994qI, ((i49 >> 9) & 7168) | (i16 & 126) | (i514 & 57344) | (i514 & 458752) | (i514 & 3670016) | (i514 & 29360128) | ((i16 << 18) & 1879048192), 256);
                        c6994q = c6994qI;
                        x11 = x12;
                        i53 = i56;
                        i55 = i43;
                        nVar3 = nVar2;
                        iVar5 = iVar3;
                        z12 = z13;
                        lVar2 = lVar3;
                        i54 = i57;
                        j15 = j23;
                        fVar2 = fVar3;
                        pVar3 = pVar2;
                        j18 = j22;
                        long j216 = j20;
                        iVar4 = iVar6;
                        hVar2 = hVar3;
                        j16 = j216;
                        j17 = j21;
                    } else {
                        C6994q c6994q7 = c6994qI;
                        c6994q7.I();
                        j15 = j10;
                        iVar4 = iVar2;
                        z12 = z10;
                        i53 = i11;
                        i54 = i12;
                        lVar2 = lVar;
                        x11 = x10;
                        i55 = i43;
                        nVar3 = nVar2;
                        iVar5 = iVar3;
                        j16 = j14;
                        pVar3 = pVar2;
                        fVar2 = fVar;
                        j17 = j12;
                        hVar2 = hVar;
                        j18 = j13;
                        c6994q = c6994q7;
                    }
                    s0A0 = c6994q.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p() { // from class: w0.Q5
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = o.m(i13 | 1);
                                int iM2 = o.m(i14);
                                X x13 = x11;
                                int i618 = i15;
                                S5.b(str, iVar5, j15, j16, nVar3, pVar3, fVar2, j17, iVar4, hVar2, j18, i55, z12, i53, i54, lVar2, x13, (InterfaceC6988n) obj, iM, iM2, i618);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i41 |= BR.showDescription;
                i43 = i10;
                i45 = i15 & C.ROLE_FLAG_EASY_TO_READ;
                if (i45 != 0) {
                    i47 = i41 | 3072;
                } else {
                    i46 = i41;
                    if ((i14 & 3072) == 0) {
                        if (!c6994qI.c(z10)) {
                            i20 = 1024;
                        }
                        i47 = i46 | i20;
                    } else {
                        i47 = i46;
                    }
                }
                i48 = i15 & C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                if (i48 != 0) {
                    i49 = i47;
                    if ((i14 & 24576) == 0) {
                        if (!c6994qI.e(i11)) {
                            i23 = 8192;
                        }
                        i49 |= i23;
                    }
                    i50 = i15 & 32768;
                    if (i50 != 0) {
                        i49 |= 196608;
                    } else if ((i14 & 196608) == 0) {
                        if (c6994qI.e(i12)) {
                            i51 = 131072;
                        } else {
                            i51 = 65536;
                        }
                        i49 |= i51;
                    }
                    i52 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    if (i52 != 0) {
                        i49 |= 1572864;
                    } else if ((i14 & 1572864) == 0) {
                        i49 |= c6994qI.C(lVar) ? 1048576 : 524288;
                    }
                    if ((i14 & 12582912) != 0) {
                        if ((i15 & 131072) == 0) {
                            i30 = 8388608;
                        }
                        i49 |= i30;
                    }
                    if ((i16 & 306783379) == 306783378) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    if (c6994qI.s(i16 & 1, z11)) {
                        c6994qI.z0();
                        if ((i13 & 1) != 0) {
                            if (i58 != 0) {
                                iVar3 = i.a.f14365a;
                            }
                            if (i17 != 0) {
                                j19 = C2558y.f23311i;
                            } else {
                                j19 = j10;
                            }
                            if (i22 != 0) {
                                j20 = O1.p.f14409c;
                            } else {
                                j20 = j14;
                            }
                            if (i25 != 0) {
                                nVar2 = null;
                            }
                            if (i27 != 0) {
                                pVar2 = null;
                            }
                            if (i29 != 0) {
                                fVar3 = null;
                            } else {
                                fVar3 = fVar;
                            }
                            if (i32 != 0) {
                                j21 = O1.p.f14409c;
                            } else {
                                j21 = j12;
                            }
                            if (i34 != 0) {
                                iVar6 = null;
                            } else {
                                iVar6 = iVar2;
                            }
                            if (i36 != 0) {
                                hVar3 = null;
                            } else {
                                hVar3 = hVar;
                            }
                            if (i39 != 0) {
                                j22 = O1.p.f14409c;
                            } else {
                                j22 = j13;
                            }
                            if (i42 != 0) {
                                i43 = 1;
                            }
                            if (i45 != 0) {
                                z13 = true;
                            } else {
                                z13 = z10;
                            }
                            if (i48 != 0) {
                                i56 = Log.LOG_LEVEL_OFF;
                            } else {
                                i56 = i11;
                            }
                            if (i50 == 0) {
                            }
                            if (i52 != 0) {
                                lVar3 = null;
                            } else {
                                lVar3 = lVar;
                            }
                            if ((i15 & 131072) != 0) {
                                x12 = (X) c6994qI.y(f78580a);
                                i49 &= -29360129;
                            } else {
                                x12 = x10;
                            }
                        } else {
                            if (i58 != 0) {
                                iVar3 = i.a.f14365a;
                            }
                            if (i17 != 0) {
                                j19 = C2558y.f23311i;
                            } else {
                                j19 = j10;
                            }
                            if (i22 != 0) {
                                j20 = O1.p.f14409c;
                            } else {
                                j20 = j14;
                            }
                            if (i25 != 0) {
                                nVar2 = null;
                            }
                            if (i27 != 0) {
                                pVar2 = null;
                            }
                            if (i29 != 0) {
                                fVar3 = null;
                            } else {
                                fVar3 = fVar;
                            }
                            if (i32 != 0) {
                                j21 = O1.p.f14409c;
                            } else {
                                j21 = j12;
                            }
                            if (i34 != 0) {
                                iVar6 = null;
                            } else {
                                iVar6 = iVar2;
                            }
                            if (i36 != 0) {
                                hVar3 = null;
                            } else {
                                hVar3 = hVar;
                            }
                            if (i39 != 0) {
                                j22 = O1.p.f14409c;
                            } else {
                                j22 = j13;
                            }
                            if (i42 != 0) {
                                i43 = 1;
                            }
                            if (i45 != 0) {
                                z13 = true;
                            } else {
                                z13 = z10;
                            }
                            if (i48 != 0) {
                                i56 = Log.LOG_LEVEL_OFF;
                            } else {
                                i56 = i11;
                            }
                            if (i50 == 0) {
                            }
                            if (i52 != 0) {
                                lVar3 = null;
                            } else {
                                lVar3 = lVar;
                            }
                            if ((i15 & 131072) != 0) {
                                x12 = (X) c6994qI.y(f78580a);
                                i49 &= -29360129;
                            } else {
                                x12 = x10;
                            }
                        }
                        c6994qI.Z();
                        j23 = j19;
                        c6994qI.P(-565217106);
                        if (j23 != 16) {
                            j24 = j23;
                            z14 = false;
                        } else {
                            c6994qI.P(-565216333);
                            jB = x12.b();
                            if (jB == 16) {
                                jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                            }
                            long j217 = jB;
                            z14 = false;
                            c6994qI.Y(false);
                            j24 = j217;
                        }
                        c6994qI.Y(z14);
                        r10 = z14;
                        if (hVar3 != null) {
                            r10 = hVar3.f9874a;
                        }
                        int i515 = i49 << 6;
                        int i618 = i56;
                        int i619 = i43;
                        i iVar13 = iVar3;
                        boolean z111 = z13;
                        l lVar10 = lVar3;
                        int i6110 = i57;
                        S.b(str, iVar13, X.e(x12, j24, j20, pVar2, nVar2, fVar3, j21, iVar6, r10 == true ? 1 : 0, j22, 16609104), lVar10, i619, z111, i618, i6110, null, c6994qI, ((i49 >> 9) & 7168) | (i16 & 126) | (i515 & 57344) | (i515 & 458752) | (i515 & 3670016) | (i515 & 29360128) | ((i16 << 18) & 1879048192), 256);
                        c6994q = c6994qI;
                        x11 = x12;
                        i53 = i56;
                        i55 = i43;
                        nVar3 = nVar2;
                        iVar5 = iVar3;
                        z12 = z13;
                        lVar2 = lVar3;
                        i54 = i57;
                        j15 = j23;
                        fVar2 = fVar3;
                        pVar3 = pVar2;
                        j18 = j22;
                        long j218 = j20;
                        iVar4 = iVar6;
                        hVar2 = hVar3;
                        j16 = j218;
                        j17 = j21;
                    } else {
                        C6994q c6994q8 = c6994qI;
                        c6994q8.I();
                        j15 = j10;
                        iVar4 = iVar2;
                        z12 = z10;
                        i53 = i11;
                        i54 = i12;
                        lVar2 = lVar;
                        x11 = x10;
                        i55 = i43;
                        nVar3 = nVar2;
                        iVar5 = iVar3;
                        j16 = j14;
                        pVar3 = pVar2;
                        fVar2 = fVar;
                        j17 = j12;
                        hVar2 = hVar;
                        j18 = j13;
                        c6994q = c6994q8;
                    }
                    s0A0 = c6994q.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p() { // from class: w0.Q5
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = o.m(i13 | 1);
                                int iM2 = o.m(i14);
                                X x13 = x11;
                                int i6111 = i15;
                                S5.b(str, iVar5, j15, j16, nVar3, pVar3, fVar2, j17, iVar4, hVar2, j18, i55, z12, i53, i54, lVar2, x13, (InterfaceC6988n) obj, iM, iM2, i6111);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i49 = i47 | 24576;
                i50 = i15 & 32768;
                if (i50 != 0) {
                    i49 |= 196608;
                } else if ((i14 & 196608) == 0) {
                    if (c6994qI.e(i12)) {
                        i51 = 131072;
                    } else {
                        i51 = 65536;
                    }
                    i49 |= i51;
                }
                i52 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
                if (i52 != 0) {
                    i49 |= 1572864;
                } else if ((i14 & 1572864) == 0) {
                    i49 |= c6994qI.C(lVar) ? 1048576 : 524288;
                }
                if ((i14 & 12582912) != 0) {
                    if ((i15 & 131072) == 0) {
                        i30 = 8388608;
                    }
                    i49 |= i30;
                }
                if ((i16 & 306783379) == 306783378) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                if (c6994qI.s(i16 & 1, z11)) {
                    c6994qI.z0();
                    if ((i13 & 1) != 0) {
                        if (i58 != 0) {
                            iVar3 = i.a.f14365a;
                        }
                        if (i17 != 0) {
                            j19 = C2558y.f23311i;
                        } else {
                            j19 = j10;
                        }
                        if (i22 != 0) {
                            j20 = O1.p.f14409c;
                        } else {
                            j20 = j14;
                        }
                        if (i25 != 0) {
                            nVar2 = null;
                        }
                        if (i27 != 0) {
                            pVar2 = null;
                        }
                        if (i29 != 0) {
                            fVar3 = null;
                        } else {
                            fVar3 = fVar;
                        }
                        if (i32 != 0) {
                            j21 = O1.p.f14409c;
                        } else {
                            j21 = j12;
                        }
                        if (i34 != 0) {
                            iVar6 = null;
                        } else {
                            iVar6 = iVar2;
                        }
                        if (i36 != 0) {
                            hVar3 = null;
                        } else {
                            hVar3 = hVar;
                        }
                        if (i39 != 0) {
                            j22 = O1.p.f14409c;
                        } else {
                            j22 = j13;
                        }
                        if (i42 != 0) {
                            i43 = 1;
                        }
                        if (i45 != 0) {
                            z13 = true;
                        } else {
                            z13 = z10;
                        }
                        if (i48 != 0) {
                            i56 = Log.LOG_LEVEL_OFF;
                        } else {
                            i56 = i11;
                        }
                        if (i50 == 0) {
                        }
                        if (i52 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar;
                        }
                        if ((i15 & 131072) != 0) {
                            x12 = (X) c6994qI.y(f78580a);
                            i49 &= -29360129;
                        } else {
                            x12 = x10;
                        }
                    } else {
                        if (i58 != 0) {
                            iVar3 = i.a.f14365a;
                        }
                        if (i17 != 0) {
                            j19 = C2558y.f23311i;
                        } else {
                            j19 = j10;
                        }
                        if (i22 != 0) {
                            j20 = O1.p.f14409c;
                        } else {
                            j20 = j14;
                        }
                        if (i25 != 0) {
                            nVar2 = null;
                        }
                        if (i27 != 0) {
                            pVar2 = null;
                        }
                        if (i29 != 0) {
                            fVar3 = null;
                        } else {
                            fVar3 = fVar;
                        }
                        if (i32 != 0) {
                            j21 = O1.p.f14409c;
                        } else {
                            j21 = j12;
                        }
                        if (i34 != 0) {
                            iVar6 = null;
                        } else {
                            iVar6 = iVar2;
                        }
                        if (i36 != 0) {
                            hVar3 = null;
                        } else {
                            hVar3 = hVar;
                        }
                        if (i39 != 0) {
                            j22 = O1.p.f14409c;
                        } else {
                            j22 = j13;
                        }
                        if (i42 != 0) {
                            i43 = 1;
                        }
                        if (i45 != 0) {
                            z13 = true;
                        } else {
                            z13 = z10;
                        }
                        if (i48 != 0) {
                            i56 = Log.LOG_LEVEL_OFF;
                        } else {
                            i56 = i11;
                        }
                        if (i50 == 0) {
                        }
                        if (i52 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar;
                        }
                        if ((i15 & 131072) != 0) {
                            x12 = (X) c6994qI.y(f78580a);
                            i49 &= -29360129;
                        } else {
                            x12 = x10;
                        }
                    }
                    c6994qI.Z();
                    j23 = j19;
                    c6994qI.P(-565217106);
                    if (j23 != 16) {
                        j24 = j23;
                        z14 = false;
                    } else {
                        c6994qI.P(-565216333);
                        jB = x12.b();
                        if (jB == 16) {
                            jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                        }
                        long j219 = jB;
                        z14 = false;
                        c6994qI.Y(false);
                        j24 = j219;
                    }
                    c6994qI.Y(z14);
                    r10 = z14;
                    if (hVar3 != null) {
                        r10 = hVar3.f9874a;
                    }
                    int i516 = i49 << 6;
                    int i6111 = i56;
                    int i6112 = i43;
                    i iVar14 = iVar3;
                    boolean z112 = z13;
                    l lVar11 = lVar3;
                    int i6113 = i57;
                    S.b(str, iVar14, X.e(x12, j24, j20, pVar2, nVar2, fVar3, j21, iVar6, r10 == true ? 1 : 0, j22, 16609104), lVar11, i6112, z112, i6111, i6113, null, c6994qI, ((i49 >> 9) & 7168) | (i16 & 126) | (i516 & 57344) | (i516 & 458752) | (i516 & 3670016) | (i516 & 29360128) | ((i16 << 18) & 1879048192), 256);
                    c6994q = c6994qI;
                    x11 = x12;
                    i53 = i56;
                    i55 = i43;
                    nVar3 = nVar2;
                    iVar5 = iVar3;
                    z12 = z13;
                    lVar2 = lVar3;
                    i54 = i57;
                    j15 = j23;
                    fVar2 = fVar3;
                    pVar3 = pVar2;
                    j18 = j22;
                    long j2110 = j20;
                    iVar4 = iVar6;
                    hVar2 = hVar3;
                    j16 = j2110;
                    j17 = j21;
                } else {
                    C6994q c6994q9 = c6994qI;
                    c6994q9.I();
                    j15 = j10;
                    iVar4 = iVar2;
                    z12 = z10;
                    i53 = i11;
                    i54 = i12;
                    lVar2 = lVar;
                    x11 = x10;
                    i55 = i43;
                    nVar3 = nVar2;
                    iVar5 = iVar3;
                    j16 = j14;
                    pVar3 = pVar2;
                    fVar2 = fVar;
                    j17 = j12;
                    hVar2 = hVar;
                    j18 = j13;
                    c6994q = c6994q9;
                }
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: w0.Q5
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(i13 | 1);
                            int iM2 = o.m(i14);
                            X x13 = x11;
                            int i6114 = i15;
                            S5.b(str, iVar5, j15, j16, nVar3, pVar3, fVar2, j17, iVar4, hVar2, j18, i55, z12, i53, i54, lVar2, x13, (InterfaceC6988n) obj, iM, iM2, i6114);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i16 |= 12582912;
            i32 = i15 & 256;
            if (i32 != 0) {
                i16 |= 100663296;
            } else if ((i13 & 100663296) == 0) {
                if (c6994qI.f(j12)) {
                    i33 = 67108864;
                } else {
                    i33 = 33554432;
                }
                i16 |= i33;
            }
            i34 = i15 & 512;
            if (i34 != 0) {
                if ((i13 & C.ENCODING_PCM_32BIT) == 0) {
                    if (c6994qI.O(iVar2)) {
                        i35 = 536870912;
                    } else {
                        i35 = 268435456;
                    }
                    i16 |= i35;
                }
                i36 = i15 & 1024;
                if (i36 != 0) {
                    i37 = i14 | 6;
                } else if ((i14 & 6) == 0) {
                    if (c6994qI.O(hVar)) {
                        i38 = 4;
                    } else {
                        i38 = 2;
                    }
                    i37 = i14 | i38;
                } else {
                    i37 = i14;
                }
                i39 = i15 & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                if (i39 != 0) {
                    i37 |= 48;
                } else if ((i14 & 48) == 0) {
                    if (c6994qI.f(j13)) {
                        i40 = 32;
                    } else {
                        i40 = 16;
                    }
                    i37 |= i40;
                }
                i41 = i37;
                i42 = i15 & 4096;
                if (i42 != 0) {
                    if ((i14 & BR.showDescription) == 0) {
                        i43 = i10;
                        if (c6994qI.e(i43)) {
                            i44 = 256;
                        } else {
                            i44 = 128;
                        }
                        i41 |= i44;
                    }
                    i45 = i15 & C.ROLE_FLAG_EASY_TO_READ;
                    if (i45 != 0) {
                        i47 = i41 | 3072;
                    } else {
                        i46 = i41;
                        if ((i14 & 3072) == 0) {
                            if (!c6994qI.c(z10)) {
                                i20 = 1024;
                            }
                            i47 = i46 | i20;
                        } else {
                            i47 = i46;
                        }
                    }
                    i48 = i15 & C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    if (i48 != 0) {
                        i49 = i47;
                        if ((i14 & 24576) == 0) {
                            if (!c6994qI.e(i11)) {
                                i23 = 8192;
                            }
                            i49 |= i23;
                        }
                        i50 = i15 & 32768;
                        if (i50 != 0) {
                            i49 |= 196608;
                        } else if ((i14 & 196608) == 0) {
                            if (c6994qI.e(i12)) {
                                i51 = 131072;
                            } else {
                                i51 = 65536;
                            }
                            i49 |= i51;
                        }
                        i52 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        if (i52 != 0) {
                            i49 |= 1572864;
                        } else if ((i14 & 1572864) == 0) {
                            i49 |= c6994qI.C(lVar) ? 1048576 : 524288;
                        }
                        if ((i14 & 12582912) != 0) {
                            if ((i15 & 131072) == 0) {
                                i30 = 8388608;
                            }
                            i49 |= i30;
                        }
                        if ((i16 & 306783379) == 306783378) {
                            z11 = true;
                        } else {
                            z11 = true;
                        }
                        if (c6994qI.s(i16 & 1, z11)) {
                            c6994qI.z0();
                            if ((i13 & 1) != 0) {
                                if (i58 != 0) {
                                    iVar3 = i.a.f14365a;
                                }
                                if (i17 != 0) {
                                    j19 = C2558y.f23311i;
                                } else {
                                    j19 = j10;
                                }
                                if (i22 != 0) {
                                    j20 = O1.p.f14409c;
                                } else {
                                    j20 = j14;
                                }
                                if (i25 != 0) {
                                    nVar2 = null;
                                }
                                if (i27 != 0) {
                                    pVar2 = null;
                                }
                                if (i29 != 0) {
                                    fVar3 = null;
                                } else {
                                    fVar3 = fVar;
                                }
                                if (i32 != 0) {
                                    j21 = O1.p.f14409c;
                                } else {
                                    j21 = j12;
                                }
                                if (i34 != 0) {
                                    iVar6 = null;
                                } else {
                                    iVar6 = iVar2;
                                }
                                if (i36 != 0) {
                                    hVar3 = null;
                                } else {
                                    hVar3 = hVar;
                                }
                                if (i39 != 0) {
                                    j22 = O1.p.f14409c;
                                } else {
                                    j22 = j13;
                                }
                                if (i42 != 0) {
                                    i43 = 1;
                                }
                                if (i45 != 0) {
                                    z13 = true;
                                } else {
                                    z13 = z10;
                                }
                                if (i48 != 0) {
                                    i56 = Log.LOG_LEVEL_OFF;
                                } else {
                                    i56 = i11;
                                }
                                if (i50 == 0) {
                                }
                                if (i52 != 0) {
                                    lVar3 = null;
                                } else {
                                    lVar3 = lVar;
                                }
                                if ((i15 & 131072) != 0) {
                                    x12 = (X) c6994qI.y(f78580a);
                                    i49 &= -29360129;
                                } else {
                                    x12 = x10;
                                }
                            } else {
                                if (i58 != 0) {
                                    iVar3 = i.a.f14365a;
                                }
                                if (i17 != 0) {
                                    j19 = C2558y.f23311i;
                                } else {
                                    j19 = j10;
                                }
                                if (i22 != 0) {
                                    j20 = O1.p.f14409c;
                                } else {
                                    j20 = j14;
                                }
                                if (i25 != 0) {
                                    nVar2 = null;
                                }
                                if (i27 != 0) {
                                    pVar2 = null;
                                }
                                if (i29 != 0) {
                                    fVar3 = null;
                                } else {
                                    fVar3 = fVar;
                                }
                                if (i32 != 0) {
                                    j21 = O1.p.f14409c;
                                } else {
                                    j21 = j12;
                                }
                                if (i34 != 0) {
                                    iVar6 = null;
                                } else {
                                    iVar6 = iVar2;
                                }
                                if (i36 != 0) {
                                    hVar3 = null;
                                } else {
                                    hVar3 = hVar;
                                }
                                if (i39 != 0) {
                                    j22 = O1.p.f14409c;
                                } else {
                                    j22 = j13;
                                }
                                if (i42 != 0) {
                                    i43 = 1;
                                }
                                if (i45 != 0) {
                                    z13 = true;
                                } else {
                                    z13 = z10;
                                }
                                if (i48 != 0) {
                                    i56 = Log.LOG_LEVEL_OFF;
                                } else {
                                    i56 = i11;
                                }
                                if (i50 == 0) {
                                }
                                if (i52 != 0) {
                                    lVar3 = null;
                                } else {
                                    lVar3 = lVar;
                                }
                                if ((i15 & 131072) != 0) {
                                    x12 = (X) c6994qI.y(f78580a);
                                    i49 &= -29360129;
                                } else {
                                    x12 = x10;
                                }
                            }
                            c6994qI.Z();
                            j23 = j19;
                            c6994qI.P(-565217106);
                            if (j23 != 16) {
                                j24 = j23;
                                z14 = false;
                            } else {
                                c6994qI.P(-565216333);
                                jB = x12.b();
                                if (jB == 16) {
                                    jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                                }
                                long j2111 = jB;
                                z14 = false;
                                c6994qI.Y(false);
                                j24 = j2111;
                            }
                            c6994qI.Y(z14);
                            r10 = z14;
                            if (hVar3 != null) {
                                r10 = hVar3.f9874a;
                            }
                            int i517 = i49 << 6;
                            int i6114 = i56;
                            int i6115 = i43;
                            i iVar15 = iVar3;
                            boolean z113 = z13;
                            l lVar12 = lVar3;
                            int i6116 = i57;
                            S.b(str, iVar15, X.e(x12, j24, j20, pVar2, nVar2, fVar3, j21, iVar6, r10 == true ? 1 : 0, j22, 16609104), lVar12, i6115, z113, i6114, i6116, null, c6994qI, ((i49 >> 9) & 7168) | (i16 & 126) | (i517 & 57344) | (i517 & 458752) | (i517 & 3670016) | (i517 & 29360128) | ((i16 << 18) & 1879048192), 256);
                            c6994q = c6994qI;
                            x11 = x12;
                            i53 = i56;
                            i55 = i43;
                            nVar3 = nVar2;
                            iVar5 = iVar3;
                            z12 = z13;
                            lVar2 = lVar3;
                            i54 = i57;
                            j15 = j23;
                            fVar2 = fVar3;
                            pVar3 = pVar2;
                            j18 = j22;
                            long j2112 = j20;
                            iVar4 = iVar6;
                            hVar2 = hVar3;
                            j16 = j2112;
                            j17 = j21;
                        } else {
                            C6994q c6994q10 = c6994qI;
                            c6994q10.I();
                            j15 = j10;
                            iVar4 = iVar2;
                            z12 = z10;
                            i53 = i11;
                            i54 = i12;
                            lVar2 = lVar;
                            x11 = x10;
                            i55 = i43;
                            nVar3 = nVar2;
                            iVar5 = iVar3;
                            j16 = j14;
                            pVar3 = pVar2;
                            fVar2 = fVar;
                            j17 = j12;
                            hVar2 = hVar;
                            j18 = j13;
                            c6994q = c6994q10;
                        }
                        s0A0 = c6994q.a0();
                        if (s0A0 != null) {
                            s0A0.f85921d = new p() { // from class: w0.Q5
                                @Override // p308oi.p
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iM = o.m(i13 | 1);
                                    int iM2 = o.m(i14);
                                    X x13 = x11;
                                    int i6117 = i15;
                                    S5.b(str, iVar5, j15, j16, nVar3, pVar3, fVar2, j17, iVar4, hVar2, j18, i55, z12, i53, i54, lVar2, x13, (InterfaceC6988n) obj, iM, iM2, i6117);
                                    return Unit.f62964a;
                                }
                            };
                        }
                    }
                    i49 = i47 | 24576;
                    i50 = i15 & 32768;
                    if (i50 != 0) {
                        i49 |= 196608;
                    } else if ((i14 & 196608) == 0) {
                        if (c6994qI.e(i12)) {
                            i51 = 131072;
                        } else {
                            i51 = 65536;
                        }
                        i49 |= i51;
                    }
                    i52 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    if (i52 != 0) {
                        i49 |= 1572864;
                    } else if ((i14 & 1572864) == 0) {
                        i49 |= c6994qI.C(lVar) ? 1048576 : 524288;
                    }
                    if ((i14 & 12582912) != 0) {
                        if ((i15 & 131072) == 0) {
                            i30 = 8388608;
                        }
                        i49 |= i30;
                    }
                    if ((i16 & 306783379) == 306783378) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    if (c6994qI.s(i16 & 1, z11)) {
                        c6994qI.z0();
                        if ((i13 & 1) != 0) {
                            if (i58 != 0) {
                                iVar3 = i.a.f14365a;
                            }
                            if (i17 != 0) {
                                j19 = C2558y.f23311i;
                            } else {
                                j19 = j10;
                            }
                            if (i22 != 0) {
                                j20 = O1.p.f14409c;
                            } else {
                                j20 = j14;
                            }
                            if (i25 != 0) {
                                nVar2 = null;
                            }
                            if (i27 != 0) {
                                pVar2 = null;
                            }
                            if (i29 != 0) {
                                fVar3 = null;
                            } else {
                                fVar3 = fVar;
                            }
                            if (i32 != 0) {
                                j21 = O1.p.f14409c;
                            } else {
                                j21 = j12;
                            }
                            if (i34 != 0) {
                                iVar6 = null;
                            } else {
                                iVar6 = iVar2;
                            }
                            if (i36 != 0) {
                                hVar3 = null;
                            } else {
                                hVar3 = hVar;
                            }
                            if (i39 != 0) {
                                j22 = O1.p.f14409c;
                            } else {
                                j22 = j13;
                            }
                            if (i42 != 0) {
                                i43 = 1;
                            }
                            if (i45 != 0) {
                                z13 = true;
                            } else {
                                z13 = z10;
                            }
                            if (i48 != 0) {
                                i56 = Log.LOG_LEVEL_OFF;
                            } else {
                                i56 = i11;
                            }
                            if (i50 == 0) {
                            }
                            if (i52 != 0) {
                                lVar3 = null;
                            } else {
                                lVar3 = lVar;
                            }
                            if ((i15 & 131072) != 0) {
                                x12 = (X) c6994qI.y(f78580a);
                                i49 &= -29360129;
                            } else {
                                x12 = x10;
                            }
                        } else {
                            if (i58 != 0) {
                                iVar3 = i.a.f14365a;
                            }
                            if (i17 != 0) {
                                j19 = C2558y.f23311i;
                            } else {
                                j19 = j10;
                            }
                            if (i22 != 0) {
                                j20 = O1.p.f14409c;
                            } else {
                                j20 = j14;
                            }
                            if (i25 != 0) {
                                nVar2 = null;
                            }
                            if (i27 != 0) {
                                pVar2 = null;
                            }
                            if (i29 != 0) {
                                fVar3 = null;
                            } else {
                                fVar3 = fVar;
                            }
                            if (i32 != 0) {
                                j21 = O1.p.f14409c;
                            } else {
                                j21 = j12;
                            }
                            if (i34 != 0) {
                                iVar6 = null;
                            } else {
                                iVar6 = iVar2;
                            }
                            if (i36 != 0) {
                                hVar3 = null;
                            } else {
                                hVar3 = hVar;
                            }
                            if (i39 != 0) {
                                j22 = O1.p.f14409c;
                            } else {
                                j22 = j13;
                            }
                            if (i42 != 0) {
                                i43 = 1;
                            }
                            if (i45 != 0) {
                                z13 = true;
                            } else {
                                z13 = z10;
                            }
                            if (i48 != 0) {
                                i56 = Log.LOG_LEVEL_OFF;
                            } else {
                                i56 = i11;
                            }
                            if (i50 == 0) {
                            }
                            if (i52 != 0) {
                                lVar3 = null;
                            } else {
                                lVar3 = lVar;
                            }
                            if ((i15 & 131072) != 0) {
                                x12 = (X) c6994qI.y(f78580a);
                                i49 &= -29360129;
                            } else {
                                x12 = x10;
                            }
                        }
                        c6994qI.Z();
                        j23 = j19;
                        c6994qI.P(-565217106);
                        if (j23 != 16) {
                            j24 = j23;
                            z14 = false;
                        } else {
                            c6994qI.P(-565216333);
                            jB = x12.b();
                            if (jB == 16) {
                                jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                            }
                            long j2113 = jB;
                            z14 = false;
                            c6994qI.Y(false);
                            j24 = j2113;
                        }
                        c6994qI.Y(z14);
                        r10 = z14;
                        if (hVar3 != null) {
                            r10 = hVar3.f9874a;
                        }
                        int i518 = i49 << 6;
                        int i6117 = i56;
                        int i6118 = i43;
                        i iVar16 = iVar3;
                        boolean z114 = z13;
                        l lVar13 = lVar3;
                        int i6119 = i57;
                        S.b(str, iVar16, X.e(x12, j24, j20, pVar2, nVar2, fVar3, j21, iVar6, r10 == true ? 1 : 0, j22, 16609104), lVar13, i6118, z114, i6117, i6119, null, c6994qI, ((i49 >> 9) & 7168) | (i16 & 126) | (i518 & 57344) | (i518 & 458752) | (i518 & 3670016) | (i518 & 29360128) | ((i16 << 18) & 1879048192), 256);
                        c6994q = c6994qI;
                        x11 = x12;
                        i53 = i56;
                        i55 = i43;
                        nVar3 = nVar2;
                        iVar5 = iVar3;
                        z12 = z13;
                        lVar2 = lVar3;
                        i54 = i57;
                        j15 = j23;
                        fVar2 = fVar3;
                        pVar3 = pVar2;
                        j18 = j22;
                        long j2114 = j20;
                        iVar4 = iVar6;
                        hVar2 = hVar3;
                        j16 = j2114;
                        j17 = j21;
                    } else {
                        C6994q c6994q11 = c6994qI;
                        c6994q11.I();
                        j15 = j10;
                        iVar4 = iVar2;
                        z12 = z10;
                        i53 = i11;
                        i54 = i12;
                        lVar2 = lVar;
                        x11 = x10;
                        i55 = i43;
                        nVar3 = nVar2;
                        iVar5 = iVar3;
                        j16 = j14;
                        pVar3 = pVar2;
                        fVar2 = fVar;
                        j17 = j12;
                        hVar2 = hVar;
                        j18 = j13;
                        c6994q = c6994q11;
                    }
                    s0A0 = c6994q.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p() { // from class: w0.Q5
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = o.m(i13 | 1);
                                int iM2 = o.m(i14);
                                X x13 = x11;
                                int i61110 = i15;
                                S5.b(str, iVar5, j15, j16, nVar3, pVar3, fVar2, j17, iVar4, hVar2, j18, i55, z12, i53, i54, lVar2, x13, (InterfaceC6988n) obj, iM, iM2, i61110);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i41 |= BR.showDescription;
                i43 = i10;
                i45 = i15 & C.ROLE_FLAG_EASY_TO_READ;
                if (i45 != 0) {
                    i47 = i41 | 3072;
                } else {
                    i46 = i41;
                    if ((i14 & 3072) == 0) {
                        if (!c6994qI.c(z10)) {
                            i20 = 1024;
                        }
                        i47 = i46 | i20;
                    } else {
                        i47 = i46;
                    }
                }
                i48 = i15 & C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                if (i48 != 0) {
                    i49 = i47;
                    if ((i14 & 24576) == 0) {
                        if (!c6994qI.e(i11)) {
                            i23 = 8192;
                        }
                        i49 |= i23;
                    }
                    i50 = i15 & 32768;
                    if (i50 != 0) {
                        i49 |= 196608;
                    } else if ((i14 & 196608) == 0) {
                        if (c6994qI.e(i12)) {
                            i51 = 131072;
                        } else {
                            i51 = 65536;
                        }
                        i49 |= i51;
                    }
                    i52 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    if (i52 != 0) {
                        i49 |= 1572864;
                    } else if ((i14 & 1572864) == 0) {
                        i49 |= c6994qI.C(lVar) ? 1048576 : 524288;
                    }
                    if ((i14 & 12582912) != 0) {
                        if ((i15 & 131072) == 0) {
                            i30 = 8388608;
                        }
                        i49 |= i30;
                    }
                    if ((i16 & 306783379) == 306783378) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    if (c6994qI.s(i16 & 1, z11)) {
                        c6994qI.z0();
                        if ((i13 & 1) != 0) {
                            if (i58 != 0) {
                                iVar3 = i.a.f14365a;
                            }
                            if (i17 != 0) {
                                j19 = C2558y.f23311i;
                            } else {
                                j19 = j10;
                            }
                            if (i22 != 0) {
                                j20 = O1.p.f14409c;
                            } else {
                                j20 = j14;
                            }
                            if (i25 != 0) {
                                nVar2 = null;
                            }
                            if (i27 != 0) {
                                pVar2 = null;
                            }
                            if (i29 != 0) {
                                fVar3 = null;
                            } else {
                                fVar3 = fVar;
                            }
                            if (i32 != 0) {
                                j21 = O1.p.f14409c;
                            } else {
                                j21 = j12;
                            }
                            if (i34 != 0) {
                                iVar6 = null;
                            } else {
                                iVar6 = iVar2;
                            }
                            if (i36 != 0) {
                                hVar3 = null;
                            } else {
                                hVar3 = hVar;
                            }
                            if (i39 != 0) {
                                j22 = O1.p.f14409c;
                            } else {
                                j22 = j13;
                            }
                            if (i42 != 0) {
                                i43 = 1;
                            }
                            if (i45 != 0) {
                                z13 = true;
                            } else {
                                z13 = z10;
                            }
                            if (i48 != 0) {
                                i56 = Log.LOG_LEVEL_OFF;
                            } else {
                                i56 = i11;
                            }
                            if (i50 == 0) {
                            }
                            if (i52 != 0) {
                                lVar3 = null;
                            } else {
                                lVar3 = lVar;
                            }
                            if ((i15 & 131072) != 0) {
                                x12 = (X) c6994qI.y(f78580a);
                                i49 &= -29360129;
                            } else {
                                x12 = x10;
                            }
                        } else {
                            if (i58 != 0) {
                                iVar3 = i.a.f14365a;
                            }
                            if (i17 != 0) {
                                j19 = C2558y.f23311i;
                            } else {
                                j19 = j10;
                            }
                            if (i22 != 0) {
                                j20 = O1.p.f14409c;
                            } else {
                                j20 = j14;
                            }
                            if (i25 != 0) {
                                nVar2 = null;
                            }
                            if (i27 != 0) {
                                pVar2 = null;
                            }
                            if (i29 != 0) {
                                fVar3 = null;
                            } else {
                                fVar3 = fVar;
                            }
                            if (i32 != 0) {
                                j21 = O1.p.f14409c;
                            } else {
                                j21 = j12;
                            }
                            if (i34 != 0) {
                                iVar6 = null;
                            } else {
                                iVar6 = iVar2;
                            }
                            if (i36 != 0) {
                                hVar3 = null;
                            } else {
                                hVar3 = hVar;
                            }
                            if (i39 != 0) {
                                j22 = O1.p.f14409c;
                            } else {
                                j22 = j13;
                            }
                            if (i42 != 0) {
                                i43 = 1;
                            }
                            if (i45 != 0) {
                                z13 = true;
                            } else {
                                z13 = z10;
                            }
                            if (i48 != 0) {
                                i56 = Log.LOG_LEVEL_OFF;
                            } else {
                                i56 = i11;
                            }
                            if (i50 == 0) {
                            }
                            if (i52 != 0) {
                                lVar3 = null;
                            } else {
                                lVar3 = lVar;
                            }
                            if ((i15 & 131072) != 0) {
                                x12 = (X) c6994qI.y(f78580a);
                                i49 &= -29360129;
                            } else {
                                x12 = x10;
                            }
                        }
                        c6994qI.Z();
                        j23 = j19;
                        c6994qI.P(-565217106);
                        if (j23 != 16) {
                            j24 = j23;
                            z14 = false;
                        } else {
                            c6994qI.P(-565216333);
                            jB = x12.b();
                            if (jB == 16) {
                                jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                            }
                            long j2115 = jB;
                            z14 = false;
                            c6994qI.Y(false);
                            j24 = j2115;
                        }
                        c6994qI.Y(z14);
                        r10 = z14;
                        if (hVar3 != null) {
                            r10 = hVar3.f9874a;
                        }
                        int i519 = i49 << 6;
                        int i61110 = i56;
                        int i61111 = i43;
                        i iVar17 = iVar3;
                        boolean z115 = z13;
                        l lVar14 = lVar3;
                        int i61112 = i57;
                        S.b(str, iVar17, X.e(x12, j24, j20, pVar2, nVar2, fVar3, j21, iVar6, r10 == true ? 1 : 0, j22, 16609104), lVar14, i61111, z115, i61110, i61112, null, c6994qI, ((i49 >> 9) & 7168) | (i16 & 126) | (i519 & 57344) | (i519 & 458752) | (i519 & 3670016) | (i519 & 29360128) | ((i16 << 18) & 1879048192), 256);
                        c6994q = c6994qI;
                        x11 = x12;
                        i53 = i56;
                        i55 = i43;
                        nVar3 = nVar2;
                        iVar5 = iVar3;
                        z12 = z13;
                        lVar2 = lVar3;
                        i54 = i57;
                        j15 = j23;
                        fVar2 = fVar3;
                        pVar3 = pVar2;
                        j18 = j22;
                        long j2116 = j20;
                        iVar4 = iVar6;
                        hVar2 = hVar3;
                        j16 = j2116;
                        j17 = j21;
                    } else {
                        C6994q c6994q12 = c6994qI;
                        c6994q12.I();
                        j15 = j10;
                        iVar4 = iVar2;
                        z12 = z10;
                        i53 = i11;
                        i54 = i12;
                        lVar2 = lVar;
                        x11 = x10;
                        i55 = i43;
                        nVar3 = nVar2;
                        iVar5 = iVar3;
                        j16 = j14;
                        pVar3 = pVar2;
                        fVar2 = fVar;
                        j17 = j12;
                        hVar2 = hVar;
                        j18 = j13;
                        c6994q = c6994q12;
                    }
                    s0A0 = c6994q.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p() { // from class: w0.Q5
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = o.m(i13 | 1);
                                int iM2 = o.m(i14);
                                X x13 = x11;
                                int i61113 = i15;
                                S5.b(str, iVar5, j15, j16, nVar3, pVar3, fVar2, j17, iVar4, hVar2, j18, i55, z12, i53, i54, lVar2, x13, (InterfaceC6988n) obj, iM, iM2, i61113);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i49 = i47 | 24576;
                i50 = i15 & 32768;
                if (i50 != 0) {
                    i49 |= 196608;
                } else if ((i14 & 196608) == 0) {
                    if (c6994qI.e(i12)) {
                        i51 = 131072;
                    } else {
                        i51 = 65536;
                    }
                    i49 |= i51;
                }
                i52 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
                if (i52 != 0) {
                    i49 |= 1572864;
                } else if ((i14 & 1572864) == 0) {
                    i49 |= c6994qI.C(lVar) ? 1048576 : 524288;
                }
                if ((i14 & 12582912) != 0) {
                    if ((i15 & 131072) == 0) {
                        i30 = 8388608;
                    }
                    i49 |= i30;
                }
                if ((i16 & 306783379) == 306783378) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                if (c6994qI.s(i16 & 1, z11)) {
                    c6994qI.z0();
                    if ((i13 & 1) != 0) {
                        if (i58 != 0) {
                            iVar3 = i.a.f14365a;
                        }
                        if (i17 != 0) {
                            j19 = C2558y.f23311i;
                        } else {
                            j19 = j10;
                        }
                        if (i22 != 0) {
                            j20 = O1.p.f14409c;
                        } else {
                            j20 = j14;
                        }
                        if (i25 != 0) {
                            nVar2 = null;
                        }
                        if (i27 != 0) {
                            pVar2 = null;
                        }
                        if (i29 != 0) {
                            fVar3 = null;
                        } else {
                            fVar3 = fVar;
                        }
                        if (i32 != 0) {
                            j21 = O1.p.f14409c;
                        } else {
                            j21 = j12;
                        }
                        if (i34 != 0) {
                            iVar6 = null;
                        } else {
                            iVar6 = iVar2;
                        }
                        if (i36 != 0) {
                            hVar3 = null;
                        } else {
                            hVar3 = hVar;
                        }
                        if (i39 != 0) {
                            j22 = O1.p.f14409c;
                        } else {
                            j22 = j13;
                        }
                        if (i42 != 0) {
                            i43 = 1;
                        }
                        if (i45 != 0) {
                            z13 = true;
                        } else {
                            z13 = z10;
                        }
                        if (i48 != 0) {
                            i56 = Log.LOG_LEVEL_OFF;
                        } else {
                            i56 = i11;
                        }
                        if (i50 == 0) {
                        }
                        if (i52 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar;
                        }
                        if ((i15 & 131072) != 0) {
                            x12 = (X) c6994qI.y(f78580a);
                            i49 &= -29360129;
                        } else {
                            x12 = x10;
                        }
                    } else {
                        if (i58 != 0) {
                            iVar3 = i.a.f14365a;
                        }
                        if (i17 != 0) {
                            j19 = C2558y.f23311i;
                        } else {
                            j19 = j10;
                        }
                        if (i22 != 0) {
                            j20 = O1.p.f14409c;
                        } else {
                            j20 = j14;
                        }
                        if (i25 != 0) {
                            nVar2 = null;
                        }
                        if (i27 != 0) {
                            pVar2 = null;
                        }
                        if (i29 != 0) {
                            fVar3 = null;
                        } else {
                            fVar3 = fVar;
                        }
                        if (i32 != 0) {
                            j21 = O1.p.f14409c;
                        } else {
                            j21 = j12;
                        }
                        if (i34 != 0) {
                            iVar6 = null;
                        } else {
                            iVar6 = iVar2;
                        }
                        if (i36 != 0) {
                            hVar3 = null;
                        } else {
                            hVar3 = hVar;
                        }
                        if (i39 != 0) {
                            j22 = O1.p.f14409c;
                        } else {
                            j22 = j13;
                        }
                        if (i42 != 0) {
                            i43 = 1;
                        }
                        if (i45 != 0) {
                            z13 = true;
                        } else {
                            z13 = z10;
                        }
                        if (i48 != 0) {
                            i56 = Log.LOG_LEVEL_OFF;
                        } else {
                            i56 = i11;
                        }
                        if (i50 == 0) {
                        }
                        if (i52 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar;
                        }
                        if ((i15 & 131072) != 0) {
                            x12 = (X) c6994qI.y(f78580a);
                            i49 &= -29360129;
                        } else {
                            x12 = x10;
                        }
                    }
                    c6994qI.Z();
                    j23 = j19;
                    c6994qI.P(-565217106);
                    if (j23 != 16) {
                        j24 = j23;
                        z14 = false;
                    } else {
                        c6994qI.P(-565216333);
                        jB = x12.b();
                        if (jB == 16) {
                            jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                        }
                        long j2117 = jB;
                        z14 = false;
                        c6994qI.Y(false);
                        j24 = j2117;
                    }
                    c6994qI.Y(z14);
                    r10 = z14;
                    if (hVar3 != null) {
                        r10 = hVar3.f9874a;
                    }
                    int i5110 = i49 << 6;
                    int i61113 = i56;
                    int i61114 = i43;
                    i iVar18 = iVar3;
                    boolean z116 = z13;
                    l lVar15 = lVar3;
                    int i61115 = i57;
                    S.b(str, iVar18, X.e(x12, j24, j20, pVar2, nVar2, fVar3, j21, iVar6, r10 == true ? 1 : 0, j22, 16609104), lVar15, i61114, z116, i61113, i61115, null, c6994qI, ((i49 >> 9) & 7168) | (i16 & 126) | (i5110 & 57344) | (i5110 & 458752) | (i5110 & 3670016) | (i5110 & 29360128) | ((i16 << 18) & 1879048192), 256);
                    c6994q = c6994qI;
                    x11 = x12;
                    i53 = i56;
                    i55 = i43;
                    nVar3 = nVar2;
                    iVar5 = iVar3;
                    z12 = z13;
                    lVar2 = lVar3;
                    i54 = i57;
                    j15 = j23;
                    fVar2 = fVar3;
                    pVar3 = pVar2;
                    j18 = j22;
                    long j2118 = j20;
                    iVar4 = iVar6;
                    hVar2 = hVar3;
                    j16 = j2118;
                    j17 = j21;
                } else {
                    C6994q c6994q13 = c6994qI;
                    c6994q13.I();
                    j15 = j10;
                    iVar4 = iVar2;
                    z12 = z10;
                    i53 = i11;
                    i54 = i12;
                    lVar2 = lVar;
                    x11 = x10;
                    i55 = i43;
                    nVar3 = nVar2;
                    iVar5 = iVar3;
                    j16 = j14;
                    pVar3 = pVar2;
                    fVar2 = fVar;
                    j17 = j12;
                    hVar2 = hVar;
                    j18 = j13;
                    c6994q = c6994q13;
                }
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: w0.Q5
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(i13 | 1);
                            int iM2 = o.m(i14);
                            X x13 = x11;
                            int i61116 = i15;
                            S5.b(str, iVar5, j15, j16, nVar3, pVar3, fVar2, j17, iVar4, hVar2, j18, i55, z12, i53, i54, lVar2, x13, (InterfaceC6988n) obj, iM, iM2, i61116);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i16 |= C.ENCODING_PCM_32BIT;
            i36 = i15 & 1024;
            if (i36 != 0) {
                i37 = i14 | 6;
            } else if ((i14 & 6) == 0) {
                if (c6994qI.O(hVar)) {
                    i38 = 4;
                } else {
                    i38 = 2;
                }
                i37 = i14 | i38;
            } else {
                i37 = i14;
            }
            i39 = i15 & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            if (i39 != 0) {
                i37 |= 48;
            } else if ((i14 & 48) == 0) {
                if (c6994qI.f(j13)) {
                    i40 = 32;
                } else {
                    i40 = 16;
                }
                i37 |= i40;
            }
            i41 = i37;
            i42 = i15 & 4096;
            if (i42 != 0) {
                if ((i14 & BR.showDescription) == 0) {
                    i43 = i10;
                    if (c6994qI.e(i43)) {
                        i44 = 256;
                    } else {
                        i44 = 128;
                    }
                    i41 |= i44;
                }
                i45 = i15 & C.ROLE_FLAG_EASY_TO_READ;
                if (i45 != 0) {
                    i47 = i41 | 3072;
                } else {
                    i46 = i41;
                    if ((i14 & 3072) == 0) {
                        if (!c6994qI.c(z10)) {
                            i20 = 1024;
                        }
                        i47 = i46 | i20;
                    } else {
                        i47 = i46;
                    }
                }
                i48 = i15 & C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                if (i48 != 0) {
                    i49 = i47;
                    if ((i14 & 24576) == 0) {
                        if (!c6994qI.e(i11)) {
                            i23 = 8192;
                        }
                        i49 |= i23;
                    }
                    i50 = i15 & 32768;
                    if (i50 != 0) {
                        i49 |= 196608;
                    } else if ((i14 & 196608) == 0) {
                        if (c6994qI.e(i12)) {
                            i51 = 131072;
                        } else {
                            i51 = 65536;
                        }
                        i49 |= i51;
                    }
                    i52 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    if (i52 != 0) {
                        i49 |= 1572864;
                    } else if ((i14 & 1572864) == 0) {
                        i49 |= c6994qI.C(lVar) ? 1048576 : 524288;
                    }
                    if ((i14 & 12582912) != 0) {
                        if ((i15 & 131072) == 0) {
                            i30 = 8388608;
                        }
                        i49 |= i30;
                    }
                    if ((i16 & 306783379) == 306783378) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    if (c6994qI.s(i16 & 1, z11)) {
                        c6994qI.z0();
                        if ((i13 & 1) != 0) {
                            if (i58 != 0) {
                                iVar3 = i.a.f14365a;
                            }
                            if (i17 != 0) {
                                j19 = C2558y.f23311i;
                            } else {
                                j19 = j10;
                            }
                            if (i22 != 0) {
                                j20 = O1.p.f14409c;
                            } else {
                                j20 = j14;
                            }
                            if (i25 != 0) {
                                nVar2 = null;
                            }
                            if (i27 != 0) {
                                pVar2 = null;
                            }
                            if (i29 != 0) {
                                fVar3 = null;
                            } else {
                                fVar3 = fVar;
                            }
                            if (i32 != 0) {
                                j21 = O1.p.f14409c;
                            } else {
                                j21 = j12;
                            }
                            if (i34 != 0) {
                                iVar6 = null;
                            } else {
                                iVar6 = iVar2;
                            }
                            if (i36 != 0) {
                                hVar3 = null;
                            } else {
                                hVar3 = hVar;
                            }
                            if (i39 != 0) {
                                j22 = O1.p.f14409c;
                            } else {
                                j22 = j13;
                            }
                            if (i42 != 0) {
                                i43 = 1;
                            }
                            if (i45 != 0) {
                                z13 = true;
                            } else {
                                z13 = z10;
                            }
                            if (i48 != 0) {
                                i56 = Log.LOG_LEVEL_OFF;
                            } else {
                                i56 = i11;
                            }
                            if (i50 == 0) {
                            }
                            if (i52 != 0) {
                                lVar3 = null;
                            } else {
                                lVar3 = lVar;
                            }
                            if ((i15 & 131072) != 0) {
                                x12 = (X) c6994qI.y(f78580a);
                                i49 &= -29360129;
                            } else {
                                x12 = x10;
                            }
                        } else {
                            if (i58 != 0) {
                                iVar3 = i.a.f14365a;
                            }
                            if (i17 != 0) {
                                j19 = C2558y.f23311i;
                            } else {
                                j19 = j10;
                            }
                            if (i22 != 0) {
                                j20 = O1.p.f14409c;
                            } else {
                                j20 = j14;
                            }
                            if (i25 != 0) {
                                nVar2 = null;
                            }
                            if (i27 != 0) {
                                pVar2 = null;
                            }
                            if (i29 != 0) {
                                fVar3 = null;
                            } else {
                                fVar3 = fVar;
                            }
                            if (i32 != 0) {
                                j21 = O1.p.f14409c;
                            } else {
                                j21 = j12;
                            }
                            if (i34 != 0) {
                                iVar6 = null;
                            } else {
                                iVar6 = iVar2;
                            }
                            if (i36 != 0) {
                                hVar3 = null;
                            } else {
                                hVar3 = hVar;
                            }
                            if (i39 != 0) {
                                j22 = O1.p.f14409c;
                            } else {
                                j22 = j13;
                            }
                            if (i42 != 0) {
                                i43 = 1;
                            }
                            if (i45 != 0) {
                                z13 = true;
                            } else {
                                z13 = z10;
                            }
                            if (i48 != 0) {
                                i56 = Log.LOG_LEVEL_OFF;
                            } else {
                                i56 = i11;
                            }
                            if (i50 == 0) {
                            }
                            if (i52 != 0) {
                                lVar3 = null;
                            } else {
                                lVar3 = lVar;
                            }
                            if ((i15 & 131072) != 0) {
                                x12 = (X) c6994qI.y(f78580a);
                                i49 &= -29360129;
                            } else {
                                x12 = x10;
                            }
                        }
                        c6994qI.Z();
                        j23 = j19;
                        c6994qI.P(-565217106);
                        if (j23 != 16) {
                            j24 = j23;
                            z14 = false;
                        } else {
                            c6994qI.P(-565216333);
                            jB = x12.b();
                            if (jB == 16) {
                                jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                            }
                            long j2119 = jB;
                            z14 = false;
                            c6994qI.Y(false);
                            j24 = j2119;
                        }
                        c6994qI.Y(z14);
                        r10 = z14;
                        if (hVar3 != null) {
                            r10 = hVar3.f9874a;
                        }
                        int i5111 = i49 << 6;
                        int i61116 = i56;
                        int i61117 = i43;
                        i iVar19 = iVar3;
                        boolean z117 = z13;
                        l lVar16 = lVar3;
                        int i61118 = i57;
                        S.b(str, iVar19, X.e(x12, j24, j20, pVar2, nVar2, fVar3, j21, iVar6, r10 == true ? 1 : 0, j22, 16609104), lVar16, i61117, z117, i61116, i61118, null, c6994qI, ((i49 >> 9) & 7168) | (i16 & 126) | (i5111 & 57344) | (i5111 & 458752) | (i5111 & 3670016) | (i5111 & 29360128) | ((i16 << 18) & 1879048192), 256);
                        c6994q = c6994qI;
                        x11 = x12;
                        i53 = i56;
                        i55 = i43;
                        nVar3 = nVar2;
                        iVar5 = iVar3;
                        z12 = z13;
                        lVar2 = lVar3;
                        i54 = i57;
                        j15 = j23;
                        fVar2 = fVar3;
                        pVar3 = pVar2;
                        j18 = j22;
                        long j21110 = j20;
                        iVar4 = iVar6;
                        hVar2 = hVar3;
                        j16 = j21110;
                        j17 = j21;
                    } else {
                        C6994q c6994q14 = c6994qI;
                        c6994q14.I();
                        j15 = j10;
                        iVar4 = iVar2;
                        z12 = z10;
                        i53 = i11;
                        i54 = i12;
                        lVar2 = lVar;
                        x11 = x10;
                        i55 = i43;
                        nVar3 = nVar2;
                        iVar5 = iVar3;
                        j16 = j14;
                        pVar3 = pVar2;
                        fVar2 = fVar;
                        j17 = j12;
                        hVar2 = hVar;
                        j18 = j13;
                        c6994q = c6994q14;
                    }
                    s0A0 = c6994q.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p() { // from class: w0.Q5
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = o.m(i13 | 1);
                                int iM2 = o.m(i14);
                                X x13 = x11;
                                int i61119 = i15;
                                S5.b(str, iVar5, j15, j16, nVar3, pVar3, fVar2, j17, iVar4, hVar2, j18, i55, z12, i53, i54, lVar2, x13, (InterfaceC6988n) obj, iM, iM2, i61119);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i49 = i47 | 24576;
                i50 = i15 & 32768;
                if (i50 != 0) {
                    i49 |= 196608;
                } else if ((i14 & 196608) == 0) {
                    if (c6994qI.e(i12)) {
                        i51 = 131072;
                    } else {
                        i51 = 65536;
                    }
                    i49 |= i51;
                }
                i52 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
                if (i52 != 0) {
                    i49 |= 1572864;
                } else if ((i14 & 1572864) == 0) {
                    i49 |= c6994qI.C(lVar) ? 1048576 : 524288;
                }
                if ((i14 & 12582912) != 0) {
                    if ((i15 & 131072) == 0) {
                        i30 = 8388608;
                    }
                    i49 |= i30;
                }
                if ((i16 & 306783379) == 306783378) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                if (c6994qI.s(i16 & 1, z11)) {
                    c6994qI.z0();
                    if ((i13 & 1) != 0) {
                        if (i58 != 0) {
                            iVar3 = i.a.f14365a;
                        }
                        if (i17 != 0) {
                            j19 = C2558y.f23311i;
                        } else {
                            j19 = j10;
                        }
                        if (i22 != 0) {
                            j20 = O1.p.f14409c;
                        } else {
                            j20 = j14;
                        }
                        if (i25 != 0) {
                            nVar2 = null;
                        }
                        if (i27 != 0) {
                            pVar2 = null;
                        }
                        if (i29 != 0) {
                            fVar3 = null;
                        } else {
                            fVar3 = fVar;
                        }
                        if (i32 != 0) {
                            j21 = O1.p.f14409c;
                        } else {
                            j21 = j12;
                        }
                        if (i34 != 0) {
                            iVar6 = null;
                        } else {
                            iVar6 = iVar2;
                        }
                        if (i36 != 0) {
                            hVar3 = null;
                        } else {
                            hVar3 = hVar;
                        }
                        if (i39 != 0) {
                            j22 = O1.p.f14409c;
                        } else {
                            j22 = j13;
                        }
                        if (i42 != 0) {
                            i43 = 1;
                        }
                        if (i45 != 0) {
                            z13 = true;
                        } else {
                            z13 = z10;
                        }
                        if (i48 != 0) {
                            i56 = Log.LOG_LEVEL_OFF;
                        } else {
                            i56 = i11;
                        }
                        if (i50 == 0) {
                        }
                        if (i52 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar;
                        }
                        if ((i15 & 131072) != 0) {
                            x12 = (X) c6994qI.y(f78580a);
                            i49 &= -29360129;
                        } else {
                            x12 = x10;
                        }
                    } else {
                        if (i58 != 0) {
                            iVar3 = i.a.f14365a;
                        }
                        if (i17 != 0) {
                            j19 = C2558y.f23311i;
                        } else {
                            j19 = j10;
                        }
                        if (i22 != 0) {
                            j20 = O1.p.f14409c;
                        } else {
                            j20 = j14;
                        }
                        if (i25 != 0) {
                            nVar2 = null;
                        }
                        if (i27 != 0) {
                            pVar2 = null;
                        }
                        if (i29 != 0) {
                            fVar3 = null;
                        } else {
                            fVar3 = fVar;
                        }
                        if (i32 != 0) {
                            j21 = O1.p.f14409c;
                        } else {
                            j21 = j12;
                        }
                        if (i34 != 0) {
                            iVar6 = null;
                        } else {
                            iVar6 = iVar2;
                        }
                        if (i36 != 0) {
                            hVar3 = null;
                        } else {
                            hVar3 = hVar;
                        }
                        if (i39 != 0) {
                            j22 = O1.p.f14409c;
                        } else {
                            j22 = j13;
                        }
                        if (i42 != 0) {
                            i43 = 1;
                        }
                        if (i45 != 0) {
                            z13 = true;
                        } else {
                            z13 = z10;
                        }
                        if (i48 != 0) {
                            i56 = Log.LOG_LEVEL_OFF;
                        } else {
                            i56 = i11;
                        }
                        if (i50 == 0) {
                        }
                        if (i52 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar;
                        }
                        if ((i15 & 131072) != 0) {
                            x12 = (X) c6994qI.y(f78580a);
                            i49 &= -29360129;
                        } else {
                            x12 = x10;
                        }
                    }
                    c6994qI.Z();
                    j23 = j19;
                    c6994qI.P(-565217106);
                    if (j23 != 16) {
                        j24 = j23;
                        z14 = false;
                    } else {
                        c6994qI.P(-565216333);
                        jB = x12.b();
                        if (jB == 16) {
                            jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                        }
                        long j21111 = jB;
                        z14 = false;
                        c6994qI.Y(false);
                        j24 = j21111;
                    }
                    c6994qI.Y(z14);
                    r10 = z14;
                    if (hVar3 != null) {
                        r10 = hVar3.f9874a;
                    }
                    int i5112 = i49 << 6;
                    int i61119 = i56;
                    int i611110 = i43;
                    i iVar110 = iVar3;
                    boolean z118 = z13;
                    l lVar17 = lVar3;
                    int i611111 = i57;
                    S.b(str, iVar110, X.e(x12, j24, j20, pVar2, nVar2, fVar3, j21, iVar6, r10 == true ? 1 : 0, j22, 16609104), lVar17, i611110, z118, i61119, i611111, null, c6994qI, ((i49 >> 9) & 7168) | (i16 & 126) | (i5112 & 57344) | (i5112 & 458752) | (i5112 & 3670016) | (i5112 & 29360128) | ((i16 << 18) & 1879048192), 256);
                    c6994q = c6994qI;
                    x11 = x12;
                    i53 = i56;
                    i55 = i43;
                    nVar3 = nVar2;
                    iVar5 = iVar3;
                    z12 = z13;
                    lVar2 = lVar3;
                    i54 = i57;
                    j15 = j23;
                    fVar2 = fVar3;
                    pVar3 = pVar2;
                    j18 = j22;
                    long j21112 = j20;
                    iVar4 = iVar6;
                    hVar2 = hVar3;
                    j16 = j21112;
                    j17 = j21;
                } else {
                    C6994q c6994q15 = c6994qI;
                    c6994q15.I();
                    j15 = j10;
                    iVar4 = iVar2;
                    z12 = z10;
                    i53 = i11;
                    i54 = i12;
                    lVar2 = lVar;
                    x11 = x10;
                    i55 = i43;
                    nVar3 = nVar2;
                    iVar5 = iVar3;
                    j16 = j14;
                    pVar3 = pVar2;
                    fVar2 = fVar;
                    j17 = j12;
                    hVar2 = hVar;
                    j18 = j13;
                    c6994q = c6994q15;
                }
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: w0.Q5
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(i13 | 1);
                            int iM2 = o.m(i14);
                            X x13 = x11;
                            int i611112 = i15;
                            S5.b(str, iVar5, j15, j16, nVar3, pVar3, fVar2, j17, iVar4, hVar2, j18, i55, z12, i53, i54, lVar2, x13, (InterfaceC6988n) obj, iM, iM2, i611112);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i41 |= BR.showDescription;
            i43 = i10;
            i45 = i15 & C.ROLE_FLAG_EASY_TO_READ;
            if (i45 != 0) {
                i47 = i41 | 3072;
            } else {
                i46 = i41;
                if ((i14 & 3072) == 0) {
                    if (!c6994qI.c(z10)) {
                        i20 = 1024;
                    }
                    i47 = i46 | i20;
                } else {
                    i47 = i46;
                }
            }
            i48 = i15 & C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            if (i48 != 0) {
                i49 = i47;
                if ((i14 & 24576) == 0) {
                    if (!c6994qI.e(i11)) {
                        i23 = 8192;
                    }
                    i49 |= i23;
                }
                i50 = i15 & 32768;
                if (i50 != 0) {
                    i49 |= 196608;
                } else if ((i14 & 196608) == 0) {
                    if (c6994qI.e(i12)) {
                        i51 = 131072;
                    } else {
                        i51 = 65536;
                    }
                    i49 |= i51;
                }
                i52 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
                if (i52 != 0) {
                    i49 |= 1572864;
                } else if ((i14 & 1572864) == 0) {
                    i49 |= c6994qI.C(lVar) ? 1048576 : 524288;
                }
                if ((i14 & 12582912) != 0) {
                    if ((i15 & 131072) == 0) {
                        i30 = 8388608;
                    }
                    i49 |= i30;
                }
                if ((i16 & 306783379) == 306783378) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                if (c6994qI.s(i16 & 1, z11)) {
                    c6994qI.z0();
                    if ((i13 & 1) != 0) {
                        if (i58 != 0) {
                            iVar3 = i.a.f14365a;
                        }
                        if (i17 != 0) {
                            j19 = C2558y.f23311i;
                        } else {
                            j19 = j10;
                        }
                        if (i22 != 0) {
                            j20 = O1.p.f14409c;
                        } else {
                            j20 = j14;
                        }
                        if (i25 != 0) {
                            nVar2 = null;
                        }
                        if (i27 != 0) {
                            pVar2 = null;
                        }
                        if (i29 != 0) {
                            fVar3 = null;
                        } else {
                            fVar3 = fVar;
                        }
                        if (i32 != 0) {
                            j21 = O1.p.f14409c;
                        } else {
                            j21 = j12;
                        }
                        if (i34 != 0) {
                            iVar6 = null;
                        } else {
                            iVar6 = iVar2;
                        }
                        if (i36 != 0) {
                            hVar3 = null;
                        } else {
                            hVar3 = hVar;
                        }
                        if (i39 != 0) {
                            j22 = O1.p.f14409c;
                        } else {
                            j22 = j13;
                        }
                        if (i42 != 0) {
                            i43 = 1;
                        }
                        if (i45 != 0) {
                            z13 = true;
                        } else {
                            z13 = z10;
                        }
                        if (i48 != 0) {
                            i56 = Log.LOG_LEVEL_OFF;
                        } else {
                            i56 = i11;
                        }
                        if (i50 == 0) {
                        }
                        if (i52 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar;
                        }
                        if ((i15 & 131072) != 0) {
                            x12 = (X) c6994qI.y(f78580a);
                            i49 &= -29360129;
                        } else {
                            x12 = x10;
                        }
                    } else {
                        if (i58 != 0) {
                            iVar3 = i.a.f14365a;
                        }
                        if (i17 != 0) {
                            j19 = C2558y.f23311i;
                        } else {
                            j19 = j10;
                        }
                        if (i22 != 0) {
                            j20 = O1.p.f14409c;
                        } else {
                            j20 = j14;
                        }
                        if (i25 != 0) {
                            nVar2 = null;
                        }
                        if (i27 != 0) {
                            pVar2 = null;
                        }
                        if (i29 != 0) {
                            fVar3 = null;
                        } else {
                            fVar3 = fVar;
                        }
                        if (i32 != 0) {
                            j21 = O1.p.f14409c;
                        } else {
                            j21 = j12;
                        }
                        if (i34 != 0) {
                            iVar6 = null;
                        } else {
                            iVar6 = iVar2;
                        }
                        if (i36 != 0) {
                            hVar3 = null;
                        } else {
                            hVar3 = hVar;
                        }
                        if (i39 != 0) {
                            j22 = O1.p.f14409c;
                        } else {
                            j22 = j13;
                        }
                        if (i42 != 0) {
                            i43 = 1;
                        }
                        if (i45 != 0) {
                            z13 = true;
                        } else {
                            z13 = z10;
                        }
                        if (i48 != 0) {
                            i56 = Log.LOG_LEVEL_OFF;
                        } else {
                            i56 = i11;
                        }
                        if (i50 == 0) {
                        }
                        if (i52 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar;
                        }
                        if ((i15 & 131072) != 0) {
                            x12 = (X) c6994qI.y(f78580a);
                            i49 &= -29360129;
                        } else {
                            x12 = x10;
                        }
                    }
                    c6994qI.Z();
                    j23 = j19;
                    c6994qI.P(-565217106);
                    if (j23 != 16) {
                        j24 = j23;
                        z14 = false;
                    } else {
                        c6994qI.P(-565216333);
                        jB = x12.b();
                        if (jB == 16) {
                            jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                        }
                        long j21113 = jB;
                        z14 = false;
                        c6994qI.Y(false);
                        j24 = j21113;
                    }
                    c6994qI.Y(z14);
                    r10 = z14;
                    if (hVar3 != null) {
                        r10 = hVar3.f9874a;
                    }
                    int i5113 = i49 << 6;
                    int i611112 = i56;
                    int i611113 = i43;
                    i iVar111 = iVar3;
                    boolean z119 = z13;
                    l lVar18 = lVar3;
                    int i611114 = i57;
                    S.b(str, iVar111, X.e(x12, j24, j20, pVar2, nVar2, fVar3, j21, iVar6, r10 == true ? 1 : 0, j22, 16609104), lVar18, i611113, z119, i611112, i611114, null, c6994qI, ((i49 >> 9) & 7168) | (i16 & 126) | (i5113 & 57344) | (i5113 & 458752) | (i5113 & 3670016) | (i5113 & 29360128) | ((i16 << 18) & 1879048192), 256);
                    c6994q = c6994qI;
                    x11 = x12;
                    i53 = i56;
                    i55 = i43;
                    nVar3 = nVar2;
                    iVar5 = iVar3;
                    z12 = z13;
                    lVar2 = lVar3;
                    i54 = i57;
                    j15 = j23;
                    fVar2 = fVar3;
                    pVar3 = pVar2;
                    j18 = j22;
                    long j21114 = j20;
                    iVar4 = iVar6;
                    hVar2 = hVar3;
                    j16 = j21114;
                    j17 = j21;
                } else {
                    C6994q c6994q16 = c6994qI;
                    c6994q16.I();
                    j15 = j10;
                    iVar4 = iVar2;
                    z12 = z10;
                    i53 = i11;
                    i54 = i12;
                    lVar2 = lVar;
                    x11 = x10;
                    i55 = i43;
                    nVar3 = nVar2;
                    iVar5 = iVar3;
                    j16 = j14;
                    pVar3 = pVar2;
                    fVar2 = fVar;
                    j17 = j12;
                    hVar2 = hVar;
                    j18 = j13;
                    c6994q = c6994q16;
                }
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: w0.Q5
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(i13 | 1);
                            int iM2 = o.m(i14);
                            X x13 = x11;
                            int i611115 = i15;
                            S5.b(str, iVar5, j15, j16, nVar3, pVar3, fVar2, j17, iVar4, hVar2, j18, i55, z12, i53, i54, lVar2, x13, (InterfaceC6988n) obj, iM, iM2, i611115);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i49 = i47 | 24576;
            i50 = i15 & 32768;
            if (i50 != 0) {
                i49 |= 196608;
            } else if ((i14 & 196608) == 0) {
                if (c6994qI.e(i12)) {
                    i51 = 131072;
                } else {
                    i51 = 65536;
                }
                i49 |= i51;
            }
            i52 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
            if (i52 != 0) {
                i49 |= 1572864;
            } else if ((i14 & 1572864) == 0) {
                i49 |= c6994qI.C(lVar) ? 1048576 : 524288;
            }
            if ((i14 & 12582912) != 0) {
                if ((i15 & 131072) == 0) {
                    i30 = 8388608;
                }
                i49 |= i30;
            }
            if ((i16 & 306783379) == 306783378) {
                z11 = true;
            } else {
                z11 = true;
            }
            if (c6994qI.s(i16 & 1, z11)) {
                c6994qI.z0();
                if ((i13 & 1) != 0) {
                    if (i58 != 0) {
                        iVar3 = i.a.f14365a;
                    }
                    if (i17 != 0) {
                        j19 = C2558y.f23311i;
                    } else {
                        j19 = j10;
                    }
                    if (i22 != 0) {
                        j20 = O1.p.f14409c;
                    } else {
                        j20 = j14;
                    }
                    if (i25 != 0) {
                        nVar2 = null;
                    }
                    if (i27 != 0) {
                        pVar2 = null;
                    }
                    if (i29 != 0) {
                        fVar3 = null;
                    } else {
                        fVar3 = fVar;
                    }
                    if (i32 != 0) {
                        j21 = O1.p.f14409c;
                    } else {
                        j21 = j12;
                    }
                    if (i34 != 0) {
                        iVar6 = null;
                    } else {
                        iVar6 = iVar2;
                    }
                    if (i36 != 0) {
                        hVar3 = null;
                    } else {
                        hVar3 = hVar;
                    }
                    if (i39 != 0) {
                        j22 = O1.p.f14409c;
                    } else {
                        j22 = j13;
                    }
                    if (i42 != 0) {
                        i43 = 1;
                    }
                    if (i45 != 0) {
                        z13 = true;
                    } else {
                        z13 = z10;
                    }
                    if (i48 != 0) {
                        i56 = Log.LOG_LEVEL_OFF;
                    } else {
                        i56 = i11;
                    }
                    if (i50 == 0) {
                    }
                    if (i52 != 0) {
                        lVar3 = null;
                    } else {
                        lVar3 = lVar;
                    }
                    if ((i15 & 131072) != 0) {
                        x12 = (X) c6994qI.y(f78580a);
                        i49 &= -29360129;
                    } else {
                        x12 = x10;
                    }
                } else {
                    if (i58 != 0) {
                        iVar3 = i.a.f14365a;
                    }
                    if (i17 != 0) {
                        j19 = C2558y.f23311i;
                    } else {
                        j19 = j10;
                    }
                    if (i22 != 0) {
                        j20 = O1.p.f14409c;
                    } else {
                        j20 = j14;
                    }
                    if (i25 != 0) {
                        nVar2 = null;
                    }
                    if (i27 != 0) {
                        pVar2 = null;
                    }
                    if (i29 != 0) {
                        fVar3 = null;
                    } else {
                        fVar3 = fVar;
                    }
                    if (i32 != 0) {
                        j21 = O1.p.f14409c;
                    } else {
                        j21 = j12;
                    }
                    if (i34 != 0) {
                        iVar6 = null;
                    } else {
                        iVar6 = iVar2;
                    }
                    if (i36 != 0) {
                        hVar3 = null;
                    } else {
                        hVar3 = hVar;
                    }
                    if (i39 != 0) {
                        j22 = O1.p.f14409c;
                    } else {
                        j22 = j13;
                    }
                    if (i42 != 0) {
                        i43 = 1;
                    }
                    if (i45 != 0) {
                        z13 = true;
                    } else {
                        z13 = z10;
                    }
                    if (i48 != 0) {
                        i56 = Log.LOG_LEVEL_OFF;
                    } else {
                        i56 = i11;
                    }
                    if (i50 == 0) {
                    }
                    if (i52 != 0) {
                        lVar3 = null;
                    } else {
                        lVar3 = lVar;
                    }
                    if ((i15 & 131072) != 0) {
                        x12 = (X) c6994qI.y(f78580a);
                        i49 &= -29360129;
                    } else {
                        x12 = x10;
                    }
                }
                c6994qI.Z();
                j23 = j19;
                c6994qI.P(-565217106);
                if (j23 != 16) {
                    j24 = j23;
                    z14 = false;
                } else {
                    c6994qI.P(-565216333);
                    jB = x12.b();
                    if (jB == 16) {
                        jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                    }
                    long j21115 = jB;
                    z14 = false;
                    c6994qI.Y(false);
                    j24 = j21115;
                }
                c6994qI.Y(z14);
                r10 = z14;
                if (hVar3 != null) {
                    r10 = hVar3.f9874a;
                }
                int i5114 = i49 << 6;
                int i611115 = i56;
                int i611116 = i43;
                i iVar112 = iVar3;
                boolean z1110 = z13;
                l lVar19 = lVar3;
                int i611117 = i57;
                S.b(str, iVar112, X.e(x12, j24, j20, pVar2, nVar2, fVar3, j21, iVar6, r10 == true ? 1 : 0, j22, 16609104), lVar19, i611116, z1110, i611115, i611117, null, c6994qI, ((i49 >> 9) & 7168) | (i16 & 126) | (i5114 & 57344) | (i5114 & 458752) | (i5114 & 3670016) | (i5114 & 29360128) | ((i16 << 18) & 1879048192), 256);
                c6994q = c6994qI;
                x11 = x12;
                i53 = i56;
                i55 = i43;
                nVar3 = nVar2;
                iVar5 = iVar3;
                z12 = z13;
                lVar2 = lVar3;
                i54 = i57;
                j15 = j23;
                fVar2 = fVar3;
                pVar3 = pVar2;
                j18 = j22;
                long j21116 = j20;
                iVar4 = iVar6;
                hVar2 = hVar3;
                j16 = j21116;
                j17 = j21;
            } else {
                C6994q c6994q17 = c6994qI;
                c6994q17.I();
                j15 = j10;
                iVar4 = iVar2;
                z12 = z10;
                i53 = i11;
                i54 = i12;
                lVar2 = lVar;
                x11 = x10;
                i55 = i43;
                nVar3 = nVar2;
                iVar5 = iVar3;
                j16 = j14;
                pVar3 = pVar2;
                fVar2 = fVar;
                j17 = j12;
                hVar2 = hVar;
                j18 = j13;
                c6994q = c6994q17;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: w0.Q5
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i13 | 1);
                        int iM2 = o.m(i14);
                        X x13 = x11;
                        int i611118 = i15;
                        S5.b(str, iVar5, j15, j16, nVar3, pVar3, fVar2, j17, iVar4, hVar2, j18, i55, z12, i53, i54, lVar2, x13, (InterfaceC6988n) obj, iM, iM2, i611118);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i16 |= 48;
        iVar3 = iVar;
        i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= BR.showDescription;
        } else if ((i13 & BR.showDescription) == 0) {
            if (c6994qI.f(j10)) {
                i18 = 256;
            } else {
                i18 = 128;
            }
            i16 |= i18;
        }
        i19 = i15 & 8;
        i20 = C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
        if (i19 != 0) {
            i16 |= 3072;
        } else if ((i13 & 3072) == 0) {
            if (c6994qI.C(null)) {
                i21 = 2048;
            } else {
                i21 = 1024;
            }
            i16 |= i21;
        }
        i22 = i15 & 16;
        i23 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
        if (i22 != 0) {
            i16 |= 24576;
            j14 = j11;
        } else {
            j14 = j11;
            if ((i13 & 24576) == 0) {
                if (c6994qI.f(j14)) {
                    i24 = 16384;
                } else {
                    i24 = 8192;
                }
                i16 |= i24;
            }
        }
        i25 = i15 & 32;
        if (i25 != 0) {
            i16 |= 196608;
            nVar2 = nVar;
        } else {
            nVar2 = nVar;
            if ((i13 & 196608) == 0) {
                if (c6994qI.O(nVar2)) {
                    i26 = 131072;
                } else {
                    i26 = 65536;
                }
                i16 |= i26;
            }
        }
        i27 = i15 & 64;
        if (i27 != 0) {
            i16 |= 1572864;
            pVar2 = pVar;
        } else {
            pVar2 = pVar;
            if ((i13 & 1572864) == 0) {
                if (c6994qI.O(pVar2)) {
                    i28 = 1048576;
                } else {
                    i28 = 524288;
                }
                i16 |= i28;
            }
        }
        i29 = i15 & 128;
        i30 = 4194304;
        if (i29 != 0) {
            if ((i13 & 12582912) == 0) {
                if (c6994qI.O(fVar)) {
                    i31 = 8388608;
                } else {
                    i31 = 4194304;
                }
                i16 |= i31;
            }
            i32 = i15 & 256;
            if (i32 != 0) {
                i16 |= 100663296;
            } else if ((i13 & 100663296) == 0) {
                if (c6994qI.f(j12)) {
                    i33 = 67108864;
                } else {
                    i33 = 33554432;
                }
                i16 |= i33;
            }
            i34 = i15 & 512;
            if (i34 != 0) {
                if ((i13 & C.ENCODING_PCM_32BIT) == 0) {
                    if (c6994qI.O(iVar2)) {
                        i35 = 536870912;
                    } else {
                        i35 = 268435456;
                    }
                    i16 |= i35;
                }
                i36 = i15 & 1024;
                if (i36 != 0) {
                    i37 = i14 | 6;
                } else if ((i14 & 6) == 0) {
                    if (c6994qI.O(hVar)) {
                        i38 = 4;
                    } else {
                        i38 = 2;
                    }
                    i37 = i14 | i38;
                } else {
                    i37 = i14;
                }
                i39 = i15 & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                if (i39 != 0) {
                    i37 |= 48;
                } else if ((i14 & 48) == 0) {
                    if (c6994qI.f(j13)) {
                        i40 = 32;
                    } else {
                        i40 = 16;
                    }
                    i37 |= i40;
                }
                i41 = i37;
                i42 = i15 & 4096;
                if (i42 != 0) {
                    if ((i14 & BR.showDescription) == 0) {
                        i43 = i10;
                        if (c6994qI.e(i43)) {
                            i44 = 256;
                        } else {
                            i44 = 128;
                        }
                        i41 |= i44;
                    }
                    i45 = i15 & C.ROLE_FLAG_EASY_TO_READ;
                    if (i45 != 0) {
                        i47 = i41 | 3072;
                    } else {
                        i46 = i41;
                        if ((i14 & 3072) == 0) {
                            if (!c6994qI.c(z10)) {
                                i20 = 1024;
                            }
                            i47 = i46 | i20;
                        } else {
                            i47 = i46;
                        }
                    }
                    i48 = i15 & C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    if (i48 != 0) {
                        i49 = i47;
                        if ((i14 & 24576) == 0) {
                            if (!c6994qI.e(i11)) {
                                i23 = 8192;
                            }
                            i49 |= i23;
                        }
                        i50 = i15 & 32768;
                        if (i50 != 0) {
                            i49 |= 196608;
                        } else if ((i14 & 196608) == 0) {
                            if (c6994qI.e(i12)) {
                                i51 = 131072;
                            } else {
                                i51 = 65536;
                            }
                            i49 |= i51;
                        }
                        i52 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        if (i52 != 0) {
                            i49 |= 1572864;
                        } else if ((i14 & 1572864) == 0) {
                            i49 |= c6994qI.C(lVar) ? 1048576 : 524288;
                        }
                        if ((i14 & 12582912) != 0) {
                            if ((i15 & 131072) == 0) {
                                i30 = 8388608;
                            }
                            i49 |= i30;
                        }
                        if ((i16 & 306783379) == 306783378) {
                            z11 = true;
                        } else {
                            z11 = true;
                        }
                        if (c6994qI.s(i16 & 1, z11)) {
                            c6994qI.z0();
                            if ((i13 & 1) != 0) {
                                if (i58 != 0) {
                                    iVar3 = i.a.f14365a;
                                }
                                if (i17 != 0) {
                                    j19 = C2558y.f23311i;
                                } else {
                                    j19 = j10;
                                }
                                if (i22 != 0) {
                                    j20 = O1.p.f14409c;
                                } else {
                                    j20 = j14;
                                }
                                if (i25 != 0) {
                                    nVar2 = null;
                                }
                                if (i27 != 0) {
                                    pVar2 = null;
                                }
                                if (i29 != 0) {
                                    fVar3 = null;
                                } else {
                                    fVar3 = fVar;
                                }
                                if (i32 != 0) {
                                    j21 = O1.p.f14409c;
                                } else {
                                    j21 = j12;
                                }
                                if (i34 != 0) {
                                    iVar6 = null;
                                } else {
                                    iVar6 = iVar2;
                                }
                                if (i36 != 0) {
                                    hVar3 = null;
                                } else {
                                    hVar3 = hVar;
                                }
                                if (i39 != 0) {
                                    j22 = O1.p.f14409c;
                                } else {
                                    j22 = j13;
                                }
                                if (i42 != 0) {
                                    i43 = 1;
                                }
                                if (i45 != 0) {
                                    z13 = true;
                                } else {
                                    z13 = z10;
                                }
                                if (i48 != 0) {
                                    i56 = Log.LOG_LEVEL_OFF;
                                } else {
                                    i56 = i11;
                                }
                                if (i50 == 0) {
                                }
                                if (i52 != 0) {
                                    lVar3 = null;
                                } else {
                                    lVar3 = lVar;
                                }
                                if ((i15 & 131072) != 0) {
                                    x12 = (X) c6994qI.y(f78580a);
                                    i49 &= -29360129;
                                } else {
                                    x12 = x10;
                                }
                            } else {
                                if (i58 != 0) {
                                    iVar3 = i.a.f14365a;
                                }
                                if (i17 != 0) {
                                    j19 = C2558y.f23311i;
                                } else {
                                    j19 = j10;
                                }
                                if (i22 != 0) {
                                    j20 = O1.p.f14409c;
                                } else {
                                    j20 = j14;
                                }
                                if (i25 != 0) {
                                    nVar2 = null;
                                }
                                if (i27 != 0) {
                                    pVar2 = null;
                                }
                                if (i29 != 0) {
                                    fVar3 = null;
                                } else {
                                    fVar3 = fVar;
                                }
                                if (i32 != 0) {
                                    j21 = O1.p.f14409c;
                                } else {
                                    j21 = j12;
                                }
                                if (i34 != 0) {
                                    iVar6 = null;
                                } else {
                                    iVar6 = iVar2;
                                }
                                if (i36 != 0) {
                                    hVar3 = null;
                                } else {
                                    hVar3 = hVar;
                                }
                                if (i39 != 0) {
                                    j22 = O1.p.f14409c;
                                } else {
                                    j22 = j13;
                                }
                                if (i42 != 0) {
                                    i43 = 1;
                                }
                                if (i45 != 0) {
                                    z13 = true;
                                } else {
                                    z13 = z10;
                                }
                                if (i48 != 0) {
                                    i56 = Log.LOG_LEVEL_OFF;
                                } else {
                                    i56 = i11;
                                }
                                if (i50 == 0) {
                                }
                                if (i52 != 0) {
                                    lVar3 = null;
                                } else {
                                    lVar3 = lVar;
                                }
                                if ((i15 & 131072) != 0) {
                                    x12 = (X) c6994qI.y(f78580a);
                                    i49 &= -29360129;
                                } else {
                                    x12 = x10;
                                }
                            }
                            c6994qI.Z();
                            j23 = j19;
                            c6994qI.P(-565217106);
                            if (j23 != 16) {
                                j24 = j23;
                                z14 = false;
                            } else {
                                c6994qI.P(-565216333);
                                jB = x12.b();
                                if (jB == 16) {
                                    jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                                }
                                long j21117 = jB;
                                z14 = false;
                                c6994qI.Y(false);
                                j24 = j21117;
                            }
                            c6994qI.Y(z14);
                            r10 = z14;
                            if (hVar3 != null) {
                                r10 = hVar3.f9874a;
                            }
                            int i5115 = i49 << 6;
                            int i611118 = i56;
                            int i611119 = i43;
                            i iVar113 = iVar3;
                            boolean z1111 = z13;
                            l lVar110 = lVar3;
                            int i6111110 = i57;
                            S.b(str, iVar113, X.e(x12, j24, j20, pVar2, nVar2, fVar3, j21, iVar6, r10 == true ? 1 : 0, j22, 16609104), lVar110, i611119, z1111, i611118, i6111110, null, c6994qI, ((i49 >> 9) & 7168) | (i16 & 126) | (i5115 & 57344) | (i5115 & 458752) | (i5115 & 3670016) | (i5115 & 29360128) | ((i16 << 18) & 1879048192), 256);
                            c6994q = c6994qI;
                            x11 = x12;
                            i53 = i56;
                            i55 = i43;
                            nVar3 = nVar2;
                            iVar5 = iVar3;
                            z12 = z13;
                            lVar2 = lVar3;
                            i54 = i57;
                            j15 = j23;
                            fVar2 = fVar3;
                            pVar3 = pVar2;
                            j18 = j22;
                            long j21118 = j20;
                            iVar4 = iVar6;
                            hVar2 = hVar3;
                            j16 = j21118;
                            j17 = j21;
                        } else {
                            C6994q c6994q18 = c6994qI;
                            c6994q18.I();
                            j15 = j10;
                            iVar4 = iVar2;
                            z12 = z10;
                            i53 = i11;
                            i54 = i12;
                            lVar2 = lVar;
                            x11 = x10;
                            i55 = i43;
                            nVar3 = nVar2;
                            iVar5 = iVar3;
                            j16 = j14;
                            pVar3 = pVar2;
                            fVar2 = fVar;
                            j17 = j12;
                            hVar2 = hVar;
                            j18 = j13;
                            c6994q = c6994q18;
                        }
                        s0A0 = c6994q.a0();
                        if (s0A0 != null) {
                            s0A0.f85921d = new p() { // from class: w0.Q5
                                @Override // p308oi.p
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iM = o.m(i13 | 1);
                                    int iM2 = o.m(i14);
                                    X x13 = x11;
                                    int i6111111 = i15;
                                    S5.b(str, iVar5, j15, j16, nVar3, pVar3, fVar2, j17, iVar4, hVar2, j18, i55, z12, i53, i54, lVar2, x13, (InterfaceC6988n) obj, iM, iM2, i6111111);
                                    return Unit.f62964a;
                                }
                            };
                        }
                    }
                    i49 = i47 | 24576;
                    i50 = i15 & 32768;
                    if (i50 != 0) {
                        i49 |= 196608;
                    } else if ((i14 & 196608) == 0) {
                        if (c6994qI.e(i12)) {
                            i51 = 131072;
                        } else {
                            i51 = 65536;
                        }
                        i49 |= i51;
                    }
                    i52 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    if (i52 != 0) {
                        i49 |= 1572864;
                    } else if ((i14 & 1572864) == 0) {
                        i49 |= c6994qI.C(lVar) ? 1048576 : 524288;
                    }
                    if ((i14 & 12582912) != 0) {
                        if ((i15 & 131072) == 0) {
                            i30 = 8388608;
                        }
                        i49 |= i30;
                    }
                    if ((i16 & 306783379) == 306783378) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    if (c6994qI.s(i16 & 1, z11)) {
                        c6994qI.z0();
                        if ((i13 & 1) != 0) {
                            if (i58 != 0) {
                                iVar3 = i.a.f14365a;
                            }
                            if (i17 != 0) {
                                j19 = C2558y.f23311i;
                            } else {
                                j19 = j10;
                            }
                            if (i22 != 0) {
                                j20 = O1.p.f14409c;
                            } else {
                                j20 = j14;
                            }
                            if (i25 != 0) {
                                nVar2 = null;
                            }
                            if (i27 != 0) {
                                pVar2 = null;
                            }
                            if (i29 != 0) {
                                fVar3 = null;
                            } else {
                                fVar3 = fVar;
                            }
                            if (i32 != 0) {
                                j21 = O1.p.f14409c;
                            } else {
                                j21 = j12;
                            }
                            if (i34 != 0) {
                                iVar6 = null;
                            } else {
                                iVar6 = iVar2;
                            }
                            if (i36 != 0) {
                                hVar3 = null;
                            } else {
                                hVar3 = hVar;
                            }
                            if (i39 != 0) {
                                j22 = O1.p.f14409c;
                            } else {
                                j22 = j13;
                            }
                            if (i42 != 0) {
                                i43 = 1;
                            }
                            if (i45 != 0) {
                                z13 = true;
                            } else {
                                z13 = z10;
                            }
                            if (i48 != 0) {
                                i56 = Log.LOG_LEVEL_OFF;
                            } else {
                                i56 = i11;
                            }
                            if (i50 == 0) {
                            }
                            if (i52 != 0) {
                                lVar3 = null;
                            } else {
                                lVar3 = lVar;
                            }
                            if ((i15 & 131072) != 0) {
                                x12 = (X) c6994qI.y(f78580a);
                                i49 &= -29360129;
                            } else {
                                x12 = x10;
                            }
                        } else {
                            if (i58 != 0) {
                                iVar3 = i.a.f14365a;
                            }
                            if (i17 != 0) {
                                j19 = C2558y.f23311i;
                            } else {
                                j19 = j10;
                            }
                            if (i22 != 0) {
                                j20 = O1.p.f14409c;
                            } else {
                                j20 = j14;
                            }
                            if (i25 != 0) {
                                nVar2 = null;
                            }
                            if (i27 != 0) {
                                pVar2 = null;
                            }
                            if (i29 != 0) {
                                fVar3 = null;
                            } else {
                                fVar3 = fVar;
                            }
                            if (i32 != 0) {
                                j21 = O1.p.f14409c;
                            } else {
                                j21 = j12;
                            }
                            if (i34 != 0) {
                                iVar6 = null;
                            } else {
                                iVar6 = iVar2;
                            }
                            if (i36 != 0) {
                                hVar3 = null;
                            } else {
                                hVar3 = hVar;
                            }
                            if (i39 != 0) {
                                j22 = O1.p.f14409c;
                            } else {
                                j22 = j13;
                            }
                            if (i42 != 0) {
                                i43 = 1;
                            }
                            if (i45 != 0) {
                                z13 = true;
                            } else {
                                z13 = z10;
                            }
                            if (i48 != 0) {
                                i56 = Log.LOG_LEVEL_OFF;
                            } else {
                                i56 = i11;
                            }
                            if (i50 == 0) {
                            }
                            if (i52 != 0) {
                                lVar3 = null;
                            } else {
                                lVar3 = lVar;
                            }
                            if ((i15 & 131072) != 0) {
                                x12 = (X) c6994qI.y(f78580a);
                                i49 &= -29360129;
                            } else {
                                x12 = x10;
                            }
                        }
                        c6994qI.Z();
                        j23 = j19;
                        c6994qI.P(-565217106);
                        if (j23 != 16) {
                            j24 = j23;
                            z14 = false;
                        } else {
                            c6994qI.P(-565216333);
                            jB = x12.b();
                            if (jB == 16) {
                                jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                            }
                            long j21119 = jB;
                            z14 = false;
                            c6994qI.Y(false);
                            j24 = j21119;
                        }
                        c6994qI.Y(z14);
                        r10 = z14;
                        if (hVar3 != null) {
                            r10 = hVar3.f9874a;
                        }
                        int i5116 = i49 << 6;
                        int i6111111 = i56;
                        int i6111112 = i43;
                        i iVar114 = iVar3;
                        boolean z1112 = z13;
                        l lVar111 = lVar3;
                        int i6111113 = i57;
                        S.b(str, iVar114, X.e(x12, j24, j20, pVar2, nVar2, fVar3, j21, iVar6, r10 == true ? 1 : 0, j22, 16609104), lVar111, i6111112, z1112, i6111111, i6111113, null, c6994qI, ((i49 >> 9) & 7168) | (i16 & 126) | (i5116 & 57344) | (i5116 & 458752) | (i5116 & 3670016) | (i5116 & 29360128) | ((i16 << 18) & 1879048192), 256);
                        c6994q = c6994qI;
                        x11 = x12;
                        i53 = i56;
                        i55 = i43;
                        nVar3 = nVar2;
                        iVar5 = iVar3;
                        z12 = z13;
                        lVar2 = lVar3;
                        i54 = i57;
                        j15 = j23;
                        fVar2 = fVar3;
                        pVar3 = pVar2;
                        j18 = j22;
                        long j211110 = j20;
                        iVar4 = iVar6;
                        hVar2 = hVar3;
                        j16 = j211110;
                        j17 = j21;
                    } else {
                        C6994q c6994q19 = c6994qI;
                        c6994q19.I();
                        j15 = j10;
                        iVar4 = iVar2;
                        z12 = z10;
                        i53 = i11;
                        i54 = i12;
                        lVar2 = lVar;
                        x11 = x10;
                        i55 = i43;
                        nVar3 = nVar2;
                        iVar5 = iVar3;
                        j16 = j14;
                        pVar3 = pVar2;
                        fVar2 = fVar;
                        j17 = j12;
                        hVar2 = hVar;
                        j18 = j13;
                        c6994q = c6994q19;
                    }
                    s0A0 = c6994q.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p() { // from class: w0.Q5
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = o.m(i13 | 1);
                                int iM2 = o.m(i14);
                                X x13 = x11;
                                int i6111114 = i15;
                                S5.b(str, iVar5, j15, j16, nVar3, pVar3, fVar2, j17, iVar4, hVar2, j18, i55, z12, i53, i54, lVar2, x13, (InterfaceC6988n) obj, iM, iM2, i6111114);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i41 |= BR.showDescription;
                i43 = i10;
                i45 = i15 & C.ROLE_FLAG_EASY_TO_READ;
                if (i45 != 0) {
                    i47 = i41 | 3072;
                } else {
                    i46 = i41;
                    if ((i14 & 3072) == 0) {
                        if (!c6994qI.c(z10)) {
                            i20 = 1024;
                        }
                        i47 = i46 | i20;
                    } else {
                        i47 = i46;
                    }
                }
                i48 = i15 & C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                if (i48 != 0) {
                    i49 = i47;
                    if ((i14 & 24576) == 0) {
                        if (!c6994qI.e(i11)) {
                            i23 = 8192;
                        }
                        i49 |= i23;
                    }
                    i50 = i15 & 32768;
                    if (i50 != 0) {
                        i49 |= 196608;
                    } else if ((i14 & 196608) == 0) {
                        if (c6994qI.e(i12)) {
                            i51 = 131072;
                        } else {
                            i51 = 65536;
                        }
                        i49 |= i51;
                    }
                    i52 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    if (i52 != 0) {
                        i49 |= 1572864;
                    } else if ((i14 & 1572864) == 0) {
                        i49 |= c6994qI.C(lVar) ? 1048576 : 524288;
                    }
                    if ((i14 & 12582912) != 0) {
                        if ((i15 & 131072) == 0) {
                            i30 = 8388608;
                        }
                        i49 |= i30;
                    }
                    if ((i16 & 306783379) == 306783378) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    if (c6994qI.s(i16 & 1, z11)) {
                        c6994qI.z0();
                        if ((i13 & 1) != 0) {
                            if (i58 != 0) {
                                iVar3 = i.a.f14365a;
                            }
                            if (i17 != 0) {
                                j19 = C2558y.f23311i;
                            } else {
                                j19 = j10;
                            }
                            if (i22 != 0) {
                                j20 = O1.p.f14409c;
                            } else {
                                j20 = j14;
                            }
                            if (i25 != 0) {
                                nVar2 = null;
                            }
                            if (i27 != 0) {
                                pVar2 = null;
                            }
                            if (i29 != 0) {
                                fVar3 = null;
                            } else {
                                fVar3 = fVar;
                            }
                            if (i32 != 0) {
                                j21 = O1.p.f14409c;
                            } else {
                                j21 = j12;
                            }
                            if (i34 != 0) {
                                iVar6 = null;
                            } else {
                                iVar6 = iVar2;
                            }
                            if (i36 != 0) {
                                hVar3 = null;
                            } else {
                                hVar3 = hVar;
                            }
                            if (i39 != 0) {
                                j22 = O1.p.f14409c;
                            } else {
                                j22 = j13;
                            }
                            if (i42 != 0) {
                                i43 = 1;
                            }
                            if (i45 != 0) {
                                z13 = true;
                            } else {
                                z13 = z10;
                            }
                            if (i48 != 0) {
                                i56 = Log.LOG_LEVEL_OFF;
                            } else {
                                i56 = i11;
                            }
                            if (i50 == 0) {
                            }
                            if (i52 != 0) {
                                lVar3 = null;
                            } else {
                                lVar3 = lVar;
                            }
                            if ((i15 & 131072) != 0) {
                                x12 = (X) c6994qI.y(f78580a);
                                i49 &= -29360129;
                            } else {
                                x12 = x10;
                            }
                        } else {
                            if (i58 != 0) {
                                iVar3 = i.a.f14365a;
                            }
                            if (i17 != 0) {
                                j19 = C2558y.f23311i;
                            } else {
                                j19 = j10;
                            }
                            if (i22 != 0) {
                                j20 = O1.p.f14409c;
                            } else {
                                j20 = j14;
                            }
                            if (i25 != 0) {
                                nVar2 = null;
                            }
                            if (i27 != 0) {
                                pVar2 = null;
                            }
                            if (i29 != 0) {
                                fVar3 = null;
                            } else {
                                fVar3 = fVar;
                            }
                            if (i32 != 0) {
                                j21 = O1.p.f14409c;
                            } else {
                                j21 = j12;
                            }
                            if (i34 != 0) {
                                iVar6 = null;
                            } else {
                                iVar6 = iVar2;
                            }
                            if (i36 != 0) {
                                hVar3 = null;
                            } else {
                                hVar3 = hVar;
                            }
                            if (i39 != 0) {
                                j22 = O1.p.f14409c;
                            } else {
                                j22 = j13;
                            }
                            if (i42 != 0) {
                                i43 = 1;
                            }
                            if (i45 != 0) {
                                z13 = true;
                            } else {
                                z13 = z10;
                            }
                            if (i48 != 0) {
                                i56 = Log.LOG_LEVEL_OFF;
                            } else {
                                i56 = i11;
                            }
                            if (i50 == 0) {
                            }
                            if (i52 != 0) {
                                lVar3 = null;
                            } else {
                                lVar3 = lVar;
                            }
                            if ((i15 & 131072) != 0) {
                                x12 = (X) c6994qI.y(f78580a);
                                i49 &= -29360129;
                            } else {
                                x12 = x10;
                            }
                        }
                        c6994qI.Z();
                        j23 = j19;
                        c6994qI.P(-565217106);
                        if (j23 != 16) {
                            j24 = j23;
                            z14 = false;
                        } else {
                            c6994qI.P(-565216333);
                            jB = x12.b();
                            if (jB == 16) {
                                jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                            }
                            long j211111 = jB;
                            z14 = false;
                            c6994qI.Y(false);
                            j24 = j211111;
                        }
                        c6994qI.Y(z14);
                        r10 = z14;
                        if (hVar3 != null) {
                            r10 = hVar3.f9874a;
                        }
                        int i5117 = i49 << 6;
                        int i6111114 = i56;
                        int i6111115 = i43;
                        i iVar115 = iVar3;
                        boolean z1113 = z13;
                        l lVar112 = lVar3;
                        int i6111116 = i57;
                        S.b(str, iVar115, X.e(x12, j24, j20, pVar2, nVar2, fVar3, j21, iVar6, r10 == true ? 1 : 0, j22, 16609104), lVar112, i6111115, z1113, i6111114, i6111116, null, c6994qI, ((i49 >> 9) & 7168) | (i16 & 126) | (i5117 & 57344) | (i5117 & 458752) | (i5117 & 3670016) | (i5117 & 29360128) | ((i16 << 18) & 1879048192), 256);
                        c6994q = c6994qI;
                        x11 = x12;
                        i53 = i56;
                        i55 = i43;
                        nVar3 = nVar2;
                        iVar5 = iVar3;
                        z12 = z13;
                        lVar2 = lVar3;
                        i54 = i57;
                        j15 = j23;
                        fVar2 = fVar3;
                        pVar3 = pVar2;
                        j18 = j22;
                        long j211112 = j20;
                        iVar4 = iVar6;
                        hVar2 = hVar3;
                        j16 = j211112;
                        j17 = j21;
                    } else {
                        C6994q c6994q110 = c6994qI;
                        c6994q110.I();
                        j15 = j10;
                        iVar4 = iVar2;
                        z12 = z10;
                        i53 = i11;
                        i54 = i12;
                        lVar2 = lVar;
                        x11 = x10;
                        i55 = i43;
                        nVar3 = nVar2;
                        iVar5 = iVar3;
                        j16 = j14;
                        pVar3 = pVar2;
                        fVar2 = fVar;
                        j17 = j12;
                        hVar2 = hVar;
                        j18 = j13;
                        c6994q = c6994q110;
                    }
                    s0A0 = c6994q.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p() { // from class: w0.Q5
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = o.m(i13 | 1);
                                int iM2 = o.m(i14);
                                X x13 = x11;
                                int i6111117 = i15;
                                S5.b(str, iVar5, j15, j16, nVar3, pVar3, fVar2, j17, iVar4, hVar2, j18, i55, z12, i53, i54, lVar2, x13, (InterfaceC6988n) obj, iM, iM2, i6111117);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i49 = i47 | 24576;
                i50 = i15 & 32768;
                if (i50 != 0) {
                    i49 |= 196608;
                } else if ((i14 & 196608) == 0) {
                    if (c6994qI.e(i12)) {
                        i51 = 131072;
                    } else {
                        i51 = 65536;
                    }
                    i49 |= i51;
                }
                i52 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
                if (i52 != 0) {
                    i49 |= 1572864;
                } else if ((i14 & 1572864) == 0) {
                    i49 |= c6994qI.C(lVar) ? 1048576 : 524288;
                }
                if ((i14 & 12582912) != 0) {
                    if ((i15 & 131072) == 0) {
                        i30 = 8388608;
                    }
                    i49 |= i30;
                }
                if ((i16 & 306783379) == 306783378) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                if (c6994qI.s(i16 & 1, z11)) {
                    c6994qI.z0();
                    if ((i13 & 1) != 0) {
                        if (i58 != 0) {
                            iVar3 = i.a.f14365a;
                        }
                        if (i17 != 0) {
                            j19 = C2558y.f23311i;
                        } else {
                            j19 = j10;
                        }
                        if (i22 != 0) {
                            j20 = O1.p.f14409c;
                        } else {
                            j20 = j14;
                        }
                        if (i25 != 0) {
                            nVar2 = null;
                        }
                        if (i27 != 0) {
                            pVar2 = null;
                        }
                        if (i29 != 0) {
                            fVar3 = null;
                        } else {
                            fVar3 = fVar;
                        }
                        if (i32 != 0) {
                            j21 = O1.p.f14409c;
                        } else {
                            j21 = j12;
                        }
                        if (i34 != 0) {
                            iVar6 = null;
                        } else {
                            iVar6 = iVar2;
                        }
                        if (i36 != 0) {
                            hVar3 = null;
                        } else {
                            hVar3 = hVar;
                        }
                        if (i39 != 0) {
                            j22 = O1.p.f14409c;
                        } else {
                            j22 = j13;
                        }
                        if (i42 != 0) {
                            i43 = 1;
                        }
                        if (i45 != 0) {
                            z13 = true;
                        } else {
                            z13 = z10;
                        }
                        if (i48 != 0) {
                            i56 = Log.LOG_LEVEL_OFF;
                        } else {
                            i56 = i11;
                        }
                        if (i50 == 0) {
                        }
                        if (i52 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar;
                        }
                        if ((i15 & 131072) != 0) {
                            x12 = (X) c6994qI.y(f78580a);
                            i49 &= -29360129;
                        } else {
                            x12 = x10;
                        }
                    } else {
                        if (i58 != 0) {
                            iVar3 = i.a.f14365a;
                        }
                        if (i17 != 0) {
                            j19 = C2558y.f23311i;
                        } else {
                            j19 = j10;
                        }
                        if (i22 != 0) {
                            j20 = O1.p.f14409c;
                        } else {
                            j20 = j14;
                        }
                        if (i25 != 0) {
                            nVar2 = null;
                        }
                        if (i27 != 0) {
                            pVar2 = null;
                        }
                        if (i29 != 0) {
                            fVar3 = null;
                        } else {
                            fVar3 = fVar;
                        }
                        if (i32 != 0) {
                            j21 = O1.p.f14409c;
                        } else {
                            j21 = j12;
                        }
                        if (i34 != 0) {
                            iVar6 = null;
                        } else {
                            iVar6 = iVar2;
                        }
                        if (i36 != 0) {
                            hVar3 = null;
                        } else {
                            hVar3 = hVar;
                        }
                        if (i39 != 0) {
                            j22 = O1.p.f14409c;
                        } else {
                            j22 = j13;
                        }
                        if (i42 != 0) {
                            i43 = 1;
                        }
                        if (i45 != 0) {
                            z13 = true;
                        } else {
                            z13 = z10;
                        }
                        if (i48 != 0) {
                            i56 = Log.LOG_LEVEL_OFF;
                        } else {
                            i56 = i11;
                        }
                        if (i50 == 0) {
                        }
                        if (i52 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar;
                        }
                        if ((i15 & 131072) != 0) {
                            x12 = (X) c6994qI.y(f78580a);
                            i49 &= -29360129;
                        } else {
                            x12 = x10;
                        }
                    }
                    c6994qI.Z();
                    j23 = j19;
                    c6994qI.P(-565217106);
                    if (j23 != 16) {
                        j24 = j23;
                        z14 = false;
                    } else {
                        c6994qI.P(-565216333);
                        jB = x12.b();
                        if (jB == 16) {
                            jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                        }
                        long j211113 = jB;
                        z14 = false;
                        c6994qI.Y(false);
                        j24 = j211113;
                    }
                    c6994qI.Y(z14);
                    r10 = z14;
                    if (hVar3 != null) {
                        r10 = hVar3.f9874a;
                    }
                    int i5118 = i49 << 6;
                    int i6111117 = i56;
                    int i6111118 = i43;
                    i iVar116 = iVar3;
                    boolean z1114 = z13;
                    l lVar113 = lVar3;
                    int i6111119 = i57;
                    S.b(str, iVar116, X.e(x12, j24, j20, pVar2, nVar2, fVar3, j21, iVar6, r10 == true ? 1 : 0, j22, 16609104), lVar113, i6111118, z1114, i6111117, i6111119, null, c6994qI, ((i49 >> 9) & 7168) | (i16 & 126) | (i5118 & 57344) | (i5118 & 458752) | (i5118 & 3670016) | (i5118 & 29360128) | ((i16 << 18) & 1879048192), 256);
                    c6994q = c6994qI;
                    x11 = x12;
                    i53 = i56;
                    i55 = i43;
                    nVar3 = nVar2;
                    iVar5 = iVar3;
                    z12 = z13;
                    lVar2 = lVar3;
                    i54 = i57;
                    j15 = j23;
                    fVar2 = fVar3;
                    pVar3 = pVar2;
                    j18 = j22;
                    long j211114 = j20;
                    iVar4 = iVar6;
                    hVar2 = hVar3;
                    j16 = j211114;
                    j17 = j21;
                } else {
                    C6994q c6994q111 = c6994qI;
                    c6994q111.I();
                    j15 = j10;
                    iVar4 = iVar2;
                    z12 = z10;
                    i53 = i11;
                    i54 = i12;
                    lVar2 = lVar;
                    x11 = x10;
                    i55 = i43;
                    nVar3 = nVar2;
                    iVar5 = iVar3;
                    j16 = j14;
                    pVar3 = pVar2;
                    fVar2 = fVar;
                    j17 = j12;
                    hVar2 = hVar;
                    j18 = j13;
                    c6994q = c6994q111;
                }
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: w0.Q5
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(i13 | 1);
                            int iM2 = o.m(i14);
                            X x13 = x11;
                            int i61111110 = i15;
                            S5.b(str, iVar5, j15, j16, nVar3, pVar3, fVar2, j17, iVar4, hVar2, j18, i55, z12, i53, i54, lVar2, x13, (InterfaceC6988n) obj, iM, iM2, i61111110);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i16 |= C.ENCODING_PCM_32BIT;
            i36 = i15 & 1024;
            if (i36 != 0) {
                i37 = i14 | 6;
            } else if ((i14 & 6) == 0) {
                if (c6994qI.O(hVar)) {
                    i38 = 4;
                } else {
                    i38 = 2;
                }
                i37 = i14 | i38;
            } else {
                i37 = i14;
            }
            i39 = i15 & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            if (i39 != 0) {
                i37 |= 48;
            } else if ((i14 & 48) == 0) {
                if (c6994qI.f(j13)) {
                    i40 = 32;
                } else {
                    i40 = 16;
                }
                i37 |= i40;
            }
            i41 = i37;
            i42 = i15 & 4096;
            if (i42 != 0) {
                if ((i14 & BR.showDescription) == 0) {
                    i43 = i10;
                    if (c6994qI.e(i43)) {
                        i44 = 256;
                    } else {
                        i44 = 128;
                    }
                    i41 |= i44;
                }
                i45 = i15 & C.ROLE_FLAG_EASY_TO_READ;
                if (i45 != 0) {
                    i47 = i41 | 3072;
                } else {
                    i46 = i41;
                    if ((i14 & 3072) == 0) {
                        if (!c6994qI.c(z10)) {
                            i20 = 1024;
                        }
                        i47 = i46 | i20;
                    } else {
                        i47 = i46;
                    }
                }
                i48 = i15 & C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                if (i48 != 0) {
                    i49 = i47;
                    if ((i14 & 24576) == 0) {
                        if (!c6994qI.e(i11)) {
                            i23 = 8192;
                        }
                        i49 |= i23;
                    }
                    i50 = i15 & 32768;
                    if (i50 != 0) {
                        i49 |= 196608;
                    } else if ((i14 & 196608) == 0) {
                        if (c6994qI.e(i12)) {
                            i51 = 131072;
                        } else {
                            i51 = 65536;
                        }
                        i49 |= i51;
                    }
                    i52 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    if (i52 != 0) {
                        i49 |= 1572864;
                    } else if ((i14 & 1572864) == 0) {
                        i49 |= c6994qI.C(lVar) ? 1048576 : 524288;
                    }
                    if ((i14 & 12582912) != 0) {
                        if ((i15 & 131072) == 0) {
                            i30 = 8388608;
                        }
                        i49 |= i30;
                    }
                    if ((i16 & 306783379) == 306783378) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    if (c6994qI.s(i16 & 1, z11)) {
                        c6994qI.z0();
                        if ((i13 & 1) != 0) {
                            if (i58 != 0) {
                                iVar3 = i.a.f14365a;
                            }
                            if (i17 != 0) {
                                j19 = C2558y.f23311i;
                            } else {
                                j19 = j10;
                            }
                            if (i22 != 0) {
                                j20 = O1.p.f14409c;
                            } else {
                                j20 = j14;
                            }
                            if (i25 != 0) {
                                nVar2 = null;
                            }
                            if (i27 != 0) {
                                pVar2 = null;
                            }
                            if (i29 != 0) {
                                fVar3 = null;
                            } else {
                                fVar3 = fVar;
                            }
                            if (i32 != 0) {
                                j21 = O1.p.f14409c;
                            } else {
                                j21 = j12;
                            }
                            if (i34 != 0) {
                                iVar6 = null;
                            } else {
                                iVar6 = iVar2;
                            }
                            if (i36 != 0) {
                                hVar3 = null;
                            } else {
                                hVar3 = hVar;
                            }
                            if (i39 != 0) {
                                j22 = O1.p.f14409c;
                            } else {
                                j22 = j13;
                            }
                            if (i42 != 0) {
                                i43 = 1;
                            }
                            if (i45 != 0) {
                                z13 = true;
                            } else {
                                z13 = z10;
                            }
                            if (i48 != 0) {
                                i56 = Log.LOG_LEVEL_OFF;
                            } else {
                                i56 = i11;
                            }
                            if (i50 == 0) {
                            }
                            if (i52 != 0) {
                                lVar3 = null;
                            } else {
                                lVar3 = lVar;
                            }
                            if ((i15 & 131072) != 0) {
                                x12 = (X) c6994qI.y(f78580a);
                                i49 &= -29360129;
                            } else {
                                x12 = x10;
                            }
                        } else {
                            if (i58 != 0) {
                                iVar3 = i.a.f14365a;
                            }
                            if (i17 != 0) {
                                j19 = C2558y.f23311i;
                            } else {
                                j19 = j10;
                            }
                            if (i22 != 0) {
                                j20 = O1.p.f14409c;
                            } else {
                                j20 = j14;
                            }
                            if (i25 != 0) {
                                nVar2 = null;
                            }
                            if (i27 != 0) {
                                pVar2 = null;
                            }
                            if (i29 != 0) {
                                fVar3 = null;
                            } else {
                                fVar3 = fVar;
                            }
                            if (i32 != 0) {
                                j21 = O1.p.f14409c;
                            } else {
                                j21 = j12;
                            }
                            if (i34 != 0) {
                                iVar6 = null;
                            } else {
                                iVar6 = iVar2;
                            }
                            if (i36 != 0) {
                                hVar3 = null;
                            } else {
                                hVar3 = hVar;
                            }
                            if (i39 != 0) {
                                j22 = O1.p.f14409c;
                            } else {
                                j22 = j13;
                            }
                            if (i42 != 0) {
                                i43 = 1;
                            }
                            if (i45 != 0) {
                                z13 = true;
                            } else {
                                z13 = z10;
                            }
                            if (i48 != 0) {
                                i56 = Log.LOG_LEVEL_OFF;
                            } else {
                                i56 = i11;
                            }
                            if (i50 == 0) {
                            }
                            if (i52 != 0) {
                                lVar3 = null;
                            } else {
                                lVar3 = lVar;
                            }
                            if ((i15 & 131072) != 0) {
                                x12 = (X) c6994qI.y(f78580a);
                                i49 &= -29360129;
                            } else {
                                x12 = x10;
                            }
                        }
                        c6994qI.Z();
                        j23 = j19;
                        c6994qI.P(-565217106);
                        if (j23 != 16) {
                            j24 = j23;
                            z14 = false;
                        } else {
                            c6994qI.P(-565216333);
                            jB = x12.b();
                            if (jB == 16) {
                                jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                            }
                            long j211115 = jB;
                            z14 = false;
                            c6994qI.Y(false);
                            j24 = j211115;
                        }
                        c6994qI.Y(z14);
                        r10 = z14;
                        if (hVar3 != null) {
                            r10 = hVar3.f9874a;
                        }
                        int i5119 = i49 << 6;
                        int i61111110 = i56;
                        int i61111111 = i43;
                        i iVar117 = iVar3;
                        boolean z1115 = z13;
                        l lVar114 = lVar3;
                        int i61111112 = i57;
                        S.b(str, iVar117, X.e(x12, j24, j20, pVar2, nVar2, fVar3, j21, iVar6, r10 == true ? 1 : 0, j22, 16609104), lVar114, i61111111, z1115, i61111110, i61111112, null, c6994qI, ((i49 >> 9) & 7168) | (i16 & 126) | (i5119 & 57344) | (i5119 & 458752) | (i5119 & 3670016) | (i5119 & 29360128) | ((i16 << 18) & 1879048192), 256);
                        c6994q = c6994qI;
                        x11 = x12;
                        i53 = i56;
                        i55 = i43;
                        nVar3 = nVar2;
                        iVar5 = iVar3;
                        z12 = z13;
                        lVar2 = lVar3;
                        i54 = i57;
                        j15 = j23;
                        fVar2 = fVar3;
                        pVar3 = pVar2;
                        j18 = j22;
                        long j211116 = j20;
                        iVar4 = iVar6;
                        hVar2 = hVar3;
                        j16 = j211116;
                        j17 = j21;
                    } else {
                        C6994q c6994q112 = c6994qI;
                        c6994q112.I();
                        j15 = j10;
                        iVar4 = iVar2;
                        z12 = z10;
                        i53 = i11;
                        i54 = i12;
                        lVar2 = lVar;
                        x11 = x10;
                        i55 = i43;
                        nVar3 = nVar2;
                        iVar5 = iVar3;
                        j16 = j14;
                        pVar3 = pVar2;
                        fVar2 = fVar;
                        j17 = j12;
                        hVar2 = hVar;
                        j18 = j13;
                        c6994q = c6994q112;
                    }
                    s0A0 = c6994q.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p() { // from class: w0.Q5
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = o.m(i13 | 1);
                                int iM2 = o.m(i14);
                                X x13 = x11;
                                int i61111113 = i15;
                                S5.b(str, iVar5, j15, j16, nVar3, pVar3, fVar2, j17, iVar4, hVar2, j18, i55, z12, i53, i54, lVar2, x13, (InterfaceC6988n) obj, iM, iM2, i61111113);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i49 = i47 | 24576;
                i50 = i15 & 32768;
                if (i50 != 0) {
                    i49 |= 196608;
                } else if ((i14 & 196608) == 0) {
                    if (c6994qI.e(i12)) {
                        i51 = 131072;
                    } else {
                        i51 = 65536;
                    }
                    i49 |= i51;
                }
                i52 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
                if (i52 != 0) {
                    i49 |= 1572864;
                } else if ((i14 & 1572864) == 0) {
                    i49 |= c6994qI.C(lVar) ? 1048576 : 524288;
                }
                if ((i14 & 12582912) != 0) {
                    if ((i15 & 131072) == 0) {
                        i30 = 8388608;
                    }
                    i49 |= i30;
                }
                if ((i16 & 306783379) == 306783378) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                if (c6994qI.s(i16 & 1, z11)) {
                    c6994qI.z0();
                    if ((i13 & 1) != 0) {
                        if (i58 != 0) {
                            iVar3 = i.a.f14365a;
                        }
                        if (i17 != 0) {
                            j19 = C2558y.f23311i;
                        } else {
                            j19 = j10;
                        }
                        if (i22 != 0) {
                            j20 = O1.p.f14409c;
                        } else {
                            j20 = j14;
                        }
                        if (i25 != 0) {
                            nVar2 = null;
                        }
                        if (i27 != 0) {
                            pVar2 = null;
                        }
                        if (i29 != 0) {
                            fVar3 = null;
                        } else {
                            fVar3 = fVar;
                        }
                        if (i32 != 0) {
                            j21 = O1.p.f14409c;
                        } else {
                            j21 = j12;
                        }
                        if (i34 != 0) {
                            iVar6 = null;
                        } else {
                            iVar6 = iVar2;
                        }
                        if (i36 != 0) {
                            hVar3 = null;
                        } else {
                            hVar3 = hVar;
                        }
                        if (i39 != 0) {
                            j22 = O1.p.f14409c;
                        } else {
                            j22 = j13;
                        }
                        if (i42 != 0) {
                            i43 = 1;
                        }
                        if (i45 != 0) {
                            z13 = true;
                        } else {
                            z13 = z10;
                        }
                        if (i48 != 0) {
                            i56 = Log.LOG_LEVEL_OFF;
                        } else {
                            i56 = i11;
                        }
                        if (i50 == 0) {
                        }
                        if (i52 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar;
                        }
                        if ((i15 & 131072) != 0) {
                            x12 = (X) c6994qI.y(f78580a);
                            i49 &= -29360129;
                        } else {
                            x12 = x10;
                        }
                    } else {
                        if (i58 != 0) {
                            iVar3 = i.a.f14365a;
                        }
                        if (i17 != 0) {
                            j19 = C2558y.f23311i;
                        } else {
                            j19 = j10;
                        }
                        if (i22 != 0) {
                            j20 = O1.p.f14409c;
                        } else {
                            j20 = j14;
                        }
                        if (i25 != 0) {
                            nVar2 = null;
                        }
                        if (i27 != 0) {
                            pVar2 = null;
                        }
                        if (i29 != 0) {
                            fVar3 = null;
                        } else {
                            fVar3 = fVar;
                        }
                        if (i32 != 0) {
                            j21 = O1.p.f14409c;
                        } else {
                            j21 = j12;
                        }
                        if (i34 != 0) {
                            iVar6 = null;
                        } else {
                            iVar6 = iVar2;
                        }
                        if (i36 != 0) {
                            hVar3 = null;
                        } else {
                            hVar3 = hVar;
                        }
                        if (i39 != 0) {
                            j22 = O1.p.f14409c;
                        } else {
                            j22 = j13;
                        }
                        if (i42 != 0) {
                            i43 = 1;
                        }
                        if (i45 != 0) {
                            z13 = true;
                        } else {
                            z13 = z10;
                        }
                        if (i48 != 0) {
                            i56 = Log.LOG_LEVEL_OFF;
                        } else {
                            i56 = i11;
                        }
                        if (i50 == 0) {
                        }
                        if (i52 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar;
                        }
                        if ((i15 & 131072) != 0) {
                            x12 = (X) c6994qI.y(f78580a);
                            i49 &= -29360129;
                        } else {
                            x12 = x10;
                        }
                    }
                    c6994qI.Z();
                    j23 = j19;
                    c6994qI.P(-565217106);
                    if (j23 != 16) {
                        j24 = j23;
                        z14 = false;
                    } else {
                        c6994qI.P(-565216333);
                        jB = x12.b();
                        if (jB == 16) {
                            jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                        }
                        long j211117 = jB;
                        z14 = false;
                        c6994qI.Y(false);
                        j24 = j211117;
                    }
                    c6994qI.Y(z14);
                    r10 = z14;
                    if (hVar3 != null) {
                        r10 = hVar3.f9874a;
                    }
                    int i51110 = i49 << 6;
                    int i61111113 = i56;
                    int i61111114 = i43;
                    i iVar118 = iVar3;
                    boolean z1116 = z13;
                    l lVar115 = lVar3;
                    int i61111115 = i57;
                    S.b(str, iVar118, X.e(x12, j24, j20, pVar2, nVar2, fVar3, j21, iVar6, r10 == true ? 1 : 0, j22, 16609104), lVar115, i61111114, z1116, i61111113, i61111115, null, c6994qI, ((i49 >> 9) & 7168) | (i16 & 126) | (i51110 & 57344) | (i51110 & 458752) | (i51110 & 3670016) | (i51110 & 29360128) | ((i16 << 18) & 1879048192), 256);
                    c6994q = c6994qI;
                    x11 = x12;
                    i53 = i56;
                    i55 = i43;
                    nVar3 = nVar2;
                    iVar5 = iVar3;
                    z12 = z13;
                    lVar2 = lVar3;
                    i54 = i57;
                    j15 = j23;
                    fVar2 = fVar3;
                    pVar3 = pVar2;
                    j18 = j22;
                    long j211118 = j20;
                    iVar4 = iVar6;
                    hVar2 = hVar3;
                    j16 = j211118;
                    j17 = j21;
                } else {
                    C6994q c6994q113 = c6994qI;
                    c6994q113.I();
                    j15 = j10;
                    iVar4 = iVar2;
                    z12 = z10;
                    i53 = i11;
                    i54 = i12;
                    lVar2 = lVar;
                    x11 = x10;
                    i55 = i43;
                    nVar3 = nVar2;
                    iVar5 = iVar3;
                    j16 = j14;
                    pVar3 = pVar2;
                    fVar2 = fVar;
                    j17 = j12;
                    hVar2 = hVar;
                    j18 = j13;
                    c6994q = c6994q113;
                }
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: w0.Q5
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(i13 | 1);
                            int iM2 = o.m(i14);
                            X x13 = x11;
                            int i61111116 = i15;
                            S5.b(str, iVar5, j15, j16, nVar3, pVar3, fVar2, j17, iVar4, hVar2, j18, i55, z12, i53, i54, lVar2, x13, (InterfaceC6988n) obj, iM, iM2, i61111116);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i41 |= BR.showDescription;
            i43 = i10;
            i45 = i15 & C.ROLE_FLAG_EASY_TO_READ;
            if (i45 != 0) {
                i47 = i41 | 3072;
            } else {
                i46 = i41;
                if ((i14 & 3072) == 0) {
                    if (!c6994qI.c(z10)) {
                        i20 = 1024;
                    }
                    i47 = i46 | i20;
                } else {
                    i47 = i46;
                }
            }
            i48 = i15 & C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            if (i48 != 0) {
                i49 = i47;
                if ((i14 & 24576) == 0) {
                    if (!c6994qI.e(i11)) {
                        i23 = 8192;
                    }
                    i49 |= i23;
                }
                i50 = i15 & 32768;
                if (i50 != 0) {
                    i49 |= 196608;
                } else if ((i14 & 196608) == 0) {
                    if (c6994qI.e(i12)) {
                        i51 = 131072;
                    } else {
                        i51 = 65536;
                    }
                    i49 |= i51;
                }
                i52 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
                if (i52 != 0) {
                    i49 |= 1572864;
                } else if ((i14 & 1572864) == 0) {
                    i49 |= c6994qI.C(lVar) ? 1048576 : 524288;
                }
                if ((i14 & 12582912) != 0) {
                    if ((i15 & 131072) == 0) {
                        i30 = 8388608;
                    }
                    i49 |= i30;
                }
                if ((i16 & 306783379) == 306783378) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                if (c6994qI.s(i16 & 1, z11)) {
                    c6994qI.z0();
                    if ((i13 & 1) != 0) {
                        if (i58 != 0) {
                            iVar3 = i.a.f14365a;
                        }
                        if (i17 != 0) {
                            j19 = C2558y.f23311i;
                        } else {
                            j19 = j10;
                        }
                        if (i22 != 0) {
                            j20 = O1.p.f14409c;
                        } else {
                            j20 = j14;
                        }
                        if (i25 != 0) {
                            nVar2 = null;
                        }
                        if (i27 != 0) {
                            pVar2 = null;
                        }
                        if (i29 != 0) {
                            fVar3 = null;
                        } else {
                            fVar3 = fVar;
                        }
                        if (i32 != 0) {
                            j21 = O1.p.f14409c;
                        } else {
                            j21 = j12;
                        }
                        if (i34 != 0) {
                            iVar6 = null;
                        } else {
                            iVar6 = iVar2;
                        }
                        if (i36 != 0) {
                            hVar3 = null;
                        } else {
                            hVar3 = hVar;
                        }
                        if (i39 != 0) {
                            j22 = O1.p.f14409c;
                        } else {
                            j22 = j13;
                        }
                        if (i42 != 0) {
                            i43 = 1;
                        }
                        if (i45 != 0) {
                            z13 = true;
                        } else {
                            z13 = z10;
                        }
                        if (i48 != 0) {
                            i56 = Log.LOG_LEVEL_OFF;
                        } else {
                            i56 = i11;
                        }
                        if (i50 == 0) {
                        }
                        if (i52 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar;
                        }
                        if ((i15 & 131072) != 0) {
                            x12 = (X) c6994qI.y(f78580a);
                            i49 &= -29360129;
                        } else {
                            x12 = x10;
                        }
                    } else {
                        if (i58 != 0) {
                            iVar3 = i.a.f14365a;
                        }
                        if (i17 != 0) {
                            j19 = C2558y.f23311i;
                        } else {
                            j19 = j10;
                        }
                        if (i22 != 0) {
                            j20 = O1.p.f14409c;
                        } else {
                            j20 = j14;
                        }
                        if (i25 != 0) {
                            nVar2 = null;
                        }
                        if (i27 != 0) {
                            pVar2 = null;
                        }
                        if (i29 != 0) {
                            fVar3 = null;
                        } else {
                            fVar3 = fVar;
                        }
                        if (i32 != 0) {
                            j21 = O1.p.f14409c;
                        } else {
                            j21 = j12;
                        }
                        if (i34 != 0) {
                            iVar6 = null;
                        } else {
                            iVar6 = iVar2;
                        }
                        if (i36 != 0) {
                            hVar3 = null;
                        } else {
                            hVar3 = hVar;
                        }
                        if (i39 != 0) {
                            j22 = O1.p.f14409c;
                        } else {
                            j22 = j13;
                        }
                        if (i42 != 0) {
                            i43 = 1;
                        }
                        if (i45 != 0) {
                            z13 = true;
                        } else {
                            z13 = z10;
                        }
                        if (i48 != 0) {
                            i56 = Log.LOG_LEVEL_OFF;
                        } else {
                            i56 = i11;
                        }
                        if (i50 == 0) {
                        }
                        if (i52 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar;
                        }
                        if ((i15 & 131072) != 0) {
                            x12 = (X) c6994qI.y(f78580a);
                            i49 &= -29360129;
                        } else {
                            x12 = x10;
                        }
                    }
                    c6994qI.Z();
                    j23 = j19;
                    c6994qI.P(-565217106);
                    if (j23 != 16) {
                        j24 = j23;
                        z14 = false;
                    } else {
                        c6994qI.P(-565216333);
                        jB = x12.b();
                        if (jB == 16) {
                            jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                        }
                        long j211119 = jB;
                        z14 = false;
                        c6994qI.Y(false);
                        j24 = j211119;
                    }
                    c6994qI.Y(z14);
                    r10 = z14;
                    if (hVar3 != null) {
                        r10 = hVar3.f9874a;
                    }
                    int i51111 = i49 << 6;
                    int i61111116 = i56;
                    int i61111117 = i43;
                    i iVar119 = iVar3;
                    boolean z1117 = z13;
                    l lVar116 = lVar3;
                    int i61111118 = i57;
                    S.b(str, iVar119, X.e(x12, j24, j20, pVar2, nVar2, fVar3, j21, iVar6, r10 == true ? 1 : 0, j22, 16609104), lVar116, i61111117, z1117, i61111116, i61111118, null, c6994qI, ((i49 >> 9) & 7168) | (i16 & 126) | (i51111 & 57344) | (i51111 & 458752) | (i51111 & 3670016) | (i51111 & 29360128) | ((i16 << 18) & 1879048192), 256);
                    c6994q = c6994qI;
                    x11 = x12;
                    i53 = i56;
                    i55 = i43;
                    nVar3 = nVar2;
                    iVar5 = iVar3;
                    z12 = z13;
                    lVar2 = lVar3;
                    i54 = i57;
                    j15 = j23;
                    fVar2 = fVar3;
                    pVar3 = pVar2;
                    j18 = j22;
                    long j2111110 = j20;
                    iVar4 = iVar6;
                    hVar2 = hVar3;
                    j16 = j2111110;
                    j17 = j21;
                } else {
                    C6994q c6994q114 = c6994qI;
                    c6994q114.I();
                    j15 = j10;
                    iVar4 = iVar2;
                    z12 = z10;
                    i53 = i11;
                    i54 = i12;
                    lVar2 = lVar;
                    x11 = x10;
                    i55 = i43;
                    nVar3 = nVar2;
                    iVar5 = iVar3;
                    j16 = j14;
                    pVar3 = pVar2;
                    fVar2 = fVar;
                    j17 = j12;
                    hVar2 = hVar;
                    j18 = j13;
                    c6994q = c6994q114;
                }
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: w0.Q5
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(i13 | 1);
                            int iM2 = o.m(i14);
                            X x13 = x11;
                            int i61111119 = i15;
                            S5.b(str, iVar5, j15, j16, nVar3, pVar3, fVar2, j17, iVar4, hVar2, j18, i55, z12, i53, i54, lVar2, x13, (InterfaceC6988n) obj, iM, iM2, i61111119);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i49 = i47 | 24576;
            i50 = i15 & 32768;
            if (i50 != 0) {
                i49 |= 196608;
            } else if ((i14 & 196608) == 0) {
                if (c6994qI.e(i12)) {
                    i51 = 131072;
                } else {
                    i51 = 65536;
                }
                i49 |= i51;
            }
            i52 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
            if (i52 != 0) {
                i49 |= 1572864;
            } else if ((i14 & 1572864) == 0) {
                i49 |= c6994qI.C(lVar) ? 1048576 : 524288;
            }
            if ((i14 & 12582912) != 0) {
                if ((i15 & 131072) == 0) {
                    i30 = 8388608;
                }
                i49 |= i30;
            }
            if ((i16 & 306783379) == 306783378) {
                z11 = true;
            } else {
                z11 = true;
            }
            if (c6994qI.s(i16 & 1, z11)) {
                c6994qI.z0();
                if ((i13 & 1) != 0) {
                    if (i58 != 0) {
                        iVar3 = i.a.f14365a;
                    }
                    if (i17 != 0) {
                        j19 = C2558y.f23311i;
                    } else {
                        j19 = j10;
                    }
                    if (i22 != 0) {
                        j20 = O1.p.f14409c;
                    } else {
                        j20 = j14;
                    }
                    if (i25 != 0) {
                        nVar2 = null;
                    }
                    if (i27 != 0) {
                        pVar2 = null;
                    }
                    if (i29 != 0) {
                        fVar3 = null;
                    } else {
                        fVar3 = fVar;
                    }
                    if (i32 != 0) {
                        j21 = O1.p.f14409c;
                    } else {
                        j21 = j12;
                    }
                    if (i34 != 0) {
                        iVar6 = null;
                    } else {
                        iVar6 = iVar2;
                    }
                    if (i36 != 0) {
                        hVar3 = null;
                    } else {
                        hVar3 = hVar;
                    }
                    if (i39 != 0) {
                        j22 = O1.p.f14409c;
                    } else {
                        j22 = j13;
                    }
                    if (i42 != 0) {
                        i43 = 1;
                    }
                    if (i45 != 0) {
                        z13 = true;
                    } else {
                        z13 = z10;
                    }
                    if (i48 != 0) {
                        i56 = Log.LOG_LEVEL_OFF;
                    } else {
                        i56 = i11;
                    }
                    if (i50 == 0) {
                    }
                    if (i52 != 0) {
                        lVar3 = null;
                    } else {
                        lVar3 = lVar;
                    }
                    if ((i15 & 131072) != 0) {
                        x12 = (X) c6994qI.y(f78580a);
                        i49 &= -29360129;
                    } else {
                        x12 = x10;
                    }
                } else {
                    if (i58 != 0) {
                        iVar3 = i.a.f14365a;
                    }
                    if (i17 != 0) {
                        j19 = C2558y.f23311i;
                    } else {
                        j19 = j10;
                    }
                    if (i22 != 0) {
                        j20 = O1.p.f14409c;
                    } else {
                        j20 = j14;
                    }
                    if (i25 != 0) {
                        nVar2 = null;
                    }
                    if (i27 != 0) {
                        pVar2 = null;
                    }
                    if (i29 != 0) {
                        fVar3 = null;
                    } else {
                        fVar3 = fVar;
                    }
                    if (i32 != 0) {
                        j21 = O1.p.f14409c;
                    } else {
                        j21 = j12;
                    }
                    if (i34 != 0) {
                        iVar6 = null;
                    } else {
                        iVar6 = iVar2;
                    }
                    if (i36 != 0) {
                        hVar3 = null;
                    } else {
                        hVar3 = hVar;
                    }
                    if (i39 != 0) {
                        j22 = O1.p.f14409c;
                    } else {
                        j22 = j13;
                    }
                    if (i42 != 0) {
                        i43 = 1;
                    }
                    if (i45 != 0) {
                        z13 = true;
                    } else {
                        z13 = z10;
                    }
                    if (i48 != 0) {
                        i56 = Log.LOG_LEVEL_OFF;
                    } else {
                        i56 = i11;
                    }
                    if (i50 == 0) {
                    }
                    if (i52 != 0) {
                        lVar3 = null;
                    } else {
                        lVar3 = lVar;
                    }
                    if ((i15 & 131072) != 0) {
                        x12 = (X) c6994qI.y(f78580a);
                        i49 &= -29360129;
                    } else {
                        x12 = x10;
                    }
                }
                c6994qI.Z();
                j23 = j19;
                c6994qI.P(-565217106);
                if (j23 != 16) {
                    j24 = j23;
                    z14 = false;
                } else {
                    c6994qI.P(-565216333);
                    jB = x12.b();
                    if (jB == 16) {
                        jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                    }
                    long j2111111 = jB;
                    z14 = false;
                    c6994qI.Y(false);
                    j24 = j2111111;
                }
                c6994qI.Y(z14);
                r10 = z14;
                if (hVar3 != null) {
                    r10 = hVar3.f9874a;
                }
                int i51112 = i49 << 6;
                int i61111119 = i56;
                int i611111110 = i43;
                i iVar1110 = iVar3;
                boolean z1118 = z13;
                l lVar117 = lVar3;
                int i611111111 = i57;
                S.b(str, iVar1110, X.e(x12, j24, j20, pVar2, nVar2, fVar3, j21, iVar6, r10 == true ? 1 : 0, j22, 16609104), lVar117, i611111110, z1118, i61111119, i611111111, null, c6994qI, ((i49 >> 9) & 7168) | (i16 & 126) | (i51112 & 57344) | (i51112 & 458752) | (i51112 & 3670016) | (i51112 & 29360128) | ((i16 << 18) & 1879048192), 256);
                c6994q = c6994qI;
                x11 = x12;
                i53 = i56;
                i55 = i43;
                nVar3 = nVar2;
                iVar5 = iVar3;
                z12 = z13;
                lVar2 = lVar3;
                i54 = i57;
                j15 = j23;
                fVar2 = fVar3;
                pVar3 = pVar2;
                j18 = j22;
                long j2111112 = j20;
                iVar4 = iVar6;
                hVar2 = hVar3;
                j16 = j2111112;
                j17 = j21;
            } else {
                C6994q c6994q115 = c6994qI;
                c6994q115.I();
                j15 = j10;
                iVar4 = iVar2;
                z12 = z10;
                i53 = i11;
                i54 = i12;
                lVar2 = lVar;
                x11 = x10;
                i55 = i43;
                nVar3 = nVar2;
                iVar5 = iVar3;
                j16 = j14;
                pVar3 = pVar2;
                fVar2 = fVar;
                j17 = j12;
                hVar2 = hVar;
                j18 = j13;
                c6994q = c6994q115;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: w0.Q5
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i13 | 1);
                        int iM2 = o.m(i14);
                        X x13 = x11;
                        int i611111112 = i15;
                        S5.b(str, iVar5, j15, j16, nVar3, pVar3, fVar2, j17, iVar4, hVar2, j18, i55, z12, i53, i54, lVar2, x13, (InterfaceC6988n) obj, iM, iM2, i611111112);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i16 |= 12582912;
        i32 = i15 & 256;
        if (i32 != 0) {
            i16 |= 100663296;
        } else if ((i13 & 100663296) == 0) {
            if (c6994qI.f(j12)) {
                i33 = 67108864;
            } else {
                i33 = 33554432;
            }
            i16 |= i33;
        }
        i34 = i15 & 512;
        if (i34 != 0) {
            if ((i13 & C.ENCODING_PCM_32BIT) == 0) {
                if (c6994qI.O(iVar2)) {
                    i35 = 536870912;
                } else {
                    i35 = 268435456;
                }
                i16 |= i35;
            }
            i36 = i15 & 1024;
            if (i36 != 0) {
                i37 = i14 | 6;
            } else if ((i14 & 6) == 0) {
                if (c6994qI.O(hVar)) {
                    i38 = 4;
                } else {
                    i38 = 2;
                }
                i37 = i14 | i38;
            } else {
                i37 = i14;
            }
            i39 = i15 & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            if (i39 != 0) {
                i37 |= 48;
            } else if ((i14 & 48) == 0) {
                if (c6994qI.f(j13)) {
                    i40 = 32;
                } else {
                    i40 = 16;
                }
                i37 |= i40;
            }
            i41 = i37;
            i42 = i15 & 4096;
            if (i42 != 0) {
                if ((i14 & BR.showDescription) == 0) {
                    i43 = i10;
                    if (c6994qI.e(i43)) {
                        i44 = 256;
                    } else {
                        i44 = 128;
                    }
                    i41 |= i44;
                }
                i45 = i15 & C.ROLE_FLAG_EASY_TO_READ;
                if (i45 != 0) {
                    i47 = i41 | 3072;
                } else {
                    i46 = i41;
                    if ((i14 & 3072) == 0) {
                        if (!c6994qI.c(z10)) {
                            i20 = 1024;
                        }
                        i47 = i46 | i20;
                    } else {
                        i47 = i46;
                    }
                }
                i48 = i15 & C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                if (i48 != 0) {
                    i49 = i47;
                    if ((i14 & 24576) == 0) {
                        if (!c6994qI.e(i11)) {
                            i23 = 8192;
                        }
                        i49 |= i23;
                    }
                    i50 = i15 & 32768;
                    if (i50 != 0) {
                        i49 |= 196608;
                    } else if ((i14 & 196608) == 0) {
                        if (c6994qI.e(i12)) {
                            i51 = 131072;
                        } else {
                            i51 = 65536;
                        }
                        i49 |= i51;
                    }
                    i52 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    if (i52 != 0) {
                        i49 |= 1572864;
                    } else if ((i14 & 1572864) == 0) {
                        i49 |= c6994qI.C(lVar) ? 1048576 : 524288;
                    }
                    if ((i14 & 12582912) != 0) {
                        if ((i15 & 131072) == 0) {
                            i30 = 8388608;
                        }
                        i49 |= i30;
                    }
                    if ((i16 & 306783379) == 306783378) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    if (c6994qI.s(i16 & 1, z11)) {
                        c6994qI.z0();
                        if ((i13 & 1) != 0) {
                            if (i58 != 0) {
                                iVar3 = i.a.f14365a;
                            }
                            if (i17 != 0) {
                                j19 = C2558y.f23311i;
                            } else {
                                j19 = j10;
                            }
                            if (i22 != 0) {
                                j20 = O1.p.f14409c;
                            } else {
                                j20 = j14;
                            }
                            if (i25 != 0) {
                                nVar2 = null;
                            }
                            if (i27 != 0) {
                                pVar2 = null;
                            }
                            if (i29 != 0) {
                                fVar3 = null;
                            } else {
                                fVar3 = fVar;
                            }
                            if (i32 != 0) {
                                j21 = O1.p.f14409c;
                            } else {
                                j21 = j12;
                            }
                            if (i34 != 0) {
                                iVar6 = null;
                            } else {
                                iVar6 = iVar2;
                            }
                            if (i36 != 0) {
                                hVar3 = null;
                            } else {
                                hVar3 = hVar;
                            }
                            if (i39 != 0) {
                                j22 = O1.p.f14409c;
                            } else {
                                j22 = j13;
                            }
                            if (i42 != 0) {
                                i43 = 1;
                            }
                            if (i45 != 0) {
                                z13 = true;
                            } else {
                                z13 = z10;
                            }
                            if (i48 != 0) {
                                i56 = Log.LOG_LEVEL_OFF;
                            } else {
                                i56 = i11;
                            }
                            if (i50 == 0) {
                            }
                            if (i52 != 0) {
                                lVar3 = null;
                            } else {
                                lVar3 = lVar;
                            }
                            if ((i15 & 131072) != 0) {
                                x12 = (X) c6994qI.y(f78580a);
                                i49 &= -29360129;
                            } else {
                                x12 = x10;
                            }
                        } else {
                            if (i58 != 0) {
                                iVar3 = i.a.f14365a;
                            }
                            if (i17 != 0) {
                                j19 = C2558y.f23311i;
                            } else {
                                j19 = j10;
                            }
                            if (i22 != 0) {
                                j20 = O1.p.f14409c;
                            } else {
                                j20 = j14;
                            }
                            if (i25 != 0) {
                                nVar2 = null;
                            }
                            if (i27 != 0) {
                                pVar2 = null;
                            }
                            if (i29 != 0) {
                                fVar3 = null;
                            } else {
                                fVar3 = fVar;
                            }
                            if (i32 != 0) {
                                j21 = O1.p.f14409c;
                            } else {
                                j21 = j12;
                            }
                            if (i34 != 0) {
                                iVar6 = null;
                            } else {
                                iVar6 = iVar2;
                            }
                            if (i36 != 0) {
                                hVar3 = null;
                            } else {
                                hVar3 = hVar;
                            }
                            if (i39 != 0) {
                                j22 = O1.p.f14409c;
                            } else {
                                j22 = j13;
                            }
                            if (i42 != 0) {
                                i43 = 1;
                            }
                            if (i45 != 0) {
                                z13 = true;
                            } else {
                                z13 = z10;
                            }
                            if (i48 != 0) {
                                i56 = Log.LOG_LEVEL_OFF;
                            } else {
                                i56 = i11;
                            }
                            if (i50 == 0) {
                            }
                            if (i52 != 0) {
                                lVar3 = null;
                            } else {
                                lVar3 = lVar;
                            }
                            if ((i15 & 131072) != 0) {
                                x12 = (X) c6994qI.y(f78580a);
                                i49 &= -29360129;
                            } else {
                                x12 = x10;
                            }
                        }
                        c6994qI.Z();
                        j23 = j19;
                        c6994qI.P(-565217106);
                        if (j23 != 16) {
                            j24 = j23;
                            z14 = false;
                        } else {
                            c6994qI.P(-565216333);
                            jB = x12.b();
                            if (jB == 16) {
                                jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                            }
                            long j2111113 = jB;
                            z14 = false;
                            c6994qI.Y(false);
                            j24 = j2111113;
                        }
                        c6994qI.Y(z14);
                        r10 = z14;
                        if (hVar3 != null) {
                            r10 = hVar3.f9874a;
                        }
                        int i51113 = i49 << 6;
                        int i611111112 = i56;
                        int i611111113 = i43;
                        i iVar1111 = iVar3;
                        boolean z1119 = z13;
                        l lVar118 = lVar3;
                        int i611111114 = i57;
                        S.b(str, iVar1111, X.e(x12, j24, j20, pVar2, nVar2, fVar3, j21, iVar6, r10 == true ? 1 : 0, j22, 16609104), lVar118, i611111113, z1119, i611111112, i611111114, null, c6994qI, ((i49 >> 9) & 7168) | (i16 & 126) | (i51113 & 57344) | (i51113 & 458752) | (i51113 & 3670016) | (i51113 & 29360128) | ((i16 << 18) & 1879048192), 256);
                        c6994q = c6994qI;
                        x11 = x12;
                        i53 = i56;
                        i55 = i43;
                        nVar3 = nVar2;
                        iVar5 = iVar3;
                        z12 = z13;
                        lVar2 = lVar3;
                        i54 = i57;
                        j15 = j23;
                        fVar2 = fVar3;
                        pVar3 = pVar2;
                        j18 = j22;
                        long j2111114 = j20;
                        iVar4 = iVar6;
                        hVar2 = hVar3;
                        j16 = j2111114;
                        j17 = j21;
                    } else {
                        C6994q c6994q116 = c6994qI;
                        c6994q116.I();
                        j15 = j10;
                        iVar4 = iVar2;
                        z12 = z10;
                        i53 = i11;
                        i54 = i12;
                        lVar2 = lVar;
                        x11 = x10;
                        i55 = i43;
                        nVar3 = nVar2;
                        iVar5 = iVar3;
                        j16 = j14;
                        pVar3 = pVar2;
                        fVar2 = fVar;
                        j17 = j12;
                        hVar2 = hVar;
                        j18 = j13;
                        c6994q = c6994q116;
                    }
                    s0A0 = c6994q.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p() { // from class: w0.Q5
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = o.m(i13 | 1);
                                int iM2 = o.m(i14);
                                X x13 = x11;
                                int i611111115 = i15;
                                S5.b(str, iVar5, j15, j16, nVar3, pVar3, fVar2, j17, iVar4, hVar2, j18, i55, z12, i53, i54, lVar2, x13, (InterfaceC6988n) obj, iM, iM2, i611111115);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i49 = i47 | 24576;
                i50 = i15 & 32768;
                if (i50 != 0) {
                    i49 |= 196608;
                } else if ((i14 & 196608) == 0) {
                    if (c6994qI.e(i12)) {
                        i51 = 131072;
                    } else {
                        i51 = 65536;
                    }
                    i49 |= i51;
                }
                i52 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
                if (i52 != 0) {
                    i49 |= 1572864;
                } else if ((i14 & 1572864) == 0) {
                    i49 |= c6994qI.C(lVar) ? 1048576 : 524288;
                }
                if ((i14 & 12582912) != 0) {
                    if ((i15 & 131072) == 0) {
                        i30 = 8388608;
                    }
                    i49 |= i30;
                }
                if ((i16 & 306783379) == 306783378) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                if (c6994qI.s(i16 & 1, z11)) {
                    c6994qI.z0();
                    if ((i13 & 1) != 0) {
                        if (i58 != 0) {
                            iVar3 = i.a.f14365a;
                        }
                        if (i17 != 0) {
                            j19 = C2558y.f23311i;
                        } else {
                            j19 = j10;
                        }
                        if (i22 != 0) {
                            j20 = O1.p.f14409c;
                        } else {
                            j20 = j14;
                        }
                        if (i25 != 0) {
                            nVar2 = null;
                        }
                        if (i27 != 0) {
                            pVar2 = null;
                        }
                        if (i29 != 0) {
                            fVar3 = null;
                        } else {
                            fVar3 = fVar;
                        }
                        if (i32 != 0) {
                            j21 = O1.p.f14409c;
                        } else {
                            j21 = j12;
                        }
                        if (i34 != 0) {
                            iVar6 = null;
                        } else {
                            iVar6 = iVar2;
                        }
                        if (i36 != 0) {
                            hVar3 = null;
                        } else {
                            hVar3 = hVar;
                        }
                        if (i39 != 0) {
                            j22 = O1.p.f14409c;
                        } else {
                            j22 = j13;
                        }
                        if (i42 != 0) {
                            i43 = 1;
                        }
                        if (i45 != 0) {
                            z13 = true;
                        } else {
                            z13 = z10;
                        }
                        if (i48 != 0) {
                            i56 = Log.LOG_LEVEL_OFF;
                        } else {
                            i56 = i11;
                        }
                        if (i50 == 0) {
                        }
                        if (i52 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar;
                        }
                        if ((i15 & 131072) != 0) {
                            x12 = (X) c6994qI.y(f78580a);
                            i49 &= -29360129;
                        } else {
                            x12 = x10;
                        }
                    } else {
                        if (i58 != 0) {
                            iVar3 = i.a.f14365a;
                        }
                        if (i17 != 0) {
                            j19 = C2558y.f23311i;
                        } else {
                            j19 = j10;
                        }
                        if (i22 != 0) {
                            j20 = O1.p.f14409c;
                        } else {
                            j20 = j14;
                        }
                        if (i25 != 0) {
                            nVar2 = null;
                        }
                        if (i27 != 0) {
                            pVar2 = null;
                        }
                        if (i29 != 0) {
                            fVar3 = null;
                        } else {
                            fVar3 = fVar;
                        }
                        if (i32 != 0) {
                            j21 = O1.p.f14409c;
                        } else {
                            j21 = j12;
                        }
                        if (i34 != 0) {
                            iVar6 = null;
                        } else {
                            iVar6 = iVar2;
                        }
                        if (i36 != 0) {
                            hVar3 = null;
                        } else {
                            hVar3 = hVar;
                        }
                        if (i39 != 0) {
                            j22 = O1.p.f14409c;
                        } else {
                            j22 = j13;
                        }
                        if (i42 != 0) {
                            i43 = 1;
                        }
                        if (i45 != 0) {
                            z13 = true;
                        } else {
                            z13 = z10;
                        }
                        if (i48 != 0) {
                            i56 = Log.LOG_LEVEL_OFF;
                        } else {
                            i56 = i11;
                        }
                        if (i50 == 0) {
                        }
                        if (i52 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar;
                        }
                        if ((i15 & 131072) != 0) {
                            x12 = (X) c6994qI.y(f78580a);
                            i49 &= -29360129;
                        } else {
                            x12 = x10;
                        }
                    }
                    c6994qI.Z();
                    j23 = j19;
                    c6994qI.P(-565217106);
                    if (j23 != 16) {
                        j24 = j23;
                        z14 = false;
                    } else {
                        c6994qI.P(-565216333);
                        jB = x12.b();
                        if (jB == 16) {
                            jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                        }
                        long j2111115 = jB;
                        z14 = false;
                        c6994qI.Y(false);
                        j24 = j2111115;
                    }
                    c6994qI.Y(z14);
                    r10 = z14;
                    if (hVar3 != null) {
                        r10 = hVar3.f9874a;
                    }
                    int i51114 = i49 << 6;
                    int i611111115 = i56;
                    int i611111116 = i43;
                    i iVar1112 = iVar3;
                    boolean z11110 = z13;
                    l lVar119 = lVar3;
                    int i611111117 = i57;
                    S.b(str, iVar1112, X.e(x12, j24, j20, pVar2, nVar2, fVar3, j21, iVar6, r10 == true ? 1 : 0, j22, 16609104), lVar119, i611111116, z11110, i611111115, i611111117, null, c6994qI, ((i49 >> 9) & 7168) | (i16 & 126) | (i51114 & 57344) | (i51114 & 458752) | (i51114 & 3670016) | (i51114 & 29360128) | ((i16 << 18) & 1879048192), 256);
                    c6994q = c6994qI;
                    x11 = x12;
                    i53 = i56;
                    i55 = i43;
                    nVar3 = nVar2;
                    iVar5 = iVar3;
                    z12 = z13;
                    lVar2 = lVar3;
                    i54 = i57;
                    j15 = j23;
                    fVar2 = fVar3;
                    pVar3 = pVar2;
                    j18 = j22;
                    long j2111116 = j20;
                    iVar4 = iVar6;
                    hVar2 = hVar3;
                    j16 = j2111116;
                    j17 = j21;
                } else {
                    C6994q c6994q117 = c6994qI;
                    c6994q117.I();
                    j15 = j10;
                    iVar4 = iVar2;
                    z12 = z10;
                    i53 = i11;
                    i54 = i12;
                    lVar2 = lVar;
                    x11 = x10;
                    i55 = i43;
                    nVar3 = nVar2;
                    iVar5 = iVar3;
                    j16 = j14;
                    pVar3 = pVar2;
                    fVar2 = fVar;
                    j17 = j12;
                    hVar2 = hVar;
                    j18 = j13;
                    c6994q = c6994q117;
                }
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: w0.Q5
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(i13 | 1);
                            int iM2 = o.m(i14);
                            X x13 = x11;
                            int i611111118 = i15;
                            S5.b(str, iVar5, j15, j16, nVar3, pVar3, fVar2, j17, iVar4, hVar2, j18, i55, z12, i53, i54, lVar2, x13, (InterfaceC6988n) obj, iM, iM2, i611111118);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i41 |= BR.showDescription;
            i43 = i10;
            i45 = i15 & C.ROLE_FLAG_EASY_TO_READ;
            if (i45 != 0) {
                i47 = i41 | 3072;
            } else {
                i46 = i41;
                if ((i14 & 3072) == 0) {
                    if (!c6994qI.c(z10)) {
                        i20 = 1024;
                    }
                    i47 = i46 | i20;
                } else {
                    i47 = i46;
                }
            }
            i48 = i15 & C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            if (i48 != 0) {
                i49 = i47;
                if ((i14 & 24576) == 0) {
                    if (!c6994qI.e(i11)) {
                        i23 = 8192;
                    }
                    i49 |= i23;
                }
                i50 = i15 & 32768;
                if (i50 != 0) {
                    i49 |= 196608;
                } else if ((i14 & 196608) == 0) {
                    if (c6994qI.e(i12)) {
                        i51 = 131072;
                    } else {
                        i51 = 65536;
                    }
                    i49 |= i51;
                }
                i52 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
                if (i52 != 0) {
                    i49 |= 1572864;
                } else if ((i14 & 1572864) == 0) {
                    i49 |= c6994qI.C(lVar) ? 1048576 : 524288;
                }
                if ((i14 & 12582912) != 0) {
                    if ((i15 & 131072) == 0) {
                        i30 = 8388608;
                    }
                    i49 |= i30;
                }
                if ((i16 & 306783379) == 306783378) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                if (c6994qI.s(i16 & 1, z11)) {
                    c6994qI.z0();
                    if ((i13 & 1) != 0) {
                        if (i58 != 0) {
                            iVar3 = i.a.f14365a;
                        }
                        if (i17 != 0) {
                            j19 = C2558y.f23311i;
                        } else {
                            j19 = j10;
                        }
                        if (i22 != 0) {
                            j20 = O1.p.f14409c;
                        } else {
                            j20 = j14;
                        }
                        if (i25 != 0) {
                            nVar2 = null;
                        }
                        if (i27 != 0) {
                            pVar2 = null;
                        }
                        if (i29 != 0) {
                            fVar3 = null;
                        } else {
                            fVar3 = fVar;
                        }
                        if (i32 != 0) {
                            j21 = O1.p.f14409c;
                        } else {
                            j21 = j12;
                        }
                        if (i34 != 0) {
                            iVar6 = null;
                        } else {
                            iVar6 = iVar2;
                        }
                        if (i36 != 0) {
                            hVar3 = null;
                        } else {
                            hVar3 = hVar;
                        }
                        if (i39 != 0) {
                            j22 = O1.p.f14409c;
                        } else {
                            j22 = j13;
                        }
                        if (i42 != 0) {
                            i43 = 1;
                        }
                        if (i45 != 0) {
                            z13 = true;
                        } else {
                            z13 = z10;
                        }
                        if (i48 != 0) {
                            i56 = Log.LOG_LEVEL_OFF;
                        } else {
                            i56 = i11;
                        }
                        if (i50 == 0) {
                        }
                        if (i52 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar;
                        }
                        if ((i15 & 131072) != 0) {
                            x12 = (X) c6994qI.y(f78580a);
                            i49 &= -29360129;
                        } else {
                            x12 = x10;
                        }
                    } else {
                        if (i58 != 0) {
                            iVar3 = i.a.f14365a;
                        }
                        if (i17 != 0) {
                            j19 = C2558y.f23311i;
                        } else {
                            j19 = j10;
                        }
                        if (i22 != 0) {
                            j20 = O1.p.f14409c;
                        } else {
                            j20 = j14;
                        }
                        if (i25 != 0) {
                            nVar2 = null;
                        }
                        if (i27 != 0) {
                            pVar2 = null;
                        }
                        if (i29 != 0) {
                            fVar3 = null;
                        } else {
                            fVar3 = fVar;
                        }
                        if (i32 != 0) {
                            j21 = O1.p.f14409c;
                        } else {
                            j21 = j12;
                        }
                        if (i34 != 0) {
                            iVar6 = null;
                        } else {
                            iVar6 = iVar2;
                        }
                        if (i36 != 0) {
                            hVar3 = null;
                        } else {
                            hVar3 = hVar;
                        }
                        if (i39 != 0) {
                            j22 = O1.p.f14409c;
                        } else {
                            j22 = j13;
                        }
                        if (i42 != 0) {
                            i43 = 1;
                        }
                        if (i45 != 0) {
                            z13 = true;
                        } else {
                            z13 = z10;
                        }
                        if (i48 != 0) {
                            i56 = Log.LOG_LEVEL_OFF;
                        } else {
                            i56 = i11;
                        }
                        if (i50 == 0) {
                        }
                        if (i52 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar;
                        }
                        if ((i15 & 131072) != 0) {
                            x12 = (X) c6994qI.y(f78580a);
                            i49 &= -29360129;
                        } else {
                            x12 = x10;
                        }
                    }
                    c6994qI.Z();
                    j23 = j19;
                    c6994qI.P(-565217106);
                    if (j23 != 16) {
                        j24 = j23;
                        z14 = false;
                    } else {
                        c6994qI.P(-565216333);
                        jB = x12.b();
                        if (jB == 16) {
                            jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                        }
                        long j2111117 = jB;
                        z14 = false;
                        c6994qI.Y(false);
                        j24 = j2111117;
                    }
                    c6994qI.Y(z14);
                    r10 = z14;
                    if (hVar3 != null) {
                        r10 = hVar3.f9874a;
                    }
                    int i51115 = i49 << 6;
                    int i611111118 = i56;
                    int i611111119 = i43;
                    i iVar1113 = iVar3;
                    boolean z11111 = z13;
                    l lVar1110 = lVar3;
                    int i6111111110 = i57;
                    S.b(str, iVar1113, X.e(x12, j24, j20, pVar2, nVar2, fVar3, j21, iVar6, r10 == true ? 1 : 0, j22, 16609104), lVar1110, i611111119, z11111, i611111118, i6111111110, null, c6994qI, ((i49 >> 9) & 7168) | (i16 & 126) | (i51115 & 57344) | (i51115 & 458752) | (i51115 & 3670016) | (i51115 & 29360128) | ((i16 << 18) & 1879048192), 256);
                    c6994q = c6994qI;
                    x11 = x12;
                    i53 = i56;
                    i55 = i43;
                    nVar3 = nVar2;
                    iVar5 = iVar3;
                    z12 = z13;
                    lVar2 = lVar3;
                    i54 = i57;
                    j15 = j23;
                    fVar2 = fVar3;
                    pVar3 = pVar2;
                    j18 = j22;
                    long j2111118 = j20;
                    iVar4 = iVar6;
                    hVar2 = hVar3;
                    j16 = j2111118;
                    j17 = j21;
                } else {
                    C6994q c6994q118 = c6994qI;
                    c6994q118.I();
                    j15 = j10;
                    iVar4 = iVar2;
                    z12 = z10;
                    i53 = i11;
                    i54 = i12;
                    lVar2 = lVar;
                    x11 = x10;
                    i55 = i43;
                    nVar3 = nVar2;
                    iVar5 = iVar3;
                    j16 = j14;
                    pVar3 = pVar2;
                    fVar2 = fVar;
                    j17 = j12;
                    hVar2 = hVar;
                    j18 = j13;
                    c6994q = c6994q118;
                }
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: w0.Q5
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(i13 | 1);
                            int iM2 = o.m(i14);
                            X x13 = x11;
                            int i6111111111 = i15;
                            S5.b(str, iVar5, j15, j16, nVar3, pVar3, fVar2, j17, iVar4, hVar2, j18, i55, z12, i53, i54, lVar2, x13, (InterfaceC6988n) obj, iM, iM2, i6111111111);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i49 = i47 | 24576;
            i50 = i15 & 32768;
            if (i50 != 0) {
                i49 |= 196608;
            } else if ((i14 & 196608) == 0) {
                if (c6994qI.e(i12)) {
                    i51 = 131072;
                } else {
                    i51 = 65536;
                }
                i49 |= i51;
            }
            i52 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
            if (i52 != 0) {
                i49 |= 1572864;
            } else if ((i14 & 1572864) == 0) {
                i49 |= c6994qI.C(lVar) ? 1048576 : 524288;
            }
            if ((i14 & 12582912) != 0) {
                if ((i15 & 131072) == 0) {
                    i30 = 8388608;
                }
                i49 |= i30;
            }
            if ((i16 & 306783379) == 306783378) {
                z11 = true;
            } else {
                z11 = true;
            }
            if (c6994qI.s(i16 & 1, z11)) {
                c6994qI.z0();
                if ((i13 & 1) != 0) {
                    if (i58 != 0) {
                        iVar3 = i.a.f14365a;
                    }
                    if (i17 != 0) {
                        j19 = C2558y.f23311i;
                    } else {
                        j19 = j10;
                    }
                    if (i22 != 0) {
                        j20 = O1.p.f14409c;
                    } else {
                        j20 = j14;
                    }
                    if (i25 != 0) {
                        nVar2 = null;
                    }
                    if (i27 != 0) {
                        pVar2 = null;
                    }
                    if (i29 != 0) {
                        fVar3 = null;
                    } else {
                        fVar3 = fVar;
                    }
                    if (i32 != 0) {
                        j21 = O1.p.f14409c;
                    } else {
                        j21 = j12;
                    }
                    if (i34 != 0) {
                        iVar6 = null;
                    } else {
                        iVar6 = iVar2;
                    }
                    if (i36 != 0) {
                        hVar3 = null;
                    } else {
                        hVar3 = hVar;
                    }
                    if (i39 != 0) {
                        j22 = O1.p.f14409c;
                    } else {
                        j22 = j13;
                    }
                    if (i42 != 0) {
                        i43 = 1;
                    }
                    if (i45 != 0) {
                        z13 = true;
                    } else {
                        z13 = z10;
                    }
                    if (i48 != 0) {
                        i56 = Log.LOG_LEVEL_OFF;
                    } else {
                        i56 = i11;
                    }
                    if (i50 == 0) {
                    }
                    if (i52 != 0) {
                        lVar3 = null;
                    } else {
                        lVar3 = lVar;
                    }
                    if ((i15 & 131072) != 0) {
                        x12 = (X) c6994qI.y(f78580a);
                        i49 &= -29360129;
                    } else {
                        x12 = x10;
                    }
                } else {
                    if (i58 != 0) {
                        iVar3 = i.a.f14365a;
                    }
                    if (i17 != 0) {
                        j19 = C2558y.f23311i;
                    } else {
                        j19 = j10;
                    }
                    if (i22 != 0) {
                        j20 = O1.p.f14409c;
                    } else {
                        j20 = j14;
                    }
                    if (i25 != 0) {
                        nVar2 = null;
                    }
                    if (i27 != 0) {
                        pVar2 = null;
                    }
                    if (i29 != 0) {
                        fVar3 = null;
                    } else {
                        fVar3 = fVar;
                    }
                    if (i32 != 0) {
                        j21 = O1.p.f14409c;
                    } else {
                        j21 = j12;
                    }
                    if (i34 != 0) {
                        iVar6 = null;
                    } else {
                        iVar6 = iVar2;
                    }
                    if (i36 != 0) {
                        hVar3 = null;
                    } else {
                        hVar3 = hVar;
                    }
                    if (i39 != 0) {
                        j22 = O1.p.f14409c;
                    } else {
                        j22 = j13;
                    }
                    if (i42 != 0) {
                        i43 = 1;
                    }
                    if (i45 != 0) {
                        z13 = true;
                    } else {
                        z13 = z10;
                    }
                    if (i48 != 0) {
                        i56 = Log.LOG_LEVEL_OFF;
                    } else {
                        i56 = i11;
                    }
                    if (i50 == 0) {
                    }
                    if (i52 != 0) {
                        lVar3 = null;
                    } else {
                        lVar3 = lVar;
                    }
                    if ((i15 & 131072) != 0) {
                        x12 = (X) c6994qI.y(f78580a);
                        i49 &= -29360129;
                    } else {
                        x12 = x10;
                    }
                }
                c6994qI.Z();
                j23 = j19;
                c6994qI.P(-565217106);
                if (j23 != 16) {
                    j24 = j23;
                    z14 = false;
                } else {
                    c6994qI.P(-565216333);
                    jB = x12.b();
                    if (jB == 16) {
                        jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                    }
                    long j2111119 = jB;
                    z14 = false;
                    c6994qI.Y(false);
                    j24 = j2111119;
                }
                c6994qI.Y(z14);
                r10 = z14;
                if (hVar3 != null) {
                    r10 = hVar3.f9874a;
                }
                int i51116 = i49 << 6;
                int i6111111111 = i56;
                int i6111111112 = i43;
                i iVar1114 = iVar3;
                boolean z11112 = z13;
                l lVar1111 = lVar3;
                int i6111111113 = i57;
                S.b(str, iVar1114, X.e(x12, j24, j20, pVar2, nVar2, fVar3, j21, iVar6, r10 == true ? 1 : 0, j22, 16609104), lVar1111, i6111111112, z11112, i6111111111, i6111111113, null, c6994qI, ((i49 >> 9) & 7168) | (i16 & 126) | (i51116 & 57344) | (i51116 & 458752) | (i51116 & 3670016) | (i51116 & 29360128) | ((i16 << 18) & 1879048192), 256);
                c6994q = c6994qI;
                x11 = x12;
                i53 = i56;
                i55 = i43;
                nVar3 = nVar2;
                iVar5 = iVar3;
                z12 = z13;
                lVar2 = lVar3;
                i54 = i57;
                j15 = j23;
                fVar2 = fVar3;
                pVar3 = pVar2;
                j18 = j22;
                long j21111110 = j20;
                iVar4 = iVar6;
                hVar2 = hVar3;
                j16 = j21111110;
                j17 = j21;
            } else {
                C6994q c6994q119 = c6994qI;
                c6994q119.I();
                j15 = j10;
                iVar4 = iVar2;
                z12 = z10;
                i53 = i11;
                i54 = i12;
                lVar2 = lVar;
                x11 = x10;
                i55 = i43;
                nVar3 = nVar2;
                iVar5 = iVar3;
                j16 = j14;
                pVar3 = pVar2;
                fVar2 = fVar;
                j17 = j12;
                hVar2 = hVar;
                j18 = j13;
                c6994q = c6994q119;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: w0.Q5
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i13 | 1);
                        int iM2 = o.m(i14);
                        X x13 = x11;
                        int i6111111114 = i15;
                        S5.b(str, iVar5, j15, j16, nVar3, pVar3, fVar2, j17, iVar4, hVar2, j18, i55, z12, i53, i54, lVar2, x13, (InterfaceC6988n) obj, iM, iM2, i6111111114);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i16 |= C.ENCODING_PCM_32BIT;
        i36 = i15 & 1024;
        if (i36 != 0) {
            i37 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            if (c6994qI.O(hVar)) {
                i38 = 4;
            } else {
                i38 = 2;
            }
            i37 = i14 | i38;
        } else {
            i37 = i14;
        }
        i39 = i15 & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
        if (i39 != 0) {
            i37 |= 48;
        } else if ((i14 & 48) == 0) {
            if (c6994qI.f(j13)) {
                i40 = 32;
            } else {
                i40 = 16;
            }
            i37 |= i40;
        }
        i41 = i37;
        i42 = i15 & 4096;
        if (i42 != 0) {
            if ((i14 & BR.showDescription) == 0) {
                i43 = i10;
                if (c6994qI.e(i43)) {
                    i44 = 256;
                } else {
                    i44 = 128;
                }
                i41 |= i44;
            }
            i45 = i15 & C.ROLE_FLAG_EASY_TO_READ;
            if (i45 != 0) {
                i47 = i41 | 3072;
            } else {
                i46 = i41;
                if ((i14 & 3072) == 0) {
                    if (!c6994qI.c(z10)) {
                        i20 = 1024;
                    }
                    i47 = i46 | i20;
                } else {
                    i47 = i46;
                }
            }
            i48 = i15 & C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            if (i48 != 0) {
                i49 = i47;
                if ((i14 & 24576) == 0) {
                    if (!c6994qI.e(i11)) {
                        i23 = 8192;
                    }
                    i49 |= i23;
                }
                i50 = i15 & 32768;
                if (i50 != 0) {
                    i49 |= 196608;
                } else if ((i14 & 196608) == 0) {
                    if (c6994qI.e(i12)) {
                        i51 = 131072;
                    } else {
                        i51 = 65536;
                    }
                    i49 |= i51;
                }
                i52 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
                if (i52 != 0) {
                    i49 |= 1572864;
                } else if ((i14 & 1572864) == 0) {
                    i49 |= c6994qI.C(lVar) ? 1048576 : 524288;
                }
                if ((i14 & 12582912) != 0) {
                    if ((i15 & 131072) == 0) {
                        i30 = 8388608;
                    }
                    i49 |= i30;
                }
                if ((i16 & 306783379) == 306783378) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                if (c6994qI.s(i16 & 1, z11)) {
                    c6994qI.z0();
                    if ((i13 & 1) != 0) {
                        if (i58 != 0) {
                            iVar3 = i.a.f14365a;
                        }
                        if (i17 != 0) {
                            j19 = C2558y.f23311i;
                        } else {
                            j19 = j10;
                        }
                        if (i22 != 0) {
                            j20 = O1.p.f14409c;
                        } else {
                            j20 = j14;
                        }
                        if (i25 != 0) {
                            nVar2 = null;
                        }
                        if (i27 != 0) {
                            pVar2 = null;
                        }
                        if (i29 != 0) {
                            fVar3 = null;
                        } else {
                            fVar3 = fVar;
                        }
                        if (i32 != 0) {
                            j21 = O1.p.f14409c;
                        } else {
                            j21 = j12;
                        }
                        if (i34 != 0) {
                            iVar6 = null;
                        } else {
                            iVar6 = iVar2;
                        }
                        if (i36 != 0) {
                            hVar3 = null;
                        } else {
                            hVar3 = hVar;
                        }
                        if (i39 != 0) {
                            j22 = O1.p.f14409c;
                        } else {
                            j22 = j13;
                        }
                        if (i42 != 0) {
                            i43 = 1;
                        }
                        if (i45 != 0) {
                            z13 = true;
                        } else {
                            z13 = z10;
                        }
                        if (i48 != 0) {
                            i56 = Log.LOG_LEVEL_OFF;
                        } else {
                            i56 = i11;
                        }
                        if (i50 == 0) {
                        }
                        if (i52 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar;
                        }
                        if ((i15 & 131072) != 0) {
                            x12 = (X) c6994qI.y(f78580a);
                            i49 &= -29360129;
                        } else {
                            x12 = x10;
                        }
                    } else {
                        if (i58 != 0) {
                            iVar3 = i.a.f14365a;
                        }
                        if (i17 != 0) {
                            j19 = C2558y.f23311i;
                        } else {
                            j19 = j10;
                        }
                        if (i22 != 0) {
                            j20 = O1.p.f14409c;
                        } else {
                            j20 = j14;
                        }
                        if (i25 != 0) {
                            nVar2 = null;
                        }
                        if (i27 != 0) {
                            pVar2 = null;
                        }
                        if (i29 != 0) {
                            fVar3 = null;
                        } else {
                            fVar3 = fVar;
                        }
                        if (i32 != 0) {
                            j21 = O1.p.f14409c;
                        } else {
                            j21 = j12;
                        }
                        if (i34 != 0) {
                            iVar6 = null;
                        } else {
                            iVar6 = iVar2;
                        }
                        if (i36 != 0) {
                            hVar3 = null;
                        } else {
                            hVar3 = hVar;
                        }
                        if (i39 != 0) {
                            j22 = O1.p.f14409c;
                        } else {
                            j22 = j13;
                        }
                        if (i42 != 0) {
                            i43 = 1;
                        }
                        if (i45 != 0) {
                            z13 = true;
                        } else {
                            z13 = z10;
                        }
                        if (i48 != 0) {
                            i56 = Log.LOG_LEVEL_OFF;
                        } else {
                            i56 = i11;
                        }
                        if (i50 == 0) {
                        }
                        if (i52 != 0) {
                            lVar3 = null;
                        } else {
                            lVar3 = lVar;
                        }
                        if ((i15 & 131072) != 0) {
                            x12 = (X) c6994qI.y(f78580a);
                            i49 &= -29360129;
                        } else {
                            x12 = x10;
                        }
                    }
                    c6994qI.Z();
                    j23 = j19;
                    c6994qI.P(-565217106);
                    if (j23 != 16) {
                        j24 = j23;
                        z14 = false;
                    } else {
                        c6994qI.P(-565216333);
                        jB = x12.b();
                        if (jB == 16) {
                            jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                        }
                        long j21111111 = jB;
                        z14 = false;
                        c6994qI.Y(false);
                        j24 = j21111111;
                    }
                    c6994qI.Y(z14);
                    r10 = z14;
                    if (hVar3 != null) {
                        r10 = hVar3.f9874a;
                    }
                    int i51117 = i49 << 6;
                    int i6111111114 = i56;
                    int i6111111115 = i43;
                    i iVar1115 = iVar3;
                    boolean z11113 = z13;
                    l lVar1112 = lVar3;
                    int i6111111116 = i57;
                    S.b(str, iVar1115, X.e(x12, j24, j20, pVar2, nVar2, fVar3, j21, iVar6, r10 == true ? 1 : 0, j22, 16609104), lVar1112, i6111111115, z11113, i6111111114, i6111111116, null, c6994qI, ((i49 >> 9) & 7168) | (i16 & 126) | (i51117 & 57344) | (i51117 & 458752) | (i51117 & 3670016) | (i51117 & 29360128) | ((i16 << 18) & 1879048192), 256);
                    c6994q = c6994qI;
                    x11 = x12;
                    i53 = i56;
                    i55 = i43;
                    nVar3 = nVar2;
                    iVar5 = iVar3;
                    z12 = z13;
                    lVar2 = lVar3;
                    i54 = i57;
                    j15 = j23;
                    fVar2 = fVar3;
                    pVar3 = pVar2;
                    j18 = j22;
                    long j21111112 = j20;
                    iVar4 = iVar6;
                    hVar2 = hVar3;
                    j16 = j21111112;
                    j17 = j21;
                } else {
                    C6994q c6994q1110 = c6994qI;
                    c6994q1110.I();
                    j15 = j10;
                    iVar4 = iVar2;
                    z12 = z10;
                    i53 = i11;
                    i54 = i12;
                    lVar2 = lVar;
                    x11 = x10;
                    i55 = i43;
                    nVar3 = nVar2;
                    iVar5 = iVar3;
                    j16 = j14;
                    pVar3 = pVar2;
                    fVar2 = fVar;
                    j17 = j12;
                    hVar2 = hVar;
                    j18 = j13;
                    c6994q = c6994q1110;
                }
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: w0.Q5
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(i13 | 1);
                            int iM2 = o.m(i14);
                            X x13 = x11;
                            int i6111111117 = i15;
                            S5.b(str, iVar5, j15, j16, nVar3, pVar3, fVar2, j17, iVar4, hVar2, j18, i55, z12, i53, i54, lVar2, x13, (InterfaceC6988n) obj, iM, iM2, i6111111117);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i49 = i47 | 24576;
            i50 = i15 & 32768;
            if (i50 != 0) {
                i49 |= 196608;
            } else if ((i14 & 196608) == 0) {
                if (c6994qI.e(i12)) {
                    i51 = 131072;
                } else {
                    i51 = 65536;
                }
                i49 |= i51;
            }
            i52 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
            if (i52 != 0) {
                i49 |= 1572864;
            } else if ((i14 & 1572864) == 0) {
                i49 |= c6994qI.C(lVar) ? 1048576 : 524288;
            }
            if ((i14 & 12582912) != 0) {
                if ((i15 & 131072) == 0) {
                    i30 = 8388608;
                }
                i49 |= i30;
            }
            if ((i16 & 306783379) == 306783378) {
                z11 = true;
            } else {
                z11 = true;
            }
            if (c6994qI.s(i16 & 1, z11)) {
                c6994qI.z0();
                if ((i13 & 1) != 0) {
                    if (i58 != 0) {
                        iVar3 = i.a.f14365a;
                    }
                    if (i17 != 0) {
                        j19 = C2558y.f23311i;
                    } else {
                        j19 = j10;
                    }
                    if (i22 != 0) {
                        j20 = O1.p.f14409c;
                    } else {
                        j20 = j14;
                    }
                    if (i25 != 0) {
                        nVar2 = null;
                    }
                    if (i27 != 0) {
                        pVar2 = null;
                    }
                    if (i29 != 0) {
                        fVar3 = null;
                    } else {
                        fVar3 = fVar;
                    }
                    if (i32 != 0) {
                        j21 = O1.p.f14409c;
                    } else {
                        j21 = j12;
                    }
                    if (i34 != 0) {
                        iVar6 = null;
                    } else {
                        iVar6 = iVar2;
                    }
                    if (i36 != 0) {
                        hVar3 = null;
                    } else {
                        hVar3 = hVar;
                    }
                    if (i39 != 0) {
                        j22 = O1.p.f14409c;
                    } else {
                        j22 = j13;
                    }
                    if (i42 != 0) {
                        i43 = 1;
                    }
                    if (i45 != 0) {
                        z13 = true;
                    } else {
                        z13 = z10;
                    }
                    if (i48 != 0) {
                        i56 = Log.LOG_LEVEL_OFF;
                    } else {
                        i56 = i11;
                    }
                    if (i50 == 0) {
                    }
                    if (i52 != 0) {
                        lVar3 = null;
                    } else {
                        lVar3 = lVar;
                    }
                    if ((i15 & 131072) != 0) {
                        x12 = (X) c6994qI.y(f78580a);
                        i49 &= -29360129;
                    } else {
                        x12 = x10;
                    }
                } else {
                    if (i58 != 0) {
                        iVar3 = i.a.f14365a;
                    }
                    if (i17 != 0) {
                        j19 = C2558y.f23311i;
                    } else {
                        j19 = j10;
                    }
                    if (i22 != 0) {
                        j20 = O1.p.f14409c;
                    } else {
                        j20 = j14;
                    }
                    if (i25 != 0) {
                        nVar2 = null;
                    }
                    if (i27 != 0) {
                        pVar2 = null;
                    }
                    if (i29 != 0) {
                        fVar3 = null;
                    } else {
                        fVar3 = fVar;
                    }
                    if (i32 != 0) {
                        j21 = O1.p.f14409c;
                    } else {
                        j21 = j12;
                    }
                    if (i34 != 0) {
                        iVar6 = null;
                    } else {
                        iVar6 = iVar2;
                    }
                    if (i36 != 0) {
                        hVar3 = null;
                    } else {
                        hVar3 = hVar;
                    }
                    if (i39 != 0) {
                        j22 = O1.p.f14409c;
                    } else {
                        j22 = j13;
                    }
                    if (i42 != 0) {
                        i43 = 1;
                    }
                    if (i45 != 0) {
                        z13 = true;
                    } else {
                        z13 = z10;
                    }
                    if (i48 != 0) {
                        i56 = Log.LOG_LEVEL_OFF;
                    } else {
                        i56 = i11;
                    }
                    if (i50 == 0) {
                    }
                    if (i52 != 0) {
                        lVar3 = null;
                    } else {
                        lVar3 = lVar;
                    }
                    if ((i15 & 131072) != 0) {
                        x12 = (X) c6994qI.y(f78580a);
                        i49 &= -29360129;
                    } else {
                        x12 = x10;
                    }
                }
                c6994qI.Z();
                j23 = j19;
                c6994qI.P(-565217106);
                if (j23 != 16) {
                    j24 = j23;
                    z14 = false;
                } else {
                    c6994qI.P(-565216333);
                    jB = x12.b();
                    if (jB == 16) {
                        jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                    }
                    long j21111113 = jB;
                    z14 = false;
                    c6994qI.Y(false);
                    j24 = j21111113;
                }
                c6994qI.Y(z14);
                r10 = z14;
                if (hVar3 != null) {
                    r10 = hVar3.f9874a;
                }
                int i51118 = i49 << 6;
                int i6111111117 = i56;
                int i6111111118 = i43;
                i iVar1116 = iVar3;
                boolean z11114 = z13;
                l lVar1113 = lVar3;
                int i6111111119 = i57;
                S.b(str, iVar1116, X.e(x12, j24, j20, pVar2, nVar2, fVar3, j21, iVar6, r10 == true ? 1 : 0, j22, 16609104), lVar1113, i6111111118, z11114, i6111111117, i6111111119, null, c6994qI, ((i49 >> 9) & 7168) | (i16 & 126) | (i51118 & 57344) | (i51118 & 458752) | (i51118 & 3670016) | (i51118 & 29360128) | ((i16 << 18) & 1879048192), 256);
                c6994q = c6994qI;
                x11 = x12;
                i53 = i56;
                i55 = i43;
                nVar3 = nVar2;
                iVar5 = iVar3;
                z12 = z13;
                lVar2 = lVar3;
                i54 = i57;
                j15 = j23;
                fVar2 = fVar3;
                pVar3 = pVar2;
                j18 = j22;
                long j21111114 = j20;
                iVar4 = iVar6;
                hVar2 = hVar3;
                j16 = j21111114;
                j17 = j21;
            } else {
                C6994q c6994q1111 = c6994qI;
                c6994q1111.I();
                j15 = j10;
                iVar4 = iVar2;
                z12 = z10;
                i53 = i11;
                i54 = i12;
                lVar2 = lVar;
                x11 = x10;
                i55 = i43;
                nVar3 = nVar2;
                iVar5 = iVar3;
                j16 = j14;
                pVar3 = pVar2;
                fVar2 = fVar;
                j17 = j12;
                hVar2 = hVar;
                j18 = j13;
                c6994q = c6994q1111;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: w0.Q5
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i13 | 1);
                        int iM2 = o.m(i14);
                        X x13 = x11;
                        int i61111111110 = i15;
                        S5.b(str, iVar5, j15, j16, nVar3, pVar3, fVar2, j17, iVar4, hVar2, j18, i55, z12, i53, i54, lVar2, x13, (InterfaceC6988n) obj, iM, iM2, i61111111110);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i41 |= BR.showDescription;
        i43 = i10;
        i45 = i15 & C.ROLE_FLAG_EASY_TO_READ;
        if (i45 != 0) {
            i47 = i41 | 3072;
        } else {
            i46 = i41;
            if ((i14 & 3072) == 0) {
                if (!c6994qI.c(z10)) {
                    i20 = 1024;
                }
                i47 = i46 | i20;
            } else {
                i47 = i46;
            }
        }
        i48 = i15 & C.ROLE_FLAG_HAS_CHAPTER_TRACK;
        if (i48 != 0) {
            i49 = i47;
            if ((i14 & 24576) == 0) {
                if (!c6994qI.e(i11)) {
                    i23 = 8192;
                }
                i49 |= i23;
            }
            i50 = i15 & 32768;
            if (i50 != 0) {
                i49 |= 196608;
            } else if ((i14 & 196608) == 0) {
                if (c6994qI.e(i12)) {
                    i51 = 131072;
                } else {
                    i51 = 65536;
                }
                i49 |= i51;
            }
            i52 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
            if (i52 != 0) {
                i49 |= 1572864;
            } else if ((i14 & 1572864) == 0) {
                i49 |= c6994qI.C(lVar) ? 1048576 : 524288;
            }
            if ((i14 & 12582912) != 0) {
                if ((i15 & 131072) == 0) {
                    i30 = 8388608;
                }
                i49 |= i30;
            }
            if ((i16 & 306783379) == 306783378) {
                z11 = true;
            } else {
                z11 = true;
            }
            if (c6994qI.s(i16 & 1, z11)) {
                c6994qI.z0();
                if ((i13 & 1) != 0) {
                    if (i58 != 0) {
                        iVar3 = i.a.f14365a;
                    }
                    if (i17 != 0) {
                        j19 = C2558y.f23311i;
                    } else {
                        j19 = j10;
                    }
                    if (i22 != 0) {
                        j20 = O1.p.f14409c;
                    } else {
                        j20 = j14;
                    }
                    if (i25 != 0) {
                        nVar2 = null;
                    }
                    if (i27 != 0) {
                        pVar2 = null;
                    }
                    if (i29 != 0) {
                        fVar3 = null;
                    } else {
                        fVar3 = fVar;
                    }
                    if (i32 != 0) {
                        j21 = O1.p.f14409c;
                    } else {
                        j21 = j12;
                    }
                    if (i34 != 0) {
                        iVar6 = null;
                    } else {
                        iVar6 = iVar2;
                    }
                    if (i36 != 0) {
                        hVar3 = null;
                    } else {
                        hVar3 = hVar;
                    }
                    if (i39 != 0) {
                        j22 = O1.p.f14409c;
                    } else {
                        j22 = j13;
                    }
                    if (i42 != 0) {
                        i43 = 1;
                    }
                    if (i45 != 0) {
                        z13 = true;
                    } else {
                        z13 = z10;
                    }
                    if (i48 != 0) {
                        i56 = Log.LOG_LEVEL_OFF;
                    } else {
                        i56 = i11;
                    }
                    if (i50 == 0) {
                    }
                    if (i52 != 0) {
                        lVar3 = null;
                    } else {
                        lVar3 = lVar;
                    }
                    if ((i15 & 131072) != 0) {
                        x12 = (X) c6994qI.y(f78580a);
                        i49 &= -29360129;
                    } else {
                        x12 = x10;
                    }
                } else {
                    if (i58 != 0) {
                        iVar3 = i.a.f14365a;
                    }
                    if (i17 != 0) {
                        j19 = C2558y.f23311i;
                    } else {
                        j19 = j10;
                    }
                    if (i22 != 0) {
                        j20 = O1.p.f14409c;
                    } else {
                        j20 = j14;
                    }
                    if (i25 != 0) {
                        nVar2 = null;
                    }
                    if (i27 != 0) {
                        pVar2 = null;
                    }
                    if (i29 != 0) {
                        fVar3 = null;
                    } else {
                        fVar3 = fVar;
                    }
                    if (i32 != 0) {
                        j21 = O1.p.f14409c;
                    } else {
                        j21 = j12;
                    }
                    if (i34 != 0) {
                        iVar6 = null;
                    } else {
                        iVar6 = iVar2;
                    }
                    if (i36 != 0) {
                        hVar3 = null;
                    } else {
                        hVar3 = hVar;
                    }
                    if (i39 != 0) {
                        j22 = O1.p.f14409c;
                    } else {
                        j22 = j13;
                    }
                    if (i42 != 0) {
                        i43 = 1;
                    }
                    if (i45 != 0) {
                        z13 = true;
                    } else {
                        z13 = z10;
                    }
                    if (i48 != 0) {
                        i56 = Log.LOG_LEVEL_OFF;
                    } else {
                        i56 = i11;
                    }
                    if (i50 == 0) {
                    }
                    if (i52 != 0) {
                        lVar3 = null;
                    } else {
                        lVar3 = lVar;
                    }
                    if ((i15 & 131072) != 0) {
                        x12 = (X) c6994qI.y(f78580a);
                        i49 &= -29360129;
                    } else {
                        x12 = x10;
                    }
                }
                c6994qI.Z();
                j23 = j19;
                c6994qI.P(-565217106);
                if (j23 != 16) {
                    j24 = j23;
                    z14 = false;
                } else {
                    c6994qI.P(-565216333);
                    jB = x12.b();
                    if (jB == 16) {
                        jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                    }
                    long j21111115 = jB;
                    z14 = false;
                    c6994qI.Y(false);
                    j24 = j21111115;
                }
                c6994qI.Y(z14);
                r10 = z14;
                if (hVar3 != null) {
                    r10 = hVar3.f9874a;
                }
                int i51119 = i49 << 6;
                int i61111111110 = i56;
                int i61111111111 = i43;
                i iVar1117 = iVar3;
                boolean z11115 = z13;
                l lVar1114 = lVar3;
                int i61111111112 = i57;
                S.b(str, iVar1117, X.e(x12, j24, j20, pVar2, nVar2, fVar3, j21, iVar6, r10 == true ? 1 : 0, j22, 16609104), lVar1114, i61111111111, z11115, i61111111110, i61111111112, null, c6994qI, ((i49 >> 9) & 7168) | (i16 & 126) | (i51119 & 57344) | (i51119 & 458752) | (i51119 & 3670016) | (i51119 & 29360128) | ((i16 << 18) & 1879048192), 256);
                c6994q = c6994qI;
                x11 = x12;
                i53 = i56;
                i55 = i43;
                nVar3 = nVar2;
                iVar5 = iVar3;
                z12 = z13;
                lVar2 = lVar3;
                i54 = i57;
                j15 = j23;
                fVar2 = fVar3;
                pVar3 = pVar2;
                j18 = j22;
                long j21111116 = j20;
                iVar4 = iVar6;
                hVar2 = hVar3;
                j16 = j21111116;
                j17 = j21;
            } else {
                C6994q c6994q1112 = c6994qI;
                c6994q1112.I();
                j15 = j10;
                iVar4 = iVar2;
                z12 = z10;
                i53 = i11;
                i54 = i12;
                lVar2 = lVar;
                x11 = x10;
                i55 = i43;
                nVar3 = nVar2;
                iVar5 = iVar3;
                j16 = j14;
                pVar3 = pVar2;
                fVar2 = fVar;
                j17 = j12;
                hVar2 = hVar;
                j18 = j13;
                c6994q = c6994q1112;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: w0.Q5
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i13 | 1);
                        int iM2 = o.m(i14);
                        X x13 = x11;
                        int i61111111113 = i15;
                        S5.b(str, iVar5, j15, j16, nVar3, pVar3, fVar2, j17, iVar4, hVar2, j18, i55, z12, i53, i54, lVar2, x13, (InterfaceC6988n) obj, iM, iM2, i61111111113);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i49 = i47 | 24576;
        i50 = i15 & 32768;
        if (i50 != 0) {
            i49 |= 196608;
        } else if ((i14 & 196608) == 0) {
            if (c6994qI.e(i12)) {
                i51 = 131072;
            } else {
                i51 = 65536;
            }
            i49 |= i51;
        }
        i52 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
        if (i52 != 0) {
            i49 |= 1572864;
        } else if ((i14 & 1572864) == 0) {
            i49 |= c6994qI.C(lVar) ? 1048576 : 524288;
        }
        if ((i14 & 12582912) != 0) {
            if ((i15 & 131072) == 0) {
                i30 = 8388608;
            }
            i49 |= i30;
        }
        if ((i16 & 306783379) == 306783378) {
            z11 = true;
        } else {
            z11 = true;
        }
        if (c6994qI.s(i16 & 1, z11)) {
            c6994qI.z0();
            if ((i13 & 1) != 0) {
                if (i58 != 0) {
                    iVar3 = i.a.f14365a;
                }
                if (i17 != 0) {
                    j19 = C2558y.f23311i;
                } else {
                    j19 = j10;
                }
                if (i22 != 0) {
                    j20 = O1.p.f14409c;
                } else {
                    j20 = j14;
                }
                if (i25 != 0) {
                    nVar2 = null;
                }
                if (i27 != 0) {
                    pVar2 = null;
                }
                if (i29 != 0) {
                    fVar3 = null;
                } else {
                    fVar3 = fVar;
                }
                if (i32 != 0) {
                    j21 = O1.p.f14409c;
                } else {
                    j21 = j12;
                }
                if (i34 != 0) {
                    iVar6 = null;
                } else {
                    iVar6 = iVar2;
                }
                if (i36 != 0) {
                    hVar3 = null;
                } else {
                    hVar3 = hVar;
                }
                if (i39 != 0) {
                    j22 = O1.p.f14409c;
                } else {
                    j22 = j13;
                }
                if (i42 != 0) {
                    i43 = 1;
                }
                if (i45 != 0) {
                    z13 = true;
                } else {
                    z13 = z10;
                }
                if (i48 != 0) {
                    i56 = Log.LOG_LEVEL_OFF;
                } else {
                    i56 = i11;
                }
                if (i50 == 0) {
                }
                if (i52 != 0) {
                    lVar3 = null;
                } else {
                    lVar3 = lVar;
                }
                if ((i15 & 131072) != 0) {
                    x12 = (X) c6994qI.y(f78580a);
                    i49 &= -29360129;
                } else {
                    x12 = x10;
                }
            } else {
                if (i58 != 0) {
                    iVar3 = i.a.f14365a;
                }
                if (i17 != 0) {
                    j19 = C2558y.f23311i;
                } else {
                    j19 = j10;
                }
                if (i22 != 0) {
                    j20 = O1.p.f14409c;
                } else {
                    j20 = j14;
                }
                if (i25 != 0) {
                    nVar2 = null;
                }
                if (i27 != 0) {
                    pVar2 = null;
                }
                if (i29 != 0) {
                    fVar3 = null;
                } else {
                    fVar3 = fVar;
                }
                if (i32 != 0) {
                    j21 = O1.p.f14409c;
                } else {
                    j21 = j12;
                }
                if (i34 != 0) {
                    iVar6 = null;
                } else {
                    iVar6 = iVar2;
                }
                if (i36 != 0) {
                    hVar3 = null;
                } else {
                    hVar3 = hVar;
                }
                if (i39 != 0) {
                    j22 = O1.p.f14409c;
                } else {
                    j22 = j13;
                }
                if (i42 != 0) {
                    i43 = 1;
                }
                if (i45 != 0) {
                    z13 = true;
                } else {
                    z13 = z10;
                }
                if (i48 != 0) {
                    i56 = Log.LOG_LEVEL_OFF;
                } else {
                    i56 = i11;
                }
                if (i50 == 0) {
                }
                if (i52 != 0) {
                    lVar3 = null;
                } else {
                    lVar3 = lVar;
                }
                if ((i15 & 131072) != 0) {
                    x12 = (X) c6994qI.y(f78580a);
                    i49 &= -29360129;
                } else {
                    x12 = x10;
                }
            }
            c6994qI.Z();
            j23 = j19;
            c6994qI.P(-565217106);
            if (j23 != 16) {
                j24 = j23;
                z14 = false;
            } else {
                c6994qI.P(-565216333);
                jB = x12.b();
                if (jB == 16) {
                    jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                }
                long j21111117 = jB;
                z14 = false;
                c6994qI.Y(false);
                j24 = j21111117;
            }
            c6994qI.Y(z14);
            r10 = z14;
            if (hVar3 != null) {
                r10 = hVar3.f9874a;
            }
            int i511110 = i49 << 6;
            int i61111111113 = i56;
            int i61111111114 = i43;
            i iVar1118 = iVar3;
            boolean z11116 = z13;
            l lVar1115 = lVar3;
            int i61111111115 = i57;
            S.b(str, iVar1118, X.e(x12, j24, j20, pVar2, nVar2, fVar3, j21, iVar6, r10 == true ? 1 : 0, j22, 16609104), lVar1115, i61111111114, z11116, i61111111113, i61111111115, null, c6994qI, ((i49 >> 9) & 7168) | (i16 & 126) | (i511110 & 57344) | (i511110 & 458752) | (i511110 & 3670016) | (i511110 & 29360128) | ((i16 << 18) & 1879048192), 256);
            c6994q = c6994qI;
            x11 = x12;
            i53 = i56;
            i55 = i43;
            nVar3 = nVar2;
            iVar5 = iVar3;
            z12 = z13;
            lVar2 = lVar3;
            i54 = i57;
            j15 = j23;
            fVar2 = fVar3;
            pVar3 = pVar2;
            j18 = j22;
            long j21111118 = j20;
            iVar4 = iVar6;
            hVar2 = hVar3;
            j16 = j21111118;
            j17 = j21;
        } else {
            C6994q c6994q1113 = c6994qI;
            c6994q1113.I();
            j15 = j10;
            iVar4 = iVar2;
            z12 = z10;
            i53 = i11;
            i54 = i12;
            lVar2 = lVar;
            x11 = x10;
            i55 = i43;
            nVar3 = nVar2;
            iVar5 = iVar3;
            j16 = j14;
            pVar3 = pVar2;
            fVar2 = fVar;
            j17 = j12;
            hVar2 = hVar;
            j18 = j13;
            c6994q = c6994q1113;
        }
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w0.Q5
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i13 | 1);
                    int iM2 = o.m(i14);
                    X x13 = x11;
                    int i61111111116 = i15;
                    S5.b(str, iVar5, j15, j16, nVar3, pVar3, fVar2, j17, iVar4, hVar2, j18, i55, z12, i53, i54, lVar2, x13, (InterfaceC6988n) obj, iM, iM2, i61111111116);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0136  */
    /* JADX WARN: Code duplicated, block: B:102:0x0139  */
    /* JADX WARN: Code duplicated, block: B:106:0x0149  */
    /* JADX WARN: Code duplicated, block: B:110:0x0156  */
    /* JADX WARN: Code duplicated, block: B:113:0x0160  */
    /* JADX WARN: Code duplicated, block: B:115:0x0169  */
    /* JADX WARN: Code duplicated, block: B:119:0x0187 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x0189  */
    /* JADX WARN: Code duplicated, block: B:121:0x018c  */
    /* JADX WARN: Code duplicated, block: B:123:0x018f  */
    /* JADX WARN: Code duplicated, block: B:126:0x0196  */
    /* JADX WARN: Code duplicated, block: B:128:0x0199  */
    /* JADX WARN: Code duplicated, block: B:130:0x019d  */
    /* JADX WARN: Code duplicated, block: B:132:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:133:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:135:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:136:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:138:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:140:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:142:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:146:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:147:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:149:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:151:0x0201  */
    /* JADX WARN: Code duplicated, block: B:155:0x0230 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:156:0x0232  */
    /* JADX WARN: Code duplicated, block: B:160:0x0266  */
    /* JADX WARN: Code duplicated, block: B:163:0x0274 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:164:0x0276  */
    /* JADX WARN: Code duplicated, block: B:167:0x0288  */
    /* JADX WARN: Code duplicated, block: B:168:0x028b  */
    /* JADX WARN: Code duplicated, block: B:170:0x0317  */
    /* JADX WARN: Code duplicated, block: B:173:0x0334  */
    /* JADX WARN: Code duplicated, block: B:175:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0040  */
    /* JADX WARN: Code duplicated, block: B:25:0x0045  */
    /* JADX WARN: Code duplicated, block: B:27:0x0049  */
    /* JADX WARN: Code duplicated, block: B:29:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:34:0x005f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0065  */
    /* JADX WARN: Code duplicated, block: B:37:0x006b  */
    /* JADX WARN: Code duplicated, block: B:39:0x0071  */
    /* JADX WARN: Code duplicated, block: B:40:0x0074  */
    /* JADX WARN: Code duplicated, block: B:42:0x007b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0082  */
    /* JADX WARN: Code duplicated, block: B:46:0x0088  */
    /* JADX WARN: Code duplicated, block: B:48:0x008c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0094  */
    /* JADX WARN: Code duplicated, block: B:51:0x0097  */
    /* JADX WARN: Code duplicated, block: B:54:0x009e  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00db  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:82:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:84:0x0103  */
    /* JADX WARN: Code duplicated, block: B:85:0x0106  */
    /* JADX WARN: Code duplicated, block: B:89:0x0110  */
    /* JADX WARN: Code duplicated, block: B:90:0x0115  */
    /* JADX WARN: Code duplicated, block: B:92:0x011b  */
    /* JADX WARN: Code duplicated, block: B:94:0x0121  */
    /* JADX WARN: Code duplicated, block: B:95:0x0124  */
    /* JADX WARN: Code duplicated, block: B:99:0x0130  */
    public static final void c(final C7015c c7015c, i iVar, long j10, long j11, long j12, K1.h hVar, long j13, int i10, boolean z10, int i11, int i12, Map map, l lVar, final X x10, InterfaceC6988n interfaceC6988n, final int i13, final int i14, final int i15) {
        int i16;
        i iVar2;
        int i17;
        long j14;
        int i18;
        int i19;
        int i20;
        K1.h hVar2;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        boolean z11;
        C6994q c6994q;
        final int i38;
        final Map map2;
        final l lVar2;
        final i iVar3;
        final int i39;
        final long j15;
        final long j16;
        final boolean z12;
        final K1.h hVar3;
        final int i40;
        final long j17;
        final long j18;
        S0 s0A0;
        int i41;
        InterfaceC6988n.a.C0912a c0912a;
        i iVar4;
        long j19;
        int i42;
        Map map3;
        l lVar3;
        l lVar4;
        K1.h hVar4;
        int i43;
        long j20;
        int i44;
        Map map4;
        boolean z13;
        int i45;
        long j21;
        Object objA;
        long jB;
        boolean z14;
        long j22;
        boolean zF;
        Object objA2;
        p507z1.S s10;
        boolean zO;
        Object objA3;
        int i46;
        int i47;
        C6994q c6994qI = interfaceC6988n.i(292247417);
        if ((i13 & 6) == 0) {
            i16 = (c6994qI.O(c7015c) ? 4 : 2) | i13;
        } else {
            i16 = i13;
        }
        int i48 = i15 & 2;
        if (i48 == 0) {
            if ((i13 & 48) == 0) {
                iVar2 = iVar;
                i16 |= c6994qI.O(iVar2) ? 32 : 16;
            }
            i17 = i15 & 4;
            if (i17 != 0) {
                if ((i13 & BR.showDescription) == 0) {
                    j14 = j10;
                    if (c6994qI.f(j14)) {
                        i18 = 256;
                    } else {
                        i18 = 128;
                    }
                    i16 |= i18;
                }
                i19 = i16 | 920349696;
                i20 = i15 & 1024;
                if (i20 != 0) {
                    i21 = i14 | 6;
                    hVar2 = hVar;
                } else {
                    hVar2 = hVar;
                    if ((i14 & 6) == 0) {
                        if (c6994qI.O(hVar2)) {
                            i22 = 4;
                        } else {
                            i22 = 2;
                        }
                        i21 = i14 | i22;
                    } else {
                        i21 = i14;
                    }
                }
                i23 = i21 | 48;
                i24 = i15 & 4096;
                if (i24 != 0) {
                    i26 = i21 | BR.textColorOverride;
                    i25 = i10;
                } else {
                    if ((i14 & BR.showDescription) == 0) {
                        i25 = i10;
                        if (c6994qI.e(i25)) {
                            i27 = 256;
                        } else {
                            i27 = 128;
                        }
                        i23 |= i27;
                    } else {
                        i25 = i10;
                    }
                    i26 = i23;
                }
                i28 = i26 | 3072;
                i29 = i15 & C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                if (i29 != 0) {
                    if ((i14 & 24576) == 0) {
                        i30 = i11;
                        if (c6994qI.e(i30)) {
                            i31 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                        } else {
                            i31 = C.ROLE_FLAG_EASY_TO_READ;
                        }
                        i28 |= i31;
                    }
                    i32 = i15 & 32768;
                    if (i32 != 0) {
                        if ((i14 & 196608) == 0) {
                            if (c6994qI.e(i12)) {
                                i33 = 131072;
                            } else {
                                i33 = 65536;
                            }
                            i28 |= i33;
                        }
                        i34 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        if (i34 != 0) {
                            i28 |= 1572864;
                        } else if ((i14 & 1572864) == 0) {
                            if (c6994qI.C(map)) {
                                i35 = 1048576;
                            } else {
                                i35 = 524288;
                            }
                            i28 |= i35;
                        }
                        i36 = i15 & 131072;
                        if (i36 != 0) {
                            i28 |= 12582912;
                        } else if ((i14 & 12582912) == 0) {
                            if (c6994qI.C(lVar)) {
                                i37 = 8388608;
                            } else {
                                i37 = 4194304;
                            }
                            i28 |= i37;
                        }
                        if ((i14 & 100663296) == 0) {
                            if (c6994qI.O(x10)) {
                                i47 = 67108864;
                            } else {
                                i47 = 33554432;
                            }
                            i28 |= i47;
                        }
                        if ((i19 & 306783379) == 306783378 || (i28 & 38347923) != 38347922) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (c6994qI.s(i19 & 1, z11)) {
                            c6994qI.z0();
                            i41 = i13 & 1;
                            c0912a = InterfaceC6988n.a.f86081a;
                            if (i41 != 0 || c6994qI.g0()) {
                                if (i48 != 0) {
                                    iVar4 = i.a.f14365a;
                                } else {
                                    iVar4 = iVar2;
                                }
                                if (i17 != 0) {
                                    j14 = C2558y.f23311i;
                                }
                                j19 = O1.p.f14409c;
                                if (i20 != 0) {
                                    hVar2 = null;
                                }
                                if (i24 != 0) {
                                    i25 = 1;
                                }
                                if (i29 != 0) {
                                    i30 = Log.LOG_LEVEL_OFF;
                                }
                                if (i32 != 0) {
                                    i42 = 1;
                                } else {
                                    i42 = i12;
                                }
                                if (i34 != 0) {
                                    map3 = y.f36259a;
                                } else {
                                    map3 = map;
                                }
                                if (i36 != 0) {
                                    objA = c6994qI.A();
                                    if (objA == c0912a) {
                                        objA = new E(8);
                                        c6994qI.t(objA);
                                    }
                                    lVar3 = (l) objA;
                                } else {
                                    lVar3 = lVar;
                                }
                                lVar4 = lVar3;
                                hVar4 = hVar2;
                                i43 = i30;
                                j20 = j19;
                                i44 = i42;
                                map4 = map3;
                                z13 = true;
                                i45 = i25;
                                j21 = j20;
                            } else {
                                c6994qI.I();
                                z13 = z10;
                                i44 = i12;
                                map4 = map;
                                lVar4 = lVar;
                                hVar4 = hVar2;
                                i43 = i30;
                                iVar4 = iVar2;
                                i45 = i25;
                                j19 = j11;
                                j20 = j12;
                                j21 = j13;
                            }
                            c6994qI.Z();
                            i iVar5 = iVar4;
                            c6994qI.P(1676919644);
                            if (j14 != 16) {
                                i19 = i19;
                                j20 = j20;
                                jB = j14;
                                z14 = false;
                            } else {
                                c6994qI.P(1676920417);
                                jB = x10.b();
                                if (jB != 16) {
                                    jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                                }
                                z14 = false;
                                c6994qI.Y(false);
                            }
                            c6994qI.Y(z14);
                            j22 = ((C6464o0) c6994qI.y(C6478q0.f79637a)).f79511a;
                            zF = c6994qI.f(j22);
                            objA2 = c6994qI.A();
                            if (zF || objA2 == c0912a) {
                                objA2 = new p507z1.S(new L(j22, 0L, (D1.p) null, (n) null, (D1.o) null, (f) null, (String) null, 0L, (a) null, (K1.l) null, (c) null, 0L, K1.i.f9876c, (e0) null, 61438), 14);
                                c6994qI.t(objA2);
                            }
                            s10 = (p507z1.S) objA2;
                            zO = ((i19 & 14) == 4) | c6994qI.O(s10);
                            objA3 = c6994qI.A();
                            if (zO || objA3 == c0912a) {
                                objA3 = c7015c.c(new E0(s10, 11));
                                c6994qI.t(objA3);
                            }
                            C7015c c7015c2 = (C7015c) objA3;
                            if (hVar4 != null) {
                                i46 = hVar4.f9874a;
                            } else {
                                i46 = 0;
                            }
                            long j23 = j21;
                            long j24 = j20;
                            int i49 = i28 << 6;
                            int i50 = i45;
                            boolean z15 = z13;
                            int i51 = i43;
                            int i52 = i44;
                            Map map5 = map4;
                            l lVar5 = lVar4;
                            S.a(c7015c2, iVar5, X.e(x10, jB, j19, null, null, null, j20, null, i46, j23, 16609104), lVar5, i50, z15, i51, i52, map5, c6994qI, (i19 & 112) | ((i28 >> 12) & 7168) | (i49 & 57344) | (i49 & 458752) | (i49 & 3670016) | (i49 & 29360128) | (i49 & 234881024), 14 & (i19 >> 9));
                            iVar3 = iVar5;
                            c6994q = c6994qI;
                            lVar2 = lVar5;
                            i38 = i52;
                            map2 = map5;
                            i39 = i50;
                            j17 = j19;
                            hVar3 = hVar4;
                            j15 = j14;
                            z12 = z15;
                            i40 = i51;
                            j18 = j24;
                            j16 = j23;
                        } else {
                            c6994q = c6994qI;
                            c6994q.I();
                            i38 = i12;
                            map2 = map;
                            lVar2 = lVar;
                            iVar3 = iVar2;
                            i39 = i25;
                            j15 = j14;
                            j16 = j13;
                            z12 = z10;
                            hVar3 = hVar2;
                            i40 = i30;
                            j17 = j11;
                            j18 = j12;
                        }
                        s0A0 = c6994q.a0();
                        if (s0A0 != null) {
                            s0A0.f85921d = new p() { // from class: w0.P5
                                @Override // p308oi.p
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iM = o.m(i13 | 1);
                                    int iM2 = o.m(i14);
                                    X x11 = x10;
                                    int i53 = i15;
                                    S5.c(c7015c, iVar3, j15, j17, j18, hVar3, j16, i39, z12, i40, i38, map2, lVar2, x11, (InterfaceC6988n) obj, iM, iM2, i53);
                                    return Unit.f62964a;
                                }
                            };
                        }
                    }
                    i28 |= 196608;
                    i34 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    if (i34 != 0) {
                        i28 |= 1572864;
                    } else if ((i14 & 1572864) == 0) {
                        if (c6994qI.C(map)) {
                            i35 = 1048576;
                        } else {
                            i35 = 524288;
                        }
                        i28 |= i35;
                    }
                    i36 = i15 & 131072;
                    if (i36 != 0) {
                        i28 |= 12582912;
                    } else if ((i14 & 12582912) == 0) {
                        if (c6994qI.C(lVar)) {
                            i37 = 8388608;
                        } else {
                            i37 = 4194304;
                        }
                        i28 |= i37;
                    }
                    if ((i14 & 100663296) == 0) {
                        if (c6994qI.O(x10)) {
                            i47 = 67108864;
                        } else {
                            i47 = 33554432;
                        }
                        i28 |= i47;
                    }
                    if ((i19 & 306783379) == 306783378) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    if (c6994qI.s(i19 & 1, z11)) {
                        c6994qI.z0();
                        i41 = i13 & 1;
                        c0912a = InterfaceC6988n.a.f86081a;
                        if (i41 != 0) {
                            if (i48 != 0) {
                                iVar4 = i.a.f14365a;
                            } else {
                                iVar4 = iVar2;
                            }
                            if (i17 != 0) {
                                j14 = C2558y.f23311i;
                            }
                            j19 = O1.p.f14409c;
                            if (i20 != 0) {
                                hVar2 = null;
                            }
                            if (i24 != 0) {
                                i25 = 1;
                            }
                            if (i29 != 0) {
                                i30 = Log.LOG_LEVEL_OFF;
                            }
                            if (i32 != 0) {
                                i42 = 1;
                            } else {
                                i42 = i12;
                            }
                            if (i34 != 0) {
                                map3 = y.f36259a;
                            } else {
                                map3 = map;
                            }
                            if (i36 != 0) {
                                objA = c6994qI.A();
                                if (objA == c0912a) {
                                    objA = new E(8);
                                    c6994qI.t(objA);
                                }
                                lVar3 = (l) objA;
                            } else {
                                lVar3 = lVar;
                            }
                            lVar4 = lVar3;
                            hVar4 = hVar2;
                            i43 = i30;
                            j20 = j19;
                            i44 = i42;
                            map4 = map3;
                            z13 = true;
                            i45 = i25;
                            j21 = j20;
                        } else {
                            if (i48 != 0) {
                                iVar4 = i.a.f14365a;
                            } else {
                                iVar4 = iVar2;
                            }
                            if (i17 != 0) {
                                j14 = C2558y.f23311i;
                            }
                            j19 = O1.p.f14409c;
                            if (i20 != 0) {
                                hVar2 = null;
                            }
                            if (i24 != 0) {
                                i25 = 1;
                            }
                            if (i29 != 0) {
                                i30 = Log.LOG_LEVEL_OFF;
                            }
                            if (i32 != 0) {
                                i42 = 1;
                            } else {
                                i42 = i12;
                            }
                            if (i34 != 0) {
                                map3 = y.f36259a;
                            } else {
                                map3 = map;
                            }
                            if (i36 != 0) {
                                objA = c6994qI.A();
                                if (objA == c0912a) {
                                    objA = new E(8);
                                    c6994qI.t(objA);
                                }
                                lVar3 = (l) objA;
                            } else {
                                lVar3 = lVar;
                            }
                            lVar4 = lVar3;
                            hVar4 = hVar2;
                            i43 = i30;
                            j20 = j19;
                            i44 = i42;
                            map4 = map3;
                            z13 = true;
                            i45 = i25;
                            j21 = j20;
                        }
                        c6994qI.Z();
                        i iVar6 = iVar4;
                        c6994qI.P(1676919644);
                        if (j14 != 16) {
                            i19 = i19;
                            j20 = j20;
                            jB = j14;
                            z14 = false;
                        } else {
                            c6994qI.P(1676920417);
                            jB = x10.b();
                            if (jB != 16) {
                                jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                            }
                            z14 = false;
                            c6994qI.Y(false);
                        }
                        c6994qI.Y(z14);
                        j22 = ((C6464o0) c6994qI.y(C6478q0.f79637a)).f79511a;
                        zF = c6994qI.f(j22);
                        objA2 = c6994qI.A();
                        if (zF) {
                            objA2 = new p507z1.S(new L(j22, 0L, (D1.p) null, (n) null, (D1.o) null, (f) null, (String) null, 0L, (a) null, (K1.l) null, (c) null, 0L, K1.i.f9876c, (e0) null, 61438), 14);
                            c6994qI.t(objA2);
                        } else {
                            objA2 = new p507z1.S(new L(j22, 0L, (D1.p) null, (n) null, (D1.o) null, (f) null, (String) null, 0L, (a) null, (K1.l) null, (c) null, 0L, K1.i.f9876c, (e0) null, 61438), 14);
                            c6994qI.t(objA2);
                        }
                        s10 = (p507z1.S) objA2;
                        zO = ((i19 & 14) == 4) | c6994qI.O(s10);
                        objA3 = c6994qI.A();
                        if (zO) {
                            objA3 = c7015c.c(new E0(s10, 11));
                            c6994qI.t(objA3);
                        } else {
                            objA3 = c7015c.c(new E0(s10, 11));
                            c6994qI.t(objA3);
                        }
                        C7015c c7015c3 = (C7015c) objA3;
                        if (hVar4 != null) {
                            i46 = hVar4.f9874a;
                        } else {
                            i46 = 0;
                        }
                        long j25 = j21;
                        long j26 = j20;
                        int i410 = i28 << 6;
                        int i53 = i45;
                        boolean z16 = z13;
                        int i54 = i43;
                        int i55 = i44;
                        Map map6 = map4;
                        l lVar6 = lVar4;
                        S.a(c7015c3, iVar6, X.e(x10, jB, j19, null, null, null, j20, null, i46, j25, 16609104), lVar6, i53, z16, i54, i55, map6, c6994qI, (i19 & 112) | ((i28 >> 12) & 7168) | (i410 & 57344) | (i410 & 458752) | (i410 & 3670016) | (i410 & 29360128) | (i410 & 234881024), 14 & (i19 >> 9));
                        iVar3 = iVar6;
                        c6994q = c6994qI;
                        lVar2 = lVar6;
                        i38 = i55;
                        map2 = map6;
                        i39 = i53;
                        j17 = j19;
                        hVar3 = hVar4;
                        j15 = j14;
                        z12 = z16;
                        i40 = i54;
                        j18 = j26;
                        j16 = j25;
                    } else {
                        c6994q = c6994qI;
                        c6994q.I();
                        i38 = i12;
                        map2 = map;
                        lVar2 = lVar;
                        iVar3 = iVar2;
                        i39 = i25;
                        j15 = j14;
                        j16 = j13;
                        z12 = z10;
                        hVar3 = hVar2;
                        i40 = i30;
                        j17 = j11;
                        j18 = j12;
                    }
                    s0A0 = c6994q.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p() { // from class: w0.P5
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = o.m(i13 | 1);
                                int iM2 = o.m(i14);
                                X x11 = x10;
                                int i56 = i15;
                                S5.c(c7015c, iVar3, j15, j17, j18, hVar3, j16, i39, z12, i40, i38, map2, lVar2, x11, (InterfaceC6988n) obj, iM, iM2, i56);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i28 = i26 | 27648;
                i30 = i11;
                i32 = i15 & 32768;
                if (i32 != 0) {
                    if ((i14 & 196608) == 0) {
                        if (c6994qI.e(i12)) {
                            i33 = 131072;
                        } else {
                            i33 = 65536;
                        }
                        i28 |= i33;
                    }
                    i34 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    if (i34 != 0) {
                        i28 |= 1572864;
                    } else if ((i14 & 1572864) == 0) {
                        if (c6994qI.C(map)) {
                            i35 = 1048576;
                        } else {
                            i35 = 524288;
                        }
                        i28 |= i35;
                    }
                    i36 = i15 & 131072;
                    if (i36 != 0) {
                        i28 |= 12582912;
                    } else if ((i14 & 12582912) == 0) {
                        if (c6994qI.C(lVar)) {
                            i37 = 8388608;
                        } else {
                            i37 = 4194304;
                        }
                        i28 |= i37;
                    }
                    if ((i14 & 100663296) == 0) {
                        if (c6994qI.O(x10)) {
                            i47 = 67108864;
                        } else {
                            i47 = 33554432;
                        }
                        i28 |= i47;
                    }
                    if ((i19 & 306783379) == 306783378) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    if (c6994qI.s(i19 & 1, z11)) {
                        c6994qI.z0();
                        i41 = i13 & 1;
                        c0912a = InterfaceC6988n.a.f86081a;
                        if (i41 != 0) {
                            if (i48 != 0) {
                                iVar4 = i.a.f14365a;
                            } else {
                                iVar4 = iVar2;
                            }
                            if (i17 != 0) {
                                j14 = C2558y.f23311i;
                            }
                            j19 = O1.p.f14409c;
                            if (i20 != 0) {
                                hVar2 = null;
                            }
                            if (i24 != 0) {
                                i25 = 1;
                            }
                            if (i29 != 0) {
                                i30 = Log.LOG_LEVEL_OFF;
                            }
                            if (i32 != 0) {
                                i42 = 1;
                            } else {
                                i42 = i12;
                            }
                            if (i34 != 0) {
                                map3 = y.f36259a;
                            } else {
                                map3 = map;
                            }
                            if (i36 != 0) {
                                objA = c6994qI.A();
                                if (objA == c0912a) {
                                    objA = new E(8);
                                    c6994qI.t(objA);
                                }
                                lVar3 = (l) objA;
                            } else {
                                lVar3 = lVar;
                            }
                            lVar4 = lVar3;
                            hVar4 = hVar2;
                            i43 = i30;
                            j20 = j19;
                            i44 = i42;
                            map4 = map3;
                            z13 = true;
                            i45 = i25;
                            j21 = j20;
                        } else {
                            if (i48 != 0) {
                                iVar4 = i.a.f14365a;
                            } else {
                                iVar4 = iVar2;
                            }
                            if (i17 != 0) {
                                j14 = C2558y.f23311i;
                            }
                            j19 = O1.p.f14409c;
                            if (i20 != 0) {
                                hVar2 = null;
                            }
                            if (i24 != 0) {
                                i25 = 1;
                            }
                            if (i29 != 0) {
                                i30 = Log.LOG_LEVEL_OFF;
                            }
                            if (i32 != 0) {
                                i42 = 1;
                            } else {
                                i42 = i12;
                            }
                            if (i34 != 0) {
                                map3 = y.f36259a;
                            } else {
                                map3 = map;
                            }
                            if (i36 != 0) {
                                objA = c6994qI.A();
                                if (objA == c0912a) {
                                    objA = new E(8);
                                    c6994qI.t(objA);
                                }
                                lVar3 = (l) objA;
                            } else {
                                lVar3 = lVar;
                            }
                            lVar4 = lVar3;
                            hVar4 = hVar2;
                            i43 = i30;
                            j20 = j19;
                            i44 = i42;
                            map4 = map3;
                            z13 = true;
                            i45 = i25;
                            j21 = j20;
                        }
                        c6994qI.Z();
                        i iVar7 = iVar4;
                        c6994qI.P(1676919644);
                        if (j14 != 16) {
                            i19 = i19;
                            j20 = j20;
                            jB = j14;
                            z14 = false;
                        } else {
                            c6994qI.P(1676920417);
                            jB = x10.b();
                            if (jB != 16) {
                                jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                            }
                            z14 = false;
                            c6994qI.Y(false);
                        }
                        c6994qI.Y(z14);
                        j22 = ((C6464o0) c6994qI.y(C6478q0.f79637a)).f79511a;
                        zF = c6994qI.f(j22);
                        objA2 = c6994qI.A();
                        if (zF) {
                            objA2 = new p507z1.S(new L(j22, 0L, (D1.p) null, (n) null, (D1.o) null, (f) null, (String) null, 0L, (a) null, (K1.l) null, (c) null, 0L, K1.i.f9876c, (e0) null, 61438), 14);
                            c6994qI.t(objA2);
                        } else {
                            objA2 = new p507z1.S(new L(j22, 0L, (D1.p) null, (n) null, (D1.o) null, (f) null, (String) null, 0L, (a) null, (K1.l) null, (c) null, 0L, K1.i.f9876c, (e0) null, 61438), 14);
                            c6994qI.t(objA2);
                        }
                        s10 = (p507z1.S) objA2;
                        zO = ((i19 & 14) == 4) | c6994qI.O(s10);
                        objA3 = c6994qI.A();
                        if (zO) {
                            objA3 = c7015c.c(new E0(s10, 11));
                            c6994qI.t(objA3);
                        } else {
                            objA3 = c7015c.c(new E0(s10, 11));
                            c6994qI.t(objA3);
                        }
                        C7015c c7015c4 = (C7015c) objA3;
                        if (hVar4 != null) {
                            i46 = hVar4.f9874a;
                        } else {
                            i46 = 0;
                        }
                        long j27 = j21;
                        long j28 = j20;
                        int i411 = i28 << 6;
                        int i56 = i45;
                        boolean z17 = z13;
                        int i57 = i43;
                        int i58 = i44;
                        Map map7 = map4;
                        l lVar7 = lVar4;
                        S.a(c7015c4, iVar7, X.e(x10, jB, j19, null, null, null, j20, null, i46, j27, 16609104), lVar7, i56, z17, i57, i58, map7, c6994qI, (i19 & 112) | ((i28 >> 12) & 7168) | (i411 & 57344) | (i411 & 458752) | (i411 & 3670016) | (i411 & 29360128) | (i411 & 234881024), 14 & (i19 >> 9));
                        iVar3 = iVar7;
                        c6994q = c6994qI;
                        lVar2 = lVar7;
                        i38 = i58;
                        map2 = map7;
                        i39 = i56;
                        j17 = j19;
                        hVar3 = hVar4;
                        j15 = j14;
                        z12 = z17;
                        i40 = i57;
                        j18 = j28;
                        j16 = j27;
                    } else {
                        c6994q = c6994qI;
                        c6994q.I();
                        i38 = i12;
                        map2 = map;
                        lVar2 = lVar;
                        iVar3 = iVar2;
                        i39 = i25;
                        j15 = j14;
                        j16 = j13;
                        z12 = z10;
                        hVar3 = hVar2;
                        i40 = i30;
                        j17 = j11;
                        j18 = j12;
                    }
                    s0A0 = c6994q.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p() { // from class: w0.P5
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = o.m(i13 | 1);
                                int iM2 = o.m(i14);
                                X x11 = x10;
                                int i59 = i15;
                                S5.c(c7015c, iVar3, j15, j17, j18, hVar3, j16, i39, z12, i40, i38, map2, lVar2, x11, (InterfaceC6988n) obj, iM, iM2, i59);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i28 |= 196608;
                i34 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
                if (i34 != 0) {
                    i28 |= 1572864;
                } else if ((i14 & 1572864) == 0) {
                    if (c6994qI.C(map)) {
                        i35 = 1048576;
                    } else {
                        i35 = 524288;
                    }
                    i28 |= i35;
                }
                i36 = i15 & 131072;
                if (i36 != 0) {
                    i28 |= 12582912;
                } else if ((i14 & 12582912) == 0) {
                    if (c6994qI.C(lVar)) {
                        i37 = 8388608;
                    } else {
                        i37 = 4194304;
                    }
                    i28 |= i37;
                }
                if ((i14 & 100663296) == 0) {
                    if (c6994qI.O(x10)) {
                        i47 = 67108864;
                    } else {
                        i47 = 33554432;
                    }
                    i28 |= i47;
                }
                if ((i19 & 306783379) == 306783378) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                if (c6994qI.s(i19 & 1, z11)) {
                    c6994qI.z0();
                    i41 = i13 & 1;
                    c0912a = InterfaceC6988n.a.f86081a;
                    if (i41 != 0) {
                        if (i48 != 0) {
                            iVar4 = i.a.f14365a;
                        } else {
                            iVar4 = iVar2;
                        }
                        if (i17 != 0) {
                            j14 = C2558y.f23311i;
                        }
                        j19 = O1.p.f14409c;
                        if (i20 != 0) {
                            hVar2 = null;
                        }
                        if (i24 != 0) {
                            i25 = 1;
                        }
                        if (i29 != 0) {
                            i30 = Log.LOG_LEVEL_OFF;
                        }
                        if (i32 != 0) {
                            i42 = 1;
                        } else {
                            i42 = i12;
                        }
                        if (i34 != 0) {
                            map3 = y.f36259a;
                        } else {
                            map3 = map;
                        }
                        if (i36 != 0) {
                            objA = c6994qI.A();
                            if (objA == c0912a) {
                                objA = new E(8);
                                c6994qI.t(objA);
                            }
                            lVar3 = (l) objA;
                        } else {
                            lVar3 = lVar;
                        }
                        lVar4 = lVar3;
                        hVar4 = hVar2;
                        i43 = i30;
                        j20 = j19;
                        i44 = i42;
                        map4 = map3;
                        z13 = true;
                        i45 = i25;
                        j21 = j20;
                    } else {
                        if (i48 != 0) {
                            iVar4 = i.a.f14365a;
                        } else {
                            iVar4 = iVar2;
                        }
                        if (i17 != 0) {
                            j14 = C2558y.f23311i;
                        }
                        j19 = O1.p.f14409c;
                        if (i20 != 0) {
                            hVar2 = null;
                        }
                        if (i24 != 0) {
                            i25 = 1;
                        }
                        if (i29 != 0) {
                            i30 = Log.LOG_LEVEL_OFF;
                        }
                        if (i32 != 0) {
                            i42 = 1;
                        } else {
                            i42 = i12;
                        }
                        if (i34 != 0) {
                            map3 = y.f36259a;
                        } else {
                            map3 = map;
                        }
                        if (i36 != 0) {
                            objA = c6994qI.A();
                            if (objA == c0912a) {
                                objA = new E(8);
                                c6994qI.t(objA);
                            }
                            lVar3 = (l) objA;
                        } else {
                            lVar3 = lVar;
                        }
                        lVar4 = lVar3;
                        hVar4 = hVar2;
                        i43 = i30;
                        j20 = j19;
                        i44 = i42;
                        map4 = map3;
                        z13 = true;
                        i45 = i25;
                        j21 = j20;
                    }
                    c6994qI.Z();
                    i iVar8 = iVar4;
                    c6994qI.P(1676919644);
                    if (j14 != 16) {
                        i19 = i19;
                        j20 = j20;
                        jB = j14;
                        z14 = false;
                    } else {
                        c6994qI.P(1676920417);
                        jB = x10.b();
                        if (jB != 16) {
                            jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                        }
                        z14 = false;
                        c6994qI.Y(false);
                    }
                    c6994qI.Y(z14);
                    j22 = ((C6464o0) c6994qI.y(C6478q0.f79637a)).f79511a;
                    zF = c6994qI.f(j22);
                    objA2 = c6994qI.A();
                    if (zF) {
                        objA2 = new p507z1.S(new L(j22, 0L, (D1.p) null, (n) null, (D1.o) null, (f) null, (String) null, 0L, (a) null, (K1.l) null, (c) null, 0L, K1.i.f9876c, (e0) null, 61438), 14);
                        c6994qI.t(objA2);
                    } else {
                        objA2 = new p507z1.S(new L(j22, 0L, (D1.p) null, (n) null, (D1.o) null, (f) null, (String) null, 0L, (a) null, (K1.l) null, (c) null, 0L, K1.i.f9876c, (e0) null, 61438), 14);
                        c6994qI.t(objA2);
                    }
                    s10 = (p507z1.S) objA2;
                    zO = ((i19 & 14) == 4) | c6994qI.O(s10);
                    objA3 = c6994qI.A();
                    if (zO) {
                        objA3 = c7015c.c(new E0(s10, 11));
                        c6994qI.t(objA3);
                    } else {
                        objA3 = c7015c.c(new E0(s10, 11));
                        c6994qI.t(objA3);
                    }
                    C7015c c7015c5 = (C7015c) objA3;
                    if (hVar4 != null) {
                        i46 = hVar4.f9874a;
                    } else {
                        i46 = 0;
                    }
                    long j29 = j21;
                    long j210 = j20;
                    int i412 = i28 << 6;
                    int i59 = i45;
                    boolean z18 = z13;
                    int i510 = i43;
                    int i511 = i44;
                    Map map8 = map4;
                    l lVar8 = lVar4;
                    S.a(c7015c5, iVar8, X.e(x10, jB, j19, null, null, null, j20, null, i46, j29, 16609104), lVar8, i59, z18, i510, i511, map8, c6994qI, (i19 & 112) | ((i28 >> 12) & 7168) | (i412 & 57344) | (i412 & 458752) | (i412 & 3670016) | (i412 & 29360128) | (i412 & 234881024), 14 & (i19 >> 9));
                    iVar3 = iVar8;
                    c6994q = c6994qI;
                    lVar2 = lVar8;
                    i38 = i511;
                    map2 = map8;
                    i39 = i59;
                    j17 = j19;
                    hVar3 = hVar4;
                    j15 = j14;
                    z12 = z18;
                    i40 = i510;
                    j18 = j210;
                    j16 = j29;
                } else {
                    c6994q = c6994qI;
                    c6994q.I();
                    i38 = i12;
                    map2 = map;
                    lVar2 = lVar;
                    iVar3 = iVar2;
                    i39 = i25;
                    j15 = j14;
                    j16 = j13;
                    z12 = z10;
                    hVar3 = hVar2;
                    i40 = i30;
                    j17 = j11;
                    j18 = j12;
                }
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: w0.P5
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(i13 | 1);
                            int iM2 = o.m(i14);
                            X x11 = x10;
                            int i512 = i15;
                            S5.c(c7015c, iVar3, j15, j17, j18, hVar3, j16, i39, z12, i40, i38, map2, lVar2, x11, (InterfaceC6988n) obj, iM, iM2, i512);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i16 |= BR.showDescription;
            j14 = j10;
            i19 = i16 | 920349696;
            i20 = i15 & 1024;
            if (i20 != 0) {
                i21 = i14 | 6;
                hVar2 = hVar;
            } else {
                hVar2 = hVar;
                if ((i14 & 6) == 0) {
                    if (c6994qI.O(hVar2)) {
                        i22 = 4;
                    } else {
                        i22 = 2;
                    }
                    i21 = i14 | i22;
                } else {
                    i21 = i14;
                }
            }
            i23 = i21 | 48;
            i24 = i15 & 4096;
            if (i24 != 0) {
                i26 = i21 | BR.textColorOverride;
                i25 = i10;
            } else {
                if ((i14 & BR.showDescription) == 0) {
                    i25 = i10;
                    if (c6994qI.e(i25)) {
                        i27 = 256;
                    } else {
                        i27 = 128;
                    }
                    i23 |= i27;
                } else {
                    i25 = i10;
                }
                i26 = i23;
            }
            i28 = i26 | 3072;
            i29 = i15 & C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            if (i29 != 0) {
                if ((i14 & 24576) == 0) {
                    i30 = i11;
                    if (c6994qI.e(i30)) {
                        i31 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i31 = C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i28 |= i31;
                }
                i32 = i15 & 32768;
                if (i32 != 0) {
                    if ((i14 & 196608) == 0) {
                        if (c6994qI.e(i12)) {
                            i33 = 131072;
                        } else {
                            i33 = 65536;
                        }
                        i28 |= i33;
                    }
                    i34 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    if (i34 != 0) {
                        i28 |= 1572864;
                    } else if ((i14 & 1572864) == 0) {
                        if (c6994qI.C(map)) {
                            i35 = 1048576;
                        } else {
                            i35 = 524288;
                        }
                        i28 |= i35;
                    }
                    i36 = i15 & 131072;
                    if (i36 != 0) {
                        i28 |= 12582912;
                    } else if ((i14 & 12582912) == 0) {
                        if (c6994qI.C(lVar)) {
                            i37 = 8388608;
                        } else {
                            i37 = 4194304;
                        }
                        i28 |= i37;
                    }
                    if ((i14 & 100663296) == 0) {
                        if (c6994qI.O(x10)) {
                            i47 = 67108864;
                        } else {
                            i47 = 33554432;
                        }
                        i28 |= i47;
                    }
                    if ((i19 & 306783379) == 306783378) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    if (c6994qI.s(i19 & 1, z11)) {
                        c6994qI.z0();
                        i41 = i13 & 1;
                        c0912a = InterfaceC6988n.a.f86081a;
                        if (i41 != 0) {
                            if (i48 != 0) {
                                iVar4 = i.a.f14365a;
                            } else {
                                iVar4 = iVar2;
                            }
                            if (i17 != 0) {
                                j14 = C2558y.f23311i;
                            }
                            j19 = O1.p.f14409c;
                            if (i20 != 0) {
                                hVar2 = null;
                            }
                            if (i24 != 0) {
                                i25 = 1;
                            }
                            if (i29 != 0) {
                                i30 = Log.LOG_LEVEL_OFF;
                            }
                            if (i32 != 0) {
                                i42 = 1;
                            } else {
                                i42 = i12;
                            }
                            if (i34 != 0) {
                                map3 = y.f36259a;
                            } else {
                                map3 = map;
                            }
                            if (i36 != 0) {
                                objA = c6994qI.A();
                                if (objA == c0912a) {
                                    objA = new E(8);
                                    c6994qI.t(objA);
                                }
                                lVar3 = (l) objA;
                            } else {
                                lVar3 = lVar;
                            }
                            lVar4 = lVar3;
                            hVar4 = hVar2;
                            i43 = i30;
                            j20 = j19;
                            i44 = i42;
                            map4 = map3;
                            z13 = true;
                            i45 = i25;
                            j21 = j20;
                        } else {
                            if (i48 != 0) {
                                iVar4 = i.a.f14365a;
                            } else {
                                iVar4 = iVar2;
                            }
                            if (i17 != 0) {
                                j14 = C2558y.f23311i;
                            }
                            j19 = O1.p.f14409c;
                            if (i20 != 0) {
                                hVar2 = null;
                            }
                            if (i24 != 0) {
                                i25 = 1;
                            }
                            if (i29 != 0) {
                                i30 = Log.LOG_LEVEL_OFF;
                            }
                            if (i32 != 0) {
                                i42 = 1;
                            } else {
                                i42 = i12;
                            }
                            if (i34 != 0) {
                                map3 = y.f36259a;
                            } else {
                                map3 = map;
                            }
                            if (i36 != 0) {
                                objA = c6994qI.A();
                                if (objA == c0912a) {
                                    objA = new E(8);
                                    c6994qI.t(objA);
                                }
                                lVar3 = (l) objA;
                            } else {
                                lVar3 = lVar;
                            }
                            lVar4 = lVar3;
                            hVar4 = hVar2;
                            i43 = i30;
                            j20 = j19;
                            i44 = i42;
                            map4 = map3;
                            z13 = true;
                            i45 = i25;
                            j21 = j20;
                        }
                        c6994qI.Z();
                        i iVar9 = iVar4;
                        c6994qI.P(1676919644);
                        if (j14 != 16) {
                            i19 = i19;
                            j20 = j20;
                            jB = j14;
                            z14 = false;
                        } else {
                            c6994qI.P(1676920417);
                            jB = x10.b();
                            if (jB != 16) {
                                jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                            }
                            z14 = false;
                            c6994qI.Y(false);
                        }
                        c6994qI.Y(z14);
                        j22 = ((C6464o0) c6994qI.y(C6478q0.f79637a)).f79511a;
                        zF = c6994qI.f(j22);
                        objA2 = c6994qI.A();
                        if (zF) {
                            objA2 = new p507z1.S(new L(j22, 0L, (D1.p) null, (n) null, (D1.o) null, (f) null, (String) null, 0L, (a) null, (K1.l) null, (c) null, 0L, K1.i.f9876c, (e0) null, 61438), 14);
                            c6994qI.t(objA2);
                        } else {
                            objA2 = new p507z1.S(new L(j22, 0L, (D1.p) null, (n) null, (D1.o) null, (f) null, (String) null, 0L, (a) null, (K1.l) null, (c) null, 0L, K1.i.f9876c, (e0) null, 61438), 14);
                            c6994qI.t(objA2);
                        }
                        s10 = (p507z1.S) objA2;
                        zO = ((i19 & 14) == 4) | c6994qI.O(s10);
                        objA3 = c6994qI.A();
                        if (zO) {
                            objA3 = c7015c.c(new E0(s10, 11));
                            c6994qI.t(objA3);
                        } else {
                            objA3 = c7015c.c(new E0(s10, 11));
                            c6994qI.t(objA3);
                        }
                        C7015c c7015c6 = (C7015c) objA3;
                        if (hVar4 != null) {
                            i46 = hVar4.f9874a;
                        } else {
                            i46 = 0;
                        }
                        long j211 = j21;
                        long j212 = j20;
                        int i413 = i28 << 6;
                        int i512 = i45;
                        boolean z19 = z13;
                        int i513 = i43;
                        int i514 = i44;
                        Map map9 = map4;
                        l lVar9 = lVar4;
                        S.a(c7015c6, iVar9, X.e(x10, jB, j19, null, null, null, j20, null, i46, j211, 16609104), lVar9, i512, z19, i513, i514, map9, c6994qI, (i19 & 112) | ((i28 >> 12) & 7168) | (i413 & 57344) | (i413 & 458752) | (i413 & 3670016) | (i413 & 29360128) | (i413 & 234881024), 14 & (i19 >> 9));
                        iVar3 = iVar9;
                        c6994q = c6994qI;
                        lVar2 = lVar9;
                        i38 = i514;
                        map2 = map9;
                        i39 = i512;
                        j17 = j19;
                        hVar3 = hVar4;
                        j15 = j14;
                        z12 = z19;
                        i40 = i513;
                        j18 = j212;
                        j16 = j211;
                    } else {
                        c6994q = c6994qI;
                        c6994q.I();
                        i38 = i12;
                        map2 = map;
                        lVar2 = lVar;
                        iVar3 = iVar2;
                        i39 = i25;
                        j15 = j14;
                        j16 = j13;
                        z12 = z10;
                        hVar3 = hVar2;
                        i40 = i30;
                        j17 = j11;
                        j18 = j12;
                    }
                    s0A0 = c6994q.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p() { // from class: w0.P5
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = o.m(i13 | 1);
                                int iM2 = o.m(i14);
                                X x11 = x10;
                                int i515 = i15;
                                S5.c(c7015c, iVar3, j15, j17, j18, hVar3, j16, i39, z12, i40, i38, map2, lVar2, x11, (InterfaceC6988n) obj, iM, iM2, i515);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i28 |= 196608;
                i34 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
                if (i34 != 0) {
                    i28 |= 1572864;
                } else if ((i14 & 1572864) == 0) {
                    if (c6994qI.C(map)) {
                        i35 = 1048576;
                    } else {
                        i35 = 524288;
                    }
                    i28 |= i35;
                }
                i36 = i15 & 131072;
                if (i36 != 0) {
                    i28 |= 12582912;
                } else if ((i14 & 12582912) == 0) {
                    if (c6994qI.C(lVar)) {
                        i37 = 8388608;
                    } else {
                        i37 = 4194304;
                    }
                    i28 |= i37;
                }
                if ((i14 & 100663296) == 0) {
                    if (c6994qI.O(x10)) {
                        i47 = 67108864;
                    } else {
                        i47 = 33554432;
                    }
                    i28 |= i47;
                }
                if ((i19 & 306783379) == 306783378) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                if (c6994qI.s(i19 & 1, z11)) {
                    c6994qI.z0();
                    i41 = i13 & 1;
                    c0912a = InterfaceC6988n.a.f86081a;
                    if (i41 != 0) {
                        if (i48 != 0) {
                            iVar4 = i.a.f14365a;
                        } else {
                            iVar4 = iVar2;
                        }
                        if (i17 != 0) {
                            j14 = C2558y.f23311i;
                        }
                        j19 = O1.p.f14409c;
                        if (i20 != 0) {
                            hVar2 = null;
                        }
                        if (i24 != 0) {
                            i25 = 1;
                        }
                        if (i29 != 0) {
                            i30 = Log.LOG_LEVEL_OFF;
                        }
                        if (i32 != 0) {
                            i42 = 1;
                        } else {
                            i42 = i12;
                        }
                        if (i34 != 0) {
                            map3 = y.f36259a;
                        } else {
                            map3 = map;
                        }
                        if (i36 != 0) {
                            objA = c6994qI.A();
                            if (objA == c0912a) {
                                objA = new E(8);
                                c6994qI.t(objA);
                            }
                            lVar3 = (l) objA;
                        } else {
                            lVar3 = lVar;
                        }
                        lVar4 = lVar3;
                        hVar4 = hVar2;
                        i43 = i30;
                        j20 = j19;
                        i44 = i42;
                        map4 = map3;
                        z13 = true;
                        i45 = i25;
                        j21 = j20;
                    } else {
                        if (i48 != 0) {
                            iVar4 = i.a.f14365a;
                        } else {
                            iVar4 = iVar2;
                        }
                        if (i17 != 0) {
                            j14 = C2558y.f23311i;
                        }
                        j19 = O1.p.f14409c;
                        if (i20 != 0) {
                            hVar2 = null;
                        }
                        if (i24 != 0) {
                            i25 = 1;
                        }
                        if (i29 != 0) {
                            i30 = Log.LOG_LEVEL_OFF;
                        }
                        if (i32 != 0) {
                            i42 = 1;
                        } else {
                            i42 = i12;
                        }
                        if (i34 != 0) {
                            map3 = y.f36259a;
                        } else {
                            map3 = map;
                        }
                        if (i36 != 0) {
                            objA = c6994qI.A();
                            if (objA == c0912a) {
                                objA = new E(8);
                                c6994qI.t(objA);
                            }
                            lVar3 = (l) objA;
                        } else {
                            lVar3 = lVar;
                        }
                        lVar4 = lVar3;
                        hVar4 = hVar2;
                        i43 = i30;
                        j20 = j19;
                        i44 = i42;
                        map4 = map3;
                        z13 = true;
                        i45 = i25;
                        j21 = j20;
                    }
                    c6994qI.Z();
                    i iVar10 = iVar4;
                    c6994qI.P(1676919644);
                    if (j14 != 16) {
                        i19 = i19;
                        j20 = j20;
                        jB = j14;
                        z14 = false;
                    } else {
                        c6994qI.P(1676920417);
                        jB = x10.b();
                        if (jB != 16) {
                            jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                        }
                        z14 = false;
                        c6994qI.Y(false);
                    }
                    c6994qI.Y(z14);
                    j22 = ((C6464o0) c6994qI.y(C6478q0.f79637a)).f79511a;
                    zF = c6994qI.f(j22);
                    objA2 = c6994qI.A();
                    if (zF) {
                        objA2 = new p507z1.S(new L(j22, 0L, (D1.p) null, (n) null, (D1.o) null, (f) null, (String) null, 0L, (a) null, (K1.l) null, (c) null, 0L, K1.i.f9876c, (e0) null, 61438), 14);
                        c6994qI.t(objA2);
                    } else {
                        objA2 = new p507z1.S(new L(j22, 0L, (D1.p) null, (n) null, (D1.o) null, (f) null, (String) null, 0L, (a) null, (K1.l) null, (c) null, 0L, K1.i.f9876c, (e0) null, 61438), 14);
                        c6994qI.t(objA2);
                    }
                    s10 = (p507z1.S) objA2;
                    zO = ((i19 & 14) == 4) | c6994qI.O(s10);
                    objA3 = c6994qI.A();
                    if (zO) {
                        objA3 = c7015c.c(new E0(s10, 11));
                        c6994qI.t(objA3);
                    } else {
                        objA3 = c7015c.c(new E0(s10, 11));
                        c6994qI.t(objA3);
                    }
                    C7015c c7015c7 = (C7015c) objA3;
                    if (hVar4 != null) {
                        i46 = hVar4.f9874a;
                    } else {
                        i46 = 0;
                    }
                    long j213 = j21;
                    long j214 = j20;
                    int i414 = i28 << 6;
                    int i515 = i45;
                    boolean z110 = z13;
                    int i516 = i43;
                    int i517 = i44;
                    Map map10 = map4;
                    l lVar10 = lVar4;
                    S.a(c7015c7, iVar10, X.e(x10, jB, j19, null, null, null, j20, null, i46, j213, 16609104), lVar10, i515, z110, i516, i517, map10, c6994qI, (i19 & 112) | ((i28 >> 12) & 7168) | (i414 & 57344) | (i414 & 458752) | (i414 & 3670016) | (i414 & 29360128) | (i414 & 234881024), 14 & (i19 >> 9));
                    iVar3 = iVar10;
                    c6994q = c6994qI;
                    lVar2 = lVar10;
                    i38 = i517;
                    map2 = map10;
                    i39 = i515;
                    j17 = j19;
                    hVar3 = hVar4;
                    j15 = j14;
                    z12 = z110;
                    i40 = i516;
                    j18 = j214;
                    j16 = j213;
                } else {
                    c6994q = c6994qI;
                    c6994q.I();
                    i38 = i12;
                    map2 = map;
                    lVar2 = lVar;
                    iVar3 = iVar2;
                    i39 = i25;
                    j15 = j14;
                    j16 = j13;
                    z12 = z10;
                    hVar3 = hVar2;
                    i40 = i30;
                    j17 = j11;
                    j18 = j12;
                }
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: w0.P5
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(i13 | 1);
                            int iM2 = o.m(i14);
                            X x11 = x10;
                            int i518 = i15;
                            S5.c(c7015c, iVar3, j15, j17, j18, hVar3, j16, i39, z12, i40, i38, map2, lVar2, x11, (InterfaceC6988n) obj, iM, iM2, i518);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i28 = i26 | 27648;
            i30 = i11;
            i32 = i15 & 32768;
            if (i32 != 0) {
                if ((i14 & 196608) == 0) {
                    if (c6994qI.e(i12)) {
                        i33 = 131072;
                    } else {
                        i33 = 65536;
                    }
                    i28 |= i33;
                }
                i34 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
                if (i34 != 0) {
                    i28 |= 1572864;
                } else if ((i14 & 1572864) == 0) {
                    if (c6994qI.C(map)) {
                        i35 = 1048576;
                    } else {
                        i35 = 524288;
                    }
                    i28 |= i35;
                }
                i36 = i15 & 131072;
                if (i36 != 0) {
                    i28 |= 12582912;
                } else if ((i14 & 12582912) == 0) {
                    if (c6994qI.C(lVar)) {
                        i37 = 8388608;
                    } else {
                        i37 = 4194304;
                    }
                    i28 |= i37;
                }
                if ((i14 & 100663296) == 0) {
                    if (c6994qI.O(x10)) {
                        i47 = 67108864;
                    } else {
                        i47 = 33554432;
                    }
                    i28 |= i47;
                }
                if ((i19 & 306783379) == 306783378) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                if (c6994qI.s(i19 & 1, z11)) {
                    c6994qI.z0();
                    i41 = i13 & 1;
                    c0912a = InterfaceC6988n.a.f86081a;
                    if (i41 != 0) {
                        if (i48 != 0) {
                            iVar4 = i.a.f14365a;
                        } else {
                            iVar4 = iVar2;
                        }
                        if (i17 != 0) {
                            j14 = C2558y.f23311i;
                        }
                        j19 = O1.p.f14409c;
                        if (i20 != 0) {
                            hVar2 = null;
                        }
                        if (i24 != 0) {
                            i25 = 1;
                        }
                        if (i29 != 0) {
                            i30 = Log.LOG_LEVEL_OFF;
                        }
                        if (i32 != 0) {
                            i42 = 1;
                        } else {
                            i42 = i12;
                        }
                        if (i34 != 0) {
                            map3 = y.f36259a;
                        } else {
                            map3 = map;
                        }
                        if (i36 != 0) {
                            objA = c6994qI.A();
                            if (objA == c0912a) {
                                objA = new E(8);
                                c6994qI.t(objA);
                            }
                            lVar3 = (l) objA;
                        } else {
                            lVar3 = lVar;
                        }
                        lVar4 = lVar3;
                        hVar4 = hVar2;
                        i43 = i30;
                        j20 = j19;
                        i44 = i42;
                        map4 = map3;
                        z13 = true;
                        i45 = i25;
                        j21 = j20;
                    } else {
                        if (i48 != 0) {
                            iVar4 = i.a.f14365a;
                        } else {
                            iVar4 = iVar2;
                        }
                        if (i17 != 0) {
                            j14 = C2558y.f23311i;
                        }
                        j19 = O1.p.f14409c;
                        if (i20 != 0) {
                            hVar2 = null;
                        }
                        if (i24 != 0) {
                            i25 = 1;
                        }
                        if (i29 != 0) {
                            i30 = Log.LOG_LEVEL_OFF;
                        }
                        if (i32 != 0) {
                            i42 = 1;
                        } else {
                            i42 = i12;
                        }
                        if (i34 != 0) {
                            map3 = y.f36259a;
                        } else {
                            map3 = map;
                        }
                        if (i36 != 0) {
                            objA = c6994qI.A();
                            if (objA == c0912a) {
                                objA = new E(8);
                                c6994qI.t(objA);
                            }
                            lVar3 = (l) objA;
                        } else {
                            lVar3 = lVar;
                        }
                        lVar4 = lVar3;
                        hVar4 = hVar2;
                        i43 = i30;
                        j20 = j19;
                        i44 = i42;
                        map4 = map3;
                        z13 = true;
                        i45 = i25;
                        j21 = j20;
                    }
                    c6994qI.Z();
                    i iVar11 = iVar4;
                    c6994qI.P(1676919644);
                    if (j14 != 16) {
                        i19 = i19;
                        j20 = j20;
                        jB = j14;
                        z14 = false;
                    } else {
                        c6994qI.P(1676920417);
                        jB = x10.b();
                        if (jB != 16) {
                            jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                        }
                        z14 = false;
                        c6994qI.Y(false);
                    }
                    c6994qI.Y(z14);
                    j22 = ((C6464o0) c6994qI.y(C6478q0.f79637a)).f79511a;
                    zF = c6994qI.f(j22);
                    objA2 = c6994qI.A();
                    if (zF) {
                        objA2 = new p507z1.S(new L(j22, 0L, (D1.p) null, (n) null, (D1.o) null, (f) null, (String) null, 0L, (a) null, (K1.l) null, (c) null, 0L, K1.i.f9876c, (e0) null, 61438), 14);
                        c6994qI.t(objA2);
                    } else {
                        objA2 = new p507z1.S(new L(j22, 0L, (D1.p) null, (n) null, (D1.o) null, (f) null, (String) null, 0L, (a) null, (K1.l) null, (c) null, 0L, K1.i.f9876c, (e0) null, 61438), 14);
                        c6994qI.t(objA2);
                    }
                    s10 = (p507z1.S) objA2;
                    zO = ((i19 & 14) == 4) | c6994qI.O(s10);
                    objA3 = c6994qI.A();
                    if (zO) {
                        objA3 = c7015c.c(new E0(s10, 11));
                        c6994qI.t(objA3);
                    } else {
                        objA3 = c7015c.c(new E0(s10, 11));
                        c6994qI.t(objA3);
                    }
                    C7015c c7015c8 = (C7015c) objA3;
                    if (hVar4 != null) {
                        i46 = hVar4.f9874a;
                    } else {
                        i46 = 0;
                    }
                    long j215 = j21;
                    long j216 = j20;
                    int i415 = i28 << 6;
                    int i518 = i45;
                    boolean z111 = z13;
                    int i519 = i43;
                    int i5110 = i44;
                    Map map11 = map4;
                    l lVar11 = lVar4;
                    S.a(c7015c8, iVar11, X.e(x10, jB, j19, null, null, null, j20, null, i46, j215, 16609104), lVar11, i518, z111, i519, i5110, map11, c6994qI, (i19 & 112) | ((i28 >> 12) & 7168) | (i415 & 57344) | (i415 & 458752) | (i415 & 3670016) | (i415 & 29360128) | (i415 & 234881024), 14 & (i19 >> 9));
                    iVar3 = iVar11;
                    c6994q = c6994qI;
                    lVar2 = lVar11;
                    i38 = i5110;
                    map2 = map11;
                    i39 = i518;
                    j17 = j19;
                    hVar3 = hVar4;
                    j15 = j14;
                    z12 = z111;
                    i40 = i519;
                    j18 = j216;
                    j16 = j215;
                } else {
                    c6994q = c6994qI;
                    c6994q.I();
                    i38 = i12;
                    map2 = map;
                    lVar2 = lVar;
                    iVar3 = iVar2;
                    i39 = i25;
                    j15 = j14;
                    j16 = j13;
                    z12 = z10;
                    hVar3 = hVar2;
                    i40 = i30;
                    j17 = j11;
                    j18 = j12;
                }
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: w0.P5
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(i13 | 1);
                            int iM2 = o.m(i14);
                            X x11 = x10;
                            int i5111 = i15;
                            S5.c(c7015c, iVar3, j15, j17, j18, hVar3, j16, i39, z12, i40, i38, map2, lVar2, x11, (InterfaceC6988n) obj, iM, iM2, i5111);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i28 |= 196608;
            i34 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
            if (i34 != 0) {
                i28 |= 1572864;
            } else if ((i14 & 1572864) == 0) {
                if (c6994qI.C(map)) {
                    i35 = 1048576;
                } else {
                    i35 = 524288;
                }
                i28 |= i35;
            }
            i36 = i15 & 131072;
            if (i36 != 0) {
                i28 |= 12582912;
            } else if ((i14 & 12582912) == 0) {
                if (c6994qI.C(lVar)) {
                    i37 = 8388608;
                } else {
                    i37 = 4194304;
                }
                i28 |= i37;
            }
            if ((i14 & 100663296) == 0) {
                if (c6994qI.O(x10)) {
                    i47 = 67108864;
                } else {
                    i47 = 33554432;
                }
                i28 |= i47;
            }
            if ((i19 & 306783379) == 306783378) {
                z11 = true;
            } else {
                z11 = true;
            }
            if (c6994qI.s(i19 & 1, z11)) {
                c6994qI.z0();
                i41 = i13 & 1;
                c0912a = InterfaceC6988n.a.f86081a;
                if (i41 != 0) {
                    if (i48 != 0) {
                        iVar4 = i.a.f14365a;
                    } else {
                        iVar4 = iVar2;
                    }
                    if (i17 != 0) {
                        j14 = C2558y.f23311i;
                    }
                    j19 = O1.p.f14409c;
                    if (i20 != 0) {
                        hVar2 = null;
                    }
                    if (i24 != 0) {
                        i25 = 1;
                    }
                    if (i29 != 0) {
                        i30 = Log.LOG_LEVEL_OFF;
                    }
                    if (i32 != 0) {
                        i42 = 1;
                    } else {
                        i42 = i12;
                    }
                    if (i34 != 0) {
                        map3 = y.f36259a;
                    } else {
                        map3 = map;
                    }
                    if (i36 != 0) {
                        objA = c6994qI.A();
                        if (objA == c0912a) {
                            objA = new E(8);
                            c6994qI.t(objA);
                        }
                        lVar3 = (l) objA;
                    } else {
                        lVar3 = lVar;
                    }
                    lVar4 = lVar3;
                    hVar4 = hVar2;
                    i43 = i30;
                    j20 = j19;
                    i44 = i42;
                    map4 = map3;
                    z13 = true;
                    i45 = i25;
                    j21 = j20;
                } else {
                    if (i48 != 0) {
                        iVar4 = i.a.f14365a;
                    } else {
                        iVar4 = iVar2;
                    }
                    if (i17 != 0) {
                        j14 = C2558y.f23311i;
                    }
                    j19 = O1.p.f14409c;
                    if (i20 != 0) {
                        hVar2 = null;
                    }
                    if (i24 != 0) {
                        i25 = 1;
                    }
                    if (i29 != 0) {
                        i30 = Log.LOG_LEVEL_OFF;
                    }
                    if (i32 != 0) {
                        i42 = 1;
                    } else {
                        i42 = i12;
                    }
                    if (i34 != 0) {
                        map3 = y.f36259a;
                    } else {
                        map3 = map;
                    }
                    if (i36 != 0) {
                        objA = c6994qI.A();
                        if (objA == c0912a) {
                            objA = new E(8);
                            c6994qI.t(objA);
                        }
                        lVar3 = (l) objA;
                    } else {
                        lVar3 = lVar;
                    }
                    lVar4 = lVar3;
                    hVar4 = hVar2;
                    i43 = i30;
                    j20 = j19;
                    i44 = i42;
                    map4 = map3;
                    z13 = true;
                    i45 = i25;
                    j21 = j20;
                }
                c6994qI.Z();
                i iVar12 = iVar4;
                c6994qI.P(1676919644);
                if (j14 != 16) {
                    i19 = i19;
                    j20 = j20;
                    jB = j14;
                    z14 = false;
                } else {
                    c6994qI.P(1676920417);
                    jB = x10.b();
                    if (jB != 16) {
                        jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                    }
                    z14 = false;
                    c6994qI.Y(false);
                }
                c6994qI.Y(z14);
                j22 = ((C6464o0) c6994qI.y(C6478q0.f79637a)).f79511a;
                zF = c6994qI.f(j22);
                objA2 = c6994qI.A();
                if (zF) {
                    objA2 = new p507z1.S(new L(j22, 0L, (D1.p) null, (n) null, (D1.o) null, (f) null, (String) null, 0L, (a) null, (K1.l) null, (c) null, 0L, K1.i.f9876c, (e0) null, 61438), 14);
                    c6994qI.t(objA2);
                } else {
                    objA2 = new p507z1.S(new L(j22, 0L, (D1.p) null, (n) null, (D1.o) null, (f) null, (String) null, 0L, (a) null, (K1.l) null, (c) null, 0L, K1.i.f9876c, (e0) null, 61438), 14);
                    c6994qI.t(objA2);
                }
                s10 = (p507z1.S) objA2;
                zO = ((i19 & 14) == 4) | c6994qI.O(s10);
                objA3 = c6994qI.A();
                if (zO) {
                    objA3 = c7015c.c(new E0(s10, 11));
                    c6994qI.t(objA3);
                } else {
                    objA3 = c7015c.c(new E0(s10, 11));
                    c6994qI.t(objA3);
                }
                C7015c c7015c9 = (C7015c) objA3;
                if (hVar4 != null) {
                    i46 = hVar4.f9874a;
                } else {
                    i46 = 0;
                }
                long j217 = j21;
                long j218 = j20;
                int i416 = i28 << 6;
                int i5111 = i45;
                boolean z112 = z13;
                int i5112 = i43;
                int i5113 = i44;
                Map map12 = map4;
                l lVar12 = lVar4;
                S.a(c7015c9, iVar12, X.e(x10, jB, j19, null, null, null, j20, null, i46, j217, 16609104), lVar12, i5111, z112, i5112, i5113, map12, c6994qI, (i19 & 112) | ((i28 >> 12) & 7168) | (i416 & 57344) | (i416 & 458752) | (i416 & 3670016) | (i416 & 29360128) | (i416 & 234881024), 14 & (i19 >> 9));
                iVar3 = iVar12;
                c6994q = c6994qI;
                lVar2 = lVar12;
                i38 = i5113;
                map2 = map12;
                i39 = i5111;
                j17 = j19;
                hVar3 = hVar4;
                j15 = j14;
                z12 = z112;
                i40 = i5112;
                j18 = j218;
                j16 = j217;
            } else {
                c6994q = c6994qI;
                c6994q.I();
                i38 = i12;
                map2 = map;
                lVar2 = lVar;
                iVar3 = iVar2;
                i39 = i25;
                j15 = j14;
                j16 = j13;
                z12 = z10;
                hVar3 = hVar2;
                i40 = i30;
                j17 = j11;
                j18 = j12;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: w0.P5
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i13 | 1);
                        int iM2 = o.m(i14);
                        X x11 = x10;
                        int i5114 = i15;
                        S5.c(c7015c, iVar3, j15, j17, j18, hVar3, j16, i39, z12, i40, i38, map2, lVar2, x11, (InterfaceC6988n) obj, iM, iM2, i5114);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i16 |= 48;
        iVar2 = iVar;
        i17 = i15 & 4;
        if (i17 != 0) {
            if ((i13 & BR.showDescription) == 0) {
                j14 = j10;
                if (c6994qI.f(j14)) {
                    i18 = 256;
                } else {
                    i18 = 128;
                }
                i16 |= i18;
            }
            i19 = i16 | 920349696;
            i20 = i15 & 1024;
            if (i20 != 0) {
                i21 = i14 | 6;
                hVar2 = hVar;
            } else {
                hVar2 = hVar;
                if ((i14 & 6) == 0) {
                    if (c6994qI.O(hVar2)) {
                        i22 = 4;
                    } else {
                        i22 = 2;
                    }
                    i21 = i14 | i22;
                } else {
                    i21 = i14;
                }
            }
            i23 = i21 | 48;
            i24 = i15 & 4096;
            if (i24 != 0) {
                i26 = i21 | BR.textColorOverride;
                i25 = i10;
            } else {
                if ((i14 & BR.showDescription) == 0) {
                    i25 = i10;
                    if (c6994qI.e(i25)) {
                        i27 = 256;
                    } else {
                        i27 = 128;
                    }
                    i23 |= i27;
                } else {
                    i25 = i10;
                }
                i26 = i23;
            }
            i28 = i26 | 3072;
            i29 = i15 & C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            if (i29 != 0) {
                if ((i14 & 24576) == 0) {
                    i30 = i11;
                    if (c6994qI.e(i30)) {
                        i31 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i31 = C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i28 |= i31;
                }
                i32 = i15 & 32768;
                if (i32 != 0) {
                    if ((i14 & 196608) == 0) {
                        if (c6994qI.e(i12)) {
                            i33 = 131072;
                        } else {
                            i33 = 65536;
                        }
                        i28 |= i33;
                    }
                    i34 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    if (i34 != 0) {
                        i28 |= 1572864;
                    } else if ((i14 & 1572864) == 0) {
                        if (c6994qI.C(map)) {
                            i35 = 1048576;
                        } else {
                            i35 = 524288;
                        }
                        i28 |= i35;
                    }
                    i36 = i15 & 131072;
                    if (i36 != 0) {
                        i28 |= 12582912;
                    } else if ((i14 & 12582912) == 0) {
                        if (c6994qI.C(lVar)) {
                            i37 = 8388608;
                        } else {
                            i37 = 4194304;
                        }
                        i28 |= i37;
                    }
                    if ((i14 & 100663296) == 0) {
                        if (c6994qI.O(x10)) {
                            i47 = 67108864;
                        } else {
                            i47 = 33554432;
                        }
                        i28 |= i47;
                    }
                    if ((i19 & 306783379) == 306783378) {
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    if (c6994qI.s(i19 & 1, z11)) {
                        c6994qI.z0();
                        i41 = i13 & 1;
                        c0912a = InterfaceC6988n.a.f86081a;
                        if (i41 != 0) {
                            if (i48 != 0) {
                                iVar4 = i.a.f14365a;
                            } else {
                                iVar4 = iVar2;
                            }
                            if (i17 != 0) {
                                j14 = C2558y.f23311i;
                            }
                            j19 = O1.p.f14409c;
                            if (i20 != 0) {
                                hVar2 = null;
                            }
                            if (i24 != 0) {
                                i25 = 1;
                            }
                            if (i29 != 0) {
                                i30 = Log.LOG_LEVEL_OFF;
                            }
                            if (i32 != 0) {
                                i42 = 1;
                            } else {
                                i42 = i12;
                            }
                            if (i34 != 0) {
                                map3 = y.f36259a;
                            } else {
                                map3 = map;
                            }
                            if (i36 != 0) {
                                objA = c6994qI.A();
                                if (objA == c0912a) {
                                    objA = new E(8);
                                    c6994qI.t(objA);
                                }
                                lVar3 = (l) objA;
                            } else {
                                lVar3 = lVar;
                            }
                            lVar4 = lVar3;
                            hVar4 = hVar2;
                            i43 = i30;
                            j20 = j19;
                            i44 = i42;
                            map4 = map3;
                            z13 = true;
                            i45 = i25;
                            j21 = j20;
                        } else {
                            if (i48 != 0) {
                                iVar4 = i.a.f14365a;
                            } else {
                                iVar4 = iVar2;
                            }
                            if (i17 != 0) {
                                j14 = C2558y.f23311i;
                            }
                            j19 = O1.p.f14409c;
                            if (i20 != 0) {
                                hVar2 = null;
                            }
                            if (i24 != 0) {
                                i25 = 1;
                            }
                            if (i29 != 0) {
                                i30 = Log.LOG_LEVEL_OFF;
                            }
                            if (i32 != 0) {
                                i42 = 1;
                            } else {
                                i42 = i12;
                            }
                            if (i34 != 0) {
                                map3 = y.f36259a;
                            } else {
                                map3 = map;
                            }
                            if (i36 != 0) {
                                objA = c6994qI.A();
                                if (objA == c0912a) {
                                    objA = new E(8);
                                    c6994qI.t(objA);
                                }
                                lVar3 = (l) objA;
                            } else {
                                lVar3 = lVar;
                            }
                            lVar4 = lVar3;
                            hVar4 = hVar2;
                            i43 = i30;
                            j20 = j19;
                            i44 = i42;
                            map4 = map3;
                            z13 = true;
                            i45 = i25;
                            j21 = j20;
                        }
                        c6994qI.Z();
                        i iVar13 = iVar4;
                        c6994qI.P(1676919644);
                        if (j14 != 16) {
                            i19 = i19;
                            j20 = j20;
                            jB = j14;
                            z14 = false;
                        } else {
                            c6994qI.P(1676920417);
                            jB = x10.b();
                            if (jB != 16) {
                                jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                            }
                            z14 = false;
                            c6994qI.Y(false);
                        }
                        c6994qI.Y(z14);
                        j22 = ((C6464o0) c6994qI.y(C6478q0.f79637a)).f79511a;
                        zF = c6994qI.f(j22);
                        objA2 = c6994qI.A();
                        if (zF) {
                            objA2 = new p507z1.S(new L(j22, 0L, (D1.p) null, (n) null, (D1.o) null, (f) null, (String) null, 0L, (a) null, (K1.l) null, (c) null, 0L, K1.i.f9876c, (e0) null, 61438), 14);
                            c6994qI.t(objA2);
                        } else {
                            objA2 = new p507z1.S(new L(j22, 0L, (D1.p) null, (n) null, (D1.o) null, (f) null, (String) null, 0L, (a) null, (K1.l) null, (c) null, 0L, K1.i.f9876c, (e0) null, 61438), 14);
                            c6994qI.t(objA2);
                        }
                        s10 = (p507z1.S) objA2;
                        zO = ((i19 & 14) == 4) | c6994qI.O(s10);
                        objA3 = c6994qI.A();
                        if (zO) {
                            objA3 = c7015c.c(new E0(s10, 11));
                            c6994qI.t(objA3);
                        } else {
                            objA3 = c7015c.c(new E0(s10, 11));
                            c6994qI.t(objA3);
                        }
                        C7015c c7015c10 = (C7015c) objA3;
                        if (hVar4 != null) {
                            i46 = hVar4.f9874a;
                        } else {
                            i46 = 0;
                        }
                        long j219 = j21;
                        long j2110 = j20;
                        int i417 = i28 << 6;
                        int i5114 = i45;
                        boolean z113 = z13;
                        int i5115 = i43;
                        int i5116 = i44;
                        Map map13 = map4;
                        l lVar13 = lVar4;
                        S.a(c7015c10, iVar13, X.e(x10, jB, j19, null, null, null, j20, null, i46, j219, 16609104), lVar13, i5114, z113, i5115, i5116, map13, c6994qI, (i19 & 112) | ((i28 >> 12) & 7168) | (i417 & 57344) | (i417 & 458752) | (i417 & 3670016) | (i417 & 29360128) | (i417 & 234881024), 14 & (i19 >> 9));
                        iVar3 = iVar13;
                        c6994q = c6994qI;
                        lVar2 = lVar13;
                        i38 = i5116;
                        map2 = map13;
                        i39 = i5114;
                        j17 = j19;
                        hVar3 = hVar4;
                        j15 = j14;
                        z12 = z113;
                        i40 = i5115;
                        j18 = j2110;
                        j16 = j219;
                    } else {
                        c6994q = c6994qI;
                        c6994q.I();
                        i38 = i12;
                        map2 = map;
                        lVar2 = lVar;
                        iVar3 = iVar2;
                        i39 = i25;
                        j15 = j14;
                        j16 = j13;
                        z12 = z10;
                        hVar3 = hVar2;
                        i40 = i30;
                        j17 = j11;
                        j18 = j12;
                    }
                    s0A0 = c6994q.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p() { // from class: w0.P5
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = o.m(i13 | 1);
                                int iM2 = o.m(i14);
                                X x11 = x10;
                                int i5117 = i15;
                                S5.c(c7015c, iVar3, j15, j17, j18, hVar3, j16, i39, z12, i40, i38, map2, lVar2, x11, (InterfaceC6988n) obj, iM, iM2, i5117);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i28 |= 196608;
                i34 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
                if (i34 != 0) {
                    i28 |= 1572864;
                } else if ((i14 & 1572864) == 0) {
                    if (c6994qI.C(map)) {
                        i35 = 1048576;
                    } else {
                        i35 = 524288;
                    }
                    i28 |= i35;
                }
                i36 = i15 & 131072;
                if (i36 != 0) {
                    i28 |= 12582912;
                } else if ((i14 & 12582912) == 0) {
                    if (c6994qI.C(lVar)) {
                        i37 = 8388608;
                    } else {
                        i37 = 4194304;
                    }
                    i28 |= i37;
                }
                if ((i14 & 100663296) == 0) {
                    if (c6994qI.O(x10)) {
                        i47 = 67108864;
                    } else {
                        i47 = 33554432;
                    }
                    i28 |= i47;
                }
                if ((i19 & 306783379) == 306783378) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                if (c6994qI.s(i19 & 1, z11)) {
                    c6994qI.z0();
                    i41 = i13 & 1;
                    c0912a = InterfaceC6988n.a.f86081a;
                    if (i41 != 0) {
                        if (i48 != 0) {
                            iVar4 = i.a.f14365a;
                        } else {
                            iVar4 = iVar2;
                        }
                        if (i17 != 0) {
                            j14 = C2558y.f23311i;
                        }
                        j19 = O1.p.f14409c;
                        if (i20 != 0) {
                            hVar2 = null;
                        }
                        if (i24 != 0) {
                            i25 = 1;
                        }
                        if (i29 != 0) {
                            i30 = Log.LOG_LEVEL_OFF;
                        }
                        if (i32 != 0) {
                            i42 = 1;
                        } else {
                            i42 = i12;
                        }
                        if (i34 != 0) {
                            map3 = y.f36259a;
                        } else {
                            map3 = map;
                        }
                        if (i36 != 0) {
                            objA = c6994qI.A();
                            if (objA == c0912a) {
                                objA = new E(8);
                                c6994qI.t(objA);
                            }
                            lVar3 = (l) objA;
                        } else {
                            lVar3 = lVar;
                        }
                        lVar4 = lVar3;
                        hVar4 = hVar2;
                        i43 = i30;
                        j20 = j19;
                        i44 = i42;
                        map4 = map3;
                        z13 = true;
                        i45 = i25;
                        j21 = j20;
                    } else {
                        if (i48 != 0) {
                            iVar4 = i.a.f14365a;
                        } else {
                            iVar4 = iVar2;
                        }
                        if (i17 != 0) {
                            j14 = C2558y.f23311i;
                        }
                        j19 = O1.p.f14409c;
                        if (i20 != 0) {
                            hVar2 = null;
                        }
                        if (i24 != 0) {
                            i25 = 1;
                        }
                        if (i29 != 0) {
                            i30 = Log.LOG_LEVEL_OFF;
                        }
                        if (i32 != 0) {
                            i42 = 1;
                        } else {
                            i42 = i12;
                        }
                        if (i34 != 0) {
                            map3 = y.f36259a;
                        } else {
                            map3 = map;
                        }
                        if (i36 != 0) {
                            objA = c6994qI.A();
                            if (objA == c0912a) {
                                objA = new E(8);
                                c6994qI.t(objA);
                            }
                            lVar3 = (l) objA;
                        } else {
                            lVar3 = lVar;
                        }
                        lVar4 = lVar3;
                        hVar4 = hVar2;
                        i43 = i30;
                        j20 = j19;
                        i44 = i42;
                        map4 = map3;
                        z13 = true;
                        i45 = i25;
                        j21 = j20;
                    }
                    c6994qI.Z();
                    i iVar14 = iVar4;
                    c6994qI.P(1676919644);
                    if (j14 != 16) {
                        i19 = i19;
                        j20 = j20;
                        jB = j14;
                        z14 = false;
                    } else {
                        c6994qI.P(1676920417);
                        jB = x10.b();
                        if (jB != 16) {
                            jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                        }
                        z14 = false;
                        c6994qI.Y(false);
                    }
                    c6994qI.Y(z14);
                    j22 = ((C6464o0) c6994qI.y(C6478q0.f79637a)).f79511a;
                    zF = c6994qI.f(j22);
                    objA2 = c6994qI.A();
                    if (zF) {
                        objA2 = new p507z1.S(new L(j22, 0L, (D1.p) null, (n) null, (D1.o) null, (f) null, (String) null, 0L, (a) null, (K1.l) null, (c) null, 0L, K1.i.f9876c, (e0) null, 61438), 14);
                        c6994qI.t(objA2);
                    } else {
                        objA2 = new p507z1.S(new L(j22, 0L, (D1.p) null, (n) null, (D1.o) null, (f) null, (String) null, 0L, (a) null, (K1.l) null, (c) null, 0L, K1.i.f9876c, (e0) null, 61438), 14);
                        c6994qI.t(objA2);
                    }
                    s10 = (p507z1.S) objA2;
                    zO = ((i19 & 14) == 4) | c6994qI.O(s10);
                    objA3 = c6994qI.A();
                    if (zO) {
                        objA3 = c7015c.c(new E0(s10, 11));
                        c6994qI.t(objA3);
                    } else {
                        objA3 = c7015c.c(new E0(s10, 11));
                        c6994qI.t(objA3);
                    }
                    C7015c c7015c11 = (C7015c) objA3;
                    if (hVar4 != null) {
                        i46 = hVar4.f9874a;
                    } else {
                        i46 = 0;
                    }
                    long j2111 = j21;
                    long j2112 = j20;
                    int i418 = i28 << 6;
                    int i5117 = i45;
                    boolean z114 = z13;
                    int i5118 = i43;
                    int i5119 = i44;
                    Map map14 = map4;
                    l lVar14 = lVar4;
                    S.a(c7015c11, iVar14, X.e(x10, jB, j19, null, null, null, j20, null, i46, j2111, 16609104), lVar14, i5117, z114, i5118, i5119, map14, c6994qI, (i19 & 112) | ((i28 >> 12) & 7168) | (i418 & 57344) | (i418 & 458752) | (i418 & 3670016) | (i418 & 29360128) | (i418 & 234881024), 14 & (i19 >> 9));
                    iVar3 = iVar14;
                    c6994q = c6994qI;
                    lVar2 = lVar14;
                    i38 = i5119;
                    map2 = map14;
                    i39 = i5117;
                    j17 = j19;
                    hVar3 = hVar4;
                    j15 = j14;
                    z12 = z114;
                    i40 = i5118;
                    j18 = j2112;
                    j16 = j2111;
                } else {
                    c6994q = c6994qI;
                    c6994q.I();
                    i38 = i12;
                    map2 = map;
                    lVar2 = lVar;
                    iVar3 = iVar2;
                    i39 = i25;
                    j15 = j14;
                    j16 = j13;
                    z12 = z10;
                    hVar3 = hVar2;
                    i40 = i30;
                    j17 = j11;
                    j18 = j12;
                }
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: w0.P5
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(i13 | 1);
                            int iM2 = o.m(i14);
                            X x11 = x10;
                            int i51110 = i15;
                            S5.c(c7015c, iVar3, j15, j17, j18, hVar3, j16, i39, z12, i40, i38, map2, lVar2, x11, (InterfaceC6988n) obj, iM, iM2, i51110);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i28 = i26 | 27648;
            i30 = i11;
            i32 = i15 & 32768;
            if (i32 != 0) {
                if ((i14 & 196608) == 0) {
                    if (c6994qI.e(i12)) {
                        i33 = 131072;
                    } else {
                        i33 = 65536;
                    }
                    i28 |= i33;
                }
                i34 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
                if (i34 != 0) {
                    i28 |= 1572864;
                } else if ((i14 & 1572864) == 0) {
                    if (c6994qI.C(map)) {
                        i35 = 1048576;
                    } else {
                        i35 = 524288;
                    }
                    i28 |= i35;
                }
                i36 = i15 & 131072;
                if (i36 != 0) {
                    i28 |= 12582912;
                } else if ((i14 & 12582912) == 0) {
                    if (c6994qI.C(lVar)) {
                        i37 = 8388608;
                    } else {
                        i37 = 4194304;
                    }
                    i28 |= i37;
                }
                if ((i14 & 100663296) == 0) {
                    if (c6994qI.O(x10)) {
                        i47 = 67108864;
                    } else {
                        i47 = 33554432;
                    }
                    i28 |= i47;
                }
                if ((i19 & 306783379) == 306783378) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                if (c6994qI.s(i19 & 1, z11)) {
                    c6994qI.z0();
                    i41 = i13 & 1;
                    c0912a = InterfaceC6988n.a.f86081a;
                    if (i41 != 0) {
                        if (i48 != 0) {
                            iVar4 = i.a.f14365a;
                        } else {
                            iVar4 = iVar2;
                        }
                        if (i17 != 0) {
                            j14 = C2558y.f23311i;
                        }
                        j19 = O1.p.f14409c;
                        if (i20 != 0) {
                            hVar2 = null;
                        }
                        if (i24 != 0) {
                            i25 = 1;
                        }
                        if (i29 != 0) {
                            i30 = Log.LOG_LEVEL_OFF;
                        }
                        if (i32 != 0) {
                            i42 = 1;
                        } else {
                            i42 = i12;
                        }
                        if (i34 != 0) {
                            map3 = y.f36259a;
                        } else {
                            map3 = map;
                        }
                        if (i36 != 0) {
                            objA = c6994qI.A();
                            if (objA == c0912a) {
                                objA = new E(8);
                                c6994qI.t(objA);
                            }
                            lVar3 = (l) objA;
                        } else {
                            lVar3 = lVar;
                        }
                        lVar4 = lVar3;
                        hVar4 = hVar2;
                        i43 = i30;
                        j20 = j19;
                        i44 = i42;
                        map4 = map3;
                        z13 = true;
                        i45 = i25;
                        j21 = j20;
                    } else {
                        if (i48 != 0) {
                            iVar4 = i.a.f14365a;
                        } else {
                            iVar4 = iVar2;
                        }
                        if (i17 != 0) {
                            j14 = C2558y.f23311i;
                        }
                        j19 = O1.p.f14409c;
                        if (i20 != 0) {
                            hVar2 = null;
                        }
                        if (i24 != 0) {
                            i25 = 1;
                        }
                        if (i29 != 0) {
                            i30 = Log.LOG_LEVEL_OFF;
                        }
                        if (i32 != 0) {
                            i42 = 1;
                        } else {
                            i42 = i12;
                        }
                        if (i34 != 0) {
                            map3 = y.f36259a;
                        } else {
                            map3 = map;
                        }
                        if (i36 != 0) {
                            objA = c6994qI.A();
                            if (objA == c0912a) {
                                objA = new E(8);
                                c6994qI.t(objA);
                            }
                            lVar3 = (l) objA;
                        } else {
                            lVar3 = lVar;
                        }
                        lVar4 = lVar3;
                        hVar4 = hVar2;
                        i43 = i30;
                        j20 = j19;
                        i44 = i42;
                        map4 = map3;
                        z13 = true;
                        i45 = i25;
                        j21 = j20;
                    }
                    c6994qI.Z();
                    i iVar15 = iVar4;
                    c6994qI.P(1676919644);
                    if (j14 != 16) {
                        i19 = i19;
                        j20 = j20;
                        jB = j14;
                        z14 = false;
                    } else {
                        c6994qI.P(1676920417);
                        jB = x10.b();
                        if (jB != 16) {
                            jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                        }
                        z14 = false;
                        c6994qI.Y(false);
                    }
                    c6994qI.Y(z14);
                    j22 = ((C6464o0) c6994qI.y(C6478q0.f79637a)).f79511a;
                    zF = c6994qI.f(j22);
                    objA2 = c6994qI.A();
                    if (zF) {
                        objA2 = new p507z1.S(new L(j22, 0L, (D1.p) null, (n) null, (D1.o) null, (f) null, (String) null, 0L, (a) null, (K1.l) null, (c) null, 0L, K1.i.f9876c, (e0) null, 61438), 14);
                        c6994qI.t(objA2);
                    } else {
                        objA2 = new p507z1.S(new L(j22, 0L, (D1.p) null, (n) null, (D1.o) null, (f) null, (String) null, 0L, (a) null, (K1.l) null, (c) null, 0L, K1.i.f9876c, (e0) null, 61438), 14);
                        c6994qI.t(objA2);
                    }
                    s10 = (p507z1.S) objA2;
                    zO = ((i19 & 14) == 4) | c6994qI.O(s10);
                    objA3 = c6994qI.A();
                    if (zO) {
                        objA3 = c7015c.c(new E0(s10, 11));
                        c6994qI.t(objA3);
                    } else {
                        objA3 = c7015c.c(new E0(s10, 11));
                        c6994qI.t(objA3);
                    }
                    C7015c c7015c12 = (C7015c) objA3;
                    if (hVar4 != null) {
                        i46 = hVar4.f9874a;
                    } else {
                        i46 = 0;
                    }
                    long j2113 = j21;
                    long j2114 = j20;
                    int i419 = i28 << 6;
                    int i51110 = i45;
                    boolean z115 = z13;
                    int i51111 = i43;
                    int i51112 = i44;
                    Map map15 = map4;
                    l lVar15 = lVar4;
                    S.a(c7015c12, iVar15, X.e(x10, jB, j19, null, null, null, j20, null, i46, j2113, 16609104), lVar15, i51110, z115, i51111, i51112, map15, c6994qI, (i19 & 112) | ((i28 >> 12) & 7168) | (i419 & 57344) | (i419 & 458752) | (i419 & 3670016) | (i419 & 29360128) | (i419 & 234881024), 14 & (i19 >> 9));
                    iVar3 = iVar15;
                    c6994q = c6994qI;
                    lVar2 = lVar15;
                    i38 = i51112;
                    map2 = map15;
                    i39 = i51110;
                    j17 = j19;
                    hVar3 = hVar4;
                    j15 = j14;
                    z12 = z115;
                    i40 = i51111;
                    j18 = j2114;
                    j16 = j2113;
                } else {
                    c6994q = c6994qI;
                    c6994q.I();
                    i38 = i12;
                    map2 = map;
                    lVar2 = lVar;
                    iVar3 = iVar2;
                    i39 = i25;
                    j15 = j14;
                    j16 = j13;
                    z12 = z10;
                    hVar3 = hVar2;
                    i40 = i30;
                    j17 = j11;
                    j18 = j12;
                }
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: w0.P5
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(i13 | 1);
                            int iM2 = o.m(i14);
                            X x11 = x10;
                            int i51113 = i15;
                            S5.c(c7015c, iVar3, j15, j17, j18, hVar3, j16, i39, z12, i40, i38, map2, lVar2, x11, (InterfaceC6988n) obj, iM, iM2, i51113);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i28 |= 196608;
            i34 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
            if (i34 != 0) {
                i28 |= 1572864;
            } else if ((i14 & 1572864) == 0) {
                if (c6994qI.C(map)) {
                    i35 = 1048576;
                } else {
                    i35 = 524288;
                }
                i28 |= i35;
            }
            i36 = i15 & 131072;
            if (i36 != 0) {
                i28 |= 12582912;
            } else if ((i14 & 12582912) == 0) {
                if (c6994qI.C(lVar)) {
                    i37 = 8388608;
                } else {
                    i37 = 4194304;
                }
                i28 |= i37;
            }
            if ((i14 & 100663296) == 0) {
                if (c6994qI.O(x10)) {
                    i47 = 67108864;
                } else {
                    i47 = 33554432;
                }
                i28 |= i47;
            }
            if ((i19 & 306783379) == 306783378) {
                z11 = true;
            } else {
                z11 = true;
            }
            if (c6994qI.s(i19 & 1, z11)) {
                c6994qI.z0();
                i41 = i13 & 1;
                c0912a = InterfaceC6988n.a.f86081a;
                if (i41 != 0) {
                    if (i48 != 0) {
                        iVar4 = i.a.f14365a;
                    } else {
                        iVar4 = iVar2;
                    }
                    if (i17 != 0) {
                        j14 = C2558y.f23311i;
                    }
                    j19 = O1.p.f14409c;
                    if (i20 != 0) {
                        hVar2 = null;
                    }
                    if (i24 != 0) {
                        i25 = 1;
                    }
                    if (i29 != 0) {
                        i30 = Log.LOG_LEVEL_OFF;
                    }
                    if (i32 != 0) {
                        i42 = 1;
                    } else {
                        i42 = i12;
                    }
                    if (i34 != 0) {
                        map3 = y.f36259a;
                    } else {
                        map3 = map;
                    }
                    if (i36 != 0) {
                        objA = c6994qI.A();
                        if (objA == c0912a) {
                            objA = new E(8);
                            c6994qI.t(objA);
                        }
                        lVar3 = (l) objA;
                    } else {
                        lVar3 = lVar;
                    }
                    lVar4 = lVar3;
                    hVar4 = hVar2;
                    i43 = i30;
                    j20 = j19;
                    i44 = i42;
                    map4 = map3;
                    z13 = true;
                    i45 = i25;
                    j21 = j20;
                } else {
                    if (i48 != 0) {
                        iVar4 = i.a.f14365a;
                    } else {
                        iVar4 = iVar2;
                    }
                    if (i17 != 0) {
                        j14 = C2558y.f23311i;
                    }
                    j19 = O1.p.f14409c;
                    if (i20 != 0) {
                        hVar2 = null;
                    }
                    if (i24 != 0) {
                        i25 = 1;
                    }
                    if (i29 != 0) {
                        i30 = Log.LOG_LEVEL_OFF;
                    }
                    if (i32 != 0) {
                        i42 = 1;
                    } else {
                        i42 = i12;
                    }
                    if (i34 != 0) {
                        map3 = y.f36259a;
                    } else {
                        map3 = map;
                    }
                    if (i36 != 0) {
                        objA = c6994qI.A();
                        if (objA == c0912a) {
                            objA = new E(8);
                            c6994qI.t(objA);
                        }
                        lVar3 = (l) objA;
                    } else {
                        lVar3 = lVar;
                    }
                    lVar4 = lVar3;
                    hVar4 = hVar2;
                    i43 = i30;
                    j20 = j19;
                    i44 = i42;
                    map4 = map3;
                    z13 = true;
                    i45 = i25;
                    j21 = j20;
                }
                c6994qI.Z();
                i iVar16 = iVar4;
                c6994qI.P(1676919644);
                if (j14 != 16) {
                    i19 = i19;
                    j20 = j20;
                    jB = j14;
                    z14 = false;
                } else {
                    c6994qI.P(1676920417);
                    jB = x10.b();
                    if (jB != 16) {
                        jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                    }
                    z14 = false;
                    c6994qI.Y(false);
                }
                c6994qI.Y(z14);
                j22 = ((C6464o0) c6994qI.y(C6478q0.f79637a)).f79511a;
                zF = c6994qI.f(j22);
                objA2 = c6994qI.A();
                if (zF) {
                    objA2 = new p507z1.S(new L(j22, 0L, (D1.p) null, (n) null, (D1.o) null, (f) null, (String) null, 0L, (a) null, (K1.l) null, (c) null, 0L, K1.i.f9876c, (e0) null, 61438), 14);
                    c6994qI.t(objA2);
                } else {
                    objA2 = new p507z1.S(new L(j22, 0L, (D1.p) null, (n) null, (D1.o) null, (f) null, (String) null, 0L, (a) null, (K1.l) null, (c) null, 0L, K1.i.f9876c, (e0) null, 61438), 14);
                    c6994qI.t(objA2);
                }
                s10 = (p507z1.S) objA2;
                zO = ((i19 & 14) == 4) | c6994qI.O(s10);
                objA3 = c6994qI.A();
                if (zO) {
                    objA3 = c7015c.c(new E0(s10, 11));
                    c6994qI.t(objA3);
                } else {
                    objA3 = c7015c.c(new E0(s10, 11));
                    c6994qI.t(objA3);
                }
                C7015c c7015c13 = (C7015c) objA3;
                if (hVar4 != null) {
                    i46 = hVar4.f9874a;
                } else {
                    i46 = 0;
                }
                long j2115 = j21;
                long j2116 = j20;
                int i4110 = i28 << 6;
                int i51113 = i45;
                boolean z116 = z13;
                int i51114 = i43;
                int i51115 = i44;
                Map map16 = map4;
                l lVar16 = lVar4;
                S.a(c7015c13, iVar16, X.e(x10, jB, j19, null, null, null, j20, null, i46, j2115, 16609104), lVar16, i51113, z116, i51114, i51115, map16, c6994qI, (i19 & 112) | ((i28 >> 12) & 7168) | (i4110 & 57344) | (i4110 & 458752) | (i4110 & 3670016) | (i4110 & 29360128) | (i4110 & 234881024), 14 & (i19 >> 9));
                iVar3 = iVar16;
                c6994q = c6994qI;
                lVar2 = lVar16;
                i38 = i51115;
                map2 = map16;
                i39 = i51113;
                j17 = j19;
                hVar3 = hVar4;
                j15 = j14;
                z12 = z116;
                i40 = i51114;
                j18 = j2116;
                j16 = j2115;
            } else {
                c6994q = c6994qI;
                c6994q.I();
                i38 = i12;
                map2 = map;
                lVar2 = lVar;
                iVar3 = iVar2;
                i39 = i25;
                j15 = j14;
                j16 = j13;
                z12 = z10;
                hVar3 = hVar2;
                i40 = i30;
                j17 = j11;
                j18 = j12;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: w0.P5
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i13 | 1);
                        int iM2 = o.m(i14);
                        X x11 = x10;
                        int i51116 = i15;
                        S5.c(c7015c, iVar3, j15, j17, j18, hVar3, j16, i39, z12, i40, i38, map2, lVar2, x11, (InterfaceC6988n) obj, iM, iM2, i51116);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i16 |= BR.showDescription;
        j14 = j10;
        i19 = i16 | 920349696;
        i20 = i15 & 1024;
        if (i20 != 0) {
            i21 = i14 | 6;
            hVar2 = hVar;
        } else {
            hVar2 = hVar;
            if ((i14 & 6) == 0) {
                if (c6994qI.O(hVar2)) {
                    i22 = 4;
                } else {
                    i22 = 2;
                }
                i21 = i14 | i22;
            } else {
                i21 = i14;
            }
        }
        i23 = i21 | 48;
        i24 = i15 & 4096;
        if (i24 != 0) {
            i26 = i21 | BR.textColorOverride;
            i25 = i10;
        } else {
            if ((i14 & BR.showDescription) == 0) {
                i25 = i10;
                if (c6994qI.e(i25)) {
                    i27 = 256;
                } else {
                    i27 = 128;
                }
                i23 |= i27;
            } else {
                i25 = i10;
            }
            i26 = i23;
        }
        i28 = i26 | 3072;
        i29 = i15 & C.ROLE_FLAG_HAS_CHAPTER_TRACK;
        if (i29 != 0) {
            if ((i14 & 24576) == 0) {
                i30 = i11;
                if (c6994qI.e(i30)) {
                    i31 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i31 = C.ROLE_FLAG_EASY_TO_READ;
                }
                i28 |= i31;
            }
            i32 = i15 & 32768;
            if (i32 != 0) {
                if ((i14 & 196608) == 0) {
                    if (c6994qI.e(i12)) {
                        i33 = 131072;
                    } else {
                        i33 = 65536;
                    }
                    i28 |= i33;
                }
                i34 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
                if (i34 != 0) {
                    i28 |= 1572864;
                } else if ((i14 & 1572864) == 0) {
                    if (c6994qI.C(map)) {
                        i35 = 1048576;
                    } else {
                        i35 = 524288;
                    }
                    i28 |= i35;
                }
                i36 = i15 & 131072;
                if (i36 != 0) {
                    i28 |= 12582912;
                } else if ((i14 & 12582912) == 0) {
                    if (c6994qI.C(lVar)) {
                        i37 = 8388608;
                    } else {
                        i37 = 4194304;
                    }
                    i28 |= i37;
                }
                if ((i14 & 100663296) == 0) {
                    if (c6994qI.O(x10)) {
                        i47 = 67108864;
                    } else {
                        i47 = 33554432;
                    }
                    i28 |= i47;
                }
                if ((i19 & 306783379) == 306783378) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                if (c6994qI.s(i19 & 1, z11)) {
                    c6994qI.z0();
                    i41 = i13 & 1;
                    c0912a = InterfaceC6988n.a.f86081a;
                    if (i41 != 0) {
                        if (i48 != 0) {
                            iVar4 = i.a.f14365a;
                        } else {
                            iVar4 = iVar2;
                        }
                        if (i17 != 0) {
                            j14 = C2558y.f23311i;
                        }
                        j19 = O1.p.f14409c;
                        if (i20 != 0) {
                            hVar2 = null;
                        }
                        if (i24 != 0) {
                            i25 = 1;
                        }
                        if (i29 != 0) {
                            i30 = Log.LOG_LEVEL_OFF;
                        }
                        if (i32 != 0) {
                            i42 = 1;
                        } else {
                            i42 = i12;
                        }
                        if (i34 != 0) {
                            map3 = y.f36259a;
                        } else {
                            map3 = map;
                        }
                        if (i36 != 0) {
                            objA = c6994qI.A();
                            if (objA == c0912a) {
                                objA = new E(8);
                                c6994qI.t(objA);
                            }
                            lVar3 = (l) objA;
                        } else {
                            lVar3 = lVar;
                        }
                        lVar4 = lVar3;
                        hVar4 = hVar2;
                        i43 = i30;
                        j20 = j19;
                        i44 = i42;
                        map4 = map3;
                        z13 = true;
                        i45 = i25;
                        j21 = j20;
                    } else {
                        if (i48 != 0) {
                            iVar4 = i.a.f14365a;
                        } else {
                            iVar4 = iVar2;
                        }
                        if (i17 != 0) {
                            j14 = C2558y.f23311i;
                        }
                        j19 = O1.p.f14409c;
                        if (i20 != 0) {
                            hVar2 = null;
                        }
                        if (i24 != 0) {
                            i25 = 1;
                        }
                        if (i29 != 0) {
                            i30 = Log.LOG_LEVEL_OFF;
                        }
                        if (i32 != 0) {
                            i42 = 1;
                        } else {
                            i42 = i12;
                        }
                        if (i34 != 0) {
                            map3 = y.f36259a;
                        } else {
                            map3 = map;
                        }
                        if (i36 != 0) {
                            objA = c6994qI.A();
                            if (objA == c0912a) {
                                objA = new E(8);
                                c6994qI.t(objA);
                            }
                            lVar3 = (l) objA;
                        } else {
                            lVar3 = lVar;
                        }
                        lVar4 = lVar3;
                        hVar4 = hVar2;
                        i43 = i30;
                        j20 = j19;
                        i44 = i42;
                        map4 = map3;
                        z13 = true;
                        i45 = i25;
                        j21 = j20;
                    }
                    c6994qI.Z();
                    i iVar17 = iVar4;
                    c6994qI.P(1676919644);
                    if (j14 != 16) {
                        i19 = i19;
                        j20 = j20;
                        jB = j14;
                        z14 = false;
                    } else {
                        c6994qI.P(1676920417);
                        jB = x10.b();
                        if (jB != 16) {
                            jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                        }
                        z14 = false;
                        c6994qI.Y(false);
                    }
                    c6994qI.Y(z14);
                    j22 = ((C6464o0) c6994qI.y(C6478q0.f79637a)).f79511a;
                    zF = c6994qI.f(j22);
                    objA2 = c6994qI.A();
                    if (zF) {
                        objA2 = new p507z1.S(new L(j22, 0L, (D1.p) null, (n) null, (D1.o) null, (f) null, (String) null, 0L, (a) null, (K1.l) null, (c) null, 0L, K1.i.f9876c, (e0) null, 61438), 14);
                        c6994qI.t(objA2);
                    } else {
                        objA2 = new p507z1.S(new L(j22, 0L, (D1.p) null, (n) null, (D1.o) null, (f) null, (String) null, 0L, (a) null, (K1.l) null, (c) null, 0L, K1.i.f9876c, (e0) null, 61438), 14);
                        c6994qI.t(objA2);
                    }
                    s10 = (p507z1.S) objA2;
                    zO = ((i19 & 14) == 4) | c6994qI.O(s10);
                    objA3 = c6994qI.A();
                    if (zO) {
                        objA3 = c7015c.c(new E0(s10, 11));
                        c6994qI.t(objA3);
                    } else {
                        objA3 = c7015c.c(new E0(s10, 11));
                        c6994qI.t(objA3);
                    }
                    C7015c c7015c14 = (C7015c) objA3;
                    if (hVar4 != null) {
                        i46 = hVar4.f9874a;
                    } else {
                        i46 = 0;
                    }
                    long j2117 = j21;
                    long j2118 = j20;
                    int i4111 = i28 << 6;
                    int i51116 = i45;
                    boolean z117 = z13;
                    int i51117 = i43;
                    int i51118 = i44;
                    Map map17 = map4;
                    l lVar17 = lVar4;
                    S.a(c7015c14, iVar17, X.e(x10, jB, j19, null, null, null, j20, null, i46, j2117, 16609104), lVar17, i51116, z117, i51117, i51118, map17, c6994qI, (i19 & 112) | ((i28 >> 12) & 7168) | (i4111 & 57344) | (i4111 & 458752) | (i4111 & 3670016) | (i4111 & 29360128) | (i4111 & 234881024), 14 & (i19 >> 9));
                    iVar3 = iVar17;
                    c6994q = c6994qI;
                    lVar2 = lVar17;
                    i38 = i51118;
                    map2 = map17;
                    i39 = i51116;
                    j17 = j19;
                    hVar3 = hVar4;
                    j15 = j14;
                    z12 = z117;
                    i40 = i51117;
                    j18 = j2118;
                    j16 = j2117;
                } else {
                    c6994q = c6994qI;
                    c6994q.I();
                    i38 = i12;
                    map2 = map;
                    lVar2 = lVar;
                    iVar3 = iVar2;
                    i39 = i25;
                    j15 = j14;
                    j16 = j13;
                    z12 = z10;
                    hVar3 = hVar2;
                    i40 = i30;
                    j17 = j11;
                    j18 = j12;
                }
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: w0.P5
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(i13 | 1);
                            int iM2 = o.m(i14);
                            X x11 = x10;
                            int i51119 = i15;
                            S5.c(c7015c, iVar3, j15, j17, j18, hVar3, j16, i39, z12, i40, i38, map2, lVar2, x11, (InterfaceC6988n) obj, iM, iM2, i51119);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i28 |= 196608;
            i34 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
            if (i34 != 0) {
                i28 |= 1572864;
            } else if ((i14 & 1572864) == 0) {
                if (c6994qI.C(map)) {
                    i35 = 1048576;
                } else {
                    i35 = 524288;
                }
                i28 |= i35;
            }
            i36 = i15 & 131072;
            if (i36 != 0) {
                i28 |= 12582912;
            } else if ((i14 & 12582912) == 0) {
                if (c6994qI.C(lVar)) {
                    i37 = 8388608;
                } else {
                    i37 = 4194304;
                }
                i28 |= i37;
            }
            if ((i14 & 100663296) == 0) {
                if (c6994qI.O(x10)) {
                    i47 = 67108864;
                } else {
                    i47 = 33554432;
                }
                i28 |= i47;
            }
            if ((i19 & 306783379) == 306783378) {
                z11 = true;
            } else {
                z11 = true;
            }
            if (c6994qI.s(i19 & 1, z11)) {
                c6994qI.z0();
                i41 = i13 & 1;
                c0912a = InterfaceC6988n.a.f86081a;
                if (i41 != 0) {
                    if (i48 != 0) {
                        iVar4 = i.a.f14365a;
                    } else {
                        iVar4 = iVar2;
                    }
                    if (i17 != 0) {
                        j14 = C2558y.f23311i;
                    }
                    j19 = O1.p.f14409c;
                    if (i20 != 0) {
                        hVar2 = null;
                    }
                    if (i24 != 0) {
                        i25 = 1;
                    }
                    if (i29 != 0) {
                        i30 = Log.LOG_LEVEL_OFF;
                    }
                    if (i32 != 0) {
                        i42 = 1;
                    } else {
                        i42 = i12;
                    }
                    if (i34 != 0) {
                        map3 = y.f36259a;
                    } else {
                        map3 = map;
                    }
                    if (i36 != 0) {
                        objA = c6994qI.A();
                        if (objA == c0912a) {
                            objA = new E(8);
                            c6994qI.t(objA);
                        }
                        lVar3 = (l) objA;
                    } else {
                        lVar3 = lVar;
                    }
                    lVar4 = lVar3;
                    hVar4 = hVar2;
                    i43 = i30;
                    j20 = j19;
                    i44 = i42;
                    map4 = map3;
                    z13 = true;
                    i45 = i25;
                    j21 = j20;
                } else {
                    if (i48 != 0) {
                        iVar4 = i.a.f14365a;
                    } else {
                        iVar4 = iVar2;
                    }
                    if (i17 != 0) {
                        j14 = C2558y.f23311i;
                    }
                    j19 = O1.p.f14409c;
                    if (i20 != 0) {
                        hVar2 = null;
                    }
                    if (i24 != 0) {
                        i25 = 1;
                    }
                    if (i29 != 0) {
                        i30 = Log.LOG_LEVEL_OFF;
                    }
                    if (i32 != 0) {
                        i42 = 1;
                    } else {
                        i42 = i12;
                    }
                    if (i34 != 0) {
                        map3 = y.f36259a;
                    } else {
                        map3 = map;
                    }
                    if (i36 != 0) {
                        objA = c6994qI.A();
                        if (objA == c0912a) {
                            objA = new E(8);
                            c6994qI.t(objA);
                        }
                        lVar3 = (l) objA;
                    } else {
                        lVar3 = lVar;
                    }
                    lVar4 = lVar3;
                    hVar4 = hVar2;
                    i43 = i30;
                    j20 = j19;
                    i44 = i42;
                    map4 = map3;
                    z13 = true;
                    i45 = i25;
                    j21 = j20;
                }
                c6994qI.Z();
                i iVar18 = iVar4;
                c6994qI.P(1676919644);
                if (j14 != 16) {
                    i19 = i19;
                    j20 = j20;
                    jB = j14;
                    z14 = false;
                } else {
                    c6994qI.P(1676920417);
                    jB = x10.b();
                    if (jB != 16) {
                        jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                    }
                    z14 = false;
                    c6994qI.Y(false);
                }
                c6994qI.Y(z14);
                j22 = ((C6464o0) c6994qI.y(C6478q0.f79637a)).f79511a;
                zF = c6994qI.f(j22);
                objA2 = c6994qI.A();
                if (zF) {
                    objA2 = new p507z1.S(new L(j22, 0L, (D1.p) null, (n) null, (D1.o) null, (f) null, (String) null, 0L, (a) null, (K1.l) null, (c) null, 0L, K1.i.f9876c, (e0) null, 61438), 14);
                    c6994qI.t(objA2);
                } else {
                    objA2 = new p507z1.S(new L(j22, 0L, (D1.p) null, (n) null, (D1.o) null, (f) null, (String) null, 0L, (a) null, (K1.l) null, (c) null, 0L, K1.i.f9876c, (e0) null, 61438), 14);
                    c6994qI.t(objA2);
                }
                s10 = (p507z1.S) objA2;
                zO = ((i19 & 14) == 4) | c6994qI.O(s10);
                objA3 = c6994qI.A();
                if (zO) {
                    objA3 = c7015c.c(new E0(s10, 11));
                    c6994qI.t(objA3);
                } else {
                    objA3 = c7015c.c(new E0(s10, 11));
                    c6994qI.t(objA3);
                }
                C7015c c7015c15 = (C7015c) objA3;
                if (hVar4 != null) {
                    i46 = hVar4.f9874a;
                } else {
                    i46 = 0;
                }
                long j2119 = j21;
                long j21110 = j20;
                int i4112 = i28 << 6;
                int i51119 = i45;
                boolean z118 = z13;
                int i511110 = i43;
                int i511111 = i44;
                Map map18 = map4;
                l lVar18 = lVar4;
                S.a(c7015c15, iVar18, X.e(x10, jB, j19, null, null, null, j20, null, i46, j2119, 16609104), lVar18, i51119, z118, i511110, i511111, map18, c6994qI, (i19 & 112) | ((i28 >> 12) & 7168) | (i4112 & 57344) | (i4112 & 458752) | (i4112 & 3670016) | (i4112 & 29360128) | (i4112 & 234881024), 14 & (i19 >> 9));
                iVar3 = iVar18;
                c6994q = c6994qI;
                lVar2 = lVar18;
                i38 = i511111;
                map2 = map18;
                i39 = i51119;
                j17 = j19;
                hVar3 = hVar4;
                j15 = j14;
                z12 = z118;
                i40 = i511110;
                j18 = j21110;
                j16 = j2119;
            } else {
                c6994q = c6994qI;
                c6994q.I();
                i38 = i12;
                map2 = map;
                lVar2 = lVar;
                iVar3 = iVar2;
                i39 = i25;
                j15 = j14;
                j16 = j13;
                z12 = z10;
                hVar3 = hVar2;
                i40 = i30;
                j17 = j11;
                j18 = j12;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: w0.P5
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i13 | 1);
                        int iM2 = o.m(i14);
                        X x11 = x10;
                        int i511112 = i15;
                        S5.c(c7015c, iVar3, j15, j17, j18, hVar3, j16, i39, z12, i40, i38, map2, lVar2, x11, (InterfaceC6988n) obj, iM, iM2, i511112);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i28 = i26 | 27648;
        i30 = i11;
        i32 = i15 & 32768;
        if (i32 != 0) {
            if ((i14 & 196608) == 0) {
                if (c6994qI.e(i12)) {
                    i33 = 131072;
                } else {
                    i33 = 65536;
                }
                i28 |= i33;
            }
            i34 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
            if (i34 != 0) {
                i28 |= 1572864;
            } else if ((i14 & 1572864) == 0) {
                if (c6994qI.C(map)) {
                    i35 = 1048576;
                } else {
                    i35 = 524288;
                }
                i28 |= i35;
            }
            i36 = i15 & 131072;
            if (i36 != 0) {
                i28 |= 12582912;
            } else if ((i14 & 12582912) == 0) {
                if (c6994qI.C(lVar)) {
                    i37 = 8388608;
                } else {
                    i37 = 4194304;
                }
                i28 |= i37;
            }
            if ((i14 & 100663296) == 0) {
                if (c6994qI.O(x10)) {
                    i47 = 67108864;
                } else {
                    i47 = 33554432;
                }
                i28 |= i47;
            }
            if ((i19 & 306783379) == 306783378) {
                z11 = true;
            } else {
                z11 = true;
            }
            if (c6994qI.s(i19 & 1, z11)) {
                c6994qI.z0();
                i41 = i13 & 1;
                c0912a = InterfaceC6988n.a.f86081a;
                if (i41 != 0) {
                    if (i48 != 0) {
                        iVar4 = i.a.f14365a;
                    } else {
                        iVar4 = iVar2;
                    }
                    if (i17 != 0) {
                        j14 = C2558y.f23311i;
                    }
                    j19 = O1.p.f14409c;
                    if (i20 != 0) {
                        hVar2 = null;
                    }
                    if (i24 != 0) {
                        i25 = 1;
                    }
                    if (i29 != 0) {
                        i30 = Log.LOG_LEVEL_OFF;
                    }
                    if (i32 != 0) {
                        i42 = 1;
                    } else {
                        i42 = i12;
                    }
                    if (i34 != 0) {
                        map3 = y.f36259a;
                    } else {
                        map3 = map;
                    }
                    if (i36 != 0) {
                        objA = c6994qI.A();
                        if (objA == c0912a) {
                            objA = new E(8);
                            c6994qI.t(objA);
                        }
                        lVar3 = (l) objA;
                    } else {
                        lVar3 = lVar;
                    }
                    lVar4 = lVar3;
                    hVar4 = hVar2;
                    i43 = i30;
                    j20 = j19;
                    i44 = i42;
                    map4 = map3;
                    z13 = true;
                    i45 = i25;
                    j21 = j20;
                } else {
                    if (i48 != 0) {
                        iVar4 = i.a.f14365a;
                    } else {
                        iVar4 = iVar2;
                    }
                    if (i17 != 0) {
                        j14 = C2558y.f23311i;
                    }
                    j19 = O1.p.f14409c;
                    if (i20 != 0) {
                        hVar2 = null;
                    }
                    if (i24 != 0) {
                        i25 = 1;
                    }
                    if (i29 != 0) {
                        i30 = Log.LOG_LEVEL_OFF;
                    }
                    if (i32 != 0) {
                        i42 = 1;
                    } else {
                        i42 = i12;
                    }
                    if (i34 != 0) {
                        map3 = y.f36259a;
                    } else {
                        map3 = map;
                    }
                    if (i36 != 0) {
                        objA = c6994qI.A();
                        if (objA == c0912a) {
                            objA = new E(8);
                            c6994qI.t(objA);
                        }
                        lVar3 = (l) objA;
                    } else {
                        lVar3 = lVar;
                    }
                    lVar4 = lVar3;
                    hVar4 = hVar2;
                    i43 = i30;
                    j20 = j19;
                    i44 = i42;
                    map4 = map3;
                    z13 = true;
                    i45 = i25;
                    j21 = j20;
                }
                c6994qI.Z();
                i iVar19 = iVar4;
                c6994qI.P(1676919644);
                if (j14 != 16) {
                    i19 = i19;
                    j20 = j20;
                    jB = j14;
                    z14 = false;
                } else {
                    c6994qI.P(1676920417);
                    jB = x10.b();
                    if (jB != 16) {
                        jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                    }
                    z14 = false;
                    c6994qI.Y(false);
                }
                c6994qI.Y(z14);
                j22 = ((C6464o0) c6994qI.y(C6478q0.f79637a)).f79511a;
                zF = c6994qI.f(j22);
                objA2 = c6994qI.A();
                if (zF) {
                    objA2 = new p507z1.S(new L(j22, 0L, (D1.p) null, (n) null, (D1.o) null, (f) null, (String) null, 0L, (a) null, (K1.l) null, (c) null, 0L, K1.i.f9876c, (e0) null, 61438), 14);
                    c6994qI.t(objA2);
                } else {
                    objA2 = new p507z1.S(new L(j22, 0L, (D1.p) null, (n) null, (D1.o) null, (f) null, (String) null, 0L, (a) null, (K1.l) null, (c) null, 0L, K1.i.f9876c, (e0) null, 61438), 14);
                    c6994qI.t(objA2);
                }
                s10 = (p507z1.S) objA2;
                zO = ((i19 & 14) == 4) | c6994qI.O(s10);
                objA3 = c6994qI.A();
                if (zO) {
                    objA3 = c7015c.c(new E0(s10, 11));
                    c6994qI.t(objA3);
                } else {
                    objA3 = c7015c.c(new E0(s10, 11));
                    c6994qI.t(objA3);
                }
                C7015c c7015c16 = (C7015c) objA3;
                if (hVar4 != null) {
                    i46 = hVar4.f9874a;
                } else {
                    i46 = 0;
                }
                long j21111 = j21;
                long j21112 = j20;
                int i4113 = i28 << 6;
                int i511112 = i45;
                boolean z119 = z13;
                int i511113 = i43;
                int i511114 = i44;
                Map map19 = map4;
                l lVar19 = lVar4;
                S.a(c7015c16, iVar19, X.e(x10, jB, j19, null, null, null, j20, null, i46, j21111, 16609104), lVar19, i511112, z119, i511113, i511114, map19, c6994qI, (i19 & 112) | ((i28 >> 12) & 7168) | (i4113 & 57344) | (i4113 & 458752) | (i4113 & 3670016) | (i4113 & 29360128) | (i4113 & 234881024), 14 & (i19 >> 9));
                iVar3 = iVar19;
                c6994q = c6994qI;
                lVar2 = lVar19;
                i38 = i511114;
                map2 = map19;
                i39 = i511112;
                j17 = j19;
                hVar3 = hVar4;
                j15 = j14;
                z12 = z119;
                i40 = i511113;
                j18 = j21112;
                j16 = j21111;
            } else {
                c6994q = c6994qI;
                c6994q.I();
                i38 = i12;
                map2 = map;
                lVar2 = lVar;
                iVar3 = iVar2;
                i39 = i25;
                j15 = j14;
                j16 = j13;
                z12 = z10;
                hVar3 = hVar2;
                i40 = i30;
                j17 = j11;
                j18 = j12;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: w0.P5
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i13 | 1);
                        int iM2 = o.m(i14);
                        X x11 = x10;
                        int i511115 = i15;
                        S5.c(c7015c, iVar3, j15, j17, j18, hVar3, j16, i39, z12, i40, i38, map2, lVar2, x11, (InterfaceC6988n) obj, iM, iM2, i511115);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i28 |= 196608;
        i34 = i15 & C.DEFAULT_BUFFER_SEGMENT_SIZE;
        if (i34 != 0) {
            i28 |= 1572864;
        } else if ((i14 & 1572864) == 0) {
            if (c6994qI.C(map)) {
                i35 = 1048576;
            } else {
                i35 = 524288;
            }
            i28 |= i35;
        }
        i36 = i15 & 131072;
        if (i36 != 0) {
            i28 |= 12582912;
        } else if ((i14 & 12582912) == 0) {
            if (c6994qI.C(lVar)) {
                i37 = 8388608;
            } else {
                i37 = 4194304;
            }
            i28 |= i37;
        }
        if ((i14 & 100663296) == 0) {
            if (c6994qI.O(x10)) {
                i47 = 67108864;
            } else {
                i47 = 33554432;
            }
            i28 |= i47;
        }
        if ((i19 & 306783379) == 306783378) {
            z11 = true;
        } else {
            z11 = true;
        }
        if (c6994qI.s(i19 & 1, z11)) {
            c6994qI.z0();
            i41 = i13 & 1;
            c0912a = InterfaceC6988n.a.f86081a;
            if (i41 != 0) {
                if (i48 != 0) {
                    iVar4 = i.a.f14365a;
                } else {
                    iVar4 = iVar2;
                }
                if (i17 != 0) {
                    j14 = C2558y.f23311i;
                }
                j19 = O1.p.f14409c;
                if (i20 != 0) {
                    hVar2 = null;
                }
                if (i24 != 0) {
                    i25 = 1;
                }
                if (i29 != 0) {
                    i30 = Log.LOG_LEVEL_OFF;
                }
                if (i32 != 0) {
                    i42 = 1;
                } else {
                    i42 = i12;
                }
                if (i34 != 0) {
                    map3 = y.f36259a;
                } else {
                    map3 = map;
                }
                if (i36 != 0) {
                    objA = c6994qI.A();
                    if (objA == c0912a) {
                        objA = new E(8);
                        c6994qI.t(objA);
                    }
                    lVar3 = (l) objA;
                } else {
                    lVar3 = lVar;
                }
                lVar4 = lVar3;
                hVar4 = hVar2;
                i43 = i30;
                j20 = j19;
                i44 = i42;
                map4 = map3;
                z13 = true;
                i45 = i25;
                j21 = j20;
            } else {
                if (i48 != 0) {
                    iVar4 = i.a.f14365a;
                } else {
                    iVar4 = iVar2;
                }
                if (i17 != 0) {
                    j14 = C2558y.f23311i;
                }
                j19 = O1.p.f14409c;
                if (i20 != 0) {
                    hVar2 = null;
                }
                if (i24 != 0) {
                    i25 = 1;
                }
                if (i29 != 0) {
                    i30 = Log.LOG_LEVEL_OFF;
                }
                if (i32 != 0) {
                    i42 = 1;
                } else {
                    i42 = i12;
                }
                if (i34 != 0) {
                    map3 = y.f36259a;
                } else {
                    map3 = map;
                }
                if (i36 != 0) {
                    objA = c6994qI.A();
                    if (objA == c0912a) {
                        objA = new E(8);
                        c6994qI.t(objA);
                    }
                    lVar3 = (l) objA;
                } else {
                    lVar3 = lVar;
                }
                lVar4 = lVar3;
                hVar4 = hVar2;
                i43 = i30;
                j20 = j19;
                i44 = i42;
                map4 = map3;
                z13 = true;
                i45 = i25;
                j21 = j20;
            }
            c6994qI.Z();
            i iVar110 = iVar4;
            c6994qI.P(1676919644);
            if (j14 != 16) {
                i19 = i19;
                j20 = j20;
                jB = j14;
                z14 = false;
            } else {
                c6994qI.P(1676920417);
                jB = x10.b();
                if (jB != 16) {
                    jB = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                }
                z14 = false;
                c6994qI.Y(false);
            }
            c6994qI.Y(z14);
            j22 = ((C6464o0) c6994qI.y(C6478q0.f79637a)).f79511a;
            zF = c6994qI.f(j22);
            objA2 = c6994qI.A();
            if (zF) {
                objA2 = new p507z1.S(new L(j22, 0L, (D1.p) null, (n) null, (D1.o) null, (f) null, (String) null, 0L, (a) null, (K1.l) null, (c) null, 0L, K1.i.f9876c, (e0) null, 61438), 14);
                c6994qI.t(objA2);
            } else {
                objA2 = new p507z1.S(new L(j22, 0L, (D1.p) null, (n) null, (D1.o) null, (f) null, (String) null, 0L, (a) null, (K1.l) null, (c) null, 0L, K1.i.f9876c, (e0) null, 61438), 14);
                c6994qI.t(objA2);
            }
            s10 = (p507z1.S) objA2;
            zO = ((i19 & 14) == 4) | c6994qI.O(s10);
            objA3 = c6994qI.A();
            if (zO) {
                objA3 = c7015c.c(new E0(s10, 11));
                c6994qI.t(objA3);
            } else {
                objA3 = c7015c.c(new E0(s10, 11));
                c6994qI.t(objA3);
            }
            C7015c c7015c17 = (C7015c) objA3;
            if (hVar4 != null) {
                i46 = hVar4.f9874a;
            } else {
                i46 = 0;
            }
            long j21113 = j21;
            long j21114 = j20;
            int i4114 = i28 << 6;
            int i511115 = i45;
            boolean z1110 = z13;
            int i511116 = i43;
            int i511117 = i44;
            Map map110 = map4;
            l lVar110 = lVar4;
            S.a(c7015c17, iVar110, X.e(x10, jB, j19, null, null, null, j20, null, i46, j21113, 16609104), lVar110, i511115, z1110, i511116, i511117, map110, c6994qI, (i19 & 112) | ((i28 >> 12) & 7168) | (i4114 & 57344) | (i4114 & 458752) | (i4114 & 3670016) | (i4114 & 29360128) | (i4114 & 234881024), 14 & (i19 >> 9));
            iVar3 = iVar110;
            c6994q = c6994qI;
            lVar2 = lVar110;
            i38 = i511117;
            map2 = map110;
            i39 = i511115;
            j17 = j19;
            hVar3 = hVar4;
            j15 = j14;
            z12 = z1110;
            i40 = i511116;
            j18 = j21114;
            j16 = j21113;
        } else {
            c6994q = c6994qI;
            c6994q.I();
            i38 = i12;
            map2 = map;
            lVar2 = lVar;
            iVar3 = iVar2;
            i39 = i25;
            j15 = j14;
            j16 = j13;
            z12 = z10;
            hVar3 = hVar2;
            i40 = i30;
            j17 = j11;
            j18 = j12;
        }
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w0.P5
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i13 | 1);
                    int iM2 = o.m(i14);
                    X x11 = x10;
                    int i511118 = i15;
                    S5.c(c7015c, iVar3, j15, j17, j18, hVar3, j16, i39, z12, i40, i38, map2, lVar2, x11, (InterfaceC6988n) obj, iM, iM2, i511118);
                    return Unit.f62964a;
                }
            };
        }
    }
}
