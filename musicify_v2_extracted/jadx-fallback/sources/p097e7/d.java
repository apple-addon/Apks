package p097e7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements com.apple.mediaservices.amskit.fairplay.IAnisetteProvider {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f57137a = null;

        static {
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$AnisetteType[] r0 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnisetteType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$AnisetteType r1 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnisetteType.f51804V1     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$AnisetteType r1 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnisetteType.V1_5     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$AnisetteType r1 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnisetteType.None     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                e7.d.a.f57137a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.bootstrapper.amskit.AnisetteProvider", f = "AnisetteProvider.kt", l = {66}, m = "provisioning")
    public static final class b extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p097e7.d f57138a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f57139b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p097e7.d f57140c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f57141d;

        public b(p097e7.d r1, kotlin.coroutines.Continuation<? super e7.d.b> r2) {
                r0 = this;
                r0.f57140c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                r7.f57139b = r8
                int r8 = r7.f57141d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r8 = r8 | r0
                r7.f57141d = r8
                r4 = 0
                r5 = 0
                e7.d r0 = r7.f57140c
                r1 = 0
                r2 = 0
                r3 = 0
                r6 = r7
                java.lang.Object r7 = r0.provisioning(r1, r2, r3, r4, r5, r6)
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.bootstrapper.amskit.AnisetteProvider", f = "AnisetteProvider.kt", l = {48}, m = "synchronize")
    public static final class c extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p097e7.d f57142a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f57143b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p097e7.d f57144c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f57145d;

        public c(p097e7.d r1, kotlin.coroutines.Continuation<? super e7.d.c> r2) {
                r0 = this;
                r0.f57144c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                r7.f57143b = r8
                int r8 = r7.f57145d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r8 = r8 | r0
                r7.f57145d = r8
                r4 = 0
                r5 = 0
                e7.d r0 = r7.f57144c
                r1 = 0
                r2 = 0
                r3 = 0
                r6 = r7
                java.lang.Object r7 = r0.synchronize(r1, r2, r3, r4, r5, r6)
                return r7
        }
    }

    public static p457wb.f a(com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnisetteType r1) {
            int[] r0 = e7.d.a.f57137a
            int r1 = r1.ordinal()
            r1 = r0[r1]
            r0 = 1
            if (r1 == r0) goto L1d
            r0 = 2
            if (r1 == r0) goto L1a
            r0 = 3
            if (r1 != r0) goto L14
            wb.f r1 = p457wb.f.V1_5_Allways
            return r1
        L14:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
        L1a:
            wb.f r1 = p457wb.f.V1_5_Allways
            return r1
        L1d:
            wb.f r1 = p457wb.f.f82253V1
            return r1
    }

    @Override // com.apple.mediaservices.amskit.fairplay.IAnisetteProvider
    /* JADX INFO: renamed from: eraseProvisioning-4PLdz1A */
    public final java.lang.Object mo215eraseProvisioning4PLdz1A(long r3, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r5) {
            r2 = this;
            r2 = 10
            E1.M.u(r2, r3)
            com.apple.android.music.foothill.javanative.ADIInterface$Companion r2 = com.apple.android.music.foothill.javanative.ADIInterface.f43113a
            r2.getClass()
            long r0 = com.apple.android.music.foothill.javanative.ADIInterface.f43119g
            int r2 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r2 != 0) goto L13
            wb.f r2 = p457wb.f.f82254V3
            goto L15
        L13:
            wb.f r2 = p457wb.f.V1_5_Allways
        L15:
            wb.b r3 = new wb.b
            r4 = 0
            byte[] r4 = new byte[r4]
            java.lang.String r5 = "RP"
            r3.<init>(r5, r4, r2)
            r3.b()
            com.apple.mediaservices.amskit.bindings.Expected$Companion r2 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            kotlin.Unit r3 = kotlin.Unit.f62964a
            com.apple.mediaservices.amskit.bindings.Expected r2 = r2.success(r3)
            return r2
    }

    @Override // com.apple.mediaservices.amskit.fairplay.IAnisetteProvider
    public final java.lang.Object provisioning(byte[] r2, com.apple.mediaservices.amskit.accounts.MediaAccount r3, com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnisetteType r4, com.apple.mediaservices.amskit.bag.Bag r5, com.apple.mediaservices.amskit.AndroidBundleInfo r6, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r7) {
            r1 = this;
            boolean r3 = r7 instanceof e7.d.b
            if (r3 == 0) goto L13
            r3 = r7
            e7.d$b r3 = (e7.d.b) r3
            int r5 = r3.f57141d
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r5 & r6
            if (r0 == 0) goto L13
            int r5 = r5 - r6
            r3.f57141d = r5
            goto L18
        L13:
            e7.d$b r3 = new e7.d$b
            r3.<init>(r1, r7)
        L18:
            java.lang.Object r5 = r3.f57139b
            fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
            int r7 = r3.f57141d
            r0 = 1
            if (r7 == 0) goto L31
            if (r7 != r0) goto L29
            e7.d r1 = r3.f57138a
            p020ai.r.b(r5)
            goto L4b
        L29:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L31:
            p020ai.r.b(r5)
            int r5 = r2.length
            wb.b r5 = new wb.b
            java.lang.String r7 = "SP"
            wb.f r4 = a(r4)
            r5.<init>(r7, r2, r4)
            r3.f57138a = r1
            r3.f57141d = r0
            java.lang.Object r2 = r5.c(r3)
            if (r2 != r6) goto L4b
            return r6
        L4b:
            r1.getClass()
            com.apple.mediaservices.amskit.bindings.Expected$Companion r1 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            kotlin.Unit r2 = kotlin.Unit.f62964a
            com.apple.mediaservices.amskit.bindings.Expected r1 = r1.success(r2)
            return r1
    }

    @Override // com.apple.mediaservices.amskit.fairplay.IAnisetteProvider
    /* JADX INFO: renamed from: request-4PLdz1A */
    public final java.lang.Object mo216request4PLdz1A(long r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider.OTPResponse>> r3) {
            r0 = this;
            r0 = 10
            E1.M.u(r0, r1)
            lb.b r0 = D1.v.e()
            lb.b$b r0 = r0.h()
            com.apple.android.music.foothill.impl.a r0 = r0.f64312c
            S8.a r0 = r0.a(r1)
            byte[] r1 = r0.f19182a
            byte[] r0 = r0.f19183b
            com.apple.mediaservices.amskit.bindings.Expected$Companion r2 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider$OTPResponse r3 = new com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider$OTPResponse
            r3.<init>(r1, r0)
            com.apple.mediaservices.amskit.bindings.Expected r0 = r2.success(r3)
            return r0
    }

    @Override // com.apple.mediaservices.amskit.fairplay.IAnisetteProvider
    public final java.lang.Object synchronize(byte[] r2, com.apple.mediaservices.amskit.accounts.AccountIdentity r3, com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnisetteType r4, com.apple.mediaservices.amskit.bag.Bag r5, com.apple.mediaservices.amskit.AndroidBundleInfo r6, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r7) {
            r1 = this;
            boolean r3 = r7 instanceof e7.d.c
            if (r3 == 0) goto L13
            r3 = r7
            e7.d$c r3 = (e7.d.c) r3
            int r5 = r3.f57145d
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r5 & r6
            if (r0 == 0) goto L13
            int r5 = r5 - r6
            r3.f57145d = r5
            goto L18
        L13:
            e7.d$c r3 = new e7.d$c
            r3.<init>(r1, r7)
        L18:
            java.lang.Object r5 = r3.f57143b
            fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
            int r7 = r3.f57145d
            r0 = 1
            if (r7 == 0) goto L31
            if (r7 != r0) goto L29
            e7.d r1 = r3.f57142a
            p020ai.r.b(r5)
            goto L4b
        L29:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L31:
            p020ai.r.b(r5)
            int r5 = r2.length
            wb.b r5 = new wb.b
            java.lang.String r7 = "SM"
            wb.f r4 = a(r4)
            r5.<init>(r7, r2, r4)
            r3.f57142a = r1
            r3.f57145d = r0
            java.lang.Object r2 = r5.d(r3)
            if (r2 != r6) goto L4b
            return r6
        L4b:
            r1.getClass()
            com.apple.mediaservices.amskit.bindings.Expected$Companion r1 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            kotlin.Unit r2 = kotlin.Unit.f62964a
            com.apple.mediaservices.amskit.bindings.Expected r1 = r1.success(r2)
            return r1
    }
}
