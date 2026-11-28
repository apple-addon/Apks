package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.Z2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17107Z2 implements Iterator {

    /* JADX INFO: renamed from: a */
    public int f55112a = 0;

    /* JADX INFO: renamed from: b */
    public final int f55113b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC17093X2 f55114c;

    public C17107Z2(AbstractC17093X2 abstractC17093X2) {
        this.f55114c = abstractC17093X2;
        this.f55113b = abstractC17093X2.mo21383r();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f55112a < this.f55113b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i10 = this.f55112a;
        if (i10 >= this.f55113b) {
            throw new NoSuchElementException();
        }
        this.f55112a = i10 + 1;
        return Byte.valueOf(this.f55114c.mo21382q(i10));
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
