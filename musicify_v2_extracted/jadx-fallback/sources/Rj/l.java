package Rj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l<T> extends Rj.g<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.Iterable<Qj.InterfaceC1832g<T>> f18500d;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge$collectTo$2$1", f = "Merge.kt", l = {92}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f18501a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Qj.InterfaceC1832g<T> f18502b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Rj.y<T> f18503c;

        public a(Qj.InterfaceC1832g<? extends T> r1, Rj.y<T> r2, kotlin.coroutines.Continuation<? super Rj.l.a> r3) {
                r0 = this;
                r0.f18502b = r1
                r0.f18503c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                Rj.l$a r2 = new Rj.l$a
                Qj.g<T> r0 = r1.f18502b
                Rj.y<T> r1 = r1.f18503c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Rj.l$a r0 = (Rj.l.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f18501a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L25
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f18501a = r2
                Rj.y<T> r4 = r3.f18503c
                Qj.g<T> r1 = r3.f18502b
                java.lang.Object r3 = r1.collect(r4, r3)
                if (r3 != r0) goto L25
                return r0
            L25:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public l(java.lang.Iterable<? extends Qj.InterfaceC1832g<? extends T>> r1, p108ei.e r2, int r3, Pj.a r4) {
            r0 = this;
            r0.<init>(r2, r3, r4)
            r0.f18500d = r1
            return
    }

    @Override // Rj.g
    public final java.lang.Object f(Pj.t<? super T> r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            r3 = this;
            Rj.y r5 = new Rj.y
            r5.<init>(r4)
            java.lang.Iterable<Qj.g<T>> r3 = r3.f18500d
            java.util.Iterator r3 = r3.iterator()
        Lb:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L22
            java.lang.Object r0 = r3.next()
            Qj.g r0 = (Qj.InterfaceC1832g) r0
            Rj.l$a r1 = new Rj.l$a
            r2 = 0
            r1.<init>(r0, r5, r2)
            r0 = 3
            Nj.C1699g.c(r4, r2, r2, r1, r0)
            goto Lb
        L22:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    @Override // Rj.g
    public final Rj.g<T> g(p108ei.e r2, int r3, Pj.a r4) {
            r1 = this;
            Rj.l r0 = new Rj.l
            java.lang.Iterable<Qj.g<T>> r1 = r1.f18500d
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    @Override // Rj.g
    public final Pj.v<T> j(Nj.G r6) {
            r5 = this;
            Rj.f r0 = new Rj.f
            r1 = 0
            r0.<init>(r5, r1)
            Pj.a r1 = Pj.a.SUSPEND
            Nj.I r2 = Nj.I.DEFAULT
            r3 = 4
            int r4 = r5.f18475b
            Pj.c r1 = Pj.k.a(r4, r3, r1)
            ei.e r5 = r5.f18474a
            ei.e r5 = Nj.A.b(r6, r5)
            Pj.s r6 = new Pj.s
            r6.<init>(r5, r1)
            r6.B0(r2, r6, r0)
            return r6
    }
}
