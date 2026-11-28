package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17151f implements Iterator<InterfaceC17229q> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Iterator f55176a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Iterator f55177b;

    public C17151f(Iterator it, Iterator it2) {
        this.f55176a = it;
        this.f55177b = it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f55176a.hasNext()) {
            return true;
        }
        return this.f55177b.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ InterfaceC17229q next() {
        Iterator it = this.f55176a;
        if (it.hasNext()) {
            return new C17243s(((Integer) it.next()).toString());
        }
        Iterator it2 = this.f55177b;
        if (it2.hasNext()) {
            return new C17243s((String) it2.next());
        }
        throw new NoSuchElementException();
    }
}
