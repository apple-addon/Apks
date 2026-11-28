package p920w0;

import p118F9.C1362h;
import p438V0.C7017y;

/* JADX INFO: renamed from: w0.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23871B {

    /* JADX INFO: renamed from: a */
    public final long f79734a;

    /* JADX INFO: renamed from: b */
    public final long f79735b;

    /* JADX INFO: renamed from: c */
    public final long f79736c;

    /* JADX INFO: renamed from: d */
    public final long f79737d;

    public C23871B(long j10, long j11, long j12, long j13) {
        this.f79734a = j10;
        this.f79735b = j11;
        this.f79736c = j12;
        this.f79737d = j13;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C23871B m30261b(C23871B c23871b, long j10, long j11, int i10) {
        if ((i10 & 2) != 0) {
            j11 = c23871b.f79735b;
        }
        return c23871b.m30262a(j10, j11, c23871b.f79736c, c23871b.f79737d);
    }

    /* JADX INFO: renamed from: a */
    public final C23871B m30262a(long j10, long j11, long j12, long j13) {
        return new C23871B(j10 != 16 ? j10 : this.f79734a, j11 != 16 ? j11 : this.f79735b, j12 != 16 ? j12 : this.f79736c, j13 != 16 ? j13 : this.f79737d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C23871B)) {
            return false;
        }
        C23871B c23871b = (C23871B) obj;
        return C7017y.m9470c(this.f79734a, c23871b.f79734a) && C7017y.m9470c(this.f79735b, c23871b.f79735b) && C7017y.m9470c(this.f79736c, c23871b.f79736c) && C7017y.m9470c(this.f79737d, c23871b.f79737d);
    }

    public final int hashCode() {
        int i10 = C7017y.f23613j;
        return Long.hashCode(this.f79737d) + C1362h.m2292b(C1362h.m2292b(Long.hashCode(this.f79734a) * 31, 31, this.f79735b), 31, this.f79736c);
    }
}
