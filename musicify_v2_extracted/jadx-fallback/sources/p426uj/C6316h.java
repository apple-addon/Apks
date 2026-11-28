package p426uj;

/* JADX INFO: renamed from: uj.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6316h extends p426uj.U<p426uj.C6316h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fi.g f77053a;

    public C6316h(Fi.g r2) {
            r1 = this;
            java.lang.String r0 = "annotations"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f77053a = r2
            return
    }

    @Override // p426uj.U
    public final p426uj.C6316h a(p426uj.U r2) {
            r1 = this;
            uj.h r2 = (p426uj.C6316h) r2
            if (r2 != 0) goto L5
            return r1
        L5:
            uj.h r0 = new uj.h
            Fi.g r1 = r1.f77053a
            Fi.g r2 = r2.f77053a
            Fi.g r1 = Fi.i.e(r1, r2)
            r0.<init>(r1)
            return r0
    }

    @Override // p426uj.U
    public final p445vi.d<? extends p426uj.C6316h> b() {
            r1 = this;
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<uj.h> r0 = p426uj.C6316h.class
            vi.d r1 = r1.b(r0)
            return r1
    }

    @Override // p426uj.U
    public final p426uj.C6316h c(p426uj.U r1) {
            r0 = this;
            uj.h r1 = (p426uj.C6316h) r1
            boolean r1 = kotlin.jvm.internal.l.c(r1, r0)
            if (r1 == 0) goto L9
            return r0
        L9:
            r0 = 0
            return r0
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof p426uj.C6316h
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            uj.h r2 = (p426uj.C6316h) r2
            Fi.g r2 = r2.f77053a
            Fi.g r1 = r1.f77053a
            boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
            return r1
    }

    public final int hashCode() {
            r0 = this;
            Fi.g r0 = r0.f77053a
            int r0 = r0.hashCode()
            return r0
    }
}
