package p099Eb;

import ai.C8541r;
import com.apple.android.music.storeapi.model.responses.connect.FollowsResponse;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import p134G4.C1524f;
import p152H1.C1878n;
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p883tb.C23313f;

/* JADX INFO: renamed from: Eb.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1057b {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m1782a(String str, String str2, String str3, AbstractC18775c abstractC18775c) throws Exception {
        C1056a c1056a;
        FollowsResponse.Companion companion;
        if (abstractC18775c instanceof C1056a) {
            c1056a = (C1056a) abstractC18775c;
            int i10 = c1056a.f3364c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1056a.f3364c = i10 - Integer.MIN_VALUE;
            } else {
                c1056a = new C1056a(abstractC18775c);
            }
        } else {
            c1056a = new C1056a(abstractC18775c);
        }
        Object objM29616a = c1056a.f3363b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1056a.f3364c;
        if (i11 == 0) {
            AbstractC23310c.a aVarM2628b = C1524f.m2628b(objM29616a);
            aVarM2628b.f77934a = "musicConnect/follows";
            aVarM2628b.m29622e(Request.Method.GET);
            aVarM2628b.m29624g("user", str);
            aVarM2628b.m29624g("limit", str2);
            aVarM2628b.f77939f = true;
            if (str3 != null) {
                aVarM2628b.m29624g("offsetId", str3);
            }
            companion = FollowsResponse.INSTANCE;
            C23309b c23309bM29618a = aVarM2628b.m29618a();
            c1056a.f3362a = companion;
            c1056a.f3364c = 1;
            objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c1056a);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = c1056a.f3362a;
            C8541r.m11034b(objM29616a);
        }
        C23313f<? extends Response> c23313f = (C23313f) objM29616a;
        C1878n.m3126i(c23313f);
        return companion.toFollowsResponse(c23313f);
    }
}
