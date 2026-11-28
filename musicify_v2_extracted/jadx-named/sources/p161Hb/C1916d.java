package p161Hb;

import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21238q;
import p952xb.InterfaceC25084d;

/* JADX INFO: renamed from: Hb.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1916d extends C19980k implements InterfaceC21238q<Request, Response, List<? extends InterfaceC25084d>, Boolean> {

    /* JADX INFO: renamed from: a */
    public static final C1916d f6250a = new C1916d(3, C1917e.class, "shouldRetry", "shouldRetry(Lcom/apple/android/music/storeapi/modelprivate/Request;Lcom/apple/android/music/storeapi/modelprivate/Response;Ljava/util/List;)Z", 1);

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
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            z10 = false;
        } else {
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                if (((InterfaceC25084d) it.next()).type() == InterfaceC25084d.c.SetStoreFront) {
                    z10 = true;
                }
            }
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}
