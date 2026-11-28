package J7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements com.apple.android.music.commerce.billing.network.CommerceApi, G7.b.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f9237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static J7.b f9238d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f9239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.String f9240b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.network.CommerceApiImpl", f = "CommerceApiImpl.kt", l = {206}, m = "changeSku")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.commerce.model.CommerceBaseResponse.Companion f9241a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f9242b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ J7.b f9243c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f9244d;

        public a(J7.b r1, kotlin.coroutines.Continuation<? super J7.b.a> r2) {
                r0 = this;
                r0.f9243c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f9242b = r2
                int r2 = r1.f9244d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f9244d = r2
                J7.b r2 = r1.f9243c
                r0 = 0
                java.lang.Object r1 = r2.changeSku(r0, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: J7.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.network.CommerceApiImpl", f = "CommerceApiImpl.kt", l = {99}, m = "getOffers")
    public static final class C0077b extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.commerce.model.CommerceOffersResponse.Companion f9245a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f9246b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ J7.b f9247c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f9248d;

        public C0077b(J7.b r1, kotlin.coroutines.Continuation<? super J7.b.C0077b> r2) {
                r0 = this;
                r0.f9247c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f9246b = r2
                int r2 = r1.f9248d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f9248d = r2
                J7.b r2 = r1.f9247c
                java.lang.Object r1 = r2.getOffers(r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.network.CommerceApiImpl", f = "CommerceApiImpl.kt", l = {372}, m = "getRedeemCodeDetails")
    public static final class c extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.commerce.model.RedeemCodeDetailsResponse.Companion f9249a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f9250b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ J7.b f9251c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f9252d;

        public c(J7.b r1, kotlin.coroutines.Continuation<? super J7.b.c> r2) {
                r0 = this;
                r0.f9251c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                r2.f9250b = r3
                int r3 = r2.f9252d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r3 | r0
                r2.f9252d = r3
                r3 = 0
                r0 = 0
                J7.b r1 = r2.f9251c
                java.lang.Object r2 = r1.getRedeemCodeDetails(r3, r0, r2)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.network.CommerceApiImpl", f = "CommerceApiImpl.kt", l = {323}, m = "getTpToken")
    public static final class d extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.commerce.model.TpTokenResponse.Companion f9253a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f9254b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ J7.b f9255c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f9256d;

        public d(J7.b r1, kotlin.coroutines.Continuation<? super J7.b.d> r2) {
                r0 = this;
                r0.f9255c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f9254b = r2
                int r2 = r1.f9256d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f9256d = r2
                J7.b r2 = r1.f9255c
                r0 = 0
                java.lang.Object r1 = r2.getTpToken(r0, r0, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.network.CommerceApiImpl", f = "CommerceApiImpl.kt", l = {302}, m = "isUserRestrictedAccount")
    public static final class e extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.commerce.model.SecurityTypeResponse.Companion f9257a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f9258b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ J7.b f9259c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f9260d;

        public e(J7.b r1, kotlin.coroutines.Continuation<? super J7.b.e> r2) {
                r0 = this;
                r0.f9259c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f9258b = r2
                int r2 = r1.f9260d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f9260d = r2
                J7.b r2 = r1.f9259c
                java.lang.Object r1 = r2.isUserRestrictedAccount(r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.network.CommerceApiImpl", f = "CommerceApiImpl.kt", l = {392}, m = "redeemCodeSrv")
    public static final class f extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.commerce.model.RedeemCodeSrvResponse.Companion f9261a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f9262b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ J7.b f9263c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f9264d;

        public f(J7.b r1, kotlin.coroutines.Continuation<? super J7.b.f> r2) {
                r0 = this;
                r0.f9263c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f9262b = r2
                int r2 = r1.f9264d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f9264d = r2
                J7.b r2 = r1.f9263c
                r0 = 0
                java.lang.Object r1 = r2.redeemCodeSrv(r0, r0, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.network.CommerceApiImpl", f = "CommerceApiImpl.kt", l = {347}, m = "redeemOffer")
    public static final class g extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.commerce.model.IAPRedeemCodeResponse.Companion f9265a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f9266b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ J7.b f9267c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f9268d;

        public g(J7.b r1, kotlin.coroutines.Continuation<? super J7.b.g> r2) {
                r0 = this;
                r0.f9267c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f9266b = r2
                int r2 = r1.f9268d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f9268d = r2
                J7.b r2 = r1.f9267c
                r0 = 0
                java.lang.Object r1 = r2.redeemOffer(r0, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.network.CommerceApiImpl", f = "CommerceApiImpl.kt", l = {134}, m = "registerDeviceForOffers")
    public static final class h extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.commerce.model.DeviceOffersResponse.Companion f9269a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f9270b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ J7.b f9271c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f9272d;

        public h(J7.b r1, kotlin.coroutines.Continuation<? super J7.b.h> r2) {
                r0 = this;
                r0.f9271c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f9270b = r2
                int r2 = r1.f9272d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f9272d = r2
                J7.b r2 = r1.f9271c
                java.lang.Object r1 = r2.registerDeviceForOffers(r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.network.CommerceApiImpl", f = "CommerceApiImpl.kt", l = {409}, m = "shouldRetryApiCall")
    public static final class i extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f9273a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ J7.b f9274b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f9275c;

        public i(J7.b r1, p150gi.c r2) {
                r0 = this;
                r0.f9274b = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f9273a = r2
                int r2 = r1.f9275c
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f9275c = r2
                J7.b r2 = r1.f9274b
                r0 = 0
                java.lang.Object r1 = r2.shouldRetryApiCall(r0, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.network.CommerceApiImpl", f = "CommerceApiImpl.kt", l = {176}, m = "updateToken")
    public static final class j extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.commerce.model.UpdateTokenResponse.Companion f9276a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f9277b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ J7.b f9278c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f9279d;

        public j(J7.b r1, kotlin.coroutines.Continuation<? super J7.b.j> r2) {
                r0 = this;
                r0.f9278c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                r6.f9277b = r7
                int r7 = r6.f9279d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r7 = r7 | r0
                r6.f9279d = r7
                r3 = 0
                r4 = 0
                J7.b r0 = r6.f9278c
                r1 = 0
                r2 = 0
                r5 = r6
                java.lang.Object r6 = r0.updateToken(r1, r2, r3, r4, r5)
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.network.CommerceApiImpl", f = "CommerceApiImpl.kt", l = {238}, m = "updateUnidaysStatus")
    public static final class k extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse.Companion f9280a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f9281b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ J7.b f9282c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f9283d;

        public k(J7.b r1, kotlin.coroutines.Continuation<? super J7.b.k> r2) {
                r0 = this;
                r0.f9282c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                r7.f9281b = r8
                int r8 = r7.f9283d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r8 = r8 | r0
                r7.f9283d = r8
                r4 = 0
                r5 = 0
                J7.b r0 = r7.f9282c
                r1 = 0
                r2 = 0
                r3 = 0
                r6 = r7
                java.lang.Object r7 = r0.updateUnidaysStatus(r1, r2, r3, r4, r5, r6)
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.network.CommerceApiImpl", f = "CommerceApiImpl.kt", l = {281}, m = "verifyEligibility")
    public static final class l extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.commerce.model.CommerceBaseResponse.Companion f9284a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f9285b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ J7.b f9286c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f9287d;

        public l(J7.b r1, kotlin.coroutines.Continuation<? super J7.b.l> r2) {
                r0 = this;
                r0.f9286c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                r8 = this;
                r8.f9285b = r9
                int r9 = r8.f9287d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r9 = r9 | r0
                r8.f9287d = r9
                r5 = 0
                r6 = 0
                J7.b r0 = r8.f9286c
                r1 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                r7 = r8
                java.lang.Object r8 = r0.verifyEligibility(r1, r2, r3, r4, r5, r6, r7)
                return r8
        }
    }

    public b(android.content.Context r1) {
            r0 = this;
            r0.<init>()
            r0.f9239a = r1
            return
    }

    public static long b() {
            long r0 = J3.F.b()
            return r0
    }

    public final java.util.HashMap a() {
            r5 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            long r1 = b()
            java.lang.String r3 = "X-Dsid"
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r0.put(r3, r1)
            java.lang.String r1 = r5.f9240b
            if (r1 != 0) goto L1f
            Oc.c.h()
            java.lang.String r1 = p243lb.a.j()
            r5.f9240b = r1
        L1f:
            java.lang.String r5 = r5.f9240b
            if (r5 == 0) goto L28
            java.lang.String r1 = "User-Agent"
            r0.put(r1, r5)
        L28:
            boolean r5 = J7.b.f9237c
            java.lang.String r1 = "GooglePlay"
            java.lang.String r2 = "x-android-apple-music-source"
            if (r5 == 0) goto L33
            r0.put(r2, r1)
        L33:
            lb.b r5 = D1.v.e()     // Catch: java.lang.Exception -> L3c
            java.lang.String r5 = r5.k()     // Catch: java.lang.Exception -> L3c
            goto L41
        L3c:
            r5 = move-exception
            r5.getMessage()
            r5 = 0
        L41:
            if (r5 == 0) goto L48
            java.lang.String r3 = "X-Apple-Store-Front"
            r0.put(r3, r5)
        L48:
            boolean r5 = J7.b.f9237c
            if (r5 == 0) goto L61
            lb.a r5 = Oc.c.h()
            r5.b()
            r5 = 1
            java.lang.String r3 = "Music"
            java.lang.String r4 = "music"
            boolean r5 = Gj.A.F(r3, r4, r5)
            if (r5 == 0) goto L61
            r0.put(r2, r1)
        L61:
            r0.toString()
            return r0
    }

    @Override // com.apple.android.music.commerce.billing.network.CommerceApi
    public final java.lang.Object changeSku(java.lang.String r7, java.lang.String r8, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.model.CommerceBaseResponse> r9) {
            r6 = this;
            boolean r0 = r9 instanceof J7.b.a
            if (r0 == 0) goto L13
            r0 = r9
            J7.b$a r0 = (J7.b.a) r0
            int r1 = r0.f9244d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9244d = r1
            goto L18
        L13:
            J7.b$a r0 = new J7.b$a
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.f9242b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f9244d
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            com.apple.android.music.commerce.model.CommerceBaseResponse$Companion r6 = r0.f9241a
            p020ai.r.b(r9)     // Catch: java.lang.Exception -> Lc1
            goto Lb7
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            p020ai.r.b(r9)
            lb.b r9 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r9 = r9.d()
            com.apple.android.music.storeapi.model.BagConfig r9 = r9.lastBagConfig()
            if (r9 == 0) goto L48
            android.net.Uri r9 = r9.getChangeSkuUrl()
            goto L49
        L48:
            r9 = 0
        L49:
            java.lang.String r9 = java.lang.String.valueOf(r9)
            b()
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            android.content.Context r4 = r6.f9239a
            java.lang.String r4 = r4.getPackageName()
            java.lang.String r5 = "packageName"
            r2.put(r5, r4)
            java.lang.String r4 = ""
            if (r7 != 0) goto L65
            r7 = r4
        L65:
            java.lang.String r5 = "originalSkuId"
            r2.put(r5, r7)
            if (r8 != 0) goto L6d
            r8 = r4
        L6d:
            java.lang.String r7 = "newSkuId"
            r2.put(r7, r8)
            com.apple.android.music.commerce.model.CommerceBaseResponse$Companion r7 = com.apple.android.music.commerce.model.CommerceBaseResponse.Companion     // Catch: java.lang.Exception -> Lc1
            tb.c$a r8 = new tb.c$a     // Catch: java.lang.Exception -> Lc1
            r8.<init>()     // Catch: java.lang.Exception -> Lc1
            r8.f(r9)     // Catch: java.lang.Exception -> Lc1
            java.util.HashMap r6 = r6.a()     // Catch: java.lang.Exception -> Lc1
            r8.d(r6)     // Catch: java.lang.Exception -> Lc1
            r6 = 0
            r8.f76190b = r6     // Catch: java.lang.Exception -> Lc1
            com.apple.android.music.storeapi.modelprivate.Request$Method r6 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST     // Catch: java.lang.Exception -> Lc1
            r8.e(r6)     // Catch: java.lang.Exception -> Lc1
            com.google.gson.Gson r6 = new com.google.gson.Gson     // Catch: java.lang.Exception -> Lc1
            r6.<init>()     // Catch: java.lang.Exception -> Lc1
            java.lang.String r6 = r6.toJson(r2)     // Catch: java.lang.Exception -> Lc1
            java.lang.String r9 = "toJson(...)"
            kotlin.jvm.internal.l.f(r6, r9)     // Catch: java.lang.Exception -> Lc1
            java.nio.charset.Charset r9 = Gj.C1150b.f5517b     // Catch: java.lang.Exception -> Lc1
            byte[] r6 = r6.getBytes(r9)     // Catch: java.lang.Exception -> Lc1
            java.lang.String r9 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r6, r9)     // Catch: java.lang.Exception -> Lc1
            r8.b(r6)     // Catch: java.lang.Exception -> Lc1
            tb.b r6 = r8.a()     // Catch: java.lang.Exception -> Lc1
            r0.f9241a = r7     // Catch: java.lang.Exception -> Lc1
            r0.f9244d = r3     // Catch: java.lang.Exception -> Lc1
            java.lang.Object r9 = p400tb.c.a(r6, r0)     // Catch: java.lang.Exception -> Lc1
            if (r9 != r1) goto Lb6
            return r1
        Lb6:
            r6 = r7
        Lb7:
            tb.f r9 = (p400tb.f) r9     // Catch: java.lang.Exception -> Lc1
            H1.n.i(r9)     // Catch: java.lang.Exception -> Lc1
            com.apple.android.music.commerce.model.CommerceBaseResponse r6 = r6.toCommerceBaseResponse(r9)     // Catch: java.lang.Exception -> Lc1
            return r6
        Lc1:
            r6 = move-exception
            r6.toString()
            com.apple.android.music.commerce.model.CommerceBaseResponse r6 = new com.apple.android.music.commerce.model.CommerceBaseResponse
            r6.<init>()
            J7.c r7 = new J7.c
            r8 = -1000(0xfffffffffffffc18, float:NaN)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r8)
            java.lang.String r0 = N5.b0.m(r8)
            java.lang.String r8 = N5.b0.e(r8)
            r1 = 5
            r7.<init>(r9, r0, r8, r1)
            J7.c[] r7 = new J7.c[]{r7}
            r6.setErrors(r7)
            return r6
    }

    @Override // com.apple.android.music.commerce.billing.network.CommerceApi
    public final java.lang.Object getOffers(kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.model.CommerceOffersResponse> r9) {
            r8 = this;
            boolean r0 = r9 instanceof J7.b.C0077b
            if (r0 == 0) goto L13
            r0 = r9
            J7.b$b r0 = (J7.b.C0077b) r0
            int r1 = r0.f9248d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9248d = r1
            goto L18
        L13:
            J7.b$b r0 = new J7.b$b
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.f9246b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f9248d
            r3 = 5
            r4 = -1000(0xfffffffffffffc18, float:NaN)
            r5 = 0
            r6 = 1
            if (r2 == 0) goto L38
            if (r2 != r6) goto L30
            com.apple.android.music.commerce.model.CommerceOffersResponse$Companion r8 = r0.f9245a
            p020ai.r.b(r9)     // Catch: java.lang.Exception -> L2d
            goto L7b
        L2d:
            r8 = move-exception
            goto La4
        L30:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L38:
            p020ai.r.b(r9)
            lb.b r9 = D1.v.e()
            r9.k()
            lb.b r9 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r9 = r9.d()
            com.apple.android.music.storeapi.model.BagConfig r9 = r9.lastBagConfig()
            if (r9 == 0) goto L55
            android.net.Uri r9 = r9.getMusicOffersUrl()
            goto L56
        L55:
            r9 = r5
        L56:
            java.lang.String r9 = java.lang.String.valueOf(r9)
            com.apple.android.music.commerce.model.CommerceOffersResponse$Companion r2 = com.apple.android.music.commerce.model.CommerceOffersResponse.Companion     // Catch: java.lang.Exception -> L2d
            tb.c$a r7 = new tb.c$a     // Catch: java.lang.Exception -> L2d
            r7.<init>()     // Catch: java.lang.Exception -> L2d
            r7.f(r9)     // Catch: java.lang.Exception -> L2d
            java.util.HashMap r8 = r8.a()     // Catch: java.lang.Exception -> L2d
            r7.d(r8)     // Catch: java.lang.Exception -> L2d
            tb.b r8 = r7.a()     // Catch: java.lang.Exception -> L2d
            r0.f9245a = r2     // Catch: java.lang.Exception -> L2d
            r0.f9248d = r6     // Catch: java.lang.Exception -> L2d
            java.lang.Object r9 = p400tb.c.a(r8, r0)     // Catch: java.lang.Exception -> L2d
            if (r9 != r1) goto L7a
            return r1
        L7a:
            r8 = r2
        L7b:
            tb.f r9 = (p400tb.f) r9     // Catch: java.lang.Exception -> L2d
            H1.n.i(r9)     // Catch: java.lang.Exception -> L2d
            com.apple.android.music.commerce.model.CommerceOffersResponse r8 = r8.toCommerceOffersResponse(r9)     // Catch: java.lang.Exception -> L2d
            if (r8 != 0) goto La3
            com.apple.android.music.commerce.model.CommerceOffersResponse r8 = new com.apple.android.music.commerce.model.CommerceOffersResponse     // Catch: java.lang.Exception -> L2d
            r8.<init>()     // Catch: java.lang.Exception -> L2d
            J7.c r9 = new J7.c     // Catch: java.lang.Exception -> L2d
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Exception -> L2d
            java.lang.String r1 = N5.b0.m(r4)     // Catch: java.lang.Exception -> L2d
            java.lang.String r2 = N5.b0.e(r4)     // Catch: java.lang.Exception -> L2d
            r9.<init>(r0, r1, r2, r3)     // Catch: java.lang.Exception -> L2d
            J7.c[] r9 = new J7.c[]{r9}     // Catch: java.lang.Exception -> L2d
            r8.setErrors(r9)     // Catch: java.lang.Exception -> L2d
        La3:
            return r8
        La4:
            boolean r9 = r8 instanceof p400tb.g
            if (r9 == 0) goto Lab
            r5 = r8
            tb.g r5 = (p400tb.g) r5
        Lab:
            if (r5 == 0) goto Laf
            int r4 = r5.f76212a
        Laf:
            com.apple.android.music.commerce.model.CommerceOffersResponse r8 = new com.apple.android.music.commerce.model.CommerceOffersResponse
            r8.<init>()
            J7.c r9 = new J7.c
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            java.lang.String r1 = N5.b0.m(r4)
            java.lang.String r2 = N5.b0.e(r4)
            r9.<init>(r0, r1, r2, r3)
            J7.c[] r9 = new J7.c[]{r9}
            r8.setErrors(r9)
            return r8
    }

    @Override // com.apple.android.music.commerce.billing.network.CommerceApi
    public final java.lang.Object getRedeemCodeDetails(java.lang.String r5, boolean r6, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.model.RedeemCodeDetailsResponse> r7) {
            r4 = this;
            boolean r0 = r7 instanceof J7.b.c
            if (r0 == 0) goto L13
            r0 = r7
            J7.b$c r0 = (J7.b.c) r0
            int r1 = r0.f9252d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9252d = r1
            goto L18
        L13:
            J7.b$c r0 = new J7.b$c
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.f9250b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f9252d
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            com.apple.android.music.commerce.model.RedeemCodeDetailsResponse$Companion r4 = r0.f9249a
            p020ai.r.b(r7)     // Catch: java.lang.Exception -> L9b
            goto L94
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            p020ai.r.b(r7)
            if (r6 == 0) goto L39
            java.lang.String r6 = "PreRedeem"
            goto L3b
        L39:
            java.lang.String r6 = "PostRedeem"
        L3b:
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            java.lang.String r2 = "code"
            r7.put(r2, r5)
            java.lang.String r5 = "requestType"
            r7.put(r5, r6)
            com.apple.android.music.commerce.model.RedeemCodeDetailsResponse$Companion r5 = com.apple.android.music.commerce.model.RedeemCodeDetailsResponse.Companion     // Catch: java.lang.Exception -> L9b
            tb.c$a r6 = new tb.c$a     // Catch: java.lang.Exception -> L9b
            r6.<init>()     // Catch: java.lang.Exception -> L9b
            java.lang.String r2 = "codeDetails"
            r6.f76189a = r2     // Catch: java.lang.Exception -> L9b
            java.util.HashMap r4 = r4.a()     // Catch: java.lang.Exception -> L9b
            r6.d(r4)     // Catch: java.lang.Exception -> L9b
            java.lang.String r4 = "Content-Type"
            java.lang.String r2 = "application/json"
            r6.c(r4, r2)     // Catch: java.lang.Exception -> L9b
            com.apple.android.music.storeapi.modelprivate.Request$Method r4 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST     // Catch: java.lang.Exception -> L9b
            r6.e(r4)     // Catch: java.lang.Exception -> L9b
            com.google.gson.Gson r4 = new com.google.gson.Gson     // Catch: java.lang.Exception -> L9b
            r4.<init>()     // Catch: java.lang.Exception -> L9b
            java.lang.String r4 = r4.toJson(r7)     // Catch: java.lang.Exception -> L9b
            java.lang.String r7 = "toJson(...)"
            kotlin.jvm.internal.l.f(r4, r7)     // Catch: java.lang.Exception -> L9b
            java.nio.charset.Charset r7 = Gj.C1150b.f5517b     // Catch: java.lang.Exception -> L9b
            byte[] r4 = r4.getBytes(r7)     // Catch: java.lang.Exception -> L9b
            java.lang.String r7 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r4, r7)     // Catch: java.lang.Exception -> L9b
            r6.b(r4)     // Catch: java.lang.Exception -> L9b
            tb.b r4 = r6.a()     // Catch: java.lang.Exception -> L9b
            r0.f9249a = r5     // Catch: java.lang.Exception -> L9b
            r0.f9252d = r3     // Catch: java.lang.Exception -> L9b
            java.lang.Object r7 = p400tb.c.a(r4, r0)     // Catch: java.lang.Exception -> L9b
            if (r7 != r1) goto L93
            return r1
        L93:
            r4 = r5
        L94:
            tb.f r7 = (p400tb.f) r7     // Catch: java.lang.Exception -> L9b
            com.apple.android.music.commerce.model.RedeemCodeDetailsResponse r4 = r4.toRedeemCodeDetailsResponse(r7)     // Catch: java.lang.Exception -> L9b
            return r4
        L9b:
            com.apple.android.music.commerce.model.RedeemCodeDetailsResponse r4 = new com.apple.android.music.commerce.model.RedeemCodeDetailsResponse
            r4.<init>()
            J7.c r5 = new J7.c
            r6 = -1000(0xfffffffffffffc18, float:NaN)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r6)
            java.lang.String r0 = N5.b0.m(r6)
            java.lang.String r6 = N5.b0.e(r6)
            r1 = 5
            r5.<init>(r7, r0, r6, r1)
            J7.c[] r5 = new J7.c[]{r5}
            r4.setErrors(r5)
            return r4
    }

    @Override // com.apple.android.music.commerce.billing.network.CommerceApi
    public final java.lang.Object getTpToken(java.lang.String r5, java.lang.String r6, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.model.TpTokenResponse> r7) {
            r4 = this;
            boolean r0 = r7 instanceof J7.b.d
            if (r0 == 0) goto L13
            r0 = r7
            J7.b$d r0 = (J7.b.d) r0
            int r1 = r0.f9256d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9256d = r1
            goto L18
        L13:
            J7.b$d r0 = new J7.b$d
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.f9254b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f9256d
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            com.apple.android.music.commerce.model.TpTokenResponse$Companion r4 = r0.f9253a
            p020ai.r.b(r7)     // Catch: java.lang.Exception -> L90
            goto L89
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            p020ai.r.b(r7)
            b()
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            java.lang.String r2 = "id"
            r7.put(r2, r5)
            java.lang.String r5 = "sig"
            r7.put(r5, r6)
            com.apple.android.music.commerce.model.TpTokenResponse$Companion r5 = com.apple.android.music.commerce.model.TpTokenResponse.Companion     // Catch: java.lang.Exception -> L90
            tb.c$a r6 = new tb.c$a     // Catch: java.lang.Exception -> L90
            r6.<init>()     // Catch: java.lang.Exception -> L90
            java.lang.String r2 = "tpToken"
            r6.f76189a = r2     // Catch: java.lang.Exception -> L90
            java.util.HashMap r4 = r4.a()     // Catch: java.lang.Exception -> L90
            r6.d(r4)     // Catch: java.lang.Exception -> L90
            com.apple.android.music.storeapi.modelprivate.Request$Method r4 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST     // Catch: java.lang.Exception -> L90
            r6.e(r4)     // Catch: java.lang.Exception -> L90
            com.google.gson.Gson r4 = new com.google.gson.Gson     // Catch: java.lang.Exception -> L90
            r4.<init>()     // Catch: java.lang.Exception -> L90
            java.lang.String r4 = r4.toJson(r7)     // Catch: java.lang.Exception -> L90
            java.lang.String r7 = "toJson(...)"
            kotlin.jvm.internal.l.f(r4, r7)     // Catch: java.lang.Exception -> L90
            java.nio.charset.Charset r7 = Gj.C1150b.f5517b     // Catch: java.lang.Exception -> L90
            byte[] r4 = r4.getBytes(r7)     // Catch: java.lang.Exception -> L90
            java.lang.String r7 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r4, r7)     // Catch: java.lang.Exception -> L90
            r6.b(r4)     // Catch: java.lang.Exception -> L90
            tb.b r4 = r6.a()     // Catch: java.lang.Exception -> L90
            r0.f9253a = r5     // Catch: java.lang.Exception -> L90
            r0.f9256d = r3     // Catch: java.lang.Exception -> L90
            java.lang.Object r7 = p400tb.c.a(r4, r0)     // Catch: java.lang.Exception -> L90
            if (r7 != r1) goto L88
            return r1
        L88:
            r4 = r5
        L89:
            tb.f r7 = (p400tb.f) r7     // Catch: java.lang.Exception -> L90
            com.apple.android.music.commerce.model.TpTokenResponse r4 = r4.toTpTokenResponse(r7)     // Catch: java.lang.Exception -> L90
            return r4
        L90:
            com.apple.android.music.commerce.model.TpTokenResponse r4 = new com.apple.android.music.commerce.model.TpTokenResponse
            r4.<init>()
            J7.c r5 = new J7.c
            r6 = -1000(0xfffffffffffffc18, float:NaN)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r6)
            java.lang.String r0 = N5.b0.m(r6)
            java.lang.String r6 = N5.b0.e(r6)
            r1 = 5
            r5.<init>(r7, r0, r6, r1)
            J7.c[] r5 = new J7.c[]{r5}
            r4.setErrors(r5)
            return r4
    }

    @Override // com.apple.android.music.commerce.billing.network.CommerceApi
    public final java.lang.Object isUserRestrictedAccount(kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.model.SecurityTypeResponse> r7) {
            r6 = this;
            boolean r0 = r7 instanceof J7.b.e
            if (r0 == 0) goto L13
            r0 = r7
            J7.b$e r0 = (J7.b.e) r0
            int r1 = r0.f9260d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9260d = r1
            goto L18
        L13:
            J7.b$e r0 = new J7.b$e
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f9258b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f9260d
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            com.apple.android.music.commerce.model.SecurityTypeResponse$Companion r6 = r0.f9257a
            p020ai.r.b(r7)     // Catch: java.lang.Exception -> L5f
            goto L58
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            p020ai.r.b(r7)
            com.apple.android.music.commerce.model.SecurityTypeResponse$Companion r7 = com.apple.android.music.commerce.model.SecurityTypeResponse.Companion     // Catch: java.lang.Exception -> L5f
            tb.c$a r2 = new tb.c$a     // Catch: java.lang.Exception -> L5f
            r2.<init>()     // Catch: java.lang.Exception -> L5f
            java.lang.String r4 = "accountSecurityType"
            r2.f76189a = r4     // Catch: java.lang.Exception -> L5f
            java.util.HashMap r6 = r6.a()     // Catch: java.lang.Exception -> L5f
            r2.d(r6)     // Catch: java.lang.Exception -> L5f
            tb.b r6 = r2.a()     // Catch: java.lang.Exception -> L5f
            r0.f9257a = r7     // Catch: java.lang.Exception -> L5f
            r0.f9260d = r3     // Catch: java.lang.Exception -> L5f
            java.lang.Object r6 = p400tb.c.a(r6, r0)     // Catch: java.lang.Exception -> L5f
            if (r6 != r1) goto L55
            return r1
        L55:
            r5 = r7
            r7 = r6
            r6 = r5
        L58:
            tb.f r7 = (p400tb.f) r7     // Catch: java.lang.Exception -> L5f
            com.apple.android.music.commerce.model.SecurityTypeResponse r6 = r6.toSecurityTypeResponse(r7)     // Catch: java.lang.Exception -> L5f
            return r6
        L5f:
            r6 = move-exception
            r6.toString()
            com.apple.android.music.commerce.model.SecurityTypeResponse r6 = new com.apple.android.music.commerce.model.SecurityTypeResponse
            r6.<init>()
            J7.c r7 = new J7.c
            r0 = -1000(0xfffffffffffffc18, float:NaN)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r2 = N5.b0.m(r0)
            java.lang.String r0 = N5.b0.e(r0)
            r3 = 5
            r7.<init>(r1, r2, r0, r3)
            J7.c[] r7 = new J7.c[]{r7}
            r6.setErrors(r7)
            return r6
    }

    @Override // com.apple.android.music.commerce.billing.network.CommerceApi
    public final java.lang.Object redeemCodeSrv(java.lang.String r7, java.util.HashMap<java.lang.String, java.lang.String> r8, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.model.RedeemCodeSrvResponse> r9) {
            r6 = this;
            boolean r7 = r9 instanceof J7.b.f
            if (r7 == 0) goto L13
            r7 = r9
            J7.b$f r7 = (J7.b.f) r7
            int r0 = r7.f9264d
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r7.f9264d = r0
            goto L18
        L13:
            J7.b$f r7 = new J7.b$f
            r7.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r7.f9262b
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f9264d
            r2 = 5
            r3 = -1000(0xfffffffffffffc18, float:NaN)
            r4 = 1
            if (r1 == 0) goto L34
            if (r1 != r4) goto L2c
            com.apple.android.music.commerce.model.RedeemCodeSrvResponse$Companion r6 = r7.f9261a
            p020ai.r.b(r9)     // Catch: java.lang.Exception -> La3
            goto L9c
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            p020ai.r.b(r9)
            lb.b r9 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r9 = r9.d()
            com.apple.android.music.storeapi.model.BagConfig r9 = r9.lastBagConfig()
            if (r9 == 0) goto L50
            android.net.Uri r9 = r9.getRedeemCodeSrvUrl()
            if (r9 == 0) goto L50
            java.lang.String r9 = r9.toString()
            goto L51
        L50:
            r9 = 0
        L51:
            if (r9 == 0) goto Lc1
            com.apple.android.music.commerce.model.RedeemCodeSrvResponse$Companion r1 = com.apple.android.music.commerce.model.RedeemCodeSrvResponse.Companion     // Catch: java.lang.Exception -> La3
            tb.c$a r5 = new tb.c$a     // Catch: java.lang.Exception -> La3
            r5.<init>()     // Catch: java.lang.Exception -> La3
            r5.f(r9)     // Catch: java.lang.Exception -> La3
            java.util.HashMap r6 = r6.a()     // Catch: java.lang.Exception -> La3
            r5.d(r6)     // Catch: java.lang.Exception -> La3
            java.lang.String r6 = "Content-Type"
            java.lang.String r9 = "application/json"
            r5.c(r6, r9)     // Catch: java.lang.Exception -> La3
            com.apple.android.music.storeapi.modelprivate.Request$Method r6 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST     // Catch: java.lang.Exception -> La3
            r5.e(r6)     // Catch: java.lang.Exception -> La3
            com.google.gson.Gson r6 = new com.google.gson.Gson     // Catch: java.lang.Exception -> La3
            r6.<init>()     // Catch: java.lang.Exception -> La3
            java.lang.String r6 = r6.toJson(r8)     // Catch: java.lang.Exception -> La3
            java.lang.String r8 = "toJson(...)"
            kotlin.jvm.internal.l.f(r6, r8)     // Catch: java.lang.Exception -> La3
            java.nio.charset.Charset r8 = Gj.C1150b.f5517b     // Catch: java.lang.Exception -> La3
            byte[] r6 = r6.getBytes(r8)     // Catch: java.lang.Exception -> La3
            java.lang.String r8 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r6, r8)     // Catch: java.lang.Exception -> La3
            r5.b(r6)     // Catch: java.lang.Exception -> La3
            tb.b r6 = r5.a()     // Catch: java.lang.Exception -> La3
            r7.f9261a = r1     // Catch: java.lang.Exception -> La3
            r7.f9264d = r4     // Catch: java.lang.Exception -> La3
            java.lang.Object r9 = p400tb.c.a(r6, r7)     // Catch: java.lang.Exception -> La3
            if (r9 != r0) goto L9b
            return r0
        L9b:
            r6 = r1
        L9c:
            tb.f r9 = (p400tb.f) r9     // Catch: java.lang.Exception -> La3
            com.apple.android.music.commerce.model.RedeemCodeSrvResponse r6 = r6.toRedeemCodeSrvResponse(r9)     // Catch: java.lang.Exception -> La3
            return r6
        La3:
            com.apple.android.music.commerce.model.RedeemCodeSrvResponse r6 = new com.apple.android.music.commerce.model.RedeemCodeSrvResponse
            r6.<init>()
            J7.c r7 = new J7.c
            java.lang.Integer r8 = java.lang.Integer.valueOf(r3)
            java.lang.String r9 = N5.b0.m(r3)
            java.lang.String r0 = N5.b0.e(r3)
            r7.<init>(r8, r9, r0, r2)
            J7.c[] r7 = new J7.c[]{r7}
            r6.setErrors(r7)
            return r6
        Lc1:
            com.apple.android.music.commerce.model.RedeemCodeSrvResponse r6 = new com.apple.android.music.commerce.model.RedeemCodeSrvResponse
            r6.<init>()
            J7.c r7 = new J7.c
            java.lang.Integer r8 = java.lang.Integer.valueOf(r3)
            java.lang.String r9 = N5.b0.m(r3)
            java.lang.String r0 = N5.b0.e(r3)
            r7.<init>(r8, r9, r0, r2)
            J7.c[] r7 = new J7.c[]{r7}
            r6.setErrors(r7)
            return r6
    }

    @Override // com.apple.android.music.commerce.billing.network.CommerceApi
    public final java.lang.Object redeemOffer(java.lang.String r7, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.model.IAPRedeemCodeResponse> r8) {
            r6 = this;
            boolean r0 = r8 instanceof J7.b.g
            if (r0 == 0) goto L13
            r0 = r8
            J7.b$g r0 = (J7.b.g) r0
            int r1 = r0.f9268d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9268d = r1
            goto L18
        L13:
            J7.b$g r0 = new J7.b$g
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f9266b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f9268d
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            com.apple.android.music.commerce.model.IAPRedeemCodeResponse$Companion r6 = r0.f9265a
            p020ai.r.b(r8)     // Catch: java.lang.Exception -> Lb9
            goto Lb2
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            p020ai.r.b(r8)
            lb.b r8 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r8 = r8.d()
            com.apple.android.music.storeapi.model.BagConfig r8 = r8.lastBagConfig()
            if (r8 == 0) goto L48
            android.net.Uri r8 = r8.getRedeemOfferUrl()
            goto L49
        L48:
            r8 = 0
        L49:
            java.lang.String r8 = java.lang.String.valueOf(r8)
            android.content.Context r2 = r6.f9239a
            r2.getPackageName()
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            java.lang.String r5 = "code"
            r4.put(r5, r7)
            java.lang.String r7 = r2.getPackageName()
            if (r7 != 0) goto L64
            java.lang.String r7 = ""
        L64:
            java.lang.String r2 = "packageName"
            r4.put(r2, r7)
            com.apple.android.music.commerce.model.IAPRedeemCodeResponse$Companion r7 = com.apple.android.music.commerce.model.IAPRedeemCodeResponse.Companion     // Catch: java.lang.Exception -> Lb9
            tb.c$a r2 = new tb.c$a     // Catch: java.lang.Exception -> Lb9
            r2.<init>()     // Catch: java.lang.Exception -> Lb9
            r2.f(r8)     // Catch: java.lang.Exception -> Lb9
            java.util.HashMap r6 = r6.a()     // Catch: java.lang.Exception -> Lb9
            r2.d(r6)     // Catch: java.lang.Exception -> Lb9
            java.lang.String r6 = "Content-Type"
            java.lang.String r8 = "application/json"
            r2.c(r6, r8)     // Catch: java.lang.Exception -> Lb9
            com.apple.android.music.storeapi.modelprivate.Request$Method r6 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST     // Catch: java.lang.Exception -> Lb9
            r2.e(r6)     // Catch: java.lang.Exception -> Lb9
            com.google.gson.Gson r6 = new com.google.gson.Gson     // Catch: java.lang.Exception -> Lb9
            r6.<init>()     // Catch: java.lang.Exception -> Lb9
            java.lang.String r6 = r6.toJson(r4)     // Catch: java.lang.Exception -> Lb9
            java.lang.String r8 = "toJson(...)"
            kotlin.jvm.internal.l.f(r6, r8)     // Catch: java.lang.Exception -> Lb9
            java.nio.charset.Charset r8 = Gj.C1150b.f5517b     // Catch: java.lang.Exception -> Lb9
            byte[] r6 = r6.getBytes(r8)     // Catch: java.lang.Exception -> Lb9
            java.lang.String r8 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r6, r8)     // Catch: java.lang.Exception -> Lb9
            r2.b(r6)     // Catch: java.lang.Exception -> Lb9
            tb.b r6 = r2.a()     // Catch: java.lang.Exception -> Lb9
            r0.f9265a = r7     // Catch: java.lang.Exception -> Lb9
            r0.f9268d = r3     // Catch: java.lang.Exception -> Lb9
            java.lang.Object r8 = p400tb.c.a(r6, r0)     // Catch: java.lang.Exception -> Lb9
            if (r8 != r1) goto Lb1
            return r1
        Lb1:
            r6 = r7
        Lb2:
            tb.f r8 = (p400tb.f) r8     // Catch: java.lang.Exception -> Lb9
            com.apple.android.music.commerce.model.IAPRedeemCodeResponse r6 = r6.toRedeemCodeResponse(r8)     // Catch: java.lang.Exception -> Lb9
            return r6
        Lb9:
            com.apple.android.music.commerce.model.IAPRedeemCodeResponse r6 = new com.apple.android.music.commerce.model.IAPRedeemCodeResponse
            r6.<init>()
            J7.c r7 = new J7.c
            r8 = -1000(0xfffffffffffffc18, float:NaN)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r8)
            java.lang.String r1 = N5.b0.m(r8)
            java.lang.String r8 = N5.b0.e(r8)
            r2 = 5
            r7.<init>(r0, r1, r8, r2)
            J7.c[] r7 = new J7.c[]{r7}
            r6.setErrors(r7)
            return r6
    }

    @Override // com.apple.android.music.commerce.billing.network.CommerceApi
    public final java.lang.Object registerDeviceForOffers(kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.model.DeviceOffersResponse> r11) {
            r10 = this;
            boolean r0 = r11 instanceof J7.b.h
            if (r0 == 0) goto L13
            r0 = r11
            J7.b$h r0 = (J7.b.h) r0
            int r1 = r0.f9272d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9272d = r1
            goto L18
        L13:
            J7.b$h r0 = new J7.b$h
            r0.<init>(r10, r11)
        L18:
            java.lang.Object r11 = r0.f9270b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f9272d
            r3 = 5
            r4 = -1000(0xfffffffffffffc18, float:NaN)
            r5 = 1
            if (r2 == 0) goto L35
            if (r2 != r5) goto L2d
            com.apple.android.music.commerce.model.DeviceOffersResponse$Companion r10 = r0.f9269a
            p020ai.r.b(r11)     // Catch: java.lang.Exception -> Lc7
            goto Lc0
        L2d:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L35:
            p020ai.r.b(r11)
            lb.b r11 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r11 = r11.d()
            com.apple.android.music.storeapi.model.BagConfig r11 = r11.lastBagConfig()
            if (r11 == 0) goto L4b
            android.net.Uri r11 = r11.getDeviceOffers()
            goto L4c
        L4b:
            r11 = 0
        L4c:
            java.util.Objects.toString(r11)
            if (r11 == 0) goto Le5
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            P8.a r6 = p242la.C5335f0.z()
            com.apple.android.music.foothill.impl.d r6 = r6.a()
            java.lang.String r6 = r6.a()
            java.lang.String r7 = "guid"
            r2.put(r7, r6)
            com.apple.android.music.storeapi.bplist.a r6 = new com.apple.android.music.storeapi.bplist.a
            r6.<init>()
            r6.a(r2)
            java.lang.String r2 = com.apple.android.music.storeapi.bplist.i.a(r6)
            com.apple.android.music.commerce.model.DeviceOffersResponse$Companion r6 = com.apple.android.music.commerce.model.DeviceOffersResponse.Companion     // Catch: java.lang.Exception -> Lc7
            tb.c$a r7 = new tb.c$a     // Catch: java.lang.Exception -> Lc7
            r7.<init>()     // Catch: java.lang.Exception -> Lc7
            com.apple.android.music.storeapi.modelprivate.Request$Method r8 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST     // Catch: java.lang.Exception -> Lc7
            r7.e(r8)     // Catch: java.lang.Exception -> Lc7
            java.lang.String r11 = r11.toString()     // Catch: java.lang.Exception -> Lc7
            java.lang.String r9 = "toString(...)"
            kotlin.jvm.internal.l.f(r11, r9)     // Catch: java.lang.Exception -> Lc7
            r7.f(r11)     // Catch: java.lang.Exception -> Lc7
            java.util.HashMap r10 = r10.a()     // Catch: java.lang.Exception -> Lc7
            r7.d(r10)     // Catch: java.lang.Exception -> Lc7
            java.lang.String r10 = "Content-Type"
            java.lang.String r11 = "application/x-apple-plist"
            r7.c(r10, r11)     // Catch: java.lang.Exception -> Lc7
            r10 = 0
            r7.f76190b = r10     // Catch: java.lang.Exception -> Lc7
            r7.e(r8)     // Catch: java.lang.Exception -> Lc7
            kotlin.jvm.internal.l.d(r2)     // Catch: java.lang.Exception -> Lc7
            java.nio.charset.Charset r10 = Gj.C1150b.f5517b     // Catch: java.lang.Exception -> Lc7
            byte[] r10 = r2.getBytes(r10)     // Catch: java.lang.Exception -> Lc7
            java.lang.String r11 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r10, r11)     // Catch: java.lang.Exception -> Lc7
            r7.b(r10)     // Catch: java.lang.Exception -> Lc7
            tb.b r10 = r7.a()     // Catch: java.lang.Exception -> Lc7
            r0.f9269a = r6     // Catch: java.lang.Exception -> Lc7
            r0.f9272d = r5     // Catch: java.lang.Exception -> Lc7
            java.lang.Object r11 = p400tb.c.a(r10, r0)     // Catch: java.lang.Exception -> Lc7
            if (r11 != r1) goto Lbf
            return r1
        Lbf:
            r10 = r6
        Lc0:
            tb.f r11 = (p400tb.f) r11     // Catch: java.lang.Exception -> Lc7
            com.apple.android.music.commerce.model.DeviceOffersResponse r10 = r10.toDeviceOffersResponse(r11)     // Catch: java.lang.Exception -> Lc7
            return r10
        Lc7:
            com.apple.android.music.commerce.model.DeviceOffersResponse r10 = new com.apple.android.music.commerce.model.DeviceOffersResponse
            r10.<init>()
            J7.c r11 = new J7.c
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            java.lang.String r1 = N5.b0.m(r4)
            java.lang.String r2 = N5.b0.e(r4)
            r11.<init>(r0, r1, r2, r3)
            J7.c[] r11 = new J7.c[]{r11}
            r10.setErrors(r11)
            return r10
        Le5:
            com.apple.android.music.commerce.model.DeviceOffersResponse r10 = new com.apple.android.music.commerce.model.DeviceOffersResponse
            r10.<init>()
            J7.c r11 = new J7.c
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            java.lang.String r1 = N5.b0.m(r4)
            java.lang.String r2 = N5.b0.e(r4)
            r11.<init>(r0, r1, r2, r3)
            J7.c[] r11 = new J7.c[]{r11}
            r10.setErrors(r11)
            return r10
    }

    @Override // G7.b.a
    public final <T> T responseFromException(java.lang.Class<T> r2, J7.a r3) {
            r1 = this;
            java.lang.String r1 = "exception"
            kotlin.jvm.internal.l.g(r3, r1)
            r3.getMessage()
            com.google.gson.JsonParser r1 = new com.google.gson.JsonParser     // Catch: java.lang.Exception -> L3f
            r1.<init>()     // Catch: java.lang.Exception -> L3f
            java.lang.String r2 = r3.getMessage()     // Catch: java.lang.Exception -> L3f
            com.google.gson.JsonElement r1 = r1.parse(r2)     // Catch: java.lang.Exception -> L3f
            com.google.gson.JsonObject r1 = r1.getAsJsonObject()     // Catch: java.lang.Exception -> L3f
            java.lang.Class<com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse> r2 = com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse.class
            if (r1 == 0) goto L31
            java.lang.String r3 = "responseCode"
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> L3f
            r1.addProperty(r3, r0)     // Catch: java.lang.Exception -> L3f
            com.google.gson.Gson r3 = new com.google.gson.Gson     // Catch: java.lang.Exception -> L3f
            r3.<init>()     // Catch: java.lang.Exception -> L3f
            java.lang.Object r1 = r3.fromJson(r1, r2)     // Catch: java.lang.Exception -> L3f
            return r1
        L31:
            com.google.gson.Gson r1 = new com.google.gson.Gson     // Catch: java.lang.Exception -> L3f
            r1.<init>()     // Catch: java.lang.Exception -> L3f
            java.lang.String r3 = r3.getMessage()     // Catch: java.lang.Exception -> L3f
            java.lang.Object r1 = r1.fromJson(r3, r2)     // Catch: java.lang.Exception -> L3f
            return r1
        L3f:
            r1 = 0
            return r1
    }

    @Override // G7.b.a
    public final java.lang.Object shouldRetryApiCall(int r5, kotlin.coroutines.Continuation<? super java.lang.Boolean> r6) {
            r4 = this;
            boolean r0 = r6 instanceof J7.b.i
            if (r0 == 0) goto L13
            r0 = r6
            J7.b$i r0 = (J7.b.i) r0
            int r1 = r0.f9275c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9275c = r1
            goto L1a
        L13:
            J7.b$i r0 = new J7.b$i
            gi.c r6 = (p150gi.c) r6
            r0.<init>(r4, r6)
        L1a:
            java.lang.Object r4 = r0.f9273a
            fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f9275c
            r2 = 1
            if (r1 == 0) goto L31
            if (r1 != r2) goto L29
            p020ai.r.b(r4)
            goto L59
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            p020ai.r.b(r4)
            r4 = 401(0x191, float:5.62E-43)
            if (r5 == r4) goto L43
            r4 = 403(0x193, float:5.65E-43)
            r6 = 0
            if (r5 == r4) goto L41
            r4 = 503(0x1f7, float:7.05E-43)
            if (r5 == r4) goto L59
        L41:
            r2 = r6
            goto L59
        L43:
            r0.f9275c = r2
            lb.a r4 = Oc.c.h()
            nb.a r4 = r4.e()
            java.lang.Object r4 = r4.e(r0)
            if (r4 != r6) goto L54
            goto L56
        L54:
            kotlin.Unit r4 = kotlin.Unit.f62964a
        L56:
            if (r4 != r6) goto L59
            return r6
        L59:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r2)
            return r4
    }

    @Override // com.apple.android.music.commerce.billing.network.CommerceApi
    public final java.lang.Object updateToken(java.lang.String r8, java.lang.String r9, com.apple.android.music.commerce.billing.network.PriceInfo r10, java.lang.String r11, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.model.UpdateTokenResponse> r12) {
            r7 = this;
            boolean r0 = r12 instanceof J7.b.j
            if (r0 == 0) goto L13
            r0 = r12
            J7.b$j r0 = (J7.b.j) r0
            int r1 = r0.f9279d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9279d = r1
            goto L18
        L13:
            J7.b$j r0 = new J7.b$j
            r0.<init>(r7, r12)
        L18:
            java.lang.Object r12 = r0.f9277b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f9279d
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            com.apple.android.music.commerce.model.UpdateTokenResponse$Companion r7 = r0.f9276a
            p020ai.r.b(r12)     // Catch: java.lang.Exception -> L133
            goto L12c
        L2a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L32:
            p020ai.r.b(r12)
            lb.b r12 = D1.v.e()
            r12.k()
            b()
            android.content.Context r12 = r7.f9239a
            r12.getPackageName()
            lb.b r2 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r2 = r2.d()
            com.apple.android.music.storeapi.model.BagConfig r2 = r2.lastBagConfig()
            if (r2 == 0) goto L57
            android.net.Uri r2 = r2.getUpdateTokenUrl()
            goto L58
        L57:
            r2 = 0
        L58:
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            java.lang.String r5 = "packageName"
            java.lang.String r12 = r12.getPackageName()
            r4.put(r5, r12)
            long r5 = b()
            java.lang.String r12 = java.lang.String.valueOf(r5)
            java.lang.String r5 = "dsid"
            r4.put(r5, r12)
            java.lang.String r12 = ""
            if (r8 != 0) goto L7c
            r8 = r12
        L7c:
            java.lang.String r5 = "skuId"
            r4.put(r5, r8)
            if (r9 != 0) goto L84
            r9 = r12
        L84:
            java.lang.String r8 = "purchaseToken"
            r4.put(r8, r9)
            java.util.HashMap r8 = new java.util.HashMap
            r8.<init>()
            if (r10 == 0) goto L96
            java.lang.String r9 = r10.getLocalizedPrice()
            if (r9 != 0) goto L97
        L96:
            r9 = r12
        L97:
            java.lang.String r5 = "localizedPrice"
            r8.put(r5, r9)
            if (r10 == 0) goto La4
            java.lang.String r9 = r10.getPriceAmountMicros()
            if (r9 != 0) goto La5
        La4:
            r9 = r12
        La5:
            java.lang.String r5 = "priceAmountMicros"
            r8.put(r5, r9)
            if (r10 == 0) goto Lb2
            java.lang.String r9 = r10.getPriceCurrencyCode()
            if (r9 != 0) goto Lb3
        Lb2:
            r9 = r12
        Lb3:
            java.lang.String r10 = "priceCurrencyCode"
            r8.put(r10, r9)
            java.lang.String r9 = "skuInfo"
            r4.put(r9, r8)
            java.util.HashMap r8 = new java.util.HashMap
            r8.<init>()
            if (r11 != 0) goto Lc5
            r11 = r12
        Lc5:
            java.lang.String r9 = "marketplace"
            r8.put(r9, r11)
            P8.a r9 = p242la.C5335f0.z()
            com.apple.android.music.foothill.impl.d r9 = r9.a()
            java.lang.String r9 = r9.a()
            java.lang.String r10 = "deviceId"
            r8.put(r10, r9)
            java.lang.String r9 = "userInfo"
            r4.put(r9, r8)
            com.apple.android.music.commerce.model.UpdateTokenResponse$Companion r8 = com.apple.android.music.commerce.model.UpdateTokenResponse.Companion     // Catch: java.lang.Exception -> L133
            tb.c$a r9 = new tb.c$a     // Catch: java.lang.Exception -> L133
            r9.<init>()     // Catch: java.lang.Exception -> L133
            com.apple.android.music.storeapi.modelprivate.Request$Method r10 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST     // Catch: java.lang.Exception -> L133
            r9.e(r10)     // Catch: java.lang.Exception -> L133
            r9.f(r2)     // Catch: java.lang.Exception -> L133
            java.util.HashMap r7 = r7.a()     // Catch: java.lang.Exception -> L133
            r9.d(r7)     // Catch: java.lang.Exception -> L133
            java.lang.String r7 = "Content-Type"
            java.lang.String r10 = "application/json; charset=UTF-8"
            r9.c(r7, r10)     // Catch: java.lang.Exception -> L133
            r7 = 0
            r9.f76190b = r7     // Catch: java.lang.Exception -> L133
            com.google.gson.Gson r7 = new com.google.gson.Gson     // Catch: java.lang.Exception -> L133
            r7.<init>()     // Catch: java.lang.Exception -> L133
            java.lang.String r7 = r7.toJson(r4)     // Catch: java.lang.Exception -> L133
            java.lang.String r10 = "toJson(...)"
            kotlin.jvm.internal.l.f(r7, r10)     // Catch: java.lang.Exception -> L133
            java.nio.charset.Charset r10 = Gj.C1150b.f5517b     // Catch: java.lang.Exception -> L133
            byte[] r7 = r7.getBytes(r10)     // Catch: java.lang.Exception -> L133
            java.lang.String r10 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r7, r10)     // Catch: java.lang.Exception -> L133
            r9.b(r7)     // Catch: java.lang.Exception -> L133
            tb.b r7 = r9.a()     // Catch: java.lang.Exception -> L133
            r0.f9276a = r8     // Catch: java.lang.Exception -> L133
            r0.f9279d = r3     // Catch: java.lang.Exception -> L133
            java.lang.Object r12 = p400tb.c.a(r7, r0)     // Catch: java.lang.Exception -> L133
            if (r12 != r1) goto L12b
            return r1
        L12b:
            r7 = r8
        L12c:
            tb.f r12 = (p400tb.f) r12     // Catch: java.lang.Exception -> L133
            com.apple.android.music.commerce.model.UpdateTokenResponse r7 = r7.toUpdateTokenResponse(r12)     // Catch: java.lang.Exception -> L133
            return r7
        L133:
            r7 = move-exception
            r7.toString()
            com.apple.android.music.commerce.model.UpdateTokenResponse r7 = new com.apple.android.music.commerce.model.UpdateTokenResponse
            r7.<init>()
            J7.c r8 = new J7.c
            r9 = -1000(0xfffffffffffffc18, float:NaN)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r9)
            java.lang.String r11 = N5.b0.m(r9)
            java.lang.String r9 = N5.b0.e(r9)
            r12 = 5
            r8.<init>(r10, r11, r9, r12)
            J7.c[] r8 = new J7.c[]{r8}
            r7.setErrors(r8)
            return r7
    }

    @Override // com.apple.android.music.commerce.billing.network.CommerceApi
    public final java.lang.Object updateUnidaysStatus(java.util.HashMap<java.lang.String, java.lang.String> r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse> r9) {
            r3 = this;
            boolean r4 = r9 instanceof J7.b.k
            if (r4 == 0) goto L13
            r4 = r9
            J7.b$k r4 = (J7.b.k) r4
            int r6 = r4.f9283d
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r6 & r0
            if (r1 == 0) goto L13
            int r6 = r6 - r0
            r4.f9283d = r6
            goto L18
        L13:
            J7.b$k r4 = new J7.b$k
            r4.<init>(r3, r9)
        L18:
            java.lang.Object r6 = r4.f9281b
            fi.a r9 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r4.f9283d
            r1 = 1
            if (r0 == 0) goto L32
            if (r0 != r1) goto L2a
            com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse$Companion r3 = r4.f9280a
            p020ai.r.b(r6)     // Catch: java.lang.Exception -> Ldd
            goto Ld3
        L2a:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L32:
            p020ai.r.b(r6)
            b()
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            android.content.Context r0 = r3.f9239a
            java.lang.String r0 = r0.getPackageName()
            java.lang.String r2 = "packageName"
            r6.put(r2, r0)
            java.lang.String r0 = ""
            if (r5 != 0) goto L4d
            r5 = r0
        L4d:
            java.lang.String r2 = "ud_s"
            r6.put(r2, r5)
            if (r8 != 0) goto L55
            r8 = r0
        L55:
            java.lang.String r5 = "actionType"
            r6.put(r5, r8)
            if (r7 != 0) goto L5d
            r7 = r0
        L5d:
            java.lang.String r5 = "ud_t"
            r6.put(r5, r7)
            java.lang.String r5 = "X-Request-TimeStamp"
            java.text.SimpleDateFormat r7 = new java.text.SimpleDateFormat
            java.lang.String r8 = "yyyy-MM-dd HH:mm:ss ZZZ"
            java.util.Locale r0 = java.util.Locale.US
            r7.<init>(r8, r0)
            com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse$Companion r8 = com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse.Companion     // Catch: java.lang.Exception -> Ldd
            tb.c$a r0 = new tb.c$a     // Catch: java.lang.Exception -> Ldd
            r0.<init>()     // Catch: java.lang.Exception -> Ldd
            java.lang.String r2 = "updateUnidaysStatusSrv"
            r0.f76189a = r2     // Catch: java.lang.Exception -> Ldd
            java.util.HashMap r3 = r3.a()     // Catch: java.lang.Exception -> Ldd
            r0.d(r3)     // Catch: java.lang.Exception -> Ldd
            java.lang.String r3 = "Content-Type"
            java.lang.String r2 = "application/json; charset=UTF-8"
            r0.c(r3, r2)     // Catch: java.lang.Exception -> Ldd
            java.util.Date r3 = new java.util.Date     // Catch: java.lang.Exception -> Ldd
            r3.<init>()     // Catch: java.lang.Exception -> Ldd
            java.lang.String r3 = r7.format(r3)     // Catch: java.lang.Exception -> Ldd
            java.lang.String r7 = "format(...)"
            kotlin.jvm.internal.l.f(r3, r7)     // Catch: java.lang.Exception -> Ldd
            r0.c(r5, r3)     // Catch: java.lang.Exception -> Ldd
            r3 = 0
            r0.f76190b = r3     // Catch: java.lang.Exception -> Ldd
            com.apple.android.music.storeapi.modelprivate.Request$Method r3 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST     // Catch: java.lang.Exception -> Ldd
            r0.e(r3)     // Catch: java.lang.Exception -> Ldd
            com.google.gson.GsonBuilder r3 = new com.google.gson.GsonBuilder     // Catch: java.lang.Exception -> Ldd
            r3.<init>()     // Catch: java.lang.Exception -> Ldd
            com.google.gson.GsonBuilder r3 = r3.disableHtmlEscaping()     // Catch: java.lang.Exception -> Ldd
            com.google.gson.Gson r3 = r3.create()     // Catch: java.lang.Exception -> Ldd
            java.lang.String r3 = r3.toJson(r6)     // Catch: java.lang.Exception -> Ldd
            java.lang.String r5 = "toJson(...)"
            kotlin.jvm.internal.l.f(r3, r5)     // Catch: java.lang.Exception -> Ldd
            java.nio.charset.Charset r5 = Gj.C1150b.f5517b     // Catch: java.lang.Exception -> Ldd
            byte[] r3 = r3.getBytes(r5)     // Catch: java.lang.Exception -> Ldd
            java.lang.String r5 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r3, r5)     // Catch: java.lang.Exception -> Ldd
            r0.b(r3)     // Catch: java.lang.Exception -> Ldd
            tb.b r3 = r0.a()     // Catch: java.lang.Exception -> Ldd
            r4.f9280a = r8     // Catch: java.lang.Exception -> Ldd
            r4.f9283d = r1     // Catch: java.lang.Exception -> Ldd
            java.lang.Object r6 = p400tb.c.a(r3, r4)     // Catch: java.lang.Exception -> Ldd
            if (r6 != r9) goto Ld2
            return r9
        Ld2:
            r3 = r8
        Ld3:
            tb.f r6 = (p400tb.f) r6     // Catch: java.lang.Exception -> Ldd
            H1.n.i(r6)     // Catch: java.lang.Exception -> Ldd
            com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse r3 = r3.toUpdateUnidaysStatusResponse(r6)     // Catch: java.lang.Exception -> Ldd
            return r3
        Ldd:
            r3 = move-exception
            r3.toString()
            com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse r3 = new com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse
            r3.<init>()
            J7.c r4 = new J7.c
            r5 = -1000(0xfffffffffffffc18, float:NaN)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r5)
            java.lang.String r7 = N5.b0.m(r5)
            java.lang.String r5 = N5.b0.e(r5)
            r8 = 5
            r4.<init>(r6, r7, r5, r8)
            J7.c[] r4 = new J7.c[]{r4}
            r3.setErrors(r4)
            return r3
    }

    @Override // com.apple.android.music.commerce.billing.network.CommerceApi
    public final java.lang.Object verifyEligibility(java.lang.String r8, int r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.model.CommerceBaseResponse> r14) {
            r7 = this;
            boolean r0 = r14 instanceof J7.b.l
            if (r0 == 0) goto L13
            r0 = r14
            J7.b$l r0 = (J7.b.l) r0
            int r1 = r0.f9287d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9287d = r1
            goto L18
        L13:
            J7.b$l r0 = new J7.b$l
            r0.<init>(r7, r14)
        L18:
            java.lang.Object r14 = r0.f9285b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f9287d
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            com.apple.android.music.commerce.model.CommerceBaseResponse$Companion r7 = r0.f9284a
            p020ai.r.b(r14)     // Catch: java.lang.Exception -> L2b
            goto L10d
        L2b:
            r7 = move-exception
            goto L117
        L2e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L36:
            p020ai.r.b(r14)
            b()
            lb.b r14 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r14 = r14.d()
            com.apple.android.music.storeapi.model.BagConfig r14 = r14.lastBagConfig()
            if (r14 == 0) goto L4f
            android.net.Uri r14 = r14.getVerifyEligibilityUrl()
            goto L50
        L4f:
            r14 = r4
        L50:
            java.lang.String r14 = java.lang.String.valueOf(r14)
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            android.content.Context r5 = r7.f9239a
            java.lang.String r5 = r5.getPackageName()
            java.lang.String r6 = "packageName"
            r2.put(r6, r5)
            java.lang.String r5 = ""
            if (r8 != 0) goto L69
            r8 = r5
        L69:
            java.lang.String r6 = "skuId"
            r2.put(r6, r8)
            java.lang.String r8 = "prorationMode"
            java.lang.String r9 = java.lang.String.valueOf(r9)
            r2.put(r8, r9)
            if (r11 == 0) goto L85
            int r8 = r11.length()
            if (r8 != 0) goto L80
            goto L85
        L80:
            java.lang.String r8 = "externalOfferId"
            r2.put(r8, r11)
        L85:
            if (r10 == 0) goto L8c
            java.lang.String r8 = "oldSkuPurchaseToken"
            r2.put(r8, r10)
        L8c:
            java.util.HashMap r8 = new java.util.HashMap
            r8.<init>()
            if (r12 != 0) goto L94
            r12 = r5
        L94:
            java.lang.String r9 = "localizedPrice"
            r8.put(r9, r12)
            java.lang.String r9 = "skuInfo"
            r2.put(r9, r8)
            java.util.HashMap r8 = new java.util.HashMap
            r8.<init>()
            if (r13 != 0) goto La6
            r13 = r5
        La6:
            java.lang.String r9 = "marketplace"
            r8.put(r9, r13)
            P8.a r9 = p242la.C5335f0.z()
            com.apple.android.music.foothill.impl.d r9 = r9.a()
            java.lang.String r9 = r9.a()
            java.lang.String r10 = "deviceId"
            r8.put(r10, r9)
            java.lang.String r9 = "userInfo"
            r2.put(r9, r8)
            com.apple.android.music.commerce.model.CommerceBaseResponse$Companion r8 = com.apple.android.music.commerce.model.CommerceBaseResponse.Companion     // Catch: java.lang.Exception -> L2b
            tb.c$a r9 = new tb.c$a     // Catch: java.lang.Exception -> L2b
            r9.<init>()     // Catch: java.lang.Exception -> L2b
            com.apple.android.music.storeapi.modelprivate.Request$Method r10 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST     // Catch: java.lang.Exception -> L2b
            r9.e(r10)     // Catch: java.lang.Exception -> L2b
            r9.f(r14)     // Catch: java.lang.Exception -> L2b
            java.util.HashMap r7 = r7.a()     // Catch: java.lang.Exception -> L2b
            r9.d(r7)     // Catch: java.lang.Exception -> L2b
            java.lang.String r7 = "Content-Type"
            java.lang.String r10 = "application/json; charset=UTF-8"
            r9.c(r7, r10)     // Catch: java.lang.Exception -> L2b
            r7 = 0
            r9.f76190b = r7     // Catch: java.lang.Exception -> L2b
            com.google.gson.Gson r7 = new com.google.gson.Gson     // Catch: java.lang.Exception -> L2b
            r7.<init>()     // Catch: java.lang.Exception -> L2b
            java.lang.String r7 = r7.toJson(r2)     // Catch: java.lang.Exception -> L2b
            java.lang.String r10 = "toJson(...)"
            kotlin.jvm.internal.l.f(r7, r10)     // Catch: java.lang.Exception -> L2b
            java.nio.charset.Charset r10 = Gj.C1150b.f5517b     // Catch: java.lang.Exception -> L2b
            byte[] r7 = r7.getBytes(r10)     // Catch: java.lang.Exception -> L2b
            java.lang.String r10 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r7, r10)     // Catch: java.lang.Exception -> L2b
            r9.b(r7)     // Catch: java.lang.Exception -> L2b
            tb.b r7 = r9.a()     // Catch: java.lang.Exception -> L2b
            r0.f9284a = r8     // Catch: java.lang.Exception -> L2b
            r0.f9287d = r3     // Catch: java.lang.Exception -> L2b
            java.lang.Object r14 = p400tb.c.a(r7, r0)     // Catch: java.lang.Exception -> L2b
            if (r14 != r1) goto L10c
            return r1
        L10c:
            r7 = r8
        L10d:
            tb.f r14 = (p400tb.f) r14     // Catch: java.lang.Exception -> L2b
            H1.n.i(r14)     // Catch: java.lang.Exception -> L2b
            com.apple.android.music.commerce.model.CommerceBaseResponse r7 = r7.toCommerceBaseResponse(r14)     // Catch: java.lang.Exception -> L2b
            return r7
        L117:
            r7.toString()
            boolean r8 = r7 instanceof p400tb.g
            if (r8 == 0) goto L121
            tb.g r7 = (p400tb.g) r7
            goto L122
        L121:
            r7 = r4
        L122:
            if (r7 == 0) goto L127
            int r8 = r7.f76212a
            goto L129
        L127:
            r8 = -1000(0xfffffffffffffc18, float:NaN)
        L129:
            if (r7 == 0) goto L12e
            java.lang.String r7 = r7.f76214c
            goto L12f
        L12e:
            r7 = r4
        L12f:
            if (r7 == 0) goto L14c
            com.google.gson.Gson r9 = new com.google.gson.Gson     // Catch: java.lang.Throwable -> L13f
            r9.<init>()     // Catch: java.lang.Throwable -> L13f
            java.lang.Class<com.apple.android.music.commerce.model.CommerceBaseResponse> r10 = com.apple.android.music.commerce.model.CommerceBaseResponse.class
            java.lang.Object r7 = r9.fromJson(r7, r10)     // Catch: java.lang.Throwable -> L13f
            com.apple.android.music.commerce.model.CommerceBaseResponse r7 = (com.apple.android.music.commerce.model.CommerceBaseResponse) r7     // Catch: java.lang.Throwable -> L13f
            goto L144
        L13f:
            r7 = move-exception
            ai.q$a r7 = p020ai.r.a(r7)
        L144:
            boolean r9 = r7 instanceof ai.q.a
            if (r9 == 0) goto L149
            goto L14a
        L149:
            r4 = r7
        L14a:
            com.apple.android.music.commerce.model.CommerceBaseResponse r4 = (com.apple.android.music.commerce.model.CommerceBaseResponse) r4
        L14c:
            if (r4 != 0) goto L16c
            com.apple.android.music.commerce.model.CommerceBaseResponse r4 = new com.apple.android.music.commerce.model.CommerceBaseResponse
            r4.<init>()
            J7.c r7 = new J7.c
            java.lang.Integer r9 = java.lang.Integer.valueOf(r8)
            java.lang.String r10 = N5.b0.m(r8)
            java.lang.String r8 = N5.b0.e(r8)
            r11 = 5
            r7.<init>(r9, r10, r8, r11)
            J7.c[] r7 = new J7.c[]{r7}
            r4.setErrors(r7)
        L16c:
            return r4
    }
}
