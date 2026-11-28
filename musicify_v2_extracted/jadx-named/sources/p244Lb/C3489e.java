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

/* JADX INFO: renamed from: Lb.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3489e {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m5409a(AbstractC18775c abstractC18775c) throws Exception {
        C3487c c3487c;
        if (abstractC18775c instanceof C3487c) {
            c3487c = (C3487c) abstractC18775c;
            int i10 = c3487c.f11790b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3487c.f11790b = i10 - Integer.MIN_VALUE;
            } else {
                c3487c = new C3487c(abstractC18775c);
            }
        } else {
            c3487c = new C3487c(abstractC18775c);
        }
        Object objM29616a = c3487c.f11789a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c3487c.f11790b;
        if (i11 == 0) {
            AbstractC23310c.a aVarM2628b = C1524f.m2628b(objM29616a);
            aVarM2628b.f77934a = "invoiceReductionSrv";
            aVarM2628b.m29622e(Request.Method.GET);
            C23309b c23309bM29618a = aVarM2628b.m29618a();
            c3487c.f11790b = 1;
            objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c3487c);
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

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public static final Object m5410b(String str, AbstractC18775c abstractC18775c) throws Exception {
        C3488d c3488d;
        if (abstractC18775c instanceof C3488d) {
            c3488d = (C3488d) abstractC18775c;
            int i10 = c3488d.f11792b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3488d.f11792b = i10 - Integer.MIN_VALUE;
            } else {
                c3488d = new C3488d(abstractC18775c);
            }
        } else {
            c3488d = new C3488d(abstractC18775c);
        }
        Object objM29616a = c3488d.f11791a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c3488d.f11792b;
        if (i11 == 0) {
            AbstractC23310c.a aVarM2628b = C1524f.m2628b(objM29616a);
            aVarM2628b.f77934a = "invoiceReductionSrv";
            aVarM2628b.m29622e(Request.Method.POST);
            aVarM2628b.m29620c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
            C23309b c23309bM2624d = C1521c.m2624d(str, C1711b.f5563b, "getBytes(...)", aVarM2628b);
            c3488d.f11792b = 1;
            objM29616a = AbstractC23310c.m29616a(c23309bM2624d, c3488d);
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
