package Sb;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.playback.BR;
import java.util.List;
import kotlin.Unit;
import p252m1.InterfaceC5453k;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class F0 {
    /* JADX WARN: Code duplicated, block: B:100:0x0121  */
    /* JADX WARN: Code duplicated, block: B:101:0x0124  */
    /* JADX WARN: Code duplicated, block: B:105:0x012c  */
    /* JADX WARN: Code duplicated, block: B:106:0x012f  */
    /* JADX WARN: Code duplicated, block: B:108:0x0133  */
    /* JADX WARN: Code duplicated, block: B:110:0x0137  */
    /* JADX WARN: Code duplicated, block: B:111:0x013c  */
    /* JADX WARN: Code duplicated, block: B:113:0x0142  */
    /* JADX WARN: Code duplicated, block: B:114:0x0145  */
    /* JADX WARN: Code duplicated, block: B:116:0x014a  */
    /* JADX WARN: Code duplicated, block: B:119:0x0150  */
    /* JADX WARN: Code duplicated, block: B:121:0x0157  */
    /* JADX WARN: Code duplicated, block: B:123:0x015b  */
    /* JADX WARN: Code duplicated, block: B:125:0x0165  */
    /* JADX WARN: Code duplicated, block: B:126:0x0168  */
    /* JADX WARN: Code duplicated, block: B:128:0x016d  */
    /* JADX WARN: Code duplicated, block: B:131:0x0178  */
    /* JADX WARN: Code duplicated, block: B:132:0x017b  */
    /* JADX WARN: Code duplicated, block: B:134:0x0181  */
    /* JADX WARN: Code duplicated, block: B:136:0x0189  */
    /* JADX WARN: Code duplicated, block: B:137:0x018c  */
    /* JADX WARN: Code duplicated, block: B:140:0x0193  */
    /* JADX WARN: Code duplicated, block: B:143:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:149:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:151:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:158:0x01f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:159:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:160:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:163:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:164:0x0200  */
    /* JADX WARN: Code duplicated, block: B:166:0x0204  */
    /* JADX WARN: Code duplicated, block: B:168:0x020c  */
    /* JADX WARN: Code duplicated, block: B:170:0x0210  */
    /* JADX WARN: Code duplicated, block: B:172:0x0213  */
    /* JADX WARN: Code duplicated, block: B:175:0x0218  */
    /* JADX WARN: Code duplicated, block: B:176:0x021d  */
    /* JADX WARN: Code duplicated, block: B:178:0x0222  */
    /* JADX WARN: Code duplicated, block: B:179:0x0225  */
    /* JADX WARN: Code duplicated, block: B:181:0x0229  */
    /* JADX WARN: Code duplicated, block: B:182:0x022c  */
    /* JADX WARN: Code duplicated, block: B:184:0x0230  */
    /* JADX WARN: Code duplicated, block: B:185:0x0233  */
    /* JADX WARN: Code duplicated, block: B:187:0x0237  */
    /* JADX WARN: Code duplicated, block: B:189:0x0244  */
    /* JADX WARN: Code duplicated, block: B:193:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:195:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0044  */
    /* JADX WARN: Code duplicated, block: B:25:0x004c  */
    /* JADX WARN: Code duplicated, block: B:26:0x004f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:0x005a  */
    /* JADX WARN: Code duplicated, block: B:33:0x005f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0063  */
    /* JADX WARN: Code duplicated, block: B:37:0x006b  */
    /* JADX WARN: Code duplicated, block: B:38:0x006e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x007b  */
    /* JADX WARN: Code duplicated, block: B:46:0x007f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0087  */
    /* JADX WARN: Code duplicated, block: B:49:0x008a  */
    /* JADX WARN: Code duplicated, block: B:53:0x0094  */
    /* JADX WARN: Code duplicated, block: B:54:0x0099  */
    /* JADX WARN: Code duplicated, block: B:56:0x009f  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:76:0x00db  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:88:0x00fd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:91:0x0104  */
    /* JADX WARN: Code duplicated, block: B:94:0x010c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0113  */
    /* JADX WARN: Code duplicated, block: B:98:0x0117  */
    public static final void a(final O0.i iVar, float f10, final String str, String str2, String str3, InterfaceC5453k interfaceC5453k, ColorDrawable colorDrawable, V0.B b10, int i10, List list, Z0.c cVar, U0.f fVar, p308oi.l lVar, InterfaceC6988n interfaceC6988n, final int i11, final int i12, final int i13) {
        int i14;
        float f11;
        String str4;
        int i15;
        int i16;
        int i17;
        final String strA;
        int i18;
        int i19;
        InterfaceC5453k interfaceC5453k2;
        int i20;
        int i21;
        ColorDrawable colorDrawable2;
        int i22;
        int i23;
        V0.B b11;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        boolean zC;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        float f12;
        String str5;
        int i37;
        int i38;
        List list2;
        Z0.c cVar2;
        U0.f fVar2;
        p308oi.l lVar2;
        InterfaceC5453k interfaceC5453k3;
        V0.B b12;
        List list3;
        Z0.c cVar3;
        C6994q c6994q;
        final String str6;
        final U0.f fVar3;
        final ColorDrawable colorDrawable3;
        final float f13;
        final Z0.c cVar4;
        final p308oi.l lVar3;
        final V0.B b13;
        final int i39;
        final List list4;
        final InterfaceC5453k interfaceC5453k4;
        p506z0.S0 s0A0;
        int i40;
        C6994q c6994qI = interfaceC6988n.i(-1799843979);
        if ((i11 & 6) == 0) {
            i14 = (c6994qI.O(iVar) ? 4 : 2) | i11;
        } else {
            i14 = i11;
        }
        int i41 = i13 & 2;
        if (i41 == 0) {
            if ((i11 & 48) == 0) {
                f11 = f10;
                i14 |= c6994qI.d(f11) ? 32 : 16;
            }
            if ((i11 & BR.showDescription) == 0) {
                str4 = str;
                if (c6994qI.O(str4)) {
                    i40 = 256;
                } else {
                    i40 = 128;
                }
                i14 |= i40;
            } else {
                str4 = str;
            }
            i15 = i13 & 8;
            if (i15 != 0) {
                if ((i11 & 3072) == 0) {
                    if (c6994qI.O(str2)) {
                        i16 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    } else {
                        i16 = 1024;
                    }
                    i14 |= i16;
                }
                i17 = i13 & 16;
                if (i17 != 0) {
                    if ((i11 & 24576) == 0) {
                        strA = str3;
                        if (c6994qI.O(strA)) {
                            i18 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                        } else {
                            i18 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                        }
                        i14 |= i18;
                    }
                    i19 = i13 & 32;
                    if (i19 != 0) {
                        i14 |= 196608;
                        interfaceC5453k2 = interfaceC5453k;
                    } else {
                        interfaceC5453k2 = interfaceC5453k;
                        if ((i11 & 196608) == 0) {
                            if (c6994qI.O(interfaceC5453k2)) {
                                i20 = 131072;
                            } else {
                                i20 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                            }
                            i14 |= i20;
                        }
                    }
                    i21 = i13 & 64;
                    if (i21 != 0) {
                        i14 |= 1572864;
                        colorDrawable2 = colorDrawable;
                    } else {
                        colorDrawable2 = colorDrawable;
                        if ((i11 & 1572864) == 0) {
                            if (c6994qI.C(colorDrawable2)) {
                                i22 = 1048576;
                            } else {
                                i22 = 524288;
                            }
                            i14 |= i22;
                        }
                    }
                    i23 = i13 & 128;
                    if (i23 != 0) {
                        i14 |= 12582912;
                        b11 = b10;
                    } else {
                        b11 = b10;
                        if ((i11 & 12582912) == 0) {
                            if (c6994qI.O(b11)) {
                                i24 = 8388608;
                            } else {
                                i24 = 4194304;
                            }
                            i14 |= i24;
                        }
                    }
                    if ((i11 & 100663296) != 0) {
                        i14 |= ((i13 & 256) == 0 || !c6994qI.e(i10)) ? 33554432 : 67108864;
                    }
                    i25 = i13 & 512;
                    if (i25 != 0) {
                        if ((i11 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) == 0) {
                            if (c6994qI.C(list)) {
                                i26 = 536870912;
                            } else {
                                i26 = 268435456;
                            }
                            i14 |= i26;
                        }
                        i27 = i13 & 1024;
                        if (i27 != 0) {
                            i28 = i12 | 6;
                        } else if ((i12 & 6) == 0) {
                            if ((i12 & 8) == 0) {
                                zC = c6994qI.O(cVar);
                            } else {
                                zC = c6994qI.C(cVar);
                            }
                            if (zC) {
                                i29 = 4;
                            } else {
                                i29 = 2;
                            }
                            i28 = i12 | i29;
                        } else {
                            i28 = i12;
                        }
                        i30 = i13 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                        if (i30 != 0) {
                            i28 |= 48;
                        } else if ((i12 & 48) != 0) {
                            if (c6994qI.O(fVar)) {
                                i31 = 32;
                            } else {
                                i31 = 16;
                            }
                            i28 |= i31;
                        }
                        i32 = i28;
                        i33 = i13 & 4096;
                        if (i33 != 0) {
                            i35 = i32 | BR.showDescription;
                        } else {
                            i34 = i32;
                            if ((i12 & BR.showDescription) != 0) {
                                if (c6994qI.C(lVar)) {
                                    i36 = 256;
                                } else {
                                    i36 = 128;
                                }
                                i34 |= i36;
                            }
                            i35 = i34;
                        }
                        if ((i14 & 306783379) != 306783378 && (i35 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
                            c6994qI.I();
                            str6 = str2;
                            cVar4 = cVar;
                            fVar3 = fVar;
                            c6994q = c6994qI;
                            interfaceC5453k4 = interfaceC5453k2;
                            colorDrawable3 = colorDrawable2;
                            f13 = f11;
                            b13 = b11;
                            i39 = i10;
                            list4 = list;
                            lVar3 = lVar;
                        } else {
                            c6994qI.z0();
                            if ((i11 & 1) != 0 || c6994qI.g0()) {
                                if (i41 != 0) {
                                    f12 = 1.0f;
                                } else {
                                    f12 = f11;
                                }
                                if (i15 != 0) {
                                    str5 = null;
                                } else {
                                    str5 = str2;
                                }
                                if (i17 != 0) {
                                    strA = com.apple.android.music.common.coil.a.PNG.a();
                                }
                                if (i19 != 0) {
                                    interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                                }
                                if (i21 != 0) {
                                    colorDrawable2 = null;
                                }
                                if (i23 != 0) {
                                    b11 = null;
                                }
                                if ((i13 & 256) != 0) {
                                    i37 = i14 & (-234881025);
                                    i38 = 1;
                                } else {
                                    i37 = i14;
                                    i38 = i10;
                                }
                                if (i25 != 0) {
                                    list2 = p042bi.x.f36258a;
                                } else {
                                    list2 = list;
                                }
                                if (i27 != 0) {
                                    cVar2 = null;
                                } else {
                                    cVar2 = cVar;
                                }
                                if (i30 != 0) {
                                    fVar2 = null;
                                } else {
                                    fVar2 = fVar;
                                }
                                if (i33 != 0) {
                                    lVar2 = null;
                                } else {
                                    lVar2 = lVar;
                                }
                                interfaceC5453k3 = interfaceC5453k2;
                                b12 = b11;
                                list3 = list2;
                                cVar3 = cVar2;
                            } else {
                                c6994qI.I();
                                if ((i13 & 256) != 0) {
                                    i14 &= -234881025;
                                }
                                i38 = i10;
                                cVar3 = cVar;
                                fVar2 = fVar;
                                lVar2 = lVar;
                                i37 = i14;
                                interfaceC5453k3 = interfaceC5453k2;
                                f12 = f11;
                                b12 = b11;
                                str5 = str2;
                                list3 = list;
                            }
                            c6994qI.Z();
                            float f14 = f12;
                            String str7 = strA;
                            String str8 = str5;
                            U0.f fVar4 = fVar2;
                            i6.g.a aVarB = b((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b), str4, f14, str8, str7, fVar4);
                            aVarB.f59620g = p276n6.b.a(list3);
                            aVarB.b(true);
                            aVarB.f59628p = colorDrawable2;
                            aVarB.f59627o = 0;
                            aVarB.f59630r = colorDrawable2;
                            aVarB.f59629q = 0;
                            c6994q = c6994qI;
                            Y5.r.a(aVarB.a(), iVar, null, cVar3, lVar2, interfaceC5453k3, b12, i38, c6994q, ((i37 << 6) & 896) | 32816 | ((i35 << 12) & 57344) | ((i35 << 18) & 234881024), (i37 >> 15) & 8078, 51944);
                            str6 = str8;
                            strA = str7;
                            fVar3 = fVar4;
                            colorDrawable3 = colorDrawable2;
                            f13 = f14;
                            cVar4 = cVar3;
                            lVar3 = lVar2;
                            b13 = b12;
                            i39 = i38;
                            list4 = list3;
                            interfaceC5453k4 = interfaceC5453k3;
                        }
                        s0A0 = c6994q.a0();
                        if (s0A0 != null) {
                            s0A0.f85921d = new p308oi.p() { // from class: Sb.E0
                                @Override // p308oi.p
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                                    int iM2 = com.apple.android.music.library3.librarypin.o.m(i12);
                                    p308oi.l lVar4 = lVar3;
                                    int i42 = i13;
                                    F0.a(iVar, f13, str, str6, strA, interfaceC5453k4, colorDrawable3, b13, i39, list4, cVar4, fVar3, lVar4, (InterfaceC6988n) obj, iM, iM2, i42);
                                    return Unit.f62964a;
                                }
                            };
                        }
                    }
                    i14 |= com.google.android.exoplayer2.C.ENCODING_PCM_32BIT;
                    i27 = i13 & 1024;
                    if (i27 != 0) {
                        i28 = i12 | 6;
                    } else if ((i12 & 6) == 0) {
                        if ((i12 & 8) == 0) {
                            zC = c6994qI.O(cVar);
                        } else {
                            zC = c6994qI.C(cVar);
                        }
                        if (zC) {
                            i29 = 4;
                        } else {
                            i29 = 2;
                        }
                        i28 = i12 | i29;
                    } else {
                        i28 = i12;
                    }
                    i30 = i13 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    if (i30 != 0) {
                        i28 |= 48;
                    } else if ((i12 & 48) != 0) {
                        if (c6994qI.O(fVar)) {
                            i31 = 32;
                        } else {
                            i31 = 16;
                        }
                        i28 |= i31;
                    }
                    i32 = i28;
                    i33 = i13 & 4096;
                    if (i33 != 0) {
                        i35 = i32 | BR.showDescription;
                    } else {
                        i34 = i32;
                        if ((i12 & BR.showDescription) != 0) {
                            if (c6994qI.C(lVar)) {
                                i36 = 256;
                            } else {
                                i36 = 128;
                            }
                            i34 |= i36;
                        }
                        i35 = i34;
                    }
                    if ((i14 & 306783379) != 306783378) {
                        c6994qI.z0();
                        if ((i11 & 1) != 0) {
                            if (i41 != 0) {
                                f12 = 1.0f;
                            } else {
                                f12 = f11;
                            }
                            if (i15 != 0) {
                                str5 = null;
                            } else {
                                str5 = str2;
                            }
                            if (i17 != 0) {
                                strA = com.apple.android.music.common.coil.a.PNG.a();
                            }
                            if (i19 != 0) {
                                interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                            }
                            if (i21 != 0) {
                                colorDrawable2 = null;
                            }
                            if (i23 != 0) {
                                b11 = null;
                            }
                            if ((i13 & 256) != 0) {
                                i37 = i14 & (-234881025);
                                i38 = 1;
                            } else {
                                i37 = i14;
                                i38 = i10;
                            }
                            if (i25 != 0) {
                                list2 = p042bi.x.f36258a;
                            } else {
                                list2 = list;
                            }
                            if (i27 != 0) {
                                cVar2 = null;
                            } else {
                                cVar2 = cVar;
                            }
                            if (i30 != 0) {
                                fVar2 = null;
                            } else {
                                fVar2 = fVar;
                            }
                            if (i33 != 0) {
                                lVar2 = null;
                            } else {
                                lVar2 = lVar;
                            }
                            interfaceC5453k3 = interfaceC5453k2;
                            b12 = b11;
                            list3 = list2;
                            cVar3 = cVar2;
                        } else {
                            if (i41 != 0) {
                                f12 = 1.0f;
                            } else {
                                f12 = f11;
                            }
                            if (i15 != 0) {
                                str5 = null;
                            } else {
                                str5 = str2;
                            }
                            if (i17 != 0) {
                                strA = com.apple.android.music.common.coil.a.PNG.a();
                            }
                            if (i19 != 0) {
                                interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                            }
                            if (i21 != 0) {
                                colorDrawable2 = null;
                            }
                            if (i23 != 0) {
                                b11 = null;
                            }
                            if ((i13 & 256) != 0) {
                                i37 = i14 & (-234881025);
                                i38 = 1;
                            } else {
                                i37 = i14;
                                i38 = i10;
                            }
                            if (i25 != 0) {
                                list2 = p042bi.x.f36258a;
                            } else {
                                list2 = list;
                            }
                            if (i27 != 0) {
                                cVar2 = null;
                            } else {
                                cVar2 = cVar;
                            }
                            if (i30 != 0) {
                                fVar2 = null;
                            } else {
                                fVar2 = fVar;
                            }
                            if (i33 != 0) {
                                lVar2 = null;
                            } else {
                                lVar2 = lVar;
                            }
                            interfaceC5453k3 = interfaceC5453k2;
                            b12 = b11;
                            list3 = list2;
                            cVar3 = cVar2;
                        }
                        c6994qI.Z();
                        float f15 = f12;
                        String str9 = strA;
                        String str10 = str5;
                        U0.f fVar5 = fVar2;
                        i6.g.a aVarB2 = b((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b), str4, f15, str10, str9, fVar5);
                        aVarB2.f59620g = p276n6.b.a(list3);
                        aVarB2.b(true);
                        aVarB2.f59628p = colorDrawable2;
                        aVarB2.f59627o = 0;
                        aVarB2.f59630r = colorDrawable2;
                        aVarB2.f59629q = 0;
                        c6994q = c6994qI;
                        Y5.r.a(aVarB2.a(), iVar, null, cVar3, lVar2, interfaceC5453k3, b12, i38, c6994q, ((i37 << 6) & 896) | 32816 | ((i35 << 12) & 57344) | ((i35 << 18) & 234881024), (i37 >> 15) & 8078, 51944);
                        str6 = str10;
                        strA = str9;
                        fVar3 = fVar5;
                        colorDrawable3 = colorDrawable2;
                        f13 = f15;
                        cVar4 = cVar3;
                        lVar3 = lVar2;
                        b13 = b12;
                        i39 = i38;
                        list4 = list3;
                        interfaceC5453k4 = interfaceC5453k3;
                    } else {
                        c6994qI.z0();
                        if ((i11 & 1) != 0) {
                            if (i41 != 0) {
                                f12 = 1.0f;
                            } else {
                                f12 = f11;
                            }
                            if (i15 != 0) {
                                str5 = null;
                            } else {
                                str5 = str2;
                            }
                            if (i17 != 0) {
                                strA = com.apple.android.music.common.coil.a.PNG.a();
                            }
                            if (i19 != 0) {
                                interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                            }
                            if (i21 != 0) {
                                colorDrawable2 = null;
                            }
                            if (i23 != 0) {
                                b11 = null;
                            }
                            if ((i13 & 256) != 0) {
                                i37 = i14 & (-234881025);
                                i38 = 1;
                            } else {
                                i37 = i14;
                                i38 = i10;
                            }
                            if (i25 != 0) {
                                list2 = p042bi.x.f36258a;
                            } else {
                                list2 = list;
                            }
                            if (i27 != 0) {
                                cVar2 = null;
                            } else {
                                cVar2 = cVar;
                            }
                            if (i30 != 0) {
                                fVar2 = null;
                            } else {
                                fVar2 = fVar;
                            }
                            if (i33 != 0) {
                                lVar2 = null;
                            } else {
                                lVar2 = lVar;
                            }
                            interfaceC5453k3 = interfaceC5453k2;
                            b12 = b11;
                            list3 = list2;
                            cVar3 = cVar2;
                        } else {
                            if (i41 != 0) {
                                f12 = 1.0f;
                            } else {
                                f12 = f11;
                            }
                            if (i15 != 0) {
                                str5 = null;
                            } else {
                                str5 = str2;
                            }
                            if (i17 != 0) {
                                strA = com.apple.android.music.common.coil.a.PNG.a();
                            }
                            if (i19 != 0) {
                                interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                            }
                            if (i21 != 0) {
                                colorDrawable2 = null;
                            }
                            if (i23 != 0) {
                                b11 = null;
                            }
                            if ((i13 & 256) != 0) {
                                i37 = i14 & (-234881025);
                                i38 = 1;
                            } else {
                                i37 = i14;
                                i38 = i10;
                            }
                            if (i25 != 0) {
                                list2 = p042bi.x.f36258a;
                            } else {
                                list2 = list;
                            }
                            if (i27 != 0) {
                                cVar2 = null;
                            } else {
                                cVar2 = cVar;
                            }
                            if (i30 != 0) {
                                fVar2 = null;
                            } else {
                                fVar2 = fVar;
                            }
                            if (i33 != 0) {
                                lVar2 = null;
                            } else {
                                lVar2 = lVar;
                            }
                            interfaceC5453k3 = interfaceC5453k2;
                            b12 = b11;
                            list3 = list2;
                            cVar3 = cVar2;
                        }
                        c6994qI.Z();
                        float f16 = f12;
                        String str11 = strA;
                        String str12 = str5;
                        U0.f fVar6 = fVar2;
                        i6.g.a aVarB3 = b((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b), str4, f16, str12, str11, fVar6);
                        aVarB3.f59620g = p276n6.b.a(list3);
                        aVarB3.b(true);
                        aVarB3.f59628p = colorDrawable2;
                        aVarB3.f59627o = 0;
                        aVarB3.f59630r = colorDrawable2;
                        aVarB3.f59629q = 0;
                        c6994q = c6994qI;
                        Y5.r.a(aVarB3.a(), iVar, null, cVar3, lVar2, interfaceC5453k3, b12, i38, c6994q, ((i37 << 6) & 896) | 32816 | ((i35 << 12) & 57344) | ((i35 << 18) & 234881024), (i37 >> 15) & 8078, 51944);
                        str6 = str12;
                        strA = str11;
                        fVar3 = fVar6;
                        colorDrawable3 = colorDrawable2;
                        f13 = f16;
                        cVar4 = cVar3;
                        lVar3 = lVar2;
                        b13 = b12;
                        i39 = i38;
                        list4 = list3;
                        interfaceC5453k4 = interfaceC5453k3;
                    }
                    s0A0 = c6994q.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p308oi.p() { // from class: Sb.E0
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                                int iM2 = com.apple.android.music.library3.librarypin.o.m(i12);
                                p308oi.l lVar4 = lVar3;
                                int i42 = i13;
                                F0.a(iVar, f13, str, str6, strA, interfaceC5453k4, colorDrawable3, b13, i39, list4, cVar4, fVar3, lVar4, (InterfaceC6988n) obj, iM, iM2, i42);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i14 |= 24576;
                strA = str3;
                i19 = i13 & 32;
                if (i19 != 0) {
                    i14 |= 196608;
                    interfaceC5453k2 = interfaceC5453k;
                } else {
                    interfaceC5453k2 = interfaceC5453k;
                    if ((i11 & 196608) == 0) {
                        if (c6994qI.O(interfaceC5453k2)) {
                            i20 = 131072;
                        } else {
                            i20 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i14 |= i20;
                    }
                }
                i21 = i13 & 64;
                if (i21 != 0) {
                    i14 |= 1572864;
                    colorDrawable2 = colorDrawable;
                } else {
                    colorDrawable2 = colorDrawable;
                    if ((i11 & 1572864) == 0) {
                        if (c6994qI.C(colorDrawable2)) {
                            i22 = 1048576;
                        } else {
                            i22 = 524288;
                        }
                        i14 |= i22;
                    }
                }
                i23 = i13 & 128;
                if (i23 != 0) {
                    i14 |= 12582912;
                    b11 = b10;
                } else {
                    b11 = b10;
                    if ((i11 & 12582912) == 0) {
                        if (c6994qI.O(b11)) {
                            i24 = 8388608;
                        } else {
                            i24 = 4194304;
                        }
                        i14 |= i24;
                    }
                }
                if ((i11 & 100663296) != 0) {
                    i14 |= ((i13 & 256) == 0 || !c6994qI.e(i10)) ? 33554432 : 67108864;
                }
                i25 = i13 & 512;
                if (i25 != 0) {
                    if ((i11 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) == 0) {
                        if (c6994qI.C(list)) {
                            i26 = 536870912;
                        } else {
                            i26 = 268435456;
                        }
                        i14 |= i26;
                    }
                    i27 = i13 & 1024;
                    if (i27 != 0) {
                        i28 = i12 | 6;
                    } else if ((i12 & 6) == 0) {
                        if ((i12 & 8) == 0) {
                            zC = c6994qI.O(cVar);
                        } else {
                            zC = c6994qI.C(cVar);
                        }
                        if (zC) {
                            i29 = 4;
                        } else {
                            i29 = 2;
                        }
                        i28 = i12 | i29;
                    } else {
                        i28 = i12;
                    }
                    i30 = i13 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    if (i30 != 0) {
                        i28 |= 48;
                    } else if ((i12 & 48) != 0) {
                        if (c6994qI.O(fVar)) {
                            i31 = 32;
                        } else {
                            i31 = 16;
                        }
                        i28 |= i31;
                    }
                    i32 = i28;
                    i33 = i13 & 4096;
                    if (i33 != 0) {
                        i35 = i32 | BR.showDescription;
                    } else {
                        i34 = i32;
                        if ((i12 & BR.showDescription) != 0) {
                            if (c6994qI.C(lVar)) {
                                i36 = 256;
                            } else {
                                i36 = 128;
                            }
                            i34 |= i36;
                        }
                        i35 = i34;
                    }
                    if ((i14 & 306783379) != 306783378) {
                        c6994qI.z0();
                        if ((i11 & 1) != 0) {
                            if (i41 != 0) {
                                f12 = 1.0f;
                            } else {
                                f12 = f11;
                            }
                            if (i15 != 0) {
                                str5 = null;
                            } else {
                                str5 = str2;
                            }
                            if (i17 != 0) {
                                strA = com.apple.android.music.common.coil.a.PNG.a();
                            }
                            if (i19 != 0) {
                                interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                            }
                            if (i21 != 0) {
                                colorDrawable2 = null;
                            }
                            if (i23 != 0) {
                                b11 = null;
                            }
                            if ((i13 & 256) != 0) {
                                i37 = i14 & (-234881025);
                                i38 = 1;
                            } else {
                                i37 = i14;
                                i38 = i10;
                            }
                            if (i25 != 0) {
                                list2 = p042bi.x.f36258a;
                            } else {
                                list2 = list;
                            }
                            if (i27 != 0) {
                                cVar2 = null;
                            } else {
                                cVar2 = cVar;
                            }
                            if (i30 != 0) {
                                fVar2 = null;
                            } else {
                                fVar2 = fVar;
                            }
                            if (i33 != 0) {
                                lVar2 = null;
                            } else {
                                lVar2 = lVar;
                            }
                            interfaceC5453k3 = interfaceC5453k2;
                            b12 = b11;
                            list3 = list2;
                            cVar3 = cVar2;
                        } else {
                            if (i41 != 0) {
                                f12 = 1.0f;
                            } else {
                                f12 = f11;
                            }
                            if (i15 != 0) {
                                str5 = null;
                            } else {
                                str5 = str2;
                            }
                            if (i17 != 0) {
                                strA = com.apple.android.music.common.coil.a.PNG.a();
                            }
                            if (i19 != 0) {
                                interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                            }
                            if (i21 != 0) {
                                colorDrawable2 = null;
                            }
                            if (i23 != 0) {
                                b11 = null;
                            }
                            if ((i13 & 256) != 0) {
                                i37 = i14 & (-234881025);
                                i38 = 1;
                            } else {
                                i37 = i14;
                                i38 = i10;
                            }
                            if (i25 != 0) {
                                list2 = p042bi.x.f36258a;
                            } else {
                                list2 = list;
                            }
                            if (i27 != 0) {
                                cVar2 = null;
                            } else {
                                cVar2 = cVar;
                            }
                            if (i30 != 0) {
                                fVar2 = null;
                            } else {
                                fVar2 = fVar;
                            }
                            if (i33 != 0) {
                                lVar2 = null;
                            } else {
                                lVar2 = lVar;
                            }
                            interfaceC5453k3 = interfaceC5453k2;
                            b12 = b11;
                            list3 = list2;
                            cVar3 = cVar2;
                        }
                        c6994qI.Z();
                        float f17 = f12;
                        String str13 = strA;
                        String str14 = str5;
                        U0.f fVar7 = fVar2;
                        i6.g.a aVarB4 = b((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b), str4, f17, str14, str13, fVar7);
                        aVarB4.f59620g = p276n6.b.a(list3);
                        aVarB4.b(true);
                        aVarB4.f59628p = colorDrawable2;
                        aVarB4.f59627o = 0;
                        aVarB4.f59630r = colorDrawable2;
                        aVarB4.f59629q = 0;
                        c6994q = c6994qI;
                        Y5.r.a(aVarB4.a(), iVar, null, cVar3, lVar2, interfaceC5453k3, b12, i38, c6994q, ((i37 << 6) & 896) | 32816 | ((i35 << 12) & 57344) | ((i35 << 18) & 234881024), (i37 >> 15) & 8078, 51944);
                        str6 = str14;
                        strA = str13;
                        fVar3 = fVar7;
                        colorDrawable3 = colorDrawable2;
                        f13 = f17;
                        cVar4 = cVar3;
                        lVar3 = lVar2;
                        b13 = b12;
                        i39 = i38;
                        list4 = list3;
                        interfaceC5453k4 = interfaceC5453k3;
                    } else {
                        c6994qI.z0();
                        if ((i11 & 1) != 0) {
                            if (i41 != 0) {
                                f12 = 1.0f;
                            } else {
                                f12 = f11;
                            }
                            if (i15 != 0) {
                                str5 = null;
                            } else {
                                str5 = str2;
                            }
                            if (i17 != 0) {
                                strA = com.apple.android.music.common.coil.a.PNG.a();
                            }
                            if (i19 != 0) {
                                interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                            }
                            if (i21 != 0) {
                                colorDrawable2 = null;
                            }
                            if (i23 != 0) {
                                b11 = null;
                            }
                            if ((i13 & 256) != 0) {
                                i37 = i14 & (-234881025);
                                i38 = 1;
                            } else {
                                i37 = i14;
                                i38 = i10;
                            }
                            if (i25 != 0) {
                                list2 = p042bi.x.f36258a;
                            } else {
                                list2 = list;
                            }
                            if (i27 != 0) {
                                cVar2 = null;
                            } else {
                                cVar2 = cVar;
                            }
                            if (i30 != 0) {
                                fVar2 = null;
                            } else {
                                fVar2 = fVar;
                            }
                            if (i33 != 0) {
                                lVar2 = null;
                            } else {
                                lVar2 = lVar;
                            }
                            interfaceC5453k3 = interfaceC5453k2;
                            b12 = b11;
                            list3 = list2;
                            cVar3 = cVar2;
                        } else {
                            if (i41 != 0) {
                                f12 = 1.0f;
                            } else {
                                f12 = f11;
                            }
                            if (i15 != 0) {
                                str5 = null;
                            } else {
                                str5 = str2;
                            }
                            if (i17 != 0) {
                                strA = com.apple.android.music.common.coil.a.PNG.a();
                            }
                            if (i19 != 0) {
                                interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                            }
                            if (i21 != 0) {
                                colorDrawable2 = null;
                            }
                            if (i23 != 0) {
                                b11 = null;
                            }
                            if ((i13 & 256) != 0) {
                                i37 = i14 & (-234881025);
                                i38 = 1;
                            } else {
                                i37 = i14;
                                i38 = i10;
                            }
                            if (i25 != 0) {
                                list2 = p042bi.x.f36258a;
                            } else {
                                list2 = list;
                            }
                            if (i27 != 0) {
                                cVar2 = null;
                            } else {
                                cVar2 = cVar;
                            }
                            if (i30 != 0) {
                                fVar2 = null;
                            } else {
                                fVar2 = fVar;
                            }
                            if (i33 != 0) {
                                lVar2 = null;
                            } else {
                                lVar2 = lVar;
                            }
                            interfaceC5453k3 = interfaceC5453k2;
                            b12 = b11;
                            list3 = list2;
                            cVar3 = cVar2;
                        }
                        c6994qI.Z();
                        float f18 = f12;
                        String str15 = strA;
                        String str16 = str5;
                        U0.f fVar8 = fVar2;
                        i6.g.a aVarB5 = b((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b), str4, f18, str16, str15, fVar8);
                        aVarB5.f59620g = p276n6.b.a(list3);
                        aVarB5.b(true);
                        aVarB5.f59628p = colorDrawable2;
                        aVarB5.f59627o = 0;
                        aVarB5.f59630r = colorDrawable2;
                        aVarB5.f59629q = 0;
                        c6994q = c6994qI;
                        Y5.r.a(aVarB5.a(), iVar, null, cVar3, lVar2, interfaceC5453k3, b12, i38, c6994q, ((i37 << 6) & 896) | 32816 | ((i35 << 12) & 57344) | ((i35 << 18) & 234881024), (i37 >> 15) & 8078, 51944);
                        str6 = str16;
                        strA = str15;
                        fVar3 = fVar8;
                        colorDrawable3 = colorDrawable2;
                        f13 = f18;
                        cVar4 = cVar3;
                        lVar3 = lVar2;
                        b13 = b12;
                        i39 = i38;
                        list4 = list3;
                        interfaceC5453k4 = interfaceC5453k3;
                    }
                    s0A0 = c6994q.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p308oi.p() { // from class: Sb.E0
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                                int iM2 = com.apple.android.music.library3.librarypin.o.m(i12);
                                p308oi.l lVar4 = lVar3;
                                int i42 = i13;
                                F0.a(iVar, f13, str, str6, strA, interfaceC5453k4, colorDrawable3, b13, i39, list4, cVar4, fVar3, lVar4, (InterfaceC6988n) obj, iM, iM2, i42);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i14 |= com.google.android.exoplayer2.C.ENCODING_PCM_32BIT;
                i27 = i13 & 1024;
                if (i27 != 0) {
                    i28 = i12 | 6;
                } else if ((i12 & 6) == 0) {
                    if ((i12 & 8) == 0) {
                        zC = c6994qI.O(cVar);
                    } else {
                        zC = c6994qI.C(cVar);
                    }
                    if (zC) {
                        i29 = 4;
                    } else {
                        i29 = 2;
                    }
                    i28 = i12 | i29;
                } else {
                    i28 = i12;
                }
                i30 = i13 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                if (i30 != 0) {
                    i28 |= 48;
                } else if ((i12 & 48) != 0) {
                    if (c6994qI.O(fVar)) {
                        i31 = 32;
                    } else {
                        i31 = 16;
                    }
                    i28 |= i31;
                }
                i32 = i28;
                i33 = i13 & 4096;
                if (i33 != 0) {
                    i35 = i32 | BR.showDescription;
                } else {
                    i34 = i32;
                    if ((i12 & BR.showDescription) != 0) {
                        if (c6994qI.C(lVar)) {
                            i36 = 256;
                        } else {
                            i36 = 128;
                        }
                        i34 |= i36;
                    }
                    i35 = i34;
                }
                if ((i14 & 306783379) != 306783378) {
                    c6994qI.z0();
                    if ((i11 & 1) != 0) {
                        if (i41 != 0) {
                            f12 = 1.0f;
                        } else {
                            f12 = f11;
                        }
                        if (i15 != 0) {
                            str5 = null;
                        } else {
                            str5 = str2;
                        }
                        if (i17 != 0) {
                            strA = com.apple.android.music.common.coil.a.PNG.a();
                        }
                        if (i19 != 0) {
                            interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                        }
                        if (i21 != 0) {
                            colorDrawable2 = null;
                        }
                        if (i23 != 0) {
                            b11 = null;
                        }
                        if ((i13 & 256) != 0) {
                            i37 = i14 & (-234881025);
                            i38 = 1;
                        } else {
                            i37 = i14;
                            i38 = i10;
                        }
                        if (i25 != 0) {
                            list2 = p042bi.x.f36258a;
                        } else {
                            list2 = list;
                        }
                        if (i27 != 0) {
                            cVar2 = null;
                        } else {
                            cVar2 = cVar;
                        }
                        if (i30 != 0) {
                            fVar2 = null;
                        } else {
                            fVar2 = fVar;
                        }
                        if (i33 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        interfaceC5453k3 = interfaceC5453k2;
                        b12 = b11;
                        list3 = list2;
                        cVar3 = cVar2;
                    } else {
                        if (i41 != 0) {
                            f12 = 1.0f;
                        } else {
                            f12 = f11;
                        }
                        if (i15 != 0) {
                            str5 = null;
                        } else {
                            str5 = str2;
                        }
                        if (i17 != 0) {
                            strA = com.apple.android.music.common.coil.a.PNG.a();
                        }
                        if (i19 != 0) {
                            interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                        }
                        if (i21 != 0) {
                            colorDrawable2 = null;
                        }
                        if (i23 != 0) {
                            b11 = null;
                        }
                        if ((i13 & 256) != 0) {
                            i37 = i14 & (-234881025);
                            i38 = 1;
                        } else {
                            i37 = i14;
                            i38 = i10;
                        }
                        if (i25 != 0) {
                            list2 = p042bi.x.f36258a;
                        } else {
                            list2 = list;
                        }
                        if (i27 != 0) {
                            cVar2 = null;
                        } else {
                            cVar2 = cVar;
                        }
                        if (i30 != 0) {
                            fVar2 = null;
                        } else {
                            fVar2 = fVar;
                        }
                        if (i33 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        interfaceC5453k3 = interfaceC5453k2;
                        b12 = b11;
                        list3 = list2;
                        cVar3 = cVar2;
                    }
                    c6994qI.Z();
                    float f19 = f12;
                    String str17 = strA;
                    String str18 = str5;
                    U0.f fVar9 = fVar2;
                    i6.g.a aVarB6 = b((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b), str4, f19, str18, str17, fVar9);
                    aVarB6.f59620g = p276n6.b.a(list3);
                    aVarB6.b(true);
                    aVarB6.f59628p = colorDrawable2;
                    aVarB6.f59627o = 0;
                    aVarB6.f59630r = colorDrawable2;
                    aVarB6.f59629q = 0;
                    c6994q = c6994qI;
                    Y5.r.a(aVarB6.a(), iVar, null, cVar3, lVar2, interfaceC5453k3, b12, i38, c6994q, ((i37 << 6) & 896) | 32816 | ((i35 << 12) & 57344) | ((i35 << 18) & 234881024), (i37 >> 15) & 8078, 51944);
                    str6 = str18;
                    strA = str17;
                    fVar3 = fVar9;
                    colorDrawable3 = colorDrawable2;
                    f13 = f19;
                    cVar4 = cVar3;
                    lVar3 = lVar2;
                    b13 = b12;
                    i39 = i38;
                    list4 = list3;
                    interfaceC5453k4 = interfaceC5453k3;
                } else {
                    c6994qI.z0();
                    if ((i11 & 1) != 0) {
                        if (i41 != 0) {
                            f12 = 1.0f;
                        } else {
                            f12 = f11;
                        }
                        if (i15 != 0) {
                            str5 = null;
                        } else {
                            str5 = str2;
                        }
                        if (i17 != 0) {
                            strA = com.apple.android.music.common.coil.a.PNG.a();
                        }
                        if (i19 != 0) {
                            interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                        }
                        if (i21 != 0) {
                            colorDrawable2 = null;
                        }
                        if (i23 != 0) {
                            b11 = null;
                        }
                        if ((i13 & 256) != 0) {
                            i37 = i14 & (-234881025);
                            i38 = 1;
                        } else {
                            i37 = i14;
                            i38 = i10;
                        }
                        if (i25 != 0) {
                            list2 = p042bi.x.f36258a;
                        } else {
                            list2 = list;
                        }
                        if (i27 != 0) {
                            cVar2 = null;
                        } else {
                            cVar2 = cVar;
                        }
                        if (i30 != 0) {
                            fVar2 = null;
                        } else {
                            fVar2 = fVar;
                        }
                        if (i33 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        interfaceC5453k3 = interfaceC5453k2;
                        b12 = b11;
                        list3 = list2;
                        cVar3 = cVar2;
                    } else {
                        if (i41 != 0) {
                            f12 = 1.0f;
                        } else {
                            f12 = f11;
                        }
                        if (i15 != 0) {
                            str5 = null;
                        } else {
                            str5 = str2;
                        }
                        if (i17 != 0) {
                            strA = com.apple.android.music.common.coil.a.PNG.a();
                        }
                        if (i19 != 0) {
                            interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                        }
                        if (i21 != 0) {
                            colorDrawable2 = null;
                        }
                        if (i23 != 0) {
                            b11 = null;
                        }
                        if ((i13 & 256) != 0) {
                            i37 = i14 & (-234881025);
                            i38 = 1;
                        } else {
                            i37 = i14;
                            i38 = i10;
                        }
                        if (i25 != 0) {
                            list2 = p042bi.x.f36258a;
                        } else {
                            list2 = list;
                        }
                        if (i27 != 0) {
                            cVar2 = null;
                        } else {
                            cVar2 = cVar;
                        }
                        if (i30 != 0) {
                            fVar2 = null;
                        } else {
                            fVar2 = fVar;
                        }
                        if (i33 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        interfaceC5453k3 = interfaceC5453k2;
                        b12 = b11;
                        list3 = list2;
                        cVar3 = cVar2;
                    }
                    c6994qI.Z();
                    float f110 = f12;
                    String str19 = strA;
                    String str110 = str5;
                    U0.f fVar10 = fVar2;
                    i6.g.a aVarB7 = b((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b), str4, f110, str110, str19, fVar10);
                    aVarB7.f59620g = p276n6.b.a(list3);
                    aVarB7.b(true);
                    aVarB7.f59628p = colorDrawable2;
                    aVarB7.f59627o = 0;
                    aVarB7.f59630r = colorDrawable2;
                    aVarB7.f59629q = 0;
                    c6994q = c6994qI;
                    Y5.r.a(aVarB7.a(), iVar, null, cVar3, lVar2, interfaceC5453k3, b12, i38, c6994q, ((i37 << 6) & 896) | 32816 | ((i35 << 12) & 57344) | ((i35 << 18) & 234881024), (i37 >> 15) & 8078, 51944);
                    str6 = str110;
                    strA = str19;
                    fVar3 = fVar10;
                    colorDrawable3 = colorDrawable2;
                    f13 = f110;
                    cVar4 = cVar3;
                    lVar3 = lVar2;
                    b13 = b12;
                    i39 = i38;
                    list4 = list3;
                    interfaceC5453k4 = interfaceC5453k3;
                }
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: Sb.E0
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                            int iM2 = com.apple.android.music.library3.librarypin.o.m(i12);
                            p308oi.l lVar4 = lVar3;
                            int i42 = i13;
                            F0.a(iVar, f13, str, str6, strA, interfaceC5453k4, colorDrawable3, b13, i39, list4, cVar4, fVar3, lVar4, (InterfaceC6988n) obj, iM, iM2, i42);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i14 |= 3072;
            i17 = i13 & 16;
            if (i17 != 0) {
                if ((i11 & 24576) == 0) {
                    strA = str3;
                    if (c6994qI.O(strA)) {
                        i18 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i18 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i14 |= i18;
                }
                i19 = i13 & 32;
                if (i19 != 0) {
                    i14 |= 196608;
                    interfaceC5453k2 = interfaceC5453k;
                } else {
                    interfaceC5453k2 = interfaceC5453k;
                    if ((i11 & 196608) == 0) {
                        if (c6994qI.O(interfaceC5453k2)) {
                            i20 = 131072;
                        } else {
                            i20 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i14 |= i20;
                    }
                }
                i21 = i13 & 64;
                if (i21 != 0) {
                    i14 |= 1572864;
                    colorDrawable2 = colorDrawable;
                } else {
                    colorDrawable2 = colorDrawable;
                    if ((i11 & 1572864) == 0) {
                        if (c6994qI.C(colorDrawable2)) {
                            i22 = 1048576;
                        } else {
                            i22 = 524288;
                        }
                        i14 |= i22;
                    }
                }
                i23 = i13 & 128;
                if (i23 != 0) {
                    i14 |= 12582912;
                    b11 = b10;
                } else {
                    b11 = b10;
                    if ((i11 & 12582912) == 0) {
                        if (c6994qI.O(b11)) {
                            i24 = 8388608;
                        } else {
                            i24 = 4194304;
                        }
                        i14 |= i24;
                    }
                }
                if ((i11 & 100663296) != 0) {
                    i14 |= ((i13 & 256) == 0 || !c6994qI.e(i10)) ? 33554432 : 67108864;
                }
                i25 = i13 & 512;
                if (i25 != 0) {
                    if ((i11 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) == 0) {
                        if (c6994qI.C(list)) {
                            i26 = 536870912;
                        } else {
                            i26 = 268435456;
                        }
                        i14 |= i26;
                    }
                    i27 = i13 & 1024;
                    if (i27 != 0) {
                        i28 = i12 | 6;
                    } else if ((i12 & 6) == 0) {
                        if ((i12 & 8) == 0) {
                            zC = c6994qI.O(cVar);
                        } else {
                            zC = c6994qI.C(cVar);
                        }
                        if (zC) {
                            i29 = 4;
                        } else {
                            i29 = 2;
                        }
                        i28 = i12 | i29;
                    } else {
                        i28 = i12;
                    }
                    i30 = i13 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    if (i30 != 0) {
                        i28 |= 48;
                    } else if ((i12 & 48) != 0) {
                        if (c6994qI.O(fVar)) {
                            i31 = 32;
                        } else {
                            i31 = 16;
                        }
                        i28 |= i31;
                    }
                    i32 = i28;
                    i33 = i13 & 4096;
                    if (i33 != 0) {
                        i35 = i32 | BR.showDescription;
                    } else {
                        i34 = i32;
                        if ((i12 & BR.showDescription) != 0) {
                            if (c6994qI.C(lVar)) {
                                i36 = 256;
                            } else {
                                i36 = 128;
                            }
                            i34 |= i36;
                        }
                        i35 = i34;
                    }
                    if ((i14 & 306783379) != 306783378) {
                        c6994qI.z0();
                        if ((i11 & 1) != 0) {
                            if (i41 != 0) {
                                f12 = 1.0f;
                            } else {
                                f12 = f11;
                            }
                            if (i15 != 0) {
                                str5 = null;
                            } else {
                                str5 = str2;
                            }
                            if (i17 != 0) {
                                strA = com.apple.android.music.common.coil.a.PNG.a();
                            }
                            if (i19 != 0) {
                                interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                            }
                            if (i21 != 0) {
                                colorDrawable2 = null;
                            }
                            if (i23 != 0) {
                                b11 = null;
                            }
                            if ((i13 & 256) != 0) {
                                i37 = i14 & (-234881025);
                                i38 = 1;
                            } else {
                                i37 = i14;
                                i38 = i10;
                            }
                            if (i25 != 0) {
                                list2 = p042bi.x.f36258a;
                            } else {
                                list2 = list;
                            }
                            if (i27 != 0) {
                                cVar2 = null;
                            } else {
                                cVar2 = cVar;
                            }
                            if (i30 != 0) {
                                fVar2 = null;
                            } else {
                                fVar2 = fVar;
                            }
                            if (i33 != 0) {
                                lVar2 = null;
                            } else {
                                lVar2 = lVar;
                            }
                            interfaceC5453k3 = interfaceC5453k2;
                            b12 = b11;
                            list3 = list2;
                            cVar3 = cVar2;
                        } else {
                            if (i41 != 0) {
                                f12 = 1.0f;
                            } else {
                                f12 = f11;
                            }
                            if (i15 != 0) {
                                str5 = null;
                            } else {
                                str5 = str2;
                            }
                            if (i17 != 0) {
                                strA = com.apple.android.music.common.coil.a.PNG.a();
                            }
                            if (i19 != 0) {
                                interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                            }
                            if (i21 != 0) {
                                colorDrawable2 = null;
                            }
                            if (i23 != 0) {
                                b11 = null;
                            }
                            if ((i13 & 256) != 0) {
                                i37 = i14 & (-234881025);
                                i38 = 1;
                            } else {
                                i37 = i14;
                                i38 = i10;
                            }
                            if (i25 != 0) {
                                list2 = p042bi.x.f36258a;
                            } else {
                                list2 = list;
                            }
                            if (i27 != 0) {
                                cVar2 = null;
                            } else {
                                cVar2 = cVar;
                            }
                            if (i30 != 0) {
                                fVar2 = null;
                            } else {
                                fVar2 = fVar;
                            }
                            if (i33 != 0) {
                                lVar2 = null;
                            } else {
                                lVar2 = lVar;
                            }
                            interfaceC5453k3 = interfaceC5453k2;
                            b12 = b11;
                            list3 = list2;
                            cVar3 = cVar2;
                        }
                        c6994qI.Z();
                        float f111 = f12;
                        String str111 = strA;
                        String str112 = str5;
                        U0.f fVar11 = fVar2;
                        i6.g.a aVarB8 = b((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b), str4, f111, str112, str111, fVar11);
                        aVarB8.f59620g = p276n6.b.a(list3);
                        aVarB8.b(true);
                        aVarB8.f59628p = colorDrawable2;
                        aVarB8.f59627o = 0;
                        aVarB8.f59630r = colorDrawable2;
                        aVarB8.f59629q = 0;
                        c6994q = c6994qI;
                        Y5.r.a(aVarB8.a(), iVar, null, cVar3, lVar2, interfaceC5453k3, b12, i38, c6994q, ((i37 << 6) & 896) | 32816 | ((i35 << 12) & 57344) | ((i35 << 18) & 234881024), (i37 >> 15) & 8078, 51944);
                        str6 = str112;
                        strA = str111;
                        fVar3 = fVar11;
                        colorDrawable3 = colorDrawable2;
                        f13 = f111;
                        cVar4 = cVar3;
                        lVar3 = lVar2;
                        b13 = b12;
                        i39 = i38;
                        list4 = list3;
                        interfaceC5453k4 = interfaceC5453k3;
                    } else {
                        c6994qI.z0();
                        if ((i11 & 1) != 0) {
                            if (i41 != 0) {
                                f12 = 1.0f;
                            } else {
                                f12 = f11;
                            }
                            if (i15 != 0) {
                                str5 = null;
                            } else {
                                str5 = str2;
                            }
                            if (i17 != 0) {
                                strA = com.apple.android.music.common.coil.a.PNG.a();
                            }
                            if (i19 != 0) {
                                interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                            }
                            if (i21 != 0) {
                                colorDrawable2 = null;
                            }
                            if (i23 != 0) {
                                b11 = null;
                            }
                            if ((i13 & 256) != 0) {
                                i37 = i14 & (-234881025);
                                i38 = 1;
                            } else {
                                i37 = i14;
                                i38 = i10;
                            }
                            if (i25 != 0) {
                                list2 = p042bi.x.f36258a;
                            } else {
                                list2 = list;
                            }
                            if (i27 != 0) {
                                cVar2 = null;
                            } else {
                                cVar2 = cVar;
                            }
                            if (i30 != 0) {
                                fVar2 = null;
                            } else {
                                fVar2 = fVar;
                            }
                            if (i33 != 0) {
                                lVar2 = null;
                            } else {
                                lVar2 = lVar;
                            }
                            interfaceC5453k3 = interfaceC5453k2;
                            b12 = b11;
                            list3 = list2;
                            cVar3 = cVar2;
                        } else {
                            if (i41 != 0) {
                                f12 = 1.0f;
                            } else {
                                f12 = f11;
                            }
                            if (i15 != 0) {
                                str5 = null;
                            } else {
                                str5 = str2;
                            }
                            if (i17 != 0) {
                                strA = com.apple.android.music.common.coil.a.PNG.a();
                            }
                            if (i19 != 0) {
                                interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                            }
                            if (i21 != 0) {
                                colorDrawable2 = null;
                            }
                            if (i23 != 0) {
                                b11 = null;
                            }
                            if ((i13 & 256) != 0) {
                                i37 = i14 & (-234881025);
                                i38 = 1;
                            } else {
                                i37 = i14;
                                i38 = i10;
                            }
                            if (i25 != 0) {
                                list2 = p042bi.x.f36258a;
                            } else {
                                list2 = list;
                            }
                            if (i27 != 0) {
                                cVar2 = null;
                            } else {
                                cVar2 = cVar;
                            }
                            if (i30 != 0) {
                                fVar2 = null;
                            } else {
                                fVar2 = fVar;
                            }
                            if (i33 != 0) {
                                lVar2 = null;
                            } else {
                                lVar2 = lVar;
                            }
                            interfaceC5453k3 = interfaceC5453k2;
                            b12 = b11;
                            list3 = list2;
                            cVar3 = cVar2;
                        }
                        c6994qI.Z();
                        float f112 = f12;
                        String str113 = strA;
                        String str114 = str5;
                        U0.f fVar12 = fVar2;
                        i6.g.a aVarB9 = b((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b), str4, f112, str114, str113, fVar12);
                        aVarB9.f59620g = p276n6.b.a(list3);
                        aVarB9.b(true);
                        aVarB9.f59628p = colorDrawable2;
                        aVarB9.f59627o = 0;
                        aVarB9.f59630r = colorDrawable2;
                        aVarB9.f59629q = 0;
                        c6994q = c6994qI;
                        Y5.r.a(aVarB9.a(), iVar, null, cVar3, lVar2, interfaceC5453k3, b12, i38, c6994q, ((i37 << 6) & 896) | 32816 | ((i35 << 12) & 57344) | ((i35 << 18) & 234881024), (i37 >> 15) & 8078, 51944);
                        str6 = str114;
                        strA = str113;
                        fVar3 = fVar12;
                        colorDrawable3 = colorDrawable2;
                        f13 = f112;
                        cVar4 = cVar3;
                        lVar3 = lVar2;
                        b13 = b12;
                        i39 = i38;
                        list4 = list3;
                        interfaceC5453k4 = interfaceC5453k3;
                    }
                    s0A0 = c6994q.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p308oi.p() { // from class: Sb.E0
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                                int iM2 = com.apple.android.music.library3.librarypin.o.m(i12);
                                p308oi.l lVar4 = lVar3;
                                int i42 = i13;
                                F0.a(iVar, f13, str, str6, strA, interfaceC5453k4, colorDrawable3, b13, i39, list4, cVar4, fVar3, lVar4, (InterfaceC6988n) obj, iM, iM2, i42);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i14 |= com.google.android.exoplayer2.C.ENCODING_PCM_32BIT;
                i27 = i13 & 1024;
                if (i27 != 0) {
                    i28 = i12 | 6;
                } else if ((i12 & 6) == 0) {
                    if ((i12 & 8) == 0) {
                        zC = c6994qI.O(cVar);
                    } else {
                        zC = c6994qI.C(cVar);
                    }
                    if (zC) {
                        i29 = 4;
                    } else {
                        i29 = 2;
                    }
                    i28 = i12 | i29;
                } else {
                    i28 = i12;
                }
                i30 = i13 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                if (i30 != 0) {
                    i28 |= 48;
                } else if ((i12 & 48) != 0) {
                    if (c6994qI.O(fVar)) {
                        i31 = 32;
                    } else {
                        i31 = 16;
                    }
                    i28 |= i31;
                }
                i32 = i28;
                i33 = i13 & 4096;
                if (i33 != 0) {
                    i35 = i32 | BR.showDescription;
                } else {
                    i34 = i32;
                    if ((i12 & BR.showDescription) != 0) {
                        if (c6994qI.C(lVar)) {
                            i36 = 256;
                        } else {
                            i36 = 128;
                        }
                        i34 |= i36;
                    }
                    i35 = i34;
                }
                if ((i14 & 306783379) != 306783378) {
                    c6994qI.z0();
                    if ((i11 & 1) != 0) {
                        if (i41 != 0) {
                            f12 = 1.0f;
                        } else {
                            f12 = f11;
                        }
                        if (i15 != 0) {
                            str5 = null;
                        } else {
                            str5 = str2;
                        }
                        if (i17 != 0) {
                            strA = com.apple.android.music.common.coil.a.PNG.a();
                        }
                        if (i19 != 0) {
                            interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                        }
                        if (i21 != 0) {
                            colorDrawable2 = null;
                        }
                        if (i23 != 0) {
                            b11 = null;
                        }
                        if ((i13 & 256) != 0) {
                            i37 = i14 & (-234881025);
                            i38 = 1;
                        } else {
                            i37 = i14;
                            i38 = i10;
                        }
                        if (i25 != 0) {
                            list2 = p042bi.x.f36258a;
                        } else {
                            list2 = list;
                        }
                        if (i27 != 0) {
                            cVar2 = null;
                        } else {
                            cVar2 = cVar;
                        }
                        if (i30 != 0) {
                            fVar2 = null;
                        } else {
                            fVar2 = fVar;
                        }
                        if (i33 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        interfaceC5453k3 = interfaceC5453k2;
                        b12 = b11;
                        list3 = list2;
                        cVar3 = cVar2;
                    } else {
                        if (i41 != 0) {
                            f12 = 1.0f;
                        } else {
                            f12 = f11;
                        }
                        if (i15 != 0) {
                            str5 = null;
                        } else {
                            str5 = str2;
                        }
                        if (i17 != 0) {
                            strA = com.apple.android.music.common.coil.a.PNG.a();
                        }
                        if (i19 != 0) {
                            interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                        }
                        if (i21 != 0) {
                            colorDrawable2 = null;
                        }
                        if (i23 != 0) {
                            b11 = null;
                        }
                        if ((i13 & 256) != 0) {
                            i37 = i14 & (-234881025);
                            i38 = 1;
                        } else {
                            i37 = i14;
                            i38 = i10;
                        }
                        if (i25 != 0) {
                            list2 = p042bi.x.f36258a;
                        } else {
                            list2 = list;
                        }
                        if (i27 != 0) {
                            cVar2 = null;
                        } else {
                            cVar2 = cVar;
                        }
                        if (i30 != 0) {
                            fVar2 = null;
                        } else {
                            fVar2 = fVar;
                        }
                        if (i33 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        interfaceC5453k3 = interfaceC5453k2;
                        b12 = b11;
                        list3 = list2;
                        cVar3 = cVar2;
                    }
                    c6994qI.Z();
                    float f113 = f12;
                    String str115 = strA;
                    String str116 = str5;
                    U0.f fVar13 = fVar2;
                    i6.g.a aVarB10 = b((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b), str4, f113, str116, str115, fVar13);
                    aVarB10.f59620g = p276n6.b.a(list3);
                    aVarB10.b(true);
                    aVarB10.f59628p = colorDrawable2;
                    aVarB10.f59627o = 0;
                    aVarB10.f59630r = colorDrawable2;
                    aVarB10.f59629q = 0;
                    c6994q = c6994qI;
                    Y5.r.a(aVarB10.a(), iVar, null, cVar3, lVar2, interfaceC5453k3, b12, i38, c6994q, ((i37 << 6) & 896) | 32816 | ((i35 << 12) & 57344) | ((i35 << 18) & 234881024), (i37 >> 15) & 8078, 51944);
                    str6 = str116;
                    strA = str115;
                    fVar3 = fVar13;
                    colorDrawable3 = colorDrawable2;
                    f13 = f113;
                    cVar4 = cVar3;
                    lVar3 = lVar2;
                    b13 = b12;
                    i39 = i38;
                    list4 = list3;
                    interfaceC5453k4 = interfaceC5453k3;
                } else {
                    c6994qI.z0();
                    if ((i11 & 1) != 0) {
                        if (i41 != 0) {
                            f12 = 1.0f;
                        } else {
                            f12 = f11;
                        }
                        if (i15 != 0) {
                            str5 = null;
                        } else {
                            str5 = str2;
                        }
                        if (i17 != 0) {
                            strA = com.apple.android.music.common.coil.a.PNG.a();
                        }
                        if (i19 != 0) {
                            interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                        }
                        if (i21 != 0) {
                            colorDrawable2 = null;
                        }
                        if (i23 != 0) {
                            b11 = null;
                        }
                        if ((i13 & 256) != 0) {
                            i37 = i14 & (-234881025);
                            i38 = 1;
                        } else {
                            i37 = i14;
                            i38 = i10;
                        }
                        if (i25 != 0) {
                            list2 = p042bi.x.f36258a;
                        } else {
                            list2 = list;
                        }
                        if (i27 != 0) {
                            cVar2 = null;
                        } else {
                            cVar2 = cVar;
                        }
                        if (i30 != 0) {
                            fVar2 = null;
                        } else {
                            fVar2 = fVar;
                        }
                        if (i33 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        interfaceC5453k3 = interfaceC5453k2;
                        b12 = b11;
                        list3 = list2;
                        cVar3 = cVar2;
                    } else {
                        if (i41 != 0) {
                            f12 = 1.0f;
                        } else {
                            f12 = f11;
                        }
                        if (i15 != 0) {
                            str5 = null;
                        } else {
                            str5 = str2;
                        }
                        if (i17 != 0) {
                            strA = com.apple.android.music.common.coil.a.PNG.a();
                        }
                        if (i19 != 0) {
                            interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                        }
                        if (i21 != 0) {
                            colorDrawable2 = null;
                        }
                        if (i23 != 0) {
                            b11 = null;
                        }
                        if ((i13 & 256) != 0) {
                            i37 = i14 & (-234881025);
                            i38 = 1;
                        } else {
                            i37 = i14;
                            i38 = i10;
                        }
                        if (i25 != 0) {
                            list2 = p042bi.x.f36258a;
                        } else {
                            list2 = list;
                        }
                        if (i27 != 0) {
                            cVar2 = null;
                        } else {
                            cVar2 = cVar;
                        }
                        if (i30 != 0) {
                            fVar2 = null;
                        } else {
                            fVar2 = fVar;
                        }
                        if (i33 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        interfaceC5453k3 = interfaceC5453k2;
                        b12 = b11;
                        list3 = list2;
                        cVar3 = cVar2;
                    }
                    c6994qI.Z();
                    float f114 = f12;
                    String str117 = strA;
                    String str118 = str5;
                    U0.f fVar14 = fVar2;
                    i6.g.a aVarB11 = b((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b), str4, f114, str118, str117, fVar14);
                    aVarB11.f59620g = p276n6.b.a(list3);
                    aVarB11.b(true);
                    aVarB11.f59628p = colorDrawable2;
                    aVarB11.f59627o = 0;
                    aVarB11.f59630r = colorDrawable2;
                    aVarB11.f59629q = 0;
                    c6994q = c6994qI;
                    Y5.r.a(aVarB11.a(), iVar, null, cVar3, lVar2, interfaceC5453k3, b12, i38, c6994q, ((i37 << 6) & 896) | 32816 | ((i35 << 12) & 57344) | ((i35 << 18) & 234881024), (i37 >> 15) & 8078, 51944);
                    str6 = str118;
                    strA = str117;
                    fVar3 = fVar14;
                    colorDrawable3 = colorDrawable2;
                    f13 = f114;
                    cVar4 = cVar3;
                    lVar3 = lVar2;
                    b13 = b12;
                    i39 = i38;
                    list4 = list3;
                    interfaceC5453k4 = interfaceC5453k3;
                }
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: Sb.E0
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                            int iM2 = com.apple.android.music.library3.librarypin.o.m(i12);
                            p308oi.l lVar4 = lVar3;
                            int i42 = i13;
                            F0.a(iVar, f13, str, str6, strA, interfaceC5453k4, colorDrawable3, b13, i39, list4, cVar4, fVar3, lVar4, (InterfaceC6988n) obj, iM, iM2, i42);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i14 |= 24576;
            strA = str3;
            i19 = i13 & 32;
            if (i19 != 0) {
                i14 |= 196608;
                interfaceC5453k2 = interfaceC5453k;
            } else {
                interfaceC5453k2 = interfaceC5453k;
                if ((i11 & 196608) == 0) {
                    if (c6994qI.O(interfaceC5453k2)) {
                        i20 = 131072;
                    } else {
                        i20 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i14 |= i20;
                }
            }
            i21 = i13 & 64;
            if (i21 != 0) {
                i14 |= 1572864;
                colorDrawable2 = colorDrawable;
            } else {
                colorDrawable2 = colorDrawable;
                if ((i11 & 1572864) == 0) {
                    if (c6994qI.C(colorDrawable2)) {
                        i22 = 1048576;
                    } else {
                        i22 = 524288;
                    }
                    i14 |= i22;
                }
            }
            i23 = i13 & 128;
            if (i23 != 0) {
                i14 |= 12582912;
                b11 = b10;
            } else {
                b11 = b10;
                if ((i11 & 12582912) == 0) {
                    if (c6994qI.O(b11)) {
                        i24 = 8388608;
                    } else {
                        i24 = 4194304;
                    }
                    i14 |= i24;
                }
            }
            if ((i11 & 100663296) != 0) {
                i14 |= ((i13 & 256) == 0 || !c6994qI.e(i10)) ? 33554432 : 67108864;
            }
            i25 = i13 & 512;
            if (i25 != 0) {
                if ((i11 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) == 0) {
                    if (c6994qI.C(list)) {
                        i26 = 536870912;
                    } else {
                        i26 = 268435456;
                    }
                    i14 |= i26;
                }
                i27 = i13 & 1024;
                if (i27 != 0) {
                    i28 = i12 | 6;
                } else if ((i12 & 6) == 0) {
                    if ((i12 & 8) == 0) {
                        zC = c6994qI.O(cVar);
                    } else {
                        zC = c6994qI.C(cVar);
                    }
                    if (zC) {
                        i29 = 4;
                    } else {
                        i29 = 2;
                    }
                    i28 = i12 | i29;
                } else {
                    i28 = i12;
                }
                i30 = i13 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                if (i30 != 0) {
                    i28 |= 48;
                } else if ((i12 & 48) != 0) {
                    if (c6994qI.O(fVar)) {
                        i31 = 32;
                    } else {
                        i31 = 16;
                    }
                    i28 |= i31;
                }
                i32 = i28;
                i33 = i13 & 4096;
                if (i33 != 0) {
                    i35 = i32 | BR.showDescription;
                } else {
                    i34 = i32;
                    if ((i12 & BR.showDescription) != 0) {
                        if (c6994qI.C(lVar)) {
                            i36 = 256;
                        } else {
                            i36 = 128;
                        }
                        i34 |= i36;
                    }
                    i35 = i34;
                }
                if ((i14 & 306783379) != 306783378) {
                    c6994qI.z0();
                    if ((i11 & 1) != 0) {
                        if (i41 != 0) {
                            f12 = 1.0f;
                        } else {
                            f12 = f11;
                        }
                        if (i15 != 0) {
                            str5 = null;
                        } else {
                            str5 = str2;
                        }
                        if (i17 != 0) {
                            strA = com.apple.android.music.common.coil.a.PNG.a();
                        }
                        if (i19 != 0) {
                            interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                        }
                        if (i21 != 0) {
                            colorDrawable2 = null;
                        }
                        if (i23 != 0) {
                            b11 = null;
                        }
                        if ((i13 & 256) != 0) {
                            i37 = i14 & (-234881025);
                            i38 = 1;
                        } else {
                            i37 = i14;
                            i38 = i10;
                        }
                        if (i25 != 0) {
                            list2 = p042bi.x.f36258a;
                        } else {
                            list2 = list;
                        }
                        if (i27 != 0) {
                            cVar2 = null;
                        } else {
                            cVar2 = cVar;
                        }
                        if (i30 != 0) {
                            fVar2 = null;
                        } else {
                            fVar2 = fVar;
                        }
                        if (i33 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        interfaceC5453k3 = interfaceC5453k2;
                        b12 = b11;
                        list3 = list2;
                        cVar3 = cVar2;
                    } else {
                        if (i41 != 0) {
                            f12 = 1.0f;
                        } else {
                            f12 = f11;
                        }
                        if (i15 != 0) {
                            str5 = null;
                        } else {
                            str5 = str2;
                        }
                        if (i17 != 0) {
                            strA = com.apple.android.music.common.coil.a.PNG.a();
                        }
                        if (i19 != 0) {
                            interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                        }
                        if (i21 != 0) {
                            colorDrawable2 = null;
                        }
                        if (i23 != 0) {
                            b11 = null;
                        }
                        if ((i13 & 256) != 0) {
                            i37 = i14 & (-234881025);
                            i38 = 1;
                        } else {
                            i37 = i14;
                            i38 = i10;
                        }
                        if (i25 != 0) {
                            list2 = p042bi.x.f36258a;
                        } else {
                            list2 = list;
                        }
                        if (i27 != 0) {
                            cVar2 = null;
                        } else {
                            cVar2 = cVar;
                        }
                        if (i30 != 0) {
                            fVar2 = null;
                        } else {
                            fVar2 = fVar;
                        }
                        if (i33 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        interfaceC5453k3 = interfaceC5453k2;
                        b12 = b11;
                        list3 = list2;
                        cVar3 = cVar2;
                    }
                    c6994qI.Z();
                    float f115 = f12;
                    String str119 = strA;
                    String str1110 = str5;
                    U0.f fVar15 = fVar2;
                    i6.g.a aVarB12 = b((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b), str4, f115, str1110, str119, fVar15);
                    aVarB12.f59620g = p276n6.b.a(list3);
                    aVarB12.b(true);
                    aVarB12.f59628p = colorDrawable2;
                    aVarB12.f59627o = 0;
                    aVarB12.f59630r = colorDrawable2;
                    aVarB12.f59629q = 0;
                    c6994q = c6994qI;
                    Y5.r.a(aVarB12.a(), iVar, null, cVar3, lVar2, interfaceC5453k3, b12, i38, c6994q, ((i37 << 6) & 896) | 32816 | ((i35 << 12) & 57344) | ((i35 << 18) & 234881024), (i37 >> 15) & 8078, 51944);
                    str6 = str1110;
                    strA = str119;
                    fVar3 = fVar15;
                    colorDrawable3 = colorDrawable2;
                    f13 = f115;
                    cVar4 = cVar3;
                    lVar3 = lVar2;
                    b13 = b12;
                    i39 = i38;
                    list4 = list3;
                    interfaceC5453k4 = interfaceC5453k3;
                } else {
                    c6994qI.z0();
                    if ((i11 & 1) != 0) {
                        if (i41 != 0) {
                            f12 = 1.0f;
                        } else {
                            f12 = f11;
                        }
                        if (i15 != 0) {
                            str5 = null;
                        } else {
                            str5 = str2;
                        }
                        if (i17 != 0) {
                            strA = com.apple.android.music.common.coil.a.PNG.a();
                        }
                        if (i19 != 0) {
                            interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                        }
                        if (i21 != 0) {
                            colorDrawable2 = null;
                        }
                        if (i23 != 0) {
                            b11 = null;
                        }
                        if ((i13 & 256) != 0) {
                            i37 = i14 & (-234881025);
                            i38 = 1;
                        } else {
                            i37 = i14;
                            i38 = i10;
                        }
                        if (i25 != 0) {
                            list2 = p042bi.x.f36258a;
                        } else {
                            list2 = list;
                        }
                        if (i27 != 0) {
                            cVar2 = null;
                        } else {
                            cVar2 = cVar;
                        }
                        if (i30 != 0) {
                            fVar2 = null;
                        } else {
                            fVar2 = fVar;
                        }
                        if (i33 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        interfaceC5453k3 = interfaceC5453k2;
                        b12 = b11;
                        list3 = list2;
                        cVar3 = cVar2;
                    } else {
                        if (i41 != 0) {
                            f12 = 1.0f;
                        } else {
                            f12 = f11;
                        }
                        if (i15 != 0) {
                            str5 = null;
                        } else {
                            str5 = str2;
                        }
                        if (i17 != 0) {
                            strA = com.apple.android.music.common.coil.a.PNG.a();
                        }
                        if (i19 != 0) {
                            interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                        }
                        if (i21 != 0) {
                            colorDrawable2 = null;
                        }
                        if (i23 != 0) {
                            b11 = null;
                        }
                        if ((i13 & 256) != 0) {
                            i37 = i14 & (-234881025);
                            i38 = 1;
                        } else {
                            i37 = i14;
                            i38 = i10;
                        }
                        if (i25 != 0) {
                            list2 = p042bi.x.f36258a;
                        } else {
                            list2 = list;
                        }
                        if (i27 != 0) {
                            cVar2 = null;
                        } else {
                            cVar2 = cVar;
                        }
                        if (i30 != 0) {
                            fVar2 = null;
                        } else {
                            fVar2 = fVar;
                        }
                        if (i33 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        interfaceC5453k3 = interfaceC5453k2;
                        b12 = b11;
                        list3 = list2;
                        cVar3 = cVar2;
                    }
                    c6994qI.Z();
                    float f116 = f12;
                    String str1111 = strA;
                    String str1112 = str5;
                    U0.f fVar16 = fVar2;
                    i6.g.a aVarB13 = b((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b), str4, f116, str1112, str1111, fVar16);
                    aVarB13.f59620g = p276n6.b.a(list3);
                    aVarB13.b(true);
                    aVarB13.f59628p = colorDrawable2;
                    aVarB13.f59627o = 0;
                    aVarB13.f59630r = colorDrawable2;
                    aVarB13.f59629q = 0;
                    c6994q = c6994qI;
                    Y5.r.a(aVarB13.a(), iVar, null, cVar3, lVar2, interfaceC5453k3, b12, i38, c6994q, ((i37 << 6) & 896) | 32816 | ((i35 << 12) & 57344) | ((i35 << 18) & 234881024), (i37 >> 15) & 8078, 51944);
                    str6 = str1112;
                    strA = str1111;
                    fVar3 = fVar16;
                    colorDrawable3 = colorDrawable2;
                    f13 = f116;
                    cVar4 = cVar3;
                    lVar3 = lVar2;
                    b13 = b12;
                    i39 = i38;
                    list4 = list3;
                    interfaceC5453k4 = interfaceC5453k3;
                }
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: Sb.E0
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                            int iM2 = com.apple.android.music.library3.librarypin.o.m(i12);
                            p308oi.l lVar4 = lVar3;
                            int i42 = i13;
                            F0.a(iVar, f13, str, str6, strA, interfaceC5453k4, colorDrawable3, b13, i39, list4, cVar4, fVar3, lVar4, (InterfaceC6988n) obj, iM, iM2, i42);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i14 |= com.google.android.exoplayer2.C.ENCODING_PCM_32BIT;
            i27 = i13 & 1024;
            if (i27 != 0) {
                i28 = i12 | 6;
            } else if ((i12 & 6) == 0) {
                if ((i12 & 8) == 0) {
                    zC = c6994qI.O(cVar);
                } else {
                    zC = c6994qI.C(cVar);
                }
                if (zC) {
                    i29 = 4;
                } else {
                    i29 = 2;
                }
                i28 = i12 | i29;
            } else {
                i28 = i12;
            }
            i30 = i13 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            if (i30 != 0) {
                i28 |= 48;
            } else if ((i12 & 48) != 0) {
                if (c6994qI.O(fVar)) {
                    i31 = 32;
                } else {
                    i31 = 16;
                }
                i28 |= i31;
            }
            i32 = i28;
            i33 = i13 & 4096;
            if (i33 != 0) {
                i35 = i32 | BR.showDescription;
            } else {
                i34 = i32;
                if ((i12 & BR.showDescription) != 0) {
                    if (c6994qI.C(lVar)) {
                        i36 = 256;
                    } else {
                        i36 = 128;
                    }
                    i34 |= i36;
                }
                i35 = i34;
            }
            if ((i14 & 306783379) != 306783378) {
                c6994qI.z0();
                if ((i11 & 1) != 0) {
                    if (i41 != 0) {
                        f12 = 1.0f;
                    } else {
                        f12 = f11;
                    }
                    if (i15 != 0) {
                        str5 = null;
                    } else {
                        str5 = str2;
                    }
                    if (i17 != 0) {
                        strA = com.apple.android.music.common.coil.a.PNG.a();
                    }
                    if (i19 != 0) {
                        interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                    }
                    if (i21 != 0) {
                        colorDrawable2 = null;
                    }
                    if (i23 != 0) {
                        b11 = null;
                    }
                    if ((i13 & 256) != 0) {
                        i37 = i14 & (-234881025);
                        i38 = 1;
                    } else {
                        i37 = i14;
                        i38 = i10;
                    }
                    if (i25 != 0) {
                        list2 = p042bi.x.f36258a;
                    } else {
                        list2 = list;
                    }
                    if (i27 != 0) {
                        cVar2 = null;
                    } else {
                        cVar2 = cVar;
                    }
                    if (i30 != 0) {
                        fVar2 = null;
                    } else {
                        fVar2 = fVar;
                    }
                    if (i33 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    interfaceC5453k3 = interfaceC5453k2;
                    b12 = b11;
                    list3 = list2;
                    cVar3 = cVar2;
                } else {
                    if (i41 != 0) {
                        f12 = 1.0f;
                    } else {
                        f12 = f11;
                    }
                    if (i15 != 0) {
                        str5 = null;
                    } else {
                        str5 = str2;
                    }
                    if (i17 != 0) {
                        strA = com.apple.android.music.common.coil.a.PNG.a();
                    }
                    if (i19 != 0) {
                        interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                    }
                    if (i21 != 0) {
                        colorDrawable2 = null;
                    }
                    if (i23 != 0) {
                        b11 = null;
                    }
                    if ((i13 & 256) != 0) {
                        i37 = i14 & (-234881025);
                        i38 = 1;
                    } else {
                        i37 = i14;
                        i38 = i10;
                    }
                    if (i25 != 0) {
                        list2 = p042bi.x.f36258a;
                    } else {
                        list2 = list;
                    }
                    if (i27 != 0) {
                        cVar2 = null;
                    } else {
                        cVar2 = cVar;
                    }
                    if (i30 != 0) {
                        fVar2 = null;
                    } else {
                        fVar2 = fVar;
                    }
                    if (i33 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    interfaceC5453k3 = interfaceC5453k2;
                    b12 = b11;
                    list3 = list2;
                    cVar3 = cVar2;
                }
                c6994qI.Z();
                float f117 = f12;
                String str1113 = strA;
                String str1114 = str5;
                U0.f fVar17 = fVar2;
                i6.g.a aVarB14 = b((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b), str4, f117, str1114, str1113, fVar17);
                aVarB14.f59620g = p276n6.b.a(list3);
                aVarB14.b(true);
                aVarB14.f59628p = colorDrawable2;
                aVarB14.f59627o = 0;
                aVarB14.f59630r = colorDrawable2;
                aVarB14.f59629q = 0;
                c6994q = c6994qI;
                Y5.r.a(aVarB14.a(), iVar, null, cVar3, lVar2, interfaceC5453k3, b12, i38, c6994q, ((i37 << 6) & 896) | 32816 | ((i35 << 12) & 57344) | ((i35 << 18) & 234881024), (i37 >> 15) & 8078, 51944);
                str6 = str1114;
                strA = str1113;
                fVar3 = fVar17;
                colorDrawable3 = colorDrawable2;
                f13 = f117;
                cVar4 = cVar3;
                lVar3 = lVar2;
                b13 = b12;
                i39 = i38;
                list4 = list3;
                interfaceC5453k4 = interfaceC5453k3;
            } else {
                c6994qI.z0();
                if ((i11 & 1) != 0) {
                    if (i41 != 0) {
                        f12 = 1.0f;
                    } else {
                        f12 = f11;
                    }
                    if (i15 != 0) {
                        str5 = null;
                    } else {
                        str5 = str2;
                    }
                    if (i17 != 0) {
                        strA = com.apple.android.music.common.coil.a.PNG.a();
                    }
                    if (i19 != 0) {
                        interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                    }
                    if (i21 != 0) {
                        colorDrawable2 = null;
                    }
                    if (i23 != 0) {
                        b11 = null;
                    }
                    if ((i13 & 256) != 0) {
                        i37 = i14 & (-234881025);
                        i38 = 1;
                    } else {
                        i37 = i14;
                        i38 = i10;
                    }
                    if (i25 != 0) {
                        list2 = p042bi.x.f36258a;
                    } else {
                        list2 = list;
                    }
                    if (i27 != 0) {
                        cVar2 = null;
                    } else {
                        cVar2 = cVar;
                    }
                    if (i30 != 0) {
                        fVar2 = null;
                    } else {
                        fVar2 = fVar;
                    }
                    if (i33 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    interfaceC5453k3 = interfaceC5453k2;
                    b12 = b11;
                    list3 = list2;
                    cVar3 = cVar2;
                } else {
                    if (i41 != 0) {
                        f12 = 1.0f;
                    } else {
                        f12 = f11;
                    }
                    if (i15 != 0) {
                        str5 = null;
                    } else {
                        str5 = str2;
                    }
                    if (i17 != 0) {
                        strA = com.apple.android.music.common.coil.a.PNG.a();
                    }
                    if (i19 != 0) {
                        interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                    }
                    if (i21 != 0) {
                        colorDrawable2 = null;
                    }
                    if (i23 != 0) {
                        b11 = null;
                    }
                    if ((i13 & 256) != 0) {
                        i37 = i14 & (-234881025);
                        i38 = 1;
                    } else {
                        i37 = i14;
                        i38 = i10;
                    }
                    if (i25 != 0) {
                        list2 = p042bi.x.f36258a;
                    } else {
                        list2 = list;
                    }
                    if (i27 != 0) {
                        cVar2 = null;
                    } else {
                        cVar2 = cVar;
                    }
                    if (i30 != 0) {
                        fVar2 = null;
                    } else {
                        fVar2 = fVar;
                    }
                    if (i33 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    interfaceC5453k3 = interfaceC5453k2;
                    b12 = b11;
                    list3 = list2;
                    cVar3 = cVar2;
                }
                c6994qI.Z();
                float f118 = f12;
                String str1115 = strA;
                String str1116 = str5;
                U0.f fVar18 = fVar2;
                i6.g.a aVarB15 = b((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b), str4, f118, str1116, str1115, fVar18);
                aVarB15.f59620g = p276n6.b.a(list3);
                aVarB15.b(true);
                aVarB15.f59628p = colorDrawable2;
                aVarB15.f59627o = 0;
                aVarB15.f59630r = colorDrawable2;
                aVarB15.f59629q = 0;
                c6994q = c6994qI;
                Y5.r.a(aVarB15.a(), iVar, null, cVar3, lVar2, interfaceC5453k3, b12, i38, c6994q, ((i37 << 6) & 896) | 32816 | ((i35 << 12) & 57344) | ((i35 << 18) & 234881024), (i37 >> 15) & 8078, 51944);
                str6 = str1116;
                strA = str1115;
                fVar3 = fVar18;
                colorDrawable3 = colorDrawable2;
                f13 = f118;
                cVar4 = cVar3;
                lVar3 = lVar2;
                b13 = b12;
                i39 = i38;
                list4 = list3;
                interfaceC5453k4 = interfaceC5453k3;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: Sb.E0
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                        int iM2 = com.apple.android.music.library3.librarypin.o.m(i12);
                        p308oi.l lVar4 = lVar3;
                        int i42 = i13;
                        F0.a(iVar, f13, str, str6, strA, interfaceC5453k4, colorDrawable3, b13, i39, list4, cVar4, fVar3, lVar4, (InterfaceC6988n) obj, iM, iM2, i42);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i14 |= 48;
        f11 = f10;
        if ((i11 & BR.showDescription) == 0) {
            str4 = str;
            if (c6994qI.O(str4)) {
                i40 = 256;
            } else {
                i40 = 128;
            }
            i14 |= i40;
        } else {
            str4 = str;
        }
        i15 = i13 & 8;
        if (i15 != 0) {
            if ((i11 & 3072) == 0) {
                if (c6994qI.O(str2)) {
                    i16 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i16 = 1024;
                }
                i14 |= i16;
            }
            i17 = i13 & 16;
            if (i17 != 0) {
                if ((i11 & 24576) == 0) {
                    strA = str3;
                    if (c6994qI.O(strA)) {
                        i18 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i18 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i14 |= i18;
                }
                i19 = i13 & 32;
                if (i19 != 0) {
                    i14 |= 196608;
                    interfaceC5453k2 = interfaceC5453k;
                } else {
                    interfaceC5453k2 = interfaceC5453k;
                    if ((i11 & 196608) == 0) {
                        if (c6994qI.O(interfaceC5453k2)) {
                            i20 = 131072;
                        } else {
                            i20 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i14 |= i20;
                    }
                }
                i21 = i13 & 64;
                if (i21 != 0) {
                    i14 |= 1572864;
                    colorDrawable2 = colorDrawable;
                } else {
                    colorDrawable2 = colorDrawable;
                    if ((i11 & 1572864) == 0) {
                        if (c6994qI.C(colorDrawable2)) {
                            i22 = 1048576;
                        } else {
                            i22 = 524288;
                        }
                        i14 |= i22;
                    }
                }
                i23 = i13 & 128;
                if (i23 != 0) {
                    i14 |= 12582912;
                    b11 = b10;
                } else {
                    b11 = b10;
                    if ((i11 & 12582912) == 0) {
                        if (c6994qI.O(b11)) {
                            i24 = 8388608;
                        } else {
                            i24 = 4194304;
                        }
                        i14 |= i24;
                    }
                }
                if ((i11 & 100663296) != 0) {
                    i14 |= ((i13 & 256) == 0 || !c6994qI.e(i10)) ? 33554432 : 67108864;
                }
                i25 = i13 & 512;
                if (i25 != 0) {
                    if ((i11 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) == 0) {
                        if (c6994qI.C(list)) {
                            i26 = 536870912;
                        } else {
                            i26 = 268435456;
                        }
                        i14 |= i26;
                    }
                    i27 = i13 & 1024;
                    if (i27 != 0) {
                        i28 = i12 | 6;
                    } else if ((i12 & 6) == 0) {
                        if ((i12 & 8) == 0) {
                            zC = c6994qI.O(cVar);
                        } else {
                            zC = c6994qI.C(cVar);
                        }
                        if (zC) {
                            i29 = 4;
                        } else {
                            i29 = 2;
                        }
                        i28 = i12 | i29;
                    } else {
                        i28 = i12;
                    }
                    i30 = i13 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    if (i30 != 0) {
                        i28 |= 48;
                    } else if ((i12 & 48) != 0) {
                        if (c6994qI.O(fVar)) {
                            i31 = 32;
                        } else {
                            i31 = 16;
                        }
                        i28 |= i31;
                    }
                    i32 = i28;
                    i33 = i13 & 4096;
                    if (i33 != 0) {
                        i35 = i32 | BR.showDescription;
                    } else {
                        i34 = i32;
                        if ((i12 & BR.showDescription) != 0) {
                            if (c6994qI.C(lVar)) {
                                i36 = 256;
                            } else {
                                i36 = 128;
                            }
                            i34 |= i36;
                        }
                        i35 = i34;
                    }
                    if ((i14 & 306783379) != 306783378) {
                        c6994qI.z0();
                        if ((i11 & 1) != 0) {
                            if (i41 != 0) {
                                f12 = 1.0f;
                            } else {
                                f12 = f11;
                            }
                            if (i15 != 0) {
                                str5 = null;
                            } else {
                                str5 = str2;
                            }
                            if (i17 != 0) {
                                strA = com.apple.android.music.common.coil.a.PNG.a();
                            }
                            if (i19 != 0) {
                                interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                            }
                            if (i21 != 0) {
                                colorDrawable2 = null;
                            }
                            if (i23 != 0) {
                                b11 = null;
                            }
                            if ((i13 & 256) != 0) {
                                i37 = i14 & (-234881025);
                                i38 = 1;
                            } else {
                                i37 = i14;
                                i38 = i10;
                            }
                            if (i25 != 0) {
                                list2 = p042bi.x.f36258a;
                            } else {
                                list2 = list;
                            }
                            if (i27 != 0) {
                                cVar2 = null;
                            } else {
                                cVar2 = cVar;
                            }
                            if (i30 != 0) {
                                fVar2 = null;
                            } else {
                                fVar2 = fVar;
                            }
                            if (i33 != 0) {
                                lVar2 = null;
                            } else {
                                lVar2 = lVar;
                            }
                            interfaceC5453k3 = interfaceC5453k2;
                            b12 = b11;
                            list3 = list2;
                            cVar3 = cVar2;
                        } else {
                            if (i41 != 0) {
                                f12 = 1.0f;
                            } else {
                                f12 = f11;
                            }
                            if (i15 != 0) {
                                str5 = null;
                            } else {
                                str5 = str2;
                            }
                            if (i17 != 0) {
                                strA = com.apple.android.music.common.coil.a.PNG.a();
                            }
                            if (i19 != 0) {
                                interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                            }
                            if (i21 != 0) {
                                colorDrawable2 = null;
                            }
                            if (i23 != 0) {
                                b11 = null;
                            }
                            if ((i13 & 256) != 0) {
                                i37 = i14 & (-234881025);
                                i38 = 1;
                            } else {
                                i37 = i14;
                                i38 = i10;
                            }
                            if (i25 != 0) {
                                list2 = p042bi.x.f36258a;
                            } else {
                                list2 = list;
                            }
                            if (i27 != 0) {
                                cVar2 = null;
                            } else {
                                cVar2 = cVar;
                            }
                            if (i30 != 0) {
                                fVar2 = null;
                            } else {
                                fVar2 = fVar;
                            }
                            if (i33 != 0) {
                                lVar2 = null;
                            } else {
                                lVar2 = lVar;
                            }
                            interfaceC5453k3 = interfaceC5453k2;
                            b12 = b11;
                            list3 = list2;
                            cVar3 = cVar2;
                        }
                        c6994qI.Z();
                        float f119 = f12;
                        String str1117 = strA;
                        String str1118 = str5;
                        U0.f fVar19 = fVar2;
                        i6.g.a aVarB16 = b((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b), str4, f119, str1118, str1117, fVar19);
                        aVarB16.f59620g = p276n6.b.a(list3);
                        aVarB16.b(true);
                        aVarB16.f59628p = colorDrawable2;
                        aVarB16.f59627o = 0;
                        aVarB16.f59630r = colorDrawable2;
                        aVarB16.f59629q = 0;
                        c6994q = c6994qI;
                        Y5.r.a(aVarB16.a(), iVar, null, cVar3, lVar2, interfaceC5453k3, b12, i38, c6994q, ((i37 << 6) & 896) | 32816 | ((i35 << 12) & 57344) | ((i35 << 18) & 234881024), (i37 >> 15) & 8078, 51944);
                        str6 = str1118;
                        strA = str1117;
                        fVar3 = fVar19;
                        colorDrawable3 = colorDrawable2;
                        f13 = f119;
                        cVar4 = cVar3;
                        lVar3 = lVar2;
                        b13 = b12;
                        i39 = i38;
                        list4 = list3;
                        interfaceC5453k4 = interfaceC5453k3;
                    } else {
                        c6994qI.z0();
                        if ((i11 & 1) != 0) {
                            if (i41 != 0) {
                                f12 = 1.0f;
                            } else {
                                f12 = f11;
                            }
                            if (i15 != 0) {
                                str5 = null;
                            } else {
                                str5 = str2;
                            }
                            if (i17 != 0) {
                                strA = com.apple.android.music.common.coil.a.PNG.a();
                            }
                            if (i19 != 0) {
                                interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                            }
                            if (i21 != 0) {
                                colorDrawable2 = null;
                            }
                            if (i23 != 0) {
                                b11 = null;
                            }
                            if ((i13 & 256) != 0) {
                                i37 = i14 & (-234881025);
                                i38 = 1;
                            } else {
                                i37 = i14;
                                i38 = i10;
                            }
                            if (i25 != 0) {
                                list2 = p042bi.x.f36258a;
                            } else {
                                list2 = list;
                            }
                            if (i27 != 0) {
                                cVar2 = null;
                            } else {
                                cVar2 = cVar;
                            }
                            if (i30 != 0) {
                                fVar2 = null;
                            } else {
                                fVar2 = fVar;
                            }
                            if (i33 != 0) {
                                lVar2 = null;
                            } else {
                                lVar2 = lVar;
                            }
                            interfaceC5453k3 = interfaceC5453k2;
                            b12 = b11;
                            list3 = list2;
                            cVar3 = cVar2;
                        } else {
                            if (i41 != 0) {
                                f12 = 1.0f;
                            } else {
                                f12 = f11;
                            }
                            if (i15 != 0) {
                                str5 = null;
                            } else {
                                str5 = str2;
                            }
                            if (i17 != 0) {
                                strA = com.apple.android.music.common.coil.a.PNG.a();
                            }
                            if (i19 != 0) {
                                interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                            }
                            if (i21 != 0) {
                                colorDrawable2 = null;
                            }
                            if (i23 != 0) {
                                b11 = null;
                            }
                            if ((i13 & 256) != 0) {
                                i37 = i14 & (-234881025);
                                i38 = 1;
                            } else {
                                i37 = i14;
                                i38 = i10;
                            }
                            if (i25 != 0) {
                                list2 = p042bi.x.f36258a;
                            } else {
                                list2 = list;
                            }
                            if (i27 != 0) {
                                cVar2 = null;
                            } else {
                                cVar2 = cVar;
                            }
                            if (i30 != 0) {
                                fVar2 = null;
                            } else {
                                fVar2 = fVar;
                            }
                            if (i33 != 0) {
                                lVar2 = null;
                            } else {
                                lVar2 = lVar;
                            }
                            interfaceC5453k3 = interfaceC5453k2;
                            b12 = b11;
                            list3 = list2;
                            cVar3 = cVar2;
                        }
                        c6994qI.Z();
                        float f1110 = f12;
                        String str1119 = strA;
                        String str11110 = str5;
                        U0.f fVar110 = fVar2;
                        i6.g.a aVarB17 = b((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b), str4, f1110, str11110, str1119, fVar110);
                        aVarB17.f59620g = p276n6.b.a(list3);
                        aVarB17.b(true);
                        aVarB17.f59628p = colorDrawable2;
                        aVarB17.f59627o = 0;
                        aVarB17.f59630r = colorDrawable2;
                        aVarB17.f59629q = 0;
                        c6994q = c6994qI;
                        Y5.r.a(aVarB17.a(), iVar, null, cVar3, lVar2, interfaceC5453k3, b12, i38, c6994q, ((i37 << 6) & 896) | 32816 | ((i35 << 12) & 57344) | ((i35 << 18) & 234881024), (i37 >> 15) & 8078, 51944);
                        str6 = str11110;
                        strA = str1119;
                        fVar3 = fVar110;
                        colorDrawable3 = colorDrawable2;
                        f13 = f1110;
                        cVar4 = cVar3;
                        lVar3 = lVar2;
                        b13 = b12;
                        i39 = i38;
                        list4 = list3;
                        interfaceC5453k4 = interfaceC5453k3;
                    }
                    s0A0 = c6994q.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p308oi.p() { // from class: Sb.E0
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                                int iM2 = com.apple.android.music.library3.librarypin.o.m(i12);
                                p308oi.l lVar4 = lVar3;
                                int i42 = i13;
                                F0.a(iVar, f13, str, str6, strA, interfaceC5453k4, colorDrawable3, b13, i39, list4, cVar4, fVar3, lVar4, (InterfaceC6988n) obj, iM, iM2, i42);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i14 |= com.google.android.exoplayer2.C.ENCODING_PCM_32BIT;
                i27 = i13 & 1024;
                if (i27 != 0) {
                    i28 = i12 | 6;
                } else if ((i12 & 6) == 0) {
                    if ((i12 & 8) == 0) {
                        zC = c6994qI.O(cVar);
                    } else {
                        zC = c6994qI.C(cVar);
                    }
                    if (zC) {
                        i29 = 4;
                    } else {
                        i29 = 2;
                    }
                    i28 = i12 | i29;
                } else {
                    i28 = i12;
                }
                i30 = i13 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                if (i30 != 0) {
                    i28 |= 48;
                } else if ((i12 & 48) != 0) {
                    if (c6994qI.O(fVar)) {
                        i31 = 32;
                    } else {
                        i31 = 16;
                    }
                    i28 |= i31;
                }
                i32 = i28;
                i33 = i13 & 4096;
                if (i33 != 0) {
                    i35 = i32 | BR.showDescription;
                } else {
                    i34 = i32;
                    if ((i12 & BR.showDescription) != 0) {
                        if (c6994qI.C(lVar)) {
                            i36 = 256;
                        } else {
                            i36 = 128;
                        }
                        i34 |= i36;
                    }
                    i35 = i34;
                }
                if ((i14 & 306783379) != 306783378) {
                    c6994qI.z0();
                    if ((i11 & 1) != 0) {
                        if (i41 != 0) {
                            f12 = 1.0f;
                        } else {
                            f12 = f11;
                        }
                        if (i15 != 0) {
                            str5 = null;
                        } else {
                            str5 = str2;
                        }
                        if (i17 != 0) {
                            strA = com.apple.android.music.common.coil.a.PNG.a();
                        }
                        if (i19 != 0) {
                            interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                        }
                        if (i21 != 0) {
                            colorDrawable2 = null;
                        }
                        if (i23 != 0) {
                            b11 = null;
                        }
                        if ((i13 & 256) != 0) {
                            i37 = i14 & (-234881025);
                            i38 = 1;
                        } else {
                            i37 = i14;
                            i38 = i10;
                        }
                        if (i25 != 0) {
                            list2 = p042bi.x.f36258a;
                        } else {
                            list2 = list;
                        }
                        if (i27 != 0) {
                            cVar2 = null;
                        } else {
                            cVar2 = cVar;
                        }
                        if (i30 != 0) {
                            fVar2 = null;
                        } else {
                            fVar2 = fVar;
                        }
                        if (i33 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        interfaceC5453k3 = interfaceC5453k2;
                        b12 = b11;
                        list3 = list2;
                        cVar3 = cVar2;
                    } else {
                        if (i41 != 0) {
                            f12 = 1.0f;
                        } else {
                            f12 = f11;
                        }
                        if (i15 != 0) {
                            str5 = null;
                        } else {
                            str5 = str2;
                        }
                        if (i17 != 0) {
                            strA = com.apple.android.music.common.coil.a.PNG.a();
                        }
                        if (i19 != 0) {
                            interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                        }
                        if (i21 != 0) {
                            colorDrawable2 = null;
                        }
                        if (i23 != 0) {
                            b11 = null;
                        }
                        if ((i13 & 256) != 0) {
                            i37 = i14 & (-234881025);
                            i38 = 1;
                        } else {
                            i37 = i14;
                            i38 = i10;
                        }
                        if (i25 != 0) {
                            list2 = p042bi.x.f36258a;
                        } else {
                            list2 = list;
                        }
                        if (i27 != 0) {
                            cVar2 = null;
                        } else {
                            cVar2 = cVar;
                        }
                        if (i30 != 0) {
                            fVar2 = null;
                        } else {
                            fVar2 = fVar;
                        }
                        if (i33 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        interfaceC5453k3 = interfaceC5453k2;
                        b12 = b11;
                        list3 = list2;
                        cVar3 = cVar2;
                    }
                    c6994qI.Z();
                    float f1111 = f12;
                    String str11111 = strA;
                    String str11112 = str5;
                    U0.f fVar111 = fVar2;
                    i6.g.a aVarB18 = b((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b), str4, f1111, str11112, str11111, fVar111);
                    aVarB18.f59620g = p276n6.b.a(list3);
                    aVarB18.b(true);
                    aVarB18.f59628p = colorDrawable2;
                    aVarB18.f59627o = 0;
                    aVarB18.f59630r = colorDrawable2;
                    aVarB18.f59629q = 0;
                    c6994q = c6994qI;
                    Y5.r.a(aVarB18.a(), iVar, null, cVar3, lVar2, interfaceC5453k3, b12, i38, c6994q, ((i37 << 6) & 896) | 32816 | ((i35 << 12) & 57344) | ((i35 << 18) & 234881024), (i37 >> 15) & 8078, 51944);
                    str6 = str11112;
                    strA = str11111;
                    fVar3 = fVar111;
                    colorDrawable3 = colorDrawable2;
                    f13 = f1111;
                    cVar4 = cVar3;
                    lVar3 = lVar2;
                    b13 = b12;
                    i39 = i38;
                    list4 = list3;
                    interfaceC5453k4 = interfaceC5453k3;
                } else {
                    c6994qI.z0();
                    if ((i11 & 1) != 0) {
                        if (i41 != 0) {
                            f12 = 1.0f;
                        } else {
                            f12 = f11;
                        }
                        if (i15 != 0) {
                            str5 = null;
                        } else {
                            str5 = str2;
                        }
                        if (i17 != 0) {
                            strA = com.apple.android.music.common.coil.a.PNG.a();
                        }
                        if (i19 != 0) {
                            interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                        }
                        if (i21 != 0) {
                            colorDrawable2 = null;
                        }
                        if (i23 != 0) {
                            b11 = null;
                        }
                        if ((i13 & 256) != 0) {
                            i37 = i14 & (-234881025);
                            i38 = 1;
                        } else {
                            i37 = i14;
                            i38 = i10;
                        }
                        if (i25 != 0) {
                            list2 = p042bi.x.f36258a;
                        } else {
                            list2 = list;
                        }
                        if (i27 != 0) {
                            cVar2 = null;
                        } else {
                            cVar2 = cVar;
                        }
                        if (i30 != 0) {
                            fVar2 = null;
                        } else {
                            fVar2 = fVar;
                        }
                        if (i33 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        interfaceC5453k3 = interfaceC5453k2;
                        b12 = b11;
                        list3 = list2;
                        cVar3 = cVar2;
                    } else {
                        if (i41 != 0) {
                            f12 = 1.0f;
                        } else {
                            f12 = f11;
                        }
                        if (i15 != 0) {
                            str5 = null;
                        } else {
                            str5 = str2;
                        }
                        if (i17 != 0) {
                            strA = com.apple.android.music.common.coil.a.PNG.a();
                        }
                        if (i19 != 0) {
                            interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                        }
                        if (i21 != 0) {
                            colorDrawable2 = null;
                        }
                        if (i23 != 0) {
                            b11 = null;
                        }
                        if ((i13 & 256) != 0) {
                            i37 = i14 & (-234881025);
                            i38 = 1;
                        } else {
                            i37 = i14;
                            i38 = i10;
                        }
                        if (i25 != 0) {
                            list2 = p042bi.x.f36258a;
                        } else {
                            list2 = list;
                        }
                        if (i27 != 0) {
                            cVar2 = null;
                        } else {
                            cVar2 = cVar;
                        }
                        if (i30 != 0) {
                            fVar2 = null;
                        } else {
                            fVar2 = fVar;
                        }
                        if (i33 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        interfaceC5453k3 = interfaceC5453k2;
                        b12 = b11;
                        list3 = list2;
                        cVar3 = cVar2;
                    }
                    c6994qI.Z();
                    float f1112 = f12;
                    String str11113 = strA;
                    String str11114 = str5;
                    U0.f fVar112 = fVar2;
                    i6.g.a aVarB19 = b((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b), str4, f1112, str11114, str11113, fVar112);
                    aVarB19.f59620g = p276n6.b.a(list3);
                    aVarB19.b(true);
                    aVarB19.f59628p = colorDrawable2;
                    aVarB19.f59627o = 0;
                    aVarB19.f59630r = colorDrawable2;
                    aVarB19.f59629q = 0;
                    c6994q = c6994qI;
                    Y5.r.a(aVarB19.a(), iVar, null, cVar3, lVar2, interfaceC5453k3, b12, i38, c6994q, ((i37 << 6) & 896) | 32816 | ((i35 << 12) & 57344) | ((i35 << 18) & 234881024), (i37 >> 15) & 8078, 51944);
                    str6 = str11114;
                    strA = str11113;
                    fVar3 = fVar112;
                    colorDrawable3 = colorDrawable2;
                    f13 = f1112;
                    cVar4 = cVar3;
                    lVar3 = lVar2;
                    b13 = b12;
                    i39 = i38;
                    list4 = list3;
                    interfaceC5453k4 = interfaceC5453k3;
                }
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: Sb.E0
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                            int iM2 = com.apple.android.music.library3.librarypin.o.m(i12);
                            p308oi.l lVar4 = lVar3;
                            int i42 = i13;
                            F0.a(iVar, f13, str, str6, strA, interfaceC5453k4, colorDrawable3, b13, i39, list4, cVar4, fVar3, lVar4, (InterfaceC6988n) obj, iM, iM2, i42);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i14 |= 24576;
            strA = str3;
            i19 = i13 & 32;
            if (i19 != 0) {
                i14 |= 196608;
                interfaceC5453k2 = interfaceC5453k;
            } else {
                interfaceC5453k2 = interfaceC5453k;
                if ((i11 & 196608) == 0) {
                    if (c6994qI.O(interfaceC5453k2)) {
                        i20 = 131072;
                    } else {
                        i20 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i14 |= i20;
                }
            }
            i21 = i13 & 64;
            if (i21 != 0) {
                i14 |= 1572864;
                colorDrawable2 = colorDrawable;
            } else {
                colorDrawable2 = colorDrawable;
                if ((i11 & 1572864) == 0) {
                    if (c6994qI.C(colorDrawable2)) {
                        i22 = 1048576;
                    } else {
                        i22 = 524288;
                    }
                    i14 |= i22;
                }
            }
            i23 = i13 & 128;
            if (i23 != 0) {
                i14 |= 12582912;
                b11 = b10;
            } else {
                b11 = b10;
                if ((i11 & 12582912) == 0) {
                    if (c6994qI.O(b11)) {
                        i24 = 8388608;
                    } else {
                        i24 = 4194304;
                    }
                    i14 |= i24;
                }
            }
            if ((i11 & 100663296) != 0) {
                i14 |= ((i13 & 256) == 0 || !c6994qI.e(i10)) ? 33554432 : 67108864;
            }
            i25 = i13 & 512;
            if (i25 != 0) {
                if ((i11 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) == 0) {
                    if (c6994qI.C(list)) {
                        i26 = 536870912;
                    } else {
                        i26 = 268435456;
                    }
                    i14 |= i26;
                }
                i27 = i13 & 1024;
                if (i27 != 0) {
                    i28 = i12 | 6;
                } else if ((i12 & 6) == 0) {
                    if ((i12 & 8) == 0) {
                        zC = c6994qI.O(cVar);
                    } else {
                        zC = c6994qI.C(cVar);
                    }
                    if (zC) {
                        i29 = 4;
                    } else {
                        i29 = 2;
                    }
                    i28 = i12 | i29;
                } else {
                    i28 = i12;
                }
                i30 = i13 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                if (i30 != 0) {
                    i28 |= 48;
                } else if ((i12 & 48) != 0) {
                    if (c6994qI.O(fVar)) {
                        i31 = 32;
                    } else {
                        i31 = 16;
                    }
                    i28 |= i31;
                }
                i32 = i28;
                i33 = i13 & 4096;
                if (i33 != 0) {
                    i35 = i32 | BR.showDescription;
                } else {
                    i34 = i32;
                    if ((i12 & BR.showDescription) != 0) {
                        if (c6994qI.C(lVar)) {
                            i36 = 256;
                        } else {
                            i36 = 128;
                        }
                        i34 |= i36;
                    }
                    i35 = i34;
                }
                if ((i14 & 306783379) != 306783378) {
                    c6994qI.z0();
                    if ((i11 & 1) != 0) {
                        if (i41 != 0) {
                            f12 = 1.0f;
                        } else {
                            f12 = f11;
                        }
                        if (i15 != 0) {
                            str5 = null;
                        } else {
                            str5 = str2;
                        }
                        if (i17 != 0) {
                            strA = com.apple.android.music.common.coil.a.PNG.a();
                        }
                        if (i19 != 0) {
                            interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                        }
                        if (i21 != 0) {
                            colorDrawable2 = null;
                        }
                        if (i23 != 0) {
                            b11 = null;
                        }
                        if ((i13 & 256) != 0) {
                            i37 = i14 & (-234881025);
                            i38 = 1;
                        } else {
                            i37 = i14;
                            i38 = i10;
                        }
                        if (i25 != 0) {
                            list2 = p042bi.x.f36258a;
                        } else {
                            list2 = list;
                        }
                        if (i27 != 0) {
                            cVar2 = null;
                        } else {
                            cVar2 = cVar;
                        }
                        if (i30 != 0) {
                            fVar2 = null;
                        } else {
                            fVar2 = fVar;
                        }
                        if (i33 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        interfaceC5453k3 = interfaceC5453k2;
                        b12 = b11;
                        list3 = list2;
                        cVar3 = cVar2;
                    } else {
                        if (i41 != 0) {
                            f12 = 1.0f;
                        } else {
                            f12 = f11;
                        }
                        if (i15 != 0) {
                            str5 = null;
                        } else {
                            str5 = str2;
                        }
                        if (i17 != 0) {
                            strA = com.apple.android.music.common.coil.a.PNG.a();
                        }
                        if (i19 != 0) {
                            interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                        }
                        if (i21 != 0) {
                            colorDrawable2 = null;
                        }
                        if (i23 != 0) {
                            b11 = null;
                        }
                        if ((i13 & 256) != 0) {
                            i37 = i14 & (-234881025);
                            i38 = 1;
                        } else {
                            i37 = i14;
                            i38 = i10;
                        }
                        if (i25 != 0) {
                            list2 = p042bi.x.f36258a;
                        } else {
                            list2 = list;
                        }
                        if (i27 != 0) {
                            cVar2 = null;
                        } else {
                            cVar2 = cVar;
                        }
                        if (i30 != 0) {
                            fVar2 = null;
                        } else {
                            fVar2 = fVar;
                        }
                        if (i33 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        interfaceC5453k3 = interfaceC5453k2;
                        b12 = b11;
                        list3 = list2;
                        cVar3 = cVar2;
                    }
                    c6994qI.Z();
                    float f1113 = f12;
                    String str11115 = strA;
                    String str11116 = str5;
                    U0.f fVar113 = fVar2;
                    i6.g.a aVarB110 = b((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b), str4, f1113, str11116, str11115, fVar113);
                    aVarB110.f59620g = p276n6.b.a(list3);
                    aVarB110.b(true);
                    aVarB110.f59628p = colorDrawable2;
                    aVarB110.f59627o = 0;
                    aVarB110.f59630r = colorDrawable2;
                    aVarB110.f59629q = 0;
                    c6994q = c6994qI;
                    Y5.r.a(aVarB110.a(), iVar, null, cVar3, lVar2, interfaceC5453k3, b12, i38, c6994q, ((i37 << 6) & 896) | 32816 | ((i35 << 12) & 57344) | ((i35 << 18) & 234881024), (i37 >> 15) & 8078, 51944);
                    str6 = str11116;
                    strA = str11115;
                    fVar3 = fVar113;
                    colorDrawable3 = colorDrawable2;
                    f13 = f1113;
                    cVar4 = cVar3;
                    lVar3 = lVar2;
                    b13 = b12;
                    i39 = i38;
                    list4 = list3;
                    interfaceC5453k4 = interfaceC5453k3;
                } else {
                    c6994qI.z0();
                    if ((i11 & 1) != 0) {
                        if (i41 != 0) {
                            f12 = 1.0f;
                        } else {
                            f12 = f11;
                        }
                        if (i15 != 0) {
                            str5 = null;
                        } else {
                            str5 = str2;
                        }
                        if (i17 != 0) {
                            strA = com.apple.android.music.common.coil.a.PNG.a();
                        }
                        if (i19 != 0) {
                            interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                        }
                        if (i21 != 0) {
                            colorDrawable2 = null;
                        }
                        if (i23 != 0) {
                            b11 = null;
                        }
                        if ((i13 & 256) != 0) {
                            i37 = i14 & (-234881025);
                            i38 = 1;
                        } else {
                            i37 = i14;
                            i38 = i10;
                        }
                        if (i25 != 0) {
                            list2 = p042bi.x.f36258a;
                        } else {
                            list2 = list;
                        }
                        if (i27 != 0) {
                            cVar2 = null;
                        } else {
                            cVar2 = cVar;
                        }
                        if (i30 != 0) {
                            fVar2 = null;
                        } else {
                            fVar2 = fVar;
                        }
                        if (i33 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        interfaceC5453k3 = interfaceC5453k2;
                        b12 = b11;
                        list3 = list2;
                        cVar3 = cVar2;
                    } else {
                        if (i41 != 0) {
                            f12 = 1.0f;
                        } else {
                            f12 = f11;
                        }
                        if (i15 != 0) {
                            str5 = null;
                        } else {
                            str5 = str2;
                        }
                        if (i17 != 0) {
                            strA = com.apple.android.music.common.coil.a.PNG.a();
                        }
                        if (i19 != 0) {
                            interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                        }
                        if (i21 != 0) {
                            colorDrawable2 = null;
                        }
                        if (i23 != 0) {
                            b11 = null;
                        }
                        if ((i13 & 256) != 0) {
                            i37 = i14 & (-234881025);
                            i38 = 1;
                        } else {
                            i37 = i14;
                            i38 = i10;
                        }
                        if (i25 != 0) {
                            list2 = p042bi.x.f36258a;
                        } else {
                            list2 = list;
                        }
                        if (i27 != 0) {
                            cVar2 = null;
                        } else {
                            cVar2 = cVar;
                        }
                        if (i30 != 0) {
                            fVar2 = null;
                        } else {
                            fVar2 = fVar;
                        }
                        if (i33 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        interfaceC5453k3 = interfaceC5453k2;
                        b12 = b11;
                        list3 = list2;
                        cVar3 = cVar2;
                    }
                    c6994qI.Z();
                    float f1114 = f12;
                    String str11117 = strA;
                    String str11118 = str5;
                    U0.f fVar114 = fVar2;
                    i6.g.a aVarB111 = b((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b), str4, f1114, str11118, str11117, fVar114);
                    aVarB111.f59620g = p276n6.b.a(list3);
                    aVarB111.b(true);
                    aVarB111.f59628p = colorDrawable2;
                    aVarB111.f59627o = 0;
                    aVarB111.f59630r = colorDrawable2;
                    aVarB111.f59629q = 0;
                    c6994q = c6994qI;
                    Y5.r.a(aVarB111.a(), iVar, null, cVar3, lVar2, interfaceC5453k3, b12, i38, c6994q, ((i37 << 6) & 896) | 32816 | ((i35 << 12) & 57344) | ((i35 << 18) & 234881024), (i37 >> 15) & 8078, 51944);
                    str6 = str11118;
                    strA = str11117;
                    fVar3 = fVar114;
                    colorDrawable3 = colorDrawable2;
                    f13 = f1114;
                    cVar4 = cVar3;
                    lVar3 = lVar2;
                    b13 = b12;
                    i39 = i38;
                    list4 = list3;
                    interfaceC5453k4 = interfaceC5453k3;
                }
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: Sb.E0
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                            int iM2 = com.apple.android.music.library3.librarypin.o.m(i12);
                            p308oi.l lVar4 = lVar3;
                            int i42 = i13;
                            F0.a(iVar, f13, str, str6, strA, interfaceC5453k4, colorDrawable3, b13, i39, list4, cVar4, fVar3, lVar4, (InterfaceC6988n) obj, iM, iM2, i42);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i14 |= com.google.android.exoplayer2.C.ENCODING_PCM_32BIT;
            i27 = i13 & 1024;
            if (i27 != 0) {
                i28 = i12 | 6;
            } else if ((i12 & 6) == 0) {
                if ((i12 & 8) == 0) {
                    zC = c6994qI.O(cVar);
                } else {
                    zC = c6994qI.C(cVar);
                }
                if (zC) {
                    i29 = 4;
                } else {
                    i29 = 2;
                }
                i28 = i12 | i29;
            } else {
                i28 = i12;
            }
            i30 = i13 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            if (i30 != 0) {
                i28 |= 48;
            } else if ((i12 & 48) != 0) {
                if (c6994qI.O(fVar)) {
                    i31 = 32;
                } else {
                    i31 = 16;
                }
                i28 |= i31;
            }
            i32 = i28;
            i33 = i13 & 4096;
            if (i33 != 0) {
                i35 = i32 | BR.showDescription;
            } else {
                i34 = i32;
                if ((i12 & BR.showDescription) != 0) {
                    if (c6994qI.C(lVar)) {
                        i36 = 256;
                    } else {
                        i36 = 128;
                    }
                    i34 |= i36;
                }
                i35 = i34;
            }
            if ((i14 & 306783379) != 306783378) {
                c6994qI.z0();
                if ((i11 & 1) != 0) {
                    if (i41 != 0) {
                        f12 = 1.0f;
                    } else {
                        f12 = f11;
                    }
                    if (i15 != 0) {
                        str5 = null;
                    } else {
                        str5 = str2;
                    }
                    if (i17 != 0) {
                        strA = com.apple.android.music.common.coil.a.PNG.a();
                    }
                    if (i19 != 0) {
                        interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                    }
                    if (i21 != 0) {
                        colorDrawable2 = null;
                    }
                    if (i23 != 0) {
                        b11 = null;
                    }
                    if ((i13 & 256) != 0) {
                        i37 = i14 & (-234881025);
                        i38 = 1;
                    } else {
                        i37 = i14;
                        i38 = i10;
                    }
                    if (i25 != 0) {
                        list2 = p042bi.x.f36258a;
                    } else {
                        list2 = list;
                    }
                    if (i27 != 0) {
                        cVar2 = null;
                    } else {
                        cVar2 = cVar;
                    }
                    if (i30 != 0) {
                        fVar2 = null;
                    } else {
                        fVar2 = fVar;
                    }
                    if (i33 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    interfaceC5453k3 = interfaceC5453k2;
                    b12 = b11;
                    list3 = list2;
                    cVar3 = cVar2;
                } else {
                    if (i41 != 0) {
                        f12 = 1.0f;
                    } else {
                        f12 = f11;
                    }
                    if (i15 != 0) {
                        str5 = null;
                    } else {
                        str5 = str2;
                    }
                    if (i17 != 0) {
                        strA = com.apple.android.music.common.coil.a.PNG.a();
                    }
                    if (i19 != 0) {
                        interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                    }
                    if (i21 != 0) {
                        colorDrawable2 = null;
                    }
                    if (i23 != 0) {
                        b11 = null;
                    }
                    if ((i13 & 256) != 0) {
                        i37 = i14 & (-234881025);
                        i38 = 1;
                    } else {
                        i37 = i14;
                        i38 = i10;
                    }
                    if (i25 != 0) {
                        list2 = p042bi.x.f36258a;
                    } else {
                        list2 = list;
                    }
                    if (i27 != 0) {
                        cVar2 = null;
                    } else {
                        cVar2 = cVar;
                    }
                    if (i30 != 0) {
                        fVar2 = null;
                    } else {
                        fVar2 = fVar;
                    }
                    if (i33 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    interfaceC5453k3 = interfaceC5453k2;
                    b12 = b11;
                    list3 = list2;
                    cVar3 = cVar2;
                }
                c6994qI.Z();
                float f1115 = f12;
                String str11119 = strA;
                String str111110 = str5;
                U0.f fVar115 = fVar2;
                i6.g.a aVarB112 = b((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b), str4, f1115, str111110, str11119, fVar115);
                aVarB112.f59620g = p276n6.b.a(list3);
                aVarB112.b(true);
                aVarB112.f59628p = colorDrawable2;
                aVarB112.f59627o = 0;
                aVarB112.f59630r = colorDrawable2;
                aVarB112.f59629q = 0;
                c6994q = c6994qI;
                Y5.r.a(aVarB112.a(), iVar, null, cVar3, lVar2, interfaceC5453k3, b12, i38, c6994q, ((i37 << 6) & 896) | 32816 | ((i35 << 12) & 57344) | ((i35 << 18) & 234881024), (i37 >> 15) & 8078, 51944);
                str6 = str111110;
                strA = str11119;
                fVar3 = fVar115;
                colorDrawable3 = colorDrawable2;
                f13 = f1115;
                cVar4 = cVar3;
                lVar3 = lVar2;
                b13 = b12;
                i39 = i38;
                list4 = list3;
                interfaceC5453k4 = interfaceC5453k3;
            } else {
                c6994qI.z0();
                if ((i11 & 1) != 0) {
                    if (i41 != 0) {
                        f12 = 1.0f;
                    } else {
                        f12 = f11;
                    }
                    if (i15 != 0) {
                        str5 = null;
                    } else {
                        str5 = str2;
                    }
                    if (i17 != 0) {
                        strA = com.apple.android.music.common.coil.a.PNG.a();
                    }
                    if (i19 != 0) {
                        interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                    }
                    if (i21 != 0) {
                        colorDrawable2 = null;
                    }
                    if (i23 != 0) {
                        b11 = null;
                    }
                    if ((i13 & 256) != 0) {
                        i37 = i14 & (-234881025);
                        i38 = 1;
                    } else {
                        i37 = i14;
                        i38 = i10;
                    }
                    if (i25 != 0) {
                        list2 = p042bi.x.f36258a;
                    } else {
                        list2 = list;
                    }
                    if (i27 != 0) {
                        cVar2 = null;
                    } else {
                        cVar2 = cVar;
                    }
                    if (i30 != 0) {
                        fVar2 = null;
                    } else {
                        fVar2 = fVar;
                    }
                    if (i33 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    interfaceC5453k3 = interfaceC5453k2;
                    b12 = b11;
                    list3 = list2;
                    cVar3 = cVar2;
                } else {
                    if (i41 != 0) {
                        f12 = 1.0f;
                    } else {
                        f12 = f11;
                    }
                    if (i15 != 0) {
                        str5 = null;
                    } else {
                        str5 = str2;
                    }
                    if (i17 != 0) {
                        strA = com.apple.android.music.common.coil.a.PNG.a();
                    }
                    if (i19 != 0) {
                        interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                    }
                    if (i21 != 0) {
                        colorDrawable2 = null;
                    }
                    if (i23 != 0) {
                        b11 = null;
                    }
                    if ((i13 & 256) != 0) {
                        i37 = i14 & (-234881025);
                        i38 = 1;
                    } else {
                        i37 = i14;
                        i38 = i10;
                    }
                    if (i25 != 0) {
                        list2 = p042bi.x.f36258a;
                    } else {
                        list2 = list;
                    }
                    if (i27 != 0) {
                        cVar2 = null;
                    } else {
                        cVar2 = cVar;
                    }
                    if (i30 != 0) {
                        fVar2 = null;
                    } else {
                        fVar2 = fVar;
                    }
                    if (i33 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    interfaceC5453k3 = interfaceC5453k2;
                    b12 = b11;
                    list3 = list2;
                    cVar3 = cVar2;
                }
                c6994qI.Z();
                float f1116 = f12;
                String str111111 = strA;
                String str111112 = str5;
                U0.f fVar116 = fVar2;
                i6.g.a aVarB113 = b((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b), str4, f1116, str111112, str111111, fVar116);
                aVarB113.f59620g = p276n6.b.a(list3);
                aVarB113.b(true);
                aVarB113.f59628p = colorDrawable2;
                aVarB113.f59627o = 0;
                aVarB113.f59630r = colorDrawable2;
                aVarB113.f59629q = 0;
                c6994q = c6994qI;
                Y5.r.a(aVarB113.a(), iVar, null, cVar3, lVar2, interfaceC5453k3, b12, i38, c6994q, ((i37 << 6) & 896) | 32816 | ((i35 << 12) & 57344) | ((i35 << 18) & 234881024), (i37 >> 15) & 8078, 51944);
                str6 = str111112;
                strA = str111111;
                fVar3 = fVar116;
                colorDrawable3 = colorDrawable2;
                f13 = f1116;
                cVar4 = cVar3;
                lVar3 = lVar2;
                b13 = b12;
                i39 = i38;
                list4 = list3;
                interfaceC5453k4 = interfaceC5453k3;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: Sb.E0
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                        int iM2 = com.apple.android.music.library3.librarypin.o.m(i12);
                        p308oi.l lVar4 = lVar3;
                        int i42 = i13;
                        F0.a(iVar, f13, str, str6, strA, interfaceC5453k4, colorDrawable3, b13, i39, list4, cVar4, fVar3, lVar4, (InterfaceC6988n) obj, iM, iM2, i42);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i14 |= 3072;
        i17 = i13 & 16;
        if (i17 != 0) {
            if ((i11 & 24576) == 0) {
                strA = str3;
                if (c6994qI.O(strA)) {
                    i18 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i18 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                }
                i14 |= i18;
            }
            i19 = i13 & 32;
            if (i19 != 0) {
                i14 |= 196608;
                interfaceC5453k2 = interfaceC5453k;
            } else {
                interfaceC5453k2 = interfaceC5453k;
                if ((i11 & 196608) == 0) {
                    if (c6994qI.O(interfaceC5453k2)) {
                        i20 = 131072;
                    } else {
                        i20 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i14 |= i20;
                }
            }
            i21 = i13 & 64;
            if (i21 != 0) {
                i14 |= 1572864;
                colorDrawable2 = colorDrawable;
            } else {
                colorDrawable2 = colorDrawable;
                if ((i11 & 1572864) == 0) {
                    if (c6994qI.C(colorDrawable2)) {
                        i22 = 1048576;
                    } else {
                        i22 = 524288;
                    }
                    i14 |= i22;
                }
            }
            i23 = i13 & 128;
            if (i23 != 0) {
                i14 |= 12582912;
                b11 = b10;
            } else {
                b11 = b10;
                if ((i11 & 12582912) == 0) {
                    if (c6994qI.O(b11)) {
                        i24 = 8388608;
                    } else {
                        i24 = 4194304;
                    }
                    i14 |= i24;
                }
            }
            if ((i11 & 100663296) != 0) {
                i14 |= ((i13 & 256) == 0 || !c6994qI.e(i10)) ? 33554432 : 67108864;
            }
            i25 = i13 & 512;
            if (i25 != 0) {
                if ((i11 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) == 0) {
                    if (c6994qI.C(list)) {
                        i26 = 536870912;
                    } else {
                        i26 = 268435456;
                    }
                    i14 |= i26;
                }
                i27 = i13 & 1024;
                if (i27 != 0) {
                    i28 = i12 | 6;
                } else if ((i12 & 6) == 0) {
                    if ((i12 & 8) == 0) {
                        zC = c6994qI.O(cVar);
                    } else {
                        zC = c6994qI.C(cVar);
                    }
                    if (zC) {
                        i29 = 4;
                    } else {
                        i29 = 2;
                    }
                    i28 = i12 | i29;
                } else {
                    i28 = i12;
                }
                i30 = i13 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                if (i30 != 0) {
                    i28 |= 48;
                } else if ((i12 & 48) != 0) {
                    if (c6994qI.O(fVar)) {
                        i31 = 32;
                    } else {
                        i31 = 16;
                    }
                    i28 |= i31;
                }
                i32 = i28;
                i33 = i13 & 4096;
                if (i33 != 0) {
                    i35 = i32 | BR.showDescription;
                } else {
                    i34 = i32;
                    if ((i12 & BR.showDescription) != 0) {
                        if (c6994qI.C(lVar)) {
                            i36 = 256;
                        } else {
                            i36 = 128;
                        }
                        i34 |= i36;
                    }
                    i35 = i34;
                }
                if ((i14 & 306783379) != 306783378) {
                    c6994qI.z0();
                    if ((i11 & 1) != 0) {
                        if (i41 != 0) {
                            f12 = 1.0f;
                        } else {
                            f12 = f11;
                        }
                        if (i15 != 0) {
                            str5 = null;
                        } else {
                            str5 = str2;
                        }
                        if (i17 != 0) {
                            strA = com.apple.android.music.common.coil.a.PNG.a();
                        }
                        if (i19 != 0) {
                            interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                        }
                        if (i21 != 0) {
                            colorDrawable2 = null;
                        }
                        if (i23 != 0) {
                            b11 = null;
                        }
                        if ((i13 & 256) != 0) {
                            i37 = i14 & (-234881025);
                            i38 = 1;
                        } else {
                            i37 = i14;
                            i38 = i10;
                        }
                        if (i25 != 0) {
                            list2 = p042bi.x.f36258a;
                        } else {
                            list2 = list;
                        }
                        if (i27 != 0) {
                            cVar2 = null;
                        } else {
                            cVar2 = cVar;
                        }
                        if (i30 != 0) {
                            fVar2 = null;
                        } else {
                            fVar2 = fVar;
                        }
                        if (i33 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        interfaceC5453k3 = interfaceC5453k2;
                        b12 = b11;
                        list3 = list2;
                        cVar3 = cVar2;
                    } else {
                        if (i41 != 0) {
                            f12 = 1.0f;
                        } else {
                            f12 = f11;
                        }
                        if (i15 != 0) {
                            str5 = null;
                        } else {
                            str5 = str2;
                        }
                        if (i17 != 0) {
                            strA = com.apple.android.music.common.coil.a.PNG.a();
                        }
                        if (i19 != 0) {
                            interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                        }
                        if (i21 != 0) {
                            colorDrawable2 = null;
                        }
                        if (i23 != 0) {
                            b11 = null;
                        }
                        if ((i13 & 256) != 0) {
                            i37 = i14 & (-234881025);
                            i38 = 1;
                        } else {
                            i37 = i14;
                            i38 = i10;
                        }
                        if (i25 != 0) {
                            list2 = p042bi.x.f36258a;
                        } else {
                            list2 = list;
                        }
                        if (i27 != 0) {
                            cVar2 = null;
                        } else {
                            cVar2 = cVar;
                        }
                        if (i30 != 0) {
                            fVar2 = null;
                        } else {
                            fVar2 = fVar;
                        }
                        if (i33 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        interfaceC5453k3 = interfaceC5453k2;
                        b12 = b11;
                        list3 = list2;
                        cVar3 = cVar2;
                    }
                    c6994qI.Z();
                    float f1117 = f12;
                    String str111113 = strA;
                    String str111114 = str5;
                    U0.f fVar117 = fVar2;
                    i6.g.a aVarB114 = b((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b), str4, f1117, str111114, str111113, fVar117);
                    aVarB114.f59620g = p276n6.b.a(list3);
                    aVarB114.b(true);
                    aVarB114.f59628p = colorDrawable2;
                    aVarB114.f59627o = 0;
                    aVarB114.f59630r = colorDrawable2;
                    aVarB114.f59629q = 0;
                    c6994q = c6994qI;
                    Y5.r.a(aVarB114.a(), iVar, null, cVar3, lVar2, interfaceC5453k3, b12, i38, c6994q, ((i37 << 6) & 896) | 32816 | ((i35 << 12) & 57344) | ((i35 << 18) & 234881024), (i37 >> 15) & 8078, 51944);
                    str6 = str111114;
                    strA = str111113;
                    fVar3 = fVar117;
                    colorDrawable3 = colorDrawable2;
                    f13 = f1117;
                    cVar4 = cVar3;
                    lVar3 = lVar2;
                    b13 = b12;
                    i39 = i38;
                    list4 = list3;
                    interfaceC5453k4 = interfaceC5453k3;
                } else {
                    c6994qI.z0();
                    if ((i11 & 1) != 0) {
                        if (i41 != 0) {
                            f12 = 1.0f;
                        } else {
                            f12 = f11;
                        }
                        if (i15 != 0) {
                            str5 = null;
                        } else {
                            str5 = str2;
                        }
                        if (i17 != 0) {
                            strA = com.apple.android.music.common.coil.a.PNG.a();
                        }
                        if (i19 != 0) {
                            interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                        }
                        if (i21 != 0) {
                            colorDrawable2 = null;
                        }
                        if (i23 != 0) {
                            b11 = null;
                        }
                        if ((i13 & 256) != 0) {
                            i37 = i14 & (-234881025);
                            i38 = 1;
                        } else {
                            i37 = i14;
                            i38 = i10;
                        }
                        if (i25 != 0) {
                            list2 = p042bi.x.f36258a;
                        } else {
                            list2 = list;
                        }
                        if (i27 != 0) {
                            cVar2 = null;
                        } else {
                            cVar2 = cVar;
                        }
                        if (i30 != 0) {
                            fVar2 = null;
                        } else {
                            fVar2 = fVar;
                        }
                        if (i33 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        interfaceC5453k3 = interfaceC5453k2;
                        b12 = b11;
                        list3 = list2;
                        cVar3 = cVar2;
                    } else {
                        if (i41 != 0) {
                            f12 = 1.0f;
                        } else {
                            f12 = f11;
                        }
                        if (i15 != 0) {
                            str5 = null;
                        } else {
                            str5 = str2;
                        }
                        if (i17 != 0) {
                            strA = com.apple.android.music.common.coil.a.PNG.a();
                        }
                        if (i19 != 0) {
                            interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                        }
                        if (i21 != 0) {
                            colorDrawable2 = null;
                        }
                        if (i23 != 0) {
                            b11 = null;
                        }
                        if ((i13 & 256) != 0) {
                            i37 = i14 & (-234881025);
                            i38 = 1;
                        } else {
                            i37 = i14;
                            i38 = i10;
                        }
                        if (i25 != 0) {
                            list2 = p042bi.x.f36258a;
                        } else {
                            list2 = list;
                        }
                        if (i27 != 0) {
                            cVar2 = null;
                        } else {
                            cVar2 = cVar;
                        }
                        if (i30 != 0) {
                            fVar2 = null;
                        } else {
                            fVar2 = fVar;
                        }
                        if (i33 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        interfaceC5453k3 = interfaceC5453k2;
                        b12 = b11;
                        list3 = list2;
                        cVar3 = cVar2;
                    }
                    c6994qI.Z();
                    float f1118 = f12;
                    String str111115 = strA;
                    String str111116 = str5;
                    U0.f fVar118 = fVar2;
                    i6.g.a aVarB115 = b((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b), str4, f1118, str111116, str111115, fVar118);
                    aVarB115.f59620g = p276n6.b.a(list3);
                    aVarB115.b(true);
                    aVarB115.f59628p = colorDrawable2;
                    aVarB115.f59627o = 0;
                    aVarB115.f59630r = colorDrawable2;
                    aVarB115.f59629q = 0;
                    c6994q = c6994qI;
                    Y5.r.a(aVarB115.a(), iVar, null, cVar3, lVar2, interfaceC5453k3, b12, i38, c6994q, ((i37 << 6) & 896) | 32816 | ((i35 << 12) & 57344) | ((i35 << 18) & 234881024), (i37 >> 15) & 8078, 51944);
                    str6 = str111116;
                    strA = str111115;
                    fVar3 = fVar118;
                    colorDrawable3 = colorDrawable2;
                    f13 = f1118;
                    cVar4 = cVar3;
                    lVar3 = lVar2;
                    b13 = b12;
                    i39 = i38;
                    list4 = list3;
                    interfaceC5453k4 = interfaceC5453k3;
                }
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: Sb.E0
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                            int iM2 = com.apple.android.music.library3.librarypin.o.m(i12);
                            p308oi.l lVar4 = lVar3;
                            int i42 = i13;
                            F0.a(iVar, f13, str, str6, strA, interfaceC5453k4, colorDrawable3, b13, i39, list4, cVar4, fVar3, lVar4, (InterfaceC6988n) obj, iM, iM2, i42);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i14 |= com.google.android.exoplayer2.C.ENCODING_PCM_32BIT;
            i27 = i13 & 1024;
            if (i27 != 0) {
                i28 = i12 | 6;
            } else if ((i12 & 6) == 0) {
                if ((i12 & 8) == 0) {
                    zC = c6994qI.O(cVar);
                } else {
                    zC = c6994qI.C(cVar);
                }
                if (zC) {
                    i29 = 4;
                } else {
                    i29 = 2;
                }
                i28 = i12 | i29;
            } else {
                i28 = i12;
            }
            i30 = i13 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            if (i30 != 0) {
                i28 |= 48;
            } else if ((i12 & 48) != 0) {
                if (c6994qI.O(fVar)) {
                    i31 = 32;
                } else {
                    i31 = 16;
                }
                i28 |= i31;
            }
            i32 = i28;
            i33 = i13 & 4096;
            if (i33 != 0) {
                i35 = i32 | BR.showDescription;
            } else {
                i34 = i32;
                if ((i12 & BR.showDescription) != 0) {
                    if (c6994qI.C(lVar)) {
                        i36 = 256;
                    } else {
                        i36 = 128;
                    }
                    i34 |= i36;
                }
                i35 = i34;
            }
            if ((i14 & 306783379) != 306783378) {
                c6994qI.z0();
                if ((i11 & 1) != 0) {
                    if (i41 != 0) {
                        f12 = 1.0f;
                    } else {
                        f12 = f11;
                    }
                    if (i15 != 0) {
                        str5 = null;
                    } else {
                        str5 = str2;
                    }
                    if (i17 != 0) {
                        strA = com.apple.android.music.common.coil.a.PNG.a();
                    }
                    if (i19 != 0) {
                        interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                    }
                    if (i21 != 0) {
                        colorDrawable2 = null;
                    }
                    if (i23 != 0) {
                        b11 = null;
                    }
                    if ((i13 & 256) != 0) {
                        i37 = i14 & (-234881025);
                        i38 = 1;
                    } else {
                        i37 = i14;
                        i38 = i10;
                    }
                    if (i25 != 0) {
                        list2 = p042bi.x.f36258a;
                    } else {
                        list2 = list;
                    }
                    if (i27 != 0) {
                        cVar2 = null;
                    } else {
                        cVar2 = cVar;
                    }
                    if (i30 != 0) {
                        fVar2 = null;
                    } else {
                        fVar2 = fVar;
                    }
                    if (i33 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    interfaceC5453k3 = interfaceC5453k2;
                    b12 = b11;
                    list3 = list2;
                    cVar3 = cVar2;
                } else {
                    if (i41 != 0) {
                        f12 = 1.0f;
                    } else {
                        f12 = f11;
                    }
                    if (i15 != 0) {
                        str5 = null;
                    } else {
                        str5 = str2;
                    }
                    if (i17 != 0) {
                        strA = com.apple.android.music.common.coil.a.PNG.a();
                    }
                    if (i19 != 0) {
                        interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                    }
                    if (i21 != 0) {
                        colorDrawable2 = null;
                    }
                    if (i23 != 0) {
                        b11 = null;
                    }
                    if ((i13 & 256) != 0) {
                        i37 = i14 & (-234881025);
                        i38 = 1;
                    } else {
                        i37 = i14;
                        i38 = i10;
                    }
                    if (i25 != 0) {
                        list2 = p042bi.x.f36258a;
                    } else {
                        list2 = list;
                    }
                    if (i27 != 0) {
                        cVar2 = null;
                    } else {
                        cVar2 = cVar;
                    }
                    if (i30 != 0) {
                        fVar2 = null;
                    } else {
                        fVar2 = fVar;
                    }
                    if (i33 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    interfaceC5453k3 = interfaceC5453k2;
                    b12 = b11;
                    list3 = list2;
                    cVar3 = cVar2;
                }
                c6994qI.Z();
                float f1119 = f12;
                String str111117 = strA;
                String str111118 = str5;
                U0.f fVar119 = fVar2;
                i6.g.a aVarB116 = b((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b), str4, f1119, str111118, str111117, fVar119);
                aVarB116.f59620g = p276n6.b.a(list3);
                aVarB116.b(true);
                aVarB116.f59628p = colorDrawable2;
                aVarB116.f59627o = 0;
                aVarB116.f59630r = colorDrawable2;
                aVarB116.f59629q = 0;
                c6994q = c6994qI;
                Y5.r.a(aVarB116.a(), iVar, null, cVar3, lVar2, interfaceC5453k3, b12, i38, c6994q, ((i37 << 6) & 896) | 32816 | ((i35 << 12) & 57344) | ((i35 << 18) & 234881024), (i37 >> 15) & 8078, 51944);
                str6 = str111118;
                strA = str111117;
                fVar3 = fVar119;
                colorDrawable3 = colorDrawable2;
                f13 = f1119;
                cVar4 = cVar3;
                lVar3 = lVar2;
                b13 = b12;
                i39 = i38;
                list4 = list3;
                interfaceC5453k4 = interfaceC5453k3;
            } else {
                c6994qI.z0();
                if ((i11 & 1) != 0) {
                    if (i41 != 0) {
                        f12 = 1.0f;
                    } else {
                        f12 = f11;
                    }
                    if (i15 != 0) {
                        str5 = null;
                    } else {
                        str5 = str2;
                    }
                    if (i17 != 0) {
                        strA = com.apple.android.music.common.coil.a.PNG.a();
                    }
                    if (i19 != 0) {
                        interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                    }
                    if (i21 != 0) {
                        colorDrawable2 = null;
                    }
                    if (i23 != 0) {
                        b11 = null;
                    }
                    if ((i13 & 256) != 0) {
                        i37 = i14 & (-234881025);
                        i38 = 1;
                    } else {
                        i37 = i14;
                        i38 = i10;
                    }
                    if (i25 != 0) {
                        list2 = p042bi.x.f36258a;
                    } else {
                        list2 = list;
                    }
                    if (i27 != 0) {
                        cVar2 = null;
                    } else {
                        cVar2 = cVar;
                    }
                    if (i30 != 0) {
                        fVar2 = null;
                    } else {
                        fVar2 = fVar;
                    }
                    if (i33 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    interfaceC5453k3 = interfaceC5453k2;
                    b12 = b11;
                    list3 = list2;
                    cVar3 = cVar2;
                } else {
                    if (i41 != 0) {
                        f12 = 1.0f;
                    } else {
                        f12 = f11;
                    }
                    if (i15 != 0) {
                        str5 = null;
                    } else {
                        str5 = str2;
                    }
                    if (i17 != 0) {
                        strA = com.apple.android.music.common.coil.a.PNG.a();
                    }
                    if (i19 != 0) {
                        interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                    }
                    if (i21 != 0) {
                        colorDrawable2 = null;
                    }
                    if (i23 != 0) {
                        b11 = null;
                    }
                    if ((i13 & 256) != 0) {
                        i37 = i14 & (-234881025);
                        i38 = 1;
                    } else {
                        i37 = i14;
                        i38 = i10;
                    }
                    if (i25 != 0) {
                        list2 = p042bi.x.f36258a;
                    } else {
                        list2 = list;
                    }
                    if (i27 != 0) {
                        cVar2 = null;
                    } else {
                        cVar2 = cVar;
                    }
                    if (i30 != 0) {
                        fVar2 = null;
                    } else {
                        fVar2 = fVar;
                    }
                    if (i33 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    interfaceC5453k3 = interfaceC5453k2;
                    b12 = b11;
                    list3 = list2;
                    cVar3 = cVar2;
                }
                c6994qI.Z();
                float f11110 = f12;
                String str111119 = strA;
                String str1111110 = str5;
                U0.f fVar1110 = fVar2;
                i6.g.a aVarB117 = b((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b), str4, f11110, str1111110, str111119, fVar1110);
                aVarB117.f59620g = p276n6.b.a(list3);
                aVarB117.b(true);
                aVarB117.f59628p = colorDrawable2;
                aVarB117.f59627o = 0;
                aVarB117.f59630r = colorDrawable2;
                aVarB117.f59629q = 0;
                c6994q = c6994qI;
                Y5.r.a(aVarB117.a(), iVar, null, cVar3, lVar2, interfaceC5453k3, b12, i38, c6994q, ((i37 << 6) & 896) | 32816 | ((i35 << 12) & 57344) | ((i35 << 18) & 234881024), (i37 >> 15) & 8078, 51944);
                str6 = str1111110;
                strA = str111119;
                fVar3 = fVar1110;
                colorDrawable3 = colorDrawable2;
                f13 = f11110;
                cVar4 = cVar3;
                lVar3 = lVar2;
                b13 = b12;
                i39 = i38;
                list4 = list3;
                interfaceC5453k4 = interfaceC5453k3;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: Sb.E0
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                        int iM2 = com.apple.android.music.library3.librarypin.o.m(i12);
                        p308oi.l lVar4 = lVar3;
                        int i42 = i13;
                        F0.a(iVar, f13, str, str6, strA, interfaceC5453k4, colorDrawable3, b13, i39, list4, cVar4, fVar3, lVar4, (InterfaceC6988n) obj, iM, iM2, i42);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i14 |= 24576;
        strA = str3;
        i19 = i13 & 32;
        if (i19 != 0) {
            i14 |= 196608;
            interfaceC5453k2 = interfaceC5453k;
        } else {
            interfaceC5453k2 = interfaceC5453k;
            if ((i11 & 196608) == 0) {
                if (c6994qI.O(interfaceC5453k2)) {
                    i20 = 131072;
                } else {
                    i20 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i14 |= i20;
            }
        }
        i21 = i13 & 64;
        if (i21 != 0) {
            i14 |= 1572864;
            colorDrawable2 = colorDrawable;
        } else {
            colorDrawable2 = colorDrawable;
            if ((i11 & 1572864) == 0) {
                if (c6994qI.C(colorDrawable2)) {
                    i22 = 1048576;
                } else {
                    i22 = 524288;
                }
                i14 |= i22;
            }
        }
        i23 = i13 & 128;
        if (i23 != 0) {
            i14 |= 12582912;
            b11 = b10;
        } else {
            b11 = b10;
            if ((i11 & 12582912) == 0) {
                if (c6994qI.O(b11)) {
                    i24 = 8388608;
                } else {
                    i24 = 4194304;
                }
                i14 |= i24;
            }
        }
        if ((i11 & 100663296) != 0) {
            i14 |= ((i13 & 256) == 0 || !c6994qI.e(i10)) ? 33554432 : 67108864;
        }
        i25 = i13 & 512;
        if (i25 != 0) {
            if ((i11 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) == 0) {
                if (c6994qI.C(list)) {
                    i26 = 536870912;
                } else {
                    i26 = 268435456;
                }
                i14 |= i26;
            }
            i27 = i13 & 1024;
            if (i27 != 0) {
                i28 = i12 | 6;
            } else if ((i12 & 6) == 0) {
                if ((i12 & 8) == 0) {
                    zC = c6994qI.O(cVar);
                } else {
                    zC = c6994qI.C(cVar);
                }
                if (zC) {
                    i29 = 4;
                } else {
                    i29 = 2;
                }
                i28 = i12 | i29;
            } else {
                i28 = i12;
            }
            i30 = i13 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            if (i30 != 0) {
                i28 |= 48;
            } else if ((i12 & 48) != 0) {
                if (c6994qI.O(fVar)) {
                    i31 = 32;
                } else {
                    i31 = 16;
                }
                i28 |= i31;
            }
            i32 = i28;
            i33 = i13 & 4096;
            if (i33 != 0) {
                i35 = i32 | BR.showDescription;
            } else {
                i34 = i32;
                if ((i12 & BR.showDescription) != 0) {
                    if (c6994qI.C(lVar)) {
                        i36 = 256;
                    } else {
                        i36 = 128;
                    }
                    i34 |= i36;
                }
                i35 = i34;
            }
            if ((i14 & 306783379) != 306783378) {
                c6994qI.z0();
                if ((i11 & 1) != 0) {
                    if (i41 != 0) {
                        f12 = 1.0f;
                    } else {
                        f12 = f11;
                    }
                    if (i15 != 0) {
                        str5 = null;
                    } else {
                        str5 = str2;
                    }
                    if (i17 != 0) {
                        strA = com.apple.android.music.common.coil.a.PNG.a();
                    }
                    if (i19 != 0) {
                        interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                    }
                    if (i21 != 0) {
                        colorDrawable2 = null;
                    }
                    if (i23 != 0) {
                        b11 = null;
                    }
                    if ((i13 & 256) != 0) {
                        i37 = i14 & (-234881025);
                        i38 = 1;
                    } else {
                        i37 = i14;
                        i38 = i10;
                    }
                    if (i25 != 0) {
                        list2 = p042bi.x.f36258a;
                    } else {
                        list2 = list;
                    }
                    if (i27 != 0) {
                        cVar2 = null;
                    } else {
                        cVar2 = cVar;
                    }
                    if (i30 != 0) {
                        fVar2 = null;
                    } else {
                        fVar2 = fVar;
                    }
                    if (i33 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    interfaceC5453k3 = interfaceC5453k2;
                    b12 = b11;
                    list3 = list2;
                    cVar3 = cVar2;
                } else {
                    if (i41 != 0) {
                        f12 = 1.0f;
                    } else {
                        f12 = f11;
                    }
                    if (i15 != 0) {
                        str5 = null;
                    } else {
                        str5 = str2;
                    }
                    if (i17 != 0) {
                        strA = com.apple.android.music.common.coil.a.PNG.a();
                    }
                    if (i19 != 0) {
                        interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                    }
                    if (i21 != 0) {
                        colorDrawable2 = null;
                    }
                    if (i23 != 0) {
                        b11 = null;
                    }
                    if ((i13 & 256) != 0) {
                        i37 = i14 & (-234881025);
                        i38 = 1;
                    } else {
                        i37 = i14;
                        i38 = i10;
                    }
                    if (i25 != 0) {
                        list2 = p042bi.x.f36258a;
                    } else {
                        list2 = list;
                    }
                    if (i27 != 0) {
                        cVar2 = null;
                    } else {
                        cVar2 = cVar;
                    }
                    if (i30 != 0) {
                        fVar2 = null;
                    } else {
                        fVar2 = fVar;
                    }
                    if (i33 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    interfaceC5453k3 = interfaceC5453k2;
                    b12 = b11;
                    list3 = list2;
                    cVar3 = cVar2;
                }
                c6994qI.Z();
                float f11111 = f12;
                String str1111111 = strA;
                String str1111112 = str5;
                U0.f fVar1111 = fVar2;
                i6.g.a aVarB118 = b((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b), str4, f11111, str1111112, str1111111, fVar1111);
                aVarB118.f59620g = p276n6.b.a(list3);
                aVarB118.b(true);
                aVarB118.f59628p = colorDrawable2;
                aVarB118.f59627o = 0;
                aVarB118.f59630r = colorDrawable2;
                aVarB118.f59629q = 0;
                c6994q = c6994qI;
                Y5.r.a(aVarB118.a(), iVar, null, cVar3, lVar2, interfaceC5453k3, b12, i38, c6994q, ((i37 << 6) & 896) | 32816 | ((i35 << 12) & 57344) | ((i35 << 18) & 234881024), (i37 >> 15) & 8078, 51944);
                str6 = str1111112;
                strA = str1111111;
                fVar3 = fVar1111;
                colorDrawable3 = colorDrawable2;
                f13 = f11111;
                cVar4 = cVar3;
                lVar3 = lVar2;
                b13 = b12;
                i39 = i38;
                list4 = list3;
                interfaceC5453k4 = interfaceC5453k3;
            } else {
                c6994qI.z0();
                if ((i11 & 1) != 0) {
                    if (i41 != 0) {
                        f12 = 1.0f;
                    } else {
                        f12 = f11;
                    }
                    if (i15 != 0) {
                        str5 = null;
                    } else {
                        str5 = str2;
                    }
                    if (i17 != 0) {
                        strA = com.apple.android.music.common.coil.a.PNG.a();
                    }
                    if (i19 != 0) {
                        interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                    }
                    if (i21 != 0) {
                        colorDrawable2 = null;
                    }
                    if (i23 != 0) {
                        b11 = null;
                    }
                    if ((i13 & 256) != 0) {
                        i37 = i14 & (-234881025);
                        i38 = 1;
                    } else {
                        i37 = i14;
                        i38 = i10;
                    }
                    if (i25 != 0) {
                        list2 = p042bi.x.f36258a;
                    } else {
                        list2 = list;
                    }
                    if (i27 != 0) {
                        cVar2 = null;
                    } else {
                        cVar2 = cVar;
                    }
                    if (i30 != 0) {
                        fVar2 = null;
                    } else {
                        fVar2 = fVar;
                    }
                    if (i33 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    interfaceC5453k3 = interfaceC5453k2;
                    b12 = b11;
                    list3 = list2;
                    cVar3 = cVar2;
                } else {
                    if (i41 != 0) {
                        f12 = 1.0f;
                    } else {
                        f12 = f11;
                    }
                    if (i15 != 0) {
                        str5 = null;
                    } else {
                        str5 = str2;
                    }
                    if (i17 != 0) {
                        strA = com.apple.android.music.common.coil.a.PNG.a();
                    }
                    if (i19 != 0) {
                        interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                    }
                    if (i21 != 0) {
                        colorDrawable2 = null;
                    }
                    if (i23 != 0) {
                        b11 = null;
                    }
                    if ((i13 & 256) != 0) {
                        i37 = i14 & (-234881025);
                        i38 = 1;
                    } else {
                        i37 = i14;
                        i38 = i10;
                    }
                    if (i25 != 0) {
                        list2 = p042bi.x.f36258a;
                    } else {
                        list2 = list;
                    }
                    if (i27 != 0) {
                        cVar2 = null;
                    } else {
                        cVar2 = cVar;
                    }
                    if (i30 != 0) {
                        fVar2 = null;
                    } else {
                        fVar2 = fVar;
                    }
                    if (i33 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    interfaceC5453k3 = interfaceC5453k2;
                    b12 = b11;
                    list3 = list2;
                    cVar3 = cVar2;
                }
                c6994qI.Z();
                float f11112 = f12;
                String str1111113 = strA;
                String str1111114 = str5;
                U0.f fVar1112 = fVar2;
                i6.g.a aVarB119 = b((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b), str4, f11112, str1111114, str1111113, fVar1112);
                aVarB119.f59620g = p276n6.b.a(list3);
                aVarB119.b(true);
                aVarB119.f59628p = colorDrawable2;
                aVarB119.f59627o = 0;
                aVarB119.f59630r = colorDrawable2;
                aVarB119.f59629q = 0;
                c6994q = c6994qI;
                Y5.r.a(aVarB119.a(), iVar, null, cVar3, lVar2, interfaceC5453k3, b12, i38, c6994q, ((i37 << 6) & 896) | 32816 | ((i35 << 12) & 57344) | ((i35 << 18) & 234881024), (i37 >> 15) & 8078, 51944);
                str6 = str1111114;
                strA = str1111113;
                fVar3 = fVar1112;
                colorDrawable3 = colorDrawable2;
                f13 = f11112;
                cVar4 = cVar3;
                lVar3 = lVar2;
                b13 = b12;
                i39 = i38;
                list4 = list3;
                interfaceC5453k4 = interfaceC5453k3;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: Sb.E0
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                        int iM2 = com.apple.android.music.library3.librarypin.o.m(i12);
                        p308oi.l lVar4 = lVar3;
                        int i42 = i13;
                        F0.a(iVar, f13, str, str6, strA, interfaceC5453k4, colorDrawable3, b13, i39, list4, cVar4, fVar3, lVar4, (InterfaceC6988n) obj, iM, iM2, i42);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i14 |= com.google.android.exoplayer2.C.ENCODING_PCM_32BIT;
        i27 = i13 & 1024;
        if (i27 != 0) {
            i28 = i12 | 6;
        } else if ((i12 & 6) == 0) {
            if ((i12 & 8) == 0) {
                zC = c6994qI.O(cVar);
            } else {
                zC = c6994qI.C(cVar);
            }
            if (zC) {
                i29 = 4;
            } else {
                i29 = 2;
            }
            i28 = i12 | i29;
        } else {
            i28 = i12;
        }
        i30 = i13 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
        if (i30 != 0) {
            i28 |= 48;
        } else if ((i12 & 48) != 0) {
            if (c6994qI.O(fVar)) {
                i31 = 32;
            } else {
                i31 = 16;
            }
            i28 |= i31;
        }
        i32 = i28;
        i33 = i13 & 4096;
        if (i33 != 0) {
            i35 = i32 | BR.showDescription;
        } else {
            i34 = i32;
            if ((i12 & BR.showDescription) != 0) {
                if (c6994qI.C(lVar)) {
                    i36 = 256;
                } else {
                    i36 = 128;
                }
                i34 |= i36;
            }
            i35 = i34;
        }
        if ((i14 & 306783379) != 306783378) {
            c6994qI.z0();
            if ((i11 & 1) != 0) {
                if (i41 != 0) {
                    f12 = 1.0f;
                } else {
                    f12 = f11;
                }
                if (i15 != 0) {
                    str5 = null;
                } else {
                    str5 = str2;
                }
                if (i17 != 0) {
                    strA = com.apple.android.music.common.coil.a.PNG.a();
                }
                if (i19 != 0) {
                    interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                }
                if (i21 != 0) {
                    colorDrawable2 = null;
                }
                if (i23 != 0) {
                    b11 = null;
                }
                if ((i13 & 256) != 0) {
                    i37 = i14 & (-234881025);
                    i38 = 1;
                } else {
                    i37 = i14;
                    i38 = i10;
                }
                if (i25 != 0) {
                    list2 = p042bi.x.f36258a;
                } else {
                    list2 = list;
                }
                if (i27 != 0) {
                    cVar2 = null;
                } else {
                    cVar2 = cVar;
                }
                if (i30 != 0) {
                    fVar2 = null;
                } else {
                    fVar2 = fVar;
                }
                if (i33 != 0) {
                    lVar2 = null;
                } else {
                    lVar2 = lVar;
                }
                interfaceC5453k3 = interfaceC5453k2;
                b12 = b11;
                list3 = list2;
                cVar3 = cVar2;
            } else {
                if (i41 != 0) {
                    f12 = 1.0f;
                } else {
                    f12 = f11;
                }
                if (i15 != 0) {
                    str5 = null;
                } else {
                    str5 = str2;
                }
                if (i17 != 0) {
                    strA = com.apple.android.music.common.coil.a.PNG.a();
                }
                if (i19 != 0) {
                    interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                }
                if (i21 != 0) {
                    colorDrawable2 = null;
                }
                if (i23 != 0) {
                    b11 = null;
                }
                if ((i13 & 256) != 0) {
                    i37 = i14 & (-234881025);
                    i38 = 1;
                } else {
                    i37 = i14;
                    i38 = i10;
                }
                if (i25 != 0) {
                    list2 = p042bi.x.f36258a;
                } else {
                    list2 = list;
                }
                if (i27 != 0) {
                    cVar2 = null;
                } else {
                    cVar2 = cVar;
                }
                if (i30 != 0) {
                    fVar2 = null;
                } else {
                    fVar2 = fVar;
                }
                if (i33 != 0) {
                    lVar2 = null;
                } else {
                    lVar2 = lVar;
                }
                interfaceC5453k3 = interfaceC5453k2;
                b12 = b11;
                list3 = list2;
                cVar3 = cVar2;
            }
            c6994qI.Z();
            float f11113 = f12;
            String str1111115 = strA;
            String str1111116 = str5;
            U0.f fVar1113 = fVar2;
            i6.g.a aVarB1110 = b((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b), str4, f11113, str1111116, str1111115, fVar1113);
            aVarB1110.f59620g = p276n6.b.a(list3);
            aVarB1110.b(true);
            aVarB1110.f59628p = colorDrawable2;
            aVarB1110.f59627o = 0;
            aVarB1110.f59630r = colorDrawable2;
            aVarB1110.f59629q = 0;
            c6994q = c6994qI;
            Y5.r.a(aVarB1110.a(), iVar, null, cVar3, lVar2, interfaceC5453k3, b12, i38, c6994q, ((i37 << 6) & 896) | 32816 | ((i35 << 12) & 57344) | ((i35 << 18) & 234881024), (i37 >> 15) & 8078, 51944);
            str6 = str1111116;
            strA = str1111115;
            fVar3 = fVar1113;
            colorDrawable3 = colorDrawable2;
            f13 = f11113;
            cVar4 = cVar3;
            lVar3 = lVar2;
            b13 = b12;
            i39 = i38;
            list4 = list3;
            interfaceC5453k4 = interfaceC5453k3;
        } else {
            c6994qI.z0();
            if ((i11 & 1) != 0) {
                if (i41 != 0) {
                    f12 = 1.0f;
                } else {
                    f12 = f11;
                }
                if (i15 != 0) {
                    str5 = null;
                } else {
                    str5 = str2;
                }
                if (i17 != 0) {
                    strA = com.apple.android.music.common.coil.a.PNG.a();
                }
                if (i19 != 0) {
                    interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                }
                if (i21 != 0) {
                    colorDrawable2 = null;
                }
                if (i23 != 0) {
                    b11 = null;
                }
                if ((i13 & 256) != 0) {
                    i37 = i14 & (-234881025);
                    i38 = 1;
                } else {
                    i37 = i14;
                    i38 = i10;
                }
                if (i25 != 0) {
                    list2 = p042bi.x.f36258a;
                } else {
                    list2 = list;
                }
                if (i27 != 0) {
                    cVar2 = null;
                } else {
                    cVar2 = cVar;
                }
                if (i30 != 0) {
                    fVar2 = null;
                } else {
                    fVar2 = fVar;
                }
                if (i33 != 0) {
                    lVar2 = null;
                } else {
                    lVar2 = lVar;
                }
                interfaceC5453k3 = interfaceC5453k2;
                b12 = b11;
                list3 = list2;
                cVar3 = cVar2;
            } else {
                if (i41 != 0) {
                    f12 = 1.0f;
                } else {
                    f12 = f11;
                }
                if (i15 != 0) {
                    str5 = null;
                } else {
                    str5 = str2;
                }
                if (i17 != 0) {
                    strA = com.apple.android.music.common.coil.a.PNG.a();
                }
                if (i19 != 0) {
                    interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                }
                if (i21 != 0) {
                    colorDrawable2 = null;
                }
                if (i23 != 0) {
                    b11 = null;
                }
                if ((i13 & 256) != 0) {
                    i37 = i14 & (-234881025);
                    i38 = 1;
                } else {
                    i37 = i14;
                    i38 = i10;
                }
                if (i25 != 0) {
                    list2 = p042bi.x.f36258a;
                } else {
                    list2 = list;
                }
                if (i27 != 0) {
                    cVar2 = null;
                } else {
                    cVar2 = cVar;
                }
                if (i30 != 0) {
                    fVar2 = null;
                } else {
                    fVar2 = fVar;
                }
                if (i33 != 0) {
                    lVar2 = null;
                } else {
                    lVar2 = lVar;
                }
                interfaceC5453k3 = interfaceC5453k2;
                b12 = b11;
                list3 = list2;
                cVar3 = cVar2;
            }
            c6994qI.Z();
            float f11114 = f12;
            String str1111117 = strA;
            String str1111118 = str5;
            U0.f fVar1114 = fVar2;
            i6.g.a aVarB1111 = b((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b), str4, f11114, str1111118, str1111117, fVar1114);
            aVarB1111.f59620g = p276n6.b.a(list3);
            aVarB1111.b(true);
            aVarB1111.f59628p = colorDrawable2;
            aVarB1111.f59627o = 0;
            aVarB1111.f59630r = colorDrawable2;
            aVarB1111.f59629q = 0;
            c6994q = c6994qI;
            Y5.r.a(aVarB1111.a(), iVar, null, cVar3, lVar2, interfaceC5453k3, b12, i38, c6994q, ((i37 << 6) & 896) | 32816 | ((i35 << 12) & 57344) | ((i35 << 18) & 234881024), (i37 >> 15) & 8078, 51944);
            str6 = str1111118;
            strA = str1111117;
            fVar3 = fVar1114;
            colorDrawable3 = colorDrawable2;
            f13 = f11114;
            cVar4 = cVar3;
            lVar3 = lVar2;
            b13 = b12;
            i39 = i38;
            list4 = list3;
            interfaceC5453k4 = interfaceC5453k3;
        }
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Sb.E0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                    int iM2 = com.apple.android.music.library3.librarypin.o.m(i12);
                    p308oi.l lVar4 = lVar3;
                    int i42 = i13;
                    F0.a(iVar, f13, str, str6, strA, interfaceC5453k4, colorDrawable3, b13, i39, list4, cVar4, fVar3, lVar4, (InterfaceC6988n) obj, iM, iM2, i42);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final i6.g.a b(Context context, String str, float f10, String str2, String format, U0.f fVar) {
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(format, "format");
        i6.g.a aVar = new i6.g.a(context);
        boolean zK = p179i7.a.k(str);
        Object objA = str;
        if (zK) {
            objA = p179i7.h.a(fVar != null ? (int) Float.intBitsToFloat((int) (fVar.f21757a >> 32)) : 0, fVar != null ? (int) Float.intBitsToFloat((int) (4294967295L & fVar.f21757a)) : 0, str);
        }
        aVar.f59616c = objA;
        i6.g.a.d(aVar, "coil_aspect_ratio", Float.valueOf(f10));
        i6.g.a.d(aVar, "coil_crop_code", str2);
        i6.g.a.d(aVar, "coil_file_format", format);
        return aVar;
    }
}
