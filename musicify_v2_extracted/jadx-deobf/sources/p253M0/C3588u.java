package p253M0;

import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: M0.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3588u<T> implements ListIterator<T>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public final C3584q<T> f12088a;

    /* JADX INFO: renamed from: b */
    public int f12089b;

    /* JADX INFO: renamed from: c */
    public int f12090c = -1;

    /* JADX INFO: renamed from: d */
    public int f12091d;

    public C3588u(C3584q<T> c3584q, int i10) {
        this.f12088a = c3584q;
        this.f12089b = i10 - 1;
        this.f12091d = C3585r.m5559d(c3584q);
    }

    /* JADX INFO: renamed from: a */
    public final void m5570a() {
        if (C3585r.m5559d(this.f12088a) != this.f12091d) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public final void add(T t9) {
        m5570a();
        int i10 = this.f12089b + 1;
        C3584q<T> c3584q = this.f12088a;
        c3584q.add(i10, t9);
        this.f12090c = -1;
        this.f12089b++;
        this.f12091d = C3585r.m5559d(c3584q);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f12089b < this.f12088a.size() - 1;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f12089b >= 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final T next() {
        m5570a();
        int i10 = this.f12089b + 1;
        this.f12090c = i10;
        C3584q<T> c3584q = this.f12088a;
        C3585r.m5556a(i10, c3584q.size());
        T t9 = c3584q.get(i10);
        this.f12089b = i10;
        return t9;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f12089b + 1;
    }

    @Override // java.util.ListIterator
    public final T previous() {
        m5570a();
        int i10 = this.f12089b;
        C3584q<T> c3584q = this.f12088a;
        C3585r.m5556a(i10, c3584q.size());
        int i11 = this.f12089b;
        this.f12090c = i11;
        T t9 = c3584q.get(i11);
        this.f12089b--;
        return t9;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f12089b;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        m5570a();
        int i10 = this.f12090c;
        C3584q<T> c3584q = this.f12088a;
        c3584q.remove(i10);
        this.f12089b--;
        this.f12090c = -1;
        this.f12091d = C3585r.m5559d(c3584q);
    }

    @Override // java.util.ListIterator
    public final void set(T t9) {
        m5570a();
        int i10 = this.f12090c;
        if (i10 < 0) {
            throw new IllegalStateException("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()");
        }
        C3584q<T> c3584q = this.f12088a;
        c3584q.set(i10, t9);
        this.f12091d = C3585r.m5559d(c3584q);
    }
}
