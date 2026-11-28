package p506z0;

import java.util.Iterator;
import p328pi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Z implements Iterator<Object>, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l1 f85988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f85989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f85990c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f85991d;

    public Z(l1 l1Var, int i10, int i11) {
        this.f85988a = l1Var;
        this.f85989b = i11;
        this.f85990c = i10;
        this.f85991d = l1Var.f86074h;
        if (l1Var.f86073g) {
            n1.f();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f85990c < this.f85989b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        l1 l1Var = this.f85988a;
        int i10 = l1Var.f86074h;
        int i11 = this.f85991d;
        if (i10 != i11) {
            n1.f();
        }
        int i12 = this.f85990c;
        this.f85990c = n1.a(i12, l1Var.f86067a) + i12;
        return new m1(l1Var, i12, i11);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
