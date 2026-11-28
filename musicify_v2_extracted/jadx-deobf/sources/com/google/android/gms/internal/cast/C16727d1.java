package com.google.android.gms.internal.cast;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.d1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16727d1 extends AbstractC16880u1 implements ListIterator {

    /* JADX INFO: renamed from: a */
    public final int f54549a;

    /* JADX INFO: renamed from: b */
    public int f54550b;

    /* JADX INFO: renamed from: c */
    public final AbstractC16745f1 f54551c;

    public C16727d1(AbstractC16745f1 abstractC16745f1, int i10) {
        int size = abstractC16745f1.size();
        C16667W0.m20464c(i10, size);
        this.f54549a = size;
        this.f54550b = i10;
        this.f54551c = abstractC16745f1;
    }

    /* JADX INFO: renamed from: a */
    public final Object m20519a(int i10) {
        return this.f54551c.get(i10);
    }

    @Override // java.util.ListIterator
    @Deprecated
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f54550b < this.f54549a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f54550b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f54550b;
        this.f54550b = i10 + 1;
        return m20519a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f54550b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f54550b - 1;
        this.f54550b = i10;
        return m20519a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f54550b - 1;
    }

    @Override // java.util.ListIterator
    @Deprecated
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
