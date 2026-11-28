package p516zb;

import G4.C1138f;
import H1.n;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import java.io.IOException;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.l;
import p020ai.r;
import p129fi.a;
import p150gi.c;
import p242la.C5335f0;
import p243lb.b;
import p400tb.f;
import p400tb.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class h {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r10v9, types: [byte[], java.io.Serializable] */
    public static final Serializable a(b bVar, String str, byte[] bArr, Map map, c cVar) throws g, IOException {
        g gVar;
        if (cVar instanceof g) {
            gVar = (g) cVar;
            int i10 = gVar.f87324b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f87324b = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(cVar);
            }
        } else {
            gVar = new g(cVar);
        }
        Object objA = gVar.f87323a;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = gVar.f87324b;
        if (i11 == 0) {
            tb.c.a aVarB = C1138f.b(objA);
            aVarB.e(Request.Method.POST);
            aVarB.f(str);
            aVarB.c("X-Guid", C5335f0.z().a().a());
            aVarB.c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
            l.g(bVar, "<this>");
            long jDsid = bVar.a().dsid();
            Long lSignedOutDsid = bVar.a().signedOutDsid();
            long jLongValue = lSignedOutDsid != null ? lSignedOutDsid.longValue() : 0L;
            if (jDsid <= 0) {
                jDsid = jLongValue;
            }
            aVarB.c("X-Secure-Invalidation-Dsid", String.valueOf(jDsid));
            aVarB.d(map);
            aVarB.b(bArr);
            aVarB.f76193e = true;
            aVarB.f76195g = new g(BR.skipTopPadding, null, null, null, 14);
            p400tb.b bVarA = aVarB.a();
            gVar.f87324b = 1;
            objA = p400tb.c.a(bVarA, gVar);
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
        return fVar.f76211b.getBody();
    }
}
