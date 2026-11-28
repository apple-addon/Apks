package Ib;

import H1.n;
import android.util.Base64;
import com.apple.android.music.foothill.javanative.ADIInterface;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.model.responses.radio.RadioGetTracksResponse;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.logging.Logger;
import kotlin.Pair;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.G;
import p042bi.H;
import p242la.C5335f0;
import p400tb.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d {
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public static final Object a(p243lb.b bVar, String str, boolean z10, int i10, boolean z11, boolean z12, boolean z13, String str2, p150gi.c cVar) throws Exception {
        c cVar2;
        String radioBaseUrl;
        RadioGetTracksResponse.Companion companion;
        if (cVar instanceof c) {
            cVar2 = (c) cVar;
            int i11 = cVar2.f7582c;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                cVar2.f7582c = i11 - Integer.MIN_VALUE;
            } else {
                cVar2 = new c(cVar);
            }
        } else {
            cVar2 = new c(cVar);
        }
        Object objA = cVar2.f7581b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i12 = cVar2.f7582c;
        if (i12 == 0) {
            r.b(objA);
            LinkedHashMap linkedHashMapT = H.t(new Pair("clean", Boolean.valueOf(!z12)));
            if (z10) {
                linkedHashMapT.put("match", G.o(new Pair("store", G.o(new Pair("id", Integer.valueOf(Integer.parseInt(str)))))));
            } else if (str.length() <= 2 || str.charAt(2) != '.') {
                linkedHashMapT.put(GetTracksResponseConstants.RESPONSE_KEY_STATION_HASH, str);
            } else {
                linkedHashMapT.put(GetTracksResponseConstants.RESPONSE_KEY_STATION_ID, str);
            }
            Pair pair = new Pair("global-version", 0);
            Boolean bool = Boolean.TRUE;
            LinkedHashMap linkedHashMapT2 = H.t(pair, new Pair("include-asset-info", bool), new Pair("include-metadata", bool), new Pair("include-station-dict", bool), new Pair("is-async", Boolean.FALSE), new Pair("reason-type", Integer.valueOf(i10)), new Pair("station-requests", Bd.c.l(linkedHashMapT)), new Pair("will-continue-playback", Boolean.valueOf(z11)));
            try {
                long jDsid = bVar.a().dsid();
                if (jDsid > 0) {
                    com.apple.android.music.foothill.impl.e eVar = bVar.h().f64311b;
                    ADIInterface.f43113a.getClass();
                    linkedHashMapT2.put("kbsyncs", Bd.c.l(Base64.encodeToString(eVar.g((int) ADIInterface.f43121i, jDsid), 2)));
                }
            } catch (Exception unused) {
            }
            Map mapS = H.s(new Pair("version", 7), new Pair(GetTracksResponseConstants.RESPONSE_KEY_CONTENT, linkedHashMapT2));
            Logger logger = com.apple.android.music.storeapi.bplist.c.f50563a;
            com.apple.android.music.storeapi.bplist.a aVar2 = new com.apple.android.music.storeapi.bplist.a(0);
            aVar2.a(mapS);
            byte[] bArrH = com.apple.android.music.storeapi.bplist.c.h(aVar2);
            l.d(bArrH);
            BagConfig bagConfigLastBagConfig = bVar.d().lastBagConfig();
            if (bagConfigLastBagConfig == null || (radioBaseUrl = bagConfigLastBagConfig.getRadioBaseUrl()) == null) {
                throw new IllegalStateException("Radio base URL not available in bag config");
            }
            String strConcat = radioBaseUrl.concat("/getTracks");
            tb.c.a aVar3 = new tb.c.a();
            aVar3.e(Request.Method.POST);
            aVar3.f(strConcat);
            aVar3.c("X-Guid", C5335f0.z().a().a());
            aVar3.c("Content-Type", AppleHeaderName.ContentTypePlist);
            aVar3.c("X-Apple-Private-Listening", String.valueOf(z13));
            aVar3.b(bArrH);
            aVar3.f76194f = true;
            if (str2 != null && str2.length() > 0) {
                aVar3.c("X-Apple-Device-Forwarded", str2);
            }
            companion = RadioGetTracksResponse.INSTANCE;
            p400tb.b bVarA = aVar3.a();
            cVar2.f7580a = companion;
            cVar2.f7582c = 1;
            objA = p400tb.c.a(bVarA, cVar2);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = cVar2.f7580a;
            r.b(objA);
        }
        f<? extends Response> fVar = (f) objA;
        n.i(fVar);
        return companion.toRadioGetTracksResponse(fVar);
    }
}
