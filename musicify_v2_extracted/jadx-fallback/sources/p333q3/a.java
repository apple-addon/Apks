package p333q3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1", f = "FlowExt.kt", l = {177}, m = "invokeSuspend", v = 1)
public final class a extends p150gi.i implements p308oi.p<p506z0.M0<java.lang.Object>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f69352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f69353b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.AbstractC2922u f69354c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.AbstractC2922u.b f69355d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1832g<java.lang.Object> f69356e;

    /* JADX INFO: renamed from: q3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1$1", f = "FlowExt.kt", l = {179, 181}, m = "invokeSuspend", v = 1)
    public static final class C0810a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f69357a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Qj.InterfaceC1832g<java.lang.Object> f69358b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p506z0.M0<java.lang.Object> f69359c;

        /* JADX INFO: renamed from: q3.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0811a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ p506z0.M0<T> f69360a;

            public C0811a(p506z0.M0<T> r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f69360a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(T r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    z0.M0<T> r0 = r0.f69360a
                    r0.setValue(r1)
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        /* JADX INFO: renamed from: q3.a$a$b */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1$1$2", f = "FlowExt.kt", l = {182}, m = "invokeSuspend", v = 1)
        public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f69361a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Qj.InterfaceC1832g<java.lang.Object> f69362b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ p506z0.M0<java.lang.Object> f69363c;

            /* JADX INFO: renamed from: q3.a$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0812a<T> implements Qj.InterfaceC1833h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ p506z0.M0<T> f69364a;

                public C0812a(p506z0.M0<T> r1) {
                        r0 = this;
                        r0.<init>()
                        r0.f69364a = r1
                        return
                }

                @Override // Qj.InterfaceC1833h
                public final java.lang.Object emit(T r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                        r0 = this;
                        z0.M0<T> r0 = r0.f69364a
                        r0.setValue(r1)
                        kotlin.Unit r0 = kotlin.Unit.f62964a
                        return r0
                }
            }

            public b(Qj.InterfaceC1832g<java.lang.Object> r1, p506z0.M0<java.lang.Object> r2, kotlin.coroutines.Continuation<? super p333q3.a.C0810a.b> r3) {
                    r0 = this;
                    r0.f69362b = r1
                    r0.f69363c = r2
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    q3.a$a$b r2 = new q3.a$a$b
                    Qj.g<java.lang.Object> r0 = r1.f69362b
                    z0.M0<java.lang.Object> r1 = r1.f69363c
                    r2.<init>(r0, r1, r3)
                    return r2
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    q3.a$a$b r0 = (p333q3.a.C0810a.b) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                    r3 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r3.f69361a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r4)
                    goto L2a
                Ld:
                    java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                    java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                    r3.<init>(r4)
                    throw r3
                L15:
                    p020ai.r.b(r4)
                    q3.a$a$b$a r4 = new q3.a$a$b$a
                    z0.M0<java.lang.Object> r1 = r3.f69363c
                    r4.<init>(r1)
                    r3.f69361a = r2
                    Qj.g<java.lang.Object> r1 = r3.f69362b
                    java.lang.Object r3 = r1.collect(r4, r3)
                    if (r3 != r0) goto L2a
                    return r0
                L2a:
                    kotlin.Unit r3 = kotlin.Unit.f62964a
                    return r3
            }
        }

        public C0810a(Qj.InterfaceC1832g r1, p506z0.M0 r2, kotlin.coroutines.Continuation r3) {
                r0 = this;
                r0.f69358b = r1
                r0.f69359c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                q3.a$a r2 = new q3.a$a
                Qj.g<java.lang.Object> r0 = r1.f69358b
                z0.M0<java.lang.Object> r1 = r1.f69359c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                q3.a$a r0 = (p333q3.a.C0810a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f69357a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L19
                if (r1 == r3) goto L15
                if (r1 != r2) goto Ld
                goto L15
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L15:
                p020ai.r.b(r7)
                goto L45
            L19:
                p020ai.r.b(r7)
                ei.f r7 = p108ei.f.f57341a
                boolean r1 = r7.equals(r7)
                z0.M0<java.lang.Object> r4 = r6.f69359c
                Qj.g<java.lang.Object> r5 = r6.f69358b
                if (r1 == 0) goto L36
                q3.a$a$a r7 = new q3.a$a$a
                r7.<init>(r4)
                r6.f69357a = r3
                java.lang.Object r6 = r5.collect(r7, r6)
                if (r6 != r0) goto L45
                goto L44
            L36:
                q3.a$a$b r1 = new q3.a$a$b
                r3 = 0
                r1.<init>(r5, r4, r3)
                r6.f69357a = r2
                java.lang.Object r6 = Nj.C1699g.f(r7, r1, r6)
                if (r6 != r0) goto L45
            L44:
                return r0
            L45:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    public a(androidx.lifecycle.AbstractC2922u r1, androidx.lifecycle.AbstractC2922u.b r2, Qj.InterfaceC1832g r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.f69354c = r1
            r0.f69355d = r2
            r0.f69356e = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            q3.a r0 = new q3.a
            androidx.lifecycle.u r1 = r3.f69354c
            androidx.lifecycle.u$b r2 = r3.f69355d
            Qj.g<java.lang.Object> r3 = r3.f69356e
            r0.<init>(r1, r2, r3, r5)
            r0.f69353b = r4
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(p506z0.M0<java.lang.Object> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            z0.M0 r1 = (p506z0.M0) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            q3.a r0 = (p333q3.a) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f69352a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r6)
            goto L31
        Ld:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L15:
            p020ai.r.b(r6)
            java.lang.Object r6 = r5.f69353b
            z0.M0 r6 = (p506z0.M0) r6
            q3.a$a r1 = new q3.a$a
            Qj.g<java.lang.Object> r3 = r5.f69356e
            r4 = 0
            r1.<init>(r3, r6, r4)
            r5.f69352a = r2
            androidx.lifecycle.u r6 = r5.f69354c
            androidx.lifecycle.u$b r2 = r5.f69355d
            java.lang.Object r5 = androidx.lifecycle.P.a(r6, r2, r1, r5)
            if (r5 != r0) goto L31
            return r0
        L31:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
