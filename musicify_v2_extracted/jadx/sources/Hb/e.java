package Hb;

import Gj.A;
import com.apple.android.music.storeapi.model.Bag;
import com.apple.android.music.storeapi.modelprivate.BagFactory;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e {
    public static final Bag a(p400tb.f<? extends Response> fVar) {
        Response response = fVar.f76211b;
        if (A.Q(response.bodyAsString())) {
            throw new IllegalStateException("Bag response had an empty body");
        }
        return BagFactory.INSTANCE.fromResponse(response, fVar.f76210a.getHeaders());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(p150gi.c cVar) throws IOException {
        c cVar2;
        if (cVar instanceof c) {
            cVar2 = (c) cVar;
            int i10 = cVar2.f6195b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar2.f6195b = i10 - Integer.MIN_VALUE;
            } else {
                cVar2 = new c(cVar);
            }
        } else {
            cVar2 = new c(cVar);
        }
        Object objA = cVar2.f6194a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = cVar2.f6195b;
        if (i11 == 0) {
            p020ai.r.b(objA);
            tb.c.a aVar2 = new tb.c.a();
            aVar2.f("https://init.itunes.apple.com/bag.xml");
            aVar2.g("ix", "6");
            aVar2.g("format", "json");
            p400tb.e.a(aVar2, AccountProperties.DSID, String.valueOf(D1.v.e().a().dsid()));
            p400tb.e.a(aVar2, "locale", Oc.c.h().g());
            aVar2.f76190b = false;
            aVar2.f76191c = false;
            aVar2.f76192d = false;
            d callback = d.f6196a;
            kotlin.jvm.internal.l.g(callback, "callback");
            aVar2.f76196h = callback;
            p400tb.b bVarA = aVar2.a();
            cVar2.f6195b = 1;
            objA = p400tb.c.a(bVarA, cVar2);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(objA);
        }
        p400tb.f fVar = (p400tb.f) objA;
        H1.n.i(fVar);
        return a(fVar);
    }
}
