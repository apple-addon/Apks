package p143Gd;

import p118F9.C1365k;

/* JADX INFO: renamed from: Gd.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1653l extends AbstractC1663v {

    /* JADX INFO: renamed from: a */
    public final long f5434a;

    public C1653l(long j10) {
        this.f5434a = j10;
    }

    @Override // p143Gd.AbstractC1663v
    /* JADX INFO: renamed from: b */
    public final long mo2790b() {
        return this.f5434a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof AbstractC1663v) && this.f5434a == ((AbstractC1663v) obj).mo2790b();
    }

    public final int hashCode() {
        long j10 = this.f5434a;
        return ((int) ((j10 >>> 32) ^ j10)) ^ 1000003;
    }

    public final String toString() {
        return C1365k.m2298b(this.f5434a, "}", new StringBuilder("LogResponse{nextRequestWaitMillis="));
    }
}
