package lb;

import ai.C8535l;
import ai.C8541r;
import ai.C8543t;
import bb.C9908b;
import com.apple.android.music.C15357u;
import com.apple.android.music.foothill.impl.C12379a;
import com.apple.android.music.foothill.impl.C12381c;
import com.apple.android.music.foothill.impl.C12383e;
import com.apple.android.music.library2.C12867q;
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
import com.google.android.gms.internal.measurement.C17167h0;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p116F7.C1318a;
import p116F7.C1319b;
import p116F7.C1320c;
import p116F7.C1323f;
import p116F7.C1324g;
import p116F7.C1326i;
import p116F7.C1328k;
import p150H.C1787a;
import p170I.C2042A0;
import p170I.C2058I0;
import p326Pb.C4599a;
import p326Pb.C4603e;
import p388Sa.C5764A;
import p388Sa.C5765B;
import p388Sa.C5770G;
import p679hi.InterfaceC18961a;
import p713jb.C19476a;
import p713jb.C19485j;
import p796ob.C21169b;
import p994zb.C25789q;

/* JADX INFO: renamed from: lb.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C20307b {

    /* JADX INFO: renamed from: a */
    public final C19485j f65935a = new C19485j();

    /* JADX INFO: renamed from: b */
    public final C19476a f65936b = new C19476a();

    /* JADX INFO: renamed from: c */
    public final C8543t f65937c = C8535l.m11031b(new C5764A(3));

    /* JADX INFO: renamed from: d */
    public final C8543t f65938d = C8535l.m11031b(new C1326i(6));

    /* JADX INFO: renamed from: e */
    public final C8543t f65939e = C8535l.m11031b(new C2058I0(4));

    /* JADX INFO: renamed from: f */
    public final C8543t f65940f = C8535l.m11031b(new C15357u(2));

    /* JADX INFO: renamed from: g */
    public final C8543t f65941g = C8535l.m11031b(new C1328k(6));

    /* JADX INFO: renamed from: h */
    public final C8543t f65942h = C8535l.m11031b(new C5765B(4));

    /* JADX INFO: renamed from: i */
    public final C8543t f65943i = C8535l.m11031b(new C1318a(4));

    /* JADX INFO: renamed from: j */
    public final C8543t f65944j = C8535l.m11031b(new C1319b(this, 7));

    /* JADX INFO: renamed from: k */
    public final C8543t f65945k = C8535l.m11031b(new C1320c(this, 11));

    /* JADX INFO: renamed from: l */
    public final C8543t f65946l = C8535l.m11031b(new C2042A0(this, 16));

    /* JADX INFO: renamed from: m */
    public final C8543t f65947m = C8535l.m11031b(new C9908b(this, 5));

    /* JADX INFO: renamed from: n */
    public final C8543t f65948n = C8535l.m11031b(new C1323f(this, 13));

    /* JADX INFO: renamed from: o */
    public final C8543t f65949o = C8535l.m11031b(new C1324g(this, 10));

    /* JADX INFO: renamed from: p */
    public final C8543t f65950p = C8535l.m11031b(new C12867q(this, 5));

    /* JADX INFO: renamed from: q */
    public final C8543t f65951q = C8535l.m11031b(new C5770G(9));

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: lb.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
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
            $ENTRIES = C17167h0.m21477e(aVarArr);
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

    /* JADX INFO: renamed from: lb.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final C12381c f65952a;

        /* JADX INFO: renamed from: b */
        public final C12383e f65953b;

        /* JADX INFO: renamed from: c */
        public final C12379a f65954c;

        /* JADX INFO: renamed from: d */
        public final C21169b f65955d;

        /* JADX INFO: renamed from: e */
        public final C21169b f65956e;

        public b(C12381c c12381c, C12383e c12383e, C12379a c12379a, C21169b c21169b, C21169b c21169b2) {
            this.f65952a = c12381c;
            this.f65953b = c12383e;
            this.f65954c = c12379a;
            this.f65955d = c21169b;
            this.f65956e = c21169b2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f65952a.equals(bVar.f65952a) && this.f65953b.equals(bVar.f65953b) && this.f65954c.equals(bVar.f65954c) && this.f65955d.equals(bVar.f65955d) && this.f65956e.equals(bVar.f65956e);
        }

        public final int hashCode() {
            return this.f65956e.hashCode() + ((this.f65955d.hashCode() + ((this.f65954c.hashCode() + ((this.f65953b.hashCode() + (this.f65952a.hashCode() * 31)) * 31)) * 31)) * 31);
        }

        public final String toString() {
            return "FootHill(fairPlayCore=" + this.f65952a + ", mescal=" + this.f65953b + ", anisette=" + this.f65954c + ", fpdiBasicSession=" + this.f65955d + ", fpdiFullSession=" + this.f65956e + ")";
        }
    }

    /* JADX INFO: renamed from: b */
    public static Object m26789b(C20307b c20307b, a aVar, AbstractC18775c abstractC18775c, int i10) throws Exception {
        if ((i10 & 1) != 0) {
            aVar = a.None;
        }
        return c20307b.f65935a.m25840a(aVar, C19485j.a.f62646V2, abstractC18775c);
    }

    /* JADX INFO: renamed from: c */
    public static C4599a m26790c() {
        a cacheOptions = a.None;
        C19981l.m26525g(cacheOptions, "cacheOptions");
        C4599a c4599a = new C4599a();
        c4599a.f15549a = cacheOptions;
        c4599a.f15550b = null;
        c4599a.f15551c = null;
        return c4599a;
    }

    /* JADX INFO: renamed from: a */
    public final AccountStoreInterface m26791a() {
        return (AccountStoreInterface) this.f65946l.getValue();
    }

    /* JADX INFO: renamed from: d */
    public final ConfigurationStore m26792d() {
        return (ConfigurationStore) this.f65944j.getValue();
    }

    /* JADX INFO: renamed from: e */
    public final CookieStoreInterface m26793e() {
        return (CookieStoreInterface) this.f65947m.getValue();
    }

    /* JADX INFO: renamed from: f */
    public final DeviceStoreInterface m26794f() {
        return (DeviceStoreInterface) this.f65948n.getValue();
    }

    /* JADX INFO: renamed from: g */
    public final EncryptedKeyStoreInterface m26795g() {
        return (EncryptedKeyStoreInterface) this.f65949o.getValue();
    }

    /* JADX INFO: renamed from: h */
    public final b m26796h() {
        return (b) this.f65951q.getValue();
    }

    /* JADX INFO: renamed from: i */
    public final UserProfileStoreInterface m26797i() {
        return (UserProfileStoreInterface) this.f65945k.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0079 A[Catch: Exception -> 0x008a, TryCatch #0 {Exception -> 0x008a, blocks: (B:13:0x002a, B:28:0x0075, B:30:0x0079, B:33:0x0088), top: B:37:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: j */
    public final Object m26798j(boolean z10, AbstractC18775c abstractC18775c) {
        C20310e c20310e;
        ErrorCode errorCode;
        C20307b c20307b;
        ErrorCode errorCode2;
        UserProfile userProfile;
        if (abstractC18775c instanceof C20310e) {
            c20310e = (C20310e) abstractC18775c;
            int i10 = c20310e.f65968e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c20310e.f65968e = i10 - Integer.MIN_VALUE;
            } else {
                c20310e = new C20310e(this, abstractC18775c);
            }
        } else {
            c20310e = new C20310e(this, abstractC18775c);
        }
        Object objM6900a = c20310e.f65966c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c20310e.f65968e;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM6900a);
                C20311f c20311f = new C20311f(this, z10, null);
                c20310e.f65964a = this;
                c20310e.f65968e = 1;
                objM6900a = C4603e.m6900a(c20311f, c20310e);
                if (objM6900a != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                errorCode2 = c20310e.f65965b;
                c20307b = c20310e.f65964a;
                try {
                    C8541r.m11034b(objM6900a);
                    userProfile = (UserProfile) objM6900a;
                    if (userProfile != null) {
                        c20307b.m26797i().addProfile(userProfile);
                    }
                    Unit unit = Unit.f64582a;
                } catch (Exception unused) {
                }
                C19476a c19476a = c20307b.f65936b;
                return new AuthenticationResponse(errorCode2, new AuthData(c19476a.f62597c, c19476a.f62598d));
            }
            this = c20310e.f65964a;
            C8541r.m11034b(objM6900a);
            if (this.m26791a().isLoggedIn()) {
                long jDsid = this.m26791a().dsid();
                c20310e.f65964a = this;
                c20310e.f65965b = errorCode;
                c20310e.f65968e = 2;
                objM6900a = C25789q.m32202a(jDsid, c20310e);
                if (objM6900a != enumC18475a) {
                    c20307b = this;
                    errorCode2 = errorCode;
                    userProfile = (UserProfile) objM6900a;
                    if (userProfile != null) {
                        c20307b.m26797i().addProfile(userProfile);
                    }
                }
                return enumC18475a;
            }
            c20307b = this;
            errorCode2 = errorCode;
            Unit unit2 = Unit.f64582a;
        } catch (Exception unused2) {
            c20307b = this;
            errorCode2 = errorCode;
        }
        errorCode = (ErrorCode) objM6900a;
        C19476a c19476a2 = c20307b.f65936b;
        return new AuthenticationResponse(errorCode2, new AuthData(c19476a2.f62597c, c19476a2.f62598d));
    }

    /* JADX INFO: renamed from: k */
    public final String m26799k() {
        String strConcat;
        String storeFrontId;
        Account accountActiveAccount = m26791a().activeAccount();
        if (accountActiveAccount == null || (strConcat = accountActiveAccount.getStoreFront()) == null) {
            strConcat = "";
        }
        if (strConcat.length() == 0 && (strConcat = m26794f().valueForKey(DeviceStoreKeys.StoreFrontIdentifier)) == null) {
            strConcat = "";
        }
        BagConfig bagConfigLastBagConfig = m26792d().lastBagConfig();
        String storefrontHeaderSuffix = bagConfigLastBagConfig != null ? bagConfigLastBagConfig.getStorefrontHeaderSuffix() : null;
        if (strConcat.length() > 0 && storefrontHeaderSuffix != null) {
            strConcat = strConcat.concat(storefrontHeaderSuffix);
        }
        if (strConcat.length() != 0 || C1787a.m3016b() == null) {
            return strConcat;
        }
        BagConfig bagConfigM3016b = C1787a.m3016b();
        return (bagConfigM3016b == null || (storeFrontId = bagConfigM3016b.getStoreFrontId()) == null) ? "" : storeFrontId;
    }
}
