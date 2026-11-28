package Qj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$transformWhile$1", f = "Limit.kt", l = {152}, m = "invokeSuspend")
public final class M extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<java.lang.Object>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f15997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1832g<java.lang.Object> f15998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.p.a f15999d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Qj.InterfaceC1833h<java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.p.a f16000a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Qj.InterfaceC1833h f16001b;

        /* JADX INFO: renamed from: Qj.M$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1", f = "Limit.kt", l = {132}, m = "emit")
        public static final class C0172a extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Qj.M.a f16002a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f16003b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f16004c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ Qj.M.a f16005d;

            public C0172a(Qj.M.a r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    r0.f16005d = r1
                    r0.<init>(r2)
                    return
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    r1.f16003b = r2
                    int r2 = r1.f16004c
                    r0 = -2147483648(0xffffffff80000000, float:-0.0)
                    r2 = r2 | r0
                    r1.f16004c = r2
                    Qj.M$a r2 = r1.f16005d
                    r0 = 0
                    java.lang.Object r1 = r2.emit(r0, r1)
                    return r1
            }
        }

        public a(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.p.a r1, Qj.InterfaceC1833h r2) {
                r0 = this;
                r0.<init>()
                r0.f16000a = r1
                r0.f16001b = r2
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
                r4 = this;
                boolean r0 = r6 instanceof Qj.M.a.C0172a
                if (r0 == 0) goto L13
                r0 = r6
                Qj.M$a$a r0 = (Qj.M.a.C0172a) r0
                int r1 = r0.f16004c
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f16004c = r1
                goto L18
            L13:
                Qj.M$a$a r0 = new Qj.M$a$a
                r0.<init>(r4, r6)
            L18:
                java.lang.Object r6 = r0.f16003b
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f16004c
                r3 = 1
                if (r2 == 0) goto L31
                if (r2 != r3) goto L29
                Qj.M$a r4 = r0.f16002a
                p020ai.r.b(r6)
                goto L43
            L29:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L31:
                p020ai.r.b(r6)
                r0.f16002a = r4
                r0.f16004c = r3
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$p$a r6 = r4.f16000a
                Qj.h r2 = r4.f16001b
                java.lang.Object r6 = r6.invoke(r2, r5, r0)
                if (r6 != r1) goto L43
                return r1
            L43:
                java.lang.Boolean r6 = (java.lang.Boolean) r6
                boolean r5 = r6.booleanValue()
                if (r5 == 0) goto L4e
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
            L4e:
                Rj.a r5 = new Rj.a
                r5.<init>(r4)
                throw r5
        }
    }

    public M(Qj.InterfaceC1832g r1, com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel.p.a r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f15998c = r1
            r0.f15999d = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            Qj.M r0 = new Qj.M
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$p$a r1 = r2.f15999d
            Qj.g<java.lang.Object> r2 = r2.f15998c
            r0.<init>(r2, r1, r4)
            r0.f15997b = r3
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Qj.InterfaceC1833h<java.lang.Object> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Qj.M r0 = (Qj.M) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f15996a
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            java.lang.Object r0 = r5.f15997b
            Qj.M$a r0 = (Qj.M.a) r0
            p020ai.r.b(r6)     // Catch: Rj.C2043a -> L11
            goto L43
        L11:
            r6 = move-exception
            goto L38
        L13:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1b:
            p020ai.r.b(r6)
            java.lang.Object r6 = r5.f15997b
            Qj.h r6 = (Qj.InterfaceC1833h) r6
            Qj.g<java.lang.Object> r1 = r5.f15998c
            Qj.M$a r3 = new Qj.M$a
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$p$a r4 = r5.f15999d
            r3.<init>(r4, r6)
            r5.f15997b = r3     // Catch: Rj.C2043a -> L36
            r5.f15996a = r2     // Catch: Rj.C2043a -> L36
            java.lang.Object r5 = r1.collect(r3, r5)     // Catch: Rj.C2043a -> L36
            if (r5 != r0) goto L43
            return r0
        L36:
            r6 = move-exception
            r0 = r3
        L38:
            java.lang.Object r1 = r6.f18461a
            if (r1 != r0) goto L46
            ei.e r5 = r5.getContext()
            Nj.C1727u0.i(r5)
        L43:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L46:
            throw r6
    }
}
