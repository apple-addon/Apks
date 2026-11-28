package p994zb;

import ai.C8541r;
import com.apple.android.music.storeapi.modelprivate.Request;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.IOException;
import java.io.Serializable;
import la.C20236f0;
import p134G4.C1524f;
import p152H1.C1878n;
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p883tb.C23313f;

/* JADX INFO: renamed from: zb.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C25774b {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v6, types: [byte[], java.io.Serializable] */
    /* JADX INFO: renamed from: a */
    public static final Serializable m32196a(String str, AbstractC18775c abstractC18775c) throws IOException {
        C25773a c25773a;
        if (abstractC18775c instanceof C25773a) {
            c25773a = (C25773a) abstractC18775c;
            int i10 = c25773a.f89263b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c25773a.f89263b = i10 - Integer.MIN_VALUE;
            } else {
                c25773a = new C25773a(abstractC18775c);
            }
        } else {
            c25773a = new C25773a(abstractC18775c);
        }
        Object objM29616a = c25773a.f89262a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c25773a.f89263b;
        if (i11 == 0) {
            AbstractC23310c.a aVarM2628b = C1524f.m2628b(objM29616a);
            aVarM2628b.m29622e(Request.Method.POST);
            aVarM2628b.f77934a = "cast-auth-url";
            aVarM2628b.m29620c("X-Guid", C20236f0.m26744z().m6894a().m16345a());
            String str2 = "Bearer " + str;
            if (str2 == null) {
                str2 = "todo: we don't have one";
            }
            aVarM2628b.m29620c("Authorization", str2);
            C23309b c23309bM29618a = aVarM2628b.m29618a();
            c25773a.f89263b = 1;
            objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c25773a);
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
        ?? body = c23313f.f77956b.getBody();
        int length = body.length;
        return body;
    }
}
