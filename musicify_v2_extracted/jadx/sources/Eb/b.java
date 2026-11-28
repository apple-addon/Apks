package Eb;

import G4.C1138f;
import H1.n;
import com.apple.android.music.storeapi.model.responses.connect.FollowsResponse;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import p020ai.r;
import p150gi.c;
import p400tb.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(String str, String str2, String str3, c cVar) throws Exception {
        a aVar;
        FollowsResponse.Companion companion;
        if (cVar instanceof a) {
            aVar = (a) cVar;
            int i10 = aVar.f3358c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f3358c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(cVar);
            }
        } else {
            aVar = new a(cVar);
        }
        Object objA = aVar.f3357b;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f3358c;
        if (i11 == 0) {
            tb.c.a aVarB = C1138f.b(objA);
            aVarB.f76189a = "musicConnect/follows";
            aVarB.e(Request.Method.GET);
            aVarB.g("user", str);
            aVarB.g("limit", str2);
            aVarB.f76194f = true;
            if (str3 != null) {
                aVarB.g("offsetId", str3);
            }
            companion = FollowsResponse.INSTANCE;
            p400tb.b bVarA = aVarB.a();
            aVar.f3356a = companion;
            aVar.f3358c = 1;
            objA = p400tb.c.a(bVarA, aVar);
            if (objA == aVar2) {
                return aVar2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = aVar.f3356a;
            r.b(objA);
        }
        f<? extends Response> fVar = (f) objA;
        n.i(fVar);
        return companion.toFollowsResponse(fVar);
    }
}
