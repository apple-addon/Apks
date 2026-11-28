package X2;

/* JADX INFO: renamed from: X2.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2706h implements X2.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X2.s f25513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X2.s f25514b;

    public C2706h(X2.s r1, X2.s r2) {
            r0 = this;
            r0.<init>()
            r0.f25513a = r1
            r0.f25514b = r2
            return
    }

    @Override // X2.s
    public final boolean a(p308oi.l<? super X2.s.b, java.lang.Boolean> r2) {
            r1 = this;
            X2.s r0 = r1.f25513a
            boolean r0 = r0.a(r2)
            if (r0 != 0) goto L13
            X2.s r1 = r1.f25514b
            boolean r1 = r1.a(r2)
            if (r1 == 0) goto L11
            goto L13
        L11:
            r1 = 0
            return r1
        L13:
            r1 = 1
            return r1
    }

    @Override // X2.s
    public final <R> R b(R r2, p308oi.p<? super R, ? super X2.s.b, ? extends R> r3) {
            r1 = this;
            X2.s r0 = r1.f25513a
            java.lang.Object r2 = r0.b(r2, r3)
            X2.s r1 = r1.f25514b
            java.lang.Object r1 = r1.b(r2, r3)
            return r1
    }

    @Override // X2.s
    public final boolean c(S.z1 r2) {
            r1 = this;
            X2.s r0 = r1.f25513a
            boolean r0 = r0.c(r2)
            if (r0 == 0) goto L12
            X2.s r1 = r1.f25514b
            boolean r1 = r1.c(r2)
            if (r1 == 0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof X2.C2706h
            if (r0 == 0) goto L1c
            X2.h r3 = (X2.C2706h) r3
            X2.s r0 = r3.f25513a
            X2.s r1 = r2.f25513a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 == 0) goto L1c
            X2.s r2 = r2.f25514b
            X2.s r3 = r3.f25514b
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 == 0) goto L1c
            r2 = 1
            return r2
        L1c:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r1 = this;
            X2.s r0 = r1.f25513a
            int r0 = r0.hashCode()
            X2.s r1 = r1.f25514b
            int r1 = r1.hashCode()
            int r1 = r1 * 31
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "["
            r0.<init>(r1)
            Rj.v r1 = new Rj.v
            r2 = 1
            r1.<init>(r2)
            java.lang.String r2 = ""
            java.lang.Object r3 = r3.b(r2, r1)
            java.lang.String r3 = (java.lang.String) r3
            r1 = 93
            java.lang.String r3 = H.C1151a.f(r0, r3, r1)
            return r3
    }
}
