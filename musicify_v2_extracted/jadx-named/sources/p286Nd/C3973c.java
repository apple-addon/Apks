package p286Nd;

import java.util.Set;

/* JADX INFO: renamed from: Nd.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3973c extends AbstractC3975e.a {

    /* JADX INFO: renamed from: a */
    public final long f13554a;

    /* JADX INFO: renamed from: b */
    public final long f13555b;

    /* JADX INFO: renamed from: c */
    public final Set<AbstractC3975e.b> f13556c;

    public C3973c(long j10, long j11, Set set) {
        this.f13554a = j10;
        this.f13555b = j11;
        this.f13556c = set;
    }

    @Override // p286Nd.AbstractC3975e.a
    /* JADX INFO: renamed from: a */
    public final long mo6062a() {
        return this.f13554a;
    }

    @Override // p286Nd.AbstractC3975e.a
    /* JADX INFO: renamed from: b */
    public final Set<AbstractC3975e.b> mo6063b() {
        return this.f13556c;
    }

    @Override // p286Nd.AbstractC3975e.a
    /* JADX INFO: renamed from: c */
    public final long mo6064c() {
        return this.f13555b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC3975e.a)) {
            return false;
        }
        AbstractC3975e.a aVar = (AbstractC3975e.a) obj;
        return this.f13554a == aVar.mo6062a() && this.f13555b == aVar.mo6064c() && this.f13556c.equals(aVar.mo6063b());
    }

    public final int hashCode() {
        long j10 = this.f13554a;
        int i10 = (((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003;
        long j11 = this.f13555b;
        return this.f13556c.hashCode() ^ ((i10 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003);
    }

    public final String toString() {
        return "ConfigValue{delta=" + this.f13554a + ", maxAllowedDelay=" + this.f13555b + ", flags=" + this.f13556c + "}";
    }
}
