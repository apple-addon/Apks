package p506z0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m1 implements N0.e, java.lang.Iterable<java.lang.Object>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p506z0.l1 f86078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f86079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f86080c;

    public m1(p506z0.l1 r1, int r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f86078a = r1
            r0.f86079b = r2
            r0.f86080c = r3
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof p506z0.m1
            if (r0 == 0) goto L1e
            z0.m1 r3 = (p506z0.m1) r3
            int r0 = r3.f86079b
            int r1 = r2.f86079b
            if (r0 != r1) goto L1e
            int r0 = r3.f86080c
            int r1 = r2.f86080c
            if (r0 != r1) goto L1e
            z0.l1 r3 = r3.f86078a
            z0.l1 r2 = r2.f86078a
            boolean r2 = kotlin.jvm.internal.l.c(r3, r2)
            if (r2 == 0) goto L1e
            r2 = 1
            return r2
        L1e:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r1 = this;
            z0.l1 r0 = r1.f86078a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            int r1 = r1.f86079b
            int r0 = r0 + r1
            return r0
    }

    @Override // java.lang.Iterable
    public final java.util.Iterator<java.lang.Object> iterator() {
            r5 = this;
            z0.l1 r0 = r5.f86078a
            int r1 = r0.f86074h
            int r2 = r5.f86080c
            if (r1 == r2) goto Lb
            p506z0.n1.f()
        Lb:
            int r5 = r5.f86079b
            z0.a0 r1 = r0.s(r5)
            if (r1 == 0) goto L1e
            z0.B1 r2 = new z0.B1
            z0.b r3 = new z0.b
            r3.<init>(r5)
            r2.<init>(r0, r5, r1, r3)
            return r2
        L1e:
            z0.Z r1 = new z0.Z
            int r2 = r5 + 1
            int[] r3 = r0.f86067a
            int r4 = r5 * 5
            int r4 = r4 + 3
            r3 = r3[r4]
            int r3 = r3 + r5
            r1.<init>(r0, r2, r3)
            return r1
    }
}
