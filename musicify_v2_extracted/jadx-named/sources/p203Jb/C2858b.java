package p203Jb;

import ai.C8541r;
import com.apple.android.music.storeapi.modelprivate.Request;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import p152H1.C1878n;
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p883tb.C23313f;

/* JADX INFO: renamed from: Jb.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2858b {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m4703a(String str, String str2, AbstractC18775c abstractC18775c) throws Exception {
        C2857a c2857a;
        if (abstractC18775c instanceof C2857a) {
            c2857a = (C2857a) abstractC18775c;
            int i10 = c2857a.f9415b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2857a.f9415b = i10 - Integer.MIN_VALUE;
            } else {
                c2857a = new C2857a(abstractC18775c);
            }
        } else {
            c2857a = new C2857a(abstractC18775c);
        }
        Object objM29616a = c2857a.f9414a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c2857a.f9415b;
        if (i11 == 0) {
            C8541r.m11034b(objM29616a);
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            aVar.m29623f(str);
            aVar.m29622e(Request.Method.GET);
            aVar.m29620c("authorization", str2);
            C23309b c23309bM29618a = aVar.m29618a();
            c2857a.f9415b = 1;
            objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c2857a);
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
        return c23313f.f77956b.bodyAsString();
    }
}
