package p448w2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b<F, S> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f80194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S f80195b;

    public b(F r1, S r2) {
            r0 = this;
            r0.<init>()
            r0.f80194a = r1
            r0.f80195b = r2
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof p448w2.b
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            w2.b r4 = (p448w2.b) r4
            F r0 = r4.f80194a
            F r2 = r3.f80194a
            boolean r0 = java.util.Objects.equals(r0, r2)
            if (r0 == 0) goto L1e
            S r4 = r4.f80195b
            S r3 = r3.f80195b
            boolean r3 = java.util.Objects.equals(r4, r3)
            if (r3 == 0) goto L1e
            r3 = 1
            return r3
        L1e:
            return r1
    }

    public final int hashCode() {
            r2 = this;
            r0 = 0
            F r1 = r2.f80194a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            S r2 = r2.f80195b
            if (r2 != 0) goto L10
            goto L14
        L10:
            int r0 = r2.hashCode()
        L14:
            r2 = r1 ^ r0
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Pair{"
            r0.<init>(r1)
            F r1 = r2.f80194a
            r0.append(r1)
            java.lang.String r1 = " "
            r0.append(r1)
            S r2 = r2.f80195b
            r0.append(r2)
            java.lang.String r2 = "}"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
