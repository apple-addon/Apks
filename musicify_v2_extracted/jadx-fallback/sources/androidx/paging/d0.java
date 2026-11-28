package androidx.paging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d0<Key, Value> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.List<androidx.paging.b0.b.C0388b<Key, Value>> f32706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Integer f32707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final T4.b0 f32708c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f32709d;

    public d0(java.util.List<androidx.paging.b0.b.C0388b<Key, Value>> r1, java.lang.Integer r2, T4.b0 r3, int r4) {
            r0 = this;
            r0.<init>()
            r0.f32706a = r1
            r0.f32707b = r2
            r0.f32708c = r3
            r0.f32709d = r4
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof androidx.paging.d0
            if (r0 == 0) goto L2c
            androidx.paging.d0 r3 = (androidx.paging.d0) r3
            java.util.List<androidx.paging.b0$b$b<Key, Value>> r0 = r3.f32706a
            java.util.List<androidx.paging.b0$b$b<Key, Value>> r1 = r2.f32706a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 == 0) goto L2c
            java.lang.Integer r0 = r2.f32707b
            java.lang.Integer r1 = r3.f32707b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L2c
            T4.b0 r0 = r2.f32708c
            T4.b0 r1 = r3.f32708c
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L2c
            int r2 = r2.f32709d
            int r3 = r3.f32709d
            if (r2 != r3) goto L2c
            r2 = 1
            return r2
        L2c:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r2 = this;
            java.util.List<androidx.paging.b0$b$b<Key, Value>> r0 = r2.f32706a
            int r0 = r0.hashCode()
            java.lang.Integer r1 = r2.f32707b
            if (r1 == 0) goto Lf
            int r1 = r1.hashCode()
            goto L10
        Lf:
            r1 = 0
        L10:
            int r0 = r0 + r1
            T4.b0 r1 = r2.f32708c
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r2 = r2.f32709d
            int r2 = java.lang.Integer.hashCode(r2)
            int r2 = r2 + r1
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PagingState(pages="
            r0.<init>(r1)
            java.util.List<androidx.paging.b0$b$b<Key, Value>> r1 = r2.f32706a
            r0.append(r1)
            java.lang.String r1 = ", anchorPosition="
            r0.append(r1)
            java.lang.Integer r1 = r2.f32707b
            r0.append(r1)
            java.lang.String r1 = ", config="
            r0.append(r1)
            T4.b0 r1 = r2.f32708c
            r0.append(r1)
            java.lang.String r1 = ", leadingPlaceholderCount="
            r0.append(r1)
            int r2 = r2.f32709d
            r1 = 41
            java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
            return r2
    }
}
