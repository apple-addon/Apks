package p478xd;

import com.fasterxml.jackson.core.f;
import p205jd.e;
import p303od.l;
import p303od.w;
import p440vd.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class n extends c {
    private static final long serialVersionUID = 1;

    @Override // p478xd.c
    public final void i(Object obj, f fVar, w wVar) throws Exception {
        Object objL = l(wVar);
        if (objL == null) {
            l<Object> lVar = this.f83800x;
            if (lVar != null) {
                lVar.f(null, fVar, wVar);
                return;
            } else {
                fVar.p();
                return;
            }
        }
        l<Object> lVarD = this.l;
        if (lVarD == null) {
            Class<?> cls = objL.getClass();
            p498yd.l lVar2 = this.f83787H;
            l<Object> lVarC = lVar2.c(cls);
            lVarD = lVarC == null ? d(lVar2, cls, wVar) : lVarC;
        }
        Object obj2 = this.f83789M;
        if (obj2 != null) {
            if (c.f83786U == obj2) {
                if (lVarD.d(objL, wVar)) {
                    k(fVar, wVar);
                    return;
                }
            } else if (obj2.equals(objL)) {
                k(fVar, wVar);
                return;
            }
        }
        if (objL == obj) {
            e(wVar, lVarD);
        }
        d dVar = this.f83801y;
        if (dVar == null) {
            lVarD.f(objL, fVar, wVar);
        } else {
            lVarD.g(objL, fVar, wVar, dVar);
        }
    }

    @Override // p478xd.c
    public final void j(Object obj, f fVar, w wVar) throws Exception {
        Object objL = l(wVar);
        e eVar = this.f83792c;
        if (objL == null) {
            if (this.f83800x != null) {
                fVar.o(eVar);
                this.f83800x.f(null, fVar, wVar);
                return;
            }
            return;
        }
        l<Object> lVarD = this.l;
        if (lVarD == null) {
            Class<?> cls = objL.getClass();
            p498yd.l lVar = this.f83787H;
            l<Object> lVarC = lVar.c(cls);
            lVarD = lVarC == null ? d(lVar, cls, wVar) : lVarC;
        }
        Object obj2 = this.f83789M;
        if (obj2 != null) {
            if (c.f83786U == obj2) {
                if (lVarD.d(objL, wVar)) {
                    return;
                }
            } else if (obj2.equals(objL)) {
                return;
            }
        }
        if (objL == obj) {
            e(wVar, lVarD);
        }
        fVar.o(eVar);
        d dVar = this.f83801y;
        if (dVar == null) {
            lVarD.f(objL, fVar, wVar);
        } else {
            lVarD.g(objL, fVar, wVar, dVar);
        }
    }

    public abstract Object l(w wVar) throws Exception;

    public abstract n m();
}
