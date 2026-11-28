package Lj;

import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b<K, V> extends Kj.b<K, V> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<K, a<V>> f11811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a<V> f11812d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Map<K, a<V>> mutableMap, K k10, a<V> aVar) {
        super(k10, aVar.f11808a);
        kotlin.jvm.internal.l.g(mutableMap, "mutableMap");
        this.f11811c = mutableMap;
        this.f11812d = aVar;
    }

    @Override // Kj.b, java.util.Map.Entry
    public final V getValue() {
        return this.f11812d.f11808a;
    }

    @Override // Kj.b, java.util.Map.Entry
    public final V setValue(V v9) {
        a<V> aVar = this.f11812d;
        a<V> aVar2 = new a<>(v9, aVar.f11809b, aVar.f11810c);
        this.f11812d = aVar2;
        this.f11811c.put(this.f11267a, aVar2);
        return aVar.f11808a;
    }
}
