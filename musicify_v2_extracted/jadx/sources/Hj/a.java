package Hj;

import Gj.A;
import Gj.C1149a;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import kotlin.jvm.internal.l;
import p425ui.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p287ni.b
public final class a implements Comparable<a> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f6549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f6550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f6551d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6552a;

    static {
        int i10 = b.f6553a;
        f6549b = C1149a.i(4611686018427387903L);
        f6550c = C1149a.i(-4611686018427387903L);
    }

    public static final long a(long j10, long j11) {
        long j12 = 1000000;
        long j13 = j11 / j12;
        long j14 = j10 + j13;
        if (-4611686018426L > j14 || j14 >= 4611686018427L) {
            return C1149a.i(j.j(j14, -4611686018427387903L, 4611686018427387903L));
        }
        return C1149a.k((j14 * j12) + (j11 - (j13 * j12)));
    }

    public static final void e(StringBuilder sb2, int i10, int i11, int i12, String str, boolean z10) {
        sb2.append(i10);
        if (i11 != 0) {
            sb2.append('.');
            String strT = A.T(String.valueOf(i11), i12, '0');
            int i13 = -1;
            int length = strT.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i14 = length - 1;
                    if (strT.charAt(length) != '0') {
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
                sb2.append((CharSequence) strT, 0, ((i13 + 3) / 3) * 3);
            } else {
                sb2.append((CharSequence) strT, 0, i15);
            }
        }
        sb2.append(str);
    }

    public static int g(long j10, long j11) {
        long j12 = j10 ^ j11;
        if (j12 < 0 || (((int) j12) & 1) == 0) {
            return l.i(j10, j11);
        }
        int i10 = (((int) j10) & 1) - (((int) j11) & 1);
        return j10 < 0 ? -i10 : i10;
    }

    public static final long n(long j10) {
        return ((((int) j10) & 1) != 1 || r(j10)) ? t(j10, c.MILLISECONDS) : j10 >> 1;
    }

    public static final int o(long j10) {
        if (r(j10)) {
            return 0;
        }
        return (int) (t(j10, c.MINUTES) % ((long) 60));
    }

    public static final int p(long j10) {
        if (r(j10)) {
            return 0;
        }
        return (((int) j10) & 1) == 1 ? (int) (((j10 >> 1) % ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE)) * ((long) 1000000)) : (int) ((j10 >> 1) % ((long) 1000000000));
    }

    public static final int q(long j10) {
        if (r(j10)) {
            return 0;
        }
        return (int) (t(j10, c.SECONDS) % ((long) 60));
    }

    public static final boolean r(long j10) {
        return j10 == f6549b || j10 == f6550c;
    }

    public static final long s(long j10, long j11) {
        if (r(j10)) {
            if (!r(j11) || (j11 ^ j10) >= 0) {
                return j10;
            }
            throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
        }
        if (r(j11)) {
            return j11;
        }
        int i10 = ((int) j10) & 1;
        if (i10 != (((int) j11) & 1)) {
            return i10 == 1 ? a(j10 >> 1, j11 >> 1) : a(j11 >> 1, j10 >> 1);
        }
        long j12 = (j10 >> 1) + (j11 >> 1);
        if (i10 == 0) {
            return (-4611686018426999999L > j12 || j12 >= 4611686018427000000L) ? C1149a.i(j12 / ((long) 1000000)) : C1149a.k(j12);
        }
        return C1149a.j(j12);
    }

    public static final long t(long j10, c unit) {
        l.g(unit, "unit");
        if (j10 == f6549b) {
            return Long.MAX_VALUE;
        }
        if (j10 == f6550c) {
            return Long.MIN_VALUE;
        }
        return Gj.f.g(j10 >> 1, (((int) j10) & 1) == 0 ? c.NANOSECONDS : c.MILLISECONDS, unit);
    }

    public static String u(long j10) {
        if (j10 == 0) {
            return "0s";
        }
        if (j10 == f6549b) {
            return "Infinity";
        }
        if (j10 == f6550c) {
            return "-Infinity";
        }
        int i10 = 0;
        boolean z10 = j10 < 0;
        StringBuilder sb2 = new StringBuilder();
        if (z10) {
            sb2.append('-');
        }
        if (j10 < 0) {
            j10 = v(j10);
        }
        long jT = t(j10, c.DAYS);
        int iT = r(j10) ? 0 : (int) (t(j10, c.HOURS) % ((long) 24));
        int iO = o(j10);
        int iQ = q(j10);
        int iP = p(j10);
        boolean z11 = jT != 0;
        boolean z12 = iT != 0;
        boolean z13 = iO != 0;
        boolean z14 = (iQ == 0 && iP == 0) ? false : true;
        if (z11) {
            sb2.append(jT);
            sb2.append('d');
            i10 = 1;
        }
        if (z12 || (z11 && (z13 || z14))) {
            int i11 = i10 + 1;
            if (i10 > 0) {
                sb2.append(' ');
            }
            sb2.append(iT);
            sb2.append('h');
            i10 = i11;
        }
        if (z13 || (z14 && (z12 || z11))) {
            int i12 = i10 + 1;
            if (i10 > 0) {
                sb2.append(' ');
            }
            sb2.append(iO);
            sb2.append('m');
            i10 = i12;
        }
        if (z14) {
            int i13 = i10 + 1;
            if (i10 > 0) {
                sb2.append(' ');
            }
            if (iQ != 0 || z11 || z12 || z13) {
                e(sb2, iQ, iP, 9, "s", false);
            } else if (iP >= 1000000) {
                e(sb2, iP / 1000000, iP % 1000000, 6, "ms", false);
            } else if (iP >= 1000) {
                e(sb2, iP / ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, iP % ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, 3, "us", false);
            } else {
                sb2.append(iP);
                sb2.append("ns");
            }
            i10 = i13;
        }
        if (z10 && i10 > 1) {
            sb2.insert(1, '(').append(')');
        }
        return sb2.toString();
    }

    public static final long v(long j10) {
        long j11 = ((-(j10 >> 1)) << 1) + ((long) (((int) j10) & 1));
        int i10 = b.f6553a;
        return j11;
    }

    @Override // java.lang.Comparable
    public final int compareTo(a aVar) {
        return g(this.f6552a, aVar.f6552a);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return this.f6552a == ((a) obj).f6552a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f6552a);
    }

    public final String toString() {
        return u(this.f6552a);
    }
}
