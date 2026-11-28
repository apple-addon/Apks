package p041bh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p108ei.e f36152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Qg.g f36153b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p041bh.d f36154c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p020ai.t f36155d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Zj.c f36156e;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.google.firebase.sessions.settings.RemoteSettings", f = "RemoteSettings.kt", l = {170, 76, 94}, m = "updateSettings")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.Object f36157a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Zj.a f36158b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f36159c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p041bh.b f36160d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f36161e;

        public a(p041bh.b r1, p150gi.c r2) {
                r0 = this;
                r0.f36160d = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f36159c = r2
                int r2 = r1.f36161e
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f36161e = r2
                bh.b r2 = r1.f36160d
                java.lang.Object r1 = r2.d(r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: bh.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.google.firebase.sessions.settings.RemoteSettings$updateSettings$2$1", f = "RemoteSettings.kt", l = {125, 128, 131, 133, 134, 136}, m = "invokeSuspend")
    public static final class C0432b extends p150gi.i implements p308oi.p<org.json.JSONObject, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public kotlin.jvm.internal.F f36162a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public kotlin.jvm.internal.F f36163b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f36164c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f36165d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p041bh.b f36166e;

        public C0432b(p041bh.b r1, kotlin.coroutines.Continuation<? super p041bh.b.C0432b> r2) {
                r0 = this;
                r0.f36166e = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                bh.b$b r0 = new bh.b$b
                bh.b r1 = r1.f36166e
                r0.<init>(r1, r3)
                r0.f36165d = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(org.json.JSONObject r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                org.json.JSONObject r1 = (org.json.JSONObject) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                bh.b$b r0 = (p041bh.b.C0432b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                r12 = this;
                java.lang.String r0 = "cache_duration"
                java.lang.String r1 = "session_timeout_seconds"
                java.lang.String r2 = "sampling_rate"
                java.lang.String r3 = "sessions_enabled"
                fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
                int r5 = r12.f36164c
                bh.b r6 = r12.f36166e
                r7 = 0
                switch(r5) {
                    case 0: goto L4a;
                    case 1: goto L3d;
                    case 2: goto L32;
                    case 3: goto L29;
                    case 4: goto L24;
                    case 5: goto L1f;
                    case 6: goto L1a;
                    default: goto L12;
                }
            L12:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L1a:
                p020ai.r.b(r13)
                goto L1a0
            L1f:
                p020ai.r.b(r13)
                goto L17a
            L24:
                p020ai.r.b(r13)
                goto L14f
            L29:
                java.lang.Object r0 = r12.f36165d
                kotlin.jvm.internal.F r0 = (kotlin.jvm.internal.F) r0
                p020ai.r.b(r13)
                goto L128
            L32:
                kotlin.jvm.internal.F r0 = r12.f36162a
                java.lang.Object r1 = r12.f36165d
                kotlin.jvm.internal.F r1 = (kotlin.jvm.internal.F) r1
                p020ai.r.b(r13)
                goto L100
            L3d:
                kotlin.jvm.internal.F r0 = r12.f36163b
                kotlin.jvm.internal.F r1 = r12.f36162a
                java.lang.Object r2 = r12.f36165d
                kotlin.jvm.internal.F r2 = (kotlin.jvm.internal.F) r2
                p020ai.r.b(r13)
                goto Ld3
            L4a:
                p020ai.r.b(r13)
                java.lang.Object r13 = r12.f36165d
                org.json.JSONObject r13 = (org.json.JSONObject) r13
                java.util.Objects.toString(r13)
                kotlin.jvm.internal.F r5 = new kotlin.jvm.internal.F
                r5.<init>()
                kotlin.jvm.internal.F r8 = new kotlin.jvm.internal.F
                r8.<init>()
                kotlin.jvm.internal.F r9 = new kotlin.jvm.internal.F
                r9.<init>()
                java.lang.String r10 = "app_quality"
                boolean r11 = r13.has(r10)
                if (r11 == 0) goto Laf
                java.lang.Object r13 = r13.get(r10)
                java.lang.String r10 = "null cannot be cast to non-null type org.json.JSONObject"
                kotlin.jvm.internal.l.e(r13, r10)
                org.json.JSONObject r13 = (org.json.JSONObject) r13
                boolean r10 = r13.has(r3)     // Catch: org.json.JSONException -> Laf
                if (r10 == 0) goto L83
                java.lang.Object r3 = r13.get(r3)     // Catch: org.json.JSONException -> Laf
                java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch: org.json.JSONException -> Laf
                goto L84
            L83:
                r3 = r7
            L84:
                boolean r10 = r13.has(r2)     // Catch: org.json.JSONException -> Lb0
                if (r10 == 0) goto L92
                java.lang.Object r2 = r13.get(r2)     // Catch: org.json.JSONException -> Lb0
                java.lang.Double r2 = (java.lang.Double) r2     // Catch: org.json.JSONException -> Lb0
                r5.f62969a = r2     // Catch: org.json.JSONException -> Lb0
            L92:
                boolean r2 = r13.has(r1)     // Catch: org.json.JSONException -> Lb0
                if (r2 == 0) goto La0
                java.lang.Object r1 = r13.get(r1)     // Catch: org.json.JSONException -> Lb0
                java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: org.json.JSONException -> Lb0
                r8.f62969a = r1     // Catch: org.json.JSONException -> Lb0
            La0:
                boolean r1 = r13.has(r0)     // Catch: org.json.JSONException -> Lb0
                if (r1 == 0) goto Lb0
                java.lang.Object r13 = r13.get(r0)     // Catch: org.json.JSONException -> Lb0
                java.lang.Integer r13 = (java.lang.Integer) r13     // Catch: org.json.JSONException -> Lb0
                r9.f62969a = r13     // Catch: org.json.JSONException -> Lb0
                goto Lb0
            Laf:
                r3 = r7
            Lb0:
                if (r3 == 0) goto Ld6
                bh.h r13 = r6.b()
                r12.f36165d = r5
                r12.f36162a = r8
                r12.f36163b = r9
                r0 = 1
                r12.f36164c = r0
                O2.e$a<java.lang.Boolean> r0 = p041bh.h.f36191c
                java.lang.Object r13 = r13.c(r0, r3, r12)
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                if (r13 != r0) goto Lca
                goto Lcc
            Lca:
                kotlin.Unit r13 = kotlin.Unit.f62964a
            Lcc:
                if (r13 != r4) goto Ld0
                goto L19f
            Ld0:
                r2 = r5
                r1 = r8
                r0 = r9
            Ld3:
                r8 = r1
                r1 = r2
                goto Ld8
            Ld6:
                r1 = r5
                r0 = r9
            Ld8:
                T r13 = r8.f62969a
                java.lang.Integer r13 = (java.lang.Integer) r13
                if (r13 == 0) goto L100
                bh.h r13 = r6.b()
                T r2 = r8.f62969a
                java.lang.Integer r2 = (java.lang.Integer) r2
                r12.f36165d = r1
                r12.f36162a = r0
                r12.f36163b = r7
                r3 = 2
                r12.f36164c = r3
                O2.e$a<java.lang.Integer> r3 = p041bh.h.f36193e
                java.lang.Object r13 = r13.c(r3, r2, r12)
                fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
                if (r13 != r2) goto Lfa
                goto Lfc
            Lfa:
                kotlin.Unit r13 = kotlin.Unit.f62964a
            Lfc:
                if (r13 != r4) goto L100
                goto L19f
            L100:
                T r13 = r1.f62969a
                java.lang.Double r13 = (java.lang.Double) r13
                if (r13 == 0) goto L128
                bh.h r13 = r6.b()
                T r1 = r1.f62969a
                java.lang.Double r1 = (java.lang.Double) r1
                r12.f36165d = r0
                r12.f36162a = r7
                r12.f36163b = r7
                r2 = 3
                r12.f36164c = r2
                O2.e$a<java.lang.Double> r2 = p041bh.h.f36192d
                java.lang.Object r13 = r13.c(r2, r1, r12)
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                if (r13 != r1) goto L122
                goto L124
            L122:
                kotlin.Unit r13 = kotlin.Unit.f62964a
            L124:
                if (r13 != r4) goto L128
                goto L19f
            L128:
                T r13 = r0.f62969a
                java.lang.Integer r13 = (java.lang.Integer) r13
                if (r13 == 0) goto L152
                bh.h r13 = r6.b()
                T r0 = r0.f62969a
                java.lang.Integer r0 = (java.lang.Integer) r0
                r12.f36165d = r7
                r12.f36162a = r7
                r12.f36163b = r7
                r1 = 4
                r12.f36164c = r1
                O2.e$a<java.lang.Integer> r1 = p041bh.h.f36194f
                java.lang.Object r13 = r13.c(r1, r0, r12)
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                if (r13 != r0) goto L14a
                goto L14c
            L14a:
                kotlin.Unit r13 = kotlin.Unit.f62964a
            L14c:
                if (r13 != r4) goto L14f
                goto L19f
            L14f:
                kotlin.Unit r13 = kotlin.Unit.f62964a
                goto L153
            L152:
                r13 = r7
            L153:
                if (r13 != 0) goto L17a
                bh.h r13 = r6.b()
                java.lang.Integer r0 = new java.lang.Integer
                r1 = 86400(0x15180, float:1.21072E-40)
                r0.<init>(r1)
                r12.f36165d = r7
                r12.f36162a = r7
                r12.f36163b = r7
                r1 = 5
                r12.f36164c = r1
                O2.e$a<java.lang.Integer> r1 = p041bh.h.f36194f
                java.lang.Object r13 = r13.c(r1, r0, r12)
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                if (r13 != r0) goto L175
                goto L177
            L175:
                kotlin.Unit r13 = kotlin.Unit.f62964a
            L177:
                if (r13 != r4) goto L17a
                goto L19f
            L17a:
                bh.h r13 = r6.b()
                long r0 = java.lang.System.currentTimeMillis()
                java.lang.Long r2 = new java.lang.Long
                r2.<init>(r0)
                r12.f36165d = r7
                r12.f36162a = r7
                r12.f36163b = r7
                r0 = 6
                r12.f36164c = r0
                O2.e$a<java.lang.Long> r0 = p041bh.h.f36195g
                java.lang.Object r12 = r13.c(r0, r2, r12)
                fi.a r13 = p129fi.a.COROUTINE_SUSPENDED
                if (r12 != r13) goto L19b
                goto L19d
            L19b:
                kotlin.Unit r12 = kotlin.Unit.f62964a
            L19d:
                if (r12 != r4) goto L1a0
            L19f:
                return r4
            L1a0:
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.google.firebase.sessions.settings.RemoteSettings$updateSettings$2$2", f = "RemoteSettings.kt", l = {}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<java.lang.String, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f36167a;

        public c() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                bh.b$c r1 = new bh.b$c
                r0 = 2
                r1.<init>(r0, r3)
                r1.f36167a = r2
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(java.lang.String r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                java.lang.String r1 = (java.lang.String) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                bh.b$c r0 = (bh.b.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                java.lang.Object r1 = r1.f36167a
                java.lang.String r1 = (java.lang.String) r1
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    public b(p108ei.e r1, Qg.g r2, Zg.C2810b r3, p041bh.d r4, K2.InterfaceC1581i r5) {
            r0 = this;
            r0.<init>()
            r0.f36152a = r1
            r0.f36153b = r2
            r0.f36154c = r4
            bh.a r1 = new bh.a
            r2 = 0
            r1.<init>(r5, r2)
            ai.t r1 = p020ai.l.b(r1)
            r0.f36155d = r1
            Zj.c r1 = Zj.d.a()
            r0.f36156e = r1
            return
    }

    public static java.lang.String c(java.lang.String r2) {
            java.lang.String r0 = "/"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            java.lang.String r1 = "compile(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.util.regex.Matcher r2 = r0.matcher(r2)
            java.lang.String r0 = ""
            java.lang.String r2 = r2.replaceAll(r0)
            java.lang.String r0 = "replaceAll(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            return r2
    }

    public final java.lang.Boolean a() {
            r0 = this;
            bh.h r0 = r0.b()
            bh.e r0 = r0.f36197b
            if (r0 == 0) goto Lb
            java.lang.Boolean r0 = r0.f36176a
            return r0
        Lb:
            java.lang.String r0 = "sessionConfigs"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    public final p041bh.h b() {
            r0 = this;
            ai.t r0 = r0.f36155d
            java.lang.Object r0 = r0.getValue()
            bh.h r0 = (p041bh.h) r0
            return r0
    }

    public final java.lang.Object d(kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
            r14 = this;
            boolean r0 = r15 instanceof bh.b.a
            if (r0 == 0) goto L13
            r0 = r15
            bh.b$a r0 = (bh.b.a) r0
            int r1 = r0.f36161e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f36161e = r1
            goto L1a
        L13:
            bh.b$a r0 = new bh.b$a
            gi.c r15 = (p150gi.c) r15
            r0.<init>(r14, r15)
        L1a:
            java.lang.Object r15 = r0.f36159c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f36161e
            r3 = 3
            r4 = 1
            r5 = 2
            r6 = 0
            if (r2 == 0) goto L58
            if (r2 == r4) goto L4c
            if (r2 == r5) goto L41
            if (r2 != r3) goto L39
            java.lang.Object r14 = r0.f36157a
            Zj.a r14 = (Zj.a) r14
            p020ai.r.b(r15)     // Catch: java.lang.Throwable -> L35
            goto L13f
        L35:
            r0 = move-exception
            r15 = r0
            goto L147
        L39:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L41:
            Zj.a r14 = r0.f36158b
            java.lang.Object r2 = r0.f36157a
            bh.b r2 = (p041bh.b) r2
            p020ai.r.b(r15)     // Catch: java.lang.Throwable -> L35
            goto Lab
        L4c:
            Zj.a r14 = r0.f36158b
            java.lang.Object r2 = r0.f36157a
            bh.b r2 = (p041bh.b) r2
            p020ai.r.b(r15)
            r15 = r14
            r14 = r2
            goto L7e
        L58:
            p020ai.r.b(r15)
            Zj.c r15 = r14.f36156e
            boolean r2 = r15.e()
            if (r2 != 0) goto L70
            bh.h r2 = r14.b()
            boolean r2 = r2.b()
            if (r2 != 0) goto L70
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
        L70:
            r0.f36157a = r14
            r0.f36158b = r15
            r0.f36161e = r4
            java.lang.Object r2 = r15.a(r0)
            if (r2 != r1) goto L7e
            goto L13e
        L7e:
            bh.h r2 = r14.b()     // Catch: java.lang.Throwable -> L8e
            boolean r2 = r2.b()     // Catch: java.lang.Throwable -> L8e
            if (r2 != 0) goto L95
            kotlin.Unit r14 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L8e
            r15.b(r6)
            return r14
        L8e:
            r0 = move-exception
            r14 = r0
            r13 = r15
            r15 = r14
            r14 = r13
            goto L147
        L95:
            Zg.o$a r2 = Zg.o.f28533c     // Catch: java.lang.Throwable -> L8e
            Qg.g r4 = r14.f36153b     // Catch: java.lang.Throwable -> L8e
            r0.f36157a = r14     // Catch: java.lang.Throwable -> L8e
            r0.f36158b = r15     // Catch: java.lang.Throwable -> L8e
            r0.f36161e = r5     // Catch: java.lang.Throwable -> L8e
            java.lang.Object r2 = r2.a(r4, r0)     // Catch: java.lang.Throwable -> L8e
            if (r2 != r1) goto La7
            goto L13e
        La7:
            r13 = r2
            r2 = r14
            r14 = r15
            r15 = r13
        Lab:
            Zg.o r15 = (Zg.o) r15     // Catch: java.lang.Throwable -> L35
            java.lang.String r15 = r15.f28534a     // Catch: java.lang.Throwable -> L35
            java.lang.String r4 = ""
            boolean r4 = r15.equals(r4)     // Catch: java.lang.Throwable -> L35
            if (r4 == 0) goto Lbd
            kotlin.Unit r15 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L35
            r14.b(r6)
            return r15
        Lbd:
            java.lang.String r4 = "X-Crashlytics-Installation-ID"
            kotlin.Pair r7 = new kotlin.Pair     // Catch: java.lang.Throwable -> L35
            r7.<init>(r4, r15)     // Catch: java.lang.Throwable -> L35
            java.lang.String r15 = "X-Crashlytics-Device-Model"
            java.lang.String r4 = "%s/%s"
            java.lang.String r8 = android.os.Build.MANUFACTURER     // Catch: java.lang.Throwable -> L35
            java.lang.String r9 = android.os.Build.MODEL     // Catch: java.lang.Throwable -> L35
            java.lang.Object[] r8 = new java.lang.Object[]{r8, r9}     // Catch: java.lang.Throwable -> L35
            java.lang.Object[] r8 = java.util.Arrays.copyOf(r8, r5)     // Catch: java.lang.Throwable -> L35
            java.lang.String r4 = java.lang.String.format(r4, r8)     // Catch: java.lang.Throwable -> L35
            r2.getClass()     // Catch: java.lang.Throwable -> L35
            java.lang.String r4 = c(r4)     // Catch: java.lang.Throwable -> L35
            kotlin.Pair r8 = new kotlin.Pair     // Catch: java.lang.Throwable -> L35
            r8.<init>(r15, r4)     // Catch: java.lang.Throwable -> L35
            java.lang.String r15 = "X-Crashlytics-OS-Build-Version"
            java.lang.String r4 = android.os.Build.VERSION.INCREMENTAL     // Catch: java.lang.Throwable -> L35
            java.lang.String r9 = "INCREMENTAL"
            kotlin.jvm.internal.l.f(r4, r9)     // Catch: java.lang.Throwable -> L35
            java.lang.String r4 = c(r4)     // Catch: java.lang.Throwable -> L35
            kotlin.Pair r9 = new kotlin.Pair     // Catch: java.lang.Throwable -> L35
            r9.<init>(r15, r4)     // Catch: java.lang.Throwable -> L35
            java.lang.String r15 = "X-Crashlytics-OS-Display-Version"
            java.lang.String r4 = android.os.Build.VERSION.RELEASE     // Catch: java.lang.Throwable -> L35
            java.lang.String r10 = "RELEASE"
            kotlin.jvm.internal.l.f(r4, r10)     // Catch: java.lang.Throwable -> L35
            java.lang.String r4 = c(r4)     // Catch: java.lang.Throwable -> L35
            kotlin.Pair r10 = new kotlin.Pair     // Catch: java.lang.Throwable -> L35
            r10.<init>(r15, r4)     // Catch: java.lang.Throwable -> L35
            java.lang.String r15 = "X-Crashlytics-API-Client-Version"
            java.lang.String r4 = "2.0.9"
            kotlin.Pair r11 = new kotlin.Pair     // Catch: java.lang.Throwable -> L35
            r11.<init>(r15, r4)     // Catch: java.lang.Throwable -> L35
            kotlin.Pair[] r15 = new kotlin.Pair[]{r7, r8, r9, r10, r11}     // Catch: java.lang.Throwable -> L35
            java.util.Map r9 = p042bi.H.s(r15)     // Catch: java.lang.Throwable -> L35
            bh.d r8 = r2.f36154c     // Catch: java.lang.Throwable -> L35
            bh.b$b r10 = new bh.b$b     // Catch: java.lang.Throwable -> L35
            r10.<init>(r2, r6)     // Catch: java.lang.Throwable -> L35
            bh.b$c r11 = new bh.b$c     // Catch: java.lang.Throwable -> L35
            r11.<init>(r5, r6)     // Catch: java.lang.Throwable -> L35
            r0.f36157a = r14     // Catch: java.lang.Throwable -> L35
            r0.f36158b = r6     // Catch: java.lang.Throwable -> L35
            r0.f36161e = r3     // Catch: java.lang.Throwable -> L35
            bh.c r7 = new bh.c     // Catch: java.lang.Throwable -> L35
            r12 = 0
            r7.<init>(r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L35
            ei.e r15 = r8.f36174b     // Catch: java.lang.Throwable -> L35
            java.lang.Object r15 = Nj.C1699g.f(r15, r7, r0)     // Catch: java.lang.Throwable -> L35
            if (r15 != r1) goto L13a
            goto L13c
        L13a:
            kotlin.Unit r15 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L35
        L13c:
            if (r15 != r1) goto L13f
        L13e:
            return r1
        L13f:
            kotlin.Unit r15 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L35
            r14.b(r6)
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
        L147:
            r14.b(r6)
            throw r15
    }
}
