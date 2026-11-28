package com.google.android.gms.internal.cast;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.o6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16831o6 implements Iterator {

    /* JADX INFO: renamed from: a */
    public int f54670a = 0;

    /* JADX INFO: renamed from: b */
    public final int f54671b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC16867s6 f54672c;

    public C16831o6(AbstractC16867s6 abstractC16867s6) {
        this.f54672c = abstractC16867s6;
        this.f54671b = abstractC16867s6.mo20635f();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f54670a < this.f54671b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i10 = this.f54670a;
        if (i10 >= this.f54671b) {
            throw new NoSuchElementException();
        }
        this.f54670a = i10 + 1;
        return Byte.valueOf(this.f54672c.mo20634e(i10));
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
