package p920w0;

import ai.C8537n;
import com.google.android.exoplayer2.C16311C;
import p192J0.C2434b;
import p438V0.C7017y;
import p963y0.C25255k;
import p963y0.C25256l;
import p963y0.EnumC25257m;
import p984z0.C25519E1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24173q0 {

    /* JADX INFO: renamed from: a */
    public static final C25519E1 f81449a = new C25519E1(new C24166p0());

    /* JADX INFO: renamed from: b */
    public static final C25519E1 f81450b = new C25519E1(new C2434b(5));

    /* JADX INFO: renamed from: w0.q0$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f81451a;

        static {
            int[] iArr = new int[EnumC25257m.values().length];
            try {
                iArr[EnumC25257m.Background.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC25257m.Error.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC25257m.ErrorContainer.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC25257m.InverseOnSurface.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC25257m.InversePrimary.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC25257m.InverseSurface.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC25257m.OnBackground.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC25257m.OnError.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumC25257m.OnErrorContainer.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumC25257m.OnPrimary.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[EnumC25257m.OnPrimaryContainer.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[EnumC25257m.OnSecondary.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[EnumC25257m.OnSecondaryContainer.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[EnumC25257m.OnSurface.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[EnumC25257m.OnSurfaceVariant.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[EnumC25257m.SurfaceTint.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[EnumC25257m.OnTertiary.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[EnumC25257m.OnTertiaryContainer.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[EnumC25257m.Outline.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[EnumC25257m.OutlineVariant.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[EnumC25257m.Primary.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[EnumC25257m.PrimaryContainer.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[EnumC25257m.Scrim.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[EnumC25257m.Secondary.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[EnumC25257m.SecondaryContainer.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[EnumC25257m.Surface.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[EnumC25257m.SurfaceVariant.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[EnumC25257m.SurfaceBright.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[EnumC25257m.SurfaceContainer.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[EnumC25257m.SurfaceContainerHigh.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[EnumC25257m.SurfaceContainerHighest.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[EnumC25257m.SurfaceContainerLow.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[EnumC25257m.SurfaceContainerLowest.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[EnumC25257m.SurfaceDim.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[EnumC25257m.Tertiary.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr[EnumC25257m.TertiaryContainer.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr[EnumC25257m.PrimaryFixed.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr[EnumC25257m.PrimaryFixedDim.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr[EnumC25257m.OnPrimaryFixed.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr[EnumC25257m.OnPrimaryFixedVariant.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr[EnumC25257m.SecondaryFixed.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr[EnumC25257m.SecondaryFixedDim.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr[EnumC25257m.OnSecondaryFixed.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr[EnumC25257m.OnSecondaryFixedVariant.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr[EnumC25257m.TertiaryFixed.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                iArr[EnumC25257m.TertiaryFixedDim.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                iArr[EnumC25257m.OnTertiaryFixed.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                iArr[EnumC25257m.OnTertiaryFixedVariant.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            f81451a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final long m30422a(C24158o0 c24158o0, long j10) {
        if (C7017y.m9470c(j10, c24158o0.f81318a)) {
            return c24158o0.f81320b;
        }
        if (C7017y.m9470c(j10, c24158o0.f81328f)) {
            return c24158o0.f81330g;
        }
        if (C7017y.m9470c(j10, c24158o0.f81336j)) {
            return c24158o0.f81338k;
        }
        if (C7017y.m9470c(j10, c24158o0.f81343n)) {
            return c24158o0.f81344o;
        }
        if (C7017y.m9470c(j10, c24158o0.f81352w)) {
            return c24158o0.f81353x;
        }
        if (C7017y.m9470c(j10, c24158o0.f81322c)) {
            return c24158o0.f81324d;
        }
        if (C7017y.m9470c(j10, c24158o0.f81332h)) {
            return c24158o0.f81334i;
        }
        if (C7017y.m9470c(j10, c24158o0.f81340l)) {
            return c24158o0.f81342m;
        }
        if (C7017y.m9470c(j10, c24158o0.f81354y)) {
            return c24158o0.f81355z;
        }
        if (C7017y.m9470c(j10, c24158o0.f81350u)) {
            return c24158o0.f81351v;
        }
        boolean zM9470c = C7017y.m9470c(j10, c24158o0.f81345p);
        long j11 = c24158o0.f81346q;
        if (zM9470c) {
            return j11;
        }
        if (C7017y.m9470c(j10, c24158o0.f81347r)) {
            return c24158o0.f81348s;
        }
        if (C7017y.m9470c(j10, c24158o0.f81295D) || C7017y.m9470c(j10, c24158o0.f81297F) || C7017y.m9470c(j10, c24158o0.f81298G) || C7017y.m9470c(j10, c24158o0.f81299H) || C7017y.m9470c(j10, c24158o0.f81300I) || C7017y.m9470c(j10, c24158o0.f81301J) || C7017y.m9470c(j10, c24158o0.f81296E)) {
            return j11;
        }
        boolean zM9470c2 = C7017y.m9470c(j10, c24158o0.f81302K);
        long j12 = c24158o0.f81304M;
        if (zM9470c2 || C7017y.m9470c(j10, c24158o0.f81303L)) {
            return j12;
        }
        boolean zM9470c3 = C7017y.m9470c(j10, c24158o0.f81306O);
        long j13 = c24158o0.f81308Q;
        if (zM9470c3 || C7017y.m9470c(j10, c24158o0.f81307P)) {
            return j13;
        }
        boolean zM9470c4 = C7017y.m9470c(j10, c24158o0.f81310S);
        long j14 = c24158o0.f81312U;
        if (zM9470c4 || C7017y.m9470c(j10, c24158o0.f81311T)) {
            return j14;
        }
        int i10 = C7017y.f23613j;
        return C7017y.f23612i;
    }

    /* JADX INFO: renamed from: b */
    public static final long m30423b(long j10, InterfaceC25604n interfaceC25604n) {
        interfaceC25604n.mo31810P(89374938);
        long jM30422a = m30422a((C24158o0) interfaceC25604n.mo31835y(f81449a), j10);
        if (jM30422a == 16) {
            jM30422a = ((C7017y) interfaceC25604n.mo31835y(C24215w0.f81714a)).f23614a;
        }
        interfaceC25604n.mo31804J();
        return jM30422a;
    }

    /* JADX INFO: renamed from: c */
    public static C24158o0 m30424c(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, int i10) {
        return new C24158o0(j10, (i10 & 2) != 0 ? C25255k.f86455i : j11, (i10 & 4) != 0 ? C25255k.f86471y : j12, (i10 & 8) != 0 ? C25255k.f86456j : j13, C25255k.f86451e, j14, (i10 & 64) != 0 ? C25255k.f86459m : j15, (i10 & 128) != 0 ? C25255k.f86432C : j16, (i10 & 256) != 0 ? C25255k.f86460n : j17, j18, (i10 & 1024) != 0 ? C25255k.f86465s : j19, (i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? C25255k.f86444O : j20, (i10 & 4096) != 0 ? C25255k.f86466t : j21, (i10 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0 ? C25255k.f86447a : j22, j23, C25255k.f86435F, (i10 & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? C25255k.f86463q : j24, C25255k.f86443N, C25255k.f86464r, j10, C25255k.f86452f, C25255k.f86450d, C25255k.f86448b, C25255k.f86453g, C25255k.f86449c, C25255k.f86454h, C25255k.f86469w, C25255k.f86470x, C25255k.f86431B, C25255k.f86436G, C25255k.f86442M, C25255k.f86437H, C25255k.f86438I, C25255k.f86439J, C25255k.f86440K, C25255k.f86441L, C25255k.f86472z, C25255k.f86430A, C25255k.f86457k, C25255k.f86458l, C25255k.f86433D, C25255k.f86434E, C25255k.f86461o, C25255k.f86462p, C25255k.f86445P, C25255k.f86446Q, C25255k.f86467u, C25255k.f86468v);
    }

    /* JADX INFO: renamed from: d */
    public static final long m30425d(C24158o0 c24158o0, EnumC25257m enumC25257m) {
        switch (a.f81451a[enumC25257m.ordinal()]) {
            case 1:
                return c24158o0.f81343n;
            case 2:
                return c24158o0.f81352w;
            case 3:
                return c24158o0.f81354y;
            case 4:
                return c24158o0.f81351v;
            case 5:
                return c24158o0.f81326e;
            case 6:
                return c24158o0.f81350u;
            case 7:
                return c24158o0.f81344o;
            case 8:
                return c24158o0.f81353x;
            case 9:
                return c24158o0.f81355z;
            case 10:
                return c24158o0.f81320b;
            case 11:
                return c24158o0.f81324d;
            case 12:
                return c24158o0.f81330g;
            case 13:
                return c24158o0.f81334i;
            case 14:
                return c24158o0.f81346q;
            case 15:
                return c24158o0.f81348s;
            case 16:
                return c24158o0.f81349t;
            case 17:
                return c24158o0.f81338k;
            case 18:
                return c24158o0.f81342m;
            case 19:
                return c24158o0.f81292A;
            case 20:
                return c24158o0.f81293B;
            case 21:
                return c24158o0.f81318a;
            case 22:
                return c24158o0.f81322c;
            case 23:
                return c24158o0.f81294C;
            case 24:
                return c24158o0.f81328f;
            case 25:
                return c24158o0.f81332h;
            case 26:
                return c24158o0.f81345p;
            case 27:
                return c24158o0.f81347r;
            case 28:
                return c24158o0.f81295D;
            case 29:
                return c24158o0.f81297F;
            case 30:
                return c24158o0.f81298G;
            case 31:
                return c24158o0.f81299H;
            case 32:
                return c24158o0.f81300I;
            case 33:
                return c24158o0.f81301J;
            case 34:
                return c24158o0.f81296E;
            case 35:
                return c24158o0.f81336j;
            case 36:
                return c24158o0.f81340l;
            case 37:
                return c24158o0.f81302K;
            case 38:
                return c24158o0.f81303L;
            case 39:
                return c24158o0.f81304M;
            case 40:
                return c24158o0.f81305N;
            case 41:
                return c24158o0.f81306O;
            case 42:
                return c24158o0.f81307P;
            case 43:
                return c24158o0.f81308Q;
            case 44:
                return c24158o0.f81309R;
            case 45:
                return c24158o0.f81310S;
            case 46:
                return c24158o0.f81311T;
            case 47:
                return c24158o0.f81312U;
            case 48:
                return c24158o0.f81313V;
            default:
                throw new C8537n();
        }
    }

    /* JADX INFO: renamed from: e */
    public static final long m30426e(EnumC25257m enumC25257m, InterfaceC25604n interfaceC25604n) {
        return m30425d((C24158o0) interfaceC25604n.mo31835y(f81449a), enumC25257m);
    }

    /* JADX INFO: renamed from: f */
    public static C24158o0 m30427f(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, int i10) {
        long j25 = (i10 & 1) != 0 ? C25256l.f86519z : j10;
        return new C24158o0(j25, (i10 & 2) != 0 ? C25256l.f86503j : j11, (i10 & 4) != 0 ? C25256l.f86473A : j12, (i10 & 8) != 0 ? C25256l.f86504k : j13, C25256l.f86498e, (i10 & 32) != 0 ? C25256l.f86477E : j14, (i10 & 64) != 0 ? C25256l.f86507n : j15, (i10 & 128) != 0 ? C25256l.f86478F : j16, (i10 & 256) != 0 ? C25256l.f86508o : j17, (i10 & 512) != 0 ? C25256l.f86490R : j18, (i10 & 1024) != 0 ? C25256l.f86513t : j19, (i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? C25256l.f86491S : j20, (i10 & 4096) != 0 ? C25256l.f86514u : j21, (i10 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0 ? C25256l.f86494a : j22, (i10 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0 ? C25256l.f86500g : j23, C25256l.f86481I, (i10 & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? C25256l.f86511r : j24, C25256l.f86489Q, C25256l.f86512s, j25, C25256l.f86499f, C25256l.f86497d, C25256l.f86495b, C25256l.f86501h, C25256l.f86496c, C25256l.f86502i, C25256l.f86517x, C25256l.f86518y, C25256l.f86476D, C25256l.f86482J, C25256l.f86488P, C25256l.f86483K, C25256l.f86484L, C25256l.f86485M, C25256l.f86486N, C25256l.f86487O, C25256l.f86474B, C25256l.f86475C, C25256l.f86505l, C25256l.f86506m, C25256l.f86479G, C25256l.f86480H, C25256l.f86509p, C25256l.f86510q, C25256l.f86492T, C25256l.f86493U, C25256l.f86515v, C25256l.f86516w);
    }
}
