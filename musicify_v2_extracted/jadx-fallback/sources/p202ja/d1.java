package p202ja;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.preferences.SubscriptionPreferencesManager$init$1", f = "SubscriptionPreferencesManager.kt", l = {191}, m = "invokeSuspend")
public final class d1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60783a;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.SubscriptionPreferencesManager$init$1$1", f = "SubscriptionPreferencesManager.kt", l = {190}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super O2.e>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60784a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f60785b;

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super O2.e> r1, java.lang.Throwable r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                ja.d1$a r0 = new ja.d1$a
                r2 = 3
                r0.<init>(r2, r3)
                r0.f60785b = r1
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f60784a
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
                Qj.h r4 = r3.f60785b
                O2.a r1 = O2.f.a()
                r3.f60784a = r2
                java.lang.Object r3 = r4.emit(r1, r3)
                if (r3 != r0) goto L27
                return r0
            L27:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final ja.d1.b<T> f60786a = null;

        static {
                ja.d1$b r0 = new ja.d1$b
                r0.<init>()
                ja.d1.b.f60786a = r0
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                O2.e r1 = (O2.e) r1
                Qj.y0 r0 = p202ja.a1.f60657H
                r0.setValue(r1)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                return r0
        }
    }

    public d1() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            ja.d1 r0 = new ja.d1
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
            ja.d1 r0 = (p202ja.d1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f60783a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r6)
            goto L3e
        Ld:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L15:
            p020ai.r.b(r6)
            ja.a1 r6 = p202ja.a1.f60659a
            r6.getClass()
            ja.E0 r6 = p202ja.a1.j()
            K2.i<O2.e> r6 = r6.f60418a
            Qj.g r6 = r6.getData()
            ja.d1$a r1 = new ja.d1$a
            r3 = 3
            r4 = 0
            r1.<init>(r3, r4)
            Qj.z r3 = new Qj.z
            r3.<init>(r6, r1)
            ja.d1$b<T> r6 = ja.d1.b.f60786a
            r5.f60783a = r2
            java.lang.Object r5 = r3.collect(r6, r5)
            if (r5 != r0) goto L3e
            return r0
        L3e:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
