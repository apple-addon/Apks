package U1;

import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m implements p252m1.F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2424g f21808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.l<C2423f, Unit> f21809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f21810c;

    /* JADX WARN: Multi-variable type inference failed */
    public m(C2424g c2424g, p308oi.l<? super C2423f, Unit> lVar) {
        this.f21808a = c2424g;
        this.f21809b = lVar;
        this.f21810c = c2424g.f21792c;
    }

    @Override // p252m1.F
    public final Object Y0() {
        return this.f21810c;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return kotlin.jvm.internal.l.c(this.f21808a.f21792c, mVar.f21808a.f21792c) && this.f21809b == mVar.f21809b;
    }

    public final int hashCode() {
        return this.f21809b.hashCode() + (this.f21808a.f21792c.hashCode() * 31);
    }
}
