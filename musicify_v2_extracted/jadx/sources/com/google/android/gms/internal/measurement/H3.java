package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H3<K> implements Iterator<Map.Entry<K, Object>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Iterator<Map.Entry<K, Object>> f53449a;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f53449a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Map.Entry<K, Object> next = this.f53449a.next();
        if (!(next.getValue() instanceof G3)) {
            return next;
        }
        F3 f10 = new F3();
        f10.f53436a = next;
        return f10;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f53449a.remove();
    }
}
