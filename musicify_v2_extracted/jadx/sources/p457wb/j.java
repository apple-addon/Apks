package p457wb;

import Bd.c;
import Gj.v;
import Gj.w;
import com.apple.android.music.storeapi.model.Account;
import com.apple.android.music.storeapi.model.responses.p000private.DeviceLinkResultResponse;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Response;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import p042bi.x;
import p476xb.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class j implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f82262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f82263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f82264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f82265d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f82266e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends d.b {
        @Override // xb.d.b
        public final List<j> a(Response response) {
            DeviceLinkResultResponse.Results results;
            DeviceLinkResultResponse.User user;
            String dsId;
            Long lR;
            Pair<? extends String, ? extends Object> next;
            String str;
            Pair<? extends String, ? extends Object> next2;
            x xVar = x.f36258a;
            try {
                DeviceLinkResultResponse deviceLinkResultResponseFromResponse = DeviceLinkResultResponse.INSTANCE.fromResponse(response);
                if (deviceLinkResultResponseFromResponse == null || (results = deviceLinkResultResponseFromResponse.getResults()) == null || (user = results.getUser()) == null || (dsId = user.getDsId()) == null || (lR = v.r(dsId)) == null) {
                    return xVar;
                }
                long jLongValue = lR.longValue();
                String appleId = user.getAppleId();
                if (appleId == null || jLongValue == 0 || appleId.length() == 0) {
                    return xVar;
                }
                Iterator<Pair<? extends String, ? extends Object>> it = response.getHeaders().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!w.y(next.getFirst(), AppleHeaderName.XSetAppleStoreFront, true));
                Pair<? extends String, ? extends Object> pair = next;
                Object second = pair != null ? pair.getSecond() : null;
                String str2 = second instanceof String ? (String) second : null;
                if (str2 == null) {
                    Iterator<Pair<? extends String, ? extends Object>> it2 = response.getHeaders().iterator();
                    do {
                        if (!it2.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it2.next();
                    } while (!w.y(next2.getFirst(), AppleHeaderName.XAppleRequestStoreFront, true));
                    Pair<? extends String, ? extends Object> pair2 = next2;
                    Object second2 = pair2 != null ? pair2.getSecond() : null;
                    str = second2 instanceof String ? (String) second2 : null;
                } else {
                    str = str2;
                }
                String firstName = user.getFirstName();
                String str3 = firstName == null ? "" : firstName;
                String lastName = user.getLastName();
                return c.l(new j(jLongValue, appleId, str3, lastName == null ? "" : lastName, str));
            } catch (Exception unused) {
                return xVar;
            }
        }
    }

    public j(long j10, String str, String str2, String str3, String str4) {
        this.f82262a = j10;
        this.f82263b = str;
        this.f82264c = str2;
        this.f82265d = str3;
        this.f82266e = str4;
    }

    @Override // p476xb.d
    public final Object a(p476xb.a aVar, p150gi.c cVar) {
        Account account = new Account();
        account.setDsid(this.f82262a);
        account.setId(this.f82263b);
        account.setFirstName(this.f82264c);
        account.setLastName(this.f82265d);
        String str = this.f82266e;
        if (str == null) {
            str = "";
        }
        account.setStoreFront(str);
        account.setLastSigninTimestamp(new Long(System.currentTimeMillis()));
        D1.v.e().a().addAccount(account);
        return d.a.Success;
    }

    @Override // p476xb.d
    public final d.c type() {
        return d.c.DeviceLinkCreateAccount;
    }
}
