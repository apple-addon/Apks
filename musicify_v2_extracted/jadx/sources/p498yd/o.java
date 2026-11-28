package p498yd;

import com.fasterxml.jackson.core.f;
import com.fasterxml.jackson.core.k;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import p303od.c;
import p303od.l;
import p303od.w;
import p323pd.a;
import p440vd.d;
import p518zd.K;
import p518zd.U;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@a
public final class o extends K<Collection<String>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final o f85252d = new o(Collection.class);

    public static void p(Collection collection, f fVar, w wVar) throws IOException {
        int i10 = 0;
        try {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (str == null) {
                    wVar.h(fVar);
                } else {
                    fVar.o0(str);
                }
                i10++;
            }
        } catch (Exception e10) {
            U.m(wVar, e10, collection, i10);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001c, code lost:
    
        if (r2 == java.lang.Boolean.TRUE) goto L10;
     */
    @Override // p303od.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f(java.lang.Object r3, com.fasterxml.jackson.core.f r4, p303od.w r5) throws java.io.IOException {
        /*
            r2 = this;
            java.util.Collection r3 = (java.util.Collection) r3
            r4.h(r3)
            int r0 = r3.size()
            r1 = 1
            if (r0 != r1) goto L22
            java.lang.Boolean r2 = r2.f87378c
            if (r2 != 0) goto L1a
            od.v r0 = p303od.v.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED
            od.u r1 = r5.f67407a
            boolean r0 = r1.j(r0)
            if (r0 != 0) goto L1e
        L1a:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            if (r2 != r0) goto L22
        L1e:
            p(r3, r4, r5)
            return
        L22:
            r4.e0()
            p(r3, r4, r5)
            r4.l()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p498yd.o.f(java.lang.Object, com.fasterxml.jackson.core.f, od.w):void");
    }

    @Override // p303od.l
    public final void g(Object obj, f fVar, w wVar, d dVar) throws IOException {
        Collection collection = (Collection) obj;
        fVar.h(collection);
        p264md.a aVarE = dVar.e(fVar, dVar.d(collection, k.START_ARRAY));
        p(collection, fVar, wVar);
        dVar.f(fVar, aVarE);
    }

    @Override // p518zd.K
    public final l<?> o(c cVar, Boolean bool) {
        return new o(this, bool);
    }
}
