package hk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A<T> implements java.util.Iterator<T>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final gk.r f59261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hk.T f59262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p044bk.c f59263c;

    public A(gk.r r2, hk.T r3, p044bk.c r4) {
            r1 = this;
            java.lang.String r0 = "json"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "deserializer"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.f59261a = r2
            r1.f59262b = r3
            r1.f59263c = r4
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r1 = this;
            hk.T r1 = r1.f59262b
            byte r1 = r1.w()
            r0 = 10
            if (r1 == r0) goto Lc
            r1 = 1
            return r1
        Lc:
            r1 = 0
            return r1
    }

    @Override // java.util.Iterator
    public final T next() {
            r7 = this;
            hk.U r0 = new hk.U
            hk.a0 r2 = hk.a0.OBJ
            bk.c r6 = r7.f59263c
            dk.e r4 = r6.getDescriptor()
            hk.T r3 = r7.f59262b
            gk.r r1 = r7.f59261a
            r5 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            java.lang.Object r7 = r0.a0(r6)
            return r7
    }

    @Override // java.util.Iterator
    public final void remove() {
            r1 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r1.<init>(r0)
            throw r1
    }
}
