package p498yd;

import com.fasterxml.jackson.core.f;
import java.io.IOException;
import p303od.c;
import p303od.i;
import p303od.l;
import p303od.w;
import p440vd.d;
import p478xd.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p extends l<Object> implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f85253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l<Object> f85254b;

    public p(d dVar, l<?> lVar) {
        this.f85253a = dVar;
        this.f85254b = lVar;
    }

    @Override // p478xd.h
    public final l<?> a(w wVar, c cVar) throws i {
        l<?> lVar = this.f85254b;
        l<?> lVarR = lVar instanceof h ? wVar.r(lVar, cVar) : lVar;
        return lVarR == lVar ? this : new p(this.f85253a, lVarR);
    }

    @Override // p303od.l
    public final Class<Object> c() {
        return Object.class;
    }

    @Override // p303od.l
    public final void f(Object obj, f fVar, w wVar) throws IOException {
        this.f85254b.g(obj, fVar, wVar, this.f85253a);
    }

    @Override // p303od.l
    public final void g(Object obj, f fVar, w wVar, d dVar) throws IOException {
        this.f85254b.g(obj, fVar, wVar, dVar);
    }
}
