package p251Lj;

import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p232Kj.C3383b;

/* JADX INFO: renamed from: Lj.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3546b<K, V> extends C3383b<K, V> {

    /* JADX INFO: renamed from: c */
    public final Map<K, C3545a<V>> f11950c;

    /* JADX INFO: renamed from: d */
    public C3545a<V> f11951d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3546b(Map<K, C3545a<V>> mutableMap, K k10, C3545a<V> c3545a) {
        super(k10, c3545a.f11947a);
        C19981l.m26525g(mutableMap, "mutableMap");
        this.f11950c = mutableMap;
        this.f11951d = c3545a;
    }

    @Override // p232Kj.C3383b, java.util.Map.Entry
    public final V getValue() {
        return this.f11951d.f11947a;
    }

    @Override // p232Kj.C3383b, java.util.Map.Entry
    public final V setValue(V v9) {
        C3545a<V> c3545a = this.f11951d;
        C3545a<V> c3545a2 = new C3545a<>(v9, c3545a.f11948b, c3545a.f11949c);
        this.f11951d = c3545a2;
        this.f11950c.put(this.f11393a, c3545a2);
        return c3545a.f11947a;
    }
}
