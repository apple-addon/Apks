package p518zd;

import com.fasterxml.jackson.core.f;
import java.io.IOException;
import java.util.Iterator;
import p303od.c;
import p303od.l;
import p303od.v;
import p303od.w;
import p323pd.a;
import p440vd.d;
import p478xd.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@a
public final class r extends AbstractC7061b<Iterable<?>> {
    @Override // p303od.l
    public final boolean d(Object obj, w wVar) {
        return !((Iterable) obj).iterator().hasNext();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0020  */
    /* JADX WARN: Code duplicated, block: B:13:0x0029  */
    /* JADX WARN: Code duplicated, block: B:6:0x0010  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:9:0x0016  */
    @Override // p303od.l
    public final void f(Object obj, f fVar, w wVar) throws IOException {
        Iterator<?> it;
        Iterable<?> iterable = (Iterable) obj;
        Boolean bool = this.f87396f;
        if (bool == null) {
            if (wVar.f67407a.j(v.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) {
                if (iterable != null) {
                    it = iterable.iterator();
                    if (it.hasNext()) {
                        it.next();
                        if (!it.hasNext()) {
                            q(iterable, fVar, wVar);
                            return;
                        }
                    }
                }
            } else if (bool == Boolean.TRUE) {
                if (iterable != null) {
                    it = iterable.iterator();
                    if (it.hasNext()) {
                        it.next();
                        if (!it.hasNext()) {
                            q(iterable, fVar, wVar);
                            return;
                        }
                    }
                }
            }
        } else if (bool == Boolean.TRUE) {
            if (iterable != null) {
                it = iterable.iterator();
                if (it.hasNext()) {
                    it.next();
                    if (!it.hasNext()) {
                        q(iterable, fVar, wVar);
                        return;
                    }
                }
            }
        }
        fVar.e0();
        q(iterable, fVar, wVar);
        fVar.l();
    }

    @Override // p478xd.g
    public final g<?> o(d dVar) {
        return new r(this, this.f87394d, dVar, this.f87398h, this.f87396f);
    }

    @Override // p518zd.AbstractC7061b
    public final AbstractC7061b<Iterable<?>> r(c cVar, d dVar, l lVar, Boolean bool) {
        return new r(this, cVar, dVar, lVar, bool);
    }

    @Override // p518zd.AbstractC7061b
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final void q(Iterable<?> iterable, f fVar, w wVar) throws IOException {
        l<Object> lVar;
        Iterator<?> it = iterable.iterator();
        if (it.hasNext()) {
            Class<?> cls = null;
            l<Object> lVarM = null;
            do {
                Object next = it.next();
                if (next == null) {
                    wVar.h(fVar);
                } else {
                    l<Object> lVar2 = this.f87398h;
                    if (lVar2 == null) {
                        Class<?> cls2 = next.getClass();
                        if (cls2 != cls) {
                            lVarM = wVar.m(cls2, this.f87394d);
                            cls = cls2;
                        }
                        lVar = lVarM;
                    } else {
                        lVar = lVarM;
                        lVarM = lVar2;
                    }
                    d dVar = this.f87397g;
                    if (dVar == null) {
                        lVarM.f(next, fVar, wVar);
                    } else {
                        lVarM.g(next, fVar, wVar, dVar);
                    }
                    lVarM = lVar;
                }
            } while (it.hasNext());
        }
    }
}
