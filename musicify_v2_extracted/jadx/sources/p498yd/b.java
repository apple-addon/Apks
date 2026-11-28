package p498yd;

import Bd.n;
import com.fasterxml.jackson.core.f;
import com.fasterxml.jackson.core.k;
import java.io.IOException;
import java.util.Set;
import p264md.a;
import p303od.i;
import p303od.l;
import p303od.v;
import p303od.w;
import p440vd.d;
import p478xd.c;
import p518zd.AbstractC7063d;
import p518zd.U;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends AbstractC7063d {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final AbstractC7063d f85207x;

    public b(b bVar, Set set) {
        super(bVar, (Set<String>) set);
        this.f85207x = bVar;
    }

    @Override // p303od.l
    public final void f(Object obj, f fVar, w wVar) throws IOException {
        if (wVar.f67407a.j(v.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED) && this.f87401d.length == 1) {
            y(obj, fVar, wVar);
            return;
        }
        fVar.e0();
        fVar.h(obj);
        y(obj, fVar, wVar);
        fVar.l();
    }

    @Override // p518zd.AbstractC7063d, p303od.l
    public final void g(Object obj, f fVar, w wVar, d dVar) throws IOException {
        if (this.f87406j != null) {
            o(obj, fVar, wVar, dVar);
            return;
        }
        fVar.h(obj);
        a aVarQ = q(dVar, obj, k.START_ARRAY);
        dVar.e(fVar, aVarQ);
        y(obj, fVar, wVar);
        dVar.f(fVar, aVarQ);
    }

    @Override // p303od.l
    public final l<Object> h(n nVar) {
        return this.f85207x.h(nVar);
    }

    public final String toString() {
        return "BeanAsArraySerializer for ".concat(this.f87388a.getName());
    }

    @Override // p518zd.AbstractC7063d
    public final AbstractC7063d v(Object obj) {
        return new b(this, this.f87406j, obj);
    }

    @Override // p518zd.AbstractC7063d
    public final AbstractC7063d w(Set set) {
        return new b(this, set);
    }

    @Override // p518zd.AbstractC7063d
    public final AbstractC7063d x(j jVar) {
        return this.f85207x.x(jVar);
    }

    public final void y(Object obj, f fVar, w wVar) throws IOException {
        if (this.f87402e != null) {
            wVar.getClass();
        }
        c[] cVarArr = this.f87401d;
        int i10 = 0;
        try {
            int length = cVarArr.length;
            while (i10 < length) {
                c cVar = cVarArr[i10];
                if (cVar == null) {
                    fVar.p();
                } else {
                    cVar.i(obj, fVar, wVar);
                }
                i10++;
            }
        } catch (Exception e10) {
            U.n(wVar, e10, obj, i10 != cVarArr.length ? cVarArr[i10].f83792c.f61106a : "[anySetter]");
            throw null;
        } catch (StackOverflowError e11) {
            i iVar = new i(fVar, "Infinite recursion (StackOverflowError)", e11);
            iVar.d(new i.a(obj, i10 != cVarArr.length ? cVarArr[i10].f83792c.f61106a : "[anySetter]"));
            throw iVar;
        }
    }

    public b(b bVar, j jVar, Object obj) {
        super(bVar, jVar, obj);
        this.f85207x = bVar;
    }

    public b(p478xd.d dVar) {
        super(dVar, null, dVar.f87404g);
        this.f85207x = dVar;
    }

    @Override // p518zd.AbstractC7063d
    public final AbstractC7063d r() {
        return this;
    }
}
