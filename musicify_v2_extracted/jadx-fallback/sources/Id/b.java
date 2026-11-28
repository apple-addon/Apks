package Id;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends Id.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Id.g.a f7597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7598b;

    public b(Id.g.a r1, long r2) {
            r0 = this;
            r0.<init>()
            if (r1 == 0) goto La
            r0.f7597a = r1
            r0.f7598b = r2
            return
        La:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null status"
            r0.<init>(r1)
            throw r0
    }

    @Override // Id.g
    public final long a() {
            r2 = this;
            long r0 = r2.f7598b
            return r0
    }

    @Override // Id.g
    public final Id.g.a b() {
            r0 = this;
            Id.g$a r0 = r0.f7597a
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L3
            goto L1f
        L3:
            boolean r0 = r3 instanceof Id.g
            if (r0 == 0) goto L21
            Id.g r3 = (Id.g) r3
            Id.g$a r0 = r3.b()
            Id.g$a r1 = r2.f7597a
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L21
            long r0 = r2.f7598b
            long r2 = r3.a()
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto L21
        L1f:
            r2 = 1
            return r2
        L21:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r6 = this;
            Id.g$a r0 = r6.f7597a
            int r0 = r0.hashCode()
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            r1 = 32
            long r2 = r6.f7598b
            long r4 = r2 >>> r1
            long r1 = r4 ^ r2
            int r6 = (int) r1
            r6 = r6 ^ r0
            return r6
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BackendResponse{status="
            r0.<init>(r1)
            Id.g$a r1 = r3.f7597a
            r0.append(r1)
            java.lang.String r1 = ", nextRequestWaitMillis="
            r0.append(r1)
            long r1 = r3.f7598b
            java.lang.String r3 = "}"
            java.lang.String r3 = F9.k.b(r1, r3, r0)
            return r3
    }
}
