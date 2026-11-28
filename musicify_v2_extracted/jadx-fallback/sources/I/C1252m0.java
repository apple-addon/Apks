package I;

/* JADX INFO: renamed from: I.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1252m0<T> implements I.InterfaceC1249l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I.E f6797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f6798b;

    public C1252m0(I.E r1, long r2) {
            r0 = this;
            r0.<init>()
            r0.f6797a = r1
            r0.f6798b = r2
            return
    }

    @Override // I.InterfaceC1249l
    public final <V extends I.AbstractC1262s> I.j1<V> a(I.S0<T, V> r4) {
            r3 = this;
            I.E r0 = r3.f6797a
            I.j1 r4 = r0.a(r4)
            I.n0 r0 = new I.n0
            long r1 = r3.f6798b
            r0.<init>(r4, r1)
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            boolean r0 = r5 instanceof I.C1252m0
            if (r0 != 0) goto L5
            goto L1b
        L5:
            I.m0 r5 = (I.C1252m0) r5
            long r0 = r5.f6798b
            long r2 = r4.f6798b
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L1b
            I.E r5 = r5.f6797a
            I.E r4 = r4.f6797a
            boolean r4 = kotlin.jvm.internal.l.c(r5, r4)
            if (r4 == 0) goto L1b
            r4 = 1
            return r4
        L1b:
            r4 = 0
            return r4
    }

    public final int hashCode() {
            r3 = this;
            I.E r0 = r3.f6797a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            long r1 = r3.f6798b
            int r3 = java.lang.Long.hashCode(r1)
            int r3 = r3 + r0
            return r3
    }
}
