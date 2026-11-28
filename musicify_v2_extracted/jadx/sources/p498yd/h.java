package p498yd;

import com.fasterxml.jackson.core.f;
import java.io.IOException;
import java.util.Iterator;
import p303od.c;
import p303od.l;
import p303od.w;
import p323pd.a;
import p440vd.d;
import p478xd.g;
import p518zd.AbstractC7061b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@a
public final class h extends AbstractC7061b<Iterator<?>> {
    @Override // p303od.l
    public final boolean d(Object obj, w wVar) {
        return !((Iterator) obj).hasNext();
    }

    @Override // p303od.l
    public final void f(Object obj, f fVar, w wVar) throws IOException {
        fVar.e0();
        q((Iterator) obj, fVar, wVar);
        fVar.l();
    }

    @Override // p478xd.g
    public final g<?> o(d dVar) {
        return new h(this, this.f87394d, dVar, this.f87398h, this.f87396f);
    }

    @Override // p518zd.AbstractC7061b
    public final AbstractC7061b<Iterator<?>> r(c cVar, d dVar, l lVar, Boolean bool) {
        return new h(this, cVar, dVar, lVar, bool);
    }

    @Override // p518zd.AbstractC7061b
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final void q(Iterator<?> it, f fVar, w wVar) throws IOException {
        if (it.hasNext()) {
            d dVar = this.f87397g;
            l<Object> lVar = this.f87398h;
            if (lVar != null) {
                do {
                    Object next = it.next();
                    if (next == null) {
                        wVar.h(fVar);
                    } else if (dVar == null) {
                        lVar.f(next, fVar, wVar);
                    } else {
                        lVar.g(next, fVar, wVar, dVar);
                    }
                } while (it.hasNext());
                return;
            }
            l lVar2 = this.f87399j;
            do {
                Object next2 = it.next();
                if (next2 == null) {
                    wVar.h(fVar);
                } else {
                    Class<?> cls = next2.getClass();
                    l<Object> lVarC = lVar2.c(cls);
                    if (lVarC == null) {
                        p303od.g gVar = this.f87393c;
                        if (gVar.t1()) {
                            lVarC = p(lVar2, wVar.a(cls, gVar), wVar);
                        } else {
                            lVarC = wVar.m(cls, this.f87394d);
                            l lVarB = lVar2.b(cls, lVarC);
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
            } while (it.hasNext());
        }
    }
}
