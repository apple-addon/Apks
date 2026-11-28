package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class T implements p088dk.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f58282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p088dk.e f58283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p088dk.e f58284c;

    public T(java.lang.String r1, p088dk.e r2, p088dk.e r3) {
            r0 = this;
            r0.<init>()
            r0.f58282a = r1
            r0.f58283b = r2
            r0.f58284c = r3
            return
    }

    @Override // p088dk.e
    public final int c(java.lang.String r2) {
            r1 = this;
            java.lang.String r1 = "name"
            kotlin.jvm.internal.l.g(r2, r1)
            java.lang.Integer r1 = Gj.v.q(r2)
            if (r1 == 0) goto L10
            int r1 = r1.intValue()
            return r1
        L10:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = " is not a valid map index"
            java.lang.String r2 = r2.concat(r0)
            r1.<init>(r2)
            throw r1
    }

    @Override // p088dk.e
    public final int d() {
            r0 = this;
            r0 = 2
            return r0
    }

    @Override // p088dk.e
    public final java.lang.String e(int r1) {
            r0 = this;
            java.lang.String r0 = java.lang.String.valueOf(r1)
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof fk.T
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            fk.T r5 = (fk.T) r5
            java.lang.String r1 = r5.f58282a
            java.lang.String r3 = r4.f58282a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            dk.e r1 = r4.f58283b
            dk.e r3 = r5.f58283b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            dk.e r4 = r4.f58284c
            dk.e r5 = r5.f58284c
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    @Override // p088dk.e
    public final java.util.List<java.lang.annotation.Annotation> f(int r3) {
            r2 = this;
            if (r3 < 0) goto L5
            bi.x r2 = p042bi.x.f36258a
            return r2
        L5:
            java.lang.String r0 = "Illegal index "
            java.lang.String r1 = ", "
            java.lang.StringBuilder r3 = J3.C1334e.c(r3, r0, r1)
            java.lang.String r2 = r2.f58282a
            java.lang.String r0 = " expects only non-negative indices"
            java.lang.String r2 = J3.B.a(r3, r2, r0)
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
    }

    @Override // p088dk.e
    public final p088dk.e g(int r3) {
            r2 = this;
            if (r3 < 0) goto L17
            int r3 = r3 % 2
            if (r3 == 0) goto L14
            r0 = 1
            if (r3 != r0) goto Lc
            dk.e r2 = r2.f58284c
            return r2
        Lc:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "Unreached"
            r2.<init>(r3)
            throw r2
        L14:
            dk.e r2 = r2.f58283b
            return r2
        L17:
            java.lang.String r0 = "Illegal index "
            java.lang.String r1 = ", "
            java.lang.StringBuilder r3 = J3.C1334e.c(r3, r0, r1)
            java.lang.String r2 = r2.f58282a
            java.lang.String r0 = " expects only non-negative indices"
            java.lang.String r2 = J3.B.a(r3, r2, r0)
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
    }

    @Override // p088dk.e
    public final p088dk.i getKind() {
            r0 = this;
            dk.j$c r0 = dk.j.c.f56978a
            return r0
    }

    @Override // p088dk.e
    public final java.lang.String h() {
            r0 = this;
            java.lang.String r0 = r0.f58282a
            return r0
    }

    public final int hashCode() {
            r2 = this;
            java.lang.String r0 = r2.f58282a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            dk.e r1 = r2.f58283b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            dk.e r2 = r2.f58284c
            int r2 = r2.hashCode()
            int r2 = r2 + r1
            return r2
    }

    @Override // p088dk.e
    public final boolean i(int r3) {
            r2 = this;
            if (r3 < 0) goto L4
            r2 = 0
            return r2
        L4:
            java.lang.String r0 = "Illegal index "
            java.lang.String r1 = ", "
            java.lang.StringBuilder r3 = J3.C1334e.c(r3, r0, r1)
            java.lang.String r2 = r2.f58282a
            java.lang.String r0 = " expects only non-negative indices"
            java.lang.String r2 = J3.B.a(r3, r2, r0)
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r2.f58282a
            r0.append(r1)
            r1 = 40
            r0.append(r1)
            dk.e r1 = r2.f58283b
            r0.append(r1)
            java.lang.String r1 = ", "
            r0.append(r1)
            dk.e r2 = r2.f58284c
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
