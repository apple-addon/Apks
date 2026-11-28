package Nd;

import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f13384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f13385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set<e.b> f13386c;

    public c(long j10, long j11, Set set) {
        this.f13384a = j10;
        this.f13385b = j11;
        this.f13386c = set;
    }

    @Override // Nd.e.a
    public final long a() {
        return this.f13384a;
    }

    @Override // Nd.e.a
    public final Set<e.b> b() {
        return this.f13386c;
    }

    @Override // Nd.e.a
    public final long c() {
        return this.f13385b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e.a)) {
            return false;
        }
        e.a aVar = (e.a) obj;
        return this.f13384a == aVar.a() && this.f13385b == aVar.c() && this.f13386c.equals(aVar.b());
    }

    public final int hashCode() {
        long j10 = this.f13384a;
        int i10 = (((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003;
        long j11 = this.f13385b;
        return this.f13386c.hashCode() ^ ((i10 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003);
    }

    public final String toString() {
        return "ConfigValue{delta=" + this.f13384a + ", maxAllowedDelay=" + this.f13385b + ", flags=" + this.f13386c + "}";
    }
}
