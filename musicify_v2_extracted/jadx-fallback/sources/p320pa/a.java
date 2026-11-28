package p320pa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f68195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f68196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f68197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f68198d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.UUID f68199e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.String f68200f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.String f68201g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.String f68202h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.lang.String f68203i;

    public a(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.util.UUID r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10) {
            r1 = this;
            java.lang.String r0 = "modelId"
            kotlin.jvm.internal.l.g(r8, r0)
            r1.<init>()
            r1.f68195a = r2
            r1.f68196b = r3
            r1.f68197c = r4
            r1.f68198d = r5
            r1.f68199e = r6
            r1.f68200f = r7
            r1.f68201g = r8
            r1.f68202h = r9
            r1.f68203i = r10
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p320pa.a
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            pa.a r5 = (p320pa.a) r5
            java.lang.String r1 = r5.f68195a
            java.lang.String r3 = r4.f68195a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.f68196b
            java.lang.String r3 = r5.f68196b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.f68197c
            java.lang.String r3 = r5.f68197c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r1 = r4.f68198d
            java.lang.String r3 = r5.f68198d
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            java.util.UUID r1 = r4.f68199e
            java.util.UUID r3 = r5.f68199e
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            java.lang.String r1 = r4.f68200f
            java.lang.String r3 = r5.f68200f
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L4e
            return r2
        L4e:
            java.lang.String r1 = r4.f68201g
            java.lang.String r3 = r5.f68201g
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L59
            return r2
        L59:
            java.lang.String r1 = r4.f68202h
            java.lang.String r3 = r5.f68202h
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L64
            return r2
        L64:
            java.lang.String r4 = r4.f68203i
            java.lang.String r5 = r5.f68203i
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L6f
            return r2
        L6f:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f68195a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r3.f68196b
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r3.f68197c
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r3.f68198d
            int r0 = J3.C.a(r0, r1, r2)
            java.util.UUID r2 = r3.f68199e
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            java.lang.String r0 = r3.f68200f
            int r0 = J3.C.a(r2, r1, r0)
            java.lang.String r2 = r3.f68201g
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r3.f68202h
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r3 = r3.f68203i
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r3.f68195a
            r0.append(r1)
            java.lang.String r1 = ", "
            r0.append(r1)
            java.lang.String r2 = r3.f68196b
            r0.append(r2)
            r0.append(r1)
            java.lang.String r2 = r3.f68197c
            r0.append(r2)
            r0.append(r1)
            java.lang.String r2 = r3.f68198d
            r0.append(r2)
            r0.append(r1)
            java.util.UUID r2 = r3.f68199e
            r0.append(r2)
            r0.append(r1)
            java.lang.String r2 = r3.f68200f
            r0.append(r2)
            r0.append(r1)
            java.lang.String r1 = r3.f68201g
            r0.append(r1)
            java.lang.String r1 = " "
            r0.append(r1)
            java.lang.String r2 = r3.f68202h
            r0.append(r2)
            r0.append(r1)
            java.lang.String r3 = r3.f68203i
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
