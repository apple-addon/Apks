package p202ja;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e1 implements Qj.InterfaceC1832g<com.apple.android.music.model.subscription.MusicStatus> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1832g f60800a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Qj.InterfaceC1833h f60801a;

        /* JADX INFO: renamed from: ja.e1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.preferences.SubscriptionPreferencesManager$subscriptionStatusFlow$$inlined$map$1$2", f = "SubscriptionPreferencesManager.kt", l = {50}, m = "emit")
        public static final class C0726a extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f60802a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f60803b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ ja.e1.a f60804c;

            public C0726a(ja.e1.a r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    r0.f60804c = r1
                    r0.<init>(r2)
                    return
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    r1.f60802a = r2
                    int r2 = r1.f60803b
                    r0 = -2147483648(0xffffffff80000000, float:-0.0)
                    r2 = r2 | r0
                    r1.f60803b = r2
                    ja.e1$a r2 = r1.f60804c
                    r0 = 0
                    java.lang.Object r1 = r2.emit(r0, r1)
                    return r1
            }
        }

        public a(Qj.InterfaceC1833h r1) {
                r0 = this;
                r0.<init>()
                r0.f60801a = r1
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                r4 = this;
                boolean r0 = r6 instanceof ja.e1.a.C0726a
                if (r0 == 0) goto L13
                r0 = r6
                ja.e1$a$a r0 = (ja.e1.a.C0726a) r0
                int r1 = r0.f60803b
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f60803b = r1
                goto L18
            L13:
                ja.e1$a$a r0 = new ja.e1$a$a
                r0.<init>(r4, r6)
            L18:
                java.lang.Object r6 = r0.f60802a
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f60803b
                r3 = 1
                if (r2 == 0) goto L2f
                if (r2 != r3) goto L27
                p020ai.r.b(r6)
                goto L60
            L27:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L2f:
                p020ai.r.b(r6)
                java.lang.String r5 = (java.lang.String) r5
                ja.a1 r6 = p202ja.a1.f60659a
                r6.getClass()
                int r6 = r5.length()
                if (r6 != 0) goto L42
                com.apple.android.music.model.subscription.MusicStatus r5 = com.apple.android.music.model.subscription.MusicStatus.DISABLED
                goto L55
            L42:
                com.apple.android.music.model.subscription.MusicStatus r5 = com.apple.android.music.model.subscription.MusicStatus.valueOf(r5)     // Catch: java.lang.Throwable -> L47
                goto L4c
            L47:
                r5 = move-exception
                ai.q$a r5 = p020ai.r.a(r5)
            L4c:
                com.apple.android.music.model.subscription.MusicStatus r6 = com.apple.android.music.model.subscription.MusicStatus.DISABLED
                boolean r2 = r5 instanceof ai.q.a
                if (r2 == 0) goto L53
                r5 = r6
            L53:
                com.apple.android.music.model.subscription.MusicStatus r5 = (com.apple.android.music.model.subscription.MusicStatus) r5
            L55:
                r0.f60803b = r3
                Qj.h r4 = r4.f60801a
                java.lang.Object r4 = r4.emit(r5, r0)
                if (r4 != r1) goto L60
                return r1
            L60:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    public e1(Qj.InterfaceC1832g r1) {
            r0 = this;
            r0.<init>()
            r0.f60800a = r1
            return
    }

    @Override // Qj.InterfaceC1832g
    public final java.lang.Object collect(Qj.InterfaceC1833h<? super com.apple.android.music.model.subscription.MusicStatus> r2, kotlin.coroutines.Continuation r3) {
            r1 = this;
            ja.e1$a r0 = new ja.e1$a
            r0.<init>(r2)
            Qj.g r1 = r1.f60800a
            java.lang.Object r1 = r1.collect(r0, r3)
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            if (r1 != r2) goto L10
            return r1
        L10:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
