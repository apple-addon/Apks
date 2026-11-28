package p498yd;

import Bd.n;
import com.fasterxml.jackson.core.f;
import p303od.l;
import p303od.w;
import p478xd.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends c {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final c f85211V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final Class<?> f85212W;

    public e(Class cls, c cVar) {
        super(cVar);
        this.f85211V = cVar;
        this.f85212W = cls;
    }

    @Override // p478xd.c
    public final void f(l<Object> lVar) {
        this.f85211V.f(lVar);
    }

    @Override // p478xd.c
    public final void g(l<Object> lVar) {
        this.f85211V.g(lVar);
    }

    @Override // p478xd.c
    public final c h(n nVar) {
        return new e(this.f85212W, this.f85211V.h(nVar));
    }

    @Override // p478xd.c
    public final void i(Object obj, f fVar, w wVar) throws Exception {
        wVar.getClass();
        this.f85211V.i(obj, fVar, wVar);
    }

    @Override // p478xd.c
    public final void j(Object obj, f fVar, w wVar) throws Exception {
        wVar.getClass();
        this.f85211V.j(obj, fVar, wVar);
    }
}
