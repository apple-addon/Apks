package p274n4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l extends p274n4.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f65718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f65719c;

    public l(java.lang.String r2, byte[] r3) {
            r1 = this;
            java.lang.String r0 = "PRIV"
            r1.<init>(r0)
            r1.f65718b = r2
            r1.f65719c = r3
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L27
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<n4.l> r3 = p274n4.l.class
            if (r3 == r2) goto L10
            goto L27
        L10:
            n4.l r5 = (p274n4.l) r5
            java.lang.String r2 = r4.f65718b
            java.lang.String r3 = r5.f65718b
            boolean r2 = java.util.Objects.equals(r2, r3)
            if (r2 == 0) goto L27
            byte[] r4 = r4.f65719c
            byte[] r5 = r5.f65719c
            boolean r4 = java.util.Arrays.equals(r4, r5)
            if (r4 == 0) goto L27
            return r0
        L27:
            return r1
    }

    public final int hashCode() {
            r2 = this;
            java.lang.String r0 = r2.f65718b
            if (r0 == 0) goto L9
            int r0 = r0.hashCode()
            goto La
        L9:
            r0 = 0
        La:
            r1 = 527(0x20f, float:7.38E-43)
            int r1 = r1 + r0
            int r1 = r1 * 31
            byte[] r2 = r2.f65719c
            int r2 = java.util.Arrays.hashCode(r2)
            int r2 = r2 + r1
            return r2
    }

    @Override // p274n4.h
    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r2.f65708a
            r0.append(r1)
            java.lang.String r1 = ": owner="
            r0.append(r1)
            java.lang.String r2 = r2.f65718b
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
