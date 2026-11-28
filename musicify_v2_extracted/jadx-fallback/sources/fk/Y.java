package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Y<T> implements p044bk.c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p044bk.c<T> f58292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final fk.j0 f58293b;

    public Y(p044bk.c<T> r2) {
            r1 = this;
            java.lang.String r0 = "serializer"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f58292a = r2
            fk.j0 r0 = new fk.j0
            dk.e r2 = r2.getDescriptor()
            r0.<init>(r2)
            r1.f58293b = r0
            return
    }

    @Override // p044bk.b
    public final T deserialize(ek.c r2) {
            r1 = this;
            java.lang.String r0 = "decoder"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r2.t0()
            if (r0 == 0) goto L12
            bk.c<T> r1 = r1.f58292a
            java.lang.Object r1 = r2.a0(r1)
            return r1
        L12:
            r1 = 0
            return r1
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L1e
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<fk.Y> r3 = fk.Y.class
            if (r3 == r2) goto L10
            goto L1e
        L10:
            fk.Y r5 = (fk.Y) r5
            bk.c<T> r4 = r4.f58292a
            bk.c<T> r5 = r5.f58292a
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L1d
            return r1
        L1d:
            return r0
        L1e:
            return r1
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            fk.j0 r0 = r0.f58293b
            return r0
    }

    public final int hashCode() {
            r0 = this;
            bk.c<T> r0 = r0.f58292a
            int r0 = r0.hashCode()
            return r0
    }

    @Override // p044bk.j
    public final void serialize(ek.d r2, T r3) {
            r1 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r2, r0)
            if (r3 == 0) goto L10
            r2.m0()
            bk.c<T> r1 = r1.f58292a
            r2.P(r1, r3)
            return
        L10:
            r2.b0()
            return
    }
}
