package p524zj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f87581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f87582b;

    public a(T r1, T r2) {
            r0 = this;
            r0.<init>()
            r0.f87581a = r1
            r0.f87582b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p524zj.a
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            zj.a r5 = (p524zj.a) r5
            T r1 = r5.f87581a
            T r3 = r4.f87581a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            T r4 = r4.f87582b
            T r5 = r5.f87582b
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            r0 = 0
            T r1 = r2.f87581a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            int r1 = r1 * 31
            T r2 = r2.f87582b
            if (r2 != 0) goto L12
            goto L16
        L12:
            int r0 = r2.hashCode()
        L16:
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ApproximationBounds(lower="
            r0.<init>(r1)
            T r1 = r2.f87581a
            r0.append(r1)
            java.lang.String r1 = ", upper="
            r0.append(r1)
            T r2 = r2.f87582b
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
