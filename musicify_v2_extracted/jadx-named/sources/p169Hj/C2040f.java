package p169Hj;

import kotlin.jvm.internal.C19981l;
import ni.InterfaceC20884b;

/* JADX INFO: renamed from: Hj.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC20884b
public final class C2040f implements Comparable {
    /* JADX INFO: renamed from: a */
    public static long m3388a(long j10) {
        long jM3387a = C2039e.m3387a();
        EnumC2037c unit = EnumC2037c.NANOSECONDS;
        C19981l.m26525g(unit, "unit");
        return (1 | (j10 - 1)) == Long.MAX_VALUE ? C2035a.m3381v(C2038d.m3385d(j10)) : C2038d.m3386e(jM3387a, j10, unit);
    }
}
