package p457wb;

import Bd.c;
import D1.v;
import com.apple.android.music.storeapi.model.Account;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import com.apple.mediaservices.amsuikit.pageview.MVPDLinkQueryParameters;
import java.util.List;
import java.util.Map;
import p042bi.x;
import p476xb.d;
import p476xb.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class z implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f82296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f82297b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends d.b {
        @Override // xb.d.b
        public final List<d> a(Response response) {
            Map<String, Object> mapA = e.a(response);
            Object obj = mapA != null ? mapA.get("set-auth-token") : null;
            Map map = obj instanceof Map ? (Map) obj : null;
            Object obj2 = map != null ? map.get(AccountProperties.DSID) : null;
            Long l = obj2 instanceof Long ? (Long) obj2 : null;
            Object obj3 = map != null ? map.get(MVPDLinkQueryParameters.TOKEN) : null;
            String str = obj3 instanceof String ? (String) obj3 : null;
            if (l == null || str == null) {
                return x.f36258a;
            }
            long jLongValue = l.longValue();
            z zVar = new z();
            zVar.f82296a = jLongValue;
            zVar.f82297b = str;
            return c.l(zVar);
        }
    }

    @Override // p476xb.d
    public final Object a(p476xb.a aVar, p150gi.c cVar) {
        Account account = v.e().a().account(this.f82296a);
        if (account != null) {
            account.setxToken(v.e().f(), this.f82297b);
            v.e().a().addAccount(account);
        }
        return d.a.Success;
    }

    @Override // p476xb.d
    public final d.c type() {
        return d.c.SetXToken;
    }
}
