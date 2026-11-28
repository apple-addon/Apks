package F;

/* JADX INFO: renamed from: F.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1108p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f3661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3662b;

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            boolean r0 = r8 instanceof F.AbstractC1108p
            r1 = 0
            if (r0 == 0) goto L2c
            F.p r8 = (F.AbstractC1108p) r8
            int r0 = r8.f3662b
            int r2 = r7.f3662b
            if (r0 == r2) goto Le
            goto L2c
        Le:
            long[] r7 = r7.f3661a
            long[] r8 = r8.f3661a
            ui.f r0 = p425ui.j.n(r1, r2)
            int r2 = r0.f76976a
            int r0 = r0.f76977b
            if (r2 > r0) goto L2a
        L1c:
            r3 = r7[r2]
            r5 = r8[r2]
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L25
            return r1
        L25:
            if (r2 == r0) goto L2a
            int r2 = r2 + 1
            goto L1c
        L2a:
            r7 = 1
            return r7
        L2c:
            return r1
    }

    public final int hashCode() {
            r5 = this;
            long[] r0 = r5.f3661a
            int r5 = r5.f3662b
            r1 = 0
            r2 = r1
        L6:
            if (r1 >= r5) goto L14
            r3 = r0[r1]
            int r3 = java.lang.Long.hashCode(r3)
            int r3 = r3 * 31
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L6
        L14:
            return r2
    }

    public final java.lang.String toString() {
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "["
            r0.append(r1)
            long[] r1 = r6.f3661a
            int r6 = r6.f3662b
            r2 = 0
        Lf:
            if (r2 >= r6) goto L29
            r3 = r1[r2]
            r5 = -1
            if (r2 != r5) goto L1c
            java.lang.String r6 = "..."
            r0.append(r6)
            goto L2e
        L1c:
            if (r2 == 0) goto L23
            java.lang.String r5 = ", "
            r0.append(r5)
        L23:
            r0.append(r3)
            int r2 = r2 + 1
            goto Lf
        L29:
            java.lang.String r6 = "]"
            r0.append(r6)
        L2e:
            java.lang.String r6 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.l.f(r6, r0)
            return r6
    }
}
