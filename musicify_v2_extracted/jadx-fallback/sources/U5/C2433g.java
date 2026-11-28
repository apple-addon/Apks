package U5;

/* JADX INFO: renamed from: U5.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2433g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f22138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Long f22139b;

    public C2433g(java.lang.String r1, java.lang.Long r2) {
            r0 = this;
            r0.<init>()
            r0.f22138a = r1
            r0.f22139b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof U5.C2433g
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            U5.g r5 = (U5.C2433g) r5
            java.lang.String r1 = r5.f22138a
            java.lang.String r3 = r4.f22138a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.Long r4 = r4.f22139b
            java.lang.Long r5 = r5.f22139b
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            java.lang.String r0 = r1.f22138a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.lang.Long r1 = r1.f22139b
            if (r1 != 0) goto Le
            r1 = 0
            goto L12
        Le:
            int r1 = r1.hashCode()
        L12:
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Preference(key="
            r0.<init>(r1)
            java.lang.String r1 = r2.f22138a
            r0.append(r1)
            java.lang.String r1 = ", value="
            r0.append(r1)
            java.lang.Long r2 = r2.f22139b
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
