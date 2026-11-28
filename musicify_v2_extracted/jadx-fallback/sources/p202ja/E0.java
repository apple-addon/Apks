package p202ja;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class E0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f60417b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K2.InterfaceC1581i<O2.e> f60418a;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.PreferencesManager$editPreferencesAsync$1", f = "PreferencesManager.kt", l = {159}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60419a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p202ja.E0 f60420b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p150gi.i f60421c;

        public a(p202ja.E0 r1, p308oi.p<? super O2.a, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r2, kotlin.coroutines.Continuation<? super ja.E0.a> r3) {
                r0 = this;
                r0.f60420b = r1
                gi.i r2 = (p150gi.i) r2
                r0.f60421c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                ja.E0$a r2 = new ja.E0$a
                gi.i r0 = r1.f60421c
                ja.E0 r1 = r1.f60420b
                r2.<init>(r1, r0, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                ja.E0$a r0 = (ja.E0.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f60419a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L25
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f60419a = r2
                gi.i r4 = r3.f60421c
                ja.E0 r1 = r3.f60420b
                java.lang.Object r3 = p202ja.E0.a(r1, r4, r3)
                if (r3 != r0) goto L25
                return r0
            L25:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements Qj.InterfaceC1832g<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Qj.C1850z f60422a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ O2.e.a f60423b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f60424c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Qj.InterfaceC1833h f60425a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ O2.e.a f60426b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ java.lang.Object f60427c;

            /* JADX INFO: renamed from: ja.E0$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "com.apple.android.music.preferences.PreferencesManager$getPreference$$inlined$map$1$2", f = "PreferencesManager.kt", l = {50}, m = "emit")
            public static final class C0722a extends p150gi.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ java.lang.Object f60428a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public int f60429b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ ja.E0.b.a f60430c;

                public C0722a(ja.E0.b.a r1, kotlin.coroutines.Continuation r2) {
                        r0 = this;
                        r0.f60430c = r1
                        r0.<init>(r2)
                        return
                }

                @Override // p150gi.a
                public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                        r1 = this;
                        r1.f60428a = r2
                        int r2 = r1.f60429b
                        r0 = -2147483648(0xffffffff80000000, float:-0.0)
                        r2 = r2 | r0
                        r1.f60429b = r2
                        ja.E0$b$a r2 = r1.f60430c
                        r0 = 0
                        java.lang.Object r1 = r2.emit(r0, r1)
                        return r1
                }
            }

            public a(Qj.InterfaceC1833h r1, O2.e.a r2, java.lang.Object r3) {
                    r0 = this;
                    r0.<init>()
                    r0.f60425a = r1
                    r0.f60426b = r2
                    r0.f60427c = r3
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    r4 = this;
                    boolean r0 = r6 instanceof ja.E0.b.a.C0722a
                    if (r0 == 0) goto L13
                    r0 = r6
                    ja.E0$b$a$a r0 = (ja.E0.b.a.C0722a) r0
                    int r1 = r0.f60429b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f60429b = r1
                    goto L18
                L13:
                    ja.E0$b$a$a r0 = new ja.E0$b$a$a
                    r0.<init>(r4, r6)
                L18:
                    java.lang.Object r6 = r0.f60428a
                    fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                    int r2 = r0.f60429b
                    r3 = 1
                    if (r2 == 0) goto L2f
                    if (r2 != r3) goto L27
                    p020ai.r.b(r6)
                    goto L49
                L27:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L2f:
                    p020ai.r.b(r6)
                    O2.e r5 = (O2.e) r5
                    O2.e$a r6 = r4.f60426b
                    java.lang.Object r5 = r5.c(r6)
                    if (r5 != 0) goto L3e
                    java.lang.Object r5 = r4.f60427c
                L3e:
                    r0.f60429b = r3
                    Qj.h r4 = r4.f60425a
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L49
                    return r1
                L49:
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                    return r4
            }
        }

        public b(Qj.C1850z r1, O2.e.a r2, java.lang.Object r3) {
                r0 = this;
                r0.<init>()
                r0.f60422a = r1
                r0.f60423b = r2
                r0.f60424c = r3
                return
        }

        @Override // Qj.InterfaceC1832g
        public final java.lang.Object collect(Qj.InterfaceC1833h r4, kotlin.coroutines.Continuation r5) {
                r3 = this;
                ja.E0$b$a r0 = new ja.E0$b$a
                java.lang.Object r1 = r3.f60424c
                O2.e$a r2 = r3.f60423b
                r0.<init>(r4, r2, r1)
                Qj.z r3 = r3.f60422a
                java.lang.Object r3 = r3.collect(r0, r5)
                fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
                if (r3 != r4) goto L14
                return r3
            L14:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.PreferencesManager$getPreference$1", f = "PreferencesManager.kt", l = {177}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super O2.e>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60431a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f60432b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Throwable f60433c;

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super O2.e> r2, java.lang.Throwable r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
                r1 = this;
                Qj.h r2 = (Qj.InterfaceC1833h) r2
                java.lang.Throwable r3 = (java.lang.Throwable) r3
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                ja.E0$c r1 = new ja.E0$c
                r0 = 3
                r1.<init>(r0, r4)
                r1.f60432b = r2
                r1.f60433c = r3
                kotlin.Unit r2 = kotlin.Unit.f62964a
                java.lang.Object r1 = r1.invokeSuspend(r2)
                return r1
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f60431a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L2f
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                Qj.h r5 = r4.f60432b
                java.lang.Throwable r1 = r4.f60433c
                r1.getMessage()
                O2.a r1 = O2.f.a()
                r3 = 0
                r4.f60432b = r3
                r4.f60431a = r2
                java.lang.Object r4 = r5.emit(r1, r4)
                if (r4 != r0) goto L2f
                return r0
            L2f:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.PreferencesManager$getPreferenceBlocking$1", f = "PreferencesManager.kt", l = {192}, m = "invokeSuspend")
    public static final class d<T> extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super T>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60434a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p202ja.E0 f60435b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ O2.e.a<T> f60436c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ T f60437d;

        public d(p202ja.E0 r1, O2.e.a<T> r2, T r3, kotlin.coroutines.Continuation<? super ja.E0.d> r4) {
                r0 = this;
                r0.f60435b = r1
                r0.f60436c = r2
                r0.f60437d = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                ja.E0$d r3 = new ja.E0$d
                O2.e$a<T> r0 = r2.f60436c
                T r1 = r2.f60437d
                ja.E0 r2 = r2.f60435b
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, java.lang.Object r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                ja.E0$d r0 = (ja.E0.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f60434a
                T r2 = r4.f60437d
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r5)
                goto L2b
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                p020ai.r.b(r5)
                ja.E0 r5 = r4.f60435b
                O2.e$a<T> r1 = r4.f60436c
                Qj.g r5 = r5.c(r1, r2)
                r4.f60434a = r3
                java.lang.Object r5 = com.apple.android.music.library3.Q0.v(r5, r4)
                if (r5 != r0) goto L2b
                return r0
            L2b:
                if (r5 != 0) goto L2e
                return r2
            L2e:
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.PreferencesManager", f = "PreferencesManager.kt", l = {51}, m = "getSavedPreference")
    public static final class e<T> extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public O2.e.a f60438a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f60439b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p202ja.E0 f60440c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f60441d;

        public e(p202ja.E0 r1, kotlin.coroutines.Continuation<? super ja.E0.e> r2) {
                r0 = this;
                r0.f60440c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f60439b = r2
                int r2 = r1.f60441d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f60441d = r2
                ja.E0 r2 = r1.f60440c
                r0 = 0
                java.lang.Object r1 = r2.f(r0, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.PreferencesManager$getSavedPreference$2", f = "PreferencesManager.kt", l = {51}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super O2.e>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60442a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f60443b;

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super O2.e> r1, java.lang.Throwable r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                ja.E0$f r0 = new ja.E0$f
                r2 = 3
                r0.<init>(r2, r3)
                r0.f60443b = r1
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f60442a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L27
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                Qj.h r4 = r3.f60443b
                O2.a r1 = O2.f.a()
                r3.f60442a = r2
                java.lang.Object r3 = r4.emit(r1, r3)
                if (r3 != r0) goto L27
                return r0
            L27:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.PreferencesManager", f = "PreferencesManager.kt", l = {63}, m = "getSavedPreference")
    public static final class g<T> extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.Object f60444a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f60445b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p202ja.E0 f60446c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f60447d;

        public g(p202ja.E0 r1, kotlin.coroutines.Continuation<? super ja.E0.g> r2) {
                r0 = this;
                r0.f60446c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f60445b = r2
                int r2 = r1.f60447d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f60447d = r2
                ja.E0 r2 = r1.f60446c
                r0 = 0
                java.lang.Object r1 = r2.e(r0, r0, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.PreferencesManager", f = "PreferencesManager.kt", l = {103, 107}, m = "setPreference")
    public static final class h<T> extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public O2.e.a f60448a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.Object f60449b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f60450c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p202ja.E0 f60451d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f60452e;

        public h(p202ja.E0 r1, kotlin.coroutines.Continuation<? super ja.E0.h> r2) {
                r0 = this;
                r0.f60451d = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f60450c = r2
                int r2 = r1.f60452e
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f60452e = r2
                ja.E0 r2 = r1.f60451d
                r0 = 0
                java.lang.Object r1 = r2.g(r0, r0, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.PreferencesManager$setPreference$2", f = "PreferencesManager.kt", l = {}, m = "invokeSuspend")
    public static final class i extends p150gi.i implements p308oi.p<O2.a, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f60453a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ O2.e.a<T> f60454b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ T f60455c;

        public i(O2.e.a<T> r1, T r2, kotlin.coroutines.Continuation<? super ja.E0.i> r3) {
                r0 = this;
                r0.f60454b = r1
                r0.f60455c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                ja.E0$i r0 = new ja.E0$i
                O2.e$a<T> r1 = r2.f60454b
                T r2 = r2.f60455c
                r0.<init>(r1, r2, r4)
                r0.f60453a = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(O2.a r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                O2.a r1 = (O2.a) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                ja.E0$i r0 = (ja.E0.i) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                java.lang.Object r2 = r1.f60453a
                O2.a r2 = (O2.a) r2
                O2.e$a<T> r0 = r1.f60454b
                T r1 = r1.f60455c
                r2.h(r0, r1)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.PreferencesManager$setPreference$3", f = "PreferencesManager.kt", l = {}, m = "invokeSuspend")
    public static final class j extends p150gi.i implements p308oi.p<O2.a, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f60456a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ O2.e.a<T> f60457b;

        public j(O2.e.a<T> r1, kotlin.coroutines.Continuation<? super ja.E0.j> r2) {
                r0 = this;
                r0.f60457b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                ja.E0$j r0 = new ja.E0$j
                O2.e$a<T> r1 = r1.f60457b
                r0.<init>(r1, r3)
                r0.f60456a = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(O2.a r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                O2.a r1 = (O2.a) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                ja.E0$j r0 = (ja.E0.j) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                java.lang.Object r2 = r1.f60456a
                O2.a r2 = (O2.a) r2
                O2.e$a<T> r1 = r1.f60457b
                r2.g(r1)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.PreferencesManager$setPreferenceAsync$1", f = "PreferencesManager.kt", l = {131}, m = "invokeSuspend")
    public static final class k extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60458a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p202ja.E0 f60459b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ O2.e.a<T> f60460c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ T f60461d;

        public k(p202ja.E0 r1, O2.e.a<T> r2, T r3, kotlin.coroutines.Continuation<? super ja.E0.k> r4) {
                r0 = this;
                r0.f60459b = r1
                r0.f60460c = r2
                r0.f60461d = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                ja.E0$k r3 = new ja.E0$k
                O2.e$a<T> r0 = r2.f60460c
                T r1 = r2.f60461d
                ja.E0 r2 = r2.f60459b
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                ja.E0$k r0 = (ja.E0.k) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f60458a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L27
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f60458a = r2
                O2.e$a<T> r4 = r3.f60460c
                T r1 = r3.f60461d
                ja.E0 r2 = r3.f60459b
                java.lang.Object r3 = r2.g(r4, r1, r3)
                if (r3 != r0) goto L27
                return r0
            L27:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public E0(K2.InterfaceC1581i<O2.e> r1) {
            r0 = this;
            r0.<init>()
            r0.f60418a = r1
            return
    }

    public static final java.lang.Object a(p202ja.E0 r4, p308oi.p r5, p150gi.c r6) {
            r4.getClass()
            boolean r0 = r6 instanceof p202ja.D0
            if (r0 == 0) goto L16
            r0 = r6
            ja.D0 r0 = (p202ja.D0) r0
            int r1 = r0.f60414c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f60414c = r1
            goto L1b
        L16:
            ja.D0 r0 = new ja.D0
            r0.<init>(r4, r6)
        L1b:
            java.lang.Object r6 = r0.f60412a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f60414c
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            p020ai.r.b(r6)     // Catch: java.lang.Throwable -> L40 java.util.concurrent.CancellationException -> L43
            goto L40
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            p020ai.r.b(r6)
            K2.i<O2.e> r4 = r4.f60418a     // Catch: java.lang.Throwable -> L40 java.lang.Throwable -> L40 java.util.concurrent.CancellationException -> L43
            r0.f60414c = r3     // Catch: java.lang.Throwable -> L40 java.lang.Throwable -> L40 java.util.concurrent.CancellationException -> L43
            java.lang.Object r4 = O2.j.f(r4, r5, r0)     // Catch: java.lang.Throwable -> L40 java.lang.Throwable -> L40 java.util.concurrent.CancellationException -> L43
            if (r4 != r1) goto L40
            return r1
        L40:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L43:
            r4 = move-exception
            throw r4
    }

    public final void b(p308oi.p<? super O2.a, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r4) {
            r3 = this;
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            ja.E0$a r1 = new ja.E0$a
            r2 = 0
            r1.<init>(r3, r4, r2)
            java.lang.String r3 = "E0"
            com.apple.android.music.utils.H.a(r3, r0, r1)
            return
    }

    public final <T> Qj.InterfaceC1832g<T> c(O2.e.a<T> r4, T r5) {
            r3 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r4, r0)
            K2.i<O2.e> r3 = r3.f60418a
            Qj.g r3 = r3.getData()
            ja.E0$c r0 = new ja.E0$c
            r1 = 3
            r2 = 0
            r0.<init>(r1, r2)
            Qj.z r1 = new Qj.z
            r1.<init>(r3, r0)
            ja.E0$b r3 = new ja.E0$b
            r3.<init>(r1, r4, r5)
            Qj.g r3 = com.apple.android.music.library3.Q0.o(r3)
            return r3
    }

    public final <T> T d(O2.e.a<T> r4, T r5) {
            r3 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r4, r0)
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            ja.E0$d r1 = new ja.E0$d
            r2 = 0
            r1.<init>(r3, r4, r5, r2)
            java.lang.Object r3 = Nj.C1699g.d(r0, r1)
            return r3
    }

    public final <T> java.lang.Object e(O2.e.a<T> r5, T r6, kotlin.coroutines.Continuation<? super T> r7) {
            r4 = this;
            boolean r0 = r7 instanceof ja.E0.g
            if (r0 == 0) goto L13
            r0 = r7
            ja.E0$g r0 = (ja.E0.g) r0
            int r1 = r0.f60447d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f60447d = r1
            goto L18
        L13:
            ja.E0$g r0 = new ja.E0$g
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.f60445b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f60447d
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            java.lang.Object r6 = r0.f60444a
            p020ai.r.b(r7)
            goto L3f
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            p020ai.r.b(r7)
            r0.f60444a = r6
            r0.f60447d = r3
            java.lang.Object r7 = r4.f(r5, r0)
            if (r7 != r1) goto L3f
            return r1
        L3f:
            if (r7 != 0) goto L42
            return r6
        L42:
            return r7
    }

    public final <T> java.lang.Object f(O2.e.a<T> r6, kotlin.coroutines.Continuation<? super T> r7) {
            r5 = this;
            boolean r0 = r7 instanceof ja.E0.e
            if (r0 == 0) goto L13
            r0 = r7
            ja.E0$e r0 = (ja.E0.e) r0
            int r1 = r0.f60441d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f60441d = r1
            goto L18
        L13:
            ja.E0$e r0 = new ja.E0$e
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f60439b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f60441d
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            O2.e$a r6 = r0.f60438a
            p020ai.r.b(r7)
            goto L51
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            p020ai.r.b(r7)
            K2.i<O2.e> r5 = r5.f60418a
            Qj.g r5 = r5.getData()
            ja.E0$f r7 = new ja.E0$f
            r2 = 3
            r4 = 0
            r7.<init>(r2, r4)
            Qj.z r2 = new Qj.z
            r2.<init>(r5, r7)
            r0.f60438a = r6
            r0.f60441d = r3
            java.lang.Object r7 = com.apple.android.music.library3.Q0.v(r2, r0)
            if (r7 != r1) goto L51
            return r1
        L51:
            O2.e r7 = (O2.e) r7
            java.lang.Object r5 = r7.c(r6)
            return r5
    }

    public final <T> java.lang.Object g(O2.e.a<T> r6, T r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            r5 = this;
            boolean r0 = r8 instanceof ja.E0.h
            if (r0 == 0) goto L13
            r0 = r8
            ja.E0$h r0 = (ja.E0.h) r0
            int r1 = r0.f60452e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f60452e = r1
            goto L18
        L13:
            ja.E0$h r0 = new ja.E0$h
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.f60450c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f60452e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r7 = r0.f60449b
            O2.e$a r6 = r0.f60448a
            p020ai.r.b(r8)     // Catch: java.lang.Exception -> L70 java.io.IOException -> L76 java.util.concurrent.CancellationException -> L7e
            goto L6d
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L36:
            java.lang.Object r7 = r0.f60449b
            O2.e$a r6 = r0.f60448a
            p020ai.r.b(r8)     // Catch: java.lang.Exception -> L70 java.io.IOException -> L76 java.util.concurrent.CancellationException -> L7e
            goto L58
        L3e:
            p020ai.r.b(r8)
            K2.i<O2.e> r5 = r5.f60418a
            r8 = 0
            if (r7 == 0) goto L5b
            ja.E0$i r2 = new ja.E0$i     // Catch: java.lang.Exception -> L70 java.io.IOException -> L76 java.util.concurrent.CancellationException -> L7e
            r2.<init>(r6, r7, r8)     // Catch: java.lang.Exception -> L70 java.io.IOException -> L76 java.util.concurrent.CancellationException -> L7e
            r0.f60448a = r6     // Catch: java.lang.Exception -> L70 java.io.IOException -> L76 java.util.concurrent.CancellationException -> L7e
            r0.f60449b = r7     // Catch: java.lang.Exception -> L70 java.io.IOException -> L76 java.util.concurrent.CancellationException -> L7e
            r0.f60452e = r4     // Catch: java.lang.Exception -> L70 java.io.IOException -> L76 java.util.concurrent.CancellationException -> L7e
            java.lang.Object r8 = O2.j.f(r5, r2, r0)     // Catch: java.lang.Exception -> L70 java.io.IOException -> L76 java.util.concurrent.CancellationException -> L7e
            if (r8 != r1) goto L58
            goto L6c
        L58:
            O2.e r8 = (O2.e) r8     // Catch: java.lang.Exception -> L70 java.io.IOException -> L76 java.util.concurrent.CancellationException -> L7e
            goto L7b
        L5b:
            ja.E0$j r2 = new ja.E0$j     // Catch: java.lang.Exception -> L70 java.io.IOException -> L76 java.util.concurrent.CancellationException -> L7e
            r2.<init>(r6, r8)     // Catch: java.lang.Exception -> L70 java.io.IOException -> L76 java.util.concurrent.CancellationException -> L7e
            r0.f60448a = r6     // Catch: java.lang.Exception -> L70 java.io.IOException -> L76 java.util.concurrent.CancellationException -> L7e
            r0.f60449b = r7     // Catch: java.lang.Exception -> L70 java.io.IOException -> L76 java.util.concurrent.CancellationException -> L7e
            r0.f60452e = r3     // Catch: java.lang.Exception -> L70 java.io.IOException -> L76 java.util.concurrent.CancellationException -> L7e
            java.lang.Object r8 = O2.j.f(r5, r2, r0)     // Catch: java.lang.Exception -> L70 java.io.IOException -> L76 java.util.concurrent.CancellationException -> L7e
            if (r8 != r1) goto L6d
        L6c:
            return r1
        L6d:
            O2.e r8 = (O2.e) r8     // Catch: java.lang.Exception -> L70 java.io.IOException -> L76 java.util.concurrent.CancellationException -> L7e
            goto L7b
        L70:
            java.lang.String r5 = r6.f14422a
            java.util.Objects.toString(r7)
            goto L7b
        L76:
            java.lang.String r5 = r6.f14422a
            java.util.Objects.toString(r7)
        L7b:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L7e:
            r5 = move-exception
            throw r5
    }

    public final <T> void h(O2.e.a<T> r4, T r5) {
            r3 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r4, r0)
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            ja.E0$k r1 = new ja.E0$k
            r2 = 0
            r1.<init>(r3, r4, r5, r2)
            java.lang.String r3 = "E0"
            com.apple.android.music.utils.H.a(r3, r0, r1)
            return
    }
}
