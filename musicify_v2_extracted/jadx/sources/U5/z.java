package U5;

import H.C1151a;
import M5.C1645e;
import M5.EnumC1641a;
import androidx.work.OverwritingInputMerger;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final A3.f f22168z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public M5.C.b f22170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f22171c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f22172d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.work.b f22173e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.work.b f22174f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f22175g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f22176h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f22177i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C1645e f22178j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f22179k;
    public final EnumC1641a l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f22180m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f22181n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long f22182o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final long f22183p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f22184q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final M5.A f22185r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f22186s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f22187t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f22188u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f22189v;
    public final int w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f22190x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Boolean f22191y;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static long a(boolean z10, int i10, EnumC1641a backoffPolicy, long j10, long j11, int i11, boolean z11, long j12, long j13, long j14, long j15) {
            kotlin.jvm.internal.l.g(backoffPolicy, "backoffPolicy");
            if (j15 != Long.MAX_VALUE && z11) {
                if (i11 != 0) {
                    long j16 = j11 + 900000;
                    if (j15 < j16) {
                        return j16;
                    }
                }
                return j15;
            }
            if (z10) {
                long jScalb = backoffPolicy == EnumC1641a.LINEAR ? j10 * ((long) i10) : (long) Math.scalb(j10, i10 - 1);
                if (jScalb > 18000000) {
                    jScalb = 18000000;
                }
                return j11 + jScalb;
            }
            if (z11) {
                long j17 = i11 == 0 ? j11 + j12 : j11 + j14;
                return (j13 == j14 || i11 != 0) ? j17 : (j14 - j13) + j17;
            }
            if (j11 == -1) {
                return Long.MAX_VALUE;
            }
            return j11 + j12;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f22192a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public M5.C.b f22193b;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return kotlin.jvm.internal.l.c(this.f22192a, bVar.f22192a) && this.f22193b == bVar.f22193b;
        }

        public final int hashCode() {
            return this.f22193b.hashCode() + (this.f22192a.hashCode() * 31);
        }

        public final String toString() {
            return "IdAndState(id=" + this.f22192a + ", state=" + this.f22193b + ')';
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f22194a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final M5.C.b f22195b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final androidx.work.b f22196c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f22197d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f22198e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final long f22199f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final C1645e f22200g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f22201h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final EnumC1641a f22202i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f22203j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final long f22204k;
        public final int l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final int f22205m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final long f22206n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final int f22207o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final List<String> f22208p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final List<androidx.work.b> f22209q;

        public c(String id2, M5.C.b state, androidx.work.b output, long j10, long j11, long j12, C1645e c1645e, int i10, EnumC1641a backoffPolicy, long j13, long j14, int i11, int i12, long j15, int i13, List<String> list, List<androidx.work.b> list2) {
            kotlin.jvm.internal.l.g(id2, "id");
            kotlin.jvm.internal.l.g(state, "state");
            kotlin.jvm.internal.l.g(output, "output");
            kotlin.jvm.internal.l.g(backoffPolicy, "backoffPolicy");
            this.f22194a = id2;
            this.f22195b = state;
            this.f22196c = output;
            this.f22197d = j10;
            this.f22198e = j11;
            this.f22199f = j12;
            this.f22200g = c1645e;
            this.f22201h = i10;
            this.f22202i = backoffPolicy;
            this.f22203j = j13;
            this.f22204k = j14;
            this.l = i11;
            this.f22205m = i12;
            this.f22206n = j15;
            this.f22207o = i13;
            this.f22208p = list;
            this.f22209q = list2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return kotlin.jvm.internal.l.c(this.f22194a, cVar.f22194a) && this.f22195b == cVar.f22195b && kotlin.jvm.internal.l.c(this.f22196c, cVar.f22196c) && this.f22197d == cVar.f22197d && this.f22198e == cVar.f22198e && this.f22199f == cVar.f22199f && kotlin.jvm.internal.l.c(this.f22200g, cVar.f22200g) && this.f22201h == cVar.f22201h && this.f22202i == cVar.f22202i && this.f22203j == cVar.f22203j && this.f22204k == cVar.f22204k && this.l == cVar.l && this.f22205m == cVar.f22205m && this.f22206n == cVar.f22206n && this.f22207o == cVar.f22207o && kotlin.jvm.internal.l.c(this.f22208p, cVar.f22208p) && kotlin.jvm.internal.l.c(this.f22209q, cVar.f22209q);
        }

        public final int hashCode() {
            return this.f22209q.hashCode() + F9.i.d(I.W.a(this.f22207o, F9.h.b(I.W.a(this.f22205m, I.W.a(this.l, F9.h.b(F9.h.b((this.f22202i.hashCode() + I.W.a(this.f22201h, (this.f22200g.hashCode() + F9.h.b(F9.h.b(F9.h.b((this.f22196c.hashCode() + ((this.f22195b.hashCode() + (this.f22194a.hashCode() * 31)) * 31)) * 31, 31, this.f22197d), 31, this.f22198e), 31, this.f22199f)) * 31, 31)) * 31, 31, this.f22203j), 31, this.f22204k), 31), 31), 31, this.f22206n), 31), 31, this.f22208p);
        }

        public final String toString() {
            return "WorkInfoPojo(id=" + this.f22194a + ", state=" + this.f22195b + ", output=" + this.f22196c + ", initialDelay=" + this.f22197d + ", intervalDuration=" + this.f22198e + ", flexDuration=" + this.f22199f + ", constraints=" + this.f22200g + ", runAttemptCount=" + this.f22201h + ", backoffPolicy=" + this.f22202i + ", backoffDelayDuration=" + this.f22203j + ", lastEnqueueTime=" + this.f22204k + ", periodCount=" + this.l + ", generation=" + this.f22205m + ", nextScheduleTimeOverride=" + this.f22206n + ", stopReason=" + this.f22207o + ", tags=" + this.f22208p + ", progress=" + this.f22209q + ')';
        }
    }

    static {
        kotlin.jvm.internal.l.f(M5.r.b("WorkSpec"), "tagWithPrefix(...)");
        f22168z = new A3.f(3);
    }

    public z(String id2, M5.C.b state, String workerClassName, String inputMergerClassName, androidx.work.b input, androidx.work.b output, long j10, long j11, long j12, C1645e constraints, int i10, EnumC1641a backoffPolicy, long j13, long j14, long j15, long j16, boolean z10, M5.A outOfQuotaPolicy, int i11, int i12, long j17, int i13, int i14, String str, Boolean bool) {
        kotlin.jvm.internal.l.g(id2, "id");
        kotlin.jvm.internal.l.g(state, "state");
        kotlin.jvm.internal.l.g(workerClassName, "workerClassName");
        kotlin.jvm.internal.l.g(inputMergerClassName, "inputMergerClassName");
        kotlin.jvm.internal.l.g(input, "input");
        kotlin.jvm.internal.l.g(output, "output");
        kotlin.jvm.internal.l.g(constraints, "constraints");
        kotlin.jvm.internal.l.g(backoffPolicy, "backoffPolicy");
        kotlin.jvm.internal.l.g(outOfQuotaPolicy, "outOfQuotaPolicy");
        this.f22169a = id2;
        this.f22170b = state;
        this.f22171c = workerClassName;
        this.f22172d = inputMergerClassName;
        this.f22173e = input;
        this.f22174f = output;
        this.f22175g = j10;
        this.f22176h = j11;
        this.f22177i = j12;
        this.f22178j = constraints;
        this.f22179k = i10;
        this.l = backoffPolicy;
        this.f22180m = j13;
        this.f22181n = j14;
        this.f22182o = j15;
        this.f22183p = j16;
        this.f22184q = z10;
        this.f22185r = outOfQuotaPolicy;
        this.f22186s = i11;
        this.f22187t = i12;
        this.f22188u = j17;
        this.f22189v = i13;
        this.w = i14;
        this.f22190x = str;
        this.f22191y = bool;
    }

    public static z b(z zVar, String str, M5.C.b bVar, String str2, androidx.work.b bVar2, int i10, long j10, int i11, int i12, long j11, int i13, int i14) {
        String id2 = (i14 & 1) != 0 ? zVar.f22169a : str;
        M5.C.b state = (i14 & 2) != 0 ? zVar.f22170b : bVar;
        String workerClassName = (i14 & 4) != 0 ? zVar.f22171c : str2;
        String inputMergerClassName = zVar.f22172d;
        androidx.work.b input = (i14 & 16) != 0 ? zVar.f22173e : bVar2;
        androidx.work.b output = zVar.f22174f;
        long j12 = zVar.f22175g;
        long j13 = zVar.f22176h;
        long j14 = zVar.f22177i;
        C1645e constraints = zVar.f22178j;
        int i15 = (i14 & 1024) != 0 ? zVar.f22179k : i10;
        EnumC1641a backoffPolicy = zVar.l;
        long j15 = zVar.f22180m;
        long j16 = (i14 & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) != 0 ? zVar.f22181n : j10;
        long j17 = zVar.f22182o;
        long j18 = zVar.f22183p;
        boolean z10 = zVar.f22184q;
        M5.A outOfQuotaPolicy = zVar.f22185r;
        int i16 = (i14 & 262144) != 0 ? zVar.f22186s : i11;
        int i17 = (i14 & 524288) != 0 ? zVar.f22187t : i12;
        long j19 = (i14 & 1048576) != 0 ? zVar.f22188u : j11;
        int i18 = (i14 & 2097152) != 0 ? zVar.f22189v : i13;
        int i19 = zVar.w;
        String str3 = zVar.f22190x;
        Boolean bool = zVar.f22191y;
        zVar.getClass();
        kotlin.jvm.internal.l.g(id2, "id");
        kotlin.jvm.internal.l.g(state, "state");
        kotlin.jvm.internal.l.g(workerClassName, "workerClassName");
        kotlin.jvm.internal.l.g(inputMergerClassName, "inputMergerClassName");
        kotlin.jvm.internal.l.g(input, "input");
        kotlin.jvm.internal.l.g(output, "output");
        kotlin.jvm.internal.l.g(constraints, "constraints");
        kotlin.jvm.internal.l.g(backoffPolicy, "backoffPolicy");
        kotlin.jvm.internal.l.g(outOfQuotaPolicy, "outOfQuotaPolicy");
        return new z(id2, state, workerClassName, inputMergerClassName, input, output, j12, j13, j14, constraints, i15, backoffPolicy, j15, j16, j17, j18, z10, outOfQuotaPolicy, i16, i17, j19, i18, i19, str3, bool);
    }

    public final long a() {
        return a.a(this.f22170b == M5.C.b.ENQUEUED && this.f22179k > 0, this.f22179k, this.l, this.f22180m, this.f22181n, this.f22186s, c(), this.f22175g, this.f22177i, this.f22176h, this.f22188u);
    }

    public final boolean c() {
        return this.f22176h != 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return kotlin.jvm.internal.l.c(this.f22169a, zVar.f22169a) && this.f22170b == zVar.f22170b && kotlin.jvm.internal.l.c(this.f22171c, zVar.f22171c) && kotlin.jvm.internal.l.c(this.f22172d, zVar.f22172d) && kotlin.jvm.internal.l.c(this.f22173e, zVar.f22173e) && kotlin.jvm.internal.l.c(this.f22174f, zVar.f22174f) && this.f22175g == zVar.f22175g && this.f22176h == zVar.f22176h && this.f22177i == zVar.f22177i && kotlin.jvm.internal.l.c(this.f22178j, zVar.f22178j) && this.f22179k == zVar.f22179k && this.l == zVar.l && this.f22180m == zVar.f22180m && this.f22181n == zVar.f22181n && this.f22182o == zVar.f22182o && this.f22183p == zVar.f22183p && this.f22184q == zVar.f22184q && this.f22185r == zVar.f22185r && this.f22186s == zVar.f22186s && this.f22187t == zVar.f22187t && this.f22188u == zVar.f22188u && this.f22189v == zVar.f22189v && this.w == zVar.w && kotlin.jvm.internal.l.c(this.f22190x, zVar.f22190x) && kotlin.jvm.internal.l.c(this.f22191y, zVar.f22191y);
    }

    public final int hashCode() {
        int iA = I.W.a(this.w, I.W.a(this.f22189v, F9.h.b(I.W.a(this.f22187t, I.W.a(this.f22186s, (this.f22185r.hashCode() + F9.j.b(F9.h.b(F9.h.b(F9.h.b(F9.h.b((this.l.hashCode() + I.W.a(this.f22179k, (this.f22178j.hashCode() + F9.h.b(F9.h.b(F9.h.b((this.f22174f.hashCode() + ((this.f22173e.hashCode() + J3.C.a(J3.C.a((this.f22170b.hashCode() + (this.f22169a.hashCode() * 31)) * 31, 31, this.f22171c), 31, this.f22172d)) * 31)) * 31, 31, this.f22175g), 31, this.f22176h), 31, this.f22177i)) * 31, 31)) * 31, 31, this.f22180m), 31, this.f22181n), 31, this.f22182o), 31, this.f22183p), 31, this.f22184q)) * 31, 31), 31), 31, this.f22188u), 31), 31);
        String str = this.f22190x;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.f22191y;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return C1151a.f(new StringBuilder("{WorkSpec: "), this.f22169a, '}');
    }

    public /* synthetic */ z(String str, M5.C.b bVar, String str2, String str3, androidx.work.b bVar2, androidx.work.b bVar3, long j10, long j11, long j12, C1645e c1645e, int i10, EnumC1641a enumC1641a, long j13, long j14, long j15, long j16, boolean z10, M5.A a10, int i11, long j17, int i12, int i13, String str4, Boolean bool, int i14) {
        this(str, (i14 & 2) != 0 ? M5.C.b.ENQUEUED : bVar, str2, (i14 & 8) != 0 ? OverwritingInputMerger.class.getName() : str3, (i14 & 16) != 0 ? androidx.work.b.f34062b : bVar2, (i14 & 32) != 0 ? androidx.work.b.f34062b : bVar3, (i14 & 64) != 0 ? 0L : j10, (i14 & 128) != 0 ? 0L : j11, (i14 & 256) != 0 ? 0L : j12, (i14 & 512) != 0 ? C1645e.f12254j : c1645e, (i14 & 1024) != 0 ? 0 : i10, (i14 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? EnumC1641a.EXPONENTIAL : enumC1641a, (i14 & 4096) != 0 ? 30000L : j13, (i14 & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) != 0 ? -1L : j14, (i14 & com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK) == 0 ? j15 : 0L, (32768 & i14) != 0 ? -1L : j16, (65536 & i14) != 0 ? false : z10, (131072 & i14) != 0 ? M5.A.RUN_AS_NON_EXPEDITED_WORK_REQUEST : a10, (262144 & i14) != 0 ? 0 : i11, 0, (1048576 & i14) != 0 ? Long.MAX_VALUE : j17, (2097152 & i14) != 0 ? 0 : i12, (4194304 & i14) != 0 ? -256 : i13, (8388608 & i14) != 0 ? null : str4, (i14 & 16777216) != 0 ? Boolean.FALSE : bool);
    }
}
