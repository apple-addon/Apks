package p274n4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n extends p274n4.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f65722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f65723c;

    public n(java.lang.String r1, java.lang.String r2, java.lang.String r3) {
            r0 = this;
            r0.<init>(r1)
            r0.f65722b = r2
            r0.f65723c = r3
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L31
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<n4.n> r3 = p274n4.n.class
            if (r3 == r2) goto L10
            goto L31
        L10:
            n4.n r5 = (p274n4.n) r5
            java.lang.String r2 = r4.f65708a
            java.lang.String r3 = r5.f65708a
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L31
            java.lang.String r2 = r4.f65722b
            java.lang.String r3 = r5.f65722b
            boolean r2 = java.util.Objects.equals(r2, r3)
            if (r2 == 0) goto L31
            java.lang.String r4 = r4.f65723c
            java.lang.String r5 = r5.f65723c
            boolean r4 = java.util.Objects.equals(r4, r5)
            if (r4 == 0) goto L31
            return r0
        L31:
            return r1
    }

    public final int hashCode() {
            r4 = this;
            java.lang.String r0 = r4.f65708a
            r1 = 527(0x20f, float:7.38E-43)
            r2 = 31
            int r0 = J3.C.a(r1, r2, r0)
            r1 = 0
            java.lang.String r3 = r4.f65722b
            if (r3 == 0) goto L14
            int r3 = r3.hashCode()
            goto L15
        L14:
            r3 = r1
        L15:
            int r0 = r0 + r3
            int r0 = r0 * r2
            java.lang.String r4 = r4.f65723c
            if (r4 == 0) goto L1f
            int r1 = r4.hashCode()
        L1f:
            int r0 = r0 + r1
            return r0
    }

    @Override // p274n4.h
    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r2.f65708a
            r0.append(r1)
            java.lang.String r1 = ": url="
            r0.append(r1)
            java.lang.String r2 = r2.f65723c
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
