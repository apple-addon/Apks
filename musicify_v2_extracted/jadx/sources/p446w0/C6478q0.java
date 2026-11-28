package p446w0;

import J0.b;
import V0.C2558y;
import com.google.android.exoplayer2.C;
import p020ai.n;
import p486y0.C6891k;
import p486y0.C6892l;
import p486y0.EnumC6893m;
import p506z0.E1;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: w0.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6478q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final E1 f79637a = new E1(new C6471p0());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final E1 f79638b = new E1(new b(5));

    /* JADX INFO: renamed from: w0.q0$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f79639a;

        static {
            int[] iArr = new int[EnumC6893m.values().length];
            try {
                iArr[EnumC6893m.Background.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6893m.Error.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC6893m.ErrorContainer.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC6893m.InverseOnSurface.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC6893m.InversePrimary.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC6893m.InverseSurface.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC6893m.OnBackground.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC6893m.OnError.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumC6893m.OnErrorContainer.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumC6893m.OnPrimary.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[EnumC6893m.OnPrimaryContainer.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[EnumC6893m.OnSecondary.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[EnumC6893m.OnSecondaryContainer.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[EnumC6893m.OnSurface.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[EnumC6893m.OnSurfaceVariant.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[EnumC6893m.SurfaceTint.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[EnumC6893m.OnTertiary.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[EnumC6893m.OnTertiaryContainer.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[EnumC6893m.Outline.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[EnumC6893m.OutlineVariant.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[EnumC6893m.Primary.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[EnumC6893m.PrimaryContainer.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[EnumC6893m.Scrim.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[EnumC6893m.Secondary.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[EnumC6893m.SecondaryContainer.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[EnumC6893m.Surface.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[EnumC6893m.SurfaceVariant.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[EnumC6893m.SurfaceBright.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[EnumC6893m.SurfaceContainer.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[EnumC6893m.SurfaceContainerHigh.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[EnumC6893m.SurfaceContainerHighest.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[EnumC6893m.SurfaceContainerLow.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[EnumC6893m.SurfaceContainerLowest.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[EnumC6893m.SurfaceDim.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[EnumC6893m.Tertiary.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr[EnumC6893m.TertiaryContainer.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr[EnumC6893m.PrimaryFixed.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr[EnumC6893m.PrimaryFixedDim.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr[EnumC6893m.OnPrimaryFixed.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr[EnumC6893m.OnPrimaryFixedVariant.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr[EnumC6893m.SecondaryFixed.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr[EnumC6893m.SecondaryFixedDim.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr[EnumC6893m.OnSecondaryFixed.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr[EnumC6893m.OnSecondaryFixedVariant.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr[EnumC6893m.TertiaryFixed.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                iArr[EnumC6893m.TertiaryFixedDim.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                iArr[EnumC6893m.OnTertiaryFixed.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                iArr[EnumC6893m.OnTertiaryFixedVariant.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            f79639a = iArr;
        }
    }

    public static final long a(C6464o0 c6464o0, long j10) {
        if (C2558y.c(j10, c6464o0.f79511a)) {
            return c6464o0.f79513b;
        }
        if (C2558y.c(j10, c6464o0.f79521f)) {
            return c6464o0.f79523g;
        }
        if (C2558y.c(j10, c6464o0.f79529j)) {
            return c6464o0.f79531k;
        }
        if (C2558y.c(j10, c6464o0.f79535n)) {
            return c6464o0.f79536o;
        }
        if (C2558y.c(j10, c6464o0.w)) {
            return c6464o0.f79544x;
        }
        if (C2558y.c(j10, c6464o0.f79515c)) {
            return c6464o0.f79517d;
        }
        if (C2558y.c(j10, c6464o0.f79525h)) {
            return c6464o0.f79527i;
        }
        if (C2558y.c(j10, c6464o0.l)) {
            return c6464o0.f79534m;
        }
        if (C2558y.c(j10, c6464o0.f79545y)) {
            return c6464o0.f79546z;
        }
        if (C2558y.c(j10, c6464o0.f79542u)) {
            return c6464o0.f79543v;
        }
        boolean zC = C2558y.c(j10, c6464o0.f79537p);
        long j11 = c6464o0.f79538q;
        if (zC) {
            return j11;
        }
        if (C2558y.c(j10, c6464o0.f79539r)) {
            return c6464o0.f79540s;
        }
        if (C2558y.c(j10, c6464o0.f79488D) || C2558y.c(j10, c6464o0.f79490F) || C2558y.c(j10, c6464o0.f79491G) || C2558y.c(j10, c6464o0.f79492H) || C2558y.c(j10, c6464o0.f79493I) || C2558y.c(j10, c6464o0.f79494J) || C2558y.c(j10, c6464o0.f79489E)) {
            return j11;
        }
        boolean zC2 = C2558y.c(j10, c6464o0.f79495K);
        long j12 = c6464o0.f79497M;
        if (zC2 || C2558y.c(j10, c6464o0.f79496L)) {
            return j12;
        }
        boolean zC3 = C2558y.c(j10, c6464o0.f79499O);
        long j13 = c6464o0.f79501Q;
        if (zC3 || C2558y.c(j10, c6464o0.f79500P)) {
            return j13;
        }
        boolean zC4 = C2558y.c(j10, c6464o0.f79503S);
        long j14 = c6464o0.f79505U;
        if (zC4 || C2558y.c(j10, c6464o0.f79504T)) {
            return j14;
        }
        int i10 = C2558y.f23312j;
        return C2558y.f23311i;
    }

    public static final long b(long j10, InterfaceC6988n interfaceC6988n) {
        interfaceC6988n.P(89374938);
        long jA = a((C6464o0) interfaceC6988n.y(f79637a), j10);
        if (jA == 16) {
            jA = ((C2558y) interfaceC6988n.y(C6519w0.f79895a)).f23313a;
        }
        interfaceC6988n.J();
        return jA;
    }

    public static C6464o0 c(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, int i10) {
        return new C6464o0(j10, (i10 & 2) != 0 ? C6891k.f84581i : j11, (i10 & 4) != 0 ? C6891k.f84595y : j12, (i10 & 8) != 0 ? C6891k.f84582j : j13, C6891k.f84577e, j14, (i10 & 64) != 0 ? C6891k.f84584m : j15, (i10 & 128) != 0 ? C6891k.f84558C : j16, (i10 & 256) != 0 ? C6891k.f84585n : j17, j18, (i10 & 1024) != 0 ? C6891k.f84590s : j19, (i10 & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? C6891k.f84570O : j20, (i10 & 4096) != 0 ? C6891k.f84591t : j21, (i10 & C.ROLE_FLAG_EASY_TO_READ) != 0 ? C6891k.f84573a : j22, j23, C6891k.f84561F, (i10 & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? C6891k.f84588q : j24, C6891k.f84569N, C6891k.f84589r, j10, C6891k.f84578f, C6891k.f84576d, C6891k.f84574b, C6891k.f84579g, C6891k.f84575c, C6891k.f84580h, C6891k.w, C6891k.f84594x, C6891k.f84557B, C6891k.f84562G, C6891k.f84568M, C6891k.f84563H, C6891k.f84564I, C6891k.f84565J, C6891k.f84566K, C6891k.f84567L, C6891k.f84596z, C6891k.f84556A, C6891k.f84583k, C6891k.l, C6891k.f84559D, C6891k.f84560E, C6891k.f84586o, C6891k.f84587p, C6891k.f84571P, C6891k.f84572Q, C6891k.f84592u, C6891k.f84593v);
    }

    public static final long d(C6464o0 c6464o0, EnumC6893m enumC6893m) {
        switch (a.f79639a[enumC6893m.ordinal()]) {
            case 1:
                return c6464o0.f79535n;
            case 2:
                return c6464o0.w;
            case 3:
                return c6464o0.f79545y;
            case 4:
                return c6464o0.f79543v;
            case 5:
                return c6464o0.f79519e;
            case 6:
                return c6464o0.f79542u;
            case 7:
                return c6464o0.f79536o;
            case 8:
                return c6464o0.f79544x;
            case 9:
                return c6464o0.f79546z;
            case 10:
                return c6464o0.f79513b;
            case 11:
                return c6464o0.f79517d;
            case 12:
                return c6464o0.f79523g;
            case 13:
                return c6464o0.f79527i;
            case 14:
                return c6464o0.f79538q;
            case 15:
                return c6464o0.f79540s;
            case 16:
                return c6464o0.f79541t;
            case 17:
                return c6464o0.f79531k;
            case 18:
                return c6464o0.f79534m;
            case 19:
                return c6464o0.f79485A;
            case 20:
                return c6464o0.f79486B;
            case 21:
                return c6464o0.f79511a;
            case 22:
                return c6464o0.f79515c;
            case 23:
                return c6464o0.f79487C;
            case 24:
                return c6464o0.f79521f;
            case 25:
                return c6464o0.f79525h;
            case 26:
                return c6464o0.f79537p;
            case 27:
                return c6464o0.f79539r;
            case 28:
                return c6464o0.f79488D;
            case 29:
                return c6464o0.f79490F;
            case 30:
                return c6464o0.f79491G;
            case 31:
                return c6464o0.f79492H;
            case 32:
                return c6464o0.f79493I;
            case 33:
                return c6464o0.f79494J;
            case 34:
                return c6464o0.f79489E;
            case 35:
                return c6464o0.f79529j;
            case 36:
                return c6464o0.l;
            case 37:
                return c6464o0.f79495K;
            case 38:
                return c6464o0.f79496L;
            case 39:
                return c6464o0.f79497M;
            case 40:
                return c6464o0.f79498N;
            case 41:
                return c6464o0.f79499O;
            case 42:
                return c6464o0.f79500P;
            case 43:
                return c6464o0.f79501Q;
            case 44:
                return c6464o0.f79502R;
            case 45:
                return c6464o0.f79503S;
            case 46:
                return c6464o0.f79504T;
            case 47:
                return c6464o0.f79505U;
            case 48:
                return c6464o0.f79506V;
            default:
                throw new n();
        }
    }

    public static final long e(EnumC6893m enumC6893m, InterfaceC6988n interfaceC6988n) {
        return d((C6464o0) interfaceC6988n.y(f79637a), enumC6893m);
    }

    public static C6464o0 f(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, int i10) {
        long j25 = (i10 & 1) != 0 ? C6892l.f84641z : j10;
        return new C6464o0(j25, (i10 & 2) != 0 ? C6892l.f84627j : j11, (i10 & 4) != 0 ? C6892l.f84597A : j12, (i10 & 8) != 0 ? C6892l.f84628k : j13, C6892l.f84622e, (i10 & 32) != 0 ? C6892l.f84601E : j14, (i10 & 64) != 0 ? C6892l.f84630n : j15, (i10 & 128) != 0 ? C6892l.f84602F : j16, (i10 & 256) != 0 ? C6892l.f84631o : j17, (i10 & 512) != 0 ? C6892l.f84614R : j18, (i10 & 1024) != 0 ? C6892l.f84636t : j19, (i10 & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? C6892l.f84615S : j20, (i10 & 4096) != 0 ? C6892l.f84637u : j21, (i10 & C.ROLE_FLAG_EASY_TO_READ) != 0 ? C6892l.f84618a : j22, (i10 & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0 ? C6892l.f84624g : j23, C6892l.f84605I, (i10 & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? C6892l.f84634r : j24, C6892l.f84613Q, C6892l.f84635s, j25, C6892l.f84623f, C6892l.f84621d, C6892l.f84619b, C6892l.f84625h, C6892l.f84620c, C6892l.f84626i, C6892l.f84639x, C6892l.f84640y, C6892l.f84600D, C6892l.f84606J, C6892l.f84612P, C6892l.f84607K, C6892l.f84608L, C6892l.f84609M, C6892l.f84610N, C6892l.f84611O, C6892l.f84598B, C6892l.f84599C, C6892l.l, C6892l.f84629m, C6892l.f84603G, C6892l.f84604H, C6892l.f84632p, C6892l.f84633q, C6892l.f84616T, C6892l.f84617U, C6892l.f84638v, C6892l.w);
    }
}
