package p446w0;

import F9.h;
import V0.C2558y;

/* JADX INFO: renamed from: w0.x3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6529x3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f79963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f79964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f79965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f79966d;

    public C6529x3(long j10, long j11, long j12, long j13) {
        this.f79963a = j10;
        this.f79964b = j11;
        this.f79965c = j12;
        this.f79966d = j13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C6529x3)) {
            return false;
        }
        C6529x3 c6529x3 = (C6529x3) obj;
        return C2558y.c(this.f79963a, c6529x3.f79963a) && C2558y.c(this.f79964b, c6529x3.f79964b) && C2558y.c(this.f79965c, c6529x3.f79965c) && C2558y.c(this.f79966d, c6529x3.f79966d);
    }

    public final int hashCode() {
        int i10 = C2558y.f23312j;
        return Long.hashCode(this.f79966d) + h.b(h.b(Long.hashCode(this.f79963a) * 31, 31, this.f79964b), 31, this.f79965c);
    }
}
