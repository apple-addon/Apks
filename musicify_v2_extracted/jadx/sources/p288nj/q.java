package p288nj;

import D1.v;
import Dj.d;
import Ei.EnumC1073f;
import Ei.InterfaceC1075h;
import Ei.U;
import Ei.a0;
import H4.a;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.H;
import kotlin.jvm.internal.x;
import p087dj.f;
import p388sj.j;
import p408tj.c;
import p408tj.i;
import p445vi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q extends m {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ l<Object>[] f66137f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f66138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f66139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f66140d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f66141e;

    static {
        x xVar = new x(q.class, "functions", "getFunctions()Ljava/util/List;", 0);
        H h3 = G.f62970a;
        f66137f = new l[]{h3.g(xVar), a.c(q.class, "properties", "getProperties()Ljava/util/List;", 0, h3)};
    }

    public q(c storageManager, j jVar, boolean z10) {
        kotlin.jvm.internal.l.g(storageManager, "storageManager");
        this.f66138b = jVar;
        this.f66139c = z10;
        EnumC1073f enumC1073f = EnumC1073f.CLASS;
        this.f66140d = new c.h(storageManager, new Di.j(this, 1));
        this.f66141e = new c.h(storageManager, new p(this, 0));
    }

    @Override // p288nj.m, p288nj.l
    public final Collection b(f name, Mi.c location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        List list = (List) v.f(this.f66141e, f66137f[1]);
        d dVar = new d();
        for (Object obj : list) {
            if (kotlin.jvm.internal.l.c(((U) obj).getName(), name)) {
                dVar.add(obj);
            }
        }
        return dVar;
    }

    @Override // p288nj.m, p288nj.o
    public final Collection d(d kindFilter, p308oi.l lVar) {
        kotlin.jvm.internal.l.g(kindFilter, "kindFilter");
        l<Object>[] lVarArr = f66137f;
        return p042bi.v.u0((List) v.f(this.f66141e, lVarArr[1]), (List) v.f(this.f66140d, lVarArr[0]));
    }

    @Override // p288nj.m, p288nj.l
    public final Collection f(f name, Mi.a location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        List list = (List) v.f(this.f66140d, f66137f[0]);
        d dVar = new d();
        for (Object obj : list) {
            if (kotlin.jvm.internal.l.c(((a0) obj).getName(), name)) {
                dVar.add(obj);
            }
        }
        return dVar;
    }

    @Override // p288nj.m, p288nj.o
    public final InterfaceC1075h g(f name, Mi.a location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        return null;
    }
}
