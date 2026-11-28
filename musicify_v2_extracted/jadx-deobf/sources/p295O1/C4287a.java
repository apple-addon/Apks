package p295O1;

import ai.C8531h;
import com.google.android.exoplayer2.audio.WavUtil;
import com.google.android.exoplayer2.util.Log;
import ni.InterfaceC20884b;
import p150H.C1787a;

/* JADX INFO: renamed from: O1.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C4287a {

    /* JADX INFO: renamed from: a */
    public final long f14574a;

    /* JADX INFO: renamed from: O1.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static long m6457a(int i10, int i11, int i12, int i13) {
            int i14 = 262142;
            int iMin = Math.min(i12, 262142);
            int iMin2 = Log.LOG_LEVEL_OFF;
            int iMin3 = i13 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i13, 262142);
            int i15 = iMin3 == Integer.MAX_VALUE ? iMin : iMin3;
            if (i15 >= 8191) {
                if (i15 < 32767) {
                    i14 = WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE;
                } else if (i15 < 65535) {
                    i14 = 32766;
                } else {
                    if (i15 >= 262143) {
                        C4288b.m6470l(i15);
                        throw new C8531h();
                    }
                    i14 = 8190;
                }
            }
            if (i11 != Integer.MAX_VALUE) {
                iMin2 = Math.min(i14, i11);
            }
            return C4288b.m6459a(Math.min(i14, i10), iMin2, iMin, iMin3);
        }

        /* JADX INFO: renamed from: b */
        public static long m6458b(int i10, int i11, int i12, int i13) {
            int i14 = 262142;
            int iMin = Math.min(i10, 262142);
            int iMin2 = Log.LOG_LEVEL_OFF;
            int iMin3 = i11 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i11, 262142);
            int i15 = iMin3 == Integer.MAX_VALUE ? iMin : iMin3;
            if (i15 >= 8191) {
                if (i15 < 32767) {
                    i14 = WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE;
                } else if (i15 < 65535) {
                    i14 = 32766;
                } else {
                    if (i15 >= 262143) {
                        C4288b.m6470l(i15);
                        throw new C8531h();
                    }
                    i14 = 8190;
                }
            }
            if (i13 != Integer.MAX_VALUE) {
                iMin2 = Math.min(i14, i13);
            }
            return C4288b.m6459a(iMin, iMin3, Math.min(i14, i12), iMin2);
        }
    }

    public /* synthetic */ C4287a(long j10) {
        this.f14574a = j10;
    }

    /* JADX INFO: renamed from: a */
    public static long m6446a(long j10, int i10, int i11, int i12, int i13, int i14) {
        if ((i14 & 1) != 0) {
            i10 = m6455j(j10);
        }
        if ((i14 & 2) != 0) {
            i11 = m6453h(j10);
        }
        if ((i14 & 4) != 0) {
            i12 = m6454i(j10);
        }
        if ((i14 & 8) != 0) {
            i13 = m6452g(j10);
        }
        if (i11 < i10 || i13 < i12 || i10 < 0 || i12 < 0) {
            C4295i.m6479a("maxWidth must be >= than minWidth,\nmaxHeight must be >= than minHeight,\nminWidth and minHeight must be >= 0");
        }
        return C4288b.m6466h(i10, i11, i12, i13);
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m6447b(long j10, long j11) {
        return j10 == j11;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m6448c(long j10) {
        int i10 = (int) (3 & j10);
        int i11 = (((i10 & 2) >> 1) * 3) + ((i10 & 1) << 1);
        return (((int) (j10 >> (i11 + 46))) & ((1 << (18 - i11)) - 1)) != 0;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m6449d(long j10) {
        int i10 = (int) (3 & j10);
        return (((int) (j10 >> 33)) & ((1 << (((((i10 & 2) >> 1) * 3) + ((i10 & 1) << 1)) + 13)) - 1)) != 0;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m6450e(long j10) {
        int i10 = (int) (3 & j10);
        int i11 = (((i10 & 2) >> 1) * 3) + ((i10 & 1) << 1);
        int i12 = (1 << (18 - i11)) - 1;
        int i13 = ((int) (j10 >> (i11 + 15))) & i12;
        int i14 = ((int) (j10 >> (i11 + 46))) & i12;
        return i13 == (i14 == 0 ? Log.LOG_LEVEL_OFF : i14 - 1);
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m6451f(long j10) {
        int i10 = (int) (3 & j10);
        int i11 = (1 << (((((i10 & 2) >> 1) * 3) + ((i10 & 1) << 1)) + 13)) - 1;
        int i12 = ((int) (j10 >> 2)) & i11;
        int i13 = ((int) (j10 >> 33)) & i11;
        return i12 == (i13 == 0 ? Log.LOG_LEVEL_OFF : i13 - 1);
    }

    /* JADX INFO: renamed from: g */
    public static final int m6452g(long j10) {
        int i10 = (int) (3 & j10);
        int i11 = (((i10 & 2) >> 1) * 3) + ((i10 & 1) << 1);
        int i12 = ((int) (j10 >> (i11 + 46))) & ((1 << (18 - i11)) - 1);
        return i12 == 0 ? Log.LOG_LEVEL_OFF : i12 - 1;
    }

    /* JADX INFO: renamed from: h */
    public static final int m6453h(long j10) {
        int i10 = (int) (3 & j10);
        int i11 = ((int) (j10 >> 33)) & ((1 << (((((i10 & 2) >> 1) * 3) + ((i10 & 1) << 1)) + 13)) - 1);
        return i11 == 0 ? Log.LOG_LEVEL_OFF : i11 - 1;
    }

    /* JADX INFO: renamed from: i */
    public static final int m6454i(long j10) {
        int i10 = (int) (3 & j10);
        int i11 = (((i10 & 2) >> 1) * 3) + ((i10 & 1) << 1);
        return ((int) (j10 >> (i11 + 15))) & ((1 << (18 - i11)) - 1);
    }

    /* JADX INFO: renamed from: j */
    public static final int m6455j(long j10) {
        int i10 = (int) (3 & j10);
        return ((int) (j10 >> 2)) & ((1 << (((((i10 & 2) >> 1) * 3) + ((i10 & 1) << 1)) + 13)) - 1);
    }

    /* JADX INFO: renamed from: k */
    public static String m6456k(long j10) {
        int iM6453h = m6453h(j10);
        String strValueOf = iM6453h == Integer.MAX_VALUE ? "Infinity" : String.valueOf(iM6453h);
        int iM6452g = m6452g(j10);
        String strValueOf2 = iM6452g != Integer.MAX_VALUE ? String.valueOf(iM6452g) : "Infinity";
        StringBuilder sb2 = new StringBuilder("Constraints(minWidth = ");
        sb2.append(m6455j(j10));
        sb2.append(", maxWidth = ");
        sb2.append(strValueOf);
        sb2.append(", minHeight = ");
        sb2.append(m6454i(j10));
        sb2.append(", maxHeight = ");
        return C1787a.m3020f(sb2, strValueOf2, ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C4287a) {
            return this.f14574a == ((C4287a) obj).f14574a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f14574a);
    }

    public final String toString() {
        return m6456k(this.f14574a);
    }
}
