package p312p1;

import O1.l;

/* JADX INFO: renamed from: p1.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5679q0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C5679q0 f68010c = new C5679q0(0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f68011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f68012b;

    public C5679q0(long j10, long j11) {
        this.f68011a = j10;
        this.f68012b = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C5679q0) {
            C5679q0 c5679q0 = (C5679q0) obj;
            return l.b(this.f68011a, c5679q0.f68011a) && this.f68012b == c5679q0.f68012b;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f68012b) + (Long.hashCode(this.f68011a) * 31);
    }
}
