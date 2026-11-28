package Mf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u extends b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f12522a = 843686588413L;

    @Override // Mf.b.a
    public final long a() {
        return this.f12522a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b.a) {
            return this.f12522a == ((b.a) obj).a();
        }
        return false;
    }

    public final int hashCode() {
        long j10 = this.f12522a;
        return (((int) ((j10 >>> 32) ^ j10)) ^ 1000003) * (-721379959);
    }

    public final String toString() {
        return F9.k.b(this.f12522a, ", webViewRequestMode=0, sessionId=null}", new StringBuilder("PrepareIntegrityTokenRequest{cloudProjectNumber="));
    }
}
