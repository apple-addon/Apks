package S;

import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.InterfaceC5472u;

/* JADX INFO: renamed from: S.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2063g extends O0.i.c implements p291o1.B {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public float f18766L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f18767M;

    @Override // p291o1.B
    public final int h(p291o1.L l, InterfaceC5472u interfaceC5472u, int i10) {
        return i10 != Integer.MAX_VALUE ? Math.round(i10 * this.f18766L) : interfaceC5472u.v(i10);
    }

    @Override // p291o1.B
    public final int k(p291o1.L l, InterfaceC5472u interfaceC5472u, int i10) {
        return i10 != Integer.MAX_VALUE ? Math.round(i10 / this.f18766L) : interfaceC5472u.o(i10);
    }

    @Override // p291o1.B
    public final int n(p291o1.L l, InterfaceC5472u interfaceC5472u, int i10) {
        return i10 != Integer.MAX_VALUE ? Math.round(i10 / this.f18766L) : interfaceC5472u.f(i10);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00bf  */
    @Override // p291o1.B
    public final InterfaceC5436b0 o(InterfaceC5440d0 interfaceC5440d0, p252m1.Z z10, long j10) {
        long jR2;
        if (this.f18767M) {
            jR2 = r2(j10, true);
            if (O1.l.b(jR2, 0L)) {
                jR2 = s2(j10, true);
                if (O1.l.b(jR2, 0L)) {
                    jR2 = t2(j10, true);
                    if (O1.l.b(jR2, 0L)) {
                        jR2 = u2(j10, true);
                        if (O1.l.b(jR2, 0L)) {
                            jR2 = r2(j10, false);
                            if (O1.l.b(jR2, 0L)) {
                                jR2 = s2(j10, false);
                                if (O1.l.b(jR2, 0L)) {
                                    jR2 = t2(j10, false);
                                    if (O1.l.b(jR2, 0L)) {
                                        jR2 = u2(j10, false);
                                        if (O1.l.b(jR2, 0L)) {
                                            jR2 = 0;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            jR2 = s2(j10, true);
            if (O1.l.b(jR2, 0L)) {
                jR2 = r2(j10, true);
                if (O1.l.b(jR2, 0L)) {
                    jR2 = u2(j10, true);
                    if (O1.l.b(jR2, 0L)) {
                        jR2 = t2(j10, true);
                        if (O1.l.b(jR2, 0L)) {
                            jR2 = s2(j10, false);
                            if (O1.l.b(jR2, 0L)) {
                                jR2 = r2(j10, false);
                                if (O1.l.b(jR2, 0L)) {
                                    jR2 = u2(j10, false);
                                    if (O1.l.b(jR2, 0L)) {
                                        jR2 = t2(j10, false);
                                        if (O1.l.b(jR2, 0L)) {
                                            jR2 = 0;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (!O1.l.b(jR2, 0L)) {
            int i10 = (int) (jR2 >> 32);
            int i11 = (int) (4294967295L & jR2);
            if (!((i10 >= 0) & (i11 >= 0))) {
                O1.i.a("width and height must be >= 0");
            }
            j10 = O1.b.h(i10, i10, i11, i11);
        }
        p252m1.y0 y0VarZ = z10.z(j10);
        return interfaceC5440d0.G0(y0VarZ.f65019a, y0VarZ.f65020b, p042bi.y.f36259a, new Ck.k0(y0VarZ, 1));
    }

    public final long r2(long j10, boolean z10) {
        int iRound;
        int iG = O1.a.g(j10);
        if (iG == Integer.MAX_VALUE || (iRound = Math.round(iG * this.f18766L)) <= 0) {
            return 0L;
        }
        if (!z10 || J0.d(iRound, iG, j10)) {
            return (((long) iRound) << 32) | (((long) iG) & 4294967295L);
        }
        return 0L;
    }

    @Override // p291o1.B
    public final int s(p291o1.L l, InterfaceC5472u interfaceC5472u, int i10) {
        return i10 != Integer.MAX_VALUE ? Math.round(i10 * this.f18766L) : interfaceC5472u.x(i10);
    }

    public final long s2(long j10, boolean z10) {
        int iRound;
        int iH = O1.a.h(j10);
        if (iH == Integer.MAX_VALUE || (iRound = Math.round(iH / this.f18766L)) <= 0) {
            return 0L;
        }
        if (!z10 || J0.d(iH, iRound, j10)) {
            return (((long) iH) << 32) | (((long) iRound) & 4294967295L);
        }
        return 0L;
    }

    public final long t2(long j10, boolean z10) {
        int i10 = O1.a.i(j10);
        int iRound = Math.round(i10 * this.f18766L);
        if (iRound <= 0) {
            return 0L;
        }
        if (!z10 || J0.d(iRound, i10, j10)) {
            return (((long) iRound) << 32) | (((long) i10) & 4294967295L);
        }
        return 0L;
    }

    public final long u2(long j10, boolean z10) {
        int iJ = O1.a.j(j10);
        int iRound = Math.round(iJ / this.f18766L);
        if (iRound <= 0) {
            return 0L;
        }
        if (!z10 || J0.d(iJ, iRound, j10)) {
            return (((long) iJ) << 32) | (((long) iRound) & 4294967295L);
        }
        return 0L;
    }
}
