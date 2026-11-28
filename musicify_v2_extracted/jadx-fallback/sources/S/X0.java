package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class X0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f18701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f18702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public S.F f18703c;

    public X0() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public X0(int r1) {
            r0 = this;
            r0.<init>()
            r1 = 0
            r0.f18701a = r1
            r1 = 1
            r0.f18702b = r1
            r1 = 0
            r0.f18703c = r1
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof S.X0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            S.X0 r5 = (S.X0) r5
            float r1 = r4.f18701a
            float r3 = r5.f18701a
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L17
            return r2
        L17:
            boolean r1 = r4.f18702b
            boolean r3 = r5.f18702b
            if (r1 == r3) goto L1e
            return r2
        L1e:
            S.F r4 = r4.f18703c
            S.F r5 = r5.f18703c
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L29
            return r2
        L29:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            float r0 = r3.f18701a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            boolean r2 = r3.f18702b
            int r0 = F9.j.b(r0, r1, r2)
            S.F r3 = r3.f18703c
            if (r3 != 0) goto L15
            r3 = 0
            goto L19
        L15:
            int r3 = r3.hashCode()
        L19:
            int r0 = r0 + r3
            int r0 = r0 * r1
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "RowColumnParentData(weight="
            r0.<init>(r1)
            float r1 = r2.f18701a
            r0.append(r1)
            java.lang.String r1 = ", fill="
            r0.append(r1)
            boolean r1 = r2.f18702b
            r0.append(r1)
            java.lang.String r1 = ", crossAxisAlignment="
            r0.append(r1)
            S.F r2 = r2.f18703c
            r0.append(r2)
            java.lang.String r2 = ", flowLayoutData=null)"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
