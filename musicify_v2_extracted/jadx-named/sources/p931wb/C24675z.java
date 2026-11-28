package p931wb;

import bi.C10085x;
import com.apple.android.music.storeapi.model.Account;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import com.apple.mediaservices.amsuikit.pageview.MVPDLinkQueryParameters;
import gi.AbstractC18775c;
import java.util.List;
import java.util.Map;
import p035Bd.C0354c;
import p067D1.C0767v;
import p952xb.C25081a;
import p952xb.C25085e;
import p952xb.InterfaceC25084d;

/* JADX INFO: renamed from: wb.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C24675z implements InterfaceC25084d {

    /* JADX INFO: renamed from: a */
    public long f84140a;

    /* JADX INFO: renamed from: b */
    public String f84141b;

    /* JADX INFO: renamed from: wb.z$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends InterfaceC25084d.b {
        @Override // p952xb.InterfaceC25084d.b
        /* JADX INFO: renamed from: a */
        public final List<InterfaceC25084d> mo19215a(Response response) {
            Map<String, Object> mapM31180a = C25085e.m31180a(response);
            Object obj = mapM31180a != null ? mapM31180a.get("set-auth-token") : null;
            Map map = obj instanceof Map ? (Map) obj : null;
            Object obj2 = map != null ? map.get(AccountProperties.DSID) : null;
            Long l = obj2 instanceof Long ? (Long) obj2 : null;
            Object obj3 = map != null ? map.get(MVPDLinkQueryParameters.TOKEN) : null;
            String str = obj3 instanceof String ? (String) obj3 : null;
            if (l == null || str == null) {
                return C10085x.f36819a;
            }
            long jLongValue = l.longValue();
            C24675z c24675z = new C24675z();
            c24675z.f84140a = jLongValue;
            c24675z.f84141b = str;
            return C0354c.m568l(c24675z);
        }
    }

    @Override // p952xb.InterfaceC25084d
    /* JADX INFO: renamed from: a */
    public final Object mo19214a(C25081a c25081a, AbstractC18775c abstractC18775c) {
        Account account = C0767v.m1394e().m26791a().account(this.f84140a);
        if (account != null) {
            account.setxToken(C0767v.m1394e().m26794f(), this.f84141b);
            C0767v.m1394e().m26791a().addAccount(account);
        }
        return InterfaceC25084d.a.Success;
    }

    @Override // p952xb.InterfaceC25084d
    public final InterfaceC25084d.c type() {
        return InterfaceC25084d.c.SetXToken;
    }
}
