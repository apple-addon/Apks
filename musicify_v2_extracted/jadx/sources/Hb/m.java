package Hb;

import Gj.C1150b;
import android.net.Uri;
import com.apple.android.music.storeapi.model.Bag;
import com.apple.android.music.storeapi.model.responses.p000private.FpdiSetupStatus;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.gson.Gson;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class m {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(byte[] bArr, p150gi.c cVar) throws Exception {
        l lVar;
        FpdiSetupStatus.Companion companion;
        if (cVar instanceof l) {
            lVar = (l) cVar;
            int i10 = lVar.f6205c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lVar.f6205c = i10 - Integer.MIN_VALUE;
            } else {
                lVar = new l(cVar);
            }
        } else {
            lVar = new l(cVar);
        }
        Object objB = lVar.f6204b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = lVar.f6205c;
        if (i11 == 0) {
            p020ai.r.b(objB);
            p243lb.b bVarE = D1.v.e();
            lVar.f6203a = bArr;
            lVar.f6205c = 1;
            objB = p243lb.b.b(bVarE, null, lVar, 3);
            if (objB != aVar) {
            }
            return aVar;
        }
        if (i11 == 1) {
            bArr = (byte[]) lVar.f6203a;
            p020ai.r.b(objB);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = (FpdiSetupStatus.Companion) lVar.f6203a;
            p020ai.r.b(objB);
        }
        Response response = (Response) objB;
        H1.n.h(response);
        return companion.toFpdiSetupStatus(response);
        String strUrlFromKey = ((Bag) objB).urlFromKey("fpdi-setup");
        if (strUrlFromKey == null) {
            strUrlFromKey = "https://fpinit.itunes.apple.com/v1/fpdi/setup";
        }
        FpdiSetupStatus.Companion companion2 = FpdiSetupStatus.INSTANCE;
        Request.Builder builderAddHeader = new Request.Builder().setMethod(Request.Method.POST).setUri(Uri.parse(strUrlFromKey)).addHeader("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
        String json = new Gson().toJson(F9.d.a("data", Gj.w.w(com.apple.android.music.storeapi.bplist.e.b(bArr))));
        kotlin.jvm.internal.l.f(json, "toJson(...)");
        byte[] bytes = json.getBytes(C1150b.f5517b);
        kotlin.jvm.internal.l.f(bytes, "getBytes(...)");
        Request requestBuild = builderAddHeader.setBody(bytes).build();
        lVar.f6203a = companion2;
        lVar.f6205c = 2;
        sb.d.b bVar = p382sb.d.f75574a;
        objB = sb.d.a.a().a(requestBuild, lVar);
        if (objB != aVar) {
            companion = companion2;
            Response response2 = (Response) objB;
            H1.n.h(response2);
            return companion.toFpdiSetupStatus(response2);
        }
        return aVar;
    }
}
