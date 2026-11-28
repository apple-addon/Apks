package p195j3;

import F9.g;
import F9.h;
import Gj.C1149a;
import Hj.a;
import Hj.c;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f60010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f60011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f60012c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f60013d;

    public F() {
        int i10 = a.f6551d;
        c cVar = c.SECONDS;
        long jU = C1149a.u(45, cVar);
        long jU2 = C1149a.u(5, cVar);
        long jU3 = C1149a.u(5, cVar);
        g gVar = D.f60007a;
        this.f60010a = jU;
        this.f60011b = jU2;
        this.f60012c = jU3;
        this.f60013d = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof F) {
            F f10 = (F) obj;
            long j10 = f10.f60010a;
            int i10 = a.f6551d;
            if (this.f60010a == j10 && this.f60011b == f10.f60011b && this.f60012c == f10.f60012c && l.c(this.f60013d, f10.f60013d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = a.f6551d;
        return this.f60013d.hashCode() + h.b(h.b(Long.hashCode(this.f60010a) * 31, 31, this.f60011b), 31, this.f60012c);
    }

    public final String toString() {
        return "TimeoutOptions(initialTimeout=" + ((Object) a.u(this.f60010a)) + ", additionalTime=" + ((Object) a.u(this.f60011b)) + ", idleTimeout=" + ((Object) a.u(this.f60012c)) + ", timeSource=" + this.f60013d + ')';
    }
}
