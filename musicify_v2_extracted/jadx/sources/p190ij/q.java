package p190ij;

import Bi.m;
import Ei.InterfaceC1075h;
import Ei.g0;
import Fi.j;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.l;
import p020ai.t;
import p042bi.v;
import p042bi.x;
import p426uj.AbstractC6333z;
import p426uj.C;
import p426uj.W;
import p426uj.Y;
import wj.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q implements Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set<AbstractC6333z> f59912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f59913b;

    public q() {
        throw null;
    }

    public q(Set set) {
        W.f77019b.getClass();
        W attributes = W.f77020c;
        l.g(attributes, "attributes");
        C.d(x.f36258a, wj.l.a(h.INTEGER_LITERAL_TYPE_SCOPE, true, "unknown integer literal type"), attributes, this, false);
        this.f59913b = p020ai.l.b(new j(this, 1));
        this.f59912a = set;
    }

    @Override // p426uj.Y
    public final Collection<AbstractC6333z> b() {
        return (List) this.f59913b.getValue();
    }

    @Override // p426uj.Y
    public final InterfaceC1075h d() {
        return null;
    }

    @Override // p426uj.Y
    public final boolean e() {
        return false;
    }

    @Override // p426uj.Y
    public final List<g0> getParameters() {
        return x.f36258a;
    }

    @Override // p426uj.Y
    public final m j() {
        throw null;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("IntegerLiteralType");
        sb2.append("[" + v.j0(this.f59912a, ",", null, null, n.f59910a, 30) + ']');
        return sb2.toString();
    }
}
