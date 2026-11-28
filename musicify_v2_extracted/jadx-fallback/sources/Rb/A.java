package Rb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f16963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.Map<java.lang.String, java.util.List<java.lang.String>> f16964b;

    public A() {
            r2 = this;
            r0 = 0
            r1 = 3
            r2.<init>(r0, r1)
            return
    }

    public /* synthetic */ A(java.lang.String r1, int r2) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            bi.y r2 = p042bi.y.f36259a
            r0.<init>(r1, r2)
            return
    }

    public A(java.lang.String r2, java.util.Map<java.lang.String, ? extends java.util.List<java.lang.String>> r3) {
            r1 = this;
            java.lang.String r0 = "variants"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f16963a = r2
            r1.f16964b = r3
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Rb.A
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Rb.A r5 = (Rb.A) r5
            java.lang.String r1 = r5.f16963a
            java.lang.String r3 = r4.f16963a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r4 = r4.f16964b
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r5 = r5.f16964b
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            java.lang.String r0 = r1.f16963a
            if (r0 != 0) goto L6
            r0 = 0
            goto La
        L6:
            int r0 = r0.hashCode()
        La:
            int r0 = r0 * 31
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r1 = r1.f16964b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ShelfDisplay(key="
            r0.<init>(r1)
            java.lang.String r1 = r2.f16963a
            r0.append(r1)
            java.lang.String r1 = ", variants="
            r0.append(r1)
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r2 = r2.f16964b
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
