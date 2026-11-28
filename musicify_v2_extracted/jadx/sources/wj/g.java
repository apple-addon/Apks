package wj;

import Ei.B;
import Ei.C1084q;
import Ei.InterfaceC1069b;
import Ei.InterfaceC1075h;
import Ei.InterfaceC1078k;
import Ei.b0;
import H.C1151a;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import p042bi.x;
import p042bi.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class g implements p288nj.l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f82350b;

    public g(h kind, String... formatParams) {
        kotlin.jvm.internal.l.g(kind, "kind");
        kotlin.jvm.internal.l.g(formatParams, "formatParams");
        String strA = kind.a();
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        this.f82350b = String.format(strA, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    @Override // p288nj.l
    public Set<p087dj.f> a() {
        return z.f36260a;
    }

    @Override // p288nj.l
    public Set<p087dj.f> c() {
        return z.f36260a;
    }

    @Override // p288nj.o
    public Collection<InterfaceC1078k> d(p288nj.d kindFilter, p308oi.l<? super p087dj.f, Boolean> lVar) {
        kotlin.jvm.internal.l.g(kindFilter, "kindFilter");
        return x.f36258a;
    }

    @Override // p288nj.l
    public Set<p087dj.f> e() {
        return z.f36260a;
    }

    @Override // p288nj.o
    public InterfaceC1075h g(p087dj.f name, Mi.a location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        return new a(p087dj.f.q(String.format(b.ERROR_CLASS.a(), Arrays.copyOf(new Object[]{name}, 1))));
    }

    @Override // p288nj.l
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Set f(p087dj.f name, Mi.c location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        a containingDeclaration = l.f82363c;
        kotlin.jvm.internal.l.g(containingDeclaration, "containingDeclaration");
        c cVar = new c(containingDeclaration, null, Fi.g.a.f4448a, p087dj.f.q(b.ERROR_FUNCTION.a()), InterfaceC1069b.a.DECLARATION, b0.f3431a);
        x xVar = x.f36258a;
        cVar.Q0(null, null, xVar, xVar, xVar, l.c(k.RETURN_TYPE_FOR_FUNCTION, new String[0]), B.OPEN, C1084q.f3456e);
        return G.b.m(cVar);
    }

    @Override // p288nj.l
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Set b(p087dj.f name, Mi.c location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        return l.f82366f;
    }

    public String toString() {
        return C1151a.f(new StringBuilder("ErrorScope{"), this.f82350b, '}');
    }
}
