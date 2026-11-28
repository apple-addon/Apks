package p243lb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p203jb.j f64294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p203jb.a f64295b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p020ai.t f64296c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p020ai.t f64297d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p020ai.t f64298e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p020ai.t f64299f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p020ai.t f64300g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p020ai.t f64301h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p020ai.t f64302i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p020ai.t f64303j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p020ai.t f64304k;
    public final p020ai.t l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p020ai.t f64305m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final p020ai.t f64306n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final p020ai.t f64307o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final p020ai.t f64308p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final p020ai.t f64309q;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<lb.b.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ lb.b.a[] $VALUES = null;
        public static final lb.b.a AllowsExpiredBag = null;
        public static final lb.b.a IgnoresCache = null;
        public static final lb.b.a None = null;

        static {
                lb.b$a r0 = new lb.b$a
                java.lang.String r1 = "None"
                r2 = 0
                r0.<init>(r1, r2)
                lb.b.a.None = r0
                lb.b$a r1 = new lb.b$a
                java.lang.String r2 = "AllowsExpiredBag"
                r3 = 1
                r1.<init>(r2, r3)
                lb.b.a.AllowsExpiredBag = r1
                lb.b$a r2 = new lb.b$a
                java.lang.String r3 = "IgnoresCache"
                r4 = 2
                r2.<init>(r3, r4)
                lb.b.a.IgnoresCache = r2
                lb.b$a[] r0 = new lb.b.a[]{r0, r1, r2}
                lb.b.a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                lb.b.a.$ENTRIES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static lb.b.a valueOf(java.lang.String r1) {
                java.lang.Class<lb.b$a> r0 = lb.b.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                lb.b$a r1 = (lb.b.a) r1
                return r1
        }

        public static lb.b.a[] values() {
                lb.b$a[] r0 = lb.b.a.$VALUES
                java.lang.Object r0 = r0.clone()
                lb.b$a[] r0 = (lb.b.a[]) r0
                return r0
        }
    }

    /* JADX INFO: renamed from: lb.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0759b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.apple.android.music.foothill.impl.c f64310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final com.apple.android.music.foothill.impl.e f64311b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final com.apple.android.music.foothill.impl.a f64312c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final p301ob.b f64313d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final p301ob.b f64314e;

        public C0759b(com.apple.android.music.foothill.impl.c r1, com.apple.android.music.foothill.impl.e r2, com.apple.android.music.foothill.impl.a r3, p301ob.b r4, p301ob.b r5) {
                r0 = this;
                r0.<init>()
                r0.f64310a = r1
                r0.f64311b = r2
                r0.f64312c = r3
                r0.f64313d = r4
                r0.f64314e = r5
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L3
                goto L42
            L3:
                boolean r0 = r3 instanceof p243lb.b.C0759b
                if (r0 != 0) goto L8
                goto L40
            L8:
                lb.b$b r3 = (p243lb.b.C0759b) r3
                com.apple.android.music.foothill.impl.c r0 = r3.f64310a
                com.apple.android.music.foothill.impl.c r1 = r2.f64310a
                boolean r0 = r1.equals(r0)
                if (r0 != 0) goto L15
                goto L40
            L15:
                com.apple.android.music.foothill.impl.e r0 = r2.f64311b
                com.apple.android.music.foothill.impl.e r1 = r3.f64311b
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L20
                goto L40
            L20:
                com.apple.android.music.foothill.impl.a r0 = r2.f64312c
                com.apple.android.music.foothill.impl.a r1 = r3.f64312c
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L2b
                goto L40
            L2b:
                ob.b r0 = r2.f64313d
                ob.b r1 = r3.f64313d
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L36
                goto L40
            L36:
                ob.b r2 = r2.f64314e
                ob.b r3 = r3.f64314e
                boolean r2 = r2.equals(r3)
                if (r2 != 0) goto L42
            L40:
                r2 = 0
                return r2
            L42:
                r2 = 1
                return r2
        }

        public final int hashCode() {
                r2 = this;
                com.apple.android.music.foothill.impl.c r0 = r2.f64310a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                com.apple.android.music.foothill.impl.e r1 = r2.f64311b
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                int r1 = r1 * 31
                com.apple.android.music.foothill.impl.a r0 = r2.f64312c
                int r0 = r0.hashCode()
                int r0 = r0 + r1
                int r0 = r0 * 31
                ob.b r1 = r2.f64313d
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                int r1 = r1 * 31
                ob.b r2 = r2.f64314e
                int r2 = r2.hashCode()
                int r2 = r2 + r1
                return r2
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "FootHill(fairPlayCore="
                r0.<init>(r1)
                com.apple.android.music.foothill.impl.c r1 = r2.f64310a
                r0.append(r1)
                java.lang.String r1 = ", mescal="
                r0.append(r1)
                com.apple.android.music.foothill.impl.e r1 = r2.f64311b
                r0.append(r1)
                java.lang.String r1 = ", anisette="
                r0.append(r1)
                com.apple.android.music.foothill.impl.a r1 = r2.f64312c
                r0.append(r1)
                java.lang.String r1 = ", fpdiBasicSession="
                r0.append(r1)
                ob.b r1 = r2.f64313d
                r0.append(r1)
                java.lang.String r1 = ", fpdiFullSession="
                r0.append(r1)
                ob.b r2 = r2.f64314e
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    public b() {
            r2 = this;
            r2.<init>()
            jb.j r0 = new jb.j
            r0.<init>()
            r2.f64294a = r0
            jb.a r0 = new jb.a
            r0.<init>()
            r2.f64295b = r0
            Sa.A r0 = new Sa.A
            r1 = 3
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.f64296c = r0
            F7.i r0 = new F7.i
            r1 = 6
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.f64297d = r0
            I.I0 r0 = new I.I0
            r1 = 4
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.f64298e = r0
            com.apple.android.music.u r0 = new com.apple.android.music.u
            r1 = 2
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.f64299f = r0
            F7.k r0 = new F7.k
            r1 = 6
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.f64300g = r0
            Sa.B r0 = new Sa.B
            r1 = 4
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.f64301h = r0
            F7.a r0 = new F7.a
            r1 = 4
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.f64302i = r0
            F7.b r0 = new F7.b
            r1 = 7
            r0.<init>(r2, r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.f64303j = r0
            F7.c r0 = new F7.c
            r1 = 11
            r0.<init>(r2, r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.f64304k = r0
            I.A0 r0 = new I.A0
            r1 = 16
            r0.<init>(r2, r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.l = r0
            bb.b r0 = new bb.b
            r1 = 5
            r0.<init>(r2, r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.f64305m = r0
            F7.f r0 = new F7.f
            r1 = 13
            r0.<init>(r2, r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.f64306n = r0
            F7.g r0 = new F7.g
            r1 = 10
            r0.<init>(r2, r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.f64307o = r0
            com.apple.android.music.library2.q r0 = new com.apple.android.music.library2.q
            r1 = 5
            r0.<init>(r2, r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.f64308p = r0
            Sa.G r0 = new Sa.G
            r1 = 9
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.f64309q = r0
            return
    }

    public static java.lang.Object b(p243lb.b r0, lb.b.a r1, p150gi.c r2, int r3) throws java.lang.Exception {
            r3 = r3 & 1
            if (r3 == 0) goto L6
            lb.b$a r1 = lb.b.a.None
        L6:
            jb.j$a r3 = jb.j.a.f61057V2
            jb.j r0 = r0.f64294a
            java.lang.Object r0 = r0.a(r1, r3, r2)
            return r0
    }

    public static Pb.a c() {
            lb.b$a r0 = lb.b.a.None
            java.lang.String r1 = "cacheOptions"
            kotlin.jvm.internal.l.g(r0, r1)
            Pb.a r1 = new Pb.a
            r1.<init>()
            r1.f15359a = r0
            r0 = 0
            r1.f15360b = r0
            r1.f15361c = r0
            return r1
    }

    public final com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface a() {
            r0 = this;
            ai.t r0 = r0.l
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = (com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface) r0
            return r0
    }

    public final com.apple.android.music.storeapi.stores.ConfigurationStore d() {
            r0 = this;
            ai.t r0 = r0.f64303j
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.storeapi.stores.ConfigurationStore r0 = (com.apple.android.music.storeapi.stores.ConfigurationStore) r0
            return r0
    }

    public final com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface e() {
            r0 = this;
            ai.t r0 = r0.f64305m
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface r0 = (com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface) r0
            return r0
    }

    public final com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface f() {
            r0 = this;
            ai.t r0 = r0.f64306n
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface r0 = (com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface) r0
            return r0
    }

    public final com.apple.android.music.storeapi.stores.interfaces.EncryptedKeyStoreInterface g() {
            r0 = this;
            ai.t r0 = r0.f64307o
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.storeapi.stores.interfaces.EncryptedKeyStoreInterface r0 = (com.apple.android.music.storeapi.stores.interfaces.EncryptedKeyStoreInterface) r0
            return r0
    }

    public final p243lb.b.C0759b h() {
            r0 = this;
            ai.t r0 = r0.f64309q
            java.lang.Object r0 = r0.getValue()
            lb.b$b r0 = (p243lb.b.C0759b) r0
            return r0
    }

    public final com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface i() {
            r0 = this;
            ai.t r0 = r0.f64304k
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface r0 = (com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface) r0
            return r0
    }

    public final java.lang.Object j(boolean r8, p150gi.c r9) {
            r7 = this;
            boolean r0 = r9 instanceof p243lb.e
            if (r0 == 0) goto L13
            r0 = r9
            lb.e r0 = (p243lb.e) r0
            int r1 = r0.f64326e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f64326e = r1
            goto L18
        L13:
            lb.e r0 = new lb.e
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f64324c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f64326e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            com.apple.android.music.storeapi.model.ErrorCode r7 = r0.f64323b
            lb.b r8 = r0.f64322a
            p020ai.r.b(r9)     // Catch: java.lang.Exception -> L8a
            goto L75
        L2e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L36:
            lb.b r7 = r0.f64322a
            p020ai.r.b(r9)
            goto L50
        L3c:
            p020ai.r.b(r9)
            lb.f r9 = new lb.f
            r2 = 0
            r9.<init>(r7, r8, r2)
            r0.f64322a = r7
            r0.f64326e = r4
            java.lang.Object r9 = Pb.e.a(r9, r0)
            if (r9 != r1) goto L50
            goto L71
        L50:
            r8 = r9
            com.apple.android.music.storeapi.model.ErrorCode r8 = (com.apple.android.music.storeapi.model.ErrorCode) r8
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r9 = r7.a()     // Catch: java.lang.Exception -> L81
            boolean r9 = r9.isLoggedIn()     // Catch: java.lang.Exception -> L81
            if (r9 == 0) goto L85
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r9 = r7.a()     // Catch: java.lang.Exception -> L81
            long r4 = r9.dsid()     // Catch: java.lang.Exception -> L81
            r0.f64322a = r7     // Catch: java.lang.Exception -> L81
            r0.f64323b = r8     // Catch: java.lang.Exception -> L81
            r0.f64326e = r3     // Catch: java.lang.Exception -> L81
            java.lang.Object r9 = p516zb.q.a(r4, r0)     // Catch: java.lang.Exception -> L81
            if (r9 != r1) goto L72
        L71:
            return r1
        L72:
            r6 = r8
            r8 = r7
            r7 = r6
        L75:
            com.apple.android.music.storeapi.model.UserProfile r9 = (com.apple.android.music.storeapi.model.UserProfile) r9     // Catch: java.lang.Exception -> L8a
            if (r9 == 0) goto L88
            com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface r0 = r8.i()     // Catch: java.lang.Exception -> L8a
            r0.addProfile(r9)     // Catch: java.lang.Exception -> L8a
            goto L88
        L81:
            r6 = r8
            r8 = r7
            r7 = r6
            goto L8a
        L85:
            r6 = r8
            r8 = r7
            r7 = r6
        L88:
            kotlin.Unit r9 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L8a
        L8a:
            com.apple.android.music.storeapi.model.responses.AuthenticationResponse r9 = new com.apple.android.music.storeapi.model.responses.AuthenticationResponse
            com.apple.android.music.storeapi.model.responses.AuthData r0 = new com.apple.android.music.storeapi.model.responses.AuthData
            jb.a r8 = r8.f64295b
            java.lang.String r1 = r8.f61009c
            java.lang.String r8 = r8.f61010d
            r0.<init>(r1, r8)
            r9.<init>(r7, r0)
            return r9
    }

    public final java.lang.String k() {
            r3 = this;
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r3.a()
            com.apple.android.music.storeapi.model.Account r0 = r0.activeAccount()
            java.lang.String r1 = ""
            if (r0 == 0) goto L12
            java.lang.String r0 = r0.getStoreFront()
            if (r0 != 0) goto L13
        L12:
            r0 = r1
        L13:
            int r2 = r0.length()
            if (r2 != 0) goto L26
            com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface r0 = r3.f()
            java.lang.String r2 = "StoreFrontIdentifier"
            java.lang.String r0 = r0.valueForKey(r2)
            if (r0 != 0) goto L26
            r0 = r1
        L26:
            com.apple.android.music.storeapi.stores.ConfigurationStore r3 = r3.d()
            com.apple.android.music.storeapi.model.BagConfig r3 = r3.lastBagConfig()
            if (r3 == 0) goto L35
            java.lang.String r3 = r3.getStorefrontHeaderSuffix()
            goto L36
        L35:
            r3 = 0
        L36:
            int r2 = r0.length()
            if (r2 <= 0) goto L42
            if (r3 == 0) goto L42
            java.lang.String r0 = r0.concat(r3)
        L42:
            int r3 = r0.length()
            if (r3 != 0) goto L5d
            com.apple.android.music.storeapi.model.BagConfig r3 = H.C1151a.b()
            if (r3 == 0) goto L5d
            com.apple.android.music.storeapi.model.BagConfig r3 = H.C1151a.b()
            if (r3 == 0) goto L5c
            java.lang.String r3 = r3.getStoreFrontId()
            if (r3 != 0) goto L5b
            goto L5c
        L5b:
            return r3
        L5c:
            return r1
        L5d:
            return r0
    }
}
