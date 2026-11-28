package p097e7;

import Ba.W;
import Bh.b;
import D1.v;
import E1.M;
import Gj.A;
import Gj.w;
import Nj.K;
import android.util.Log;
import com.apple.android.music.storeapi.model.Account;
import com.apple.android.music.storeapi.modelprivate.DeviceStoreKeys;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.apple.mediaservices.amskit.accounts.AccountIdentity;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import com.apple.mediaservices.amskit.accounts.Cookie;
import com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage;
import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.datastorage.AMSAny;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import fk.F;
import fk.L;
import fk.o0;
import gk.AbstractC5005c;
import gk.B;
import gk.l;
import gk.m;
import gk.y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.G;
import p020ai.q;
import p020ai.r;
import p020ai.z;
import p042bi.p;
import p150gi.c;
import p203jb.i;
import p476xb.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements IBasicAccountProviderStorage {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57146a = e.class.getSimpleName();

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.bootstrapper.amskit.BasicAccountProvider", f = "BasicAccountProvider.kt", l = {67}, m = "saveNewAccount")
    public static final class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public e f57147a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Account f57148b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f57149c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f57151e;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f57149c = obj;
            this.f57151e |= Integer.MIN_VALUE;
            return e.this.saveNewAccount(null, this);
        }
    }

    public static String a(l lVar) {
        B b10 = lVar instanceof B ? (B) lVar : null;
        if (b10 != null) {
            return b10.d();
        }
        return null;
    }

    @Override // com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage
    /* JADX INFO: renamed from: addCookieForAccount-v3sQxsQ */
    public final Object mo199addCookieForAccountv3sQxsQ(long j10, String str, Cookie cookie, Continuation<? super Unit> continuation) {
        M.u(10, j10);
        cookie.getExpirationTimePoint();
        cookie.toString();
        String domain = w.E(cookie.getDomain(), ".", false) ? Gj.B.m0(1, cookie.getDomain()) : cookie.getDomain();
        jk.l.a aVar = new jk.l.a();
        String name = cookie.getName();
        kotlin.jvm.internal.l.g(name, "name");
        if (!kotlin.jvm.internal.l.c(A.k0(name).toString(), name)) {
            throw new IllegalArgumentException("name is not trimmed");
        }
        aVar.f61424a = name;
        String value = cookie.getValue();
        kotlin.jvm.internal.l.g(value, "value");
        if (!kotlin.jvm.internal.l.c(A.k0(value).toString(), value)) {
            throw new IllegalArgumentException("value is not trimmed");
        }
        aVar.f61425b = value;
        kotlin.jvm.internal.l.g(domain, "domain");
        String strK = b.k(domain);
        if (strK == null) {
            throw new IllegalArgumentException("unexpected domain: ".concat(domain));
        }
        aVar.f61427d = strK;
        String path = cookie.getPath();
        kotlin.jvm.internal.l.g(path, "path");
        if (!w.E(path, "/", false)) {
            throw new IllegalArgumentException("path must start with '/'");
        }
        aVar.f61428e = path;
        Long expirationTimePoint = cookie.getExpirationTimePoint();
        if (expirationTimePoint != null) {
            long jLongValue = expirationTimePoint.longValue();
            if (jLongValue <= 0) {
                jLongValue = Long.MIN_VALUE;
            }
            if (jLongValue > 253402300799999L) {
                jLongValue = 253402300799999L;
            }
            aVar.f61426c = jLongValue;
            aVar.f61430g = true;
        }
        if (cookie.isSecureOnly()) {
            aVar.f61429f = true;
        }
        jk.l lVarA = aVar.a();
        lVarA.toString();
        v.e().e().setCookieFromHeaderValue(lVarA.toString(), j10);
        return Unit.f62964a;
    }

    @Override // com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage
    public final Object getAccounts(Continuation<? super List<MediaAccount>> continuation) throws Exception {
        String strValueForKey = v.e().f().valueForKey(DeviceStoreKeys.StoreFrontIdentifier);
        List<Account> listAccounts = v.e().a().accounts();
        ArrayList arrayList = new ArrayList(p.A(listAccounts, 10));
        for (Account account : listAccounts) {
            if (account.getDsid() == 0 || account.getStoreFront().length() == 0) {
                account.setStoreFront(strValueForKey == null ? account.getStoreFront() : strValueForKey);
            }
            String accountClientIdentifier = p097e7.a.f57123b.getAccountClientIdentifier();
            kotlin.jvm.internal.l.f(accountClientIdentifier, "getAccountClientIdentifier(...)");
            boolean z10 = account.getDsid() == 0;
            MediaAccount mediaAccount = new MediaAccount(z10 ? AccountIdentity.INSTANCE.local() : new AccountIdentity(account.getAltDsid(), account.getDsid(), account.getId(), null), account.getGuid(), AMSAnyMap.INSTANCE.fromJson("{}").getOrThrow());
            mediaAccount.setIsActive(z10 ? false : account.getActive(), accountClientIdentifier);
            mediaAccount.setIsLocal(z10, accountClientIdentifier);
            mediaAccount.setStorefront(kotlin.jvm.internal.l.c(account.getStoreFront(), "") ? null : account.getStoreFront(), accountClientIdentifier);
            AMSAny.Companion companion = AMSAny.INSTANCE;
            mediaAccount.setProperty(AccountProperties.Credits, companion.fromJson(m.c(account.getCreditString()).toString()).getOrThrow());
            mediaAccount.setProperty(AccountProperties.LastName, companion.fromJson(m.c(account.getLastName()).toString()).getOrThrow());
            mediaAccount.setProperty(AccountProperties.FirstName, companion.fromJson(m.c(account.getFirstName()).toString()).getOrThrow());
            mediaAccount.setProperty(AccountProperties.Flags, companion.fromJson(account.getAccountFlagsJson()).getOrThrow());
            mediaAccount.setProperty(AccountProperties.PrivacyAcknowledgement, account.getPrivacyAcknowledgement().length() == 0 ? new AMSAny() : companion.fromJson(account.getPrivacyAcknowledgement()).getOrThrow());
            mediaAccount.setProperty(AccountProperties.PasswordToken, companion.fromJson(m.c(account.getxToken(v.e().f())).toString()).getOrThrow());
            if (account.getMergedPrivacyAcknowledgement()) {
                mediaAccount.setProperty(AccountProperties.MergedPrivacyAcknowledgement, companion.fromJson(m.a(Boolean.valueOf(account.getMergedPrivacyAcknowledgement())).toString()).getOrThrow());
            }
            if (account.getContinuationKeyToken().length() > 0) {
                mediaAccount.setProperty(AccountProperties.ContinuationKeyToken, companion.fromJson(m.c(account.getContinuationKeyToken()).toString()).getOrThrow());
            }
            if (account.getIdmsAuthToken().length() > 0) {
                mediaAccount.setProperty("com.apple.gs.idms.auth", companion.fromJson(m.c(account.getIdmsAuthToken()).toString()).getOrThrow());
            }
            if (account.getIdmsHeartbeatToken().length() > 0) {
                mediaAccount.setProperty(AccountProperties.HeartBeatToken, companion.fromJson(m.c(account.getIdmsHeartbeatToken()).toString()).getOrThrow());
            }
            if (account.getIdmsPersonalEmailToken().length() > 0) {
                mediaAccount.setProperty("com.apple.gs.idms.pet", companion.fromJson(m.c(account.getIdmsPersonalEmailToken()).toString()).getOrThrow());
            }
            if (account.getLastLivenessTimestamp() != 0) {
                mediaAccount.setProperty(AccountProperties.LastLivenessTimestamp, companion.fromJson(Long.toUnsignedString(account.getLastLivenessTimestamp())).getOrThrow());
            }
            if (!z10) {
                gk.e eVar = new gk.e();
                eVar.a(m.c(accountClientIdentifier));
                Unit unit = Unit.f62964a;
                mediaAccount.setProperty(AccountProperties.ActiveIdentifiers, companion.fromJson(eVar.b().toString()).getOrThrow());
            }
            mediaAccount.takeModifiedProperties();
            arrayList.add(mediaAccount);
        }
        ArrayList arrayList2 = new ArrayList(p.A(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(M.u(10, ((MediaAccount) it.next()).getIdentity().m198getDsidsVKNKU()) + ", ");
        }
        arrayList2.toString();
        return arrayList;
    }

    @Override // com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage
    /* JADX INFO: renamed from: getCookieForAccount-4PLdz1A */
    public final Object mo200getCookieForAccount4PLdz1A(long j10, Continuation<? super List<Cookie>> continuation) {
        List<com.apple.android.music.storeapi.model.Cookie> listAllCookiesForUser = v.e().e().allCookiesForUser(j10);
        M.u(10, j10);
        List<com.apple.android.music.storeapi.model.Cookie> list = listAllCookiesForUser;
        ArrayList arrayList = new ArrayList(p.A(list, 10));
        for (com.apple.android.music.storeapi.model.Cookie cookie : list) {
            arrayList.add(cookie.getName() + "=" + cookie.getValue() + ", ");
        }
        arrayList.toString();
        ArrayList arrayList2 = new ArrayList(p.A(list, 10));
        for (com.apple.android.music.storeapi.model.Cookie cookie2 : list) {
            if (cookie2.expired()) {
                M.u(10, j10);
                cookie2.toString();
            }
            arrayList2.add(new Cookie(cookie2.getName(), cookie2.getValue(), cookie2.getDomain(), cookie2.getPath(), cookie2.getExpiration() == Long.MAX_VALUE ? null : new Long(cookie2.getExpiration()), cookie2.getSecure(), cookie2.getDiscard()));
        }
        return arrayList2;
    }

    @Override // com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage
    public final Object removeAccount(String str, Continuation<? super Unit> continuation) {
        Account account = v.e().a().account(Long.parseLong(str));
        if (account != null) {
            account.toString();
            v.e().a().removeAccount(account);
        }
        return Unit.f62964a;
    }

    @Override // com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage
    /* JADX INFO: renamed from: removeAllCookieForAccount-4PLdz1A */
    public final Object mo201removeAllCookieForAccount4PLdz1A(long j10, Continuation<? super Unit> continuation) {
        M.u(10, j10);
        v.e().e().clear(j10);
        return Unit.f62964a;
    }

    @Override // com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage
    /* JADX INFO: renamed from: removeCookieForAccount-E0BElUM */
    public final Object mo202removeCookieForAccountE0BElUM(long j10, String str, Continuation<? super Unit> continuation) {
        M.u(10, j10);
        v.e().e().removeCookieByName(str, j10);
        return Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0128  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage
    public final Object saveNewAccount(MediaAccount mediaAccount, Continuation<? super Unit> continuation) throws Exception {
        a aVar;
        Account account;
        Object objA;
        Boolean bool;
        Object objA2;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f57151e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f57151e = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f57149c;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f57151e;
        if (i11 == 0) {
            r.b(obj);
            Objects.toString(mediaAccount);
            p097e7.a.C0669a c0669a = p097e7.a.f57123b;
            String accountClientIdentifier = c0669a.getAccountClientIdentifier();
            kotlin.jvm.internal.l.f(accountClientIdentifier, "getAccountClientIdentifier(...)");
            kotlin.jvm.internal.l.g(mediaAccount, "<this>");
            account = new Account();
            account.setGuid(mediaAccount.getIdentifier());
            account.setAltDsid(mediaAccount.getIdentity().getAltDSID());
            account.setDsid(mediaAccount.getIdentity().m198getDsidsVKNKU());
            account.setId(mediaAccount.getIdentity().getUsername());
            account.setActive(mediaAccount.getIsActive(accountClientIdentifier));
            account.setCreditString(mediaAccount.getProperty(AccountProperties.Credits).toString());
            account.setFirstName(mediaAccount.getProperty(AccountProperties.FirstName).toString());
            account.setLastName(mediaAccount.getProperty(AccountProperties.LastName).toString());
            String storefront = mediaAccount.getStorefront(accountClientIdentifier);
            if (storefront == null) {
                storefront = "";
            }
            account.setStoreFront(storefront);
            account.setAccountFlagsJson(AMSAny.toJson$default(mediaAccount.getProperty(AccountProperties.Flags), null, 1, null));
            account.setPrivacyAcknowledgement(AMSAny.toJson$default(mediaAccount.getProperty(AccountProperties.PrivacyAcknowledgement), null, 1, null));
            AMSAny property = mediaAccount.getProperty(AccountProperties.MergedPrivacyAcknowledgement);
            kotlin.jvm.internal.l.g(property, "<this>");
            try {
                objA = AbstractC5005c.f58899d.e(AMSAny.toJson$default(property, null, 1, null));
            } catch (Throwable th2) {
                objA = r.a(th2);
            }
            if (objA instanceof q.a) {
                objA = null;
            }
            l lVar = (l) objA;
            if (lVar == null) {
                bool = null;
            } else {
                B b10 = lVar instanceof B ? (B) lVar : null;
                if (b10 != null) {
                    F f10 = m.f58931a;
                    String strD = b10 instanceof gk.w ? null : b10.d();
                    if (strD != null) {
                        String lowerCase = strD.toLowerCase(Locale.ROOT);
                        kotlin.jvm.internal.l.f(lowerCase, "toLowerCase(...)");
                        if (lowerCase.equals("true")) {
                            bool = Boolean.TRUE;
                        } else if (lowerCase.equals("false")) {
                            bool = Boolean.FALSE;
                        } else {
                            bool = null;
                        }
                    } else {
                        bool = null;
                    }
                } else {
                    bool = null;
                }
            }
            account.setMergedPrivacyAcknowledgement(bool != null ? bool.booleanValue() : false);
            AMSAny property2 = mediaAccount.getProperty(AccountProperties.LastLivenessTimestamp);
            kotlin.jvm.internal.l.g(property2, "<this>");
            try {
                objA2 = AbstractC5005c.f58899d.e(AMSAny.toJson$default(property2, null, 1, null));
            } catch (Throwable th3) {
                objA2 = r.a(th3);
            }
            if (objA2 instanceof q.a) {
                objA2 = null;
            }
            l lVar2 = (l) objA2;
            z zVarA = lVar2 != null ? p118f7.a.a(lVar2) : null;
            account.m163setLastLivenessTimestampVKZWuLQ(zVarA != null ? zVarA.f29130a : 0L);
            account.setxToken(v.e().f(), mediaAccount.getProperty(AccountProperties.PasswordToken).toString());
            v.e().a().addAccount(account);
            String accountClientIdentifier2 = c0669a.getAccountClientIdentifier();
            kotlin.jvm.internal.l.f(accountClientIdentifier2, "getAccountClientIdentifier(...)");
            String storefront2 = mediaAccount.getStorefront(accountClientIdentifier2);
            if (storefront2 != null) {
                Request request = new Request.Builder().build();
                new Response();
                kotlin.jvm.internal.l.g(request, "request");
                aVar.f57147a = this;
                aVar.f57148b = account;
                aVar.f57151e = 1;
                v.e().f().setValueForKey(DeviceStoreKeys.StoreFrontIdentifier, storefront2);
                Account accountActiveAccount = v.e().a().activeAccount();
                if (accountActiveAccount != null) {
                    accountActiveAccount.setStoreFront(storefront2);
                    v.e().a().addAccount(accountActiveAccount);
                }
                i.f61050a.getClass();
                i.a();
                if (d.a.Success == aVar2) {
                    return aVar2;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Account account2 = aVar.f57148b;
            e eVar = aVar.f57147a;
            r.b(obj);
            account = account2;
            this = eVar;
        }
        String str = this.f57146a;
        Objects.toString(account);
        return Unit.f62964a;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage
    public final Object updateAccount(String str, AccountIdentity accountIdentity, AMSAnyMap aMSAnyMap, Continuation<? super Unit> continuation) {
        Object objB;
        l lVar;
        String strD;
        M.u(10, accountIdentity.m198getDsidsVKNKU());
        AMSAnyMap.toJson$default(aMSAnyMap, null, 1, null);
        Account account = v.e().a().account(accountIdentity.m198getDsidsVKNKU());
        if (account != null) {
            account.toString();
            AbstractC5005c.a aVar = AbstractC5005c.f58899d;
            String json$default = AMSAnyMap.toJson$default(aMSAnyMap, null, 1, null);
            try {
                aVar.getClass();
                objB = aVar.b(new L(o0.f58340a, l.Companion.serializer()), json$default);
            } catch (Exception e10) {
                G.f62970a.b(Map.class).i();
                e10.getMessage();
                objB = null;
            }
            Map map = (Map) objB;
            if (map == null) {
                return Unit.f62964a;
            }
            int i10 = 0;
            for (Map.Entry entry : map.entrySet()) {
                String str2 = (String) entry.getKey();
                switch (str2.hashCode()) {
                    case -1459599807:
                        if (str2.equals(AccountProperties.LastName)) {
                            account.getLastName();
                            l it = (l) entry.getValue();
                            kotlin.jvm.internal.l.g(it, "it");
                            String strA = a((l) entry.getValue());
                            if (strA != null) {
                                Objects.toString(entry.getKey());
                                account.setLastName(strA);
                                Unit unit = Unit.f62964a;
                            } else {
                                Objects.toString(entry.getKey());
                            }
                        } else {
                            i10++;
                            K.c(Log.i(this.f57146a, G4.A.b(entry.getKey(), "updateAccount() Skip ")));
                        }
                        break;
                    case -1286343797:
                        if (str2.equals(AccountProperties.Storefronts)) {
                            l lVar2 = (l) entry.getValue();
                            y yVar = lVar2 instanceof y ? (y) lVar2 : null;
                            String strA2 = (yVar == null || (lVar = (l) yVar.get(p097e7.a.f57123b.getAccountClientIdentifier())) == null) ? null : a(lVar);
                            account.getStoreFront();
                            l it2 = (l) entry.getValue();
                            kotlin.jvm.internal.l.g(it2, "it");
                            if (strA2 != null) {
                                Objects.toString(entry.getKey());
                                account.setStoreFront(strA2);
                                Unit unit2 = Unit.f62964a;
                            } else {
                                Objects.toString(entry.getKey());
                            }
                            if (strA2 != null && accountIdentity.m198getDsidsVKNKU() == 0) {
                                v.e().f().setValueForKey(DeviceStoreKeys.StoreFrontIdentifier, strA2);
                                i.f61050a.getClass();
                                i.a();
                            }
                        } else {
                            i10++;
                            K.c(Log.i(this.f57146a, G4.A.b(entry.getKey(), "updateAccount() Skip ")));
                        }
                        break;
                    case -1115857582:
                        if (str2.equals(AccountProperties.PrivacyAcknowledgement)) {
                            account.getPrivacyAcknowledgement();
                            l it3 = (l) entry.getValue();
                            kotlin.jvm.internal.l.g(it3, "it");
                            l lVar3 = (l) entry.getValue();
                            y yVar2 = lVar3 instanceof y ? (y) lVar3 : null;
                            String string = yVar2 != null ? yVar2.toString() : null;
                            if (string != null) {
                                Objects.toString(entry.getKey());
                                account.setPrivacyAcknowledgement(string);
                                Unit unit3 = Unit.f62964a;
                            } else {
                                Objects.toString(entry.getKey());
                            }
                        } else {
                            i10++;
                            K.c(Log.i(this.f57146a, G4.A.b(entry.getKey(), "updateAccount() Skip ")));
                        }
                        break;
                    case -905271533:
                        if (str2.equals(AccountProperties.AltDSID)) {
                            account.getAltDsid();
                            l it4 = (l) entry.getValue();
                            kotlin.jvm.internal.l.g(it4, "it");
                            String strA3 = a((l) entry.getValue());
                            if (strA3 != null) {
                                Objects.toString(entry.getKey());
                                account.setAltDsid(strA3);
                                Unit unit4 = Unit.f62964a;
                            } else {
                                Objects.toString(entry.getKey());
                            }
                        } else {
                            i10++;
                            K.c(Log.i(this.f57146a, G4.A.b(entry.getKey(), "updateAccount() Skip ")));
                        }
                        break;
                    case -844662743:
                        if (str2.equals(AccountProperties.ContinuationKeyToken)) {
                            account.getContinuationKeyToken();
                            l it5 = (l) entry.getValue();
                            kotlin.jvm.internal.l.g(it5, "it");
                            String strA4 = a((l) entry.getValue());
                            if (strA4 != null) {
                                Objects.toString(entry.getKey());
                                account.setContinuationKeyToken(strA4);
                                Unit unit5 = Unit.f62964a;
                            } else {
                                Objects.toString(entry.getKey());
                            }
                        } else {
                            i10++;
                            K.c(Log.i(this.f57146a, G4.A.b(entry.getKey(), "updateAccount() Skip ")));
                        }
                        break;
                    case -711224828:
                        if (str2.equals(AccountProperties.ActiveIdentifiers)) {
                            account.getActive();
                            Object objInvoke = new W(this, 9, entry).invoke(entry.getValue());
                            if (objInvoke != null) {
                                Objects.toString(entry.getKey());
                                account.setActive(((Boolean) objInvoke).booleanValue());
                                Unit unit6 = Unit.f62964a;
                            } else {
                                Objects.toString(entry.getKey());
                            }
                        } else {
                            i10++;
                            K.c(Log.i(this.f57146a, G4.A.b(entry.getKey(), "updateAccount() Skip ")));
                        }
                        break;
                    case -697055053:
                        if (str2.equals("com.apple.gs.idms.pet")) {
                            account.getIdmsPersonalEmailToken();
                            l it6 = (l) entry.getValue();
                            kotlin.jvm.internal.l.g(it6, "it");
                            String strA5 = a((l) entry.getValue());
                            if (strA5 != null) {
                                Objects.toString(entry.getKey());
                                account.setIdmsPersonalEmailToken(strA5);
                                Unit unit7 = Unit.f62964a;
                            } else {
                                Objects.toString(entry.getKey());
                            }
                        } else {
                            i10++;
                            K.c(Log.i(this.f57146a, G4.A.b(entry.getKey(), "updateAccount() Skip ")));
                        }
                        break;
                    case -438127898:
                        if (str2.equals(AccountProperties.HeartBeatToken)) {
                            account.getIdmsHeartbeatToken();
                            l it7 = (l) entry.getValue();
                            kotlin.jvm.internal.l.g(it7, "it");
                            String strA6 = a((l) entry.getValue());
                            if (strA6 != null) {
                                Objects.toString(entry.getKey());
                                account.setIdmsHeartbeatToken(strA6);
                                Unit unit8 = Unit.f62964a;
                            } else {
                                Objects.toString(entry.getKey());
                            }
                        } else {
                            i10++;
                            K.c(Log.i(this.f57146a, G4.A.b(entry.getKey(), "updateAccount() Skip ")));
                        }
                        break;
                    case -134301548:
                        if (str2.equals("com.apple.gs.idms.auth")) {
                            account.getIdmsAuthToken();
                            l it8 = (l) entry.getValue();
                            kotlin.jvm.internal.l.g(it8, "it");
                            String strA7 = a((l) entry.getValue());
                            if (strA7 != null) {
                                Objects.toString(entry.getKey());
                                account.setIdmsAuthToken(strA7);
                                Unit unit9 = Unit.f62964a;
                            } else {
                                Objects.toString(entry.getKey());
                            }
                        } else {
                            i10++;
                            K.c(Log.i(this.f57146a, G4.A.b(entry.getKey(), "updateAccount() Skip ")));
                        }
                        break;
                    case 3092970:
                        if (str2.equals(AccountProperties.DSID)) {
                            String.valueOf(account.getDsid());
                            l it9 = (l) entry.getValue();
                            kotlin.jvm.internal.l.g(it9, "it");
                            String strA8 = a((l) entry.getValue());
                            if (strA8 != null) {
                                Objects.toString(entry.getKey());
                                account.setDsid(Long.parseLong(strA8));
                                Unit unit10 = Unit.f62964a;
                            } else {
                                Objects.toString(entry.getKey());
                            }
                        } else {
                            i10++;
                            K.c(Log.i(this.f57146a, G4.A.b(entry.getKey(), "updateAccount() Skip ")));
                        }
                        break;
                    case 132835675:
                        if (str2.equals(AccountProperties.FirstName)) {
                            account.getFirstName();
                            l it10 = (l) entry.getValue();
                            kotlin.jvm.internal.l.g(it10, "it");
                            String strA9 = a((l) entry.getValue());
                            if (strA9 != null) {
                                Objects.toString(entry.getKey());
                                account.setFirstName(strA9);
                                Unit unit11 = Unit.f62964a;
                            } else {
                                Objects.toString(entry.getKey());
                            }
                        } else {
                            i10++;
                            K.c(Log.i(this.f57146a, G4.A.b(entry.getKey(), "updateAccount() Skip ")));
                        }
                        break;
                    case 428894270:
                        if (str2.equals(AccountProperties.PasswordToken)) {
                            account.getxToken(v.e().f());
                            l it11 = (l) entry.getValue();
                            kotlin.jvm.internal.l.g(it11, "it");
                            String strA10 = a((l) entry.getValue());
                            if (strA10 != null) {
                                Objects.toString(entry.getKey());
                                account.setxToken(v.e().f(), strA10);
                                Unit unit12 = Unit.f62964a;
                            } else {
                                Objects.toString(entry.getKey());
                            }
                        } else {
                            i10++;
                            K.c(Log.i(this.f57146a, G4.A.b(entry.getKey(), "updateAccount() Skip ")));
                        }
                        break;
                    case 564883605:
                        if (str2.equals(AccountProperties.MergedPrivacyAcknowledgement)) {
                            account.getMergedPrivacyAcknowledgement();
                            l it12 = (l) entry.getValue();
                            kotlin.jvm.internal.l.g(it12, "it");
                            Object value = entry.getValue();
                            B b10 = value instanceof B ? (B) value : null;
                            Boolean boolValueOf = (b10 == null || (strD = b10.d()) == null) ? null : Boolean.valueOf(Boolean.parseBoolean(strD));
                            if (boolValueOf != null) {
                                Objects.toString(entry.getKey());
                                account.setMergedPrivacyAcknowledgement(boolValueOf.booleanValue());
                                Unit unit13 = Unit.f62964a;
                            } else {
                                Objects.toString(entry.getKey());
                            }
                        } else {
                            i10++;
                            K.c(Log.i(this.f57146a, G4.A.b(entry.getKey(), "updateAccount() Skip ")));
                        }
                        break;
                    case 691800861:
                        if (str2.equals(AccountProperties.LastLivenessTimestamp)) {
                            z zVar = new z(account.getLastLivenessTimestamp());
                            l it13 = (l) entry.getValue();
                            kotlin.jvm.internal.l.g(it13, "it");
                            z zVarA = p118f7.a.a((l) entry.getValue());
                            if (zVarA != null) {
                                Objects.toString(entry.getKey());
                                zVarA.toString();
                                Objects.toString(zVar);
                                account.m163setLastLivenessTimestampVKZWuLQ(zVarA.f29130a);
                                Unit unit14 = Unit.f62964a;
                            } else {
                                Objects.toString(entry.getKey());
                            }
                        } else {
                            i10++;
                            K.c(Log.i(this.f57146a, G4.A.b(entry.getKey(), "updateAccount() Skip ")));
                        }
                        break;
                    case 1068091482:
                        if (str2.equals(AccountProperties.Flags)) {
                            account.getAccountFlagsJson();
                            l it14 = (l) entry.getValue();
                            kotlin.jvm.internal.l.g(it14, "it");
                            String strA11 = a((l) entry.getValue());
                            if (strA11 != null) {
                                Objects.toString(entry.getKey());
                                account.setAccountFlagsJson(strA11);
                                Unit unit15 = Unit.f62964a;
                            } else {
                                Objects.toString(entry.getKey());
                            }
                        } else {
                            i10++;
                            K.c(Log.i(this.f57146a, G4.A.b(entry.getKey(), "updateAccount() Skip ")));
                        }
                        break;
                    case 1746560429:
                        if (str2.equals(AccountProperties.Credits)) {
                            account.getCreditString();
                            l it15 = (l) entry.getValue();
                            kotlin.jvm.internal.l.g(it15, "it");
                            String strA12 = a((l) entry.getValue());
                            if (strA12 != null) {
                                Objects.toString(entry.getKey());
                                account.setCreditString(strA12);
                                Unit unit16 = Unit.f62964a;
                            } else {
                                Objects.toString(entry.getKey());
                            }
                        } else {
                            i10++;
                            K.c(Log.i(this.f57146a, G4.A.b(entry.getKey(), "updateAccount() Skip ")));
                        }
                        break;
                    default:
                        i10++;
                        K.c(Log.i(this.f57146a, G4.A.b(entry.getKey(), "updateAccount() Skip ")));
                        break;
                }
            }
            map.size();
            if (i10 < map.size()) {
                account.toString();
                v.e().a().addAccount(account);
            }
        }
        return Unit.f62964a;
    }
}
