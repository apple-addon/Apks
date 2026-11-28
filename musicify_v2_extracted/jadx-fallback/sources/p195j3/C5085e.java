package p195j3;

/* JADX INFO: renamed from: j3.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.session.IdleEventBroadcastReceiverKt$observeIdleEvents$2", f = "IdleEventBroadcastReceiver.kt", l = {81}, m = "invokeSuspend", v = 1)
public final class C5085e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<java.lang.Object>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f60052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f60053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.glance.session.SessionWorker.d.b f60054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.glance.session.SessionWorker.d.a f60055e;

    /* JADX INFO: renamed from: j3.e$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.glance.session.IdleEventBroadcastReceiverKt$observeIdleEvents$2$idleReceiver$1$1", f = "IdleEventBroadcastReceiver.kt", l = {77}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60056a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.glance.session.SessionWorker.d.a f60057b;

        public a(androidx.glance.session.SessionWorker.d.a r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                r0.f60057b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                j3.e$a r1 = new j3.e$a
                androidx.glance.session.SessionWorker$d$a r0 = r0.f60057b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                j3.e$a r0 = (p195j3.C5085e.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f60056a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L23
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f60056a = r2
                androidx.glance.session.SessionWorker$d$a r4 = r3.f60057b
                java.lang.Object r3 = r4.invoke(r3)
                if (r3 != r0) goto L23
                return r0
            L23:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public C5085e(android.content.Context r1, androidx.glance.session.SessionWorker.d.b r2, androidx.glance.session.SessionWorker.d.a r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.f60053c = r1
            r0.f60054d = r2
            r0.f60055e = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            j3.e r0 = new j3.e
            androidx.glance.session.SessionWorker$d$b r1 = r3.f60054d
            androidx.glance.session.SessionWorker$d$a r2 = r3.f60055e
            android.content.Context r3 = r3.f60053c
            r0.<init>(r3, r1, r2, r5)
            r0.f60052b = r4
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<java.lang.Object> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            j3.e r0 = (p195j3.C5085e) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f60051a
            r2 = 1
            android.content.Context r3 = r7.f60053c
            if (r1 == 0) goto L1d
            if (r1 != r2) goto L15
            java.lang.Object r7 = r7.f60052b
            j3.d r7 = (p195j3.C5084d) r7
            p020ai.r.b(r8)     // Catch: java.lang.Throwable -> L13
            goto L47
        L13:
            r8 = move-exception
            goto L4d
        L15:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1d:
            p020ai.r.b(r8)
            java.lang.Object r8 = r7.f60052b
            Nj.G r8 = (Nj.G) r8
            j3.d r1 = new j3.d
            com.apple.android.music.profiles.E r4 = new com.apple.android.music.profiles.E
            androidx.glance.session.SessionWorker$d$a r5 = r7.f60055e
            r6 = 1
            r4.<init>(r8, r6, r5)
            r1.<init>(r4)
            android.content.IntentFilter r8 = p195j3.C5084d.f60049c
            r3.registerReceiver(r1, r8)
            r1.a(r3)     // Catch: java.lang.Throwable -> L4b
            androidx.glance.session.SessionWorker$d$b r8 = r7.f60054d     // Catch: java.lang.Throwable -> L4b
            r7.f60052b = r1     // Catch: java.lang.Throwable -> L4b
            r7.f60051a = r2     // Catch: java.lang.Throwable -> L4b
            java.lang.Object r8 = r8.invoke(r7)     // Catch: java.lang.Throwable -> L4b
            if (r8 != r0) goto L46
            return r0
        L46:
            r7 = r1
        L47:
            r3.unregisterReceiver(r7)
            return r8
        L4b:
            r8 = move-exception
            r7 = r1
        L4d:
            r3.unregisterReceiver(r7)
            throw r8
    }
}
