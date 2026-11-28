package p077Db;

import ai.C8541r;
import com.apple.android.music.storeapi.model.responses.commerce.RedeemCodeResponse;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p149Gj.C1711b;
import p152H1.C1878n;
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p883tb.C23313f;

/* JADX INFO: renamed from: Db.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C0843b {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m1499a(String str, AbstractC18775c abstractC18775c) throws Exception {
        C0842a c0842a;
        byte[] bytes;
        RedeemCodeResponse.Companion companion;
        if (abstractC18775c instanceof C0842a) {
            c0842a = (C0842a) abstractC18775c;
            int i10 = c0842a.f2851c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0842a.f2851c = i10 - Integer.MIN_VALUE;
            } else {
                c0842a = new C0842a(abstractC18775c);
            }
        } else {
            c0842a = new C0842a(abstractC18775c);
        }
        Object obj = c0842a.f2850b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c0842a.f2851c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            RedeemCodeResponse.Companion companion2 = RedeemCodeResponse.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            aVar.f77934a = "redeemCodeSrv";
            aVar.m29622e(str.length() == 0 ? Request.Method.GET : Request.Method.POST);
            aVar.m29624g("guid", C20236f0.m26744z().m6894a().m16345a());
            if (str.length() == 0) {
                bytes = new byte[0];
            } else {
                bytes = str.getBytes(C1711b.f5563b);
                C19981l.m26524f(bytes, "getBytes(...)");
            }
            aVar.m29619b(bytes);
            aVar.m29620c("Content-Type", "application/json; charset=UTF-8");
            aVar.f77939f = true;
            C23309b c23309bM29618a = aVar.m29618a();
            c0842a.f2849a = companion2;
            c0842a.f2851c = 1;
            Object objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c0842a);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
            obj = objM29616a;
            companion = companion2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = c0842a.f2849a;
            C8541r.m11034b(obj);
        }
        C23313f<? extends Response> c23313f = (C23313f) obj;
        C1878n.m3126i(c23313f);
        return companion.toRedeemCodeResponse(c23313f);
    }
}
