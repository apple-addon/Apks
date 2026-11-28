package Nb;

import G4.C1138f;
import H1.n;
import com.apple.android.music.storeapi.modelprivate.Request;
import p020ai.r;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class h {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(p150gi.c cVar) throws Exception {
        g gVar;
        if (cVar instanceof g) {
            gVar = (g) cVar;
            int i10 = gVar.f13367b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f13367b = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(cVar);
            }
        } else {
            gVar = new g(cVar);
        }
        Object objA = gVar.f13366a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = gVar.f13367b;
        if (i11 == 0) {
            tb.c.a aVarB = C1138f.b(objA);
            aVarB.f76189a = "getSubscriptionOffersSrv";
            aVarB.e(Request.Method.GET);
            aVarB.g("guid", C5335f0.z().a().a());
            p400tb.b bVarA = aVarB.a();
            gVar.f13367b = 1;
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
        p400tb.f fVar = (p400tb.f) objA;
        n.i(fVar);
        return fVar.f76211b;
    }
}
