package p518zd;

import com.fasterxml.jackson.core.f;
import com.fasterxml.jackson.core.k;
import java.io.IOException;
import p264md.a;
import p303od.w;
import p440vd.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F<T> extends U<T> {
    @Override // p303od.l
    public final void f(T t9, f fVar, w wVar) throws IOException {
        fVar.d0(t9.toString());
    }

    @Override // p303od.l
    public final void g(T t9, f fVar, w wVar, d dVar) throws IOException {
        a aVarE = dVar.e(fVar, dVar.d(t9, k.VALUE_EMBEDDED_OBJECT));
        f(t9, fVar, wVar);
        dVar.f(fVar, aVarE);
    }
}
