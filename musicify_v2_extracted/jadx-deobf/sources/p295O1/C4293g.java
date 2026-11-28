package p295O1;

import ni.InterfaceC20884b;

/* JADX INFO: renamed from: O1.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C4293g {

    /* JADX INFO: renamed from: a */
    public final long f14581a;

    /* JADX INFO: renamed from: a */
    public static String m6474a(long j10) {
        if (j10 == 9205357640488583168L) {
            return "DpOffset.Unspecified";
        }
        return "(" + ((Object) C4292f.m6473g(Float.intBitsToFloat((int) (j10 >> 32)))) + ", " + ((Object) C4292f.m6473g(Float.intBitsToFloat((int) (j10 & 4294967295L)))) + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C4293g) {
            return this.f14581a == ((C4293g) obj).f14581a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f14581a);
    }

    public final String toString() {
        return m6474a(this.f14581a);
    }
}
