package p498yd;

import Bd.n;
import com.fasterxml.jackson.core.f;
import p303od.l;
import p303od.w;
import p478xd.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends c {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final c f85209V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final Class<?>[] f85210W;

    public d(c cVar, Class<?>[] clsArr) {
        super(cVar);
        this.f85209V = cVar;
        this.f85210W = clsArr;
    }

    @Override // p478xd.c
    public final void f(l<Object> lVar) {
        this.f85209V.f(lVar);
    }

    @Override // p478xd.c
    public final void g(l<Object> lVar) {
        this.f85209V.g(lVar);
    }

    @Override // p478xd.c
    public final c h(n nVar) {
        return new d(this.f85209V.h(nVar), this.f85210W);
    }

    @Override // p478xd.c
    public final void i(Object obj, f fVar, w wVar) throws Exception {
        wVar.getClass();
        this.f85209V.i(obj, fVar, wVar);
    }

    @Override // p478xd.c
    public final void j(Object obj, f fVar, w wVar) throws Exception {
        wVar.getClass();
        this.f85209V.j(obj, fVar, wVar);
    }
}
