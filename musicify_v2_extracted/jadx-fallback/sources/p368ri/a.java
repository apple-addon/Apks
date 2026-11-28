package p368ri;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public V f75148a;

    public a(V r1) {
            r0 = this;
            r0.<init>()
            r0.f75148a = r1
            return
    }

    public void a(p445vi.l<?> r1, V r2, V r3) {
            r0 = this;
            java.lang.String r0 = "property"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    public void b(p445vi.l r1) {
            r0 = this;
            java.lang.String r0 = "property"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    public final V c(java.lang.Object r1, p445vi.l<?> r2) {
            r0 = this;
            java.lang.String r1 = "property"
            kotlin.jvm.internal.l.g(r2, r1)
            V r0 = r0.f75148a
            return r0
    }

    public final void d(java.lang.Object r2, p445vi.l r3) {
            r1 = this;
            java.lang.String r0 = "property"
            kotlin.jvm.internal.l.g(r3, r0)
            V r0 = r1.f75148a
            r1.b(r3)
            r1.f75148a = r2
            r1.a(r3, r0, r2)
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ObservableProperty(value="
            r0.<init>(r1)
            V r2 = r2.f75148a
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
