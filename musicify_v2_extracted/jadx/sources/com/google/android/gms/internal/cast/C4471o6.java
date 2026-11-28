package com.google.android.gms.internal.cast;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.o6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4471o6 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53231a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f53232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC4502s6 f53233c;

    public C4471o6(AbstractC4502s6 abstractC4502s6) {
        this.f53233c = abstractC4502s6;
        this.f53232b = abstractC4502s6.f();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f53231a < this.f53232b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i10 = this.f53231a;
        if (i10 >= this.f53232b) {
            throw new NoSuchElementException();
        }
        this.f53231a = i10 + 1;
        return Byte.valueOf(this.f53233c.e(i10));
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
