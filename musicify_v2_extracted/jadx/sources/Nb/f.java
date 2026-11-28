package Nb;

import H1.n;
import com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetailResponse;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import p020ai.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class f {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(String str, p150gi.c cVar) throws Exception {
        e eVar;
        SubscriptionDetailResponse.Companion companion;
        if (cVar instanceof e) {
            eVar = (e) cVar;
            int i10 = eVar.f13365c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f13365c = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(cVar);
            }
        } else {
            eVar = new e(cVar);
        }
        Object obj = eVar.f13364b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = eVar.f13365c;
        if (i11 == 0) {
            r.b(obj);
            SubscriptionDetailResponse.Companion companion2 = SubscriptionDetailResponse.INSTANCE;
            tb.c.a aVar2 = new tb.c.a();
            aVar2.f76189a = "getSubscriptionDetail";
            aVar2.e(Request.Method.GET);
            aVar2.g("subscriptionId", str);
            aVar2.f76194f = true;
            p400tb.b bVarA = aVar2.a();
            eVar.f13363a = companion2;
            eVar.f13365c = 1;
            Object objA = p400tb.c.a(bVarA, eVar);
            if (objA == aVar) {
                return aVar;
            }
            obj = objA;
            companion = companion2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = eVar.f13363a;
            r.b(obj);
        }
        p400tb.f<? extends Response> fVar = (p400tb.f) obj;
        n.i(fVar);
        return companion.toSubscriptionDetailResponse(fVar);
    }
}
