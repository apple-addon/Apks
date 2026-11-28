package p182Ib;

import ai.C8541r;
import android.util.Base64;
import bi.C10055G;
import bi.C10056H;
import com.apple.android.music.foothill.impl.C12383e;
import com.apple.android.music.foothill.javanative.ADIInterface;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.storeapi.bplist.C15325a;
import com.apple.android.music.storeapi.bplist.C15327c;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.model.responses.radio.RadioGetTracksResponse;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.logging.Logger;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import lb.C20307b;
import p035Bd.C0354c;
import p152H1.C1878n;
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p883tb.C23313f;

/* JADX INFO: renamed from: Ib.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2354d {
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX INFO: renamed from: a */
    public static final Object m3728a(C20307b c20307b, String str, boolean z10, int i10, boolean z11, boolean z12, boolean z13, String str2, AbstractC18775c abstractC18775c) throws Exception {
        C2353c c2353c;
        String radioBaseUrl;
        RadioGetTracksResponse.Companion companion;
        if (abstractC18775c instanceof C2353c) {
            c2353c = (C2353c) abstractC18775c;
            int i11 = c2353c.f7662c;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c2353c.f7662c = i11 - Integer.MIN_VALUE;
            } else {
                c2353c = new C2353c(abstractC18775c);
            }
        } else {
            c2353c = new C2353c(abstractC18775c);
        }
        Object objM29616a = c2353c.f7661b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c2353c.f7662c;
        if (i12 == 0) {
            C8541r.m11034b(objM29616a);
            LinkedHashMap linkedHashMapM14325t = C10056H.m14325t(new Pair("clean", Boolean.valueOf(!z12)));
            if (z10) {
                linkedHashMapM14325t.put("match", C10055G.m14318o(new Pair("store", C10055G.m14318o(new Pair("id", Integer.valueOf(Integer.parseInt(str)))))));
            } else if (str.length() <= 2 || str.charAt(2) != '.') {
                linkedHashMapM14325t.put(GetTracksResponseConstants.RESPONSE_KEY_STATION_HASH, str);
            } else {
                linkedHashMapM14325t.put(GetTracksResponseConstants.RESPONSE_KEY_STATION_ID, str);
            }
            Pair pair = new Pair("global-version", 0);
            Boolean bool = Boolean.TRUE;
            LinkedHashMap linkedHashMapM14325t2 = C10056H.m14325t(pair, new Pair("include-asset-info", bool), new Pair("include-metadata", bool), new Pair("include-station-dict", bool), new Pair("is-async", Boolean.FALSE), new Pair("reason-type", Integer.valueOf(i10)), new Pair("station-requests", C0354c.m568l(linkedHashMapM14325t)), new Pair("will-continue-playback", Boolean.valueOf(z11)));
            try {
                long jDsid = c20307b.m26791a().dsid();
                if (jDsid > 0) {
                    C12383e c12383e = c20307b.m26796h().f65953b;
                    ADIInterface.f44327a.getClass();
                    linkedHashMapM14325t2.put("kbsyncs", C0354c.m568l(Base64.encodeToString(c12383e.m16352g((int) ADIInterface.f44335i, jDsid), 2)));
                }
            } catch (Exception unused) {
            }
            Map mapM14324s = C10056H.m14324s(new Pair("version", 7), new Pair(GetTracksResponseConstants.RESPONSE_KEY_CONTENT, linkedHashMapM14325t2));
            Logger logger = C15327c.f51934a;
            C15325a c15325a = new C15325a(0);
            c15325a.m19187a(mapM14324s);
            byte[] bArrM19202h = C15327c.m19202h(c15325a);
            C19981l.m26522d(bArrM19202h);
            BagConfig bagConfigLastBagConfig = c20307b.m26792d().lastBagConfig();
            if (bagConfigLastBagConfig == null || (radioBaseUrl = bagConfigLastBagConfig.getRadioBaseUrl()) == null) {
                throw new IllegalStateException("Radio base URL not available in bag config");
            }
            String strConcat = radioBaseUrl.concat("/getTracks");
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            aVar.m29622e(Request.Method.POST);
            aVar.m29623f(strConcat);
            aVar.m29620c("X-Guid", C20236f0.m26744z().m6894a().m16345a());
            aVar.m29620c("Content-Type", AppleHeaderName.ContentTypePlist);
            aVar.m29620c("X-Apple-Private-Listening", String.valueOf(z13));
            aVar.m29619b(bArrM19202h);
            aVar.f77939f = true;
            if (str2 != null && str2.length() > 0) {
                aVar.m29620c("X-Apple-Device-Forwarded", str2);
            }
            companion = RadioGetTracksResponse.INSTANCE;
            C23309b c23309bM29618a = aVar.m29618a();
            c2353c.f7660a = companion;
            c2353c.f7662c = 1;
            objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c2353c);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = c2353c.f7660a;
            C8541r.m11034b(objM29616a);
        }
        C23313f<? extends Response> c23313f = (C23313f) objM29616a;
        C1878n.m3126i(c23313f);
        return companion.toRadioGetTracksResponse(c23313f);
    }
}
