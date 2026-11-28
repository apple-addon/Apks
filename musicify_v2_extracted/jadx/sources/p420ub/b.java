package p420ub;

import D1.v;
import Gj.A;
import H.C1151a;
import Oc.c;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.modelprivate.Headers;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.typeadapter.AppPermissionsTypeAdapter;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p203jb.s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements f {
    @Override // p420ub.f
    public final Object a(Request request, Continuation<? super Unit> continuation) {
        Map<String, Object> externalAppIntegrity;
        BagConfig bagConfigB = C1151a.b();
        if (bagConfigB == null || (externalAppIntegrity = bagConfigB.getExternalAppIntegrity()) == null) {
            return Unit.f62964a;
        }
        externalAppIntegrity.toString();
        String strValueOf = String.valueOf(request.getUri());
        Object obj = externalAppIntegrity.get("paths");
        List list = obj instanceof List ? (List) obj : null;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (A.F(strValueOf, (String) it.next(), false)) {
                    ((s) v.e().f64308p.getValue()).getClass();
                    String key = v.e().g().getKey("appIntegrityToken");
                    if (key != null) {
                        request.getHeaders().set("x-apple-client-app-verification", key);
                        Headers headers = request.getHeaders();
                        c.h().a();
                        headers.set("app-context", AppPermissionsTypeAdapter.VOICE_SEARCH_APP);
                    }
                }
            }
        }
        return Unit.f62964a;
    }

    @Override // p420ub.f
    public final void b(Request request) {
    }
}
