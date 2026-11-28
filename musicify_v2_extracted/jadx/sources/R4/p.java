package R4;

import F.c0;
import F.d0;
import O4.G;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p implements Iterator<G>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16921a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f16922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f16923c;

    public p(q qVar) {
        this.f16923c = qVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f16921a + 1 < this.f16923c.f16925b.h();
    }

    @Override // java.util.Iterator
    public final G next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f16922b = true;
        c0<G> c0Var = this.f16923c.f16925b;
        int i10 = this.f16921a + 1;
        this.f16921a = i10;
        return c0Var.i(i10);
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f16922b) {
            throw new IllegalStateException("You must call next() before you can remove an element");
        }
        c0<G> c0Var = this.f16923c.f16925b;
        c0Var.i(this.f16921a).f14634c = null;
        int i10 = this.f16921a;
        Object[] objArr = c0Var.f3597c;
        Object obj = objArr[i10];
        Object obj2 = d0.f3610a;
        if (obj != obj2) {
            objArr[i10] = obj2;
            c0Var.f3595a = true;
        }
        this.f16921a = i10 - 1;
        this.f16922b = false;
    }
}
