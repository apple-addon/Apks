package p224Kb;

import ai.C8541r;
import com.apple.android.music.storeapi.model.responses.search.VoiceSearchResponse;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.LinkedHashMap;
import p152H1.C1878n;
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p883tb.C23313f;

/* JADX INFO: renamed from: Kb.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3258b {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m5113a(String str, String str2, LinkedHashMap linkedHashMap, AbstractC18775c abstractC18775c) throws Exception {
        C3257a c3257a;
        VoiceSearchResponse.Companion companion;
        if (abstractC18775c instanceof C3257a) {
            c3257a = (C3257a) abstractC18775c;
            int i10 = c3257a.f10873c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3257a.f10873c = i10 - Integer.MIN_VALUE;
            } else {
                c3257a = new C3257a(abstractC18775c);
            }
        } else {
            c3257a = new C3257a(abstractC18775c);
        }
        Object obj = c3257a.f10872b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c3257a.f10873c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            VoiceSearchResponse.Companion companion2 = VoiceSearchResponse.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            aVar.m29623f(str);
            aVar.m29622e(Request.Method.GET);
            aVar.m29620c("Authorization", "Bearer " + str2);
            aVar.m29625h(linkedHashMap);
            aVar.f77939f = true;
            C23309b c23309bM29618a = aVar.m29618a();
            c3257a.f10871a = companion2;
            c3257a.f10873c = 1;
            Object objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c3257a);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
            obj = objM29616a;
            companion = companion2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = c3257a.f10871a;
            C8541r.m11034b(obj);
        }
        C23313f<? extends Response> c23313f = (C23313f) obj;
        C1878n.m3126i(c23313f);
        return companion.toVoiceSearchResponse(c23313f);
    }
}
