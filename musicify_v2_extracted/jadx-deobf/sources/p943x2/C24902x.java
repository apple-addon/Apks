package p943x2;

import bi.C10080s;
import bi.C10083v;
import java.util.ArrayList;
import java.util.Iterator;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: x2.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24902x<T> implements Iterator<T>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public final C24865I f84738a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f84739b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public Iterator<? extends T> f84740c;

    public C24902x(C24866J c24866j, C24865I c24865i) {
        this.f84738a = c24865i;
        this.f84740c = c24866j;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f84740c.hasNext();
    }

    @Override // java.util.Iterator
    public final T next() {
        T next = this.f84740c.next();
        Iterator<? extends T> it = (Iterator) this.f84738a.invoke(next);
        ArrayList arrayList = this.f84739b;
        if (it != null && it.hasNext()) {
            arrayList.add(this.f84740c);
            this.f84740c = it;
            return next;
        }
        while (!this.f84740c.hasNext() && !arrayList.isEmpty()) {
            this.f84740c = (Iterator) C10083v.m14456l0(arrayList);
            C10080s.m14409M(arrayList);
        }
        return next;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
