package p182Ib;

import ai.C8541r;
import bi.C10055G;
import bi.C10056H;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.storeapi.bplist.C15325a;
import com.apple.android.music.storeapi.bplist.C15327c;
import com.apple.android.music.storeapi.model.responses.radio.RadioFetchMetadataResponse;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import fi.EnumC18475a;
import java.util.Map;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p067D1.C0767v;
import p152H1.C1878n;
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p883tb.C23313f;

/* JADX INFO: renamed from: Ib.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2352b {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m3727a(byte[] bArr, Continuation continuation) throws Exception {
        C2351a c2351a;
        RadioFetchMetadataResponse.Companion companion;
        if (continuation instanceof C2351a) {
            c2351a = (C2351a) continuation;
            int i10 = c2351a.f7659c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2351a.f7659c = i10 - Integer.MIN_VALUE;
            } else {
                c2351a = new C2351a(continuation);
            }
        } else {
            c2351a = new C2351a(continuation);
        }
        Object objM29616a = c2351a.f7658b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c2351a.f7659c;
        if (i11 == 0) {
            C8541r.m11034b(objM29616a);
            Map mapM14324s = C10056H.m14324s(new Pair(GetTracksResponseConstants.RESPONSE_KEY_CONTENT, C10055G.m14318o(new Pair("timed-metadata", bArr))), new Pair("version", 3));
            C15325a c15325a = new C15325a();
            c15325a.m19187a(mapM14324s);
            byte[] bArrM19202h = C15327c.m19202h(c15325a);
            C19981l.m26524f(bArrM19202h, "serialize(...)");
            String strValueOf = String.valueOf(C0767v.m1394e().m26791a().dsid());
            RadioFetchMetadataResponse.Companion companion2 = RadioFetchMetadataResponse.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            aVar.m29622e(Request.Method.POST);
            aVar.f77934a = "radio/fetchMetadata-url";
            aVar.m29620c("Content-Type", AppleHeaderName.ContentTypePlist);
            aVar.m29620c(AppleHeaderName.XDsid, strValueOf);
            aVar.m29620c("X-Guid", C20236f0.m26744z().m6894a().m16345a());
            aVar.m29619b(bArrM19202h);
            C23309b c23309bM29618a = aVar.m29618a();
            c2351a.f7657a = companion2;
            c2351a.f7659c = 1;
            objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c2351a);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
            companion = companion2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = c2351a.f7657a;
            C8541r.m11034b(objM29616a);
        }
        C23313f<? extends Response> c23313f = (C23313f) objM29616a;
        C1878n.m3126i(c23313f);
        return companion.toRadioFetchMetadataResponse(c23313f);
    }
}
