package p985z1;

import ni.InterfaceC20884b;
import p195J3.C2533x;
import p292Nj.C4130u0;

/* JADX INFO: renamed from: z1.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C25664W {

    /* JADX INFO: renamed from: b */
    public static final long f88245b = C4130u0.m6260d(0, 0);

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f88246c = 0;

    /* JADX INFO: renamed from: a */
    public final long f88247a;

    /* JADX INFO: renamed from: a */
    public static final boolean m31985a(long j10, long j11) {
        return (m31991g(j10) <= m31991g(j11)) & (m31990f(j11) <= m31990f(j10));
    }

    /* JADX INFO: renamed from: b */
    public static boolean m31986b(long j10, Object obj) {
        return (obj instanceof C25664W) && j10 == ((C25664W) obj).f88247a;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m31987c(long j10, long j11) {
        return j10 == j11;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m31988d(long j10) {
        return ((int) (j10 >> 32)) == ((int) (j10 & 4294967295L));
    }

    /* JADX INFO: renamed from: e */
    public static final int m31989e(long j10) {
        return m31990f(j10) - m31991g(j10);
    }

    /* JADX INFO: renamed from: f */
    public static final int m31990f(long j10) {
        return Math.max((int) (j10 >> 32), (int) (j10 & 4294967295L));
    }

    /* JADX INFO: renamed from: g */
    public static final int m31991g(long j10) {
        return Math.min((int) (j10 >> 32), (int) (j10 & 4294967295L));
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m31992h(long j10) {
        return ((int) (j10 >> 32)) > ((int) (j10 & 4294967295L));
    }

    /* JADX INFO: renamed from: i */
    public static String m31993i(long j10) {
        StringBuilder sb2 = new StringBuilder("TextRange(");
        sb2.append((int) (j10 >> 32));
        sb2.append(", ");
        return C2533x.m4043d(sb2, (int) (j10 & 4294967295L), ')');
    }

    public final boolean equals(Object obj) {
        return m31986b(this.f88247a, obj);
    }

    public final int hashCode() {
        return Long.hashCode(this.f88247a);
    }

    public final String toString() {
        return m31993i(this.f88247a);
    }
}
