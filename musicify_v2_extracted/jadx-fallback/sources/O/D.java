package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D implements O.e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.l<java.lang.Float, java.lang.Float> f13716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O.D.b f13717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final K.Q0 f13718c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p506z0.C0 f13719d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p506z0.C0 f13720e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p506z0.C0 f13721f;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.gestures.DefaultScrollableState$scroll$2", f = "ScrollableState.kt", l = {208}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f13722a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ O.D f13723b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ K.O0 f13724c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p308oi.p<O.O0, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> f13725d;

        /* JADX INFO: renamed from: O.D$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.foundation.gestures.DefaultScrollableState$scroll$2$1", f = "ScrollableState.kt", l = {211}, m = "invokeSuspend", v = 1)
        public static final class C0135a extends p150gi.i implements p308oi.p<O.O0, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f13726a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f13727b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ O.D f13728c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ p308oi.p<O.O0, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> f13729d;

            public C0135a(O.D r1, p308oi.p<? super O.O0, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r2, kotlin.coroutines.Continuation<? super O.D.a.C0135a> r3) {
                    r0 = this;
                    r0.f13728c = r1
                    r0.f13729d = r2
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                    r2 = this;
                    O.D$a$a r0 = new O.D$a$a
                    O.D r1 = r2.f13728c
                    oi.p<O.O0, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r2 = r2.f13729d
                    r0.<init>(r1, r2, r4)
                    r0.f13727b = r3
                    return r0
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(O.O0 r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    O.O0 r1 = (O.O0) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    O.D$a$a r0 = (O.D.a.C0135a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                    r5 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r5.f13726a
                    r2 = 1
                    O.D r3 = r5.f13728c
                    if (r1 == 0) goto L19
                    if (r1 != r2) goto L11
                    p020ai.r.b(r6)     // Catch: java.lang.Throwable -> Lf
                    goto L32
                Lf:
                    r5 = move-exception
                    goto L3c
                L11:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L19:
                    p020ai.r.b(r6)
                    java.lang.Object r6 = r5.f13727b
                    O.O0 r6 = (O.O0) r6
                    z0.C0 r1 = r3.f13719d
                    java.lang.Boolean r4 = java.lang.Boolean.TRUE
                    r1.setValue(r4)
                    oi.p<O.O0, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r1 = r5.f13729d     // Catch: java.lang.Throwable -> Lf
                    r5.f13726a = r2     // Catch: java.lang.Throwable -> Lf
                    java.lang.Object r5 = r1.invoke(r6, r5)     // Catch: java.lang.Throwable -> Lf
                    if (r5 != r0) goto L32
                    return r0
                L32:
                    z0.C0 r5 = r3.f13719d
                    java.lang.Boolean r6 = java.lang.Boolean.FALSE
                    r5.setValue(r6)
                    kotlin.Unit r5 = kotlin.Unit.f62964a
                    return r5
                L3c:
                    z0.C0 r6 = r3.f13719d
                    java.lang.Boolean r0 = java.lang.Boolean.FALSE
                    r6.setValue(r0)
                    throw r5
            }
        }

        public a(O.D r1, K.O0 r2, p308oi.p<? super O.O0, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r3, kotlin.coroutines.Continuation<? super O.D.a> r4) {
                r0 = this;
                r0.f13723b = r1
                r0.f13724c = r2
                r0.f13725d = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                O.D$a r3 = new O.D$a
                K.O0 r0 = r2.f13724c
                oi.p<O.O0, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r1 = r2.f13725d
                O.D r2 = r2.f13723b
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                O.D$a r0 = (O.D.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.f13722a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r10)
                goto L3a
            Ld:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L15:
                p020ai.r.b(r10)
                O.D r10 = r9.f13723b
                K.Q0 r5 = r10.f13718c
                O.D$b r7 = r10.f13717b
                O.D$a$a r6 = new O.D$a$a
                oi.p<O.O0, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r1 = r9.f13725d
                r3 = 0
                r6.<init>(r10, r1, r3)
                r9.f13722a = r2
                r5.getClass()
                K.S0 r3 = new K.S0
                r8 = 0
                K.O0 r4 = r9.f13724c
                r3.<init>(r4, r5, r6, r7, r8)
                java.lang.Object r9 = Nj.H.e(r3, r9)
                if (r9 != r0) goto L3a
                return r0
            L3a:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements O.O0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ O.D f13730a;

        public b(O.D r1) {
                r0 = this;
                r0.<init>()
                r0.f13730a = r1
                return
        }

        @Override // O.O0
        public final float c(float r6) {
                r5 = this;
                boolean r0 = java.lang.Float.isNaN(r6)
                r1 = 0
                if (r0 == 0) goto L8
                return r1
            L8:
                O.D r5 = r5.f13730a
                oi.l<java.lang.Float, java.lang.Float> r0 = r5.f13716a
                java.lang.Float r6 = java.lang.Float.valueOf(r6)
                java.lang.Object r6 = r0.invoke(r6)
                java.lang.Number r6 = (java.lang.Number) r6
                float r6 = r6.floatValue()
                int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
                r2 = 0
                r3 = 1
                if (r0 <= 0) goto L22
                r0 = r3
                goto L23
            L22:
                r0 = r2
            L23:
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                z0.C0 r4 = r5.f13720e
                r4.setValue(r0)
                int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
                if (r0 >= 0) goto L31
                r2 = r3
            L31:
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
                z0.C0 r5 = r5.f13721f
                r5.setValue(r0)
                return r6
        }
    }

    public D(p308oi.l<? super java.lang.Float, java.lang.Float> r2) {
            r1 = this;
            r1.<init>()
            r1.f13716a = r2
            O.D$b r2 = new O.D$b
            r2.<init>(r1)
            r1.f13717b = r2
            K.Q0 r2 = new K.Q0
            r2.<init>()
            r1.f13718c = r2
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            z0.C0 r0 = C4.f.h(r2)
            r1.f13719d = r0
            z0.C0 r0 = C4.f.h(r2)
            r1.f13720e = r0
            z0.C0 r2 = C4.f.h(r2)
            r1.f13721f = r2
            return
    }

    @Override // O.e1
    public final java.lang.Object a(K.O0 r3, p308oi.p<? super O.O0, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            r2 = this;
            O.D$a r0 = new O.D$a
            r1 = 0
            r0.<init>(r2, r3, r4, r1)
            java.lang.Object r2 = Nj.H.e(r0, r5)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto Lf
            return r2
        Lf:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    @Override // O.e1
    public final boolean b() {
            r0 = this;
            z0.C0 r0 = r0.f13719d
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    @Override // O.e1
    public final float e(float r1) {
            r0 = this;
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            oi.l<java.lang.Float, java.lang.Float> r0 = r0.f13716a
            java.lang.Object r0 = r0.invoke(r1)
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            return r0
    }
}
