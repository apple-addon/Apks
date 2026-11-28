package p389Sb;

import ai.C8537n;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p151H0.C1853i;
import p212K.C2965M;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5559T0;
import p377S.C5589f1;
import p377S.InterfaceC5577b1;
import p438V0.C7017y;
import p539a0.C8364g;
import p568bc.C9916a;
import p568bc.C9921f;
import p568bc.C9922g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p920w0.C23871B;
import p920w0.C23878C;
import p920w0.C23941L;
import p920w0.C23995S5;
import p984z0.C25519E1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.t3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6147t3 {

    /* JADX INFO: renamed from: a */
    public static final float f20740a = 36;

    /* JADX INFO: renamed from: b */
    public static final float f20741b = (float) 0.5d;

    /* JADX INFO: renamed from: Sb.t3$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21238q<InterfaceC5577b1, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f20742a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ long f20743b;

        public a(String str, long j10) {
            this.f20742a = str;
            this.f20743b = j10;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC5577b1 interfaceC5577b1, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC5577b1 Button = interfaceC5577b1;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(Button, "$this$Button");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C23995S5.m30325b(this.f20742a, null, this.f20743b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36260n.m24823d(interfaceC25604n2), interfaceC25604n2, 0, 0, 131066);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Sb.t3$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20744a;

        static {
            int[] iArr = new int[EnumC6154u3.values().length];
            try {
                iArr[EnumC6154u3.Filled.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6154u3.OutlinedKey.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC6154u3.OutlinedSecondary.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f20744a = iArr;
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
    /* JADX INFO: renamed from: a */
    public static final void m8441a(final String text, final InterfaceC21222a<Unit> onClick, InterfaceC4280i interfaceC4280i, boolean z10, long j10, EnumC6154u3 enumC6154u3, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        InterfaceC4280i interfaceC4280i2;
        int i13;
        long j11;
        int i14;
        EnumC6154u3 enumC6154u4;
        int i15;
        boolean z11;
        EnumC6154u3 enumC6154u5;
        InterfaceC4280i interfaceC4280i3;
        int i16;
        long j12;
        long j13;
        int i17;
        long j14;
        int i18;
        C2965M c2965mM558b;
        C7017y c7017y;
        boolean z12;
        long j15;
        long jM9469b;
        final boolean z13;
        final InterfaceC4280i interfaceC4280i4;
        final long j16;
        final EnumC6154u3 enumC6154u6;
        C25550S0 c25550s0M31919a0;
        int i19;
        C19981l.m26525g(text, "text");
        C19981l.m26525g(onClick, "onClick");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1345253587);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(text) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31797C(onClick) ? 32 : 16;
        }
        int i20 = i11 & 4;
        if (i20 == 0) {
            if ((i10 & C13449BR.showDescription) == 0) {
                interfaceC4280i2 = interfaceC4280i;
                i12 |= c25613qMo31819i.mo31809O(interfaceC4280i2) ? 256 : 128;
            }
            i13 = i12 | 3072;
            if ((i10 & 24576) == 0) {
                if ((i11 & 16) == 0) {
                    j11 = j10;
                    if (c25613qMo31819i.mo31816f(j11)) {
                        i19 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    }
                    i13 |= i19;
                } else {
                    j11 = j10;
                }
                i19 = C16311C.ROLE_FLAG_EASY_TO_READ;
                i13 |= i19;
            } else {
                j11 = j10;
            }
            i14 = i11 & 32;
            if (i14 != 0) {
                if ((196608 & i10) == 0) {
                    enumC6154u4 = enumC6154u3;
                    if (c25613qMo31819i.mo31809O(enumC6154u4)) {
                        i15 = 131072;
                    } else {
                        i15 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i13 |= i15;
                }
                if ((74899 & i13) == 74898 || !c25613qMo31819i.mo31820j()) {
                    c25613qMo31819i.m31941z0();
                    if ((i10 & 1) != 0 || c25613qMo31819i.m31925g0()) {
                        if (i20 != 0) {
                            interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                        }
                        if ((i11 & 16) != 0) {
                            i13 &= -57345;
                            j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36199i;
                        }
                        if (i14 != 0) {
                            InterfaceC4280i interfaceC4280i5 = interfaceC4280i2;
                            enumC6154u5 = EnumC6154u3.Filled;
                            interfaceC4280i3 = interfaceC4280i5;
                            z11 = true;
                            i16 = i13;
                            j12 = j11;
                        } else {
                            z11 = true;
                        }
                        c25613qMo31819i.m31918Z();
                        C25519E1 c25519e1 = C5068n.f17225d;
                        j13 = ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36161A;
                        int[] iArr = b.f20744a;
                        i17 = iArr[enumC6154u5.ordinal()];
                        if (i17 != 1) {
                            j14 = C7017y.f23608e;
                        } else if (i17 != 2) {
                            j14 = j12;
                        } else {
                            if (i17 == 3) {
                                throw new C8537n();
                            }
                            j14 = j13;
                        }
                        i18 = iArr[enumC6154u5.ordinal()];
                        c2965mM558b = null;
                        if (i18 != 1) {
                            c7017y = null;
                        } else if (i18 != 2) {
                            c7017y = new C7017y(j12);
                        } else {
                            if (i18 == 3) {
                                throw new C8537n();
                            }
                            c7017y = new C7017y(j13);
                        }
                        if (enumC6154u5 == EnumC6154u3.Filled) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        InterfaceC4280i interfaceC4280iM8195f = C5589f1.m8195f(interfaceC4280i3, f20740a);
                        C8364g c8364g = ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36235k;
                        float f10 = 20;
                        float f11 = 0;
                        C5559T0 c5559t0 = new C5559T0(f10, f11, f10, f11);
                        if (c7017y != null) {
                            c2965mM558b = C0354c.m558b(c7017y.f23614a, f20741b);
                        }
                        C2965M c2965m = c2965mM558b;
                        C5559T0 c5559t1 = C23878C.f79777a;
                        if (z12) {
                            j15 = j12;
                        } else {
                            j15 = C7017y.f23611h;
                        }
                        if (z12) {
                            jM9469b = C7017y.m9469b(j12, 0.4f);
                        } else {
                            jM9469b = C7017y.f23611h;
                        }
                        long j17 = j15;
                        InterfaceC4280i interfaceC4280i6 = interfaceC4280i3;
                        z13 = z11;
                        long j18 = j14;
                        C23871B c23871bM30270a = C23878C.m30270a(j17, j18, jM9469b, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36163C, c25613qMo31819i, 0);
                        c25613qMo31819i = c25613qMo31819i;
                        int i21 = i16 >> 3;
                        C23941L.m30292a(onClick, interfaceC4280iM8195f, z13, c8364g, c23871bM30270a, null, c2965m, c5559t0, null, C1853i.m3073c(1016881949, true, new a(text, j18), c25613qMo31819i), c25613qMo31819i, (i21 & 14) | 817889280 | (i21 & 896), C13449BR.menuAction);
                        interfaceC4280i4 = interfaceC4280i6;
                        j16 = j12;
                        enumC6154u6 = enumC6154u5;
                    } else {
                        c25613qMo31819i.mo31803I();
                        if ((i11 & 16) != 0) {
                            i13 &= -57345;
                        }
                        z11 = z10;
                    }
                    i16 = i13;
                    interfaceC4280i3 = interfaceC4280i2;
                    j12 = j11;
                    enumC6154u5 = enumC6154u4;
                    c25613qMo31819i.m31918Z();
                    C25519E1 c25519e2 = C5068n.f17225d;
                    j13 = ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36161A;
                    int[] iArr2 = b.f20744a;
                    i17 = iArr2[enumC6154u5.ordinal()];
                    if (i17 != 1) {
                        j14 = C7017y.f23608e;
                    } else if (i17 != 2) {
                        j14 = j12;
                    } else {
                        if (i17 == 3) {
                            throw new C8537n();
                        }
                        j14 = j13;
                    }
                    i18 = iArr2[enumC6154u5.ordinal()];
                    c2965mM558b = null;
                    if (i18 != 1) {
                        c7017y = null;
                    } else if (i18 != 2) {
                        c7017y = new C7017y(j12);
                    } else {
                        if (i18 == 3) {
                            throw new C8537n();
                        }
                        c7017y = new C7017y(j13);
                    }
                    if (enumC6154u5 == EnumC6154u3.Filled) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    InterfaceC4280i interfaceC4280iM8195f2 = C5589f1.m8195f(interfaceC4280i3, f20740a);
                    C8364g c8364g2 = ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36235k;
                    float f12 = 20;
                    float f13 = 0;
                    C5559T0 c5559t2 = new C5559T0(f12, f13, f12, f13);
                    if (c7017y != null) {
                        c2965mM558b = C0354c.m558b(c7017y.f23614a, f20741b);
                    }
                    C2965M c2965m2 = c2965mM558b;
                    C5559T0 c5559t3 = C23878C.f79777a;
                    if (z12) {
                        j15 = j12;
                    } else {
                        j15 = C7017y.f23611h;
                    }
                    if (z12) {
                        jM9469b = C7017y.m9469b(j12, 0.4f);
                    } else {
                        jM9469b = C7017y.f23611h;
                    }
                    long j19 = j15;
                    InterfaceC4280i interfaceC4280i7 = interfaceC4280i3;
                    z13 = z11;
                    long j110 = j14;
                    C23871B c23871bM30270a2 = C23878C.m30270a(j19, j110, jM9469b, ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36163C, c25613qMo31819i, 0);
                    c25613qMo31819i = c25613qMo31819i;
                    int i22 = i16 >> 3;
                    C23941L.m30292a(onClick, interfaceC4280iM8195f2, z13, c8364g2, c23871bM30270a2, null, c2965m2, c5559t2, null, C1853i.m3073c(1016881949, true, new a(text, j110), c25613qMo31819i), c25613qMo31819i, (i22 & 14) | 817889280 | (i22 & 896), C13449BR.menuAction);
                    interfaceC4280i4 = interfaceC4280i7;
                    j16 = j12;
                    enumC6154u6 = enumC6154u5;
                } else {
                    c25613qMo31819i.mo31803I();
                    z13 = z10;
                    interfaceC4280i4 = interfaceC4280i2;
                    j16 = j11;
                    enumC6154u6 = enumC6154u4;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.s3
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i10 | 1);
                            EnumC6154u3 enumC6154u7 = enumC6154u6;
                            C6147t3.m8441a(text, onClick, interfaceC4280i4, z13, j16, enumC6154u7, (InterfaceC25604n) obj, iM16738m, i11);
                            return Unit.f64582a;
                        }
                    };
                }
            }
            i13 |= 196608;
            enumC6154u4 = enumC6154u3;
            if ((74899 & i13) == 74898) {
                c25613qMo31819i.m31941z0();
                if ((i10 & 1) != 0) {
                    if (i20 != 0) {
                        interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                    }
                    if ((i11 & 16) != 0) {
                        i13 &= -57345;
                        j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36199i;
                    }
                    if (i14 != 0) {
                        InterfaceC4280i interfaceC4280i8 = interfaceC4280i2;
                        enumC6154u5 = EnumC6154u3.Filled;
                        interfaceC4280i3 = interfaceC4280i8;
                        z11 = true;
                        i16 = i13;
                        j12 = j11;
                    } else {
                        z11 = true;
                        i16 = i13;
                        interfaceC4280i3 = interfaceC4280i2;
                        j12 = j11;
                        enumC6154u5 = enumC6154u4;
                    }
                } else {
                    if (i20 != 0) {
                        interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                    }
                    if ((i11 & 16) != 0) {
                        i13 &= -57345;
                        j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36199i;
                    }
                    if (i14 != 0) {
                        InterfaceC4280i interfaceC4280i9 = interfaceC4280i2;
                        enumC6154u5 = EnumC6154u3.Filled;
                        interfaceC4280i3 = interfaceC4280i9;
                        z11 = true;
                        i16 = i13;
                        j12 = j11;
                    } else {
                        z11 = true;
                        i16 = i13;
                        interfaceC4280i3 = interfaceC4280i2;
                        j12 = j11;
                        enumC6154u5 = enumC6154u4;
                    }
                }
                c25613qMo31819i.m31918Z();
                C25519E1 c25519e3 = C5068n.f17225d;
                j13 = ((C9916a) c25613qMo31819i.mo31835y(c25519e3)).f36161A;
                int[] iArr3 = b.f20744a;
                i17 = iArr3[enumC6154u5.ordinal()];
                if (i17 != 1) {
                    j14 = C7017y.f23608e;
                } else if (i17 != 2) {
                    j14 = j12;
                } else {
                    if (i17 == 3) {
                        throw new C8537n();
                    }
                    j14 = j13;
                }
                i18 = iArr3[enumC6154u5.ordinal()];
                c2965mM558b = null;
                if (i18 != 1) {
                    c7017y = null;
                } else if (i18 != 2) {
                    c7017y = new C7017y(j12);
                } else {
                    if (i18 == 3) {
                        throw new C8537n();
                    }
                    c7017y = new C7017y(j13);
                }
                if (enumC6154u5 == EnumC6154u3.Filled) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                InterfaceC4280i interfaceC4280iM8195f3 = C5589f1.m8195f(interfaceC4280i3, f20740a);
                C8364g c8364g3 = ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36235k;
                float f14 = 20;
                float f15 = 0;
                C5559T0 c5559t4 = new C5559T0(f14, f15, f14, f15);
                if (c7017y != null) {
                    c2965mM558b = C0354c.m558b(c7017y.f23614a, f20741b);
                }
                C2965M c2965m3 = c2965mM558b;
                C5559T0 c5559t5 = C23878C.f79777a;
                if (z12) {
                    j15 = j12;
                } else {
                    j15 = C7017y.f23611h;
                }
                if (z12) {
                    jM9469b = C7017y.m9469b(j12, 0.4f);
                } else {
                    jM9469b = C7017y.f23611h;
                }
                long j111 = j15;
                InterfaceC4280i interfaceC4280i10 = interfaceC4280i3;
                z13 = z11;
                long j112 = j14;
                C23871B c23871bM30270a3 = C23878C.m30270a(j111, j112, jM9469b, ((C9916a) c25613qMo31819i.mo31835y(c25519e3)).f36163C, c25613qMo31819i, 0);
                c25613qMo31819i = c25613qMo31819i;
                int i23 = i16 >> 3;
                C23941L.m30292a(onClick, interfaceC4280iM8195f3, z13, c8364g3, c23871bM30270a3, null, c2965m3, c5559t4, null, C1853i.m3073c(1016881949, true, new a(text, j112), c25613qMo31819i), c25613qMo31819i, (i23 & 14) | 817889280 | (i23 & 896), C13449BR.menuAction);
                interfaceC4280i4 = interfaceC4280i10;
                j16 = j12;
                enumC6154u6 = enumC6154u5;
            } else {
                c25613qMo31819i.m31941z0();
                if ((i10 & 1) != 0) {
                    if (i20 != 0) {
                        interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                    }
                    if ((i11 & 16) != 0) {
                        i13 &= -57345;
                        j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36199i;
                    }
                    if (i14 != 0) {
                        InterfaceC4280i interfaceC4280i11 = interfaceC4280i2;
                        enumC6154u5 = EnumC6154u3.Filled;
                        interfaceC4280i3 = interfaceC4280i11;
                        z11 = true;
                        i16 = i13;
                        j12 = j11;
                    } else {
                        z11 = true;
                        i16 = i13;
                        interfaceC4280i3 = interfaceC4280i2;
                        j12 = j11;
                        enumC6154u5 = enumC6154u4;
                    }
                } else {
                    if (i20 != 0) {
                        interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                    }
                    if ((i11 & 16) != 0) {
                        i13 &= -57345;
                        j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36199i;
                    }
                    if (i14 != 0) {
                        InterfaceC4280i interfaceC4280i12 = interfaceC4280i2;
                        enumC6154u5 = EnumC6154u3.Filled;
                        interfaceC4280i3 = interfaceC4280i12;
                        z11 = true;
                        i16 = i13;
                        j12 = j11;
                    } else {
                        z11 = true;
                        i16 = i13;
                        interfaceC4280i3 = interfaceC4280i2;
                        j12 = j11;
                        enumC6154u5 = enumC6154u4;
                    }
                }
                c25613qMo31819i.m31918Z();
                C25519E1 c25519e4 = C5068n.f17225d;
                j13 = ((C9916a) c25613qMo31819i.mo31835y(c25519e4)).f36161A;
                int[] iArr4 = b.f20744a;
                i17 = iArr4[enumC6154u5.ordinal()];
                if (i17 != 1) {
                    j14 = C7017y.f23608e;
                } else if (i17 != 2) {
                    j14 = j12;
                } else {
                    if (i17 == 3) {
                        throw new C8537n();
                    }
                    j14 = j13;
                }
                i18 = iArr4[enumC6154u5.ordinal()];
                c2965mM558b = null;
                if (i18 != 1) {
                    c7017y = null;
                } else if (i18 != 2) {
                    c7017y = new C7017y(j12);
                } else {
                    if (i18 == 3) {
                        throw new C8537n();
                    }
                    c7017y = new C7017y(j13);
                }
                if (enumC6154u5 == EnumC6154u3.Filled) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                InterfaceC4280i interfaceC4280iM8195f4 = C5589f1.m8195f(interfaceC4280i3, f20740a);
                C8364g c8364g4 = ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36235k;
                float f16 = 20;
                float f17 = 0;
                C5559T0 c5559t6 = new C5559T0(f16, f17, f16, f17);
                if (c7017y != null) {
                    c2965mM558b = C0354c.m558b(c7017y.f23614a, f20741b);
                }
                C2965M c2965m4 = c2965mM558b;
                C5559T0 c5559t7 = C23878C.f79777a;
                if (z12) {
                    j15 = j12;
                } else {
                    j15 = C7017y.f23611h;
                }
                if (z12) {
                    jM9469b = C7017y.m9469b(j12, 0.4f);
                } else {
                    jM9469b = C7017y.f23611h;
                }
                long j113 = j15;
                InterfaceC4280i interfaceC4280i13 = interfaceC4280i3;
                z13 = z11;
                long j114 = j14;
                C23871B c23871bM30270a4 = C23878C.m30270a(j113, j114, jM9469b, ((C9916a) c25613qMo31819i.mo31835y(c25519e4)).f36163C, c25613qMo31819i, 0);
                c25613qMo31819i = c25613qMo31819i;
                int i24 = i16 >> 3;
                C23941L.m30292a(onClick, interfaceC4280iM8195f4, z13, c8364g4, c23871bM30270a4, null, c2965m4, c5559t6, null, C1853i.m3073c(1016881949, true, new a(text, j114), c25613qMo31819i), c25613qMo31819i, (i24 & 14) | 817889280 | (i24 & 896), C13449BR.menuAction);
                interfaceC4280i4 = interfaceC4280i13;
                j16 = j12;
                enumC6154u6 = enumC6154u5;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.s3
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        EnumC6154u3 enumC6154u7 = enumC6154u6;
                        C6147t3.m8441a(text, onClick, interfaceC4280i4, z13, j16, enumC6154u7, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= C13449BR.showDescription;
        interfaceC4280i2 = interfaceC4280i;
        i13 = i12 | 3072;
        if ((i10 & 24576) == 0) {
            if ((i11 & 16) == 0) {
                j11 = j10;
                if (c25613qMo31819i.mo31816f(j11)) {
                    i19 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                }
                i13 |= i19;
            } else {
                j11 = j10;
            }
            i19 = C16311C.ROLE_FLAG_EASY_TO_READ;
            i13 |= i19;
        } else {
            j11 = j10;
        }
        i14 = i11 & 32;
        if (i14 != 0) {
            if ((196608 & i10) == 0) {
                enumC6154u4 = enumC6154u3;
                if (c25613qMo31819i.mo31809O(enumC6154u4)) {
                    i15 = 131072;
                } else {
                    i15 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i13 |= i15;
            }
            if ((74899 & i13) == 74898) {
                c25613qMo31819i.m31941z0();
                if ((i10 & 1) != 0) {
                    if (i20 != 0) {
                        interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                    }
                    if ((i11 & 16) != 0) {
                        i13 &= -57345;
                        j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36199i;
                    }
                    if (i14 != 0) {
                        InterfaceC4280i interfaceC4280i14 = interfaceC4280i2;
                        enumC6154u5 = EnumC6154u3.Filled;
                        interfaceC4280i3 = interfaceC4280i14;
                        z11 = true;
                        i16 = i13;
                        j12 = j11;
                    } else {
                        z11 = true;
                        i16 = i13;
                        interfaceC4280i3 = interfaceC4280i2;
                        j12 = j11;
                        enumC6154u5 = enumC6154u4;
                    }
                } else {
                    if (i20 != 0) {
                        interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                    }
                    if ((i11 & 16) != 0) {
                        i13 &= -57345;
                        j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36199i;
                    }
                    if (i14 != 0) {
                        InterfaceC4280i interfaceC4280i15 = interfaceC4280i2;
                        enumC6154u5 = EnumC6154u3.Filled;
                        interfaceC4280i3 = interfaceC4280i15;
                        z11 = true;
                        i16 = i13;
                        j12 = j11;
                    } else {
                        z11 = true;
                        i16 = i13;
                        interfaceC4280i3 = interfaceC4280i2;
                        j12 = j11;
                        enumC6154u5 = enumC6154u4;
                    }
                }
                c25613qMo31819i.m31918Z();
                C25519E1 c25519e5 = C5068n.f17225d;
                j13 = ((C9916a) c25613qMo31819i.mo31835y(c25519e5)).f36161A;
                int[] iArr5 = b.f20744a;
                i17 = iArr5[enumC6154u5.ordinal()];
                if (i17 != 1) {
                    j14 = C7017y.f23608e;
                } else if (i17 != 2) {
                    j14 = j12;
                } else {
                    if (i17 == 3) {
                        throw new C8537n();
                    }
                    j14 = j13;
                }
                i18 = iArr5[enumC6154u5.ordinal()];
                c2965mM558b = null;
                if (i18 != 1) {
                    c7017y = null;
                } else if (i18 != 2) {
                    c7017y = new C7017y(j12);
                } else {
                    if (i18 == 3) {
                        throw new C8537n();
                    }
                    c7017y = new C7017y(j13);
                }
                if (enumC6154u5 == EnumC6154u3.Filled) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                InterfaceC4280i interfaceC4280iM8195f5 = C5589f1.m8195f(interfaceC4280i3, f20740a);
                C8364g c8364g5 = ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36235k;
                float f18 = 20;
                float f19 = 0;
                C5559T0 c5559t8 = new C5559T0(f18, f19, f18, f19);
                if (c7017y != null) {
                    c2965mM558b = C0354c.m558b(c7017y.f23614a, f20741b);
                }
                C2965M c2965m5 = c2965mM558b;
                C5559T0 c5559t9 = C23878C.f79777a;
                if (z12) {
                    j15 = j12;
                } else {
                    j15 = C7017y.f23611h;
                }
                if (z12) {
                    jM9469b = C7017y.m9469b(j12, 0.4f);
                } else {
                    jM9469b = C7017y.f23611h;
                }
                long j115 = j15;
                InterfaceC4280i interfaceC4280i16 = interfaceC4280i3;
                z13 = z11;
                long j116 = j14;
                C23871B c23871bM30270a5 = C23878C.m30270a(j115, j116, jM9469b, ((C9916a) c25613qMo31819i.mo31835y(c25519e5)).f36163C, c25613qMo31819i, 0);
                c25613qMo31819i = c25613qMo31819i;
                int i25 = i16 >> 3;
                C23941L.m30292a(onClick, interfaceC4280iM8195f5, z13, c8364g5, c23871bM30270a5, null, c2965m5, c5559t8, null, C1853i.m3073c(1016881949, true, new a(text, j116), c25613qMo31819i), c25613qMo31819i, (i25 & 14) | 817889280 | (i25 & 896), C13449BR.menuAction);
                interfaceC4280i4 = interfaceC4280i16;
                j16 = j12;
                enumC6154u6 = enumC6154u5;
            } else {
                c25613qMo31819i.m31941z0();
                if ((i10 & 1) != 0) {
                    if (i20 != 0) {
                        interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                    }
                    if ((i11 & 16) != 0) {
                        i13 &= -57345;
                        j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36199i;
                    }
                    if (i14 != 0) {
                        InterfaceC4280i interfaceC4280i17 = interfaceC4280i2;
                        enumC6154u5 = EnumC6154u3.Filled;
                        interfaceC4280i3 = interfaceC4280i17;
                        z11 = true;
                        i16 = i13;
                        j12 = j11;
                    } else {
                        z11 = true;
                        i16 = i13;
                        interfaceC4280i3 = interfaceC4280i2;
                        j12 = j11;
                        enumC6154u5 = enumC6154u4;
                    }
                } else {
                    if (i20 != 0) {
                        interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                    }
                    if ((i11 & 16) != 0) {
                        i13 &= -57345;
                        j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36199i;
                    }
                    if (i14 != 0) {
                        InterfaceC4280i interfaceC4280i18 = interfaceC4280i2;
                        enumC6154u5 = EnumC6154u3.Filled;
                        interfaceC4280i3 = interfaceC4280i18;
                        z11 = true;
                        i16 = i13;
                        j12 = j11;
                    } else {
                        z11 = true;
                        i16 = i13;
                        interfaceC4280i3 = interfaceC4280i2;
                        j12 = j11;
                        enumC6154u5 = enumC6154u4;
                    }
                }
                c25613qMo31819i.m31918Z();
                C25519E1 c25519e6 = C5068n.f17225d;
                j13 = ((C9916a) c25613qMo31819i.mo31835y(c25519e6)).f36161A;
                int[] iArr6 = b.f20744a;
                i17 = iArr6[enumC6154u5.ordinal()];
                if (i17 != 1) {
                    j14 = C7017y.f23608e;
                } else if (i17 != 2) {
                    j14 = j12;
                } else {
                    if (i17 == 3) {
                        throw new C8537n();
                    }
                    j14 = j13;
                }
                i18 = iArr6[enumC6154u5.ordinal()];
                c2965mM558b = null;
                if (i18 != 1) {
                    c7017y = null;
                } else if (i18 != 2) {
                    c7017y = new C7017y(j12);
                } else {
                    if (i18 == 3) {
                        throw new C8537n();
                    }
                    c7017y = new C7017y(j13);
                }
                if (enumC6154u5 == EnumC6154u3.Filled) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                InterfaceC4280i interfaceC4280iM8195f6 = C5589f1.m8195f(interfaceC4280i3, f20740a);
                C8364g c8364g6 = ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36235k;
                float f110 = 20;
                float f111 = 0;
                C5559T0 c5559t10 = new C5559T0(f110, f111, f110, f111);
                if (c7017y != null) {
                    c2965mM558b = C0354c.m558b(c7017y.f23614a, f20741b);
                }
                C2965M c2965m6 = c2965mM558b;
                C5559T0 c5559t11 = C23878C.f79777a;
                if (z12) {
                    j15 = j12;
                } else {
                    j15 = C7017y.f23611h;
                }
                if (z12) {
                    jM9469b = C7017y.m9469b(j12, 0.4f);
                } else {
                    jM9469b = C7017y.f23611h;
                }
                long j117 = j15;
                InterfaceC4280i interfaceC4280i19 = interfaceC4280i3;
                z13 = z11;
                long j118 = j14;
                C23871B c23871bM30270a6 = C23878C.m30270a(j117, j118, jM9469b, ((C9916a) c25613qMo31819i.mo31835y(c25519e6)).f36163C, c25613qMo31819i, 0);
                c25613qMo31819i = c25613qMo31819i;
                int i26 = i16 >> 3;
                C23941L.m30292a(onClick, interfaceC4280iM8195f6, z13, c8364g6, c23871bM30270a6, null, c2965m6, c5559t10, null, C1853i.m3073c(1016881949, true, new a(text, j118), c25613qMo31819i), c25613qMo31819i, (i26 & 14) | 817889280 | (i26 & 896), C13449BR.menuAction);
                interfaceC4280i4 = interfaceC4280i19;
                j16 = j12;
                enumC6154u6 = enumC6154u5;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.s3
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        EnumC6154u3 enumC6154u7 = enumC6154u6;
                        C6147t3.m8441a(text, onClick, interfaceC4280i4, z13, j16, enumC6154u7, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i13 |= 196608;
        enumC6154u4 = enumC6154u3;
        if ((74899 & i13) == 74898) {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0) {
                if (i20 != 0) {
                    interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                }
                if ((i11 & 16) != 0) {
                    i13 &= -57345;
                    j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36199i;
                }
                if (i14 != 0) {
                    InterfaceC4280i interfaceC4280i110 = interfaceC4280i2;
                    enumC6154u5 = EnumC6154u3.Filled;
                    interfaceC4280i3 = interfaceC4280i110;
                    z11 = true;
                    i16 = i13;
                    j12 = j11;
                } else {
                    z11 = true;
                    i16 = i13;
                    interfaceC4280i3 = interfaceC4280i2;
                    j12 = j11;
                    enumC6154u5 = enumC6154u4;
                }
            } else {
                if (i20 != 0) {
                    interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                }
                if ((i11 & 16) != 0) {
                    i13 &= -57345;
                    j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36199i;
                }
                if (i14 != 0) {
                    InterfaceC4280i interfaceC4280i111 = interfaceC4280i2;
                    enumC6154u5 = EnumC6154u3.Filled;
                    interfaceC4280i3 = interfaceC4280i111;
                    z11 = true;
                    i16 = i13;
                    j12 = j11;
                } else {
                    z11 = true;
                    i16 = i13;
                    interfaceC4280i3 = interfaceC4280i2;
                    j12 = j11;
                    enumC6154u5 = enumC6154u4;
                }
            }
            c25613qMo31819i.m31918Z();
            C25519E1 c25519e7 = C5068n.f17225d;
            j13 = ((C9916a) c25613qMo31819i.mo31835y(c25519e7)).f36161A;
            int[] iArr7 = b.f20744a;
            i17 = iArr7[enumC6154u5.ordinal()];
            if (i17 != 1) {
                j14 = C7017y.f23608e;
            } else if (i17 != 2) {
                j14 = j12;
            } else {
                if (i17 == 3) {
                    throw new C8537n();
                }
                j14 = j13;
            }
            i18 = iArr7[enumC6154u5.ordinal()];
            c2965mM558b = null;
            if (i18 != 1) {
                c7017y = null;
            } else if (i18 != 2) {
                c7017y = new C7017y(j12);
            } else {
                if (i18 == 3) {
                    throw new C8537n();
                }
                c7017y = new C7017y(j13);
            }
            if (enumC6154u5 == EnumC6154u3.Filled) {
                z12 = true;
            } else {
                z12 = false;
            }
            InterfaceC4280i interfaceC4280iM8195f7 = C5589f1.m8195f(interfaceC4280i3, f20740a);
            C8364g c8364g7 = ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36235k;
            float f112 = 20;
            float f113 = 0;
            C5559T0 c5559t12 = new C5559T0(f112, f113, f112, f113);
            if (c7017y != null) {
                c2965mM558b = C0354c.m558b(c7017y.f23614a, f20741b);
            }
            C2965M c2965m7 = c2965mM558b;
            C5559T0 c5559t13 = C23878C.f79777a;
            if (z12) {
                j15 = j12;
            } else {
                j15 = C7017y.f23611h;
            }
            if (z12) {
                jM9469b = C7017y.m9469b(j12, 0.4f);
            } else {
                jM9469b = C7017y.f23611h;
            }
            long j119 = j15;
            InterfaceC4280i interfaceC4280i112 = interfaceC4280i3;
            z13 = z11;
            long j1110 = j14;
            C23871B c23871bM30270a7 = C23878C.m30270a(j119, j1110, jM9469b, ((C9916a) c25613qMo31819i.mo31835y(c25519e7)).f36163C, c25613qMo31819i, 0);
            c25613qMo31819i = c25613qMo31819i;
            int i27 = i16 >> 3;
            C23941L.m30292a(onClick, interfaceC4280iM8195f7, z13, c8364g7, c23871bM30270a7, null, c2965m7, c5559t12, null, C1853i.m3073c(1016881949, true, new a(text, j1110), c25613qMo31819i), c25613qMo31819i, (i27 & 14) | 817889280 | (i27 & 896), C13449BR.menuAction);
            interfaceC4280i4 = interfaceC4280i112;
            j16 = j12;
            enumC6154u6 = enumC6154u5;
        } else {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0) {
                if (i20 != 0) {
                    interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                }
                if ((i11 & 16) != 0) {
                    i13 &= -57345;
                    j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36199i;
                }
                if (i14 != 0) {
                    InterfaceC4280i interfaceC4280i113 = interfaceC4280i2;
                    enumC6154u5 = EnumC6154u3.Filled;
                    interfaceC4280i3 = interfaceC4280i113;
                    z11 = true;
                    i16 = i13;
                    j12 = j11;
                } else {
                    z11 = true;
                    i16 = i13;
                    interfaceC4280i3 = interfaceC4280i2;
                    j12 = j11;
                    enumC6154u5 = enumC6154u4;
                }
            } else {
                if (i20 != 0) {
                    interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                }
                if ((i11 & 16) != 0) {
                    i13 &= -57345;
                    j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36199i;
                }
                if (i14 != 0) {
                    InterfaceC4280i interfaceC4280i114 = interfaceC4280i2;
                    enumC6154u5 = EnumC6154u3.Filled;
                    interfaceC4280i3 = interfaceC4280i114;
                    z11 = true;
                    i16 = i13;
                    j12 = j11;
                } else {
                    z11 = true;
                    i16 = i13;
                    interfaceC4280i3 = interfaceC4280i2;
                    j12 = j11;
                    enumC6154u5 = enumC6154u4;
                }
            }
            c25613qMo31819i.m31918Z();
            C25519E1 c25519e8 = C5068n.f17225d;
            j13 = ((C9916a) c25613qMo31819i.mo31835y(c25519e8)).f36161A;
            int[] iArr8 = b.f20744a;
            i17 = iArr8[enumC6154u5.ordinal()];
            if (i17 != 1) {
                j14 = C7017y.f23608e;
            } else if (i17 != 2) {
                j14 = j12;
            } else {
                if (i17 == 3) {
                    throw new C8537n();
                }
                j14 = j13;
            }
            i18 = iArr8[enumC6154u5.ordinal()];
            c2965mM558b = null;
            if (i18 != 1) {
                c7017y = null;
            } else if (i18 != 2) {
                c7017y = new C7017y(j12);
            } else {
                if (i18 == 3) {
                    throw new C8537n();
                }
                c7017y = new C7017y(j13);
            }
            if (enumC6154u5 == EnumC6154u3.Filled) {
                z12 = true;
            } else {
                z12 = false;
            }
            InterfaceC4280i interfaceC4280iM8195f8 = C5589f1.m8195f(interfaceC4280i3, f20740a);
            C8364g c8364g8 = ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36235k;
            float f114 = 20;
            float f115 = 0;
            C5559T0 c5559t14 = new C5559T0(f114, f115, f114, f115);
            if (c7017y != null) {
                c2965mM558b = C0354c.m558b(c7017y.f23614a, f20741b);
            }
            C2965M c2965m8 = c2965mM558b;
            C5559T0 c5559t15 = C23878C.f79777a;
            if (z12) {
                j15 = j12;
            } else {
                j15 = C7017y.f23611h;
            }
            if (z12) {
                jM9469b = C7017y.m9469b(j12, 0.4f);
            } else {
                jM9469b = C7017y.f23611h;
            }
            long j1111 = j15;
            InterfaceC4280i interfaceC4280i115 = interfaceC4280i3;
            z13 = z11;
            long j1112 = j14;
            C23871B c23871bM30270a8 = C23878C.m30270a(j1111, j1112, jM9469b, ((C9916a) c25613qMo31819i.mo31835y(c25519e8)).f36163C, c25613qMo31819i, 0);
            c25613qMo31819i = c25613qMo31819i;
            int i28 = i16 >> 3;
            C23941L.m30292a(onClick, interfaceC4280iM8195f8, z13, c8364g8, c23871bM30270a8, null, c2965m8, c5559t14, null, C1853i.m3073c(1016881949, true, new a(text, j1112), c25613qMo31819i), c25613qMo31819i, (i28 & 14) | 817889280 | (i28 & 896), C13449BR.menuAction);
            interfaceC4280i4 = interfaceC4280i115;
            j16 = j12;
            enumC6154u6 = enumC6154u5;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.s3
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    EnumC6154u3 enumC6154u7 = enumC6154u6;
                    C6147t3.m8441a(text, onClick, interfaceC4280i4, z13, j16, enumC6154u7, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }
}
