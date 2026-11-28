package com.google.android.gms.internal.measurement;

import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F3<K> implements Map.Entry<K, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map.Entry<K, G3> f53436a;

    @Override // java.util.Map.Entry
    public final K getKey() {
        return this.f53436a.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.f53436a.getValue() == null) {
            return null;
        }
        throw new NoSuchMethodError();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (!(obj instanceof T3)) {
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }
        G3 value = this.f53436a.getValue();
        T3 t9 = value.f53464a;
        value.f53465b = null;
        value.f53464a = (T3) obj;
        return t9;
    }
}
