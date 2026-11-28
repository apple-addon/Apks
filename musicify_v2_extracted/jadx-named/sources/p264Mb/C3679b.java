package p264Mb;

import ai.C8541r;
import com.apple.android.music.storeapi.model.responses.social.ReportConcernResponse;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import p152H1.C1878n;
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p883tb.C23312e;
import p883tb.C23313f;

/* JADX INFO: renamed from: Mb.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3679b {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m5703a(String str, String str2, String str3, String str4, String str5, String str6, AbstractC18775c abstractC18775c) throws Exception {
        C3678a c3678a;
        ReportConcernResponse.Companion companion;
        if (abstractC18775c instanceof C3678a) {
            c3678a = (C3678a) abstractC18775c;
            int i10 = c3678a.f12527c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3678a.f12527c = i10 - Integer.MIN_VALUE;
            } else {
                c3678a = new C3678a(abstractC18775c);
            }
        } else {
            c3678a = new C3678a(abstractC18775c);
        }
        Object obj = c3678a.f12526b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c3678a.f12527c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            ReportConcernResponse.Companion companion2 = ReportConcernResponse.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            aVar.m29623f(str);
            aVar.m29622e(Request.Method.POST);
            aVar.m29619b(new byte[0]);
            aVar.m29624g("activity", str2);
            aVar.m29624g("concernItemType", str3);
            aVar.m29624g("concernItemId", str6);
            C23312e.m29626a(aVar, "concernTypeId", str4);
            C23312e.m29626a(aVar, "commentText", str5);
            aVar.f77939f = true;
            C23309b c23309bM29618a = aVar.m29618a();
            c3678a.f12525a = companion2;
            c3678a.f12527c = 1;
            Object objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c3678a);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
            obj = objM29616a;
            companion = companion2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = c3678a.f12525a;
            C8541r.m11034b(obj);
        }
        C23313f<? extends Response> c23313f = (C23313f) obj;
        C1878n.m3126i(c23313f);
        return companion.toReportConcernResponse(c23313f);
    }
}
