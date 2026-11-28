package p518zd;

import com.fasterxml.jackson.core.f;
import java.io.IOException;
import java.util.EnumSet;
import p303od.c;
import p303od.l;
import p303od.w;
import p440vd.d;
import p478xd.g;

/* JADX INFO: renamed from: zd.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7073n extends AbstractC7061b<EnumSet<? extends Enum<?>>> {
    @Override // p303od.l
    public final boolean d(Object obj, w wVar) {
        return ((EnumSet) obj).isEmpty();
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
            java.util.EnumSet r4 = (java.util.EnumSet) r4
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
        throw new UnsupportedOperationException("Method not decompiled: p518zd.C7073n.f(java.lang.Object, com.fasterxml.jackson.core.f, od.w):void");
    }

    @Override // p518zd.AbstractC7061b
    public final AbstractC7061b<EnumSet<? extends Enum<?>>> r(c cVar, d dVar, l lVar, Boolean bool) {
        return new C7073n(this, cVar, dVar, lVar, bool);
    }

    @Override // p518zd.AbstractC7061b
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final void q(EnumSet<? extends Enum<?>> enumSet, f fVar, w wVar) throws IOException {
        l<Object> lVarM = this.f87398h;
        for (Enum<?> r10 : enumSet) {
            if (lVarM == null) {
                lVarM = wVar.m(r10.getDeclaringClass(), this.f87394d);
            }
            lVarM.f(r10, fVar, wVar);
        }
    }

    @Override // p478xd.g
    public final g o(d dVar) {
        return this;
    }
}
