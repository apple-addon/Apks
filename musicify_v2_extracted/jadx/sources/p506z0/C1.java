package p506z0;

import N0.e;
import java.util.Iterator;
import p328pi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1 implements e, Iterable<Object>, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l1 f85857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f85858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C6954a0 f85859c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C6958b1 f85860d;

    public C1(l1 l1Var, int i10, C6954a0 c6954a0, C6958b1 c6958b1) {
        this.f85857a = l1Var;
        this.f85858b = i10;
        this.f85859c = c6954a0;
        this.f85860d = c6958b1;
        c6954a0.getClass();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1)) {
            return false;
        }
        C1 c10 = (C1) obj;
        return c10.f85858b == this.f85858b && c10.f85857a.equals(this.f85857a) && c10.f85860d.equals(this.f85860d);
    }

    public final int hashCode() {
        return this.f85860d.hashCode() + ((this.f85857a.hashCode() + (this.f85858b * 31)) * 31);
    }

    @Override // java.lang.Iterable
    public final Iterator<Object> iterator() {
        return new B1(this.f85857a, this.f85858b, this.f85859c, this.f85860d);
    }
}
