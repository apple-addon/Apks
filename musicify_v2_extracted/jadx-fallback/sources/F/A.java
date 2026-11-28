package F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A extends F.AbstractC1101i {
    public /* synthetic */ A() {
            r1 = this;
            r0 = 16
            r1.<init>(r0)
            return
    }

    public A(int r1) {
            r0 = this;
            r0.<init>()
            if (r1 != 0) goto L8
            int[] r1 = F.C1106n.f3649a
            goto La
        L8:
            int[] r1 = new int[r1]
        La:
            r0.f3636a = r1
            return
    }

    public final void d() {
            r4 = this;
            int r0 = r4.f3637b
            if (r0 < 0) goto L1b
            r1 = 1
            int r0 = r0 + r1
            r4.f(r0)
            int[] r0 = r4.f3636a
            int r2 = r4.f3637b
            r3 = 0
            if (r2 == 0) goto L13
            p242la.C5335f0.f(r1, r3, r2, r0, r0)
        L13:
            r0[r3] = r3
            int r0 = r4.f3637b
            int r0 = r0 + r1
            r4.f3637b = r0
            return
        L1b:
            java.lang.String r4 = "Index must be between 0 and size"
            E.a.m(r4)
            r4 = 0
            throw r4
    }

    public final void e(int r3) {
            r2 = this;
            int r0 = r2.f3637b
            int r0 = r0 + 1
            r2.f(r0)
            int[] r0 = r2.f3636a
            int r1 = r2.f3637b
            r0[r1] = r3
            int r1 = r1 + 1
            r2.f3637b = r1
            return
    }

    public final void f(int r3) {
            r2 = this;
            int[] r0 = r2.f3636a
            int r1 = r0.length
            if (r1 >= r3) goto L19
            int r1 = r0.length
            int r1 = r1 * 3
            int r1 = r1 / 2
            int r3 = java.lang.Math.max(r3, r1)
            int[] r3 = java.util.Arrays.copyOf(r0, r3)
            java.lang.String r0 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            r2.f3636a = r3
        L19:
            return
    }

    public final void g(int r5) {
            r4 = this;
            int[] r0 = r4.f3636a
            int r1 = r4.f3637b
            r2 = 0
        L5:
            if (r2 >= r1) goto Lf
            r3 = r0[r2]
            if (r5 != r3) goto Lc
            goto L10
        Lc:
            int r2 = r2 + 1
            goto L5
        Lf:
            r2 = -1
        L10:
            if (r2 < 0) goto L15
            r4.h(r2)
        L15:
            return
    }

    public final void h(int r4) {
            r3 = this;
            if (r4 < 0) goto L1a
            int r0 = r3.f3637b
            if (r4 >= r0) goto L1a
            int[] r1 = r3.f3636a
            r2 = r1[r4]
            int r2 = r0 + (-1)
            if (r4 == r2) goto L13
            int r2 = r4 + 1
            p242la.C5335f0.f(r4, r2, r0, r1, r1)
        L13:
            int r4 = r3.f3637b
            int r4 = r4 + (-1)
            r3.f3637b = r4
            return
        L1a:
            java.lang.String r3 = "Index must be between 0 and size"
            E.a.m(r3)
            r3 = 0
            throw r3
    }

    public final void i(int r2, int r3) {
            r1 = this;
            if (r2 < 0) goto Ld
            int r0 = r1.f3637b
            if (r2 >= r0) goto Ld
            int[] r1 = r1.f3636a
            r0 = r1[r2]
            r1[r2] = r3
            return
        Ld:
            java.lang.String r1 = "Index must be between 0 and size"
            E.a.m(r1)
            r1 = 0
            throw r1
    }
}
