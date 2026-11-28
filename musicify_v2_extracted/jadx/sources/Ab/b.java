package Ab;

import Gj.C1150b;
import H1.n;
import com.apple.android.music.storeapi.model.responses.affiliate.ProcessRedirectUrlResponse;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.android.exoplayer2.C;
import java.net.URLEncoder;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.c;
import p400tb.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(String str, String str2, c cVar) throws Exception {
        a aVar;
        ProcessRedirectUrlResponse.Companion companion;
        if (cVar instanceof a) {
            aVar = (a) cVar;
            int i10 = aVar.f418c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f418c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(cVar);
            }
        } else {
            aVar = new a(cVar);
        }
        Object obj = aVar.f417b;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f418c;
        if (i11 == 0) {
            r.b(obj);
            ProcessRedirectUrlResponse.Companion companion2 = ProcessRedirectUrlResponse.INSTANCE;
            tb.c.a aVar3 = new tb.c.a();
            aVar3.f(str);
            aVar3.e(Request.Method.POST);
            byte[] bytes = A.b.e("url=", URLEncoder.encode(str2, C.UTF8_NAME)).getBytes(C1150b.f5517b);
            l.f(bytes, "getBytes(...)");
            aVar3.b(bytes);
            aVar3.c("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8");
            aVar3.g("ignoreMarketing", "true");
            aVar3.f76194f = true;
            p400tb.b bVarA = aVar3.a();
            aVar.f416a = companion2;
            aVar.f418c = 1;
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
            companion = aVar.f416a;
            r.b(obj);
        }
        f<? extends Response> fVar = (f) obj;
        n.i(fVar);
        return companion.toProcessRedirectUrlResponse(fVar);
    }
}
