package p303od;

import Ad.n;
import J3.C1344j;
import com.fasterxml.jackson.core.f;
import java.io.IOException;
import p440vd.d;
import p498yd.s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class l<T> {

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends l<Object> {
    }

    public Class<T> c() {
        return null;
    }

    public boolean d(Object obj, w wVar) {
        return false;
    }

    public boolean e() {
        return this instanceof s;
    }

    public abstract void f(T t9, f fVar, w wVar) throws IOException;

    public void g(T t9, f fVar, w wVar, d dVar) throws IOException {
        Class clsC = c();
        if (clsC == null) {
            clsC = t9.getClass();
        }
        String strE = C1344j.e("Type id handling not implemented for type ", clsC.getName(), " (by serializer of type ", getClass().getName(), ")");
        wVar.o().b(null, clsC, n.f464d);
        wVar.u(strE);
        throw null;
    }

    public boolean i() {
        return false;
    }

    public l<T> h(Bd.n nVar) {
        return this;
    }
}
