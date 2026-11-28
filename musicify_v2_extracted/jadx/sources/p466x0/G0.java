package p466x0;

import C4.f;
import G4.L;
import H.C1152a0;
import H0.h;
import H0.i;
import I.A0;
import I.C0;
import I.C1230b0;
import I.E;
import I.P0;
import I.S0;
import I.i1;
import Q.k;
import S.T0;
import V0.C2558y;
import W0.c;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import kotlin.jvm.internal.InterfaceC5264h;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.v;
import p020ai.InterfaceC2826f;
import p020ai.n;
import p308oi.p;
import p312p1.C5675o0;
import p446w0.C6432j3;
import p446w0.C6510u5;
import p446w0.C6519w0;
import p446w0.I5;
import p446w0.J5;
import p446w0.U2;
import p446w0.W1;
import p446w0.n6;
import p446w0.o6;
import p486y0.A;
import p486y0.N;
import p486y0.T;
import p506z0.C6994q;
import p506z0.D1;
import p506z0.F;
import p506z0.G1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f82511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f82512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f82513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f82514d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f82515e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f82516f = 24;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f82517g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float f82518h;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f82519a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f82520b;

        static {
            int[] iArr = new int[H0.values().length];
            try {
                iArr[H0.Filled.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[H0.Outlined.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f82519a = iArr;
            int[] iArr2 = new int[EnumC6727c0.values().length];
            try {
                iArr2[EnumC6727c0.Focused.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[EnumC6727c0.UnfocusedEmpty.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[EnumC6727c0.UnfocusedNotEmpty.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            f82520b = iArr2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC6723a0, InterfaceC5264h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ v f82521a;

        public b(v vVar) {
            this.f82521a = vVar;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC6723a0) && (obj instanceof InterfaceC5264h)) {
                return l.c(getFunctionDelegate(), ((InterfaceC5264h) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.InterfaceC5264h
        public final InterfaceC2826f<?> getFunctionDelegate() {
            return this.f82521a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // p466x0.InterfaceC6723a0
        public final float invoke() {
            return ((Number) this.f82521a.get()).floatValue();
        }
    }

    static {
        float f10 = 16;
        f82511a = f10;
        float f11 = 4;
        f82512b = f11;
        f82513c = f11;
        f82514d = f11;
        f82517g = f10;
        f82518h = f10;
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
    public static final void a(final H0 h3, final CharSequence charSequence, final p pVar, final J5.b bVar, final h hVar, final p pVar2, final h hVar2, final p pVar3, final p pVar4, final h hVar3, final boolean z10, final boolean z11, final boolean z12, final k kVar, final T0 t9, final C6510u5 c6510u5, final h hVar4, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        int i13;
        int i14;
        C6994q c6994q;
        EnumC6727c0 enumC6727c0;
        long j10;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        C0.d dVarC;
        EnumC6727c0 enumC6727c1;
        long j11;
        c cVarF;
        boolean zO;
        Object objA;
        InterfaceC6988n.a.C0912a c0912a;
        EnumC6727c0 enumC6727c2;
        long j12;
        EnumC6727c0 enumC6727c3;
        long j13;
        C0.d dVarC2;
        c cVarF2;
        boolean zO2;
        Object objA2;
        C0.d dVarC3;
        Object objA3;
        F0 f15;
        X x10;
        boolean z13;
        X x11;
        h hVarC;
        long j14;
        Object objA4;
        G1 g10;
        int i15;
        boolean z14;
        X x12;
        h hVar5;
        long j15;
        Object objA5;
        boolean z15;
        h hVar6;
        long j16;
        h hVar7;
        long j17;
        h hVar8;
        long j18;
        boolean z16;
        h hVar9;
        int i16;
        Object objA6;
        final InterfaceC7000t0 interfaceC7000t0;
        boolean z17;
        boolean zO3;
        Object objA7;
        G1 g11 = G1.f85886a;
        C6994q c6994qI = interfaceC6988n.i(546805032);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.e(h3.ordinal()) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i13 = i12 | (c6994qI.C(charSequence) ? 32 : 16);
        } else {
            i13 = i12;
        }
        if ((i10 & BR.showDescription) == 0) {
            i13 |= c6994qI.C(pVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i13 |= c6994qI.O(bVar) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        int i17 = i10 & 24576;
        int i18 = C.ROLE_FLAG_EASY_TO_READ;
        if (i17 == 0) {
            i13 |= c6994qI.C(hVar) ? 16384 : 8192;
        }
        int i19 = i10 & 196608;
        int i20 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
        if (i19 == 0) {
            i13 |= c6994qI.C(pVar2) ? 131072 : 65536;
        }
        if ((i10 & 1572864) == 0) {
            i13 |= c6994qI.C(hVar2) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i13 |= c6994qI.C(pVar3) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i13 |= c6994qI.C(pVar4) ? 67108864 : 33554432;
        }
        if ((i10 & C.ENCODING_PCM_32BIT) == 0) {
            i13 |= c6994qI.C(null) ? 536870912 : 268435456;
        }
        int i21 = i13;
        if ((i11 & 6) == 0) {
            i14 = i11 | (c6994qI.C(hVar3) ? 4 : 2);
        } else {
            i14 = i11;
        }
        if ((i11 & 48) == 0) {
            i14 |= c6994qI.c(z10) ? 32 : 16;
        }
        if ((i11 & BR.showDescription) == 0) {
            i14 |= c6994qI.c(z11) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i14 |= c6994qI.c(z12) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 24576) == 0) {
            if (c6994qI.O(kVar)) {
                i18 = 16384;
            }
            i14 |= i18;
        }
        if ((i11 & 196608) == 0) {
            if (c6994qI.O(t9)) {
                i20 = 131072;
            }
            i14 |= i20;
        }
        if ((i11 & 1572864) == 0) {
            i14 |= c6994qI.O(c6510u5) ? 1048576 : 524288;
        }
        if ((i11 & 12582912) == 0) {
            i14 |= c6994qI.C(hVar4) ? 8388608 : 4194304;
        }
        int i22 = i14;
        if (c6994qI.s(i21 & 1, ((i21 & 306783379) == 306783378 && (i22 & 4793491) == 4793490) ? false : true)) {
            boolean zBooleanValue = ((Boolean) L.c(kVar, c6994qI, (i22 >> 12) & 14).getValue()).booleanValue();
            if (zBooleanValue) {
                enumC6727c0 = EnumC6727c0.Focused;
            } else {
                enumC6727c0 = charSequence.length() == 0 ? EnumC6727c0.UnfocusedEmpty : EnumC6727c0.UnfocusedNotEmpty;
            }
            if (!z11) {
                j10 = c6510u5.f79859z;
            } else if (z12) {
                j10 = c6510u5.f79819A;
            } else {
                j10 = zBooleanValue ? c6510u5.f79857x : c6510u5.f79858y;
            }
            n6 n6Var = (n6) c6994qI.y(o6.f79570a);
            X x13 = n6Var.f79458j;
            long jB = x13.b();
            int i23 = C2558y.f23312j;
            long j19 = C2558y.f23311i;
            boolean zC = C2558y.c(jB, j19);
            X x14 = n6Var.l;
            boolean z18 = (zC && !C2558y.c(x14.b(), j19)) || (!C2558y.c(x13.b(), j19) && C2558y.c(x14.b(), j19));
            long jB2 = x14.b();
            if (z18 && jB2 == 16) {
                jB2 = j10;
            }
            long jB3 = x13.b();
            long j20 = (z18 && jB3 == 16) ? j10 : jB3;
            boolean z19 = (hVar == null || bVar == null) ? false : true;
            long j21 = jB2;
            C0 c0E = P0.e(enumC6727c0, "TextFieldInputState", c6994qI, 48, 0);
            E eB = U2.b(A.FastSpatial, c6994qI);
            I.T0 t10 = i1.f6768a;
            C1230b0 c1230b0 = c0E.f6558a;
            EnumC6727c0 enumC6727c4 = (EnumC6727c0) c1230b0.f6712b.getValue();
            c6994qI.P(-1436405362);
            int[] iArr = a.f82520b;
            int i24 = iArr[enumC6727c4.ordinal()];
            float f16 = 0.0f;
            if (i24 == 1) {
                f10 = 1.0f;
            } else {
                if (i24 != 2) {
                    if (i24 != 3) {
                        throw new n();
                    }
                } else if (z19) {
                    f10 = 0.0f;
                }
                f10 = 1.0f;
            }
            c6994qI.Y(false);
            Float fValueOf = Float.valueOf(f10);
            p506z0.C0 c10 = c0E.f6561d;
            EnumC6727c0 enumC6727c5 = (EnumC6727c0) c10.getValue();
            c6994qI.P(-1436405362);
            int i25 = iArr[enumC6727c5.ordinal()];
            if (i25 == 1) {
                f11 = 1.0f;
            } else {
                if (i25 != 2) {
                    if (i25 != 3) {
                        throw new n();
                    }
                } else if (z19) {
                    f11 = 0.0f;
                }
                f11 = 1.0f;
            }
            c6994qI.Y(false);
            Float fValueOf2 = Float.valueOf(f11);
            c0E.e();
            c6994qI.P(-709912974);
            c6994qI.Y(false);
            final C0.d dVarC4 = P0.c(c0E, fValueOf, fValueOf2, eB, t10, c6994qI, 196608);
            A a10 = A.FastEffects;
            E eB2 = U2.b(a10, c6994qI);
            E eB3 = U2.b(A.SlowEffects, c6994qI);
            EnumC6727c0 enumC6727c6 = (EnumC6727c0) c1230b0.f6712b.getValue();
            c6994qI.P(-1093194547);
            int i26 = iArr[enumC6727c6.ordinal()];
            long j22 = j20;
            if (i26 == 1) {
                f12 = 1.0f;
            } else {
                if (i26 != 2) {
                    if (i26 != 3) {
                        throw new n();
                    }
                } else if (!z19) {
                    f12 = 1.0f;
                }
                f12 = 0.0f;
            }
            c6994qI.Y(false);
            Float fValueOf3 = Float.valueOf(f12);
            EnumC6727c0 enumC6727c7 = (EnumC6727c0) c10.getValue();
            c6994qI.P(-1093194547);
            int i27 = iArr[enumC6727c7.ordinal()];
            if (i27 == 1) {
                f13 = 1.0f;
            } else {
                if (i27 != 2) {
                    if (i27 != 3) {
                        throw new n();
                    }
                } else if (!z19) {
                    f13 = 1.0f;
                }
                f13 = 0.0f;
            }
            c6994qI.Y(false);
            Float fValueOf4 = Float.valueOf(f13);
            C0.b bVarE = c0E.e();
            c6994qI.P(-984009111);
            EnumC6727c0 enumC6727c8 = EnumC6727c0.Focused;
            EnumC6727c0 enumC6727c9 = EnumC6727c0.UnfocusedEmpty;
            E e10 = (!bVarE.d(enumC6727c8, enumC6727c9) && (bVarE.d(enumC6727c9, enumC6727c8) || bVarE.d(EnumC6727c0.UnfocusedNotEmpty, enumC6727c9))) ? eB3 : eB2;
            c6994qI.Y(false);
            C0.d dVarC5 = P0.c(c0E, fValueOf3, fValueOf4, e10, t10, c6994qI, 196608);
            EnumC6727c0 enumC6727c10 = (EnumC6727c0) c1230b0.f6712b.getValue();
            c6994qI.P(-1258455321);
            int i28 = iArr[enumC6727c10.ordinal()];
            if (i28 == 1) {
                f14 = 1.0f;
            } else {
                if (i28 != 2) {
                    if (i28 != 3) {
                        throw new n();
                    }
                } else if (z19) {
                    f14 = 0.0f;
                }
                f14 = 1.0f;
            }
            c6994qI.Y(false);
            Float fValueOf5 = Float.valueOf(f14);
            EnumC6727c0 enumC6727c11 = (EnumC6727c0) c10.getValue();
            c6994qI.P(-1258455321);
            int i29 = iArr[enumC6727c11.ordinal()];
            if (i29 != 1) {
                if (i29 == 2) {
                    if (!z19) {
                    }
                    c6994qI.Y(false);
                    Float fValueOf6 = Float.valueOf(f16);
                    c0E.e();
                    c6994qI.P(2126293195);
                    c6994qI.Y(false);
                    dVarC = P0.c(c0E, fValueOf5, fValueOf6, eB2, t10, c6994qI, 196608);
                    E eB4 = U2.b(a10, c6994qI);
                    enumC6727c1 = (EnumC6727c0) c10.getValue();
                    c6994qI.P(-12973394);
                    if (iArr[enumC6727c1.ordinal()] == 1) {
                        j11 = j21;
                    } else {
                        j11 = j22;
                    }
                    c6994qI.Y(false);
                    cVarF = C2558y.f(j11);
                    zO = c6994qI.O(cVarF);
                    objA = c6994qI.A();
                    c0912a = InterfaceC6988n.a.f86081a;
                    if (zO || objA == c0912a) {
                        objA = (S0) C1152a0.f5733a.invoke(cVarF);
                        c6994qI.t(objA);
                    }
                    S0 s10 = (S0) objA;
                    enumC6727c2 = (EnumC6727c0) c1230b0.f6712b.getValue();
                    c6994qI.P(-12973394);
                    if (iArr[enumC6727c2.ordinal()] == 1) {
                        j12 = j21;
                    } else {
                        j12 = j22;
                    }
                    c6994qI.Y(false);
                    C2558y c2558y = new C2558y(j12);
                    enumC6727c3 = (EnumC6727c0) c10.getValue();
                    c6994qI.P(-12973394);
                    if (iArr[enumC6727c3.ordinal()] == 1) {
                        j13 = j21;
                    } else {
                        j13 = j22;
                    }
                    c6994qI.Y(false);
                    C2558y c2558y2 = new C2558y(j13);
                    c0E.e();
                    c6994qI.P(1954111929);
                    c6994qI.Y(false);
                    dVarC2 = P0.c(c0E, c2558y, c2558y2, eB4, s10, c6994qI, 196608);
                    c6994qI.P(-464752477);
                    c6994qI.Y(false);
                    cVarF2 = C2558y.f(j10);
                    zO2 = c6994qI.O(cVarF2);
                    objA2 = c6994qI.A();
                    if (zO2 || objA2 == c0912a) {
                        objA2 = (S0) C1152a0.f5733a.invoke(cVarF2);
                        c6994qI.t(objA2);
                    }
                    S0 s11 = (S0) objA2;
                    c6994qI.P(-464752477);
                    c6994qI.Y(false);
                    C2558y c2558y3 = new C2558y(j10);
                    c6994qI.P(-464752477);
                    c6994qI.Y(false);
                    C2558y c2558y4 = new C2558y(j10);
                    c0E.e();
                    c6994qI.P(1190923886);
                    c6994qI.Y(false);
                    dVarC3 = P0.c(c0E, c2558y3, c2558y4, eB4, s11, c6994qI, 196608);
                    objA3 = c6994qI.A();
                    if (objA3 == c0912a) {
                        objA3 = new F0();
                        c6994qI.t(objA3);
                    }
                    f15 = (F0) objA3;
                    if (hVar == null) {
                        c6994qI.P(-1891724857);
                        c6994qI.Y(false);
                        x10 = x13;
                        x11 = x14;
                        z13 = true;
                        hVarC = null;
                    } else {
                        c6994qI.P(-1891724856);
                        x10 = x13;
                        z13 = true;
                        x11 = x14;
                        hVarC = i.c(-1076580032, true, new z0(x10, x11, dVarC4, dVarC3, z18, dVarC2, hVar, f15), c6994qI);
                        c6994qI.Y(false);
                    }
                    if (!z11) {
                        j14 = r11.f79822D;
                    } else if (z12) {
                        j14 = r11.f79823E;
                    } else if (zBooleanValue) {
                        j14 = r11.f79820B;
                    } else {
                        j14 = r11.f79821C;
                    }
                    objA4 = c6994qI.A();
                    if (objA4 == c0912a) {
                        i15 = 18;
                        g10 = g11;
                        objA4 = f.g(new A0(dVarC5, i15), g10);
                        c6994qI.t(objA4);
                    } else {
                        g10 = r16;
                        i15 = 18;
                    }
                    D1 d10 = (D1) objA4;
                    if (pVar2 == null && charSequence.length() == 0 && ((Boolean) d10.getValue()).booleanValue()) {
                        c6994qI.P(-1890614312);
                        x12 = x10;
                        z14 = z13;
                        h hVarC2 = i.c(1405547205, z14, new B0(dVarC5, j14, x12, pVar2), c6994qI);
                        c6994qI.Y(false);
                        hVar5 = hVarC2;
                    } else {
                        z14 = z13;
                        x12 = x10;
                        c6994qI.P(-1890217110);
                        c6994qI.Y(false);
                        hVar5 = null;
                    }
                    if (!z11) {
                        j15 = c6510u5.f79830L;
                    } else if (z12) {
                        j15 = r11.f79831M;
                    } else if (zBooleanValue) {
                        j15 = r11.f79828J;
                    } else {
                        j15 = r11.f79829K;
                    }
                    long j23 = j15;
                    objA5 = c6994qI.A();
                    if (objA5 == c0912a) {
                        objA5 = f.g(new p035bb.b(dVarC, 8), g10);
                        c6994qI.t(objA5);
                    }
                    D1 d11 = (D1) objA5;
                    if (pVar4 == null && ((Boolean) d11.getValue()).booleanValue()) {
                        c6994qI.P(-1889877907);
                        h hVarC3 = i.c(606594655, z14, new C0(dVarC, j23, x12, pVar4), c6994qI);
                        z15 = false;
                        c6994qI.Y(false);
                        hVar6 = hVarC3;
                    } else {
                        z15 = false;
                        c6994qI.P(-1889500886);
                        c6994qI.Y(false);
                        hVar6 = null;
                    }
                    c6994qI.P(-1888924534);
                    c6994qI.Y(z15);
                    if (!z11) {
                        j16 = r11.f79852r;
                    } else if (z12) {
                        j16 = r11.f79853s;
                    } else if (zBooleanValue) {
                        j16 = r11.f79850p;
                    } else {
                        j16 = r11.f79851q;
                    }
                    if (hVar2 == null) {
                        c6994qI.P(-1888749663);
                        c6994qI.Y(false);
                        hVar7 = null;
                    } else {
                        c6994qI.P(-1888749662);
                        h hVarC4 = i.c(-1736293487, z14, new A0(j16, hVar2), c6994qI);
                        c6994qI.Y(false);
                        hVar7 = hVarC4;
                    }
                    if (!z11) {
                        j17 = r11.f79856v;
                    } else if (z12) {
                        j17 = r11.w;
                    } else if (zBooleanValue) {
                        j17 = r11.f79854t;
                    } else {
                        j17 = r11.f79855u;
                    }
                    if (pVar3 == 0) {
                        c6994qI.P(-1888469888);
                        c6994qI.Y(false);
                        hVar8 = null;
                    } else {
                        c6994qI.P(-1888469887);
                        h hVarC5 = i.c(1334518521, z14, new E0(j17, pVar3), c6994qI);
                        c6994qI.Y(false);
                        hVar8 = hVarC5;
                    }
                    if (!z11) {
                        j18 = r11.f79826H;
                    } else if (z12) {
                        j18 = r11.f79827I;
                    } else if (zBooleanValue) {
                        j18 = r11.f79824F;
                    } else {
                        j18 = r11.f79825G;
                    }
                    if (hVar3 == 0) {
                        c6994qI.P(-1888176380);
                        z16 = false;
                        c6994qI.Y(false);
                        hVar9 = null;
                    } else {
                        z16 = false;
                        c6994qI.P(-1888176379);
                        h hVarC6 = i.c(837168720, z14, new D0(j18, x11, hVar3), c6994qI);
                        c6994qI.Y(false);
                        hVar9 = hVarC6;
                    }
                    i16 = a.f82519a[h3.ordinal()];
                    if (i16 != z14) {
                        c6994qI.P(-1887830698);
                        I5.c(pVar, hVarC, hVar5, hVar7, hVar8, hVar6, null, z10, bVar, new b(new t0(dVarC4, D1.class, "value", "getValue()Ljava/lang/Object;", 0)), i.c(-1729858187, true, new x0(hVar4), c6994qI), hVar9, t9, c6994qI, ((i21 >> 3) & 112) | 6 | ((i22 << 21) & 234881024) | ((i21 << 18) & 1879048192), ((i22 >> 6) & 7168) | 48);
                        c6994q = c6994qI;
                        c6994q.Y(false);
                        Unit unit = Unit.f62964a;
                    } else {
                        if (i16 == 2) {
                            throw J3.A.a(493292232, c6994qI, z16);
                        }
                        c6994qI.P(-1886778186);
                        objA6 = c6994qI.A();
                        if (objA6 == c0912a) {
                            objA6 = f.h(new U0.f(0L));
                            c6994qI.t(objA6);
                        }
                        interfaceC7000t0 = (InterfaceC7000t0) objA6;
                        h hVar10 = hVar7;
                        h hVarC7 = i.c(528115858, z14, new w0(interfaceC7000t0, bVar, t9, hVar4), c6994qI);
                        b bVar2 = new b(new u0(dVarC4, D1.class, "value", "getValue()Ljava/lang/Object;", 0));
                        h hVar11 = hVar8;
                        if ((i21 & 7168) == 2048) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        zO3 = z17 | c6994qI.O(dVarC4);
                        objA7 = c6994qI.A();
                        if (zO3 || objA7 == c0912a) {
                            objA7 = new p308oi.l() { // from class: x0.p0
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // p308oi.l
                                public final Object invoke(Object obj) {
                                    U0.f fVar = (U0.f) obj;
                                    float fFloatValue = ((Number) dVarC4.f6585h.getValue()).floatValue();
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.f21757a >> 32)) * fFloatValue;
                                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (fVar.f21757a & 4294967295L)) * fFloatValue;
                                    InterfaceC7000t0 interfaceC7000t1 = interfaceC7000t0;
                                    if (Float.intBitsToFloat((int) (((U0.f) interfaceC7000t1.getValue()).f21757a >> 32)) != fIntBitsToFloat || Float.intBitsToFloat((int) (((U0.f) interfaceC7000t1.getValue()).f21757a & 4294967295L)) != fIntBitsToFloat2) {
                                        interfaceC7000t1.setValue(new U0.f((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L)));
                                    }
                                    return Unit.f62964a;
                                }
                            };
                            c6994qI.t(objA7);
                        }
                        C6432j3.c(pVar, hVar5, hVarC, hVar10, hVar11, hVar6, null, z10, bVar, bVar2, (p308oi.l) objA7, hVarC7, hVar9, t9, c6994qI, ((i21 >> 3) & 112) | 6 | ((i22 << 21) & 234881024) | ((i21 << 18) & 1879048192), (57344 & (i22 >> 3)) | BR.showDescription);
                        c6994q = c6994qI;
                        c6994q.Y(false);
                        Unit unit2 = Unit.f62964a;
                    }
                } else if (i29 != 3) {
                    throw new n();
                }
            }
            f16 = 1.0f;
            c6994qI.Y(false);
            Float fValueOf7 = Float.valueOf(f16);
            c0E.e();
            c6994qI.P(2126293195);
            c6994qI.Y(false);
            dVarC = P0.c(c0E, fValueOf5, fValueOf7, eB2, t10, c6994qI, 196608);
            E eB5 = U2.b(a10, c6994qI);
            enumC6727c1 = (EnumC6727c0) c10.getValue();
            c6994qI.P(-12973394);
            if (iArr[enumC6727c1.ordinal()] == 1) {
                j11 = j21;
            } else {
                j11 = j22;
            }
            c6994qI.Y(false);
            cVarF = C2558y.f(j11);
            zO = c6994qI.O(cVarF);
            objA = c6994qI.A();
            c0912a = InterfaceC6988n.a.f86081a;
            if (zO) {
                objA = (S0) C1152a0.f5733a.invoke(cVarF);
                c6994qI.t(objA);
            } else {
                objA = (S0) C1152a0.f5733a.invoke(cVarF);
                c6994qI.t(objA);
            }
            S0 s12 = (S0) objA;
            enumC6727c2 = (EnumC6727c0) c1230b0.f6712b.getValue();
            c6994qI.P(-12973394);
            if (iArr[enumC6727c2.ordinal()] == 1) {
                j12 = j21;
            } else {
                j12 = j22;
            }
            c6994qI.Y(false);
            C2558y c2558y5 = new C2558y(j12);
            enumC6727c3 = (EnumC6727c0) c10.getValue();
            c6994qI.P(-12973394);
            if (iArr[enumC6727c3.ordinal()] == 1) {
                j13 = j21;
            } else {
                j13 = j22;
            }
            c6994qI.Y(false);
            C2558y c2558y6 = new C2558y(j13);
            c0E.e();
            c6994qI.P(1954111929);
            c6994qI.Y(false);
            dVarC2 = P0.c(c0E, c2558y5, c2558y6, eB5, s12, c6994qI, 196608);
            c6994qI.P(-464752477);
            c6994qI.Y(false);
            cVarF2 = C2558y.f(j10);
            zO2 = c6994qI.O(cVarF2);
            objA2 = c6994qI.A();
            if (zO2) {
                objA2 = (S0) C1152a0.f5733a.invoke(cVarF2);
                c6994qI.t(objA2);
            } else {
                objA2 = (S0) C1152a0.f5733a.invoke(cVarF2);
                c6994qI.t(objA2);
            }
            S0 s13 = (S0) objA2;
            c6994qI.P(-464752477);
            c6994qI.Y(false);
            C2558y c2558y7 = new C2558y(j10);
            c6994qI.P(-464752477);
            c6994qI.Y(false);
            C2558y c2558y8 = new C2558y(j10);
            c0E.e();
            c6994qI.P(1190923886);
            c6994qI.Y(false);
            dVarC3 = P0.c(c0E, c2558y7, c2558y8, eB5, s13, c6994qI, 196608);
            objA3 = c6994qI.A();
            if (objA3 == c0912a) {
                objA3 = new F0();
                c6994qI.t(objA3);
            }
            f15 = (F0) objA3;
            if (hVar == null) {
                c6994qI.P(-1891724857);
                c6994qI.Y(false);
                x10 = x13;
                x11 = x14;
                z13 = true;
                hVarC = null;
            } else {
                c6994qI.P(-1891724856);
                x10 = x13;
                z13 = true;
                x11 = x14;
                hVarC = i.c(-1076580032, true, new z0(x10, x11, dVarC4, dVarC3, z18, dVarC2, hVar, f15), c6994qI);
                c6994qI.Y(false);
            }
            if (!z11) {
                j14 = r11.f79822D;
            } else if (z12) {
                j14 = r11.f79823E;
            } else if (zBooleanValue) {
                j14 = r11.f79820B;
            } else {
                j14 = r11.f79821C;
            }
            objA4 = c6994qI.A();
            if (objA4 == c0912a) {
                i15 = 18;
                g10 = g11;
                objA4 = f.g(new A0(dVarC5, i15), g10);
                c6994qI.t(objA4);
            } else {
                g10 = r16;
                i15 = 18;
            }
            D1 d12 = (D1) objA4;
            if (pVar2 == null) {
                z14 = z13;
                x12 = x10;
                c6994qI.P(-1890217110);
                c6994qI.Y(false);
                hVar5 = null;
            } else {
                z14 = z13;
                x12 = x10;
                c6994qI.P(-1890217110);
                c6994qI.Y(false);
                hVar5 = null;
            }
            if (!z11) {
                j15 = c6510u5.f79830L;
            } else if (z12) {
                j15 = r11.f79831M;
            } else if (zBooleanValue) {
                j15 = r11.f79828J;
            } else {
                j15 = r11.f79829K;
            }
            long j24 = j15;
            objA5 = c6994qI.A();
            if (objA5 == c0912a) {
                objA5 = f.g(new p035bb.b(dVarC, 8), g10);
                c6994qI.t(objA5);
            }
            D1 d13 = (D1) objA5;
            if (pVar4 == null) {
                z15 = false;
                c6994qI.P(-1889500886);
                c6994qI.Y(false);
                hVar6 = null;
            } else {
                z15 = false;
                c6994qI.P(-1889500886);
                c6994qI.Y(false);
                hVar6 = null;
            }
            c6994qI.P(-1888924534);
            c6994qI.Y(z15);
            if (!z11) {
                j16 = r11.f79852r;
            } else if (z12) {
                j16 = r11.f79853s;
            } else if (zBooleanValue) {
                j16 = r11.f79850p;
            } else {
                j16 = r11.f79851q;
            }
            if (hVar2 == null) {
                c6994qI.P(-1888749663);
                c6994qI.Y(false);
                hVar7 = null;
            } else {
                c6994qI.P(-1888749662);
                h hVarC8 = i.c(-1736293487, z14, new A0(j16, hVar2), c6994qI);
                c6994qI.Y(false);
                hVar7 = hVarC8;
            }
            if (!z11) {
                j17 = r11.f79856v;
            } else if (z12) {
                j17 = r11.w;
            } else if (zBooleanValue) {
                j17 = r11.f79854t;
            } else {
                j17 = r11.f79855u;
            }
            if (pVar3 == 0) {
                c6994qI.P(-1888469888);
                c6994qI.Y(false);
                hVar8 = null;
            } else {
                c6994qI.P(-1888469887);
                h hVarC9 = i.c(1334518521, z14, new E0(j17, pVar3), c6994qI);
                c6994qI.Y(false);
                hVar8 = hVarC9;
            }
            if (!z11) {
                j18 = r11.f79826H;
            } else if (z12) {
                j18 = r11.f79827I;
            } else if (zBooleanValue) {
                j18 = r11.f79824F;
            } else {
                j18 = r11.f79825G;
            }
            if (hVar3 == 0) {
                c6994qI.P(-1888176380);
                z16 = false;
                c6994qI.Y(false);
                hVar9 = null;
            } else {
                z16 = false;
                c6994qI.P(-1888176379);
                h hVarC10 = i.c(837168720, z14, new D0(j18, x11, hVar3), c6994qI);
                c6994qI.Y(false);
                hVar9 = hVarC10;
            }
            i16 = a.f82519a[h3.ordinal()];
            if (i16 != z14) {
                c6994qI.P(-1887830698);
                I5.c(pVar, hVarC, hVar5, hVar7, hVar8, hVar6, null, z10, bVar, new b(new t0(dVarC4, D1.class, "value", "getValue()Ljava/lang/Object;", 0)), i.c(-1729858187, true, new x0(hVar4), c6994qI), hVar9, t9, c6994qI, ((i21 >> 3) & 112) | 6 | ((i22 << 21) & 234881024) | ((i21 << 18) & 1879048192), ((i22 >> 6) & 7168) | 48);
                c6994q = c6994qI;
                c6994q.Y(false);
                Unit unit3 = Unit.f62964a;
            } else {
                if (i16 == 2) {
                    throw J3.A.a(493292232, c6994qI, z16);
                }
                c6994qI.P(-1886778186);
                objA6 = c6994qI.A();
                if (objA6 == c0912a) {
                    objA6 = f.h(new U0.f(0L));
                    c6994qI.t(objA6);
                }
                interfaceC7000t0 = (InterfaceC7000t0) objA6;
                h hVar12 = hVar7;
                h hVarC11 = i.c(528115858, z14, new w0(interfaceC7000t0, bVar, t9, hVar4), c6994qI);
                b bVar3 = new b(new u0(dVarC4, D1.class, "value", "getValue()Ljava/lang/Object;", 0));
                h hVar13 = hVar8;
                if ((i21 & 7168) == 2048) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                zO3 = z17 | c6994qI.O(dVarC4);
                objA7 = c6994qI.A();
                if (zO3) {
                    objA7 = new p308oi.l() { // from class: x0.p0
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            U0.f fVar = (U0.f) obj;
                            float fFloatValue = ((Number) dVarC4.f6585h.getValue()).floatValue();
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.f21757a >> 32)) * fFloatValue;
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (fVar.f21757a & 4294967295L)) * fFloatValue;
                            InterfaceC7000t0 interfaceC7000t1 = interfaceC7000t0;
                            if (Float.intBitsToFloat((int) (((U0.f) interfaceC7000t1.getValue()).f21757a >> 32)) != fIntBitsToFloat || Float.intBitsToFloat((int) (((U0.f) interfaceC7000t1.getValue()).f21757a & 4294967295L)) != fIntBitsToFloat2) {
                                interfaceC7000t1.setValue(new U0.f((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L)));
                            }
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(objA7);
                } else {
                    objA7 = new p308oi.l() { // from class: x0.p0
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            U0.f fVar = (U0.f) obj;
                            float fFloatValue = ((Number) dVarC4.f6585h.getValue()).floatValue();
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.f21757a >> 32)) * fFloatValue;
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (fVar.f21757a & 4294967295L)) * fFloatValue;
                            InterfaceC7000t0 interfaceC7000t1 = interfaceC7000t0;
                            if (Float.intBitsToFloat((int) (((U0.f) interfaceC7000t1.getValue()).f21757a >> 32)) != fIntBitsToFloat || Float.intBitsToFloat((int) (((U0.f) interfaceC7000t1.getValue()).f21757a & 4294967295L)) != fIntBitsToFloat2) {
                                interfaceC7000t1.setValue(new U0.f((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L)));
                            }
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(objA7);
                }
                C6432j3.c(pVar, hVar5, hVarC, hVar12, hVar13, hVar6, null, z10, bVar, bVar3, (p308oi.l) objA7, hVarC11, hVar9, t9, c6994qI, ((i21 >> 3) & 112) | 6 | ((i22 << 21) & 234881024) | ((i21 << 18) & 1879048192), (57344 & (i22 >> 3)) | BR.showDescription);
                c6994q = c6994qI;
                c6994q.Y(false);
                Unit unit4 = Unit.f62964a;
            }
        } else {
            c6994q = c6994qI;
            c6994q.I();
        }
        p506z0.S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: x0.q0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    int iM2 = o.m(i11);
                    C6510u5 c6510u6 = c6510u5;
                    h hVar14 = hVar4;
                    G0.a(h3, charSequence, pVar, bVar, hVar, pVar2, hVar2, pVar3, pVar4, hVar3, z10, z11, z12, kVar, t9, c6510u6, hVar14, (InterfaceC6988n) obj, iM, iM2);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(long j10, X x10, p<? super InterfaceC6988n, ? super Integer, Unit> pVar, InterfaceC6988n interfaceC6988n, final int i10) {
        final p<? super InterfaceC6988n, ? super Integer, Unit> pVar2;
        final X x11;
        final long j11;
        C6994q c6994qI = interfaceC6988n.i(396611577);
        int i11 = (c6994qI.f(j10) ? 4 : 2) | i10 | (c6994qI.O(x10) ? 32 : 16);
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(pVar) ? 256 : 128;
        }
        if (c6994qI.s(i11 & 1, (i11 & BR.forceLyricsButtonEnabled) != 146)) {
            Qd.b.d(j10, x10, pVar, c6994qI, i11 & 1022);
            j11 = j10;
            x11 = x10;
            pVar2 = pVar;
        } else {
            pVar2 = pVar;
            x11 = x10;
            j11 = j10;
            c6994qI.I();
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: x0.r0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    X x12 = x11;
                    p pVar3 = pVar2;
                    G0.b(j11, x12, pVar3, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(final long j10, final p<? super InterfaceC6988n, ? super Integer, Unit> pVar, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(590397809);
        int i11 = (c6994qI.f(j10) ? 4 : 2) | i10 | (c6994qI.C(pVar) ? 32 : 16);
        if (c6994qI.s(i11 & 1, (i11 & 19) != 18)) {
            F.a(C6519w0.f79895a.b(new C2558y(j10)), pVar, c6994qI, (i11 & 112) | 8);
        } else {
            c6994qI.I();
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(j10, pVar, i10) { // from class: x0.s0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ long f82701a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ p f82702b;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    G0.c(this.f82701a, this.f82702b, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final O0.i d(O0.i iVar, boolean z10, String str) {
        return z10 ? p447w1.v.b(iVar, false, new p079db.h(str, 1)) : iVar;
    }

    public static final O0.c.b e(J5.b bVar) {
        if (bVar != null) {
            return bVar.f78314b;
        }
        throw new IllegalArgumentException("Unknown position: " + bVar);
    }

    public static final O0.c.b f(J5 j10) {
        if (j10 instanceof J5.a) {
            return ((J5.a) j10).f78312a;
        }
        if (j10 instanceof J5.b) {
            return ((J5.b) j10).f78313a;
        }
        throw new IllegalArgumentException("Unknown position: " + j10);
    }

    public static final float g(InterfaceC6988n interfaceC6988n) {
        long j10 = ((n6) interfaceC6988n.y(o6.f79570a)).l.f86332b.f86422c;
        long j11 = T.l;
        if (!O1.p.d(j10)) {
            j10 = j11;
        }
        return ((O1.c) interfaceC6988n.y(C5675o0.f67966h)).K(j10) / 2;
    }

    public static final float h(InterfaceC6988n interfaceC6988n) {
        float f10 = ((O1.f) interfaceC6988n.y(W1.f78710c)).f14397a;
        if (Float.isNaN(f10)) {
            f10 = 0;
        }
        float f11 = (f10 - N.f84309d) / 2;
        float f12 = 0;
        return f11 < f12 ? f12 : f11;
    }
}
