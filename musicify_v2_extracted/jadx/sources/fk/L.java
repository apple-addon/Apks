package fk;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class L<K, V> extends U<K, V, Map<K, ? extends V>, LinkedHashMap<K, V>> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final K f58274c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(p044bk.c<K> kSerializer, p044bk.c<V> vSerializer) {
        super(kSerializer, vSerializer);
        kotlin.jvm.internal.l.g(kSerializer, "kSerializer");
        kotlin.jvm.internal.l.g(vSerializer, "vSerializer");
        p088dk.e keyDesc = kSerializer.getDescriptor();
        p088dk.e valueDesc = vSerializer.getDescriptor();
        kotlin.jvm.internal.l.g(keyDesc, "keyDesc");
        kotlin.jvm.internal.l.g(valueDesc, "valueDesc");
        this.f58274c = new K("kotlin.collections.LinkedHashMap", keyDesc, valueDesc);
    }

    @Override // fk.AbstractC4955a
    public final Object a() {
        return new LinkedHashMap();
    }

    @Override // fk.AbstractC4955a
    public final int b(Object obj) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
        kotlin.jvm.internal.l.g(linkedHashMap, "<this>");
        return linkedHashMap.size() * 2;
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
        return new LinkedHashMap((Map) null);
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
        return this.f58274c;
    }

    @Override // fk.AbstractC4955a
    public final Object h(Object obj) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
        kotlin.jvm.internal.l.g(linkedHashMap, "<this>");
        return linkedHashMap;
    }
}
