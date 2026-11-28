package p941x0;

import ai.C8537n;
import ai.InterfaceC8529f;
import bb.C9908b;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.C19991v;
import kotlin.jvm.internal.InterfaceC19977h;
import p048C4.C0558f;
import p134G4.C1516L;
import p150H.C1788a0;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2042A0;
import p170I.C2046C0;
import p170I.C2072P0;
import p170I.C2079T0;
import p170I.C2096b0;
import p170I.C2118i1;
import p170I.InterfaceC2049E;
import p170I.InterfaceC2077S0;
import p195J3.C2444A;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p295O1.C4302p;
import p295O1.InterfaceC4289c;
import p335Q.InterfaceC4709k;
import p349Qd.C4787b;
import p377S.C5559T0;
import p419U0.C6546f;
import p438V0.C7017y;
import p458W0.AbstractC7368c;
import p602db.C18082h;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.C21471o0;
import p920w0.AbstractC23933J5;
import p920w0.C23926I5;
import p920w0.C24006U2;
import p920w0.C24019W1;
import p920w0.C24121j3;
import p920w0.C24156n6;
import p920w0.C24164o6;
import p920w0.C24206u5;
import p920w0.C24215w0;
import p921w1.C24281v;
import p963y0.C25235N;
import p963y0.C25240T;
import p963y0.EnumC25222A;
import p984z0.C25512C0;
import p984z0.C25520F;
import p984z0.C25525G1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import p985z1.C25665X;

/* JADX INFO: renamed from: x0.G0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24777G0 {

    /* JADX INFO: renamed from: a */
    public static final float f84356a;

    /* JADX INFO: renamed from: b */
    public static final float f84357b;

    /* JADX INFO: renamed from: c */
    public static final float f84358c;

    /* JADX INFO: renamed from: d */
    public static final float f84359d;

    /* JADX INFO: renamed from: e */
    public static final float f84360e = 2;

    /* JADX INFO: renamed from: f */
    public static final float f84361f = 24;

    /* JADX INFO: renamed from: g */
    public static final float f84362g;

    /* JADX INFO: renamed from: h */
    public static final float f84363h;

    /* JADX INFO: renamed from: x0.G0$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f84364a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f84365b;

        static {
            int[] iArr = new int[EnumC24779H0.values().length];
            try {
                iArr[EnumC24779H0.Filled.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC24779H0.Outlined.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f84364a = iArr;
            int[] iArr2 = new int[EnumC24804c0.values().length];
            try {
                iArr2[EnumC24804c0.Focused.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[EnumC24804c0.UnfocusedEmpty.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[EnumC24804c0.UnfocusedNotEmpty.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            f84365b = iArr2;
        }
    }

    /* JADX INFO: renamed from: x0.G0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC24800a0, InterfaceC19977h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C19991v f84366a;

        public b(C19991v c19991v) {
            this.f84366a = c19991v;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC24800a0) && (obj instanceof InterfaceC19977h)) {
                return C19981l.m26521c(getFunctionDelegate(), ((InterfaceC19977h) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.InterfaceC19977h
        public final InterfaceC8529f<?> getFunctionDelegate() {
            return this.f84366a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // p941x0.InterfaceC24800a0
        public final float invoke() {
            return ((Number) this.f84366a.get()).floatValue();
        }
    }

    static {
        float f10 = 16;
        f84356a = f10;
        float f11 = 4;
        f84357b = f11;
        f84358c = f11;
        f84359d = f11;
        f84362g = f10;
        f84363h = f10;
    }

    /* JADX WARN: Code duplicated, block: B:216:0x0331  */
    /* JADX WARN: Code duplicated, block: B:229:0x0363  */
    /* JADX WARN: Code duplicated, block: B:267:0x0439  */
    /* JADX WARN: Code duplicated, block: B:269:0x043d  */
    /* JADX WARN: Code duplicated, block: B:273:0x0455  */
    /* JADX WARN: Code duplicated, block: B:276:0x047c  */
    /* JADX WARN: Code duplicated, block: B:278:0x0481  */
    /* JADX WARN: Code duplicated, block: B:281:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:283:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:287:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:290:0x053f  */
    /* JADX WARN: Code duplicated, block: B:293:0x054d  */
    /* JADX WARN: Code duplicated, block: B:294:0x0566  */
    /* JADX WARN: Code duplicated, block: B:296:0x0591  */
    /* JADX WARN: Code duplicated, block: B:297:0x0594 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:298:0x0596  */
    /* JADX WARN: Code duplicated, block: B:299:0x0599 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:300:0x059b  */
    /* JADX WARN: Code duplicated, block: B:301:0x059e  */
    /* JADX WARN: Code duplicated, block: B:304:0x05a6  */
    /* JADX WARN: Code duplicated, block: B:305:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:313:0x0601  */
    /* JADX WARN: Code duplicated, block: B:315:0x061f  */
    /* JADX WARN: Code duplicated, block: B:317:0x0623 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:318:0x0625  */
    /* JADX WARN: Code duplicated, block: B:319:0x0628 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:320:0x062a  */
    /* JADX WARN: Code duplicated, block: B:321:0x062d  */
    /* JADX WARN: Code duplicated, block: B:324:0x0636  */
    /* JADX WARN: Code duplicated, block: B:330:0x066f  */
    /* JADX WARN: Code duplicated, block: B:333:0x0685  */
    /* JADX WARN: Code duplicated, block: B:334:0x0688 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:335:0x068a  */
    /* JADX WARN: Code duplicated, block: B:336:0x068d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:337:0x068f  */
    /* JADX WARN: Code duplicated, block: B:338:0x0692  */
    /* JADX WARN: Code duplicated, block: B:340:0x0696  */
    /* JADX WARN: Code duplicated, block: B:341:0x06a4  */
    /* JADX WARN: Code duplicated, block: B:343:0x06bf  */
    /* JADX WARN: Code duplicated, block: B:344:0x06c2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:345:0x06c4  */
    /* JADX WARN: Code duplicated, block: B:346:0x06c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:347:0x06c9  */
    /* JADX WARN: Code duplicated, block: B:348:0x06cc  */
    /* JADX WARN: Code duplicated, block: B:350:0x06d0  */
    /* JADX WARN: Code duplicated, block: B:351:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:353:0x06f5  */
    /* JADX WARN: Code duplicated, block: B:354:0x06f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:355:0x06fa  */
    /* JADX WARN: Code duplicated, block: B:356:0x06fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:357:0x06ff  */
    /* JADX WARN: Code duplicated, block: B:358:0x0702  */
    /* JADX WARN: Code duplicated, block: B:360:0x0706  */
    /* JADX WARN: Code duplicated, block: B:361:0x0712  */
    /* JADX WARN: Code duplicated, block: B:364:0x0733  */
    /* JADX WARN: Code duplicated, block: B:366:0x0736  */
    /* JADX WARN: Code duplicated, block: B:368:0x0742  */
    /* JADX WARN: Code duplicated, block: B:369:0x0752  */
    /* JADX WARN: Code duplicated, block: B:372:0x0789  */
    /* JADX WARN: Code duplicated, block: B:373:0x078c  */
    /* JADX WARN: Code duplicated, block: B:377:0x079c  */
    /* JADX WARN: Code duplicated, block: B:379:0x07e1  */
    /* JADX WARN: Code duplicated, block: B:381:0x07eb  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m30850a(final EnumC24779H0 enumC24779H0, final CharSequence charSequence, final InterfaceC21237p interfaceC21237p, final AbstractC23933J5.b bVar, final C1852h c1852h, final InterfaceC21237p interfaceC21237p2, final C1852h c1852h2, final InterfaceC21237p interfaceC21237p3, final InterfaceC21237p interfaceC21237p4, final C1852h c1852h3, final boolean z10, final boolean z11, final boolean z12, final InterfaceC4709k interfaceC4709k, final C5559T0 c5559t0, final C24206u5 c24206u5, final C1852h c1852h4, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        int i13;
        int i14;
        C25613q c25613q;
        EnumC24804c0 enumC24804c0;
        long j10;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        C2046C0.d dVarM3420c;
        EnumC24804c0 enumC24804c1;
        long j11;
        AbstractC7368c abstractC7368cM9473f;
        boolean zMo31809O;
        Object objMo31795A;
        InterfaceC25604n.a.C26305a c26305a;
        EnumC24804c0 enumC24804c2;
        long j12;
        EnumC24804c0 enumC24804c3;
        long j13;
        C2046C0.d dVarM3420c2;
        AbstractC7368c abstractC7368cM9473f2;
        boolean zMo31809O2;
        Object objMo31795A2;
        C2046C0.d dVarM3420c3;
        Object objMo31795A3;
        C24775F0 c24775f0;
        C25665X c25665x;
        boolean z13;
        C25665X c25665x2;
        C1852h c1852hM3073c;
        long j14;
        Object objMo31795A4;
        C25525G1 c25525g1;
        int i15;
        boolean z14;
        C25665X c25665x3;
        C1852h c1852h5;
        long j15;
        Object objMo31795A5;
        boolean z15;
        C1852h c1852h6;
        long j16;
        C1852h c1852h7;
        long j17;
        C1852h c1852h8;
        long j18;
        boolean z16;
        C1852h c1852h9;
        int i16;
        Object objMo31795A6;
        final InterfaceC25623t0 interfaceC25623t0;
        boolean z17;
        boolean zMo31809O3;
        Object objMo31795A7;
        C25525G1 c25525g2 = C25525G1.f87792a;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(546805032);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31815e(enumC24779H0.ordinal()) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i13 = i12 | (c25613qMo31819i.mo31797C(charSequence) ? 32 : 16);
        } else {
            i13 = i12;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i13 |= c25613qMo31819i.mo31797C(interfaceC21237p) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i13 |= c25613qMo31819i.mo31809O(bVar) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        int i17 = i10 & 24576;
        int i18 = C16311C.ROLE_FLAG_EASY_TO_READ;
        if (i17 == 0) {
            i13 |= c25613qMo31819i.mo31797C(c1852h) ? 16384 : 8192;
        }
        int i19 = i10 & 196608;
        int i20 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        if (i19 == 0) {
            i13 |= c25613qMo31819i.mo31797C(interfaceC21237p2) ? 131072 : 65536;
        }
        if ((i10 & 1572864) == 0) {
            i13 |= c25613qMo31819i.mo31797C(c1852h2) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i13 |= c25613qMo31819i.mo31797C(interfaceC21237p3) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i13 |= c25613qMo31819i.mo31797C(interfaceC21237p4) ? 67108864 : 33554432;
        }
        if ((i10 & C16311C.ENCODING_PCM_32BIT) == 0) {
            i13 |= c25613qMo31819i.mo31797C(null) ? 536870912 : 268435456;
        }
        int i21 = i13;
        if ((i11 & 6) == 0) {
            i14 = i11 | (c25613qMo31819i.mo31797C(c1852h3) ? 4 : 2);
        } else {
            i14 = i11;
        }
        if ((i11 & 48) == 0) {
            i14 |= c25613qMo31819i.mo31813c(z10) ? 32 : 16;
        }
        if ((i11 & C13449BR.showDescription) == 0) {
            i14 |= c25613qMo31819i.mo31813c(z11) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i14 |= c25613qMo31819i.mo31813c(z12) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 24576) == 0) {
            if (c25613qMo31819i.mo31809O(interfaceC4709k)) {
                i18 = 16384;
            }
            i14 |= i18;
        }
        if ((i11 & 196608) == 0) {
            if (c25613qMo31819i.mo31809O(c5559t0)) {
                i20 = 131072;
            }
            i14 |= i20;
        }
        if ((i11 & 1572864) == 0) {
            i14 |= c25613qMo31819i.mo31809O(c24206u5) ? 1048576 : 524288;
        }
        if ((i11 & 12582912) == 0) {
            i14 |= c25613qMo31819i.mo31797C(c1852h4) ? 8388608 : 4194304;
        }
        int i22 = i14;
        if (c25613qMo31819i.mo31829s(i21 & 1, ((i21 & 306783379) == 306783378 && (i22 & 4793491) == 4793490) ? false : true)) {
            boolean zBooleanValue = ((Boolean) C1516L.m2614c(interfaceC4709k, c25613qMo31819i, (i22 >> 12) & 14).getValue()).booleanValue();
            if (zBooleanValue) {
                enumC24804c0 = EnumC24804c0.Focused;
            } else {
                enumC24804c0 = charSequence.length() == 0 ? EnumC24804c0.UnfocusedEmpty : EnumC24804c0.UnfocusedNotEmpty;
            }
            if (!z11) {
                j10 = c24206u5.f81677z;
            } else if (z12) {
                j10 = c24206u5.f81635A;
            } else {
                j10 = zBooleanValue ? c24206u5.f81675x : c24206u5.f81676y;
            }
            C24156n6 c24156n6 = (C24156n6) c25613qMo31819i.mo31835y(C24164o6.f81381a);
            C25665X c25665x4 = c24156n6.f81262j;
            long jM31996b = c25665x4.m31996b();
            int i23 = C7017y.f23613j;
            long j19 = C7017y.f23612i;
            boolean zM9470c = C7017y.m9470c(jM31996b, j19);
            C25665X c25665x5 = c24156n6.f81264l;
            boolean z18 = (zM9470c && !C7017y.m9470c(c25665x5.m31996b(), j19)) || (!C7017y.m9470c(c25665x4.m31996b(), j19) && C7017y.m9470c(c25665x5.m31996b(), j19));
            long jM31996b2 = c25665x5.m31996b();
            if (z18 && jM31996b2 == 16) {
                jM31996b2 = j10;
            }
            long jM31996b3 = c25665x4.m31996b();
            long j20 = (z18 && jM31996b3 == 16) ? j10 : jM31996b3;
            boolean z19 = (c1852h == null || bVar == null) ? false : true;
            long j21 = jM31996b2;
            C2046C0 c2046c0M3422e = C2072P0.m3422e(enumC24804c0, "TextFieldInputState", c25613qMo31819i, 48, 0);
            InterfaceC2049E interfaceC2049EM30346b = C24006U2.m30346b(EnumC25222A.FastSpatial, c25613qMo31819i);
            C2079T0 c2079t0 = C2118i1.f6833a;
            C2096b0 c2096b0 = c2046c0M3422e.f6622a;
            EnumC24804c0 enumC24804c4 = (EnumC24804c0) c2096b0.f6777b.getValue();
            c25613qMo31819i.mo31810P(-1436405362);
            int[] iArr = a.f84365b;
            int i24 = iArr[enumC24804c4.ordinal()];
            float f15 = 0.0f;
            if (i24 == 1) {
                f10 = 1.0f;
            } else {
                if (i24 != 2) {
                    if (i24 != 3) {
                        throw new C8537n();
                    }
                } else if (z19) {
                    f10 = 0.0f;
                }
                f10 = 1.0f;
            }
            c25613qMo31819i.m31917Y(false);
            Float fValueOf = Float.valueOf(f10);
            C25512C0 c25512c0 = c2046c0M3422e.f6625d;
            EnumC24804c0 enumC24804c5 = (EnumC24804c0) c25512c0.getValue();
            c25613qMo31819i.mo31810P(-1436405362);
            int i25 = iArr[enumC24804c5.ordinal()];
            if (i25 == 1) {
                f11 = 1.0f;
            } else {
                if (i25 != 2) {
                    if (i25 != 3) {
                        throw new C8537n();
                    }
                } else if (z19) {
                    f11 = 0.0f;
                }
                f11 = 1.0f;
            }
            c25613qMo31819i.m31917Y(false);
            Float fValueOf2 = Float.valueOf(f11);
            c2046c0M3422e.m3398e();
            c25613qMo31819i.mo31810P(-709912974);
            c25613qMo31819i.m31917Y(false);
            final C2046C0.d dVarM3420c4 = C2072P0.m3420c(c2046c0M3422e, fValueOf, fValueOf2, interfaceC2049EM30346b, c2079t0, c25613qMo31819i, 196608);
            EnumC25222A enumC25222A = EnumC25222A.FastEffects;
            InterfaceC2049E interfaceC2049EM30346b2 = C24006U2.m30346b(enumC25222A, c25613qMo31819i);
            InterfaceC2049E interfaceC2049EM30346b3 = C24006U2.m30346b(EnumC25222A.SlowEffects, c25613qMo31819i);
            EnumC24804c0 enumC24804c6 = (EnumC24804c0) c2096b0.f6777b.getValue();
            c25613qMo31819i.mo31810P(-1093194547);
            int i26 = iArr[enumC24804c6.ordinal()];
            long j22 = j20;
            if (i26 == 1) {
                f12 = 1.0f;
            } else {
                if (i26 != 2) {
                    if (i26 != 3) {
                        throw new C8537n();
                    }
                } else if (!z19) {
                    f12 = 1.0f;
                }
                f12 = 0.0f;
            }
            c25613qMo31819i.m31917Y(false);
            Float fValueOf3 = Float.valueOf(f12);
            EnumC24804c0 enumC24804c7 = (EnumC24804c0) c25512c0.getValue();
            c25613qMo31819i.mo31810P(-1093194547);
            int i27 = iArr[enumC24804c7.ordinal()];
            if (i27 == 1) {
                f13 = 1.0f;
            } else {
                if (i27 != 2) {
                    if (i27 != 3) {
                        throw new C8537n();
                    }
                } else if (!z19) {
                    f13 = 1.0f;
                }
                f13 = 0.0f;
            }
            c25613qMo31819i.m31917Y(false);
            Float fValueOf4 = Float.valueOf(f13);
            C2046C0.b bVarM3398e = c2046c0M3422e.m3398e();
            c25613qMo31819i.mo31810P(-984009111);
            EnumC24804c0 enumC24804c8 = EnumC24804c0.Focused;
            EnumC24804c0 enumC24804c9 = EnumC24804c0.UnfocusedEmpty;
            InterfaceC2049E interfaceC2049E = (!bVarM3398e.m3406d(enumC24804c8, enumC24804c9) && (bVarM3398e.m3406d(enumC24804c9, enumC24804c8) || bVarM3398e.m3406d(EnumC24804c0.UnfocusedNotEmpty, enumC24804c9))) ? interfaceC2049EM30346b3 : interfaceC2049EM30346b2;
            c25613qMo31819i.m31917Y(false);
            C2046C0.d dVarM3420c5 = C2072P0.m3420c(c2046c0M3422e, fValueOf3, fValueOf4, interfaceC2049E, c2079t0, c25613qMo31819i, 196608);
            EnumC24804c0 enumC24804c10 = (EnumC24804c0) c2096b0.f6777b.getValue();
            c25613qMo31819i.mo31810P(-1258455321);
            int i28 = iArr[enumC24804c10.ordinal()];
            if (i28 == 1) {
                f14 = 1.0f;
            } else {
                if (i28 != 2) {
                    if (i28 != 3) {
                        throw new C8537n();
                    }
                } else if (z19) {
                    f14 = 0.0f;
                }
                f14 = 1.0f;
            }
            c25613qMo31819i.m31917Y(false);
            Float fValueOf5 = Float.valueOf(f14);
            EnumC24804c0 enumC24804c11 = (EnumC24804c0) c25512c0.getValue();
            c25613qMo31819i.mo31810P(-1258455321);
            int i29 = iArr[enumC24804c11.ordinal()];
            if (i29 != 1) {
                if (i29 == 2) {
                    if (!z19) {
                    }
                    c25613qMo31819i.m31917Y(false);
                    Float fValueOf6 = Float.valueOf(f15);
                    c2046c0M3422e.m3398e();
                    c25613qMo31819i.mo31810P(2126293195);
                    c25613qMo31819i.m31917Y(false);
                    dVarM3420c = C2072P0.m3420c(c2046c0M3422e, fValueOf5, fValueOf6, interfaceC2049EM30346b2, c2079t0, c25613qMo31819i, 196608);
                    InterfaceC2049E interfaceC2049EM30346b4 = C24006U2.m30346b(enumC25222A, c25613qMo31819i);
                    enumC24804c1 = (EnumC24804c0) c25512c0.getValue();
                    c25613qMo31819i.mo31810P(-12973394);
                    if (iArr[enumC24804c1.ordinal()] == 1) {
                        j11 = j21;
                    } else {
                        j11 = j22;
                    }
                    c25613qMo31819i.m31917Y(false);
                    abstractC7368cM9473f = C7017y.m9473f(j11);
                    zMo31809O = c25613qMo31819i.mo31809O(abstractC7368cM9473f);
                    objMo31795A = c25613qMo31819i.mo31795A();
                    c26305a = InterfaceC25604n.a.f87992a;
                    if (zMo31809O || objMo31795A == c26305a) {
                        objMo31795A = (InterfaceC2077S0) C1788a0.f5779a.invoke(abstractC7368cM9473f);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    InterfaceC2077S0 interfaceC2077S0 = (InterfaceC2077S0) objMo31795A;
                    enumC24804c2 = (EnumC24804c0) c2096b0.f6777b.getValue();
                    c25613qMo31819i.mo31810P(-12973394);
                    if (iArr[enumC24804c2.ordinal()] == 1) {
                        j12 = j21;
                    } else {
                        j12 = j22;
                    }
                    c25613qMo31819i.m31917Y(false);
                    C7017y c7017y = new C7017y(j12);
                    enumC24804c3 = (EnumC24804c0) c25512c0.getValue();
                    c25613qMo31819i.mo31810P(-12973394);
                    if (iArr[enumC24804c3.ordinal()] == 1) {
                        j13 = j21;
                    } else {
                        j13 = j22;
                    }
                    c25613qMo31819i.m31917Y(false);
                    C7017y c7017y2 = new C7017y(j13);
                    c2046c0M3422e.m3398e();
                    c25613qMo31819i.mo31810P(1954111929);
                    c25613qMo31819i.m31917Y(false);
                    dVarM3420c2 = C2072P0.m3420c(c2046c0M3422e, c7017y, c7017y2, interfaceC2049EM30346b4, interfaceC2077S0, c25613qMo31819i, 196608);
                    c25613qMo31819i.mo31810P(-464752477);
                    c25613qMo31819i.m31917Y(false);
                    abstractC7368cM9473f2 = C7017y.m9473f(j10);
                    zMo31809O2 = c25613qMo31819i.mo31809O(abstractC7368cM9473f2);
                    objMo31795A2 = c25613qMo31819i.mo31795A();
                    if (zMo31809O2 || objMo31795A2 == c26305a) {
                        objMo31795A2 = (InterfaceC2077S0) C1788a0.f5779a.invoke(abstractC7368cM9473f2);
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    }
                    InterfaceC2077S0 interfaceC2077S1 = (InterfaceC2077S0) objMo31795A2;
                    c25613qMo31819i.mo31810P(-464752477);
                    c25613qMo31819i.m31917Y(false);
                    C7017y c7017y3 = new C7017y(j10);
                    c25613qMo31819i.mo31810P(-464752477);
                    c25613qMo31819i.m31917Y(false);
                    C7017y c7017y4 = new C7017y(j10);
                    c2046c0M3422e.m3398e();
                    c25613qMo31819i.mo31810P(1190923886);
                    c25613qMo31819i.m31917Y(false);
                    dVarM3420c3 = C2072P0.m3420c(c2046c0M3422e, c7017y3, c7017y4, interfaceC2049EM30346b4, interfaceC2077S1, c25613qMo31819i, 196608);
                    objMo31795A3 = c25613qMo31819i.mo31795A();
                    if (objMo31795A3 == c26305a) {
                        objMo31795A3 = new C24775F0();
                        c25613qMo31819i.mo31830t(objMo31795A3);
                    }
                    c24775f0 = (C24775F0) objMo31795A3;
                    if (c1852h == null) {
                        c25613qMo31819i.mo31810P(-1891724857);
                        c25613qMo31819i.m31917Y(false);
                        c25665x = c25665x4;
                        c25665x2 = c25665x5;
                        z13 = true;
                        c1852hM3073c = null;
                    } else {
                        c25613qMo31819i.mo31810P(-1891724856);
                        c25665x = c25665x4;
                        z13 = true;
                        c25665x2 = c25665x5;
                        c1852hM3073c = C1853i.m3073c(-1076580032, true, new C24850z0(c25665x, c25665x2, dVarM3420c4, dVarM3420c3, z18, dVarM3420c2, c1852h, c24775f0), c25613qMo31819i);
                        c25613qMo31819i.m31917Y(false);
                    }
                    if (!z11) {
                        j14 = r11.f81638D;
                    } else if (z12) {
                        j14 = r11.f81639E;
                    } else if (zBooleanValue) {
                        j14 = r11.f81636B;
                    } else {
                        j14 = r11.f81637C;
                    }
                    objMo31795A4 = c25613qMo31819i.mo31795A();
                    if (objMo31795A4 == c26305a) {
                        i15 = 18;
                        c25525g1 = c25525g2;
                        objMo31795A4 = C0558f.m1092g(new C2042A0(dVarM3420c5, i15), c25525g1);
                        c25613qMo31819i.mo31830t(objMo31795A4);
                    } else {
                        c25525g1 = r16;
                        i15 = 18;
                    }
                    InterfaceC25516D1 interfaceC25516D1 = (InterfaceC25516D1) objMo31795A4;
                    if (interfaceC21237p2 == null && charSequence.length() == 0 && ((Boolean) interfaceC25516D1.getValue()).booleanValue()) {
                        c25613qMo31819i.mo31810P(-1890614312);
                        c25665x3 = c25665x;
                        z14 = z13;
                        C1852h c1852hM3073c2 = C1853i.m3073c(1405547205, z14, new C24767B0(dVarM3420c5, j14, c25665x3, interfaceC21237p2), c25613qMo31819i);
                        c25613qMo31819i.m31917Y(false);
                        c1852h5 = c1852hM3073c2;
                    } else {
                        z14 = z13;
                        c25665x3 = c25665x;
                        c25613qMo31819i.mo31810P(-1890217110);
                        c25613qMo31819i.m31917Y(false);
                        c1852h5 = null;
                    }
                    if (!z11) {
                        j15 = c24206u5.f81646L;
                    } else if (z12) {
                        j15 = r11.f81647M;
                    } else if (zBooleanValue) {
                        j15 = r11.f81644J;
                    } else {
                        j15 = r11.f81645K;
                    }
                    long j23 = j15;
                    objMo31795A5 = c25613qMo31819i.mo31795A();
                    if (objMo31795A5 == c26305a) {
                        objMo31795A5 = C0558f.m1092g(new C9908b(dVarM3420c, 8), c25525g1);
                        c25613qMo31819i.mo31830t(objMo31795A5);
                    }
                    InterfaceC25516D1 interfaceC25516D2 = (InterfaceC25516D1) objMo31795A5;
                    if (interfaceC21237p4 == null && ((Boolean) interfaceC25516D2.getValue()).booleanValue()) {
                        c25613qMo31819i.mo31810P(-1889877907);
                        C1852h c1852hM3073c3 = C1853i.m3073c(606594655, z14, new C24769C0(dVarM3420c, j23, c25665x3, interfaceC21237p4), c25613qMo31819i);
                        z15 = false;
                        c25613qMo31819i.m31917Y(false);
                        c1852h6 = c1852hM3073c3;
                    } else {
                        z15 = false;
                        c25613qMo31819i.mo31810P(-1889500886);
                        c25613qMo31819i.m31917Y(false);
                        c1852h6 = null;
                    }
                    c25613qMo31819i.mo31810P(-1888924534);
                    c25613qMo31819i.m31917Y(z15);
                    if (!z11) {
                        j16 = r11.f81669r;
                    } else if (z12) {
                        j16 = r11.f81670s;
                    } else if (zBooleanValue) {
                        j16 = r11.f81667p;
                    } else {
                        j16 = r11.f81668q;
                    }
                    if (c1852h2 == null) {
                        c25613qMo31819i.mo31810P(-1888749663);
                        c25613qMo31819i.m31917Y(false);
                        c1852h7 = null;
                    } else {
                        c25613qMo31819i.mo31810P(-1888749662);
                        C1852h c1852hM3073c4 = C1853i.m3073c(-1736293487, z14, new C24765A0(j16, c1852h2), c25613qMo31819i);
                        c25613qMo31819i.m31917Y(false);
                        c1852h7 = c1852hM3073c4;
                    }
                    if (!z11) {
                        j17 = r11.f81673v;
                    } else if (z12) {
                        j17 = r11.f81674w;
                    } else if (zBooleanValue) {
                        j17 = r11.f81671t;
                    } else {
                        j17 = r11.f81672u;
                    }
                    if (interfaceC21237p3 == 0) {
                        c25613qMo31819i.mo31810P(-1888469888);
                        c25613qMo31819i.m31917Y(false);
                        c1852h8 = null;
                    } else {
                        c25613qMo31819i.mo31810P(-1888469887);
                        C1852h c1852hM3073c5 = C1853i.m3073c(1334518521, z14, new C24773E0(j17, interfaceC21237p3), c25613qMo31819i);
                        c25613qMo31819i.m31917Y(false);
                        c1852h8 = c1852hM3073c5;
                    }
                    if (!z11) {
                        j18 = r11.f81642H;
                    } else if (z12) {
                        j18 = r11.f81643I;
                    } else if (zBooleanValue) {
                        j18 = r11.f81640F;
                    } else {
                        j18 = r11.f81641G;
                    }
                    if (c1852h3 == 0) {
                        c25613qMo31819i.mo31810P(-1888176380);
                        z16 = false;
                        c25613qMo31819i.m31917Y(false);
                        c1852h9 = null;
                    } else {
                        z16 = false;
                        c25613qMo31819i.mo31810P(-1888176379);
                        C1852h c1852hM3073c6 = C1853i.m3073c(837168720, z14, new C24771D0(j18, c25665x2, c1852h3), c25613qMo31819i);
                        c25613qMo31819i.m31917Y(false);
                        c1852h9 = c1852hM3073c6;
                    }
                    i16 = a.f84364a[enumC24779H0.ordinal()];
                    if (i16 != z14) {
                        c25613qMo31819i.mo31810P(-1887830698);
                        C23926I5.m30291c(interfaceC21237p, c1852hM3073c, c1852h5, c1852h7, c1852h8, c1852h6, null, z10, bVar, new b(new C24838t0(dVarM3420c4, InterfaceC25516D1.class, "value", "getValue()Ljava/lang/Object;", 0)), C1853i.m3073c(-1729858187, true, new C24846x0(c1852h4), c25613qMo31819i), c1852h9, c5559t0, c25613qMo31819i, ((i21 >> 3) & 112) | 6 | ((i22 << 21) & 234881024) | ((i21 << 18) & 1879048192), ((i22 >> 6) & 7168) | 48);
                        c25613q = c25613qMo31819i;
                        c25613q.m31917Y(false);
                        Unit unit = Unit.f64582a;
                    } else {
                        if (i16 == 2) {
                            throw C2444A.m3845a(493292232, c25613qMo31819i, z16);
                        }
                        c25613qMo31819i.mo31810P(-1886778186);
                        objMo31795A6 = c25613qMo31819i.mo31795A();
                        if (objMo31795A6 == c26305a) {
                            objMo31795A6 = C0558f.m1093h(new C6546f(0L));
                            c25613qMo31819i.mo31830t(objMo31795A6);
                        }
                        interfaceC25623t0 = (InterfaceC25623t0) objMo31795A6;
                        C1852h c1852h10 = c1852h7;
                        C1852h c1852hM3073c7 = C1853i.m3073c(528115858, z14, new C24844w0(interfaceC25623t0, bVar, c5559t0, c1852h4), c25613qMo31819i);
                        b bVar2 = new b(new C24840u0(dVarM3420c4, InterfaceC25516D1.class, "value", "getValue()Ljava/lang/Object;", 0));
                        C1852h c1852h11 = c1852h8;
                        if ((i21 & 7168) == 2048) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        zMo31809O3 = z17 | c25613qMo31819i.mo31809O(dVarM3420c4);
                        objMo31795A7 = c25613qMo31819i.mo31795A();
                        if (zMo31809O3 || objMo31795A7 == c26305a) {
                            objMo31795A7 = new InterfaceC21233l() { // from class: x0.p0
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // p803oi.InterfaceC21233l
                                public final Object invoke(Object obj) {
                                    C6546f c6546f = (C6546f) obj;
                                    float fFloatValue = ((Number) dVarM3420c4.f6649h.getValue()).floatValue();
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (c6546f.f22033a >> 32)) * fFloatValue;
                                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (c6546f.f22033a & 4294967295L)) * fFloatValue;
                                    InterfaceC25623t0 interfaceC25623t1 = interfaceC25623t0;
                                    if (Float.intBitsToFloat((int) (((C6546f) interfaceC25623t1.getValue()).f22033a >> 32)) != fIntBitsToFloat || Float.intBitsToFloat((int) (((C6546f) interfaceC25623t1.getValue()).f22033a & 4294967295L)) != fIntBitsToFloat2) {
                                        interfaceC25623t1.setValue(new C6546f((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L)));
                                    }
                                    return Unit.f64582a;
                                }
                            };
                            c25613qMo31819i.mo31830t(objMo31795A7);
                        }
                        C24121j3.m30386c(interfaceC21237p, c1852h5, c1852hM3073c, c1852h10, c1852h11, c1852h6, null, z10, bVar, bVar2, (InterfaceC21233l) objMo31795A7, c1852hM3073c7, c1852h9, c5559t0, c25613qMo31819i, ((i21 >> 3) & 112) | 6 | ((i22 << 21) & 234881024) | ((i21 << 18) & 1879048192), (57344 & (i22 >> 3)) | C13449BR.showDescription);
                        c25613q = c25613qMo31819i;
                        c25613q.m31917Y(false);
                        Unit unit2 = Unit.f64582a;
                    }
                } else if (i29 != 3) {
                    throw new C8537n();
                }
            }
            f15 = 1.0f;
            c25613qMo31819i.m31917Y(false);
            Float fValueOf7 = Float.valueOf(f15);
            c2046c0M3422e.m3398e();
            c25613qMo31819i.mo31810P(2126293195);
            c25613qMo31819i.m31917Y(false);
            dVarM3420c = C2072P0.m3420c(c2046c0M3422e, fValueOf5, fValueOf7, interfaceC2049EM30346b2, c2079t0, c25613qMo31819i, 196608);
            InterfaceC2049E interfaceC2049EM30346b5 = C24006U2.m30346b(enumC25222A, c25613qMo31819i);
            enumC24804c1 = (EnumC24804c0) c25512c0.getValue();
            c25613qMo31819i.mo31810P(-12973394);
            if (iArr[enumC24804c1.ordinal()] == 1) {
                j11 = j21;
            } else {
                j11 = j22;
            }
            c25613qMo31819i.m31917Y(false);
            abstractC7368cM9473f = C7017y.m9473f(j11);
            zMo31809O = c25613qMo31819i.mo31809O(abstractC7368cM9473f);
            objMo31795A = c25613qMo31819i.mo31795A();
            c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31809O) {
                objMo31795A = (InterfaceC2077S0) C1788a0.f5779a.invoke(abstractC7368cM9473f);
                c25613qMo31819i.mo31830t(objMo31795A);
            } else {
                objMo31795A = (InterfaceC2077S0) C1788a0.f5779a.invoke(abstractC7368cM9473f);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC2077S0 interfaceC2077S2 = (InterfaceC2077S0) objMo31795A;
            enumC24804c2 = (EnumC24804c0) c2096b0.f6777b.getValue();
            c25613qMo31819i.mo31810P(-12973394);
            if (iArr[enumC24804c2.ordinal()] == 1) {
                j12 = j21;
            } else {
                j12 = j22;
            }
            c25613qMo31819i.m31917Y(false);
            C7017y c7017y5 = new C7017y(j12);
            enumC24804c3 = (EnumC24804c0) c25512c0.getValue();
            c25613qMo31819i.mo31810P(-12973394);
            if (iArr[enumC24804c3.ordinal()] == 1) {
                j13 = j21;
            } else {
                j13 = j22;
            }
            c25613qMo31819i.m31917Y(false);
            C7017y c7017y6 = new C7017y(j13);
            c2046c0M3422e.m3398e();
            c25613qMo31819i.mo31810P(1954111929);
            c25613qMo31819i.m31917Y(false);
            dVarM3420c2 = C2072P0.m3420c(c2046c0M3422e, c7017y5, c7017y6, interfaceC2049EM30346b5, interfaceC2077S2, c25613qMo31819i, 196608);
            c25613qMo31819i.mo31810P(-464752477);
            c25613qMo31819i.m31917Y(false);
            abstractC7368cM9473f2 = C7017y.m9473f(j10);
            zMo31809O2 = c25613qMo31819i.mo31809O(abstractC7368cM9473f2);
            objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31809O2) {
                objMo31795A2 = (InterfaceC2077S0) C1788a0.f5779a.invoke(abstractC7368cM9473f2);
                c25613qMo31819i.mo31830t(objMo31795A2);
            } else {
                objMo31795A2 = (InterfaceC2077S0) C1788a0.f5779a.invoke(abstractC7368cM9473f2);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            InterfaceC2077S0 interfaceC2077S3 = (InterfaceC2077S0) objMo31795A2;
            c25613qMo31819i.mo31810P(-464752477);
            c25613qMo31819i.m31917Y(false);
            C7017y c7017y7 = new C7017y(j10);
            c25613qMo31819i.mo31810P(-464752477);
            c25613qMo31819i.m31917Y(false);
            C7017y c7017y8 = new C7017y(j10);
            c2046c0M3422e.m3398e();
            c25613qMo31819i.mo31810P(1190923886);
            c25613qMo31819i.m31917Y(false);
            dVarM3420c3 = C2072P0.m3420c(c2046c0M3422e, c7017y7, c7017y8, interfaceC2049EM30346b5, interfaceC2077S3, c25613qMo31819i, 196608);
            objMo31795A3 = c25613qMo31819i.mo31795A();
            if (objMo31795A3 == c26305a) {
                objMo31795A3 = new C24775F0();
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c24775f0 = (C24775F0) objMo31795A3;
            if (c1852h == null) {
                c25613qMo31819i.mo31810P(-1891724857);
                c25613qMo31819i.m31917Y(false);
                c25665x = c25665x4;
                c25665x2 = c25665x5;
                z13 = true;
                c1852hM3073c = null;
            } else {
                c25613qMo31819i.mo31810P(-1891724856);
                c25665x = c25665x4;
                z13 = true;
                c25665x2 = c25665x5;
                c1852hM3073c = C1853i.m3073c(-1076580032, true, new C24850z0(c25665x, c25665x2, dVarM3420c4, dVarM3420c3, z18, dVarM3420c2, c1852h, c24775f0), c25613qMo31819i);
                c25613qMo31819i.m31917Y(false);
            }
            if (!z11) {
                j14 = r11.f81638D;
            } else if (z12) {
                j14 = r11.f81639E;
            } else if (zBooleanValue) {
                j14 = r11.f81636B;
            } else {
                j14 = r11.f81637C;
            }
            objMo31795A4 = c25613qMo31819i.mo31795A();
            if (objMo31795A4 == c26305a) {
                i15 = 18;
                c25525g1 = c25525g2;
                objMo31795A4 = C0558f.m1092g(new C2042A0(dVarM3420c5, i15), c25525g1);
                c25613qMo31819i.mo31830t(objMo31795A4);
            } else {
                c25525g1 = r16;
                i15 = 18;
            }
            InterfaceC25516D1 interfaceC25516D3 = (InterfaceC25516D1) objMo31795A4;
            if (interfaceC21237p2 == null) {
                z14 = z13;
                c25665x3 = c25665x;
                c25613qMo31819i.mo31810P(-1890217110);
                c25613qMo31819i.m31917Y(false);
                c1852h5 = null;
            } else {
                z14 = z13;
                c25665x3 = c25665x;
                c25613qMo31819i.mo31810P(-1890217110);
                c25613qMo31819i.m31917Y(false);
                c1852h5 = null;
            }
            if (!z11) {
                j15 = c24206u5.f81646L;
            } else if (z12) {
                j15 = r11.f81647M;
            } else if (zBooleanValue) {
                j15 = r11.f81644J;
            } else {
                j15 = r11.f81645K;
            }
            long j24 = j15;
            objMo31795A5 = c25613qMo31819i.mo31795A();
            if (objMo31795A5 == c26305a) {
                objMo31795A5 = C0558f.m1092g(new C9908b(dVarM3420c, 8), c25525g1);
                c25613qMo31819i.mo31830t(objMo31795A5);
            }
            InterfaceC25516D1 interfaceC25516D4 = (InterfaceC25516D1) objMo31795A5;
            if (interfaceC21237p4 == null) {
                z15 = false;
                c25613qMo31819i.mo31810P(-1889500886);
                c25613qMo31819i.m31917Y(false);
                c1852h6 = null;
            } else {
                z15 = false;
                c25613qMo31819i.mo31810P(-1889500886);
                c25613qMo31819i.m31917Y(false);
                c1852h6 = null;
            }
            c25613qMo31819i.mo31810P(-1888924534);
            c25613qMo31819i.m31917Y(z15);
            if (!z11) {
                j16 = r11.f81669r;
            } else if (z12) {
                j16 = r11.f81670s;
            } else if (zBooleanValue) {
                j16 = r11.f81667p;
            } else {
                j16 = r11.f81668q;
            }
            if (c1852h2 == null) {
                c25613qMo31819i.mo31810P(-1888749663);
                c25613qMo31819i.m31917Y(false);
                c1852h7 = null;
            } else {
                c25613qMo31819i.mo31810P(-1888749662);
                C1852h c1852hM3073c8 = C1853i.m3073c(-1736293487, z14, new C24765A0(j16, c1852h2), c25613qMo31819i);
                c25613qMo31819i.m31917Y(false);
                c1852h7 = c1852hM3073c8;
            }
            if (!z11) {
                j17 = r11.f81673v;
            } else if (z12) {
                j17 = r11.f81674w;
            } else if (zBooleanValue) {
                j17 = r11.f81671t;
            } else {
                j17 = r11.f81672u;
            }
            if (interfaceC21237p3 == 0) {
                c25613qMo31819i.mo31810P(-1888469888);
                c25613qMo31819i.m31917Y(false);
                c1852h8 = null;
            } else {
                c25613qMo31819i.mo31810P(-1888469887);
                C1852h c1852hM3073c9 = C1853i.m3073c(1334518521, z14, new C24773E0(j17, interfaceC21237p3), c25613qMo31819i);
                c25613qMo31819i.m31917Y(false);
                c1852h8 = c1852hM3073c9;
            }
            if (!z11) {
                j18 = r11.f81642H;
            } else if (z12) {
                j18 = r11.f81643I;
            } else if (zBooleanValue) {
                j18 = r11.f81640F;
            } else {
                j18 = r11.f81641G;
            }
            if (c1852h3 == 0) {
                c25613qMo31819i.mo31810P(-1888176380);
                z16 = false;
                c25613qMo31819i.m31917Y(false);
                c1852h9 = null;
            } else {
                z16 = false;
                c25613qMo31819i.mo31810P(-1888176379);
                C1852h c1852hM3073c10 = C1853i.m3073c(837168720, z14, new C24771D0(j18, c25665x2, c1852h3), c25613qMo31819i);
                c25613qMo31819i.m31917Y(false);
                c1852h9 = c1852hM3073c10;
            }
            i16 = a.f84364a[enumC24779H0.ordinal()];
            if (i16 != z14) {
                c25613qMo31819i.mo31810P(-1887830698);
                C23926I5.m30291c(interfaceC21237p, c1852hM3073c, c1852h5, c1852h7, c1852h8, c1852h6, null, z10, bVar, new b(new C24838t0(dVarM3420c4, InterfaceC25516D1.class, "value", "getValue()Ljava/lang/Object;", 0)), C1853i.m3073c(-1729858187, true, new C24846x0(c1852h4), c25613qMo31819i), c1852h9, c5559t0, c25613qMo31819i, ((i21 >> 3) & 112) | 6 | ((i22 << 21) & 234881024) | ((i21 << 18) & 1879048192), ((i22 >> 6) & 7168) | 48);
                c25613q = c25613qMo31819i;
                c25613q.m31917Y(false);
                Unit unit3 = Unit.f64582a;
            } else {
                if (i16 == 2) {
                    throw C2444A.m3845a(493292232, c25613qMo31819i, z16);
                }
                c25613qMo31819i.mo31810P(-1886778186);
                objMo31795A6 = c25613qMo31819i.mo31795A();
                if (objMo31795A6 == c26305a) {
                    objMo31795A6 = C0558f.m1093h(new C6546f(0L));
                    c25613qMo31819i.mo31830t(objMo31795A6);
                }
                interfaceC25623t0 = (InterfaceC25623t0) objMo31795A6;
                C1852h c1852h12 = c1852h7;
                C1852h c1852hM3073c11 = C1853i.m3073c(528115858, z14, new C24844w0(interfaceC25623t0, bVar, c5559t0, c1852h4), c25613qMo31819i);
                b bVar3 = new b(new C24840u0(dVarM3420c4, InterfaceC25516D1.class, "value", "getValue()Ljava/lang/Object;", 0));
                C1852h c1852h13 = c1852h8;
                if ((i21 & 7168) == 2048) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                zMo31809O3 = z17 | c25613qMo31819i.mo31809O(dVarM3420c4);
                objMo31795A7 = c25613qMo31819i.mo31795A();
                if (zMo31809O3) {
                    objMo31795A7 = new InterfaceC21233l() { // from class: x0.p0
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj) {
                            C6546f c6546f = (C6546f) obj;
                            float fFloatValue = ((Number) dVarM3420c4.f6649h.getValue()).floatValue();
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (c6546f.f22033a >> 32)) * fFloatValue;
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (c6546f.f22033a & 4294967295L)) * fFloatValue;
                            InterfaceC25623t0 interfaceC25623t1 = interfaceC25623t0;
                            if (Float.intBitsToFloat((int) (((C6546f) interfaceC25623t1.getValue()).f22033a >> 32)) != fIntBitsToFloat || Float.intBitsToFloat((int) (((C6546f) interfaceC25623t1.getValue()).f22033a & 4294967295L)) != fIntBitsToFloat2) {
                                interfaceC25623t1.setValue(new C6546f((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L)));
                            }
                            return Unit.f64582a;
                        }
                    };
                    c25613qMo31819i.mo31830t(objMo31795A7);
                } else {
                    objMo31795A7 = new InterfaceC21233l() { // from class: x0.p0
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj) {
                            C6546f c6546f = (C6546f) obj;
                            float fFloatValue = ((Number) dVarM3420c4.f6649h.getValue()).floatValue();
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (c6546f.f22033a >> 32)) * fFloatValue;
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (c6546f.f22033a & 4294967295L)) * fFloatValue;
                            InterfaceC25623t0 interfaceC25623t1 = interfaceC25623t0;
                            if (Float.intBitsToFloat((int) (((C6546f) interfaceC25623t1.getValue()).f22033a >> 32)) != fIntBitsToFloat || Float.intBitsToFloat((int) (((C6546f) interfaceC25623t1.getValue()).f22033a & 4294967295L)) != fIntBitsToFloat2) {
                                interfaceC25623t1.setValue(new C6546f((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L)));
                            }
                            return Unit.f64582a;
                        }
                    };
                    c25613qMo31819i.mo31830t(objMo31795A7);
                }
                C24121j3.m30386c(interfaceC21237p, c1852h5, c1852hM3073c, c1852h12, c1852h13, c1852h6, null, z10, bVar, bVar3, (InterfaceC21233l) objMo31795A7, c1852hM3073c11, c1852h9, c5559t0, c25613qMo31819i, ((i21 >> 3) & 112) | 6 | ((i22 << 21) & 234881024) | ((i21 << 18) & 1879048192), (57344 & (i22 >> 3)) | C13449BR.showDescription);
                c25613q = c25613qMo31819i;
                c25613q.m31917Y(false);
                Unit unit4 = Unit.f64582a;
            }
        } else {
            c25613q = c25613qMo31819i;
            c25613q.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: x0.q0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    int iM16738m2 = C13017o.m16738m(i11);
                    C24206u5 c24206u6 = c24206u5;
                    C1852h c1852h14 = c1852h4;
                    C24777G0.m30850a(enumC24779H0, charSequence, interfaceC21237p, bVar, c1852h, interfaceC21237p2, c1852h2, interfaceC21237p3, interfaceC21237p4, c1852h3, z10, z11, z12, interfaceC4709k, c5559t0, c24206u6, c1852h14, (InterfaceC25604n) obj, iM16738m, iM16738m2);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m30851b(long j10, C25665X c25665x, InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> interfaceC21237p, InterfaceC25604n interfaceC25604n, final int i10) {
        final InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> interfaceC21237p2;
        final C25665X c25665x2;
        final long j11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(396611577);
        int i11 = (c25613qMo31819i.mo31816f(j10) ? 4 : 2) | i10 | (c25613qMo31819i.mo31809O(c25665x) ? 32 : 16);
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21237p) ? 256 : 128;
        }
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & C13449BR.forceLyricsButtonEnabled) != 146)) {
            C4787b.m7060d(j10, c25665x, interfaceC21237p, c25613qMo31819i, i11 & 1022);
            j11 = j10;
            c25665x2 = c25665x;
            interfaceC21237p2 = interfaceC21237p;
        } else {
            interfaceC21237p2 = interfaceC21237p;
            c25665x2 = c25665x;
            j11 = j10;
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: x0.r0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C25665X c25665x3 = c25665x2;
                    InterfaceC21237p interfaceC21237p3 = interfaceC21237p2;
                    C24777G0.m30851b(j11, c25665x3, interfaceC21237p3, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m30852c(final long j10, final InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> interfaceC21237p, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(590397809);
        int i11 = (c25613qMo31819i.mo31816f(j10) ? 4 : 2) | i10 | (c25613qMo31819i.mo31797C(interfaceC21237p) ? 32 : 16);
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & 19) != 18)) {
            C25520F.m31681a(C24215w0.f81714a.mo31680b(new C7017y(j10)), interfaceC21237p, c25613qMo31819i, (i11 & 112) | 8);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(j10, interfaceC21237p, i10) { // from class: x0.s0

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ long f84548a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC21237p f84549b;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C24777G0.m30852c(this.f84548a, this.f84549b, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static final InterfaceC4280i m30853d(InterfaceC4280i interfaceC4280i, boolean z10, String str) {
        return z10 ? C24281v.m30493b(interfaceC4280i, false, new C18082h(str, 1)) : interfaceC4280i;
    }

    /* JADX INFO: renamed from: e */
    public static final InterfaceC4274c.b m30854e(AbstractC23933J5.b bVar) {
        if (bVar != null) {
            return bVar.f80091b;
        }
        throw new IllegalArgumentException("Unknown position: " + bVar);
    }

    /* JADX INFO: renamed from: f */
    public static final InterfaceC4274c.b m30855f(AbstractC23933J5 abstractC23933J5) {
        if (abstractC23933J5 instanceof AbstractC23933J5.a) {
            return ((AbstractC23933J5.a) abstractC23933J5).f80089a;
        }
        if (abstractC23933J5 instanceof AbstractC23933J5.b) {
            return ((AbstractC23933J5.b) abstractC23933J5).f80090a;
        }
        throw new IllegalArgumentException("Unknown position: " + abstractC23933J5);
    }

    /* JADX INFO: renamed from: g */
    public static final float m30856g(InterfaceC25604n interfaceC25604n) {
        long j10 = ((C24156n6) interfaceC25604n.mo31835y(C24164o6.f81381a)).f81264l.f88250b.f88340c;
        long j11 = C25240T.f86324l;
        if (!C4302p.m6501d(j10)) {
            j10 = j11;
        }
        return ((InterfaceC4289c) interfaceC25604n.mo31835y(C21471o0.f69651h)).mo6316K(j10) / 2;
    }

    /* JADX INFO: renamed from: h */
    public static final float m30857h(InterfaceC25604n interfaceC25604n) {
        float f10 = ((C4292f) interfaceC25604n.mo31835y(C24019W1.f80496c)).f14580a;
        if (Float.isNaN(f10)) {
            f10 = 0;
        }
        float f11 = (f10 - C25235N.f86177d) / 2;
        float f12 = 0;
        return f11 < f12 ? f12 : f11;
    }
}
