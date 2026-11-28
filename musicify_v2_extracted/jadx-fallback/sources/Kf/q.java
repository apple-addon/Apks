package Kf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q extends Kf.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.app.Activity f11002a;

    public /* synthetic */ q(android.app.Activity r1) {
            r0 = this;
            r0.<init>()
            r0.f11002a = r1
            return
    }

    @Override // Kf.a
    public final android.app.Activity a() {
            r0 = this;
            android.app.Activity r0 = r0.f11002a
            return r0
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r2 != r1) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof Kf.a
            if (r0 == 0) goto L15
            Kf.a r2 = (Kf.a) r2
            android.app.Activity r1 = r1.f11002a
            android.app.Activity r2 = r2.a()
            boolean r1 = r1.equals(r2)
            return r1
        L15:
            r1 = 0
            return r1
    }

    public final int hashCode() {
            r1 = this;
            android.app.Activity r1 = r1.f11002a
            int r1 = r1.hashCode()
            r0 = 1000003(0xf4243, float:1.401303E-39)
            r1 = r1 ^ r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            android.app.Activity r2 = r2.f11002a
            java.lang.String r2 = r2.toString()
            java.lang.String r0 = "AgeSignalsAccessRequest{activity="
            java.lang.String r1 = "}"
            java.lang.String r2 = F9.j.c(r0, r2, r1)
            return r2
    }
}
