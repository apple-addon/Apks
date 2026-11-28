package p312p1;

/* JADX INFO: renamed from: p1.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2", f = "PlatformTextInputModifierNode.kt", l = {248}, m = "invokeSuspend", v = 1)
public final class C5661h0 extends p150gi.i implements p308oi.p<p312p1.V0, kotlin.coroutines.Continuation<?>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f67920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f67921c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p312p1.C5663i0 f67922d;

    /* JADX INFO: renamed from: p1.h0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p312p1.V0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p312p1.V0 f67923a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p312p1.V0 f67924b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.util.concurrent.atomic.AtomicReference<O0.l<kotlin.Unit>> f67925c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p312p1.C5663i0 f67926d;

        public a(p312p1.V0 r1, java.util.concurrent.atomic.AtomicReference<O0.l<kotlin.Unit>> r2, p312p1.C5663i0 r3) {
                r0 = this;
                r0.<init>()
                r0.f67924b = r1
                r0.f67925c = r2
                r0.f67926d = r3
                r0.f67923a = r1
                return
        }

        @Override // p312p1.U0
        public final p129fi.a a(p312p1.P0 r7, p150gi.c r8) {
                r6 = this;
                boolean r0 = r8 instanceof p312p1.C5655e0
                if (r0 == 0) goto L13
                r0 = r8
                p1.e0 r0 = (p312p1.C5655e0) r0
                int r1 = r0.f67905c
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f67905c = r1
                goto L18
            L13:
                p1.e0 r0 = new p1.e0
                r0.<init>(r6, r8)
            L18:
                java.lang.Object r8 = r0.f67903a
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f67905c
                r3 = 1
                if (r2 == 0) goto L2f
                if (r2 == r3) goto L2b
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L2b:
                p020ai.r.b(r8)
                goto L4e
            L2f:
                p020ai.r.b(r8)
                p1.g0 r8 = new p1.g0
                p1.V0 r2 = r6.f67924b
                p1.i0 r4 = r6.f67926d
                r5 = 0
                r8.<init>(r4, r7, r2, r5)
                r0.f67905c = r3
                java.util.concurrent.atomic.AtomicReference<O0.l<kotlin.Unit>> r6 = r6.f67925c
                O0.m r7 = new O0.m
                p1.f0 r2 = p312p1.C5657f0.f67908a
                r7.<init>(r2, r6, r8, r5)
                java.lang.Object r6 = Nj.H.e(r7, r0)
                if (r6 != r1) goto L4e
                return r1
            L4e:
                ai.h r6 = new ai.h
                r6.<init>()
                throw r6
        }

        @Override // Nj.G
        public final p108ei.e getCoroutineContext() {
                r0 = this;
                p1.V0 r0 = r0.f67923a
                ei.e r0 = r0.getCoroutineContext()
                return r0
        }

        @Override // p312p1.U0
        public final android.view.View getView() {
                r0 = this;
                p1.V0 r0 = r0.f67923a
                android.view.View r0 = r0.getView()
                return r0
        }
    }

    public C5661h0(p308oi.p<? super p312p1.V0, ? super kotlin.coroutines.Continuation<?>, ? extends java.lang.Object> r1, p312p1.C5663i0 r2, kotlin.coroutines.Continuation<? super p312p1.C5661h0> r3) {
            r0 = this;
            gi.i r1 = (p150gi.i) r1
            r0.f67921c = r1
            r0.f67922d = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            p1.h0 r0 = new p1.h0
            gi.i r1 = r2.f67921c
            p1.i0 r2 = r2.f67922d
            r0.<init>(r1, r2, r4)
            r0.f67920b = r3
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(p312p1.V0 r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            p1.V0 r1 = (p312p1.V0) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            p1.h0 r0 = (p312p1.C5661h0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f67919a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 == r2) goto L11
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L11:
            p020ai.r.b(r6)
            goto L34
        L15:
            p020ai.r.b(r6)
            java.lang.Object r6 = r5.f67920b
            p1.V0 r6 = (p312p1.V0) r6
            java.util.concurrent.atomic.AtomicReference r1 = new java.util.concurrent.atomic.AtomicReference
            r3 = 0
            r1.<init>(r3)
            p1.h0$a r3 = new p1.h0$a
            p1.i0 r4 = r5.f67922d
            r3.<init>(r6, r1, r4)
            r5.f67919a = r2
            gi.i r6 = r5.f67921c
            java.lang.Object r5 = r6.invoke(r3, r5)
            if (r5 != r0) goto L34
            return r0
        L34:
            ai.h r5 = new ai.h
            r5.<init>()
            throw r5
    }
}
