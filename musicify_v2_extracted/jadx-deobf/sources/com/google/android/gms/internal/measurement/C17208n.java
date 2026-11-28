package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17208n implements Iterator<InterfaceC17229q> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Iterator f55270a;

    public C17208n(Iterator it) {
        this.f55270a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f55270a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ InterfaceC17229q next() {
        return new C17243s((String) this.f55270a.next());
    }
}
