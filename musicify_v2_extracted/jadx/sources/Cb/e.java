package Cb;

import Gj.C1150b;
import H1.n;
import com.apple.android.music.storeapi.model.responses.carrier.CarrierCheckResponse;
import com.apple.android.music.storeapi.model.responses.carrier.CarrierSoapResponse;
import com.apple.android.music.storeapi.model.responses.carrier.HeaderEnrichmentResponse;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import kotlin.jvm.internal.l;
import p020ai.r;
import p400tb.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(String str, String str2, String str3, String str4, p150gi.c cVar) throws Exception {
        a aVar;
        CarrierCheckResponse.Companion companion;
        if (cVar instanceof a) {
            aVar = (a) cVar;
            int i10 = aVar.f2111c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f2111c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(cVar);
            }
        } else {
            aVar = new a(cVar);
        }
        Object obj = aVar.f2110b;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f2111c;
        if (i11 == 0) {
            r.b(obj);
            CarrierCheckResponse.Companion companion2 = CarrierCheckResponse.INSTANCE;
            tb.c.a aVar3 = new tb.c.a();
            aVar3.f76189a = "fuseCarrierCheck";
            aVar3.e(Request.Method.POST);
            aVar3.c("Content-Type", AppleHeaderName.ContentTypeForm);
            byte[] bytes = "".getBytes(C1150b.f5517b);
            l.f(bytes, "getBytes(...)");
            aVar3.b(bytes);
            aVar3.f76198j.enableCache(false);
            aVar3.f76194f = true;
            p400tb.e.a(aVar3, "MCC", str);
            p400tb.e.a(aVar3, "MNC", str2);
            p400tb.e.a(aVar3, "smsOperator", str4);
            aVar3.g("guid", str3);
            p400tb.b bVarA = aVar3.a();
            aVar.f2109a = companion2;
            aVar.f2111c = 1;
            Object objA = p400tb.c.a(bVarA, aVar);
            if (objA == aVar2) {
                return aVar2;
            }
            obj = objA;
            companion = companion2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = aVar.f2109a;
            r.b(obj);
        }
        f<? extends Response> fVar = (f) obj;
        n.i(fVar);
        return companion.toCarrierCheckResponse(fVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(String str, String str2, p150gi.c cVar) throws Exception {
        b bVar;
        CarrierSoapResponse.Companion companion;
        if (cVar instanceof b) {
            bVar = (b) cVar;
            int i10 = bVar.f2114c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f2114c = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(cVar);
            }
        } else {
            bVar = new b(cVar);
        }
        Object obj = bVar.f2113b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = bVar.f2114c;
        if (i11 == 0) {
            r.b(obj);
            CarrierSoapResponse.Companion companion2 = CarrierSoapResponse.INSTANCE;
            tb.c.a aVar2 = new tb.c.a();
            aVar2.f(str);
            aVar2.e(Request.Method.POST);
            byte[] bytes = str2.getBytes(C1150b.f5517b);
            l.f(bytes, "getBytes(...)");
            aVar2.b(bytes);
            aVar2.c("SOAPAction", "ValidateMobile");
            aVar2.c("Content-Type", "text/xml; charset=utf-8");
            p400tb.b bVarA = aVar2.a();
            bVar.f2112a = companion2;
            bVar.f2114c = 1;
            Object objA = p400tb.c.a(bVarA, bVar);
            if (objA == aVar) {
                return aVar;
            }
            obj = objA;
            companion = companion2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = bVar.f2112a;
            r.b(obj);
        }
        return companion.toCarrierSoapResponse((f) obj);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c(String str, p150gi.c cVar) throws Exception {
        c cVar2;
        HeaderEnrichmentResponse.Companion companion;
        if (cVar instanceof c) {
            cVar2 = (c) cVar;
            int i10 = cVar2.f2117c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar2.f2117c = i10 - Integer.MIN_VALUE;
            } else {
                cVar2 = new c(cVar);
            }
        } else {
            cVar2 = new c(cVar);
        }
        Object obj = cVar2.f2116b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = cVar2.f2117c;
        if (i11 == 0) {
            r.b(obj);
            HeaderEnrichmentResponse.Companion companion2 = HeaderEnrichmentResponse.INSTANCE;
            tb.c.a aVar2 = new tb.c.a();
            aVar2.f76189a = "fuseHeaderEnrichment";
            aVar2.e(Request.Method.POST);
            byte[] bytes = str.getBytes(C1150b.f5517b);
            l.f(bytes, "getBytes(...)");
            aVar2.b(bytes);
            aVar2.c("Content-Type", "application/json; charset=UTF-8");
            aVar2.f76198j.enableCache(false);
            aVar2.f76194f = true;
            p400tb.b bVarA = aVar2.a();
            cVar2.f2115a = companion2;
            cVar2.f2117c = 1;
            Object objA = p400tb.c.a(bVarA, cVar2);
            if (objA == aVar) {
                return aVar;
            }
            obj = objA;
            companion = companion2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = cVar2.f2115a;
            r.b(obj);
        }
        return companion.toHeaderEnrichmentResponse((f) obj);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object d(String str, p150gi.c cVar) throws Exception {
        d dVar;
        HeaderEnrichmentResponse.Companion companion;
        if (cVar instanceof d) {
            dVar = (d) cVar;
            int i10 = dVar.f2120c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f2120c = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(cVar);
            }
        } else {
            dVar = new d(cVar);
        }
        Object obj = dVar.f2119b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = dVar.f2120c;
        if (i11 == 0) {
            r.b(obj);
            HeaderEnrichmentResponse.Companion companion2 = HeaderEnrichmentResponse.INSTANCE;
            tb.c.a aVar2 = new tb.c.a();
            aVar2.f76189a = "fuseHeaderEnrichmentResponse";
            aVar2.e(Request.Method.POST);
            byte[] bytes = str.getBytes(C1150b.f5517b);
            l.f(bytes, "getBytes(...)");
            aVar2.b(bytes);
            aVar2.c("Content-Type", "application/json; charset=UTF-8");
            aVar2.f76198j.enableCache(false);
            aVar2.f76194f = true;
            p400tb.b bVarA = aVar2.a();
            dVar.f2118a = companion2;
            dVar.f2120c = 1;
            Object objA = p400tb.c.a(bVarA, dVar);
            if (objA == aVar) {
                return aVar;
            }
            obj = objA;
            companion = companion2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = dVar.f2118a;
            r.b(obj);
        }
        return companion.toHeaderEnrichmentResponse((f) obj);
    }
}
