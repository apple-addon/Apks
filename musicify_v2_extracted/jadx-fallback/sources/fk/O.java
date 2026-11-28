package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class O implements p088dk.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p088dk.e f58276a;

    public O(p088dk.e r1) {
            r0 = this;
            r0.<init>()
            r0.f58276a = r1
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
            java.lang.String r0 = " is not a valid list index"
            java.lang.String r2 = r2.concat(r0)
            r1.<init>(r2)
            throw r1
    }

    @Override // p088dk.e
    public final int d() {
            r0 = this;
            r0 = 1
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
            boolean r1 = r5 instanceof fk.O
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            fk.O r5 = (fk.O) r5
            dk.e r1 = r5.f58276a
            dk.e r3 = r4.f58276a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 == 0) goto L25
            java.lang.String r4 = r4.h()
            java.lang.String r5 = r5.h()
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 == 0) goto L25
            return r0
        L25:
            return r2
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
            java.lang.String r2 = r2.h()
            r3.append(r2)
            java.lang.String r2 = " expects only non-negative indices"
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
    }

    @Override // p088dk.e
    public final p088dk.e g(int r3) {
            r2 = this;
            if (r3 < 0) goto L5
            dk.e r2 = r2.f58276a
            return r2
        L5:
            java.lang.String r0 = "Illegal index "
            java.lang.String r1 = ", "
            java.lang.StringBuilder r3 = J3.C1334e.c(r3, r0, r1)
            java.lang.String r2 = r2.h()
            r3.append(r2)
            java.lang.String r2 = " expects only non-negative indices"
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
    }

    @Override // p088dk.e
    public final p088dk.i getKind() {
            r0 = this;
            dk.j$b r0 = dk.j.b.f56977a
            return r0
    }

    public final int hashCode() {
            r1 = this;
            dk.e r0 = r1.f58276a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.lang.String r1 = r1.h()
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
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
            java.lang.String r2 = r2.h()
            r3.append(r2)
            java.lang.String r2 = " expects only non-negative indices"
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r2.h()
            r0.append(r1)
            r1 = 40
            r0.append(r1)
            dk.e r2 = r2.f58276a
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
