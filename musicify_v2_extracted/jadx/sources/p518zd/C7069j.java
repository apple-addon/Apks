package p518zd;

import com.fasterxml.jackson.core.f;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import p303od.c;
import p303od.g;
import p303od.l;
import p303od.w;
import p440vd.d;

/* JADX INFO: renamed from: zd.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7069j extends AbstractC7061b<Collection<?>> {
    private static final long serialVersionUID = 1;

    public C7069j(g gVar, boolean z10, d dVar, l<Object> lVar) {
        super((Class<?>) Collection.class, gVar, z10, dVar, lVar);
    }

    @Override // p303od.l
    public final boolean d(Object obj, w wVar) {
        return ((Collection) obj).isEmpty();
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
            java.util.Collection r4 = (java.util.Collection) r4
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
        throw new UnsupportedOperationException("Method not decompiled: p518zd.C7069j.f(java.lang.Object, com.fasterxml.jackson.core.f, od.w):void");
    }

    @Override // p478xd.g
    public final p478xd.g<?> o(d dVar) {
        return new C7069j(this, this.f87394d, dVar, this.f87398h, this.f87396f);
    }

    @Override // p518zd.AbstractC7061b
    public final AbstractC7061b<Collection<?>> r(c cVar, d dVar, l lVar, Boolean bool) {
        return new C7069j(this, cVar, dVar, lVar, bool);
    }

    @Override // p518zd.AbstractC7061b
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final void q(Collection<?> collection, f fVar, w wVar) throws IOException {
        g gVar = this.f87393c;
        fVar.h(collection);
        d dVar = this.f87397g;
        int i10 = 0;
        l<Object> lVar = this.f87398h;
        if (lVar != null) {
            Iterator<?> it = collection.iterator();
            if (it.hasNext()) {
                do {
                    Object next = it.next();
                    if (next == null) {
                        try {
                            wVar.h(fVar);
                        } catch (Exception e10) {
                            U.m(wVar, e10, collection, i10);
                            throw null;
                        }
                    } else if (dVar == null) {
                        lVar.f(next, fVar, wVar);
                    } else {
                        lVar.g(next, fVar, wVar, dVar);
                    }
                    i10++;
                } while (it.hasNext());
                return;
            }
            return;
        }
        Iterator<?> it2 = collection.iterator();
        if (it2.hasNext()) {
            p498yd.l lVar2 = this.f87399j;
            do {
                try {
                    Object next2 = it2.next();
                    if (next2 == null) {
                        wVar.h(fVar);
                    } else {
                        Class<?> cls = next2.getClass();
                        l<Object> lVarC = lVar2.c(cls);
                        if (lVarC == null) {
                            if (gVar.t1()) {
                                lVarC = p(lVar2, wVar.a(cls, gVar), wVar);
                            } else {
                                lVarC = wVar.m(cls, this.f87394d);
                                p498yd.l lVarB = lVar2.b(cls, lVarC);
                                if (lVar2 != lVarB) {
                                    this.f87399j = lVarB;
                                }
                            }
                            lVar2 = this.f87399j;
                        }
                        if (dVar == null) {
                            lVarC.f(next2, fVar, wVar);
                        } else {
                            lVarC.g(next2, fVar, wVar, dVar);
                        }
                    }
                    i10++;
                } catch (Exception e11) {
                    U.m(wVar, e11, collection, i10);
                    throw null;
                }
            } while (it2.hasNext());
        }
    }
}
