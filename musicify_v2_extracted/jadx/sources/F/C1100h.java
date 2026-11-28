package F;

import J3.C1366x;

/* JADX INFO: renamed from: F.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class C1100h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3635a;

    public static long a(int i10, int i11) {
        return (((long) i11) & 4294967295L) | (((long) i10) << 32);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1100h) {
            return this.f3635a == ((C1100h) obj).f3635a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f3635a);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("(");
        long j10 = this.f3635a;
        sb2.append((int) (j10 >> 32));
        sb2.append(", ");
        return C1366x.d(sb2, (int) (j10 & 4294967295L), ')');
    }
}
