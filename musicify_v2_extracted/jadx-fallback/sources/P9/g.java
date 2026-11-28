package P9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.notifications.NotificationCenter$startListeningAppEvents$1", f = "NotificationCenter.kt", l = {109}, m = "invokeSuspend")
public final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f15347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<P9.a, kotlin.Unit> f15348c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Nj.G f15349a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<P9.a, kotlin.Unit> f15350b;

        public a(Nj.G r1, p308oi.l<? super P9.a, kotlin.Unit> r2) {
                r0 = this;
                r0.<init>()
                r0.f15349a = r1
                r0.f15350b = r2
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                P9.a r1 = (P9.a) r1
                P9.f r2 = P9.f.f15333a
                com.apple.android.music.viewmodel.e r2 = r1.f15327a
                java.util.Objects.toString(r2)
                java.lang.Object r2 = r1.f15328b
                java.util.Objects.toString(r2)
                Nj.G r2 = r0.f15349a
                boolean r2 = Nj.H.g(r2)
                if (r2 == 0) goto L1b
                oi.l<P9.a, kotlin.Unit> r0 = r0.f15350b
                r0.invoke(r1)
            L1b:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public g(p308oi.l<? super P9.a, kotlin.Unit> r1, kotlin.coroutines.Continuation<? super P9.g> r2) {
            r0 = this;
            r0.f15348c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            P9.g r0 = new P9.g
            oi.l<P9.a, kotlin.Unit> r1 = r1.f15348c
            r0.<init>(r1, r3)
            r0.f15347b = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            P9.g r0 = (P9.g) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f15346a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 == r2) goto L11
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L11:
            p020ai.r.b(r6)
            goto L35
        L15:
            p020ai.r.b(r6)
            java.lang.Object r6 = r5.f15347b
            Nj.G r6 = (Nj.G) r6
            P9.f r1 = P9.f.f15333a
            r1.getClass()
            Qj.k0 r1 = P9.f.f15342j
            P9.g$a r3 = new P9.g$a
            oi.l<P9.a, kotlin.Unit> r4 = r5.f15348c
            r3.<init>(r6, r4)
            r5.f15346a = r2
            Qj.i0 r6 = r1.f16132a
            java.lang.Object r5 = r6.collect(r3, r5)
            if (r5 != r0) goto L35
            return r0
        L35:
            ai.h r5 = new ai.h
            r5.<init>()
            throw r5
    }
}
