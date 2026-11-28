package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K4 implements androidx.compose.ui.input.pointer.PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p446w0.M4 f78338a;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.material3.SliderKt$sliderTapModifier$1$1", f = "Slider.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.q<O.E0, U0.c, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ long f78339a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p446w0.M4 f78340b;

        public a(p446w0.M4 r1, kotlin.coroutines.Continuation<? super w0.K4.a> r2) {
                r0 = this;
                r0.f78340b = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(O.E0 r2, U0.c r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
                r1 = this;
                O.E0 r2 = (O.E0) r2
                U0.c r3 = (U0.c) r3
                long r2 = r3.f21743a
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                w0.K4$a r0 = new w0.K4$a
                w0.M4 r1 = r1.f78340b
                r0.<init>(r1, r4)
                r0.f78339a = r2
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r1 = r0.invokeSuspend(r1)
                return r1
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r5)
                long r0 = r4.f78339a
                w0.M4 r4 = r4.f78340b
                O.D0 r5 = r4.f78395m
                O.D0 r2 = O.D0.Vertical
                if (r5 != r2) goto L1b
                r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
                long r0 = r0 & r2
                int r5 = (int) r0
                float r5 = java.lang.Float.intBitsToFloat(r5)
                goto L36
            L1b:
                boolean r5 = r4.f78393j
                r2 = 32
                if (r5 == 0) goto L30
                z0.A0 r5 = r4.f78391h
                int r5 = r5.p()
                float r5 = (float) r5
                long r0 = r0 >> r2
                int r0 = (int) r0
                float r0 = java.lang.Float.intBitsToFloat(r0)
                float r5 = r5 - r0
                goto L36
            L30:
                long r0 = r0 >> r2
                int r5 = (int) r0
                float r5 = java.lang.Float.intBitsToFloat(r5)
            L36:
                z0.z0 r0 = r4.f78398p
                float r0 = r0.a()
                float r5 = r5 - r0
                z0.z0 r4 = r4.f78399q
                r4.o(r5)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    public K4(p446w0.M4 r1) {
            r0 = this;
            r0.<init>()
            r0.f78338a = r1
            return
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final java.lang.Object invoke(p173i1.E r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            r6 = this;
            w0.K4$a r2 = new w0.K4$a
            w0.M4 r6 = r6.f78338a
            r0 = 0
            r2.<init>(r6, r0)
            K.n1 r3 = new K.n1
            r0 = 9
            r3.<init>(r6, r0)
            r5 = 3
            r1 = 0
            r0 = r7
            r4 = r8
            java.lang.Object r6 = O.n1.e(r0, r1, r2, r3, r4, r5)
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            if (r6 != r7) goto L1c
            return r6
        L1c:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
