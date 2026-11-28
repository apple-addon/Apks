package V0;

import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static c0 f23196a;

    public static final O0.i a(O0.i iVar, p308oi.l<? super M, Unit> lVar) {
        return iVar.d1(new C2552s(lVar));
    }

    public static O0.i b(O0.i iVar, float f10, float f11, float f12, float f13, f0 f0Var, int i10) {
        float f14 = (i10 & 1) != 0 ? 1.0f : f10;
        float f15 = (i10 & 2) != 0 ? 1.0f : f11;
        float f16 = (i10 & 4) != 0 ? 1.0f : f12;
        float f17 = (i10 & 32) != 0 ? 0.0f : f13;
        long j10 = l0.f23288b;
        f0 f0Var2 = (i10 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? a0.f23213a : f0Var;
        long j11 = N.f23197a;
        return iVar.d1(new K(f14, f15, f16, f17, 0.0f, j10, f0Var2, false, j11, j11, 0, 3));
    }

    public static O0.i c(O0.i iVar, float f10, float f11, float f12, float f13, f0 f0Var, boolean z10, int i10) {
        float f14 = (i10 & 1) != 0 ? 1.0f : f10;
        float f15 = (i10 & 2) != 0 ? 1.0f : f11;
        float f16 = (i10 & 4) != 0 ? 1.0f : f12;
        float f17 = (i10 & 256) != 0 ? 0.0f : f13;
        long j10 = l0.f23288b;
        f0 f0Var2 = (i10 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? a0.f23213a : f0Var;
        boolean z11 = (i10 & 4096) != 0 ? false : z10;
        long j11 = N.f23197a;
        return iVar.d1(new K(f14, f15, f16, 0.0f, f17, j10, f0Var2, z11, j11, j11, (65536 & i10) == 0 ? 1 : 0, (i10 & 131072) != 0 ? 3 : 8));
    }
}
