package p066D0;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: D0.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0740j<T> extends AbstractC0731a<T> {

    /* JADX INFO: renamed from: c */
    public final C0738h<T> f2480c;

    /* JADX INFO: renamed from: d */
    public int f2481d;

    /* JADX INFO: renamed from: e */
    public C0743m<? extends T> f2482e;

    /* JADX INFO: renamed from: f */
    public int f2483f;

    public C0740j(C0738h<T> c0738h, int i10) {
        super(i10, c0738h.f2477h);
        this.f2480c = c0738h;
        this.f2481d = c0738h.m1342q();
        this.f2483f = -1;
        m1347b();
    }

    /* JADX INFO: renamed from: a */
    public final void m1346a() {
        if (this.f2481d != this.f2480c.m1342q()) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // p066D0.AbstractC0731a, java.util.ListIterator
    public final void add(T t9) {
        m1346a();
        int i10 = this.f2458a;
        C0738h<T> c0738h = this.f2480c;
        c0738h.add(i10, t9);
        this.f2458a++;
        this.f2459b = c0738h.mo1339d();
        this.f2481d = c0738h.m1342q();
        this.f2483f = -1;
        m1347b();
    }

    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX INFO: renamed from: b */
    public final void m1347b() {
        C0738h<T> c0738h = this.f2480c;
        Object[] objArr = c0738h.f2475f;
        if (objArr == null) {
            this.f2482e = null;
            return;
        }
        int i10 = (c0738h.f2477h - 1) & (-32);
        int i11 = this.f2458a;
        if (i11 > i10) {
            i11 = i10;
        }
        int i12 = (c0738h.f2473d / 5) + 1;
        C0743m<? extends T> c0743m = this.f2482e;
        if (c0743m == null) {
            this.f2482e = new C0743m<>(objArr, i11, i10, i12);
            return;
        }
        c0743m.f2458a = i11;
        c0743m.f2459b = i10;
        c0743m.f2487c = i12;
        if (c0743m.f2488d.length < i12) {
            c0743m.f2488d = new Object[i12];
        }
        c0743m.f2488d[0] = objArr;
        ?? r10 = i11 == i10 ? 1 : 0;
        c0743m.f2489e = r10;
        c0743m.m1349b(i11 - r10, 1);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final T next() {
        m1346a();
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f2458a;
        this.f2483f = i10;
        C0743m<? extends T> c0743m = this.f2482e;
        C0738h<T> c0738h = this.f2480c;
        if (c0743m == null) {
            Object[] objArr = c0738h.f2476g;
            this.f2458a = i10 + 1;
            return (T) objArr[i10];
        }
        if (c0743m.hasNext()) {
            this.f2458a++;
            return c0743m.next();
        }
        Object[] objArr2 = c0738h.f2476g;
        int i11 = this.f2458a;
        this.f2458a = i11 + 1;
        return (T) objArr2[i11 - c0743m.f2459b];
    }

    @Override // java.util.ListIterator
    public final T previous() {
        m1346a();
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f2458a;
        this.f2483f = i10 - 1;
        C0743m<? extends T> c0743m = this.f2482e;
        C0738h<T> c0738h = this.f2480c;
        if (c0743m == null) {
            Object[] objArr = c0738h.f2476g;
            int i11 = i10 - 1;
            this.f2458a = i11;
            return (T) objArr[i11];
        }
        int i12 = c0743m.f2459b;
        if (i10 <= i12) {
            this.f2458a = i10 - 1;
            return c0743m.previous();
        }
        Object[] objArr2 = c0738h.f2476g;
        int i13 = i10 - 1;
        this.f2458a = i13;
        return (T) objArr2[i13 - i12];
    }

    @Override // p066D0.AbstractC0731a, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        m1346a();
        int i10 = this.f2483f;
        if (i10 == -1) {
            throw new IllegalStateException();
        }
        C0738h<T> c0738h = this.f2480c;
        c0738h.mo1340e(i10);
        int i11 = this.f2483f;
        if (i11 < this.f2458a) {
            this.f2458a = i11;
        }
        this.f2459b = c0738h.mo1339d();
        this.f2481d = c0738h.m1342q();
        this.f2483f = -1;
        m1347b();
    }

    @Override // p066D0.AbstractC0731a, java.util.ListIterator
    public final void set(T t9) {
        m1346a();
        int i10 = this.f2483f;
        if (i10 == -1) {
            throw new IllegalStateException();
        }
        C0738h<T> c0738h = this.f2480c;
        c0738h.set(i10, t9);
        this.f2481d = c0738h.m1342q();
        m1347b();
    }
}
