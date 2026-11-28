package Hj;

import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p287ni.b
public final class f implements Comparable {
    public static long a(long j10) {
        long jA = e.a();
        c unit = c.NANOSECONDS;
        l.g(unit, "unit");
        return (1 | (j10 - 1)) == Long.MAX_VALUE ? a.v(d.d(j10)) : d.e(jA, j10, unit);
    }
}
