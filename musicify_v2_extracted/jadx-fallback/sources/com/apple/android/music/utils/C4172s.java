package com.apple.android.music.utils;

/* JADX INFO: renamed from: com.apple.android.music.utils.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4172s implements p398t8.c, androidx.lifecycle.A {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.apple.android.music.utils.C4172s.b f51405c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Uj.C2505d f51406d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile com.apple.android.music.utils.C4172s f51407e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile java.util.List<com.apple.android.music.model.BasePlaybackItem> f51408f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Hh.i f51409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.apple.android.music.utils.C4172s.c f51410b;

    /* JADX INFO: renamed from: com.apple.android.music.utils.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<com.apple.android.music.utils.C4172s.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.utils.C4172s.a[] $VALUES = null;
        public static final com.apple.android.music.utils.C4172s.a DEBUG_SETTINGS = null;
        public static final com.apple.android.music.utils.C4172s.a DOWNLOAD_COMPLETE_ALL = null;
        public static final com.apple.android.music.utils.C4172s.a INVALID_STATE = null;
        public static final com.apple.android.music.utils.C4172s.a ON_APP_UPGRADE = null;
        public static final com.apple.android.music.utils.C4172s.a ON_CREATE_APP = null;
        public static final com.apple.android.music.utils.C4172s.a PLAYLIST = null;

        static {
                com.apple.android.music.utils.s$a r0 = new com.apple.android.music.utils.s$a
                java.lang.String r1 = "ON_CREATE_APP"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.utils.C4172s.a.ON_CREATE_APP = r0
                com.apple.android.music.utils.s$a r1 = new com.apple.android.music.utils.s$a
                java.lang.String r2 = "DOWNLOAD_COMPLETE_ALL"
                r3 = 1
                r1.<init>(r2, r3)
                com.apple.android.music.utils.C4172s.a.DOWNLOAD_COMPLETE_ALL = r1
                com.apple.android.music.utils.s$a r2 = new com.apple.android.music.utils.s$a
                java.lang.String r3 = "DEBUG_SETTINGS"
                r4 = 2
                r2.<init>(r3, r4)
                com.apple.android.music.utils.C4172s.a.DEBUG_SETTINGS = r2
                com.apple.android.music.utils.s$a r3 = new com.apple.android.music.utils.s$a
                java.lang.String r4 = "INVALID_STATE"
                r5 = 3
                r3.<init>(r4, r5)
                com.apple.android.music.utils.C4172s.a.INVALID_STATE = r3
                com.apple.android.music.utils.s$a r4 = new com.apple.android.music.utils.s$a
                java.lang.String r5 = "PLAYLIST"
                r6 = 4
                r4.<init>(r5, r6)
                com.apple.android.music.utils.C4172s.a.PLAYLIST = r4
                com.apple.android.music.utils.s$a r5 = new com.apple.android.music.utils.s$a
                java.lang.String r6 = "ON_APP_UPGRADE"
                r7 = 5
                r5.<init>(r6, r7)
                com.apple.android.music.utils.C4172s.a.ON_APP_UPGRADE = r5
                com.apple.android.music.utils.s$a[] r0 = new com.apple.android.music.utils.C4172s.a[]{r0, r1, r2, r3, r4, r5}
                com.apple.android.music.utils.C4172s.a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.utils.C4172s.a.$ENTRIES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static com.apple.android.music.utils.C4172s.a valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.utils.s$a> r0 = com.apple.android.music.utils.C4172s.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.utils.s$a r1 = (com.apple.android.music.utils.C4172s.a) r1
                return r1
        }

        public static com.apple.android.music.utils.C4172s.a[] values() {
                com.apple.android.music.utils.s$a[] r0 = com.apple.android.music.utils.C4172s.a.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.utils.s$a[] r0 = (com.apple.android.music.utils.C4172s.a[]) r0
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.s$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public final com.apple.android.music.utils.C4172s a() {
                r2 = this;
                com.apple.android.music.utils.s r0 = com.apple.android.music.utils.C4172s.f51407e
                if (r0 != 0) goto L1b
                monitor-enter(r2)
                com.apple.android.music.utils.s r0 = com.apple.android.music.utils.C4172s.f51407e     // Catch: java.lang.Throwable -> L15
                if (r0 != 0) goto L17
                com.apple.android.music.utils.s r0 = new com.apple.android.music.utils.s     // Catch: java.lang.Throwable -> L15
                r0.<init>()     // Catch: java.lang.Throwable -> L15
                com.apple.android.music.utils.s$c r1 = com.apple.android.music.utils.C4172s.c.IDLE     // Catch: java.lang.Throwable -> L15
                r0.f51410b = r1     // Catch: java.lang.Throwable -> L15
                com.apple.android.music.utils.C4172s.f51407e = r0     // Catch: java.lang.Throwable -> L15
                goto L17
            L15:
                r0 = move-exception
                goto L19
            L17:
                monitor-exit(r2)
                return r0
            L19:
                monitor-exit(r2)
                throw r0
            L1b:
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.s$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum c extends java.lang.Enum<com.apple.android.music.utils.C4172s.c> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.utils.C4172s.c[] $VALUES = null;
        public static final com.apple.android.music.utils.C4172s.c FINISHED = null;
        public static final com.apple.android.music.utils.C4172s.c IDLE = null;
        public static final com.apple.android.music.utils.C4172s.c PENDING_TO_FIX = null;
        public static final com.apple.android.music.utils.C4172s.c WAITING_TO_DOWNLOAD = null;

        static {
                com.apple.android.music.utils.s$c r0 = new com.apple.android.music.utils.s$c
                java.lang.String r1 = "IDLE"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.utils.C4172s.c.IDLE = r0
                com.apple.android.music.utils.s$c r1 = new com.apple.android.music.utils.s$c
                java.lang.String r2 = "PENDING_TO_FIX"
                r3 = 1
                r1.<init>(r2, r3)
                com.apple.android.music.utils.C4172s.c.PENDING_TO_FIX = r1
                com.apple.android.music.utils.s$c r2 = new com.apple.android.music.utils.s$c
                java.lang.String r3 = "WAITING_TO_DOWNLOAD"
                r4 = 2
                r2.<init>(r3, r4)
                com.apple.android.music.utils.C4172s.c.WAITING_TO_DOWNLOAD = r2
                com.apple.android.music.utils.s$c r3 = new com.apple.android.music.utils.s$c
                java.lang.String r4 = "FINISHED"
                r5 = 3
                r3.<init>(r4, r5)
                com.apple.android.music.utils.C4172s.c.FINISHED = r3
                com.apple.android.music.utils.s$c[] r0 = new com.apple.android.music.utils.C4172s.c[]{r0, r1, r2, r3}
                com.apple.android.music.utils.C4172s.c.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.utils.C4172s.c.$ENTRIES = r0
                return
        }

        public c() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static com.apple.android.music.utils.C4172s.c valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.utils.s$c> r0 = com.apple.android.music.utils.C4172s.c.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.utils.s$c r1 = (com.apple.android.music.utils.C4172s.c) r1
                return r1
        }

        public static com.apple.android.music.utils.C4172s.c[] values() {
                com.apple.android.music.utils.s$c[] r0 = com.apple.android.music.utils.C4172s.c.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.utils.s$c[] r0 = (com.apple.android.music.utils.C4172s.c[]) r0
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.s$d */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f51411a = null;

        static {
                t8.d[] r0 = p398t8.d.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                t8.d r1 = p398t8.d.SERVICE_CANCEL_ALL     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                t8.d r1 = p398t8.d.SERVICE_COMPLETE_ALL     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.utils.C4172s.d.f51411a = r0
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.s$e */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.utils.AuditLibraryTool$performAuditInternal$1", f = "AuditLibraryTool.kt", l = {137, 139, 177}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.medialibrary.results.l f51412a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public I8.c f51413b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f51414c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f51415d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f51416e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.utils.C4172s.a f51417f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ long f51418g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.utils.C4172s f51419h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ boolean f51420j;

        /* JADX INFO: renamed from: com.apple.android.music.utils.s$e$a */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.utils.AuditLibraryTool$performAuditInternal$1$1", f = "AuditLibraryTool.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.utils.C4172s f51421a;

            public a(com.apple.android.music.utils.C4172s r1, kotlin.coroutines.Continuation<? super com.apple.android.music.utils.C4172s.e.a> r2) {
                    r0 = this;
                    r0.f51421a = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    com.apple.android.music.utils.s$e$a r1 = new com.apple.android.music.utils.s$e$a
                    com.apple.android.music.utils.s r0 = r0.f51421a
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.utils.s$e$a r0 = (com.apple.android.music.utils.C4172s.e.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r2)
                    androidx.lifecycle.N r2 = androidx.lifecycle.N.f31455h
                    androidx.lifecycle.N r2 = androidx.lifecycle.N.f31455h
                    androidx.lifecycle.D r2 = r2.f31461f
                    com.apple.android.music.utils.s r1 = r1.f51421a
                    r2.a(r1)
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        public e(com.apple.android.music.utils.C4172s.a r1, long r2, com.apple.android.music.utils.C4172s r4, boolean r5, kotlin.coroutines.Continuation<? super com.apple.android.music.utils.C4172s.e> r6) {
                r0 = this;
                r0.f51417f = r1
                r0.f51418g = r2
                r0.f51419h = r4
                r0.f51420j = r5
                r1 = 2
                r0.<init>(r1, r6)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
                r7 = this;
                com.apple.android.music.utils.s$e r0 = new com.apple.android.music.utils.s$e
                com.apple.android.music.utils.s r4 = r7.f51419h
                boolean r5 = r7.f51420j
                com.apple.android.music.utils.s$a r1 = r7.f51417f
                long r2 = r7.f51418g
                r6 = r9
                r0.<init>(r1, r2, r4, r5, r6)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.utils.s$e r0 = (com.apple.android.music.utils.C4172s.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                r11 = this;
                java.lang.String r0 = "Cannot repair the downloads, pending execution enabled isAppConnectedToWifi "
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r11.f51416e
                r3 = 3
                r4 = 2
                r5 = 1
                r6 = 0
                if (r2 == 0) goto L35
                if (r2 == r5) goto L31
                if (r2 == r4) goto L2d
                if (r2 != r3) goto L25
                boolean r1 = r11.f51415d
                boolean r2 = r11.f51414c
                I8.c r3 = r11.f51413b
                com.apple.android.medialibrary.results.l r6 = r11.f51412a
                p020ai.r.b(r12)     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L22
                goto L11d
            L1f:
                r11 = move-exception
                goto L19a
            L22:
                r11 = move-exception
                goto L18d
            L25:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L2d:
                p020ai.r.b(r12)     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L22
                goto L63
            L31:
                p020ai.r.b(r12)     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L22
                goto L54
            L35:
                p020ai.r.b(r12)
                com.apple.android.music.utils.s$a r12 = r11.f51417f     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L22
                com.apple.android.music.utils.s$a r2 = com.apple.android.music.utils.C4172s.a.PLAYLIST     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L22
                if (r12 != r2) goto L57
                long r7 = r11.f51418g     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L22
                r9 = -1
                int r12 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
                if (r12 == 0) goto L57
                com.apple.android.music.utils.s$b r12 = com.apple.android.music.utils.C4172s.f51405c     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L22
                com.apple.android.music.utils.s r12 = r11.f51419h     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L22
                r11.f51416e = r5     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L22
                java.io.Serializable r12 = com.apple.android.music.utils.C4172s.b(r12, r7, r11)     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L22
                if (r12 != r1) goto L54
                goto L118
            L54:
                com.apple.android.medialibrary.results.l r12 = (com.apple.android.medialibrary.results.l) r12     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L22
                goto L65
            L57:
                com.apple.android.music.utils.s r12 = r11.f51419h     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L22
                r11.f51416e = r4     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L22
                java.io.Serializable r12 = com.apple.android.music.utils.C4172s.a(r12, r11)     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L22
                if (r12 != r1) goto L63
                goto L118
            L63:
                com.apple.android.medialibrary.results.l r12 = (com.apple.android.medialibrary.results.l) r12     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L22
            L65:
                if (r12 != 0) goto L74
                com.apple.android.music.utils.s$b r11 = com.apple.android.music.utils.C4172s.f51405c     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                kotlin.Unit r11 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                return r11
            L6c:
                r11 = move-exception
                r6 = r12
                goto L19a
            L70:
                r11 = move-exception
                r6 = r12
                goto L18d
            L74:
                com.apple.android.music.utils.s$b r2 = com.apple.android.music.utils.C4172s.f51405c     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                java.util.List<com.apple.android.music.model.BasePlaybackItem> r2 = com.apple.android.music.utils.C4172s.f51408f     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                r2.clear()     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                int r2 = r12.getItemCount()     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                java.lang.String r4 = "s"
                if (r2 <= 0) goto L168
                I8.c r2 = I8.b.a.a(r12)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                java.util.List<com.apple.android.music.model.BasePlaybackItem> r5 = r2.f7384f     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                java.lang.String r7 = "<set-?>"
                kotlin.jvm.internal.l.g(r5, r7)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                com.apple.android.music.utils.C4172s.f51408f = r5     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                java.util.List<com.apple.android.music.model.BasePlaybackItem> r5 = r2.f7384f     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                java.util.Collection r5 = (java.util.Collection) r5     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                boolean r5 = r5.isEmpty()     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                if (r5 == 0) goto La2
                int r5 = r2.f7382d     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                if (r5 > 0) goto La2
                int r5 = r2.f7383e     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                if (r5 <= 0) goto L171
            La2:
                com.apple.android.music.utils.s r5 = r11.f51419h     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                r5.getClass()     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                gc.d r5 = p144gc.d.d()     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                com.apple.android.music.AppleMusicApplication r7 = com.apple.android.music.AppleMusicApplication.f37873Q     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                android.content.Context r7 = com.apple.android.music.AppleMusicApplication.a.a()     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                r5.getClass()     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                mb.a r5 = p262mb.a.f()     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                mb.b r5 = (p262mb.b) r5     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                boolean r5 = r5.a(r7)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                com.apple.android.music.utils.s r7 = r11.f51419h     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                r7.getClass()     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                androidx.lifecycle.N r7 = androidx.lifecycle.N.f31455h     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                androidx.lifecycle.D r7 = r7.f31461f     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                androidx.lifecycle.u$b r7 = r7.f31431d     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                java.util.Objects.toString(r7)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                androidx.lifecycle.u$b r8 = androidx.lifecycle.AbstractC2922u.b.STARTED     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                boolean r7 = r7.a(r8)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                boolean r8 = r11.f51420j     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                if (r8 == 0) goto L171
                java.util.List<com.apple.android.music.model.BasePlaybackItem> r8 = r2.f7384f     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                java.util.Collection r8 = (java.util.Collection) r8     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                boolean r8 = r8.isEmpty()     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                if (r8 != 0) goto L15e
                if (r5 == 0) goto Lfd
                if (r7 == 0) goto Lfd
                com.apple.android.music.utils.s r0 = r11.f51419h     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                com.apple.android.music.utils.s$a r1 = r11.f51417f     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                java.lang.String r3 = ""
                r0.getClass()     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                com.apple.android.music.utils.C4172s.d(r1, r2, r3)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                com.apple.android.music.utils.s r0 = r11.f51419h     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                com.apple.android.music.utils.s$c r1 = com.apple.android.music.utils.C4172s.c.WAITING_TO_DOWNLOAD     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                r0.f51410b = r1     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                java.util.List<com.apple.android.music.model.BasePlaybackItem> r0 = r2.f7384f     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                com.apple.android.music.utils.C4172s.c(r0)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                goto L171
            Lfd:
                Xj.c r4 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                Oj.e r4 = Uj.q.f22955a     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                com.apple.android.music.utils.s$e$a r8 = new com.apple.android.music.utils.s$e$a     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                com.apple.android.music.utils.s r9 = r11.f51419h     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                r8.<init>(r9, r6)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                r11.f51412a = r12     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                r11.f51413b = r2     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                r11.f51414c = r5     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                r11.f51415d = r7     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                r11.f51416e = r3     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                java.lang.Object r3 = Nj.C1699g.f(r4, r8, r11)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                if (r3 != r1) goto L119
            L118:
                return r1
            L119:
                r6 = r12
                r3 = r2
                r2 = r5
                r1 = r7
            L11d:
                java.util.List<com.apple.android.music.model.BasePlaybackItem> r12 = r3.f7384f     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L22
                int r12 = r12.size()     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L22
                java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L22
                r4.<init>(r0)     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L22
                r4.append(r2)     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L22
                java.lang.String r0 = " isAppInTheForeground "
                r4.append(r0)     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L22
                r4.append(r1)     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L22
                java.lang.String r0 = " ItemsToRepairSize: "
                r4.append(r0)     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L22
                r4.append(r12)     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L22
                java.lang.String r12 = r4.toString()     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L22
                com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L22
                com.apple.android.music.AppleMusicApplication.a.c()     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L22
                com.apple.android.music.utils.s r0 = r11.f51419h     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L22
                com.apple.android.music.utils.s$a r1 = com.apple.android.music.utils.C4172s.a.INVALID_STATE     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L22
                com.apple.android.music.utils.s$b r2 = com.apple.android.music.utils.C4172s.f51405c     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L22
                r0.getClass()     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L22
                com.apple.android.music.utils.C4172s.d(r1, r3, r12)     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L22
                com.apple.android.music.utils.s r11 = r11.f51419h     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L22
                com.apple.android.music.utils.s$c r12 = com.apple.android.music.utils.C4172s.c.PENDING_TO_FIX     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L22
                r11.f51410b = r12     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L22
                kotlin.Unit r11 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L22
                if (r6 == 0) goto L15d
                r6.release()
            L15d:
                return r11
            L15e:
                java.lang.String r0 = "Nothing to repair"
                int r0 = android.util.Log.e(r4, r0)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                Nj.K.c(r0)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                goto L171
            L168:
                java.lang.String r0 = "No downloaded items found in the DB"
                int r0 = android.util.Log.d(r4, r0)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
                Nj.K.c(r0)     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L70
            L171:
                r12.release()
                com.apple.android.music.utils.s$a r11 = r11.f51417f
                com.apple.android.music.utils.s$a r12 = com.apple.android.music.utils.C4172s.a.ON_CREATE_APP
                if (r11 != r12) goto L18a
                ja.Y r11 = p202ja.Y.f60604a
                r11.getClass()
                ja.E0 r11 = p202ja.Y.j()
                java.lang.Boolean r12 = java.lang.Boolean.TRUE
                O2.e$a<java.lang.Boolean> r0 = p202ja.Y.f60620r
                r11.h(r0, r12)
            L18a:
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
            L18d:
                com.apple.android.music.utils.s$b r12 = com.apple.android.music.utils.C4172s.f51405c     // Catch: java.lang.Throwable -> L1f
                r11.getMessage()     // Catch: java.lang.Throwable -> L1f
                kotlin.Unit r11 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1f
                if (r6 == 0) goto L199
                r6.release()
            L199:
                return r11
            L19a:
                if (r6 == 0) goto L19f
                r6.release()
            L19f:
                throw r11
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.s$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f<T, R> implements Dh.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.utils.C4172s f51422a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.utils.C4172s.a f51423b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f51424c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f51425d;

        public f(com.apple.android.music.utils.C4172s r1, com.apple.android.music.utils.C4172s.a r2, long r3, boolean r5) {
                r0 = this;
                r0.<init>()
                r0.f51422a = r1
                r0.f51423b = r2
                r0.f51424c = r3
                r0.f51425d = r5
                return
        }

        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final java.lang.Object mo3apply(java.lang.Object r7) {
                r6 = this;
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                com.apple.android.music.utils.s$b r0 = com.apple.android.music.utils.C4172s.f51405c
                boolean r7 = r7.booleanValue()
                if (r7 == 0) goto L3c
                com.apple.android.medialibrary.library.MediaLibrary r7 = com.apple.android.medialibrary.library.a.d0()
                if (r7 != 0) goto L1c
                com.apple.android.music.utils.s r6 = r6.f51422a
                Hh.i r6 = r6.f51409a
                if (r6 == 0) goto L19
                Eh.b.a(r6)
            L19:
                java.lang.Boolean r6 = java.lang.Boolean.FALSE
                return r6
            L1c:
                com.apple.android.medialibrary.library.a r7 = (com.apple.android.medialibrary.library.a) r7
                zh.l r0 = p502yh.a.a()
                Xh.c r7 = r7.f37786p
                Kh.p r7 = r7.i(r0)
                com.apple.android.music.utils.t r0 = new com.apple.android.music.utils.t
                long r3 = r6.f51424c
                boolean r5 = r6.f51425d
                com.apple.android.music.utils.s r1 = r6.f51422a
                com.apple.android.music.utils.s$a r2 = r6.f51423b
                r0.<init>(r1, r2, r3, r5)
                Fh.a$j r6 = Fh.a.f4432e
                r7.j(r0, r6)
                r6 = 1
                goto L3d
            L3c:
                r6 = 0
            L3d:
                java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
                return r6
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.s$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g<T> implements Dh.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.utils.C4172s.g<T> f51426a = null;

        static {
                com.apple.android.music.utils.s$g r0 = new com.apple.android.music.utils.s$g
                r0.<init>()
                com.apple.android.music.utils.C4172s.g.f51426a = r0
                return
        }

        @Override // Dh.e
        public final void accept(java.lang.Object r1) {
                r0 = this;
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                java.lang.String r0 = "it"
                kotlin.jvm.internal.l.g(r1, r0)
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.s$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h<T> implements Dh.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.utils.C4172s.h<T> f51427a = null;

        static {
                com.apple.android.music.utils.s$h r0 = new com.apple.android.music.utils.s$h
                r0.<init>()
                com.apple.android.music.utils.C4172s.h.f51427a = r0
                return
        }

        @Override // Dh.e
        public final void accept(java.lang.Object r1) {
                r0 = this;
                java.lang.Throwable r1 = (java.lang.Throwable) r1
                java.lang.String r0 = "it"
                kotlin.jvm.internal.l.g(r1, r0)
                return
        }
    }

    static {
            com.apple.android.music.utils.s$b r0 = new com.apple.android.music.utils.s$b
            r0.<init>()
            com.apple.android.music.utils.C4172s.f51405c = r0
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Uj.d r0 = Nj.H.a(r0)
            com.apple.android.music.utils.C4172s.f51406d = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.apple.android.music.utils.C4172s.f51408f = r0
            return
    }

    public static final java.io.Serializable a(com.apple.android.music.utils.C4172s r5, p150gi.c r6) {
            r5.getClass()
            boolean r0 = r6 instanceof com.apple.android.music.utils.C4176u
            if (r0 == 0) goto L16
            r0 = r6
            com.apple.android.music.utils.u r0 = (com.apple.android.music.utils.C4176u) r0
            int r1 = r0.f51439c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f51439c = r1
            goto L1b
        L16:
            com.apple.android.music.utils.u r0 = new com.apple.android.music.utils.u
            r0.<init>(r5, r6)
        L1b:
            java.lang.Object r5 = r0.f51437a
            fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f51439c
            r2 = 1
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2a
            p020ai.r.b(r5)
            goto L70
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            p020ai.r.b(r5)
            com.apple.android.medialibrary.library.MediaLibrary r5 = com.apple.android.medialibrary.library.a.d0()
            if (r5 != 0) goto L3d
            r5 = 0
            return r5
        L3d:
            N6.f$a r1 = new N6.f$a
            r1.<init>()
            N6.g$a r3 = N6.g.a.Downloaded
            r1.f13178c = r3
            r3 = 0
            r1.f13181f = r3
            N6.l$a r3 = N6.l.a.BY_DATE_PLAYED
            N6.l r3 = N6.l.a(r3)
            r1.f13176a = r3
            N6.l$b r4 = N6.l.b.DESCENDING_ORDER
            com.apple.android.medialibrary.javanative.medialibrary.query.params.SVSortDescriptor r3 = r3.f13206a
            int r4 = r4.a()
            r3.setOrderingType(r4)
            N6.f r3 = new N6.f
            r3.<init>(r1)
            com.apple.android.medialibrary.library.a r5 = (com.apple.android.medialibrary.library.a) r5
            zh.m r5 = r5.g(r3)
            r0.f51439c = r2
            java.lang.Object r5 = p515z9.j.b(r5, r0)
            if (r5 != r6) goto L70
            return r6
        L70:
            java.lang.String r6 = "toSuspendable(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            com.apple.android.medialibrary.results.l r5 = (com.apple.android.medialibrary.results.l) r5
            int r6 = r5.getItemCount()
            java.lang.Integer r0 = new java.lang.Integer
            r0.<init>(r6)
            return r5
    }

    public static final java.io.Serializable b(com.apple.android.music.utils.C4172s r5, long r6, p150gi.c r8) {
            r5.getClass()
            boolean r0 = r8 instanceof com.apple.android.music.utils.C4178v
            if (r0 == 0) goto L16
            r0 = r8
            com.apple.android.music.utils.v r0 = (com.apple.android.music.utils.C4178v) r0
            int r1 = r0.f51456c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f51456c = r1
            goto L1b
        L16:
            com.apple.android.music.utils.v r0 = new com.apple.android.music.utils.v
            r0.<init>(r5, r8)
        L1b:
            java.lang.Object r5 = r0.f51454a
            fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f51456c
            r2 = 1
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2a
            p020ai.r.b(r5)
            goto L66
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            p020ai.r.b(r5)
            com.apple.android.medialibrary.library.MediaLibrary r5 = com.apple.android.medialibrary.library.a.d0()
            if (r5 != 0) goto L3d
            r5 = 0
            return r5
        L3d:
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
            M6.d$b r3 = M6.d.b.ID_TYPE_PID
            M6.d r4 = new M6.d
            r4.<init>(r1, r3, r6)
            N6.f$a r6 = new N6.f$a
            r6.<init>()
            r7 = 0
            r6.f13181f = r7
            N6.g$a r7 = N6.g.a.Downloaded
            r6.f13178c = r7
            N6.f r7 = new N6.f
            r7.<init>(r6)
            com.apple.android.medialibrary.library.a r5 = (com.apple.android.medialibrary.library.a) r5
            zh.m r5 = r5.e(r4, r7)
            r0.f51456c = r2
            java.lang.Object r5 = p515z9.j.b(r5, r0)
            if (r5 != r8) goto L66
            return r8
        L66:
            java.lang.String r6 = "toSuspendable(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            com.apple.android.medialibrary.results.l r5 = (com.apple.android.medialibrary.results.l) r5
            int r6 = r5.getItemCount()
            java.lang.Integer r7 = new java.lang.Integer
            r7.<init>(r6)
            return r5
    }

    public static void c(java.util.List r4) {
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L6:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L21
            java.lang.Object r0 = r4.next()
            com.apple.android.music.model.BaseContentItem r0 = (com.apple.android.music.model.BaseContentItem) r0
            r1 = 1
            r0.setNeedsRepair(r1)
            com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r2 = com.apple.android.music.AppleMusicApplication.a.a()
            r3 = 0
            com.apple.android.music.download.controller.a.c(r2, r0, r3, r1, r3)
            goto L6
        L21:
            return
    }

    public static void d(com.apple.android.music.utils.C4172s.a r7, I8.c r8, java.lang.String r9) {
            com.apple.android.music.download.g r0 = p202ja.J.c()
            gc.d r1 = p144gc.d.d()
            com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r2 = com.apple.android.music.AppleMusicApplication.a.a()
            r1.getClass()
            mb.a r1 = p262mb.a.f()
            mb.b r1 = (p262mb.b) r1
            boolean r1 = r1.a(r2)
            androidx.lifecycle.N r2 = androidx.lifecycle.N.f31455h
            androidx.lifecycle.D r2 = r2.f31461f
            androidx.lifecycle.u$b r2 = r2.f31431d
            java.util.Objects.toString(r2)
            androidx.lifecycle.u$b r3 = androidx.lifecycle.AbstractC2922u.b.STARTED
            boolean r2 = r2.a(r3)
            java.lang.String r7 = r7.name()
            int r3 = r8.f7379a
            java.lang.String r0 = r0.name()
            java.lang.String r4 = " Downloads Audit result: source: "
            java.lang.String r5 = " downloadedItemCount: "
            java.lang.String r6 = "  numOfMissingAssets: "
            java.lang.StringBuilder r7 = J3.G.c(r4, r3, r7, r5, r6)
            int r3 = r8.f7380b
            r7.append(r3)
            java.lang.String r3 = "  numOfCorruptedAssets: "
            r7.append(r3)
            int r3 = r8.f7381c
            r7.append(r3)
            java.lang.String r3 = " numOfInvalidDownloadDates: "
            r7.append(r3)
            int r3 = r8.f7382d
            r7.append(r3)
            java.lang.String r3 = " numOfInvalidAssetSize  "
            r7.append(r3)
            int r8 = r8.f7383e
            r7.append(r8)
            java.lang.String r8 = " storageLocation: "
            r7.append(r8)
            r7.append(r0)
            java.lang.String r8 = " isAppConnectedToWifi: "
            r7.append(r8)
            r7.append(r1)
            java.lang.String r8 = "  isAppInTheForeground: "
            r7.append(r8)
            r7.append(r2)
            java.lang.String r8 = " ExtraMessage: "
            r7.append(r8)
            r7.append(r9)
            java.lang.String r7 = r7.toString()
            java.lang.Exception r8 = new java.lang.Exception
            r8.<init>(r7)
            r8.toString()
            com.google.firebase.crashlytics.FirebaseCrashlytics r7 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            if (r7 == 0) goto L9a
            com.google.firebase.crashlytics.FirebaseCrashlytics r7 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            r7.recordException(r8)
        L9a:
            return
    }

    public final void e(com.apple.android.music.utils.C4172s.a r9, long r10, boolean r12) {
            r8 = this;
            java.util.Objects.toString(r9)
            boolean r0 = com.apple.android.music.download.controller.a.l()
            if (r0 == 0) goto La
            return
        La:
            Uj.d r0 = com.apple.android.music.utils.C4172s.f51406d
            boolean r0 = Nj.H.g(r0)
            if (r0 != 0) goto L1c
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Uj.d r0 = Nj.H.a(r0)
            com.apple.android.music.utils.C4172s.f51406d = r0
        L1c:
            Uj.d r0 = com.apple.android.music.utils.C4172s.f51406d
            com.apple.android.music.utils.s$e r1 = new com.apple.android.music.utils.s$e
            r7 = 0
            r5 = r8
            r2 = r9
            r3 = r10
            r6 = r12
            r1.<init>(r2, r3, r5, r6, r7)
            r8 = 3
            r9 = 0
            Nj.C1699g.c(r0, r9, r9, r1, r8)
            return
    }

    public final void f(com.apple.android.music.utils.C4172s.a r8, long r9, boolean r11) {
            r7 = this;
            java.util.Objects.toString(r8)
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto Le
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = r0.f37779h
            goto Lf
        Le:
            r0 = 0
        Lf:
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.INITIALIZED
            if (r0 == r1) goto L31
            Xh.c r0 = com.apple.android.medialibrary.library.a.f37767F
            com.apple.android.music.utils.s$f r1 = new com.apple.android.music.utils.s$f
            r2 = r7
            r3 = r8
            r4 = r9
            r6 = r11
            r1.<init>(r2, r3, r4, r6)
            r0.getClass()
            Kh.o r7 = new Kh.o
            r7.<init>(r0, r1)
            com.apple.android.music.utils.s$g<T> r8 = com.apple.android.music.utils.C4172s.g.f51426a
            com.apple.android.music.utils.s$h<T> r9 = com.apple.android.music.utils.C4172s.h.f51427a
            Hh.i r7 = r7.j(r8, r9)
            r2.f51409a = r7
            return
        L31:
            r2 = r7
            r3 = r8
            r6 = r11
            r7 = -1
            r2.e(r3, r7, r6)
            return
    }

    @Override // p398t8.c
    public final java.lang.String getIdForDownloadProgress() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.lifecycle.A
    public final void i(androidx.lifecycle.C r1, androidx.lifecycle.AbstractC2922u.a r2) {
            r0 = this;
            r2.name()
            androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_RESUME
            if (r2 != r1) goto L40
            java.util.List<com.apple.android.music.model.BasePlaybackItem> r1 = com.apple.android.music.utils.C4172s.f51408f
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L40
            gc.d r1 = p144gc.d.d()
            com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r2 = com.apple.android.music.AppleMusicApplication.a.a()
            r1.getClass()
            mb.a r1 = p262mb.a.f()
            mb.b r1 = (p262mb.b) r1
            boolean r1 = r1.a(r2)
            if (r1 == 0) goto L40
            com.apple.android.music.utils.s$c r1 = r0.f51410b
            com.apple.android.music.utils.s$c r2 = com.apple.android.music.utils.C4172s.c.PENDING_TO_FIX
            if (r1 != r2) goto L40
            com.apple.android.music.utils.s$c r1 = com.apple.android.music.utils.C4172s.c.WAITING_TO_DOWNLOAD
            r0.f51410b = r1
            java.util.List<com.apple.android.music.model.BasePlaybackItem> r1 = com.apple.android.music.utils.C4172s.f51408f
            c(r1)
            androidx.lifecycle.N r1 = androidx.lifecycle.N.f31455h
            androidx.lifecycle.D r1 = r1.f31461f
            r1.d(r0)
        L40:
            return
    }

    @Override // p398t8.c
    public final void onDownloadProgressChanged(float r1) {
            r0 = this;
            return
    }

    @Override // p398t8.c
    public final void onDownloadStateChanged(p398t8.b r3, p398t8.d r4) {
            r2 = this;
            java.util.Objects.toString(r3)
            java.util.Objects.toString(r4)
            if (r3 != 0) goto L5d
            if (r4 != 0) goto Lc
            r3 = -1
            goto L14
        Lc:
            int[] r3 = com.apple.android.music.utils.C4172s.d.f51411a
            int r4 = r4.ordinal()
            r3 = r3[r4]
        L14:
            r4 = 1
            if (r3 == r4) goto L51
            r4 = 2
            if (r3 == r4) goto L1b
            return
        L1b:
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            r3.getName()
            java.util.List<com.apple.android.music.model.BasePlaybackItem> r3 = com.apple.android.music.utils.C4172s.f51408f
            r3.size()
            java.util.List<com.apple.android.music.model.BasePlaybackItem> r3 = com.apple.android.music.utils.C4172s.f51408f
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L49
            Uj.d r3 = com.apple.android.music.utils.C4172s.f51406d
            I.q0 r4 = new I.q0
            r0 = 8
            r4.<init>(r2, r0)
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.music.utils.I r0 = new com.apple.android.music.utils.I
            r1 = 0
            r0.<init>(r4, r1)
            r4 = 3
            Nj.C1699g.a(r3, r1, r1, r0, r4)
        L49:
            com.apple.android.music.download.controller.a.u(r2)
            com.apple.android.music.utils.s$c r3 = com.apple.android.music.utils.C4172s.c.FINISHED
            r2.f51410b = r3
            return
        L51:
            java.util.List<com.apple.android.music.model.BasePlaybackItem> r3 = com.apple.android.music.utils.C4172s.f51408f
            r3.clear()
            com.apple.android.music.download.controller.a.u(r2)
            com.apple.android.music.utils.s$c r3 = com.apple.android.music.utils.C4172s.c.FINISHED
            r2.f51410b = r3
        L5d:
            return
    }

    @Override // p398t8.c
    public final boolean shouldReceiveDownloadProgress() {
            r0 = this;
            r0 = 0
            return r0
    }
}
