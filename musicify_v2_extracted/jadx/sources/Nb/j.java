package Nb;

import H1.n;
import com.apple.android.music.storeapi.model.responses.subscription.SubscriptionsResponse;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import p020ai.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class j {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(String str, p150gi.c cVar) throws Exception {
        i iVar;
        SubscriptionsResponse.Companion companion;
        if (cVar instanceof i) {
            iVar = (i) cVar;
            int i10 = iVar.f13370c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                iVar.f13370c = i10 - Integer.MIN_VALUE;
            } else {
                iVar = new i(cVar);
            }
        } else {
            iVar = new i(cVar);
        }
        Object obj = iVar.f13369b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = iVar.f13370c;
        if (i11 == 0) {
            r.b(obj);
            SubscriptionsResponse.Companion companion2 = SubscriptionsResponse.INSTANCE;
            tb.c.a aVar2 = new tb.c.a();
            aVar2.f76189a = "getSubscriptionList";
            aVar2.e(Request.Method.GET);
            aVar2.g("subscriptionType", str);
            aVar2.f76194f = true;
            p400tb.b bVarA = aVar2.a();
            iVar.f13368a = companion2;
            iVar.f13370c = 1;
            Object objA = p400tb.c.a(bVarA, iVar);
            if (objA == aVar) {
                return aVar;
            }
            obj = objA;
            companion = companion2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = iVar.f13368a;
            r.b(obj);
        }
        p400tb.f<? extends Response> fVar = (p400tb.f) obj;
        n.i(fVar);
        return companion.toSubscriptionsResponse(fVar);
    }
}
