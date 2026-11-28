package p284Nb;

import ai.C8541r;
import com.apple.android.music.storeapi.model.responses.subscription.SubscriptionsResponse;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import p152H1.C1878n;
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p883tb.C23313f;

/* JADX INFO: renamed from: Nb.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3969j {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m6058a(String str, AbstractC18775c abstractC18775c) throws Exception {
        C3968i c3968i;
        SubscriptionsResponse.Companion companion;
        if (abstractC18775c instanceof C3968i) {
            c3968i = (C3968i) abstractC18775c;
            int i10 = c3968i.f13540c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3968i.f13540c = i10 - Integer.MIN_VALUE;
            } else {
                c3968i = new C3968i(abstractC18775c);
            }
        } else {
            c3968i = new C3968i(abstractC18775c);
        }
        Object obj = c3968i.f13539b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c3968i.f13540c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            SubscriptionsResponse.Companion companion2 = SubscriptionsResponse.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            aVar.f77934a = "getSubscriptionList";
            aVar.m29622e(Request.Method.GET);
            aVar.m29624g("subscriptionType", str);
            aVar.f77939f = true;
            C23309b c23309bM29618a = aVar.m29618a();
            c3968i.f13538a = companion2;
            c3968i.f13540c = 1;
            Object objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c3968i);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
            obj = objM29616a;
            companion = companion2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = c3968i.f13538a;
            C8541r.m11034b(obj);
        }
        C23313f<? extends Response> c23313f = (C23313f) obj;
        C1878n.m3126i(c23313f);
        return companion.toSubscriptionsResponse(c23313f);
    }
}
