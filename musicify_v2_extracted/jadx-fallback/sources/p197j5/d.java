package p197j5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1", f = "DBUtil.android.kt", l = {56, 57, 59, 60}, m = "invokeSuspend")
public final class d extends p150gi.i implements p308oi.p<androidx.room.G, kotlin.coroutines.Continuation<java.lang.Object>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.room.G.a f60182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f60183b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f60184c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f60185d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f60186e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.room.w f60187f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p308oi.l f60188g;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1$1", f = "DBUtil.android.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<androidx.room.F<java.lang.Object>, kotlin.coroutines.Continuation<java.lang.Object>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f60189a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.l f60190b;

        public a(p308oi.l r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                r0.f60190b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                j5.d$a r0 = new j5.d$a
                oi.l r1 = r1.f60190b
                r0.<init>(r1, r3)
                r0.f60189a = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(androidx.room.F<java.lang.Object> r1, kotlin.coroutines.Continuation<java.lang.Object> r2) {
                r0 = this;
                androidx.room.F r1 = (androidx.room.F) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                j5.d$a r0 = (j5.d.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                java.lang.Object r2 = r1.f60189a
                androidx.room.F r2 = (androidx.room.F) r2
                java.lang.String r0 = "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor"
                kotlin.jvm.internal.l.e(r2, r0)
                f5.n r2 = (p116f5.n) r2
                o5.a r2 = r2.d()
                oi.l r1 = r1.f60190b
                java.lang.Object r1 = r1.invoke(r2)
                return r1
        }
    }

    public d(androidx.room.w r1, kotlin.coroutines.Continuation r2, p308oi.l r3, boolean r4, boolean r5) {
            r0 = this;
            r0.f60185d = r4
            r0.f60186e = r5
            r0.f60187f = r1
            r0.f60188g = r3
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            j5.d r0 = new j5.d
            boolean r4 = r6.f60185d
            boolean r5 = r6.f60186e
            androidx.room.w r1 = r6.f60187f
            oi.l r3 = r6.f60188g
            r2 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            r0.f60184c = r7
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(androidx.room.G r1, kotlin.coroutines.Continuation<java.lang.Object> r2) {
            r0 = this;
            androidx.room.G r1 = (androidx.room.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            j5.d r0 = (p197j5.d) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            r10 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r10.f60183b
            oi.l r2 = r10.f60188g
            androidx.room.w r3 = r10.f60187f
            boolean r4 = r10.f60186e
            r5 = 4
            r6 = 3
            r7 = 2
            r8 = 1
            if (r1 == 0) goto L44
            if (r1 == r8) goto L3a
            if (r1 == r7) goto L30
            if (r1 == r6) goto L27
            if (r1 != r5) goto L1f
            java.lang.Object r10 = r10.f60184c
            p020ai.r.b(r11)
            goto Lae
        L1f:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L27:
            java.lang.Object r1 = r10.f60184c
            androidx.room.G r1 = (androidx.room.G) r1
            p020ai.r.b(r11)
            goto L9e
        L30:
            androidx.room.G$a r1 = r10.f60182a
            java.lang.Object r7 = r10.f60184c
            androidx.room.G r7 = (androidx.room.G) r7
            p020ai.r.b(r11)
            goto L82
        L3a:
            androidx.room.G$a r1 = r10.f60182a
            java.lang.Object r8 = r10.f60184c
            androidx.room.G r8 = (androidx.room.G) r8
            p020ai.r.b(r11)
            goto L68
        L44:
            p020ai.r.b(r11)
            java.lang.Object r11 = r10.f60184c
            androidx.room.G r11 = (androidx.room.G) r11
            boolean r1 = r10.f60185d
            if (r1 == 0) goto Lc5
            if (r4 == 0) goto L54
            androidx.room.G$a r1 = androidx.room.G.a.DEFERRED
            goto L56
        L54:
            androidx.room.G$a r1 = androidx.room.G.a.IMMEDIATE
        L56:
            if (r4 != 0) goto L88
            r10.f60184c = r11
            r10.f60182a = r1
            r10.f60183b = r8
            java.lang.Object r8 = r11.b(r10)
            if (r8 != r0) goto L65
            goto Laa
        L65:
            r9 = r8
            r8 = r11
            r11 = r9
        L68:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 != 0) goto L85
            androidx.room.j r11 = r3.getInvalidationTracker()
            r10.f60184c = r8
            r10.f60182a = r1
            r10.f60183b = r7
            java.lang.Object r11 = r11.c(r10)
            if (r11 != r0) goto L81
            goto Laa
        L81:
            r7 = r8
        L82:
            r11 = r1
            r1 = r7
            goto L8b
        L85:
            r11 = r1
            r1 = r8
            goto L8b
        L88:
            r9 = r1
            r1 = r11
            r11 = r9
        L8b:
            j5.d$a r7 = new j5.d$a
            r8 = 0
            r7.<init>(r2, r8)
            r10.f60184c = r1
            r10.f60182a = r8
            r10.f60183b = r6
            java.lang.Object r11 = r1.a(r11, r7, r10)
            if (r11 != r0) goto L9e
            goto Laa
        L9e:
            if (r4 != 0) goto Lc4
            r10.f60184c = r11
            r10.f60183b = r5
            java.lang.Object r10 = r1.b(r10)
            if (r10 != r0) goto Lab
        Laa:
            return r0
        Lab:
            r9 = r11
            r11 = r10
            r10 = r9
        Lae:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 != 0) goto Lc3
            androidx.room.j r11 = r3.getInvalidationTracker()
            Sa.s r0 = r11.f33757g
            androidx.room.I r1 = r11.f33753c
            Sa.r r11 = r11.f33756f
            r1.e(r11, r0)
        Lc3:
            return r10
        Lc4:
            return r11
        Lc5:
            java.lang.String r10 = "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor"
            kotlin.jvm.internal.l.e(r11, r10)
            f5.n r11 = (p116f5.n) r11
            o5.a r10 = r11.d()
            java.lang.Object r10 = r2.invoke(r10)
            return r10
    }
}
