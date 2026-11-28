package com.apple.android.music.utils;

/* JADX INFO: renamed from: com.apple.android.music.utils.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4153i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.apple.android.music.utils.C4153i f51285a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.String f51286b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile com.apple.android.music.utils.C4165o f51287c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.util.regex.Pattern f51288d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.util.regex.Pattern f51289e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final java.util.regex.Pattern f51290f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final java.util.regex.Pattern f51291g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile com.apple.android.music.utils.C4153i.a<java.lang.String> f51292h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final p020ai.t f51293i = null;

    /* JADX INFO: renamed from: com.apple.android.music.utils.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f51294a;

        public a(java.lang.String r1) {
                r0 = this;
                r0.<init>()
                r0.f51294a = r1
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                if (r1 != r2) goto L3
                goto L16
            L3:
                boolean r0 = r2 instanceof com.apple.android.music.utils.C4153i.a
                if (r0 != 0) goto L8
                goto L14
            L8:
                com.apple.android.music.utils.i$a r2 = (com.apple.android.music.utils.C4153i.a) r2
                java.lang.String r1 = r1.f51294a
                java.lang.String r2 = r2.f51294a
                boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
                if (r1 != 0) goto L16
            L14:
                r1 = 0
                return r1
            L16:
                r1 = 1
                return r1
        }

        public final int hashCode() {
                r0 = this;
                java.lang.String r0 = r0.f51294a
                if (r0 != 0) goto L6
                r0 = 0
                return r0
            L6:
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Box(value="
                r0.<init>(r1)
                java.lang.String r2 = r2.f51294a
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.i$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<com.apple.android.music.utils.C4153i.b> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.utils.C4153i.b[] $VALUES = null;
        public static final com.apple.android.music.utils.C4153i.b ADD = null;
        public static final com.apple.android.music.utils.C4153i.b DOWNLOAD = null;
        public static final com.apple.android.music.utils.C4153i.b PLAY = null;

        static {
                com.apple.android.music.utils.i$b r0 = new com.apple.android.music.utils.i$b
                java.lang.String r1 = "ADD"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.utils.C4153i.b.ADD = r0
                com.apple.android.music.utils.i$b r1 = new com.apple.android.music.utils.i$b
                java.lang.String r2 = "DOWNLOAD"
                r3 = 1
                r1.<init>(r2, r3)
                com.apple.android.music.utils.C4153i.b.DOWNLOAD = r1
                com.apple.android.music.utils.i$b r2 = new com.apple.android.music.utils.i$b
                java.lang.String r3 = "PLAY"
                r4 = 2
                r2.<init>(r3, r4)
                com.apple.android.music.utils.C4153i.b.PLAY = r2
                com.apple.android.music.utils.i$b[] r0 = new com.apple.android.music.utils.C4153i.b[]{r0, r1, r2}
                com.apple.android.music.utils.C4153i.b.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.utils.C4153i.b.$ENTRIES = r0
                return
        }

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static com.apple.android.music.utils.C4153i.b valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.utils.i$b> r0 = com.apple.android.music.utils.C4153i.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.utils.i$b r1 = (com.apple.android.music.utils.C4153i.b) r1
                return r1
        }

        public static com.apple.android.music.utils.C4153i.b[] values() {
                com.apple.android.music.utils.i$b[] r0 = com.apple.android.music.utils.C4153i.b.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.utils.i$b[] r0 = (com.apple.android.music.utils.C4153i.b[]) r0
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.i$c */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f51295a = null;

        static {
                com.apple.android.music.utils.A0[] r0 = com.apple.android.music.utils.A0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                com.apple.android.music.utils.A0 r2 = com.apple.android.music.utils.A0.CAMERA     // Catch: java.lang.NoSuchFieldError -> L10
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                r2 = 2
                com.apple.android.music.utils.A0 r3 = com.apple.android.music.utils.A0.FILE     // Catch: java.lang.NoSuchFieldError -> L19
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r0[r3] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                r3 = 3
                com.apple.android.music.utils.A0 r4 = com.apple.android.music.utils.A0.REMOVE     // Catch: java.lang.NoSuchFieldError -> L22
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r0[r4] = r3     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.android.music.utils.A0 r4 = com.apple.android.music.utils.A0.NAME     // Catch: java.lang.NoSuchFieldError -> L2b
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r5 = 4
                r0[r4] = r5     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.android.music.utils.A0 r4 = com.apple.android.music.utils.A0.CANCEL     // Catch: java.lang.NoSuchFieldError -> L34
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r5 = 5
                r0[r4] = r5     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                com.apple.android.music.utils.i$b[] r0 = com.apple.android.music.utils.C4153i.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.utils.i$b r4 = com.apple.android.music.utils.C4153i.b.ADD     // Catch: java.lang.NoSuchFieldError -> L43
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L43
                r0[r4] = r1     // Catch: java.lang.NoSuchFieldError -> L43
            L43:
                com.apple.android.music.utils.i$b r1 = com.apple.android.music.utils.C4153i.b.PLAY     // Catch: java.lang.NoSuchFieldError -> L4b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L4b
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L4b
            L4b:
                com.apple.android.music.utils.i$b r1 = com.apple.android.music.utils.C4153i.b.DOWNLOAD     // Catch: java.lang.NoSuchFieldError -> L53
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L53
                r0[r1] = r3     // Catch: java.lang.NoSuchFieldError -> L53
            L53:
                com.apple.android.music.utils.C4153i.c.f51295a = r0
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.i$d */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.utils.AppUtil$cipOfferProductCodeCollector$2$1", f = "AppUtil.kt", l = {1987}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f51296a;

        /* JADX INFO: renamed from: com.apple.android.music.utils.i$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final com.apple.android.music.utils.C4153i.d.a<T> f51297a = null;

            static {
                    com.apple.android.music.utils.i$d$a r0 = new com.apple.android.music.utils.i$d$a
                    r0.<init>()
                    com.apple.android.music.utils.C4153i.d.a.f51297a = r0
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    java.lang.String r1 = (java.lang.String) r1
                    com.apple.android.music.utils.i r0 = com.apple.android.music.utils.C4153i.f51285a
                    monitor-enter(r0)
                    com.apple.android.music.utils.i$a r2 = new com.apple.android.music.utils.i$a     // Catch: java.lang.Throwable -> L10
                    r2.<init>(r1)     // Catch: java.lang.Throwable -> L10
                    com.apple.android.music.utils.C4153i.f51292h = r2     // Catch: java.lang.Throwable -> L10
                    monitor-exit(r0)
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
                L10:
                    r1 = move-exception
                    monitor-exit(r0)
                    throw r1
            }
        }

        public d() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.utils.i$d r0 = new com.apple.android.music.utils.i$d
                r1 = 2
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.utils.i$d r0 = (com.apple.android.music.utils.C4153i.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f51296a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L38
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                ja.a1 r4 = p202ja.a1.f60659a
                r4.getClass()
                Qj.g r4 = p202ja.a1.a()
                com.apple.android.music.utils.i$d$a<T> r1 = com.apple.android.music.utils.C4153i.d.a.f51297a
                r3.f51296a = r2
                ja.c1$a r2 = new ja.c1$a
                r2.<init>(r1)
                java.lang.Object r3 = r4.collect(r2, r3)
                fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
                if (r3 != r4) goto L33
                goto L35
            L33:
                kotlin.Unit r3 = kotlin.Unit.f62964a
            L35:
                if (r3 != r0) goto L38
                return r0
            L38:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    static {
            com.apple.android.music.utils.i r0 = new com.apple.android.music.utils.i
            r0.<init>()
            com.apple.android.music.utils.C4153i.f51285a = r0
            java.lang.Class<com.apple.android.music.utils.i> r0 = com.apple.android.music.utils.C4153i.class
            java.lang.String r0 = r0.getSimpleName()
            com.apple.android.music.utils.C4153i.f51286b = r0
            java.lang.String r0 = "[\\p{P}\\p{S}\\p{C}\\p{N}]+"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            java.lang.String r1 = "compile(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            com.apple.android.music.utils.C4153i.f51288d = r0
            java.lang.String r0 = "\\p{Z}+"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            kotlin.jvm.internal.l.f(r0, r1)
            com.apple.android.music.utils.C4153i.f51289e = r0
            java.lang.String r0 = "\\s+(?:[JS]R|I{1,3}|I[VX]|VI{0,3})$"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            kotlin.jvm.internal.l.f(r0, r1)
            com.apple.android.music.utils.C4153i.f51290f = r0
            java.lang.String r0 = "^(\\p{L})[^\\s]*(?:\\s+(?:\\p{L}+\\s+(?=\\p{L}))?(?:(\\p{L})\\p{L}*)?)?$"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            kotlin.jvm.internal.l.f(r0, r1)
            com.apple.android.music.utils.C4153i.f51291g = r0
            Rb.h r0 = new Rb.h
            r1 = 4
            r0.<init>(r1)
            p020ai.l.b(r0)
            Rb.i r0 = new Rb.i
            r1 = 6
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            com.apple.android.music.utils.C4153i.f51293i = r0
            return
    }

    public C4153i() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final void A(android.content.Context r5, boolean r6) {
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication.a.c()
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.a()
            boolean r0 = r0.isLoggedIn()
            r1 = 1
            if (r0 == 0) goto L56
            lb.a r0 = Oc.c.h()
            mb.a r0 = r0.f()
            android.content.Context r2 = com.apple.android.music.AppleMusicApplication.a.a()
            mb.b r0 = (p262mb.b) r0
            boolean r0 = r0.h(r2)
            if (r0 != 0) goto L29
            goto L56
        L29:
            java.lang.String r0 = java.lang.String.valueOf(r6)
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r3 = "enabled"
            r2.<init>(r3, r0)
            java.lang.String r0 = java.lang.String.valueOf(r1)
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r4 = "mode"
            r3.<init>(r4, r0)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r2, r3}
            java.util.Map r0 = p042bi.H.s(r0)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            com.apple.android.music.F r3 = new com.apple.android.music.F
            r4 = 0
            r3.<init>(r0, r4)
            java.lang.String r0 = "AppleMusicApplication"
            com.apple.android.music.utils.H.a(r0, r2, r3)
        L56:
            com.apple.android.music.pushnotifications.PushNotificationsHandler.sendNotificationAllowExplicitRequest(r5, r6)
            p202ja.L0.g(r6)
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r5 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            r5.setExplicitContentAllowed(r6)
            lb.b r5 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface r5 = r5.e()
            r6 = r6 ^ r1
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.a()
            long r0 = r0.dsid()
            r5.setExplicitContentState(r6, r0)
            return
    }

    public static void B(androidx.lifecycle.H r2, java.lang.Object r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r2 instanceof androidx.lifecycle.MutableLiveData
            if (r0 == 0) goto L23
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L1d
            androidx.lifecycle.MutableLiveData r2 = (androidx.lifecycle.MutableLiveData) r2
            r2.setValue(r3)
            return
        L1d:
            androidx.lifecycle.MutableLiveData r2 = (androidx.lifecycle.MutableLiveData) r2
            r2.postValue(r3)
            return
        L23:
            java.util.Objects.toString(r3)
            return
    }

    public static final void C(com.apple.android.music.common.activity.BaseActivity r5, p108ei.g r6, java.lang.String r7) {
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r5, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 2
            r0.<init>(r1)
            com.apple.android.music.commerce.fragments.b$d r1 = new com.apple.android.music.commerce.fragments.b$d
            r2 = 2132017813(0x7f140295, float:1.9673915E38)
            java.lang.String r2 = r5.getString(r2)
            com.apple.android.music.utils.h r3 = new com.apple.android.music.utils.h
            r3.<init>(r6)
            r1.<init>(r2, r3)
            r0.add(r1)
            com.apple.android.music.commerce.fragments.b$d r1 = new com.apple.android.music.commerce.fragments.b$d
            r2 = 2132018073(0x7f140399, float:1.9674442E38)
            java.lang.String r2 = r5.getString(r2)
            a7.c r3 = new a7.c
            r4 = 1
            r3.<init>(r6, r4)
            r1.<init>(r2, r3)
            com.apple.android.music.commerce.fragments.b$c r6 = I6.P.d(r0, r1)
            r6.f40224b = r7
            r6.f40225c = r0
            com.apple.android.music.commerce.fragments.b$e r7 = com.apple.android.music.commerce.fragments.C3368b.e.HORIZONTAL
            if (r7 == 0) goto L3f
            r6.f40228f = r7
        L3f:
            r7 = 0
            r6.f40226d = r7
            com.apple.android.music.commerce.fragments.b r6 = com.apple.android.music.commerce.fragments.C3368b.e1(r6)
            androidx.fragment.app.H r5 = r5.M()
            java.lang.String r7 = "b"
            r6.show(r5, r7)
            return
    }

    public static void D(android.content.Context r11, com.apple.android.music.utils.C4153i.b r12) {
            com.apple.android.music.storeapi.model.BagConfig r0 = H.C1151a.b()
            if (r0 == 0) goto L29
            boolean r1 = r0.isExplicitAgeVerificationRequired()
            if (r1 == 0) goto L29
            boolean r1 = p202ja.L0.e()
            if (r1 != 0) goto L29
            boolean r12 = r11 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r12 == 0) goto Lea
            com.apple.android.music.common.activity.BaseActivity r11 = (com.apple.android.music.common.activity.BaseActivity) r11
            com.apple.android.music.utils.K0 r12 = new com.apple.android.music.utils.K0
            java.lang.String r0 = "korAgeVerificationUrl"
            r12.<init>(r0)
            java.lang.String r0 = r11.x0()
            r12.f51143c = r0
            r11.q0(r12)
            return
        L29:
            J4.U r1 = new J4.U
            r1.<init>(r0)
            com.apple.android.music.settings.fragment.p r0 = new com.apple.android.music.settings.fragment.p
            r0.<init>(r11, r1)
            int[] r1 = com.apple.android.music.utils.C4153i.c.f51295a
            int r2 = r12.ordinal()
            r2 = r1[r2]
            r3 = 3
            r4 = 2
            r5 = 1
            java.lang.String r6 = "getString(...)"
            if (r2 == r5) goto L5e
            if (r2 == r4) goto L56
            if (r2 == r3) goto L4e
            r2 = 2132018471(0x7f140527, float:1.967525E38)
            java.lang.String r2 = H4.a.b(r2, r11, r6)
            goto L65
        L4e:
            r2 = 2132018299(0x7f14047b, float:1.96749E38)
            java.lang.String r2 = H4.a.b(r2, r11, r6)
            goto L65
        L56:
            r2 = 2132019157(0x7f1407d5, float:1.967664E38)
            java.lang.String r2 = H4.a.b(r2, r11, r6)
            goto L65
        L5e:
            r2 = 2132017526(0x7f140176, float:1.9673333E38)
            java.lang.String r2 = H4.a.b(r2, r11, r6)
        L65:
            boolean r7 = p202ja.U.c()
            r8 = 2132018470(0x7f140526, float:1.9675248E38)
            if (r7 != 0) goto Lab
            ja.E0 r7 = p202ja.L0.a()
            O2.e$a<java.lang.String> r9 = p202ja.L0.f60511e
            java.lang.String r10 = "-1"
            java.lang.Object r7 = r7.d(r9, r10)
            java.lang.String r7 = (java.lang.String) r7
            boolean r7 = kotlin.jvm.internal.l.c(r7, r10)
            if (r7 == 0) goto Lab
            int r12 = r12.ordinal()
            r12 = r1[r12]
            if (r12 == r5) goto La3
            if (r12 == r4) goto L9b
            if (r12 == r3) goto L93
            java.lang.String r12 = H4.a.b(r8, r11, r6)
            goto Ld3
        L93:
            r12 = 2132018298(0x7f14047a, float:1.9674899E38)
            java.lang.String r12 = H4.a.b(r12, r11, r6)
            goto Ld3
        L9b:
            r12 = 2132019156(0x7f1407d4, float:1.9676639E38)
            java.lang.String r12 = H4.a.b(r12, r11, r6)
            goto Ld3
        La3:
            r12 = 2132017525(0x7f140175, float:1.967333E38)
            java.lang.String r12 = H4.a.b(r12, r11, r6)
            goto Ld3
        Lab:
            int r12 = r12.ordinal()
            r12 = r1[r12]
            if (r12 == r5) goto Lcc
            if (r12 == r4) goto Lc4
            if (r12 == r3) goto Lbc
            java.lang.String r12 = H4.a.b(r8, r11, r6)
            goto Ld3
        Lbc:
            r12 = 2132018297(0x7f140479, float:1.9674897E38)
            java.lang.String r12 = H4.a.b(r12, r11, r6)
            goto Ld3
        Lc4:
            r12 = 2132019155(0x7f1407d3, float:1.9676637E38)
            java.lang.String r12 = H4.a.b(r12, r11, r6)
            goto Ld3
        Lcc:
            r12 = 2132017524(0x7f140174, float:1.9673329E38)
            java.lang.String r12 = H4.a.b(r12, r11, r6)
        Ld3:
            r0.f40223a = r2
            r0.f40224b = r12
            com.apple.android.music.common.activity.BaseActivity r11 = D1.v.j(r11)
            if (r11 == 0) goto Lea
            com.apple.android.music.commerce.fragments.b r12 = r0.a()
            androidx.fragment.app.H r11 = r11.M()
            java.lang.String r0 = "b"
            r12.show(r11, r0)
        Lea:
            return
    }

    public static void E(android.content.Context r3, boolean r4) {
            J3.t r0 = new J3.t
            r0.<init>()
            com.apple.android.music.settings.fragment.p r1 = new com.apple.android.music.settings.fragment.p
            r1.<init>(r3, r0)
            if (r4 == 0) goto L23
            android.content.res.Resources r4 = r3.getResources()
            r0 = 2132019686(0x7f1409e6, float:1.9677714E38)
            java.lang.String r4 = r4.getString(r0)
            android.content.res.Resources r0 = r3.getResources()
            r2 = 2132019685(0x7f1409e5, float:1.9677712E38)
            java.lang.String r0 = r0.getString(r2)
            goto L39
        L23:
            android.content.res.Resources r4 = r3.getResources()
            r0 = 2132019705(0x7f1409f9, float:1.9677752E38)
            java.lang.String r4 = r4.getString(r0)
            android.content.res.Resources r0 = r3.getResources()
            r2 = 2132019704(0x7f1409f8, float:1.967775E38)
            java.lang.String r0 = r0.getString(r2)
        L39:
            r1.f40223a = r4
            r1.f40224b = r0
            com.apple.android.music.commerce.fragments.b r4 = r1.a()
            java.lang.String r0 = "null cannot be cast to non-null type com.apple.android.music.common.activity.BaseActivity"
            kotlin.jvm.internal.l.e(r3, r0)
            com.apple.android.music.common.activity.BaseActivity r3 = (com.apple.android.music.common.activity.BaseActivity) r3
            androidx.fragment.app.H r3 = r3.M()
            java.lang.String r0 = "b"
            r4.show(r3, r0)
            return
    }

    public static final java.lang.Object F(java.lang.String r5, java.lang.String r6, kotlin.coroutines.Continuation r7) {
            boolean r0 = r7 instanceof com.apple.android.music.utils.C4169q
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.android.music.utils.q r0 = (com.apple.android.music.utils.C4169q) r0
            int r1 = r0.f51396b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f51396b = r1
            goto L18
        L13:
            com.apple.android.music.utils.q r0 = new com.apple.android.music.utils.q
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f51395a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f51396b
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 != r4) goto L28
            p020ai.r.b(r7)     // Catch: java.io.IOException -> L48
            goto L45
        L28:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L30:
            p020ai.r.b(r7)
            Xj.c r7 = Nj.Y.f13596a     // Catch: java.io.IOException -> L48
            Xj.b r7 = Xj.b.f26480b     // Catch: java.io.IOException -> L48
            com.apple.android.music.utils.r r2 = new com.apple.android.music.utils.r     // Catch: java.io.IOException -> L48
            r2.<init>(r5, r6, r3)     // Catch: java.io.IOException -> L48
            r0.f51396b = r4     // Catch: java.io.IOException -> L48
            java.lang.Object r7 = Nj.C1699g.f(r7, r2, r0)     // Catch: java.io.IOException -> L48
            if (r7 != r1) goto L45
            return r1
        L45:
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.io.IOException -> L48
            return r7
        L48:
            return r3
    }

    public static final java.lang.String G(java.lang.String r9) {
            java.lang.String r0 = ".zip"
            java.lang.String r1 = "folderPath"
            kotlin.jvm.internal.l.g(r9, r1)
            java.lang.String r0 = r9.concat(r0)     // Catch: java.io.IOException -> L77
            java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch: java.io.IOException -> L77
            r1.<init>(r0)     // Catch: java.io.IOException -> L77
            java.util.zip.ZipOutputStream r2 = new java.util.zip.ZipOutputStream     // Catch: java.io.IOException -> L77
            java.io.BufferedOutputStream r3 = new java.io.BufferedOutputStream     // Catch: java.io.IOException -> L77
            r3.<init>(r1)     // Catch: java.io.IOException -> L77
            r2.<init>(r3)     // Catch: java.io.IOException -> L77
            r1 = 80000(0x13880, float:1.12104E-40)
            byte[] r3 = new byte[r1]     // Catch: java.io.IOException -> L77
            java.io.File r4 = new java.io.File     // Catch: java.io.IOException -> L77
            r4.<init>(r9)     // Catch: java.io.IOException -> L77
            java.io.File[] r9 = r4.listFiles()     // Catch: java.io.IOException -> L77
            r4.getName()     // Catch: java.io.IOException -> L77
            if (r9 == 0) goto L77
            kotlin.jvm.internal.b r9 = D1.c.s(r9)     // Catch: java.io.IOException -> L77
        L31:
            boolean r4 = r9.hasNext()     // Catch: java.io.IOException -> L77
            if (r4 == 0) goto L73
            java.lang.Object r4 = r9.next()     // Catch: java.io.IOException -> L77
            java.io.File r4 = (java.io.File) r4     // Catch: java.io.IOException -> L77
            boolean r5 = r4.isDirectory()     // Catch: java.io.IOException -> L77
            if (r5 == 0) goto L47
            r4.getAbsolutePath()     // Catch: java.io.IOException -> L77
            goto L31
        L47:
            r4.getName()     // Catch: java.io.IOException -> L77
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch: java.io.IOException -> L77
            r5.<init>(r4)     // Catch: java.io.IOException -> L77
            java.io.BufferedInputStream r6 = new java.io.BufferedInputStream     // Catch: java.io.IOException -> L77
            r6.<init>(r5, r1)     // Catch: java.io.IOException -> L77
            java.util.zip.ZipEntry r7 = new java.util.zip.ZipEntry     // Catch: java.io.IOException -> L77
            java.lang.String r4 = r4.getName()     // Catch: java.io.IOException -> L77
            r7.<init>(r4)     // Catch: java.io.IOException -> L77
            r2.putNextEntry(r7)     // Catch: java.io.IOException -> L77
        L60:
            r4 = 0
            int r7 = r6.read(r3, r4, r1)     // Catch: java.io.IOException -> L77
            r8 = -1
            if (r7 == r8) goto L6c
            r2.write(r3, r4, r7)     // Catch: java.io.IOException -> L77
            goto L60
        L6c:
            r2.closeEntry()     // Catch: java.io.IOException -> L77
            r5.close()     // Catch: java.io.IOException -> L77
            goto L31
        L73:
            r2.close()     // Catch: java.io.IOException -> L77
            return r0
        L77:
            r9 = 0
            return r9
    }

    public static java.lang.String a() {
            java.lang.String r0 = "mix"
            r1 = 0
            char r0 = r0.charAt(r1)
            char r0 = java.lang.Character.toUpperCase(r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = "ix"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            return r0
    }

    public static final java.lang.Object b(com.apple.android.music.model.CollectionItemView r10, android.content.Context r11, boolean r12, boolean r13, p150gi.c r14) {
            boolean r0 = r14 instanceof com.apple.android.music.utils.C4155j
            if (r0 == 0) goto L13
            r0 = r14
            com.apple.android.music.utils.j r0 = (com.apple.android.music.utils.C4155j) r0
            int r1 = r0.f51325g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f51325g = r1
            goto L18
        L13:
            com.apple.android.music.utils.j r0 = new com.apple.android.music.utils.j
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.f51324f
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f51325g
            r3 = 1
            r4 = 3
            r5 = 2
            r6 = 0
            if (r2 == 0) goto L6a
            if (r2 == r3) goto L58
            if (r2 == r5) goto L45
            if (r2 != r4) goto L3d
            int r10 = r0.f51323e
            boolean r11 = r0.f51322d
            boolean r12 = r0.f51321c
            java.lang.Object r13 = r0.f51320b
            java.lang.String r13 = (java.lang.String) r13
            java.lang.Object r13 = r0.f51319a
            android.content.Context r13 = (android.content.Context) r13
            p020ai.r.b(r14)
            goto L1dd
        L3d:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L45:
            int r10 = r0.f51323e
            boolean r13 = r0.f51322d
            boolean r12 = r0.f51321c
            java.lang.Object r11 = r0.f51320b
            android.content.Context r11 = (android.content.Context) r11
            java.lang.Object r2 = r0.f51319a
            com.apple.android.music.model.CollectionItemView r2 = (com.apple.android.music.model.CollectionItemView) r2
            p020ai.r.b(r14)
            goto Lfd
        L58:
            int r10 = r0.f51323e
            boolean r13 = r0.f51322d
            boolean r12 = r0.f51321c
            java.lang.Object r11 = r0.f51320b
            android.content.Context r11 = (android.content.Context) r11
            java.lang.Object r2 = r0.f51319a
            com.apple.android.music.model.CollectionItemView r2 = (com.apple.android.music.model.CollectionItemView) r2
            p020ai.r.b(r14)
            goto Lac
        L6a:
            p020ai.r.b(r14)
            if (r10 == 0) goto Lbe
            boolean r14 = r10 instanceof com.apple.android.music.model.TvEpisode
            if (r14 == 0) goto Lbe
            r14 = r10
            com.apple.android.music.model.TvEpisode r14 = (com.apple.android.music.model.TvEpisode) r14
            com.apple.android.music.model.ContentRating r2 = r14.getContentRating()
            if (r2 == 0) goto Lbe
            com.apple.android.music.model.ContentRating r2 = r14.getContentRating()
            java.lang.Integer r2 = r2.getValue()
            if (r2 == 0) goto Lbe
            com.apple.android.music.model.ContentRating r14 = r14.getContentRating()
            java.lang.Integer r14 = r14.getValue()
            int r14 = r14.intValue()
            ja.L0 r2 = p202ja.L0.f60507a
            r0.f51319a = r10
            r0.f51320b = r11
            r0.f51321c = r12
            r0.f51322d = r13
            r0.f51323e = r14
            r0.f51325g = r3
            java.lang.Object r2 = r2.c(r0)
            if (r2 != r1) goto La8
            goto L1d6
        La8:
            r9 = r2
            r2 = r10
            r10 = r14
            r14 = r9
        Lac:
            java.lang.Number r14 = (java.lang.Number) r14
            int r14 = r14.intValue()
            if (r10 > r14) goto Lb6
        Lb4:
            r14 = r3
            goto Lb7
        Lb6:
            r14 = r6
        Lb7:
            r9 = r11
            r11 = r10
            r10 = r14
            r14 = r13
            r13 = r12
            r12 = r9
            goto L10c
        Lbe:
            if (r10 == 0) goto L106
            boolean r14 = r10 instanceof com.apple.android.music.model.Movie
            if (r14 == 0) goto L106
            r14 = r10
            com.apple.android.music.model.Movie r14 = (com.apple.android.music.model.Movie) r14
            com.apple.android.music.model.ContentRating r2 = r14.getContentRating()
            if (r2 == 0) goto L106
            com.apple.android.music.model.ContentRating r2 = r14.getContentRating()
            java.lang.Integer r2 = r2.getValue()
            if (r2 == 0) goto L106
            com.apple.android.music.model.ContentRating r14 = r14.getContentRating()
            java.lang.Integer r14 = r14.getValue()
            int r14 = r14.intValue()
            ja.L0 r2 = p202ja.L0.f60507a
            r0.f51319a = r10
            r0.f51320b = r11
            r0.f51321c = r12
            r0.f51322d = r13
            r0.f51323e = r14
            r0.f51325g = r5
            java.lang.Object r2 = r2.b(r0)
            if (r2 != r1) goto Lf9
            goto L1d6
        Lf9:
            r9 = r2
            r2 = r10
            r10 = r14
            r14 = r9
        Lfd:
            java.lang.Number r14 = (java.lang.Number) r14
            int r14 = r14.intValue()
            if (r10 > r14) goto Lb6
            goto Lb4
        L106:
            r2 = r10
            r14 = r13
            r10 = r3
            r13 = r12
            r12 = r11
            r11 = r6
        L10c:
            com.apple.android.music.storeapi.model.BagConfig r5 = H.C1151a.b()
            if (r5 == 0) goto L1e7
            if (r13 != 0) goto L1e7
            if (r10 == 0) goto L1e7
            if (r2 == 0) goto L1e7
            boolean r2 = r2.isDownloaded()
            if (r2 != 0) goto L1e7
            java.lang.String r2 = r5.getRatingWarningTitle()
            int r7 = r5.getRatingWarningThreshold()
            kotlin.jvm.internal.F r8 = new kotlin.jvm.internal.F
            r8.<init>()
            java.lang.String r5 = r5.getCountryCode()
            r8.f62969a = r5
            if (r5 != 0) goto L139
            java.lang.String r5 = Oa.o.h(r12)
            r8.f62969a = r5
        L139:
            r0.f51319a = r12
            r0.f51320b = r2
            r0.f51321c = r13
            r0.f51322d = r14
            r0.f51323e = r10
            r0.f51325g = r4
            ei.g r4 = new ei.g
            kotlin.coroutines.Continuation r0 = com.apple.android.music.library3.W.c(r0)
            r4.<init>(r0)
            T r0 = r8.f62969a
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L167
            java.util.Locale r5 = java.util.Locale.getDefault()
            java.lang.String r8 = "getDefault(...)"
            kotlin.jvm.internal.l.f(r5, r8)
            java.lang.String r0 = r0.toUpperCase(r5)
            java.lang.String r5 = "toUpperCase(...)"
            kotlin.jvm.internal.l.f(r0, r5)
            goto L168
        L167:
            r0 = 0
        L168:
            if (r0 == 0) goto L1cb
            int r5 = r0.hashCode()
            r8 = 2100(0x834, float:2.943E-42)
            if (r5 == r8) goto L19a
            r8 = 2177(0x881, float:3.05E-42)
            if (r5 == r8) goto L191
            r8 = 2307(0x903, float:3.233E-42)
            if (r5 == r8) goto L188
            r8 = 2317(0x90d, float:3.247E-42)
            if (r5 == r8) goto L17f
            goto L1cb
        L17f:
            java.lang.String r5 = "HU"
            boolean r0 = r0.equals(r5)
            if (r0 == 0) goto L1cb
            goto L1a3
        L188:
            java.lang.String r5 = "HK"
            boolean r0 = r0.equals(r5)
            if (r0 != 0) goto L1a3
            goto L1cb
        L191:
            java.lang.String r5 = "DE"
            boolean r0 = r0.equals(r5)
            if (r0 != 0) goto L1a3
            goto L1cb
        L19a:
            java.lang.String r5 = "AU"
            boolean r0 = r0.equals(r5)
            if (r0 != 0) goto L1a3
            goto L1cb
        L1a3:
            int r0 = r2.length()
            if (r0 <= 0) goto L1c5
            if (r7 <= 0) goto L1c5
            if (r11 < r7) goto L1c5
            boolean r11 = r12 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r11 == 0) goto L1b8
            r11 = r12
            com.apple.android.music.common.activity.BaseActivity r11 = (com.apple.android.music.common.activity.BaseActivity) r11
            C(r11, r4, r2)
            goto L1d0
        L1b8:
            com.apple.android.music.shows.ShowAgeGateRatingDialog r11 = new com.apple.android.music.shows.ShowAgeGateRatingDialog
            r11.<init>(r4, r2)
            lh.b r0 = p248lh.b.b()
            r0.f(r11)
            goto L1d0
        L1c5:
            java.lang.Boolean r11 = java.lang.Boolean.TRUE
            r4.resumeWith(r11)
            goto L1d0
        L1cb:
            java.lang.Boolean r11 = java.lang.Boolean.TRUE
            r4.resumeWith(r11)
        L1d0:
            java.lang.Object r11 = r4.a()
            if (r11 != r1) goto L1d7
        L1d6:
            return r1
        L1d7:
            r9 = r14
            r14 = r11
            r11 = r9
            r9 = r13
            r13 = r12
            r12 = r9
        L1dd:
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r14 = r14.booleanValue()
            r9 = r13
            r13 = r12
            r12 = r9
            goto L1e9
        L1e7:
            r11 = r14
            r14 = r3
        L1e9:
            if (r14 != 0) goto L1ee
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            return r10
        L1ee:
            if (r11 != 0) goto L1f9
            if (r10 == 0) goto L1f3
            goto L1f4
        L1f3:
            r3 = r6
        L1f4:
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r3)
            return r10
        L1f9:
            if (r10 != 0) goto L211
            com.apple.android.music.utils.i r11 = com.apple.android.music.utils.C4153i.f51285a
            if (r13 == 0) goto L20b
            java.lang.String r13 = "context"
            kotlin.jvm.internal.l.g(r12, r13)
            r11.getClass()
            E(r12, r3)
            goto L211
        L20b:
            r11.getClass()
            E(r12, r6)
        L211:
            if (r10 == 0) goto L214
            goto L215
        L214:
            r3 = r6
        L215:
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r3)
            return r10
    }

    public static final void d(java.io.File r3) {
            boolean r0 = r3.exists()
            if (r0 == 0) goto L2e
            boolean r0 = r3.isDirectory()
            if (r0 == 0) goto L2e
            java.io.File[] r0 = r3.listFiles()
            kotlin.jvm.internal.b r0 = D1.c.s(r0)
        L14:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2e
            java.lang.Object r1 = r0.next()
            java.io.File r1 = (java.io.File) r1
            boolean r2 = r1.isDirectory()
            if (r2 == 0) goto L2a
            d(r1)
            goto L14
        L2a:
            r3.delete()
            goto L14
        L2e:
            return
    }

    public static final boolean e() {
            lb.b r0 = D1.v.e()
            java.lang.String r0 = r0.k()
            r1 = 1
            if (r0 != 0) goto Lc
            goto L57
        Lc:
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID r2 = com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.STOREFRONTID_TURKEY
            java.lang.String r2 = r2.getStoreFrontId()
            r3 = 0
            boolean r2 = Gj.w.E(r0, r2, r3)
            if (r2 != 0) goto L28
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface$StoreFrontID r2 = com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface.StoreFrontID.STOREFRONTID_GREECE
            java.lang.String r2 = r2.getStoreFrontId()
            boolean r0 = Gj.w.E(r0, r2, r3)
            if (r0 == 0) goto L26
            goto L28
        L26:
            r0 = r3
            goto L29
        L28:
            r0 = r1
        L29:
            java.util.Locale r2 = java.util.Locale.getDefault()
            if (r2 == 0) goto L50
            java.util.Locale r2 = java.util.Locale.getDefault()
            java.lang.String r2 = r2.getLanguage()
            if (r2 == 0) goto L50
            java.util.Locale r2 = java.util.Locale.getDefault()
            java.lang.String r2 = r2.getLanguage()
            java.lang.String r4 = "getLanguage(...)"
            kotlin.jvm.internal.l.f(r2, r4)
            java.lang.String r4 = "en"
            boolean r2 = Gj.w.E(r2, r4, r3)
            if (r2 == 0) goto L50
            r2 = r1
            goto L51
        L50:
            r2 = r3
        L51:
            if (r0 == 0) goto L57
            if (r2 == 0) goto L56
            goto L57
        L56:
            return r3
        L57:
            return r1
    }

    public static final java.lang.String f(java.lang.String r9) {
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r9, r0)
            java.util.regex.Pattern r0 = com.apple.android.music.utils.C4153i.f51288d
            java.util.regex.Matcher r0 = r0.matcher(r9)
            java.lang.String r1 = ""
            java.lang.String r0 = r0.replaceAll(r1)
            java.util.regex.Pattern r2 = com.apple.android.music.utils.C4153i.f51289e
            java.util.regex.Matcher r0 = r2.matcher(r0)
            java.lang.String r2 = " "
            java.lang.String r0 = r0.replaceAll(r2)
            kotlin.jvm.internal.l.d(r0)
            int r2 = r0.length()
            r3 = 1
            int r2 = r2 - r3
            r4 = 0
            r5 = r4
            r6 = r5
        L29:
            r7 = 32
            if (r5 > r2) goto L4e
            if (r6 != 0) goto L31
            r8 = r5
            goto L32
        L31:
            r8 = r2
        L32:
            char r8 = r0.charAt(r8)
            int r8 = kotlin.jvm.internal.l.h(r8, r7)
            if (r8 > 0) goto L3e
            r8 = r3
            goto L3f
        L3e:
            r8 = r4
        L3f:
            if (r6 != 0) goto L48
            if (r8 != 0) goto L45
            r6 = r3
            goto L29
        L45:
            int r5 = r5 + 1
            goto L29
        L48:
            if (r8 != 0) goto L4b
            goto L4e
        L4b:
            int r2 = r2 + (-1)
            goto L29
        L4e:
            int r2 = r2 + r3
            java.lang.CharSequence r0 = r0.subSequence(r5, r2)
            java.lang.String r0 = r0.toString()
            java.util.regex.Pattern r2 = com.apple.android.music.utils.C4153i.f51290f
            java.util.regex.Matcher r0 = r2.matcher(r0)
            java.lang.String r0 = r0.replaceAll(r1)
            kotlin.jvm.internal.l.d(r0)
            int r1 = r0.length()
            int r1 = r1 - r3
            r2 = r4
            r5 = r2
        L6b:
            if (r2 > r1) goto L8e
            if (r5 != 0) goto L71
            r6 = r2
            goto L72
        L71:
            r6 = r1
        L72:
            char r6 = r0.charAt(r6)
            int r6 = kotlin.jvm.internal.l.h(r6, r7)
            if (r6 > 0) goto L7e
            r6 = r3
            goto L7f
        L7e:
            r6 = r4
        L7f:
            if (r5 != 0) goto L88
            if (r6 != 0) goto L85
            r5 = r3
            goto L6b
        L85:
            int r2 = r2 + 1
            goto L6b
        L88:
            if (r6 != 0) goto L8b
            goto L8e
        L8b:
            int r1 = r1 + (-1)
            goto L6b
        L8e:
            int r1 = r1 + r3
            java.lang.CharSequence r0 = r0.subSequence(r2, r1)
            java.lang.String r0 = r0.toString()
            java.util.regex.Pattern r1 = com.apple.android.music.utils.C4153i.f51291g
            java.util.regex.Matcher r0 = r1.matcher(r0)
            java.lang.String r1 = "$1$2"
            java.lang.String r0 = r0.replaceAll(r1)
            int r1 = r0.length()
            java.lang.String r2 = "substring(...)"
            r5 = 2
            if (r1 <= r5) goto Lb3
            java.lang.String r0 = r0.substring(r4, r5)
            kotlin.jvm.internal.l.f(r0, r2)
        Lb3:
            int r1 = r9.length()
            int r1 = r1 - r3
            r5 = r4
            r6 = r5
        Lba:
            if (r5 > r1) goto Ldd
            if (r6 != 0) goto Lc0
            r8 = r5
            goto Lc1
        Lc0:
            r8 = r1
        Lc1:
            char r8 = r9.charAt(r8)
            int r8 = kotlin.jvm.internal.l.h(r8, r7)
            if (r8 > 0) goto Lcd
            r8 = r3
            goto Lce
        Lcd:
            r8 = r4
        Lce:
            if (r6 != 0) goto Ld7
            if (r8 != 0) goto Ld4
            r6 = r3
            goto Lba
        Ld4:
            int r5 = r5 + 1
            goto Lba
        Ld7:
            if (r8 != 0) goto Lda
            goto Ldd
        Lda:
            int r1 = r1 + (-1)
            goto Lba
        Ldd:
            int r1 = r1 + r3
            java.lang.CharSequence r9 = r9.subSequence(r5, r1)
            java.lang.String r9 = r9.toString()
            int r1 = r9.length()
            if (r1 != 0) goto Lee
            r9 = r4
            goto L131
        Lee:
            Gj.n r1 = new Gj.n
            java.lang.String r5 = "\\s+"
            r1.<init>(r5)
            java.util.List r9 = r1.h(r4, r9)
            boolean r1 = r9.isEmpty()
            if (r1 != 0) goto L126
            int r1 = r9.size()
            java.util.ListIterator r1 = r9.listIterator(r1)
        L107:
            boolean r5 = r1.hasPrevious()
            if (r5 == 0) goto L126
            java.lang.Object r5 = r1.previous()
            java.lang.String r5 = (java.lang.String) r5
            int r5 = r5.length()
            if (r5 != 0) goto L11a
            goto L107
        L11a:
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            int r1 = r1.nextIndex()
            int r1 = r1 + r3
            java.util.List r9 = p042bi.v.G0(r9, r1)
            goto L128
        L126:
            bi.x r9 = p042bi.x.f36258a
        L128:
            java.util.Collection r9 = (java.util.Collection) r9
            java.lang.String[] r1 = new java.lang.String[r4]
            java.lang.Object[] r9 = r9.toArray(r1)
            int r9 = r9.length
        L131:
            if (r9 != r3) goto L140
            int r9 = r0.length()
            if (r9 <= r3) goto L140
            java.lang.String r0 = r0.substring(r4, r3)
            kotlin.jvm.internal.l.f(r0, r2)
        L140:
            java.util.Locale r9 = java.util.Locale.getDefault()
            java.lang.String r1 = "getDefault(...)"
            kotlin.jvm.internal.l.f(r9, r1)
            java.lang.String r9 = r0.toUpperCase(r9)
            java.lang.String r0 = "toUpperCase(...)"
            kotlin.jvm.internal.l.f(r9, r0)
            return r9
    }

    public static final java.lang.String g() {
            java.lang.String r0 = "yyyy-MM-dd"
            java.time.format.DateTimeFormatter r0 = java.time.format.DateTimeFormatter.ofPattern(r0)
            java.time.LocalDate r1 = java.time.LocalDate.now()
            java.lang.String r2 = "now(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            java.lang.String r0 = r1.format(r0)
            java.lang.String r1 = "format(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            return r0
    }

    public static final java.time.LocalDate h(java.lang.String r1) {
            java.lang.String r0 = "stringDate"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "yyyy-MM-dd"
            java.time.format.DateTimeFormatter r0 = java.time.format.DateTimeFormatter.ofPattern(r0)
            java.time.LocalDate r1 = java.time.LocalDate.parse(r1, r0)
            java.lang.String r0 = "parse(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public static final int i() {
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r0 = r0.d()
            com.apple.android.music.storeapi.model.BagConfig r0 = r0.lastBagConfig()
            java.util.Objects.toString(r0)
            if (r0 == 0) goto L21
            boolean r1 = r0.isExplicitOffCountryFlag()
            if (r1 == 0) goto L19
            r0 = 1
            return r0
        L19:
            boolean r0 = r0.isExplicitAgeVerificationRequired()
            if (r0 == 0) goto L21
            r0 = 2
            return r0
        L21:
            r0 = 0
            return r0
    }

    public static final java.lang.String j() {
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication.a.a()
            com.apple.android.music.storeapi.model.UserProfile r0 = Xa.c.c()
            if (r0 == 0) goto L10
            java.lang.String r0 = r0.getName()
            return r0
        L10:
            java.util.Locale r0 = java.util.Locale.getDefault()
            java.util.Objects.toString(r0)
            java.util.Locale r1 = java.util.Locale.SIMPLIFIED_CHINESE
            boolean r1 = kotlin.jvm.internal.l.c(r0, r1)
            if (r1 != 0) goto L74
            java.util.Locale r1 = java.util.Locale.TRADITIONAL_CHINESE
            boolean r1 = kotlin.jvm.internal.l.c(r0, r1)
            if (r1 != 0) goto L74
            java.util.Locale r1 = java.util.Locale.CHINESE
            boolean r1 = kotlin.jvm.internal.l.c(r0, r1)
            if (r1 == 0) goto L30
            goto L74
        L30:
            java.util.Locale r1 = java.util.Locale.JAPANESE
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            java.lang.String r1 = " "
            if (r0 == 0) goto L57
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.a()
            java.lang.String r0 = r0.userLastName()
            lb.b r2 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r2 = r2.a()
            java.lang.String r2 = r2.userFirstName()
            java.lang.String r0 = J3.C1334e.a(r0, r1, r2)
            return r0
        L57:
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.a()
            java.lang.String r0 = r0.userFirstName()
            lb.b r2 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r2 = r2.a()
            java.lang.String r2 = r2.userLastName()
            java.lang.String r0 = J3.C1334e.a(r0, r1, r2)
            return r0
        L74:
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.a()
            java.lang.String r0 = r0.userLastName()
            lb.b r1 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r1 = r1.a()
            java.lang.String r1 = r1.userFirstName()
            java.lang.String r0 = A.c.d(r0, r1)
            return r0
    }

    public static final java.lang.String k(android.content.Context r10, java.util.Date r11) {
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r10, r0)
            if (r11 != 0) goto L9
            r10 = 0
            return r10
        L9:
            java.util.Date r0 = new java.util.Date
            r0.<init>()
            long r0 = r0.getTime()
            long r2 = r11.getTime()
            long r0 = r0 - r2
            r11 = 1000(0x3e8, float:1.401E-42)
            long r2 = (long) r11
            long r0 = r0 / r2
            double r0 = (double) r0
            r2 = 0
            int r11 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r11 >= 0) goto L23
            r0 = r2
        L23:
            r2 = 4633641066610819072(0x404e000000000000, double:60.0)
            int r11 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            java.lang.String r4 = "getString(...)"
            if (r11 >= 0) goto L33
            r11 = 2132020123(0x7f140b9b, float:1.96786E38)
            java.lang.String r10 = H4.a.b(r11, r10, r4)
            return r10
        L33:
            r5 = 4660134898793709568(0x40ac200000000000, double:3600.0)
            int r11 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            java.lang.String r7 = "getQuantityString(...)"
            r8 = 2
            r9 = 1
            if (r11 >= 0) goto L70
            double r0 = r0 / r2
            int r11 = (int) r0
            if (r11 >= r9) goto L45
            r11 = r9
        L45:
            if (r11 == r9) goto L68
            if (r11 == r8) goto L60
            android.content.res.Resources r10 = r10.getResources()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r11)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            r1 = 2131886146(0x7f120042, float:1.9406863E38)
            java.lang.String r10 = r10.getQuantityString(r1, r11, r0)
            kotlin.jvm.internal.l.f(r10, r7)
            return r10
        L60:
            r11 = 2132020122(0x7f140b9a, float:1.9678598E38)
            java.lang.String r10 = H4.a.b(r11, r10, r4)
            return r10
        L68:
            r11 = 2132020121(0x7f140b99, float:1.9678596E38)
            java.lang.String r10 = H4.a.b(r11, r10, r4)
            return r10
        L70:
            r2 = 4680673776000565248(0x40f5180000000000, double:86400.0)
            int r11 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r11 >= 0) goto La9
            double r0 = r0 / r5
            int r11 = (int) r0
            if (r11 >= r9) goto L7e
            r11 = r9
        L7e:
            if (r11 == r9) goto La1
            if (r11 == r8) goto L99
            android.content.res.Resources r10 = r10.getResources()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r11)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            r1 = 2131886145(0x7f120041, float:1.940686E38)
            java.lang.String r10 = r10.getQuantityString(r1, r11, r0)
            kotlin.jvm.internal.l.f(r10, r7)
            return r10
        L99:
            r11 = 2132020120(0x7f140b98, float:1.9678594E38)
            java.lang.String r10 = H4.a.b(r11, r10, r4)
            return r10
        La1:
            r11 = 2132020119(0x7f140b97, float:1.9678592E38)
            java.lang.String r10 = H4.a.b(r11, r10, r4)
            return r10
        La9:
            r5 = 4693442404533927936(0x4122750000000000, double:604800.0)
            int r11 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r11 >= 0) goto Le2
            double r0 = r0 / r2
            int r11 = (int) r0
            if (r11 >= r9) goto Lb7
            r11 = r9
        Lb7:
            if (r11 == r9) goto Lda
            if (r11 == r8) goto Ld2
            android.content.res.Resources r10 = r10.getResources()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r11)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            r1 = 2131886144(0x7f120040, float:1.9406859E38)
            java.lang.String r10 = r10.getQuantityString(r1, r11, r0)
            kotlin.jvm.internal.l.f(r10, r7)
            return r10
        Ld2:
            r11 = 2132020118(0x7f140b96, float:1.967859E38)
            java.lang.String r10 = H4.a.b(r11, r10, r4)
            return r10
        Lda:
            r11 = 2132020117(0x7f140b95, float:1.9678588E38)
            java.lang.String r10 = H4.a.b(r11, r10, r4)
            return r10
        Le2:
            r2 = 4702894905927139328(0x414409fffbc80000, double:2626559.9670410156)
            int r11 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r11 >= 0) goto L11d
            double r0 = r0 / r5
            int r11 = (int) r0
            r0 = 4
            int r11 = p425ui.j.h(r11, r9, r0)
            if (r11 == r9) goto L115
            if (r11 == r8) goto L10d
            android.content.res.Resources r10 = r10.getResources()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r11)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            r1 = 2131886147(0x7f120043, float:1.9406865E38)
            java.lang.String r10 = r10.getQuantityString(r1, r11, r0)
            kotlin.jvm.internal.l.f(r10, r7)
            return r10
        L10d:
            r11 = 2132020125(0x7f140b9d, float:1.9678604E38)
            java.lang.String r10 = H4.a.b(r11, r10, r4)
            return r10
        L115:
            r11 = 2132020124(0x7f140b9c, float:1.9678602E38)
            java.lang.String r10 = H4.a.b(r11, r10, r4)
            return r10
        L11d:
            java.lang.String r10 = ""
            return r10
    }

    public static final java.lang.String l(java.lang.String r6) {
            java.lang.String r0 = "toEncrypt"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "md5"
            java.security.MessageDigest r0 = java.security.MessageDigest.getInstance(r0)     // Catch: java.lang.Exception -> L5d
            java.nio.charset.Charset r1 = Gj.C1150b.f5517b     // Catch: java.lang.Exception -> L5d
            byte[] r6 = r6.getBytes(r1)     // Catch: java.lang.Exception -> L5d
            java.lang.String r1 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r6, r1)     // Catch: java.lang.Exception -> L5d
            r0.update(r6)     // Catch: java.lang.Exception -> L5d
            byte[] r6 = r0.digest()     // Catch: java.lang.Exception -> L5d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L5d
            r0.<init>()     // Catch: java.lang.Exception -> L5d
            int r1 = r6.length     // Catch: java.lang.Exception -> L5d
            r2 = 0
        L24:
            if (r2 >= r1) goto L41
            java.lang.String r3 = "%02X"
            r4 = r6[r2]     // Catch: java.lang.Exception -> L5d
            java.lang.Byte r4 = java.lang.Byte.valueOf(r4)     // Catch: java.lang.Exception -> L5d
            java.lang.Object[] r4 = new java.lang.Object[]{r4}     // Catch: java.lang.Exception -> L5d
            r5 = 1
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r4, r5)     // Catch: java.lang.Exception -> L5d
            java.lang.String r3 = java.lang.String.format(r3, r4)     // Catch: java.lang.Exception -> L5d
            r0.append(r3)     // Catch: java.lang.Exception -> L5d
            int r2 = r2 + 1
            goto L24
        L41:
            java.lang.String r6 = r0.toString()     // Catch: java.lang.Exception -> L5d
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.l.f(r6, r0)     // Catch: java.lang.Exception -> L5d
            java.util.Locale r0 = java.util.Locale.getDefault()     // Catch: java.lang.Exception -> L5d
            java.lang.String r1 = "getDefault(...)"
            kotlin.jvm.internal.l.f(r0, r1)     // Catch: java.lang.Exception -> L5d
            java.lang.String r6 = r6.toLowerCase(r0)     // Catch: java.lang.Exception -> L5d
            java.lang.String r0 = "toLowerCase(...)"
            kotlin.jvm.internal.l.f(r6, r0)     // Catch: java.lang.Exception -> L5d
            return r6
        L5d:
            java.lang.String r6 = ""
            return r6
    }

    public static final java.lang.String m(java.time.LocalDate r2) {
            java.util.Locale r0 = java.util.Locale.getDefault()
            java.lang.String r1 = "MMMM d"
            java.lang.String r0 = android.text.format.DateFormat.getBestDateTimePattern(r0, r1)
            java.time.format.DateTimeFormatter r0 = java.time.format.DateTimeFormatter.ofPattern(r0)
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.time.format.DecimalStyle r1 = java.time.format.DecimalStyle.of(r1)
            java.time.format.DateTimeFormatter r0 = r0.withDecimalStyle(r1)
            java.lang.String r2 = r2.format(r0)
            java.lang.String r0 = "format(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            return r2
    }

    public static final java.lang.String n(int r1, java.time.format.TextStyle r2) {
            java.lang.String r0 = "textStyle"
            kotlin.jvm.internal.l.g(r2, r0)
            java.time.Month r1 = java.time.Month.of(r1)
            java.util.Locale r0 = java.util.Locale.getDefault()
            java.lang.String r1 = r1.getDisplayName(r2, r0)
            java.lang.String r2 = "getDisplayName(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            return r1
    }

    public static final java.lang.String o(android.content.Context r1, java.time.LocalDateTime r2, boolean r3) {
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r1 = android.text.format.DateFormat.is24HourFormat(r1)
            if (r1 == 0) goto Le
            java.lang.String r1 = "H:mm"
            goto L1b
        Le:
            if (r3 == 0) goto L19
            int r1 = r2.getMinute()
            if (r1 != 0) goto L19
            java.lang.String r1 = "h a"
            goto L1b
        L19:
            java.lang.String r1 = "h:mm a"
        L1b:
            java.util.Locale r3 = java.util.Locale.getDefault()
            java.lang.String r1 = android.text.format.DateFormat.getBestDateTimePattern(r3, r1)
            java.util.Locale r3 = java.util.Locale.getDefault()
            java.time.format.DateTimeFormatter r1 = java.time.format.DateTimeFormatter.ofPattern(r1, r3)
            java.util.Locale r3 = java.util.Locale.getDefault()
            java.time.format.DecimalStyle r3 = java.time.format.DecimalStyle.of(r3)
            java.time.format.DateTimeFormatter r1 = r1.withDecimalStyle(r3)
            java.lang.String r1 = r2.format(r1)
            java.lang.String r2 = "format(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            return r1
    }

    public static final java.lang.String p(int r2) {
            java.util.Locale r0 = java.util.Locale.getDefault()
            java.lang.String r1 = "yyyy"
            java.lang.String r0 = android.text.format.DateFormat.getBestDateTimePattern(r0, r1)
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.time.format.DateTimeFormatter r0 = java.time.format.DateTimeFormatter.ofPattern(r0, r1)
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.time.format.DecimalStyle r1 = java.time.format.DecimalStyle.of(r1)
            java.time.format.DateTimeFormatter r0 = r0.withDecimalStyle(r1)
            r1 = 1
            java.time.LocalDate r2 = java.time.LocalDate.of(r2, r1, r1)
            java.lang.String r2 = r2.format(r0)
            java.lang.String r0 = "format(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            return r2
    }

    public static final java.lang.String q() {
            com.apple.android.music.storeapi.model.BagConfig r0 = H.C1151a.b()
            java.lang.String r1 = " 🅴"
            if (r0 == 0) goto L18
            java.lang.String r0 = r0.getExplicitBadgeTreatment()
            if (r0 == 0) goto L18
            java.lang.String r2 = "korea"
            boolean r0 = r2.equalsIgnoreCase(r0)
            if (r0 == 0) goto L18
            java.lang.String r1 = " ⓳"
        L18:
            ja.L0 r0 = p202ja.L0.f60507a
            ja.E0 r0 = p202ja.L0.a()
            O2.e$a<java.lang.String> r2 = p202ja.L0.f60514h
            r0.h(r2, r1)
            return r1
    }

    public static final boolean r(android.content.Context r2) {
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            android.content.ContentResolver r2 = r2.getContentResolver()
            java.lang.String r0 = "animator_duration_scale"
            r1 = 1065353216(0x3f800000, float:1.0)
            float r2 = android.provider.Settings.Global.getFloat(r2, r0, r1)
            r0 = 0
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            r0 = 1
            if (r2 != 0) goto L19
            r2 = r0
            goto L1a
        L19:
            r2 = 0
        L1a:
            r2 = r2 ^ r0
            return r2
    }

    public static final com.apple.android.music.utils.EnumC4182x s() {
            ja.a1 r0 = p202ja.a1.f60659a
            r0.getClass()
            ja.E0 r0 = p202ja.a1.j()
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r2 = p202ja.a1.f60668j
            java.lang.Object r0 = r0.d(r2, r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            com.apple.android.music.utils.i r1 = com.apple.android.music.utils.C4153i.f51285a
            if (r0 == 0) goto L24
            boolean r0 = A.b.g()
            if (r0 != 0) goto L24
            com.apple.android.music.utils.x r0 = com.apple.android.music.utils.EnumC4182x.HAS_CIP_LINKED_INDICATOR
            goto L3a
        L24:
            java.lang.String r0 = r1.c()
            if (r0 != 0) goto L2d
            com.apple.android.music.utils.x r0 = com.apple.android.music.utils.EnumC4182x.NOT_CIP_ELIGIBLE
            goto L3a
        L2d:
            java.lang.String r2 = "cip_code_engagementCheckInProgress"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L38
            com.apple.android.music.utils.x r0 = com.apple.android.music.utils.EnumC4182x.CIP_CHECK_IN_PROGRESS
            goto L3a
        L38:
            com.apple.android.music.utils.x r0 = com.apple.android.music.utils.EnumC4182x.CIP_ELIGIBLE
        L3a:
            r1.c()
            java.util.Objects.toString(r0)
            return r0
    }

    public static final boolean t() {
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication.a.a()
            boolean r0 = Xa.c.e()
            return r0
    }

    public static final boolean u() {
            com.apple.android.music.storeapi.model.BagConfig r0 = H.C1151a.b()
            if (r0 == 0) goto Lb
            android.net.Uri r0 = r0.getRedeemOfferUrl()
            goto Lc
        Lb:
            r0 = 0
        Lc:
            java.lang.String r1 = java.lang.String.valueOf(r0)
            int r1 = r1.length()
            if (r1 <= 0) goto L18
            r1 = 1
            goto L19
        L18:
            r1 = 0
        L19:
            java.util.Objects.toString(r0)
            return r1
    }

    public static final boolean v(android.content.Context r2) {
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = w(r2)
            w(r2)
            com.apple.android.music.storeapi.model.BagConfig r2 = H.C1151a.b()
            r1 = 0
            if (r2 == 0) goto L18
            boolean r2 = r2.isPanamaEnabledServerSide()
            goto L19
        L18:
            r2 = r1
        L19:
            if (r0 == 0) goto L1c
            return r2
        L1c:
            return r1
    }

    public static final boolean w(android.content.Context r2) {
            je.e r0 = p206je.C5158e.f61153d
            java.lang.String r1 = "getInstance(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            kotlin.jvm.internal.l.d(r2)
            int r1 = p206je.C5159f.f61154a
            int r2 = r0.b(r2, r1)
            if (r2 == 0) goto L14
            r2 = 0
            return r2
        L14:
            r2 = 1
            return r2
    }

    public static final boolean x(android.content.Context r1) {
            android.content.res.Resources r1 = r1.getResources()
            android.content.res.Configuration r1 = r1.getConfiguration()
            int r1 = r1.uiMode
            r1 = r1 & 48
            r0 = 32
            if (r1 != r0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    public static final boolean y(android.content.Context r5) {
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r5, r0)
            ja.b r5 = p202ja.C5105b.f60694a
            r5.getClass()
            ja.E0 r0 = p202ja.C5105b.a()
            r1 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            O2.e$a<java.lang.Integer> r3 = p202ja.C5105b.f60699f
            java.lang.Object r0 = r0.d(r3, r2)
            java.lang.Number r0 = (java.lang.Number) r0
            r0.intValue()
            r5.getClass()
            ja.E0 r0 = p202ja.C5105b.a()
            r2 = -1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            O2.e$a<java.lang.Integer> r4 = p202ja.C5105b.f60695b
            java.lang.Object r0 = r0.d(r4, r3)
            r3 = r0
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r4 = 0
            if (r3 < 0) goto L3b
            goto L3c
        L3b:
            r0 = r4
        L3c:
            java.lang.Integer r0 = (java.lang.Integer) r0
            r5.getClass()
            ja.E0 r5 = p202ja.C5105b.a()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            O2.e$a<java.lang.Integer> r3 = p202ja.C5105b.f60696c
            java.lang.Object r5 = r5.d(r3, r2)
            r2 = r5
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            if (r2 < 0) goto L59
            r4 = r5
        L59:
            java.lang.Integer r4 = (java.lang.Integer) r4
            java.lang.String r5 = "<this>"
            com.apple.android.music.utils.i r2 = com.apple.android.music.utils.C4153i.f51285a
            kotlin.jvm.internal.l.g(r2, r5)
            r5 = 13
            if (r4 == 0) goto L6e
            int r2 = r4.intValue()
            if (r2 >= r5) goto L6e
            r5 = 1
            return r5
        L6e:
            if (r0 == 0) goto L77
            int r0 = r0.intValue()
            if (r0 < r5) goto L77
            return r1
        L77:
            boolean r5 = p202ja.a1.f()
            return r5
    }

    public static final boolean z() {
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            long r0 = r0.getAgeVerificationExpirationDate()
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 <= 0) goto L1b
            long r2 = java.lang.System.currentTimeMillis()
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 >= 0) goto L1b
            java.lang.System.currentTimeMillis()
            r0 = 1
            return r0
        L1b:
            r0 = 0
            return r0
    }

    public final java.lang.String c() {
            r3 = this;
            ai.t r0 = com.apple.android.music.utils.C4153i.f51293i
            java.lang.Object r0 = r0.getValue()
            Nj.r0 r0 = (Nj.InterfaceC1721r0) r0
            com.apple.android.music.utils.i$a<java.lang.String> r0 = com.apple.android.music.utils.C4153i.f51292h
            if (r0 == 0) goto Lf
            java.lang.String r3 = r0.f51294a
            return r3
        Lf:
            monitor-enter(r3)
            com.apple.android.music.utils.i$a<java.lang.String> r0 = com.apple.android.music.utils.C4153i.f51292h     // Catch: java.lang.Throwable -> L3b
            if (r0 == 0) goto L18
            java.lang.String r0 = r0.f51294a     // Catch: java.lang.Throwable -> L3b
            monitor-exit(r3)
            return r0
        L18:
            ja.a1 r0 = p202ja.a1.f60659a     // Catch: java.lang.Throwable -> L3b
            r0.getClass()     // Catch: java.lang.Throwable -> L3b
            ja.E0 r0 = p202ja.a1.j()     // Catch: java.lang.Throwable -> L3b
            O2.e$a<java.lang.String> r1 = p202ja.a1.f60667i     // Catch: java.lang.Throwable -> L3b
            java.lang.String r2 = ""
            java.lang.Object r0 = r0.d(r1, r2)     // Catch: java.lang.Throwable -> L3b
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L3b
            int r1 = r0.length()     // Catch: java.lang.Throwable -> L3b
            if (r1 != 0) goto L32
            r0 = 0
        L32:
            com.apple.android.music.utils.i$a r1 = new com.apple.android.music.utils.i$a     // Catch: java.lang.Throwable -> L3b
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L3b
            com.apple.android.music.utils.C4153i.f51292h = r1     // Catch: java.lang.Throwable -> L3b
            monitor-exit(r3)
            return r0
        L3b:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
    }
}
