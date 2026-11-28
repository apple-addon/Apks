package p361R4;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p108F.C1204c0;
import p108F.C1206d0;
import p298O4.C4350G;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: R4.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5019p implements Iterator<C4350G>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public int f17137a = -1;

    /* JADX INFO: renamed from: b */
    public boolean f17138b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5020q f17139c;

    public C5019p(C5020q c5020q) {
        this.f17139c = c5020q;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f17137a + 1 < this.f17139c.f17141b.m2107h();
    }

    @Override // java.util.Iterator
    public final C4350G next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f17138b = true;
        C1204c0<C4350G> c1204c0 = this.f17139c.f17141b;
        int i10 = this.f17137a + 1;
        this.f17137a = i10;
        return c1204c0.m2108i(i10);
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f17138b) {
            throw new IllegalStateException("You must call next() before you can remove an element");
        }
        C1204c0<C4350G> c1204c0 = this.f17139c.f17141b;
        c1204c0.m2108i(this.f17137a).f14821c = null;
        int i10 = this.f17137a;
        Object[] objArr = c1204c0.f3607c;
        Object obj = objArr[i10];
        Object obj2 = C1206d0.f3620a;
        if (obj != obj2) {
            objArr[i10] = obj2;
            c1204c0.f3605a = true;
        }
        this.f17137a = i10 - 1;
        this.f17138b = false;
    }
}
