package p195j3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.session.SessionWorkerKt$runSession$4", f = "SessionWorker.kt", l = {211}, m = "invokeSuspend", v = 1)
public final class x extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f60133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.U0 f60134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p195j3.AbstractC5090j f60135d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Qj.y0 f60136e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f60137f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ X2.p f60138g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p195j3.G f60139h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p195j3.F f60140j;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.glance.session.SessionWorkerKt$runSession$4$1", f = "SessionWorker.kt", l = {224, 231}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<z0.U0.d, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60141a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f60142b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p195j3.AbstractC5090j f60143c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p506z0.U0 f60144d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.E f60145e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ Qj.y0 f60146f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ android.content.Context f60147g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ X2.p f60148h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ p195j3.G f60149j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ p195j3.F f60150k;
        public final /* synthetic */ Nj.G l;

        /* JADX INFO: renamed from: j3.x$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final /* synthetic */ class C0716a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f60151a = null;

            static {
                    z0.U0$d[] r0 = z0.U0.d.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    z0.U0$d r1 = z0.U0.d.Idle     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    z0.U0$d r1 = z0.U0.d.ShutDown     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    j3.x.a.C0716a.f60151a = r0
                    return
            }
        }

        public a(p195j3.AbstractC5090j r1, p506z0.U0 r2, kotlin.jvm.internal.E r3, Qj.y0 r4, android.content.Context r5, X2.p r6, p195j3.G r7, p195j3.F r8, Nj.G r9, kotlin.coroutines.Continuation r10) {
                r0 = this;
                r0.f60143c = r1
                r0.f60144d = r2
                r0.f60145e = r3
                r0.f60146f = r4
                r0.f60147g = r5
                r0.f60148h = r6
                r0.f60149j = r7
                r0.f60150k = r8
                r0.l = r9
                r1 = 2
                r0.<init>(r1, r10)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r12, kotlin.coroutines.Continuation<?> r13) {
                r11 = this;
                j3.x$a r0 = new j3.x$a
                z0.U0 r2 = r11.f60144d
                kotlin.jvm.internal.E r3 = r11.f60145e
                Qj.y0 r4 = r11.f60146f
                X2.p r6 = r11.f60148h
                j3.G r7 = r11.f60149j
                j3.j r1 = r11.f60143c
                android.content.Context r5 = r11.f60147g
                j3.F r8 = r11.f60150k
                Nj.G r9 = r11.l
                r10 = r13
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
                r0.f60142b = r12
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(z0.U0.d r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                z0.U0$d r1 = (z0.U0.d) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                j3.x$a r0 = (j3.x.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                r11 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r11.f60141a
                kotlin.jvm.internal.E r2 = r11.f60145e
                z0.U0 r3 = r11.f60144d
                Qj.y0 r4 = r11.f60146f
                r5 = 2
                r6 = 1
                if (r1 == 0) goto L23
                if (r1 == r6) goto L1f
                if (r1 != r5) goto L17
                p020ai.r.b(r12)
                goto L87
            L17:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1f:
                p020ai.r.b(r12)
                goto L67
            L23:
                p020ai.r.b(r12)
                java.lang.Object r12 = r11.f60142b
                z0.U0$d r12 = (z0.U0.d) r12
                int[] r1 = j3.x.a.C0716a.f60151a
                int r12 = r12.ordinal()
                r12 = r1[r12]
                if (r12 == r6) goto L3e
                if (r12 == r5) goto L37
                goto L94
            L37:
                r12 = 0
                Nj.G r11 = r11.l
                Nj.H.d(r11, r12)
                goto L94
            L3e:
                long r7 = r3.f85929a
                long r9 = r2.f62968a
                int r12 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
                if (r12 > 0) goto L52
                java.lang.Object r12 = r4.getValue()
                java.lang.Boolean r12 = (java.lang.Boolean) r12
                boolean r12 = r12.booleanValue()
                if (r12 != 0) goto L90
            L52:
                X2.p r12 = r11.f60148h
                X2.k r12 = r12.b()
                X2.p r12 = (X2.p) r12
                r11.f60141a = r6
                j3.j r1 = r11.f60143c
                android.content.Context r6 = r11.f60147g
                java.lang.Object r12 = r1.d(r6, r12, r11)
                if (r12 != r0) goto L67
                goto L86
            L67:
                java.lang.Boolean r12 = (java.lang.Boolean) r12
                boolean r12 = r12.booleanValue()
                java.lang.Object r1 = r4.getValue()
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                if (r1 != 0) goto L90
                if (r12 == 0) goto L90
                java.lang.Boolean r12 = java.lang.Boolean.TRUE
                r11.f60141a = r5
                r4.setValue(r12)
                kotlin.Unit r12 = kotlin.Unit.f62964a
                if (r12 != r0) goto L87
            L86:
                return r0
            L87:
                j3.F r12 = r11.f60150k
                long r0 = r12.f60010a
                j3.G r11 = r11.f60149j
                r11.n(r0)
            L90:
                long r11 = r3.f85929a
                r2.f62968a = r11
            L94:
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
        }
    }

    public x(p506z0.U0 r1, p195j3.AbstractC5090j r2, Qj.y0 r3, android.content.Context r4, X2.p r5, p195j3.G r6, p195j3.F r7, kotlin.coroutines.Continuation r8) {
            r0 = this;
            r0.f60134c = r1
            r0.f60135d = r2
            r0.f60136e = r3
            r0.f60137f = r4
            r0.f60138g = r5
            r0.f60139h = r6
            r0.f60140j = r7
            r1 = 2
            r0.<init>(r1, r8)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r10, kotlin.coroutines.Continuation<?> r11) {
            r9 = this;
            j3.x r0 = new j3.x
            z0.U0 r1 = r9.f60134c
            Qj.y0 r3 = r9.f60136e
            X2.p r5 = r9.f60138g
            j3.j r2 = r9.f60135d
            android.content.Context r4 = r9.f60137f
            j3.G r6 = r9.f60139h
            j3.F r7 = r9.f60140j
            r8 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r0.f60133b = r10
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            j3.x r0 = (p195j3.x) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            r14 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r14.f60132a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r15)
            goto L45
        Ld:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L15:
            p020ai.r.b(r15)
            java.lang.Object r15 = r14.f60133b
            r12 = r15
            Nj.G r12 = (Nj.G) r12
            kotlin.jvm.internal.E r6 = new kotlin.jvm.internal.E
            r6.<init>()
            z0.U0 r5 = r14.f60134c
            long r3 = r5.f85929a
            r6.f62968a = r3
            j3.x$a r3 = new j3.x$a
            Qj.y0 r7 = r14.f60136e
            X2.p r9 = r14.f60138g
            j3.G r10 = r14.f60139h
            j3.j r4 = r14.f60135d
            android.content.Context r8 = r14.f60137f
            j3.F r11 = r14.f60140j
            r13 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r14.f60132a = r2
            Qj.y0 r15 = r5.f85949v
            java.lang.Object r14 = com.apple.android.music.library3.Q0.k(r15, r3, r14)
            if (r14 != r0) goto L45
            return r0
        L45:
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
    }
}
