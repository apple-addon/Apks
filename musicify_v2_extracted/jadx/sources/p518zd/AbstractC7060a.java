package p518zd;

import com.fasterxml.jackson.core.f;
import com.fasterxml.jackson.core.k;
import java.io.IOException;
import p164hd.InterfaceC5015i;
import p264md.a;
import p303od.c;
import p303od.i;
import p303od.l;
import p303od.v;
import p303od.w;
import p440vd.d;
import p478xd.g;
import p478xd.h;

/* JADX INFO: renamed from: zd.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7060a<T> extends g<T> implements h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f87391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Boolean f87392d;

    public AbstractC7060a(Class<T> cls) {
        super(cls);
        this.f87391c = null;
        this.f87392d = null;
    }

    public l<?> a(w wVar, c cVar) throws i {
        InterfaceC5015i.d dVarK;
        Boolean boolB;
        return (cVar == null || (dVarK = U.k(wVar, cVar, this.f87388a)) == null || (boolB = dVarK.b(InterfaceC5015i.a.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) == this.f87392d) ? this : q(cVar, boolB);
    }

    @Override // p303od.l
    public final void g(T t9, f fVar, w wVar, d dVar) throws IOException {
        fVar.h(t9);
        a aVarE = dVar.e(fVar, dVar.d(t9, k.START_ARRAY));
        r(t9, fVar, wVar);
        dVar.f(fVar, aVarE);
    }

    public final boolean p(w wVar) {
        Boolean bool = this.f87392d;
        if (bool != null) {
            return bool.booleanValue();
        }
        return wVar.f67407a.j(v.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED);
    }

    public abstract l<?> q(c cVar, Boolean bool);

    public abstract void r(T t9, f fVar, w wVar) throws IOException;

    public AbstractC7060a(AbstractC7060a<?> abstractC7060a, c cVar, Boolean bool) {
        super(0, abstractC7060a.f87388a);
        this.f87391c = cVar;
        this.f87392d = bool;
    }
}
