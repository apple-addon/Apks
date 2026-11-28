package p920w0;

import ai.C8537n;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import p048C4.C0558f;
import p150H.C1780W0;
import p152H1.C1878n;
import p170I.C2046C0;
import p170I.C2072P0;
import p170I.C2079T0;
import p170I.C2096b0;
import p170I.C2118i1;
import p170I.C2120j0;
import p170I.C2128m;
import p170I.InterfaceC2049E;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p295O1.InterfaceC4289c;
import p377S.C5550O0;
import p377S.C5589f1;
import p438V0.C7000k;
import p438V0.C7002l;
import p438V0.C7017y;
import p478X0.C7572i;
import p478X0.C7573j;
import p478X0.InterfaceC7568e;
import p517Z.C8033g;
import p757m1.C20535o;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.C21471o0;
import p921w1.C24271l;
import p963y0.C25253i;
import p963y0.EnumC25222A;
import p964y1.EnumC25271a;
import p984z0.C25512C0;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24062c0 {

    /* JADX INFO: renamed from: a */
    public static final float f80773a;

    /* JADX INFO: renamed from: b */
    public static final float f80774b = 20;

    /* JADX INFO: renamed from: c */
    public static final float f80775c;

    /* JADX INFO: renamed from: w0.c0$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f80776a;

        static {
            int[] iArr = new int[EnumC25271a.values().length];
            try {
                iArr[EnumC25271a.f86678On.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC25271a.Off.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC25271a.Indeterminate.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f80776a = iArr;
        }
    }

    static {
        float f10 = 2;
        f80773a = f10;
        f80775c = f10;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0062  */
    /* JADX WARN: Code duplicated, block: B:28:0x0064  */
    /* JADX WARN: Code duplicated, block: B:31:0x006d  */
    /* JADX WARN: Code duplicated, block: B:41:0x008a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x008c  */
    /* JADX WARN: Code duplicated, block: B:45:0x0093  */
    /* JADX WARN: Code duplicated, block: B:49:0x00be  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:69:0x0129  */
    /* JADX WARN: Code duplicated, block: B:72:0x0136  */
    /* JADX WARN: Code duplicated, block: B:74:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final void m30361a(final boolean z10, final InterfaceC21233l interfaceC21233l, InterfaceC4280i interfaceC4280i, boolean z11, C24010V c24010v, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        InterfaceC4280i interfaceC4280i2;
        int i12;
        C24010V c24010vM30350a;
        int i13;
        int i14;
        boolean z12;
        final boolean z13;
        final InterfaceC4280i interfaceC4280i3;
        final C24010V c24010v2;
        C25550S0 c25550s0M31919a0;
        boolean z14;
        EnumC25271a enumC25271a;
        InterfaceC21222a interfaceC21222a;
        boolean z15;
        boolean z16;
        Object objMo31795A;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1406741137);
        int i15 = i10 | (c25613qMo31819i.mo31813c(z10) ? 4 : 2) | (c25613qMo31819i.mo31797C(interfaceC21233l) ? 32 : 16);
        int i16 = i11 & 4;
        if (i16 != 0) {
            i12 = i15 | C13449BR.showDescription;
            interfaceC4280i2 = interfaceC4280i;
        } else {
            interfaceC4280i2 = interfaceC4280i;
            i12 = i15 | (c25613qMo31819i.mo31809O(interfaceC4280i2) ? 256 : 128);
        }
        int i17 = i12 | 3072;
        if ((i11 & 16) == 0) {
            c24010vM30350a = c24010v;
            if (c25613qMo31819i.mo31809O(c24010vM30350a)) {
                i13 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            }
            i14 = i17 | i13 | 196608;
            if ((74899 & i14) != 74898) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (c25613qMo31819i.mo31829s(i14 & 1, z12)) {
                c25613qMo31819i.m31941z0();
                if ((i10 & 1) != 0 || c25613qMo31819i.m31925g0()) {
                    if (i16 != 0) {
                        interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                    }
                    if ((i11 & 16) != 0) {
                        float f10 = C24017W.f80492a;
                        i14 &= -57345;
                        c24010vM30350a = C24017W.m30350a((C24158o0) c25613qMo31819i.mo31835y(C24173q0.f81449a));
                    }
                    z14 = true;
                } else {
                    c25613qMo31819i.mo31803I();
                    if ((i11 & 16) != 0) {
                        i14 &= -57345;
                    }
                    z14 = z11;
                }
                InterfaceC4280i interfaceC4280i4 = interfaceC4280i2;
                c25613qMo31819i.m31918Z();
                float fFloor = (float) Math.floor(((InterfaceC4289c) c25613qMo31819i.mo31835y(C21471o0.f69651h)).mo6312A1(C24017W.f80492a));
                if (z10) {
                    enumC25271a = EnumC25271a.f86678On;
                } else {
                    enumC25271a = EnumC25271a.Off;
                }
                if (interfaceC21233l != null) {
                    c25613qMo31819i.mo31810P(2066152950);
                    if ((i14 & 112) == 32) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = z15 | ((i14 & 14) == 4);
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (z16 || objMo31795A == InterfaceC25604n.a.f87992a) {
                        objMo31795A = new InterfaceC21222a() { // from class: w0.X
                            @Override // p803oi.InterfaceC21222a
                            public final Object invoke() {
                                interfaceC21233l.invoke(Boolean.valueOf(!z10));
                                return Unit.f64582a;
                            }
                        };
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    interfaceC21222a = (InterfaceC21222a) objMo31795A;
                    c25613qMo31819i.m31917Y(false);
                } else {
                    c25613qMo31819i.mo31810P(2066218639);
                    c25613qMo31819i.m31917Y(false);
                    interfaceC21222a = null;
                }
                C24010V c24010v3 = c24010vM30350a;
                m30363c(enumC25271a, interfaceC21222a, new C7573j(2, 0, fFloor, 0.0f, 26), new C7573j(0, 0, fFloor, 0.0f, 30), interfaceC4280i4, z14, c24010v3, c25613qMo31819i, (i14 << 6) & 33546240);
                interfaceC4280i3 = interfaceC4280i4;
                z13 = z14;
                c24010v2 = c24010v3;
            } else {
                c25613qMo31819i.mo31803I();
                z13 = z11;
                interfaceC4280i3 = interfaceC4280i2;
                c24010v2 = c24010vM30350a;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p(z10, interfaceC21233l, interfaceC4280i3, z13, c24010v2, i10, i11) { // from class: w0.Y

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ boolean f80564a;

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ InterfaceC21233l f80565b;

                    /* JADX INFO: renamed from: c */
                    public final /* synthetic */ InterfaceC4280i f80566c;

                    /* JADX INFO: renamed from: d */
                    public final /* synthetic */ boolean f80567d;

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ C24010V f80568e;

                    /* JADX INFO: renamed from: f */
                    public final /* synthetic */ int f80569f;

                    {
                        this.f80569f = i11;
                    }

                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(1);
                        C24010V c24010v4 = this.f80568e;
                        int i18 = this.f80569f;
                        C24062c0.m30361a(this.f80564a, this.f80565b, this.f80566c, this.f80567d, c24010v4, (InterfaceC25604n) obj, iM16738m, i18);
                        return Unit.f64582a;
                    }
                };
            }
        }
        c24010vM30350a = c24010v;
        i13 = C16311C.ROLE_FLAG_EASY_TO_READ;
        i14 = i17 | i13 | 196608;
        if ((74899 & i14) != 74898) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (c25613qMo31819i.mo31829s(i14 & 1, z12)) {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0) {
                if (i16 != 0) {
                    interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                }
                if ((i11 & 16) != 0) {
                    float f11 = C24017W.f80492a;
                    i14 &= -57345;
                    c24010vM30350a = C24017W.m30350a((C24158o0) c25613qMo31819i.mo31835y(C24173q0.f81449a));
                }
                z14 = true;
            } else {
                if (i16 != 0) {
                    interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                }
                if ((i11 & 16) != 0) {
                    float f12 = C24017W.f80492a;
                    i14 &= -57345;
                    c24010vM30350a = C24017W.m30350a((C24158o0) c25613qMo31819i.mo31835y(C24173q0.f81449a));
                }
                z14 = true;
            }
            InterfaceC4280i interfaceC4280i5 = interfaceC4280i2;
            c25613qMo31819i.m31918Z();
            float fFloor2 = (float) Math.floor(((InterfaceC4289c) c25613qMo31819i.mo31835y(C21471o0.f69651h)).mo6312A1(C24017W.f80492a));
            if (z10) {
                enumC25271a = EnumC25271a.f86678On;
            } else {
                enumC25271a = EnumC25271a.Off;
            }
            if (interfaceC21233l != null) {
                c25613qMo31819i.mo31810P(2066152950);
                if ((i14 & 112) == 32) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                z16 = z15 | ((i14 & 14) == 4);
                objMo31795A = c25613qMo31819i.mo31795A();
                if (z16) {
                    objMo31795A = new InterfaceC21222a() { // from class: w0.X
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            interfaceC21233l.invoke(Boolean.valueOf(!z10));
                            return Unit.f64582a;
                        }
                    };
                    c25613qMo31819i.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new InterfaceC21222a() { // from class: w0.X
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            interfaceC21233l.invoke(Boolean.valueOf(!z10));
                            return Unit.f64582a;
                        }
                    };
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                interfaceC21222a = (InterfaceC21222a) objMo31795A;
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(2066218639);
                c25613qMo31819i.m31917Y(false);
                interfaceC21222a = null;
            }
            C24010V c24010v4 = c24010vM30350a;
            m30363c(enumC25271a, interfaceC21222a, new C7573j(2, 0, fFloor2, 0.0f, 26), new C7573j(0, 0, fFloor2, 0.0f, 30), interfaceC4280i5, z14, c24010v4, c25613qMo31819i, (i14 << 6) & 33546240);
            interfaceC4280i3 = interfaceC4280i5;
            z13 = z14;
            c24010v2 = c24010v4;
        } else {
            c25613qMo31819i.mo31803I();
            z13 = z11;
            interfaceC4280i3 = interfaceC4280i2;
            c24010v2 = c24010vM30350a;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(z10, interfaceC21233l, interfaceC4280i3, z13, c24010v2, i10, i11) { // from class: w0.Y

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ boolean f80564a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC21233l f80565b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC4280i f80566c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ boolean f80567d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ C24010V f80568e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ int f80569f;

                {
                    this.f80569f = i11;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C24010V c24010v5 = this.f80568e;
                    int i18 = this.f80569f;
                    C24062c0.m30361a(this.f80564a, this.f80565b, this.f80566c, this.f80567d, c24010v5, (InterfaceC25604n) obj, iM16738m, i18);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static final void m30362b(final boolean z10, final EnumC25271a enumC25271a, final InterfaceC4280i interfaceC4280i, final C24010V c24010v, final C7573j c7573j, final C7573j c7573j2, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613q;
        float f10;
        float f11;
        float f12;
        long j10;
        final InterfaceC25516D1 interfaceC25516D1M1095j;
        long j11;
        InterfaceC25516D1 interfaceC25516D1M1095j2;
        int i12;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-891330208);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31813c(z10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31815e(enumC25271a.ordinal()) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c24010v) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c7573j) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c7573j2) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if (c25613qMo31819i.mo31829s(i11 & 1, (74899 & i11) != 74898)) {
            C2046C0 c2046c0M3422e = C2072P0.m3422e(enumC25271a, null, c25613qMo31819i, (i11 >> 3) & 14, 2);
            InterfaceC2049E interfaceC2049EM30346b = C24006U2.m30346b(EnumC25222A.DefaultSpatial, c25613qMo31819i);
            C2079T0 c2079t0 = C2118i1.f6833a;
            C2096b0 c2096b0 = c2046c0M3422e.f6622a;
            EnumC25271a enumC25271a2 = (EnumC25271a) c2096b0.f6777b.getValue();
            c25613qMo31819i.mo31810P(-768316570);
            int[] iArr = a.f80776a;
            int i13 = iArr[enumC25271a2.ordinal()];
            float f13 = 0.0f;
            if (i13 == 1) {
                f10 = 1.0f;
            } else if (i13 != 2) {
                if (i13 != 3) {
                    throw new C8537n();
                }
                f10 = 1.0f;
            } else {
                f10 = 0.0f;
            }
            c25613qMo31819i.m31917Y(false);
            Float fValueOf = Float.valueOf(f10);
            C25512C0 c25512c0 = c2046c0M3422e.f6625d;
            EnumC25271a enumC25271a3 = (EnumC25271a) c25512c0.getValue();
            c25613qMo31819i.mo31810P(-768316570);
            int i14 = iArr[enumC25271a3.ordinal()];
            if (i14 == 1) {
                f11 = 1.0f;
            } else if (i14 != 2) {
                if (i14 != 3) {
                    throw new C8537n();
                }
                f11 = 1.0f;
            } else {
                f11 = 0.0f;
            }
            c25613qMo31819i.m31917Y(false);
            Float fValueOf2 = Float.valueOf(f11);
            C2046C0.b bVarM3398e = c2046c0M3422e.m3398e();
            c25613qMo31819i.mo31810P(1780794470);
            Object objMo3056e = bVarM3398e.mo3056e();
            EnumC25271a enumC25271a4 = EnumC25271a.Off;
            InterfaceC2049E c2120j0 = (objMo3056e != enumC25271a4 && bVarM3398e.mo3055b() == enumC25271a4) ? new C2120j0(100) : interfaceC2049EM30346b;
            c25613qMo31819i.m31917Y(false);
            final C2046C0.d dVarM3420c = C2072P0.m3420c(c2046c0M3422e, fValueOf, fValueOf2, c2120j0, c2079t0, c25613qMo31819i, 0);
            EnumC25271a enumC25271a5 = (EnumC25271a) c2096b0.f6777b.getValue();
            c25613qMo31819i.mo31810P(1840054703);
            int i15 = iArr[enumC25271a5.ordinal()];
            if (i15 == 1 || i15 == 2) {
                f12 = 0.0f;
            } else {
                if (i15 != 3) {
                    throw new C8537n();
                }
                f12 = 1.0f;
            }
            c25613qMo31819i.m31917Y(false);
            Float fValueOf3 = Float.valueOf(f12);
            EnumC25271a enumC25271a6 = (EnumC25271a) c25512c0.getValue();
            c25613qMo31819i.mo31810P(1840054703);
            int i16 = iArr[enumC25271a6.ordinal()];
            if (i16 != 1 && i16 != 2) {
                if (i16 != 3) {
                    throw new C8537n();
                }
                f13 = 1.0f;
            }
            c25613qMo31819i.m31917Y(false);
            Float fValueOf4 = Float.valueOf(f13);
            C2046C0.b bVarM3398e2 = c2046c0M3422e.m3398e();
            c25613qMo31819i.mo31810P(630790831);
            if (bVarM3398e2.mo3056e() == enumC25271a4) {
                interfaceC2049EM30346b = C2128m.m3507d();
            } else if (bVarM3398e2.mo3055b() == enumC25271a4) {
                interfaceC2049EM30346b = new C2120j0(100);
            }
            InterfaceC2049E interfaceC2049E = interfaceC2049EM30346b;
            c25613qMo31819i.m31917Y(false);
            final C2046C0.d dVarM3420c2 = C2072P0.m3420c(c2046c0M3422e, fValueOf3, fValueOf4, interfaceC2049E, c2079t0, c25613qMo31819i, 0);
            c25613q = c25613qMo31819i;
            Object objMo31795A = c25613q.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C24003U(0);
                c25613q.mo31830t(objMo31795A);
            }
            final C24003U c24003u = (C24003U) objMo31795A;
            c24010v.getClass();
            final InterfaceC25516D1 interfaceC25516D1M3012a = C1780W0.m3012a(enumC25271a == enumC25271a4 ? c24010v.f80447b : c24010v.f80446a, C24010V.m30348a(enumC25271a, c25613q), c25613q);
            if (z10) {
                int i17 = C24010V.a.f80458a[enumC25271a.ordinal()];
                if (i17 == 1 || i17 == 2) {
                    j10 = c24010v.f80448c;
                } else {
                    if (i17 != 3) {
                        throw new C8537n();
                    }
                    j10 = c24010v.f80449d;
                }
            } else {
                int i18 = C24010V.a.f80458a[enumC25271a.ordinal()];
                if (i18 == 1) {
                    j10 = c24010v.f80450e;
                } else if (i18 == 2) {
                    j10 = c24010v.f80452g;
                } else {
                    if (i18 != 3) {
                        throw new C8537n();
                    }
                    j10 = c24010v.f80451f;
                }
            }
            if (z10) {
                c25613q.mo31810P(496051715);
                interfaceC25516D1M1095j = C1780W0.m3012a(j10, C24010V.m30348a(enumC25271a, c25613q), c25613q);
                c25613q.m31917Y(false);
            } else {
                c25613q.mo31810P(496141925);
                interfaceC25516D1M1095j = C0558f.m1095j(new C7017y(j10), c25613q);
                c25613q.m31917Y(false);
            }
            if (z10) {
                int i19 = C24010V.a.f80458a[enumC25271a.ordinal()];
                if (i19 == 1 || i19 == 2) {
                    j11 = c24010v.f80453h;
                } else {
                    if (i19 != 3) {
                        throw new C8537n();
                    }
                    j11 = c24010v.f80454i;
                }
            } else {
                int i20 = C24010V.a.f80458a[enumC25271a.ordinal()];
                if (i20 == 1) {
                    j11 = c24010v.f80455j;
                } else if (i20 == 2) {
                    j11 = c24010v.f80457l;
                } else {
                    if (i20 != 3) {
                        throw new C8537n();
                    }
                    j11 = c24010v.f80456k;
                }
            }
            if (z10) {
                c25613q.mo31810P(633231558);
                interfaceC25516D1M1095j2 = C1780W0.m3012a(j11, C24010V.m30348a(enumC25271a, c25613q), c25613q);
                c25613q.m31917Y(false);
            } else {
                c25613q.mo31810P(633321768);
                interfaceC25516D1M1095j2 = C0558f.m1095j(new C7017y(j11), c25613q);
                c25613q.m31917Y(false);
            }
            InterfaceC4280i interfaceC4280iM8200k = C5589f1.m8200k(C5589f1.m8212w(interfaceC4280i, InterfaceC4274c.a.f14524e, 2), f80774b);
            boolean zMo31809O = c25613q.mo31809O(interfaceC25516D1M1095j) | c25613q.mo31809O(interfaceC25516D1M1095j2) | c25613q.mo31797C(c7573j2) | c25613q.mo31809O(interfaceC25516D1M3012a) | c25613q.mo31809O(dVarM3420c) | c25613q.mo31809O(dVarM3420c2) | c25613q.mo31797C(c7573j);
            Object objMo31795A2 = c25613q.mo31795A();
            if (zMo31809O || objMo31795A2 == c26305a) {
                final InterfaceC25516D1 interfaceC25516D1 = interfaceC25516D1M1095j2;
                i12 = 0;
                objMo31795A2 = new InterfaceC21233l() { // from class: w0.a0
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        float f14;
                        InterfaceC7568e interfaceC7568e = (InterfaceC7568e) obj;
                        long j12 = ((C7017y) interfaceC25516D1M1095j.getValue()).f23614a;
                        long j13 = ((C7017y) interfaceC25516D1.getValue()).f23614a;
                        float fMo6312A1 = interfaceC7568e.mo6312A1(C24062c0.f80775c);
                        C7573j c7573j3 = c7573j2;
                        float f15 = c7573j3.f25726a;
                        float f16 = f15 / 2.0f;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (interfaceC7568e.mo10050c() >> 32));
                        if (C7017y.m9470c(j12, j13)) {
                            f14 = 0.0f;
                            InterfaceC7568e.m10043f0(interfaceC7568e, j12, 0L, (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), (((long) Float.floatToRawIntBits(fMo6312A1)) << 32) | (((long) Float.floatToRawIntBits(fMo6312A1)) & 4294967295L), C7572i.f25725a, null, C13449BR.isFloatingSearchBarHidden);
                        } else {
                            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f15)) << 32) | (((long) Float.floatToRawIntBits(f15)) & 4294967295L);
                            float f17 = fIntBitsToFloat - (2 * f15);
                            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f17)) & 4294967295L) | (Float.floatToRawIntBits(f17) << 32);
                            float fMax = Math.max(0.0f, fMo6312A1 - f15);
                            f14 = 0.0f;
                            InterfaceC7568e.m10043f0(interfaceC7568e, j12, jFloatToRawIntBits, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(fMax)) & 4294967295L) | (Float.floatToRawIntBits(fMax) << 32), C7572i.f25725a, null, 224);
                            float f18 = fIntBitsToFloat - f15;
                            float f19 = fMo6312A1 - f16;
                            InterfaceC7568e.m10043f0(interfaceC7568e, j13, (((long) Float.floatToRawIntBits(f16)) & 4294967295L) | (Float.floatToRawIntBits(f16) << 32), (((long) Float.floatToRawIntBits(f18)) & 4294967295L) | (Float.floatToRawIntBits(f18) << 32), (((long) Float.floatToRawIntBits(f19)) & 4294967295L) | (Float.floatToRawIntBits(f19) << 32), c7573j3, null, 224);
                        }
                        long j14 = ((C7017y) interfaceC25516D1M3012a.getValue()).f23614a;
                        float fFloatValue = ((Number) dVarM3420c.f6649h.getValue()).floatValue();
                        float fFloatValue2 = ((Number) dVarM3420c2.f6649h.getValue()).floatValue();
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (interfaceC7568e.mo10050c() >> 32));
                        float fM6514m = C4303q.m6514m(0.4f, 0.5f, fFloatValue2);
                        float fM6514m2 = C4303q.m6514m(0.7f, 0.5f, fFloatValue2);
                        float fM6514m3 = C4303q.m6514m(0.5f, 0.5f, fFloatValue2);
                        float fM6514m4 = C4303q.m6514m(0.3f, 0.5f, fFloatValue2);
                        C24003U c24003u2 = c24003u;
                        c24003u2.f80411a.mo9396t();
                        C7000k c7000k = c24003u2.f80411a;
                        c7000k.mo9392J(0.2f * fIntBitsToFloat2, fM6514m3 * fIntBitsToFloat2);
                        c7000k.mo9395M(fM6514m * fIntBitsToFloat2, fM6514m2 * fIntBitsToFloat2);
                        c7000k.mo9395M(0.8f * fIntBitsToFloat2, fIntBitsToFloat2 * fM6514m4);
                        C7002l c7002l = c24003u2.f80412b;
                        c7002l.mo9404b(c7000k);
                        C7000k c7000k2 = c24003u2.f80413c;
                        c7000k2.mo9396t();
                        c7002l.mo9403a(f14, c7002l.f23588a.getLength() * fFloatValue, c7000k2);
                        InterfaceC7568e.m10044g0(interfaceC7568e, c24003u2.f80413c, j14, 0.0f, c7573j, 52);
                        return Unit.f64582a;
                    }
                };
                c25613q.mo31830t(objMo31795A2);
            } else {
                i12 = 0;
            }
            C1878n.m3120c(interfaceC4280iM8200k, (InterfaceC21233l) objMo31795A2, c25613q, i12);
        } else {
            c25613q = c25613qMo31819i;
            c25613q.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.b0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C7573j c7573j3 = c7573j;
                    C7573j c7573j4 = c7573j2;
                    C24062c0.m30362b(z10, enumC25271a, interfaceC4280i, c24010v, c7573j3, c7573j4, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m30363c(final EnumC25271a enumC25271a, InterfaceC21222a interfaceC21222a, final C7573j c7573j, final C7573j c7573j2, final InterfaceC4280i interfaceC4280i, final boolean z10, final C24010V c24010v, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        InterfaceC21222a interfaceC21222a2;
        InterfaceC4280i interfaceC4280iM10562c;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-406243761);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31815e(enumC25271a.ordinal()) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c7573j) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c7573j2) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31813c(z10) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c24010v) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31809O(null) ? 8388608 : 4194304;
        }
        if (c25613qMo31819i.mo31829s(i11 & 1, (4793491 & i11) != 4793490)) {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0 && !c25613qMo31819i.m31925g0()) {
                c25613qMo31819i.mo31803I();
            }
            c25613qMo31819i.m31918Z();
            InterfaceC4280i interfaceC4280i2 = InterfaceC4280i.a.f14547a;
            if (interfaceC21222a != null) {
                interfaceC21222a2 = interfaceC21222a;
                interfaceC4280iM10562c = C8033g.m10562c(interfaceC21222a2, C23882C3.m30275a(C25253i.f86424d / 2, 4, 0L, false), new C24271l(1), enumC25271a, z10);
            } else {
                interfaceC21222a2 = interfaceC21222a;
                interfaceC4280iM10562c = interfaceC4280i2;
            }
            if (interfaceC21222a2 != null) {
                C20535o c20535o = C24019W1.f80494a;
                interfaceC4280i2 = C24128k2.f81118a;
            }
            int i12 = i11 << 6;
            m30362b(z10, enumC25271a, C5550O0.m8148f(interfaceC4280i.mo6436d1(interfaceC4280i2).mo6436d1(interfaceC4280iM10562c), f80773a), c24010v, c7573j, c7573j2, c25613qMo31819i, ((i11 >> 15) & 14) | ((i11 << 3) & 112) | ((i11 >> 9) & 7168) | (57344 & i12) | (i12 & 458752));
        } else {
            interfaceC21222a2 = interfaceC21222a;
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            final InterfaceC21222a interfaceC21222a3 = interfaceC21222a2;
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.Z
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C7573j c7573j3 = c7573j;
                    C7573j c7573j4 = c7573j2;
                    boolean z11 = z10;
                    C24010V c24010v2 = c24010v;
                    C24062c0.m30363c(enumC25271a, interfaceC21222a3, c7573j3, c7573j4, interfaceC4280i, z11, c24010v2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
