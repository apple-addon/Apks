package p498yd;

import Bd.n;
import com.fasterxml.jackson.core.f;
import java.lang.reflect.Method;
import p205jd.e;
import p303od.g;
import p303od.i;
import p303od.l;
import p303od.w;
import p440vd.d;
import p478xd.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r extends c {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final n f85255V;

    public r(r rVar, n.a aVar, e eVar) {
        super(rVar, eVar);
        this.f85255V = aVar;
    }

    @Override // p478xd.c
    public final l<Object> d(l lVar, Class<?> cls, w wVar) throws i {
        g gVar = this.f83796g;
        l<Object> lVarN = gVar != null ? wVar.n(wVar.a(cls, gVar), this) : wVar.m(cls, this);
        boolean zE = lVarN.e();
        n aVar = this.f85255V;
        if (zE && (lVarN instanceof s)) {
            aVar = new n.a(aVar, ((s) lVarN).f85256x);
        }
        l<Object> lVarH = lVarN.h(aVar);
        this.f83787H = this.f83787H.b(cls, lVarH);
        return lVarH;
    }

    @Override // p478xd.c
    public final void g(l<Object> lVar) {
        if (lVar != null) {
            boolean zE = lVar.e();
            n aVar = this.f85255V;
            if (zE && (lVar instanceof s)) {
                aVar = new n.a(aVar, ((s) lVar).f85256x);
            }
            lVar = lVar.h(aVar);
        }
        super.g(lVar);
    }

    @Override // p478xd.c
    public final c h(n nVar) {
        return new r(this, new n.a(nVar, this.f85255V), new e(nVar.a(this.f83792c.f61106a)));
    }

    @Override // p478xd.c
    public final void j(Object obj, f fVar, w wVar) throws Exception {
        Method method = this.f83798j;
        Object objInvoke = method == null ? this.f83799k.get(obj) : method.invoke(obj, null);
        if (objInvoke == null) {
            return;
        }
        l<Object> lVarD = this.l;
        if (lVarD == null) {
            Class<?> cls = objInvoke.getClass();
            l lVar = this.f83787H;
            l<Object> lVarC = lVar.c(cls);
            lVarD = lVarC == null ? d(lVar, cls, wVar) : lVarC;
        }
        Object obj2 = this.f83789M;
        if (obj2 != null) {
            if (c.f83786U == obj2) {
                if (lVarD.d(objInvoke, wVar)) {
                    return;
                }
            } else if (obj2.equals(objInvoke)) {
                return;
            }
        }
        if (objInvoke == obj) {
            e(wVar, lVarD);
        }
        if (!lVarD.e()) {
            fVar.o(this.f83792c);
        }
        d dVar = this.f83801y;
        if (dVar == null) {
            lVarD.f(objInvoke, fVar, wVar);
        } else {
            lVarD.g(objInvoke, fVar, wVar, dVar);
        }
    }

    public r(c cVar, n nVar) {
        super(cVar, cVar.f83792c);
        this.f85255V = nVar;
    }
}
