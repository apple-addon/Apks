package Hb;

import Gj.A;
import Gj.C1150b;
import com.apple.android.music.storeapi.model.responses.PurchaseStatus;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.android.exoplayer2.C;
import java.io.IOException;
import java.net.URLDecoder;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import p042bi.H;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class v {
    public static final byte[] a(String buyParams) {
        kotlin.jvm.internal.l.g(buyParams, "buyParams");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = A.a0(buyParams, new String[]{"&"}, 6).iterator();
        while (it.hasNext()) {
            List listA0 = A.a0((String) it.next(), new String[]{"="}, 2);
            if (listA0.size() == 2) {
                linkedHashMap.put(URLDecoder.decode((String) listA0.get(0), C.UTF8_NAME), URLDecoder.decode((String) listA0.get(1), C.UTF8_NAME));
            }
        }
        linkedHashMap.put("guid", C5335f0.z().a().a());
        com.apple.android.music.storeapi.bplist.a aVar = new com.apple.android.music.storeapi.bplist.a();
        aVar.a(linkedHashMap);
        String strA = com.apple.android.music.storeapi.bplist.i.a(aVar);
        kotlin.jvm.internal.l.f(strA, "serialize(...)");
        byte[] bytes = strA.getBytes(C1150b.f5517b);
        kotlin.jvm.internal.l.f(bytes, "getBytes(...)");
        return bytes;
    }

    public static final Object b(long j10, Qb.b bVar) throws p400tb.g {
        LinkedHashMap linkedHashMapT = H.t(new Pair("cancelSubscription", "true"), new Pair("subscriptionId", String.valueOf(j10)), new Pair("salableAdamId", "000000000"), new Pair("guid", C5335f0.z().a().a()));
        com.apple.android.music.storeapi.bplist.a aVar = new com.apple.android.music.storeapi.bplist.a();
        aVar.a(linkedHashMapT);
        String strA = com.apple.android.music.storeapi.bplist.i.a(aVar);
        kotlin.jvm.internal.l.f(strA, "serialize(...)");
        byte[] bytes = strA.getBytes(C1150b.f5517b);
        kotlin.jvm.internal.l.f(bytes, "getBytes(...)");
        return c(bytes, bVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c(byte[] bArr, p150gi.c cVar) throws IOException {
        u uVar;
        PurchaseStatus.Companion companion;
        if (cVar instanceof u) {
            uVar = (u) cVar;
            int i10 = uVar.f6215c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                uVar.f6215c = i10 - Integer.MIN_VALUE;
            } else {
                uVar = new u(cVar);
            }
        } else {
            uVar = new u(cVar);
        }
        Object obj = uVar.f6214b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = uVar.f6215c;
        if (i11 == 0) {
            p020ai.r.b(obj);
            PurchaseStatus.Companion companion2 = PurchaseStatus.INSTANCE;
            tb.c.a aVar2 = new tb.c.a();
            aVar2.e(Request.Method.POST);
            aVar2.f76189a = "buyProduct";
            aVar2.c("Content-Type", AppleHeaderName.ContentTypePlist);
            aVar2.b(bArr);
            p400tb.b bVarA = aVar2.a();
            uVar.f6213a = companion2;
            uVar.f6215c = 1;
            Object objA = p400tb.c.a(bVarA, uVar);
            if (objA == aVar) {
                return aVar;
            }
            obj = objA;
            companion = companion2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = uVar.f6213a;
            p020ai.r.b(obj);
        }
        p400tb.f<? extends Response> fVar = (p400tb.f) obj;
        H1.n.i(fVar);
        return companion.toPurchaseStatus(fVar);
    }
}
