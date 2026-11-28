package p251m0;

import Nj.C1727u0;
import p020ai.n;
import p233l0.D0;
import p233l0.EnumC5304s0;
import p233l0.m1;
import p233l0.p1;
import p506z0.M;
import p507z1.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K {

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f64674a;

        static {
            int[] iArr = new int[EnumC5304s0.values().length];
            try {
                iArr[EnumC5304s0.Untransformed.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC5304s0.Deletion.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC5304s0.Replacement.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC5304s0.Insertion.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f64674a = iArr;
        }
    }

    public static final long a(int i10, int i11, m1 m1Var) {
        EnumC5304s0 enumC5304s0;
        m1.b bVar;
        if (i10 == -1) {
            return (((long) i11) << 32) | (4294967295L & ((long) (-1)));
        }
        boolean z10 = i10 > i11;
        M m10 = m1Var.f63328d;
        D0 d10 = (m10 == null || (bVar = (m1.b) m10.getValue()) == null) ? null : bVar.f63332b;
        long jA = d10 != null ? d10.a(i10, false) : C1727u0.d(i10, i10);
        long jF = m1Var.f(jA);
        if (W.d(jA) && W.d(jF)) {
            enumC5304s0 = EnumC5304s0.Untransformed;
        } else if (W.d(jA) || W.d(jF)) {
            enumC5304s0 = (!W.d(jA) || W.d(jF)) ? EnumC5304s0.Deletion : EnumC5304s0.Insertion;
        } else {
            enumC5304s0 = EnumC5304s0.Replacement;
        }
        int i12 = a.f64674a[enumC5304s0.ordinal()];
        if (i12 == 1) {
            return C5422b.b(i10, z10 ? p1.Start : p1.End);
        }
        if (i12 == 2) {
            return (((long) i10) << 32) | (4294967295L & ((long) (-1)));
        }
        if (i12 == 3) {
            return z10 ? C5422b.b((int) (jF & 4294967295L), p1.Start) : C5422b.b((int) (jF >> 32), p1.End);
        }
        if (i12 != 4) {
            throw new n();
        }
        if (z10) {
            return i10 == ((int) (jF >> 32)) ? C5422b.b(i10, p1.Start) : C5422b.b((int) (jF & 4294967295L), p1.End);
        }
        return i10 == ((int) (jF & 4294967295L)) ? C5422b.b(i10, p1.End) : C5422b.b((int) (jF >> 32), p1.Start);
    }
}
