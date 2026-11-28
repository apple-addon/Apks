package Pj;

import com.google.android.exoplayer2.util.Log;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k {
    public static c a(int i10, int i11, a aVar) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        if ((i11 & 2) != 0) {
            aVar = a.SUSPEND;
        }
        if (i10 == -2) {
            if (aVar != a.SUSPEND) {
                return new q(1, aVar);
            }
            h.f15541p.getClass();
            return new c(h.a.f15543b);
        }
        if (i10 == -1) {
            if (aVar == a.SUSPEND) {
                return new q(1, a.DROP_OLDEST);
            }
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if (i10 == 0) {
            return aVar == a.SUSPEND ? new c(0) : new q(1, aVar);
        }
        if (i10 != Integer.MAX_VALUE) {
            return aVar == a.SUSPEND ? new c(i10) : new q(i10, aVar);
        }
        return new c(Log.LOG_LEVEL_OFF);
    }
}
