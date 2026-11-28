package Ri;

import E1.C1059s;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import Ei.InterfaceC1076i;
import Ei.InterfaceC1078k;
import Ei.a0;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: renamed from: Ri.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2026e implements p288nj.l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ p445vi.l<Object>[] f18376f = {kotlin.jvm.internal.G.f62970a.g(new kotlin.jvm.internal.x(C2026e.class, "kotlinScopes", "getKotlinScopes()[Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", 0))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Qi.i f18377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z f18378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C f18379d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p408tj.i f18380e;

    public C2026e(Qi.i iVar, Ui.t tVar, z packageFragment) {
        kotlin.jvm.internal.l.g(packageFragment, "packageFragment");
        this.f18377b = iVar;
        this.f18378c = packageFragment;
        this.f18379d = new C(iVar, tVar, packageFragment);
        p408tj.c cVar = iVar.f15907a.f15874a;
        C2025d c2025d = new C2025d(this, 0);
        cVar.getClass();
        this.f18380e = new tj.c.h(cVar, c2025d);
    }

    @Override // p288nj.l
    public final Set<p087dj.f> a() {
        p288nj.l[] lVarArrH = h();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (p288nj.l lVar : lVarArrH) {
            p042bi.s.D(lVar.a(), linkedHashSet);
        }
        linkedHashSet.addAll(this.f18379d.a());
        return linkedHashSet;
    }

    @Override // p288nj.l
    public final Collection b(p087dj.f name, Mi.c location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        i(name, location);
        p288nj.l[] lVarArrH = h();
        this.f18379d.b(name, location);
        Collection collectionA = p042bi.x.f36258a;
        for (p288nj.l lVar : lVarArrH) {
            collectionA = Cj.a.a(collectionA, lVar.b(name, location));
        }
        return collectionA == null ? p042bi.z.f36260a : collectionA;
    }

    @Override // p288nj.l
    public final Set<p087dj.f> c() {
        p288nj.l[] lVarArrH = h();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (p288nj.l lVar : lVarArrH) {
            p042bi.s.D(lVar.c(), linkedHashSet);
        }
        linkedHashSet.addAll(this.f18379d.c());
        return linkedHashSet;
    }

    @Override // p288nj.o
    public final Collection<InterfaceC1078k> d(p288nj.d kindFilter, p308oi.l<? super p087dj.f, Boolean> lVar) {
        kotlin.jvm.internal.l.g(kindFilter, "kindFilter");
        p288nj.l[] lVarArrH = h();
        Collection<InterfaceC1078k> collectionD = this.f18379d.d(kindFilter, lVar);
        for (p288nj.l lVar2 : lVarArrH) {
            collectionD = Cj.a.a(collectionD, lVar2.d(kindFilter, lVar));
        }
        return collectionD == null ? p042bi.z.f36260a : collectionD;
    }

    @Override // p288nj.l
    public final Set<p087dj.f> e() {
        HashSet hashSetA = p288nj.n.a(p042bi.n.K(h()));
        if (hashSetA == null) {
            return null;
        }
        hashSetA.addAll(this.f18379d.e());
        return hashSetA;
    }

    @Override // p288nj.l
    public final Collection<a0> f(p087dj.f name, Mi.a location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        i(name, location);
        p288nj.l[] lVarArrH = h();
        Collection<a0> collectionF = this.f18379d.f(name, location);
        for (p288nj.l lVar : lVarArrH) {
            collectionF = Cj.a.a(collectionF, lVar.f(name, location));
        }
        return collectionF == null ? p042bi.z.f36260a : collectionF;
    }

    @Override // p288nj.o
    public final InterfaceC1075h g(p087dj.f name, Mi.a location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        i(name, location);
        C c10 = this.f18379d;
        c10.getClass();
        InterfaceC1075h interfaceC1075h = null;
        InterfaceC1072e interfaceC1072eV = c10.v(name, null);
        if (interfaceC1072eV != null) {
            return interfaceC1072eV;
        }
        for (p288nj.l lVar : h()) {
            InterfaceC1075h interfaceC1075hG = lVar.g(name, location);
            if (interfaceC1075hG != null) {
                if (!(interfaceC1075hG instanceof InterfaceC1076i) || !((Ei.A) interfaceC1075hG).h0()) {
                    return interfaceC1075hG;
                }
                if (interfaceC1075h == null) {
                    interfaceC1075h = interfaceC1075hG;
                }
            }
        }
        return interfaceC1075h;
    }

    public final p288nj.l[] h() {
        return (p288nj.l[]) D1.v.f(this.f18380e, f18376f[0]);
    }

    public final void i(p087dj.f name, Mi.a location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        Qi.c cVar = this.f18377b.f15907a;
        C1059s.f(cVar.f15886n, location, this.f18378c, name);
    }

    public final String toString() {
        return "scope for " + this.f18378c;
    }
}
