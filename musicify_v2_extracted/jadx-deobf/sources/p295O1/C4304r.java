package p295O1;

import ni.InterfaceC20884b;

/* JADX INFO: renamed from: O1.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C4304r {

    /* JADX INFO: renamed from: a */
    public final long f14595a;

    /* JADX INFO: renamed from: a */
    public static final boolean m6523a(long j10, long j11) {
        return j10 == j11;
    }

    /* JADX INFO: renamed from: b */
    public static String m6524b(long j10) {
        if (m6523a(j10, 0L)) {
            return "Unspecified";
        }
        if (m6523a(j10, 4294967296L)) {
            return "Sp";
        }
        return m6523a(j10, 8589934592L) ? "Em" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C4304r) {
            return this.f14595a == ((C4304r) obj).f14595a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f14595a);
    }

    public final String toString() {
        return m6524b(this.f14595a);
    }
}
