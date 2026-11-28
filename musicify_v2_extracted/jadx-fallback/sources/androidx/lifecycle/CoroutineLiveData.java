package androidx.lifecycle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002BO\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u00122\u0010\r\u001a.\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0007j\b\u0012\u0004\u0012\u00028\u0000`\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001e\u0010\u0015\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0080@¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0018\u001a\u00020\nH\u0080@¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u001b\u0010\u001aR\u001e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, d2 = {"Landroidx/lifecycle/CoroutineLiveData;", "T", "Landroidx/lifecycle/MediatorLiveData;", "Lei/e;", "context", "", "timeoutInMs", "Lkotlin/Function2;", "Landroidx/lifecycle/I;", "Lkotlin/coroutines/Continuation;", "", "", "Landroidx/lifecycle/Block;", "block", "<init>", "(Lei/e;JLoi/p;)V", "Landroidx/lifecycle/H;", "source", "LNj/a0;", "emitSource$lifecycle_livedata", "(Landroidx/lifecycle/H;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "emitSource", "clearSource$lifecycle_livedata", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearSource", "onActive", "()V", "onInactive", "Landroidx/lifecycle/c;", "blockRunner", "Landroidx/lifecycle/c;", "Landroidx/lifecycle/j;", "emittedSource", "Landroidx/lifecycle/j;", "lifecycle-livedata"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CoroutineLiveData<T> extends androidx.lifecycle.MediatorLiveData<T> {
    private androidx.lifecycle.C2905c<T> blockRunner;
    private androidx.lifecycle.C2912j emittedSource;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.lifecycle.CoroutineLiveData", f = "CoroutineLiveData.kt", l = {228}, m = "clearSource$lifecycle_livedata", v = 1)
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f31422a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.lifecycle.CoroutineLiveData<T> f31423b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f31424c;

        public a(androidx.lifecycle.CoroutineLiveData<T> r1, kotlin.coroutines.Continuation<? super androidx.lifecycle.CoroutineLiveData.a> r2) {
                r0 = this;
                r0.f31423b = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f31422a = r2
                int r2 = r1.f31424c
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f31424c = r2
                androidx.lifecycle.CoroutineLiveData<T> r2 = r1.f31423b
                java.lang.Object r1 = r2.clearSource$lifecycle_livedata(r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.lifecycle.CoroutineLiveData", f = "CoroutineLiveData.kt", l = {221, 222}, m = "emitSource$lifecycle_livedata", v = 1)
    public static final class b extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public androidx.lifecycle.H f31425a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f31426b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ androidx.lifecycle.CoroutineLiveData<T> f31427c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f31428d;

        public b(androidx.lifecycle.CoroutineLiveData<T> r1, kotlin.coroutines.Continuation<? super androidx.lifecycle.CoroutineLiveData.b> r2) {
                r0 = this;
                r0.f31427c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f31426b = r2
                int r2 = r1.f31428d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f31428d = r2
                androidx.lifecycle.CoroutineLiveData<T> r2 = r1.f31427c
                r0 = 0
                java.lang.Object r1 = r2.emitSource$lifecycle_livedata(r0, r1)
                return r1
        }
    }

    public CoroutineLiveData(p108ei.e r8, long r9, p308oi.p<? super androidx.lifecycle.I<T>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r11) {
            r7 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "block"
            kotlin.jvm.internal.l.g(r11, r0)
            r7.<init>()
            Nj.r0$a r0 = Nj.InterfaceC1721r0.a.f13653a
            ei.e$a r0 = r8.get(r0)
            Nj.r0 r0 = (Nj.InterfaceC1721r0) r0
            Nj.L0 r1 = new Nj.L0
            r1.<init>(r0)
            Xj.c r0 = Nj.Y.f13596a
            Oj.e r0 = Uj.q.f22955a
            Oj.e r0 = r0.z0()
            ei.e r8 = r0.plus(r8)
            ei.e r8 = r8.plus(r1)
            Uj.d r5 = Nj.H.a(r8)
            androidx.lifecycle.c r0 = new androidx.lifecycle.c
            I.s0 r6 = new I.s0
            r8 = 1
            r6.<init>(r7, r8)
            r1 = r7
            r3 = r9
            r2 = r11
            r0.<init>(r1, r2, r3, r5, r6)
            r1.blockRunner = r0
            return
    }

    public /* synthetic */ CoroutineLiveData(p108ei.e r1, long r2, p308oi.p r4, int r5, kotlin.jvm.internal.C5263g r6) {
            r0 = this;
            r6 = r5 & 1
            if (r6 == 0) goto L6
            ei.f r1 = p108ei.f.f57341a
        L6:
            r5 = r5 & 2
            if (r5 == 0) goto Lc
            r2 = 5000(0x1388, double:2.4703E-320)
        Lc:
            r0.<init>(r1, r2, r4)
            return
    }

    private static final kotlin.Unit _init_$lambda$0(androidx.lifecycle.CoroutineLiveData r1) {
            r0 = 0
            r1.blockRunner = r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    public static /* synthetic */ kotlin.Unit a(androidx.lifecycle.CoroutineLiveData r0) {
            kotlin.Unit r0 = _init_$lambda$0(r0)
            return r0
    }

    public final java.lang.Object clearSource$lifecycle_livedata(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r5 = this;
            boolean r0 = r6 instanceof androidx.lifecycle.CoroutineLiveData.a
            if (r0 == 0) goto L13
            r0 = r6
            androidx.lifecycle.CoroutineLiveData$a r0 = (androidx.lifecycle.CoroutineLiveData.a) r0
            int r1 = r0.f31424c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f31424c = r1
            goto L18
        L13:
            androidx.lifecycle.CoroutineLiveData$a r0 = new androidx.lifecycle.CoroutineLiveData$a
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f31422a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f31424c
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 != r4) goto L28
            p020ai.r.b(r6)
            goto L52
        L28:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L30:
            p020ai.r.b(r6)
            androidx.lifecycle.j r6 = r5.emittedSource
            if (r6 == 0) goto L52
            r0.f31424c = r4
            Xj.c r2 = Nj.Y.f13596a
            Oj.e r2 = Uj.q.f22955a
            Oj.e r2 = r2.z0()
            androidx.lifecycle.k r4 = new androidx.lifecycle.k
            r4.<init>(r6, r3)
            java.lang.Object r6 = Nj.C1699g.f(r2, r4, r0)
            if (r6 != r1) goto L4d
            goto L4f
        L4d:
            kotlin.Unit r6 = kotlin.Unit.f62964a
        L4f:
            if (r6 != r1) goto L52
            return r1
        L52:
            r5.emittedSource = r3
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }

    public final java.lang.Object emitSource$lifecycle_livedata(androidx.lifecycle.H<T> r6, kotlin.coroutines.Continuation<? super Nj.InterfaceC1688a0> r7) {
            r5 = this;
            boolean r0 = r7 instanceof androidx.lifecycle.CoroutineLiveData.b
            if (r0 == 0) goto L13
            r0 = r7
            androidx.lifecycle.CoroutineLiveData$b r0 = (androidx.lifecycle.CoroutineLiveData.b) r0
            int r1 = r0.f31428d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f31428d = r1
            goto L18
        L13:
            androidx.lifecycle.CoroutineLiveData$b r0 = new androidx.lifecycle.CoroutineLiveData$b
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f31426b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f31428d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p020ai.r.b(r7)
            goto L5f
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            androidx.lifecycle.H r6 = r0.f31425a
            p020ai.r.b(r7)
            goto L46
        L38:
            p020ai.r.b(r7)
            r0.f31425a = r6
            r0.f31428d = r4
            java.lang.Object r7 = r5.clearSource$lifecycle_livedata(r0)
            if (r7 != r1) goto L46
            goto L5e
        L46:
            r7 = 0
            r0.f31425a = r7
            r0.f31428d = r3
            Xj.c r2 = Nj.Y.f13596a
            Oj.e r2 = Uj.q.f22955a
            Oj.e r2 = r2.z0()
            androidx.lifecycle.g r3 = new androidx.lifecycle.g
            r3.<init>(r5, r6, r7)
            java.lang.Object r7 = Nj.C1699g.f(r2, r3, r0)
            if (r7 != r1) goto L5f
        L5e:
            return r1
        L5f:
            androidx.lifecycle.j r7 = (androidx.lifecycle.C2912j) r7
            r5.emittedSource = r7
            return r7
    }

    @Override // androidx.lifecycle.MediatorLiveData, androidx.lifecycle.H
    public void onActive() {
            r4 = this;
            super.onActive()
            androidx.lifecycle.c<T> r4 = r4.blockRunner
            if (r4 == 0) goto L24
            Nj.J0 r0 = r4.f31535g
            r1 = 0
            if (r0 == 0) goto Lf
            r0.a(r1)
        Lf:
            r4.f31535g = r1
            Nj.J0 r0 = r4.f31534f
            if (r0 == 0) goto L16
            goto L24
        L16:
            androidx.lifecycle.b r0 = new androidx.lifecycle.b
            r0.<init>(r4, r1)
            Uj.d r2 = r4.f31532d
            r3 = 3
            Nj.J0 r0 = Nj.C1699g.c(r2, r1, r1, r0, r3)
            r4.f31534f = r0
        L24:
            return
    }

    @Override // androidx.lifecycle.MediatorLiveData, androidx.lifecycle.H
    public void onInactive() {
            r5 = this;
            super.onInactive()
            androidx.lifecycle.c<T> r5 = r5.blockRunner
            if (r5 == 0) goto L2b
            Nj.J0 r0 = r5.f31535g
            if (r0 != 0) goto L23
            Xj.c r0 = Nj.Y.f13596a
            Oj.e r0 = Uj.q.f22955a
            Oj.e r0 = r0.z0()
            androidx.lifecycle.a r1 = new androidx.lifecycle.a
            r2 = 0
            r1.<init>(r5, r2)
            Uj.d r3 = r5.f31532d
            r4 = 2
            Nj.J0 r0 = Nj.C1699g.c(r3, r0, r2, r1, r4)
            r5.f31535g = r0
            return
        L23:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "Cancel call cannot happen without a maybeRun"
            r5.<init>(r0)
            throw r5
        L2b:
            return
    }
}
