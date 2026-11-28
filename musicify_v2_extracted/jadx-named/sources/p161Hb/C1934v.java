package p161Hb;

import ai.C8541r;
import bi.C10056H;
import com.apple.android.music.storeapi.bplist.C15325a;
import com.apple.android.music.storeapi.bplist.C15333i;
import com.apple.android.music.storeapi.model.responses.PurchaseStatus;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.IOException;
import java.net.URLDecoder;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p149Gj.C1708A;
import p149Gj.C1711b;
import p152H1.C1878n;
import p347Qb.C4778b;
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p883tb.C23313f;
import p883tb.C23314g;

/* JADX INFO: renamed from: Hb.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1934v {
    /* JADX INFO: renamed from: a */
    public static final byte[] m3223a(String buyParams) {
        C19981l.m26525g(buyParams, "buyParams");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = C1708A.m2870a0(buyParams, new String[]{"&"}, 6).iterator();
        while (it.hasNext()) {
            List listM2870a0 = C1708A.m2870a0((String) it.next(), new String[]{"="}, 2);
            if (listM2870a0.size() == 2) {
                linkedHashMap.put(URLDecoder.decode((String) listM2870a0.get(0), C16311C.UTF8_NAME), URLDecoder.decode((String) listM2870a0.get(1), C16311C.UTF8_NAME));
            }
        }
        linkedHashMap.put("guid", C20236f0.m26744z().m6894a().m16345a());
        C15325a c15325a = new C15325a();
        c15325a.m19187a(linkedHashMap);
        String strM19208a = C15333i.m19208a(c15325a);
        C19981l.m26524f(strM19208a, "serialize(...)");
        byte[] bytes = strM19208a.getBytes(C1711b.f5563b);
        C19981l.m26524f(bytes, "getBytes(...)");
        return bytes;
    }

    /* JADX INFO: renamed from: b */
    public static final Object m3224b(long j10, C4778b c4778b) throws C23314g {
        LinkedHashMap linkedHashMapM14325t = C10056H.m14325t(new Pair("cancelSubscription", "true"), new Pair("subscriptionId", String.valueOf(j10)), new Pair("salableAdamId", "000000000"), new Pair("guid", C20236f0.m26744z().m6894a().m16345a()));
        C15325a c15325a = new C15325a();
        c15325a.m19187a(linkedHashMapM14325t);
        String strM19208a = C15333i.m19208a(c15325a);
        C19981l.m26524f(strM19208a, "serialize(...)");
        byte[] bytes = strM19208a.getBytes(C1711b.f5563b);
        C19981l.m26524f(bytes, "getBytes(...)");
        return m3225c(bytes, c4778b);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public static final Object m3225c(byte[] bArr, AbstractC18775c abstractC18775c) throws IOException {
        C1933u c1933u;
        PurchaseStatus.Companion companion;
        if (abstractC18775c instanceof C1933u) {
            c1933u = (C1933u) abstractC18775c;
            int i10 = c1933u.f6269c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1933u.f6269c = i10 - Integer.MIN_VALUE;
            } else {
                c1933u = new C1933u(abstractC18775c);
            }
        } else {
            c1933u = new C1933u(abstractC18775c);
        }
        Object obj = c1933u.f6268b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1933u.f6269c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            PurchaseStatus.Companion companion2 = PurchaseStatus.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            aVar.m29622e(Request.Method.POST);
            aVar.f77934a = "buyProduct";
            aVar.m29620c("Content-Type", AppleHeaderName.ContentTypePlist);
            aVar.m29619b(bArr);
            C23309b c23309bM29618a = aVar.m29618a();
            c1933u.f6267a = companion2;
            c1933u.f6269c = 1;
            Object objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c1933u);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
            obj = objM29616a;
            companion = companion2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = c1933u.f6267a;
            C8541r.m11034b(obj);
        }
        C23313f<? extends Response> c23313f = (C23313f) obj;
        C1878n.m3126i(c23313f);
        return companion.toPurchaseStatus(c23313f);
    }
}
