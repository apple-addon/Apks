package Hi;

import Ei.InterfaceC1075h;
import java.util.Collection;
import java.util.List;
import p426uj.AbstractC6333z;

/* JADX INFO: renamed from: Hi.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1210i implements p426uj.Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC1211j f6503a;

    public C1210i(AbstractC1211j abstractC1211j) {
        this.f6503a = abstractC1211j;
    }

    @Override // p426uj.Y
    public final Collection<AbstractC6333z> b() {
        Collection<AbstractC6333z> collectionB = ((p388sj.w) this.f6503a).s0().n0().b();
        kotlin.jvm.internal.l.f(collectionB, "getSupertypes(...)");
        return collectionB;
    }

    @Override // p426uj.Y
    public final InterfaceC1075h d() {
        return this.f6503a;
    }

    @Override // p426uj.Y
    public final boolean e() {
        return true;
    }

    @Override // p426uj.Y
    public final List<Ei.g0> getParameters() {
        return this.f6503a.M0();
    }

    @Override // p426uj.Y
    public final Bi.m j() {
        return p232kj.d.e(this.f6503a);
    }

    public final String toString() {
        return "[typealias " + this.f6503a.getName().e() + ']';
    }
}
