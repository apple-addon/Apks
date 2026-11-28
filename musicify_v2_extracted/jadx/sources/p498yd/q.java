package p498yd;

import Ad.n;
import F9.j;
import com.fasterxml.jackson.core.f;
import com.fasterxml.jackson.core.k;
import java.io.IOException;
import java.lang.reflect.Type;
import p303od.i;
import p303od.v;
import p303od.w;
import p440vd.d;
import p518zd.U;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q extends U<Object> {
    @Override // p303od.l
    public final boolean d(Object obj, w wVar) {
        return true;
    }

    @Override // p303od.l
    public final void f(Object obj, f fVar, w wVar) throws IOException {
        if (wVar.f67407a.j(v.FAIL_ON_EMPTY_BEANS)) {
            o(obj, wVar);
            throw null;
        }
        fVar.f0();
        fVar.m();
    }

    @Override // p303od.l
    public final void g(Object obj, f fVar, w wVar, d dVar) throws IOException {
        if (wVar.f67407a.j(v.FAIL_ON_EMPTY_BEANS)) {
            o(obj, wVar);
            throw null;
        }
        dVar.f(fVar, dVar.e(fVar, dVar.d(obj, k.START_OBJECT)));
    }

    public final void o(Object obj, w wVar) throws i {
        String strC = j.c("No serializer found for class ", obj.getClass().getName(), " and no properties discovered to create BeanSerializer (to avoid exception, disable SerializationFeature.FAIL_ON_EMPTY_BEANS)");
        Type type = this.f87388a;
        if (type != null) {
            wVar.o().b(null, type, n.f464d);
        }
        wVar.u(strC);
        throw null;
    }
}
