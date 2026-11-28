package p161Hb;

import ai.C8541r;
import android.net.Uri;
import com.apple.android.music.storeapi.bplist.C15329e;
import com.apple.android.music.storeapi.model.Bag;
import com.apple.android.music.storeapi.model.responses.p1004private.FpdiInitStatus;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.gson.Gson;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import kotlin.jvm.internal.C19981l;
import lb.C20307b;
import p067D1.C0767v;
import p118F9.C1358d;
import p149Gj.C1711b;
import p149Gj.C1732w;
import p152H1.C1878n;
import sb.C23150d;

/* JADX INFO: renamed from: Hb.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1923k {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m3219a(byte[] bArr, AbstractC18775c abstractC18775c) throws Exception {
        C1922j c1922j;
        FpdiInitStatus.Companion companion;
        if (abstractC18775c instanceof C1922j) {
            c1922j = (C1922j) abstractC18775c;
            int i10 = c1922j.f6256c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1922j.f6256c = i10 - Integer.MIN_VALUE;
            } else {
                c1922j = new C1922j(abstractC18775c);
            }
        } else {
            c1922j = new C1922j(abstractC18775c);
        }
        Object objM26789b = c1922j.f6255b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1922j.f6256c;
        if (i11 == 0) {
            C8541r.m11034b(objM26789b);
            C20307b c20307bM1394e = C0767v.m1394e();
            c1922j.f6254a = bArr;
            c1922j.f6256c = 1;
            objM26789b = C20307b.m26789b(c20307bM1394e, null, c1922j, 3);
            if (objM26789b != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            bArr = (byte[]) c1922j.f6254a;
            C8541r.m11034b(objM26789b);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = (FpdiInitStatus.Companion) c1922j.f6254a;
            C8541r.m11034b(objM26789b);
        }
        Response response = (Response) objM26789b;
        C1878n.m3125h(response);
        return companion.toFpdiInitStatus(response);
        String strUrlFromKey = ((Bag) objM26789b).urlFromKey("fpdi-init");
        if (strUrlFromKey == null) {
            strUrlFromKey = "https://fpinit.itunes.apple.com/v1/fpdi/init";
        }
        FpdiInitStatus.Companion companion2 = FpdiInitStatus.INSTANCE;
        Request.Builder builderAddHeader = new Request.Builder().setMethod(Request.Method.POST).setUri(Uri.parse(strUrlFromKey)).addHeader("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
        String json = new Gson().toJson(C1358d.m2285a("data", C1732w.m2978w(C15329e.m19205b(bArr))));
        C19981l.m26524f(json, "toJson(...)");
        byte[] bytes = json.getBytes(C1711b.f5563b);
        C19981l.m26524f(bytes, "getBytes(...)");
        Request requestBuild = builderAddHeader.setBody(bytes).build();
        c1922j.f6254a = companion2;
        c1922j.f6256c = 2;
        C23150d.b bVar = C23150d.f77308a;
        objM26789b = C23150d.a.m29470a().mo29469a(requestBuild, c1922j);
        if (objM26789b != enumC18475a) {
            companion = companion2;
            Response response2 = (Response) objM26789b;
            C1878n.m3125h(response2);
            return companion.toFpdiInitStatus(response2);
        }
        return enumC18475a;
    }
}
