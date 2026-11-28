package Hb;

import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q implements p308oi.q {
    @Override // p308oi.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Request request = (Request) obj;
        Response response = (Response) obj2;
        List protocolActions = (List) obj3;
        kotlin.jvm.internal.l.g(request, "request");
        kotlin.jvm.internal.l.g(response, "response");
        kotlin.jvm.internal.l.g(protocolActions, "protocolActions");
        return Boolean.FALSE;
    }
}
