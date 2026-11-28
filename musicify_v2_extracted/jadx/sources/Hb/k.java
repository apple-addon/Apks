package Hb;

import Gj.C1150b;
import android.net.Uri;
import com.apple.android.music.storeapi.model.Bag;
import com.apple.android.music.storeapi.model.responses.p000private.FpdiInitStatus;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.gson.Gson;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class k {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(byte[] bArr, p150gi.c cVar) throws Exception {
        j jVar;
        FpdiInitStatus.Companion companion;
        if (cVar instanceof j) {
            jVar = (j) cVar;
            int i10 = jVar.f6202c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jVar.f6202c = i10 - Integer.MIN_VALUE;
            } else {
                jVar = new j(cVar);
            }
        } else {
            jVar = new j(cVar);
        }
        Object objB = jVar.f6201b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = jVar.f6202c;
        if (i11 == 0) {
            p020ai.r.b(objB);
            p243lb.b bVarE = D1.v.e();
            jVar.f6200a = bArr;
            jVar.f6202c = 1;
            objB = p243lb.b.b(bVarE, null, jVar, 3);
            if (objB != aVar) {
            }
            return aVar;
        }
        if (i11 == 1) {
            bArr = (byte[]) jVar.f6200a;
            p020ai.r.b(objB);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = (FpdiInitStatus.Companion) jVar.f6200a;
            p020ai.r.b(objB);
        }
        Response response = (Response) objB;
        H1.n.h(response);
        return companion.toFpdiInitStatus(response);
        String strUrlFromKey = ((Bag) objB).urlFromKey("fpdi-init");
        if (strUrlFromKey == null) {
            strUrlFromKey = "https://fpinit.itunes.apple.com/v1/fpdi/init";
        }
        FpdiInitStatus.Companion companion2 = FpdiInitStatus.INSTANCE;
        Request.Builder builderAddHeader = new Request.Builder().setMethod(Request.Method.POST).setUri(Uri.parse(strUrlFromKey)).addHeader("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
        String json = new Gson().toJson(F9.d.a("data", Gj.w.w(com.apple.android.music.storeapi.bplist.e.b(bArr))));
        kotlin.jvm.internal.l.f(json, "toJson(...)");
        byte[] bytes = json.getBytes(C1150b.f5517b);
        kotlin.jvm.internal.l.f(bytes, "getBytes(...)");
        Request requestBuild = builderAddHeader.setBody(bytes).build();
        jVar.f6200a = companion2;
        jVar.f6202c = 2;
        sb.d.b bVar = p382sb.d.f75574a;
        objB = sb.d.a.a().a(requestBuild, jVar);
        if (objB != aVar) {
            companion = companion2;
            Response response2 = (Response) objB;
            H1.n.h(response2);
            return companion.toFpdiInitStatus(response2);
        }
        return aVar;
    }
}
