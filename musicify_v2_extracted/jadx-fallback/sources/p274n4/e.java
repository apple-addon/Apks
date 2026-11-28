package p274n4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends p274n4.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f65696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f65697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f65698d;

    public e(java.lang.String r2, java.lang.String r3, java.lang.String r4) {
            r1 = this;
            java.lang.String r0 = "COMM"
            r1.<init>(r0)
            r1.f65696b = r2
            r1.f65697c = r3
            r1.f65698d = r4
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
            java.lang.Class<n4.e> r3 = p274n4.e.class
            if (r3 == r2) goto L10
            goto L31
        L10:
            n4.e r5 = (p274n4.e) r5
            java.lang.String r2 = r4.f65697c
            java.lang.String r3 = r5.f65697c
            boolean r2 = java.util.Objects.equals(r2, r3)
            if (r2 == 0) goto L31
            java.lang.String r2 = r4.f65696b
            java.lang.String r3 = r5.f65696b
            boolean r2 = java.util.Objects.equals(r2, r3)
            if (r2 == 0) goto L31
            java.lang.String r4 = r4.f65698d
            java.lang.String r5 = r5.f65698d
            boolean r4 = java.util.Objects.equals(r4, r5)
            if (r4 == 0) goto L31
            return r0
        L31:
            return r1
    }

    public final int hashCode() {
            r3 = this;
            r0 = 0
            java.lang.String r1 = r3.f65696b
            if (r1 == 0) goto La
            int r1 = r1.hashCode()
            goto Lb
        La:
            r1 = r0
        Lb:
            r2 = 527(0x20f, float:7.38E-43)
            int r2 = r2 + r1
            int r2 = r2 * 31
            java.lang.String r1 = r3.f65697c
            if (r1 == 0) goto L19
            int r1 = r1.hashCode()
            goto L1a
        L19:
            r1 = r0
        L1a:
            int r2 = r2 + r1
            int r2 = r2 * 31
            java.lang.String r3 = r3.f65698d
            if (r3 == 0) goto L25
            int r0 = r3.hashCode()
        L25:
            int r2 = r2 + r0
            return r2
    }

    @Override // p274n4.h
    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r2.f65708a
            r0.append(r1)
            java.lang.String r1 = ": language="
            r0.append(r1)
            java.lang.String r1 = r2.f65696b
            r0.append(r1)
            java.lang.String r1 = ", description="
            r0.append(r1)
            java.lang.String r1 = r2.f65697c
            r0.append(r1)
            java.lang.String r1 = ", text="
            r0.append(r1)
            java.lang.String r2 = r2.f65698d
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
