package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.material3.SelectableChipElevation$animateElevation$1$1", f = "Chip.kt", l = {2505}, m = "invokeSuspend")
public final class W3 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f78727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Q.k f78728b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ M0.q<Q.j> f78729c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ M0.q<Q.j> f78730a;

        public a(M0.q<Q.j> r1) {
                r0 = this;
                r0.<init>()
                r0.f78730a = r1
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                Q.j r1 = (Q.j) r1
                boolean r2 = r1 instanceof Q.g
                M0.q<Q.j> r0 = r0.f78730a
                if (r2 == 0) goto Lc
                r0.add(r1)
                goto L6b
            Lc:
                boolean r2 = r1 instanceof Q.h
                if (r2 == 0) goto L18
                Q.h r1 = (Q.h) r1
                Q.g r1 = r1.f15569a
                r0.remove(r1)
                goto L6b
            L18:
                boolean r2 = r1 instanceof Q.d
                if (r2 == 0) goto L20
                r0.add(r1)
                goto L6b
            L20:
                boolean r2 = r1 instanceof Q.e
                if (r2 == 0) goto L2c
                Q.e r1 = (Q.e) r1
                Q.d r1 = r1.f15563a
                r0.remove(r1)
                goto L6b
            L2c:
                boolean r2 = r1 instanceof Q.m.b
                if (r2 == 0) goto L34
                r0.add(r1)
                goto L6b
            L34:
                boolean r2 = r1 instanceof Q.m.c
                if (r2 == 0) goto L40
                Q.m$c r1 = (Q.m.c) r1
                Q.m$b r1 = r1.f15578a
                r0.remove(r1)
                goto L6b
            L40:
                boolean r2 = r1 instanceof Q.m.a
                if (r2 == 0) goto L4c
                Q.m$a r1 = (Q.m.a) r1
                Q.m$b r1 = r1.f15576a
                r0.remove(r1)
                goto L6b
            L4c:
                boolean r2 = r1 instanceof Q.b
                if (r2 == 0) goto L54
                r0.add(r1)
                goto L6b
            L54:
                boolean r2 = r1 instanceof Q.c
                if (r2 == 0) goto L60
                Q.c r1 = (Q.c) r1
                Q.b r1 = r1.f15562a
                r0.remove(r1)
                goto L6b
            L60:
                boolean r2 = r1 instanceof Q.a
                if (r2 == 0) goto L6b
                Q.a r1 = (Q.a) r1
                Q.b r1 = r1.f15561a
                r0.remove(r1)
            L6b:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public W3(Q.k r1, M0.q r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f78728b = r1
            r0.f78729c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            w0.W3 r2 = new w0.W3
            Q.k r0 = r1.f78728b
            M0.q<Q.j> r1 = r1.f78729c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            w0.W3 r0 = (p446w0.W3) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f78727a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r5)
            goto L31
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L15:
            p020ai.r.b(r5)
            Q.k r5 = r4.f78728b
            Qj.o0 r5 = r5.c()
            w0.W3$a r1 = new w0.W3$a
            M0.q<Q.j> r3 = r4.f78729c
            r1.<init>(r3)
            r4.f78727a = r2
            r5.getClass()
            fi.a r4 = Qj.o0.l(r5, r1, r4)
            if (r4 != r0) goto L31
            return r0
        L31:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
