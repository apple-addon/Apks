package p243lb;

import F7.C1122a;
import F7.C1123b;
import F7.C1124c;
import F7.C1127f;
import F7.C1128g;
import F7.C1130i;
import F7.C1132k;
import H.C1151a;
import I.A0;
import I.I0;
import Sa.A;
import Sa.B;
import Sa.G;
import com.apple.android.music.C4084u;
import com.apple.android.music.foothill.impl.c;
import com.apple.android.music.foothill.impl.e;
import com.apple.android.music.library2.C3659q;
import com.apple.android.music.storeapi.model.Account;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.model.ErrorCode;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.storeapi.model.responses.AuthData;
import com.apple.android.music.storeapi.model.responses.AuthenticationResponse;
import com.apple.android.music.storeapi.modelprivate.DeviceStoreKeys;
import com.apple.android.music.storeapi.stores.ConfigurationStore;
import com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface;
import com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface;
import com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface;
import com.apple.android.music.storeapi.stores.interfaces.EncryptedKeyStoreInterface;
import com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface;
import com.google.android.gms.internal.measurement.C4609h0;
import kotlin.Unit;
import p020ai.l;
import p020ai.r;
import p020ai.t;
import p203jb.j;
import p516zb.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f64294a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p203jb.a f64295b = new p203jb.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t f64296c = l.b(new A(3));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t f64297d = l.b(new C1130i(6));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t f64298e = l.b(new I0(4));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final t f64299f = l.b(new C4084u(2));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final t f64300g = l.b(new C1132k(6));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final t f64301h = l.b(new B(4));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final t f64302i = l.b(new C1122a(4));

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final t f64303j = l.b(new C1123b(this, 7));

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final t f64304k = l.b(new C1124c(this, 11));
    public final t l = l.b(new A0(this, 16));

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final t f64305m = l.b(new p035bb.b(this, 5));

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final t f64306n = l.b(new C1127f(this, 13));

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final t f64307o = l.b(new C1128g(this, 10));

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final t f64308p = l.b(new C3659q(this, 5));

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final t f64309q = l.b(new G(9));

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a AllowsExpiredBag;
        public static final a IgnoresCache;
        public static final a None;

        static {
            a aVar = new a("None", 0);
            None = aVar;
            a aVar2 = new a("AllowsExpiredBag", 1);
            AllowsExpiredBag = aVar2;
            a aVar3 = new a("IgnoresCache", 2);
            IgnoresCache = aVar3;
            a[] aVarArr = {aVar, aVar2, aVar3};
            $VALUES = aVarArr;
            $ENTRIES = C4609h0.e(aVarArr);
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: lb.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0759b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f64310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final e f64311b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final com.apple.android.music.foothill.impl.a f64312c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final p301ob.b f64313d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final p301ob.b f64314e;

        public C0759b(c cVar, e eVar, com.apple.android.music.foothill.impl.a aVar, p301ob.b bVar, p301ob.b bVar2) {
            this.f64310a = cVar;
            this.f64311b = eVar;
            this.f64312c = aVar;
            this.f64313d = bVar;
            this.f64314e = bVar2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0759b)) {
                return false;
            }
            C0759b c0759b = (C0759b) obj;
            return this.f64310a.equals(c0759b.f64310a) && this.f64311b.equals(c0759b.f64311b) && this.f64312c.equals(c0759b.f64312c) && this.f64313d.equals(c0759b.f64313d) && this.f64314e.equals(c0759b.f64314e);
        }

        public final int hashCode() {
            return this.f64314e.hashCode() + ((this.f64313d.hashCode() + ((this.f64312c.hashCode() + ((this.f64311b.hashCode() + (this.f64310a.hashCode() * 31)) * 31)) * 31)) * 31);
        }

        public final String toString() {
            return "FootHill(fairPlayCore=" + this.f64310a + ", mescal=" + this.f64311b + ", anisette=" + this.f64312c + ", fpdiBasicSession=" + this.f64313d + ", fpdiFullSession=" + this.f64314e + ")";
        }
    }

    public static Object b(b bVar, a aVar, p150gi.c cVar, int i10) throws Exception {
        if ((i10 & 1) != 0) {
            aVar = a.None;
        }
        return bVar.f64294a.a(aVar, j.a.f61057V2, cVar);
    }

    public static Pb.a c() {
        a cacheOptions = a.None;
        kotlin.jvm.internal.l.g(cacheOptions, "cacheOptions");
        Pb.a aVar = new Pb.a();
        aVar.f15359a = cacheOptions;
        aVar.f15360b = null;
        aVar.f15361c = null;
        return aVar;
    }

    public final AccountStoreInterface a() {
        return (AccountStoreInterface) this.l.getValue();
    }

    public final ConfigurationStore d() {
        return (ConfigurationStore) this.f64303j.getValue();
    }

    public final CookieStoreInterface e() {
        return (CookieStoreInterface) this.f64305m.getValue();
    }

    public final DeviceStoreInterface f() {
        return (DeviceStoreInterface) this.f64306n.getValue();
    }

    public final EncryptedKeyStoreInterface g() {
        return (EncryptedKeyStoreInterface) this.f64307o.getValue();
    }

    public final C0759b h() {
        return (C0759b) this.f64309q.getValue();
    }

    public final UserProfileStoreInterface i() {
        return (UserProfileStoreInterface) this.f64304k.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0079 A[Catch: Exception -> 0x008a, TryCatch #0 {Exception -> 0x008a, blocks: (B:13:0x002a, B:28:0x0075, B:30:0x0079, B:33:0x0088), top: B:37:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(boolean z10, p150gi.c cVar) {
        e eVar;
        ErrorCode errorCode;
        b bVar;
        ErrorCode errorCode2;
        UserProfile userProfile;
        if (cVar instanceof e) {
            eVar = (e) cVar;
            int i10 = eVar.f64326e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f64326e = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(this, cVar);
            }
        } else {
            eVar = new e(this, cVar);
        }
        Object objA = eVar.f64324c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = eVar.f64326e;
        try {
            if (i11 == 0) {
                r.b(objA);
                f fVar = new f(this, z10, null);
                eVar.f64322a = this;
                eVar.f64326e = 1;
                objA = Pb.e.a(fVar, eVar);
                if (objA != aVar) {
                }
                return aVar;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                errorCode2 = eVar.f64323b;
                bVar = eVar.f64322a;
                try {
                    r.b(objA);
                    userProfile = (UserProfile) objA;
                    if (userProfile != null) {
                        bVar.i().addProfile(userProfile);
                    }
                    Unit unit = Unit.f62964a;
                } catch (Exception unused) {
                }
                p203jb.a aVar2 = bVar.f64295b;
                return new AuthenticationResponse(errorCode2, new AuthData(aVar2.f61009c, aVar2.f61010d));
            }
            this = eVar.f64322a;
            r.b(objA);
            if (this.a().isLoggedIn()) {
                long jDsid = this.a().dsid();
                eVar.f64322a = this;
                eVar.f64323b = errorCode;
                eVar.f64326e = 2;
                objA = q.a(jDsid, eVar);
                if (objA != aVar) {
                    bVar = this;
                    errorCode2 = errorCode;
                    userProfile = (UserProfile) objA;
                    if (userProfile != null) {
                        bVar.i().addProfile(userProfile);
                    }
                }
                return aVar;
            }
            bVar = this;
            errorCode2 = errorCode;
            Unit unit2 = Unit.f62964a;
        } catch (Exception unused2) {
            bVar = this;
            errorCode2 = errorCode;
        }
        errorCode = (ErrorCode) objA;
        p203jb.a aVar3 = bVar.f64295b;
        return new AuthenticationResponse(errorCode2, new AuthData(aVar3.f61009c, aVar3.f61010d));
    }

    public final String k() {
        String strConcat;
        String storeFrontId;
        Account accountActiveAccount = a().activeAccount();
        if (accountActiveAccount == null || (strConcat = accountActiveAccount.getStoreFront()) == null) {
            strConcat = "";
        }
        if (strConcat.length() == 0 && (strConcat = f().valueForKey(DeviceStoreKeys.StoreFrontIdentifier)) == null) {
            strConcat = "";
        }
        BagConfig bagConfigLastBagConfig = d().lastBagConfig();
        String storefrontHeaderSuffix = bagConfigLastBagConfig != null ? bagConfigLastBagConfig.getStorefrontHeaderSuffix() : null;
        if (strConcat.length() > 0 && storefrontHeaderSuffix != null) {
            strConcat = strConcat.concat(storefrontHeaderSuffix);
        }
        if (strConcat.length() != 0 || C1151a.b() == null) {
            return strConcat;
        }
        BagConfig bagConfigB = C1151a.b();
        return (bagConfigB == null || (storeFrontId = bagConfigB.getStoreFrontId()) == null) ? "" : storeFrontId;
    }
}
