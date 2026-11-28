package p424U5;

import androidx.work.C9553b;
import androidx.work.OverwritingInputMerger;
import com.google.android.exoplayer2.C16311C;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p003A3.C0051f;
import p118F9.C1362h;
import p118F9.C1363i;
import p118F9.C1364j;
import p150H.C1787a;
import p170I.C2084W;
import p195J3.C2448C;
import p258M5.AbstractC3639r;
import p258M5.C3615C;
import p258M5.C3626e;
import p258M5.EnumC3613A;
import p258M5.EnumC3622a;

/* JADX INFO: renamed from: U5.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6665z {

    /* JADX INFO: renamed from: z */
    public static final C0051f f22451z;

    /* JADX INFO: renamed from: a */
    public final String f22452a;

    /* JADX INFO: renamed from: b */
    public C3615C.b f22453b;

    /* JADX INFO: renamed from: c */
    public final String f22454c;

    /* JADX INFO: renamed from: d */
    public final String f22455d;

    /* JADX INFO: renamed from: e */
    public C9553b f22456e;

    /* JADX INFO: renamed from: f */
    public final C9553b f22457f;

    /* JADX INFO: renamed from: g */
    public long f22458g;

    /* JADX INFO: renamed from: h */
    public long f22459h;

    /* JADX INFO: renamed from: i */
    public long f22460i;

    /* JADX INFO: renamed from: j */
    public C3626e f22461j;

    /* JADX INFO: renamed from: k */
    public final int f22462k;

    /* JADX INFO: renamed from: l */
    public final EnumC3622a f22463l;

    /* JADX INFO: renamed from: m */
    public final long f22464m;

    /* JADX INFO: renamed from: n */
    public long f22465n;

    /* JADX INFO: renamed from: o */
    public final long f22466o;

    /* JADX INFO: renamed from: p */
    public final long f22467p;

    /* JADX INFO: renamed from: q */
    public boolean f22468q;

    /* JADX INFO: renamed from: r */
    public final EnumC3613A f22469r;

    /* JADX INFO: renamed from: s */
    public final int f22470s;

    /* JADX INFO: renamed from: t */
    public final int f22471t;

    /* JADX INFO: renamed from: u */
    public long f22472u;

    /* JADX INFO: renamed from: v */
    public int f22473v;

    /* JADX INFO: renamed from: w */
    public final int f22474w;

    /* JADX INFO: renamed from: x */
    public String f22475x;

    /* JADX INFO: renamed from: y */
    public final Boolean f22476y;

    /* JADX INFO: renamed from: U5.z$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static long m9025a(boolean z10, int i10, EnumC3622a backoffPolicy, long j10, long j11, int i11, boolean z11, long j12, long j13, long j14, long j15) {
            C19981l.m26525g(backoffPolicy, "backoffPolicy");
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
                long jScalb = backoffPolicy == EnumC3622a.LINEAR ? j10 * ((long) i10) : (long) Math.scalb(j10, i10 - 1);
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

    /* JADX INFO: renamed from: U5.z$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public String f22477a;

        /* JADX INFO: renamed from: b */
        public C3615C.b f22478b;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return C19981l.m26521c(this.f22477a, bVar.f22477a) && this.f22478b == bVar.f22478b;
        }

        public final int hashCode() {
            return this.f22478b.hashCode() + (this.f22477a.hashCode() * 31);
        }

        public final String toString() {
            return "IdAndState(id=" + this.f22477a + ", state=" + this.f22478b + ')';
        }
    }

    /* JADX INFO: renamed from: U5.z$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final String f22479a;

        /* JADX INFO: renamed from: b */
        public final C3615C.b f22480b;

        /* JADX INFO: renamed from: c */
        public final C9553b f22481c;

        /* JADX INFO: renamed from: d */
        public final long f22482d;

        /* JADX INFO: renamed from: e */
        public final long f22483e;

        /* JADX INFO: renamed from: f */
        public final long f22484f;

        /* JADX INFO: renamed from: g */
        public final C3626e f22485g;

        /* JADX INFO: renamed from: h */
        public final int f22486h;

        /* JADX INFO: renamed from: i */
        public final EnumC3622a f22487i;

        /* JADX INFO: renamed from: j */
        public final long f22488j;

        /* JADX INFO: renamed from: k */
        public final long f22489k;

        /* JADX INFO: renamed from: l */
        public final int f22490l;

        /* JADX INFO: renamed from: m */
        public final int f22491m;

        /* JADX INFO: renamed from: n */
        public final long f22492n;

        /* JADX INFO: renamed from: o */
        public final int f22493o;

        /* JADX INFO: renamed from: p */
        public final List<String> f22494p;

        /* JADX INFO: renamed from: q */
        public final List<C9553b> f22495q;

        public c(String id2, C3615C.b state, C9553b output, long j10, long j11, long j12, C3626e c3626e, int i10, EnumC3622a backoffPolicy, long j13, long j14, int i11, int i12, long j15, int i13, List<String> list, List<C9553b> list2) {
            C19981l.m26525g(id2, "id");
            C19981l.m26525g(state, "state");
            C19981l.m26525g(output, "output");
            C19981l.m26525g(backoffPolicy, "backoffPolicy");
            this.f22479a = id2;
            this.f22480b = state;
            this.f22481c = output;
            this.f22482d = j10;
            this.f22483e = j11;
            this.f22484f = j12;
            this.f22485g = c3626e;
            this.f22486h = i10;
            this.f22487i = backoffPolicy;
            this.f22488j = j13;
            this.f22489k = j14;
            this.f22490l = i11;
            this.f22491m = i12;
            this.f22492n = j15;
            this.f22493o = i13;
            this.f22494p = list;
            this.f22495q = list2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return C19981l.m26521c(this.f22479a, cVar.f22479a) && this.f22480b == cVar.f22480b && C19981l.m26521c(this.f22481c, cVar.f22481c) && this.f22482d == cVar.f22482d && this.f22483e == cVar.f22483e && this.f22484f == cVar.f22484f && C19981l.m26521c(this.f22485g, cVar.f22485g) && this.f22486h == cVar.f22486h && this.f22487i == cVar.f22487i && this.f22488j == cVar.f22488j && this.f22489k == cVar.f22489k && this.f22490l == cVar.f22490l && this.f22491m == cVar.f22491m && this.f22492n == cVar.f22492n && this.f22493o == cVar.f22493o && C19981l.m26521c(this.f22494p, cVar.f22494p) && C19981l.m26521c(this.f22495q, cVar.f22495q);
        }

        public final int hashCode() {
            return this.f22495q.hashCode() + C1363i.m2293d(C2084W.m3470a(this.f22493o, C1362h.m2292b(C2084W.m3470a(this.f22491m, C2084W.m3470a(this.f22490l, C1362h.m2292b(C1362h.m2292b((this.f22487i.hashCode() + C2084W.m3470a(this.f22486h, (this.f22485g.hashCode() + C1362h.m2292b(C1362h.m2292b(C1362h.m2292b((this.f22481c.hashCode() + ((this.f22480b.hashCode() + (this.f22479a.hashCode() * 31)) * 31)) * 31, 31, this.f22482d), 31, this.f22483e), 31, this.f22484f)) * 31, 31)) * 31, 31, this.f22488j), 31, this.f22489k), 31), 31), 31, this.f22492n), 31), 31, this.f22494p);
        }

        public final String toString() {
            return "WorkInfoPojo(id=" + this.f22479a + ", state=" + this.f22480b + ", output=" + this.f22481c + ", initialDelay=" + this.f22482d + ", intervalDuration=" + this.f22483e + ", flexDuration=" + this.f22484f + ", constraints=" + this.f22485g + ", runAttemptCount=" + this.f22486h + ", backoffPolicy=" + this.f22487i + ", backoffDelayDuration=" + this.f22488j + ", lastEnqueueTime=" + this.f22489k + ", periodCount=" + this.f22490l + ", generation=" + this.f22491m + ", nextScheduleTimeOverride=" + this.f22492n + ", stopReason=" + this.f22493o + ", tags=" + this.f22494p + ", progress=" + this.f22495q + ')';
        }
    }

    static {
        C19981l.m26524f(AbstractC3639r.m5644b("WorkSpec"), "tagWithPrefix(...)");
        f22451z = new C0051f(3);
    }

    public C6665z(String id2, C3615C.b state, String workerClassName, String inputMergerClassName, C9553b input, C9553b output, long j10, long j11, long j12, C3626e constraints, int i10, EnumC3622a backoffPolicy, long j13, long j14, long j15, long j16, boolean z10, EnumC3613A outOfQuotaPolicy, int i11, int i12, long j17, int i13, int i14, String str, Boolean bool) {
        C19981l.m26525g(id2, "id");
        C19981l.m26525g(state, "state");
        C19981l.m26525g(workerClassName, "workerClassName");
        C19981l.m26525g(inputMergerClassName, "inputMergerClassName");
        C19981l.m26525g(input, "input");
        C19981l.m26525g(output, "output");
        C19981l.m26525g(constraints, "constraints");
        C19981l.m26525g(backoffPolicy, "backoffPolicy");
        C19981l.m26525g(outOfQuotaPolicy, "outOfQuotaPolicy");
        this.f22452a = id2;
        this.f22453b = state;
        this.f22454c = workerClassName;
        this.f22455d = inputMergerClassName;
        this.f22456e = input;
        this.f22457f = output;
        this.f22458g = j10;
        this.f22459h = j11;
        this.f22460i = j12;
        this.f22461j = constraints;
        this.f22462k = i10;
        this.f22463l = backoffPolicy;
        this.f22464m = j13;
        this.f22465n = j14;
        this.f22466o = j15;
        this.f22467p = j16;
        this.f22468q = z10;
        this.f22469r = outOfQuotaPolicy;
        this.f22470s = i11;
        this.f22471t = i12;
        this.f22472u = j17;
        this.f22473v = i13;
        this.f22474w = i14;
        this.f22475x = str;
        this.f22476y = bool;
    }

    /* JADX INFO: renamed from: b */
    public static C6665z m9022b(C6665z c6665z, String str, C3615C.b bVar, String str2, C9553b c9553b, int i10, long j10, int i11, int i12, long j11, int i13, int i14) {
        String id2 = (i14 & 1) != 0 ? c6665z.f22452a : str;
        C3615C.b state = (i14 & 2) != 0 ? c6665z.f22453b : bVar;
        String workerClassName = (i14 & 4) != 0 ? c6665z.f22454c : str2;
        String inputMergerClassName = c6665z.f22455d;
        C9553b input = (i14 & 16) != 0 ? c6665z.f22456e : c9553b;
        C9553b output = c6665z.f22457f;
        long j12 = c6665z.f22458g;
        long j13 = c6665z.f22459h;
        long j14 = c6665z.f22460i;
        C3626e constraints = c6665z.f22461j;
        int i15 = (i14 & 1024) != 0 ? c6665z.f22462k : i10;
        EnumC3622a backoffPolicy = c6665z.f22463l;
        long j15 = c6665z.f22464m;
        long j16 = (i14 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0 ? c6665z.f22465n : j10;
        long j17 = c6665z.f22466o;
        long j18 = c6665z.f22467p;
        boolean z10 = c6665z.f22468q;
        EnumC3613A outOfQuotaPolicy = c6665z.f22469r;
        int i16 = (i14 & 262144) != 0 ? c6665z.f22470s : i11;
        int i17 = (i14 & 524288) != 0 ? c6665z.f22471t : i12;
        long j19 = (i14 & 1048576) != 0 ? c6665z.f22472u : j11;
        int i18 = (i14 & 2097152) != 0 ? c6665z.f22473v : i13;
        int i19 = c6665z.f22474w;
        String str3 = c6665z.f22475x;
        Boolean bool = c6665z.f22476y;
        c6665z.getClass();
        C19981l.m26525g(id2, "id");
        C19981l.m26525g(state, "state");
        C19981l.m26525g(workerClassName, "workerClassName");
        C19981l.m26525g(inputMergerClassName, "inputMergerClassName");
        C19981l.m26525g(input, "input");
        C19981l.m26525g(output, "output");
        C19981l.m26525g(constraints, "constraints");
        C19981l.m26525g(backoffPolicy, "backoffPolicy");
        C19981l.m26525g(outOfQuotaPolicy, "outOfQuotaPolicy");
        return new C6665z(id2, state, workerClassName, inputMergerClassName, input, output, j12, j13, j14, constraints, i15, backoffPolicy, j15, j16, j17, j18, z10, outOfQuotaPolicy, i16, i17, j19, i18, i19, str3, bool);
    }

    /* JADX INFO: renamed from: a */
    public final long m9023a() {
        return a.m9025a(this.f22453b == C3615C.b.ENQUEUED && this.f22462k > 0, this.f22462k, this.f22463l, this.f22464m, this.f22465n, this.f22470s, m9024c(), this.f22458g, this.f22460i, this.f22459h, this.f22472u);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m9024c() {
        return this.f22459h != 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6665z)) {
            return false;
        }
        C6665z c6665z = (C6665z) obj;
        return C19981l.m26521c(this.f22452a, c6665z.f22452a) && this.f22453b == c6665z.f22453b && C19981l.m26521c(this.f22454c, c6665z.f22454c) && C19981l.m26521c(this.f22455d, c6665z.f22455d) && C19981l.m26521c(this.f22456e, c6665z.f22456e) && C19981l.m26521c(this.f22457f, c6665z.f22457f) && this.f22458g == c6665z.f22458g && this.f22459h == c6665z.f22459h && this.f22460i == c6665z.f22460i && C19981l.m26521c(this.f22461j, c6665z.f22461j) && this.f22462k == c6665z.f22462k && this.f22463l == c6665z.f22463l && this.f22464m == c6665z.f22464m && this.f22465n == c6665z.f22465n && this.f22466o == c6665z.f22466o && this.f22467p == c6665z.f22467p && this.f22468q == c6665z.f22468q && this.f22469r == c6665z.f22469r && this.f22470s == c6665z.f22470s && this.f22471t == c6665z.f22471t && this.f22472u == c6665z.f22472u && this.f22473v == c6665z.f22473v && this.f22474w == c6665z.f22474w && C19981l.m26521c(this.f22475x, c6665z.f22475x) && C19981l.m26521c(this.f22476y, c6665z.f22476y);
    }

    public final int hashCode() {
        int iM3470a = C2084W.m3470a(this.f22474w, C2084W.m3470a(this.f22473v, C1362h.m2292b(C2084W.m3470a(this.f22471t, C2084W.m3470a(this.f22470s, (this.f22469r.hashCode() + C1364j.m2296b(C1362h.m2292b(C1362h.m2292b(C1362h.m2292b(C1362h.m2292b((this.f22463l.hashCode() + C2084W.m3470a(this.f22462k, (this.f22461j.hashCode() + C1362h.m2292b(C1362h.m2292b(C1362h.m2292b((this.f22457f.hashCode() + ((this.f22456e.hashCode() + C2448C.m3853a(C2448C.m3853a((this.f22453b.hashCode() + (this.f22452a.hashCode() * 31)) * 31, 31, this.f22454c), 31, this.f22455d)) * 31)) * 31, 31, this.f22458g), 31, this.f22459h), 31, this.f22460i)) * 31, 31)) * 31, 31, this.f22464m), 31, this.f22465n), 31, this.f22466o), 31, this.f22467p), 31, this.f22468q)) * 31, 31), 31), 31, this.f22472u), 31), 31);
        String str = this.f22475x;
        int iHashCode = (iM3470a + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.f22476y;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return C1787a.m3020f(new StringBuilder("{WorkSpec: "), this.f22452a, '}');
    }

    public /* synthetic */ C6665z(String str, C3615C.b bVar, String str2, String str3, C9553b c9553b, C9553b c9553b2, long j10, long j11, long j12, C3626e c3626e, int i10, EnumC3622a enumC3622a, long j13, long j14, long j15, long j16, boolean z10, EnumC3613A enumC3613A, int i11, long j17, int i12, int i13, String str4, Boolean bool, int i14) {
        this(str, (i14 & 2) != 0 ? C3615C.b.ENQUEUED : bVar, str2, (i14 & 8) != 0 ? OverwritingInputMerger.class.getName() : str3, (i14 & 16) != 0 ? C9553b.f34583b : c9553b, (i14 & 32) != 0 ? C9553b.f34583b : c9553b2, (i14 & 64) != 0 ? 0L : j10, (i14 & 128) != 0 ? 0L : j11, (i14 & 256) != 0 ? 0L : j12, (i14 & 512) != 0 ? C3626e.f12406j : c3626e, (i14 & 1024) != 0 ? 0 : i10, (i14 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? EnumC3622a.EXPONENTIAL : enumC3622a, (i14 & 4096) != 0 ? 30000L : j13, (i14 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0 ? -1L : j14, (i14 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) == 0 ? j15 : 0L, (32768 & i14) != 0 ? -1L : j16, (65536 & i14) != 0 ? false : z10, (131072 & i14) != 0 ? EnumC3613A.RUN_AS_NON_EXPEDITED_WORK_REQUEST : enumC3613A, (262144 & i14) != 0 ? 0 : i11, 0, (1048576 & i14) != 0 ? Long.MAX_VALUE : j17, (2097152 & i14) != 0 ? 0 : i12, (4194304 & i14) != 0 ? -256 : i13, (8388608 & i14) != 0 ? null : str4, (i14 & 16777216) != 0 ? Boolean.FALSE : bool);
    }
}
