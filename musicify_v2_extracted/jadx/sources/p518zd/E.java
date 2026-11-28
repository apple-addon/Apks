package p518zd;

import com.fasterxml.jackson.core.f;
import java.io.IOException;
import p164hd.InterfaceC5015i;
import p303od.c;
import p303od.g;
import p303od.i;
import p303od.l;
import p303od.w;
import p323pd.a;
import p440vd.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@a
public final class E extends AbstractC7060a<Object[]> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f87363e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f87364f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f87365g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final l<Object> f87366h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p498yd.l f87367j;

    public E(g gVar, boolean z10, d dVar, l<Object> lVar) {
        super(Object[].class);
        this.f87364f = gVar;
        this.f87363e = z10;
        this.f87365g = dVar;
        this.f87367j = yd.l.b.f85235a;
        this.f87366h = lVar;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    @Override // p518zd.AbstractC7060a, p478xd.h
    public final l<?> a(w wVar, c cVar) throws i {
        l<Object> lVarX;
        g gVar;
        Object objC;
        d dVar = this.f87365g;
        d dVarA = dVar != null ? dVar.a(cVar) : dVar;
        if (cVar != null) {
            p422ud.g gVarA = cVar.a();
            p303od.a aVarC = wVar.f67407a.c();
            if (gVarA == null || (objC = aVarC.c(gVarA)) == null) {
                lVarX = null;
            } else {
                lVarX = wVar.x(gVarA, objC);
            }
        } else {
            lVarX = null;
        }
        InterfaceC5015i.d dVarK = U.k(wVar, cVar, this.f87388a);
        Boolean boolB = dVarK != null ? dVarK.b(InterfaceC5015i.a.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED) : null;
        l<Object> lVar = this.f87366h;
        if (lVarX == null) {
            lVarX = lVar;
        }
        l<Object> lVarJ = U.j(wVar, cVar, lVarX);
        if (lVarJ == null && (gVar = this.f87364f) != null && this.f87363e && !gVar.y1()) {
            lVarJ = wVar.n(gVar, cVar);
        }
        l<Object> lVar2 = lVarJ;
        return (this.f87391c == cVar && lVar2 == lVar && dVar == dVarA && this.f87392d == boolB) ? this : new E(this, cVar, dVarA, lVar2, boolB);
    }

    @Override // p303od.l
    public final boolean d(Object obj, w wVar) {
        return ((Object[]) obj).length == 0;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0016, code lost:
    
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
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            int r0 = r4.length
            r1 = 1
            if (r0 != r1) goto L1c
            java.lang.Boolean r0 = r3.f87392d
            if (r0 != 0) goto L14
            od.v r1 = p303od.v.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED
            od.u r2 = r6.f67407a
            boolean r1 = r2.j(r1)
            if (r1 != 0) goto L18
        L14:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            if (r0 != r1) goto L1c
        L18:
            r3.r(r4, r5, r6)
            return
        L1c:
            r5.e0()
            r3.r(r4, r5, r6)
            r5.l()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p518zd.E.f(java.lang.Object, com.fasterxml.jackson.core.f, od.w):void");
    }

    @Override // p478xd.g
    public final p478xd.g<?> o(d dVar) {
        return new E(this.f87364f, this.f87363e, dVar, this.f87366h);
    }

    @Override // p518zd.AbstractC7060a
    public final l<?> q(c cVar, Boolean bool) {
        return new E(this, cVar, this.f87365g, this.f87366h, bool);
    }

    @Override // p518zd.AbstractC7060a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final void r(Object[] objArr, f fVar, w wVar) throws IOException {
        Object obj;
        Object obj2;
        p498yd.l lVarB;
        g gVar = this.f87364f;
        int length = objArr.length;
        if (length == 0) {
            return;
        }
        l<Object> lVar = this.f87366h;
        d dVar = this.f87365g;
        int i10 = 0;
        if (lVar != null) {
            int length2 = objArr.length;
            Object obj3 = null;
            while (i10 < length2) {
                try {
                    obj3 = objArr[i10];
                    if (obj3 == null) {
                        wVar.h(fVar);
                    } else if (dVar == null) {
                        lVar.f(obj3, fVar, wVar);
                    } else {
                        lVar.g(obj3, fVar, wVar, dVar);
                    }
                    i10++;
                } catch (Exception e10) {
                    U.m(wVar, e10, obj3, i10);
                    throw null;
                }
            }
            return;
        }
        c cVar = this.f87391c;
        if (dVar != null) {
            int length3 = objArr.length;
            try {
                p498yd.l lVar2 = this.f87367j;
                obj2 = null;
                while (i10 < length3) {
                    try {
                        obj2 = objArr[i10];
                        if (obj2 == null) {
                            wVar.h(fVar);
                        } else {
                            Class<?> cls = obj2.getClass();
                            l<Object> lVarC = lVar2.c(cls);
                            if (lVarC == null && lVar2 != (lVarB = lVar2.b(cls, (lVarC = wVar.m(cls, cVar))))) {
                                this.f87367j = lVarB;
                            }
                            lVarC.g(obj2, fVar, wVar, dVar);
                        }
                        i10++;
                    } catch (Exception e11) {
                        e = e11;
                        U.m(wVar, e, obj2, i10);
                        throw null;
                    }
                }
            } catch (Exception e12) {
                e = e12;
                obj2 = null;
            }
        } else {
            try {
                p498yd.l lVar3 = this.f87367j;
                obj = null;
                while (i10 < length) {
                    try {
                        obj = objArr[i10];
                        if (obj == null) {
                            wVar.h(fVar);
                        } else {
                            Class<?> cls2 = obj.getClass();
                            l<Object> lVarC2 = lVar3.c(cls2);
                            if (lVarC2 == null) {
                                if (gVar.t1()) {
                                    yd.l.d dVarA = lVar3.a(wVar.a(cls2, gVar), wVar, cVar);
                                    p498yd.l lVar4 = dVarA.f85238b;
                                    if (lVar3 != lVar4) {
                                        this.f87367j = lVar4;
                                    }
                                    lVarC2 = dVarA.f85237a;
                                } else {
                                    lVarC2 = wVar.m(cls2, cVar);
                                    p498yd.l lVarB2 = lVar3.b(cls2, lVarC2);
                                    if (lVar3 != lVarB2) {
                                        this.f87367j = lVarB2;
                                    }
                                }
                            }
                            lVarC2.f(obj, fVar, wVar);
                        }
                        i10++;
                    } catch (Exception e13) {
                        e = e13;
                        U.m(wVar, e, obj, i10);
                        throw null;
                    }
                }
            } catch (Exception e14) {
                e = e14;
                obj = null;
            }
        }
    }

    public E(E e10, c cVar, d dVar, l<?> lVar, Boolean bool) {
        super(e10, cVar, bool);
        this.f87364f = e10.f87364f;
        this.f87365g = dVar;
        this.f87363e = e10.f87363e;
        this.f87367j = yd.l.b.f85235a;
        this.f87366h = lVar;
    }
}
