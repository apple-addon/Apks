package p498yd;

import com.fasterxml.jackson.core.f;
import com.fasterxml.jackson.core.k;
import java.io.IOException;
import java.util.List;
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
public final class g extends K<List<String>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g f85213d = new g(List.class);
    private static final long serialVersionUID = 1;

    public static void p(List list, f fVar, w wVar, int i10) throws IOException {
        fVar.h(list);
        for (int i11 = 0; i11 < i10; i11++) {
            try {
                String str = (String) list.get(i11);
                if (str == null) {
                    wVar.h(fVar);
                } else {
                    fVar.o0(str);
                }
            } catch (Exception e10) {
                U.m(wVar, e10, list, i11);
                throw null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0019, code lost:
    
        if (r4 == java.lang.Boolean.TRUE) goto L10;
     */
    @Override // p303od.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f(java.lang.Object r5, com.fasterxml.jackson.core.f r6, p303od.w r7) throws java.io.IOException {
        /*
            r4 = this;
            java.util.List r5 = (java.util.List) r5
            int r0 = r5.size()
            r1 = 1
            if (r0 != r1) goto L1f
            java.lang.Boolean r4 = r4.f87378c
            if (r4 != 0) goto L17
            od.v r2 = p303od.v.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED
            od.u r3 = r7.f67407a
            boolean r2 = r3.j(r2)
            if (r2 != 0) goto L1b
        L17:
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            if (r4 != r2) goto L1f
        L1b:
            p(r5, r6, r7, r1)
            return
        L1f:
            r6.e0()
            p(r5, r6, r7, r0)
            r6.l()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p498yd.g.f(java.lang.Object, com.fasterxml.jackson.core.f, od.w):void");
    }

    @Override // p303od.l
    public final void g(Object obj, f fVar, w wVar, d dVar) throws IOException {
        List list = (List) obj;
        p264md.a aVarE = dVar.e(fVar, dVar.d(list, k.START_ARRAY));
        p(list, fVar, wVar, list.size());
        dVar.f(fVar, aVarE);
    }

    @Override // p518zd.K
    public final l<?> o(c cVar, Boolean bool) {
        return new g(this, bool);
    }
}
