package p808p1;

import p295O1.C4298l;

/* JADX INFO: renamed from: p1.q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21477q0 {

    /* JADX INFO: renamed from: c */
    public static final C21477q0 f69697c = new C21477q0(0, 0);

    /* JADX INFO: renamed from: a */
    public final long f69698a;

    /* JADX INFO: renamed from: b */
    public final long f69699b;

    public C21477q0(long j10, long j11) {
        this.f69698a = j10;
        this.f69699b = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21477q0) {
            C21477q0 c21477q0 = (C21477q0) obj;
            return C4298l.m6491b(this.f69698a, c21477q0.f69698a) && this.f69699b == c21477q0.f69699b;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f69699b) + (Long.hashCode(this.f69698a) * 31);
    }
}
