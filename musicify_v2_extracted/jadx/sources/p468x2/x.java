package p468x2;

import java.util.ArrayList;
import java.util.Iterator;
import p042bi.s;
import p042bi.v;
import p328pi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class x<T> implements Iterator<T>, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I f82889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f82890b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Iterator<? extends T> f82891c;

    public x(J j10, I i10) {
        this.f82889a = i10;
        this.f82891c = j10;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f82891c.hasNext();
    }

    @Override // java.util.Iterator
    public final T next() {
        T next = this.f82891c.next();
        Iterator<? extends T> it = (Iterator) this.f82889a.invoke(next);
        ArrayList arrayList = this.f82890b;
        if (it != null && it.hasNext()) {
            arrayList.add(this.f82891c);
            this.f82891c = it;
            return next;
        }
        while (!this.f82891c.hasNext() && !arrayList.isEmpty()) {
            this.f82891c = (Iterator) v.l0(arrayList);
            s.M(arrayList);
        }
        return next;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
