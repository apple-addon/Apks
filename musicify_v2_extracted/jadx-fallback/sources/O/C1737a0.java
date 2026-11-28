package O;

/* JADX INFO: renamed from: O.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1737a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final O.C1737a0.a f13929a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final O.C1737a0.b f13930b = null;

    /* JADX INFO: renamed from: O.a0$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.gestures.DraggableKt$NoOpOnDragStarted$1", f = "Draggable.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.q<Nj.G, U0.c, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        @Override // p308oi.q
        public final java.lang.Object invoke(Nj.G r1, U0.c r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                U0.c r2 = (U0.c) r2
                long r0 = r2.f21743a
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                O.a0$a r0 = new O.a0$a
                r1 = 3
                r0.<init>(r1, r3)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r1) {
                r0 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r1)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: renamed from: O.a0$b */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.gestures.DraggableKt$NoOpOnDragStopped$1", f = "Draggable.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class b extends p150gi.i implements p308oi.q<Nj.G, java.lang.Float, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        @Override // p308oi.q
        public final java.lang.Object invoke(Nj.G r1, java.lang.Float r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                java.lang.Number r2 = (java.lang.Number) r2
                r2.floatValue()
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                O.a0$b r0 = new O.a0$b
                r1 = 3
                r0.<init>(r1, r3)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r1) {
                r0 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r1)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    static {
            O.a0$a r0 = new O.a0$a
            r1 = 3
            r2 = 0
            r0.<init>(r1, r2)
            O.C1737a0.f13929a = r0
            O.a0$b r0 = new O.a0$b
            r0.<init>(r1, r2)
            O.C1737a0.f13930b = r0
            return
    }

    public static O0.i a(O0.i r9, O.InterfaceC1747e0 r10, O.D0 r11, boolean r12, Q.k r13, boolean r14, p308oi.q r15, boolean r16, int r17) {
            r0 = r17
            r1 = r0 & 8
            if (r1 == 0) goto L7
            r13 = 0
        L7:
            r4 = r13
            r13 = r0 & 128(0x80, float:1.8E-43)
            if (r13 == 0) goto Lf
            r13 = 0
            r8 = r13
            goto L11
        Lf:
            r8 = r16
        L11:
            O.Z r0 = new O.Z
            O.a0$a r6 = O.C1737a0.f13929a
            r1 = r10
            r2 = r11
            r3 = r12
            r5 = r14
            r7 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            O0.i r9 = r9.d1(r0)
            return r9
    }

    public static final long b(long r3) {
            float r0 = O1.s.b(r3)
            boolean r0 = java.lang.Float.isNaN(r0)
            r1 = 0
            if (r0 == 0) goto Ld
            r0 = r1
            goto L11
        Ld:
            float r0 = O1.s.b(r3)
        L11:
            float r2 = O1.s.c(r3)
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 == 0) goto L1c
            goto L20
        L1c:
            float r1 = O1.s.c(r3)
        L20:
            long r3 = Ji.e.b(r0, r1)
            return r3
    }
}
