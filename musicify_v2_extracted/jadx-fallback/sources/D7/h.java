package D7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D7.s f2691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final D7.n f2693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final D7.t f2694d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final D7.j f2695e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f2696f;

    public h(D7.s r1, boolean r2, D7.n r3, D7.t r4, D7.j r5, boolean r6) {
            r0 = this;
            r0.<init>()
            r0.f2691a = r1
            r0.f2692b = r2
            r0.f2693c = r3
            r0.f2694d = r4
            r0.f2695e = r5
            r0.f2696f = r6
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof D7.h
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            D7.h r5 = (D7.h) r5
            D7.s r1 = r5.f2691a
            D7.s r3 = r4.f2691a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            boolean r1 = r4.f2692b
            boolean r3 = r5.f2692b
            if (r1 == r3) goto L1e
            return r2
        L1e:
            D7.n r1 = r4.f2693c
            D7.n r3 = r5.f2693c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L29
            return r2
        L29:
            D7.t r1 = r4.f2694d
            D7.t r3 = r5.f2694d
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L34
            return r2
        L34:
            D7.j r1 = r4.f2695e
            D7.j r3 = r5.f2695e
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L3f
            return r2
        L3f:
            boolean r4 = r4.f2696f
            boolean r5 = r5.f2696f
            if (r4 == r5) goto L46
            return r2
        L46:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            D7.s r0 = r3.f2691a
            java.lang.String r0 = r0.f2744c
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            boolean r2 = r3.f2692b
            int r0 = F9.j.b(r0, r1, r2)
            D7.n r2 = r3.f2693c
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            D7.t r0 = r3.f2694d
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            int r0 = r0 * r1
            D7.j r2 = r3.f2695e
            if (r2 != 0) goto L27
            r2 = 0
            goto L2b
        L27:
            int r2 = r2.hashCode()
        L2b:
            int r0 = r0 + r2
            int r0 = r0 * r1
            boolean r3 = r3.f2696f
            int r3 = java.lang.Boolean.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TrackDisplayItem(rowId="
            r0.<init>(r1)
            D7.s r1 = r2.f2691a
            r0.append(r1)
            java.lang.String r1 = ", isHighlighted="
            r0.append(r1)
            boolean r1 = r2.f2692b
            r0.append(r1)
            java.lang.String r1 = ", identity="
            r0.append(r1)
            D7.n r1 = r2.f2693c
            r0.append(r1)
            java.lang.String r1 = ", leading="
            r0.append(r1)
            D7.t r1 = r2.f2694d
            r0.append(r1)
            java.lang.String r1 = ", headerAbove="
            r0.append(r1)
            D7.j r1 = r2.f2695e
            r0.append(r1)
            java.lang.String r1 = ", headerBelow="
            r0.append(r1)
            boolean r2 = r2.f2696f
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
