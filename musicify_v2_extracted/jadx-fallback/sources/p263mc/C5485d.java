package p263mc;

/* JADX INFO: renamed from: mc.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.widget.BaseConfigurableWidgetRepository$refreshDataSource$job$1", f = "BaseConfigurableWidgetRepository.kt", l = {138, 142, 144}, m = "invokeSuspend")
public final class C5485d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.String f65349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f65350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f65351c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p263mc.AbstractC5489h f65352d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Sb.C2307w1 f65353e;

    public C5485d(int r1, p263mc.AbstractC5489h r2, Sb.C2307w1 r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.f65351c = r1
            r0.f65352d = r2
            r0.f65353e = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            mc.d r3 = new mc.d
            Sb.w1 r0 = r2.f65353e
            int r1 = r2.f65351c
            mc.h r2 = r2.f65352d
            r3.<init>(r1, r2, r0, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            mc.d r0 = (p263mc.C5485d) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            r8 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r8.f65350b
            Sb.w1 r2 = r8.f65353e
            r3 = 3
            r4 = 2
            r5 = 1
            int r6 = r8.f65351c
            mc.h r7 = r8.f65352d
            if (r1 == 0) goto L32
            if (r1 == r5) goto L2e
            if (r1 == r4) goto L28
            if (r1 != r3) goto L20
            p020ai.r.b(r9)     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1d
            goto L82
        L1a:
            r8 = move-exception
            goto L92
        L1d:
            r8 = move-exception
            goto L86
        L20:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L28:
            java.lang.String r1 = r8.f65349a
            p020ai.r.b(r9)     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1d
            goto L74
        L2e:
            p020ai.r.b(r9)     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1d
            goto L4d
        L32:
            p020ai.r.b(r9)
            com.apple.android.music.AppleMusicApplication r9 = com.apple.android.music.AppleMusicApplication.f37873Q     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1d
            android.content.Context r9 = com.apple.android.music.AppleMusicApplication.a.a()     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1d
            Z2.j0 r1 = new Z2.j0     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1d
            r1.<init>(r9)     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1d
            Z2.i r1 = r1.c(r6)     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1d
            r8.f65350b = r5     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1d
            java.lang.Object r9 = p287ni.a.g(r9, r1, r8)     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1d
            if (r9 != r0) goto L4d
            goto L81
        L4d:
            O2.e r9 = (O2.e) r9     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1d
            O2.e$a r1 = r7.d()     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1d
            java.lang.Object r9 = r9.c(r1)     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1d
            java.lang.String r9 = (java.lang.String) r9     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1d
            if (r9 == 0) goto L64
            boolean r1 = Gj.A.Q(r9)     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1d
            if (r1 == 0) goto L62
            goto L64
        L62:
            r1 = r9
            goto L69
        L64:
            java.lang.String r9 = r7.h(r6)     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1d
            goto L62
        L69:
            r8.f65349a = r1     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1d
            r8.f65350b = r4     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1d
            java.lang.Object r9 = r7.f(r1, r8)     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1d
            if (r9 != r0) goto L74
            goto L81
        L74:
            com.apple.android.music.mediaapi.models.MediaEntity r9 = (com.apple.android.music.mediaapi.models.MediaEntity) r9     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1d
            r4 = 0
            r8.f65349a = r4     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1d
            r8.f65350b = r3     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1d
            java.lang.Object r8 = r7.i(r6, r1, r9, r8)     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1d
            if (r8 != r0) goto L82
        L81:
            return r0
        L82:
            r2.invoke()
            goto L8e
        L86:
            boolean r9 = r8 instanceof java.util.concurrent.CancellationException     // Catch: java.lang.Throwable -> L1a
            if (r9 != 0) goto L91
            r7.getClass()     // Catch: java.lang.Throwable -> L1a
            goto L82
        L8e:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L91:
            throw r8     // Catch: java.lang.Throwable -> L1a
        L92:
            r2.invoke()
            throw r8
    }
}
