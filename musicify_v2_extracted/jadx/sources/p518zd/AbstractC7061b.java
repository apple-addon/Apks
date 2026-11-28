package p518zd;

import com.fasterxml.jackson.core.f;
import com.fasterxml.jackson.core.k;
import java.io.IOException;
import java.lang.reflect.Modifier;
import p164hd.InterfaceC5015i;
import p303od.a;
import p303od.c;
import p303od.i;
import p303od.l;
import p303od.w;
import p440vd.d;
import p478xd.g;
import p478xd.h;

/* JADX INFO: renamed from: zd.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7061b<T> extends g<T> implements h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p303od.g f87393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f87394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f87395e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Boolean f87396f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f87397g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final l<Object> f87398h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p498yd.l f87399j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC7061b(Class<?> cls, p303od.g gVar, boolean z10, d dVar, l<Object> lVar) {
        super(0, cls);
        boolean z11 = false;
        this.f87393c = gVar;
        if (z10 || (gVar != null && Modifier.isFinal(gVar.f67370b.getModifiers()))) {
            z11 = true;
        }
        this.f87395e = z11;
        this.f87397g = dVar;
        this.f87394d = null;
        this.f87398h = lVar;
        this.f87399j = yd.l.b.f85235a;
        this.f87396f = null;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    @Override // p478xd.h
    public final l<?> a(w wVar, c cVar) throws i {
        l<Object> lVarX;
        p303od.g gVar;
        Object objC;
        d dVar = this.f87397g;
        d dVarA = dVar != null ? dVar.a(cVar) : dVar;
        if (cVar != null) {
            a aVarC = wVar.f67407a.c();
            p422ud.g gVarA = cVar.a();
            if (gVarA == null || (objC = aVarC.c(gVarA)) == null) {
                lVarX = null;
            } else {
                lVarX = wVar.x(gVarA, objC);
            }
        } else {
            lVarX = null;
        }
        InterfaceC5015i.d dVarK = U.k(wVar, cVar, this.f87388a);
        Boolean boolB = dVarK != null ? dVarK.b(InterfaceC5015i.a.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED) : null;
        l<Object> lVar = this.f87398h;
        if (lVarX == null) {
            lVarX = lVar;
        }
        l<Object> lVarJ = U.j(wVar, cVar, lVarX);
        if (lVarJ == null && (gVar = this.f87393c) != null && this.f87395e && !gVar.y1()) {
            lVarJ = wVar.n(gVar, cVar);
        }
        return (lVarJ == lVar && cVar == this.f87394d && dVar == dVarA && this.f87396f == boolB) ? this : r(cVar, dVarA, lVarJ, boolB);
    }

    @Override // p303od.l
    public final void g(T t9, f fVar, w wVar, d dVar) throws IOException {
        fVar.h(t9);
        p264md.a aVarE = dVar.e(fVar, dVar.d(t9, k.START_ARRAY));
        q(t9, fVar, wVar);
        dVar.f(fVar, aVarE);
    }

    public final l<Object> p(p498yd.l lVar, p303od.g gVar, w wVar) throws i {
        yd.l.d dVarA = lVar.a(gVar, wVar, this.f87394d);
        p498yd.l lVar2 = dVarA.f85238b;
        if (lVar != lVar2) {
            this.f87399j = lVar2;
        }
        return dVarA.f85237a;
    }

    public abstract void q(T t9, f fVar, w wVar) throws IOException;

    public abstract AbstractC7061b<T> r(c cVar, d dVar, l<?> lVar, Boolean bool);

    public AbstractC7061b(AbstractC7061b<?> abstractC7061b, c cVar, d dVar, l<?> lVar, Boolean bool) {
        super(0, abstractC7061b.f87388a);
        this.f87393c = abstractC7061b.f87393c;
        this.f87395e = abstractC7061b.f87395e;
        this.f87397g = dVar;
        this.f87394d = cVar;
        this.f87398h = lVar;
        this.f87399j = yd.l.b.f85235a;
        this.f87396f = bool;
    }
}
