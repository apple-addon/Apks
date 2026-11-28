package Kb;

import H1.n;
import com.apple.android.music.storeapi.model.responses.search.VoiceSearchResponse;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import java.util.LinkedHashMap;
import p020ai.r;
import p150gi.c;
import p400tb.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(String str, String str2, LinkedHashMap linkedHashMap, c cVar) throws Exception {
        a aVar;
        VoiceSearchResponse.Companion companion;
        if (cVar instanceof a) {
            aVar = (a) cVar;
            int i10 = aVar.f10751c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f10751c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(cVar);
            }
        } else {
            aVar = new a(cVar);
        }
        Object obj = aVar.f10750b;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f10751c;
        if (i11 == 0) {
            r.b(obj);
            VoiceSearchResponse.Companion companion2 = VoiceSearchResponse.INSTANCE;
            tb.c.a aVar3 = new tb.c.a();
            aVar3.f(str);
            aVar3.e(Request.Method.GET);
            aVar3.c("Authorization", "Bearer " + str2);
            aVar3.h(linkedHashMap);
            aVar3.f76194f = true;
            p400tb.b bVarA = aVar3.a();
            aVar.f10749a = companion2;
            aVar.f10751c = 1;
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
            companion = aVar.f10749a;
            r.b(obj);
        }
        f<? extends Response> fVar = (f) obj;
        n.i(fVar);
        return companion.toVoiceSearchResponse(fVar);
    }
}
