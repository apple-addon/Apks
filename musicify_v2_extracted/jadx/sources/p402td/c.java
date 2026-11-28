package p402td;

import com.fasterxml.jackson.core.f;
import com.fasterxml.jackson.core.k;
import java.io.IOException;
import java.nio.file.Path;
import p264md.a;
import p303od.w;
import p440vd.d;
import p518zd.T;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends T<Path> {
    private static final long serialVersionUID = 1;

    @Override // p303od.l
    public final void f(Object obj, f fVar, w wVar) throws IOException {
        fVar.o0(((Path) obj).toUri().toString());
    }

    @Override // p518zd.T, p303od.l
    public final void g(Object obj, f fVar, w wVar, d dVar) throws IOException {
        Path path = (Path) obj;
        a aVarD = dVar.d(path, k.VALUE_STRING);
        aVarD.f65460b = Path.class;
        a aVarE = dVar.e(fVar, aVarD);
        fVar.o0(path.toUri().toString());
        dVar.f(fVar, aVarE);
    }
}
