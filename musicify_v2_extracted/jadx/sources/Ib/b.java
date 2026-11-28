package Ib;

import D1.v;
import H1.n;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.storeapi.model.responses.radio.RadioFetchMetadataResponse;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import java.util.Map;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.G;
import p042bi.H;
import p242la.C5335f0;
import p400tb.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(byte[] bArr, Continuation continuation) throws Exception {
        a aVar;
        RadioFetchMetadataResponse.Companion companion;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f7579c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f7579c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objA = aVar.f7578b;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f7579c;
        if (i11 == 0) {
            r.b(objA);
            Map mapS = H.s(new Pair(GetTracksResponseConstants.RESPONSE_KEY_CONTENT, G.o(new Pair("timed-metadata", bArr))), new Pair("version", 3));
            com.apple.android.music.storeapi.bplist.a aVar3 = new com.apple.android.music.storeapi.bplist.a();
            aVar3.a(mapS);
            byte[] bArrH = com.apple.android.music.storeapi.bplist.c.h(aVar3);
            l.f(bArrH, "serialize(...)");
            String strValueOf = String.valueOf(v.e().a().dsid());
            RadioFetchMetadataResponse.Companion companion2 = RadioFetchMetadataResponse.INSTANCE;
            tb.c.a aVar4 = new tb.c.a();
            aVar4.e(Request.Method.POST);
            aVar4.f76189a = "radio/fetchMetadata-url";
            aVar4.c("Content-Type", AppleHeaderName.ContentTypePlist);
            aVar4.c(AppleHeaderName.XDsid, strValueOf);
            aVar4.c("X-Guid", C5335f0.z().a().a());
            aVar4.b(bArrH);
            p400tb.b bVarA = aVar4.a();
            aVar.f7577a = companion2;
            aVar.f7579c = 1;
            objA = p400tb.c.a(bVarA, aVar);
            if (objA == aVar2) {
                return aVar2;
            }
            companion = companion2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = aVar.f7577a;
            r.b(objA);
        }
        f<? extends Response> fVar = (f) objA;
        n.i(fVar);
        return companion.toRadioFetchMetadataResponse(fVar);
    }
}
