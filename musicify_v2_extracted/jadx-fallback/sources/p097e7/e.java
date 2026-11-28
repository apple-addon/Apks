package p097e7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f57146a;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.bootstrapper.amskit.BasicAccountProvider", f = "BasicAccountProvider.kt", l = {67}, m = "saveNewAccount")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p097e7.e f57147a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.apple.android.music.storeapi.model.Account f57148b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f57149c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p097e7.e f57150d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f57151e;

        public a(p097e7.e r1, kotlin.coroutines.Continuation<? super e7.e.a> r2) {
                r0 = this;
                r0.f57150d = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f57149c = r2
                int r2 = r1.f57151e
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f57151e = r2
                e7.e r2 = r1.f57150d
                r0 = 0
                java.lang.Object r1 = r2.saveNewAccount(r0, r1)
                return r1
        }
    }

    public e() {
            r1 = this;
            r1.<init>()
            java.lang.Class<e7.e> r0 = p097e7.e.class
            java.lang.String r0 = r0.getSimpleName()
            r1.f57146a = r0
            return
    }

    public static java.lang.String a(gk.l r2) {
            boolean r0 = r2 instanceof gk.B
            r1 = 0
            if (r0 == 0) goto L8
            gk.B r2 = (gk.B) r2
            goto L9
        L8:
            r2 = r1
        L9:
            if (r2 == 0) goto L10
            java.lang.String r2 = r2.d()
            return r2
        L10:
            return r1
    }

    @Override // com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage
    /* JADX INFO: renamed from: addCookieForAccount-v3sQxsQ */
    public final java.lang.Object mo199addCookieForAccountv3sQxsQ(long r6, java.lang.String r8, com.apple.mediaservices.amskit.accounts.Cookie r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
            r5 = this;
            r5 = 10
            E1.M.u(r5, r6)
            r9.getExpirationTimePoint()
            r9.toString()
            java.lang.String r5 = r9.getDomain()
            java.lang.String r8 = "."
            r10 = 0
            boolean r5 = Gj.w.E(r5, r8, r10)
            r8 = 1
            if (r5 == 0) goto L22
            java.lang.String r5 = r9.getDomain()
            java.lang.String r5 = Gj.B.m0(r8, r5)
            goto L26
        L22:
            java.lang.String r5 = r9.getDomain()
        L26:
            jk.l$a r0 = new jk.l$a
            r0.<init>()
            java.lang.String r1 = r9.getName()
            java.lang.String r2 = "name"
            kotlin.jvm.internal.l.g(r1, r2)
            java.lang.CharSequence r2 = Gj.A.k0(r1)
            java.lang.String r2 = r2.toString()
            boolean r2 = kotlin.jvm.internal.l.c(r2, r1)
            if (r2 == 0) goto Lda
            r0.f61424a = r1
            java.lang.String r1 = r9.getValue()
            java.lang.String r2 = "value"
            kotlin.jvm.internal.l.g(r1, r2)
            java.lang.CharSequence r2 = Gj.A.k0(r1)
            java.lang.String r2 = r2.toString()
            boolean r2 = kotlin.jvm.internal.l.c(r2, r1)
            if (r2 == 0) goto Ld2
            r0.f61425b = r1
            java.lang.String r1 = "domain"
            kotlin.jvm.internal.l.g(r5, r1)
            java.lang.String r1 = Bh.b.k(r5)
            if (r1 == 0) goto Lc6
            r0.f61427d = r1
            java.lang.String r5 = r9.getPath()
            java.lang.String r1 = "path"
            kotlin.jvm.internal.l.g(r5, r1)
            java.lang.String r1 = "/"
            boolean r10 = Gj.w.E(r5, r1, r10)
            if (r10 == 0) goto Lbe
            r0.f61428e = r5
            java.lang.Long r5 = r9.getExpirationTimePoint()
            if (r5 == 0) goto L9d
            long r1 = r5.longValue()
            r3 = 0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 > 0) goto L8f
            r1 = -9223372036854775808
        L8f:
            r3 = 253402300799999(0xe677d21fdbff, double:1.251973714024093E-309)
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 <= 0) goto L99
            r1 = r3
        L99:
            r0.f61426c = r1
            r0.f61430g = r8
        L9d:
            boolean r5 = r9.isSecureOnly()
            if (r5 == 0) goto La5
            r0.f61429f = r8
        La5:
            jk.l r5 = r0.a()
            r5.toString()
            lb.b r8 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface r8 = r8.e()
            java.lang.String r5 = r5.toString()
            r8.setCookieFromHeaderValue(r5, r6)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        Lbe:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "path must start with '/'"
            r5.<init>(r6)
            throw r5
        Lc6:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "unexpected domain: "
            java.lang.String r5 = r7.concat(r5)
            r6.<init>(r5)
            throw r6
        Ld2:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "value is not trimmed"
            r5.<init>(r6)
            throw r5
        Lda:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "name is not trimmed"
            r5.<init>(r6)
            throw r5
    }

    @Override // com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage
    public final java.lang.Object getAccounts(kotlin.coroutines.Continuation<? super java.util.List<com.apple.mediaservices.amskit.accounts.MediaAccount>> r18) {
            r17 = this;
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface r0 = r0.f()
            java.lang.String r1 = "StoreFrontIdentifier"
            java.lang.String r0 = r0.valueForKey(r1)
            lb.b r1 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r1 = r1.a()
            java.util.List r1 = r1.accounts()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r4 = p042bi.p.A(r1, r3)
            r2.<init>(r4)
            java.util.Iterator r1 = r1.iterator()
        L2b:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L276
            java.lang.Object r4 = r1.next()
            com.apple.android.music.storeapi.model.Account r4 = (com.apple.android.music.storeapi.model.Account) r4
            long r5 = r4.getDsid()
            r7 = 0
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 == 0) goto L4b
            java.lang.String r5 = r4.getStoreFront()
            int r5 = r5.length()
            if (r5 != 0) goto L56
        L4b:
            if (r0 != 0) goto L52
            java.lang.String r5 = r4.getStoreFront()
            goto L53
        L52:
            r5 = r0
        L53:
            r4.setStoreFront(r5)
        L56:
            e7.a$a r5 = p097e7.a.f57123b
            java.lang.String r5 = r5.getAccountClientIdentifier()
            java.lang.String r6 = "getAccountClientIdentifier(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            long r9 = r4.getDsid()
            int r6 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            r9 = 0
            if (r6 != 0) goto L6c
            r6 = 1
            goto L6d
        L6c:
            r6 = r9
        L6d:
            if (r6 == 0) goto L76
            com.apple.mediaservices.amskit.accounts.AccountIdentity$Companion r10 = com.apple.mediaservices.amskit.accounts.AccountIdentity.Companion
            com.apple.mediaservices.amskit.accounts.AccountIdentity r10 = r10.local()
            goto L8a
        L76:
            com.apple.mediaservices.amskit.accounts.AccountIdentity r11 = new com.apple.mediaservices.amskit.accounts.AccountIdentity
            java.lang.String r12 = r4.getAltDsid()
            long r13 = r4.getDsid()
            java.lang.String r15 = r4.getId()
            r16 = 0
            r11.<init>(r12, r13, r15, r16)
            r10 = r11
        L8a:
            com.apple.mediaservices.amskit.accounts.MediaAccount r11 = new com.apple.mediaservices.amskit.accounts.MediaAccount
            java.lang.String r12 = r4.getGuid()
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap$Companion r13 = com.apple.mediaservices.amskit.datastorage.AMSAnyMap.Companion
            java.lang.String r14 = "{}"
            com.apple.mediaservices.amskit.bindings.Expected r13 = r13.fromJson(r14)
            java.lang.Object r13 = r13.getOrThrow()
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r13 = (com.apple.mediaservices.amskit.datastorage.AMSAnyMap) r13
            r11.<init>(r10, r12, r13)
            if (r6 == 0) goto La4
            goto La8
        La4:
            boolean r9 = r4.getActive()
        La8:
            r11.setIsActive(r9, r5)
            r11.setIsLocal(r6, r5)
            java.lang.String r9 = r4.getStoreFront()
            java.lang.String r10 = ""
            boolean r9 = kotlin.jvm.internal.l.c(r9, r10)
            if (r9 == 0) goto Lbc
            r9 = 0
            goto Lc0
        Lbc:
            java.lang.String r9 = r4.getStoreFront()
        Lc0:
            r11.setStorefront(r9, r5)
            com.apple.mediaservices.amskit.datastorage.AMSAny$Companion r9 = com.apple.mediaservices.amskit.datastorage.AMSAny.Companion
            java.lang.String r10 = r4.getCreditString()
            gk.B r10 = gk.m.c(r10)
            java.lang.String r10 = r10.toString()
            com.apple.mediaservices.amskit.bindings.Expected r10 = r9.fromJson(r10)
            java.lang.Object r10 = r10.getOrThrow()
            com.apple.mediaservices.amskit.datastorage.AMSAny r10 = (com.apple.mediaservices.amskit.datastorage.AMSAny) r10
            java.lang.String r12 = "accountCredits"
            r11.setProperty(r12, r10)
            java.lang.String r10 = r4.getLastName()
            gk.B r10 = gk.m.c(r10)
            java.lang.String r10 = r10.toString()
            com.apple.mediaservices.amskit.bindings.Expected r10 = r9.fromJson(r10)
            java.lang.Object r10 = r10.getOrThrow()
            com.apple.mediaservices.amskit.datastorage.AMSAny r10 = (com.apple.mediaservices.amskit.datastorage.AMSAny) r10
            java.lang.String r12 = "lastName"
            r11.setProperty(r12, r10)
            java.lang.String r10 = r4.getFirstName()
            gk.B r10 = gk.m.c(r10)
            java.lang.String r10 = r10.toString()
            com.apple.mediaservices.amskit.bindings.Expected r10 = r9.fromJson(r10)
            java.lang.Object r10 = r10.getOrThrow()
            com.apple.mediaservices.amskit.datastorage.AMSAny r10 = (com.apple.mediaservices.amskit.datastorage.AMSAny) r10
            java.lang.String r12 = "firstName"
            r11.setProperty(r12, r10)
            java.lang.String r10 = r4.getAccountFlagsJson()
            com.apple.mediaservices.amskit.bindings.Expected r10 = r9.fromJson(r10)
            java.lang.Object r10 = r10.getOrThrow()
            com.apple.mediaservices.amskit.datastorage.AMSAny r10 = (com.apple.mediaservices.amskit.datastorage.AMSAny) r10
            java.lang.String r12 = "accountFlags"
            r11.setProperty(r12, r10)
            java.lang.String r10 = r4.getPrivacyAcknowledgement()
            int r10 = r10.length()
            if (r10 != 0) goto L139
            com.apple.mediaservices.amskit.datastorage.AMSAny r10 = new com.apple.mediaservices.amskit.datastorage.AMSAny
            r10.<init>()
            goto L147
        L139:
            java.lang.String r10 = r4.getPrivacyAcknowledgement()
            com.apple.mediaservices.amskit.bindings.Expected r10 = r9.fromJson(r10)
            java.lang.Object r10 = r10.getOrThrow()
            com.apple.mediaservices.amskit.datastorage.AMSAny r10 = (com.apple.mediaservices.amskit.datastorage.AMSAny) r10
        L147:
            java.lang.String r12 = "privacyAcknowledgement"
            r11.setProperty(r12, r10)
            lb.b r10 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface r10 = r10.f()
            java.lang.String r10 = r4.getxToken(r10)
            gk.B r10 = gk.m.c(r10)
            java.lang.String r10 = r10.toString()
            com.apple.mediaservices.amskit.bindings.Expected r10 = r9.fromJson(r10)
            java.lang.Object r10 = r10.getOrThrow()
            com.apple.mediaservices.amskit.datastorage.AMSAny r10 = (com.apple.mediaservices.amskit.datastorage.AMSAny) r10
            java.lang.String r12 = "passwordtoken"
            r11.setProperty(r12, r10)
            boolean r10 = r4.getMergedPrivacyAcknowledgement()
            if (r10 == 0) goto L194
            boolean r10 = r4.getMergedPrivacyAcknowledgement()
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            gk.B r10 = gk.m.a(r10)
            java.lang.String r10 = r10.toString()
            com.apple.mediaservices.amskit.bindings.Expected r10 = r9.fromJson(r10)
            java.lang.Object r10 = r10.getOrThrow()
            com.apple.mediaservices.amskit.datastorage.AMSAny r10 = (com.apple.mediaservices.amskit.datastorage.AMSAny) r10
            java.lang.String r12 = "mergedPrivacyAcknowledgements"
            r11.setProperty(r12, r10)
        L194:
            java.lang.String r10 = r4.getContinuationKeyToken()
            int r10 = r10.length()
            if (r10 <= 0) goto L1b9
            java.lang.String r10 = r4.getContinuationKeyToken()
            gk.B r10 = gk.m.c(r10)
            java.lang.String r10 = r10.toString()
            com.apple.mediaservices.amskit.bindings.Expected r10 = r9.fromJson(r10)
            java.lang.Object r10 = r10.getOrThrow()
            com.apple.mediaservices.amskit.datastorage.AMSAny r10 = (com.apple.mediaservices.amskit.datastorage.AMSAny) r10
            java.lang.String r12 = "com.apple.gs.ck"
            r11.setProperty(r12, r10)
        L1b9:
            java.lang.String r10 = r4.getIdmsAuthToken()
            int r10 = r10.length()
            if (r10 <= 0) goto L1de
            java.lang.String r10 = r4.getIdmsAuthToken()
            gk.B r10 = gk.m.c(r10)
            java.lang.String r10 = r10.toString()
            com.apple.mediaservices.amskit.bindings.Expected r10 = r9.fromJson(r10)
            java.lang.Object r10 = r10.getOrThrow()
            com.apple.mediaservices.amskit.datastorage.AMSAny r10 = (com.apple.mediaservices.amskit.datastorage.AMSAny) r10
            java.lang.String r12 = "com.apple.gs.idms.auth"
            r11.setProperty(r12, r10)
        L1de:
            java.lang.String r10 = r4.getIdmsHeartbeatToken()
            int r10 = r10.length()
            if (r10 <= 0) goto L203
            java.lang.String r10 = r4.getIdmsHeartbeatToken()
            gk.B r10 = gk.m.c(r10)
            java.lang.String r10 = r10.toString()
            com.apple.mediaservices.amskit.bindings.Expected r10 = r9.fromJson(r10)
            java.lang.Object r10 = r10.getOrThrow()
            com.apple.mediaservices.amskit.datastorage.AMSAny r10 = (com.apple.mediaservices.amskit.datastorage.AMSAny) r10
            java.lang.String r12 = "com.apple.gs.idms.hb"
            r11.setProperty(r12, r10)
        L203:
            java.lang.String r10 = r4.getIdmsPersonalEmailToken()
            int r10 = r10.length()
            if (r10 <= 0) goto L228
            java.lang.String r10 = r4.getIdmsPersonalEmailToken()
            gk.B r10 = gk.m.c(r10)
            java.lang.String r10 = r10.toString()
            com.apple.mediaservices.amskit.bindings.Expected r10 = r9.fromJson(r10)
            java.lang.Object r10 = r10.getOrThrow()
            com.apple.mediaservices.amskit.datastorage.AMSAny r10 = (com.apple.mediaservices.amskit.datastorage.AMSAny) r10
            java.lang.String r12 = "com.apple.gs.idms.pet"
            r11.setProperty(r12, r10)
        L228:
            long r12 = r4.m162getLastLivenessTimestampsVKNKU()
            int r7 = (r12 > r7 ? 1 : (r12 == r7 ? 0 : -1))
            if (r7 == 0) goto L247
            long r7 = r4.m162getLastLivenessTimestampsVKNKU()
            java.lang.String r4 = java.lang.Long.toUnsignedString(r7)
            com.apple.mediaservices.amskit.bindings.Expected r4 = r9.fromJson(r4)
            java.lang.Object r4 = r4.getOrThrow()
            com.apple.mediaservices.amskit.datastorage.AMSAny r4 = (com.apple.mediaservices.amskit.datastorage.AMSAny) r4
            java.lang.String r7 = "lastLivenessTimestamp"
            r11.setProperty(r7, r4)
        L247:
            if (r6 != 0) goto L26e
            gk.e r4 = new gk.e
            r4.<init>()
            gk.B r5 = gk.m.c(r5)
            r4.a(r5)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            gk.d r4 = r4.b()
            java.lang.String r4 = r4.toString()
            com.apple.mediaservices.amskit.bindings.Expected r4 = r9.fromJson(r4)
            java.lang.Object r4 = r4.getOrThrow()
            com.apple.mediaservices.amskit.datastorage.AMSAny r4 = (com.apple.mediaservices.amskit.datastorage.AMSAny) r4
            java.lang.String r5 = "activeIdentifiers"
            r11.setProperty(r5, r4)
        L26e:
            r11.takeModifiedProperties()
            r2.add(r11)
            goto L2b
        L276:
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = p042bi.p.A(r2, r3)
            r0.<init>(r1)
            java.util.Iterator r1 = r2.iterator()
        L283:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L2b0
            java.lang.Object r4 = r1.next()
            com.apple.mediaservices.amskit.accounts.MediaAccount r4 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r4
            com.apple.mediaservices.amskit.accounts.AccountIdentity r4 = r4.getIdentity()
            long r4 = r4.m198getDsidsVKNKU()
            java.lang.String r4 = E1.M.u(r3, r4)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r4)
            java.lang.String r4 = ", "
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            r0.add(r4)
            goto L283
        L2b0:
            r0.toString()
            return r2
    }

    @Override // com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage
    /* JADX INFO: renamed from: getCookieForAccount-4PLdz1A */
    public final java.lang.Object mo200getCookieForAccount4PLdz1A(long r13, kotlin.coroutines.Continuation<? super java.util.List<com.apple.mediaservices.amskit.accounts.Cookie>> r15) {
            r12 = this;
            lb.b r12 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface r12 = r12.e()
            java.util.List r12 = r12.allCookiesForUser(r13)
            r15 = 10
            E1.M.u(r15, r13)
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = p042bi.p.A(r12, r15)
            r0.<init>(r1)
            java.util.Iterator r1 = r12.iterator()
        L20:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L51
            java.lang.Object r2 = r1.next()
            com.apple.android.music.storeapi.model.Cookie r2 = (com.apple.android.music.storeapi.model.Cookie) r2
            java.lang.String r3 = r2.getName()
            java.lang.String r2 = r2.getValue()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r3)
            java.lang.String r3 = "="
            r4.append(r3)
            r4.append(r2)
            java.lang.String r2 = ", "
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            r0.add(r2)
            goto L20
        L51:
            r0.toString()
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = p042bi.p.A(r12, r15)
            r0.<init>(r1)
            java.util.Iterator r12 = r12.iterator()
        L61:
            boolean r1 = r12.hasNext()
            if (r1 == 0) goto Lb4
            java.lang.Object r1 = r12.next()
            com.apple.android.music.storeapi.model.Cookie r1 = (com.apple.android.music.storeapi.model.Cookie) r1
            boolean r2 = r1.expired()
            if (r2 == 0) goto L79
            E1.M.u(r15, r13)
            r1.toString()
        L79:
            com.apple.mediaservices.amskit.accounts.Cookie r3 = new com.apple.mediaservices.amskit.accounts.Cookie
            java.lang.String r4 = r1.getName()
            java.lang.String r5 = r1.getValue()
            java.lang.String r6 = r1.getDomain()
            java.lang.String r7 = r1.getPath()
            long r8 = r1.getExpiration()
            r10 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r2 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r2 != 0) goto L9b
            r2 = 0
        L99:
            r8 = r2
            goto La5
        L9b:
            long r8 = r1.getExpiration()
            java.lang.Long r2 = new java.lang.Long
            r2.<init>(r8)
            goto L99
        La5:
            boolean r9 = r1.getSecure()
            boolean r10 = r1.getDiscard()
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            r0.add(r3)
            goto L61
        Lb4:
            return r0
    }

    @Override // com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage
    public final java.lang.Object removeAccount(java.lang.String r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.a()
            long r1 = java.lang.Long.parseLong(r1)
            com.apple.android.music.storeapi.model.Account r0 = r0.account(r1)
            if (r0 == 0) goto L20
            r0.toString()
            lb.b r1 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r1 = r1.a()
            r1.removeAccount(r0)
        L20:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    @Override // com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage
    /* JADX INFO: renamed from: removeAllCookieForAccount-4PLdz1A */
    public final java.lang.Object mo201removeAllCookieForAccount4PLdz1A(long r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r0 = this;
            r0 = 10
            E1.M.u(r0, r1)
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface r0 = r0.e()
            r0.clear(r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    @Override // com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage
    /* JADX INFO: renamed from: removeCookieForAccount-E0BElUM */
    public final java.lang.Object mo202removeCookieForAccountE0BElUM(long r1, java.lang.String r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r0 = this;
            r0 = 10
            E1.M.u(r0, r1)
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface r0 = r0.e()
            r0.removeCookieByName(r3, r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    @Override // com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage
    public final java.lang.Object saveNewAccount(com.apple.mediaservices.amskit.accounts.MediaAccount r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
            r9 = this;
            boolean r0 = r11 instanceof e7.e.a
            if (r0 == 0) goto L13
            r0 = r11
            e7.e$a r0 = (e7.e.a) r0
            int r1 = r0.f57151e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f57151e = r1
            goto L18
        L13:
            e7.e$a r0 = new e7.e$a
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.f57149c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f57151e
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            com.apple.android.music.storeapi.model.Account r9 = r0.f57148b
            e7.e r10 = r0.f57147a
            p020ai.r.b(r11)
            r6 = r9
            r9 = r10
            goto L1e0
        L2e:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L36:
            p020ai.r.b(r11)
            java.util.Objects.toString(r10)
            e7.a$a r11 = p097e7.a.f57123b
            java.lang.String r2 = r11.getAccountClientIdentifier()
            java.lang.String r4 = "getAccountClientIdentifier(...)"
            kotlin.jvm.internal.l.f(r2, r4)
            java.lang.String r5 = "<this>"
            kotlin.jvm.internal.l.g(r10, r5)
            com.apple.android.music.storeapi.model.Account r6 = new com.apple.android.music.storeapi.model.Account
            r6.<init>()
            java.lang.String r7 = r10.getIdentifier()
            r6.setGuid(r7)
            com.apple.mediaservices.amskit.accounts.AccountIdentity r7 = r10.getIdentity()
            java.lang.String r7 = r7.getAltDSID()
            r6.setAltDsid(r7)
            com.apple.mediaservices.amskit.accounts.AccountIdentity r7 = r10.getIdentity()
            long r7 = r7.m198getDsidsVKNKU()
            r6.setDsid(r7)
            com.apple.mediaservices.amskit.accounts.AccountIdentity r7 = r10.getIdentity()
            java.lang.String r7 = r7.getUsername()
            r6.setId(r7)
            boolean r7 = r10.getIsActive(r2)
            r6.setActive(r7)
            java.lang.String r7 = "accountCredits"
            com.apple.mediaservices.amskit.datastorage.AMSAny r7 = r10.getProperty(r7)
            java.lang.String r7 = r7.toString()
            r6.setCreditString(r7)
            java.lang.String r7 = "firstName"
            com.apple.mediaservices.amskit.datastorage.AMSAny r7 = r10.getProperty(r7)
            java.lang.String r7 = r7.toString()
            r6.setFirstName(r7)
            java.lang.String r7 = "lastName"
            com.apple.mediaservices.amskit.datastorage.AMSAny r7 = r10.getProperty(r7)
            java.lang.String r7 = r7.toString()
            r6.setLastName(r7)
            java.lang.String r2 = r10.getStorefront(r2)
            if (r2 != 0) goto Laf
            java.lang.String r2 = ""
        Laf:
            r6.setStoreFront(r2)
            java.lang.String r2 = "accountFlags"
            com.apple.mediaservices.amskit.datastorage.AMSAny r2 = r10.getProperty(r2)
            r7 = 0
            java.lang.String r2 = com.apple.mediaservices.amskit.datastorage.AMSAny.toJson$default(r2, r7, r3, r7)
            r6.setAccountFlagsJson(r2)
            java.lang.String r2 = "privacyAcknowledgement"
            com.apple.mediaservices.amskit.datastorage.AMSAny r2 = r10.getProperty(r2)
            java.lang.String r2 = com.apple.mediaservices.amskit.datastorage.AMSAny.toJson$default(r2, r7, r3, r7)
            r6.setPrivacyAcknowledgement(r2)
            java.lang.String r2 = "mergedPrivacyAcknowledgements"
            com.apple.mediaservices.amskit.datastorage.AMSAny r2 = r10.getProperty(r2)
            kotlin.jvm.internal.l.g(r2, r5)
            gk.c$a r8 = gk.AbstractC5005c.f58899d     // Catch: java.lang.Throwable -> Le1
            java.lang.String r2 = com.apple.mediaservices.amskit.datastorage.AMSAny.toJson$default(r2, r7, r3, r7)     // Catch: java.lang.Throwable -> Le1
            gk.l r2 = r8.e(r2)     // Catch: java.lang.Throwable -> Le1
            goto Le6
        Le1:
            r2 = move-exception
            ai.q$a r2 = p020ai.r.a(r2)
        Le6:
            boolean r8 = r2 instanceof ai.q.a
            if (r8 == 0) goto Leb
            r2 = r7
        Leb:
            gk.l r2 = (gk.l) r2
            if (r2 == 0) goto L128
            boolean r8 = r2 instanceof gk.B
            if (r8 == 0) goto Lf6
            gk.B r2 = (gk.B) r2
            goto Lf7
        Lf6:
            r2 = r7
        Lf7:
            if (r2 == 0) goto L128
            fk.F r8 = gk.m.f58931a
            boolean r8 = r2 instanceof gk.w
            if (r8 == 0) goto L101
            r2 = r7
            goto L105
        L101:
            java.lang.String r2 = r2.d()
        L105:
            if (r2 == 0) goto L128
            java.util.Locale r8 = java.util.Locale.ROOT
            java.lang.String r2 = r2.toLowerCase(r8)
            java.lang.String r8 = "toLowerCase(...)"
            kotlin.jvm.internal.l.f(r2, r8)
            java.lang.String r8 = "true"
            boolean r8 = r2.equals(r8)
            if (r8 == 0) goto L11d
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            goto L129
        L11d:
            java.lang.String r8 = "false"
            boolean r2 = r2.equals(r8)
            if (r2 == 0) goto L128
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            goto L129
        L128:
            r2 = r7
        L129:
            if (r2 == 0) goto L130
            boolean r2 = r2.booleanValue()
            goto L131
        L130:
            r2 = 0
        L131:
            r6.setMergedPrivacyAcknowledgement(r2)
            java.lang.String r2 = "lastLivenessTimestamp"
            com.apple.mediaservices.amskit.datastorage.AMSAny r2 = r10.getProperty(r2)
            kotlin.jvm.internal.l.g(r2, r5)
            gk.c$a r5 = gk.AbstractC5005c.f58899d     // Catch: java.lang.Throwable -> L148
            java.lang.String r2 = com.apple.mediaservices.amskit.datastorage.AMSAny.toJson$default(r2, r7, r3, r7)     // Catch: java.lang.Throwable -> L148
            gk.l r2 = r5.e(r2)     // Catch: java.lang.Throwable -> L148
            goto L14d
        L148:
            r2 = move-exception
            ai.q$a r2 = p020ai.r.a(r2)
        L14d:
            boolean r5 = r2 instanceof ai.q.a
            if (r5 == 0) goto L152
            r2 = r7
        L152:
            gk.l r2 = (gk.l) r2
            if (r2 == 0) goto L15a
            ai.z r7 = p118f7.a.a(r2)
        L15a:
            if (r7 == 0) goto L15f
            long r7 = r7.f29130a
            goto L161
        L15f:
            r7 = 0
        L161:
            r6.m163setLastLivenessTimestampVKZWuLQ(r7)
            lb.b r2 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface r2 = r2.f()
            java.lang.String r5 = "passwordtoken"
            com.apple.mediaservices.amskit.datastorage.AMSAny r5 = r10.getProperty(r5)
            java.lang.String r5 = r5.toString()
            r6.setxToken(r2, r5)
            lb.b r2 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r2 = r2.a()
            r2.addAccount(r6)
            java.lang.String r11 = r11.getAccountClientIdentifier()
            kotlin.jvm.internal.l.f(r11, r4)
            java.lang.String r10 = r10.getStorefront(r11)
            if (r10 == 0) goto L1e0
            com.apple.android.music.storeapi.modelprivate.Request$Builder r11 = new com.apple.android.music.storeapi.modelprivate.Request$Builder
            r11.<init>()
            com.apple.android.music.storeapi.modelprivate.Request r11 = r11.build()
            com.apple.android.music.storeapi.modelprivate.Response r2 = new com.apple.android.music.storeapi.modelprivate.Response
            r2.<init>()
            java.lang.String r2 = "request"
            kotlin.jvm.internal.l.g(r11, r2)
            r0.f57147a = r9
            r0.f57148b = r6
            r0.f57151e = r3
            lb.b r11 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface r11 = r11.f()
            java.lang.String r0 = "StoreFrontIdentifier"
            r11.setValueForKey(r0, r10)
            lb.b r11 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r11 = r11.a()
            com.apple.android.music.storeapi.model.Account r11 = r11.activeAccount()
            if (r11 == 0) goto L1d3
            r11.setStoreFront(r10)
            lb.b r10 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r10 = r10.a()
            r10.addAccount(r11)
        L1d3:
            jb.i r10 = p203jb.i.f61050a
            r10.getClass()
            p203jb.i.a()
            xb.d$a r10 = xb.d.a.Success
            if (r10 != r1) goto L1e0
            return r1
        L1e0:
            java.lang.String r9 = r9.f57146a
            java.util.Objects.toString(r6)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }

    @Override // com.apple.mediaservices.amskit.accounts.IBasicAccountProviderStorage
    public final java.lang.Object updateAccount(java.lang.String r10, com.apple.mediaservices.amskit.accounts.AccountIdentity r11, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
            r9 = this;
            r10 = 1
            long r0 = r11.m198getDsidsVKNKU()
            r13 = 10
            E1.M.u(r13, r0)
            r13 = 0
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap.toJson$default(r12, r13, r10, r13)
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.a()
            long r1 = r11.m198getDsidsVKNKU()
            com.apple.android.music.storeapi.model.Account r0 = r0.account(r1)
            if (r0 == 0) goto L4ba
            r0.toString()
            gk.c$a r1 = gk.AbstractC5005c.f58899d
            java.lang.String r12 = com.apple.mediaservices.amskit.datastorage.AMSAnyMap.toJson$default(r12, r13, r10, r13)
            r1.getClass()     // Catch: java.lang.Exception -> L3e
            fk.L r2 = new fk.L     // Catch: java.lang.Exception -> L3e
            fk.o0 r3 = fk.o0.f58340a     // Catch: java.lang.Exception -> L3e
            gk.l$a r4 = gk.l.Companion     // Catch: java.lang.Exception -> L3e
            bk.c r4 = r4.serializer()     // Catch: java.lang.Exception -> L3e
            r2.<init>(r3, r4)     // Catch: java.lang.Exception -> L3e
            java.lang.Object r12 = r1.b(r2, r12)     // Catch: java.lang.Exception -> L3e
            goto L4e
        L3e:
            r12 = move-exception
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<java.util.Map> r2 = java.util.Map.class
            vi.d r1 = r1.b(r2)
            r1.i()
            r12.getMessage()
            r12 = r13
        L4e:
            java.util.Map r12 = (java.util.Map) r12
            if (r12 != 0) goto L55
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L55:
            java.util.Set r1 = r12.entrySet()
            java.util.Iterator r1 = r1.iterator()
            r2 = 0
        L5e:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L4a3
            java.lang.Object r3 = r1.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r3.getKey()
            java.lang.String r4 = (java.lang.String) r4
            int r5 = r4.hashCode()
            java.lang.String r6 = "it"
            switch(r5) {
                case -1459599807: goto L456;
                case -1286343797: goto L3e3;
                case -1115857582: goto L39e;
                case -905271533: goto L365;
                case -844662743: goto L32c;
                case -711224828: goto L2f1;
                case -697055053: goto L2b8;
                case -438127898: goto L27f;
                case -134301548: goto L246;
                case 3092970: goto L205;
                case 132835675: goto L1cc;
                case 428894270: goto L183;
                case 564883605: goto L132;
                case 691800861: goto Leb;
                case 1068091482: goto Lb2;
                case 1746560429: goto L7b;
                default: goto L79;
            }
        L79:
            goto L45e
        L7b:
            java.lang.String r5 = "accountCredits"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L85
            goto L45e
        L85:
            r0.getCreditString()
            java.lang.Object r4 = r3.getValue()
            gk.l r4 = (gk.l) r4
            kotlin.jvm.internal.l.g(r4, r6)
            java.lang.Object r4 = r3.getValue()
            gk.l r4 = (gk.l) r4
            java.lang.String r4 = a(r4)
            if (r4 == 0) goto Laa
            java.lang.Object r3 = r3.getKey()
            java.util.Objects.toString(r3)
            r0.setCreditString(r4)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            goto L5e
        Laa:
            java.lang.Object r3 = r3.getKey()
            java.util.Objects.toString(r3)
            goto L5e
        Lb2:
            java.lang.String r5 = "accountFlags"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto Lbc
            goto L45e
        Lbc:
            r0.getAccountFlagsJson()
            java.lang.Object r4 = r3.getValue()
            gk.l r4 = (gk.l) r4
            kotlin.jvm.internal.l.g(r4, r6)
            java.lang.Object r4 = r3.getValue()
            gk.l r4 = (gk.l) r4
            java.lang.String r4 = a(r4)
            if (r4 == 0) goto Le2
            java.lang.Object r3 = r3.getKey()
            java.util.Objects.toString(r3)
            r0.setAccountFlagsJson(r4)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            goto L5e
        Le2:
            java.lang.Object r3 = r3.getKey()
            java.util.Objects.toString(r3)
            goto L5e
        Leb:
            java.lang.String r5 = "lastLivenessTimestamp"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto Lf5
            goto L45e
        Lf5:
            long r4 = r0.m162getLastLivenessTimestampsVKNKU()
            ai.z r7 = new ai.z
            r7.<init>(r4)
            java.lang.Object r4 = r3.getValue()
            gk.l r4 = (gk.l) r4
            kotlin.jvm.internal.l.g(r4, r6)
            java.lang.Object r4 = r3.getValue()
            gk.l r4 = (gk.l) r4
            ai.z r4 = p118f7.a.a(r4)
            if (r4 == 0) goto L129
            java.lang.Object r3 = r3.getKey()
            java.util.Objects.toString(r3)
            r4.toString()
            java.util.Objects.toString(r7)
            long r3 = r4.f29130a
            r0.m163setLastLivenessTimestampVKZWuLQ(r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            goto L5e
        L129:
            java.lang.Object r3 = r3.getKey()
            java.util.Objects.toString(r3)
            goto L5e
        L132:
            java.lang.String r5 = "mergedPrivacyAcknowledgements"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L13c
            goto L45e
        L13c:
            r0.getMergedPrivacyAcknowledgement()
            java.lang.Object r4 = r3.getValue()
            gk.l r4 = (gk.l) r4
            kotlin.jvm.internal.l.g(r4, r6)
            java.lang.Object r4 = r3.getValue()
            boolean r5 = r4 instanceof gk.B
            if (r5 == 0) goto L153
            gk.B r4 = (gk.B) r4
            goto L154
        L153:
            r4 = r13
        L154:
            if (r4 == 0) goto L165
            java.lang.String r4 = r4.d()
            if (r4 == 0) goto L165
            boolean r4 = java.lang.Boolean.parseBoolean(r4)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            goto L166
        L165:
            r4 = r13
        L166:
            if (r4 == 0) goto L17a
            java.lang.Object r3 = r3.getKey()
            java.util.Objects.toString(r3)
            boolean r3 = r4.booleanValue()
            r0.setMergedPrivacyAcknowledgement(r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            goto L5e
        L17a:
            java.lang.Object r3 = r3.getKey()
            java.util.Objects.toString(r3)
            goto L5e
        L183:
            java.lang.String r5 = "passwordtoken"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L18d
            goto L45e
        L18d:
            lb.b r4 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface r4 = r4.f()
            r0.getxToken(r4)
            java.lang.Object r4 = r3.getValue()
            gk.l r4 = (gk.l) r4
            kotlin.jvm.internal.l.g(r4, r6)
            java.lang.Object r4 = r3.getValue()
            gk.l r4 = (gk.l) r4
            java.lang.String r4 = a(r4)
            if (r4 == 0) goto L1c3
            java.lang.Object r3 = r3.getKey()
            java.util.Objects.toString(r3)
            lb.b r3 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface r3 = r3.f()
            r0.setxToken(r3, r4)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            goto L5e
        L1c3:
            java.lang.Object r3 = r3.getKey()
            java.util.Objects.toString(r3)
            goto L5e
        L1cc:
            java.lang.String r5 = "firstName"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L1d6
            goto L45e
        L1d6:
            r0.getFirstName()
            java.lang.Object r4 = r3.getValue()
            gk.l r4 = (gk.l) r4
            kotlin.jvm.internal.l.g(r4, r6)
            java.lang.Object r4 = r3.getValue()
            gk.l r4 = (gk.l) r4
            java.lang.String r4 = a(r4)
            if (r4 == 0) goto L1fc
            java.lang.Object r3 = r3.getKey()
            java.util.Objects.toString(r3)
            r0.setFirstName(r4)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            goto L5e
        L1fc:
            java.lang.Object r3 = r3.getKey()
            java.util.Objects.toString(r3)
            goto L5e
        L205:
            java.lang.String r5 = "dsid"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L20f
            goto L45e
        L20f:
            long r4 = r0.getDsid()
            java.lang.String.valueOf(r4)
            java.lang.Object r4 = r3.getValue()
            gk.l r4 = (gk.l) r4
            kotlin.jvm.internal.l.g(r4, r6)
            java.lang.Object r4 = r3.getValue()
            gk.l r4 = (gk.l) r4
            java.lang.String r4 = a(r4)
            if (r4 == 0) goto L23d
            java.lang.Object r3 = r3.getKey()
            java.util.Objects.toString(r3)
            long r3 = java.lang.Long.parseLong(r4)
            r0.setDsid(r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            goto L5e
        L23d:
            java.lang.Object r3 = r3.getKey()
            java.util.Objects.toString(r3)
            goto L5e
        L246:
            java.lang.String r5 = "com.apple.gs.idms.auth"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L250
            goto L45e
        L250:
            r0.getIdmsAuthToken()
            java.lang.Object r4 = r3.getValue()
            gk.l r4 = (gk.l) r4
            kotlin.jvm.internal.l.g(r4, r6)
            java.lang.Object r4 = r3.getValue()
            gk.l r4 = (gk.l) r4
            java.lang.String r4 = a(r4)
            if (r4 == 0) goto L276
            java.lang.Object r3 = r3.getKey()
            java.util.Objects.toString(r3)
            r0.setIdmsAuthToken(r4)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            goto L5e
        L276:
            java.lang.Object r3 = r3.getKey()
            java.util.Objects.toString(r3)
            goto L5e
        L27f:
            java.lang.String r5 = "com.apple.gs.idms.hb"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L289
            goto L45e
        L289:
            r0.getIdmsHeartbeatToken()
            java.lang.Object r4 = r3.getValue()
            gk.l r4 = (gk.l) r4
            kotlin.jvm.internal.l.g(r4, r6)
            java.lang.Object r4 = r3.getValue()
            gk.l r4 = (gk.l) r4
            java.lang.String r4 = a(r4)
            if (r4 == 0) goto L2af
            java.lang.Object r3 = r3.getKey()
            java.util.Objects.toString(r3)
            r0.setIdmsHeartbeatToken(r4)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            goto L5e
        L2af:
            java.lang.Object r3 = r3.getKey()
            java.util.Objects.toString(r3)
            goto L5e
        L2b8:
            java.lang.String r5 = "com.apple.gs.idms.pet"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L2c2
            goto L45e
        L2c2:
            r0.getIdmsPersonalEmailToken()
            java.lang.Object r4 = r3.getValue()
            gk.l r4 = (gk.l) r4
            kotlin.jvm.internal.l.g(r4, r6)
            java.lang.Object r4 = r3.getValue()
            gk.l r4 = (gk.l) r4
            java.lang.String r4 = a(r4)
            if (r4 == 0) goto L2e8
            java.lang.Object r3 = r3.getKey()
            java.util.Objects.toString(r3)
            r0.setIdmsPersonalEmailToken(r4)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            goto L5e
        L2e8:
            java.lang.Object r3 = r3.getKey()
            java.util.Objects.toString(r3)
            goto L5e
        L2f1:
            java.lang.String r5 = "activeIdentifiers"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L2fb
            goto L45e
        L2fb:
            r0.getActive()
            Ba.W r4 = new Ba.W
            r5 = 9
            r4.<init>(r9, r5, r3)
            java.lang.Object r5 = r3.getValue()
            java.lang.Object r4 = r4.invoke(r5)
            if (r4 == 0) goto L323
            java.lang.Object r3 = r3.getKey()
            java.util.Objects.toString(r3)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r0.setActive(r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            goto L5e
        L323:
            java.lang.Object r3 = r3.getKey()
            java.util.Objects.toString(r3)
            goto L5e
        L32c:
            java.lang.String r5 = "com.apple.gs.ck"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L336
            goto L45e
        L336:
            r0.getContinuationKeyToken()
            java.lang.Object r4 = r3.getValue()
            gk.l r4 = (gk.l) r4
            kotlin.jvm.internal.l.g(r4, r6)
            java.lang.Object r4 = r3.getValue()
            gk.l r4 = (gk.l) r4
            java.lang.String r4 = a(r4)
            if (r4 == 0) goto L35c
            java.lang.Object r3 = r3.getKey()
            java.util.Objects.toString(r3)
            r0.setContinuationKeyToken(r4)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            goto L5e
        L35c:
            java.lang.Object r3 = r3.getKey()
            java.util.Objects.toString(r3)
            goto L5e
        L365:
            java.lang.String r5 = "altDSID"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L36f
            goto L45e
        L36f:
            r0.getAltDsid()
            java.lang.Object r4 = r3.getValue()
            gk.l r4 = (gk.l) r4
            kotlin.jvm.internal.l.g(r4, r6)
            java.lang.Object r4 = r3.getValue()
            gk.l r4 = (gk.l) r4
            java.lang.String r4 = a(r4)
            if (r4 == 0) goto L395
            java.lang.Object r3 = r3.getKey()
            java.util.Objects.toString(r3)
            r0.setAltDsid(r4)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            goto L5e
        L395:
            java.lang.Object r3 = r3.getKey()
            java.util.Objects.toString(r3)
            goto L5e
        L39e:
            java.lang.String r5 = "privacyAcknowledgement"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L3a8
            goto L45e
        L3a8:
            r0.getPrivacyAcknowledgement()
            java.lang.Object r4 = r3.getValue()
            gk.l r4 = (gk.l) r4
            kotlin.jvm.internal.l.g(r4, r6)
            java.lang.Object r4 = r3.getValue()
            gk.l r4 = (gk.l) r4
            boolean r5 = r4 instanceof gk.y
            if (r5 == 0) goto L3c1
            gk.y r4 = (gk.y) r4
            goto L3c2
        L3c1:
            r4 = r13
        L3c2:
            if (r4 == 0) goto L3c9
            java.lang.String r4 = r4.toString()
            goto L3ca
        L3c9:
            r4 = r13
        L3ca:
            if (r4 == 0) goto L3da
            java.lang.Object r3 = r3.getKey()
            java.util.Objects.toString(r3)
            r0.setPrivacyAcknowledgement(r4)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            goto L5e
        L3da:
            java.lang.Object r3 = r3.getKey()
            java.util.Objects.toString(r3)
            goto L5e
        L3e3:
            java.lang.String r5 = "storefronts"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L3ed
            goto L45e
        L3ed:
            java.lang.Object r4 = r3.getValue()
            gk.l r4 = (gk.l) r4
            boolean r5 = r4 instanceof gk.y
            if (r5 == 0) goto L3fa
            gk.y r4 = (gk.y) r4
            goto L3fb
        L3fa:
            r4 = r13
        L3fb:
            if (r4 == 0) goto L410
            e7.a$a r5 = p097e7.a.f57123b
            java.lang.String r5 = r5.getAccountClientIdentifier()
            java.lang.Object r4 = r4.get(r5)
            gk.l r4 = (gk.l) r4
            if (r4 == 0) goto L410
            java.lang.String r4 = a(r4)
            goto L411
        L410:
            r4 = r13
        L411:
            r0.getStoreFront()
            java.lang.Object r5 = r3.getValue()
            gk.l r5 = (gk.l) r5
            kotlin.jvm.internal.l.g(r5, r6)
            if (r4 == 0) goto L42c
            java.lang.Object r3 = r3.getKey()
            java.util.Objects.toString(r3)
            r0.setStoreFront(r4)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            goto L433
        L42c:
            java.lang.Object r3 = r3.getKey()
            java.util.Objects.toString(r3)
        L433:
            if (r4 == 0) goto L5e
            long r5 = r11.m198getDsidsVKNKU()
            r7 = 0
            int r3 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r3 != 0) goto L5e
            lb.b r3 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface r3 = r3.f()
            java.lang.String r5 = "StoreFrontIdentifier"
            r3.setValueForKey(r5, r4)
            jb.i r3 = p203jb.i.f61050a
            r3.getClass()
            p203jb.i.a()
            goto L5e
        L456:
            java.lang.String r5 = "lastName"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L474
        L45e:
            int r2 = r2 + r10
            java.lang.Object r3 = r3.getKey()
            java.lang.String r4 = "updateAccount() Skip "
            java.lang.String r3 = G4.A.b(r3, r4)
            java.lang.String r4 = r9.f57146a
            int r3 = android.util.Log.i(r4, r3)
            Nj.K.c(r3)
            goto L5e
        L474:
            r0.getLastName()
            java.lang.Object r4 = r3.getValue()
            gk.l r4 = (gk.l) r4
            kotlin.jvm.internal.l.g(r4, r6)
            java.lang.Object r4 = r3.getValue()
            gk.l r4 = (gk.l) r4
            java.lang.String r4 = a(r4)
            if (r4 == 0) goto L49a
            java.lang.Object r3 = r3.getKey()
            java.util.Objects.toString(r3)
            r0.setLastName(r4)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            goto L5e
        L49a:
            java.lang.Object r3 = r3.getKey()
            java.util.Objects.toString(r3)
            goto L5e
        L4a3:
            r12.size()
            int r9 = r12.size()
            if (r2 >= r9) goto L4ba
            r0.toString()
            lb.b r9 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r9 = r9.a()
            r9.addAccount(r0)
        L4ba:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
