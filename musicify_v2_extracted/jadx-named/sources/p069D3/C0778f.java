package p069D3;

import p512Yf.C7993c;
import p987z3.C25747z;

/* JADX INFO: renamed from: D3.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0778f implements C25747z.a {

    /* JADX INFO: renamed from: a */
    public final long f2553a;

    /* JADX INFO: renamed from: b */
    public final long f2554b;

    /* JADX INFO: renamed from: c */
    public final long f2555c;

    public C0778f(long j10, long j11, long j12) {
        this.f2553a = j10;
        this.f2554b = j11;
        this.f2555c = j12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0778f)) {
            return false;
        }
        C0778f c0778f = (C0778f) obj;
        return this.f2553a == c0778f.f2553a && this.f2554b == c0778f.f2554b && this.f2555c == c0778f.f2555c;
    }

    public final int hashCode() {
        return C7993c.m10457b(this.f2555c) + ((C7993c.m10457b(this.f2554b) + ((C7993c.m10457b(this.f2553a) + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.f2553a + ", modification time=" + this.f2554b + ", timescale=" + this.f2555c;
    }
}
