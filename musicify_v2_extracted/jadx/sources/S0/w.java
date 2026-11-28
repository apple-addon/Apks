package S0;

import V0.N;
import V0.f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class w {
    public static O0.i a(O0.i iVar, float f10, f0 f0Var, boolean z10, long j10, int i10) {
        boolean z11;
        if ((i10 & 4) != 0) {
            z11 = O1.f.a(f10, (float) 0) > 0;
        } else {
            z11 = z10;
        }
        long j11 = N.f23197a;
        return (O1.f.a(f10, (float) 0) > 0 || z11) ? iVar.d1(new v(f10, f0Var, z11, j11, (i10 & 16) != 0 ? j11 : j10)) : iVar;
    }
}
