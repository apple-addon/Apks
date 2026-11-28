package Uj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D<T> implements Nj.M0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p116f5.i f22909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.ThreadLocal<T> f22910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Uj.E f22911c;

    public D(p116f5.i r1, java.lang.ThreadLocal r2) {
            r0 = this;
            r0.<init>()
            r0.f22909a = r1
            r0.f22910b = r2
            Uj.E r1 = new Uj.E
            r1.<init>(r2)
            r0.f22911c = r1
            return
    }

    @Override // Nj.M0
    public final T f0(p108ei.e r2) {
            r1 = this;
            java.lang.ThreadLocal<T> r2 = r1.f22910b
            java.lang.Object r0 = r2.get()
            f5.i r1 = r1.f22909a
            r2.set(r1)
            return r0
    }

    @Override // p108ei.e
    public final <R> R fold(R r1, p308oi.p<? super R, ? super ei.e.a, ? extends R> r2) {
            r0 = this;
            java.lang.Object r0 = r2.invoke(r1, r0)
            return r0
    }

    @Override // p108ei.e
    public final <E extends ei.e.a> E get(ei.e.b<E> r2) {
            r1 = this;
            Uj.E r0 = r1.f22911c
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L9
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // ei.e.a
    public final ei.e.b<?> getKey() {
            r0 = this;
            Uj.E r0 = r0.f22911c
            return r0
    }

    @Override // p108ei.e
    public final p108ei.e minusKey(ei.e.b<?> r2) {
            r1 = this;
            Uj.E r0 = r1.f22911c
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto La
            ei.f r1 = p108ei.f.f57341a
        La:
            return r1
    }

    @Override // p108ei.e
    public final p108ei.e plus(p108ei.e r1) {
            r0 = this;
            ei.e r0 = ei.e.a.C0675a.c(r0, r1)
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ThreadLocal(value="
            r0.<init>(r1)
            f5.i r1 = r2.f22909a
            r0.append(r1)
            java.lang.String r1 = ", threadLocal = "
            r0.append(r1)
            java.lang.ThreadLocal<T> r2 = r2.f22910b
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    @Override // Nj.M0
    public final void v(java.lang.Object r1) {
            r0 = this;
            java.lang.ThreadLocal<T> r0 = r0.f22910b
            r0.set(r1)
            return
    }
}
