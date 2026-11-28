package p161Hb;

import ai.C8541r;
import com.apple.android.music.storeapi.model.Bag;
import com.apple.android.music.storeapi.modelprivate.BagFactory;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.IOException;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p149Gj.C1708A;
import p152H1.C1878n;
import p306Oc.C4446c;
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p883tb.C23312e;
import p883tb.C23313f;

/* JADX INFO: renamed from: Hb.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1917e {
    /* JADX INFO: renamed from: a */
    public static final Bag m3216a(C23313f<? extends Response> c23313f) {
        Response response = c23313f.f77956b;
        if (C1708A.m2860Q(response.bodyAsString())) {
            throw new IllegalStateException("Bag response had an empty body");
        }
        return BagFactory.INSTANCE.fromResponse(response, c23313f.f77955a.getHeaders());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public static final Object m3217b(AbstractC18775c abstractC18775c) throws IOException {
        C1915c c1915c;
        if (abstractC18775c instanceof C1915c) {
            c1915c = (C1915c) abstractC18775c;
            int i10 = c1915c.f6249b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1915c.f6249b = i10 - Integer.MIN_VALUE;
            } else {
                c1915c = new C1915c(abstractC18775c);
            }
        } else {
            c1915c = new C1915c(abstractC18775c);
        }
        Object objM29616a = c1915c.f6248a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1915c.f6249b;
        if (i11 == 0) {
            C8541r.m11034b(objM29616a);
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            aVar.m29623f("https://init.itunes.apple.com/bag.xml");
            aVar.m29624g("ix", "6");
            aVar.m29624g("format", "json");
            C23312e.m29626a(aVar, AccountProperties.DSID, String.valueOf(C0767v.m1394e().m26791a().dsid()));
            C23312e.m29626a(aVar, "locale", C4446c.m6770h().m26782g());
            aVar.f77935b = false;
            aVar.f77936c = false;
            aVar.f77937d = false;
            C1916d callback = C1916d.f6250a;
            C19981l.m26525g(callback, "callback");
            aVar.f77941h = callback;
            C23309b c23309bM29618a = aVar.m29618a();
            c1915c.f6249b = 1;
            objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c1915c);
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
        return m3216a(c23313f);
    }
}
