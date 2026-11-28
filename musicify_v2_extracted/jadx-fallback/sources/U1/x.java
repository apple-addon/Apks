package U1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class x implements U1.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.l<U1.s, kotlin.Unit> f21833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final U1.s f21834b;

    public x() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public x(p308oi.l r3) {
            r2 = this;
            r2.<init>()
            r2.f21833a = r3
            U1.s r0 = new U1.s
            r1 = 0
            r0.<init>(r1)
            r3.invoke(r0)
            r2.f21834b = r0
            return
    }

    @Override // U1.p
    public void b(U1.G r1, java.util.List r2) {
            r0 = this;
            U1.s r0 = r0.f21834b
            r0.a(r1)
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof U1.x
            if (r0 == 0) goto Lf
            U1.x r2 = (U1.x) r2
            U1.s r2 = r2.f21834b
            U1.s r1 = r1.f21834b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            return r1
        Lf:
            r1 = 0
            return r1
    }

    public final int hashCode() {
            r0 = this;
            U1.s r0 = r0.f21834b
            Y1.f r0 = r0.f21797a
            int r0 = r0.hashCode()
            return r0
    }
}
