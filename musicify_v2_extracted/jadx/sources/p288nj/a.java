package p288nj;

import Ei.InterfaceC1075h;
import Ei.InterfaceC1078k;
import Ei.a0;
import Mi.c;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.internal.l;
import p087dj.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a implements l {
    @Override // p288nj.l
    public final Set<f> a() {
        return i().a();
    }

    @Override // p288nj.l
    public Collection b(f name, c location) {
        l.g(name, "name");
        l.g(location, "location");
        return i().b(name, location);
    }

    @Override // p288nj.l
    public final Set<f> c() {
        return i().c();
    }

    @Override // p288nj.o
    public Collection<InterfaceC1078k> d(d kindFilter, p308oi.l<? super f, Boolean> lVar) {
        l.g(kindFilter, "kindFilter");
        return i().d(kindFilter, lVar);
    }

    @Override // p288nj.l
    public final Set<f> e() {
        return i().e();
    }

    @Override // p288nj.l
    public Collection<a0> f(f name, Mi.a location) {
        l.g(name, "name");
        l.g(location, "location");
        return i().f(name, location);
    }

    @Override // p288nj.o
    public final InterfaceC1075h g(f name, Mi.a location) {
        l.g(name, "name");
        l.g(location, "location");
        return i().g(name, location);
    }

    public final l h() {
        if (!(i() instanceof a)) {
            return i();
        }
        l lVarI = i();
        l.e(lVarI, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.AbstractScopeAdapter");
        return ((a) lVarI).h();
    }

    public abstract l i();
}
