package ci;

import bi.AbstractC10070i;
import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: ci.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10366i<E> extends AbstractC10070i<E> implements Serializable {

    /* JADX INFO: renamed from: b */
    public static final C10366i f37927b;

    /* JADX INFO: renamed from: a */
    public final C10360c<E, ?> f37928a;

    static {
        C10360c c10360c = C10360c.f37900H;
        f37927b = new C10366i(C10360c.f37900H);
    }

    public C10366i(C10360c<E, ?> backing) {
        C19981l.m26525g(backing, "backing");
        this.f37928a = backing;
    }

    private final Object writeReplace() throws NotSerializableException {
        if (this.f37928a.f37913y) {
            return new C10364g(1, this);
        }
        throw new NotSerializableException("The set cannot be serialized while it is being built.");
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(E e10) {
        return this.f37928a.m14841a(e10) >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection<? extends E> elements) {
        C19981l.m26525g(elements, "elements");
        this.f37928a.m14843c();
        return super.addAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f37928a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f37928a.containsKey(obj);
    }

    @Override // bi.AbstractC10070i
    /* JADX INFO: renamed from: d */
    public final int mo1568d() {
        return this.f37928a.f37909j;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f37928a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<E> iterator() {
        C10360c<E, ?> c10360c = this.f37928a;
        c10360c.getClass();
        return new C10360c.e(c10360c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        C10360c<E, ?> c10360c = this.f37928a;
        c10360c.m14843c();
        int iM14848j = c10360c.m14848j(obj);
        if (iM14848j < 0) {
            return false;
        }
        c10360c.m14852o(iM14848j);
        return true;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection<?> elements) {
        C19981l.m26525g(elements, "elements");
        this.f37928a.m14843c();
        return super.removeAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection<?> elements) {
        C19981l.m26525g(elements, "elements");
        this.f37928a.m14843c();
        return super.retainAll(elements);
    }

    public C10366i() {
        this(new C10360c());
    }
}
