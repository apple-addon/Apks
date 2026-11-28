package Qj;

import com.google.android.exoplayer2.util.Log;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Uj.y f16186a = new Uj.y("NO_VALUE");

    public static final o0 a(int i10, int i11, Pj.a aVar) {
        if (i10 < 0) {
            throw new IllegalArgumentException(F9.c.a(i10, "replay cannot be negative, but was ").toString());
        }
        if (i11 < 0) {
            throw new IllegalArgumentException(F9.c.a(i11, "extraBufferCapacity cannot be negative, but was ").toString());
        }
        if (i10 <= 0 && i11 <= 0 && aVar != Pj.a.SUSPEND) {
            throw new IllegalArgumentException(("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy " + aVar).toString());
        }
        int i12 = i11 + i10;
        if (i12 < 0) {
            i12 = Log.LOG_LEVEL_OFF;
        }
        return new o0(i10, i12, aVar);
    }

    public static /* synthetic */ o0 b(int i10, int i11, Pj.a aVar, int i12) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        if ((i12 & 4) != 0) {
            aVar = Pj.a.SUSPEND;
        }
        return a(i10, i11, aVar);
    }

    public static final void c(Object[] objArr, long j10, Object obj) {
        objArr[((int) j10) & (objArr.length - 1)] = obj;
    }

    public static final <T> InterfaceC1832g<T> d(n0<? extends T> n0Var, p108ei.e eVar, int i10, Pj.a aVar) {
        return ((i10 == 0 || i10 == -3) && aVar == Pj.a.SUSPEND) ? n0Var : new Rj.j(i10, aVar, n0Var, eVar);
    }
}
