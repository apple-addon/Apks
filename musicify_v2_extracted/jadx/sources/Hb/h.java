package Hb;

import G4.C1138f;
import com.apple.android.music.player.mediarouter.cast.CastRemoteClient;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import java.io.IOException;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class h {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(lb.b.a aVar, p150gi.c cVar) throws p400tb.g, IOException {
        f fVar;
        if (cVar instanceof f) {
            fVar = (f) cVar;
            int i10 = fVar.f6198b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f6198b = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(cVar);
            }
        } else {
            fVar = new f(cVar);
        }
        Object objA = fVar.f6197a;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = fVar.f6198b;
        if (i11 == 0) {
            tb.c.a aVarB = C1138f.b(objA);
            aVarB.e(D1.v.e().k().length() == 0 ? Request.Method.Head : Request.Method.GET);
            aVarB.f("https://bag.itunes.apple.com/bag.xml");
            aVarB.c("Accept", AppleHeaderName.ContentTypeApplicationJson);
            aVarB.g("deviceClass", Oc.c.h().m() ? "Automotive" : "Android");
            aVarB.g("format", "json");
            aVarB.g("os", "Android");
            Oc.c.h().k();
            aVarB.g("osVersion", "1626");
            Oc.c.h().b();
            aVarB.g("product", "Music");
            if (Oc.c.h().f64289a == null) {
                kotlin.jvm.internal.l.m("applicationConnector");
                throw null;
            }
            aVarB.g("productVersion", "7.0.3");
            if (Oc.c.h().f64289a == null) {
                kotlin.jvm.internal.l.m("applicationConnector");
                throw null;
            }
            aVarB.g("profile", "AndroidMusic");
            aVarB.g("ix", "6");
            if (Oc.c.h().f64289a == null) {
                kotlin.jvm.internal.l.m("applicationConnector");
                throw null;
            }
            aVarB.g("profileVersion", "1");
            p400tb.e.a(aVarB, CastRemoteClient.STOREFRONT_KEY, D1.v.e().k());
            aVarB.f76190b = false;
            aVarB.f76191c = false;
            aVarB.f76192d = false;
            g callback = g.f6199a;
            kotlin.jvm.internal.l.g(callback, "callback");
            aVarB.f76196h = callback;
            aVarB.f76198j.enableCache(true);
            String str = aVar == lb.b.a.IgnoresCache ? "no-cache" : null;
            if (str != null) {
                String str2 = str.length() > 0 ? str : null;
                if (str2 != null) {
                    aVarB.c("Cache-Control", str2);
                    Unit unit = Unit.f62964a;
                }
            }
            p400tb.b bVarA = aVarB.a();
            fVar.f6198b = 1;
            objA = p400tb.c.a(bVarA, fVar);
            if (objA == aVar2) {
                return aVar2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(objA);
        }
        p400tb.f fVar2 = (p400tb.f) objA;
        H1.n.i(fVar2);
        return e.a(fVar2);
    }
}
