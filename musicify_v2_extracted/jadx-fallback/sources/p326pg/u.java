package p326pg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Class<? extends java.lang.annotation.Annotation> f68603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Class<T> f68604b;

    /* JADX INFO: compiled from: MusicApp */
    public @interface a {
    }

    public u(java.lang.Class<? extends java.lang.annotation.Annotation> r1, java.lang.Class<T> r2) {
            r0 = this;
            r0.<init>()
            r0.f68603a = r1
            r0.f68604b = r2
            return
    }

    public static <T> p326pg.u<T> a(java.lang.Class<T> r2) {
            pg.u r0 = new pg.u
            java.lang.Class<pg.u$a> r1 = pg.u.a.class
            r0.<init>(r1, r2)
            return r0
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            if (r3 != r4) goto L4
            r3 = 1
            return r3
        L4:
            r0 = 0
            if (r4 == 0) goto L26
            java.lang.Class r1 = r4.getClass()
            java.lang.Class<pg.u> r2 = p326pg.u.class
            if (r2 == r1) goto L10
            goto L26
        L10:
            pg.u r4 = (p326pg.u) r4
            java.lang.Class<T> r1 = r3.f68604b
            java.lang.Class<T> r2 = r4.f68604b
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L1d
            return r0
        L1d:
            java.lang.Class<? extends java.lang.annotation.Annotation> r3 = r3.f68603a
            java.lang.Class<? extends java.lang.annotation.Annotation> r4 = r4.f68603a
            boolean r3 = r3.equals(r4)
            return r3
        L26:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            java.lang.Class<T> r0 = r1.f68604b
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.lang.Class<? extends java.lang.annotation.Annotation> r1 = r1.f68603a
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.Class<pg.u$a> r0 = pg.u.a.class
            java.lang.Class<T> r1 = r3.f68604b
            java.lang.Class<? extends java.lang.annotation.Annotation> r3 = r3.f68603a
            if (r3 != r0) goto Ld
            java.lang.String r3 = r1.getName()
            return r3
        Ld:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "@"
            r0.<init>(r2)
            java.lang.String r3 = r3.getName()
            r0.append(r3)
            java.lang.String r3 = " "
            r0.append(r3)
            java.lang.String r3 = r1.getName()
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
