package p244Lb;

import ai.C8541r;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import p134G4.C1521c;
import p134G4.C1524f;
import p149Gj.C1711b;
import p152H1.C1878n;
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p883tb.C23313f;

/* JADX INFO: renamed from: Lb.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3486b {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m5408a(String str, AbstractC18775c abstractC18775c) throws Exception {
        C3485a c3485a;
        if (abstractC18775c instanceof C3485a) {
            c3485a = (C3485a) abstractC18775c;
            int i10 = c3485a.f11788b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3485a.f11788b = i10 - Integer.MIN_VALUE;
            } else {
                c3485a = new C3485a(abstractC18775c);
            }
        } else {
            c3485a = new C3485a(abstractC18775c);
        }
        Object objM29616a = c3485a.f11787a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c3485a.f11788b;
        if (i11 == 0) {
            AbstractC23310c.a aVarM2628b = C1524f.m2628b(objM29616a);
            aVarM2628b.f77934a = "revokeMusicSDKAuthorizationSrv";
            aVarM2628b.m29622e(Request.Method.POST);
            aVarM2628b.m29620c("Content-Type", AppleHeaderName.ContentTypeForm);
            C23309b c23309bM2624d = C1521c.m2624d("musicId=" + str, C1711b.f5563b, "getBytes(...)", aVarM2628b);
            c3485a.f11788b = 1;
            objM29616a = AbstractC23310c.m29616a(c23309bM2624d, c3485a);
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
        String strBodyAsString = c23313f.f77956b.bodyAsString();
        return strBodyAsString == null ? "" : strBodyAsString;
    }
}
