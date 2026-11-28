package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4594f implements Iterator<InterfaceC4671q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Iterator f53732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Iterator f53733b;

    public C4594f(Iterator it, Iterator it2) {
        this.f53732a = it;
        this.f53733b = it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f53732a.hasNext()) {
            return true;
        }
        return this.f53733b.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ InterfaceC4671q next() {
        Iterator it = this.f53732a;
        if (it.hasNext()) {
            return new C4684s(((Integer) it.next()).toString());
        }
        Iterator it2 = this.f53733b;
        if (it2.hasNext()) {
            return new C4684s((String) it2.next());
        }
        throw new NoSuchElementException();
    }
}
