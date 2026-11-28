package Hb;

import com.apple.android.music.player.mediarouter.cast.CastRemoteClient;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g extends C5267k implements p308oi.q<Request, Response, List<? extends p476xb.d>, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f6199a = new g(3, h.class, "shouldRetry", "shouldRetry(Lcom/apple/android/music/storeapi/modelprivate/Request;Lcom/apple/android/music/storeapi/modelprivate/Response;Ljava/util/List;)Z", 1);

    @Override // p308oi.q
    public final Boolean invoke(Request request, Response response, List<? extends p476xb.d> list) {
        boolean z10;
        Request p8 = request;
        Response p10 = response;
        List<? extends p476xb.d> p11 = list;
        kotlin.jvm.internal.l.g(p8, "p0");
        kotlin.jvm.internal.l.g(p10, "p1");
        kotlin.jvm.internal.l.g(p11, "p2");
        List<? extends p476xb.d> list2 = p11;
        boolean z11 = true;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z10 = false;
                    break;
                }
                if (((p476xb.d) it.next()).type() == xb.d.c.SetStoreFront) {
                    z10 = true;
                    break;
                }
            }
        } else {
            z10 = false;
            break;
        }
        boolean z12 = p8.getMethod() == Request.Method.Head;
        String strK = D1.v.e().k();
        if (strK != null) {
            if ((strK.length() > 0 ? strK : null) != null) {
                p8.getParams().put(CastRemoteClient.STOREFRONT_KEY, strK);
                Unit unit = Unit.f62964a;
            }
        }
        p8.setMethod(Request.Method.GET);
        boolean z13 = z12 && !z10;
        if (!z10 && !z13) {
            z11 = false;
        }
        return Boolean.valueOf(z11);
    }
}
