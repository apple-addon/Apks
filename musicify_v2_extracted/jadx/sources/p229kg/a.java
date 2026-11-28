package p229kg;

import F9.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f62886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f62887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f62888c;

    public a(long j10, long j11, long j12) {
        this.f62886a = j10;
        this.f62887b = j11;
        this.f62888c = j12;
    }

    @Override // p229kg.h
    public final long a() {
        return this.f62887b;
    }

    @Override // p229kg.h
    public final long b() {
        return this.f62886a;
    }

    @Override // p229kg.h
    public final long c() {
        return this.f62888c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f62886a == hVar.b() && this.f62887b == hVar.a() && this.f62888c == hVar.c();
    }

    public final int hashCode() {
        long j10 = this.f62886a;
        long j11 = this.f62887b;
        int i10 = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        long j12 = this.f62888c;
        return ((int) ((j12 >>> 32) ^ j12)) ^ i10;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("StartupTime{epochMillis=");
        sb2.append(this.f62886a);
        sb2.append(", elapsedRealtime=");
        sb2.append(this.f62887b);
        sb2.append(", uptimeMillis=");
        return k.b(this.f62888c, "}", sb2);
    }
}
