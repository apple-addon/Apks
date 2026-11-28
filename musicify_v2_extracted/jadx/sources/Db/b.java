package Db;

import Gj.C1150b;
import H1.n;
import com.apple.android.music.storeapi.model.responses.commerce.RedeemCodeResponse;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.c;
import p242la.C5335f0;
import p400tb.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(String str, c cVar) throws Exception {
        a aVar;
        byte[] bytes;
        RedeemCodeResponse.Companion companion;
        if (cVar instanceof a) {
            aVar = (a) cVar;
            int i10 = aVar.f2849c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f2849c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(cVar);
            }
        } else {
            aVar = new a(cVar);
        }
        Object obj = aVar.f2848b;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f2849c;
        if (i11 == 0) {
            r.b(obj);
            RedeemCodeResponse.Companion companion2 = RedeemCodeResponse.INSTANCE;
            tb.c.a aVar3 = new tb.c.a();
            aVar3.f76189a = "redeemCodeSrv";
            aVar3.e(str.length() == 0 ? Request.Method.GET : Request.Method.POST);
            aVar3.g("guid", C5335f0.z().a().a());
            if (str.length() == 0) {
                bytes = new byte[0];
            } else {
                bytes = str.getBytes(C1150b.f5517b);
                l.f(bytes, "getBytes(...)");
            }
            aVar3.b(bytes);
            aVar3.c("Content-Type", "application/json; charset=UTF-8");
            aVar3.f76194f = true;
            p400tb.b bVarA = aVar3.a();
            aVar.f2847a = companion2;
            aVar.f2849c = 1;
            Object objA = p400tb.c.a(bVarA, aVar);
            if (objA == aVar2) {
                return aVar2;
            }
            obj = objA;
            companion = companion2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = aVar.f2847a;
            r.b(obj);
        }
        f<? extends Response> fVar = (f) obj;
        n.i(fVar);
        return companion.toRedeemCodeResponse(fVar);
    }
}
