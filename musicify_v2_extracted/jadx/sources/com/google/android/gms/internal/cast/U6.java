package com.google.android.gms.internal.cast;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U6 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterator f53010a;

    public U6(Iterator it) {
        this.f53010a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f53010a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.f53010a.next();
        return entry.getValue() instanceof V6 ? new T6(entry) : entry;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f53010a.remove();
    }
}
