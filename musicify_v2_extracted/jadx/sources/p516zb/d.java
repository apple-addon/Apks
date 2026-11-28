package p516zb;

import G4.C1138f;
import H1.n;
import com.apple.android.music.storeapi.modelprivate.Request;
import java.io.IOException;
import java.io.Serializable;
import p020ai.r;
import p129fi.a;
import p150gi.c;
import p242la.C5335f0;
import p400tb.b;
import p400tb.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r4v6, types: [byte[], java.io.Serializable] */
    public static final Serializable a(String str, c cVar) throws IOException {
        c cVar2;
        if (cVar instanceof c) {
            cVar2 = (c) cVar;
            int i10 = cVar2.f87319b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar2.f87319b = i10 - Integer.MIN_VALUE;
            } else {
                cVar2 = new c(cVar);
            }
        } else {
            cVar2 = new c(cVar);
        }
        Object objA = cVar2.f87318a;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = cVar2.f87319b;
        if (i11 == 0) {
            tb.c.a aVarB = C1138f.b(objA);
            aVarB.e(Request.Method.GET);
            aVarB.f(str);
            aVarB.c("X-Guid", C5335f0.z().a().a());
            b bVarA = aVarB.a();
            cVar2.f87319b = 1;
            objA = p400tb.c.a(bVarA, cVar2);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objA);
        }
        f fVar = (f) objA;
        n.i(fVar);
        ?? body = fVar.f76211b.getBody();
        int length = body.length;
        return body;
    }
}
