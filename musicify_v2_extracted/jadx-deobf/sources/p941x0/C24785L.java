package p941x0;

import kotlin.jvm.internal.C19981l;
import p170I.C2084W;

/* JADX INFO: renamed from: x0.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24785L implements Comparable<C24785L> {

    /* JADX INFO: renamed from: a */
    public final int f84387a;

    /* JADX INFO: renamed from: b */
    public final int f84388b;

    /* JADX INFO: renamed from: c */
    public final int f84389c;

    /* JADX INFO: renamed from: d */
    public final long f84390d;

    public C24785L(int i10, int i11, long j10, int i12) {
        this.f84387a = i10;
        this.f84388b = i11;
        this.f84389c = i12;
        this.f84390d = j10;
    }

    @Override // java.lang.Comparable
    public final int compareTo(C24785L c24785l) {
        return C19981l.m26527i(this.f84390d, c24785l.f84390d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C24785L)) {
            return false;
        }
        C24785L c24785l = (C24785L) obj;
        return this.f84387a == c24785l.f84387a && this.f84388b == c24785l.f84388b && this.f84389c == c24785l.f84389c && this.f84390d == c24785l.f84390d;
    }

    public final int hashCode() {
        return Long.hashCode(this.f84390d) + C2084W.m3470a(this.f84389c, C2084W.m3470a(this.f84388b, Integer.hashCode(this.f84387a) * 31, 31), 31);
    }

    public final String toString() {
        return "CalendarDate(year=" + this.f84387a + ", month=" + this.f84388b + ", dayOfMonth=" + this.f84389c + ", utcTimeMillis=" + this.f84390d + ')';
    }
}
