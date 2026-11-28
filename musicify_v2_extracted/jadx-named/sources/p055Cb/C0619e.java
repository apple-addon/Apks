package p055Cb;

import ai.C8541r;
import com.apple.android.music.storeapi.model.responses.carrier.CarrierCheckResponse;
import com.apple.android.music.storeapi.model.responses.carrier.CarrierSoapResponse;
import com.apple.android.music.storeapi.model.responses.carrier.HeaderEnrichmentResponse;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1711b;
import p152H1.C1878n;
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p883tb.C23312e;
import p883tb.C23313f;

/* JADX INFO: renamed from: Cb.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C0619e {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m1175a(String str, String str2, String str3, String str4, AbstractC18775c abstractC18775c) throws Exception {
        C0615a c0615a;
        CarrierCheckResponse.Companion companion;
        if (abstractC18775c instanceof C0615a) {
            c0615a = (C0615a) abstractC18775c;
            int i10 = c0615a.f2108c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0615a.f2108c = i10 - Integer.MIN_VALUE;
            } else {
                c0615a = new C0615a(abstractC18775c);
            }
        } else {
            c0615a = new C0615a(abstractC18775c);
        }
        Object obj = c0615a.f2107b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c0615a.f2108c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            CarrierCheckResponse.Companion companion2 = CarrierCheckResponse.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            aVar.f77934a = "fuseCarrierCheck";
            aVar.m29622e(Request.Method.POST);
            aVar.m29620c("Content-Type", AppleHeaderName.ContentTypeForm);
            byte[] bytes = "".getBytes(C1711b.f5563b);
            C19981l.m26524f(bytes, "getBytes(...)");
            aVar.m29619b(bytes);
            aVar.f77943j.enableCache(false);
            aVar.f77939f = true;
            C23312e.m29626a(aVar, "MCC", str);
            C23312e.m29626a(aVar, "MNC", str2);
            C23312e.m29626a(aVar, "smsOperator", str4);
            aVar.m29624g("guid", str3);
            C23309b c23309bM29618a = aVar.m29618a();
            c0615a.f2106a = companion2;
            c0615a.f2108c = 1;
            Object objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c0615a);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
            obj = objM29616a;
            companion = companion2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = c0615a.f2106a;
            C8541r.m11034b(obj);
        }
        C23313f<? extends Response> c23313f = (C23313f) obj;
        C1878n.m3126i(c23313f);
        return companion.toCarrierCheckResponse(c23313f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public static final Object m1176b(String str, String str2, AbstractC18775c abstractC18775c) throws Exception {
        C0616b c0616b;
        CarrierSoapResponse.Companion companion;
        if (abstractC18775c instanceof C0616b) {
            c0616b = (C0616b) abstractC18775c;
            int i10 = c0616b.f2111c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0616b.f2111c = i10 - Integer.MIN_VALUE;
            } else {
                c0616b = new C0616b(abstractC18775c);
            }
        } else {
            c0616b = new C0616b(abstractC18775c);
        }
        Object obj = c0616b.f2110b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c0616b.f2111c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            CarrierSoapResponse.Companion companion2 = CarrierSoapResponse.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            aVar.m29623f(str);
            aVar.m29622e(Request.Method.POST);
            byte[] bytes = str2.getBytes(C1711b.f5563b);
            C19981l.m26524f(bytes, "getBytes(...)");
            aVar.m29619b(bytes);
            aVar.m29620c("SOAPAction", "ValidateMobile");
            aVar.m29620c("Content-Type", "text/xml; charset=utf-8");
            C23309b c23309bM29618a = aVar.m29618a();
            c0616b.f2109a = companion2;
            c0616b.f2111c = 1;
            Object objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c0616b);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
            obj = objM29616a;
            companion = companion2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = c0616b.f2109a;
            C8541r.m11034b(obj);
        }
        return companion.toCarrierSoapResponse((C23313f) obj);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public static final Object m1177c(String str, AbstractC18775c abstractC18775c) throws Exception {
        C0617c c0617c;
        HeaderEnrichmentResponse.Companion companion;
        if (abstractC18775c instanceof C0617c) {
            c0617c = (C0617c) abstractC18775c;
            int i10 = c0617c.f2114c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0617c.f2114c = i10 - Integer.MIN_VALUE;
            } else {
                c0617c = new C0617c(abstractC18775c);
            }
        } else {
            c0617c = new C0617c(abstractC18775c);
        }
        Object obj = c0617c.f2113b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c0617c.f2114c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            HeaderEnrichmentResponse.Companion companion2 = HeaderEnrichmentResponse.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            aVar.f77934a = "fuseHeaderEnrichment";
            aVar.m29622e(Request.Method.POST);
            byte[] bytes = str.getBytes(C1711b.f5563b);
            C19981l.m26524f(bytes, "getBytes(...)");
            aVar.m29619b(bytes);
            aVar.m29620c("Content-Type", "application/json; charset=UTF-8");
            aVar.f77943j.enableCache(false);
            aVar.f77939f = true;
            C23309b c23309bM29618a = aVar.m29618a();
            c0617c.f2112a = companion2;
            c0617c.f2114c = 1;
            Object objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c0617c);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
            obj = objM29616a;
            companion = companion2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = c0617c.f2112a;
            C8541r.m11034b(obj);
        }
        return companion.toHeaderEnrichmentResponse((C23313f) obj);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public static final Object m1178d(String str, AbstractC18775c abstractC18775c) throws Exception {
        C0618d c0618d;
        HeaderEnrichmentResponse.Companion companion;
        if (abstractC18775c instanceof C0618d) {
            c0618d = (C0618d) abstractC18775c;
            int i10 = c0618d.f2117c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0618d.f2117c = i10 - Integer.MIN_VALUE;
            } else {
                c0618d = new C0618d(abstractC18775c);
            }
        } else {
            c0618d = new C0618d(abstractC18775c);
        }
        Object obj = c0618d.f2116b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c0618d.f2117c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            HeaderEnrichmentResponse.Companion companion2 = HeaderEnrichmentResponse.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            aVar.f77934a = "fuseHeaderEnrichmentResponse";
            aVar.m29622e(Request.Method.POST);
            byte[] bytes = str.getBytes(C1711b.f5563b);
            C19981l.m26524f(bytes, "getBytes(...)");
            aVar.m29619b(bytes);
            aVar.m29620c("Content-Type", "application/json; charset=UTF-8");
            aVar.f77943j.enableCache(false);
            aVar.f77939f = true;
            C23309b c23309bM29618a = aVar.m29618a();
            c0618d.f2115a = companion2;
            c0618d.f2117c = 1;
            Object objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c0618d);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
            obj = objM29616a;
            companion = companion2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = c0618d.f2115a;
            C8541r.m11034b(obj);
        }
        return companion.toHeaderEnrichmentResponse((C23313f) obj);
    }
}
