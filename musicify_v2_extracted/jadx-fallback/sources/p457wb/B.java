package p457wb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.protocolactions.ShowDialogAction$execute$2$1$1$1", f = "ShowDialogAction.kt", l = {84}, m = "invokeSuspend")
public final class B extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f82212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p496yb.d f82213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p476xb.a f82214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Nj.C1709l f82215d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p457wb.A f82216e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Nj.C1725t0 f82217f;

    public B(p496yb.d r1, p476xb.a r2, Nj.C1709l r3, p457wb.A r4, Nj.C1725t0 r5, kotlin.coroutines.Continuation r6) {
            r0 = this;
            r0.f82213b = r1
            r0.f82214c = r2
            r0.f82215d = r3
            r0.f82216e = r4
            r0.f82217f = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            wb.B r0 = new wb.B
            Nj.t0 r5 = r7.f82217f
            Nj.l r3 = r7.f82215d
            yb.d r1 = r7.f82213b
            xb.a r2 = r7.f82214c
            wb.A r4 = r7.f82216e
            r6 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            wb.B r0 = (p457wb.B) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f82212a
            Nj.l r2 = r5.f82215d
            r3 = 1
            wb.A r4 = r5.f82216e
            if (r1 == 0) goto L1b
            if (r1 != r3) goto L13
            p020ai.r.b(r6)     // Catch: java.lang.Exception -> L11
            goto L35
        L11:
            r6 = move-exception
            goto L4b
        L13:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1b:
            p020ai.r.b(r6)
            yb.d r6 = r5.f82213b     // Catch: java.lang.Exception -> L11
            yb.b r6 = r6.f85200a     // Catch: java.lang.Exception -> L11
            if (r6 == 0) goto L27
            xb.d r6 = r6.f85188b     // Catch: java.lang.Exception -> L11
            goto L28
        L27:
            r6 = 0
        L28:
            if (r6 == 0) goto L39
            xb.a r1 = r5.f82214c     // Catch: java.lang.Exception -> L11
            r5.f82212a = r3     // Catch: java.lang.Exception -> L11
            java.lang.Object r6 = r6.a(r1, r5)     // Catch: java.lang.Exception -> L11
            if (r6 != r0) goto L35
            return r0
        L35:
            xb.d$a r6 = (xb.d.a) r6     // Catch: java.lang.Exception -> L11
            if (r6 != 0) goto L3b
        L39:
            xb.d$a r6 = xb.d.a.Success     // Catch: java.lang.Exception -> L11
        L3b:
            boolean r0 = r2.w()     // Catch: java.lang.Exception -> L11
            if (r0 != 0) goto L45
            r2.resumeWith(r6)     // Catch: java.lang.Exception -> L11
            goto L61
        L45:
            java.lang.String r6 = r4.f82211b     // Catch: java.lang.Exception -> L11
            java.lang.Thread.dumpStack()     // Catch: java.lang.Exception -> L11
            goto L61
        L4b:
            java.lang.String r0 = r4.f82211b
            r6.toString()
            boolean r0 = r2.w()
            if (r0 != 0) goto L5e
            ai.q$a r6 = p020ai.r.a(r6)
            r2.resumeWith(r6)
            goto L61
        L5e:
            java.lang.Thread.dumpStack()
        L61:
            Nj.t0 r5 = r5.f82217f
            r5.z0()
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
