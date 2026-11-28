package p377S;

import bi.C10086y;
import p064Ck.C0699k0;
import p294O0.InterfaceC4280i;
import p295O1.C4287a;
import p295O1.C4288b;
import p295O1.C4295i;
import p295O1.C4298l;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p757m1.InterfaceC20547u;
import p786o1.AbstractC20970L;
import p786o1.InterfaceC20950B;

/* JADX INFO: renamed from: S.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5590g extends InterfaceC4280i.c implements InterfaceC20950B {

    /* JADX INFO: renamed from: L */
    public float f19007L;

    /* JADX INFO: renamed from: M */
    public boolean f19008M;

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: h */
    public final int mo3007h(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        return i10 != Integer.MAX_VALUE ? Math.round(i10 * this.f19007L) : interfaceC20547u.mo27068v(i10);
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: k */
    public final int mo3008k(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        return i10 != Integer.MAX_VALUE ? Math.round(i10 / this.f19007L) : interfaceC20547u.mo27067o(i10);
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: n */
    public final int mo3009n(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        return i10 != Integer.MAX_VALUE ? Math.round(i10 / this.f19007L) : interfaceC20547u.mo27066f(i10);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00bf  */
    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: o */
    public final InterfaceC20510b0 mo2988o(InterfaceC20514d0 interfaceC20514d0, InterfaceC20506Z interfaceC20506Z, long j10) {
        long jM8214r2;
        if (this.f19008M) {
            jM8214r2 = m8214r2(j10, true);
            if (C4298l.m6491b(jM8214r2, 0L)) {
                jM8214r2 = m8215s2(j10, true);
                if (C4298l.m6491b(jM8214r2, 0L)) {
                    jM8214r2 = m8216t2(j10, true);
                    if (C4298l.m6491b(jM8214r2, 0L)) {
                        jM8214r2 = m8217u2(j10, true);
                        if (C4298l.m6491b(jM8214r2, 0L)) {
                            jM8214r2 = m8214r2(j10, false);
                            if (C4298l.m6491b(jM8214r2, 0L)) {
                                jM8214r2 = m8215s2(j10, false);
                                if (C4298l.m6491b(jM8214r2, 0L)) {
                                    jM8214r2 = m8216t2(j10, false);
                                    if (C4298l.m6491b(jM8214r2, 0L)) {
                                        jM8214r2 = m8217u2(j10, false);
                                        if (C4298l.m6491b(jM8214r2, 0L)) {
                                            jM8214r2 = 0;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            jM8214r2 = m8215s2(j10, true);
            if (C4298l.m6491b(jM8214r2, 0L)) {
                jM8214r2 = m8214r2(j10, true);
                if (C4298l.m6491b(jM8214r2, 0L)) {
                    jM8214r2 = m8217u2(j10, true);
                    if (C4298l.m6491b(jM8214r2, 0L)) {
                        jM8214r2 = m8216t2(j10, true);
                        if (C4298l.m6491b(jM8214r2, 0L)) {
                            jM8214r2 = m8215s2(j10, false);
                            if (C4298l.m6491b(jM8214r2, 0L)) {
                                jM8214r2 = m8214r2(j10, false);
                                if (C4298l.m6491b(jM8214r2, 0L)) {
                                    jM8214r2 = m8217u2(j10, false);
                                    if (C4298l.m6491b(jM8214r2, 0L)) {
                                        jM8214r2 = m8216t2(j10, false);
                                        if (C4298l.m6491b(jM8214r2, 0L)) {
                                            jM8214r2 = 0;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (!C4298l.m6491b(jM8214r2, 0L)) {
            int i10 = (int) (jM8214r2 >> 32);
            int i11 = (int) (4294967295L & jM8214r2);
            if (!((i10 >= 0) & (i11 >= 0))) {
                C4295i.m6479a("width and height must be >= 0");
            }
            j10 = C4288b.m6466h(i10, i10, i11, i11);
        }
        AbstractC20556y0 abstractC20556y0Mo27057z = interfaceC20506Z.mo27057z(j10);
        return interfaceC20514d0.mo9770G0(abstractC20556y0Mo27057z.f66670a, abstractC20556y0Mo27057z.f66671b, C10086y.f36820a, new C0699k0(abstractC20556y0Mo27057z, 1));
    }

    /* JADX INFO: renamed from: r2 */
    public final long m8214r2(long j10, boolean z10) {
        int iRound;
        int iM6452g = C4287a.m6452g(j10);
        if (iM6452g == Integer.MAX_VALUE || (iRound = Math.round(iM6452g * this.f19007L)) <= 0) {
            return 0L;
        }
        if (!z10 || C5540J0.m8139d(iRound, iM6452g, j10)) {
            return (((long) iRound) << 32) | (((long) iM6452g) & 4294967295L);
        }
        return 0L;
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: s */
    public final int mo3010s(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        return i10 != Integer.MAX_VALUE ? Math.round(i10 * this.f19007L) : interfaceC20547u.mo27069x(i10);
    }

    /* JADX INFO: renamed from: s2 */
    public final long m8215s2(long j10, boolean z10) {
        int iRound;
        int iM6453h = C4287a.m6453h(j10);
        if (iM6453h == Integer.MAX_VALUE || (iRound = Math.round(iM6453h / this.f19007L)) <= 0) {
            return 0L;
        }
        if (!z10 || C5540J0.m8139d(iM6453h, iRound, j10)) {
            return (((long) iM6453h) << 32) | (((long) iRound) & 4294967295L);
        }
        return 0L;
    }

    /* JADX INFO: renamed from: t2 */
    public final long m8216t2(long j10, boolean z10) {
        int iM6454i = C4287a.m6454i(j10);
        int iRound = Math.round(iM6454i * this.f19007L);
        if (iRound <= 0) {
            return 0L;
        }
        if (!z10 || C5540J0.m8139d(iRound, iM6454i, j10)) {
            return (((long) iRound) << 32) | (((long) iM6454i) & 4294967295L);
        }
        return 0L;
    }

    /* JADX INFO: renamed from: u2 */
    public final long m8217u2(long j10, boolean z10) {
        int iM6455j = C4287a.m6455j(j10);
        int iRound = Math.round(iM6455j / this.f19007L);
        if (iRound <= 0) {
            return 0L;
        }
        if (!z10 || C5540J0.m8139d(iM6455j, iRound, j10)) {
            return (((long) iM6455j) << 32) | (((long) iRound) & 4294967295L);
        }
        return 0L;
    }
}
