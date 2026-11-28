package p994zb;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.IOException;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import lb.C20307b;
import p134G4.C1524f;
import p152H1.C1878n;
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p883tb.C23313f;
import p883tb.C23314g;

/* JADX INFO: renamed from: zb.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C25780h {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r10v9, types: [byte[], java.io.Serializable] */
    /* JADX INFO: renamed from: a */
    public static final Serializable m32198a(C20307b c20307b, String str, byte[] bArr, Map map, AbstractC18775c abstractC18775c) throws C23314g, IOException {
        C25779g c25779g;
        if (abstractC18775c instanceof C25779g) {
            c25779g = (C25779g) abstractC18775c;
            int i10 = c25779g.f89270b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c25779g.f89270b = i10 - Integer.MIN_VALUE;
            } else {
                c25779g = new C25779g(abstractC18775c);
            }
        } else {
            c25779g = new C25779g(abstractC18775c);
        }
        Object objM29616a = c25779g.f89269a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c25779g.f89270b;
        if (i11 == 0) {
            AbstractC23310c.a aVarM2628b = C1524f.m2628b(objM29616a);
            aVarM2628b.m29622e(Request.Method.POST);
            aVarM2628b.m29623f(str);
            aVarM2628b.m29620c("X-Guid", C20236f0.m26744z().m6894a().m16345a());
            aVarM2628b.m29620c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
            C19981l.m26525g(c20307b, "<this>");
            long jDsid = c20307b.m26791a().dsid();
            Long lSignedOutDsid = c20307b.m26791a().signedOutDsid();
            long jLongValue = lSignedOutDsid != null ? lSignedOutDsid.longValue() : 0L;
            if (jDsid <= 0) {
                jDsid = jLongValue;
            }
            aVarM2628b.m29620c("X-Secure-Invalidation-Dsid", String.valueOf(jDsid));
            aVarM2628b.m29621d(map);
            aVarM2628b.m29619b(bArr);
            aVarM2628b.f77938e = true;
            aVarM2628b.f77940g = new C23314g(C13449BR.skipTopPadding, null, null, null, 14);
            C23309b c23309bM29618a = aVarM2628b.m29618a();
            c25779g.f89270b = 1;
            objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c25779g);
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
        return c23313f.f77956b.getBody();
    }
}
