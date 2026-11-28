package p457wb;

import Bd.c;
import D1.v;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import java.util.List;
import java.util.Objects;
import p042bi.x;
import p476xb.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class k implements d {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends d.b {
        @Override // xb.d.b
        public final List<d> a(Response response) {
            String str;
            return (response.getStatusCode() == 403 && (str = response.getHeaders().get(AppleHeaderName.XAppleFPDIAction)) != null && str.equalsIgnoreCase("RP")) ? c.l(new k()) : x.f36258a;
        }
    }

    @Override // p476xb.d
    public final Object a(p476xb.a aVar, p150gi.c cVar) {
        int i10 = aVar.f83731c;
        Request request = aVar.f83729a;
        Objects.toString(request.getUri());
        v.e().h().f64314e.close();
        v.e().h().f64313d.close();
        request.getHeaders().set(AppleHeaderName.XAppleFPDIRetryCount, new Integer(aVar.f83731c));
        return d.a.ReExecute;
    }

    @Override // p476xb.d
    public final d.c type() {
        return d.c.FpdiExpiredSession;
    }
}
