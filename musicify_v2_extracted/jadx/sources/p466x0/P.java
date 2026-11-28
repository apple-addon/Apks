package p466x0;

import I.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f82552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f82553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f82554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f82555d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f82556e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f82557f;

    public P(int i10, int i11, int i12, int i13, long j10) {
        this.f82552a = i10;
        this.f82553b = i11;
        this.f82554c = i12;
        this.f82555d = i13;
        this.f82556e = j10;
        this.f82557f = ((((long) i12) * 86400000) + j10) - 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P)) {
            return false;
        }
        P p8 = (P) obj;
        return this.f82552a == p8.f82552a && this.f82553b == p8.f82553b && this.f82554c == p8.f82554c && this.f82555d == p8.f82555d && this.f82556e == p8.f82556e;
    }

    public final int hashCode() {
        return Long.hashCode(this.f82556e) + W.a(this.f82555d, W.a(this.f82554c, W.a(this.f82553b, Integer.hashCode(this.f82552a) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "CalendarMonth(year=" + this.f82552a + ", month=" + this.f82553b + ", numberOfDays=" + this.f82554c + ", daysFromStartOfWeekToFirstOfMonth=" + this.f82555d + ", startUtcTimeMillis=" + this.f82556e + ')';
    }
}
