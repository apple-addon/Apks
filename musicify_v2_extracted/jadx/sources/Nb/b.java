package Nb;

import H1.n;
import com.apple.android.music.storeapi.model.responses.subscription.AccountDataResponse;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import p020ai.r;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(p150gi.c cVar) throws Exception {
        a aVar;
        AccountDataResponse.Companion companion;
        if (cVar instanceof a) {
            aVar = (a) cVar;
            int i10 = aVar.f13359c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f13359c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(cVar);
            }
        } else {
            aVar = new a(cVar);
        }
        Object obj = aVar.f13358b;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f13359c;
        if (i11 == 0) {
            r.b(obj);
            AccountDataResponse.Companion companion2 = AccountDataResponse.INSTANCE;
            tb.c.a aVar3 = new tb.c.a();
            aVar3.f76189a = "accountDataV2GetUrl";
            aVar3.e(Request.Method.GET);
            aVar3.c("X-Guid", C5335f0.z().a().a());
            aVar3.f76194f = true;
            p400tb.b bVarA = aVar3.a();
            aVar.f13357a = companion2;
            aVar.f13359c = 1;
            Object objA = p400tb.c.a(bVarA, aVar);
            if (objA == aVar2) {
                return aVar2;
            }
            companion = companion2;
            obj = objA;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = aVar.f13357a;
            r.b(obj);
        }
        p400tb.f<? extends Response> fVar = (p400tb.f) obj;
        n.i(fVar);
        return companion.toAccountDataResponse(fVar);
    }
}
