package androidx.glance.appwidget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/glance/appwidget/a;", "Landroid/appwidget/AppWidgetProvider;", "<init>", "()V", "glance-appwidget"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class a extends android.appwidget.AppWidgetProvider {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f31181b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Xj.c f31182a;

    /* JADX INFO: renamed from: androidx.glance.appwidget.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.glance.appwidget.GlanceAppWidgetReceiver$onAppWidgetOptionsChanged$1", f = "GlanceAppWidgetReceiver.kt", l = {145}, m = "invokeSuspend", v = 1)
    public static final class C0359a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f31183a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f31184b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ androidx.glance.appwidget.a f31185c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ android.content.Context f31186d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f31187e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ android.os.Bundle f31188f;

        public C0359a(androidx.glance.appwidget.a r1, android.content.Context r2, int r3, android.os.Bundle r4, kotlin.coroutines.Continuation<? super androidx.glance.appwidget.a.C0359a> r5) {
                r0 = this;
                r0.f31185c = r1
                r0.f31186d = r2
                r0.f31187e = r3
                r0.f31188f = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                androidx.glance.appwidget.a$a r0 = new androidx.glance.appwidget.a$a
                int r3 = r6.f31187e
                android.os.Bundle r4 = r6.f31188f
                androidx.glance.appwidget.a r1 = r6.f31185c
                android.content.Context r2 = r6.f31186d
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                r0.f31184b = r7
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                androidx.glance.appwidget.a$a r0 = (androidx.glance.appwidget.a.C0359a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.f31183a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r10)
                goto L2f
            Ld:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L15:
                p020ai.r.b(r10)
                java.lang.Object r10 = r9.f31184b
                r4 = r10
                Nj.G r4 = (Nj.G) r4
                r9.f31183a = r2
                androidx.glance.appwidget.a r3 = r9.f31185c
                int r6 = r9.f31187e
                android.os.Bundle r7 = r9.f31188f
                android.content.Context r5 = r9.f31186d
                r8 = r9
                java.lang.Object r9 = r3.c(r4, r5, r6, r7, r8)
                if (r9 != r0) goto L2f
                return r0
            L2f:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.glance.appwidget.GlanceAppWidgetReceiver$onDeleted$1", f = "GlanceAppWidgetReceiver.kt", l = {170}, m = "invokeSuspend", v = 1)
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f31189a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f31190b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ androidx.glance.appwidget.a f31191c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ android.content.Context f31192d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int[] f31193e;

        public b(androidx.glance.appwidget.a r1, android.content.Context r2, int[] r3, kotlin.coroutines.Continuation<? super androidx.glance.appwidget.a.b> r4) {
                r0 = this;
                r0.f31191c = r1
                r0.f31192d = r2
                r0.f31193e = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                r3 = this;
                androidx.glance.appwidget.a$b r0 = new androidx.glance.appwidget.a$b
                android.content.Context r1 = r3.f31192d
                int[] r2 = r3.f31193e
                androidx.glance.appwidget.a r3 = r3.f31191c
                r0.<init>(r3, r1, r2, r5)
                r0.f31190b = r4
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                androidx.glance.appwidget.a$b r0 = (androidx.glance.appwidget.a.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f31189a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L2b
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                java.lang.Object r5 = r4.f31190b
                Nj.G r5 = (Nj.G) r5
                r4.f31189a = r2
                androidx.glance.appwidget.a r1 = r4.f31191c
                android.content.Context r2 = r4.f31192d
                int[] r3 = r4.f31193e
                java.lang.Object r4 = r1.a(r5, r2, r3, r4)
                if (r4 != r0) goto L2b
                return r0
            L2b:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.glance.appwidget.GlanceAppWidgetReceiver$onReceive$1$1", f = "GlanceAppWidgetReceiver.kt", l = {230}, m = "invokeSuspend", v = 1)
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f31194a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f31195b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ androidx.glance.appwidget.a f31196c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ android.content.Context f31197d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f31198e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f31199f;

        public c(androidx.glance.appwidget.a r1, android.content.Context r2, int r3, java.lang.String r4, kotlin.coroutines.Continuation<? super androidx.glance.appwidget.a.c> r5) {
                r0 = this;
                r0.f31196c = r1
                r0.f31197d = r2
                r0.f31198e = r3
                r0.f31199f = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                androidx.glance.appwidget.a$c r0 = new androidx.glance.appwidget.a$c
                int r3 = r6.f31198e
                java.lang.String r4 = r6.f31199f
                androidx.glance.appwidget.a r1 = r6.f31196c
                android.content.Context r2 = r6.f31197d
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                r0.f31195b = r7
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                androidx.glance.appwidget.a$c r0 = (androidx.glance.appwidget.a.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.f31194a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r10)
                goto L2f
            Ld:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L15:
                p020ai.r.b(r10)
                java.lang.Object r10 = r9.f31195b
                r4 = r10
                Nj.G r4 = (Nj.G) r4
                r9.f31194a = r2
                androidx.glance.appwidget.a r3 = r9.f31196c
                java.lang.String r7 = r9.f31199f
                android.content.Context r5 = r9.f31197d
                int r6 = r9.f31198e
                r8 = r9
                java.lang.Object r9 = r3.b(r4, r5, r6, r7, r8)
                if (r9 != r0) goto L2f
                return r0
            L2f:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.glance.appwidget.GlanceAppWidgetReceiver$onUpdate$1", f = "GlanceAppWidgetReceiver.kt", l = {118}, m = "invokeSuspend", v = 1)
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f31200a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f31201b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ androidx.glance.appwidget.a f31202c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ android.content.Context f31203d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int[] f31204e;

        public d(androidx.glance.appwidget.a r1, android.content.Context r2, int[] r3, kotlin.coroutines.Continuation<? super androidx.glance.appwidget.a.d> r4) {
                r0 = this;
                r0.f31202c = r1
                r0.f31203d = r2
                r0.f31204e = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                r3 = this;
                androidx.glance.appwidget.a$d r0 = new androidx.glance.appwidget.a$d
                android.content.Context r1 = r3.f31203d
                int[] r2 = r3.f31204e
                androidx.glance.appwidget.a r3 = r3.f31202c
                r0.<init>(r3, r1, r2, r5)
                r0.f31201b = r4
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                androidx.glance.appwidget.a$d r0 = (androidx.glance.appwidget.a.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f31200a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L2b
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                java.lang.Object r5 = r4.f31201b
                Nj.G r5 = (Nj.G) r5
                r4.f31200a = r2
                androidx.glance.appwidget.a r1 = r4.f31202c
                android.content.Context r2 = r4.f31203d
                int[] r3 = r4.f31204e
                java.lang.Object r4 = r1.d(r5, r2, r3, r4)
                if (r4 != r0) goto L2b
                return r0
            L2b:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.glance.appwidget.GlanceAppWidgetReceiver$updateManager$1", f = "GlanceAppWidgetReceiver.kt", l = {183}, m = "invokeSuspend", v = 1)
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f31205a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ android.content.Context f31206b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ androidx.glance.appwidget.a f31207c;

        public e(android.content.Context r1, androidx.glance.appwidget.a r2, kotlin.coroutines.Continuation<? super androidx.glance.appwidget.a.e> r3) {
                r0 = this;
                r0.f31206b = r1
                r0.f31207c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                androidx.glance.appwidget.a$e r2 = new androidx.glance.appwidget.a$e
                android.content.Context r0 = r1.f31206b
                androidx.glance.appwidget.a r1 = r1.f31207c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                androidx.glance.appwidget.a$e r0 = (androidx.glance.appwidget.a.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f31205a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)     // Catch: java.lang.Throwable -> L2e
                goto L2e
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                android.content.Context r5 = r4.f31206b
                androidx.glance.appwidget.a r1 = r4.f31207c
                Z2.j0 r3 = new Z2.j0
                r3.<init>(r5)
                Z2.f0 r5 = r1.e()
                r4.f31205a = r2
                java.lang.Object r4 = r3.f(r1, r5, r4)
                if (r4 != r0) goto L2e
                return r0
            L2e:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    public a() {
            r1 = this;
            r1.<init>()
            Xj.c r0 = Nj.Y.f13596a
            r1.f31182a = r0
            return
    }

    public final java.lang.Object a(Nj.G r7, android.content.Context r8, int[] r9, p150gi.c r10) {
            r6 = this;
            boolean r0 = r10 instanceof Z2.C2776r0
            if (r0 == 0) goto L13
            r0 = r10
            Z2.r0 r0 = (Z2.C2776r0) r0
            int r1 = r0.f27893g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f27893g = r1
            goto L18
        L13:
            Z2.r0 r0 = new Z2.r0
            r0.<init>(r6, r10)
        L18:
            java.lang.Object r10 = r0.f27891e
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f27893g
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            int r7 = r0.f27890d
            int r8 = r0.f27889c
            int[] r9 = r0.f27888b
            android.content.Context r2 = r0.f27887a
            p020ai.r.b(r10)
            r10 = r9
            r9 = r2
            goto L5e
        L31:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L39:
            p020ai.r.b(r10)
            r6.f(r7, r8)
            int r7 = r9.length
            r10 = 0
            r5 = r9
            r9 = r8
            r8 = r10
            r10 = r5
        L45:
            if (r8 >= r7) goto L60
            r2 = r10[r8]
            Z2.f0 r4 = r6.e()
            r0.f27887a = r9
            r0.f27888b = r10
            r0.f27889c = r8
            r0.f27890d = r7
            r0.f27893g = r3
            java.lang.Object r2 = r4.a(r9, r2, r0)
            if (r2 != r1) goto L5e
            return r1
        L5e:
            int r8 = r8 + r3
            goto L45
        L60:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    public final java.lang.Object b(Nj.G r2, android.content.Context r3, int r4, java.lang.String r5, p150gi.i r6) {
            r1 = this;
            r1.f(r2, r3)
            Z2.f0 r1 = r1.e()
            r1.getClass()
            r2 = r3
            Z2.i r3 = new Z2.i
            r3.<init>(r4)
            r4 = r5
            Z2.d0 r5 = new Z2.d0
            r0 = 0
            r5.<init>(r4, r0)
            r4 = 0
            java.lang.Object r1 = r1.b(r2, r3, r4, r5, r6)
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            if (r1 != r2) goto L21
            goto L23
        L21:
            kotlin.Unit r1 = kotlin.Unit.f62964a
        L23:
            if (r1 != r2) goto L26
            return r1
        L26:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    public final java.lang.Object c(Nj.G r2, android.content.Context r3, int r4, android.os.Bundle r5, p150gi.i r6) {
            r1 = this;
            r1.f(r2, r3)
            Z2.f0 r1 = r1.e()
            Z2.k1 r2 = r1.c()
            boolean r2 = r2 instanceof Z2.k1.c
            if (r2 != 0) goto L37
            int r2 = android.os.Build.VERSION.SDK_INT
            r0 = 31
            if (r2 <= r0) goto L1e
            Z2.k1 r2 = r1.c()
            boolean r2 = r2 instanceof Z2.k1.b
            if (r2 == 0) goto L1e
            goto L37
        L1e:
            r2 = r3
            Z2.i r3 = new Z2.i
            r3.<init>(r4)
            r4 = r5
            Z2.c0 r5 = new Z2.c0
            r0 = 0
            r5.<init>(r4, r0)
            java.lang.Object r1 = r1.b(r2, r3, r4, r5, r6)
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            if (r1 != r2) goto L34
            goto L39
        L34:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            goto L39
        L37:
            kotlin.Unit r1 = kotlin.Unit.f62964a
        L39:
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            if (r1 != r2) goto L3e
            return r1
        L3e:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    public final java.lang.Object d(Nj.G r7, android.content.Context r8, int[] r9, p150gi.i r10) {
            r6 = this;
            r6.f(r7, r8)
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r9.length
            r0.<init>(r1)
            int r1 = r9.length
            r2 = 0
        Lb:
            if (r2 >= r1) goto L20
            r3 = r9[r2]
            Z2.s0 r4 = new Z2.s0
            r5 = 0
            r4.<init>(r6, r8, r3, r5)
            r3 = 3
            Nj.O r3 = Nj.C1699g.a(r7, r5, r5, r4, r3)
            r0.add(r3)
            int r2 = r2 + 1
            goto Lb
        L20:
            java.lang.Object r6 = G.b.d(r0, r10)
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            if (r6 != r7) goto L29
            return r6
        L29:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    public abstract Z2.AbstractC2753f0 e();

    public final void f(Nj.G r3, android.content.Context r4) {
            r2 = this;
            androidx.glance.appwidget.a$e r0 = new androidx.glance.appwidget.a$e
            r1 = 0
            r0.<init>(r4, r2, r1)
            r2 = 3
            Nj.C1699g.c(r3, r1, r1, r0, r2)
            return
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onAppWidgetOptionsChanged(android.content.Context r7, android.appwidget.AppWidgetManager r8, int r9, android.os.Bundle r10) {
            r6 = this;
            Z2.q0 r8 = new Z2.q0
            r0 = 0
            r8.<init>(r6, r9, r10, r0)
            boolean r8 = androidx.glance.appwidget.b.a(r7, r8)
            if (r8 != 0) goto L1b
            androidx.glance.appwidget.a$a r0 = new androidx.glance.appwidget.a$a
            r5 = 0
            r1 = r6
            r2 = r7
            r3 = r9
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            Xj.c r6 = r1.f31182a
            Z2.K.a(r1, r6, r0)
        L1b:
            return
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onDeleted(android.content.Context r3, int[] r4) {
            r2 = this;
            Aa.l r0 = new Aa.l
            r1 = 2
            r0.<init>(r2, r1, r4)
            boolean r0 = androidx.glance.appwidget.b.a(r3, r0)
            if (r0 != 0) goto L17
            androidx.glance.appwidget.a$b r0 = new androidx.glance.appwidget.a$b
            r1 = 0
            r0.<init>(r2, r3, r4, r1)
            Xj.c r3 = r2.f31182a
            Z2.K.a(r2, r3, r0)
        L17:
            return
    }

    @Override // android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public void onReceive(android.content.Context r8, android.content.Intent r9) {
            r7 = this;
            java.lang.String r0 = "appWidgetIds"
            java.lang.String r1 = r9.getAction()     // Catch: java.lang.Throwable -> Lb0
            if (r1 == 0) goto L1b
            int r2 = r1.hashCode()     // Catch: java.lang.Throwable -> Lb0
            r3 = -19011148(0xfffffffffedde9b4, float:-1.4748642E38)
            if (r2 == r3) goto L6d
            r3 = 649033583(0x26af776f, float:1.2175437E-15)
            if (r2 == r3) goto L62
            r0 = 1989767543(0x76997177, float:1.5560991E33)
            if (r2 == r0) goto L1f
        L1b:
            r2 = r7
            r3 = r8
            goto Lad
        L1f:
            java.lang.String r0 = "ACTION_TRIGGER_LAMBDA"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> Lb0
            if (r0 != 0) goto L28
            goto L1b
        L28:
            java.lang.String r0 = "EXTRA_ACTION_KEY"
            java.lang.String r5 = r9.getStringExtra(r0)     // Catch: java.lang.Throwable -> Lb0
            if (r5 == 0) goto L5a
            java.lang.String r0 = "EXTRA_APPWIDGET_ID"
            r1 = -1
            int r4 = r9.getIntExtra(r0, r1)     // Catch: java.lang.Throwable -> Lb0
            if (r4 == r1) goto L52
            Z2.p0 r9 = new Z2.p0     // Catch: java.lang.Throwable -> Lb0
            r9.<init>(r7, r4, r5)     // Catch: java.lang.Throwable -> Lb0
            boolean r9 = androidx.glance.appwidget.b.a(r8, r9)     // Catch: java.lang.Throwable -> Lb0
            if (r9 != 0) goto Lb0
            Xj.c r9 = r7.f31182a     // Catch: java.lang.Throwable -> Lb0
            androidx.glance.appwidget.a$c r1 = new androidx.glance.appwidget.a$c     // Catch: java.lang.Throwable -> Lb0
            r6 = 0
            r2 = r7
            r3 = r8
            r1.<init>(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> Lb0
            Z2.K.a(r2, r9, r1)     // Catch: java.lang.Throwable -> Lb0
            return
        L52:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r8 = "Intent is missing AppWidgetId extra"
            r7.<init>(r8)     // Catch: java.lang.Throwable -> Lb0
            throw r7     // Catch: java.lang.Throwable -> Lb0
        L5a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r8 = "Intent is missing ActionKey extra"
            r7.<init>(r8)     // Catch: java.lang.Throwable -> Lb0
            throw r7     // Catch: java.lang.Throwable -> Lb0
        L62:
            r2 = r7
            r3 = r8
            java.lang.String r7 = "androidx.glance.appwidget.action.DEBUG_UPDATE"
            boolean r7 = r1.equals(r7)     // Catch: java.lang.Throwable -> Lb0
            if (r7 != 0) goto L78
            goto Lad
        L6d:
            r2 = r7
            r3 = r8
            java.lang.String r7 = "android.intent.action.LOCALE_CHANGED"
            boolean r7 = r1.equals(r7)     // Catch: java.lang.Throwable -> Lb0
            if (r7 != 0) goto L78
            goto Lad
        L78:
            android.appwidget.AppWidgetManager r7 = android.appwidget.AppWidgetManager.getInstance(r3)     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r8 = r3.getPackageName()     // Catch: java.lang.Throwable -> Lb0
            java.lang.Class r1 = r2.getClass()     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r1 = r1.getCanonicalName()     // Catch: java.lang.Throwable -> Lb0
            if (r1 == 0) goto La5
            android.content.ComponentName r4 = new android.content.ComponentName     // Catch: java.lang.Throwable -> Lb0
            r4.<init>(r8, r1)     // Catch: java.lang.Throwable -> Lb0
            boolean r8 = r9.hasExtra(r0)     // Catch: java.lang.Throwable -> Lb0
            if (r8 == 0) goto L9d
            int[] r8 = r9.getIntArrayExtra(r0)     // Catch: java.lang.Throwable -> Lb0
            kotlin.jvm.internal.l.d(r8)     // Catch: java.lang.Throwable -> Lb0
            goto La1
        L9d:
            int[] r8 = r7.getAppWidgetIds(r4)     // Catch: java.lang.Throwable -> Lb0
        La1:
            r2.onUpdate(r3, r7, r8)     // Catch: java.lang.Throwable -> Lb0
            return
        La5:
            java.lang.String r7 = "no canonical name"
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> Lb0
            r8.<init>(r7)     // Catch: java.lang.Throwable -> Lb0
            throw r8     // Catch: java.lang.Throwable -> Lb0
        Lad:
            super.onReceive(r3, r9)     // Catch: java.lang.Throwable -> Lb0
        Lb0:
            return
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onUpdate(android.content.Context r2, android.appwidget.AppWidgetManager r3, int[] r4) {
            r1 = this;
            Aa.m r3 = new Aa.m
            r0 = 3
            r3.<init>(r1, r0, r4)
            boolean r3 = androidx.glance.appwidget.b.a(r2, r3)
            if (r3 != 0) goto L17
            androidx.glance.appwidget.a$d r3 = new androidx.glance.appwidget.a$d
            r0 = 0
            r3.<init>(r1, r2, r4, r0)
            Xj.c r2 = r1.f31182a
            Z2.K.a(r1, r2, r3)
        L17:
            return
    }
}
