package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S1.U f78445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f78446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f78447c;

    public O2() {
            r1 = this;
            r1.<init>()
            S1.U r0 = S1.U.Inherit
            r1.f78445a = r0
            r0 = 1
            r1.f78446b = r0
            r1.f78447c = r0
            return
    }

    public O2(int r1) {
            r0 = this;
            r0.<init>()
            S1.U r1 = S1.U.Inherit
            r0.f78445a = r1
            r1 = 1
            r0.f78446b = r1
            r0.f78447c = r1
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L20
        L3:
            boolean r0 = r3 instanceof p446w0.O2
            if (r0 != 0) goto L8
            goto L1e
        L8:
            w0.O2 r3 = (p446w0.O2) r3
            S1.U r0 = r3.f78445a
            S1.U r1 = r2.f78445a
            if (r1 == r0) goto L11
            goto L1e
        L11:
            boolean r0 = r2.f78447c
            boolean r1 = r3.f78447c
            if (r0 == r1) goto L18
            goto L1e
        L18:
            boolean r2 = r2.f78446b
            boolean r3 = r3.f78446b
            if (r2 == r3) goto L20
        L1e:
            r2 = 0
            return r2
        L20:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r3 = this;
            S1.U r0 = r3.f78445a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            boolean r1 = r3.f78446b
            r2 = 29791(0x745f, float:4.1746E-41)
            int r0 = F9.j.b(r0, r2, r1)
            boolean r3 = r3.f78447c
            int r3 = java.lang.Boolean.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }
}
