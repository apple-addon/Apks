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
import p400tb.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v6, types: [byte[], java.io.Serializable] */
    public static final Serializable a(String str, c cVar) throws IOException {
        a aVar;
        if (cVar instanceof a) {
            aVar = (a) cVar;
            int i10 = aVar.f87317b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f87317b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(cVar);
            }
        } else {
            aVar = new a(cVar);
        }
        Object objA = aVar.f87316a;
        a aVar2 = a.COROUTINE_SUSPENDED;
        int i11 = aVar.f87317b;
        if (i11 == 0) {
            tb.c.a aVarB = C1138f.b(objA);
            aVarB.e(Request.Method.POST);
            aVarB.f76189a = "cast-auth-url";
            aVarB.c("X-Guid", C5335f0.z().a().a());
            String str2 = "Bearer " + str;
            if (str2 == null) {
                str2 = "todo: we don't have one";
            }
            aVarB.c("Authorization", str2);
            p400tb.b bVarA = aVarB.a();
            aVar.f87317b = 1;
            objA = p400tb.c.a(bVarA, aVar);
            if (objA == aVar2) {
                return aVar2;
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
