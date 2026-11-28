package p284Nb;

import ai.C8541r;
import com.apple.android.music.storeapi.modelprivate.Request;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import la.C20236f0;
import p134G4.C1524f;
import p152H1.C1878n;
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p883tb.C23313f;

/* JADX INFO: renamed from: Nb.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3967h {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m6057a(AbstractC18775c abstractC18775c) throws Exception {
        C3966g c3966g;
        if (abstractC18775c instanceof C3966g) {
            c3966g = (C3966g) abstractC18775c;
            int i10 = c3966g.f13537b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3966g.f13537b = i10 - Integer.MIN_VALUE;
            } else {
                c3966g = new C3966g(abstractC18775c);
            }
        } else {
            c3966g = new C3966g(abstractC18775c);
        }
        Object objM29616a = c3966g.f13536a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c3966g.f13537b;
        if (i11 == 0) {
            AbstractC23310c.a aVarM2628b = C1524f.m2628b(objM29616a);
            aVarM2628b.f77934a = "getSubscriptionOffersSrv";
            aVarM2628b.m29622e(Request.Method.GET);
            aVarM2628b.m29624g("guid", C20236f0.m26744z().m6894a().m16345a());
            C23309b c23309bM29618a = aVarM2628b.m29618a();
            c3966g.f13537b = 1;
            objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c3966g);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM29616a);
        }
        C23313f c23313f = (C23313f) objM29616a;
        C1878n.m3126i(c23313f);
        return c23313f.f77956b;
    }
}
