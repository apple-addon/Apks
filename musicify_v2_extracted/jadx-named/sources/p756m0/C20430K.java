package p756m0;

import ai.C8537n;
import p292Nj.C4130u0;
import p740l0.C20003D0;
import p740l0.C20085m1;
import p740l0.EnumC20094p1;
import p740l0.EnumC20100s0;
import p984z0.C25538M;
import p985z1.C25664W;

/* JADX INFO: renamed from: m0.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20430K {

    /* JADX INFO: renamed from: m0.K$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f66322a;

        static {
            int[] iArr = new int[EnumC20100s0.values().length];
            try {
                iArr[EnumC20100s0.Untransformed.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC20100s0.Deletion.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC20100s0.Replacement.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC20100s0.Insertion.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f66322a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final long m26932a(int i10, int i11, C20085m1 c20085m1) {
        EnumC20100s0 enumC20100s0;
        C20085m1.b bVar;
        if (i10 == -1) {
            return (((long) i11) << 32) | (4294967295L & ((long) (-1)));
        }
        boolean z10 = i10 > i11;
        C25538M c25538m = c20085m1.f64951d;
        C20003D0 c20003d0 = (c25538m == null || (bVar = (C20085m1.b) c25538m.getValue()) == null) ? null : bVar.f64955b;
        long jM26539a = c20003d0 != null ? c20003d0.m26539a(i10, false) : C4130u0.m6260d(i10, i10);
        long jM26629f = c20085m1.m26629f(jM26539a);
        if (C25664W.m31988d(jM26539a) && C25664W.m31988d(jM26629f)) {
            enumC20100s0 = EnumC20100s0.Untransformed;
        } else if (C25664W.m31988d(jM26539a) || C25664W.m31988d(jM26629f)) {
            enumC20100s0 = (!C25664W.m31988d(jM26539a) || C25664W.m31988d(jM26629f)) ? EnumC20100s0.Deletion : EnumC20100s0.Insertion;
        } else {
            enumC20100s0 = EnumC20100s0.Replacement;
        }
        int i12 = a.f66322a[enumC20100s0.ordinal()];
        if (i12 == 1) {
            return C20433b.m26934b(i10, z10 ? EnumC20094p1.Start : EnumC20094p1.End);
        }
        if (i12 == 2) {
            return (((long) i10) << 32) | (4294967295L & ((long) (-1)));
        }
        if (i12 == 3) {
            return z10 ? C20433b.m26934b((int) (jM26629f & 4294967295L), EnumC20094p1.Start) : C20433b.m26934b((int) (jM26629f >> 32), EnumC20094p1.End);
        }
        if (i12 != 4) {
            throw new C8537n();
        }
        if (z10) {
            return i10 == ((int) (jM26629f >> 32)) ? C20433b.m26934b(i10, EnumC20094p1.Start) : C20433b.m26934b((int) (jM26629f & 4294967295L), EnumC20094p1.End);
        }
        return i10 == ((int) (jM26629f & 4294967295L)) ? C20433b.m26934b(i10, EnumC20094p1.End) : C20433b.m26934b((int) (jM26629f >> 32), EnumC20094p1.Start);
    }
}
