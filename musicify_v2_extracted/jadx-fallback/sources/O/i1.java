package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2", f = "Scrollable.kt", l = {890}, m = "invokeSuspend", v = 1)
public final class i1 extends p150gi.i implements p308oi.p<O.B0, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public O.m1 f14036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public kotlin.jvm.internal.E f14037b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f14038c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14039d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f14040e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ O.m1 f14041f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.E f14042g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f14043h;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements O.O0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ O.m1 f14044a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ O.B0 f14045b;

        public a(O.m1 r1, O.B0 r2) {
                r0 = this;
                r0.<init>()
                r0.f14044a = r1
                r0.f14045b = r2
                return
        }

        @Override // O.O0
        public final float c(float r5) {
                r4 = this;
                float r0 = java.lang.Math.abs(r5)
                r1 = 0
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                O.m1 r1 = r4.f14044a
                if (r0 != 0) goto Lc
                goto L1a
            Lc:
                F7.l r0 = r1.f14097h
                java.lang.Object r0 = r0.invoke()
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                if (r0 == 0) goto L32
            L1a:
                long r2 = r1.h(r5)
                long r2 = r1.e(r2)
                r5 = 2
                O.B0 r4 = r4.f14045b
                long r4 = r4.b(r5, r2)
                float r4 = r1.g(r4)
                float r4 = r1.d(r4)
                return r4
            L32:
                O.g0 r4 = new O.g0
                java.lang.String r5 = "The fling animation was cancelled"
                r0 = 1
                r4.<init>(r5, r0)
                throw r4
        }
    }

    public i1(O.m1 r1, kotlin.jvm.internal.E r2, long r3, kotlin.coroutines.Continuation<? super O.i1> r5) {
            r0 = this;
            r0.f14041f = r1
            r0.f14042g = r2
            r0.f14043h = r3
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            O.i1 r0 = new O.i1
            kotlin.jvm.internal.E r2 = r6.f14042g
            long r3 = r6.f14043h
            O.m1 r1 = r6.f14041f
            r5 = r8
            r0.<init>(r1, r2, r3, r5)
            r0.f14040e = r7
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(O.B0 r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            O.B0 r1 = (O.B0) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            O.i1 r0 = (O.i1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            r11 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r11.f14039d
            r2 = 1
            if (r1 == 0) goto L1f
            if (r1 != r2) goto L17
            long r0 = r11.f14038c
            kotlin.jvm.internal.E r3 = r11.f14037b
            O.m1 r4 = r11.f14036a
            java.lang.Object r11 = r11.f14040e
            O.m1 r11 = (O.m1) r11
            p020ai.r.b(r12)
            goto L5b
        L17:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L1f:
            p020ai.r.b(r12)
            java.lang.Object r12 = r11.f14040e
            O.B0 r12 = (O.B0) r12
            O.i1$a r1 = new O.i1$a
            O.m1 r4 = r11.f14041f
            r1.<init>(r4, r12)
            O.f0 r12 = r4.f14092c
            kotlin.jvm.internal.E r3 = r11.f14042g
            long r5 = r3.f62968a
            O.D0 r7 = r4.f14093d
            O.D0 r8 = O.D0.Horizontal
            long r9 = r11.f14043h
            if (r7 != r8) goto L40
            float r7 = O1.s.b(r9)
            goto L44
        L40:
            float r7 = O1.s.c(r9)
        L44:
            float r7 = r4.d(r7)
            r11.f14040e = r4
            r11.f14036a = r4
            r11.f14037b = r3
            r11.f14038c = r5
            r11.f14039d = r2
            java.lang.Object r12 = r12.a(r1, r7, r11)
            if (r12 != r0) goto L59
            return r0
        L59:
            r11 = r4
            r0 = r5
        L5b:
            java.lang.Number r12 = (java.lang.Number) r12
            float r12 = r12.floatValue()
            float r11 = r11.d(r12)
            O.D0 r12 = r4.f14093d
            O.D0 r4 = O.D0.Horizontal
            r5 = 0
            if (r12 != r4) goto L72
            r12 = 2
            long r11 = O1.s.a(r11, r5, r12, r0)
            goto L76
        L72:
            long r11 = O1.s.a(r5, r11, r2, r0)
        L76:
            r3.f62968a = r11
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}
