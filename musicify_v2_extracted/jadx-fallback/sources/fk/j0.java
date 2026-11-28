package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j0 implements p088dk.e, fk.InterfaceC4969l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p088dk.e f58325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f58326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.Set<java.lang.String> f58327c;

    public j0(p088dk.e r3) {
            r2 = this;
            java.lang.String r0 = "original"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>()
            r2.f58325a = r3
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r3.h()
            r0.append(r1)
            r1 = 63
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r2.f58326b = r0
            java.util.Set r3 = fk.C4956a0.a(r3)
            r2.f58327c = r3
            return
    }

    @Override // fk.InterfaceC4969l
    public final java.util.Set<java.lang.String> a() {
            r0 = this;
            java.util.Set<java.lang.String> r0 = r0.f58327c
            return r0
    }

    @Override // p088dk.e
    public final boolean b() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // p088dk.e
    public final int c(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            dk.e r1 = r1.f58325a
            int r1 = r1.c(r2)
            return r1
    }

    @Override // p088dk.e
    public final int d() {
            r0 = this;
            dk.e r0 = r0.f58325a
            int r0 = r0.d()
            return r0
    }

    @Override // p088dk.e
    public final java.lang.String e(int r1) {
            r0 = this;
            dk.e r0 = r0.f58325a
            java.lang.String r0 = r0.e(r1)
            return r0
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof fk.j0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            fk.j0 r4 = (fk.j0) r4
            dk.e r4 = r4.f58325a
            dk.e r3 = r3.f58325a
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L17
            return r2
        L17:
            return r0
    }

    @Override // p088dk.e
    public final java.util.List<java.lang.annotation.Annotation> f(int r1) {
            r0 = this;
            dk.e r0 = r0.f58325a
            java.util.List r0 = r0.f(r1)
            return r0
    }

    @Override // p088dk.e
    public final p088dk.e g(int r1) {
            r0 = this;
            dk.e r0 = r0.f58325a
            dk.e r0 = r0.g(r1)
            return r0
    }

    @Override // p088dk.e
    public final java.util.List<java.lang.annotation.Annotation> getAnnotations() {
            r0 = this;
            dk.e r0 = r0.f58325a
            java.util.List r0 = r0.getAnnotations()
            return r0
    }

    @Override // p088dk.e
    public final p088dk.i getKind() {
            r0 = this;
            dk.e r0 = r0.f58325a
            dk.i r0 = r0.getKind()
            return r0
    }

    @Override // p088dk.e
    public final java.lang.String h() {
            r0 = this;
            java.lang.String r0 = r0.f58326b
            return r0
    }

    public final int hashCode() {
            r0 = this;
            dk.e r0 = r0.f58325a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            return r0
    }

    @Override // p088dk.e
    public final boolean i(int r1) {
            r0 = this;
            dk.e r0 = r0.f58325a
            boolean r0 = r0.i(r1)
            return r0
    }

    @Override // p088dk.e
    public final boolean isInline() {
            r0 = this;
            dk.e r0 = r0.f58325a
            boolean r0 = r0.isInline()
            return r0
    }

    public final java.lang.String toString() {
            r1 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            dk.e r1 = r1.f58325a
            r0.append(r1)
            r1 = 63
            r0.append(r1)
            java.lang.String r1 = r0.toString()
            return r1
    }
}
