package p274n4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends p274n4.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f65699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f65700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f65701d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f65702e;

    public f(java.lang.String r2, java.lang.String r3, java.lang.String r4, byte[] r5) {
            r1 = this;
            java.lang.String r0 = "GEOB"
            r1.<init>(r0)
            r1.f65699b = r2
            r1.f65700c = r3
            r1.f65701d = r4
            r1.f65702e = r5
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L3b
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<n4.f> r3 = p274n4.f.class
            if (r3 == r2) goto L10
            goto L3b
        L10:
            n4.f r5 = (p274n4.f) r5
            java.lang.String r2 = r4.f65699b
            java.lang.String r3 = r5.f65699b
            boolean r2 = java.util.Objects.equals(r2, r3)
            if (r2 == 0) goto L3b
            java.lang.String r2 = r4.f65700c
            java.lang.String r3 = r5.f65700c
            boolean r2 = java.util.Objects.equals(r2, r3)
            if (r2 == 0) goto L3b
            java.lang.String r2 = r4.f65701d
            java.lang.String r3 = r5.f65701d
            boolean r2 = java.util.Objects.equals(r2, r3)
            if (r2 == 0) goto L3b
            byte[] r4 = r4.f65702e
            byte[] r5 = r5.f65702e
            boolean r4 = java.util.Arrays.equals(r4, r5)
            if (r4 == 0) goto L3b
            return r0
        L3b:
            return r1
    }

    public final int hashCode() {
            r3 = this;
            r0 = 0
            java.lang.String r1 = r3.f65699b
            if (r1 == 0) goto La
            int r1 = r1.hashCode()
            goto Lb
        La:
            r1 = r0
        Lb:
            r2 = 527(0x20f, float:7.38E-43)
            int r2 = r2 + r1
            int r2 = r2 * 31
            java.lang.String r1 = r3.f65700c
            if (r1 == 0) goto L19
            int r1 = r1.hashCode()
            goto L1a
        L19:
            r1 = r0
        L1a:
            int r2 = r2 + r1
            int r2 = r2 * 31
            java.lang.String r1 = r3.f65701d
            if (r1 == 0) goto L25
            int r0 = r1.hashCode()
        L25:
            int r2 = r2 + r0
            int r2 = r2 * 31
            byte[] r3 = r3.f65702e
            int r3 = java.util.Arrays.hashCode(r3)
            int r3 = r3 + r2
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
            java.lang.String r1 = r2.f65699b
            r0.append(r1)
            java.lang.String r1 = ", filename="
            r0.append(r1)
            java.lang.String r1 = r2.f65700c
            r0.append(r1)
            java.lang.String r1 = ", description="
            r0.append(r1)
            java.lang.String r2 = r2.f65701d
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
