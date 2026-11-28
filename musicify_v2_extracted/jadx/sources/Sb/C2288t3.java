package Sb;

import S.C2062f1;
import S.InterfaceC2050b1;
import V0.C2558y;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Sb.t3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2288t3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f20478a = 36;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f20479b = (float) 0.5d;

    /* JADX INFO: renamed from: Sb.t3$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<InterfaceC2050b1, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f20480a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f20481b;

        public a(String str, long j10) {
            this.f20480a = str;
            this.f20481b = j10;
        }

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2050b1 interfaceC2050b1, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2050b1 Button = interfaceC2050b1;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(Button, "$this$Button");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                p446w0.S5.b(this.f20480a, null, this.f20481b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) interfaceC6988n2.y(Rb.n.f17010e)).f35710n.d(interfaceC6988n2), interfaceC6988n2, 0, 0, 131066);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: Sb.t3$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20482a;

        static {
            int[] iArr = new int[EnumC2295u3.values().length];
            try {
                iArr[EnumC2295u3.Filled.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2295u3.OutlinedKey.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC2295u3.OutlinedSecondary.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f20482a = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x016b  */
    /* JADX WARN: Code duplicated, block: B:103:0x0172  */
    /* JADX WARN: Code duplicated, block: B:104:0x0174  */
    /* JADX WARN: Code duplicated, block: B:106:0x0178  */
    /* JADX WARN: Code duplicated, block: B:107:0x0180  */
    /* JADX WARN: Code duplicated, block: B:111:0x01da  */
    /* JADX WARN: Code duplicated, block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x005f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0063  */
    /* JADX WARN: Code duplicated, block: B:34:0x006b  */
    /* JADX WARN: Code duplicated, block: B:35:0x006e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0074  */
    /* JADX WARN: Code duplicated, block: B:41:0x007c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0080  */
    /* JADX WARN: Code duplicated, block: B:45:0x0083  */
    /* JADX WARN: Code duplicated, block: B:47:0x008b  */
    /* JADX WARN: Code duplicated, block: B:48:0x008e  */
    /* JADX WARN: Code duplicated, block: B:52:0x009a  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:76:0x0107 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x0109 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x010b  */
    /* JADX WARN: Code duplicated, block: B:79:0x010d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0113  */
    /* JADX WARN: Code duplicated, block: B:82:0x0115  */
    /* JADX WARN: Code duplicated, block: B:85:0x0121 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x0123 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x0125  */
    /* JADX WARN: Code duplicated, block: B:88:0x012b  */
    /* JADX WARN: Code duplicated, block: B:90:0x0131  */
    /* JADX WARN: Code duplicated, block: B:91:0x0137  */
    /* JADX WARN: Code duplicated, block: B:94:0x013e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0140  */
    /* JADX WARN: Code duplicated, block: B:98:0x015e  */
    public static final void a(final String text, final p308oi.a<Unit> onClick, O0.i iVar, boolean z10, long j10, EnumC2295u3 enumC2295u3, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        O0.i iVar2;
        int i13;
        long j11;
        int i14;
        EnumC2295u3 enumC2295u4;
        int i15;
        boolean z11;
        EnumC2295u3 enumC2295u5;
        O0.i iVar3;
        int i16;
        long j12;
        long j13;
        int i17;
        long j14;
        int i18;
        K.M mB;
        C2558y c2558y;
        boolean z12;
        long j15;
        long jB;
        final boolean z13;
        final O0.i iVar4;
        final long j16;
        final EnumC2295u3 enumC2295u6;
        p506z0.S0 s0A0;
        int i19;
        kotlin.jvm.internal.l.g(text, "text");
        kotlin.jvm.internal.l.g(onClick, "onClick");
        C6994q c6994qI = interfaceC6988n.i(-1345253587);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.O(text) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c6994qI.C(onClick) ? 32 : 16;
        }
        int i20 = i11 & 4;
        if (i20 == 0) {
            if ((i10 & BR.showDescription) == 0) {
                iVar2 = iVar;
                i12 |= c6994qI.O(iVar2) ? 256 : 128;
            }
            i13 = i12 | 3072;
            if ((i10 & 24576) == 0) {
                if ((i11 & 16) == 0) {
                    j11 = j10;
                    if (c6994qI.f(j11)) {
                        i19 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    }
                    i13 |= i19;
                } else {
                    j11 = j10;
                }
                i19 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                i13 |= i19;
            } else {
                j11 = j10;
            }
            i14 = i11 & 32;
            if (i14 != 0) {
                if ((196608 & i10) == 0) {
                    enumC2295u4 = enumC2295u3;
                    if (c6994qI.O(enumC2295u4)) {
                        i15 = 131072;
                    } else {
                        i15 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i13 |= i15;
                }
                if ((74899 & i13) == 74898 || !c6994qI.j()) {
                    c6994qI.z0();
                    if ((i10 & 1) != 0 || c6994qI.g0()) {
                        if (i20 != 0) {
                            iVar2 = O0.i.a.f14365a;
                        }
                        if ((i11 & 16) != 0) {
                            i13 &= -57345;
                            j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35652i;
                        }
                        if (i14 != 0) {
                            O0.i iVar5 = iVar2;
                            enumC2295u5 = EnumC2295u3.Filled;
                            iVar3 = iVar5;
                            z11 = true;
                            i16 = i13;
                            j12 = j11;
                        } else {
                            z11 = true;
                        }
                        c6994qI.Z();
                        p506z0.E1 e10 = Rb.n.f17009d;
                        j13 = ((p036bc.a) c6994qI.y(e10)).f35614A;
                        int[] iArr = b.f20482a;
                        i17 = iArr[enumC2295u5.ordinal()];
                        if (i17 != 1) {
                            j14 = C2558y.f23307e;
                        } else if (i17 != 2) {
                            j14 = j12;
                        } else {
                            if (i17 == 3) {
                                throw new p020ai.n();
                            }
                            j14 = j13;
                        }
                        i18 = iArr[enumC2295u5.ordinal()];
                        mB = null;
                        if (i18 != 1) {
                            c2558y = null;
                        } else if (i18 != 2) {
                            c2558y = new C2558y(j12);
                        } else {
                            if (i18 == 3) {
                                throw new p020ai.n();
                            }
                            c2558y = new C2558y(j13);
                        }
                        if (enumC2295u5 == EnumC2295u3.Filled) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        O0.i iVarF = C2062f1.f(iVar3, f20478a);
                        p003a0.g gVar = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35686k;
                        float f10 = 20;
                        float f11 = 0;
                        S.T0 t9 = new S.T0(f10, f11, f10, f11);
                        if (c2558y != null) {
                            mB = Bd.c.b(c2558y.f23313a, f20479b);
                        }
                        K.M m10 = mB;
                        S.T0 t10 = p446w0.C.f78010a;
                        if (z12) {
                            j15 = j12;
                        } else {
                            j15 = C2558y.f23310h;
                        }
                        if (z12) {
                            jB = C2558y.b(j12, 0.4f);
                        } else {
                            jB = C2558y.f23310h;
                        }
                        long j17 = j15;
                        O0.i iVar6 = iVar3;
                        z13 = z11;
                        long j18 = j14;
                        p446w0.B bA = p446w0.C.a(j17, j18, jB, ((p036bc.a) c6994qI.y(e10)).f35616C, c6994qI, 0);
                        c6994qI = c6994qI;
                        int i21 = i16 >> 3;
                        p446w0.L.a(onClick, iVarF, z13, gVar, bA, null, m10, t9, null, H0.i.c(1016881949, true, new a(text, j18), c6994qI), c6994qI, (i21 & 14) | 817889280 | (i21 & 896), BR.menuAction);
                        iVar4 = iVar6;
                        j16 = j12;
                        enumC2295u6 = enumC2295u5;
                    } else {
                        c6994qI.I();
                        if ((i11 & 16) != 0) {
                            i13 &= -57345;
                        }
                        z11 = z10;
                    }
                    i16 = i13;
                    iVar3 = iVar2;
                    j12 = j11;
                    enumC2295u5 = enumC2295u4;
                    c6994qI.Z();
                    p506z0.E1 e11 = Rb.n.f17009d;
                    j13 = ((p036bc.a) c6994qI.y(e11)).f35614A;
                    int[] iArr2 = b.f20482a;
                    i17 = iArr2[enumC2295u5.ordinal()];
                    if (i17 != 1) {
                        j14 = C2558y.f23307e;
                    } else if (i17 != 2) {
                        j14 = j12;
                    } else {
                        if (i17 == 3) {
                            throw new p020ai.n();
                        }
                        j14 = j13;
                    }
                    i18 = iArr2[enumC2295u5.ordinal()];
                    mB = null;
                    if (i18 != 1) {
                        c2558y = null;
                    } else if (i18 != 2) {
                        c2558y = new C2558y(j12);
                    } else {
                        if (i18 == 3) {
                            throw new p020ai.n();
                        }
                        c2558y = new C2558y(j13);
                    }
                    if (enumC2295u5 == EnumC2295u3.Filled) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    O0.i iVarF2 = C2062f1.f(iVar3, f20478a);
                    p003a0.g gVar2 = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35686k;
                    float f12 = 20;
                    float f13 = 0;
                    S.T0 t11 = new S.T0(f12, f13, f12, f13);
                    if (c2558y != null) {
                        mB = Bd.c.b(c2558y.f23313a, f20479b);
                    }
                    K.M m11 = mB;
                    S.T0 t12 = p446w0.C.f78010a;
                    if (z12) {
                        j15 = j12;
                    } else {
                        j15 = C2558y.f23310h;
                    }
                    if (z12) {
                        jB = C2558y.b(j12, 0.4f);
                    } else {
                        jB = C2558y.f23310h;
                    }
                    long j19 = j15;
                    O0.i iVar7 = iVar3;
                    z13 = z11;
                    long j110 = j14;
                    p446w0.B bA2 = p446w0.C.a(j19, j110, jB, ((p036bc.a) c6994qI.y(e11)).f35616C, c6994qI, 0);
                    c6994qI = c6994qI;
                    int i22 = i16 >> 3;
                    p446w0.L.a(onClick, iVarF2, z13, gVar2, bA2, null, m11, t11, null, H0.i.c(1016881949, true, new a(text, j110), c6994qI), c6994qI, (i22 & 14) | 817889280 | (i22 & 896), BR.menuAction);
                    iVar4 = iVar7;
                    j16 = j12;
                    enumC2295u6 = enumC2295u5;
                } else {
                    c6994qI.I();
                    z13 = z10;
                    iVar4 = iVar2;
                    j16 = j11;
                    enumC2295u6 = enumC2295u4;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: Sb.s3
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                            EnumC2295u3 enumC2295u7 = enumC2295u6;
                            C2288t3.a(text, onClick, iVar4, z13, j16, enumC2295u7, (InterfaceC6988n) obj, iM, i11);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i13 |= 196608;
            enumC2295u4 = enumC2295u3;
            if ((74899 & i13) == 74898) {
                c6994qI.z0();
                if ((i10 & 1) != 0) {
                    if (i20 != 0) {
                        iVar2 = O0.i.a.f14365a;
                    }
                    if ((i11 & 16) != 0) {
                        i13 &= -57345;
                        j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35652i;
                    }
                    if (i14 != 0) {
                        O0.i iVar8 = iVar2;
                        enumC2295u5 = EnumC2295u3.Filled;
                        iVar3 = iVar8;
                        z11 = true;
                        i16 = i13;
                        j12 = j11;
                    } else {
                        z11 = true;
                        i16 = i13;
                        iVar3 = iVar2;
                        j12 = j11;
                        enumC2295u5 = enumC2295u4;
                    }
                } else {
                    if (i20 != 0) {
                        iVar2 = O0.i.a.f14365a;
                    }
                    if ((i11 & 16) != 0) {
                        i13 &= -57345;
                        j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35652i;
                    }
                    if (i14 != 0) {
                        O0.i iVar9 = iVar2;
                        enumC2295u5 = EnumC2295u3.Filled;
                        iVar3 = iVar9;
                        z11 = true;
                        i16 = i13;
                        j12 = j11;
                    } else {
                        z11 = true;
                        i16 = i13;
                        iVar3 = iVar2;
                        j12 = j11;
                        enumC2295u5 = enumC2295u4;
                    }
                }
                c6994qI.Z();
                p506z0.E1 e12 = Rb.n.f17009d;
                j13 = ((p036bc.a) c6994qI.y(e12)).f35614A;
                int[] iArr3 = b.f20482a;
                i17 = iArr3[enumC2295u5.ordinal()];
                if (i17 != 1) {
                    j14 = C2558y.f23307e;
                } else if (i17 != 2) {
                    j14 = j12;
                } else {
                    if (i17 == 3) {
                        throw new p020ai.n();
                    }
                    j14 = j13;
                }
                i18 = iArr3[enumC2295u5.ordinal()];
                mB = null;
                if (i18 != 1) {
                    c2558y = null;
                } else if (i18 != 2) {
                    c2558y = new C2558y(j12);
                } else {
                    if (i18 == 3) {
                        throw new p020ai.n();
                    }
                    c2558y = new C2558y(j13);
                }
                if (enumC2295u5 == EnumC2295u3.Filled) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                O0.i iVarF3 = C2062f1.f(iVar3, f20478a);
                p003a0.g gVar3 = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35686k;
                float f14 = 20;
                float f15 = 0;
                S.T0 t13 = new S.T0(f14, f15, f14, f15);
                if (c2558y != null) {
                    mB = Bd.c.b(c2558y.f23313a, f20479b);
                }
                K.M m12 = mB;
                S.T0 t14 = p446w0.C.f78010a;
                if (z12) {
                    j15 = j12;
                } else {
                    j15 = C2558y.f23310h;
                }
                if (z12) {
                    jB = C2558y.b(j12, 0.4f);
                } else {
                    jB = C2558y.f23310h;
                }
                long j111 = j15;
                O0.i iVar10 = iVar3;
                z13 = z11;
                long j112 = j14;
                p446w0.B bA3 = p446w0.C.a(j111, j112, jB, ((p036bc.a) c6994qI.y(e12)).f35616C, c6994qI, 0);
                c6994qI = c6994qI;
                int i23 = i16 >> 3;
                p446w0.L.a(onClick, iVarF3, z13, gVar3, bA3, null, m12, t13, null, H0.i.c(1016881949, true, new a(text, j112), c6994qI), c6994qI, (i23 & 14) | 817889280 | (i23 & 896), BR.menuAction);
                iVar4 = iVar10;
                j16 = j12;
                enumC2295u6 = enumC2295u5;
            } else {
                c6994qI.z0();
                if ((i10 & 1) != 0) {
                    if (i20 != 0) {
                        iVar2 = O0.i.a.f14365a;
                    }
                    if ((i11 & 16) != 0) {
                        i13 &= -57345;
                        j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35652i;
                    }
                    if (i14 != 0) {
                        O0.i iVar11 = iVar2;
                        enumC2295u5 = EnumC2295u3.Filled;
                        iVar3 = iVar11;
                        z11 = true;
                        i16 = i13;
                        j12 = j11;
                    } else {
                        z11 = true;
                        i16 = i13;
                        iVar3 = iVar2;
                        j12 = j11;
                        enumC2295u5 = enumC2295u4;
                    }
                } else {
                    if (i20 != 0) {
                        iVar2 = O0.i.a.f14365a;
                    }
                    if ((i11 & 16) != 0) {
                        i13 &= -57345;
                        j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35652i;
                    }
                    if (i14 != 0) {
                        O0.i iVar12 = iVar2;
                        enumC2295u5 = EnumC2295u3.Filled;
                        iVar3 = iVar12;
                        z11 = true;
                        i16 = i13;
                        j12 = j11;
                    } else {
                        z11 = true;
                        i16 = i13;
                        iVar3 = iVar2;
                        j12 = j11;
                        enumC2295u5 = enumC2295u4;
                    }
                }
                c6994qI.Z();
                p506z0.E1 e13 = Rb.n.f17009d;
                j13 = ((p036bc.a) c6994qI.y(e13)).f35614A;
                int[] iArr4 = b.f20482a;
                i17 = iArr4[enumC2295u5.ordinal()];
                if (i17 != 1) {
                    j14 = C2558y.f23307e;
                } else if (i17 != 2) {
                    j14 = j12;
                } else {
                    if (i17 == 3) {
                        throw new p020ai.n();
                    }
                    j14 = j13;
                }
                i18 = iArr4[enumC2295u5.ordinal()];
                mB = null;
                if (i18 != 1) {
                    c2558y = null;
                } else if (i18 != 2) {
                    c2558y = new C2558y(j12);
                } else {
                    if (i18 == 3) {
                        throw new p020ai.n();
                    }
                    c2558y = new C2558y(j13);
                }
                if (enumC2295u5 == EnumC2295u3.Filled) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                O0.i iVarF4 = C2062f1.f(iVar3, f20478a);
                p003a0.g gVar4 = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35686k;
                float f16 = 20;
                float f17 = 0;
                S.T0 t15 = new S.T0(f16, f17, f16, f17);
                if (c2558y != null) {
                    mB = Bd.c.b(c2558y.f23313a, f20479b);
                }
                K.M m13 = mB;
                S.T0 t16 = p446w0.C.f78010a;
                if (z12) {
                    j15 = j12;
                } else {
                    j15 = C2558y.f23310h;
                }
                if (z12) {
                    jB = C2558y.b(j12, 0.4f);
                } else {
                    jB = C2558y.f23310h;
                }
                long j113 = j15;
                O0.i iVar13 = iVar3;
                z13 = z11;
                long j114 = j14;
                p446w0.B bA4 = p446w0.C.a(j113, j114, jB, ((p036bc.a) c6994qI.y(e13)).f35616C, c6994qI, 0);
                c6994qI = c6994qI;
                int i24 = i16 >> 3;
                p446w0.L.a(onClick, iVarF4, z13, gVar4, bA4, null, m13, t15, null, H0.i.c(1016881949, true, new a(text, j114), c6994qI), c6994qI, (i24 & 14) | 817889280 | (i24 & 896), BR.menuAction);
                iVar4 = iVar13;
                j16 = j12;
                enumC2295u6 = enumC2295u5;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: Sb.s3
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                        EnumC2295u3 enumC2295u7 = enumC2295u6;
                        C2288t3.a(text, onClick, iVar4, z13, j16, enumC2295u7, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= BR.showDescription;
        iVar2 = iVar;
        i13 = i12 | 3072;
        if ((i10 & 24576) == 0) {
            if ((i11 & 16) == 0) {
                j11 = j10;
                if (c6994qI.f(j11)) {
                    i19 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                }
                i13 |= i19;
            } else {
                j11 = j10;
            }
            i19 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
            i13 |= i19;
        } else {
            j11 = j10;
        }
        i14 = i11 & 32;
        if (i14 != 0) {
            if ((196608 & i10) == 0) {
                enumC2295u4 = enumC2295u3;
                if (c6994qI.O(enumC2295u4)) {
                    i15 = 131072;
                } else {
                    i15 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i13 |= i15;
            }
            if ((74899 & i13) == 74898) {
                c6994qI.z0();
                if ((i10 & 1) != 0) {
                    if (i20 != 0) {
                        iVar2 = O0.i.a.f14365a;
                    }
                    if ((i11 & 16) != 0) {
                        i13 &= -57345;
                        j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35652i;
                    }
                    if (i14 != 0) {
                        O0.i iVar14 = iVar2;
                        enumC2295u5 = EnumC2295u3.Filled;
                        iVar3 = iVar14;
                        z11 = true;
                        i16 = i13;
                        j12 = j11;
                    } else {
                        z11 = true;
                        i16 = i13;
                        iVar3 = iVar2;
                        j12 = j11;
                        enumC2295u5 = enumC2295u4;
                    }
                } else {
                    if (i20 != 0) {
                        iVar2 = O0.i.a.f14365a;
                    }
                    if ((i11 & 16) != 0) {
                        i13 &= -57345;
                        j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35652i;
                    }
                    if (i14 != 0) {
                        O0.i iVar15 = iVar2;
                        enumC2295u5 = EnumC2295u3.Filled;
                        iVar3 = iVar15;
                        z11 = true;
                        i16 = i13;
                        j12 = j11;
                    } else {
                        z11 = true;
                        i16 = i13;
                        iVar3 = iVar2;
                        j12 = j11;
                        enumC2295u5 = enumC2295u4;
                    }
                }
                c6994qI.Z();
                p506z0.E1 e14 = Rb.n.f17009d;
                j13 = ((p036bc.a) c6994qI.y(e14)).f35614A;
                int[] iArr5 = b.f20482a;
                i17 = iArr5[enumC2295u5.ordinal()];
                if (i17 != 1) {
                    j14 = C2558y.f23307e;
                } else if (i17 != 2) {
                    j14 = j12;
                } else {
                    if (i17 == 3) {
                        throw new p020ai.n();
                    }
                    j14 = j13;
                }
                i18 = iArr5[enumC2295u5.ordinal()];
                mB = null;
                if (i18 != 1) {
                    c2558y = null;
                } else if (i18 != 2) {
                    c2558y = new C2558y(j12);
                } else {
                    if (i18 == 3) {
                        throw new p020ai.n();
                    }
                    c2558y = new C2558y(j13);
                }
                if (enumC2295u5 == EnumC2295u3.Filled) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                O0.i iVarF5 = C2062f1.f(iVar3, f20478a);
                p003a0.g gVar5 = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35686k;
                float f18 = 20;
                float f19 = 0;
                S.T0 t17 = new S.T0(f18, f19, f18, f19);
                if (c2558y != null) {
                    mB = Bd.c.b(c2558y.f23313a, f20479b);
                }
                K.M m14 = mB;
                S.T0 t18 = p446w0.C.f78010a;
                if (z12) {
                    j15 = j12;
                } else {
                    j15 = C2558y.f23310h;
                }
                if (z12) {
                    jB = C2558y.b(j12, 0.4f);
                } else {
                    jB = C2558y.f23310h;
                }
                long j115 = j15;
                O0.i iVar16 = iVar3;
                z13 = z11;
                long j116 = j14;
                p446w0.B bA5 = p446w0.C.a(j115, j116, jB, ((p036bc.a) c6994qI.y(e14)).f35616C, c6994qI, 0);
                c6994qI = c6994qI;
                int i25 = i16 >> 3;
                p446w0.L.a(onClick, iVarF5, z13, gVar5, bA5, null, m14, t17, null, H0.i.c(1016881949, true, new a(text, j116), c6994qI), c6994qI, (i25 & 14) | 817889280 | (i25 & 896), BR.menuAction);
                iVar4 = iVar16;
                j16 = j12;
                enumC2295u6 = enumC2295u5;
            } else {
                c6994qI.z0();
                if ((i10 & 1) != 0) {
                    if (i20 != 0) {
                        iVar2 = O0.i.a.f14365a;
                    }
                    if ((i11 & 16) != 0) {
                        i13 &= -57345;
                        j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35652i;
                    }
                    if (i14 != 0) {
                        O0.i iVar17 = iVar2;
                        enumC2295u5 = EnumC2295u3.Filled;
                        iVar3 = iVar17;
                        z11 = true;
                        i16 = i13;
                        j12 = j11;
                    } else {
                        z11 = true;
                        i16 = i13;
                        iVar3 = iVar2;
                        j12 = j11;
                        enumC2295u5 = enumC2295u4;
                    }
                } else {
                    if (i20 != 0) {
                        iVar2 = O0.i.a.f14365a;
                    }
                    if ((i11 & 16) != 0) {
                        i13 &= -57345;
                        j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35652i;
                    }
                    if (i14 != 0) {
                        O0.i iVar18 = iVar2;
                        enumC2295u5 = EnumC2295u3.Filled;
                        iVar3 = iVar18;
                        z11 = true;
                        i16 = i13;
                        j12 = j11;
                    } else {
                        z11 = true;
                        i16 = i13;
                        iVar3 = iVar2;
                        j12 = j11;
                        enumC2295u5 = enumC2295u4;
                    }
                }
                c6994qI.Z();
                p506z0.E1 e15 = Rb.n.f17009d;
                j13 = ((p036bc.a) c6994qI.y(e15)).f35614A;
                int[] iArr6 = b.f20482a;
                i17 = iArr6[enumC2295u5.ordinal()];
                if (i17 != 1) {
                    j14 = C2558y.f23307e;
                } else if (i17 != 2) {
                    j14 = j12;
                } else {
                    if (i17 == 3) {
                        throw new p020ai.n();
                    }
                    j14 = j13;
                }
                i18 = iArr6[enumC2295u5.ordinal()];
                mB = null;
                if (i18 != 1) {
                    c2558y = null;
                } else if (i18 != 2) {
                    c2558y = new C2558y(j12);
                } else {
                    if (i18 == 3) {
                        throw new p020ai.n();
                    }
                    c2558y = new C2558y(j13);
                }
                if (enumC2295u5 == EnumC2295u3.Filled) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                O0.i iVarF6 = C2062f1.f(iVar3, f20478a);
                p003a0.g gVar6 = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35686k;
                float f110 = 20;
                float f111 = 0;
                S.T0 t19 = new S.T0(f110, f111, f110, f111);
                if (c2558y != null) {
                    mB = Bd.c.b(c2558y.f23313a, f20479b);
                }
                K.M m15 = mB;
                S.T0 t110 = p446w0.C.f78010a;
                if (z12) {
                    j15 = j12;
                } else {
                    j15 = C2558y.f23310h;
                }
                if (z12) {
                    jB = C2558y.b(j12, 0.4f);
                } else {
                    jB = C2558y.f23310h;
                }
                long j117 = j15;
                O0.i iVar19 = iVar3;
                z13 = z11;
                long j118 = j14;
                p446w0.B bA6 = p446w0.C.a(j117, j118, jB, ((p036bc.a) c6994qI.y(e15)).f35616C, c6994qI, 0);
                c6994qI = c6994qI;
                int i26 = i16 >> 3;
                p446w0.L.a(onClick, iVarF6, z13, gVar6, bA6, null, m15, t19, null, H0.i.c(1016881949, true, new a(text, j118), c6994qI), c6994qI, (i26 & 14) | 817889280 | (i26 & 896), BR.menuAction);
                iVar4 = iVar19;
                j16 = j12;
                enumC2295u6 = enumC2295u5;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: Sb.s3
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                        EnumC2295u3 enumC2295u7 = enumC2295u6;
                        C2288t3.a(text, onClick, iVar4, z13, j16, enumC2295u7, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i13 |= 196608;
        enumC2295u4 = enumC2295u3;
        if ((74899 & i13) == 74898) {
            c6994qI.z0();
            if ((i10 & 1) != 0) {
                if (i20 != 0) {
                    iVar2 = O0.i.a.f14365a;
                }
                if ((i11 & 16) != 0) {
                    i13 &= -57345;
                    j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35652i;
                }
                if (i14 != 0) {
                    O0.i iVar110 = iVar2;
                    enumC2295u5 = EnumC2295u3.Filled;
                    iVar3 = iVar110;
                    z11 = true;
                    i16 = i13;
                    j12 = j11;
                } else {
                    z11 = true;
                    i16 = i13;
                    iVar3 = iVar2;
                    j12 = j11;
                    enumC2295u5 = enumC2295u4;
                }
            } else {
                if (i20 != 0) {
                    iVar2 = O0.i.a.f14365a;
                }
                if ((i11 & 16) != 0) {
                    i13 &= -57345;
                    j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35652i;
                }
                if (i14 != 0) {
                    O0.i iVar111 = iVar2;
                    enumC2295u5 = EnumC2295u3.Filled;
                    iVar3 = iVar111;
                    z11 = true;
                    i16 = i13;
                    j12 = j11;
                } else {
                    z11 = true;
                    i16 = i13;
                    iVar3 = iVar2;
                    j12 = j11;
                    enumC2295u5 = enumC2295u4;
                }
            }
            c6994qI.Z();
            p506z0.E1 e16 = Rb.n.f17009d;
            j13 = ((p036bc.a) c6994qI.y(e16)).f35614A;
            int[] iArr7 = b.f20482a;
            i17 = iArr7[enumC2295u5.ordinal()];
            if (i17 != 1) {
                j14 = C2558y.f23307e;
            } else if (i17 != 2) {
                j14 = j12;
            } else {
                if (i17 == 3) {
                    throw new p020ai.n();
                }
                j14 = j13;
            }
            i18 = iArr7[enumC2295u5.ordinal()];
            mB = null;
            if (i18 != 1) {
                c2558y = null;
            } else if (i18 != 2) {
                c2558y = new C2558y(j12);
            } else {
                if (i18 == 3) {
                    throw new p020ai.n();
                }
                c2558y = new C2558y(j13);
            }
            if (enumC2295u5 == EnumC2295u3.Filled) {
                z12 = true;
            } else {
                z12 = false;
            }
            O0.i iVarF7 = C2062f1.f(iVar3, f20478a);
            p003a0.g gVar7 = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35686k;
            float f112 = 20;
            float f113 = 0;
            S.T0 t111 = new S.T0(f112, f113, f112, f113);
            if (c2558y != null) {
                mB = Bd.c.b(c2558y.f23313a, f20479b);
            }
            K.M m16 = mB;
            S.T0 t112 = p446w0.C.f78010a;
            if (z12) {
                j15 = j12;
            } else {
                j15 = C2558y.f23310h;
            }
            if (z12) {
                jB = C2558y.b(j12, 0.4f);
            } else {
                jB = C2558y.f23310h;
            }
            long j119 = j15;
            O0.i iVar112 = iVar3;
            z13 = z11;
            long j1110 = j14;
            p446w0.B bA7 = p446w0.C.a(j119, j1110, jB, ((p036bc.a) c6994qI.y(e16)).f35616C, c6994qI, 0);
            c6994qI = c6994qI;
            int i27 = i16 >> 3;
            p446w0.L.a(onClick, iVarF7, z13, gVar7, bA7, null, m16, t111, null, H0.i.c(1016881949, true, new a(text, j1110), c6994qI), c6994qI, (i27 & 14) | 817889280 | (i27 & 896), BR.menuAction);
            iVar4 = iVar112;
            j16 = j12;
            enumC2295u6 = enumC2295u5;
        } else {
            c6994qI.z0();
            if ((i10 & 1) != 0) {
                if (i20 != 0) {
                    iVar2 = O0.i.a.f14365a;
                }
                if ((i11 & 16) != 0) {
                    i13 &= -57345;
                    j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35652i;
                }
                if (i14 != 0) {
                    O0.i iVar113 = iVar2;
                    enumC2295u5 = EnumC2295u3.Filled;
                    iVar3 = iVar113;
                    z11 = true;
                    i16 = i13;
                    j12 = j11;
                } else {
                    z11 = true;
                    i16 = i13;
                    iVar3 = iVar2;
                    j12 = j11;
                    enumC2295u5 = enumC2295u4;
                }
            } else {
                if (i20 != 0) {
                    iVar2 = O0.i.a.f14365a;
                }
                if ((i11 & 16) != 0) {
                    i13 &= -57345;
                    j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35652i;
                }
                if (i14 != 0) {
                    O0.i iVar114 = iVar2;
                    enumC2295u5 = EnumC2295u3.Filled;
                    iVar3 = iVar114;
                    z11 = true;
                    i16 = i13;
                    j12 = j11;
                } else {
                    z11 = true;
                    i16 = i13;
                    iVar3 = iVar2;
                    j12 = j11;
                    enumC2295u5 = enumC2295u4;
                }
            }
            c6994qI.Z();
            p506z0.E1 e17 = Rb.n.f17009d;
            j13 = ((p036bc.a) c6994qI.y(e17)).f35614A;
            int[] iArr8 = b.f20482a;
            i17 = iArr8[enumC2295u5.ordinal()];
            if (i17 != 1) {
                j14 = C2558y.f23307e;
            } else if (i17 != 2) {
                j14 = j12;
            } else {
                if (i17 == 3) {
                    throw new p020ai.n();
                }
                j14 = j13;
            }
            i18 = iArr8[enumC2295u5.ordinal()];
            mB = null;
            if (i18 != 1) {
                c2558y = null;
            } else if (i18 != 2) {
                c2558y = new C2558y(j12);
            } else {
                if (i18 == 3) {
                    throw new p020ai.n();
                }
                c2558y = new C2558y(j13);
            }
            if (enumC2295u5 == EnumC2295u3.Filled) {
                z12 = true;
            } else {
                z12 = false;
            }
            O0.i iVarF8 = C2062f1.f(iVar3, f20478a);
            p003a0.g gVar8 = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35686k;
            float f114 = 20;
            float f115 = 0;
            S.T0 t113 = new S.T0(f114, f115, f114, f115);
            if (c2558y != null) {
                mB = Bd.c.b(c2558y.f23313a, f20479b);
            }
            K.M m17 = mB;
            S.T0 t114 = p446w0.C.f78010a;
            if (z12) {
                j15 = j12;
            } else {
                j15 = C2558y.f23310h;
            }
            if (z12) {
                jB = C2558y.b(j12, 0.4f);
            } else {
                jB = C2558y.f23310h;
            }
            long j1111 = j15;
            O0.i iVar115 = iVar3;
            z13 = z11;
            long j1112 = j14;
            p446w0.B bA8 = p446w0.C.a(j1111, j1112, jB, ((p036bc.a) c6994qI.y(e17)).f35616C, c6994qI, 0);
            c6994qI = c6994qI;
            int i28 = i16 >> 3;
            p446w0.L.a(onClick, iVarF8, z13, gVar8, bA8, null, m17, t113, null, H0.i.c(1016881949, true, new a(text, j1112), c6994qI), c6994qI, (i28 & 14) | 817889280 | (i28 & 896), BR.menuAction);
            iVar4 = iVar115;
            j16 = j12;
            enumC2295u6 = enumC2295u5;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Sb.s3
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    EnumC2295u3 enumC2295u7 = enumC2295u6;
                    C2288t3.a(text, onClick, iVar4, z13, j16, enumC2295u7, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }
}
