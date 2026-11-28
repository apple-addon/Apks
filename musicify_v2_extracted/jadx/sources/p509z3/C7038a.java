package p509z3;

import C3.d0;
import F3.m;
import android.net.Uri;
import com.google.android.exoplayer2.C;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: renamed from: z3.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7038a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C7038a f86695f = new C7038a(new C0917a[0], 0, C.TIME_UNSET, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0917a f86696g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f86697h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f86698i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f86699j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f86700k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f86701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f86702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f86703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f86704d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0917a[] f86705e;

    /* JADX INFO: renamed from: z3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0917a {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final String f86706n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final String f86707o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final String f86708p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final String f86709q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final String f86710r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final String f86711s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final String f86712t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static final String f86713u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static final String f86714v;
        public static final String w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final String f86715x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final String f86716y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final String f86717z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f86718a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f86719b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f86720c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Deprecated
        public final Uri[] f86721d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final C7059w[] f86722e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int[] f86723f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long[] f86724g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final String[] f86725h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final b[] f86726i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f86727j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final boolean f86728k;
        public final boolean l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final boolean f86729m;

        static {
            int i10 = d0.f1720a;
            f86706n = Integer.toString(0, 36);
            f86707o = Integer.toString(1, 36);
            f86708p = Integer.toString(2, 36);
            f86709q = Integer.toString(3, 36);
            f86710r = Integer.toString(4, 36);
            f86711s = Integer.toString(5, 36);
            f86712t = Integer.toString(6, 36);
            f86713u = Integer.toString(7, 36);
            f86714v = Integer.toString(8, 36);
            w = Integer.toString(9, 36);
            f86715x = Integer.toString(10, 36);
            f86716y = Integer.toString(11, 36);
            f86717z = Integer.toString(12, 36);
        }

        public C0917a(long j10, int i10, int i11, int[] iArr, C7059w[] c7059wArr, long[] jArr, long j11, boolean z10, String[] strArr, b[] bVarArr, boolean z11, boolean z12) {
            Uri uri;
            int i12 = 0;
            m.n(iArr.length == c7059wArr.length);
            m.n(iArr.length == bVarArr.length);
            this.f86718a = j10;
            this.f86719b = i10;
            this.f86720c = i11;
            this.f86723f = iArr;
            this.f86722e = c7059wArr;
            this.f86724g = jArr;
            this.f86727j = j11;
            this.f86728k = z10;
            this.f86721d = new Uri[c7059wArr.length];
            while (true) {
                Uri[] uriArr = this.f86721d;
                if (i12 >= uriArr.length) {
                    this.f86725h = strArr;
                    this.f86726i = bVarArr;
                    this.l = z11;
                    this.f86729m = z12;
                    return;
                }
                C7059w c7059w = c7059wArr[i12];
                if (c7059w == null) {
                    uri = null;
                } else {
                    C7059w.g gVar = c7059w.f86990b;
                    gVar.getClass();
                    uri = gVar.f87082a;
                }
                uriArr[i12] = uri;
                i12++;
            }
        }

        public final int a(int i10) {
            int i11;
            int i12 = i10 + 1;
            while (true) {
                int[] iArr = this.f86723f;
                if (i12 >= iArr.length || this.f86728k || (i11 = iArr[i12]) == 0 || i11 == 1) {
                    break;
                }
                i12++;
            }
            return i12;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && C0917a.class == obj.getClass()) {
                C0917a c0917a = (C0917a) obj;
                if (this.f86718a == c0917a.f86718a && this.f86719b == c0917a.f86719b && this.f86720c == c0917a.f86720c && Arrays.equals(this.f86722e, c0917a.f86722e) && Arrays.equals(this.f86723f, c0917a.f86723f) && Arrays.equals(this.f86724g, c0917a.f86724g) && this.f86727j == c0917a.f86727j && this.f86728k == c0917a.f86728k && Arrays.equals(this.f86725h, c0917a.f86725h) && Arrays.equals(this.f86726i, c0917a.f86726i) && this.l == c0917a.l && this.f86729m == c0917a.f86729m) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            int i10 = ((this.f86719b * 31) + this.f86720c) * 31;
            long j10 = this.f86718a;
            int iHashCode = (Arrays.hashCode(this.f86724g) + ((Arrays.hashCode(this.f86723f) + ((Arrays.hashCode(this.f86722e) + ((i10 + ((int) (j10 ^ (j10 >>> 32)))) * 31)) * 31)) * 31)) * 31;
            long j11 = this.f86727j;
            return ((Arrays.hashCode(this.f86726i) + ((((((iHashCode + ((int) ((j11 >>> 32) ^ j11))) * 31) + (this.f86728k ? 1 : 0)) * 31) + Arrays.hashCode(this.f86725h)) * 31)) * 31) + (this.l ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: z3.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final String f86730d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final String f86731e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final String f86732f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f86733a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f86734b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f86735c;

        static {
            int i10 = d0.f1720a;
            f86730d = Integer.toString(0, 36);
            f86731e = Integer.toString(1, 36);
            f86732f = Integer.toString(2, 36);
        }

        public b(long j10, String str, long j11) {
            m.n((j10 == C.TIME_UNSET && j11 == C.TIME_UNSET && str == null) ? false : true);
            this.f86733a = j10 == C.TIME_UNSET ? 0L : j10;
            this.f86734b = j11;
            this.f86735c = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && b.class == obj.getClass()) {
                b bVar = (b) obj;
                if (this.f86733a == bVar.f86733a && this.f86734b == bVar.f86734b && Objects.equals(this.f86735c, bVar.f86735c)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(Long.valueOf(this.f86733a), Long.valueOf(this.f86734b), this.f86735c);
        }
    }

    static {
        C0917a c0917a = new C0917a(0L, -1, -1, new int[0], new C7059w[0], new long[0], 0L, false, new String[0], new b[0], false, false);
        int[] iArr = c0917a.f86723f;
        int length = iArr.length;
        int iMax = Math.max(0, length);
        int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
        Arrays.fill(iArrCopyOf, length, iMax, 0);
        long[] jArr = c0917a.f86724g;
        int length2 = jArr.length;
        int iMax2 = Math.max(0, length2);
        long[] jArrCopyOf = Arrays.copyOf(jArr, iMax2);
        Arrays.fill(jArrCopyOf, length2, iMax2, C.TIME_UNSET);
        C7059w[] c7059wArr = (C7059w[]) Arrays.copyOf(c0917a.f86722e, 0);
        String[] strArr = (String[]) Arrays.copyOf(c0917a.f86725h, 0);
        b[] bVarArr = c0917a.f86726i;
        f86696g = new C0917a(c0917a.f86718a, 0, c0917a.f86720c, iArrCopyOf, c7059wArr, jArrCopyOf, c0917a.f86727j, c0917a.f86728k, strArr, (b[]) Arrays.copyOf(bVarArr, Math.max(0, bVarArr.length)), c0917a.l, c0917a.f86729m);
        int i10 = d0.f1720a;
        f86697h = Integer.toString(1, 36);
        f86698i = Integer.toString(2, 36);
        f86699j = Integer.toString(3, 36);
        f86700k = Integer.toString(4, 36);
    }

    public C7038a(C0917a[] c0917aArr, long j10, long j11, int i10) {
        this.f86702b = j10;
        this.f86703c = j11;
        this.f86701a = c0917aArr.length + i10;
        this.f86705e = c0917aArr;
        this.f86704d = i10;
    }

    public final C0917a a(int i10) {
        int i11 = this.f86704d;
        return i10 < i11 ? f86696g : this.f86705e[i10 - i11];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C7038a.class != obj.getClass()) {
            return false;
        }
        C7038a c7038a = (C7038a) obj;
        return this.f86701a == c7038a.f86701a && this.f86702b == c7038a.f86702b && this.f86703c == c7038a.f86703c && this.f86704d == c7038a.f86704d && Arrays.equals(this.f86705e, c7038a.f86705e);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f86705e) + (((((((this.f86701a * 961) + ((int) this.f86702b)) * 31) + ((int) this.f86703c)) * 31) + this.f86704d) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AdPlaybackState(adsId=null, adResumePositionUs=");
        sb2.append(this.f86702b);
        sb2.append(", adGroups=[");
        int i10 = 0;
        while (true) {
            C0917a[] c0917aArr = this.f86705e;
            if (i10 >= c0917aArr.length) {
                sb2.append("])");
                return sb2.toString();
            }
            sb2.append("adGroup(timeUs=");
            sb2.append(c0917aArr[i10].f86718a);
            sb2.append(", ads=[");
            for (int i11 = 0; i11 < c0917aArr[i10].f86723f.length; i11++) {
                sb2.append("ad(state=");
                int i12 = c0917aArr[i10].f86723f[i11];
                if (i12 == 0) {
                    sb2.append('_');
                } else if (i12 == 1) {
                    sb2.append('R');
                } else if (i12 == 2) {
                    sb2.append('S');
                } else if (i12 == 3) {
                    sb2.append('P');
                } else if (i12 != 4) {
                    sb2.append('?');
                } else {
                    sb2.append('!');
                }
                sb2.append(", durationUs=");
                sb2.append(c0917aArr[i10].f86724g[i11]);
                sb2.append(')');
                if (i11 < c0917aArr[i10].f86723f.length - 1) {
                    sb2.append(", ");
                }
            }
            sb2.append("])");
            if (i10 < c0917aArr.length - 1) {
                sb2.append(", ");
            }
            i10++;
        }
    }
}
