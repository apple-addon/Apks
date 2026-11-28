package K;

/* JADX INFO: renamed from: K.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1527c0 implements androidx.compose.ui.input.pointer.PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ K.Z f9634a;

    /* JADX INFO: renamed from: K.c0$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.CombinedClickableNode$createPointerInputNodeIfNeeded$1$3", f = "Clickable.kt", l = {1047}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.q<O.E0, U0.c, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9635a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ O.E0 f9636b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ long f9637c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ K.Z f9638d;

        public a(K.Z r1, kotlin.coroutines.Continuation<? super K.C1527c0.a> r2) {
                r0 = this;
                r0.f9638d = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(O.E0 r3, U0.c r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
                r2 = this;
                O.E0 r3 = (O.E0) r3
                U0.c r4 = (U0.c) r4
                long r0 = r4.f21743a
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                K.c0$a r4 = new K.c0$a
                K.Z r2 = r2.f9638d
                r4.<init>(r2, r5)
                r4.f9636b = r3
                r4.f9637c = r0
                kotlin.Unit r2 = kotlin.Unit.f62964a
                java.lang.Object r2 = r4.invokeSuspend(r2)
                return r2
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                r8 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r8.f9635a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r9)
                goto L3b
            Ld:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L15:
                p020ai.r.b(r9)
                r9 = r2
                O.E0 r2 = r8.f9636b
                long r3 = r8.f9637c
                K.Z r6 = r8.f9638d
                boolean r1 = r6.f9588X
                if (r1 == 0) goto L3b
                r8.f9635a = r9
                Q.k r5 = r6.f9583Q
                if (r5 == 0) goto L36
                K.f r1 = new K.f
                r7 = 0
                r1.<init>(r2, r3, r5, r6, r7)
                java.lang.Object r8 = Nj.H.e(r1, r8)
                if (r8 != r0) goto L36
                goto L38
            L36:
                kotlin.Unit r8 = kotlin.Unit.f62964a
            L38:
                if (r8 != r0) goto L3b
                return r0
            L3b:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    public C1527c0(K.Z r1) {
            r0 = this;
            r0.<init>()
            r0.f9634a = r1
            return
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final java.lang.Object invoke(p173i1.E r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
            r8 = this;
            K.Z r8 = r8.f9634a
            boolean r0 = r8.f9588X
            r5 = 0
            if (r0 == 0) goto L13
            oi.a<kotlin.Unit> r0 = r8.f9566o0
            if (r0 == 0) goto L13
            D0.b r0 = new D0.b
            r1 = 1
            r0.<init>(r8, r1)
            r4 = r0
            goto L14
        L13:
            r4 = r5
        L14:
            K.c0$a r3 = new K.c0$a
            r3.<init>(r8, r5)
            K.b0 r6 = new K.b0
            r0 = 0
            r6.<init>(r8, r0)
            O.n1$a r8 = O.n1.f14114a
            O.q1 r1 = new O.q1
            r7 = 0
            r2 = r9
            r1.<init>(r2, r3, r4, r5, r6, r7)
            java.lang.Object r8 = Nj.H.e(r1, r10)
            fi.a r9 = p129fi.a.COROUTINE_SUSPENDED
            if (r8 != r9) goto L31
            goto L33
        L31:
            kotlin.Unit r8 = kotlin.Unit.f62964a
        L33:
            if (r8 != r9) goto L36
            return r8
        L36:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
