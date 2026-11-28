package p284Nb;

import ai.C8541r;
import com.apple.android.music.storeapi.model.responses.subscription.AccountDataResponse;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import la.C20236f0;
import p152H1.C1878n;
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p883tb.C23313f;

/* JADX INFO: renamed from: Nb.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3961b {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m6054a(AbstractC18775c abstractC18775c) throws Exception {
        C3960a c3960a;
        AccountDataResponse.Companion companion;
        if (abstractC18775c instanceof C3960a) {
            c3960a = (C3960a) abstractC18775c;
            int i10 = c3960a.f13529c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3960a.f13529c = i10 - Integer.MIN_VALUE;
            } else {
                c3960a = new C3960a(abstractC18775c);
            }
        } else {
            c3960a = new C3960a(abstractC18775c);
        }
        Object obj = c3960a.f13528b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c3960a.f13529c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            AccountDataResponse.Companion companion2 = AccountDataResponse.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            aVar.f77934a = "accountDataV2GetUrl";
            aVar.m29622e(Request.Method.GET);
            aVar.m29620c("X-Guid", C20236f0.m26744z().m6894a().m16345a());
            aVar.f77939f = true;
            C23309b c23309bM29618a = aVar.m29618a();
            c3960a.f13527a = companion2;
            c3960a.f13529c = 1;
            Object objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c3960a);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
            companion = companion2;
            obj = objM29616a;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = c3960a.f13527a;
            C8541r.m11034b(obj);
        }
        C23313f<? extends Response> c23313f = (C23313f) obj;
        C1878n.m3126i(c23313f);
        return companion.toAccountDataResponse(c23313f);
    }
}
