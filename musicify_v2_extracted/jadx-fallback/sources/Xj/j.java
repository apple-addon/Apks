package Xj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends Nj.C {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Xj.j f26494b = null;

    static {
            Xj.j r0 = new Xj.j
            r0.<init>()
            Xj.j.f26494b = r0
            return
    }

    @Override // Nj.C
    public final void c0(p108ei.e r2, java.lang.Runnable r3) {
            r1 = this;
            Xj.c r1 = Xj.c.f26482c
            r2 = 1
            Xj.a r1 = r1.f26484b
            r0 = 0
            r1.b(r3, r2, r0)
            return
    }

    @Override // Nj.C
    public final void l0(p108ei.e r1, java.lang.Runnable r2) {
            r0 = this;
            Xj.c r0 = Xj.c.f26482c
            Xj.a r0 = r0.f26484b
            r1 = 1
            r0.b(r2, r1, r1)
            return
    }

    @Override // Nj.C
    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "Dispatchers.IO"
            return r0
    }

    @Override // Nj.C
    public final Nj.C v0(int r2, java.lang.String r3) {
            r1 = this;
            G.b.f(r2)
            int r0 = Xj.i.f26491d
            if (r2 < r0) goto L10
            if (r3 == 0) goto Lf
            Uj.r r2 = new Uj.r
            r2.<init>(r1, r3)
            return r2
        Lf:
            return r1
        L10:
            Nj.C r1 = super.v0(r2, r3)
            return r1
    }
}
