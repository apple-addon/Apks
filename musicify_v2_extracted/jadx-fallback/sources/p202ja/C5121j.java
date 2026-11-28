package p202ja;

/* JADX INFO: renamed from: ja.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.preferences.AppStatePreferencesManager$nextNotificationId$1", f = "AppStatePreferencesManager.kt", l = {1367}, m = "invokeSuspend")
public final class C5121j extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Integer>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.D f60861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f60862b;

    /* JADX INFO: renamed from: ja.j$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.AppStatePreferencesManager$nextNotificationId$1$1", f = "AppStatePreferencesManager.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<O2.a, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f60863a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.D f60864b;

        public a(kotlin.jvm.internal.D r1, kotlin.coroutines.Continuation<? super p202ja.C5121j.a> r2) {
                r0 = this;
                r0.f60864b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                ja.j$a r0 = new ja.j$a
                kotlin.jvm.internal.D r1 = r1.f60864b
                r0.<init>(r1, r3)
                r0.f60863a = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(O2.a r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                O2.a r1 = (O2.a) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                ja.j$a r0 = (p202ja.C5121j.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r3)
                java.lang.Object r3 = r2.f60863a
                O2.a r3 = (O2.a) r3
                O2.e$a<java.lang.Integer> r0 = p202ja.C5107c.f60711G
                java.lang.Object r1 = r3.c(r0)
                java.lang.Integer r1 = (java.lang.Integer) r1
                if (r1 == 0) goto L18
                int r1 = r1.intValue()
                goto L19
            L18:
                r1 = 0
            L19:
                int r1 = r1 + 1
                kotlin.jvm.internal.D r2 = r2.f60864b
                r2.f62967a = r1
                java.lang.Integer r2 = new java.lang.Integer
                r2.<init>(r1)
                r3.h(r0, r2)
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    public C5121j() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            ja.j r0 = new ja.j
            r1 = 2
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Integer> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            ja.j r0 = (p202ja.C5121j) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f60862b
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.jvm.internal.D r5 = r5.f60861a
            p020ai.r.b(r6)
            goto L3e
        Lf:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L17:
            p020ai.r.b(r6)
            kotlin.jvm.internal.D r6 = new kotlin.jvm.internal.D
            r6.<init>()
            r6.f62967a = r2
            ja.c r1 = p202ja.C5107c.f60731a
            r1.getClass()
            ja.E0 r1 = p202ja.C5107c.f()
            K2.i<O2.e> r1 = r1.f60418a
            ja.j$a r3 = new ja.j$a
            r4 = 0
            r3.<init>(r6, r4)
            r5.f60861a = r6
            r5.f60862b = r2
            java.lang.Object r5 = O2.j.f(r1, r3, r5)
            if (r5 != r0) goto L3d
            return r0
        L3d:
            r5 = r6
        L3e:
            int r5 = r5.f62967a
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r5)
            return r6
    }
}
