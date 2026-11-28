package G9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K6.a f5148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f5149b;

    public b(K6.a r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "errorType"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f5148a = r2
            r1.f5149b = r3
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof G9.b
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            G9.b r5 = (G9.b) r5
            K6.a r1 = r5.f5148a
            K6.a r3 = r4.f5148a
            if (r3 == r1) goto L13
            return r2
        L13:
            java.lang.String r4 = r4.f5149b
            java.lang.String r5 = r5.f5149b
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L1e
            return r2
        L1e:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            K6.a r0 = r1.f5148a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.lang.String r1 = r1.f5149b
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
            java.lang.String r1 = "AnthemError(errorType="
            r0.<init>(r1)
            K6.a r1 = r2.f5148a
            r0.append(r1)
            java.lang.String r1 = ", errorDescription="
            r0.append(r1)
            java.lang.String r2 = r2.f5149b
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
