package Hb;

import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C5267k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d extends C5267k implements p308oi.q<Request, Response, List<? extends p476xb.d>, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f6196a = new d(3, e.class, "shouldRetry", "shouldRetry(Lcom/apple/android/music/storeapi/modelprivate/Request;Lcom/apple/android/music/storeapi/modelprivate/Response;Ljava/util/List;)Z", 1);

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
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            z10 = false;
        } else {
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                if (((p476xb.d) it.next()).type() == xb.d.c.SetStoreFront) {
                    z10 = true;
                }
            }
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}
