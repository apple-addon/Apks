package p466x0;

import O.D0;
import O0.i;
import O1.a;
import O1.l;
import kotlin.Metadata;
import kotlin.Pair;
import p291o1.Y;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002¨\u0006\u0004"}, d2 = {"Lx0/W;", "T", "Lo1/Y;", "Lx0/X;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class W<T> extends Y<X<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C6752v<T> f82564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p<l, a, Pair<V<T>, T>> f82565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final D0 f82566c;

    /* JADX WARN: Multi-variable type inference failed */
    public W(C6752v<T> c6752v, p<? super l, ? super a, ? extends Pair<? extends V<T>, ? extends T>> pVar, D0 d10) {
        this.f82564a = c6752v;
        this.f82565b = pVar;
        this.f82566c = d10;
    }

    @Override // p291o1.Y
    public final i.c a() {
        X x10 = new X();
        x10.f82567L = this.f82564a;
        x10.f82568M = this.f82565b;
        x10.f82569Q = this.f82566c;
        return x10;
    }

    @Override // p291o1.Y
    public final void c(i.c cVar) {
        X x10 = (X) cVar;
        x10.f82567L = this.f82564a;
        x10.f82568M = this.f82565b;
        x10.f82569Q = this.f82566c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W)) {
            return false;
        }
        W w = (W) obj;
        return kotlin.jvm.internal.l.c(this.f82564a, w.f82564a) && this.f82565b == w.f82565b && this.f82566c == w.f82566c;
    }

    public final int hashCode() {
        return this.f82566c.hashCode() + ((this.f82565b.hashCode() + (this.f82564a.hashCode() * 31)) * 31);
    }
}
