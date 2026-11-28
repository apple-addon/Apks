package p858ri;

import kotlin.jvm.internal.C19981l;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: ri.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC22997a<V> {

    /* JADX INFO: renamed from: a */
    public V f76874a;

    public AbstractC22997a(V v9) {
        this.f76874a = v9;
    }

    /* JADX INFO: renamed from: a */
    public void mo8856a(InterfaceC23823l<?> property, V v9, V v10) {
        C19981l.m26525g(property, "property");
    }

    /* JADX INFO: renamed from: b */
    public void mo24702b(InterfaceC23823l property) {
        C19981l.m26525g(property, "property");
    }

    /* JADX INFO: renamed from: c */
    public final V m29329c(Object obj, InterfaceC23823l<?> property) {
        C19981l.m26525g(property, "property");
        return this.f76874a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public final void m29330d(Object obj, InterfaceC23823l property) {
        C19981l.m26525g(property, "property");
        V v9 = this.f76874a;
        mo24702b(property);
        this.f76874a = obj;
        mo8856a(property, v9, obj);
    }

    public final String toString() {
        return "ObservableProperty(value=" + this.f76874a + ')';
    }
}
