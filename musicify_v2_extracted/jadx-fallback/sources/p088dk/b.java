package p088dk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements p088dk.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p088dk.f f56947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p445vi.d<?> f56948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f56949c;

    public b(p088dk.f r2, p445vi.d r3) {
            r1 = this;
            java.lang.String r0 = "kClass"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f56947a = r2
            r1.f56948b = r3
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = r2.f56961a
            r0.append(r2)
            r2 = 60
            r0.append(r2)
            java.lang.String r2 = r3.i()
            r0.append(r2)
            r2 = 62
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            r1.f56949c = r2
            return
    }

    @Override // p088dk.e
    public final boolean b() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p088dk.e
    public final int c(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            dk.f r1 = r1.f56947a
            int r1 = r1.c(r2)
            return r1
    }

    @Override // p088dk.e
    public final int d() {
            r0 = this;
            dk.f r0 = r0.f56947a
            int r0 = r0.f56963c
            return r0
    }

    @Override // p088dk.e
    public final java.lang.String e(int r1) {
            r0 = this;
            dk.f r0 = r0.f56947a
            java.lang.String[] r0 = r0.f56966f
            r0 = r0[r1]
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof p088dk.b
            if (r0 == 0) goto L7
            dk.b r3 = (p088dk.b) r3
            goto L8
        L7:
            r3 = 0
        L8:
            if (r3 != 0) goto Lb
            goto L21
        Lb:
            dk.f r0 = r2.f56947a
            dk.f r1 = r3.f56947a
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L21
            vi.d<?> r3 = r3.f56948b
            vi.d<?> r2 = r2.f56948b
            boolean r2 = kotlin.jvm.internal.l.c(r3, r2)
            if (r2 == 0) goto L21
            r2 = 1
            return r2
        L21:
            r2 = 0
            return r2
    }

    @Override // p088dk.e
    public final java.util.List<java.lang.annotation.Annotation> f(int r1) {
            r0 = this;
            dk.f r0 = r0.f56947a
            java.util.List<java.lang.annotation.Annotation>[] r0 = r0.f56968h
            r0 = r0[r1]
            return r0
    }

    @Override // p088dk.e
    public final p088dk.e g(int r1) {
            r0 = this;
            dk.f r0 = r0.f56947a
            dk.e[] r0 = r0.f56967g
            r0 = r0[r1]
            return r0
    }

    @Override // p088dk.e
    public final java.util.List<java.lang.annotation.Annotation> getAnnotations() {
            r0 = this;
            dk.f r0 = r0.f56947a
            java.util.List<java.lang.annotation.Annotation> r0 = r0.f56964d
            return r0
    }

    @Override // p088dk.e
    public final p088dk.i getKind() {
            r0 = this;
            dk.f r0 = r0.f56947a
            dk.i r0 = r0.f56962b
            return r0
    }

    @Override // p088dk.e
    public final java.lang.String h() {
            r0 = this;
            java.lang.String r0 = r0.f56949c
            return r0
    }

    public final int hashCode() {
            r1 = this;
            vi.d<?> r0 = r1.f56948b
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.lang.String r1 = r1.f56949c
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    @Override // p088dk.e
    public final boolean i(int r1) {
            r0 = this;
            dk.f r0 = r0.f56947a
            boolean[] r0 = r0.f56969i
            boolean r0 = r0[r1]
            return r0
    }

    @Override // p088dk.e
    public final boolean isInline() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ContextDescriptor(kClass: "
            r0.<init>(r1)
            vi.d<?> r1 = r2.f56948b
            r0.append(r1)
            java.lang.String r1 = ", original: "
            r0.append(r1)
            dk.f r2 = r2.f56947a
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
