package p518zd;

import Ad.n;
import java.util.Collection;
import p164hd.InterfaceC5015i;
import p303od.a;
import p303od.c;
import p303od.i;
import p303od.l;
import p303od.w;
import p422ud.g;
import p478xd.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class K<T extends Collection<?>> extends U<T> implements h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Boolean f87378c;

    public K(Class<?> cls) {
        super(0, cls);
        this.f87378c = null;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001a  */
    @Override // p478xd.h
    public final l<?> a(w wVar, c cVar) throws i {
        l<Object> lVarX;
        Object objC;
        if (cVar != null) {
            a aVarC = wVar.f67407a.c();
            g gVarA = cVar.a();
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
        l<Object> lVarJ = U.j(wVar, cVar, lVarX);
        if (lVarJ == null) {
            lVarJ = wVar.m(String.class, cVar);
        }
        if (Bd.g.m(lVarJ)) {
            return boolB == this.f87378c ? this : o(cVar, boolB);
        }
        return new C7069j(wVar.o().b(null, String.class, n.f464d), true, null, lVarJ);
    }

    @Override // p303od.l
    public final boolean d(Object obj, w wVar) {
        return ((Collection) obj).size() == 0;
    }

    public abstract l<?> o(c cVar, Boolean bool);

    public K(K<?> k10, Boolean bool) {
        super(k10);
        this.f87378c = bool;
    }
}
