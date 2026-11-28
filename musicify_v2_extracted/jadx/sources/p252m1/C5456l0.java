package p252m1;

import O0.i;
import kotlin.Metadata;
import kotlin.Unit;
import p291o1.Y;
import p308oi.l;

/* JADX INFO: renamed from: m1.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lm1/l0;", "Lo1/Y;", "Lm1/o0;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class C5456l0 extends Y<C5462o0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l<A, Unit> f64991a;

    /* JADX WARN: Multi-variable type inference failed */
    public C5456l0(l<? super A, Unit> lVar) {
        this.f64991a = lVar;
    }

    @Override // p291o1.Y
    public final i.c a() {
        C5462o0 c5462o0 = new C5462o0();
        c5462o0.f64993L = this.f64991a;
        return c5462o0;
    }

    @Override // p291o1.Y
    public final void c(i.c cVar) {
        ((C5462o0) cVar).f64993L = this.f64991a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C5456l0) {
            return this.f64991a == ((C5456l0) obj).f64991a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f64991a.hashCode();
    }
}
