package M0;

import java.util.ConcurrentModificationException;
import java.util.ListIterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u<T> implements ListIterator<T>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q<T> f11947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11949c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11950d;

    public u(q<T> qVar, int i10) {
        this.f11947a = qVar;
        this.f11948b = i10 - 1;
        this.f11950d = r.d(qVar);
    }

    public final void a() {
        if (r.d(this.f11947a) != this.f11950d) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public final void add(T t9) {
        a();
        int i10 = this.f11948b + 1;
        q<T> qVar = this.f11947a;
        qVar.add(i10, t9);
        this.f11949c = -1;
        this.f11948b++;
        this.f11950d = r.d(qVar);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f11948b < this.f11947a.size() - 1;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f11948b >= 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final T next() {
        a();
        int i10 = this.f11948b + 1;
        this.f11949c = i10;
        q<T> qVar = this.f11947a;
        r.a(i10, qVar.size());
        T t9 = qVar.get(i10);
        this.f11948b = i10;
        return t9;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f11948b + 1;
    }

    @Override // java.util.ListIterator
    public final T previous() {
        a();
        int i10 = this.f11948b;
        q<T> qVar = this.f11947a;
        r.a(i10, qVar.size());
        int i11 = this.f11948b;
        this.f11949c = i11;
        T t9 = qVar.get(i11);
        this.f11948b--;
        return t9;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f11948b;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        a();
        int i10 = this.f11949c;
        q<T> qVar = this.f11947a;
        qVar.remove(i10);
        this.f11948b--;
        this.f11949c = -1;
        this.f11950d = r.d(qVar);
    }

    @Override // java.util.ListIterator
    public final void set(T t9) {
        a();
        int i10 = this.f11949c;
        if (i10 < 0) {
            throw new IllegalStateException("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()");
        }
        q<T> qVar = this.f11947a;
        qVar.set(i10, t9);
        this.f11950d = r.d(qVar);
    }
}
