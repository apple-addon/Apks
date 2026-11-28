package p498yd;

import java.io.IOException;
import java.util.List;
import p303od.c;
import p303od.l;
import p303od.w;
import p323pd.a;
import p440vd.d;
import p478xd.g;
import p518zd.AbstractC7061b;
import p518zd.U;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@a
public final class f extends AbstractC7061b<List<?>> {
    private static final long serialVersionUID = 1;

    @Override // p303od.l
    public final boolean d(Object obj, w wVar) {
        return ((List) obj).isEmpty();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0019, code lost:
    
        if (r0 == java.lang.Boolean.TRUE) goto L10;
     */
    @Override // p303od.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f(java.lang.Object r4, com.fasterxml.jackson.core.f r5, p303od.w r6) throws java.io.IOException {
        /*
            r3 = this;
            java.util.List r4 = (java.util.List) r4
            int r0 = r4.size()
            r1 = 1
            if (r0 != r1) goto L1f
            java.lang.Boolean r0 = r3.f87396f
            if (r0 != 0) goto L17
            od.v r1 = p303od.v.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED
            od.u r2 = r6.f67407a
            boolean r1 = r2.j(r1)
            if (r1 != 0) goto L1b
        L17:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            if (r0 != r1) goto L1f
        L1b:
            r3.q(r4, r5, r6)
            return
        L1f:
            r5.e0()
            r3.q(r4, r5, r6)
            r5.l()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p498yd.f.f(java.lang.Object, com.fasterxml.jackson.core.f, od.w):void");
    }

    @Override // p478xd.g
    public final g<?> o(d dVar) {
        return new f(this, this.f87394d, dVar, this.f87398h, this.f87396f);
    }

    @Override // p518zd.AbstractC7061b
    public final AbstractC7061b<List<?>> r(c cVar, d dVar, l lVar, Boolean bool) {
        return new f(this, cVar, dVar, lVar, bool);
    }

    @Override // p518zd.AbstractC7061b
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final void q(List<?> list, com.fasterxml.jackson.core.f fVar, w wVar) throws IOException {
        d dVar = this.f87397g;
        int i10 = 0;
        l<Object> lVar = this.f87398h;
        if (lVar != null) {
            int size = list.size();
            if (size == 0) {
                return;
            }
            while (i10 < size) {
                Object obj = list.get(i10);
                if (obj == null) {
                    try {
                        wVar.h(fVar);
                    } catch (Exception e10) {
                        U.m(wVar, e10, list, i10);
                        throw null;
                    }
                } else if (dVar == null) {
                    lVar.f(obj, fVar, wVar);
                } else {
                    lVar.g(obj, fVar, wVar, dVar);
                }
                i10++;
            }
            return;
        }
        c cVar = this.f87394d;
        p303od.g gVar = this.f87393c;
        if (dVar != null) {
            int size2 = list.size();
            if (size2 == 0) {
                return;
            }
            try {
                l lVar2 = this.f87399j;
                while (i10 < size2) {
                    Object obj2 = list.get(i10);
                    if (obj2 == null) {
                        wVar.h(fVar);
                    } else {
                        Class<?> cls = obj2.getClass();
                        l<Object> lVarC = lVar2.c(cls);
                        if (lVarC == null) {
                            if (gVar.t1()) {
                                lVarC = p(lVar2, wVar.a(cls, gVar), wVar);
                            } else {
                                lVarC = wVar.m(cls, cVar);
                                l lVarB = lVar2.b(cls, lVarC);
                                if (lVar2 != lVarB) {
                                    this.f87399j = lVarB;
                                }
                            }
                            lVar2 = this.f87399j;
                        }
                        lVarC.g(obj2, fVar, wVar, dVar);
                    }
                    i10++;
                }
                return;
            } catch (Exception e11) {
                U.m(wVar, e11, list, i10);
                throw null;
            }
        }
        int size3 = list.size();
        if (size3 == 0) {
            return;
        }
        try {
            l lVar3 = this.f87399j;
            while (i10 < size3) {
                Object obj3 = list.get(i10);
                if (obj3 == null) {
                    wVar.h(fVar);
                } else {
                    Class<?> cls2 = obj3.getClass();
                    l<Object> lVarC2 = lVar3.c(cls2);
                    if (lVarC2 == null) {
                        if (gVar.t1()) {
                            lVarC2 = p(lVar3, wVar.a(cls2, gVar), wVar);
                        } else {
                            lVarC2 = wVar.m(cls2, cVar);
                            l lVarB2 = lVar3.b(cls2, lVarC2);
                            if (lVar3 != lVarB2) {
                                this.f87399j = lVarB2;
                            }
                        }
                        lVar3 = this.f87399j;
                    }
                    lVarC2.f(obj3, fVar, wVar);
                }
                i10++;
            }
        } catch (Exception e12) {
            U.m(wVar, e12, list, i10);
            throw null;
        }
    }
}
