package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.material3.TooltipStateImpl$show$2", f = "Tooltip.kt", l = {1184, 1186}, m = "invokeSuspend")
public final class g6 extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f79172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p446w0.i6 f79173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p446w0.h6 f79174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ K.O0 f79175d;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.material3.TooltipStateImpl$show$2$1", f = "Tooltip.kt", l = {1186}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f79176a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p446w0.h6 f79177b;

        public a(p446w0.h6 r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                r0.f79177b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                w0.g6$a r1 = new w0.g6$a
                w0.h6 r0 = r0.f79177b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                w0.g6$a r0 = (w0.g6.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f79176a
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
                r3.f79176a = r2
                w0.h6 r4 = r3.f79177b
                java.lang.Object r3 = r4.invoke(r3)
                if (r3 != r0) goto L23
                return r0
            L23:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public g6(p446w0.i6 r1, p446w0.h6 r2, K.O0 r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.f79173b = r1
            r0.f79174c = r2
            r0.f79175d = r3
            r1 = 1
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r4) {
            r3 = this;
            w0.g6 r0 = new w0.g6
            w0.h6 r1 = r3.f79174c
            K.O0 r2 = r3.f79175d
            w0.i6 r3 = r3.f79173b
            r0.<init>(r3, r1, r2, r4)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super kotlin.Unit> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            w0.g6 r0 = (p446w0.g6) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f79172a
            K.O0 r2 = r7.f79175d
            r3 = 2
            w0.i6 r4 = r7.f79173b
            if (r1 == 0) goto L1e
            r7 = 1
            if (r1 == r7) goto L10
            if (r1 != r3) goto L16
        L10:
            p020ai.r.b(r8)     // Catch: java.lang.Throwable -> L14
            goto L37
        L14:
            r7 = move-exception
            goto L41
        L16:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1e:
            p020ai.r.b(r8)
            r4.getClass()     // Catch: java.lang.Throwable -> L14
            w0.h6 r8 = r7.f79174c
            w0.g6$a r1 = new w0.g6$a     // Catch: java.lang.Throwable -> L14
            r5 = 0
            r1.<init>(r8, r5)     // Catch: java.lang.Throwable -> L14
            r7.f79172a = r3     // Catch: java.lang.Throwable -> L14
            r5 = 1500(0x5dc, double:7.41E-321)
            java.lang.Object r7 = Nj.S0.b(r5, r1, r7)     // Catch: java.lang.Throwable -> L14
            if (r7 != r0) goto L37
            return r0
        L37:
            K.O0 r7 = K.O0.PreventUserInput
            if (r2 == r7) goto L3e
            r4.a()
        L3e:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L41:
            K.O0 r8 = K.O0.PreventUserInput
            if (r2 == r8) goto L48
            r4.a()
        L48:
            throw r7
    }
}
