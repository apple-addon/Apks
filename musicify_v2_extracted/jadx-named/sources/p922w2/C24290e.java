package p922w2;

import android.util.SparseArray;
import java.util.Iterator;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: w2.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24290e implements Iterator<Object>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public int f82026a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ SparseArray<Object> f82027b;

    public C24290e(SparseArray<Object> sparseArray) {
        this.f82027b = sparseArray;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f82026a < this.f82027b.size();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i10 = this.f82026a;
        this.f82026a = i10 + 1;
        return this.f82027b.valueAt(i10);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
