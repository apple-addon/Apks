package Di;

import Ei.D;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1078k;
import Hi.C1218q;
import Hi.N;
import java.util.Collection;
import kotlin.jvm.internal.G;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements Gi.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final p087dj.f f2923g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final p087dj.b f2924h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N f2925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.l<D, InterfaceC1078k> f2926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p408tj.i f2927c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ p445vi.l<Object>[] f2921e = {G.f62970a.g(new kotlin.jvm.internal.x(g.class, "cloneable", "getCloneable()Lorg/jetbrains/kotlin/descriptors/impl/ClassDescriptorImpl;", 0))};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f2920d = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p087dj.c f2922f = Bi.s.l;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
        p087dj.d dVar = Bi.s.a.f1523c;
        f2923g = dVar.f();
        p087dj.c cVarG = dVar.g();
        f2924h = new p087dj.b(cVarG.b(), cVarG.f56897a.f());
    }

    public g() {
        throw null;
    }

    public g(p408tj.c cVar, N n10) {
        f fVar = f.f2919a;
        this.f2925a = n10;
        this.f2926b = fVar;
        this.f2927c = new tj.c.h(cVar, new e(this, cVar));
    }

    @Override // Gi.b
    public final boolean a(p087dj.c packageFqName, p087dj.f name) {
        kotlin.jvm.internal.l.g(packageFqName, "packageFqName");
        kotlin.jvm.internal.l.g(name, "name");
        return name.equals(f2923g) && packageFqName.equals(f2922f);
    }

    @Override // Gi.b
    public final Collection<InterfaceC1072e> b(p087dj.c packageFqName) {
        kotlin.jvm.internal.l.g(packageFqName, "packageFqName");
        if (!packageFqName.equals(f2922f)) {
            return p042bi.z.f36260a;
        }
        return G.b.m((C1218q) D1.v.f(this.f2927c, f2921e[0]));
    }

    @Override // Gi.b
    public final InterfaceC1072e c(p087dj.b classId) {
        kotlin.jvm.internal.l.g(classId, "classId");
        if (!classId.equals(f2924h)) {
            return null;
        }
        return (C1218q) D1.v.f(this.f2927c, f2921e[0]);
    }
}
