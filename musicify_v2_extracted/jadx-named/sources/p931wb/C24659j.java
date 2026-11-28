package p931wb;

import bi.C10085x;
import com.apple.android.music.storeapi.model.Account;
import com.apple.android.music.storeapi.model.responses.p1004private.DeviceLinkResultResponse;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Response;
import gi.AbstractC18775c;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import p035Bd.C0354c;
import p067D1.C0767v;
import p149Gj.C1731v;
import p149Gj.C1732w;
import p952xb.C25081a;
import p952xb.InterfaceC25084d;

/* JADX INFO: renamed from: wb.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C24659j implements InterfaceC25084d {

    /* JADX INFO: renamed from: a */
    public final long f84106a;

    /* JADX INFO: renamed from: b */
    public final String f84107b;

    /* JADX INFO: renamed from: c */
    public final String f84108c;

    /* JADX INFO: renamed from: d */
    public final String f84109d;

    /* JADX INFO: renamed from: e */
    public final String f84110e;

    /* JADX INFO: renamed from: wb.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends InterfaceC25084d.b {
        @Override // p952xb.InterfaceC25084d.b
        /* JADX INFO: renamed from: a */
        public final List<C24659j> mo19215a(Response response) {
            DeviceLinkResultResponse.Results results;
            DeviceLinkResultResponse.User user;
            String dsId;
            Long lM2968r;
            Pair<? extends String, ? extends Object> next;
            String str;
            Pair<? extends String, ? extends Object> next2;
            C10085x c10085x = C10085x.f36819a;
            try {
                DeviceLinkResultResponse deviceLinkResultResponseFromResponse = DeviceLinkResultResponse.INSTANCE.fromResponse(response);
                if (deviceLinkResultResponseFromResponse == null || (results = deviceLinkResultResponseFromResponse.getResults()) == null || (user = results.getUser()) == null || (dsId = user.getDsId()) == null || (lM2968r = C1731v.m2968r(dsId)) == null) {
                    return c10085x;
                }
                long jLongValue = lM2968r.longValue();
                String appleId = user.getAppleId();
                if (appleId == null || jLongValue == 0 || appleId.length() == 0) {
                    return c10085x;
                }
                Iterator<Pair<? extends String, ? extends Object>> it = response.getHeaders().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!C1732w.m2980y(next.getFirst(), AppleHeaderName.XSetAppleStoreFront, true));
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
                    } while (!C1732w.m2980y(next2.getFirst(), AppleHeaderName.XAppleRequestStoreFront, true));
                    Pair<? extends String, ? extends Object> pair2 = next2;
                    Object second2 = pair2 != null ? pair2.getSecond() : null;
                    str = second2 instanceof String ? (String) second2 : null;
                } else {
                    str = str2;
                }
                String firstName = user.getFirstName();
                String str3 = firstName == null ? "" : firstName;
                String lastName = user.getLastName();
                return C0354c.m568l(new C24659j(jLongValue, appleId, str3, lastName == null ? "" : lastName, str));
            } catch (Exception unused) {
                return c10085x;
            }
        }
    }

    public C24659j(long j10, String str, String str2, String str3, String str4) {
        this.f84106a = j10;
        this.f84107b = str;
        this.f84108c = str2;
        this.f84109d = str3;
        this.f84110e = str4;
    }

    @Override // p952xb.InterfaceC25084d
    /* JADX INFO: renamed from: a */
    public final Object mo19214a(C25081a c25081a, AbstractC18775c abstractC18775c) {
        Account account = new Account();
        account.setDsid(this.f84106a);
        account.setId(this.f84107b);
        account.setFirstName(this.f84108c);
        account.setLastName(this.f84109d);
        String str = this.f84110e;
        if (str == null) {
            str = "";
        }
        account.setStoreFront(str);
        account.setLastSigninTimestamp(new Long(System.currentTimeMillis()));
        C0767v.m1394e().m26791a().addAccount(account);
        return InterfaceC25084d.a.Success;
    }

    @Override // p952xb.InterfaceC25084d
    public final InterfaceC25084d.c type() {
        return InterfaceC25084d.c.DeviceLinkCreateAccount;
    }
}
