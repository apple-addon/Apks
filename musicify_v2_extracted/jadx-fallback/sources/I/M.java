package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M<T> implements I.InterfaceC1249l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I.A<T> f6629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I.EnumC1242h0 f6630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f6631c;

    public M() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public M(I.A r1, I.EnumC1242h0 r2, long r3) {
            r0 = this;
            r0.<init>()
            r0.f6629a = r1
            r0.f6630b = r2
            r0.f6631c = r3
            return
    }

    @Override // I.InterfaceC1249l
    public final <V extends I.AbstractC1262s> I.j1<V> a(I.S0<T, V> r4) {
            r3 = this;
            I.r1 r0 = new I.r1
            I.A<T> r1 = r3.f6629a
            I.n1 r4 = r1.a(r4)
            long r1 = r3.f6631c
            I.h0 r3 = r3.f6630b
            r0.<init>(r4, r3, r1)
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            boolean r0 = r5 instanceof I.M
            r1 = 0
            if (r0 == 0) goto L21
            I.M r5 = (I.M) r5
            I.A<T> r0 = r5.f6629a
            I.A<T> r2 = r4.f6629a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 == 0) goto L21
            I.h0 r0 = r5.f6630b
            I.h0 r2 = r4.f6630b
            if (r0 != r2) goto L21
            long r2 = r5.f6631c
            long r4 = r4.f6631c
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 != 0) goto L21
            r4 = 1
            return r4
        L21:
            return r1
    }

    public final int hashCode() {
            r4 = this;
            I.A<T> r0 = r4.f6629a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            I.h0 r1 = r4.f6630b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            long r2 = r4.f6631c
            int r4 = java.lang.Long.hashCode(r2)
            int r4 = r4 + r1
            return r4
    }
}
