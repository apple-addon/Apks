package E0;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import p042bi.AbstractC3141e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class d<K, V> extends AbstractC3141e<K, V> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f3012c = new d(t.f3036e, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t<K, V> f3013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3014b;

    public d(t<K, V> tVar, int i10) {
        this.f3013a = tVar;
        this.f3014b = i10;
    }

    @Override // p042bi.AbstractC3141e
    public final Set<Map.Entry<K, V>> b() {
        return new n(this);
    }

    @Override // p042bi.AbstractC3141e
    public final Set c() {
        return new p(this);
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.f3013a.d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // p042bi.AbstractC3141e
    public final int d() {
        return this.f3014b;
    }

    @Override // p042bi.AbstractC3141e
    public final Collection f() {
        return new r(this);
    }

    @Override // java.util.Map
    public V get(Object obj) {
        return (V) this.f3013a.g(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    public final d h(Object obj, F0.a aVar) {
        t.a aVarU = this.f3013a.u(obj != null ? obj.hashCode() : 0, 0, obj, aVar);
        if (aVarU == null) {
            return this;
        }
        return new d(aVarU.f3041a, this.f3014b + aVarU.f3042b);
    }
}
