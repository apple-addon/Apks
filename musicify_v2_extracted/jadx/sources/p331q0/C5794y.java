package p331q0;

import F9.h;
import V0.C2558y;

/* JADX INFO: renamed from: q0.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5794y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f69339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f69340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f69341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f69342d;

    public C5794y(long j10, long j11, long j12, long j13) {
        this.f69339a = j10;
        this.f69340b = j11;
        this.f69341c = j12;
        this.f69342d = j13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C5794y.class != obj.getClass()) {
            return false;
        }
        C5794y c5794y = (C5794y) obj;
        return C2558y.c(this.f69339a, c5794y.f69339a) && C2558y.c(this.f69340b, c5794y.f69340b) && C2558y.c(this.f69341c, c5794y.f69341c) && C2558y.c(this.f69342d, c5794y.f69342d);
    }

    public final int hashCode() {
        int i10 = C2558y.f23312j;
        return Long.hashCode(this.f69342d) + h.b(h.b(Long.hashCode(this.f69339a) * 31, 31, this.f69340b), 31, this.f69341c);
    }
}
