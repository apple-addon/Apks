package p498yd;

import com.fasterxml.jackson.core.f;
import java.io.IOException;
import p164hd.InterfaceC5015i;
import p303od.c;
import p303od.i;
import p303od.l;
import p303od.w;
import p323pd.a;
import p422ud.g;
import p440vd.d;
import p518zd.AbstractC7060a;
import p518zd.U;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@a
public final class n extends AbstractC7060a<String[]> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final n f85250f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l<Object> f85251e;

    static {
        Ad.n.f463c.getClass();
        Ad.n.i(String.class);
        f85250f = new n();
    }

    public n() {
        super(String[].class);
        this.f85251e = null;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001a  */
    @Override // p518zd.AbstractC7060a, p478xd.h
    public final l<?> a(w wVar, c cVar) throws i {
        l<Object> lVarX;
        Object objC;
        if (cVar != null) {
            p303od.a aVarC = wVar.f67407a.c();
            g gVarA = cVar.a();
            if (gVarA == null || (objC = aVarC.c(gVarA)) == null) {
                lVarX = null;
            } else {
                lVarX = wVar.x(gVarA, objC);
            }
        } else {
            lVarX = null;
        }
        InterfaceC5015i.a aVar = InterfaceC5015i.a.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED;
        InterfaceC5015i.d dVarK = U.k(wVar, cVar, String[].class);
        Boolean boolB = dVarK != null ? dVarK.b(aVar) : null;
        l<Object> lVar = this.f85251e;
        if (lVarX == null) {
            lVarX = lVar;
        }
        l<Object> lVarJ = U.j(wVar, cVar, lVarX);
        if (lVarJ == null) {
            lVarJ = wVar.m(String.class, cVar);
        }
        l<Object> lVar2 = Bd.g.m(lVarJ) ? null : lVarJ;
        return (lVar2 == lVar && boolB == this.f87392d) ? this : new n(this, cVar, lVar2, boolB);
    }

    @Override // p303od.l
    public final boolean d(Object obj, w wVar) {
        return ((String[]) obj).length == 0;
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
            java.lang.String[] r4 = (java.lang.String[]) r4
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
        throw new UnsupportedOperationException("Method not decompiled: p498yd.n.f(java.lang.Object, com.fasterxml.jackson.core.f, od.w):void");
    }

    @Override // p518zd.AbstractC7060a
    public final l<?> q(c cVar, Boolean bool) {
        return new n(this, cVar, this.f85251e, bool);
    }

    @Override // p518zd.AbstractC7060a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final void r(String[] strArr, f fVar, w wVar) throws IOException {
        int length = strArr.length;
        if (length == 0) {
            return;
        }
        int i10 = 0;
        l<Object> lVar = this.f85251e;
        if (lVar == null) {
            while (i10 < length) {
                String str = strArr[i10];
                if (str == null) {
                    fVar.p();
                } else {
                    fVar.o0(str);
                }
                i10++;
            }
            return;
        }
        int length2 = strArr.length;
        while (i10 < length2) {
            String str2 = strArr[i10];
            if (str2 == null) {
                wVar.h(fVar);
            } else {
                lVar.f(str2, fVar, wVar);
            }
            i10++;
        }
    }

    public n(n nVar, c cVar, l<?> lVar, Boolean bool) {
        super(nVar, cVar, bool);
        this.f85251e = lVar;
    }

    @Override // p478xd.g
    public final p478xd.g<?> o(d dVar) {
        return this;
    }
}
