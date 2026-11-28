package com.google.android.gms.internal.play_billing;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17299A extends AbstractC17370S implements ListIterator {

    /* JADX INFO: renamed from: a */
    public final int f55381a;

    /* JADX INFO: renamed from: b */
    public int f55382b;

    /* JADX INFO: renamed from: c */
    public final AbstractC17311D f55383c;

    public C17299A(AbstractC17311D abstractC17311D, int i10) {
        int size = abstractC17311D.size();
        C17487r.m22147b(i10, size);
        this.f55381a = size;
        this.f55382b = i10;
        this.f55383c = abstractC17311D;
    }

    /* JADX INFO: renamed from: a */
    public final Object m21770a(int i10) {
        return this.f55383c.get(i10);
    }

    @Override // java.util.ListIterator
    @Deprecated
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f55382b < this.f55381a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f55382b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f55382b;
        this.f55382b = i10 + 1;
        return m21770a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f55382b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f55382b - 1;
        this.f55382b = i10;
        return m21770a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f55382b - 1;
    }

    @Override // java.util.ListIterator
    @Deprecated
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
