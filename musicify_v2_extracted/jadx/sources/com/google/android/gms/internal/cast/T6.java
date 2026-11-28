package com.google.android.gms.internal.cast;

import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class T6 implements Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map.Entry f52999a;

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f52999a.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (((V6) this.f52999a.getValue()) == null) {
            return null;
        }
        throw null;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (!(obj instanceof i7)) {
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }
        V6 v9 = (V6) this.f52999a.getValue();
        i7 i7Var = v9.f53025a;
        v9.f53026b = null;
        v9.f53025a = (i7) obj;
        return i7Var;
    }
}
