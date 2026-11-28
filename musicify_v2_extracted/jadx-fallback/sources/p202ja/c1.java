package p202ja;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c1 implements Qj.InterfaceC1832g<java.lang.String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1832g f60772a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Qj.InterfaceC1833h f60773a;

        /* JADX INFO: renamed from: ja.c1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.preferences.SubscriptionPreferencesManager$cipOfferProductCodeOrNullFlow$$inlined$map$1$2", f = "SubscriptionPreferencesManager.kt", l = {50}, m = "emit")
        public static final class C0725a extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f60774a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f60775b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ ja.c1.a f60776c;

            public C0725a(ja.c1.a r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    r0.f60776c = r1
                    r0.<init>(r2)
                    return
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    r1.f60774a = r2
                    int r2 = r1.f60775b
                    r0 = -2147483648(0xffffffff80000000, float:-0.0)
                    r2 = r2 | r0
                    r1.f60775b = r2
                    ja.c1$a r2 = r1.f60776c
                    r0 = 0
                    java.lang.Object r1 = r2.emit(r0, r1)
                    return r1
            }
        }

        public a(Qj.InterfaceC1833h r1) {
                r0 = this;
                r0.<init>()
                r0.f60773a = r1
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                r4 = this;
                boolean r0 = r6 instanceof ja.c1.a.C0725a
                if (r0 == 0) goto L13
                r0 = r6
                ja.c1$a$a r0 = (ja.c1.a.C0725a) r0
                int r1 = r0.f60775b
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f60775b = r1
                goto L18
            L13:
                ja.c1$a$a r0 = new ja.c1$a$a
                r0.<init>(r4, r6)
            L18:
                java.lang.Object r6 = r0.f60774a
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f60775b
                r3 = 1
                if (r2 == 0) goto L2f
                if (r2 != r3) goto L27
                p020ai.r.b(r6)
                goto L46
            L27:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L2f:
                p020ai.r.b(r6)
                java.lang.String r5 = (java.lang.String) r5
                int r6 = r5.length()
                if (r6 != 0) goto L3b
                r5 = 0
            L3b:
                r0.f60775b = r3
                Qj.h r4 = r4.f60773a
                java.lang.Object r4 = r4.emit(r5, r0)
                if (r4 != r1) goto L46
                return r1
            L46:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    public c1(Qj.InterfaceC1832g r1) {
            r0 = this;
            r0.<init>()
            r0.f60772a = r1
            return
    }

    @Override // Qj.InterfaceC1832g
    public final java.lang.Object collect(Qj.InterfaceC1833h<? super java.lang.String> r2, kotlin.coroutines.Continuation r3) {
            r1 = this;
            ja.c1$a r0 = new ja.c1$a
            r0.<init>(r2)
            Qj.g r1 = r1.f60772a
            java.lang.Object r1 = r1.collect(r0, r3)
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            if (r1 != r2) goto L10
            return r1
        L10:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
