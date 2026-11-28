package p252m1;

import O0.i;
import O1.a;
import kotlin.Metadata;
import p291o1.Y;
import p308oi.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lm1/B;", "Lo1/Y;", "Lm1/N;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class B extends Y<N> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q<InterfaceC5440d0, Z, a, InterfaceC5436b0> f64819a;

    /* JADX WARN: Multi-variable type inference failed */
    public B(q<? super InterfaceC5440d0, ? super Z, ? super a, ? extends InterfaceC5436b0> qVar) {
        this.f64819a = qVar;
    }

    @Override // p291o1.Y
    public final i.c a() {
        N n10 = new N();
        n10.f64861L = this.f64819a;
        return n10;
    }

    @Override // p291o1.Y
    public final void c(i.c cVar) {
        ((N) cVar).f64861L = this.f64819a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof B) {
            return this.f64819a == ((B) obj).f64819a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f64819a.hashCode();
    }
}
