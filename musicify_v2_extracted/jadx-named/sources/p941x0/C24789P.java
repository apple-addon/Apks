package p941x0;

import p170I.C2084W;

/* JADX INFO: renamed from: x0.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24789P {

    /* JADX INFO: renamed from: a */
    public final int f84397a;

    /* JADX INFO: renamed from: b */
    public final int f84398b;

    /* JADX INFO: renamed from: c */
    public final int f84399c;

    /* JADX INFO: renamed from: d */
    public final int f84400d;

    /* JADX INFO: renamed from: e */
    public final long f84401e;

    /* JADX INFO: renamed from: f */
    public final long f84402f;

    public C24789P(int i10, int i11, int i12, int i13, long j10) {
        this.f84397a = i10;
        this.f84398b = i11;
        this.f84399c = i12;
        this.f84400d = i13;
        this.f84401e = j10;
        this.f84402f = ((((long) i12) * 86400000) + j10) - 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C24789P)) {
            return false;
        }
        C24789P c24789p = (C24789P) obj;
        return this.f84397a == c24789p.f84397a && this.f84398b == c24789p.f84398b && this.f84399c == c24789p.f84399c && this.f84400d == c24789p.f84400d && this.f84401e == c24789p.f84401e;
    }

    public final int hashCode() {
        return Long.hashCode(this.f84401e) + C2084W.m3470a(this.f84400d, C2084W.m3470a(this.f84399c, C2084W.m3470a(this.f84398b, Integer.hashCode(this.f84397a) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "CalendarMonth(year=" + this.f84397a + ", month=" + this.f84398b + ", numberOfDays=" + this.f84399c + ", daysFromStartOfWeekToFirstOfMonth=" + this.f84400d + ", startUtcTimeMillis=" + this.f84401e + ')';
    }
}
