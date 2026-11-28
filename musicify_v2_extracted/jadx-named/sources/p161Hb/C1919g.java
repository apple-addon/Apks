package p161Hb;

import com.apple.android.music.player.mediarouter.cast.CastRemoteClient;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p803oi.InterfaceC21238q;
import p952xb.InterfaceC25084d;

/* JADX INFO: renamed from: Hb.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1919g extends C19980k implements InterfaceC21238q<Request, Response, List<? extends InterfaceC25084d>, Boolean> {

    /* JADX INFO: renamed from: a */
    public static final C1919g f6253a = new C1919g(3, C1920h.class, "shouldRetry", "shouldRetry(Lcom/apple/android/music/storeapi/modelprivate/Request;Lcom/apple/android/music/storeapi/modelprivate/Response;Ljava/util/List;)Z", 1);

    @Override // p803oi.InterfaceC21238q
    public final Boolean invoke(Request request, Response response, List<? extends InterfaceC25084d> list) {
        boolean z10;
        Request p8 = request;
        Response p10 = response;
        List<? extends InterfaceC25084d> p11 = list;
        C19981l.m26525g(p8, "p0");
        C19981l.m26525g(p10, "p1");
        C19981l.m26525g(p11, "p2");
        List<? extends InterfaceC25084d> list2 = p11;
        boolean z11 = true;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z10 = false;
                    break;
                }
                if (((InterfaceC25084d) it.next()).type() == InterfaceC25084d.c.SetStoreFront) {
                    z10 = true;
                    break;
                }
            }
        } else {
            z10 = false;
            break;
        }
        boolean z12 = p8.getMethod() == Request.Method.Head;
        String strM26799k = C0767v.m1394e().m26799k();
        if (strM26799k != null) {
            if ((strM26799k.length() > 0 ? strM26799k : null) != null) {
                p8.getParams().put(CastRemoteClient.STOREFRONT_KEY, strM26799k);
                Unit unit = Unit.f64582a;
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
