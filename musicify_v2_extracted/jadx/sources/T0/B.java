package T0;

import kotlin.Metadata;
import p291o1.Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LT0/B;", "Lo1/Y;", "LT0/F;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
final /* data */ class B extends Y<F> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A f20682a;

    public B(A a10) {
        this.f20682a = a10;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        F f10 = new F();
        f10.f20683L = this.f20682a;
        return f10;
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        F f10 = (F) cVar;
        f10.f20683L.f20681a.s(f10);
        A a10 = this.f20682a;
        f10.f20683L = a10;
        a10.f20681a.e(f10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof B) && kotlin.jvm.internal.l.c(this.f20682a, ((B) obj).f20682a);
    }

    public final int hashCode() {
        return this.f20682a.hashCode();
    }

    public final String toString() {
        return "FocusRequesterElement(focusRequester=" + this.f20682a + ')';
    }
}
