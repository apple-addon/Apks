package Mf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u extends Mf.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f12522a;

    public /* synthetic */ u() {
            r2 = this;
            r2.<init>()
            r0 = 843686588413(0xc46fa3affd, double:4.16836559192E-312)
            r2.f12522a = r0
            return
    }

    @Override // Mf.b.a
    public final long a() {
            r2 = this;
            long r0 = r2.f12522a
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L3
            goto L13
        L3:
            boolean r0 = r3 instanceof Mf.b.a
            if (r0 == 0) goto L15
            Mf.b$a r3 = (Mf.b.a) r3
            long r0 = r3.a()
            long r2 = r2.f12522a
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 != 0) goto L15
        L13:
            r2 = 1
            return r2
        L15:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r5 = this;
            r0 = 32
            long r1 = r5.f12522a
            long r3 = r1 >>> r0
            long r0 = r3 ^ r1
            int r5 = (int) r0
            r0 = 1000003(0xf4243, float:1.401303E-39)
            r5 = r5 ^ r0
            r0 = -721379959(0xffffffffd5009d89, float:-8.838381E12)
            int r5 = r5 * r0
            return r5
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PrepareIntegrityTokenRequest{cloudProjectNumber="
            r0.<init>(r1)
            long r1 = r3.f12522a
            java.lang.String r3 = ", webViewRequestMode=0, sessionId=null}"
            java.lang.String r3 = F9.k.b(r1, r3, r0)
            return r3
    }
}
