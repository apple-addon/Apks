package p446w0;

import F9.h;
import V0.C2558y;

/* JADX INFO: renamed from: w0.b2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6375b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f78944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f78945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f78946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f78947d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f78948e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f78949f;

    public C6375b2(long j10, long j11, long j12, long j13, long j14, long j15) {
        this.f78944a = j10;
        this.f78945b = j11;
        this.f78946c = j12;
        this.f78947d = j13;
        this.f78948e = j14;
        this.f78949f = j15;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C6375b2)) {
            return false;
        }
        C6375b2 c6375b2 = (C6375b2) obj;
        return C2558y.c(this.f78944a, c6375b2.f78944a) && C2558y.c(this.f78945b, c6375b2.f78945b) && C2558y.c(this.f78946c, c6375b2.f78946c) && C2558y.c(this.f78947d, c6375b2.f78947d) && C2558y.c(this.f78948e, c6375b2.f78948e) && C2558y.c(this.f78949f, c6375b2.f78949f);
    }

    public final int hashCode() {
        int i10 = C2558y.f23312j;
        return Long.hashCode(this.f78949f) + h.b(h.b(h.b(h.b(Long.hashCode(this.f78944a) * 31, 31, this.f78945b), 31, this.f78946c), 31, this.f78947d), 31, this.f78948e);
    }
}
