package p518zd;

import com.fasterxml.jackson.core.f;
import com.fasterxml.jackson.core.k;
import java.io.IOException;
import java.util.TimeZone;
import p264md.a;
import p303od.w;
import p440vd.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class W extends T<TimeZone> {
    @Override // p303od.l
    public final void f(Object obj, f fVar, w wVar) throws IOException {
        fVar.o0(((TimeZone) obj).getID());
    }

    @Override // p518zd.T, p303od.l
    public final void g(Object obj, f fVar, w wVar, d dVar) throws IOException {
        TimeZone timeZone = (TimeZone) obj;
        a aVarD = dVar.d(timeZone, k.VALUE_STRING);
        aVarD.f65460b = TimeZone.class;
        a aVarE = dVar.e(fVar, aVarD);
        fVar.o0(timeZone.getID());
        dVar.f(fVar, aVarE);
    }
}
