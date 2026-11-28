package p348qj;

import Bi.s;
import Di.x;
import Ei.I;
import Ei.InterfaceC1078k;
import Ei.O;
import Hi.N;
import Ji.g;
import Vi.C2619p;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;
import p042bi.o;
import p042bi.z;
import p087dj.f;
import p369rj.a;
import p369rj.d;
import p408tj.c;
import p408tj.h;

/* JADX INFO: renamed from: qj.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6239b implements O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f74422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f74423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final N f74424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C6249l f74425d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h<p087dj.c, I> f74426e;

    public AbstractC6239b(c cVar, g gVar, N n10) {
        this.f74422a = cVar;
        this.f74423b = gVar;
        this.f74424c = n10;
        this.f74426e = cVar.f(new C2619p(this, 1));
    }

    @Override // Ei.O
    public final boolean a(p087dj.c fqName) throws IOException {
        InputStream inputStreamA;
        InterfaceC1078k interfaceC1078kA;
        l.g(fqName, "fqName");
        h<p087dj.c, I> hVar = this.f74426e;
        Object obj = ((c.j) hVar).f76311b.get(fqName);
        if (obj == null || obj == c.l.COMPUTING) {
            x xVar = (x) this;
            g gVar = xVar.f74423b;
            if (fqName.c(s.f1487k)) {
                a.f75149m.getClass();
                String strA = a.a(fqName);
                gVar.f9415b.getClass();
                inputStreamA = d.a(strA);
            } else {
                inputStreamA = null;
            }
            interfaceC1078kA = inputStreamA != null ? rj.c.a.a(fqName, xVar.f74422a, xVar.f74424c, inputStreamA) : null;
        } else {
            interfaceC1078kA = (I) hVar.invoke(fqName);
        }
        return interfaceC1078kA == null;
    }

    @Override // Ei.J
    @InterfaceC2824d
    public final List<I> b(p087dj.c fqName) {
        l.g(fqName, "fqName");
        return o.u(this.f74426e.invoke(fqName));
    }

    @Override // Ei.O
    public final void c(p087dj.c fqName, ArrayList arrayList) {
        l.g(fqName, "fqName");
        B3.h.e(arrayList, this.f74426e.invoke(fqName));
    }

    @Override // Ei.J
    public final Collection<p087dj.c> s(p087dj.c fqName, p308oi.l<? super f, Boolean> lVar) {
        l.g(fqName, "fqName");
        return z.f36260a;
    }
}
