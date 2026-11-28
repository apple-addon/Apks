package p284Nb;

import ai.C8541r;
import com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetailResponse;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import p152H1.C1878n;
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p883tb.C23313f;

/* JADX INFO: renamed from: Nb.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3965f {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m6056a(String str, AbstractC18775c abstractC18775c) throws Exception {
        C3964e c3964e;
        SubscriptionDetailResponse.Companion companion;
        if (abstractC18775c instanceof C3964e) {
            c3964e = (C3964e) abstractC18775c;
            int i10 = c3964e.f13535c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3964e.f13535c = i10 - Integer.MIN_VALUE;
            } else {
                c3964e = new C3964e(abstractC18775c);
            }
        } else {
            c3964e = new C3964e(abstractC18775c);
        }
        Object obj = c3964e.f13534b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c3964e.f13535c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            SubscriptionDetailResponse.Companion companion2 = SubscriptionDetailResponse.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            aVar.f77934a = "getSubscriptionDetail";
            aVar.m29622e(Request.Method.GET);
            aVar.m29624g("subscriptionId", str);
            aVar.f77939f = true;
            C23309b c23309bM29618a = aVar.m29618a();
            c3964e.f13533a = companion2;
            c3964e.f13535c = 1;
            Object objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c3964e);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
            obj = objM29616a;
            companion = companion2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = c3964e.f13533a;
            C8541r.m11034b(obj);
        }
        C23313f<? extends Response> c23313f = (C23313f) obj;
        C1878n.m3126i(c23313f);
        return companion.toSubscriptionDetailResponse(c23313f);
    }
}
