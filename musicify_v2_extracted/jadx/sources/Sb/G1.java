package Sb;

import Rb.C1872a;
import S.C2062f1;
import V0.C2558y;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p252m1.InterfaceC5453k;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class G1 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<S.A, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Bitmap f19496a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f19497b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C2558y f19498c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ float f19499d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f19500e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f19501f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ String f19502g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ InterfaceC5453k f19503h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<Y5.b.AbstractC0289b.C0290b, Unit> f19504j;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Bitmap bitmap, int i10, C2558y c2558y, float f10, String str, String str2, String str3, InterfaceC5453k interfaceC5453k, p308oi.l<? super Y5.b.AbstractC0289b.C0290b, Unit> lVar) {
            this.f19496a = bitmap;
            this.f19497b = i10;
            this.f19498c = c2558y;
            this.f19499d = f10;
            this.f19500e = str;
            this.f19501f = str2;
            this.f19502g = str3;
            this.f19503h = interfaceC5453k;
            this.f19504j = lVar;
        }

        @Override // p308oi.q
        public final Unit invoke(S.A a10, InterfaceC6988n interfaceC6988n, Integer num) {
            S.A Card = a10;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(Card, "$this$Card");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                O0.i.a aVar = O0.i.a.f14365a;
                Bitmap bitmap = this.f19496a;
                int i10 = this.f19497b;
                Z0.c cVarA = null;
                if (bitmap != null) {
                    interfaceC6988n2.P(1642903559);
                    O0.i iVarD = C2062f1.d(aVar, 1.0f);
                    interfaceC6988n2.P(-2025208249);
                    Z0.c cVarA2 = (i10 == 0 || i10 == -1) ? null : p411u1.c.a(i10, interfaceC6988n2, 0);
                    interfaceC6988n2.J();
                    interfaceC6988n2.P(-2025200761);
                    if (i10 != 0 && i10 != -1) {
                        cVarA = p411u1.c.a(i10, interfaceC6988n2, 0);
                    }
                    interfaceC6988n2.J();
                    Y5.r.a(this.f19496a, iVarD, cVarA2, cVarA, null, null, null, 0, interfaceC6988n2, 37296, 0, 65504);
                    interfaceC6988n2.J();
                } else {
                    interfaceC6988n2.P(1643560325);
                    O0.i iVarD2 = C2062f1.d(aVar, 1.0f);
                    C2558y c2558y = this.f19498c;
                    ColorDrawable colorDrawable = new ColorDrawable(F3.m.L(c2558y != null ? c2558y.f23313a : C2558y.f23311i));
                    interfaceC6988n2.P(-2025179257);
                    if (i10 != 0 && i10 != -1) {
                        cVarA = p411u1.c.a(i10, interfaceC6988n2, 0);
                    }
                    interfaceC6988n2.J();
                    F0.a(iVarD2, this.f19499d, this.f19500e, this.f19501f, this.f19502g, this.f19503h, colorDrawable, null, 0, null, cVarA, null, this.f19504j, interfaceC6988n2, 6, 8, 2944);
                    interfaceC6988n2.J();
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x012b  */
    /* JADX WARN: Code duplicated, block: B:104:0x0135  */
    /* JADX WARN: Code duplicated, block: B:106:0x013c  */
    /* JADX WARN: Code duplicated, block: B:108:0x0140  */
    /* JADX WARN: Code duplicated, block: B:110:0x014a  */
    /* JADX WARN: Code duplicated, block: B:111:0x014d  */
    /* JADX WARN: Code duplicated, block: B:115:0x015b  */
    /* JADX WARN: Code duplicated, block: B:122:0x017b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:123:0x017d  */
    /* JADX WARN: Code duplicated, block: B:124:0x0180  */
    /* JADX WARN: Code duplicated, block: B:126:0x0183  */
    /* JADX WARN: Code duplicated, block: B:128:0x0186  */
    /* JADX WARN: Code duplicated, block: B:130:0x0189  */
    /* JADX WARN: Code duplicated, block: B:131:0x018b  */
    /* JADX WARN: Code duplicated, block: B:133:0x018f  */
    /* JADX WARN: Code duplicated, block: B:135:0x0192  */
    /* JADX WARN: Code duplicated, block: B:138:0x019b  */
    /* JADX WARN: Code duplicated, block: B:141:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:142:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:144:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:145:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:148:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:149:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:152:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:153:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:156:0x0212  */
    /* JADX WARN: Code duplicated, block: B:158:0x0218  */
    /* JADX WARN: Code duplicated, block: B:162:0x0266  */
    /* JADX WARN: Code duplicated, block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0061  */
    /* JADX WARN: Code duplicated, block: B:36:0x0067  */
    /* JADX WARN: Code duplicated, block: B:37:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0071  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:45:0x007a  */
    /* JADX WARN: Code duplicated, block: B:47:0x0082  */
    /* JADX WARN: Code duplicated, block: B:48:0x0085  */
    /* JADX WARN: Code duplicated, block: B:52:0x008f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0094  */
    /* JADX WARN: Code duplicated, block: B:55:0x009a  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00be  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:78:0x00df  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:88:0x0101  */
    /* JADX WARN: Code duplicated, block: B:89:0x0104  */
    /* JADX WARN: Code duplicated, block: B:93:0x010e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0115  */
    /* JADX WARN: Code duplicated, block: B:96:0x0119  */
    /* JADX WARN: Code duplicated, block: B:98:0x0123  */
    /* JADX WARN: Code duplicated, block: B:99:0x0126  */
    public static final void a(O0.i iVar, final String str, Bitmap bitmap, final float f10, V0.f0 f0Var, boolean z10, String str2, C2558y c2558y, String str3, InterfaceC5453k interfaceC5453k, int i10, p308oi.l<? super Y5.b.AbstractC0289b.C0290b, Unit> lVar, InterfaceC6988n interfaceC6988n, final int i11, final int i12, final int i13) {
        O0.i iVar2;
        int i14;
        String str4;
        Bitmap bitmap2;
        int i15;
        V0.f0 f0Var2;
        int i16;
        int i17;
        int i18;
        int i19;
        String str5;
        int i20;
        int i21;
        C2558y c2558y2;
        int i22;
        int i23;
        int i24;
        InterfaceC5453k interfaceC5453k2;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        O0.i iVar3;
        boolean z11;
        int i31;
        p308oi.l<? super Y5.b.AbstractC0289b.C0290b, Unit> lVar2;
        boolean z12;
        long jA;
        K.M mB;
        V0.f0 f0Var3;
        final InterfaceC5453k interfaceC5453k3;
        final boolean z13;
        final int i32;
        final C2558y c2558y3;
        final p308oi.l<? super Y5.b.AbstractC0289b.C0290b, Unit> lVar3;
        final Bitmap bitmap3;
        final String str6;
        final O0.i iVar4;
        final String str7;
        final V0.f0 f0Var4;
        p506z0.S0 s0A0;
        int i33;
        C6994q c6994qI = interfaceC6988n.i(-1361117760);
        int i34 = i13 & 1;
        if (i34 != 0) {
            i14 = i11 | 6;
            iVar2 = iVar;
        } else if ((i11 & 6) == 0) {
            iVar2 = iVar;
            i14 = (c6994qI.O(iVar2) ? 4 : 2) | i11;
        } else {
            iVar2 = iVar;
            i14 = i11;
        }
        if ((i11 & 48) == 0) {
            str4 = str;
            i14 |= c6994qI.O(str4) ? 32 : 16;
        } else {
            str4 = str;
        }
        int i35 = i13 & 4;
        if (i35 == 0) {
            if ((i11 & BR.showDescription) == 0) {
                bitmap2 = bitmap;
                i14 |= c6994qI.C(bitmap2) ? 256 : 128;
            }
            if ((i11 & 3072) == 0) {
                if (c6994qI.d(f10)) {
                    i33 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i33 = 1024;
                }
                i14 |= i33;
            }
            i15 = i13 & 16;
            if (i15 != 0) {
                if ((i11 & 24576) == 0) {
                    f0Var2 = f0Var;
                    if (c6994qI.O(f0Var2)) {
                        i16 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i16 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i14 |= i16;
                }
                i17 = i13 & 32;
                if (i17 != 0) {
                    i14 |= 196608;
                } else if ((i11 & 196608) == 0) {
                    if (c6994qI.c(z10)) {
                        i18 = 131072;
                    } else {
                        i18 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i14 |= i18;
                }
                i19 = i13 & 64;
                if (i19 != 0) {
                    i14 |= 1572864;
                    str5 = str2;
                } else {
                    str5 = str2;
                    if ((i11 & 1572864) == 0) {
                        if (c6994qI.O(str5)) {
                            i20 = 1048576;
                        } else {
                            i20 = 524288;
                        }
                        i14 |= i20;
                    }
                }
                i21 = i13 & 128;
                if (i21 != 0) {
                    i14 |= 12582912;
                    c2558y2 = c2558y;
                } else {
                    c2558y2 = c2558y;
                    if ((i11 & 12582912) == 0) {
                        if (c6994qI.O(c2558y2)) {
                            i22 = 8388608;
                        } else {
                            i22 = 4194304;
                        }
                        i14 |= i22;
                    }
                }
                i23 = i14 | 100663296;
                i24 = i13 & 512;
                if (i24 != 0) {
                    if ((805306368 & i11) == 0) {
                        interfaceC5453k2 = interfaceC5453k;
                        if (c6994qI.O(interfaceC5453k2)) {
                            i25 = 536870912;
                        } else {
                            i25 = 268435456;
                        }
                        i23 |= i25;
                    }
                    i26 = i13 & 1024;
                    if (i26 != 0) {
                        i27 = i12 | 6;
                    } else if ((i12 & 6) == 0) {
                        if (c6994qI.e(i10)) {
                            i28 = 4;
                        } else {
                            i28 = 2;
                        }
                        i27 = i12 | i28;
                    } else {
                        i27 = i12;
                    }
                    i29 = i13 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    if (i29 != 0) {
                        if ((i12 & 48) == 0) {
                            if (c6994qI.C(lVar)) {
                                i30 = 32;
                            } else {
                                i30 = 16;
                            }
                            i27 |= i30;
                        }
                        if ((i23 & 306783379) != 306783378 && (i27 & 19) == 18 && c6994qI.j()) {
                            c6994qI.I();
                            lVar3 = lVar;
                            str7 = str5;
                            iVar4 = iVar2;
                            interfaceC5453k3 = interfaceC5453k2;
                            c2558y3 = c2558y2;
                            bitmap3 = bitmap2;
                            z13 = z10;
                            str6 = str3;
                            i32 = i10;
                        } else {
                            if (i34 != 0) {
                                iVar3 = O0.i.a.f14365a;
                            } else {
                                iVar3 = iVar2;
                            }
                            if (i35 != 0) {
                                bitmap2 = null;
                            }
                            if (i15 != 0) {
                                f0Var2 = null;
                            }
                            if (i17 != 0) {
                                z11 = true;
                            } else {
                                z11 = z10;
                            }
                            if (i19 != 0) {
                                str5 = null;
                            }
                            if (i21 != 0) {
                                c2558y2 = null;
                            }
                            String strA = com.apple.android.music.common.coil.a.PNG.a();
                            if (i24 != 0) {
                                interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                            }
                            InterfaceC5453k interfaceC5453k4 = interfaceC5453k2;
                            if (i26 != 0) {
                                i31 = -1;
                            } else {
                                i31 = i10;
                            }
                            if (i29 != 0) {
                                lVar2 = null;
                            } else {
                                lVar2 = lVar;
                            }
                            c6994qI.P(-1788209829);
                            z12 = false;
                            if (c2558y2 == null) {
                                jA = C1872a.a(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35658p, c6994qI, 0);
                            } else {
                                jA = c2558y2.f23313a;
                            }
                            c6994qI.Y(false);
                            c6994qI.P(-1788205803);
                            if (z11) {
                                mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.image_border_stroke_width));
                                z12 = false;
                            } else {
                                mB = null;
                            }
                            c6994qI.Y(z12);
                            p446w0.N nA = p446w0.O.a(jA, 0L, c6994qI, 0, 14);
                            O0.i iVarA = S.J0.a(iVar3, f10, z12);
                            if (f0Var2 == null) {
                                f0Var3 = V0.a0.f23213a;
                            } else {
                                f0Var3 = f0Var2;
                            }
                            C2558y c2558y4 = c2558y2;
                            p308oi.l<? super Y5.b.AbstractC0289b.C0290b, Unit> lVar4 = lVar2;
                            O0.i iVar5 = iVar3;
                            Bitmap bitmap4 = bitmap2;
                            V0.f0 f0Var5 = f0Var3;
                            p446w0.T.a(iVarA, f0Var5, nA, null, mB, H0.i.c(-1886339150, true, new a(bitmap4, i31, c2558y4, f10, str4, str5, strA, interfaceC5453k4, lVar4), c6994qI), c6994qI, 196608, 8);
                            c6994qI = c6994qI;
                            interfaceC5453k3 = interfaceC5453k4;
                            z13 = z11;
                            i32 = i31;
                            c2558y3 = c2558y4;
                            lVar3 = lVar4;
                            bitmap3 = bitmap4;
                            str6 = strA;
                            iVar4 = iVar5;
                            str7 = str5;
                        }
                        f0Var4 = f0Var2;
                        s0A0 = c6994qI.a0();
                        if (s0A0 != null) {
                            s0A0.f85921d = new p308oi.p() { // from class: Sb.F1
                                @Override // p308oi.p
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                                    int iM2 = com.apple.android.music.library3.librarypin.o.m(i12);
                                    p308oi.l lVar5 = lVar3;
                                    int i36 = i13;
                                    G1.a(iVar4, str, bitmap3, f10, f0Var4, z13, str7, c2558y3, str6, interfaceC5453k3, i32, lVar5, (InterfaceC6988n) obj, iM, iM2, i36);
                                    return Unit.f62964a;
                                }
                            };
                        }
                    }
                    i27 |= 48;
                    if ((i23 & 306783379) != 306783378) {
                        if (i34 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i35 != 0) {
                            bitmap2 = null;
                        }
                        if (i15 != 0) {
                            f0Var2 = null;
                        }
                        if (i17 != 0) {
                            z11 = true;
                        } else {
                            z11 = z10;
                        }
                        if (i19 != 0) {
                            str5 = null;
                        }
                        if (i21 != 0) {
                            c2558y2 = null;
                        }
                        String strA2 = com.apple.android.music.common.coil.a.PNG.a();
                        if (i24 != 0) {
                            interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                        }
                        InterfaceC5453k interfaceC5453k5 = interfaceC5453k2;
                        if (i26 != 0) {
                            i31 = -1;
                        } else {
                            i31 = i10;
                        }
                        if (i29 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        c6994qI.P(-1788209829);
                        z12 = false;
                        if (c2558y2 == null) {
                            jA = C1872a.a(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35658p, c6994qI, 0);
                        } else {
                            jA = c2558y2.f23313a;
                        }
                        c6994qI.Y(false);
                        c6994qI.P(-1788205803);
                        if (z11) {
                            mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.image_border_stroke_width));
                            z12 = false;
                        } else {
                            mB = null;
                        }
                        c6994qI.Y(z12);
                        p446w0.N nA2 = p446w0.O.a(jA, 0L, c6994qI, 0, 14);
                        O0.i iVarA2 = S.J0.a(iVar3, f10, z12);
                        if (f0Var2 == null) {
                            f0Var3 = V0.a0.f23213a;
                        } else {
                            f0Var3 = f0Var2;
                        }
                        C2558y c2558y5 = c2558y2;
                        p308oi.l<? super Y5.b.AbstractC0289b.C0290b, Unit> lVar5 = lVar2;
                        O0.i iVar6 = iVar3;
                        Bitmap bitmap5 = bitmap2;
                        V0.f0 f0Var6 = f0Var3;
                        p446w0.T.a(iVarA2, f0Var6, nA2, null, mB, H0.i.c(-1886339150, true, new a(bitmap5, i31, c2558y5, f10, str4, str5, strA2, interfaceC5453k5, lVar5), c6994qI), c6994qI, 196608, 8);
                        c6994qI = c6994qI;
                        interfaceC5453k3 = interfaceC5453k5;
                        z13 = z11;
                        i32 = i31;
                        c2558y3 = c2558y5;
                        lVar3 = lVar5;
                        bitmap3 = bitmap5;
                        str6 = strA2;
                        iVar4 = iVar6;
                        str7 = str5;
                    } else {
                        if (i34 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i35 != 0) {
                            bitmap2 = null;
                        }
                        if (i15 != 0) {
                            f0Var2 = null;
                        }
                        if (i17 != 0) {
                            z11 = true;
                        } else {
                            z11 = z10;
                        }
                        if (i19 != 0) {
                            str5 = null;
                        }
                        if (i21 != 0) {
                            c2558y2 = null;
                        }
                        String strA3 = com.apple.android.music.common.coil.a.PNG.a();
                        if (i24 != 0) {
                            interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                        }
                        InterfaceC5453k interfaceC5453k6 = interfaceC5453k2;
                        if (i26 != 0) {
                            i31 = -1;
                        } else {
                            i31 = i10;
                        }
                        if (i29 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        c6994qI.P(-1788209829);
                        z12 = false;
                        if (c2558y2 == null) {
                            jA = C1872a.a(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35658p, c6994qI, 0);
                        } else {
                            jA = c2558y2.f23313a;
                        }
                        c6994qI.Y(false);
                        c6994qI.P(-1788205803);
                        if (z11) {
                            mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.image_border_stroke_width));
                            z12 = false;
                        } else {
                            mB = null;
                        }
                        c6994qI.Y(z12);
                        p446w0.N nA3 = p446w0.O.a(jA, 0L, c6994qI, 0, 14);
                        O0.i iVarA3 = S.J0.a(iVar3, f10, z12);
                        if (f0Var2 == null) {
                            f0Var3 = V0.a0.f23213a;
                        } else {
                            f0Var3 = f0Var2;
                        }
                        C2558y c2558y6 = c2558y2;
                        p308oi.l<? super Y5.b.AbstractC0289b.C0290b, Unit> lVar6 = lVar2;
                        O0.i iVar7 = iVar3;
                        Bitmap bitmap6 = bitmap2;
                        V0.f0 f0Var7 = f0Var3;
                        p446w0.T.a(iVarA3, f0Var7, nA3, null, mB, H0.i.c(-1886339150, true, new a(bitmap6, i31, c2558y6, f10, str4, str5, strA3, interfaceC5453k6, lVar6), c6994qI), c6994qI, 196608, 8);
                        c6994qI = c6994qI;
                        interfaceC5453k3 = interfaceC5453k6;
                        z13 = z11;
                        i32 = i31;
                        c2558y3 = c2558y6;
                        lVar3 = lVar6;
                        bitmap3 = bitmap6;
                        str6 = strA3;
                        iVar4 = iVar7;
                        str7 = str5;
                    }
                    f0Var4 = f0Var2;
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p308oi.p() { // from class: Sb.F1
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                                int iM2 = com.apple.android.music.library3.librarypin.o.m(i12);
                                p308oi.l lVar7 = lVar3;
                                int i36 = i13;
                                G1.a(iVar4, str, bitmap3, f10, f0Var4, z13, str7, c2558y3, str6, interfaceC5453k3, i32, lVar7, (InterfaceC6988n) obj, iM, iM2, i36);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i23 = i14 | 905969664;
                interfaceC5453k2 = interfaceC5453k;
                i26 = i13 & 1024;
                if (i26 != 0) {
                    i27 = i12 | 6;
                } else if ((i12 & 6) == 0) {
                    if (c6994qI.e(i10)) {
                        i28 = 4;
                    } else {
                        i28 = 2;
                    }
                    i27 = i12 | i28;
                } else {
                    i27 = i12;
                }
                i29 = i13 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                if (i29 != 0) {
                    if ((i12 & 48) == 0) {
                        if (c6994qI.C(lVar)) {
                            i30 = 32;
                        } else {
                            i30 = 16;
                        }
                        i27 |= i30;
                    }
                    if ((i23 & 306783379) != 306783378) {
                        if (i34 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i35 != 0) {
                            bitmap2 = null;
                        }
                        if (i15 != 0) {
                            f0Var2 = null;
                        }
                        if (i17 != 0) {
                            z11 = true;
                        } else {
                            z11 = z10;
                        }
                        if (i19 != 0) {
                            str5 = null;
                        }
                        if (i21 != 0) {
                            c2558y2 = null;
                        }
                        String strA4 = com.apple.android.music.common.coil.a.PNG.a();
                        if (i24 != 0) {
                            interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                        }
                        InterfaceC5453k interfaceC5453k7 = interfaceC5453k2;
                        if (i26 != 0) {
                            i31 = -1;
                        } else {
                            i31 = i10;
                        }
                        if (i29 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        c6994qI.P(-1788209829);
                        z12 = false;
                        if (c2558y2 == null) {
                            jA = C1872a.a(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35658p, c6994qI, 0);
                        } else {
                            jA = c2558y2.f23313a;
                        }
                        c6994qI.Y(false);
                        c6994qI.P(-1788205803);
                        if (z11) {
                            mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.image_border_stroke_width));
                            z12 = false;
                        } else {
                            mB = null;
                        }
                        c6994qI.Y(z12);
                        p446w0.N nA4 = p446w0.O.a(jA, 0L, c6994qI, 0, 14);
                        O0.i iVarA4 = S.J0.a(iVar3, f10, z12);
                        if (f0Var2 == null) {
                            f0Var3 = V0.a0.f23213a;
                        } else {
                            f0Var3 = f0Var2;
                        }
                        C2558y c2558y7 = c2558y2;
                        p308oi.l<? super Y5.b.AbstractC0289b.C0290b, Unit> lVar7 = lVar2;
                        O0.i iVar8 = iVar3;
                        Bitmap bitmap7 = bitmap2;
                        V0.f0 f0Var8 = f0Var3;
                        p446w0.T.a(iVarA4, f0Var8, nA4, null, mB, H0.i.c(-1886339150, true, new a(bitmap7, i31, c2558y7, f10, str4, str5, strA4, interfaceC5453k7, lVar7), c6994qI), c6994qI, 196608, 8);
                        c6994qI = c6994qI;
                        interfaceC5453k3 = interfaceC5453k7;
                        z13 = z11;
                        i32 = i31;
                        c2558y3 = c2558y7;
                        lVar3 = lVar7;
                        bitmap3 = bitmap7;
                        str6 = strA4;
                        iVar4 = iVar8;
                        str7 = str5;
                    } else {
                        if (i34 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i35 != 0) {
                            bitmap2 = null;
                        }
                        if (i15 != 0) {
                            f0Var2 = null;
                        }
                        if (i17 != 0) {
                            z11 = true;
                        } else {
                            z11 = z10;
                        }
                        if (i19 != 0) {
                            str5 = null;
                        }
                        if (i21 != 0) {
                            c2558y2 = null;
                        }
                        String strA5 = com.apple.android.music.common.coil.a.PNG.a();
                        if (i24 != 0) {
                            interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                        }
                        InterfaceC5453k interfaceC5453k8 = interfaceC5453k2;
                        if (i26 != 0) {
                            i31 = -1;
                        } else {
                            i31 = i10;
                        }
                        if (i29 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        c6994qI.P(-1788209829);
                        z12 = false;
                        if (c2558y2 == null) {
                            jA = C1872a.a(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35658p, c6994qI, 0);
                        } else {
                            jA = c2558y2.f23313a;
                        }
                        c6994qI.Y(false);
                        c6994qI.P(-1788205803);
                        if (z11) {
                            mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.image_border_stroke_width));
                            z12 = false;
                        } else {
                            mB = null;
                        }
                        c6994qI.Y(z12);
                        p446w0.N nA5 = p446w0.O.a(jA, 0L, c6994qI, 0, 14);
                        O0.i iVarA5 = S.J0.a(iVar3, f10, z12);
                        if (f0Var2 == null) {
                            f0Var3 = V0.a0.f23213a;
                        } else {
                            f0Var3 = f0Var2;
                        }
                        C2558y c2558y8 = c2558y2;
                        p308oi.l<? super Y5.b.AbstractC0289b.C0290b, Unit> lVar8 = lVar2;
                        O0.i iVar9 = iVar3;
                        Bitmap bitmap8 = bitmap2;
                        V0.f0 f0Var9 = f0Var3;
                        p446w0.T.a(iVarA5, f0Var9, nA5, null, mB, H0.i.c(-1886339150, true, new a(bitmap8, i31, c2558y8, f10, str4, str5, strA5, interfaceC5453k8, lVar8), c6994qI), c6994qI, 196608, 8);
                        c6994qI = c6994qI;
                        interfaceC5453k3 = interfaceC5453k8;
                        z13 = z11;
                        i32 = i31;
                        c2558y3 = c2558y8;
                        lVar3 = lVar8;
                        bitmap3 = bitmap8;
                        str6 = strA5;
                        iVar4 = iVar9;
                        str7 = str5;
                    }
                    f0Var4 = f0Var2;
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p308oi.p() { // from class: Sb.F1
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                                int iM2 = com.apple.android.music.library3.librarypin.o.m(i12);
                                p308oi.l lVar9 = lVar3;
                                int i36 = i13;
                                G1.a(iVar4, str, bitmap3, f10, f0Var4, z13, str7, c2558y3, str6, interfaceC5453k3, i32, lVar9, (InterfaceC6988n) obj, iM, iM2, i36);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i27 |= 48;
                if ((i23 & 306783379) != 306783378) {
                    if (i34 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i35 != 0) {
                        bitmap2 = null;
                    }
                    if (i15 != 0) {
                        f0Var2 = null;
                    }
                    if (i17 != 0) {
                        z11 = true;
                    } else {
                        z11 = z10;
                    }
                    if (i19 != 0) {
                        str5 = null;
                    }
                    if (i21 != 0) {
                        c2558y2 = null;
                    }
                    String strA6 = com.apple.android.music.common.coil.a.PNG.a();
                    if (i24 != 0) {
                        interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                    }
                    InterfaceC5453k interfaceC5453k9 = interfaceC5453k2;
                    if (i26 != 0) {
                        i31 = -1;
                    } else {
                        i31 = i10;
                    }
                    if (i29 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    c6994qI.P(-1788209829);
                    z12 = false;
                    if (c2558y2 == null) {
                        jA = C1872a.a(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35658p, c6994qI, 0);
                    } else {
                        jA = c2558y2.f23313a;
                    }
                    c6994qI.Y(false);
                    c6994qI.P(-1788205803);
                    if (z11) {
                        mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.image_border_stroke_width));
                        z12 = false;
                    } else {
                        mB = null;
                    }
                    c6994qI.Y(z12);
                    p446w0.N nA6 = p446w0.O.a(jA, 0L, c6994qI, 0, 14);
                    O0.i iVarA6 = S.J0.a(iVar3, f10, z12);
                    if (f0Var2 == null) {
                        f0Var3 = V0.a0.f23213a;
                    } else {
                        f0Var3 = f0Var2;
                    }
                    C2558y c2558y9 = c2558y2;
                    p308oi.l<? super Y5.b.AbstractC0289b.C0290b, Unit> lVar9 = lVar2;
                    O0.i iVar10 = iVar3;
                    Bitmap bitmap9 = bitmap2;
                    V0.f0 f0Var10 = f0Var3;
                    p446w0.T.a(iVarA6, f0Var10, nA6, null, mB, H0.i.c(-1886339150, true, new a(bitmap9, i31, c2558y9, f10, str4, str5, strA6, interfaceC5453k9, lVar9), c6994qI), c6994qI, 196608, 8);
                    c6994qI = c6994qI;
                    interfaceC5453k3 = interfaceC5453k9;
                    z13 = z11;
                    i32 = i31;
                    c2558y3 = c2558y9;
                    lVar3 = lVar9;
                    bitmap3 = bitmap9;
                    str6 = strA6;
                    iVar4 = iVar10;
                    str7 = str5;
                } else {
                    if (i34 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i35 != 0) {
                        bitmap2 = null;
                    }
                    if (i15 != 0) {
                        f0Var2 = null;
                    }
                    if (i17 != 0) {
                        z11 = true;
                    } else {
                        z11 = z10;
                    }
                    if (i19 != 0) {
                        str5 = null;
                    }
                    if (i21 != 0) {
                        c2558y2 = null;
                    }
                    String strA7 = com.apple.android.music.common.coil.a.PNG.a();
                    if (i24 != 0) {
                        interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                    }
                    InterfaceC5453k interfaceC5453k10 = interfaceC5453k2;
                    if (i26 != 0) {
                        i31 = -1;
                    } else {
                        i31 = i10;
                    }
                    if (i29 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    c6994qI.P(-1788209829);
                    z12 = false;
                    if (c2558y2 == null) {
                        jA = C1872a.a(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35658p, c6994qI, 0);
                    } else {
                        jA = c2558y2.f23313a;
                    }
                    c6994qI.Y(false);
                    c6994qI.P(-1788205803);
                    if (z11) {
                        mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.image_border_stroke_width));
                        z12 = false;
                    } else {
                        mB = null;
                    }
                    c6994qI.Y(z12);
                    p446w0.N nA7 = p446w0.O.a(jA, 0L, c6994qI, 0, 14);
                    O0.i iVarA7 = S.J0.a(iVar3, f10, z12);
                    if (f0Var2 == null) {
                        f0Var3 = V0.a0.f23213a;
                    } else {
                        f0Var3 = f0Var2;
                    }
                    C2558y c2558y10 = c2558y2;
                    p308oi.l<? super Y5.b.AbstractC0289b.C0290b, Unit> lVar10 = lVar2;
                    O0.i iVar11 = iVar3;
                    Bitmap bitmap10 = bitmap2;
                    V0.f0 f0Var11 = f0Var3;
                    p446w0.T.a(iVarA7, f0Var11, nA7, null, mB, H0.i.c(-1886339150, true, new a(bitmap10, i31, c2558y10, f10, str4, str5, strA7, interfaceC5453k10, lVar10), c6994qI), c6994qI, 196608, 8);
                    c6994qI = c6994qI;
                    interfaceC5453k3 = interfaceC5453k10;
                    z13 = z11;
                    i32 = i31;
                    c2558y3 = c2558y10;
                    lVar3 = lVar10;
                    bitmap3 = bitmap10;
                    str6 = strA7;
                    iVar4 = iVar11;
                    str7 = str5;
                }
                f0Var4 = f0Var2;
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: Sb.F1
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                            int iM2 = com.apple.android.music.library3.librarypin.o.m(i12);
                            p308oi.l lVar11 = lVar3;
                            int i36 = i13;
                            G1.a(iVar4, str, bitmap3, f10, f0Var4, z13, str7, c2558y3, str6, interfaceC5453k3, i32, lVar11, (InterfaceC6988n) obj, iM, iM2, i36);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i14 |= 24576;
            f0Var2 = f0Var;
            i17 = i13 & 32;
            if (i17 != 0) {
                i14 |= 196608;
            } else if ((i11 & 196608) == 0) {
                if (c6994qI.c(z10)) {
                    i18 = 131072;
                } else {
                    i18 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i14 |= i18;
            }
            i19 = i13 & 64;
            if (i19 != 0) {
                i14 |= 1572864;
                str5 = str2;
            } else {
                str5 = str2;
                if ((i11 & 1572864) == 0) {
                    if (c6994qI.O(str5)) {
                        i20 = 1048576;
                    } else {
                        i20 = 524288;
                    }
                    i14 |= i20;
                }
            }
            i21 = i13 & 128;
            if (i21 != 0) {
                i14 |= 12582912;
                c2558y2 = c2558y;
            } else {
                c2558y2 = c2558y;
                if ((i11 & 12582912) == 0) {
                    if (c6994qI.O(c2558y2)) {
                        i22 = 8388608;
                    } else {
                        i22 = 4194304;
                    }
                    i14 |= i22;
                }
            }
            i23 = i14 | 100663296;
            i24 = i13 & 512;
            if (i24 != 0) {
                if ((805306368 & i11) == 0) {
                    interfaceC5453k2 = interfaceC5453k;
                    if (c6994qI.O(interfaceC5453k2)) {
                        i25 = 536870912;
                    } else {
                        i25 = 268435456;
                    }
                    i23 |= i25;
                }
                i26 = i13 & 1024;
                if (i26 != 0) {
                    i27 = i12 | 6;
                } else if ((i12 & 6) == 0) {
                    if (c6994qI.e(i10)) {
                        i28 = 4;
                    } else {
                        i28 = 2;
                    }
                    i27 = i12 | i28;
                } else {
                    i27 = i12;
                }
                i29 = i13 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                if (i29 != 0) {
                    if ((i12 & 48) == 0) {
                        if (c6994qI.C(lVar)) {
                            i30 = 32;
                        } else {
                            i30 = 16;
                        }
                        i27 |= i30;
                    }
                    if ((i23 & 306783379) != 306783378) {
                        if (i34 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i35 != 0) {
                            bitmap2 = null;
                        }
                        if (i15 != 0) {
                            f0Var2 = null;
                        }
                        if (i17 != 0) {
                            z11 = true;
                        } else {
                            z11 = z10;
                        }
                        if (i19 != 0) {
                            str5 = null;
                        }
                        if (i21 != 0) {
                            c2558y2 = null;
                        }
                        String strA8 = com.apple.android.music.common.coil.a.PNG.a();
                        if (i24 != 0) {
                            interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                        }
                        InterfaceC5453k interfaceC5453k11 = interfaceC5453k2;
                        if (i26 != 0) {
                            i31 = -1;
                        } else {
                            i31 = i10;
                        }
                        if (i29 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        c6994qI.P(-1788209829);
                        z12 = false;
                        if (c2558y2 == null) {
                            jA = C1872a.a(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35658p, c6994qI, 0);
                        } else {
                            jA = c2558y2.f23313a;
                        }
                        c6994qI.Y(false);
                        c6994qI.P(-1788205803);
                        if (z11) {
                            mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.image_border_stroke_width));
                            z12 = false;
                        } else {
                            mB = null;
                        }
                        c6994qI.Y(z12);
                        p446w0.N nA8 = p446w0.O.a(jA, 0L, c6994qI, 0, 14);
                        O0.i iVarA8 = S.J0.a(iVar3, f10, z12);
                        if (f0Var2 == null) {
                            f0Var3 = V0.a0.f23213a;
                        } else {
                            f0Var3 = f0Var2;
                        }
                        C2558y c2558y11 = c2558y2;
                        p308oi.l<? super Y5.b.AbstractC0289b.C0290b, Unit> lVar11 = lVar2;
                        O0.i iVar12 = iVar3;
                        Bitmap bitmap11 = bitmap2;
                        V0.f0 f0Var12 = f0Var3;
                        p446w0.T.a(iVarA8, f0Var12, nA8, null, mB, H0.i.c(-1886339150, true, new a(bitmap11, i31, c2558y11, f10, str4, str5, strA8, interfaceC5453k11, lVar11), c6994qI), c6994qI, 196608, 8);
                        c6994qI = c6994qI;
                        interfaceC5453k3 = interfaceC5453k11;
                        z13 = z11;
                        i32 = i31;
                        c2558y3 = c2558y11;
                        lVar3 = lVar11;
                        bitmap3 = bitmap11;
                        str6 = strA8;
                        iVar4 = iVar12;
                        str7 = str5;
                    } else {
                        if (i34 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i35 != 0) {
                            bitmap2 = null;
                        }
                        if (i15 != 0) {
                            f0Var2 = null;
                        }
                        if (i17 != 0) {
                            z11 = true;
                        } else {
                            z11 = z10;
                        }
                        if (i19 != 0) {
                            str5 = null;
                        }
                        if (i21 != 0) {
                            c2558y2 = null;
                        }
                        String strA9 = com.apple.android.music.common.coil.a.PNG.a();
                        if (i24 != 0) {
                            interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                        }
                        InterfaceC5453k interfaceC5453k12 = interfaceC5453k2;
                        if (i26 != 0) {
                            i31 = -1;
                        } else {
                            i31 = i10;
                        }
                        if (i29 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        c6994qI.P(-1788209829);
                        z12 = false;
                        if (c2558y2 == null) {
                            jA = C1872a.a(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35658p, c6994qI, 0);
                        } else {
                            jA = c2558y2.f23313a;
                        }
                        c6994qI.Y(false);
                        c6994qI.P(-1788205803);
                        if (z11) {
                            mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.image_border_stroke_width));
                            z12 = false;
                        } else {
                            mB = null;
                        }
                        c6994qI.Y(z12);
                        p446w0.N nA9 = p446w0.O.a(jA, 0L, c6994qI, 0, 14);
                        O0.i iVarA9 = S.J0.a(iVar3, f10, z12);
                        if (f0Var2 == null) {
                            f0Var3 = V0.a0.f23213a;
                        } else {
                            f0Var3 = f0Var2;
                        }
                        C2558y c2558y12 = c2558y2;
                        p308oi.l<? super Y5.b.AbstractC0289b.C0290b, Unit> lVar12 = lVar2;
                        O0.i iVar13 = iVar3;
                        Bitmap bitmap12 = bitmap2;
                        V0.f0 f0Var13 = f0Var3;
                        p446w0.T.a(iVarA9, f0Var13, nA9, null, mB, H0.i.c(-1886339150, true, new a(bitmap12, i31, c2558y12, f10, str4, str5, strA9, interfaceC5453k12, lVar12), c6994qI), c6994qI, 196608, 8);
                        c6994qI = c6994qI;
                        interfaceC5453k3 = interfaceC5453k12;
                        z13 = z11;
                        i32 = i31;
                        c2558y3 = c2558y12;
                        lVar3 = lVar12;
                        bitmap3 = bitmap12;
                        str6 = strA9;
                        iVar4 = iVar13;
                        str7 = str5;
                    }
                    f0Var4 = f0Var2;
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p308oi.p() { // from class: Sb.F1
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                                int iM2 = com.apple.android.music.library3.librarypin.o.m(i12);
                                p308oi.l lVar13 = lVar3;
                                int i36 = i13;
                                G1.a(iVar4, str, bitmap3, f10, f0Var4, z13, str7, c2558y3, str6, interfaceC5453k3, i32, lVar13, (InterfaceC6988n) obj, iM, iM2, i36);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i27 |= 48;
                if ((i23 & 306783379) != 306783378) {
                    if (i34 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i35 != 0) {
                        bitmap2 = null;
                    }
                    if (i15 != 0) {
                        f0Var2 = null;
                    }
                    if (i17 != 0) {
                        z11 = true;
                    } else {
                        z11 = z10;
                    }
                    if (i19 != 0) {
                        str5 = null;
                    }
                    if (i21 != 0) {
                        c2558y2 = null;
                    }
                    String strA10 = com.apple.android.music.common.coil.a.PNG.a();
                    if (i24 != 0) {
                        interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                    }
                    InterfaceC5453k interfaceC5453k13 = interfaceC5453k2;
                    if (i26 != 0) {
                        i31 = -1;
                    } else {
                        i31 = i10;
                    }
                    if (i29 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    c6994qI.P(-1788209829);
                    z12 = false;
                    if (c2558y2 == null) {
                        jA = C1872a.a(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35658p, c6994qI, 0);
                    } else {
                        jA = c2558y2.f23313a;
                    }
                    c6994qI.Y(false);
                    c6994qI.P(-1788205803);
                    if (z11) {
                        mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.image_border_stroke_width));
                        z12 = false;
                    } else {
                        mB = null;
                    }
                    c6994qI.Y(z12);
                    p446w0.N nA10 = p446w0.O.a(jA, 0L, c6994qI, 0, 14);
                    O0.i iVarA10 = S.J0.a(iVar3, f10, z12);
                    if (f0Var2 == null) {
                        f0Var3 = V0.a0.f23213a;
                    } else {
                        f0Var3 = f0Var2;
                    }
                    C2558y c2558y13 = c2558y2;
                    p308oi.l<? super Y5.b.AbstractC0289b.C0290b, Unit> lVar13 = lVar2;
                    O0.i iVar14 = iVar3;
                    Bitmap bitmap13 = bitmap2;
                    V0.f0 f0Var14 = f0Var3;
                    p446w0.T.a(iVarA10, f0Var14, nA10, null, mB, H0.i.c(-1886339150, true, new a(bitmap13, i31, c2558y13, f10, str4, str5, strA10, interfaceC5453k13, lVar13), c6994qI), c6994qI, 196608, 8);
                    c6994qI = c6994qI;
                    interfaceC5453k3 = interfaceC5453k13;
                    z13 = z11;
                    i32 = i31;
                    c2558y3 = c2558y13;
                    lVar3 = lVar13;
                    bitmap3 = bitmap13;
                    str6 = strA10;
                    iVar4 = iVar14;
                    str7 = str5;
                } else {
                    if (i34 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i35 != 0) {
                        bitmap2 = null;
                    }
                    if (i15 != 0) {
                        f0Var2 = null;
                    }
                    if (i17 != 0) {
                        z11 = true;
                    } else {
                        z11 = z10;
                    }
                    if (i19 != 0) {
                        str5 = null;
                    }
                    if (i21 != 0) {
                        c2558y2 = null;
                    }
                    String strA11 = com.apple.android.music.common.coil.a.PNG.a();
                    if (i24 != 0) {
                        interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                    }
                    InterfaceC5453k interfaceC5453k14 = interfaceC5453k2;
                    if (i26 != 0) {
                        i31 = -1;
                    } else {
                        i31 = i10;
                    }
                    if (i29 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    c6994qI.P(-1788209829);
                    z12 = false;
                    if (c2558y2 == null) {
                        jA = C1872a.a(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35658p, c6994qI, 0);
                    } else {
                        jA = c2558y2.f23313a;
                    }
                    c6994qI.Y(false);
                    c6994qI.P(-1788205803);
                    if (z11) {
                        mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.image_border_stroke_width));
                        z12 = false;
                    } else {
                        mB = null;
                    }
                    c6994qI.Y(z12);
                    p446w0.N nA11 = p446w0.O.a(jA, 0L, c6994qI, 0, 14);
                    O0.i iVarA11 = S.J0.a(iVar3, f10, z12);
                    if (f0Var2 == null) {
                        f0Var3 = V0.a0.f23213a;
                    } else {
                        f0Var3 = f0Var2;
                    }
                    C2558y c2558y14 = c2558y2;
                    p308oi.l<? super Y5.b.AbstractC0289b.C0290b, Unit> lVar14 = lVar2;
                    O0.i iVar15 = iVar3;
                    Bitmap bitmap14 = bitmap2;
                    V0.f0 f0Var15 = f0Var3;
                    p446w0.T.a(iVarA11, f0Var15, nA11, null, mB, H0.i.c(-1886339150, true, new a(bitmap14, i31, c2558y14, f10, str4, str5, strA11, interfaceC5453k14, lVar14), c6994qI), c6994qI, 196608, 8);
                    c6994qI = c6994qI;
                    interfaceC5453k3 = interfaceC5453k14;
                    z13 = z11;
                    i32 = i31;
                    c2558y3 = c2558y14;
                    lVar3 = lVar14;
                    bitmap3 = bitmap14;
                    str6 = strA11;
                    iVar4 = iVar15;
                    str7 = str5;
                }
                f0Var4 = f0Var2;
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: Sb.F1
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                            int iM2 = com.apple.android.music.library3.librarypin.o.m(i12);
                            p308oi.l lVar15 = lVar3;
                            int i36 = i13;
                            G1.a(iVar4, str, bitmap3, f10, f0Var4, z13, str7, c2558y3, str6, interfaceC5453k3, i32, lVar15, (InterfaceC6988n) obj, iM, iM2, i36);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i23 = i14 | 905969664;
            interfaceC5453k2 = interfaceC5453k;
            i26 = i13 & 1024;
            if (i26 != 0) {
                i27 = i12 | 6;
            } else if ((i12 & 6) == 0) {
                if (c6994qI.e(i10)) {
                    i28 = 4;
                } else {
                    i28 = 2;
                }
                i27 = i12 | i28;
            } else {
                i27 = i12;
            }
            i29 = i13 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            if (i29 != 0) {
                if ((i12 & 48) == 0) {
                    if (c6994qI.C(lVar)) {
                        i30 = 32;
                    } else {
                        i30 = 16;
                    }
                    i27 |= i30;
                }
                if ((i23 & 306783379) != 306783378) {
                    if (i34 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i35 != 0) {
                        bitmap2 = null;
                    }
                    if (i15 != 0) {
                        f0Var2 = null;
                    }
                    if (i17 != 0) {
                        z11 = true;
                    } else {
                        z11 = z10;
                    }
                    if (i19 != 0) {
                        str5 = null;
                    }
                    if (i21 != 0) {
                        c2558y2 = null;
                    }
                    String strA12 = com.apple.android.music.common.coil.a.PNG.a();
                    if (i24 != 0) {
                        interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                    }
                    InterfaceC5453k interfaceC5453k15 = interfaceC5453k2;
                    if (i26 != 0) {
                        i31 = -1;
                    } else {
                        i31 = i10;
                    }
                    if (i29 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    c6994qI.P(-1788209829);
                    z12 = false;
                    if (c2558y2 == null) {
                        jA = C1872a.a(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35658p, c6994qI, 0);
                    } else {
                        jA = c2558y2.f23313a;
                    }
                    c6994qI.Y(false);
                    c6994qI.P(-1788205803);
                    if (z11) {
                        mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.image_border_stroke_width));
                        z12 = false;
                    } else {
                        mB = null;
                    }
                    c6994qI.Y(z12);
                    p446w0.N nA12 = p446w0.O.a(jA, 0L, c6994qI, 0, 14);
                    O0.i iVarA12 = S.J0.a(iVar3, f10, z12);
                    if (f0Var2 == null) {
                        f0Var3 = V0.a0.f23213a;
                    } else {
                        f0Var3 = f0Var2;
                    }
                    C2558y c2558y15 = c2558y2;
                    p308oi.l<? super Y5.b.AbstractC0289b.C0290b, Unit> lVar15 = lVar2;
                    O0.i iVar16 = iVar3;
                    Bitmap bitmap15 = bitmap2;
                    V0.f0 f0Var16 = f0Var3;
                    p446w0.T.a(iVarA12, f0Var16, nA12, null, mB, H0.i.c(-1886339150, true, new a(bitmap15, i31, c2558y15, f10, str4, str5, strA12, interfaceC5453k15, lVar15), c6994qI), c6994qI, 196608, 8);
                    c6994qI = c6994qI;
                    interfaceC5453k3 = interfaceC5453k15;
                    z13 = z11;
                    i32 = i31;
                    c2558y3 = c2558y15;
                    lVar3 = lVar15;
                    bitmap3 = bitmap15;
                    str6 = strA12;
                    iVar4 = iVar16;
                    str7 = str5;
                } else {
                    if (i34 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i35 != 0) {
                        bitmap2 = null;
                    }
                    if (i15 != 0) {
                        f0Var2 = null;
                    }
                    if (i17 != 0) {
                        z11 = true;
                    } else {
                        z11 = z10;
                    }
                    if (i19 != 0) {
                        str5 = null;
                    }
                    if (i21 != 0) {
                        c2558y2 = null;
                    }
                    String strA13 = com.apple.android.music.common.coil.a.PNG.a();
                    if (i24 != 0) {
                        interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                    }
                    InterfaceC5453k interfaceC5453k16 = interfaceC5453k2;
                    if (i26 != 0) {
                        i31 = -1;
                    } else {
                        i31 = i10;
                    }
                    if (i29 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    c6994qI.P(-1788209829);
                    z12 = false;
                    if (c2558y2 == null) {
                        jA = C1872a.a(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35658p, c6994qI, 0);
                    } else {
                        jA = c2558y2.f23313a;
                    }
                    c6994qI.Y(false);
                    c6994qI.P(-1788205803);
                    if (z11) {
                        mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.image_border_stroke_width));
                        z12 = false;
                    } else {
                        mB = null;
                    }
                    c6994qI.Y(z12);
                    p446w0.N nA13 = p446w0.O.a(jA, 0L, c6994qI, 0, 14);
                    O0.i iVarA13 = S.J0.a(iVar3, f10, z12);
                    if (f0Var2 == null) {
                        f0Var3 = V0.a0.f23213a;
                    } else {
                        f0Var3 = f0Var2;
                    }
                    C2558y c2558y16 = c2558y2;
                    p308oi.l<? super Y5.b.AbstractC0289b.C0290b, Unit> lVar16 = lVar2;
                    O0.i iVar17 = iVar3;
                    Bitmap bitmap16 = bitmap2;
                    V0.f0 f0Var17 = f0Var3;
                    p446w0.T.a(iVarA13, f0Var17, nA13, null, mB, H0.i.c(-1886339150, true, new a(bitmap16, i31, c2558y16, f10, str4, str5, strA13, interfaceC5453k16, lVar16), c6994qI), c6994qI, 196608, 8);
                    c6994qI = c6994qI;
                    interfaceC5453k3 = interfaceC5453k16;
                    z13 = z11;
                    i32 = i31;
                    c2558y3 = c2558y16;
                    lVar3 = lVar16;
                    bitmap3 = bitmap16;
                    str6 = strA13;
                    iVar4 = iVar17;
                    str7 = str5;
                }
                f0Var4 = f0Var2;
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: Sb.F1
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                            int iM2 = com.apple.android.music.library3.librarypin.o.m(i12);
                            p308oi.l lVar17 = lVar3;
                            int i36 = i13;
                            G1.a(iVar4, str, bitmap3, f10, f0Var4, z13, str7, c2558y3, str6, interfaceC5453k3, i32, lVar17, (InterfaceC6988n) obj, iM, iM2, i36);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i27 |= 48;
            if ((i23 & 306783379) != 306783378) {
                if (i34 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i35 != 0) {
                    bitmap2 = null;
                }
                if (i15 != 0) {
                    f0Var2 = null;
                }
                if (i17 != 0) {
                    z11 = true;
                } else {
                    z11 = z10;
                }
                if (i19 != 0) {
                    str5 = null;
                }
                if (i21 != 0) {
                    c2558y2 = null;
                }
                String strA14 = com.apple.android.music.common.coil.a.PNG.a();
                if (i24 != 0) {
                    interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                }
                InterfaceC5453k interfaceC5453k17 = interfaceC5453k2;
                if (i26 != 0) {
                    i31 = -1;
                } else {
                    i31 = i10;
                }
                if (i29 != 0) {
                    lVar2 = null;
                } else {
                    lVar2 = lVar;
                }
                c6994qI.P(-1788209829);
                z12 = false;
                if (c2558y2 == null) {
                    jA = C1872a.a(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35658p, c6994qI, 0);
                } else {
                    jA = c2558y2.f23313a;
                }
                c6994qI.Y(false);
                c6994qI.P(-1788205803);
                if (z11) {
                    mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.image_border_stroke_width));
                    z12 = false;
                } else {
                    mB = null;
                }
                c6994qI.Y(z12);
                p446w0.N nA14 = p446w0.O.a(jA, 0L, c6994qI, 0, 14);
                O0.i iVarA14 = S.J0.a(iVar3, f10, z12);
                if (f0Var2 == null) {
                    f0Var3 = V0.a0.f23213a;
                } else {
                    f0Var3 = f0Var2;
                }
                C2558y c2558y17 = c2558y2;
                p308oi.l<? super Y5.b.AbstractC0289b.C0290b, Unit> lVar17 = lVar2;
                O0.i iVar18 = iVar3;
                Bitmap bitmap17 = bitmap2;
                V0.f0 f0Var18 = f0Var3;
                p446w0.T.a(iVarA14, f0Var18, nA14, null, mB, H0.i.c(-1886339150, true, new a(bitmap17, i31, c2558y17, f10, str4, str5, strA14, interfaceC5453k17, lVar17), c6994qI), c6994qI, 196608, 8);
                c6994qI = c6994qI;
                interfaceC5453k3 = interfaceC5453k17;
                z13 = z11;
                i32 = i31;
                c2558y3 = c2558y17;
                lVar3 = lVar17;
                bitmap3 = bitmap17;
                str6 = strA14;
                iVar4 = iVar18;
                str7 = str5;
            } else {
                if (i34 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i35 != 0) {
                    bitmap2 = null;
                }
                if (i15 != 0) {
                    f0Var2 = null;
                }
                if (i17 != 0) {
                    z11 = true;
                } else {
                    z11 = z10;
                }
                if (i19 != 0) {
                    str5 = null;
                }
                if (i21 != 0) {
                    c2558y2 = null;
                }
                String strA15 = com.apple.android.music.common.coil.a.PNG.a();
                if (i24 != 0) {
                    interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                }
                InterfaceC5453k interfaceC5453k18 = interfaceC5453k2;
                if (i26 != 0) {
                    i31 = -1;
                } else {
                    i31 = i10;
                }
                if (i29 != 0) {
                    lVar2 = null;
                } else {
                    lVar2 = lVar;
                }
                c6994qI.P(-1788209829);
                z12 = false;
                if (c2558y2 == null) {
                    jA = C1872a.a(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35658p, c6994qI, 0);
                } else {
                    jA = c2558y2.f23313a;
                }
                c6994qI.Y(false);
                c6994qI.P(-1788205803);
                if (z11) {
                    mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.image_border_stroke_width));
                    z12 = false;
                } else {
                    mB = null;
                }
                c6994qI.Y(z12);
                p446w0.N nA15 = p446w0.O.a(jA, 0L, c6994qI, 0, 14);
                O0.i iVarA15 = S.J0.a(iVar3, f10, z12);
                if (f0Var2 == null) {
                    f0Var3 = V0.a0.f23213a;
                } else {
                    f0Var3 = f0Var2;
                }
                C2558y c2558y18 = c2558y2;
                p308oi.l<? super Y5.b.AbstractC0289b.C0290b, Unit> lVar18 = lVar2;
                O0.i iVar19 = iVar3;
                Bitmap bitmap18 = bitmap2;
                V0.f0 f0Var19 = f0Var3;
                p446w0.T.a(iVarA15, f0Var19, nA15, null, mB, H0.i.c(-1886339150, true, new a(bitmap18, i31, c2558y18, f10, str4, str5, strA15, interfaceC5453k18, lVar18), c6994qI), c6994qI, 196608, 8);
                c6994qI = c6994qI;
                interfaceC5453k3 = interfaceC5453k18;
                z13 = z11;
                i32 = i31;
                c2558y3 = c2558y18;
                lVar3 = lVar18;
                bitmap3 = bitmap18;
                str6 = strA15;
                iVar4 = iVar19;
                str7 = str5;
            }
            f0Var4 = f0Var2;
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: Sb.F1
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                        int iM2 = com.apple.android.music.library3.librarypin.o.m(i12);
                        p308oi.l lVar19 = lVar3;
                        int i36 = i13;
                        G1.a(iVar4, str, bitmap3, f10, f0Var4, z13, str7, c2558y3, str6, interfaceC5453k3, i32, lVar19, (InterfaceC6988n) obj, iM, iM2, i36);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i14 |= BR.showDescription;
        bitmap2 = bitmap;
        if ((i11 & 3072) == 0) {
            if (c6994qI.d(f10)) {
                i33 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            } else {
                i33 = 1024;
            }
            i14 |= i33;
        }
        i15 = i13 & 16;
        if (i15 != 0) {
            if ((i11 & 24576) == 0) {
                f0Var2 = f0Var;
                if (c6994qI.O(f0Var2)) {
                    i16 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i16 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                }
                i14 |= i16;
            }
            i17 = i13 & 32;
            if (i17 != 0) {
                i14 |= 196608;
            } else if ((i11 & 196608) == 0) {
                if (c6994qI.c(z10)) {
                    i18 = 131072;
                } else {
                    i18 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i14 |= i18;
            }
            i19 = i13 & 64;
            if (i19 != 0) {
                i14 |= 1572864;
                str5 = str2;
            } else {
                str5 = str2;
                if ((i11 & 1572864) == 0) {
                    if (c6994qI.O(str5)) {
                        i20 = 1048576;
                    } else {
                        i20 = 524288;
                    }
                    i14 |= i20;
                }
            }
            i21 = i13 & 128;
            if (i21 != 0) {
                i14 |= 12582912;
                c2558y2 = c2558y;
            } else {
                c2558y2 = c2558y;
                if ((i11 & 12582912) == 0) {
                    if (c6994qI.O(c2558y2)) {
                        i22 = 8388608;
                    } else {
                        i22 = 4194304;
                    }
                    i14 |= i22;
                }
            }
            i23 = i14 | 100663296;
            i24 = i13 & 512;
            if (i24 != 0) {
                if ((805306368 & i11) == 0) {
                    interfaceC5453k2 = interfaceC5453k;
                    if (c6994qI.O(interfaceC5453k2)) {
                        i25 = 536870912;
                    } else {
                        i25 = 268435456;
                    }
                    i23 |= i25;
                }
                i26 = i13 & 1024;
                if (i26 != 0) {
                    i27 = i12 | 6;
                } else if ((i12 & 6) == 0) {
                    if (c6994qI.e(i10)) {
                        i28 = 4;
                    } else {
                        i28 = 2;
                    }
                    i27 = i12 | i28;
                } else {
                    i27 = i12;
                }
                i29 = i13 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                if (i29 != 0) {
                    if ((i12 & 48) == 0) {
                        if (c6994qI.C(lVar)) {
                            i30 = 32;
                        } else {
                            i30 = 16;
                        }
                        i27 |= i30;
                    }
                    if ((i23 & 306783379) != 306783378) {
                        if (i34 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i35 != 0) {
                            bitmap2 = null;
                        }
                        if (i15 != 0) {
                            f0Var2 = null;
                        }
                        if (i17 != 0) {
                            z11 = true;
                        } else {
                            z11 = z10;
                        }
                        if (i19 != 0) {
                            str5 = null;
                        }
                        if (i21 != 0) {
                            c2558y2 = null;
                        }
                        String strA16 = com.apple.android.music.common.coil.a.PNG.a();
                        if (i24 != 0) {
                            interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                        }
                        InterfaceC5453k interfaceC5453k19 = interfaceC5453k2;
                        if (i26 != 0) {
                            i31 = -1;
                        } else {
                            i31 = i10;
                        }
                        if (i29 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        c6994qI.P(-1788209829);
                        z12 = false;
                        if (c2558y2 == null) {
                            jA = C1872a.a(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35658p, c6994qI, 0);
                        } else {
                            jA = c2558y2.f23313a;
                        }
                        c6994qI.Y(false);
                        c6994qI.P(-1788205803);
                        if (z11) {
                            mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.image_border_stroke_width));
                            z12 = false;
                        } else {
                            mB = null;
                        }
                        c6994qI.Y(z12);
                        p446w0.N nA16 = p446w0.O.a(jA, 0L, c6994qI, 0, 14);
                        O0.i iVarA16 = S.J0.a(iVar3, f10, z12);
                        if (f0Var2 == null) {
                            f0Var3 = V0.a0.f23213a;
                        } else {
                            f0Var3 = f0Var2;
                        }
                        C2558y c2558y19 = c2558y2;
                        p308oi.l<? super Y5.b.AbstractC0289b.C0290b, Unit> lVar19 = lVar2;
                        O0.i iVar110 = iVar3;
                        Bitmap bitmap19 = bitmap2;
                        V0.f0 f0Var110 = f0Var3;
                        p446w0.T.a(iVarA16, f0Var110, nA16, null, mB, H0.i.c(-1886339150, true, new a(bitmap19, i31, c2558y19, f10, str4, str5, strA16, interfaceC5453k19, lVar19), c6994qI), c6994qI, 196608, 8);
                        c6994qI = c6994qI;
                        interfaceC5453k3 = interfaceC5453k19;
                        z13 = z11;
                        i32 = i31;
                        c2558y3 = c2558y19;
                        lVar3 = lVar19;
                        bitmap3 = bitmap19;
                        str6 = strA16;
                        iVar4 = iVar110;
                        str7 = str5;
                    } else {
                        if (i34 != 0) {
                            iVar3 = O0.i.a.f14365a;
                        } else {
                            iVar3 = iVar2;
                        }
                        if (i35 != 0) {
                            bitmap2 = null;
                        }
                        if (i15 != 0) {
                            f0Var2 = null;
                        }
                        if (i17 != 0) {
                            z11 = true;
                        } else {
                            z11 = z10;
                        }
                        if (i19 != 0) {
                            str5 = null;
                        }
                        if (i21 != 0) {
                            c2558y2 = null;
                        }
                        String strA17 = com.apple.android.music.common.coil.a.PNG.a();
                        if (i24 != 0) {
                            interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                        }
                        InterfaceC5453k interfaceC5453k110 = interfaceC5453k2;
                        if (i26 != 0) {
                            i31 = -1;
                        } else {
                            i31 = i10;
                        }
                        if (i29 != 0) {
                            lVar2 = null;
                        } else {
                            lVar2 = lVar;
                        }
                        c6994qI.P(-1788209829);
                        z12 = false;
                        if (c2558y2 == null) {
                            jA = C1872a.a(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35658p, c6994qI, 0);
                        } else {
                            jA = c2558y2.f23313a;
                        }
                        c6994qI.Y(false);
                        c6994qI.P(-1788205803);
                        if (z11) {
                            mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.image_border_stroke_width));
                            z12 = false;
                        } else {
                            mB = null;
                        }
                        c6994qI.Y(z12);
                        p446w0.N nA17 = p446w0.O.a(jA, 0L, c6994qI, 0, 14);
                        O0.i iVarA17 = S.J0.a(iVar3, f10, z12);
                        if (f0Var2 == null) {
                            f0Var3 = V0.a0.f23213a;
                        } else {
                            f0Var3 = f0Var2;
                        }
                        C2558y c2558y110 = c2558y2;
                        p308oi.l<? super Y5.b.AbstractC0289b.C0290b, Unit> lVar110 = lVar2;
                        O0.i iVar111 = iVar3;
                        Bitmap bitmap110 = bitmap2;
                        V0.f0 f0Var111 = f0Var3;
                        p446w0.T.a(iVarA17, f0Var111, nA17, null, mB, H0.i.c(-1886339150, true, new a(bitmap110, i31, c2558y110, f10, str4, str5, strA17, interfaceC5453k110, lVar110), c6994qI), c6994qI, 196608, 8);
                        c6994qI = c6994qI;
                        interfaceC5453k3 = interfaceC5453k110;
                        z13 = z11;
                        i32 = i31;
                        c2558y3 = c2558y110;
                        lVar3 = lVar110;
                        bitmap3 = bitmap110;
                        str6 = strA17;
                        iVar4 = iVar111;
                        str7 = str5;
                    }
                    f0Var4 = f0Var2;
                    s0A0 = c6994qI.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p308oi.p() { // from class: Sb.F1
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                                int iM2 = com.apple.android.music.library3.librarypin.o.m(i12);
                                p308oi.l lVar111 = lVar3;
                                int i36 = i13;
                                G1.a(iVar4, str, bitmap3, f10, f0Var4, z13, str7, c2558y3, str6, interfaceC5453k3, i32, lVar111, (InterfaceC6988n) obj, iM, iM2, i36);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i27 |= 48;
                if ((i23 & 306783379) != 306783378) {
                    if (i34 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i35 != 0) {
                        bitmap2 = null;
                    }
                    if (i15 != 0) {
                        f0Var2 = null;
                    }
                    if (i17 != 0) {
                        z11 = true;
                    } else {
                        z11 = z10;
                    }
                    if (i19 != 0) {
                        str5 = null;
                    }
                    if (i21 != 0) {
                        c2558y2 = null;
                    }
                    String strA18 = com.apple.android.music.common.coil.a.PNG.a();
                    if (i24 != 0) {
                        interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                    }
                    InterfaceC5453k interfaceC5453k111 = interfaceC5453k2;
                    if (i26 != 0) {
                        i31 = -1;
                    } else {
                        i31 = i10;
                    }
                    if (i29 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    c6994qI.P(-1788209829);
                    z12 = false;
                    if (c2558y2 == null) {
                        jA = C1872a.a(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35658p, c6994qI, 0);
                    } else {
                        jA = c2558y2.f23313a;
                    }
                    c6994qI.Y(false);
                    c6994qI.P(-1788205803);
                    if (z11) {
                        mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.image_border_stroke_width));
                        z12 = false;
                    } else {
                        mB = null;
                    }
                    c6994qI.Y(z12);
                    p446w0.N nA18 = p446w0.O.a(jA, 0L, c6994qI, 0, 14);
                    O0.i iVarA18 = S.J0.a(iVar3, f10, z12);
                    if (f0Var2 == null) {
                        f0Var3 = V0.a0.f23213a;
                    } else {
                        f0Var3 = f0Var2;
                    }
                    C2558y c2558y111 = c2558y2;
                    p308oi.l<? super Y5.b.AbstractC0289b.C0290b, Unit> lVar111 = lVar2;
                    O0.i iVar112 = iVar3;
                    Bitmap bitmap111 = bitmap2;
                    V0.f0 f0Var112 = f0Var3;
                    p446w0.T.a(iVarA18, f0Var112, nA18, null, mB, H0.i.c(-1886339150, true, new a(bitmap111, i31, c2558y111, f10, str4, str5, strA18, interfaceC5453k111, lVar111), c6994qI), c6994qI, 196608, 8);
                    c6994qI = c6994qI;
                    interfaceC5453k3 = interfaceC5453k111;
                    z13 = z11;
                    i32 = i31;
                    c2558y3 = c2558y111;
                    lVar3 = lVar111;
                    bitmap3 = bitmap111;
                    str6 = strA18;
                    iVar4 = iVar112;
                    str7 = str5;
                } else {
                    if (i34 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i35 != 0) {
                        bitmap2 = null;
                    }
                    if (i15 != 0) {
                        f0Var2 = null;
                    }
                    if (i17 != 0) {
                        z11 = true;
                    } else {
                        z11 = z10;
                    }
                    if (i19 != 0) {
                        str5 = null;
                    }
                    if (i21 != 0) {
                        c2558y2 = null;
                    }
                    String strA19 = com.apple.android.music.common.coil.a.PNG.a();
                    if (i24 != 0) {
                        interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                    }
                    InterfaceC5453k interfaceC5453k112 = interfaceC5453k2;
                    if (i26 != 0) {
                        i31 = -1;
                    } else {
                        i31 = i10;
                    }
                    if (i29 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    c6994qI.P(-1788209829);
                    z12 = false;
                    if (c2558y2 == null) {
                        jA = C1872a.a(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35658p, c6994qI, 0);
                    } else {
                        jA = c2558y2.f23313a;
                    }
                    c6994qI.Y(false);
                    c6994qI.P(-1788205803);
                    if (z11) {
                        mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.image_border_stroke_width));
                        z12 = false;
                    } else {
                        mB = null;
                    }
                    c6994qI.Y(z12);
                    p446w0.N nA19 = p446w0.O.a(jA, 0L, c6994qI, 0, 14);
                    O0.i iVarA19 = S.J0.a(iVar3, f10, z12);
                    if (f0Var2 == null) {
                        f0Var3 = V0.a0.f23213a;
                    } else {
                        f0Var3 = f0Var2;
                    }
                    C2558y c2558y112 = c2558y2;
                    p308oi.l<? super Y5.b.AbstractC0289b.C0290b, Unit> lVar112 = lVar2;
                    O0.i iVar113 = iVar3;
                    Bitmap bitmap112 = bitmap2;
                    V0.f0 f0Var113 = f0Var3;
                    p446w0.T.a(iVarA19, f0Var113, nA19, null, mB, H0.i.c(-1886339150, true, new a(bitmap112, i31, c2558y112, f10, str4, str5, strA19, interfaceC5453k112, lVar112), c6994qI), c6994qI, 196608, 8);
                    c6994qI = c6994qI;
                    interfaceC5453k3 = interfaceC5453k112;
                    z13 = z11;
                    i32 = i31;
                    c2558y3 = c2558y112;
                    lVar3 = lVar112;
                    bitmap3 = bitmap112;
                    str6 = strA19;
                    iVar4 = iVar113;
                    str7 = str5;
                }
                f0Var4 = f0Var2;
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: Sb.F1
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                            int iM2 = com.apple.android.music.library3.librarypin.o.m(i12);
                            p308oi.l lVar113 = lVar3;
                            int i36 = i13;
                            G1.a(iVar4, str, bitmap3, f10, f0Var4, z13, str7, c2558y3, str6, interfaceC5453k3, i32, lVar113, (InterfaceC6988n) obj, iM, iM2, i36);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i23 = i14 | 905969664;
            interfaceC5453k2 = interfaceC5453k;
            i26 = i13 & 1024;
            if (i26 != 0) {
                i27 = i12 | 6;
            } else if ((i12 & 6) == 0) {
                if (c6994qI.e(i10)) {
                    i28 = 4;
                } else {
                    i28 = 2;
                }
                i27 = i12 | i28;
            } else {
                i27 = i12;
            }
            i29 = i13 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            if (i29 != 0) {
                if ((i12 & 48) == 0) {
                    if (c6994qI.C(lVar)) {
                        i30 = 32;
                    } else {
                        i30 = 16;
                    }
                    i27 |= i30;
                }
                if ((i23 & 306783379) != 306783378) {
                    if (i34 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i35 != 0) {
                        bitmap2 = null;
                    }
                    if (i15 != 0) {
                        f0Var2 = null;
                    }
                    if (i17 != 0) {
                        z11 = true;
                    } else {
                        z11 = z10;
                    }
                    if (i19 != 0) {
                        str5 = null;
                    }
                    if (i21 != 0) {
                        c2558y2 = null;
                    }
                    String strA110 = com.apple.android.music.common.coil.a.PNG.a();
                    if (i24 != 0) {
                        interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                    }
                    InterfaceC5453k interfaceC5453k113 = interfaceC5453k2;
                    if (i26 != 0) {
                        i31 = -1;
                    } else {
                        i31 = i10;
                    }
                    if (i29 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    c6994qI.P(-1788209829);
                    z12 = false;
                    if (c2558y2 == null) {
                        jA = C1872a.a(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35658p, c6994qI, 0);
                    } else {
                        jA = c2558y2.f23313a;
                    }
                    c6994qI.Y(false);
                    c6994qI.P(-1788205803);
                    if (z11) {
                        mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.image_border_stroke_width));
                        z12 = false;
                    } else {
                        mB = null;
                    }
                    c6994qI.Y(z12);
                    p446w0.N nA110 = p446w0.O.a(jA, 0L, c6994qI, 0, 14);
                    O0.i iVarA110 = S.J0.a(iVar3, f10, z12);
                    if (f0Var2 == null) {
                        f0Var3 = V0.a0.f23213a;
                    } else {
                        f0Var3 = f0Var2;
                    }
                    C2558y c2558y113 = c2558y2;
                    p308oi.l<? super Y5.b.AbstractC0289b.C0290b, Unit> lVar113 = lVar2;
                    O0.i iVar114 = iVar3;
                    Bitmap bitmap113 = bitmap2;
                    V0.f0 f0Var114 = f0Var3;
                    p446w0.T.a(iVarA110, f0Var114, nA110, null, mB, H0.i.c(-1886339150, true, new a(bitmap113, i31, c2558y113, f10, str4, str5, strA110, interfaceC5453k113, lVar113), c6994qI), c6994qI, 196608, 8);
                    c6994qI = c6994qI;
                    interfaceC5453k3 = interfaceC5453k113;
                    z13 = z11;
                    i32 = i31;
                    c2558y3 = c2558y113;
                    lVar3 = lVar113;
                    bitmap3 = bitmap113;
                    str6 = strA110;
                    iVar4 = iVar114;
                    str7 = str5;
                } else {
                    if (i34 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i35 != 0) {
                        bitmap2 = null;
                    }
                    if (i15 != 0) {
                        f0Var2 = null;
                    }
                    if (i17 != 0) {
                        z11 = true;
                    } else {
                        z11 = z10;
                    }
                    if (i19 != 0) {
                        str5 = null;
                    }
                    if (i21 != 0) {
                        c2558y2 = null;
                    }
                    String strA111 = com.apple.android.music.common.coil.a.PNG.a();
                    if (i24 != 0) {
                        interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                    }
                    InterfaceC5453k interfaceC5453k114 = interfaceC5453k2;
                    if (i26 != 0) {
                        i31 = -1;
                    } else {
                        i31 = i10;
                    }
                    if (i29 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    c6994qI.P(-1788209829);
                    z12 = false;
                    if (c2558y2 == null) {
                        jA = C1872a.a(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35658p, c6994qI, 0);
                    } else {
                        jA = c2558y2.f23313a;
                    }
                    c6994qI.Y(false);
                    c6994qI.P(-1788205803);
                    if (z11) {
                        mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.image_border_stroke_width));
                        z12 = false;
                    } else {
                        mB = null;
                    }
                    c6994qI.Y(z12);
                    p446w0.N nA111 = p446w0.O.a(jA, 0L, c6994qI, 0, 14);
                    O0.i iVarA111 = S.J0.a(iVar3, f10, z12);
                    if (f0Var2 == null) {
                        f0Var3 = V0.a0.f23213a;
                    } else {
                        f0Var3 = f0Var2;
                    }
                    C2558y c2558y114 = c2558y2;
                    p308oi.l<? super Y5.b.AbstractC0289b.C0290b, Unit> lVar114 = lVar2;
                    O0.i iVar115 = iVar3;
                    Bitmap bitmap114 = bitmap2;
                    V0.f0 f0Var115 = f0Var3;
                    p446w0.T.a(iVarA111, f0Var115, nA111, null, mB, H0.i.c(-1886339150, true, new a(bitmap114, i31, c2558y114, f10, str4, str5, strA111, interfaceC5453k114, lVar114), c6994qI), c6994qI, 196608, 8);
                    c6994qI = c6994qI;
                    interfaceC5453k3 = interfaceC5453k114;
                    z13 = z11;
                    i32 = i31;
                    c2558y3 = c2558y114;
                    lVar3 = lVar114;
                    bitmap3 = bitmap114;
                    str6 = strA111;
                    iVar4 = iVar115;
                    str7 = str5;
                }
                f0Var4 = f0Var2;
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: Sb.F1
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                            int iM2 = com.apple.android.music.library3.librarypin.o.m(i12);
                            p308oi.l lVar115 = lVar3;
                            int i36 = i13;
                            G1.a(iVar4, str, bitmap3, f10, f0Var4, z13, str7, c2558y3, str6, interfaceC5453k3, i32, lVar115, (InterfaceC6988n) obj, iM, iM2, i36);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i27 |= 48;
            if ((i23 & 306783379) != 306783378) {
                if (i34 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i35 != 0) {
                    bitmap2 = null;
                }
                if (i15 != 0) {
                    f0Var2 = null;
                }
                if (i17 != 0) {
                    z11 = true;
                } else {
                    z11 = z10;
                }
                if (i19 != 0) {
                    str5 = null;
                }
                if (i21 != 0) {
                    c2558y2 = null;
                }
                String strA112 = com.apple.android.music.common.coil.a.PNG.a();
                if (i24 != 0) {
                    interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                }
                InterfaceC5453k interfaceC5453k115 = interfaceC5453k2;
                if (i26 != 0) {
                    i31 = -1;
                } else {
                    i31 = i10;
                }
                if (i29 != 0) {
                    lVar2 = null;
                } else {
                    lVar2 = lVar;
                }
                c6994qI.P(-1788209829);
                z12 = false;
                if (c2558y2 == null) {
                    jA = C1872a.a(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35658p, c6994qI, 0);
                } else {
                    jA = c2558y2.f23313a;
                }
                c6994qI.Y(false);
                c6994qI.P(-1788205803);
                if (z11) {
                    mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.image_border_stroke_width));
                    z12 = false;
                } else {
                    mB = null;
                }
                c6994qI.Y(z12);
                p446w0.N nA112 = p446w0.O.a(jA, 0L, c6994qI, 0, 14);
                O0.i iVarA112 = S.J0.a(iVar3, f10, z12);
                if (f0Var2 == null) {
                    f0Var3 = V0.a0.f23213a;
                } else {
                    f0Var3 = f0Var2;
                }
                C2558y c2558y115 = c2558y2;
                p308oi.l<? super Y5.b.AbstractC0289b.C0290b, Unit> lVar115 = lVar2;
                O0.i iVar116 = iVar3;
                Bitmap bitmap115 = bitmap2;
                V0.f0 f0Var116 = f0Var3;
                p446w0.T.a(iVarA112, f0Var116, nA112, null, mB, H0.i.c(-1886339150, true, new a(bitmap115, i31, c2558y115, f10, str4, str5, strA112, interfaceC5453k115, lVar115), c6994qI), c6994qI, 196608, 8);
                c6994qI = c6994qI;
                interfaceC5453k3 = interfaceC5453k115;
                z13 = z11;
                i32 = i31;
                c2558y3 = c2558y115;
                lVar3 = lVar115;
                bitmap3 = bitmap115;
                str6 = strA112;
                iVar4 = iVar116;
                str7 = str5;
            } else {
                if (i34 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i35 != 0) {
                    bitmap2 = null;
                }
                if (i15 != 0) {
                    f0Var2 = null;
                }
                if (i17 != 0) {
                    z11 = true;
                } else {
                    z11 = z10;
                }
                if (i19 != 0) {
                    str5 = null;
                }
                if (i21 != 0) {
                    c2558y2 = null;
                }
                String strA113 = com.apple.android.music.common.coil.a.PNG.a();
                if (i24 != 0) {
                    interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                }
                InterfaceC5453k interfaceC5453k116 = interfaceC5453k2;
                if (i26 != 0) {
                    i31 = -1;
                } else {
                    i31 = i10;
                }
                if (i29 != 0) {
                    lVar2 = null;
                } else {
                    lVar2 = lVar;
                }
                c6994qI.P(-1788209829);
                z12 = false;
                if (c2558y2 == null) {
                    jA = C1872a.a(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35658p, c6994qI, 0);
                } else {
                    jA = c2558y2.f23313a;
                }
                c6994qI.Y(false);
                c6994qI.P(-1788205803);
                if (z11) {
                    mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.image_border_stroke_width));
                    z12 = false;
                } else {
                    mB = null;
                }
                c6994qI.Y(z12);
                p446w0.N nA113 = p446w0.O.a(jA, 0L, c6994qI, 0, 14);
                O0.i iVarA113 = S.J0.a(iVar3, f10, z12);
                if (f0Var2 == null) {
                    f0Var3 = V0.a0.f23213a;
                } else {
                    f0Var3 = f0Var2;
                }
                C2558y c2558y116 = c2558y2;
                p308oi.l<? super Y5.b.AbstractC0289b.C0290b, Unit> lVar116 = lVar2;
                O0.i iVar117 = iVar3;
                Bitmap bitmap116 = bitmap2;
                V0.f0 f0Var117 = f0Var3;
                p446w0.T.a(iVarA113, f0Var117, nA113, null, mB, H0.i.c(-1886339150, true, new a(bitmap116, i31, c2558y116, f10, str4, str5, strA113, interfaceC5453k116, lVar116), c6994qI), c6994qI, 196608, 8);
                c6994qI = c6994qI;
                interfaceC5453k3 = interfaceC5453k116;
                z13 = z11;
                i32 = i31;
                c2558y3 = c2558y116;
                lVar3 = lVar116;
                bitmap3 = bitmap116;
                str6 = strA113;
                iVar4 = iVar117;
                str7 = str5;
            }
            f0Var4 = f0Var2;
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: Sb.F1
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                        int iM2 = com.apple.android.music.library3.librarypin.o.m(i12);
                        p308oi.l lVar117 = lVar3;
                        int i36 = i13;
                        G1.a(iVar4, str, bitmap3, f10, f0Var4, z13, str7, c2558y3, str6, interfaceC5453k3, i32, lVar117, (InterfaceC6988n) obj, iM, iM2, i36);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i14 |= 24576;
        f0Var2 = f0Var;
        i17 = i13 & 32;
        if (i17 != 0) {
            i14 |= 196608;
        } else if ((i11 & 196608) == 0) {
            if (c6994qI.c(z10)) {
                i18 = 131072;
            } else {
                i18 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            i14 |= i18;
        }
        i19 = i13 & 64;
        if (i19 != 0) {
            i14 |= 1572864;
            str5 = str2;
        } else {
            str5 = str2;
            if ((i11 & 1572864) == 0) {
                if (c6994qI.O(str5)) {
                    i20 = 1048576;
                } else {
                    i20 = 524288;
                }
                i14 |= i20;
            }
        }
        i21 = i13 & 128;
        if (i21 != 0) {
            i14 |= 12582912;
            c2558y2 = c2558y;
        } else {
            c2558y2 = c2558y;
            if ((i11 & 12582912) == 0) {
                if (c6994qI.O(c2558y2)) {
                    i22 = 8388608;
                } else {
                    i22 = 4194304;
                }
                i14 |= i22;
            }
        }
        i23 = i14 | 100663296;
        i24 = i13 & 512;
        if (i24 != 0) {
            if ((805306368 & i11) == 0) {
                interfaceC5453k2 = interfaceC5453k;
                if (c6994qI.O(interfaceC5453k2)) {
                    i25 = 536870912;
                } else {
                    i25 = 268435456;
                }
                i23 |= i25;
            }
            i26 = i13 & 1024;
            if (i26 != 0) {
                i27 = i12 | 6;
            } else if ((i12 & 6) == 0) {
                if (c6994qI.e(i10)) {
                    i28 = 4;
                } else {
                    i28 = 2;
                }
                i27 = i12 | i28;
            } else {
                i27 = i12;
            }
            i29 = i13 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            if (i29 != 0) {
                if ((i12 & 48) == 0) {
                    if (c6994qI.C(lVar)) {
                        i30 = 32;
                    } else {
                        i30 = 16;
                    }
                    i27 |= i30;
                }
                if ((i23 & 306783379) != 306783378) {
                    if (i34 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i35 != 0) {
                        bitmap2 = null;
                    }
                    if (i15 != 0) {
                        f0Var2 = null;
                    }
                    if (i17 != 0) {
                        z11 = true;
                    } else {
                        z11 = z10;
                    }
                    if (i19 != 0) {
                        str5 = null;
                    }
                    if (i21 != 0) {
                        c2558y2 = null;
                    }
                    String strA114 = com.apple.android.music.common.coil.a.PNG.a();
                    if (i24 != 0) {
                        interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                    }
                    InterfaceC5453k interfaceC5453k117 = interfaceC5453k2;
                    if (i26 != 0) {
                        i31 = -1;
                    } else {
                        i31 = i10;
                    }
                    if (i29 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    c6994qI.P(-1788209829);
                    z12 = false;
                    if (c2558y2 == null) {
                        jA = C1872a.a(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35658p, c6994qI, 0);
                    } else {
                        jA = c2558y2.f23313a;
                    }
                    c6994qI.Y(false);
                    c6994qI.P(-1788205803);
                    if (z11) {
                        mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.image_border_stroke_width));
                        z12 = false;
                    } else {
                        mB = null;
                    }
                    c6994qI.Y(z12);
                    p446w0.N nA114 = p446w0.O.a(jA, 0L, c6994qI, 0, 14);
                    O0.i iVarA114 = S.J0.a(iVar3, f10, z12);
                    if (f0Var2 == null) {
                        f0Var3 = V0.a0.f23213a;
                    } else {
                        f0Var3 = f0Var2;
                    }
                    C2558y c2558y117 = c2558y2;
                    p308oi.l<? super Y5.b.AbstractC0289b.C0290b, Unit> lVar117 = lVar2;
                    O0.i iVar118 = iVar3;
                    Bitmap bitmap117 = bitmap2;
                    V0.f0 f0Var118 = f0Var3;
                    p446w0.T.a(iVarA114, f0Var118, nA114, null, mB, H0.i.c(-1886339150, true, new a(bitmap117, i31, c2558y117, f10, str4, str5, strA114, interfaceC5453k117, lVar117), c6994qI), c6994qI, 196608, 8);
                    c6994qI = c6994qI;
                    interfaceC5453k3 = interfaceC5453k117;
                    z13 = z11;
                    i32 = i31;
                    c2558y3 = c2558y117;
                    lVar3 = lVar117;
                    bitmap3 = bitmap117;
                    str6 = strA114;
                    iVar4 = iVar118;
                    str7 = str5;
                } else {
                    if (i34 != 0) {
                        iVar3 = O0.i.a.f14365a;
                    } else {
                        iVar3 = iVar2;
                    }
                    if (i35 != 0) {
                        bitmap2 = null;
                    }
                    if (i15 != 0) {
                        f0Var2 = null;
                    }
                    if (i17 != 0) {
                        z11 = true;
                    } else {
                        z11 = z10;
                    }
                    if (i19 != 0) {
                        str5 = null;
                    }
                    if (i21 != 0) {
                        c2558y2 = null;
                    }
                    String strA115 = com.apple.android.music.common.coil.a.PNG.a();
                    if (i24 != 0) {
                        interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                    }
                    InterfaceC5453k interfaceC5453k118 = interfaceC5453k2;
                    if (i26 != 0) {
                        i31 = -1;
                    } else {
                        i31 = i10;
                    }
                    if (i29 != 0) {
                        lVar2 = null;
                    } else {
                        lVar2 = lVar;
                    }
                    c6994qI.P(-1788209829);
                    z12 = false;
                    if (c2558y2 == null) {
                        jA = C1872a.a(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35658p, c6994qI, 0);
                    } else {
                        jA = c2558y2.f23313a;
                    }
                    c6994qI.Y(false);
                    c6994qI.P(-1788205803);
                    if (z11) {
                        mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.image_border_stroke_width));
                        z12 = false;
                    } else {
                        mB = null;
                    }
                    c6994qI.Y(z12);
                    p446w0.N nA115 = p446w0.O.a(jA, 0L, c6994qI, 0, 14);
                    O0.i iVarA115 = S.J0.a(iVar3, f10, z12);
                    if (f0Var2 == null) {
                        f0Var3 = V0.a0.f23213a;
                    } else {
                        f0Var3 = f0Var2;
                    }
                    C2558y c2558y118 = c2558y2;
                    p308oi.l<? super Y5.b.AbstractC0289b.C0290b, Unit> lVar118 = lVar2;
                    O0.i iVar119 = iVar3;
                    Bitmap bitmap118 = bitmap2;
                    V0.f0 f0Var119 = f0Var3;
                    p446w0.T.a(iVarA115, f0Var119, nA115, null, mB, H0.i.c(-1886339150, true, new a(bitmap118, i31, c2558y118, f10, str4, str5, strA115, interfaceC5453k118, lVar118), c6994qI), c6994qI, 196608, 8);
                    c6994qI = c6994qI;
                    interfaceC5453k3 = interfaceC5453k118;
                    z13 = z11;
                    i32 = i31;
                    c2558y3 = c2558y118;
                    lVar3 = lVar118;
                    bitmap3 = bitmap118;
                    str6 = strA115;
                    iVar4 = iVar119;
                    str7 = str5;
                }
                f0Var4 = f0Var2;
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: Sb.F1
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                            int iM2 = com.apple.android.music.library3.librarypin.o.m(i12);
                            p308oi.l lVar119 = lVar3;
                            int i36 = i13;
                            G1.a(iVar4, str, bitmap3, f10, f0Var4, z13, str7, c2558y3, str6, interfaceC5453k3, i32, lVar119, (InterfaceC6988n) obj, iM, iM2, i36);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i27 |= 48;
            if ((i23 & 306783379) != 306783378) {
                if (i34 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i35 != 0) {
                    bitmap2 = null;
                }
                if (i15 != 0) {
                    f0Var2 = null;
                }
                if (i17 != 0) {
                    z11 = true;
                } else {
                    z11 = z10;
                }
                if (i19 != 0) {
                    str5 = null;
                }
                if (i21 != 0) {
                    c2558y2 = null;
                }
                String strA116 = com.apple.android.music.common.coil.a.PNG.a();
                if (i24 != 0) {
                    interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                }
                InterfaceC5453k interfaceC5453k119 = interfaceC5453k2;
                if (i26 != 0) {
                    i31 = -1;
                } else {
                    i31 = i10;
                }
                if (i29 != 0) {
                    lVar2 = null;
                } else {
                    lVar2 = lVar;
                }
                c6994qI.P(-1788209829);
                z12 = false;
                if (c2558y2 == null) {
                    jA = C1872a.a(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35658p, c6994qI, 0);
                } else {
                    jA = c2558y2.f23313a;
                }
                c6994qI.Y(false);
                c6994qI.P(-1788205803);
                if (z11) {
                    mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.image_border_stroke_width));
                    z12 = false;
                } else {
                    mB = null;
                }
                c6994qI.Y(z12);
                p446w0.N nA116 = p446w0.O.a(jA, 0L, c6994qI, 0, 14);
                O0.i iVarA116 = S.J0.a(iVar3, f10, z12);
                if (f0Var2 == null) {
                    f0Var3 = V0.a0.f23213a;
                } else {
                    f0Var3 = f0Var2;
                }
                C2558y c2558y119 = c2558y2;
                p308oi.l<? super Y5.b.AbstractC0289b.C0290b, Unit> lVar119 = lVar2;
                O0.i iVar1110 = iVar3;
                Bitmap bitmap119 = bitmap2;
                V0.f0 f0Var1110 = f0Var3;
                p446w0.T.a(iVarA116, f0Var1110, nA116, null, mB, H0.i.c(-1886339150, true, new a(bitmap119, i31, c2558y119, f10, str4, str5, strA116, interfaceC5453k119, lVar119), c6994qI), c6994qI, 196608, 8);
                c6994qI = c6994qI;
                interfaceC5453k3 = interfaceC5453k119;
                z13 = z11;
                i32 = i31;
                c2558y3 = c2558y119;
                lVar3 = lVar119;
                bitmap3 = bitmap119;
                str6 = strA116;
                iVar4 = iVar1110;
                str7 = str5;
            } else {
                if (i34 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i35 != 0) {
                    bitmap2 = null;
                }
                if (i15 != 0) {
                    f0Var2 = null;
                }
                if (i17 != 0) {
                    z11 = true;
                } else {
                    z11 = z10;
                }
                if (i19 != 0) {
                    str5 = null;
                }
                if (i21 != 0) {
                    c2558y2 = null;
                }
                String strA117 = com.apple.android.music.common.coil.a.PNG.a();
                if (i24 != 0) {
                    interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                }
                InterfaceC5453k interfaceC5453k1110 = interfaceC5453k2;
                if (i26 != 0) {
                    i31 = -1;
                } else {
                    i31 = i10;
                }
                if (i29 != 0) {
                    lVar2 = null;
                } else {
                    lVar2 = lVar;
                }
                c6994qI.P(-1788209829);
                z12 = false;
                if (c2558y2 == null) {
                    jA = C1872a.a(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35658p, c6994qI, 0);
                } else {
                    jA = c2558y2.f23313a;
                }
                c6994qI.Y(false);
                c6994qI.P(-1788205803);
                if (z11) {
                    mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.image_border_stroke_width));
                    z12 = false;
                } else {
                    mB = null;
                }
                c6994qI.Y(z12);
                p446w0.N nA117 = p446w0.O.a(jA, 0L, c6994qI, 0, 14);
                O0.i iVarA117 = S.J0.a(iVar3, f10, z12);
                if (f0Var2 == null) {
                    f0Var3 = V0.a0.f23213a;
                } else {
                    f0Var3 = f0Var2;
                }
                C2558y c2558y1110 = c2558y2;
                p308oi.l<? super Y5.b.AbstractC0289b.C0290b, Unit> lVar1110 = lVar2;
                O0.i iVar1111 = iVar3;
                Bitmap bitmap1110 = bitmap2;
                V0.f0 f0Var1111 = f0Var3;
                p446w0.T.a(iVarA117, f0Var1111, nA117, null, mB, H0.i.c(-1886339150, true, new a(bitmap1110, i31, c2558y1110, f10, str4, str5, strA117, interfaceC5453k1110, lVar1110), c6994qI), c6994qI, 196608, 8);
                c6994qI = c6994qI;
                interfaceC5453k3 = interfaceC5453k1110;
                z13 = z11;
                i32 = i31;
                c2558y3 = c2558y1110;
                lVar3 = lVar1110;
                bitmap3 = bitmap1110;
                str6 = strA117;
                iVar4 = iVar1111;
                str7 = str5;
            }
            f0Var4 = f0Var2;
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: Sb.F1
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                        int iM2 = com.apple.android.music.library3.librarypin.o.m(i12);
                        p308oi.l lVar1111 = lVar3;
                        int i36 = i13;
                        G1.a(iVar4, str, bitmap3, f10, f0Var4, z13, str7, c2558y3, str6, interfaceC5453k3, i32, lVar1111, (InterfaceC6988n) obj, iM, iM2, i36);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i23 = i14 | 905969664;
        interfaceC5453k2 = interfaceC5453k;
        i26 = i13 & 1024;
        if (i26 != 0) {
            i27 = i12 | 6;
        } else if ((i12 & 6) == 0) {
            if (c6994qI.e(i10)) {
                i28 = 4;
            } else {
                i28 = 2;
            }
            i27 = i12 | i28;
        } else {
            i27 = i12;
        }
        i29 = i13 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
        if (i29 != 0) {
            if ((i12 & 48) == 0) {
                if (c6994qI.C(lVar)) {
                    i30 = 32;
                } else {
                    i30 = 16;
                }
                i27 |= i30;
            }
            if ((i23 & 306783379) != 306783378) {
                if (i34 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i35 != 0) {
                    bitmap2 = null;
                }
                if (i15 != 0) {
                    f0Var2 = null;
                }
                if (i17 != 0) {
                    z11 = true;
                } else {
                    z11 = z10;
                }
                if (i19 != 0) {
                    str5 = null;
                }
                if (i21 != 0) {
                    c2558y2 = null;
                }
                String strA118 = com.apple.android.music.common.coil.a.PNG.a();
                if (i24 != 0) {
                    interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                }
                InterfaceC5453k interfaceC5453k1111 = interfaceC5453k2;
                if (i26 != 0) {
                    i31 = -1;
                } else {
                    i31 = i10;
                }
                if (i29 != 0) {
                    lVar2 = null;
                } else {
                    lVar2 = lVar;
                }
                c6994qI.P(-1788209829);
                z12 = false;
                if (c2558y2 == null) {
                    jA = C1872a.a(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35658p, c6994qI, 0);
                } else {
                    jA = c2558y2.f23313a;
                }
                c6994qI.Y(false);
                c6994qI.P(-1788205803);
                if (z11) {
                    mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.image_border_stroke_width));
                    z12 = false;
                } else {
                    mB = null;
                }
                c6994qI.Y(z12);
                p446w0.N nA118 = p446w0.O.a(jA, 0L, c6994qI, 0, 14);
                O0.i iVarA118 = S.J0.a(iVar3, f10, z12);
                if (f0Var2 == null) {
                    f0Var3 = V0.a0.f23213a;
                } else {
                    f0Var3 = f0Var2;
                }
                C2558y c2558y1111 = c2558y2;
                p308oi.l<? super Y5.b.AbstractC0289b.C0290b, Unit> lVar1111 = lVar2;
                O0.i iVar1112 = iVar3;
                Bitmap bitmap1111 = bitmap2;
                V0.f0 f0Var1112 = f0Var3;
                p446w0.T.a(iVarA118, f0Var1112, nA118, null, mB, H0.i.c(-1886339150, true, new a(bitmap1111, i31, c2558y1111, f10, str4, str5, strA118, interfaceC5453k1111, lVar1111), c6994qI), c6994qI, 196608, 8);
                c6994qI = c6994qI;
                interfaceC5453k3 = interfaceC5453k1111;
                z13 = z11;
                i32 = i31;
                c2558y3 = c2558y1111;
                lVar3 = lVar1111;
                bitmap3 = bitmap1111;
                str6 = strA118;
                iVar4 = iVar1112;
                str7 = str5;
            } else {
                if (i34 != 0) {
                    iVar3 = O0.i.a.f14365a;
                } else {
                    iVar3 = iVar2;
                }
                if (i35 != 0) {
                    bitmap2 = null;
                }
                if (i15 != 0) {
                    f0Var2 = null;
                }
                if (i17 != 0) {
                    z11 = true;
                } else {
                    z11 = z10;
                }
                if (i19 != 0) {
                    str5 = null;
                }
                if (i21 != 0) {
                    c2558y2 = null;
                }
                String strA119 = com.apple.android.music.common.coil.a.PNG.a();
                if (i24 != 0) {
                    interfaceC5453k2 = InterfaceC5453k.a.f64980b;
                }
                InterfaceC5453k interfaceC5453k1112 = interfaceC5453k2;
                if (i26 != 0) {
                    i31 = -1;
                } else {
                    i31 = i10;
                }
                if (i29 != 0) {
                    lVar2 = null;
                } else {
                    lVar2 = lVar;
                }
                c6994qI.P(-1788209829);
                z12 = false;
                if (c2558y2 == null) {
                    jA = C1872a.a(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35658p, c6994qI, 0);
                } else {
                    jA = c2558y2.f23313a;
                }
                c6994qI.Y(false);
                c6994qI.P(-1788205803);
                if (z11) {
                    mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.image_border_stroke_width));
                    z12 = false;
                } else {
                    mB = null;
                }
                c6994qI.Y(z12);
                p446w0.N nA119 = p446w0.O.a(jA, 0L, c6994qI, 0, 14);
                O0.i iVarA119 = S.J0.a(iVar3, f10, z12);
                if (f0Var2 == null) {
                    f0Var3 = V0.a0.f23213a;
                } else {
                    f0Var3 = f0Var2;
                }
                C2558y c2558y1112 = c2558y2;
                p308oi.l<? super Y5.b.AbstractC0289b.C0290b, Unit> lVar1112 = lVar2;
                O0.i iVar1113 = iVar3;
                Bitmap bitmap1112 = bitmap2;
                V0.f0 f0Var1113 = f0Var3;
                p446w0.T.a(iVarA119, f0Var1113, nA119, null, mB, H0.i.c(-1886339150, true, new a(bitmap1112, i31, c2558y1112, f10, str4, str5, strA119, interfaceC5453k1112, lVar1112), c6994qI), c6994qI, 196608, 8);
                c6994qI = c6994qI;
                interfaceC5453k3 = interfaceC5453k1112;
                z13 = z11;
                i32 = i31;
                c2558y3 = c2558y1112;
                lVar3 = lVar1112;
                bitmap3 = bitmap1112;
                str6 = strA119;
                iVar4 = iVar1113;
                str7 = str5;
            }
            f0Var4 = f0Var2;
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: Sb.F1
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                        int iM2 = com.apple.android.music.library3.librarypin.o.m(i12);
                        p308oi.l lVar1113 = lVar3;
                        int i36 = i13;
                        G1.a(iVar4, str, bitmap3, f10, f0Var4, z13, str7, c2558y3, str6, interfaceC5453k3, i32, lVar1113, (InterfaceC6988n) obj, iM, iM2, i36);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i27 |= 48;
        if ((i23 & 306783379) != 306783378) {
            if (i34 != 0) {
                iVar3 = O0.i.a.f14365a;
            } else {
                iVar3 = iVar2;
            }
            if (i35 != 0) {
                bitmap2 = null;
            }
            if (i15 != 0) {
                f0Var2 = null;
            }
            if (i17 != 0) {
                z11 = true;
            } else {
                z11 = z10;
            }
            if (i19 != 0) {
                str5 = null;
            }
            if (i21 != 0) {
                c2558y2 = null;
            }
            String strA1110 = com.apple.android.music.common.coil.a.PNG.a();
            if (i24 != 0) {
                interfaceC5453k2 = InterfaceC5453k.a.f64980b;
            }
            InterfaceC5453k interfaceC5453k1113 = interfaceC5453k2;
            if (i26 != 0) {
                i31 = -1;
            } else {
                i31 = i10;
            }
            if (i29 != 0) {
                lVar2 = null;
            } else {
                lVar2 = lVar;
            }
            c6994qI.P(-1788209829);
            z12 = false;
            if (c2558y2 == null) {
                jA = C1872a.a(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35658p, c6994qI, 0);
            } else {
                jA = c2558y2.f23313a;
            }
            c6994qI.Y(false);
            c6994qI.P(-1788205803);
            if (z11) {
                mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.image_border_stroke_width));
                z12 = false;
            } else {
                mB = null;
            }
            c6994qI.Y(z12);
            p446w0.N nA1110 = p446w0.O.a(jA, 0L, c6994qI, 0, 14);
            O0.i iVarA1110 = S.J0.a(iVar3, f10, z12);
            if (f0Var2 == null) {
                f0Var3 = V0.a0.f23213a;
            } else {
                f0Var3 = f0Var2;
            }
            C2558y c2558y1113 = c2558y2;
            p308oi.l<? super Y5.b.AbstractC0289b.C0290b, Unit> lVar1113 = lVar2;
            O0.i iVar1114 = iVar3;
            Bitmap bitmap1113 = bitmap2;
            V0.f0 f0Var1114 = f0Var3;
            p446w0.T.a(iVarA1110, f0Var1114, nA1110, null, mB, H0.i.c(-1886339150, true, new a(bitmap1113, i31, c2558y1113, f10, str4, str5, strA1110, interfaceC5453k1113, lVar1113), c6994qI), c6994qI, 196608, 8);
            c6994qI = c6994qI;
            interfaceC5453k3 = interfaceC5453k1113;
            z13 = z11;
            i32 = i31;
            c2558y3 = c2558y1113;
            lVar3 = lVar1113;
            bitmap3 = bitmap1113;
            str6 = strA1110;
            iVar4 = iVar1114;
            str7 = str5;
        } else {
            if (i34 != 0) {
                iVar3 = O0.i.a.f14365a;
            } else {
                iVar3 = iVar2;
            }
            if (i35 != 0) {
                bitmap2 = null;
            }
            if (i15 != 0) {
                f0Var2 = null;
            }
            if (i17 != 0) {
                z11 = true;
            } else {
                z11 = z10;
            }
            if (i19 != 0) {
                str5 = null;
            }
            if (i21 != 0) {
                c2558y2 = null;
            }
            String strA1111 = com.apple.android.music.common.coil.a.PNG.a();
            if (i24 != 0) {
                interfaceC5453k2 = InterfaceC5453k.a.f64980b;
            }
            InterfaceC5453k interfaceC5453k1114 = interfaceC5453k2;
            if (i26 != 0) {
                i31 = -1;
            } else {
                i31 = i10;
            }
            if (i29 != 0) {
                lVar2 = null;
            } else {
                lVar2 = lVar;
            }
            c6994qI.P(-1788209829);
            z12 = false;
            if (c2558y2 == null) {
                jA = C1872a.a(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35658p, c6994qI, 0);
            } else {
                jA = c2558y2.f23313a;
            }
            c6994qI.Y(false);
            c6994qI.P(-1788205803);
            if (z11) {
                mB = Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.image_border_stroke_width));
                z12 = false;
            } else {
                mB = null;
            }
            c6994qI.Y(z12);
            p446w0.N nA1111 = p446w0.O.a(jA, 0L, c6994qI, 0, 14);
            O0.i iVarA1111 = S.J0.a(iVar3, f10, z12);
            if (f0Var2 == null) {
                f0Var3 = V0.a0.f23213a;
            } else {
                f0Var3 = f0Var2;
            }
            C2558y c2558y1114 = c2558y2;
            p308oi.l<? super Y5.b.AbstractC0289b.C0290b, Unit> lVar1114 = lVar2;
            O0.i iVar1115 = iVar3;
            Bitmap bitmap1114 = bitmap2;
            V0.f0 f0Var1115 = f0Var3;
            p446w0.T.a(iVarA1111, f0Var1115, nA1111, null, mB, H0.i.c(-1886339150, true, new a(bitmap1114, i31, c2558y1114, f10, str4, str5, strA1111, interfaceC5453k1114, lVar1114), c6994qI), c6994qI, 196608, 8);
            c6994qI = c6994qI;
            interfaceC5453k3 = interfaceC5453k1114;
            z13 = z11;
            i32 = i31;
            c2558y3 = c2558y1114;
            lVar3 = lVar1114;
            bitmap3 = bitmap1114;
            str6 = strA1111;
            iVar4 = iVar1115;
            str7 = str5;
        }
        f0Var4 = f0Var2;
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Sb.F1
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                    int iM2 = com.apple.android.music.library3.librarypin.o.m(i12);
                    p308oi.l lVar1115 = lVar3;
                    int i36 = i13;
                    G1.a(iVar4, str, bitmap3, f10, f0Var4, z13, str7, c2558y3, str6, interfaceC5453k3, i32, lVar1115, (InterfaceC6988n) obj, iM, iM2, i36);
                    return Unit.f62964a;
                }
            };
        }
    }
}
