package p252m1;

import O0.i;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p291o1.Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lm1/C;", "Lo1/Y;", "Lm1/E;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
final /* data */ class C extends Y<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f64825a;

    public C(Object obj) {
        this.f64825a = obj;
    }

    @Override // p291o1.Y
    public final i.c a() {
        E e10 = new E();
        e10.f64826L = this.f64825a;
        return e10;
    }

    @Override // p291o1.Y
    public final void c(i.c cVar) {
        ((E) cVar).f64826L = this.f64825a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C) && l.c(this.f64825a, ((C) obj).f64825a);
    }

    public final int hashCode() {
        return this.f64825a.hashCode();
    }

    public final String toString() {
        return "LayoutIdElement(layoutId=" + this.f64825a + ')';
    }
}
