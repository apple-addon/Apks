package p169Hj;

import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import kotlin.jvm.internal.C19981l;
import ni.InterfaceC20884b;
import p149Gj.C1708A;
import p149Gj.C1710a;
import p149Gj.C1715f;
import p902ui.C23539j;

/* JADX INFO: renamed from: Hj.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC20884b
public final class C2035a implements Comparable<C2035a> {

    /* JADX INFO: renamed from: b */
    public static final long f6613b;

    /* JADX INFO: renamed from: c */
    public static final long f6614c;

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f6615d = 0;

    /* JADX INFO: renamed from: a */
    public final long f6616a;

    static {
        int i10 = C2036b.f6617a;
        f6613b = C1710a.m2895i(4611686018427387903L);
        f6614c = C1710a.m2895i(-4611686018427387903L);
    }

    /* JADX INFO: renamed from: a */
    public static final long m3370a(long j10, long j11) {
        long j12 = 1000000;
        long j13 = j11 / j12;
        long j14 = j10 + j13;
        if (-4611686018426L > j14 || j14 >= 4611686018427L) {
            return C1710a.m2895i(C23539j.m29862j(j14, -4611686018427387903L, 4611686018427387903L));
        }
        return C1710a.m2897k((j14 * j12) + (j11 - (j13 * j12)));
    }

    /* JADX INFO: renamed from: e */
    public static final void m3371e(StringBuilder sb2, int i10, int i11, int i12, String str, boolean z10) {
        sb2.append(i10);
        if (i11 != 0) {
            sb2.append('.');
            String strM2863T = C1708A.m2863T(String.valueOf(i11), i12, '0');
            int i13 = -1;
            int length = strM2863T.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i14 = length - 1;
                    if (strM2863T.charAt(length) != '0') {
                        i13 = length;
                        break;
                    } else if (i14 < 0) {
                        break;
                    } else {
                        length = i14;
                    }
                }
            }
            int i15 = i13 + 1;
            if (z10 || i15 >= 3) {
                sb2.append((CharSequence) strM2863T, 0, ((i13 + 3) / 3) * 3);
            } else {
                sb2.append((CharSequence) strM2863T, 0, i15);
            }
        }
        sb2.append(str);
    }

    /* JADX INFO: renamed from: g */
    public static int m3372g(long j10, long j11) {
        long j12 = j10 ^ j11;
        if (j12 < 0 || (((int) j12) & 1) == 0) {
            return C19981l.m26527i(j10, j11);
        }
        int i10 = (((int) j10) & 1) - (((int) j11) & 1);
        return j10 < 0 ? -i10 : i10;
    }

    /* JADX INFO: renamed from: n */
    public static final long m3373n(long j10) {
        return ((((int) j10) & 1) != 1 || m3377r(j10)) ? m3379t(j10, EnumC2037c.MILLISECONDS) : j10 >> 1;
    }

    /* JADX INFO: renamed from: o */
    public static final int m3374o(long j10) {
        if (m3377r(j10)) {
            return 0;
        }
        return (int) (m3379t(j10, EnumC2037c.MINUTES) % ((long) 60));
    }

    /* JADX INFO: renamed from: p */
    public static final int m3375p(long j10) {
        if (m3377r(j10)) {
            return 0;
        }
        return (((int) j10) & 1) == 1 ? (int) (((j10 >> 1) % ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE)) * ((long) 1000000)) : (int) ((j10 >> 1) % ((long) 1000000000));
    }

    /* JADX INFO: renamed from: q */
    public static final int m3376q(long j10) {
        if (m3377r(j10)) {
            return 0;
        }
        return (int) (m3379t(j10, EnumC2037c.SECONDS) % ((long) 60));
    }

    /* JADX INFO: renamed from: r */
    public static final boolean m3377r(long j10) {
        return j10 == f6613b || j10 == f6614c;
    }

    /* JADX INFO: renamed from: s */
    public static final long m3378s(long j10, long j11) {
        if (m3377r(j10)) {
            if (!m3377r(j11) || (j11 ^ j10) >= 0) {
                return j10;
            }
            throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
        }
        if (m3377r(j11)) {
            return j11;
        }
        int i10 = ((int) j10) & 1;
        if (i10 != (((int) j11) & 1)) {
            return i10 == 1 ? m3370a(j10 >> 1, j11 >> 1) : m3370a(j11 >> 1, j10 >> 1);
        }
        long j12 = (j10 >> 1) + (j11 >> 1);
        if (i10 == 0) {
            return (-4611686018426999999L > j12 || j12 >= 4611686018427000000L) ? C1710a.m2895i(j12 / ((long) 1000000)) : C1710a.m2897k(j12);
        }
        return C1710a.m2896j(j12);
    }

    /* JADX INFO: renamed from: t */
    public static final long m3379t(long j10, EnumC2037c unit) {
        C19981l.m26525g(unit, "unit");
        if (j10 == f6613b) {
            return Long.MAX_VALUE;
        }
        if (j10 == f6614c) {
            return Long.MIN_VALUE;
        }
        return C1715f.m2921g(j10 >> 1, (((int) j10) & 1) == 0 ? EnumC2037c.NANOSECONDS : EnumC2037c.MILLISECONDS, unit);
    }

    /* JADX INFO: renamed from: u */
    public static String m3380u(long j10) {
        if (j10 == 0) {
            return "0s";
        }
        if (j10 == f6613b) {
            return "Infinity";
        }
        if (j10 == f6614c) {
            return "-Infinity";
        }
        int i10 = 0;
        boolean z10 = j10 < 0;
        StringBuilder sb2 = new StringBuilder();
        if (z10) {
            sb2.append('-');
        }
        if (j10 < 0) {
            j10 = m3381v(j10);
        }
        long jM3379t = m3379t(j10, EnumC2037c.DAYS);
        int iM3379t = m3377r(j10) ? 0 : (int) (m3379t(j10, EnumC2037c.HOURS) % ((long) 24));
        int iM3374o = m3374o(j10);
        int iM3376q = m3376q(j10);
        int iM3375p = m3375p(j10);
        boolean z11 = jM3379t != 0;
        boolean z12 = iM3379t != 0;
        boolean z13 = iM3374o != 0;
        boolean z14 = (iM3376q == 0 && iM3375p == 0) ? false : true;
        if (z11) {
            sb2.append(jM3379t);
            sb2.append('d');
            i10 = 1;
        }
        if (z12 || (z11 && (z13 || z14))) {
            int i11 = i10 + 1;
            if (i10 > 0) {
                sb2.append(' ');
            }
            sb2.append(iM3379t);
            sb2.append('h');
            i10 = i11;
        }
        if (z13 || (z14 && (z12 || z11))) {
            int i12 = i10 + 1;
            if (i10 > 0) {
                sb2.append(' ');
            }
            sb2.append(iM3374o);
            sb2.append('m');
            i10 = i12;
        }
        if (z14) {
            int i13 = i10 + 1;
            if (i10 > 0) {
                sb2.append(' ');
            }
            if (iM3376q != 0 || z11 || z12 || z13) {
                m3371e(sb2, iM3376q, iM3375p, 9, "s", false);
            } else if (iM3375p >= 1000000) {
                m3371e(sb2, iM3375p / 1000000, iM3375p % 1000000, 6, "ms", false);
            } else if (iM3375p >= 1000) {
                m3371e(sb2, iM3375p / ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, iM3375p % ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, 3, "us", false);
            } else {
                sb2.append(iM3375p);
                sb2.append("ns");
            }
            i10 = i13;
        }
        if (z10 && i10 > 1) {
            sb2.insert(1, '(').append(')');
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: v */
    public static final long m3381v(long j10) {
        long j11 = ((-(j10 >> 1)) << 1) + ((long) (((int) j10) & 1));
        int i10 = C2036b.f6617a;
        return j11;
    }

    @Override // java.lang.Comparable
    public final int compareTo(C2035a c2035a) {
        return m3372g(this.f6616a, c2035a.f6616a);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2035a) {
            return this.f6616a == ((C2035a) obj).f6616a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f6616a);
    }

    public final String toString() {
        return m3380u(this.f6616a);
    }
}
