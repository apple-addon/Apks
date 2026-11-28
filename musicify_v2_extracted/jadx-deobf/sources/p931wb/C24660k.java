package p931wb;

import bi.C10085x;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import gi.AbstractC18775c;
import java.util.List;
import java.util.Objects;
import p035Bd.C0354c;
import p067D1.C0767v;
import p952xb.C25081a;
import p952xb.InterfaceC25084d;

/* JADX INFO: renamed from: wb.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C24660k implements InterfaceC25084d {

    /* JADX INFO: renamed from: wb.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends InterfaceC25084d.b {
        @Override // p952xb.InterfaceC25084d.b
        /* JADX INFO: renamed from: a */
        public final List<InterfaceC25084d> mo19215a(Response response) {
            String str;
            return (response.getStatusCode() == 403 && (str = response.getHeaders().get(AppleHeaderName.XAppleFPDIAction)) != null && str.equalsIgnoreCase("RP")) ? C0354c.m568l(new C24660k()) : C10085x.f36819a;
        }
    }

    @Override // p952xb.InterfaceC25084d
    /* JADX INFO: renamed from: a */
    public final Object mo19214a(C25081a c25081a, AbstractC18775c abstractC18775c) {
        int i10 = c25081a.f85585c;
        Request request = c25081a.f85583a;
        Objects.toString(request.getUri());
        C0767v.m1394e().m26796h().f65956e.close();
        C0767v.m1394e().m26796h().f65955d.close();
        request.getHeaders().set(AppleHeaderName.XAppleFPDIRetryCount, new Integer(c25081a.f85585c));
        return InterfaceC25084d.a.ReExecute;
    }

    @Override // p952xb.InterfaceC25084d
    public final InterfaceC25084d.c type() {
        return InterfaceC25084d.c.FpdiExpiredSession;
    }
}
