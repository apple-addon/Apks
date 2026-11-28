package com.google.android.gms.internal.measurement;

import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.F3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16969F3<K> implements Map.Entry<K, Object> {

    /* JADX INFO: renamed from: a */
    public Map.Entry<K, C16976G3> f54877a;

    @Override // java.util.Map.Entry
    public final K getKey() {
        return this.f54877a.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.f54877a.getValue() == null) {
            return null;
        }
        throw new NoSuchMethodError();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (!(obj instanceof InterfaceC17066T3)) {
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }
        C16976G3 value = this.f54877a.getValue();
        InterfaceC17066T3 interfaceC17066T3 = value.f54905a;
        value.f54906b = null;
        value.f54905a = (InterfaceC17066T3) obj;
        return interfaceC17066T3;
    }
}
