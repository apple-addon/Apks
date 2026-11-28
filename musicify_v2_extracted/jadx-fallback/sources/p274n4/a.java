package p274n4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends p274n4.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f65680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f65681c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f65682d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f65683e;

    public a(java.lang.String r2, java.lang.String r3, int r4, byte[] r5) {
            r1 = this;
            java.lang.String r0 = "APIC"
            r1.<init>(r0)
            r1.f65680b = r2
            r1.f65681c = r3
            r1.f65682d = r4
            r1.f65683e = r5
            return
    }

    @Override // z3.z.a
    public final void a(z3.y.a r2) {
            r1 = this;
            byte[] r0 = r1.f65683e
            int r1 = r1.f65682d
            r2.a(r1, r0)
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L37
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<n4.a> r3 = p274n4.a.class
            if (r3 == r2) goto L10
            goto L37
        L10:
            n4.a r5 = (p274n4.a) r5
            int r2 = r4.f65682d
            int r3 = r5.f65682d
            if (r2 != r3) goto L37
            java.lang.String r2 = r4.f65680b
            java.lang.String r3 = r5.f65680b
            boolean r2 = java.util.Objects.equals(r2, r3)
            if (r2 == 0) goto L37
            java.lang.String r2 = r4.f65681c
            java.lang.String r3 = r5.f65681c
            boolean r2 = java.util.Objects.equals(r2, r3)
            if (r2 == 0) goto L37
            byte[] r4 = r4.f65683e
            byte[] r5 = r5.f65683e
            boolean r4 = java.util.Arrays.equals(r4, r5)
            if (r4 == 0) goto L37
            return r0
        L37:
            return r1
    }

    public final int hashCode() {
            r3 = this;
            r0 = 527(0x20f, float:7.38E-43)
            int r1 = r3.f65682d
            int r0 = r0 + r1
            int r0 = r0 * 31
            r1 = 0
            java.lang.String r2 = r3.f65680b
            if (r2 == 0) goto L11
            int r2 = r2.hashCode()
            goto L12
        L11:
            r2 = r1
        L12:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.f65681c
            if (r2 == 0) goto L1d
            int r1 = r2.hashCode()
        L1d:
            int r0 = r0 + r1
            int r0 = r0 * 31
            byte[] r3 = r3.f65683e
            int r3 = java.util.Arrays.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    @Override // p274n4.h
    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r2.f65708a
            r0.append(r1)
            java.lang.String r1 = ": mimeType="
            r0.append(r1)
            java.lang.String r1 = r2.f65680b
            r0.append(r1)
            java.lang.String r1 = ", description="
            r0.append(r1)
            java.lang.String r2 = r2.f65681c
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
