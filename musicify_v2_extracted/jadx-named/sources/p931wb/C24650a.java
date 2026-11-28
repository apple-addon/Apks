package p931wb;

import android.util.Log;
import bi.C10085x;
import com.apple.android.music.storeapi.model.Account;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatus;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import com.google.gson.Gson;
import gi.AbstractC18775c;
import java.io.ByteArrayInputStream;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import p035Bd.C0354c;
import p067D1.C0767v;
import p149Gj.C1732w;
import p292Nj.C4060K;
import p326Pb.C4603e;
import p952xb.C25081a;
import p952xb.C25088h;
import p952xb.InterfaceC25084d;

/* JADX INFO: renamed from: wb.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C24650a implements InterfaceC25084d {

    /* JADX INFO: renamed from: a */
    public final Map<String, ? extends Object> f84066a;

    /* JADX INFO: renamed from: b */
    public final Map<String, ? extends Object> f84067b;

    /* JADX INFO: renamed from: c */
    public final Long f84068c;

    /* JADX INFO: renamed from: d */
    public final String f84069d;

    /* JADX INFO: renamed from: e */
    public String f84070e;

    /* JADX INFO: renamed from: f */
    public final String f84071f;

    /* JADX INFO: renamed from: g */
    public final String f84072g;

    /* JADX INFO: renamed from: h */
    public final SubscriptionStatus f84073h;

    /* JADX INFO: renamed from: i */
    public final String f84074i;

    /* JADX INFO: renamed from: wb.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends InterfaceC25084d.b {
        @Override // p952xb.InterfaceC25084d.b
        /* JADX INFO: renamed from: a */
        public final List<C24650a> mo19215a(Response response) {
            ByteArrayInputStream byteArrayInputStream;
            Map<String, Object> mapM6904e;
            Pair<? extends String, ? extends Object> next;
            Map map;
            Map map2;
            Pair<? extends String, ? extends Object> next2;
            String str = response.getHeaders().get(AppleHeaderName.ContentType);
            if (str == null || !C1732w.m2973E(str, AppleHeaderName.ContentTypeApplicationJson, true)) {
                byteArrayInputStream = new ByteArrayInputStream(response.getBody());
            } else {
                byteArrayInputStream = null;
            }
            if (byteArrayInputStream != null) {
                try {
                    mapM6904e = C4603e.m6904e(byteArrayInputStream);
                } catch (Exception unused) {
                    List<InterfaceC25084d.b> list = C25088h.f85603a;
                    List<InterfaceC25084d.b> list2 = C25088h.f85603a;
                    mapM6904e = null;
                }
                if (mapM6904e != null && mapM6904e.containsKey("set-current-user")) {
                    Object obj = mapM6904e.get("set-current-user");
                    if (!(obj instanceof Map)) {
                        obj = null;
                    }
                    mapM6904e = (Map) obj;
                }
            } else {
                mapM6904e = null;
            }
            C10085x c10085x = C10085x.f36819a;
            if (mapM6904e != null && !mapM6904e.isEmpty()) {
                Object obj2 = mapM6904e.get("dsPersonId");
                if (!(obj2 instanceof String)) {
                    obj2 = null;
                }
                String str2 = (String) obj2;
                Long lValueOf = str2 != null ? Long.valueOf(Long.parseLong(str2)) : null;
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
                String str3 = second instanceof String ? (String) second : null;
                if (str3 == null) {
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
                    str3 = second2 instanceof String ? (String) second2 : null;
                }
                String str4 = str3;
                Object obj3 = mapM6904e.get("xToken");
                if (!(obj3 instanceof String)) {
                    obj3 = null;
                }
                String str5 = (String) obj3;
                if (str5 == null) {
                    Object obj4 = mapM6904e.get("passwordToken");
                    if (!(obj4 instanceof String)) {
                        obj4 = null;
                    }
                    str5 = (String) obj4;
                }
                String str6 = str5;
                Object obj5 = mapM6904e.get(AccountProperties.Flags);
                if (!(obj5 instanceof Map)) {
                    obj5 = null;
                }
                Map map3 = (Map) obj5;
                String json = map3 != null ? new Gson().toJson(map3) : null;
                Object obj6 = mapM6904e.get("accountInfo");
                if (!(obj6 instanceof Map)) {
                    obj6 = null;
                }
                Map map4 = (Map) obj6;
                if (map4 == null) {
                    Object obj7 = mapM6904e.get("set-current-user");
                    if (!(obj7 instanceof Map)) {
                        obj7 = null;
                    }
                    Map map5 = (Map) obj7;
                    if (map5 != null) {
                        Object obj8 = map5.get("accountInfo");
                        if (!(obj8 instanceof Map)) {
                            obj8 = null;
                        }
                        map4 = (Map) obj8;
                    }
                    map = map4;
                    map2 = map5;
                } else {
                    map = map4;
                    map2 = null;
                }
                Object obj9 = mapM6904e.get(AccountProperties.PrivacyAcknowledgement);
                String json2 = new Gson().toJson((Map) (obj9 instanceof Map ? obj9 : null));
                SubscriptionStatus subscriptionStatus = (SubscriptionStatus) new Gson().fromJson(new Gson().toJsonTree(mapM6904e.get("subscriptionStatus")), SubscriptionStatus.class);
                if (map != null) {
                    return C0354c.m568l(new C24650a(map, map2, lValueOf, str4, str6, json, json2, subscriptionStatus));
                }
            }
            return c10085x;
        }
    }

    public C24650a() {
        this(null, null, null, null, null, null, null, null);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001d  */
    /* JADX WARN: Code duplicated, block: B:12:0x0027  */
    /* JADX WARN: Code duplicated, block: B:14:0x002b  */
    /* JADX WARN: Code duplicated, block: B:16:0x002e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0045 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0047  */
    /* JADX WARN: Code duplicated, block: B:27:0x004f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:39:0x006e A[PHI: r6
      0x006e: PHI (r6v3 java.lang.Long) = (r6v0 java.lang.Long), (r6v6 java.lang.Long) binds: [B:41:0x0075, B:38:0x006c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x0073  */
    /* JADX WARN: Code duplicated, block: B:43:0x0078 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x007a  */
    /* JADX WARN: Code duplicated, block: B:46:0x0082  */
    /* JADX WARN: Code duplicated, block: B:48:0x0086  */
    /* JADX WARN: Code duplicated, block: B:50:0x0089  */
    /* JADX WARN: Code duplicated, block: B:51:0x008e  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:87:0x00ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:91:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:9:0x001b A[DONT_INVERT] */
    @Override // p952xb.InterfaceC25084d
    /* JADX INFO: renamed from: a */
    public final Object mo19214a(C25081a c25081a, AbstractC18775c abstractC18775c) {
        String str;
        Object obj;
        String str2;
        Object obj2;
        Long l;
        Long l10;
        long jLongValue;
        Object obj3;
        Map map;
        String str3;
        String str4;
        Account account = new Account();
        Map<String, ? extends Object> map2 = this.f84066a;
        String str5 = null;
        if (map2 != null) {
            Object obj4 = map2.get("appleId");
            if (!(obj4 instanceof String)) {
                obj4 = null;
            }
            str = (String) obj4;
            if (str == null) {
                if (map2 != null) {
                    obj = map2.get("accountName");
                    if (!(obj instanceof String)) {
                        obj = null;
                    }
                    str = (String) obj;
                } else {
                    str = null;
                }
                if (str == null) {
                    str = "";
                }
            }
        } else {
            if (map2 != null) {
                obj = map2.get("accountName");
                if (!(obj instanceof String)) {
                    obj = null;
                }
                str = (String) obj;
            } else {
                str = null;
            }
            if (str == null) {
                str = "";
            }
        }
        account.setId(str);
        Map<String, ? extends Object> map3 = this.f84067b;
        if (map2 != null) {
            Object obj5 = map2.get("creditDisplay");
            if (!(obj5 instanceof String)) {
                obj5 = null;
            }
            str2 = (String) obj5;
            if (str2 == null) {
                if (map3 != null) {
                    obj2 = map3.get("creditDisplay");
                    if (!(obj2 instanceof String)) {
                        obj2 = null;
                    }
                    str2 = (String) obj2;
                } else {
                    str2 = null;
                }
                if (str2 == null) {
                    str2 = "";
                }
            }
        } else {
            if (map3 != null) {
                obj2 = map3.get("creditDisplay");
                if (!(obj2 instanceof String)) {
                    obj2 = null;
                }
                str2 = (String) obj2;
            } else {
                str2 = null;
            }
            if (str2 == null) {
                str2 = "";
            }
        }
        account.setCreditString(str2);
        if (map2 != null) {
            Object obj6 = map2.get("dsPersonId");
            if (!(obj6 instanceof Long)) {
                obj6 = null;
            }
            l = (Long) obj6;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                l = this.f84068c;
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    if (map3 != null) {
                        obj3 = map3.get("dsPersonId");
                        if (!(obj3 instanceof Long)) {
                            obj3 = null;
                        }
                        l10 = (Long) obj3;
                    } else {
                        l10 = null;
                    }
                    if (l10 != null) {
                        jLongValue = l10.longValue();
                    } else {
                        jLongValue = 0;
                    }
                }
            }
        } else {
            l = this.f84068c;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                if (map3 != null) {
                    obj3 = map3.get("dsPersonId");
                    if (!(obj3 instanceof Long)) {
                        obj3 = null;
                    }
                    l10 = (Long) obj3;
                } else {
                    l10 = null;
                }
                if (l10 != null) {
                    jLongValue = l10.longValue();
                } else {
                    jLongValue = 0;
                }
            }
        }
        account.setDsid(jLongValue);
        if (map2 != null) {
            Object obj7 = map2.get("address");
            if (!(obj7 instanceof Map)) {
                obj7 = null;
            }
            map = (Map) obj7;
        } else {
            map = null;
        }
        if (map != null) {
            Object obj8 = map.get(AccountProperties.FirstName);
            if (!(obj8 instanceof String)) {
                obj8 = null;
            }
            str3 = (String) obj8;
            if (str3 == null) {
                str3 = "";
            }
        } else {
            str3 = "";
        }
        account.setFirstName(str3);
        if (map != null) {
            Object obj9 = map.get(AccountProperties.LastName);
            if (!(obj9 instanceof String)) {
                obj9 = null;
            }
            str4 = (String) obj9;
            if (str4 == null) {
                str4 = "";
            }
        } else {
            str4 = "";
        }
        account.setLastName(str4);
        String str6 = this.f84069d;
        if (str6 == null) {
            str6 = "";
        }
        account.setStoreFront(str6);
        if (this.f84070e == null) {
            if (map3 != null) {
                Object obj10 = map3.get("xToken");
                if (!(obj10 instanceof String)) {
                    obj10 = null;
                }
                String str7 = (String) obj10;
                if (str7 != null) {
                    str5 = str7;
                } else if (map3 != null) {
                    Object obj11 = map3.get("passwordToken");
                    str5 = (String) (obj11 instanceof String ? obj11 : null);
                }
            } else if (map3 != null) {
                Object obj12 = map3.get("passwordToken");
                str5 = (String) (obj12 instanceof String ? obj12 : null);
            }
            this.f84070e = str5;
        }
        String str8 = this.f84070e;
        if (str8 != null) {
            account.setxToken(C0767v.m1394e().m26794f(), str8);
        }
        String str9 = this.f84071f;
        if (str9 == null) {
            str9 = "";
        }
        account.setAccountFlagsJson(str9);
        String str10 = this.f84072g;
        account.setPrivacyAcknowledgement(str10 != null ? str10 : "");
        account.setSubscriptionStatus(this.f84073h);
        account.setLastSigninTimestamp(new Long(System.currentTimeMillis()));
        if (account.getDsid() == 0 || account.getId().length() <= 0) {
            C4060K.m6151c(Log.i(this.f84074i, "Account not valid " + account));
        } else {
            account.toString();
            C0767v.m1394e().m26791a().addAccount(account);
            C0767v.m1394e().m26791a().markActive(account);
        }
        return InterfaceC25084d.a.Success;
    }

    @Override // p952xb.InterfaceC25084d
    public final InterfaceC25084d.c type() {
        return InterfaceC25084d.c.CreateAccount;
    }

    public C24650a(Map<String, ? extends Object> map, Map<String, ? extends Object> map2, Long l, String str, String str2, String str3, String str4, SubscriptionStatus subscriptionStatus) {
        this.f84066a = map;
        this.f84067b = map2;
        this.f84068c = l;
        this.f84069d = str;
        this.f84070e = str2;
        this.f84071f = str3;
        this.f84072g = str4;
        this.f84073h = subscriptionStatus;
        this.f84074i = C24650a.class.getSimpleName();
    }
}
