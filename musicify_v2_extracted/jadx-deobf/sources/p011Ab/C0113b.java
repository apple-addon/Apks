package p011Ab;

import ai.C8541r;
import com.apple.android.music.storeapi.model.responses.affiliate.ProcessRedirectUrlResponse;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.net.URLEncoder;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p149Gj.C1711b;
import p152H1.C1878n;
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p883tb.C23313f;

/* JADX INFO: renamed from: Ab.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C0113b {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m244a(String str, String str2, AbstractC18775c abstractC18775c) throws Exception {
        C0112a c0112a;
        ProcessRedirectUrlResponse.Companion companion;
        if (abstractC18775c instanceof C0112a) {
            c0112a = (C0112a) abstractC18775c;
            int i10 = c0112a.f382c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0112a.f382c = i10 - Integer.MIN_VALUE;
            } else {
                c0112a = new C0112a(abstractC18775c);
            }
        } else {
            c0112a = new C0112a(abstractC18775c);
        }
        Object obj = c0112a.f381b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c0112a.f382c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            ProcessRedirectUrlResponse.Companion companion2 = ProcessRedirectUrlResponse.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            aVar.m29623f(str);
            aVar.m29622e(Request.Method.POST);
            byte[] bytes = C0001b.m5e("url=", URLEncoder.encode(str2, C16311C.UTF8_NAME)).getBytes(C1711b.f5563b);
            C19981l.m26524f(bytes, "getBytes(...)");
            aVar.m29619b(bytes);
            aVar.m29620c("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8");
            aVar.m29624g("ignoreMarketing", "true");
            aVar.f77939f = true;
            C23309b c23309bM29618a = aVar.m29618a();
            c0112a.f380a = companion2;
            c0112a.f382c = 1;
            Object objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c0112a);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
            obj = objM29616a;
            companion = companion2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = c0112a.f380a;
            C8541r.m11034b(obj);
        }
        C23313f<? extends Response> c23313f = (C23313f) obj;
        C1878n.m3126i(c23313f);
        return companion.toProcessRedirectUrlResponse(c23313f);
    }
}
