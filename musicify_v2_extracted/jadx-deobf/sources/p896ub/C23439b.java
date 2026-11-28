package p896ub;

import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.modelprivate.Headers;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.typeadapter.AppPermissionsTypeAdapter;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p067D1.C0767v;
import p149Gj.C1708A;
import p150H.C1787a;
import p306Oc.C4446c;
import p713jb.C19494s;

/* JADX INFO: renamed from: ub.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23439b implements InterfaceC23443f {
    @Override // p896ub.InterfaceC23443f
    /* JADX INFO: renamed from: a */
    public final Object mo29726a(Request request, Continuation<? super Unit> continuation) {
        Map<String, Object> externalAppIntegrity;
        BagConfig bagConfigM3016b = C1787a.m3016b();
        if (bagConfigM3016b == null || (externalAppIntegrity = bagConfigM3016b.getExternalAppIntegrity()) == null) {
            return Unit.f64582a;
        }
        externalAppIntegrity.toString();
        String strValueOf = String.valueOf(request.getUri());
        Object obj = externalAppIntegrity.get("paths");
        List list = obj instanceof List ? (List) obj : null;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (C1708A.m2849F(strValueOf, (String) it.next(), false)) {
                    ((C19494s) C0767v.m1394e().f65950p.getValue()).getClass();
                    String key = C0767v.m1394e().m26795g().getKey("appIntegrityToken");
                    if (key != null) {
                        request.getHeaders().set("x-apple-client-app-verification", key);
                        Headers headers = request.getHeaders();
                        C4446c.m6770h().m26776a();
                        headers.set("app-context", AppPermissionsTypeAdapter.VOICE_SEARCH_APP);
                    }
                }
            }
        }
        return Unit.f64582a;
    }

    @Override // p896ub.InterfaceC23443f
    /* JADX INFO: renamed from: b */
    public final void mo29727b(Request request) {
    }
}
