package p378S0;

import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p438V0.C6968N;
import p438V0.InterfaceC6991f0;

/* JADX INFO: renamed from: S0.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5673w {
    /* JADX INFO: renamed from: a */
    public static InterfaceC4280i m8268a(InterfaceC4280i interfaceC4280i, float f10, InterfaceC6991f0 interfaceC6991f0, boolean z10, long j10, int i10) {
        boolean z11;
        if ((i10 & 4) != 0) {
            z11 = C4292f.m6471a(f10, (float) 0) > 0;
        } else {
            z11 = z10;
        }
        long j11 = C6968N.f23497a;
        return (C4292f.m6471a(f10, (float) 0) > 0 || z11) ? interfaceC4280i.mo6436d1(new C5672v(f10, interfaceC6991f0, z11, j11, (i10 & 16) != 0 ? j11 : j10)) : interfaceC4280i;
    }
}
