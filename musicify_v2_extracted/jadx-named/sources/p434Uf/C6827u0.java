package p434Uf;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: renamed from: Uf.u0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6827u0 extends C6829v0.d<Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC6772L f23185a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC6772L f23186b;

    public C6827u0(AbstractC6772L abstractC6772L, AbstractC6772L abstractC6772L2) {
        this.f23185a = abstractC6772L;
        this.f23186b = abstractC6772L2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f23185a.contains(obj) && this.f23186b.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection<?> collection) {
        return this.f23185a.containsAll(collection) && this.f23186b.containsAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return Collections.disjoint(this.f23186b, this.f23185a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C6825t0(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        Iterator<E> it = this.f23185a.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (this.f23186b.contains(it.next())) {
                i10++;
            }
        }
        return i10;
    }
}
