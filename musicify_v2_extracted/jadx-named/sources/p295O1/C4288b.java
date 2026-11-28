package p295O1;

import p025B3.C0230b;
import p195J3.C2519q;

/* JADX INFO: renamed from: O1.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4288b {
    /* JADX INFO: renamed from: a */
    public static final long m6459a(int i10, int i11, int i12, int i13) {
        if (!((i12 >= 0) & (i11 >= i10) & (i13 >= i12) & (i10 >= 0))) {
            C4295i.m6479a("maxWidth must be >= than minWidth,\nmaxHeight must be >= than minHeight,\nminWidth and minHeight must be >= 0");
        }
        return m6466h(i10, i11, i12, i13);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ long m6460b(int i10, int i11, int i12) {
        if ((i12 & 2) != 0) {
            i10 = Integer.MAX_VALUE;
        }
        if ((i12 & 8) != 0) {
            i11 = Integer.MAX_VALUE;
        }
        return m6459a(0, i10, 0, i11);
    }

    /* JADX INFO: renamed from: c */
    public static final int m6461c(int i10) {
        if (i10 < 8191) {
            return 13;
        }
        if (i10 < 32767) {
            return 15;
        }
        if (i10 < 65535) {
            return 16;
        }
        return i10 < 262143 ? 18 : 255;
    }

    /* JADX INFO: renamed from: d */
    public static final long m6462d(long j10, long j11) {
        int i10 = (int) (j11 >> 32);
        int iM6455j = C4287a.m6455j(j10);
        int iM6453h = C4287a.m6453h(j10);
        if (i10 < iM6455j) {
            i10 = iM6455j;
        }
        if (i10 <= iM6453h) {
            iM6453h = i10;
        }
        int i11 = (int) (j11 & 4294967295L);
        int iM6454i = C4287a.m6454i(j10);
        int iM6452g = C4287a.m6452g(j10);
        if (i11 < iM6454i) {
            i11 = iM6454i;
        }
        if (i11 <= iM6452g) {
            iM6452g = i11;
        }
        return (((long) iM6453h) << 32) | (((long) iM6452g) & 4294967295L);
    }

    /* JADX INFO: renamed from: e */
    public static final long m6463e(long j10, long j11) {
        int iM6455j = C4287a.m6455j(j10);
        int iM6453h = C4287a.m6453h(j10);
        int iM6454i = C4287a.m6454i(j10);
        int iM6452g = C4287a.m6452g(j10);
        int iM6455j2 = C4287a.m6455j(j11);
        if (iM6455j2 < iM6455j) {
            iM6455j2 = iM6455j;
        }
        if (iM6455j2 > iM6453h) {
            iM6455j2 = iM6453h;
        }
        int iM6453h2 = C4287a.m6453h(j11);
        if (iM6453h2 >= iM6455j) {
            iM6455j = iM6453h2;
        }
        if (iM6455j <= iM6453h) {
            iM6453h = iM6455j;
        }
        int iM6454i2 = C4287a.m6454i(j11);
        if (iM6454i2 < iM6454i) {
            iM6454i2 = iM6454i;
        }
        if (iM6454i2 > iM6452g) {
            iM6454i2 = iM6452g;
        }
        int iM6452g2 = C4287a.m6452g(j11);
        if (iM6452g2 >= iM6454i) {
            iM6454i = iM6452g2;
        }
        if (iM6454i <= iM6452g) {
            iM6452g = iM6454i;
        }
        return m6459a(iM6455j2, iM6453h, iM6454i2, iM6452g);
    }

    /* JADX INFO: renamed from: f */
    public static final int m6464f(int i10, long j10) {
        int iM6454i = C4287a.m6454i(j10);
        int iM6452g = C4287a.m6452g(j10);
        if (i10 < iM6454i) {
            i10 = iM6454i;
        }
        return i10 > iM6452g ? iM6452g : i10;
    }

    /* JADX INFO: renamed from: g */
    public static final int m6465g(int i10, long j10) {
        int iM6455j = C4287a.m6455j(j10);
        int iM6453h = C4287a.m6453h(j10);
        if (i10 < iM6455j) {
            i10 = iM6455j;
        }
        return i10 > iM6453h ? iM6453h : i10;
    }

    /* JADX INFO: renamed from: h */
    public static final long m6466h(int i10, int i11, int i12, int i13) {
        int i14 = i13 == Integer.MAX_VALUE ? i12 : i13;
        int iM6461c = m6461c(i14);
        int i15 = i11 == Integer.MAX_VALUE ? i10 : i11;
        int iM6461c2 = m6461c(i15);
        if (iM6461c + iM6461c2 > 31) {
            m6469k(i15, i14);
        }
        int i16 = i11 + 1;
        int i17 = i13 + 1;
        int i18 = iM6461c2 - 13;
        return (((long) (i16 & (~(i16 >> 31)))) << 33) | ((long) ((i18 >> 1) + (i18 & 1))) | (((long) i10) << 2) | (((long) i12) << (iM6461c2 + 2)) | (((long) (i17 & (~(i17 >> 31)))) << (iM6461c2 + 33));
    }

    /* JADX INFO: renamed from: i */
    public static final long m6467i(int i10, int i11, long j10) {
        int iM6455j = C4287a.m6455j(j10) + i10;
        if (iM6455j < 0) {
            iM6455j = 0;
        }
        int iM6453h = C4287a.m6453h(j10);
        if (iM6453h != Integer.MAX_VALUE && (iM6453h = iM6453h + i10) < 0) {
            iM6453h = 0;
        }
        int iM6454i = C4287a.m6454i(j10) + i11;
        if (iM6454i < 0) {
            iM6454i = 0;
        }
        int iM6452g = C4287a.m6452g(j10);
        return m6459a(iM6455j, iM6453h, iM6454i, (iM6452g == Integer.MAX_VALUE || (iM6452g = iM6452g + i11) >= 0) ? iM6452g : 0);
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ long m6468j(int i10, int i11, long j10, int i12) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        return m6467i(i10, i11, j10);
    }

    /* JADX INFO: renamed from: k */
    public static final void m6469k(int i10, int i11) {
        throw new IllegalArgumentException(C0230b.m479a("Can't represent a width of ", i10, " and height of ", i11, " in Constraints"));
    }

    /* JADX INFO: renamed from: l */
    public static final Void m6470l(int i10) {
        throw new IllegalArgumentException(C2519q.m4021d(i10, "Can't represent a size of ", " in Constraints"));
    }
}
