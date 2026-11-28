package p518zd;

import com.fasterxml.jackson.core.f;
import com.fasterxml.jackson.core.k;
import java.io.IOException;
import p303od.w;
import p323pd.a;
import p440vd.d;

/* JADX INFO: renamed from: zd.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@a
public final class C7065f extends U<byte[]> {
    private static final long serialVersionUID = 1;

    @Override // p303od.l
    public final boolean d(Object obj, w wVar) {
        return ((byte[]) obj).length == 0;
    }

    @Override // p303od.l
    public final void f(Object obj, f fVar, w wVar) throws IOException {
        byte[] bArr = (byte[]) obj;
        fVar.j(wVar.f67407a.f74283b.f74274f, bArr, 0, bArr.length);
    }

    @Override // p303od.l
    public final void g(Object obj, f fVar, w wVar, d dVar) throws IOException {
        byte[] bArr = (byte[]) obj;
        p264md.a aVarE = dVar.e(fVar, dVar.d(bArr, k.VALUE_EMBEDDED_OBJECT));
        fVar.j(wVar.f67407a.f74283b.f74274f, bArr, 0, bArr.length);
        dVar.f(fVar, aVarE);
    }
}
