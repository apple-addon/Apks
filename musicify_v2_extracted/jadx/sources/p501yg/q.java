package p501yg;

import F9.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q extends F.e.d.a.b.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f85574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f85575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f85576c;

    public q(String str, String str2, long j10) {
        this.f85574a = str;
        this.f85575b = str2;
        this.f85576c = j10;
    }

    @Override // yg.F.e.d.a.b.c
    public final long a() {
        return this.f85576c;
    }

    @Override // yg.F.e.d.a.b.c
    public final String b() {
        return this.f85575b;
    }

    @Override // yg.F.e.d.a.b.c
    public final String c() {
        return this.f85574a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof F.e.d.a.b.c)) {
            return false;
        }
        F.e.d.a.b.c cVar = (F.e.d.a.b.c) obj;
        return this.f85574a.equals(cVar.c()) && this.f85575b.equals(cVar.b()) && this.f85576c == cVar.a();
    }

    public final int hashCode() {
        int iHashCode = (((this.f85574a.hashCode() ^ 1000003) * 1000003) ^ this.f85575b.hashCode()) * 1000003;
        long j10 = this.f85576c;
        return ((int) ((j10 >>> 32) ^ j10)) ^ iHashCode;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Signal{name=");
        sb2.append(this.f85574a);
        sb2.append(", code=");
        sb2.append(this.f85575b);
        sb2.append(", address=");
        return k.b(this.f85576c, "}", sb2);
    }
}
