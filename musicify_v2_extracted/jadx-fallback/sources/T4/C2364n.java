package T4;

/* JADX INFO: renamed from: T4.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2364n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.paging.AbstractC2950x f21023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.paging.AbstractC2950x f21024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.paging.AbstractC2950x f21025c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.paging.C2951y f21026d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.paging.C2951y f21027e;

    public C2364n(androidx.paging.AbstractC2950x r2, androidx.paging.AbstractC2950x r3, androidx.paging.AbstractC2950x r4, androidx.paging.C2951y r5, androidx.paging.C2951y r6) {
            r1 = this;
            java.lang.String r0 = "refresh"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "prepend"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "append"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "source"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>()
            r1.f21023a = r2
            r1.f21024b = r3
            r1.f21025c = r4
            r1.f21026d = r5
            r1.f21027e = r6
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L4a
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<T4.n> r3 = T4.C2364n.class
            if (r3 == r2) goto L10
            goto L4a
        L10:
            T4.n r5 = (T4.C2364n) r5
            androidx.paging.x r2 = r4.f21023a
            androidx.paging.x r3 = r5.f21023a
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L1d
            return r1
        L1d:
            androidx.paging.x r2 = r4.f21024b
            androidx.paging.x r3 = r5.f21024b
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L28
            return r1
        L28:
            androidx.paging.x r2 = r4.f21025c
            androidx.paging.x r3 = r5.f21025c
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L33
            return r1
        L33:
            androidx.paging.y r2 = r4.f21026d
            androidx.paging.y r3 = r5.f21026d
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L3e
            return r1
        L3e:
            androidx.paging.y r4 = r4.f21027e
            androidx.paging.y r5 = r5.f21027e
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L49
            return r1
        L49:
            return r0
        L4a:
            return r1
    }

    public final int hashCode() {
            r2 = this;
            androidx.paging.x r0 = r2.f21023a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            androidx.paging.x r1 = r2.f21024b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            androidx.paging.x r0 = r2.f21025c
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.paging.y r1 = r2.f21026d
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            androidx.paging.y r2 = r2.f21027e
            if (r2 == 0) goto L2c
            int r2 = r2.hashCode()
            goto L2d
        L2c:
            r2 = 0
        L2d:
            int r1 = r1 + r2
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CombinedLoadStates(refresh="
            r0.<init>(r1)
            androidx.paging.x r1 = r2.f21023a
            r0.append(r1)
            java.lang.String r1 = ", prepend="
            r0.append(r1)
            androidx.paging.x r1 = r2.f21024b
            r0.append(r1)
            java.lang.String r1 = ", append="
            r0.append(r1)
            androidx.paging.x r1 = r2.f21025c
            r0.append(r1)
            java.lang.String r1 = ", source="
            r0.append(r1)
            androidx.paging.y r1 = r2.f21026d
            r0.append(r1)
            java.lang.String r1 = ", mediator="
            r0.append(r1)
            androidx.paging.y r2 = r2.f21027e
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
