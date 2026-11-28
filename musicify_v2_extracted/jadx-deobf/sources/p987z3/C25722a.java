package p987z3;

import android.net.Uri;
import com.google.android.exoplayer2.C16311C;
import java.util.Arrays;
import java.util.Objects;
import p047C3.C0519d0;
import p112F3.C1255m;

/* JADX INFO: renamed from: z3.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25722a {

    /* JADX INFO: renamed from: f */
    public static final C25722a f88621f = new C25722a(new a[0], 0, C16311C.TIME_UNSET, 0);

    /* JADX INFO: renamed from: g */
    public static final a f88622g;

    /* JADX INFO: renamed from: h */
    public static final String f88623h;

    /* JADX INFO: renamed from: i */
    public static final String f88624i;

    /* JADX INFO: renamed from: j */
    public static final String f88625j;

    /* JADX INFO: renamed from: k */
    public static final String f88626k;

    /* JADX INFO: renamed from: a */
    public final int f88627a;

    /* JADX INFO: renamed from: b */
    public final long f88628b;

    /* JADX INFO: renamed from: c */
    public final long f88629c;

    /* JADX INFO: renamed from: d */
    public final int f88630d;

    /* JADX INFO: renamed from: e */
    public final a[] f88631e;

    /* JADX INFO: renamed from: z3.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: n */
        public static final String f88632n;

        /* JADX INFO: renamed from: o */
        public static final String f88633o;

        /* JADX INFO: renamed from: p */
        public static final String f88634p;

        /* JADX INFO: renamed from: q */
        public static final String f88635q;

        /* JADX INFO: renamed from: r */
        public static final String f88636r;

        /* JADX INFO: renamed from: s */
        public static final String f88637s;

        /* JADX INFO: renamed from: t */
        public static final String f88638t;

        /* JADX INFO: renamed from: u */
        public static final String f88639u;

        /* JADX INFO: renamed from: v */
        public static final String f88640v;

        /* JADX INFO: renamed from: w */
        public static final String f88641w;

        /* JADX INFO: renamed from: x */
        public static final String f88642x;

        /* JADX INFO: renamed from: y */
        public static final String f88643y;

        /* JADX INFO: renamed from: z */
        public static final String f88644z;

        /* JADX INFO: renamed from: a */
        public final long f88645a;

        /* JADX INFO: renamed from: b */
        public final int f88646b;

        /* JADX INFO: renamed from: c */
        public final int f88647c;

        /* JADX INFO: renamed from: d */
        @Deprecated
        public final Uri[] f88648d;

        /* JADX INFO: renamed from: e */
        public final C25744w[] f88649e;

        /* JADX INFO: renamed from: f */
        public final int[] f88650f;

        /* JADX INFO: renamed from: g */
        public final long[] f88651g;

        /* JADX INFO: renamed from: h */
        public final String[] f88652h;

        /* JADX INFO: renamed from: i */
        public final b[] f88653i;

        /* JADX INFO: renamed from: j */
        public final long f88654j;

        /* JADX INFO: renamed from: k */
        public final boolean f88655k;

        /* JADX INFO: renamed from: l */
        public final boolean f88656l;

        /* JADX INFO: renamed from: m */
        public final boolean f88657m;

        static {
            int i10 = C0519d0.f1713a;
            f88632n = Integer.toString(0, 36);
            f88633o = Integer.toString(1, 36);
            f88634p = Integer.toString(2, 36);
            f88635q = Integer.toString(3, 36);
            f88636r = Integer.toString(4, 36);
            f88637s = Integer.toString(5, 36);
            f88638t = Integer.toString(6, 36);
            f88639u = Integer.toString(7, 36);
            f88640v = Integer.toString(8, 36);
            f88641w = Integer.toString(9, 36);
            f88642x = Integer.toString(10, 36);
            f88643y = Integer.toString(11, 36);
            f88644z = Integer.toString(12, 36);
        }

        public a(long j10, int i10, int i11, int[] iArr, C25744w[] c25744wArr, long[] jArr, long j11, boolean z10, String[] strArr, b[] bVarArr, boolean z11, boolean z12) {
            Uri uri;
            int i12 = 0;
            C1255m.m2200n(iArr.length == c25744wArr.length);
            C1255m.m2200n(iArr.length == bVarArr.length);
            this.f88645a = j10;
            this.f88646b = i10;
            this.f88647c = i11;
            this.f88650f = iArr;
            this.f88649e = c25744wArr;
            this.f88651g = jArr;
            this.f88654j = j11;
            this.f88655k = z10;
            this.f88648d = new Uri[c25744wArr.length];
            while (true) {
                Uri[] uriArr = this.f88648d;
                if (i12 >= uriArr.length) {
                    this.f88652h = strArr;
                    this.f88653i = bVarArr;
                    this.f88656l = z11;
                    this.f88657m = z12;
                    return;
                }
                C25744w c25744w = c25744wArr[i12];
                if (c25744w == null) {
                    uri = null;
                } else {
                    C25744w.g gVar = c25744w.f88926b;
                    gVar.getClass();
                    uri = gVar.f89022a;
                }
                uriArr[i12] = uri;
                i12++;
            }
        }

        /* JADX INFO: renamed from: a */
        public final int m32123a(int i10) {
            int i11;
            int i12 = i10 + 1;
            while (true) {
                int[] iArr = this.f88650f;
                if (i12 >= iArr.length || this.f88655k || (i11 = iArr[i12]) == 0 || i11 == 1) {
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
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f88645a == aVar.f88645a && this.f88646b == aVar.f88646b && this.f88647c == aVar.f88647c && Arrays.equals(this.f88649e, aVar.f88649e) && Arrays.equals(this.f88650f, aVar.f88650f) && Arrays.equals(this.f88651g, aVar.f88651g) && this.f88654j == aVar.f88654j && this.f88655k == aVar.f88655k && Arrays.equals(this.f88652h, aVar.f88652h) && Arrays.equals(this.f88653i, aVar.f88653i) && this.f88656l == aVar.f88656l && this.f88657m == aVar.f88657m) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            int i10 = ((this.f88646b * 31) + this.f88647c) * 31;
            long j10 = this.f88645a;
            int iHashCode = (Arrays.hashCode(this.f88651g) + ((Arrays.hashCode(this.f88650f) + ((Arrays.hashCode(this.f88649e) + ((i10 + ((int) (j10 ^ (j10 >>> 32)))) * 31)) * 31)) * 31)) * 31;
            long j11 = this.f88654j;
            return ((Arrays.hashCode(this.f88653i) + ((((((iHashCode + ((int) ((j11 >>> 32) ^ j11))) * 31) + (this.f88655k ? 1 : 0)) * 31) + Arrays.hashCode(this.f88652h)) * 31)) * 31) + (this.f88656l ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: z3.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: d */
        public static final String f88658d;

        /* JADX INFO: renamed from: e */
        public static final String f88659e;

        /* JADX INFO: renamed from: f */
        public static final String f88660f;

        /* JADX INFO: renamed from: a */
        public final long f88661a;

        /* JADX INFO: renamed from: b */
        public final long f88662b;

        /* JADX INFO: renamed from: c */
        public final String f88663c;

        static {
            int i10 = C0519d0.f1713a;
            f88658d = Integer.toString(0, 36);
            f88659e = Integer.toString(1, 36);
            f88660f = Integer.toString(2, 36);
        }

        public b(long j10, String str, long j11) {
            C1255m.m2200n((j10 == C16311C.TIME_UNSET && j11 == C16311C.TIME_UNSET && str == null) ? false : true);
            this.f88661a = j10 == C16311C.TIME_UNSET ? 0L : j10;
            this.f88662b = j11;
            this.f88663c = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && b.class == obj.getClass()) {
                b bVar = (b) obj;
                if (this.f88661a == bVar.f88661a && this.f88662b == bVar.f88662b && Objects.equals(this.f88663c, bVar.f88663c)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(Long.valueOf(this.f88661a), Long.valueOf(this.f88662b), this.f88663c);
        }
    }

    static {
        a aVar = new a(0L, -1, -1, new int[0], new C25744w[0], new long[0], 0L, false, new String[0], new b[0], false, false);
        int[] iArr = aVar.f88650f;
        int length = iArr.length;
        int iMax = Math.max(0, length);
        int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
        Arrays.fill(iArrCopyOf, length, iMax, 0);
        long[] jArr = aVar.f88651g;
        int length2 = jArr.length;
        int iMax2 = Math.max(0, length2);
        long[] jArrCopyOf = Arrays.copyOf(jArr, iMax2);
        Arrays.fill(jArrCopyOf, length2, iMax2, C16311C.TIME_UNSET);
        C25744w[] c25744wArr = (C25744w[]) Arrays.copyOf(aVar.f88649e, 0);
        String[] strArr = (String[]) Arrays.copyOf(aVar.f88652h, 0);
        b[] bVarArr = aVar.f88653i;
        f88622g = new a(aVar.f88645a, 0, aVar.f88647c, iArrCopyOf, c25744wArr, jArrCopyOf, aVar.f88654j, aVar.f88655k, strArr, (b[]) Arrays.copyOf(bVarArr, Math.max(0, bVarArr.length)), aVar.f88656l, aVar.f88657m);
        int i10 = C0519d0.f1713a;
        f88623h = Integer.toString(1, 36);
        f88624i = Integer.toString(2, 36);
        f88625j = Integer.toString(3, 36);
        f88626k = Integer.toString(4, 36);
    }

    public C25722a(a[] aVarArr, long j10, long j11, int i10) {
        this.f88628b = j10;
        this.f88629c = j11;
        this.f88627a = aVarArr.length + i10;
        this.f88631e = aVarArr;
        this.f88630d = i10;
    }

    /* JADX INFO: renamed from: a */
    public final a m32122a(int i10) {
        int i11 = this.f88630d;
        return i10 < i11 ? f88622g : this.f88631e[i10 - i11];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C25722a.class != obj.getClass()) {
            return false;
        }
        C25722a c25722a = (C25722a) obj;
        return this.f88627a == c25722a.f88627a && this.f88628b == c25722a.f88628b && this.f88629c == c25722a.f88629c && this.f88630d == c25722a.f88630d && Arrays.equals(this.f88631e, c25722a.f88631e);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f88631e) + (((((((this.f88627a * 961) + ((int) this.f88628b)) * 31) + ((int) this.f88629c)) * 31) + this.f88630d) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AdPlaybackState(adsId=null, adResumePositionUs=");
        sb2.append(this.f88628b);
        sb2.append(", adGroups=[");
        int i10 = 0;
        while (true) {
            a[] aVarArr = this.f88631e;
            if (i10 >= aVarArr.length) {
                sb2.append("])");
                return sb2.toString();
            }
            sb2.append("adGroup(timeUs=");
            sb2.append(aVarArr[i10].f88645a);
            sb2.append(", ads=[");
            for (int i11 = 0; i11 < aVarArr[i10].f88650f.length; i11++) {
                sb2.append("ad(state=");
                int i12 = aVarArr[i10].f88650f[i11];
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
                sb2.append(aVarArr[i10].f88651g[i11]);
                sb2.append(')');
                if (i11 < aVarArr[i10].f88650f.length - 1) {
                    sb2.append(", ");
                }
            }
            sb2.append("])");
            if (i10 < aVarArr.length - 1) {
                sb2.append(", ");
            }
            i10++;
        }
    }
}
