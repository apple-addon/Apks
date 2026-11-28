package p518zd;

import com.fasterxml.jackson.core.f;
import java.io.IOException;
import p146ge.A;
import p303od.c;
import p303od.g;
import p303od.i;
import p303od.w;
import p440vd.d;
import p478xd.h;
import p478xd.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M extends U<Object> implements h, l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bd.h<Object, ?> f87380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f87381d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p303od.l<Object> f87382e;

    public M(Bd.h<Object, ?> hVar, g gVar, p303od.l<?> lVar) {
        super(gVar);
        this.f87380c = hVar;
        this.f87381d = gVar;
        this.f87382e = lVar;
    }

    public static p303od.l o(Object obj, w wVar) throws i {
        Class cls = obj.getClass();
        p303od.l<Object> lVarA = wVar.f67414h.a(cls);
        if (lVarA != null) {
            return lVarA;
        }
        A a10 = wVar.f67409c;
        p303od.l lVarA2 = a10.a(cls);
        if (lVarA2 != null) {
            return lVarA2;
        }
        p303od.l lVarB = a10.b(wVar.f67407a.b(cls));
        return (lVarB == null && (lVarB = wVar.d(cls)) == null) ? wVar.p(cls) : lVarB;
    }

    @Override // p478xd.h
    public final p303od.l<?> a(w wVar, c cVar) throws i {
        p303od.l lVarR;
        g gVarA;
        Bd.h<Object, ?> hVar = this.f87380c;
        p303od.l lVar = this.f87382e;
        g gVar = this.f87381d;
        if (lVar == null) {
            if (gVar == null) {
                wVar.o();
                gVarA = hVar.a();
            } else {
                gVarA = gVar;
            }
            if (gVarA.y1()) {
                lVarR = lVar;
            } else {
                lVarR = wVar.f67414h.b(gVarA);
                if (lVarR == null && (lVarR = wVar.f67409c.b(gVarA)) == null && (lVarR = wVar.e(gVarA)) == null) {
                    lVarR = wVar.p(gVarA.f67370b);
                }
            }
        } else {
            lVarR = lVar;
            gVarA = gVar;
        }
        if (lVarR instanceof h) {
            lVarR = wVar.r(lVarR, cVar);
        }
        if (lVarR == lVar && gVarA == gVar) {
            return this;
        }
        Bd.g.r(M.class, this, "withDelegate");
        return new M(hVar, gVarA, lVarR);
    }

    @Override // p478xd.l
    public final void b(w wVar) throws i {
        Object obj = this.f87382e;
        if (obj == null || !(obj instanceof l)) {
            return;
        }
        ((l) obj).b(wVar);
    }

    @Override // p303od.l
    public final boolean d(Object obj, w wVar) {
        Object objB = this.f87380c.b();
        if (objB == null) {
            return true;
        }
        p303od.l<Object> lVar = this.f87382e;
        if (lVar == null) {
            return false;
        }
        return lVar.d(objB, wVar);
    }

    @Override // p303od.l
    public final void f(Object obj, f fVar, w wVar) throws IOException {
        Object objB = this.f87380c.b();
        if (objB == null) {
            wVar.h(fVar);
            return;
        }
        p303od.l<Object> lVarO = this.f87382e;
        if (lVarO == null) {
            lVarO = o(objB, wVar);
        }
        lVarO.f(objB, fVar, wVar);
    }

    @Override // p303od.l
    public final void g(Object obj, f fVar, w wVar, d dVar) throws IOException {
        Object objB = this.f87380c.b();
        p303od.l<Object> lVarO = this.f87382e;
        if (lVarO == null) {
            lVarO = o(obj, wVar);
        }
        lVarO.g(objB, fVar, wVar, dVar);
    }
}
