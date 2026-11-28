package p161Hb;

import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: Hb.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1926n implements InterfaceC21238q {
    @Override // p803oi.InterfaceC21238q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Request request = (Request) obj;
        Response response = (Response) obj2;
        List protocolActions = (List) obj3;
        C19981l.m26525g(request, "request");
        C19981l.m26525g(response, "response");
        C19981l.m26525g(protocolActions, "protocolActions");
        return Boolean.FALSE;
    }
}
