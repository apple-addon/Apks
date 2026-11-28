package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17264v implements Iterator<InterfaceC17229q> {

    /* JADX INFO: renamed from: a */
    public int f55344a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17243s f55345b;

    public C17264v(C17243s c17243s) {
        this.f55345b = c17243s;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f55344a < this.f55345b.f55318a.length();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ InterfaceC17229q next() {
        if (this.f55344a >= this.f55345b.f55318a.length()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f55344a;
        this.f55344a = i10 + 1;
        return new C17243s(String.valueOf(i10));
    }
}
