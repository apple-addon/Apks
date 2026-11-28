package p108F;

import ni.InterfaceC20884b;
import p195J3.C2533x;

/* JADX INFO: renamed from: F.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C1213h {

    /* JADX INFO: renamed from: a */
    public final long f3645a;

    /* JADX INFO: renamed from: a */
    public static long m2113a(int i10, int i11) {
        return (((long) i11) & 4294967295L) | (((long) i10) << 32);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1213h) {
            return this.f3645a == ((C1213h) obj).f3645a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f3645a);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("(");
        long j10 = this.f3645a;
        sb2.append((int) (j10 >> 32));
        sb2.append(", ");
        return C2533x.m4043d(sb2, (int) (j10 & 4294967295L), ')');
    }
}
