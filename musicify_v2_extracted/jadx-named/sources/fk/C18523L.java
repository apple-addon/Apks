package fk;

import dk.InterfaceC18177e;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;

/* JADX INFO: renamed from: fk.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18523L<K, V> extends AbstractC18531U<K, V, Map<K, ? extends V>, LinkedHashMap<K, V>> {

    /* JADX INFO: renamed from: c */
    public final C18522K f59824c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18523L(InterfaceC10091c<K> kSerializer, InterfaceC10091c<V> vSerializer) {
        super(kSerializer, vSerializer);
        C19981l.m26525g(kSerializer, "kSerializer");
        C19981l.m26525g(vSerializer, "vSerializer");
        InterfaceC18177e keyDesc = kSerializer.getDescriptor();
        InterfaceC18177e valueDesc = vSerializer.getDescriptor();
        C19981l.m26525g(keyDesc, "keyDesc");
        C19981l.m26525g(valueDesc, "valueDesc");
        this.f59824c = new C18522K("kotlin.collections.LinkedHashMap", keyDesc, valueDesc);
    }

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: a */
    public final Object mo24709a() {
        return new LinkedHashMap();
    }

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: b */
    public final int mo24710b(Object obj) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
        C19981l.m26525g(linkedHashMap, "<this>");
        return linkedHashMap.size() * 2;
    }

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: c */
    public final Iterator mo24711c(Object obj) {
        Map map = (Map) obj;
        C19981l.m26525g(map, "<this>");
        return map.entrySet().iterator();
    }

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: d */
    public final int mo24704d(Object obj) {
        Map map = (Map) obj;
        C19981l.m26525g(map, "<this>");
        return map.size();
    }

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: g */
    public final Object mo24706g(Object obj) {
        C19981l.m26525g(null, "<this>");
        return new LinkedHashMap((Map) null);
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return this.f59824c;
    }

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: h */
    public final Object mo24712h(Object obj) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
        C19981l.m26525g(linkedHashMap, "<this>");
        return linkedHashMap;
    }
}
