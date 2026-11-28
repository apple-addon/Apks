package Je;

/* JADX INFO: renamed from: Je.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1508k extends Je.AbstractC1506i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p519ze.C7096l f9355a;

    public C1508k(p519ze.C7096l r1) {
            r0 = this;
            r0.<init>()
            r0.f9355a = r1
            return
    }

    @Override // Je.AbstractC1506i
    public final java.lang.Object a() {
            r0 = this;
            ze.l r0 = r0.f9355a
            return r0
    }

    @Override // Je.AbstractC1506i
    public final boolean b() {
            r0 = this;
            r0 = 1
            return r0
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof Je.C1508k
            if (r0 == 0) goto Lf
            Je.k r2 = (Je.C1508k) r2
            ze.l r1 = r1.f9355a
            ze.l r2 = r2.f9355a
            boolean r1 = r1.equals(r2)
            return r1
        Lf:
            r1 = 0
            return r1
    }

    public final int hashCode() {
            r1 = this;
            ze.l r1 = r1.f9355a
            int r1 = r1.hashCode()
            r0 = 1502476572(0x598df91c, float:4.995234E15)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            ze.l r2 = r2.f9355a
            java.lang.String r2 = r2.toString()
            java.lang.String r0 = "Optional.of("
            java.lang.String r1 = ")"
            java.lang.String r2 = F9.j.c(r0, r2, r1)
            return r2
    }
}
