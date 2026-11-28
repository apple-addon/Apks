package fk;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E<K, V> extends U<K, V, Map<K, ? extends V>, HashMap<K, V>> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final D f58266c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(p044bk.c<K> kSerializer, p044bk.c<V> vSerializer) {
        super(kSerializer, vSerializer);
        kotlin.jvm.internal.l.g(kSerializer, "kSerializer");
        kotlin.jvm.internal.l.g(vSerializer, "vSerializer");
        this.f58266c = new D(kSerializer.getDescriptor(), vSerializer.getDescriptor());
    }

    @Override // fk.AbstractC4955a
    public final Object a() {
        return new HashMap();
    }

    @Override // fk.AbstractC4955a
    public final int b(Object obj) {
        HashMap map = (HashMap) obj;
        kotlin.jvm.internal.l.g(map, "<this>");
        return map.size() * 2;
    }

    @Override // fk.AbstractC4955a
    public final Iterator c(Object obj) {
        Map map = (Map) obj;
        kotlin.jvm.internal.l.g(map, "<this>");
        return map.entrySet().iterator();
    }

    @Override // fk.AbstractC4955a
    public final int d(Object obj) {
        Map map = (Map) obj;
        kotlin.jvm.internal.l.g(map, "<this>");
        return map.size();
    }

    @Override // fk.AbstractC4955a
    public final Object g(Object obj) {
        kotlin.jvm.internal.l.g(null, "<this>");
        return new HashMap((Map) null);
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
        return this.f58266c;
    }

    @Override // fk.AbstractC4955a
    public final Object h(Object obj) {
        HashMap map = (HashMap) obj;
        kotlin.jvm.internal.l.g(map, "<this>");
        return map;
    }
}
