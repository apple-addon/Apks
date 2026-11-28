package p342qd;

import Ad.n;
import Bd.j;
import java.io.Serializable;
import p164hd.InterfaceC5015i;
import p164hd.p;
import p303od.a;
import p303od.g;
import p342qd.f;
import p422ud.o;
import p422ud.u;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class f<T extends f<T>> implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final InterfaceC5015i.d f74281c;
    private static final long serialVersionUID = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f74282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f74283b;

    static {
        p.b bVar = p.b.f59216e;
        f74281c = InterfaceC5015i.d.f59202h;
    }

    public f(a aVar, int i10) {
        this.f74283b = aVar;
        this.f74282a = i10;
    }

    public static <F extends Enum<F> & b> int a(Class<F> cls) {
        int iE = 0;
        for (Object obj : (Enum[]) cls.getEnumConstants()) {
            b bVar = (b) obj;
            if (bVar.a()) {
                iE |= bVar.e();
            }
        }
        return iE;
    }

    public final g b(Class<?> cls) {
        return this.f74283b.f74271c.b(null, cls, n.f464d);
    }

    public final a c() {
        return g(p303od.n.USE_ANNOTATIONS) ? this.f74283b.f74270b : u.f76827a;
    }

    public abstract InterfaceC5015i.d d(Class<?> cls);

    public final void e() {
        this.f74283b.getClass();
    }

    public final p422ud.n f(g gVar) {
        o oVar = this.f74283b.f74269a;
        oVar.getClass();
        p422ud.n nVarH1 = o.h1(gVar);
        if (nVarH1 == null) {
            j<g, p422ud.n> jVar = oVar.f76811b;
            nVarH1 = jVar.f1257b.get(gVar);
            if (nVarH1 == null) {
                p422ud.n nVarD = p422ud.n.d(this, gVar, o.i1(this, gVar, this));
                jVar.a(gVar, nVarD);
                return nVarD;
            }
        }
        return nVarH1;
    }

    public final boolean g(p303od.n nVar) {
        return (this.f74282a & nVar.e()) != 0;
    }

    public f(g gVar, int i10) {
        this.f74283b = gVar.f74283b;
        this.f74282a = i10;
    }
}
