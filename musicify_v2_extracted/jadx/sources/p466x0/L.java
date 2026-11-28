package p466x0;

import I.W;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class L implements Comparable<L> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f82542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f82543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f82544c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f82545d;

    public L(int i10, int i11, long j10, int i12) {
        this.f82542a = i10;
        this.f82543b = i11;
        this.f82544c = i12;
        this.f82545d = j10;
    }

    @Override // java.lang.Comparable
    public final int compareTo(L l) {
        return l.i(this.f82545d, l.f82545d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L)) {
            return false;
        }
        L l = (L) obj;
        return this.f82542a == l.f82542a && this.f82543b == l.f82543b && this.f82544c == l.f82544c && this.f82545d == l.f82545d;
    }

    public final int hashCode() {
        return Long.hashCode(this.f82545d) + W.a(this.f82544c, W.a(this.f82543b, Integer.hashCode(this.f82542a) * 31, 31), 31);
    }

    public final String toString() {
        return "CalendarDate(year=" + this.f82542a + ", month=" + this.f82543b + ", dayOfMonth=" + this.f82544c + ", utcTimeMillis=" + this.f82545d + ')';
    }
}
