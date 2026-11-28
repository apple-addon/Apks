package fk;

import dk.InterfaceC18177e;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;

/* JADX INFO: renamed from: fk.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18516E<K, V> extends AbstractC18531U<K, V, Map<K, ? extends V>, HashMap<K, V>> {

    /* JADX INFO: renamed from: c */
    public final C18515D f59816c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18516E(InterfaceC10091c<K> kSerializer, InterfaceC10091c<V> vSerializer) {
        super(kSerializer, vSerializer);
        C19981l.m26525g(kSerializer, "kSerializer");
        C19981l.m26525g(vSerializer, "vSerializer");
        this.f59816c = new C18515D(kSerializer.getDescriptor(), vSerializer.getDescriptor());
    }

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: a */
    public final Object mo24709a() {
        return new HashMap();
    }

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: b */
    public final int mo24710b(Object obj) {
        HashMap map = (HashMap) obj;
        C19981l.m26525g(map, "<this>");
        return map.size() * 2;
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
        return new HashMap((Map) null);
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return this.f59816c;
    }

    @Override // fk.AbstractC18537a
    /* JADX INFO: renamed from: h */
    public final Object mo24712h(Object obj) {
        HashMap map = (HashMap) obj;
        C19981l.m26525g(map, "<this>");
        return map;
    }
}
