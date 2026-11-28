package p161Hb;

import ai.C8541r;
import bi.C10056H;
import com.apple.android.music.foothill.impl.C12379a;
import com.apple.android.music.foothill.impl.C12383e;
import com.apple.android.music.foothill.javanative.ADIInterface;
import com.apple.android.music.storeapi.bplist.C15329e;
import com.apple.android.music.storeapi.model.responses.SignOutStatus;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.gson.Gson;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p067D1.C0767v;
import p134G4.C1521c;
import p149Gj.C1711b;
import p149Gj.C1732w;
import p152H1.C1878n;
import p386S8.C5752a;
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p883tb.C23313f;
import p883tb.C23314g;

/* JADX INFO: renamed from: Hb.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1936x {
    /* JADX WARN: Code duplicated, block: B:22:0x008f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m3226a(long j10, AbstractC18775c abstractC18775c) throws C23314g, IOException {
        C1935w c1935w;
        C5752a c5752aM16337a;
        String strM2978w;
        SignOutStatus.Companion companion;
        if (abstractC18775c instanceof C1935w) {
            c1935w = (C1935w) abstractC18775c;
            int i10 = c1935w.f6272c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1935w.f6272c = i10 - Integer.MIN_VALUE;
            } else {
                c1935w = new C1935w(abstractC18775c);
            }
        } else {
            c1935w = new C1935w(abstractC18775c);
        }
        Object obj = c1935w.f6271b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1935w.f6272c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            SignOutStatus.Companion companion2 = SignOutStatus.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            aVar.m29622e(Request.Method.POST);
            aVar.f77934a = "logout";
            aVar.m29620c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
            try {
                C12379a c12379a = C0767v.m1394e().m26796h().f65954c;
                ADIInterface.f44327a.getClass();
                c5752aM16337a = c12379a.m16337a(ADIInterface.f44332f);
            } catch (Exception unused) {
                c5752aM16337a = null;
            }
            Objects.toString(c5752aM16337a);
            if (c5752aM16337a != null) {
                byte[] bArr = c5752aM16337a.f19429a;
                C12383e c12383e = C0767v.m1394e().m26796h().f65953b;
                ADIInterface.f44327a.getClass();
                strM2978w = C1732w.m2978w(C15329e.m19205b(c12383e.m16355j(j10, bArr, (int) ADIInterface.f44334h)));
                if (strM2978w.length() == 0) {
                    strM2978w = null;
                }
            } else {
                strM2978w = null;
            }
            Pair pair = new Pair("guid", C20236f0.m26744z().m6894a().m16345a());
            if (strM2978w == null) {
                strM2978w = "";
            }
            LinkedHashMap linkedHashMapM14325t = C10056H.m14325t(pair, new Pair("sbsync", strM2978w));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMapM14325t.entrySet()) {
                Object value = entry.getValue();
                String str = value instanceof String ? (String) value : null;
                if (str != null && str.length() > 0) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            String json = new Gson().toJson(linkedHashMap);
            C19981l.m26522d(json);
            C23309b c23309bM2624d = C1521c.m2624d(json, C1711b.f5563b, "getBytes(...)", aVar);
            c1935w.f6270a = companion2;
            c1935w.f6272c = 1;
            Object objM29616a = AbstractC23310c.m29616a(c23309bM2624d, c1935w);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
            obj = objM29616a;
            companion = companion2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = c1935w.f6270a;
            C8541r.m11034b(obj);
        }
        C23313f<? extends Response> c23313f = (C23313f) obj;
        C1878n.m3126i(c23313f);
        return companion.toSignOutStatus(c23313f);
    }
}
