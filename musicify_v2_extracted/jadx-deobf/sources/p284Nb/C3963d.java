package p284Nb;

import ai.C8541r;
import bi.C10056H;
import com.apple.android.music.foothill.impl.C12379a;
import com.apple.android.music.foothill.impl.C12383e;
import com.apple.android.music.foothill.javanative.ADIInterface;
import com.apple.android.music.storeapi.bplist.C15329e;
import com.apple.android.music.storeapi.model.Account;
import com.apple.android.music.storeapi.model.responses.subscription.FairplaySubscriptionStatus;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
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
import p149Gj.C1711b;
import p149Gj.C1732w;
import p386S8.C5752a;
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p883tb.C23313f;

/* JADX INFO: renamed from: Nb.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3963d {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m6055a(AbstractC18775c abstractC18775c) throws Exception {
        C3962c c3962c;
        C5752a c5752aM16337a;
        FairplaySubscriptionStatus.Companion companion;
        if (abstractC18775c instanceof C3962c) {
            c3962c = (C3962c) abstractC18775c;
            int i10 = c3962c.f13532c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3962c.f13532c = i10 - Integer.MIN_VALUE;
            } else {
                c3962c = new C3962c(abstractC18775c);
            }
        } else {
            c3962c = new C3962c(abstractC18775c);
        }
        Object obj = c3962c.f13531b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c3962c.f13532c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            Account accountActiveAccount = C0767v.m1394e().m26791a().activeAccount();
            if (accountActiveAccount == null) {
                throw new IOException("Cannot retrieve active account");
            }
            long dsid = accountActiveAccount.getDsid();
            FairplaySubscriptionStatus.Companion companion2 = FairplaySubscriptionStatus.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            aVar.f77934a = "getSubscriptionStatus";
            aVar.m29622e(Request.Method.POST);
            aVar.m29620c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
            String str = null;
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
                String strM2978w = C1732w.m2978w(C15329e.m19205b(c12383e.m16355j(dsid, bArr, (int) ADIInterface.f44328b)));
                if (strM2978w.length() != 0) {
                    str = strM2978w;
                }
            }
            Pair pair = new Pair("guid", C20236f0.m26744z().m6894a().m16345a());
            if (str == null) {
                str = "";
            }
            LinkedHashMap linkedHashMapM14325t = C10056H.m14325t(pair, new Pair("sbsync", str), new Pair("isRequestingSlot", Boolean.TRUE));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMapM14325t.entrySet()) {
                Object value = entry.getValue();
                if (!(value instanceof String) || ((CharSequence) value).length() > 0) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            String json = new Gson().toJson(linkedHashMap);
            C19981l.m26522d(json);
            byte[] bytes = json.getBytes(C1711b.f5563b);
            C19981l.m26524f(bytes, "getBytes(...)");
            aVar.m29619b(bytes);
            Request.Builder builder = aVar.f77943j;
            builder.setConnectTimeout(4000);
            builder.setReadTimeout(4000);
            C23309b c23309bM29618a = aVar.m29618a();
            c3962c.f13530a = companion2;
            c3962c.f13532c = 1;
            Object objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c3962c);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
            companion = companion2;
            obj = objM29616a;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = c3962c.f13530a;
            C8541r.m11034b(obj);
        }
        return companion.toFairplaySubscriptionStatus((C23313f) obj);
    }
}
