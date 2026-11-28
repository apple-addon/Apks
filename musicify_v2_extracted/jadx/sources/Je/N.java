package Je;

import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N extends P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9344a;

    public N(long j10) {
        this.f9344a = j10;
    }

    @Override // Je.P
    public final int a() {
        return ((this.f9344a >= 0 ? 0 : 32) >> 5) & 7;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        P p8 = (P) obj;
        if (a() != p8.a()) {
            return a() - p8.a();
        }
        long jAbs = Math.abs(this.f9344a);
        long jAbs2 = Math.abs(((N) p8).f9344a);
        if (jAbs < jAbs2) {
            return -1;
        }
        return jAbs > jAbs2 ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && N.class == obj.getClass() && this.f9344a == ((N) obj).f9344a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(a()), Long.valueOf(this.f9344a)});
    }

    public final String toString() {
        return Long.toString(this.f9344a);
    }
}
