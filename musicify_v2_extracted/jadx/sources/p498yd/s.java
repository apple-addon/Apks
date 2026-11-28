package p498yd;

import Bd.n;
import com.fasterxml.jackson.core.f;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Set;
import p303od.l;
import p303od.v;
import p303od.w;
import p440vd.d;
import p518zd.AbstractC7063d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s extends AbstractC7063d {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final n f85256x;

    public s(AbstractC7063d abstractC7063d, n nVar) {
        super(abstractC7063d, nVar);
        this.f85256x = nVar;
    }

    @Override // p303od.l
    public final void f(Object obj, f fVar, w wVar) throws IOException {
        fVar.h(obj);
        if (this.f87406j != null) {
            p(obj, fVar, wVar, false);
        } else if (this.f87404g == null) {
            t(obj, fVar, wVar);
        } else {
            u(wVar);
            throw null;
        }
    }

    @Override // p518zd.AbstractC7063d, p303od.l
    public final void g(Object obj, f fVar, w wVar, d dVar) throws IOException {
        if (wVar.f67407a.j(v.FAIL_ON_UNWRAPPED_TYPE_IDENTIFIERS)) {
            Type type = this.f87388a;
            if (type != null) {
                wVar.o().b(null, type, Ad.n.f464d);
            }
            wVar.u("Unwrapped property requires use of type information: cannot serialize without disabling `SerializationFeature.FAIL_ON_UNWRAPPED_TYPE_IDENTIFIERS`");
            throw null;
        }
        fVar.h(obj);
        if (this.f87406j != null) {
            o(obj, fVar, wVar, dVar);
        } else if (this.f87404g == null) {
            t(obj, fVar, wVar);
        } else {
            u(wVar);
            throw null;
        }
    }

    @Override // p303od.l
    public final l<Object> h(n nVar) {
        return new s(this, nVar);
    }

    public final String toString() {
        return "UnwrappingBeanSerializer for ".concat(this.f87388a.getName());
    }

    @Override // p518zd.AbstractC7063d
    public final AbstractC7063d v(Object obj) {
        return new s(this, this.f87406j, obj);
    }

    @Override // p518zd.AbstractC7063d
    public final AbstractC7063d w(Set<String> set) {
        return new s(this, set);
    }

    @Override // p518zd.AbstractC7063d
    public final AbstractC7063d x(j jVar) {
        return new s(this, jVar);
    }

    public s(s sVar, j jVar, Object obj) {
        super(sVar, jVar, obj);
        this.f85256x = sVar.f85256x;
    }

    public s(s sVar, Set<String> set) {
        super(sVar, set);
        this.f85256x = sVar.f85256x;
    }

    public s(s sVar, j jVar) {
        super(sVar, jVar, sVar.f87404g);
        this.f85256x = sVar.f85256x;
    }

    @Override // p518zd.AbstractC7063d
    public final AbstractC7063d r() {
        return this;
    }
}
