package p478xd;

import Bd.n;
import com.fasterxml.jackson.core.f;
import java.io.IOException;
import java.util.Set;
import p303od.l;
import p303od.w;
import p498yd.b;
import p498yd.j;
import p498yd.s;
import p518zd.AbstractC7063d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends AbstractC7063d {
    private static final long serialVersionUID = 29;

    @Override // p303od.l
    public final void f(Object obj, f fVar, w wVar) throws IOException {
        if (this.f87406j != null) {
            fVar.h(obj);
            p(obj, fVar, wVar, true);
            return;
        }
        fVar.l0(obj);
        if (this.f87404g != null) {
            u(wVar);
            throw null;
        }
        t(obj, fVar, wVar);
        fVar.m();
    }

    @Override // p303od.l
    public final l<Object> h(n nVar) {
        return new s(this, nVar);
    }

    @Override // p518zd.AbstractC7063d
    public final AbstractC7063d r() {
        return (this.f87406j == null && this.f87403f == null && this.f87404g == null) ? new b(this) : this;
    }

    public final String toString() {
        return "BeanSerializer for ".concat(this.f87388a.getName());
    }

    @Override // p518zd.AbstractC7063d
    public final AbstractC7063d v(Object obj) {
        return new d(this, this.f87406j, obj);
    }

    @Override // p518zd.AbstractC7063d
    public final AbstractC7063d w(Set<String> set) {
        return new d(this, set);
    }

    @Override // p518zd.AbstractC7063d
    public final AbstractC7063d x(j jVar) {
        return new d(this, jVar, this.f87404g);
    }
}
