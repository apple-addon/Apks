package p617e7;

import ai.C8540q;
import ai.C8541r;
import ai.C8549z;
import android.util.Log;
import bi.C10077p;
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
import fi.EnumC18475a;
import fk.C18517F;
import fk.C18523L;
import fk.C18566o0;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0299W;
import p039Bh.C0404b;
import p067D1.C0767v;
import p089E1.C0953M;
import p134G4.C1505A;
import p149Gj.C1708A;
import p149Gj.C1709B;
import p149Gj.C1732w;
import p292Nj.C4060K;
import p636f7.C18414a;
import p660gk.AbstractC18803B;
import p660gk.AbstractC18808c;
import p660gk.AbstractC18817l;
import p660gk.C18810e;
import p660gk.C18818m;
import p660gk.C18828w;
import p660gk.C18830y;
import p713jb.C19484i;
import p721jk.C19591l;
import p952xb.InterfaceC25084d;

/* JADX INFO: renamed from: e7.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18249e implements IBasicAccountProviderStorage {

    /* JADX INFO: renamed from: a */
    public final String f58661a = C18249e.class.getSimpleName();

    /* JADX INFO: renamed from: e7.e$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.bootstrapper.amskit.BasicAccountProvider", m24904f = "BasicAccountProvider.kt", m24905l = {67}, m24906m = "saveNewAccount")
    public static final class a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public C18249e f58662a;

        /* JADX INFO: renamed from: b */
        public Account f58663b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f58664c;

        /* JADX INFO: renamed from: e */
        public int f58666e;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f58664c = obj;
            this.f58666e |= Integer.MIN_VALUE;
            return C18249e.this.saveNewAccount(null, this);
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m24257a(AbstractC18817l abstractC18817l) {
        AbstractC18803B abstractC18803B = abstractC18817l instanceof AbstractC18803B ? (AbstractC18803B) abstractC18817l : null;
        if (abstractC18803B != null) {
            return abstractC18803B.mo25048d();
        }
        return null;
    }

    @Override // com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage
    /* JADX INFO: renamed from: addCookieForAccount-v3sQxsQ */
    public final Object mo32504addCookieForAccountv3sQxsQ(long j10, String str, Cookie cookie, Continuation<? super Unit> continuation) {
        C0953M.m1680u(10, j10);
        cookie.getExpirationTimePoint();
        cookie.toString();
        String domain = C1732w.m2973E(cookie.getDomain(), ".", false) ? C1709B.m2882m0(1, cookie.getDomain()) : cookie.getDomain();
        C19591l.a aVar = new C19591l.a();
        String name = cookie.getName();
        C19981l.m26525g(name, "name");
        if (!C19981l.m26521c(C1708A.m2880k0(name).toString(), name)) {
            throw new IllegalArgumentException("name is not trimmed");
        }
        aVar.f63019a = name;
        String value = cookie.getValue();
        C19981l.m26525g(value, "value");
        if (!C19981l.m26521c(C1708A.m2880k0(value).toString(), value)) {
            throw new IllegalArgumentException("value is not trimmed");
        }
        aVar.f63020b = value;
        C19981l.m26525g(domain, "domain");
        String strM730k = C0404b.m730k(domain);
        if (strM730k == null) {
            throw new IllegalArgumentException("unexpected domain: ".concat(domain));
        }
        aVar.f63022d = strM730k;
        String path = cookie.getPath();
        C19981l.m26525g(path, "path");
        if (!C1732w.m2973E(path, "/", false)) {
            throw new IllegalArgumentException("path must start with '/'");
        }
        aVar.f63023e = path;
        Long expirationTimePoint = cookie.getExpirationTimePoint();
        if (expirationTimePoint != null) {
            long jLongValue = expirationTimePoint.longValue();
            if (jLongValue <= 0) {
                jLongValue = Long.MIN_VALUE;
            }
            if (jLongValue > 253402300799999L) {
                jLongValue = 253402300799999L;
            }
            aVar.f63021c = jLongValue;
            aVar.f63025g = true;
        }
        if (cookie.isSecureOnly()) {
            aVar.f63024f = true;
        }
        C19591l c19591lM26010a = aVar.m26010a();
        c19591lM26010a.toString();
        C0767v.m1394e().m26793e().setCookieFromHeaderValue(c19591lM26010a.toString(), j10);
        return Unit.f64582a;
    }

    @Override // com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage
    public final Object getAccounts(Continuation<? super List<MediaAccount>> continuation) throws Exception {
        String strValueForKey = C0767v.m1394e().m26794f().valueForKey(DeviceStoreKeys.StoreFrontIdentifier);
        List<Account> listAccounts = C0767v.m1394e().m26791a().accounts();
        ArrayList arrayList = new ArrayList(C10077p.m14397A(listAccounts, 10));
        for (Account account : listAccounts) {
            if (account.getDsid() == 0 || account.getStoreFront().length() == 0) {
                account.setStoreFront(strValueForKey == null ? account.getStoreFront() : strValueForKey);
            }
            String accountClientIdentifier = C18245a.f58638b.getAccountClientIdentifier();
            C19981l.m26524f(accountClientIdentifier, "getAccountClientIdentifier(...)");
            boolean z10 = account.getDsid() == 0;
            MediaAccount mediaAccount = new MediaAccount(z10 ? AccountIdentity.INSTANCE.local() : new AccountIdentity(account.getAltDsid(), account.getDsid(), account.getId(), null), account.getGuid(), AMSAnyMap.INSTANCE.fromJson("{}").getOrThrow());
            mediaAccount.setIsActive(z10 ? false : account.getActive(), accountClientIdentifier);
            mediaAccount.setIsLocal(z10, accountClientIdentifier);
            mediaAccount.setStorefront(C19981l.m26521c(account.getStoreFront(), "") ? null : account.getStoreFront(), accountClientIdentifier);
            AMSAny.Companion companion = AMSAny.INSTANCE;
            mediaAccount.setProperty(AccountProperties.Credits, companion.fromJson(C18818m.m25061c(account.getCreditString()).toString()).getOrThrow());
            mediaAccount.setProperty(AccountProperties.LastName, companion.fromJson(C18818m.m25061c(account.getLastName()).toString()).getOrThrow());
            mediaAccount.setProperty(AccountProperties.FirstName, companion.fromJson(C18818m.m25061c(account.getFirstName()).toString()).getOrThrow());
            mediaAccount.setProperty(AccountProperties.Flags, companion.fromJson(account.getAccountFlagsJson()).getOrThrow());
            mediaAccount.setProperty(AccountProperties.PrivacyAcknowledgement, account.getPrivacyAcknowledgement().length() == 0 ? new AMSAny() : companion.fromJson(account.getPrivacyAcknowledgement()).getOrThrow());
            mediaAccount.setProperty(AccountProperties.PasswordToken, companion.fromJson(C18818m.m25061c(account.getxToken(C0767v.m1394e().m26794f())).toString()).getOrThrow());
            if (account.getMergedPrivacyAcknowledgement()) {
                mediaAccount.setProperty(AccountProperties.MergedPrivacyAcknowledgement, companion.fromJson(C18818m.m25059a(Boolean.valueOf(account.getMergedPrivacyAcknowledgement())).toString()).getOrThrow());
            }
            if (account.getContinuationKeyToken().length() > 0) {
                mediaAccount.setProperty(AccountProperties.ContinuationKeyToken, companion.fromJson(C18818m.m25061c(account.getContinuationKeyToken()).toString()).getOrThrow());
            }
            if (account.getIdmsAuthToken().length() > 0) {
                mediaAccount.setProperty("com.apple.gs.idms.auth", companion.fromJson(C18818m.m25061c(account.getIdmsAuthToken()).toString()).getOrThrow());
            }
            if (account.getIdmsHeartbeatToken().length() > 0) {
                mediaAccount.setProperty(AccountProperties.HeartBeatToken, companion.fromJson(C18818m.m25061c(account.getIdmsHeartbeatToken()).toString()).getOrThrow());
            }
            if (account.getIdmsPersonalEmailToken().length() > 0) {
                mediaAccount.setProperty("com.apple.gs.idms.pet", companion.fromJson(C18818m.m25061c(account.getIdmsPersonalEmailToken()).toString()).getOrThrow());
            }
            if (account.getLastLivenessTimestamp() != 0) {
                mediaAccount.setProperty(AccountProperties.LastLivenessTimestamp, companion.fromJson(Long.toUnsignedString(account.getLastLivenessTimestamp())).getOrThrow());
            }
            if (!z10) {
                C18810e c18810e = new C18810e();
                c18810e.m25055a(C18818m.m25061c(accountClientIdentifier));
                Unit unit = Unit.f64582a;
                mediaAccount.setProperty(AccountProperties.ActiveIdentifiers, companion.fromJson(c18810e.m25056b().toString()).getOrThrow());
            }
            mediaAccount.takeModifiedProperties();
            arrayList.add(mediaAccount);
        }
        ArrayList arrayList2 = new ArrayList(C10077p.m14397A(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(C0953M.m1680u(10, ((MediaAccount) it.next()).getIdentity().m32503getDsidsVKNKU()) + ", ");
        }
        arrayList2.toString();
        return arrayList;
    }

    @Override // com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage
    /* JADX INFO: renamed from: getCookieForAccount-4PLdz1A */
    public final Object mo32505getCookieForAccount4PLdz1A(long j10, Continuation<? super List<Cookie>> continuation) {
        List<com.apple.android.music.storeapi.model.Cookie> listAllCookiesForUser = C0767v.m1394e().m26793e().allCookiesForUser(j10);
        C0953M.m1680u(10, j10);
        List<com.apple.android.music.storeapi.model.Cookie> list = listAllCookiesForUser;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(list, 10));
        for (com.apple.android.music.storeapi.model.Cookie cookie : list) {
            arrayList.add(cookie.getName() + "=" + cookie.getValue() + ", ");
        }
        arrayList.toString();
        ArrayList arrayList2 = new ArrayList(C10077p.m14397A(list, 10));
        for (com.apple.android.music.storeapi.model.Cookie cookie2 : list) {
            if (cookie2.expired()) {
                C0953M.m1680u(10, j10);
                cookie2.toString();
            }
            arrayList2.add(new Cookie(cookie2.getName(), cookie2.getValue(), cookie2.getDomain(), cookie2.getPath(), cookie2.getExpiration() == Long.MAX_VALUE ? null : new Long(cookie2.getExpiration()), cookie2.getSecure(), cookie2.getDiscard()));
        }
        return arrayList2;
    }

    @Override // com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage
    public final Object removeAccount(String str, Continuation<? super Unit> continuation) {
        Account account = C0767v.m1394e().m26791a().account(Long.parseLong(str));
        if (account != null) {
            account.toString();
            C0767v.m1394e().m26791a().removeAccount(account);
        }
        return Unit.f64582a;
    }

    @Override // com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage
    /* JADX INFO: renamed from: removeAllCookieForAccount-4PLdz1A */
    public final Object mo32506removeAllCookieForAccount4PLdz1A(long j10, Continuation<? super Unit> continuation) {
        C0953M.m1680u(10, j10);
        C0767v.m1394e().m26793e().clear(j10);
        return Unit.f64582a;
    }

    @Override // com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage
    /* JADX INFO: renamed from: removeCookieForAccount-E0BElUM */
    public final Object mo32507removeCookieForAccountE0BElUM(long j10, String str, Continuation<? super Unit> continuation) {
        C0953M.m1680u(10, j10);
        C0767v.m1394e().m26793e().removeCookieByName(str, j10);
        return Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0128  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage
    public final Object saveNewAccount(MediaAccount mediaAccount, Continuation<? super Unit> continuation) throws Exception {
        a aVar;
        Account account;
        Object objM11033a;
        Boolean bool;
        Object objM11033a2;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f58666e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f58666e = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f58664c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = aVar.f58666e;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            Objects.toString(mediaAccount);
            C18245a.a aVar2 = C18245a.f58638b;
            String accountClientIdentifier = aVar2.getAccountClientIdentifier();
            C19981l.m26524f(accountClientIdentifier, "getAccountClientIdentifier(...)");
            C19981l.m26525g(mediaAccount, "<this>");
            account = new Account();
            account.setGuid(mediaAccount.getIdentifier());
            account.setAltDsid(mediaAccount.getIdentity().getAltDSID());
            account.setDsid(mediaAccount.getIdentity().m32503getDsidsVKNKU());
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
            C19981l.m26525g(property, "<this>");
            try {
                objM11033a = AbstractC18808c.f60459d.m25054e(AMSAny.toJson$default(property, null, 1, null));
            } catch (Throwable th2) {
                objM11033a = C8541r.m11033a(th2);
            }
            if (objM11033a instanceof C8540q.a) {
                objM11033a = null;
            }
            AbstractC18817l abstractC18817l = (AbstractC18817l) objM11033a;
            if (abstractC18817l == null) {
                bool = null;
            } else {
                AbstractC18803B abstractC18803B = abstractC18817l instanceof AbstractC18803B ? (AbstractC18803B) abstractC18817l : null;
                if (abstractC18803B != null) {
                    C18517F c18517f = C18818m.f60491a;
                    String strMo25048d = abstractC18803B instanceof C18828w ? null : abstractC18803B.mo25048d();
                    if (strMo25048d != null) {
                        String lowerCase = strMo25048d.toLowerCase(Locale.ROOT);
                        C19981l.m26524f(lowerCase, "toLowerCase(...)");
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
            C19981l.m26525g(property2, "<this>");
            try {
                objM11033a2 = AbstractC18808c.f60459d.m25054e(AMSAny.toJson$default(property2, null, 1, null));
            } catch (Throwable th3) {
                objM11033a2 = C8541r.m11033a(th3);
            }
            if (objM11033a2 instanceof C8540q.a) {
                objM11033a2 = null;
            }
            AbstractC18817l abstractC18817l2 = (AbstractC18817l) objM11033a2;
            C8549z c8549zM24570a = abstractC18817l2 != null ? C18414a.m24570a(abstractC18817l2) : null;
            account.m32468setLastLivenessTimestampVKZWuLQ(c8549zM24570a != null ? c8549zM24570a.f29544a : 0L);
            account.setxToken(C0767v.m1394e().m26794f(), mediaAccount.getProperty(AccountProperties.PasswordToken).toString());
            C0767v.m1394e().m26791a().addAccount(account);
            String accountClientIdentifier2 = aVar2.getAccountClientIdentifier();
            C19981l.m26524f(accountClientIdentifier2, "getAccountClientIdentifier(...)");
            String storefront2 = mediaAccount.getStorefront(accountClientIdentifier2);
            if (storefront2 != null) {
                Request request = new Request.Builder().build();
                new Response();
                C19981l.m26525g(request, "request");
                aVar.f58662a = this;
                aVar.f58663b = account;
                aVar.f58666e = 1;
                C0767v.m1394e().m26794f().setValueForKey(DeviceStoreKeys.StoreFrontIdentifier, storefront2);
                Account accountActiveAccount = C0767v.m1394e().m26791a().activeAccount();
                if (accountActiveAccount != null) {
                    accountActiveAccount.setStoreFront(storefront2);
                    C0767v.m1394e().m26791a().addAccount(accountActiveAccount);
                }
                C19484i.f62639a.getClass();
                C19484i.m25839a();
                if (InterfaceC25084d.a.Success == enumC18475a) {
                    return enumC18475a;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Account account2 = aVar.f58663b;
            C18249e c18249e = aVar.f58662a;
            C8541r.m11034b(obj);
            account = account2;
            this = c18249e;
        }
        String str = this.f58661a;
        Objects.toString(account);
        return Unit.f64582a;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage
    public final Object updateAccount(String str, AccountIdentity accountIdentity, AMSAnyMap aMSAnyMap, Continuation<? super Unit> continuation) {
        Object objM25051b;
        AbstractC18817l abstractC18817l;
        String strMo25048d;
        C0953M.m1680u(10, accountIdentity.m32503getDsidsVKNKU());
        AMSAnyMap.toJson$default(aMSAnyMap, null, 1, null);
        Account account = C0767v.m1394e().m26791a().account(accountIdentity.m32503getDsidsVKNKU());
        if (account != null) {
            account.toString();
            AbstractC18808c.a aVar = AbstractC18808c.f60459d;
            String json$default = AMSAnyMap.toJson$default(aMSAnyMap, null, 1, null);
            try {
                aVar.getClass();
                objM25051b = aVar.m25051b(new C18523L(C18566o0.f59891a, AbstractC18817l.Companion.serializer()), json$default);
            } catch (Exception e10) {
                C19965G.f64588a.mo26494b(Map.class).mo26515i();
                e10.getMessage();
                objM25051b = null;
            }
            Map map = (Map) objM25051b;
            if (map == null) {
                return Unit.f64582a;
            }
            int i10 = 0;
            for (Map.Entry entry : map.entrySet()) {
                String str2 = (String) entry.getKey();
                switch (str2.hashCode()) {
                    case -1459599807:
                        if (str2.equals(AccountProperties.LastName)) {
                            account.getLastName();
                            AbstractC18817l it = (AbstractC18817l) entry.getValue();
                            C19981l.m26525g(it, "it");
                            String strM24257a = m24257a((AbstractC18817l) entry.getValue());
                            if (strM24257a != null) {
                                Objects.toString(entry.getKey());
                                account.setLastName(strM24257a);
                                Unit unit = Unit.f64582a;
                            } else {
                                Objects.toString(entry.getKey());
                            }
                        } else {
                            i10++;
                            C4060K.m6151c(Log.i(this.f58661a, C1505A.m2595b(entry.getKey(), "updateAccount() Skip ")));
                        }
                        break;
                    case -1286343797:
                        if (str2.equals(AccountProperties.Storefronts)) {
                            AbstractC18817l abstractC18817l2 = (AbstractC18817l) entry.getValue();
                            C18830y c18830y = abstractC18817l2 instanceof C18830y ? (C18830y) abstractC18817l2 : null;
                            String strM24257a2 = (c18830y == null || (abstractC18817l = (AbstractC18817l) c18830y.get(C18245a.f58638b.getAccountClientIdentifier())) == null) ? null : m24257a(abstractC18817l);
                            account.getStoreFront();
                            AbstractC18817l it2 = (AbstractC18817l) entry.getValue();
                            C19981l.m26525g(it2, "it");
                            if (strM24257a2 != null) {
                                Objects.toString(entry.getKey());
                                account.setStoreFront(strM24257a2);
                                Unit unit2 = Unit.f64582a;
                            } else {
                                Objects.toString(entry.getKey());
                            }
                            if (strM24257a2 != null && accountIdentity.m32503getDsidsVKNKU() == 0) {
                                C0767v.m1394e().m26794f().setValueForKey(DeviceStoreKeys.StoreFrontIdentifier, strM24257a2);
                                C19484i.f62639a.getClass();
                                C19484i.m25839a();
                            }
                        } else {
                            i10++;
                            C4060K.m6151c(Log.i(this.f58661a, C1505A.m2595b(entry.getKey(), "updateAccount() Skip ")));
                        }
                        break;
                    case -1115857582:
                        if (str2.equals(AccountProperties.PrivacyAcknowledgement)) {
                            account.getPrivacyAcknowledgement();
                            AbstractC18817l it3 = (AbstractC18817l) entry.getValue();
                            C19981l.m26525g(it3, "it");
                            AbstractC18817l abstractC18817l3 = (AbstractC18817l) entry.getValue();
                            C18830y c18830y2 = abstractC18817l3 instanceof C18830y ? (C18830y) abstractC18817l3 : null;
                            String string = c18830y2 != null ? c18830y2.toString() : null;
                            if (string != null) {
                                Objects.toString(entry.getKey());
                                account.setPrivacyAcknowledgement(string);
                                Unit unit3 = Unit.f64582a;
                            } else {
                                Objects.toString(entry.getKey());
                            }
                        } else {
                            i10++;
                            C4060K.m6151c(Log.i(this.f58661a, C1505A.m2595b(entry.getKey(), "updateAccount() Skip ")));
                        }
                        break;
                    case -905271533:
                        if (str2.equals(AccountProperties.AltDSID)) {
                            account.getAltDsid();
                            AbstractC18817l it4 = (AbstractC18817l) entry.getValue();
                            C19981l.m26525g(it4, "it");
                            String strM24257a3 = m24257a((AbstractC18817l) entry.getValue());
                            if (strM24257a3 != null) {
                                Objects.toString(entry.getKey());
                                account.setAltDsid(strM24257a3);
                                Unit unit4 = Unit.f64582a;
                            } else {
                                Objects.toString(entry.getKey());
                            }
                        } else {
                            i10++;
                            C4060K.m6151c(Log.i(this.f58661a, C1505A.m2595b(entry.getKey(), "updateAccount() Skip ")));
                        }
                        break;
                    case -844662743:
                        if (str2.equals(AccountProperties.ContinuationKeyToken)) {
                            account.getContinuationKeyToken();
                            AbstractC18817l it5 = (AbstractC18817l) entry.getValue();
                            C19981l.m26525g(it5, "it");
                            String strM24257a4 = m24257a((AbstractC18817l) entry.getValue());
                            if (strM24257a4 != null) {
                                Objects.toString(entry.getKey());
                                account.setContinuationKeyToken(strM24257a4);
                                Unit unit5 = Unit.f64582a;
                            } else {
                                Objects.toString(entry.getKey());
                            }
                        } else {
                            i10++;
                            C4060K.m6151c(Log.i(this.f58661a, C1505A.m2595b(entry.getKey(), "updateAccount() Skip ")));
                        }
                        break;
                    case -711224828:
                        if (str2.equals(AccountProperties.ActiveIdentifiers)) {
                            account.getActive();
                            Object objInvoke = new C0299W(this, 9, entry).invoke(entry.getValue());
                            if (objInvoke != null) {
                                Objects.toString(entry.getKey());
                                account.setActive(((Boolean) objInvoke).booleanValue());
                                Unit unit6 = Unit.f64582a;
                            } else {
                                Objects.toString(entry.getKey());
                            }
                        } else {
                            i10++;
                            C4060K.m6151c(Log.i(this.f58661a, C1505A.m2595b(entry.getKey(), "updateAccount() Skip ")));
                        }
                        break;
                    case -697055053:
                        if (str2.equals("com.apple.gs.idms.pet")) {
                            account.getIdmsPersonalEmailToken();
                            AbstractC18817l it6 = (AbstractC18817l) entry.getValue();
                            C19981l.m26525g(it6, "it");
                            String strM24257a5 = m24257a((AbstractC18817l) entry.getValue());
                            if (strM24257a5 != null) {
                                Objects.toString(entry.getKey());
                                account.setIdmsPersonalEmailToken(strM24257a5);
                                Unit unit7 = Unit.f64582a;
                            } else {
                                Objects.toString(entry.getKey());
                            }
                        } else {
                            i10++;
                            C4060K.m6151c(Log.i(this.f58661a, C1505A.m2595b(entry.getKey(), "updateAccount() Skip ")));
                        }
                        break;
                    case -438127898:
                        if (str2.equals(AccountProperties.HeartBeatToken)) {
                            account.getIdmsHeartbeatToken();
                            AbstractC18817l it7 = (AbstractC18817l) entry.getValue();
                            C19981l.m26525g(it7, "it");
                            String strM24257a6 = m24257a((AbstractC18817l) entry.getValue());
                            if (strM24257a6 != null) {
                                Objects.toString(entry.getKey());
                                account.setIdmsHeartbeatToken(strM24257a6);
                                Unit unit8 = Unit.f64582a;
                            } else {
                                Objects.toString(entry.getKey());
                            }
                        } else {
                            i10++;
                            C4060K.m6151c(Log.i(this.f58661a, C1505A.m2595b(entry.getKey(), "updateAccount() Skip ")));
                        }
                        break;
                    case -134301548:
                        if (str2.equals("com.apple.gs.idms.auth")) {
                            account.getIdmsAuthToken();
                            AbstractC18817l it8 = (AbstractC18817l) entry.getValue();
                            C19981l.m26525g(it8, "it");
                            String strM24257a7 = m24257a((AbstractC18817l) entry.getValue());
                            if (strM24257a7 != null) {
                                Objects.toString(entry.getKey());
                                account.setIdmsAuthToken(strM24257a7);
                                Unit unit9 = Unit.f64582a;
                            } else {
                                Objects.toString(entry.getKey());
                            }
                        } else {
                            i10++;
                            C4060K.m6151c(Log.i(this.f58661a, C1505A.m2595b(entry.getKey(), "updateAccount() Skip ")));
                        }
                        break;
                    case 3092970:
                        if (str2.equals(AccountProperties.DSID)) {
                            String.valueOf(account.getDsid());
                            AbstractC18817l it9 = (AbstractC18817l) entry.getValue();
                            C19981l.m26525g(it9, "it");
                            String strM24257a8 = m24257a((AbstractC18817l) entry.getValue());
                            if (strM24257a8 != null) {
                                Objects.toString(entry.getKey());
                                account.setDsid(Long.parseLong(strM24257a8));
                                Unit unit10 = Unit.f64582a;
                            } else {
                                Objects.toString(entry.getKey());
                            }
                        } else {
                            i10++;
                            C4060K.m6151c(Log.i(this.f58661a, C1505A.m2595b(entry.getKey(), "updateAccount() Skip ")));
                        }
                        break;
                    case 132835675:
                        if (str2.equals(AccountProperties.FirstName)) {
                            account.getFirstName();
                            AbstractC18817l it10 = (AbstractC18817l) entry.getValue();
                            C19981l.m26525g(it10, "it");
                            String strM24257a9 = m24257a((AbstractC18817l) entry.getValue());
                            if (strM24257a9 != null) {
                                Objects.toString(entry.getKey());
                                account.setFirstName(strM24257a9);
                                Unit unit11 = Unit.f64582a;
                            } else {
                                Objects.toString(entry.getKey());
                            }
                        } else {
                            i10++;
                            C4060K.m6151c(Log.i(this.f58661a, C1505A.m2595b(entry.getKey(), "updateAccount() Skip ")));
                        }
                        break;
                    case 428894270:
                        if (str2.equals(AccountProperties.PasswordToken)) {
                            account.getxToken(C0767v.m1394e().m26794f());
                            AbstractC18817l it11 = (AbstractC18817l) entry.getValue();
                            C19981l.m26525g(it11, "it");
                            String strM24257a10 = m24257a((AbstractC18817l) entry.getValue());
                            if (strM24257a10 != null) {
                                Objects.toString(entry.getKey());
                                account.setxToken(C0767v.m1394e().m26794f(), strM24257a10);
                                Unit unit12 = Unit.f64582a;
                            } else {
                                Objects.toString(entry.getKey());
                            }
                        } else {
                            i10++;
                            C4060K.m6151c(Log.i(this.f58661a, C1505A.m2595b(entry.getKey(), "updateAccount() Skip ")));
                        }
                        break;
                    case 564883605:
                        if (str2.equals(AccountProperties.MergedPrivacyAcknowledgement)) {
                            account.getMergedPrivacyAcknowledgement();
                            AbstractC18817l it12 = (AbstractC18817l) entry.getValue();
                            C19981l.m26525g(it12, "it");
                            Object value = entry.getValue();
                            AbstractC18803B abstractC18803B = value instanceof AbstractC18803B ? (AbstractC18803B) value : null;
                            Boolean boolValueOf = (abstractC18803B == null || (strMo25048d = abstractC18803B.mo25048d()) == null) ? null : Boolean.valueOf(Boolean.parseBoolean(strMo25048d));
                            if (boolValueOf != null) {
                                Objects.toString(entry.getKey());
                                account.setMergedPrivacyAcknowledgement(boolValueOf.booleanValue());
                                Unit unit13 = Unit.f64582a;
                            } else {
                                Objects.toString(entry.getKey());
                            }
                        } else {
                            i10++;
                            C4060K.m6151c(Log.i(this.f58661a, C1505A.m2595b(entry.getKey(), "updateAccount() Skip ")));
                        }
                        break;
                    case 691800861:
                        if (str2.equals(AccountProperties.LastLivenessTimestamp)) {
                            C8549z c8549z = new C8549z(account.getLastLivenessTimestamp());
                            AbstractC18817l it13 = (AbstractC18817l) entry.getValue();
                            C19981l.m26525g(it13, "it");
                            C8549z c8549zM24570a = C18414a.m24570a((AbstractC18817l) entry.getValue());
                            if (c8549zM24570a != null) {
                                Objects.toString(entry.getKey());
                                c8549zM24570a.toString();
                                Objects.toString(c8549z);
                                account.m32468setLastLivenessTimestampVKZWuLQ(c8549zM24570a.f29544a);
                                Unit unit14 = Unit.f64582a;
                            } else {
                                Objects.toString(entry.getKey());
                            }
                        } else {
                            i10++;
                            C4060K.m6151c(Log.i(this.f58661a, C1505A.m2595b(entry.getKey(), "updateAccount() Skip ")));
                        }
                        break;
                    case 1068091482:
                        if (str2.equals(AccountProperties.Flags)) {
                            account.getAccountFlagsJson();
                            AbstractC18817l it14 = (AbstractC18817l) entry.getValue();
                            C19981l.m26525g(it14, "it");
                            String strM24257a11 = m24257a((AbstractC18817l) entry.getValue());
                            if (strM24257a11 != null) {
                                Objects.toString(entry.getKey());
                                account.setAccountFlagsJson(strM24257a11);
                                Unit unit15 = Unit.f64582a;
                            } else {
                                Objects.toString(entry.getKey());
                            }
                        } else {
                            i10++;
                            C4060K.m6151c(Log.i(this.f58661a, C1505A.m2595b(entry.getKey(), "updateAccount() Skip ")));
                        }
                        break;
                    case 1746560429:
                        if (str2.equals(AccountProperties.Credits)) {
                            account.getCreditString();
                            AbstractC18817l it15 = (AbstractC18817l) entry.getValue();
                            C19981l.m26525g(it15, "it");
                            String strM24257a12 = m24257a((AbstractC18817l) entry.getValue());
                            if (strM24257a12 != null) {
                                Objects.toString(entry.getKey());
                                account.setCreditString(strM24257a12);
                                Unit unit16 = Unit.f64582a;
                            } else {
                                Objects.toString(entry.getKey());
                            }
                        } else {
                            i10++;
                            C4060K.m6151c(Log.i(this.f58661a, C1505A.m2595b(entry.getKey(), "updateAccount() Skip ")));
                        }
                        break;
                    default:
                        i10++;
                        C4060K.m6151c(Log.i(this.f58661a, C1505A.m2595b(entry.getKey(), "updateAccount() Skip ")));
                        break;
                }
            }
            map.size();
            if (i10 < map.size()) {
                account.toString();
                C0767v.m1394e().m26791a().addAccount(account);
            }
        }
        return Unit.f64582a;
    }
}
