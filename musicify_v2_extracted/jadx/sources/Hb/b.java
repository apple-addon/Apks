package Hb;

import Gj.C1150b;
import com.apple.android.music.storeapi.model.responses.AuthenticateStatus;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import p042bi.H;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(String str, String str2, int i10, p150gi.c cVar) throws p400tb.g, IOException {
        a aVar;
        AuthenticateStatus.Companion companion;
        if (cVar instanceof a) {
            aVar = (a) cVar;
            int i11 = aVar.f6193c;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                aVar.f6193c = i11 - Integer.MIN_VALUE;
            } else {
                aVar = new a(cVar);
            }
        } else {
            aVar = new a(cVar);
        }
        Object obj = aVar.f6192b;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i12 = aVar.f6193c;
        if (i12 == 0) {
            p020ai.r.b(obj);
            AuthenticateStatus.Companion companion2 = AuthenticateStatus.INSTANCE;
            tb.c.a aVar3 = new tb.c.a();
            aVar3.e(Request.Method.POST);
            aVar3.f76189a = "authenticateAccount";
            aVar3.c("Content-Type", AppleHeaderName.ContentTypePlist);
            aVar3.c("Accept", "*/*");
            LinkedHashMap linkedHashMapT = H.t(new Pair("attempt", String.valueOf(i10)), new Pair("password", str2), new Pair("appleId", str), new Pair("rmp", "0"), new Pair("createSession", "true"), new Pair("why", "signIn"), new Pair("guid", C5335f0.z().a().a()));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMapT.entrySet()) {
                Object value = entry.getValue();
                String str3 = value instanceof String ? (String) value : null;
                if (str3 != null && str3.length() > 0) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            com.apple.android.music.storeapi.bplist.a aVar4 = new com.apple.android.music.storeapi.bplist.a();
            aVar4.a(linkedHashMap);
            String strA = com.apple.android.music.storeapi.bplist.i.a(aVar4);
            kotlin.jvm.internal.l.f(strA, "serialize(...)");
            byte[] bytes = strA.getBytes(C1150b.f5517b);
            kotlin.jvm.internal.l.f(bytes, "getBytes(...)");
            aVar3.b(bytes);
            aVar3.f76198j.followRedirects(false);
            p400tb.b bVarA = aVar3.a();
            aVar.f6191a = companion2;
            aVar.f6193c = 1;
            Object objA = p400tb.c.a(bVarA, aVar);
            if (objA == aVar2) {
                return aVar2;
            }
            obj = objA;
            companion = companion2;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = aVar.f6191a;
            p020ai.r.b(obj);
        }
        return companion.toAuthenticateStatus((p400tb.f) obj);
    }
}
