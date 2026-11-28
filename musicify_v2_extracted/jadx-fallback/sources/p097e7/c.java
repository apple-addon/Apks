package p097e7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements com.apple.mediaservices.amsfacade.DialogHandler {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f57126a = null;

        static {
                com.apple.mediaservices.amsfacade.AmsApi$AuthType[] r0 = com.apple.mediaservices.amsfacade.AmsApi.AuthType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.mediaservices.amsfacade.AmsApi$AuthType r1 = com.apple.mediaservices.amsfacade.AmsApi.AuthType.Silent     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.mediaservices.amsfacade.AmsApi$AuthType r1 = com.apple.mediaservices.amsfacade.AmsApi.AuthType.SilentPreferred     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.mediaservices.amsfacade.AmsApi$AuthType r1 = com.apple.mediaservices.amsfacade.AmsApi.AuthType.Interactive     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                e7.c.a.f57126a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Qj.InterfaceC1832g<com.apple.android.music.storeapi.model.Error> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Qj.D f57127a;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Qj.InterfaceC1833h f57128a;

            /* JADX INFO: renamed from: e7.c$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "com.apple.android.music.bootstrapper.amskit.AMSKitInitializer$initModule$5$presentAuthDialog$$inlined$filter$1$2", f = "AMSKitInitializer.kt", l = {50}, m = "emit")
            public static final class C0670a extends p150gi.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ java.lang.Object f57129a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public int f57130b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ e7.c.b.a f57131c;

                public C0670a(e7.c.b.a r1, kotlin.coroutines.Continuation r2) {
                        r0 = this;
                        r0.f57131c = r1
                        r0.<init>(r2)
                        return
                }

                @Override // p150gi.a
                public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                        r1 = this;
                        r1.f57129a = r2
                        int r2 = r1.f57130b
                        r0 = -2147483648(0xffffffff80000000, float:-0.0)
                        r2 = r2 | r0
                        r1.f57130b = r2
                        e7.c$b$a r2 = r1.f57131c
                        r0 = 0
                        java.lang.Object r1 = r2.emit(r0, r1)
                        return r1
                }
            }

            public a(Qj.InterfaceC1833h r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f57128a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    r4 = this;
                    boolean r0 = r6 instanceof e7.c.b.a.C0670a
                    if (r0 == 0) goto L13
                    r0 = r6
                    e7.c$b$a$a r0 = (e7.c.b.a.C0670a) r0
                    int r1 = r0.f57130b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f57130b = r1
                    goto L18
                L13:
                    e7.c$b$a$a r0 = new e7.c$b$a$a
                    r0.<init>(r4, r6)
                L18:
                    java.lang.Object r6 = r0.f57129a
                    fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                    int r2 = r0.f57130b
                    r3 = 1
                    if (r2 == 0) goto L2f
                    if (r2 != r3) goto L27
                    p020ai.r.b(r6)
                    goto L42
                L27:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L2f:
                    p020ai.r.b(r6)
                    r6 = r5
                    com.apple.android.music.storeapi.model.Error r6 = (com.apple.android.music.storeapi.model.Error) r6
                    if (r6 == 0) goto L42
                    r0.f57130b = r3
                    Qj.h r4 = r4.f57128a
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L42
                    return r1
                L42:
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                    return r4
            }
        }

        public b(Qj.D r1) {
                r0 = this;
                r0.<init>()
                r0.f57127a = r1
                return
        }

        @Override // Qj.InterfaceC1832g
        public final java.lang.Object collect(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.Error> r2, kotlin.coroutines.Continuation r3) {
                r1 = this;
                e7.c$b$a r0 = new e7.c$b$a
                r0.<init>(r2)
                Qj.D r1 = r1.f57127a
                java.lang.Object r1 = r1.collect(r0, r3)
                fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
                if (r1 != r2) goto L10
                return r1
            L10:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: renamed from: e7.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0671c implements Qj.InterfaceC1832g<java.lang.Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ e7.c.b f57132a;

        /* JADX INFO: renamed from: e7.c$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Qj.InterfaceC1833h f57133a;

            /* JADX INFO: renamed from: e7.c$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "com.apple.android.music.bootstrapper.amskit.AMSKitInitializer$initModule$5$presentAuthDialog$$inlined$map$1$2", f = "AMSKitInitializer.kt", l = {50}, m = "emit")
            public static final class C0672a extends p150gi.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ java.lang.Object f57134a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public int f57135b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ p097e7.c.C0671c.a f57136c;

                public C0672a(p097e7.c.C0671c.a r1, kotlin.coroutines.Continuation r2) {
                        r0 = this;
                        r0.f57136c = r1
                        r0.<init>(r2)
                        return
                }

                @Override // p150gi.a
                public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                        r1 = this;
                        r1.f57134a = r2
                        int r2 = r1.f57135b
                        r0 = -2147483648(0xffffffff80000000, float:-0.0)
                        r2 = r2 | r0
                        r1.f57135b = r2
                        e7.c$c$a r2 = r1.f57136c
                        r0 = 0
                        java.lang.Object r1 = r2.emit(r0, r1)
                        return r1
                }
            }

            public a(Qj.InterfaceC1833h r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f57133a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    r4 = this;
                    boolean r0 = r6 instanceof p097e7.c.C0671c.a.C0672a
                    if (r0 == 0) goto L13
                    r0 = r6
                    e7.c$c$a$a r0 = (p097e7.c.C0671c.a.C0672a) r0
                    int r1 = r0.f57135b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f57135b = r1
                    goto L18
                L13:
                    e7.c$c$a$a r0 = new e7.c$c$a$a
                    r0.<init>(r4, r6)
                L18:
                    java.lang.Object r6 = r0.f57134a
                    fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                    int r2 = r0.f57135b
                    r3 = 1
                    if (r2 == 0) goto L2f
                    if (r2 != r3) goto L27
                    p020ai.r.b(r6)
                    goto L41
                L27:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L2f:
                    p020ai.r.b(r6)
                    com.apple.android.music.storeapi.model.Error r5 = (com.apple.android.music.storeapi.model.Error) r5
                    java.lang.Boolean r5 = java.lang.Boolean.FALSE
                    r0.f57135b = r3
                    Qj.h r4 = r4.f57133a
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L41
                    return r1
                L41:
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                    return r4
            }
        }

        public C0671c(e7.c.b r1) {
                r0 = this;
                r0.<init>()
                r0.f57132a = r1
                return
        }

        @Override // Qj.InterfaceC1832g
        public final java.lang.Object collect(Qj.InterfaceC1833h<? super java.lang.Boolean> r2, kotlin.coroutines.Continuation r3) {
                r1 = this;
                e7.c$c$a r0 = new e7.c$c$a
                r0.<init>(r2)
                e7.c$b r1 = r1.f57132a
                java.lang.Object r1 = r1.collect(r0, r3)
                fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
                if (r1 != r2) goto L10
                return r1
            L10:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    @Override // com.apple.mediaservices.amsfacade.DialogHandler
    public final java.lang.Object openUrl(java.net.URL r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    @Override // com.apple.mediaservices.amsfacade.DialogHandler
    public final java.lang.Object presentAuthDialog(com.apple.mediaservices.amsfacade.AmsApi.AuthType r4, kotlin.coroutines.Continuation<? super java.lang.Boolean> r5) {
            r3 = this;
            r3 = 2
            r0 = 1
            X6.e r1 = X6.e.f25863a
            r1.getClass()
            Qj.y0 r1 = X6.e.f25867e
            r2 = 0
            r1.setValue(r2)
            int[] r1 = e7.c.a.f57126a
            int r4 = r4.ordinal()
            r4 = r1[r4]
            if (r4 == r0) goto L28
            if (r4 == r3) goto L25
            r1 = 3
            if (r4 != r1) goto L1f
            com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type r4 = com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type.Interactive
            goto L2a
        L1f:
            ai.n r3 = new ai.n
            r3.<init>()
            throw r3
        L25:
            com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type r4 = com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type.SilentPreferred
            goto L2a
        L28:
            com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type r4 = com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type.Silent
        L2a:
            Pj.c r1 = com.apple.android.music.utils.W.f51194a
            com.apple.android.music.utils.L r1 = new com.apple.android.music.utils.L
            r1.<init>(r4)
            com.apple.android.music.utils.W.a(r1)
            Qj.y0 r4 = X6.e.f25868f
            Qj.D r4 = com.apple.android.music.library3.Q0.p(r4, r0)
            e7.c$b r1 = new e7.c$b
            r1.<init>(r4)
            e7.c$c r4 = new e7.c$c
            r4.<init>(r1)
            Qj.g[] r3 = new Qj.InterfaceC1832g[r3]
            Qj.k0 r1 = X6.e.f25873k
            r2 = 0
            r3[r2] = r1
            r3[r0] = r4
            int r4 = Qj.O.f16010a
            java.lang.Iterable r3 = p042bi.n.K(r3)
            Rj.l r4 = new Rj.l
            ei.f r0 = p108ei.f.f57341a
            Pj.a r1 = Pj.a.SUSPEND
            r2 = -2
            r4.<init>(r3, r0, r2, r1)
            java.lang.Object r3 = com.apple.android.music.library3.Q0.v(r4, r5)
            return r3
    }
}
