package H;

import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LH/X0;", "Lo1/Y;", "LH/Y0;", "animation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class X0 extends p291o1.Y<Y0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I.E<O1.l> f5710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O0.e f5711b;

    public X0(I.E e10) {
        O0.e eVar = O0.c.a.f14339a;
        this.f5710a = e10;
        this.f5711b = eVar;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        return new Y0(this.f5710a, this.f5711b);
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        Y0 y10 = (Y0) cVar;
        y10.f5713L = this.f5710a;
        y10.f5714M = this.f5711b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof X0)) {
            return false;
        }
        X0 x10 = (X0) obj;
        return kotlin.jvm.internal.l.c(x10.f5710a, this.f5710a) && kotlin.jvm.internal.l.c(x10.f5711b, this.f5711b);
    }

    public final int hashCode() {
        return (this.f5711b.hashCode() + (this.f5710a.hashCode() * 31)) * 31;
    }
}
