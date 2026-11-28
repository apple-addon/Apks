package D0;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j<T> extends a<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h<T> f2481c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2482d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public m<? extends T> f2483e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2484f;

    public j(h<T> hVar, int i10) {
        super(i10, hVar.f2478h);
        this.f2481c = hVar;
        this.f2482d = hVar.q();
        this.f2484f = -1;
        b();
    }

    public final void a() {
        if (this.f2482d != this.f2481c.q()) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // D0.a, java.util.ListIterator
    public final void add(T t9) {
        a();
        int i10 = this.f2459a;
        h<T> hVar = this.f2481c;
        hVar.add(i10, t9);
        this.f2459a++;
        this.f2460b = hVar.d();
        this.f2482d = hVar.q();
        this.f2484f = -1;
        b();
    }

    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public final void b() {
        h<T> hVar = this.f2481c;
        Object[] objArr = hVar.f2476f;
        if (objArr == null) {
            this.f2483e = null;
            return;
        }
        int i10 = (hVar.f2478h - 1) & (-32);
        int i11 = this.f2459a;
        if (i11 > i10) {
            i11 = i10;
        }
        int i12 = (hVar.f2474d / 5) + 1;
        m<? extends T> mVar = this.f2483e;
        if (mVar == null) {
            this.f2483e = new m<>(objArr, i11, i10, i12);
            return;
        }
        mVar.f2459a = i11;
        mVar.f2460b = i10;
        mVar.f2488c = i12;
        if (mVar.f2489d.length < i12) {
            mVar.f2489d = new Object[i12];
        }
        mVar.f2489d[0] = objArr;
        ?? r10 = i11 == i10 ? 1 : 0;
        mVar.f2490e = r10;
        mVar.b(i11 - r10, 1);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final T next() {
        a();
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f2459a;
        this.f2484f = i10;
        m<? extends T> mVar = this.f2483e;
        h<T> hVar = this.f2481c;
        if (mVar == null) {
            Object[] objArr = hVar.f2477g;
            this.f2459a = i10 + 1;
            return (T) objArr[i10];
        }
        if (mVar.hasNext()) {
            this.f2459a++;
            return mVar.next();
        }
        Object[] objArr2 = hVar.f2477g;
        int i11 = this.f2459a;
        this.f2459a = i11 + 1;
        return (T) objArr2[i11 - mVar.f2460b];
    }

    @Override // java.util.ListIterator
    public final T previous() {
        a();
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f2459a;
        this.f2484f = i10 - 1;
        m<? extends T> mVar = this.f2483e;
        h<T> hVar = this.f2481c;
        if (mVar == null) {
            Object[] objArr = hVar.f2477g;
            int i11 = i10 - 1;
            this.f2459a = i11;
            return (T) objArr[i11];
        }
        int i12 = mVar.f2460b;
        if (i10 <= i12) {
            this.f2459a = i10 - 1;
            return mVar.previous();
        }
        Object[] objArr2 = hVar.f2477g;
        int i13 = i10 - 1;
        this.f2459a = i13;
        return (T) objArr2[i13 - i12];
    }

    @Override // D0.a, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        a();
        int i10 = this.f2484f;
        if (i10 == -1) {
            throw new IllegalStateException();
        }
        h<T> hVar = this.f2481c;
        hVar.e(i10);
        int i11 = this.f2484f;
        if (i11 < this.f2459a) {
            this.f2459a = i11;
        }
        this.f2460b = hVar.d();
        this.f2482d = hVar.q();
        this.f2484f = -1;
        b();
    }

    @Override // D0.a, java.util.ListIterator
    public final void set(T t9) {
        a();
        int i10 = this.f2484f;
        if (i10 == -1) {
            throw new IllegalStateException();
        }
        h<T> hVar = this.f2481c;
        hVar.set(i10, t9);
        this.f2482d = hVar.q();
        b();
    }
}
