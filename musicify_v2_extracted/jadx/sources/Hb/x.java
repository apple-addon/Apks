package Hb;

import G4.C1135c;
import Gj.C1150b;
import com.apple.android.music.foothill.javanative.ADIInterface;
import com.apple.android.music.storeapi.model.responses.SignOutStatus;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.gson.Gson;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import p042bi.H;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class x {
    /* JADX WARN: Code duplicated, block: B:22:0x008f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(long j10, p150gi.c cVar) throws p400tb.g, IOException {
        w wVar;
        S8.a aVarA;
        String strW;
        SignOutStatus.Companion companion;
        if (cVar instanceof w) {
            wVar = (w) cVar;
            int i10 = wVar.f6218c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                wVar.f6218c = i10 - Integer.MIN_VALUE;
            } else {
                wVar = new w(cVar);
            }
        } else {
            wVar = new w(cVar);
        }
        Object obj = wVar.f6217b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = wVar.f6218c;
        if (i11 == 0) {
            p020ai.r.b(obj);
            SignOutStatus.Companion companion2 = SignOutStatus.INSTANCE;
            tb.c.a aVar2 = new tb.c.a();
            aVar2.e(Request.Method.POST);
            aVar2.f76189a = "logout";
            aVar2.c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
            try {
                com.apple.android.music.foothill.impl.a aVar3 = D1.v.e().h().f64312c;
                ADIInterface.f43113a.getClass();
                aVarA = aVar3.a(ADIInterface.f43118f);
            } catch (Exception unused) {
                aVarA = null;
            }
            Objects.toString(aVarA);
            if (aVarA != null) {
                byte[] bArr = aVarA.f19182a;
                com.apple.android.music.foothill.impl.e eVar = D1.v.e().h().f64311b;
                ADIInterface.f43113a.getClass();
                strW = Gj.w.w(com.apple.android.music.storeapi.bplist.e.b(eVar.j(j10, bArr, (int) ADIInterface.f43120h)));
                if (strW.length() == 0) {
                    strW = null;
                }
            } else {
                strW = null;
            }
            Pair pair = new Pair("guid", C5335f0.z().a().a());
            if (strW == null) {
                strW = "";
            }
            LinkedHashMap linkedHashMapT = H.t(pair, new Pair("sbsync", strW));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMapT.entrySet()) {
                Object value = entry.getValue();
                String str = value instanceof String ? (String) value : null;
                if (str != null && str.length() > 0) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            String json = new Gson().toJson(linkedHashMap);
            kotlin.jvm.internal.l.d(json);
            p400tb.b bVarD = C1135c.d(json, C1150b.f5517b, "getBytes(...)", aVar2);
            wVar.f6216a = companion2;
            wVar.f6218c = 1;
            Object objA = p400tb.c.a(bVarD, wVar);
            if (objA == aVar) {
                return aVar;
            }
            obj = objA;
            companion = companion2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = wVar.f6216a;
            p020ai.r.b(obj);
        }
        p400tb.f<? extends Response> fVar = (p400tb.f) obj;
        H1.n.i(fVar);
        return companion.toSignOutStatus(fVar);
    }
}
