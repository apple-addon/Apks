package Mb;

import com.apple.android.music.storeapi.model.responses.social.ReportConcernResponse;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import p020ai.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(String str, String str2, String str3, String str4, String str5, String str6, p150gi.c cVar) throws Exception {
        a aVar;
        ReportConcernResponse.Companion companion;
        if (cVar instanceof a) {
            aVar = (a) cVar;
            int i10 = aVar.f12375c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f12375c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(cVar);
            }
        } else {
            aVar = new a(cVar);
        }
        Object obj = aVar.f12374b;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f12375c;
        if (i11 == 0) {
            r.b(obj);
            ReportConcernResponse.Companion companion2 = ReportConcernResponse.INSTANCE;
            tb.c.a aVar3 = new tb.c.a();
            aVar3.f(str);
            aVar3.e(Request.Method.POST);
            aVar3.b(new byte[0]);
            aVar3.g("activity", str2);
            aVar3.g("concernItemType", str3);
            aVar3.g("concernItemId", str6);
            p400tb.e.a(aVar3, "concernTypeId", str4);
            p400tb.e.a(aVar3, "commentText", str5);
            aVar3.f76194f = true;
            p400tb.b bVarA = aVar3.a();
            aVar.f12373a = companion2;
            aVar.f12375c = 1;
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
            companion = aVar.f12373a;
            r.b(obj);
        }
        p400tb.f<? extends Response> fVar = (p400tb.f) obj;
        H1.n.i(fVar);
        return companion.toReportConcernResponse(fVar);
    }
}
