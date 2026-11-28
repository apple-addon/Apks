package Mf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v extends Mf.b.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rf.o f12523a;

    public /* synthetic */ v(Rf.o r1) {
            r0 = this;
            r0.<init>()
            r0.f12523a = r1
            return
    }

    @Override // Mf.b.d
    public final java.lang.String a() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Mf.b.d
    public final java.util.Set<java.lang.Integer> b() {
            r0 = this;
            Rf.o r0 = r0.f12523a
            return r0
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r2 != r1) goto L3
            goto L1b
        L3:
            boolean r0 = r2 instanceof Mf.b.d
            if (r0 == 0) goto L1d
            Mf.b$d r2 = (Mf.b.d) r2
            java.lang.String r0 = r2.a()
            if (r0 != 0) goto L1d
            Rf.o r1 = r1.f12523a
            java.util.Set r2 = r2.b()
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L1d
        L1b:
            r1 = 1
            return r1
        L1d:
            r1 = 0
            return r1
    }

    public final int hashCode() {
            r1 = this;
            r0 = 1000003(0xf4243, float:1.401303E-39)
            int r0 = r0 * r0
            Rf.o r1 = r1.f12523a
            r1.getClass()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            Rf.o r2 = r2.f12523a
            java.lang.String r2 = r2.toString()
            java.lang.String r0 = "StandardIntegrityTokenRequest{requestHash=null, verdictOptOut="
            java.lang.String r1 = "}"
            java.lang.String r2 = F9.j.c(r0, r2, r1)
            return r2
    }
}
