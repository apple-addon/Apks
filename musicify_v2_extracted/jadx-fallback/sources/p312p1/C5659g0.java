package p312p1;

/* JADX INFO: renamed from: p1.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2$scope$1$startInputMethod$3", f = "PlatformTextInputModifierNode.kt", l = {237}, m = "invokeSuspend", v = 1)
public final class C5659g0 extends p150gi.i implements p308oi.p<kotlin.Unit, kotlin.coroutines.Continuation<?>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p312p1.C5663i0 f67910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p312p1.P0 f67911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p312p1.V0 f67912d;

    /* JADX INFO: renamed from: p1.g0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<p312p1.O0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p312p1.C5663i0 f67913a;

        public a(p312p1.C5663i0 r1) {
                r0 = this;
                r0.f67913a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p312p1.O0 invoke() {
                r0 = this;
                p1.i0 r0 = r0.f67913a
                r0.getClass()
                r0 = 0
                throw r0
        }
    }

    /* JADX INFO: renamed from: p1.g0$b */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2$scope$1$startInputMethod$3$2", f = "PlatformTextInputModifierNode.kt", l = {238}, m = "invokeSuspend", v = 1)
    public static final class b extends p150gi.i implements p308oi.p<p312p1.O0, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f67914a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f67915b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p312p1.P0 f67916c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p312p1.V0 f67917d;

        public b(p312p1.P0 r1, p312p1.V0 r2, kotlin.coroutines.Continuation<? super p312p1.C5659g0.b> r3) {
                r0 = this;
                r0.f67916c = r1
                r0.f67917d = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                p1.g0$b r0 = new p1.g0$b
                p1.P0 r1 = r2.f67916c
                p1.V0 r2 = r2.f67917d
                r0.<init>(r1, r2, r4)
                r0.f67915b = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(p312p1.O0 r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                p1.O0 r1 = (p312p1.O0) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                p1.g0$b r0 = (p312p1.C5659g0.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f67914a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 == r2) goto L11
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L11:
                p020ai.r.b(r4)
                goto L25
            L15:
                p020ai.r.b(r4)
                java.lang.Object r4 = r3.f67915b
                p1.O0 r4 = (p312p1.O0) r4
                r3.f67914a = r2
                java.lang.Object r3 = r4.a()
                if (r3 != r0) goto L25
                return r0
            L25:
                ai.h r3 = new ai.h
                r3.<init>()
                throw r3
        }
    }

    public C5659g0(p312p1.C5663i0 r1, p312p1.P0 r2, p312p1.V0 r3, kotlin.coroutines.Continuation<? super p312p1.C5659g0> r4) {
            r0 = this;
            r0.f67910b = r1
            r0.f67911c = r2
            r0.f67912d = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            p1.g0 r3 = new p1.g0
            p1.P0 r0 = r2.f67911c
            p1.V0 r1 = r2.f67912d
            p1.i0 r2 = r2.f67910b
            r3.<init>(r2, r0, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(kotlin.Unit r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            kotlin.Unit r1 = (kotlin.Unit) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            p1.g0 r0 = (p312p1.C5659g0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f67909a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 == r2) goto L11
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L11:
            p020ai.r.b(r7)
            goto L36
        L15:
            p020ai.r.b(r7)
            p1.g0$a r7 = new p1.g0$a
            p1.i0 r1 = r6.f67910b
            r7.<init>(r1)
            Qj.m0 r7 = C4.f.l(r7)
            p1.g0$b r1 = new p1.g0$b
            r3 = 0
            p1.P0 r4 = r6.f67911c
            p1.V0 r5 = r6.f67912d
            r1.<init>(r4, r5, r3)
            r6.f67909a = r2
            java.lang.Object r6 = com.apple.android.music.library3.Q0.k(r7, r1, r6)
            if (r6 != r0) goto L36
            return r0
        L36:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "Interceptors flow should never terminate."
            r6.<init>(r7)
            throw r6
    }
}
