package Sb;

/* JADX INFO: renamed from: Sb.z5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2332z5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p036bc.s f20611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p036bc.s f20612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p036bc.s f20613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p036bc.s f20614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p036bc.s f20615e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p036bc.s f20616f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p036bc.s f20617g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p036bc.y f20618h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f20619i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f20620j;

    public C2332z5(p036bc.s r1, p036bc.s r2, p036bc.s r3, p036bc.s r4, p036bc.s r5, p036bc.s r6, p036bc.s r7, p036bc.y r8, long r9, long r11) {
            r0 = this;
            r0.<init>()
            r0.f20611a = r1
            r0.f20612b = r2
            r0.f20613c = r3
            r0.f20614d = r4
            r0.f20615e = r5
            r0.f20616f = r6
            r0.f20617g = r7
            r0.f20618h = r8
            r0.f20619i = r9
            r0.f20620j = r11
            return
    }

    public final long a(Sb.J5 r2) {
            r1 = this;
            java.lang.String r0 = "selectionState"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "<this>"
            bc.y r1 = r1.f20618h
            kotlin.jvm.internal.l.g(r1, r0)
            int[] r0 = Sb.K5.f19603a
            int r2 = r2.ordinal()
            r2 = r0[r2]
            r0 = 1
            if (r2 == r0) goto L29
            r0 = 2
            if (r2 == r0) goto L26
            r0 = 3
            if (r2 != r0) goto L20
            long r1 = r1.f35867c
            return r1
        L20:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
        L26:
            long r1 = r1.f35866b
            return r1
        L29:
            long r1 = r1.f35865a
            return r1
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof Sb.C2332z5
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Sb.z5 r8 = (Sb.C2332z5) r8
            bc.s r1 = r8.f20611a
            bc.s r3 = r7.f20611a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            bc.s r1 = r7.f20612b
            bc.s r3 = r8.f20612b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            bc.s r1 = r7.f20613c
            bc.s r3 = r8.f20613c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            bc.s r1 = r7.f20614d
            bc.s r3 = r8.f20614d
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            bc.s r1 = r7.f20615e
            bc.s r3 = r8.f20615e
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            bc.s r1 = r7.f20616f
            bc.s r3 = r8.f20616f
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L4e
            return r2
        L4e:
            bc.s r1 = r7.f20617g
            bc.s r3 = r8.f20617g
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L59
            return r2
        L59:
            bc.y r1 = r7.f20618h
            bc.y r3 = r8.f20618h
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L64
            return r2
        L64:
            long r3 = r7.f20619i
            long r5 = r8.f20619i
            boolean r1 = V0.C2558y.c(r3, r5)
            if (r1 != 0) goto L6f
            return r2
        L6f:
            long r3 = r7.f20620j
            long r7 = r8.f20620j
            boolean r7 = V0.C2558y.c(r3, r7)
            if (r7 != 0) goto L7a
            return r2
        L7a:
            return r0
    }

    public final int hashCode() {
            r5 = this;
            bc.s r0 = r5.f20611a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            bc.s r2 = r5.f20612b
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            bc.s r0 = r5.f20613c
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            int r0 = r0 * r1
            bc.s r2 = r5.f20614d
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            bc.s r0 = r5.f20615e
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            int r0 = r0 * r1
            bc.s r2 = r5.f20616f
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            bc.s r0 = r5.f20617g
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            int r0 = r0 * r1
            bc.y r2 = r5.f20618h
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            int r0 = V0.C2558y.f23312j
            long r3 = r5.f20619i
            int r0 = F9.h.b(r2, r1, r3)
            long r1 = r5.f20620j
            int r5 = java.lang.Long.hashCode(r1)
            int r5 = r5 + r0
            return r5
    }

    public final java.lang.String toString() {
            r4 = this;
            long r0 = r4.f20619i
            java.lang.String r0 = V0.C2558y.i(r0)
            long r1 = r4.f20620j
            java.lang.String r1 = V0.C2558y.i(r1)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "TrackCellColors(primaryText="
            r2.<init>(r3)
            bc.s r3 = r4.f20611a
            r2.append(r3)
            java.lang.String r3 = ", secondaryText="
            r2.append(r3)
            bc.s r3 = r4.f20612b
            r2.append(r3)
            java.lang.String r3 = ", secondaryVibrantText="
            r2.append(r3)
            bc.s r3 = r4.f20613c
            r2.append(r3)
            java.lang.String r3 = ", explicitBadge="
            r2.append(r3)
            bc.s r3 = r4.f20614d
            r2.append(r3)
            java.lang.String r3 = ", trackNumber="
            r2.append(r3)
            bc.s r3 = r4.f20615e
            r2.append(r3)
            java.lang.String r3 = ", leadingIcon="
            r2.append(r3)
            bc.s r3 = r4.f20616f
            r2.append(r3)
            java.lang.String r3 = ", trailingIcon="
            r2.append(r3)
            bc.s r3 = r4.f20617g
            r2.append(r3)
            java.lang.String r3 = ", background="
            r2.append(r3)
            bc.y r4 = r4.f20618h
            r2.append(r4)
            java.lang.String r4 = ", dividerColor="
            r2.append(r4)
            r2.append(r0)
            java.lang.String r4 = ", rippleColor="
            r2.append(r4)
            java.lang.String r4 = ")"
            java.lang.String r4 = J3.B.a(r2, r1, r4)
            return r4
    }
}
