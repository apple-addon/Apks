package p303od;

import Bd.p;
import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.Map;
import p282nd.e;
import p342qd.a;
import p342qd.d;
import p342qd.f;
import p342qd.g;
import p422ud.C;
import p422ud.n;
import p422ud.o;
import p422ud.w;
import p459wd.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u extends g<v, u> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final e f67403H = new e();
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final e f67404x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f67405y;

    public u(a aVar, h hVar, C c10, p pVar, d dVar) {
        super(aVar, hVar, c10, pVar, dVar);
        this.f67405y = f.a(v.class);
        this.f67404x = f67403H;
    }

    public final n i(g gVar) {
        o oVar = this.f74283b.f74269a;
        oVar.getClass();
        n nVarH1 = o.h1(gVar);
        if (nVarH1 != null) {
            return nVarH1;
        }
        n nVar = null;
        if (gVar.x1() && !(gVar instanceof Ad.a)) {
            Annotation[] annotationArr = Bd.g.f1245a;
            Class<?> cls = gVar.f67370b;
            Package r10 = cls.getPackage();
            String name = r10 == null ? null : r10.getName();
            if (name != null && ((name.startsWith("java.lang") || name.startsWith("java.util")) && (Collection.class.isAssignableFrom(cls) || Map.class.isAssignableFrom(cls)))) {
                nVar = n.d(this, gVar, o.i1(this, gVar, this));
            }
        }
        if (nVar == null) {
            nVar = new n(new w(gVar, this, o.i1(this, gVar, this)));
        }
        oVar.f76811b.b(gVar, nVar);
        return nVar;
    }

    public final boolean j(v vVar) {
        return (this.f67405y & vVar.e()) != 0;
    }

    public u(u uVar, int i10, int i11) {
        super(uVar, i10);
        this.f67405y = i11;
        this.f67404x = uVar.f67404x;
    }
}
