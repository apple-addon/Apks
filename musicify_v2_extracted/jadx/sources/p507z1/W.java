package p507z1;

import J3.C1366x;
import Nj.C1727u0;
import p287ni.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@b
public final class W {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f86327b = C1727u0.d(0, 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f86328c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f86329a;

    public static final boolean a(long j10, long j11) {
        return (g(j10) <= g(j11)) & (f(j11) <= f(j10));
    }

    public static boolean b(long j10, Object obj) {
        return (obj instanceof W) && j10 == ((W) obj).f86329a;
    }

    public static final boolean c(long j10, long j11) {
        return j10 == j11;
    }

    public static final boolean d(long j10) {
        return ((int) (j10 >> 32)) == ((int) (j10 & 4294967295L));
    }

    public static final int e(long j10) {
        return f(j10) - g(j10);
    }

    public static final int f(long j10) {
        return Math.max((int) (j10 >> 32), (int) (j10 & 4294967295L));
    }

    public static final int g(long j10) {
        return Math.min((int) (j10 >> 32), (int) (j10 & 4294967295L));
    }

    public static final boolean h(long j10) {
        return ((int) (j10 >> 32)) > ((int) (j10 & 4294967295L));
    }

    public static String i(long j10) {
        StringBuilder sb2 = new StringBuilder("TextRange(");
        sb2.append((int) (j10 >> 32));
        sb2.append(", ");
        return C1366x.d(sb2, (int) (j10 & 4294967295L), ')');
    }

    public final boolean equals(Object obj) {
        return b(this.f86329a, obj);
    }

    public final int hashCode() {
        return Long.hashCode(this.f86329a);
    }

    public final String toString() {
        return i(this.f86329a);
    }
}
