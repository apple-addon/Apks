package Uf;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u0 extends v0.d<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ L f22893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ L f22894b;

    public u0(L l, L l10) {
        this.f22893a = l;
        this.f22894b = l10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f22893a.contains(obj) && this.f22894b.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection<?> collection) {
        return this.f22893a.containsAll(collection) && this.f22894b.containsAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return Collections.disjoint(this.f22894b, this.f22893a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new t0(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        Iterator<E> it = this.f22893a.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (this.f22894b.contains(it.next())) {
                i10++;
            }
        }
        return i10;
    }
}
