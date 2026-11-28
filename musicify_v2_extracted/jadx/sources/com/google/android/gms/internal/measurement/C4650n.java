package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4650n implements Iterator<InterfaceC4671q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Iterator f53826a;

    public C4650n(Iterator it) {
        this.f53826a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f53826a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ InterfaceC4671q next() {
        return new C4684s((String) this.f53826a.next());
    }
}
