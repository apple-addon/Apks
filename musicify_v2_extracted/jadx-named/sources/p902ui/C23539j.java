package p902ui;

import kotlin.jvm.internal.C19981l;
import p150H.C1787a;
import p204Jc.C2859a;

/* JADX INFO: renamed from: ui.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C23539j extends C2859a {
    /* JADX INFO: renamed from: f */
    public static double m29858f(double d10, double d11, double d12) {
        if (d11 <= d12) {
            if (d10 < d11) {
                return d11;
            }
            return d10 > d12 ? d12 : d10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d12 + " is less than minimum " + d11 + '.');
    }

    /* JADX INFO: renamed from: g */
    public static float m29859g(float f10, float f11, float f12) {
        if (f11 <= f12) {
            if (f10 < f11) {
                return f11;
            }
            return f10 > f12 ? f12 : f10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f12 + " is less than minimum " + f11 + '.');
    }

    /* JADX INFO: renamed from: h */
    public static int m29860h(int i10, int i11, int i12) {
        if (i11 <= i12) {
            if (i10 < i11) {
                return i11;
            }
            return i10 > i12 ? i12 : i10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i12 + " is less than minimum " + i11 + '.');
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    public static int m29861i(int i10, C23535f range) {
        C19981l.m26525g(range, "range");
        if (range instanceof InterfaceC23531b) {
            return ((Number) m29863k(Integer.valueOf(i10), (InterfaceC23531b) range)).intValue();
        }
        if (range.isEmpty()) {
            throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + '.');
        }
        int i11 = range.f78732a;
        if (i10 < Integer.valueOf(i11).intValue()) {
            return Integer.valueOf(i11).intValue();
        }
        int i12 = range.f78733b;
        return i10 > Integer.valueOf(i12).intValue() ? Integer.valueOf(i12).intValue() : i10;
    }

    /* JADX INFO: renamed from: j */
    public static long m29862j(long j10, long j11, long j12) {
        if (j11 <= j12) {
            if (j10 < j11) {
                return j11;
            }
            return j10 > j12 ? j12 : j10;
        }
        StringBuilder sbM3021g = C1787a.m3021g(j12, "Cannot coerce value to an empty range: maximum ", " is less than minimum ");
        sbM3021g.append(j11);
        sbM3021g.append('.');
        throw new IllegalArgumentException(sbM3021g.toString());
    }

    /* JADX INFO: renamed from: k */
    public static <T extends Comparable<? super T>> T m29863k(T t9, InterfaceC23531b<T> range) {
        C19981l.m26525g(range, "range");
        if (range.isEmpty()) {
            throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + '.');
        }
        if (!range.mo29854d(t9, range.mo29855e()) || range.mo29854d(range.mo29855e(), t9)) {
            return (!range.mo29854d(range.mo29856f(), t9) || range.mo29854d(t9, range.mo29856f())) ? t9 : range.mo29856f();
        }
        return range.mo29855e();
    }

    /* JADX INFO: renamed from: l */
    public static Comparable m29864l(Integer num, Integer num2, Integer num3) {
        if (num2 == null || num3 == null) {
            if (num2 != null && num.compareTo(num2) < 0) {
                return num2;
            }
            if (num3 != null && num.compareTo(num3) > 0) {
                return num3;
            }
        } else {
            if (num2.compareTo(num3) > 0) {
                throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + num3 + " is less than minimum " + num2 + '.');
            }
            if (num.compareTo(num2) < 0) {
                return num2;
            }
            if (num.compareTo(num3) > 0) {
                return num3;
            }
        }
        return num;
    }

    /* JADX INFO: renamed from: m */
    public static C23533d m29865m(int i10, C23535f c23535f) {
        C19981l.m26525g(c23535f, "<this>");
        boolean z10 = i10 > 0;
        Integer numValueOf = Integer.valueOf(i10);
        if (z10) {
            if (c23535f.f78734c <= 0) {
                i10 = -i10;
            }
            return new C23533d(c23535f.f78732a, c23535f.f78733b, i10);
        }
        throw new IllegalArgumentException("Step must be positive, was: " + numValueOf + '.');
    }

    /* JADX INFO: renamed from: n */
    public static C23535f m29866n(int i10, int i11) {
        if (i11 > Integer.MIN_VALUE) {
            return new C23535f(i10, i11 - 1, 1);
        }
        C23535f c23535f = C23535f.f78739d;
        return C23535f.f78739d;
    }

    /* JADX INFO: renamed from: o */
    public static C23538i m29867o(long j10) {
        return j10 <= Long.MIN_VALUE ? C23538i.f78747d : new C23538i(0, j10 - 1);
    }
}
