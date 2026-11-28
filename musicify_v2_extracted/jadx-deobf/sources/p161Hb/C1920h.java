package p161Hb;

import ai.C8541r;
import com.apple.android.music.player.mediarouter.cast.CastRemoteClient;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import lb.C20307b;
import p067D1.C0767v;
import p134G4.C1524f;
import p152H1.C1878n;
import p306Oc.C4446c;
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p883tb.C23312e;
import p883tb.C23313f;
import p883tb.C23314g;

/* JADX INFO: renamed from: Hb.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1920h {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m3218a(C20307b.a aVar, AbstractC18775c abstractC18775c) throws C23314g, IOException {
        C1918f c1918f;
        if (abstractC18775c instanceof C1918f) {
            c1918f = (C1918f) abstractC18775c;
            int i10 = c1918f.f6252b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1918f.f6252b = i10 - Integer.MIN_VALUE;
            } else {
                c1918f = new C1918f(abstractC18775c);
            }
        } else {
            c1918f = new C1918f(abstractC18775c);
        }
        Object objM29616a = c1918f.f6251a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1918f.f6252b;
        if (i11 == 0) {
            AbstractC23310c.a aVarM2628b = C1524f.m2628b(objM29616a);
            aVarM2628b.m29622e(C0767v.m1394e().m26799k().length() == 0 ? Request.Method.Head : Request.Method.GET);
            aVarM2628b.m29623f("https://bag.itunes.apple.com/bag.xml");
            aVarM2628b.m29620c("Accept", AppleHeaderName.ContentTypeApplicationJson);
            aVarM2628b.m29624g("deviceClass", C4446c.m6770h().m26787m() ? "Automotive" : "Android");
            aVarM2628b.m29624g("format", "json");
            aVarM2628b.m29624g("os", "Android");
            C4446c.m6770h().m26785k();
            aVarM2628b.m29624g("osVersion", "1626");
            C4446c.m6770h().m26777b();
            aVarM2628b.m29624g("product", "Music");
            if (C4446c.m6770h().f65930a == null) {
                C19981l.m26531m("applicationConnector");
                throw null;
            }
            aVarM2628b.m29624g("productVersion", "7.0.3");
            if (C4446c.m6770h().f65930a == null) {
                C19981l.m26531m("applicationConnector");
                throw null;
            }
            aVarM2628b.m29624g("profile", "AndroidMusic");
            aVarM2628b.m29624g("ix", "6");
            if (C4446c.m6770h().f65930a == null) {
                C19981l.m26531m("applicationConnector");
                throw null;
            }
            aVarM2628b.m29624g("profileVersion", "1");
            C23312e.m29626a(aVarM2628b, CastRemoteClient.STOREFRONT_KEY, C0767v.m1394e().m26799k());
            aVarM2628b.f77935b = false;
            aVarM2628b.f77936c = false;
            aVarM2628b.f77937d = false;
            C1919g callback = C1919g.f6253a;
            C19981l.m26525g(callback, "callback");
            aVarM2628b.f77941h = callback;
            aVarM2628b.f77943j.enableCache(true);
            String str = aVar == C20307b.a.IgnoresCache ? "no-cache" : null;
            if (str != null) {
                String str2 = str.length() > 0 ? str : null;
                if (str2 != null) {
                    aVarM2628b.m29620c("Cache-Control", str2);
                    Unit unit = Unit.f64582a;
                }
            }
            C23309b c23309bM29618a = aVarM2628b.m29618a();
            c1918f.f6252b = 1;
            objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c1918f);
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
        return C1917e.m3216a(c23313f);
    }
}
