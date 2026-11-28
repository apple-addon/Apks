package p003a0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements V0.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Va.t f28633a;

    public d(Va.t r1) {
            r0 = this;
            r0.<init>()
            r0.f28633a = r1
            return
    }

    @Override // V0.f0
    public final V0.U a(long r2, O1.n r4, O1.c r5) {
            r1 = this;
            V0.k r5 = V0.C2547m.a()
            U0.f r0 = new U0.f
            r0.<init>(r2)
            Va.t r1 = r1.f28633a
            r1.invoke(r5, r0, r4)
            r5.close()
            V0.U$a r1 = new V0.U$a
            r1.<init>(r5)
            return r1
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L14
        L3:
            boolean r0 = r3 instanceof p003a0.d
            r1 = 0
            if (r0 == 0) goto Lb
            a0.d r3 = (p003a0.d) r3
            goto Lc
        Lb:
            r3 = r1
        Lc:
            if (r3 == 0) goto L10
            Va.t r1 = r3.f28633a
        L10:
            Va.t r2 = r2.f28633a
            if (r1 != r2) goto L16
        L14:
            r2 = 1
            return r2
        L16:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r0 = this;
            Va.t r0 = r0.f28633a
            int r0 = r0.hashCode()
            return r0
    }
}
