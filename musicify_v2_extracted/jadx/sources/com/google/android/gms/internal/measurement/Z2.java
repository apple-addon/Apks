package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Z2 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53668a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f53669b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ X2 f53670c;

    public Z2(X2 x10) {
        this.f53670c = x10;
        this.f53669b = x10.r();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f53668a < this.f53669b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i10 = this.f53668a;
        if (i10 >= this.f53669b) {
            throw new NoSuchElementException();
        }
        this.f53668a = i10 + 1;
        return Byte.valueOf(this.f53670c.q(i10));
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
