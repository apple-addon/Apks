package p438V0;

import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: V0.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6966L {

    /* JADX INFO: renamed from: a */
    public static C6985c0 f23496a;

    /* JADX INFO: renamed from: a */
    public static final InterfaceC4280i m9336a(InterfaceC4280i interfaceC4280i, InterfaceC21233l<? super InterfaceC6967M, Unit> interfaceC21233l) {
        return interfaceC4280i.mo6436d1(new C7011s(interfaceC21233l));
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC4280i m9337b(InterfaceC4280i interfaceC4280i, float f10, float f11, float f12, float f13, InterfaceC6991f0 interfaceC6991f0, int i10) {
        float f14 = (i10 & 1) != 0 ? 1.0f : f10;
        float f15 = (i10 & 2) != 0 ? 1.0f : f11;
        float f16 = (i10 & 4) != 0 ? 1.0f : f12;
        float f17 = (i10 & 32) != 0 ? 0.0f : f13;
        long j10 = C7003l0.f23589b;
        InterfaceC6991f0 interfaceC6991f1 = (i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? C6981a0.f23513a : interfaceC6991f0;
        long j11 = C6968N.f23497a;
        return interfaceC4280i.mo6436d1(new C6965K(f14, f15, f16, f17, 0.0f, j10, interfaceC6991f1, false, j11, j11, 0, 3));
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC4280i m9338c(InterfaceC4280i interfaceC4280i, float f10, float f11, float f12, float f13, InterfaceC6991f0 interfaceC6991f0, boolean z10, int i10) {
        float f14 = (i10 & 1) != 0 ? 1.0f : f10;
        float f15 = (i10 & 2) != 0 ? 1.0f : f11;
        float f16 = (i10 & 4) != 0 ? 1.0f : f12;
        float f17 = (i10 & 256) != 0 ? 0.0f : f13;
        long j10 = C7003l0.f23589b;
        InterfaceC6991f0 interfaceC6991f1 = (i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? C6981a0.f23513a : interfaceC6991f0;
        boolean z11 = (i10 & 4096) != 0 ? false : z10;
        long j11 = C6968N.f23497a;
        return interfaceC4280i.mo6436d1(new C6965K(f14, f15, f16, 0.0f, f17, j10, interfaceC6991f1, z11, j11, j11, (65536 & i10) == 0 ? 1 : 0, (i10 & 131072) != 0 ? 3 : 8));
    }
}
