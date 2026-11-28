package Z2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.appwidget.CoroutineBroadcastReceiverKt$goAsync$2", f = "CoroutineBroadcastReceiver.kt", l = {54}, m = "invokeSuspend", v = 1)
public final class J extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f27650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Uj.C2505d f27651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ android.content.BroadcastReceiver.PendingResult f27652c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f27653d;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.glance.appwidget.CoroutineBroadcastReceiverKt$goAsync$2$1", f = "CoroutineBroadcastReceiver.kt", l = {54}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f27654a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f27655b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p150gi.i f27656c;

        public a(p308oi.p<? super Nj.G, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r1, kotlin.coroutines.Continuation<? super Z2.J.a> r2) {
                r0 = this;
                gi.i r1 = (p150gi.i) r1
                r0.f27656c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                Z2.J$a r0 = new Z2.J$a
                gi.i r1 = r1.f27656c
                r0.<init>(r1, r3)
                r0.f27655b = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Z2.J$a r0 = (Z2.J.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f27654a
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
                java.lang.Object r4 = r3.f27655b
                Nj.G r4 = (Nj.G) r4
                r3.f27654a = r2
                gi.i r1 = r3.f27656c
                java.lang.Object r3 = r1.invoke(r4, r3)
                if (r3 != r0) goto L27
                return r0
            L27:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public J(Uj.C2505d r1, android.content.BroadcastReceiver.PendingResult r2, p308oi.p r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.f27651b = r1
            r0.f27652c = r2
            gi.i r3 = (p150gi.i) r3
            r0.f27653d = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            Z2.J r3 = new Z2.J
            gi.i r0 = r2.f27653d
            Uj.d r1 = r2.f27651b
            android.content.BroadcastReceiver$PendingResult r2 = r2.f27652c
            r3.<init>(r1, r2, r0, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Z2.J r0 = (Z2.J) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f27650a
            Uj.d r2 = r6.f27651b
            r3 = 0
            android.content.BroadcastReceiver$PendingResult r4 = r6.f27652c
            r5 = 1
            if (r1 == 0) goto L1c
            if (r1 != r5) goto L14
            p020ai.r.b(r7)     // Catch: java.lang.Throwable -> L12
            goto L2f
        L12:
            r6 = move-exception
            goto L35
        L14:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1c:
            p020ai.r.b(r7)
            Z2.J$a r7 = new Z2.J$a     // Catch: java.lang.Throwable -> L12
            gi.i r1 = r6.f27653d     // Catch: java.lang.Throwable -> L12
            r7.<init>(r1, r3)     // Catch: java.lang.Throwable -> L12
            r6.f27650a = r5     // Catch: java.lang.Throwable -> L12
            java.lang.Object r6 = Nj.H.e(r7, r6)     // Catch: java.lang.Throwable -> L12
            if (r6 != r0) goto L2f
            return r0
        L2f:
            kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L12
        L31:
            Nj.H.d(r2, r3)     // Catch: java.lang.Throwable -> L5a
            goto L50
        L35:
            boolean r7 = r6 instanceof java.util.concurrent.CancellationException     // Catch: java.lang.Throwable -> L42
            if (r7 == 0) goto L44
            java.lang.Throwable r7 = r6.getCause()     // Catch: java.lang.Throwable -> L42
            if (r7 != 0) goto L44
            kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L42
            goto L31
        L42:
            r6 = move-exception
            goto L56
        L44:
            java.lang.String r7 = "GlanceAppWidget"
            java.lang.String r0 = "BroadcastReceiver execution failed"
            int r6 = android.util.Log.e(r7, r0, r6)     // Catch: java.lang.Throwable -> L42
            Nj.K.c(r6)     // Catch: java.lang.Throwable -> L42
            goto L31
        L50:
            r4.finish()     // Catch: java.lang.IllegalStateException -> L53
        L53:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L56:
            Nj.H.d(r2, r3)     // Catch: java.lang.Throwable -> L5a
            throw r6     // Catch: java.lang.Throwable -> L5a
        L5a:
            r6 = move-exception
            r4.finish()     // Catch: java.lang.IllegalStateException -> L5e
        L5e:
            throw r6
    }
}
