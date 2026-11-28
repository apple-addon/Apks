package p161Hb;

import ai.C8541r;
import bi.C10056H;
import com.apple.android.music.storeapi.bplist.C15325a;
import com.apple.android.music.storeapi.bplist.C15333i;
import com.apple.android.music.storeapi.model.responses.AuthenticateStatus;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p149Gj.C1711b;
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p883tb.C23313f;
import p883tb.C23314g;

/* JADX INFO: renamed from: Hb.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1914b {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m3215a(String str, String str2, int i10, AbstractC18775c abstractC18775c) throws C23314g, IOException {
        C1913a c1913a;
        AuthenticateStatus.Companion companion;
        if (abstractC18775c instanceof C1913a) {
            c1913a = (C1913a) abstractC18775c;
            int i11 = c1913a.f6247c;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c1913a.f6247c = i11 - Integer.MIN_VALUE;
            } else {
                c1913a = new C1913a(abstractC18775c);
            }
        } else {
            c1913a = new C1913a(abstractC18775c);
        }
        Object obj = c1913a.f6246b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c1913a.f6247c;
        if (i12 == 0) {
            C8541r.m11034b(obj);
            AuthenticateStatus.Companion companion2 = AuthenticateStatus.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            aVar.m29622e(Request.Method.POST);
            aVar.f77934a = "authenticateAccount";
            aVar.m29620c("Content-Type", AppleHeaderName.ContentTypePlist);
            aVar.m29620c("Accept", "*/*");
            LinkedHashMap linkedHashMapM14325t = C10056H.m14325t(new Pair("attempt", String.valueOf(i10)), new Pair("password", str2), new Pair("appleId", str), new Pair("rmp", "0"), new Pair("createSession", "true"), new Pair("why", "signIn"), new Pair("guid", C20236f0.m26744z().m6894a().m16345a()));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMapM14325t.entrySet()) {
                Object value = entry.getValue();
                String str3 = value instanceof String ? (String) value : null;
                if (str3 != null && str3.length() > 0) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            C15325a c15325a = new C15325a();
            c15325a.m19187a(linkedHashMap);
            String strM19208a = C15333i.m19208a(c15325a);
            C19981l.m26524f(strM19208a, "serialize(...)");
            byte[] bytes = strM19208a.getBytes(C1711b.f5563b);
            C19981l.m26524f(bytes, "getBytes(...)");
            aVar.m29619b(bytes);
            aVar.f77943j.followRedirects(false);
            C23309b c23309bM29618a = aVar.m29618a();
            c1913a.f6245a = companion2;
            c1913a.f6247c = 1;
            Object objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c1913a);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
            obj = objM29616a;
            companion = companion2;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = c1913a.f6245a;
            C8541r.m11034b(obj);
        }
        return companion.toAuthenticateStatus((C23313f) obj);
    }
}
