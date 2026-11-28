package Uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H extends Uf.z0<java.util.Map.Entry<java.lang.Object, java.lang.Object>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uf.z0 f22687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Object f22688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Uf.z0 f22689c;

    public H(Uf.I r2) {
            r1 = this;
            r1.<init>()
            Uf.m0 r2 = r2.f22690e
            Uf.L<java.util.Map$Entry<K, V>> r0 = r2.f22676a
            if (r0 != 0) goto Lf
            Uf.m0$a r0 = r2.c()
            r2.f22676a = r0
        Lf:
            Uf.z0 r2 = r0.r()
            r1.f22687a = r2
            r2 = 0
            r1.f22688b = r2
            Uf.Q$a r2 = Uf.Q.a.f22714d
            r1.f22689c = r2
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r1 = this;
            Uf.z0 r0 = r1.f22689c
            boolean r0 = r0.hasNext()
            if (r0 != 0) goto L13
            Uf.z0 r1 = r1.f22687a
            boolean r1 = r1.hasNext()
            if (r1 == 0) goto L11
            goto L13
        L11:
            r1 = 0
            return r1
        L13:
            r1 = 1
            return r1
    }

    @Override // java.util.Iterator
    public final java.lang.Object next() {
            r2 = this;
            Uf.z0 r0 = r2.f22689c
            boolean r0 = r0.hasNext()
            if (r0 != 0) goto L22
            Uf.z0 r0 = r2.f22687a
            java.lang.Object r0 = r0.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            r2.f22688b = r1
            java.lang.Object r0 = r0.getValue()
            Uf.C r0 = (Uf.C) r0
            Uf.z0 r0 = r0.r()
            r2.f22689c = r0
        L22:
            java.lang.Object r0 = r2.f22688b
            java.util.Objects.requireNonNull(r0)
            Uf.z0 r2 = r2.f22689c
            java.lang.Object r2 = r2.next()
            Uf.D r1 = new Uf.D
            r1.<init>(r0, r2)
            return r1
    }
}
