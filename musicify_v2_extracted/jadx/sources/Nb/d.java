package Nb;

import D1.v;
import Gj.C1150b;
import Gj.w;
import com.apple.android.music.foothill.javanative.ADIInterface;
import com.apple.android.music.storeapi.model.Account;
import com.apple.android.music.storeapi.model.responses.subscription.FairplaySubscriptionStatus;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.google.gson.Gson;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.H;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(p150gi.c cVar) throws Exception {
        c cVar2;
        S8.a aVarA;
        FairplaySubscriptionStatus.Companion companion;
        if (cVar instanceof c) {
            cVar2 = (c) cVar;
            int i10 = cVar2.f13362c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar2.f13362c = i10 - Integer.MIN_VALUE;
            } else {
                cVar2 = new c(cVar);
            }
        } else {
            cVar2 = new c(cVar);
        }
        Object obj = cVar2.f13361b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = cVar2.f13362c;
        if (i11 == 0) {
            r.b(obj);
            Account accountActiveAccount = v.e().a().activeAccount();
            if (accountActiveAccount == null) {
                throw new IOException("Cannot retrieve active account");
            }
            long dsid = accountActiveAccount.getDsid();
            FairplaySubscriptionStatus.Companion companion2 = FairplaySubscriptionStatus.INSTANCE;
            tb.c.a aVar2 = new tb.c.a();
            aVar2.f76189a = "getSubscriptionStatus";
            aVar2.e(Request.Method.POST);
            aVar2.c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
            String str = null;
            try {
                com.apple.android.music.foothill.impl.a aVar3 = v.e().h().f64312c;
                ADIInterface.f43113a.getClass();
                aVarA = aVar3.a(ADIInterface.f43118f);
            } catch (Exception unused) {
                aVarA = null;
            }
            Objects.toString(aVarA);
            if (aVarA != null) {
                byte[] bArr = aVarA.f19182a;
                com.apple.android.music.foothill.impl.e eVar = v.e().h().f64311b;
                ADIInterface.f43113a.getClass();
                String strW = w.w(com.apple.android.music.storeapi.bplist.e.b(eVar.j(dsid, bArr, (int) ADIInterface.f43114b)));
                if (strW.length() != 0) {
                    str = strW;
                }
            }
            Pair pair = new Pair("guid", C5335f0.z().a().a());
            if (str == null) {
                str = "";
            }
            LinkedHashMap linkedHashMapT = H.t(pair, new Pair("sbsync", str), new Pair("isRequestingSlot", Boolean.TRUE));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMapT.entrySet()) {
                Object value = entry.getValue();
                if (!(value instanceof String) || ((CharSequence) value).length() > 0) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            String json = new Gson().toJson(linkedHashMap);
            l.d(json);
            byte[] bytes = json.getBytes(C1150b.f5517b);
            l.f(bytes, "getBytes(...)");
            aVar2.b(bytes);
            Request.Builder builder = aVar2.f76198j;
            builder.setConnectTimeout(4000);
            builder.setReadTimeout(4000);
            p400tb.b bVarA = aVar2.a();
            cVar2.f13360a = companion2;
            cVar2.f13362c = 1;
            Object objA = p400tb.c.a(bVarA, cVar2);
            if (objA == aVar) {
                return aVar;
            }
            companion = companion2;
            obj = objA;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = cVar2.f13360a;
            r.b(obj);
        }
        return companion.toFairplaySubscriptionStatus((p400tb.f) obj);
    }
}
