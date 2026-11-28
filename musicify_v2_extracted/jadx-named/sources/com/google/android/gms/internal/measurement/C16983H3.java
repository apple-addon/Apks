package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.H3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16983H3<K> implements Iterator<Map.Entry<K, Object>> {

    /* JADX INFO: renamed from: a */
    public Iterator<Map.Entry<K, Object>> f54890a;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f54890a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Map.Entry<K, Object> next = this.f54890a.next();
        if (!(next.getValue() instanceof C16976G3)) {
            return next;
        }
        C16969F3 c16969f3 = new C16969F3();
        c16969f3.f54877a = next;
        return c16969f3;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f54890a.remove();
    }
}
