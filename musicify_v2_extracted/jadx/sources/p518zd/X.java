package p518zd;

import com.fasterxml.jackson.core.f;
import com.fasterxml.jackson.core.k;
import java.io.IOException;
import p303od.w;
import p323pd.a;
import p440vd.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@a
public final class X extends U<Object> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final X f87389c = new X(Object.class);

    @Override // p303od.l
    public final boolean d(Object obj, w wVar) {
        return obj.toString().isEmpty();
    }

    @Override // p303od.l
    public final void f(Object obj, f fVar, w wVar) throws IOException {
        fVar.o0(obj.toString());
    }

    @Override // p303od.l
    public final void g(Object obj, f fVar, w wVar, d dVar) throws IOException {
        p264md.a aVarE = dVar.e(fVar, dVar.d(obj, k.VALUE_STRING));
        f(obj, fVar, wVar);
        dVar.f(fVar, aVarE);
    }
}
