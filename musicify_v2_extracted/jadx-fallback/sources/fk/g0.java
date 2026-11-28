package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g0 implements p088dk.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f58315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p088dk.d f58316b;

    public g0(java.lang.String r2, p088dk.d r3) {
            r1 = this;
            java.lang.String r0 = "kind"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f58315a = r2
            r1.f58316b = r3
            return
    }

    public final void a() {
            r3 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Primitive descriptor "
            r1.<init>(r2)
            java.lang.String r3 = r3.f58315a
            java.lang.String r2 = " does not have elements"
            java.lang.String r3 = J3.B.a(r1, r3, r2)
            r0.<init>(r3)
            throw r0
    }

    @Override // p088dk.e
    public final int c(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.a()
            r1 = 0
            throw r1
    }

    @Override // p088dk.e
    public final int d() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p088dk.e
    public final java.lang.String e(int r1) {
            r0 = this;
            r0.a()
            r0 = 0
            throw r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof fk.g0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            fk.g0 r5 = (fk.g0) r5
            java.lang.String r1 = r5.f58315a
            java.lang.String r3 = r4.f58315a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 == 0) goto L21
            dk.d r5 = r5.f58316b
            dk.d r4 = r4.f58316b
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 == 0) goto L21
            return r0
        L21:
            return r2
    }

    @Override // p088dk.e
    public final java.util.List<java.lang.annotation.Annotation> f(int r1) {
            r0 = this;
            r0.a()
            r0 = 0
            throw r0
    }

    @Override // p088dk.e
    public final p088dk.e g(int r1) {
            r0 = this;
            r0.a()
            r0 = 0
            throw r0
    }

    @Override // p088dk.e
    public final p088dk.i getKind() {
            r0 = this;
            dk.d r0 = r0.f58316b
            return r0
    }

    @Override // p088dk.e
    public final java.lang.String h() {
            r0 = this;
            java.lang.String r0 = r0.f58315a
            return r0
    }

    public final int hashCode() {
            r1 = this;
            java.lang.String r0 = r1.f58315a
            int r0 = r0.hashCode()
            dk.d r1 = r1.f58316b
            int r1 = r1.hashCode()
            int r1 = r1 * 31
            int r1 = r1 + r0
            return r1
    }

    @Override // p088dk.e
    public final boolean i(int r1) {
            r0 = this;
            r0.a()
            r0 = 0
            throw r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PrimitiveDescriptor("
            r0.<init>(r1)
            java.lang.String r2 = r2.f58315a
            r1 = 41
            java.lang.String r2 = H.C1151a.f(r0, r2, r1)
            return r2
    }
}
