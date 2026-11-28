package T4;

/* JADX INFO: renamed from: T4.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2374y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.paging.o0 f21138b;

    public C2374y(int r2, androidx.paging.o0 r3) {
            r1 = this;
            java.lang.String r0 = "hint"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f21137a = r2
            r1.f21138b = r3
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof T4.C2374y
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            T4.y r5 = (T4.C2374y) r5
            int r1 = r5.f21137a
            int r3 = r4.f21137a
            if (r3 == r1) goto L13
            return r2
        L13:
            androidx.paging.o0 r4 = r4.f21138b
            androidx.paging.o0 r5 = r5.f21138b
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L1e
            return r2
        L1e:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            int r0 = r1.f21137a
            int r0 = java.lang.Integer.hashCode(r0)
            int r0 = r0 * 31
            androidx.paging.o0 r1 = r1.f21138b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "GenerationalViewportHint(generationId="
            r0.<init>(r1)
            int r1 = r2.f21137a
            r0.append(r1)
            java.lang.String r1 = ", hint="
            r0.append(r1)
            androidx.paging.o0 r2 = r2.f21138b
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
