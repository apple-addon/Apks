package Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.interaction.PressInteractionKt$collectIsPressedAsState$1$1", f = "PressInteraction.kt", l = {85}, m = "invokeSuspend", v = 1)
public final class n extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Q.k f15580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f15581c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.ArrayList f15582a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f15583b;

        public a(java.util.ArrayList r1, p506z0.InterfaceC7000t0 r2) {
                r0 = this;
                r0.<init>()
                r0.f15582a = r1
                r0.f15583b = r2
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r2, kotlin.coroutines.Continuation r3) {
                r1 = this;
                Q.j r2 = (Q.j) r2
                boolean r3 = r2 instanceof Q.m.b
                java.util.ArrayList r0 = r1.f15582a
                if (r3 == 0) goto Lc
                r0.add(r2)
                goto L23
            Lc:
                boolean r3 = r2 instanceof Q.m.c
                if (r3 == 0) goto L18
                Q.m$c r2 = (Q.m.c) r2
                Q.m$b r2 = r2.f15578a
                r0.remove(r2)
                goto L23
            L18:
                boolean r3 = r2 instanceof Q.m.a
                if (r3 == 0) goto L23
                Q.m$a r2 = (Q.m.a) r2
                Q.m$b r2 = r2.f15576a
                r0.remove(r2)
            L23:
                boolean r2 = r0.isEmpty()
                r2 = r2 ^ 1
                java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
                z0.t0<java.lang.Boolean> r1 = r1.f15583b
                r1.setValue(r2)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    public n(Q.k r1, p506z0.InterfaceC7000t0 r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f15580b = r1
            r0.f15581c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            Q.n r2 = new Q.n
            Q.k r0 = r1.f15580b
            z0.t0<java.lang.Boolean> r1 = r1.f15581c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Q.n r0 = (Q.n) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f15579a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r6)
            goto L36
        Ld:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L15:
            p020ai.r.b(r6)
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            Q.k r1 = r5.f15580b
            Qj.o0 r1 = r1.c()
            Q.n$a r3 = new Q.n$a
            z0.t0<java.lang.Boolean> r4 = r5.f15581c
            r3.<init>(r6, r4)
            r5.f15579a = r2
            r1.getClass()
            fi.a r5 = Qj.o0.l(r1, r3, r5)
            if (r5 != r0) goto L36
            return r0
        L36:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
