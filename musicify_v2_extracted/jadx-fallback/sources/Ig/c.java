package Ig;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f7631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.Map<java.lang.Class<?>, java.lang.Object> f7632b;

    public c(java.lang.String r1, java.util.Map<java.lang.Class<?>, java.lang.Object> r2) {
            r0 = this;
            r0.<init>()
            r0.f7631a = r1
            r0.f7632b = r2
            return
    }

    public static Ig.c a(java.lang.String r2) {
            Ig.c r0 = new Ig.c
            java.util.Map r1 = java.util.Collections.EMPTY_MAP
            r0.<init>(r2, r1)
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Ig.c
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Ig.c r5 = (Ig.c) r5
            java.lang.String r1 = r5.f7631a
            java.lang.String r3 = r4.f7631a
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L21
            java.util.Map<java.lang.Class<?>, java.lang.Object> r4 = r4.f7632b
            java.util.Map<java.lang.Class<?>, java.lang.Object> r5 = r5.f7632b
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L21
            return r0
        L21:
            return r2
    }

    public final int hashCode() {
            r1 = this;
            java.lang.String r0 = r1.f7631a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.util.Map<java.lang.Class<?>, java.lang.Object> r1 = r1.f7632b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "FieldDescriptor{name="
            r0.<init>(r1)
            java.lang.String r1 = r2.f7631a
            r0.append(r1)
            java.lang.String r1 = ", properties="
            r0.append(r1)
            java.util.Map<java.lang.Class<?>, java.lang.Object> r2 = r2.f7632b
            java.util.Collection r2 = r2.values()
            r0.append(r2)
            java.lang.String r2 = "}"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
