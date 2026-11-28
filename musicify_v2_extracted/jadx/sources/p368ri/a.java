package p368ri;

import p445vi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public V f75148a;

    public a(V v9) {
        this.f75148a = v9;
    }

    public void a(l<?> property, V v9, V v10) {
        kotlin.jvm.internal.l.g(property, "property");
    }

    public void b(l property) {
        kotlin.jvm.internal.l.g(property, "property");
    }

    public final V c(Object obj, l<?> property) {
        kotlin.jvm.internal.l.g(property, "property");
        return this.f75148a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(Object obj, l property) {
        kotlin.jvm.internal.l.g(property, "property");
        V v9 = this.f75148a;
        b(property);
        this.f75148a = obj;
        a(property, v9, obj);
    }

    public final String toString() {
        return "ObservableProperty(value=" + this.f75148a + ')';
    }
}
