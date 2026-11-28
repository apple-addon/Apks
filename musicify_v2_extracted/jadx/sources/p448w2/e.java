package p448w2;

import android.util.SparseArray;
import java.util.Iterator;
import p328pi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements Iterator<Object>, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f80199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SparseArray<Object> f80200b;

    public e(SparseArray<Object> sparseArray) {
        this.f80200b = sparseArray;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f80199a < this.f80200b.size();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i10 = this.f80199a;
        this.f80199a = i10 + 1;
        return this.f80200b.valueAt(i10);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
