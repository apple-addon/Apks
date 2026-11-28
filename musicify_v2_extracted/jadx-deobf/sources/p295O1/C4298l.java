package p295O1;

import ni.InterfaceC20884b;

/* JADX INFO: renamed from: O1.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C4298l {

    /* JADX INFO: renamed from: a */
    public final long f14589a;

    /* JADX INFO: renamed from: a */
    public static boolean m6490a(long j10, Object obj) {
        return (obj instanceof C4298l) && j10 == ((C4298l) obj).f14589a;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m6491b(long j10, long j11) {
        return j10 == j11;
    }

    /* JADX INFO: renamed from: c */
    public static String m6492c(long j10) {
        return ((int) (j10 >> 32)) + " x " + ((int) (j10 & 4294967295L));
    }

    public final boolean equals(Object obj) {
        return m6490a(this.f14589a, obj);
    }

    public final int hashCode() {
        return Long.hashCode(this.f14589a);
    }

    public final String toString() {
        return m6492c(this.f14589a);
    }
}
